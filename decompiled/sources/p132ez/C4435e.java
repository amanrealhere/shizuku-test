package p132ez;

import javax.net.ssl.SSLSocket;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: ez.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4435e implements InterfaceC4441k {
    @Override // p132ez.InterfaceC4441k
    /* JADX INFO: renamed from: a */
    public final boolean mo11863a(SSLSocket sSLSocket) {
        return AbstractC12172v.m21694o(sSLSocket.getClass().getName(), "com.google.android.gms.org.conscrypt.", false);
    }

    @Override // p132ez.InterfaceC4441k
    /* JADX INFO: renamed from: b */
    public final InterfaceC4443m mo11864b(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!superclass.getSimpleName().equals("OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        return new C4436f(superclass);
    }
}
