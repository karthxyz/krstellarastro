package com.google.api.client.util.store;

import java.io.IOException;

public final class DataStoreUtils {
    private DataStoreUtils() {
    }

    public static String toString(DataStore<?> dataStore) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append('{');
            boolean z2 = true;
            for (String next : dataStore.keySet()) {
                if (z2) {
                    z2 = false;
                } else {
                    sb.append(", ");
                }
                sb.append(next);
                sb.append('=');
                sb.append(dataStore.get(next));
            }
            sb.append('}');
            return sb.toString();
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }
}
