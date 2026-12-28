package sr;

import ec.AbstractC4224c;
import ec.C4222a;
import io.grpc.okhttp.internal.AbstractC5708n;
import io.grpc.okhttp.internal.C5705k;
import io.grpc.okhttp.internal.EnumC5704j;
import io.grpc.okhttp.internal.EnumC5706l;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import p004a3.C0076d;

/* JADX INFO: renamed from: sr.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C9501s extends C9502t {

    /* JADX INFO: renamed from: d */
    public static final C0076d f39078d;

    /* JADX INFO: renamed from: e */
    public static final C0076d f39079e;

    /* JADX INFO: renamed from: f */
    public static final C0076d f39080f;

    /* JADX INFO: renamed from: g */
    public static final C0076d f39081g;

    /* JADX INFO: renamed from: h */
    public static final C0076d f39082h;

    /* JADX INFO: renamed from: i */
    public static final C0076d f39083i;

    /* JADX INFO: renamed from: j */
    public static final Method f39084j;

    /* JADX INFO: renamed from: k */
    public static final Method f39085k;

    /* JADX INFO: renamed from: l */
    public static final Method f39086l;

    /* JADX INFO: renamed from: m */
    public static final Method f39087m;

    /* JADX INFO: renamed from: n */
    public static final Method f39088n;

    /* JADX INFO: renamed from: o */
    public static final Method f39089o;

    /* JADX INFO: renamed from: p */
    public static final Constructor f39090p;

    static {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Method method6;
        Logger logger = C9502t.f39091b;
        Class cls = Boolean.TYPE;
        Constructor<?> constructor = null;
        int i11 = 23;
        f39078d = new C0076d(constructor, "setUseSessionTickets", new Class[]{cls}, i11);
        f39079e = new C0076d(constructor, "setHostname", new Class[]{String.class}, i11);
        Class<byte[]> cls2 = byte[].class;
        f39080f = new C0076d(cls2, "getAlpnSelectedProtocol", new Class[0], i11);
        f39081g = new C0076d(constructor, "setAlpnProtocols", new Class[]{byte[].class}, i11);
        f39082h = new C0076d(cls2, "getNpnSelectedProtocol", new Class[0], i11);
        f39083i = new C0076d(constructor, "setNpnProtocols", new Class[]{byte[].class}, i11);
        try {
            method = SSLParameters.class.getMethod("setApplicationProtocols", String[].class);
            try {
                method2 = SSLParameters.class.getMethod("getApplicationProtocols", null);
                try {
                    method3 = SSLSocket.class.getMethod("getApplicationProtocol", null);
                    try {
                        Class<?> cls3 = Class.forName("android.net.ssl.SSLSockets");
                        method4 = cls3.getMethod("isSupportedSocket", SSLSocket.class);
                        try {
                            method5 = cls3.getMethod("setUseSessionTickets", SSLSocket.class, cls);
                        } catch (ClassNotFoundException e2) {
                            e = e2;
                            logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                            method5 = null;
                        } catch (NoSuchMethodException e11) {
                            e = e11;
                            logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                            method5 = null;
                        }
                    } catch (ClassNotFoundException e12) {
                        e = e12;
                        method4 = null;
                    } catch (NoSuchMethodException e13) {
                        e = e13;
                        method4 = null;
                    }
                } catch (ClassNotFoundException e14) {
                    e = e14;
                    method3 = null;
                    method4 = method3;
                    logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                    method5 = null;
                    f39086l = method;
                    f39087m = method2;
                    f39088n = method3;
                    f39084j = method4;
                    f39085k = method5;
                    method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                    try {
                        constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                    } catch (ClassNotFoundException e15) {
                        e = e15;
                        logger.log(Level.FINER, "Failed to find Android 7.0+ APIs", (Throwable) e);
                    } catch (NoSuchMethodException e16) {
                        e = e16;
                        logger.log(Level.FINER, "Failed to find Android 7.0+ APIs", (Throwable) e);
                    }
                    f39089o = method6;
                    f39090p = constructor;
                } catch (NoSuchMethodException e17) {
                    e = e17;
                    method3 = null;
                    method4 = method3;
                    logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                    method5 = null;
                    f39086l = method;
                    f39087m = method2;
                    f39088n = method3;
                    f39084j = method4;
                    f39085k = method5;
                    method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                    constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                    f39089o = method6;
                    f39090p = constructor;
                }
            } catch (ClassNotFoundException e18) {
                e = e18;
                method2 = null;
                method3 = method2;
                method4 = method3;
                logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                method5 = null;
                f39086l = method;
                f39087m = method2;
                f39088n = method3;
                f39084j = method4;
                f39085k = method5;
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                f39089o = method6;
                f39090p = constructor;
            } catch (NoSuchMethodException e19) {
                e = e19;
                method2 = null;
                method3 = method2;
                method4 = method3;
                logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", (Throwable) e);
                method5 = null;
                f39086l = method;
                f39087m = method2;
                f39088n = method3;
                f39084j = method4;
                f39085k = method5;
                method6 = SSLParameters.class.getMethod("setServerNames", List.class);
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                f39089o = method6;
                f39090p = constructor;
            }
        } catch (ClassNotFoundException e21) {
            e = e21;
            method = null;
            method2 = null;
        } catch (NoSuchMethodException e22) {
            e = e22;
            method = null;
            method2 = null;
        }
        f39086l = method;
        f39087m = method2;
        f39088n = method3;
        f39084j = method4;
        f39085k = method5;
        try {
            method6 = SSLParameters.class.getMethod("setServerNames", List.class);
            constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
        } catch (ClassNotFoundException e23) {
            e = e23;
            method6 = null;
        } catch (NoSuchMethodException e24) {
            e = e24;
            method6 = null;
        }
        f39089o = method6;
        f39090p = constructor;
    }

    @Override // sr.C9502t
    /* JADX INFO: renamed from: a */
    public final void mo18661a(SSLSocket sSLSocket, String str, List list) {
        Constructor constructor;
        Method method;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((EnumC5706l) it.next()).toString());
        }
        boolean z9 = false;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        if (str != null) {
            try {
                try {
                    if (C9502t.m18664c(str)) {
                        Method method2 = f39084j;
                        if (method2 == null || !((Boolean) method2.invoke(null, sSLSocket)).booleanValue()) {
                            f39078d.m225t(sSLSocket, Boolean.TRUE);
                        } else {
                            f39085k.invoke(null, sSLSocket, Boolean.TRUE);
                        }
                        Method method3 = f39089o;
                        if (method3 == null || (constructor = f39090p) == null || AbstractC4224c.m11693b(C4222a.m11690a(str).f21347a, null) != null) {
                            f39079e.m225t(sSLSocket, str);
                        } else {
                            method3.invoke(sSLParameters, Collections.singletonList(constructor.newInstance(str)));
                        }
                    }
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException(e2);
                }
            } catch (IllegalAccessException e11) {
                throw new RuntimeException(e11);
            } catch (InstantiationException e12) {
                throw new RuntimeException(e12);
            }
        }
        Method method4 = f39088n;
        if (method4 != null) {
            try {
                method4.invoke(sSLSocket, null);
                f39086l.invoke(sSLParameters, strArr);
                z9 = true;
            } catch (InvocationTargetException e13) {
                if (!(e13.getTargetException() instanceof UnsupportedOperationException)) {
                    throw e13;
                }
                C9502t.f39091b.log(Level.FINER, "setApplicationProtocol unsupported, will try old methods");
            }
        }
        sSLSocket.setSSLParameters(sSLParameters);
        if (z9 && (method = f39087m) != null && Arrays.equals(strArr, (String[]) method.invoke(sSLSocket.getSSLParameters(), null))) {
            return;
        }
        Object[] objArr = {C5705k.m13250b(list)};
        C5705k c5705k = this.f39093a;
        if (c5705k.mo13249e() == EnumC5704j.ALPN_AND_NPN) {
            f39081g.m226u(sSLSocket, objArr);
        }
        if (c5705k.mo13249e() == EnumC5704j.NONE) {
            throw new RuntimeException("We can not do TLS handshake on this Android version, please install the Google Play Services Dynamic Security Provider to use TLS");
        }
        f39083i.m226u(sSLSocket, objArr);
    }

    @Override // sr.C9502t
    /* JADX INFO: renamed from: b */
    public final String mo18662b(SSLSocket sSLSocket) {
        Logger logger = C9502t.f39091b;
        Method method = f39088n;
        if (method != null) {
            try {
                return (String) method.invoke(sSLSocket, null);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException(e2);
            } catch (InvocationTargetException e11) {
                if (!(e11.getTargetException() instanceof UnsupportedOperationException)) {
                    throw new RuntimeException(e11);
                }
                logger.log(Level.FINER, "Socket unsupported for getApplicationProtocol, will try old methods");
            }
        }
        C5705k c5705k = this.f39093a;
        if (c5705k.mo13249e() == EnumC5704j.ALPN_AND_NPN) {
            try {
                byte[] bArr = (byte[]) f39080f.m226u(sSLSocket, new Object[0]);
                if (bArr != null) {
                    return new String(bArr, AbstractC5708n.f25887b);
                }
            } catch (Exception e12) {
                logger.log(Level.FINE, "Failed calling getAlpnSelectedProtocol()", (Throwable) e12);
            }
        }
        if (c5705k.mo13249e() != EnumC5704j.NONE) {
            try {
                byte[] bArr2 = (byte[]) f39082h.m226u(sSLSocket, new Object[0]);
                if (bArr2 != null) {
                    return new String(bArr2, AbstractC5708n.f25887b);
                }
            } catch (Exception e13) {
                logger.log(Level.FINE, "Failed calling getNpnSelectedProtocol()", (Throwable) e13);
            }
        }
        return null;
    }

    @Override // sr.C9502t
    /* JADX INFO: renamed from: d */
    public final String mo18663d(SSLSocket sSLSocket, String str, List list) {
        String strMo18662b = mo18662b(sSLSocket);
        return strMo18662b == null ? super.mo18663d(sSLSocket, str, list) : strMo18662b;
    }
}
