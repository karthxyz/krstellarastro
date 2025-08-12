package com.google.api.client.extensions.java6.auth.oauth2;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.auth.oauth2.CredentialStore;
import com.google.api.client.auth.oauth2.StoredCredential;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonGenerator;
import com.google.api.client.util.Beta;
import com.google.api.client.util.Charsets;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.store.DataStore;
import com.google.api.client.util.store.FileDataStoreFactory;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Logger;

@Beta
@Deprecated
public class FileCredentialStore implements CredentialStore {
    private static final boolean IS_WINDOWS = (File.separatorChar == '\\');
    private static final Logger LOGGER = Logger.getLogger(FileCredentialStore.class.getName());
    private FilePersistedCredentials credentials = new FilePersistedCredentials();
    private final File file;
    private final JsonFactory jsonFactory;
    private final Lock lock = new ReentrantLock();

    public FileCredentialStore(File file2, JsonFactory jsonFactory2) {
        this.file = (File) Preconditions.checkNotNull(file2);
        this.jsonFactory = (JsonFactory) Preconditions.checkNotNull(jsonFactory2);
        File parentFile = file2.getCanonicalFile().getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("unable to create parent directory: " + parentFile);
        } else if (isSymbolicLink(file2)) {
            throw new IOException("unable to use a symbolic link: " + file2);
        } else if (!file2.createNewFile()) {
            loadCredentials(file2);
        } else {
            if (!file2.setReadable(false, false) || !file2.setWritable(false, false) || !file2.setExecutable(false, false)) {
                Logger logger = LOGGER;
                logger.warning("unable to change file permissions for everybody: " + file2);
            }
            if (!file2.setReadable(true) || !file2.setWritable(true)) {
                throw new IOException("unable to set file permissions: " + file2);
            }
            save();
        }
    }

    private void loadCredentials(File file2) {
        FileInputStream fileInputStream = new FileInputStream(file2);
        try {
            this.credentials = (FilePersistedCredentials) this.jsonFactory.fromInputStream(fileInputStream, FilePersistedCredentials.class);
        } finally {
            fileInputStream.close();
        }
    }

    private void save() {
        FileOutputStream fileOutputStream = new FileOutputStream(this.file);
        try {
            JsonGenerator createJsonGenerator = this.jsonFactory.createJsonGenerator(fileOutputStream, Charsets.UTF_8);
            createJsonGenerator.serialize(this.credentials);
            createJsonGenerator.close();
        } finally {
            fileOutputStream.close();
        }
    }

    public void delete(String str, Credential credential) {
        this.lock.lock();
        try {
            this.credentials.delete(str);
            save();
        } finally {
            this.lock.unlock();
        }
    }

    public boolean isSymbolicLink(File file2) {
        if (IS_WINDOWS) {
            return false;
        }
        if (file2.getParent() != null) {
            file2 = new File(file2.getParentFile().getCanonicalFile(), file2.getName());
        }
        return !file2.getCanonicalFile().equals(file2.getAbsoluteFile());
    }

    public boolean load(String str, Credential credential) {
        this.lock.lock();
        try {
            return this.credentials.load(str, credential);
        } finally {
            this.lock.unlock();
        }
    }

    public final void migrateTo(DataStore<StoredCredential> dataStore) {
        this.credentials.migrateTo(dataStore);
    }

    public void store(String str, Credential credential) {
        this.lock.lock();
        try {
            this.credentials.store(str, credential);
            save();
        } finally {
            this.lock.unlock();
        }
    }

    public final void migrateTo(FileDataStoreFactory fileDataStoreFactory) {
        migrateTo(StoredCredential.getDefaultDataStore(fileDataStoreFactory));
    }
}
