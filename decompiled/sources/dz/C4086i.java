package dz;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p513vy.EnumC10856c0;

/* JADX INFO: renamed from: dz.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C4086i extends C4090m {

    /* JADX INFO: renamed from: c */
    public final Method f20978c;

    /* JADX INFO: renamed from: d */
    public final Method f20979d;

    /* JADX INFO: renamed from: e */
    public final Method f20980e;

    /* JADX INFO: renamed from: f */
    public final Class f20981f;

    /* JADX INFO: renamed from: g */
    public final Class f20982g;

    public C4086i(Method method, Method method2, Method method3, Class cls, Class cls2) {
        this.f20978c = method;
        this.f20979d = method2;
        this.f20980e = method3;
        this.f20981f = cls;
        this.f20982g = cls2;
    }

    @Override // dz.C4090m
    /* JADX INFO: renamed from: a */
    public final void mo11528a(SSLSocket sSLSocket) {
        try {
            this.f20980e.invoke(null, sSLSocket);
        } catch (IllegalAccessException e2) {
            throw new AssertionError("failed to remove ALPN", e2);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to remove ALPN", e11);
        }
    }

    @Override // dz.C4090m
    /* JADX INFO: renamed from: d */
    public final void mo11520d(SSLSocket sSLSocket, String str, List protocols) {
        AbstractC6405j.m14278f(protocols, "protocols");
        ArrayList arrayList = new ArrayList();
        for (Object obj : protocols) {
            if (((EnumC10856c0) obj) != EnumC10856c0.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((EnumC10856c0) it.next()).toString());
        }
        try {
            this.f20978c.invoke(null, sSLSocket, Proxy.newProxyInstance(C4090m.class.getClassLoader(), new Class[]{this.f20981f, this.f20982g}, new C4085h(arrayList2)));
        } catch (IllegalAccessException e2) {
            throw new AssertionError("failed to set ALPN", e2);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to set ALPN", e11);
        }
    }

    @Override // dz.C4090m
    /* JADX INFO: renamed from: e */
    public final String mo11521e(SSLSocket sSLSocket) {
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.f20979d.invoke(null, sSLSocket));
            AbstractC6405j.m14276d(invocationHandler, "null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
            C4085h c4085h = (C4085h) invocationHandler;
            boolean z9 = c4085h.f20976h;
            if (!z9 && c4085h.f20977i == null) {
                C4090m.m11530g(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", null);
                return null;
            }
            if (z9) {
                return null;
            }
            return c4085h.f20977i;
        } catch (IllegalAccessException e2) {
            throw new AssertionError("failed to get ALPN selected protocol", e2);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to get ALPN selected protocol", e11);
        }
    }
}
