package p251jx;

import java.io.ByteArrayInputStream;
import java.lang.reflect.Type;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import lv.AbstractC6917j2;
import lv.C6879a0;
import lv.C6891d0;
import mu.AbstractC7329l;
import p021ay.C0875c0;
import p202hx.C5500k;
import p271kx.InterfaceC6456p;
import p295lx.AbstractC7022x;
import p432rv.C9218p0;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p488uv.AbstractC10437h;
import p488uv.C10435g;
import p511vw.AbstractC10813b;
import p511vw.InterfaceC10848y;

/* JADX INFO: renamed from: jx.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C6222o implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27601a;

    /* JADX INFO: renamed from: b */
    public final Object f27602b;

    /* JADX INFO: renamed from: c */
    public final Object f27603c;

    /* JADX INFO: renamed from: d */
    public final Object f27604d;

    public /* synthetic */ C6222o(Object obj, Object obj2, Object obj3, int i11) {
        this.f27601a = i11;
        this.f27602b = obj;
        this.f27603c = obj2;
        this.f27604d = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f27601a) {
            case 0:
                return ((AbstractC10813b) ((InterfaceC10848y) this.f27602b)).m20151b((ByteArrayInputStream) this.f27603c, ((C5500k) ((AbstractC6224q) this.f27604d).f27616b.f25308a).f25296p);
            case 1:
                AbstractC7022x abstractC7022x = (AbstractC7022x) this.f27602b;
                C6879a0 c6879a0 = (C6879a0) this.f27603c;
                C6891d0 c6891d0 = (C6891d0) this.f27604d;
                InterfaceC9203i interfaceC9203iMo13435f = abstractC7022x.mo15168i0().mo13435f();
                if (!(interfaceC9203iMo13435f instanceof InterfaceC9196f)) {
                    throw new C0875c0("Supertype not a class: " + interfaceC9203iMo13435f);
                }
                Class clsM15094j = AbstractC6917j2.m15094j((InterfaceC9196f) interfaceC9203iMo13435f);
                if (clsM15094j == null) {
                    throw new C0875c0("Unsupported superclass of " + c6879a0 + ": " + interfaceC9203iMo13435f);
                }
                Class cls = c6891d0.f29900b;
                if (AbstractC6405j.m14274b(cls.getSuperclass(), clsM15094j)) {
                    Type genericSuperclass = cls.getGenericSuperclass();
                    AbstractC6405j.m14275c(genericSuperclass);
                    return genericSuperclass;
                }
                Class<?>[] interfaces = cls.getInterfaces();
                AbstractC6405j.m14277e(interfaces, "getInterfaces(...)");
                int iM15667A = AbstractC7329l.m15667A(clsM15094j, interfaces);
                if (iM15667A >= 0) {
                    Type type = cls.getGenericInterfaces()[iM15667A];
                    AbstractC6405j.m14275c(type);
                    return type;
                }
                throw new C0875c0("No superclass of " + c6879a0 + " in Java reflection for " + interfaceC9203iMo13435f);
            default:
                return new C10435g((AbstractC10437h) this.f27604d, (InterfaceC6456p) this.f27602b, (C9218p0) this.f27603c);
        }
    }

    public C6222o(AbstractC10437h abstractC10437h, InterfaceC6456p interfaceC6456p, C9218p0 c9218p0) {
        this.f27601a = 2;
        this.f27604d = abstractC10437h;
        this.f27602b = interfaceC6456p;
        this.f27603c = c9218p0;
    }
}
