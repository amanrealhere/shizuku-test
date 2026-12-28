package io.grpc.okhttp.internal;

import java.lang.reflect.InvocationTargetException;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Security;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import p004a3.C0076d;
import p227iz.C5906g;

/* JADX INFO: renamed from: io.grpc.okhttp.internal.k */
/* JADX INFO: loaded from: classes2.dex */
public class C5705k {

    /* JADX INFO: renamed from: b */
    public static final Logger f25882b;

    /* JADX INFO: renamed from: c */
    public static final String[] f25883c;

    /* JADX INFO: renamed from: d */
    public static final C5705k f25884d;

    /* JADX INFO: renamed from: a */
    public final Provider f25885a;

    static {
        Object obj;
        Provider provider;
        Provider provider2;
        C5705k c5705k;
        EnumC5704j enumC5704j;
        Logger logger = Logger.getLogger(C5705k.class.getName());
        f25882b = logger;
        f25883c = new String[]{"com.google.android.gms.org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLProvider", "org.apache.harmony.xnet.provider.jsse.OpenSSLProvider", "com.google.android.libraries.stitch.sslguard.SslGuardProvider"};
        Provider[] providers = Security.getProviders();
        int length = providers.length;
        int i11 = 0;
        loop0: while (true) {
            obj = null;
            if (i11 >= length) {
                provider = null;
                break;
            }
            Provider provider3 = providers[i11];
            for (String str : f25883c) {
                if (str.equals(provider3.getClass().getName())) {
                    logger.log(Level.FINE, "Found registered provider {0}", str);
                    provider = provider3;
                    break loop0;
                }
            }
            i11++;
        }
        if (provider != null) {
            int i12 = 23;
            C0076d c0076d = new C0076d(obj, "setUseSessionTickets", new Class[]{Boolean.TYPE}, i12);
            C0076d c0076d2 = new C0076d(obj, "setHostname", new Class[]{String.class}, i12);
            C0076d c0076d3 = new C0076d(byte[].class, "getAlpnSelectedProtocol", new Class[0], i12);
            C0076d c0076d4 = new C0076d(obj, "setAlpnProtocols", new Class[]{byte[].class}, i12);
            try {
                Class<?> cls = Class.forName("android.net.TrafficStats");
                cls.getMethod("tagSocket", Socket.class);
                cls.getMethod("untagSocket", Socket.class);
            } catch (ClassNotFoundException | NoSuchMethodException unused) {
            }
            if (provider.getName().equals("GmsCore_OpenSSL") || provider.getName().equals("Conscrypt") || provider.getName().equals("Ssl_Guard")) {
                enumC5704j = EnumC5704j.ALPN_AND_NPN;
            } else {
                try {
                    C5705k.class.getClassLoader().loadClass("android.net.Network");
                    enumC5704j = EnumC5704j.ALPN_AND_NPN;
                } catch (ClassNotFoundException e2) {
                    logger.log(Level.FINE, "Can't find class", (Throwable) e2);
                    try {
                        C5705k.class.getClassLoader().loadClass("android.app.ActivityOptions");
                        enumC5704j = EnumC5704j.NPN;
                    } catch (ClassNotFoundException e11) {
                        logger.log(Level.FINE, "Can't find class", (Throwable) e11);
                        enumC5704j = EnumC5704j.NONE;
                    }
                }
            }
            c5705k = new C5701g(c0076d, c0076d2, c0076d3, c0076d4, provider, enumC5704j);
        } else {
            try {
                Provider provider4 = SSLContext.getDefault().getProvider();
                try {
                    try {
                        SSLContext sSLContext = SSLContext.getInstance("TLS", provider4);
                        sSLContext.init(null, null, null);
                        SSLEngine.class.getMethod("getApplicationProtocol", null).invoke(sSLContext.createSSLEngine(), null);
                        c5705k = new C5702h(provider4, SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", null));
                    } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                        provider2 = provider4;
                        c5705k = new C5705k(provider2);
                    }
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException unused3) {
                    Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN");
                    try {
                        c5705k = new C5701g(cls2.getMethod("put", SSLSocket.class, Class.forName("org.eclipse.jetty.alpn.ALPN$Provider")), cls2.getMethod("get", SSLSocket.class), cls2.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"), provider4);
                    } catch (ClassNotFoundException | NoSuchMethodException unused4) {
                        provider2 = provider4;
                        c5705k = new C5705k(provider2);
                    }
                }
            } catch (NoSuchAlgorithmException e12) {
                throw new RuntimeException(e12);
            }
        }
        f25884d = c5705k;
    }

    public C5705k(Provider provider) {
        this.f25885a = provider;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m13250b(List list) {
        C5906g c5906g = new C5906g();
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            EnumC5706l enumC5706l = (EnumC5706l) list.get(i11);
            if (enumC5706l != EnumC5706l.HTTP_1_0) {
                c5906g.m13524a0(enumC5706l.toString().length());
                c5906g.m13537k0(enumC5706l.toString());
            }
        }
        return c5906g.mo13514N(c5906g.f26512b);
    }

    /* JADX INFO: renamed from: a */
    public void mo13246a(SSLSocket sSLSocket) {
    }

    /* JADX INFO: renamed from: c */
    public void mo13247c(SSLSocket sSLSocket, String str, List list) {
    }

    /* JADX INFO: renamed from: d */
    public String mo13248d(SSLSocket sSLSocket) {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public EnumC5704j mo13249e() {
        return EnumC5704j.NONE;
    }
}
