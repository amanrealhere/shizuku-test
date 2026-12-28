package lv;

import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p224iv.InterfaceC5850n;
import p432rv.InterfaceC9212m0;
import p432rv.InterfaceC9227u;
import p489uw.C10473f;
import p522w9.AbstractC11189mc;
import p522w9.AbstractC11395xe;
import p533ww.C11539k;
import p564xv.AbstractC12109d;
import p566xx.C12163m;
import p578y9.AbstractC12577pc;

/* JADX INFO: renamed from: lv.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6886c implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29890a;

    /* JADX INFO: renamed from: b */
    public static final C6886c f29884b = new C6886c(0);

    /* JADX INFO: renamed from: c */
    public static final C6886c f29885c = new C6886c(1);

    /* JADX INFO: renamed from: d */
    public static final C6886c f29886d = new C6886c(2);

    /* JADX INFO: renamed from: e */
    public static final C6886c f29887e = new C6886c(3);

    /* JADX INFO: renamed from: f */
    public static final C6886c f29888f = new C6886c(4);

    /* JADX INFO: renamed from: s */
    public static final C6886c f29889s = new C6886c(5);

    /* JADX INFO: renamed from: H */
    public static final C6886c f29876H = new C6886c(6);

    /* JADX INFO: renamed from: L */
    public static final C6886c f29877L = new C6886c(7);

    /* JADX INFO: renamed from: M */
    public static final C6886c f29878M = new C6886c(8);

    /* JADX INFO: renamed from: Q */
    public static final C6886c f29879Q = new C6886c(9);

    /* JADX INFO: renamed from: X */
    public static final C6886c f29881X = new C6886c(10);

    /* JADX INFO: renamed from: Y */
    public static final C6886c f29882Y = new C6886c(11);

    /* JADX INFO: renamed from: Z */
    public static final C6886c f29883Z = new C6886c(12);

    /* JADX INFO: renamed from: V1 */
    public static final C6886c f29880V1 = new C6886c(13);

    public /* synthetic */ C6886c(int i11) {
        this.f29890a = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f29890a;
        C7339v c7339v = C7339v.f30921a;
        switch (i11) {
            case 0:
                Class it = (Class) obj;
                C6894e c6894e = AbstractC6890d.f29895a;
                AbstractC6405j.m14278f(it, "it");
                return new C6891d0(it);
            case 1:
                Class it2 = (Class) obj;
                C6894e c6894e2 = AbstractC6890d.f29895a;
                AbstractC6405j.m14278f(it2, "it");
                return new C6959x0(it2);
            case 2:
                Class it3 = (Class) obj;
                C6894e c6894e3 = AbstractC6890d.f29895a;
                AbstractC6405j.m14278f(it3, "it");
                return AbstractC11189mc.m20488a(AbstractC6890d.m15059a(it3), c7339v, false, c7339v);
            case 3:
                Class it4 = (Class) obj;
                C6894e c6894e4 = AbstractC6890d.f29895a;
                AbstractC6405j.m14278f(it4, "it");
                return AbstractC11189mc.m20488a(AbstractC6890d.m15059a(it4), c7339v, true, c7339v);
            case 4:
                C6894e c6894e5 = AbstractC6890d.f29895a;
                AbstractC6405j.m14278f((Class) obj, "it");
                return new ConcurrentHashMap();
            case 5:
                Class<?> returnType = ((Method) obj).getReturnType();
                AbstractC6405j.m14277e(returnType, "getReturnType(...)");
                return AbstractC12109d.m21543b(returnType);
            case 6:
                Class cls = (Class) obj;
                AbstractC6405j.m14275c(cls);
                return AbstractC12109d.m21543b(cls);
            case 7:
                InterfaceC9212m0 descriptor = (InterfaceC9212m0) obj;
                C12163m c12163m = AbstractC6911i0.f29922a;
                AbstractC6405j.m14278f(descriptor, "descriptor");
                return C11539k.f44597e.m20797w(descriptor) + " | " + AbstractC6909h2.m15073b(descriptor).mo15106a();
            case 8:
                InterfaceC9227u descriptor2 = (InterfaceC9227u) obj;
                C12163m c12163m2 = AbstractC6911i0.f29922a;
                AbstractC6405j.m14278f(descriptor2, "descriptor");
                return C11539k.f44597e.m20797w(descriptor2) + " | " + AbstractC6909h2.m15074c(descriptor2).mo15075a();
            case 9:
                InterfaceC5850n parameter = (InterfaceC5850n) obj;
                AbstractC6405j.m14278f(parameter, "parameter");
                StringBuilder sb2 = new StringBuilder();
                C6880a1 c6880a1 = (C6880a1) parameter;
                String name = c6880a1.getName();
                if (name == null) {
                    name = "_";
                }
                sb2.append(name);
                sb2.append(": ");
                sb2.append(c6880a1.m15054g());
                return sb2.toString();
            case 10:
                InterfaceC5850n it5 = (InterfaceC5850n) obj;
                AbstractC6405j.m14278f(it5, "it");
                return AbstractC11395xe.m20665d(((C6880a1) it5).m15054g());
            case 11:
                InterfaceC5850n it6 = (InterfaceC5850n) obj;
                AbstractC6405j.m14278f(it6, "it");
                return AbstractC11395xe.m20665d(((C6880a1) it6).m15054g());
            case 12:
                C10473f it7 = (C10473f) obj;
                AbstractC6405j.m14278f(it7, "it");
                return AbstractC12577pc.m22093a(it7);
            default:
                Class cls2 = (Class) obj;
                AbstractC6405j.m14275c(cls2);
                return AbstractC12109d.m21543b(cls2);
        }
    }
}
