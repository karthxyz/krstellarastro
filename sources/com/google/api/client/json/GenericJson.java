package com.google.api.client.json;

import com.google.api.client.util.GenericData;
import com.google.api.client.util.Throwables;
import java.io.IOException;

public class GenericJson extends GenericData implements Cloneable {
    private JsonFactory jsonFactory;

    public GenericJson clone() {
        return (GenericJson) super.clone();
    }

    public final JsonFactory getFactory() {
        return this.jsonFactory;
    }

    public GenericJson set(String str, Object obj) {
        return (GenericJson) super.set(str, obj);
    }

    public final void setFactory(JsonFactory jsonFactory2) {
        this.jsonFactory = jsonFactory2;
    }

    public String toPrettyString() {
        JsonFactory jsonFactory2 = this.jsonFactory;
        return jsonFactory2 != null ? jsonFactory2.toPrettyString(this) : super.toString();
    }

    public String toString() {
        JsonFactory jsonFactory2 = this.jsonFactory;
        if (jsonFactory2 == null) {
            return super.toString();
        }
        try {
            return jsonFactory2.toString(this);
        } catch (IOException e2) {
            throw Throwables.propagate(e2);
        }
    }
}
