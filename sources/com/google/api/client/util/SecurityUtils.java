package com.google.api.client.util;

import java.io.InputStream;
import java.security.KeyFactory;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;

public final class SecurityUtils {
    private SecurityUtils() {
    }

    public static KeyStore getDefaultKeyStore() {
        return KeyStore.getInstance(KeyStore.getDefaultType());
    }

    public static KeyStore getJavaKeyStore() {
        return KeyStore.getInstance("JKS");
    }

    public static KeyStore getPkcs12KeyStore() {
        return KeyStore.getInstance("PKCS12");
    }

    public static PrivateKey getPrivateKey(KeyStore keyStore, String str, String str2) {
        return (PrivateKey) keyStore.getKey(str, str2.toCharArray());
    }

    public static KeyFactory getRsaKeyFactory() {
        return KeyFactory.getInstance("RSA");
    }

    public static Signature getSha1WithRsaSignatureAlgorithm() {
        return Signature.getInstance("SHA1withRSA");
    }

    public static Signature getSha256WithRsaSignatureAlgorithm() {
        return Signature.getInstance("SHA256withRSA");
    }

    public static CertificateFactory getX509CertificateFactory() {
        return CertificateFactory.getInstance("X.509");
    }

    public static void loadKeyStore(KeyStore keyStore, InputStream inputStream, String str) {
        try {
            keyStore.load(inputStream, str.toCharArray());
        } finally {
            inputStream.close();
        }
    }

    public static void loadKeyStoreFromCertificates(KeyStore keyStore, CertificateFactory certificateFactory, InputStream inputStream) {
        int i2 = 0;
        for (Certificate certificateEntry : certificateFactory.generateCertificates(inputStream)) {
            keyStore.setCertificateEntry(String.valueOf(i2), certificateEntry);
            i2++;
        }
    }

    public static PrivateKey loadPrivateKeyFromKeyStore(KeyStore keyStore, InputStream inputStream, String str, String str2, String str3) {
        loadKeyStore(keyStore, inputStream, str);
        return getPrivateKey(keyStore, str2, str3);
    }

    public static byte[] sign(Signature signature, PrivateKey privateKey, byte[] bArr) {
        signature.initSign(privateKey);
        signature.update(bArr);
        return signature.sign();
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.security.cert.X509Certificate verify(java.security.Signature r7, javax.net.ssl.X509TrustManager r8, java.util.List<java.lang.String> r9, byte[] r10, byte[] r11) {
        /*
            r0 = 0
            java.security.cert.CertificateFactory r1 = getX509CertificateFactory()     // Catch:{ CertificateException -> 0x004c }
            int r2 = r9.size()
            java.security.cert.X509Certificate[] r2 = new java.security.cert.X509Certificate[r2]
            java.util.Iterator r9 = r9.iterator()
            r3 = 0
            r4 = r3
        L_0x0011:
            boolean r5 = r9.hasNext()
            if (r5 == 0) goto L_0x0038
            java.lang.Object r5 = r9.next()
            java.lang.String r5 = (java.lang.String) r5
            byte[] r5 = com.google.api.client.util.Base64.decodeBase64((java.lang.String) r5)
            java.io.ByteArrayInputStream r6 = new java.io.ByteArrayInputStream
            r6.<init>(r5)
            java.security.cert.Certificate r5 = r1.generateCertificate(r6)     // Catch:{ CertificateException -> 0x0037 }
            boolean r6 = r5 instanceof java.security.cert.X509Certificate     // Catch:{ CertificateException -> 0x0037 }
            if (r6 != 0) goto L_0x002f
            return r0
        L_0x002f:
            int r6 = r4 + 1
            java.security.cert.X509Certificate r5 = (java.security.cert.X509Certificate) r5     // Catch:{ CertificateException -> 0x0037 }
            r2[r4] = r5     // Catch:{ CertificateException -> 0x0037 }
            r4 = r6
            goto L_0x0011
        L_0x0037:
            return r0
        L_0x0038:
            java.lang.String r9 = "RSA"
            r8.checkServerTrusted(r2, r9)     // Catch:{  }
            r8 = r2[r3]
            java.security.PublicKey r8 = r8.getPublicKey()
            boolean r7 = verify(r7, r8, r10, r11)
            if (r7 == 0) goto L_0x004c
            r7 = r2[r3]
            return r7
        L_0x004c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.api.client.util.SecurityUtils.verify(java.security.Signature, javax.net.ssl.X509TrustManager, java.util.List, byte[], byte[]):java.security.cert.X509Certificate");
    }

    public static boolean verify(Signature signature, PublicKey publicKey, byte[] bArr, byte[] bArr2) {
        signature.initVerify(publicKey);
        signature.update(bArr2);
        try {
            return signature.verify(bArr);
        } catch (SignatureException unused) {
            return false;
        }
    }
}
