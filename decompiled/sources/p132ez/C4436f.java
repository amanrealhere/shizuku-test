package p132ez;

import dz.AbstractC4079b;
import dz.C4090m;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10085c7;
import p566xx.AbstractC12151a;

/* JADX INFO: renamed from: ez.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4436f implements InterfaceC4443m {

    /* JADX INFO: renamed from: f */
    public static final C4435e f21954f = new C4435e();

    /* JADX INFO: renamed from: a */
    public final Class f21955a;

    /* JADX INFO: renamed from: b */
    public final Method f21956b;

    /* JADX INFO: renamed from: c */
    public final Method f21957c;

    /* JADX INFO: renamed from: d */
    public final Method f21958d;

    /* JADX INFO: renamed from: e */
    public final Method f21959e;

    public C4436f(Class cls) throws NoSuchMethodException {
        this.f21955a = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        AbstractC6405j.m14277e(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f21956b = declaredMethod;
        this.f21957c = cls.getMethod("setHostname", String.class);
        this.f21958d = cls.getMethod("getAlpnSelectedProtocol", null);
        this.f21959e = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // p132ez.InterfaceC4443m
    /* JADX INFO: renamed from: a */
    public final boolean mo11858a(SSLSocket sSLSocket) {
        return this.f21955a.isInstance(sSLSocket);
    }

    @Override // p132ez.InterfaceC4443m
    /* JADX INFO: renamed from: b */
    public final boolean mo11859b() {
        int i11 = AbstractC4079b.f20969c;
        return false;
    }

    @Override // p132ez.InterfaceC4443m
    /* JADX INFO: renamed from: c */
    public final String mo11860c(SSLSocket sSLSocket) {
        if (this.f21955a.isInstance(sSLSocket)) {
            try {
                byte[] bArr = (byte[]) this.f21958d.invoke(sSLSocket, null);
                if (bArr != null) {
                    return new String(bArr, AbstractC12151a.f46090a);
                }
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            } catch (InvocationTargetException e11) {
                Throwable cause = e11.getCause();
                if (!(cause instanceof NullPointerException) || !AbstractC6405j.m14274b(((NullPointerException) cause).getMessage(), "ssl == null")) {
                    throw new AssertionError(e11);
                }
            }
        }
        return null;
    }

    @Override // p132ez.InterfaceC4443m
    /* JADX INFO: renamed from: d */
    public final void mo11861d(SSLSocket sSLSocket, String str, List protocols) {
        AbstractC6405j.m14278f(protocols, "protocols");
        if (this.f21955a.isInstance(sSLSocket)) {
            try {
                this.f21956b.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.f21957c.invoke(sSLSocket, str);
                }
                Method method = this.f21959e;
                C4090m c4090m = C4090m.f20986a;
                method.invoke(sSLSocket, AbstractC10085c7.m19336b(protocols));
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            } catch (InvocationTargetException e11) {
                throw new AssertionError(e11);
            }
        }
    }
}
