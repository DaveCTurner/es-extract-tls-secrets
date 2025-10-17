package co.elastic.apm.agent;

import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Field;
import java.security.Key;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.crypto.SecretKey;
import java.security.cert.X509Certificate;
import java.security.PrivateKey;
import javax.net.ssl.SSLSession;
import java.util.Base64;

import java.util.Date;
import java.text.SimpleDateFormat;

public class ExtractTlsSecretsShim {

    private static final String NL = System.getProperty("line.separator");
    public static String secretsFileName;

    public static synchronized void write(String... secrets) throws IOException {
        Writer out = new FileWriter(secretsFileName, true);
        for (String secret : secrets) {
            out.write(secret);
            out.write(NL);
        }
        out.close();
    }
    
    public static synchronized void writePrivateKey(String privateKey) throws IOException {
        Writer out = new FileWriter(secretsFileName+".key", true);
        out.write("-----BEGIN PRIVATE KEY-----\n");
        out.write(privateKey);
        out.write(NL);
        out.write("-----END PRIVATE KEY-----");
        out.write(NL);
        out.close();
    }
    
    public static synchronized void writeCert(String cert) throws IOException {
        Writer out = new FileWriter(secretsFileName+".crt", true);
        out.write("-----BEGIN CERTIFICATE-----\n");
        out.write(cert);
        out.write(NL);
        out.write("-----END CERTIFICATE-----\n");
        out.close();
    }
}
