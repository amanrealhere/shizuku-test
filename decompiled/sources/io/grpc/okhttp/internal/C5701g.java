package io.grpc.okhttp.internal;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.security.Provider;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import javax.net.ssl.SSLSocket;
import p004a3.C0076d;

/* JADX INFO: renamed from: io.grpc.okhttp.internal.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5701g extends C5705k {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f25871e = 0;

    /* JADX INFO: renamed from: f */
    public final Object f25872f;

    /* JADX INFO: renamed from: g */
    public final Object f25873g;

    /* JADX INFO: renamed from: h */
    public final Object f25874h;

    /* JADX INFO: renamed from: i */
    public final Object f25875i;

    /* JADX INFO: renamed from: j */
    public final Serializable f25876j;

    public C5701g(C0076d c0076d, C0076d c0076d2, C0076d c0076d3, C0076d c0076d4, Provider provider, EnumC5704j enumC5704j) {
        super(provider);
        this.f25872f = c0076d;
        this.f25873g = c0076d2;
        this.f25874h = c0076d3;
        this.f25875i = c0076d4;
        this.f25876j = enumC5704j;
    }

    @Override // io.grpc.okhttp.internal.C5705k
    /* JADX INFO: renamed from: a */
    public void mo13246a(SSLSocket sSLSocket) {
        switch (this.f25871e) {
            case 1:
                try {
                    ((Method) this.f25874h).invoke(null, sSLSocket);
                    return;
                } catch (IllegalAccessException unused) {
                    throw new AssertionError();
                } catch (InvocationTargetException e2) {
                    C5705k.f25882b.log(Level.FINE, "Failed to remove SSLSocket from Jetty ALPN", (Throwable) e2);
                    return;
                }
            default:
                return;
        }
    }

    @Override // io.grpc.okhttp.internal.C5705k
    /* JADX INFO: renamed from: c */
    public final void mo13247c(SSLSocket sSLSocket, String str, List list) {
        switch (this.f25871e) {
            case 0:
                C0076d c0076d = (C0076d) this.f25875i;
                if (str != null) {
                    ((C0076d) this.f25872f).m225t(sSLSocket, Boolean.TRUE);
                    ((C0076d) this.f25873g).m225t(sSLSocket, str);
                }
                if (c0076d.m223q(sSLSocket.getClass()) != null) {
                    c0076d.m226u(sSLSocket, C5705k.m13250b(list));
                    return;
                }
                return;
            default:
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    EnumC5706l enumC5706l = (EnumC5706l) list.get(i11);
                    if (enumC5706l != EnumC5706l.HTTP_1_0) {
                        arrayList.add(enumC5706l.toString());
                    }
                }
                try {
                    ((Method) this.f25872f).invoke(null, sSLSocket, Proxy.newProxyInstance(C5705k.class.getClassLoader(), new Class[]{(Class) this.f25875i, (Class) this.f25876j}, new C5703i(arrayList)));
                    return;
                } catch (IllegalAccessException e2) {
                    throw new AssertionError(e2);
                } catch (InvocationTargetException e11) {
                    throw new AssertionError(e11);
                }
        }
    }

    @Override // io.grpc.okhttp.internal.C5705k
    /* JADX INFO: renamed from: d */
    public final String mo13248d(SSLSocket sSLSocket) {
        byte[] bArr;
        switch (this.f25871e) {
            case 0:
                C0076d c0076d = (C0076d) this.f25874h;
                if (c0076d.m223q(sSLSocket.getClass()) == null || (bArr = (byte[]) c0076d.m226u(sSLSocket, new Object[0])) == null) {
                    return null;
                }
                return new String(bArr, AbstractC5708n.f25887b);
            default:
                try {
                    C5703i c5703i = (C5703i) Proxy.getInvocationHandler(((Method) this.f25873g).invoke(null, sSLSocket));
                    boolean z9 = c5703i.f25880h;
                    if (!z9 && c5703i.f25881i == null) {
                        C5705k.f25882b.log(Level.INFO, "ALPN callback dropped: SPDY and HTTP/2 are disabled. Is alpn-boot on the boot class path?");
                        return null;
                    }
                    if (z9) {
                        return null;
                    }
                    return c5703i.f25881i;
                } catch (IllegalAccessException unused) {
                    throw new AssertionError();
                } catch (InvocationTargetException unused2) {
                    throw new AssertionError();
                }
        }
    }

    @Override // io.grpc.okhttp.internal.C5705k
    /* JADX INFO: renamed from: e */
    public final EnumC5704j mo13249e() {
        switch (this.f25871e) {
            case 0:
                return (EnumC5704j) this.f25876j;
            default:
                return EnumC5704j.ALPN_AND_NPN;
        }
    }

    public C5701g(Method method, Method method2, Method method3, Class cls, Class cls2, Provider provider) {
        super(provider);
        this.f25872f = method;
        this.f25873g = method2;
        this.f25874h = method3;
        this.f25875i = cls;
        this.f25876j = cls2;
    }
}
