package dz;

import android.util.Log;
import com.samsung.android.sdk.scs.p071ai.downloader.ModelDownloader;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.AbstractC6405j;
import p132ez.AbstractC4433c;
import p132ez.C4434d;
import p204hz.C5539a;
import p204hz.C5540b;
import p474u9.AbstractC10085c7;
import p513vy.C10852a0;
import p522w9.AbstractC10952a2;

/* JADX INFO: renamed from: dz.m */
/* JADX INFO: loaded from: classes2.dex */
public class C4090m {

    /* JADX INFO: renamed from: a */
    public static volatile C4090m f20986a;

    /* JADX INFO: renamed from: b */
    public static final Logger f20987b;

    /* JADX WARN: Code duplicated, block: B:23:0x006c A[PHI: r0
      0x006c: PHI (r0v37 dz.m) = (r0v15 dz.m), (r0v17 dz.m), (r0v27 dz.m), (r0v31 dz.m), (r0v35 dz.m), (r0v46 dz.m) binds: [B:52:0x00da, B:64:0x014e, B:46:0x00cc, B:38:0x00ac, B:30:0x008c, B:21:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x008f  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:40:0x00af  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:64:0x014e  */
    static {
        C4090m c4090m;
        String jvmVersion;
        C4090m c4086i = null;
        if (AbstractC10085c7.m19337c()) {
            for (Map.Entry entry : AbstractC4433c.f21952b.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                Logger logger = Logger.getLogger(str);
                if (AbstractC4433c.f21951a.add(logger)) {
                    logger.setUseParentHandlers(false);
                    logger.setLevel(Log.isLoggable(str2, 3) ? Level.FINE : Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING);
                    logger.addHandler(C4434d.f21953a);
                }
            }
            c4090m = C4078a.f20967d ? new C4078a() : null;
            if (c4090m == null) {
                int i11 = AbstractC4079b.f20969c;
                AbstractC6405j.m14275c(null);
            } else {
                c4086i = c4090m;
            }
        } else if ("Conscrypt".equals(Security.getProviders()[0].getName())) {
            c4090m = C4084g.f20973d ? new C4084g() : null;
            if (c4090m != null) {
                c4086i = c4090m;
            } else if (!"BC".equals(Security.getProviders()[0].getName())) {
                if (C4081d.f20970d) {
                    c4090m = new C4081d();
                } else {
                    c4090m = null;
                }
                if (c4090m != null) {
                    c4086i = c4090m;
                } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                    if (C4089l.f20984d) {
                        c4090m = new C4089l();
                    } else {
                        c4090m = null;
                    }
                    if (c4090m != null) {
                        c4086i = c4090m;
                    } else {
                        if (C4087j.f20983c) {
                            c4090m = new C4087j();
                        } else {
                            c4090m = null;
                        }
                        if (c4090m != null) {
                            c4086i = c4090m;
                        } else {
                            jvmVersion = System.getProperty("java.specification.version", ModelDownloader.MODEL_FEATURE_UNKNOWN);
                            AbstractC6405j.m14277e(jvmVersion, "jvmVersion");
                            if (Integer.parseInt(jvmVersion) < 9) {
                                Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                Class<?> clientProviderClass = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                Class<?> serverProviderClass = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                Method putMethod = cls.getMethod("put", SSLSocket.class, cls2);
                                Method getMethod = cls.getMethod("get", SSLSocket.class);
                                Method removeMethod = cls.getMethod("remove", SSLSocket.class);
                                AbstractC6405j.m14277e(putMethod, "putMethod");
                                AbstractC6405j.m14277e(getMethod, "getMethod");
                                AbstractC6405j.m14277e(removeMethod, "removeMethod");
                                AbstractC6405j.m14277e(clientProviderClass, "clientProviderClass");
                                AbstractC6405j.m14277e(serverProviderClass, "serverProviderClass");
                                c4086i = new C4086i(putMethod, getMethod, removeMethod, clientProviderClass, serverProviderClass);
                            }
                            if (c4086i == null) {
                                c4090m = new C4090m();
                                c4086i = c4090m;
                            }
                        }
                    }
                } else {
                    if (C4087j.f20983c) {
                        c4090m = new C4087j();
                    } else {
                        c4090m = null;
                    }
                    if (c4090m != null) {
                        c4086i = c4090m;
                    } else {
                        jvmVersion = System.getProperty("java.specification.version", ModelDownloader.MODEL_FEATURE_UNKNOWN);
                        AbstractC6405j.m14277e(jvmVersion, "jvmVersion");
                        if (Integer.parseInt(jvmVersion) < 9) {
                            Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls4 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                            Class<?> clientProviderClass2 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                            Class<?> serverProviderClass2 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                            Method putMethod2 = cls3.getMethod("put", SSLSocket.class, cls4);
                            Method getMethod2 = cls3.getMethod("get", SSLSocket.class);
                            Method removeMethod2 = cls3.getMethod("remove", SSLSocket.class);
                            AbstractC6405j.m14277e(putMethod2, "putMethod");
                            AbstractC6405j.m14277e(getMethod2, "getMethod");
                            AbstractC6405j.m14277e(removeMethod2, "removeMethod");
                            AbstractC6405j.m14277e(clientProviderClass2, "clientProviderClass");
                            AbstractC6405j.m14277e(serverProviderClass2, "serverProviderClass");
                            c4086i = new C4086i(putMethod2, getMethod2, removeMethod2, clientProviderClass2, serverProviderClass2);
                        }
                        if (c4086i == null) {
                            c4090m = new C4090m();
                            c4086i = c4090m;
                        }
                    }
                }
            } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                if (C4087j.f20983c) {
                    c4090m = new C4087j();
                } else {
                    c4090m = null;
                }
                if (c4090m != null) {
                    c4086i = c4090m;
                } else {
                    jvmVersion = System.getProperty("java.specification.version", ModelDownloader.MODEL_FEATURE_UNKNOWN);
                    AbstractC6405j.m14277e(jvmVersion, "jvmVersion");
                    if (Integer.parseInt(jvmVersion) < 9) {
                        Class<?> cls5 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                        Class<?> cls6 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                        Class<?> clientProviderClass3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                        Class<?> serverProviderClass3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                        Method putMethod3 = cls5.getMethod("put", SSLSocket.class, cls6);
                        Method getMethod3 = cls5.getMethod("get", SSLSocket.class);
                        Method removeMethod3 = cls5.getMethod("remove", SSLSocket.class);
                        AbstractC6405j.m14277e(putMethod3, "putMethod");
                        AbstractC6405j.m14277e(getMethod3, "getMethod");
                        AbstractC6405j.m14277e(removeMethod3, "removeMethod");
                        AbstractC6405j.m14277e(clientProviderClass3, "clientProviderClass");
                        AbstractC6405j.m14277e(serverProviderClass3, "serverProviderClass");
                        c4086i = new C4086i(putMethod3, getMethod3, removeMethod3, clientProviderClass3, serverProviderClass3);
                    }
                    if (c4086i == null) {
                        c4090m = new C4090m();
                        c4086i = c4090m;
                    }
                }
            } else {
                if (C4089l.f20984d) {
                    c4090m = new C4089l();
                } else {
                    c4090m = null;
                }
                if (c4090m != null) {
                    c4086i = c4090m;
                } else {
                    if (C4087j.f20983c) {
                        c4090m = new C4087j();
                    } else {
                        c4090m = null;
                    }
                    if (c4090m != null) {
                        c4086i = c4090m;
                    } else {
                        jvmVersion = System.getProperty("java.specification.version", ModelDownloader.MODEL_FEATURE_UNKNOWN);
                        AbstractC6405j.m14277e(jvmVersion, "jvmVersion");
                        if (Integer.parseInt(jvmVersion) < 9) {
                            Class<?> cls7 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls8 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                            Class<?> clientProviderClass4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                            Class<?> serverProviderClass4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                            Method putMethod4 = cls7.getMethod("put", SSLSocket.class, cls8);
                            Method getMethod4 = cls7.getMethod("get", SSLSocket.class);
                            Method removeMethod4 = cls7.getMethod("remove", SSLSocket.class);
                            AbstractC6405j.m14277e(putMethod4, "putMethod");
                            AbstractC6405j.m14277e(getMethod4, "getMethod");
                            AbstractC6405j.m14277e(removeMethod4, "removeMethod");
                            AbstractC6405j.m14277e(clientProviderClass4, "clientProviderClass");
                            AbstractC6405j.m14277e(serverProviderClass4, "serverProviderClass");
                            c4086i = new C4086i(putMethod4, getMethod4, removeMethod4, clientProviderClass4, serverProviderClass4);
                        }
                        if (c4086i == null) {
                            c4090m = new C4090m();
                            c4086i = c4090m;
                        }
                    }
                }
            }
        } else if (!"BC".equals(Security.getProviders()[0].getName())) {
            if (C4081d.f20970d) {
                c4090m = new C4081d();
            } else {
                c4090m = null;
            }
            if (c4090m != null) {
                c4086i = c4090m;
            } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                if (C4087j.f20983c) {
                    c4090m = new C4087j();
                } else {
                    c4090m = null;
                }
                if (c4090m != null) {
                    c4086i = c4090m;
                } else {
                    jvmVersion = System.getProperty("java.specification.version", ModelDownloader.MODEL_FEATURE_UNKNOWN);
                    AbstractC6405j.m14277e(jvmVersion, "jvmVersion");
                    if (Integer.parseInt(jvmVersion) < 9) {
                        Class<?> cls9 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                        Class<?> cls10 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                        Class<?> clientProviderClass5 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                        Class<?> serverProviderClass5 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                        Method putMethod5 = cls9.getMethod("put", SSLSocket.class, cls10);
                        Method getMethod5 = cls9.getMethod("get", SSLSocket.class);
                        Method removeMethod5 = cls9.getMethod("remove", SSLSocket.class);
                        AbstractC6405j.m14277e(putMethod5, "putMethod");
                        AbstractC6405j.m14277e(getMethod5, "getMethod");
                        AbstractC6405j.m14277e(removeMethod5, "removeMethod");
                        AbstractC6405j.m14277e(clientProviderClass5, "clientProviderClass");
                        AbstractC6405j.m14277e(serverProviderClass5, "serverProviderClass");
                        c4086i = new C4086i(putMethod5, getMethod5, removeMethod5, clientProviderClass5, serverProviderClass5);
                    }
                    if (c4086i == null) {
                        c4090m = new C4090m();
                        c4086i = c4090m;
                    }
                }
            } else {
                if (C4089l.f20984d) {
                    c4090m = new C4089l();
                } else {
                    c4090m = null;
                }
                if (c4090m != null) {
                    c4086i = c4090m;
                } else {
                    if (C4087j.f20983c) {
                        c4090m = new C4087j();
                    } else {
                        c4090m = null;
                    }
                    if (c4090m != null) {
                        c4086i = c4090m;
                    } else {
                        jvmVersion = System.getProperty("java.specification.version", ModelDownloader.MODEL_FEATURE_UNKNOWN);
                        AbstractC6405j.m14277e(jvmVersion, "jvmVersion");
                        if (Integer.parseInt(jvmVersion) < 9) {
                            Class<?> cls11 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls12 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                            Class<?> clientProviderClass6 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                            Class<?> serverProviderClass6 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                            Method putMethod6 = cls11.getMethod("put", SSLSocket.class, cls12);
                            Method getMethod6 = cls11.getMethod("get", SSLSocket.class);
                            Method removeMethod6 = cls11.getMethod("remove", SSLSocket.class);
                            AbstractC6405j.m14277e(putMethod6, "putMethod");
                            AbstractC6405j.m14277e(getMethod6, "getMethod");
                            AbstractC6405j.m14277e(removeMethod6, "removeMethod");
                            AbstractC6405j.m14277e(clientProviderClass6, "clientProviderClass");
                            AbstractC6405j.m14277e(serverProviderClass6, "serverProviderClass");
                            c4086i = new C4086i(putMethod6, getMethod6, removeMethod6, clientProviderClass6, serverProviderClass6);
                        }
                        if (c4086i == null) {
                            c4090m = new C4090m();
                            c4086i = c4090m;
                        }
                    }
                }
            }
        } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
            if (C4087j.f20983c) {
                c4090m = new C4087j();
            } else {
                c4090m = null;
            }
            if (c4090m != null) {
                c4086i = c4090m;
            } else {
                jvmVersion = System.getProperty("java.specification.version", ModelDownloader.MODEL_FEATURE_UNKNOWN);
                try {
                    AbstractC6405j.m14277e(jvmVersion, "jvmVersion");
                    if (Integer.parseInt(jvmVersion) < 9) {
                        try {
                            Class<?> cls13 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls14 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                            Class<?> clientProviderClass7 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                            Class<?> serverProviderClass7 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                            Method putMethod7 = cls13.getMethod("put", SSLSocket.class, cls14);
                            Method getMethod7 = cls13.getMethod("get", SSLSocket.class);
                            Method removeMethod7 = cls13.getMethod("remove", SSLSocket.class);
                            AbstractC6405j.m14277e(putMethod7, "putMethod");
                            AbstractC6405j.m14277e(getMethod7, "getMethod");
                            AbstractC6405j.m14277e(removeMethod7, "removeMethod");
                            AbstractC6405j.m14277e(clientProviderClass7, "clientProviderClass");
                            AbstractC6405j.m14277e(serverProviderClass7, "serverProviderClass");
                            c4086i = new C4086i(putMethod7, getMethod7, removeMethod7, clientProviderClass7, serverProviderClass7);
                        } catch (ClassNotFoundException | NoSuchMethodException unused) {
                        }
                    }
                } catch (NumberFormatException unused2) {
                }
                if (c4086i == null) {
                    c4090m = new C4090m();
                    c4086i = c4090m;
                }
            }
        } else {
            if (C4089l.f20984d) {
                c4090m = new C4089l();
            } else {
                c4090m = null;
            }
            if (c4090m != null) {
                c4086i = c4090m;
            } else {
                if (C4087j.f20983c) {
                    c4090m = new C4087j();
                } else {
                    c4090m = null;
                }
                if (c4090m != null) {
                    c4086i = c4090m;
                } else {
                    jvmVersion = System.getProperty("java.specification.version", ModelDownloader.MODEL_FEATURE_UNKNOWN);
                    AbstractC6405j.m14277e(jvmVersion, "jvmVersion");
                    if (Integer.parseInt(jvmVersion) < 9) {
                        Class<?> cls15 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                        Class<?> cls16 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                        Class<?> clientProviderClass8 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                        Class<?> serverProviderClass8 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                        Method putMethod8 = cls15.getMethod("put", SSLSocket.class, cls16);
                        Method getMethod8 = cls15.getMethod("get", SSLSocket.class);
                        Method removeMethod8 = cls15.getMethod("remove", SSLSocket.class);
                        AbstractC6405j.m14277e(putMethod8, "putMethod");
                        AbstractC6405j.m14277e(getMethod8, "getMethod");
                        AbstractC6405j.m14277e(removeMethod8, "removeMethod");
                        AbstractC6405j.m14277e(clientProviderClass8, "clientProviderClass");
                        AbstractC6405j.m14277e(serverProviderClass8, "serverProviderClass");
                        c4086i = new C4086i(putMethod8, getMethod8, removeMethod8, clientProviderClass8, serverProviderClass8);
                    }
                    if (c4086i == null) {
                        c4090m = new C4090m();
                        c4086i = c4090m;
                    }
                }
            }
        }
        f20986a = c4086i;
        f20987b = Logger.getLogger(C10852a0.class.getName());
    }

    /* JADX INFO: renamed from: g */
    public static void m11530g(int i11, String message, Throwable th2) {
        AbstractC6405j.m14278f(message, "message");
        f20987b.log(i11 == 5 ? Level.WARNING : Level.INFO, message, th2);
    }

    /* JADX INFO: renamed from: a */
    public void mo11528a(SSLSocket sSLSocket) {
    }

    /* JADX INFO: renamed from: b */
    public AbstractC10952a2 mo11519b(X509TrustManager x509TrustManager) {
        return new C5539a(m11531c(x509TrustManager));
    }

    /* JADX INFO: renamed from: c */
    public C5540b m11531c(X509TrustManager x509TrustManager) {
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        AbstractC6405j.m14277e(acceptedIssuers, "trustManager.acceptedIssuers");
        return new C5540b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    /* JADX INFO: renamed from: d */
    public void mo11520d(SSLSocket sSLSocket, String str, List protocols) {
        AbstractC6405j.m14278f(protocols, "protocols");
    }

    /* JADX INFO: renamed from: e */
    public String mo11521e(SSLSocket sSLSocket) {
        return null;
    }

    /* JADX INFO: renamed from: f */
    public boolean mo11522f(String hostname) {
        AbstractC6405j.m14278f(hostname, "hostname");
        return true;
    }

    /* JADX INFO: renamed from: h */
    public SSLContext mo11524h() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        AbstractC6405j.m14277e(sSLContext, "getInstance(\"TLS\")");
        return sSLContext;
    }

    /* JADX INFO: renamed from: i */
    public SSLSocketFactory mo11527i(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContextMo11524h = mo11524h();
            sSLContextMo11524h.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = sSLContextMo11524h.getSocketFactory();
            AbstractC6405j.m14277e(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e2) {
            throw new AssertionError("No System TLS: " + e2, e2);
        }
    }

    /* JADX INFO: renamed from: j */
    public X509TrustManager mo11525j() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        AbstractC6405j.m14275c(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                AbstractC6405j.m14276d(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                return (X509TrustManager) trustManager;
            }
        }
        String string = Arrays.toString(trustManagers);
        AbstractC6405j.m14277e(string, "toString(this)");
        throw new IllegalStateException("Unexpected default trust managers: ".concat(string).toString());
    }

    public final String toString() {
        return getClass().getSimpleName();
    }
}
