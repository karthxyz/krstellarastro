package com.google.api.client.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;

public class IOUtils {
    /* JADX INFO: finally extract failed */
    public static long computeLength(StreamingContent streamingContent) {
        ByteCountingOutputStream byteCountingOutputStream = new ByteCountingOutputStream();
        try {
            streamingContent.writeTo(byteCountingOutputStream);
            byteCountingOutputStream.close();
            return byteCountingOutputStream.count;
        } catch (Throwable th) {
            byteCountingOutputStream.close();
            throw th;
        }
    }

    public static void copy(InputStream inputStream, OutputStream outputStream) {
        copy(inputStream, outputStream, true);
    }

    public static <S extends Serializable> S deserialize(InputStream inputStream) {
        try {
            S s2 = (Serializable) new ObjectInputStream(inputStream).readObject();
            inputStream.close();
            return s2;
        } catch (ClassNotFoundException e2) {
            IOException iOException = new IOException("Failed to deserialize object");
            iOException.initCause(e2);
            throw iOException;
        } catch (Throwable th) {
            inputStream.close();
            throw th;
        }
    }

    public static boolean isSymbolicLink(File file) {
        try {
            Class<?> cls = Class.forName("java.nio.file.Files");
            Class<?> cls2 = Class.forName("java.nio.file.Path");
            Object invoke = File.class.getMethod("toPath", (Class[]) null).invoke(file, (Object[]) null);
            return ((Boolean) cls.getMethod("isSymbolicLink", new Class[]{cls2}).invoke((Object) null, new Object[]{invoke})).booleanValue();
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            Throwables.propagateIfPossible(cause, IOException.class);
            throw new RuntimeException(cause);
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException unused) {
            if (File.separatorChar == '\\') {
                return false;
            }
            if (file.getParent() != null) {
                file = new File(file.getParentFile().getCanonicalFile(), file.getName());
            }
            return !file.getCanonicalFile().equals(file.getAbsoluteFile());
        }
    }

    public static void serialize(Object obj, OutputStream outputStream) {
        try {
            new ObjectOutputStream(outputStream).writeObject(obj);
        } finally {
            outputStream.close();
        }
    }

    public static void copy(InputStream inputStream, OutputStream outputStream, boolean z2) {
        try {
            ByteStreams.copy(inputStream, outputStream);
        } finally {
            if (z2) {
                inputStream.close();
            }
        }
    }

    public static <S extends Serializable> S deserialize(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return deserialize((InputStream) new ByteArrayInputStream(bArr));
    }

    public static byte[] serialize(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        serialize(obj, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }
}
