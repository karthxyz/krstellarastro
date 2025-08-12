package com.google.api.client.http.javanet;

import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;

public class DefaultConnectionFactory implements ConnectionFactory {
    private final Proxy proxy;

    public DefaultConnectionFactory() {
        this((Proxy) null);
    }

    public HttpURLConnection openConnection(URL url) {
        Proxy proxy2 = this.proxy;
        return (HttpURLConnection) (proxy2 == null ? url.openConnection() : url.openConnection(proxy2));
    }

    public DefaultConnectionFactory(Proxy proxy2) {
        this.proxy = proxy2;
    }
}
