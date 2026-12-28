package p040c0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import p450t0.C9619a1;
import p450t0.C9629d;
import p450t0.C9664o0;
import p494v2.C10644e;
import p522w9.AbstractC11346v1;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: c0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1271d {

    /* JADX INFO: renamed from: a */
    public final C1304t0 f5269a;

    /* JADX INFO: renamed from: b */
    public final Object f5270b;

    /* JADX INFO: renamed from: c */
    public final C1291n f5271c;

    /* JADX INFO: renamed from: d */
    public final C9619a1 f5272d;

    /* JADX INFO: renamed from: e */
    public final C9619a1 f5273e;

    /* JADX INFO: renamed from: f */
    public final C1280h0 f5274f;

    /* JADX INFO: renamed from: g */
    public final AbstractC1301s f5275g;

    /* JADX INFO: renamed from: h */
    public final AbstractC1301s f5276h;

    /* JADX INFO: renamed from: i */
    public final AbstractC1301s f5277i;

    /* JADX INFO: renamed from: j */
    public final AbstractC1301s f5278j;

    public C1271d(Object obj, C1304t0 c1304t0, Object obj2) {
        this.f5269a = c1304t0;
        this.f5270b = obj2;
        C1291n c1291n = new C1291n(c1304t0, obj, null, 60);
        this.f5271c = c1291n;
        Boolean bool = Boolean.FALSE;
        C9664o0 c9664o0 = C9664o0.f39924f;
        this.f5272d = C9629d.m18748F(bool, c9664o0);
        this.f5273e = C9629d.m18748F(obj, c9664o0);
        this.f5274f = new C1280h0();
        new C1286k0(obj2, 1500.0f);
        AbstractC1301s abstractC1301s = c1291n.f5334c;
        boolean z9 = abstractC1301s instanceof C1293o;
        AbstractC1301s abstractC1301s2 = z9 ? AbstractC1273e.f5287e : abstractC1301s instanceof C1295p ? AbstractC1273e.f5288f : abstractC1301s instanceof C1297q ? AbstractC1273e.f5289g : AbstractC1273e.f5290h;
        this.f5275g = abstractC1301s2;
        AbstractC1301s abstractC1301s3 = z9 ? AbstractC1273e.f5283a : abstractC1301s instanceof C1295p ? AbstractC1273e.f5284b : abstractC1301s instanceof C1297q ? AbstractC1273e.f5285c : AbstractC1273e.f5286d;
        this.f5276h = abstractC1301s3;
        this.f5277i = abstractC1301s2;
        this.f5278j = abstractC1301s3;
    }

    /* JADX INFO: renamed from: a */
    public static final Object m2998a(C1271d c1271d, Object obj) {
        C1304t0 c1304t0 = c1271d.f5269a;
        AbstractC1301s abstractC1301s = c1271d.f5278j;
        AbstractC1301s abstractC1301s2 = c1271d.f5277i;
        if (!AbstractC6405j.m14274b(abstractC1301s2, c1271d.f5275g) || !AbstractC6405j.m14274b(abstractC1301s, c1271d.f5276h)) {
            AbstractC1301s abstractC1301s3 = (AbstractC1301s) c1304t0.f5393a.invoke(obj);
            int iMo3024b = abstractC1301s3.mo3024b();
            boolean z9 = false;
            for (int i11 = 0; i11 < iMo3024b; i11++) {
                if (abstractC1301s3.mo3023a(i11) < abstractC1301s2.mo3023a(i11) || abstractC1301s3.mo3023a(i11) > abstractC1301s.mo3023a(i11)) {
                    abstractC1301s3.mo3027e(AbstractC11346v1.m20595b(abstractC1301s3.mo3023a(i11), abstractC1301s2.mo3023a(i11), abstractC1301s.mo3023a(i11)), i11);
                    z9 = true;
                }
            }
            if (z9) {
                return c1304t0.f5394b.invoke(abstractC1301s3);
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public static final void m2999b(C1271d c1271d) {
        C1291n c1291n = c1271d.f5271c;
        c1291n.f5334c.mo3026d();
        c1291n.f5335d = Long.MIN_VALUE;
        c1271d.f5272d.setValue(Boolean.FALSE);
    }

    /* JADX INFO: renamed from: c */
    public static Object m3000c(C1271d c1271d, Object obj, InterfaceC1289m interfaceC1289m, Continuation continuation) {
        Object objInvoke = c1271d.f5269a.f5394b.invoke(c1271d.f5271c.f5334c);
        Object objM3001d = c1271d.m3001d();
        C1304t0 c1304t0 = c1271d.f5269a;
        return C1280h0.m3014a(c1271d.f5274f, new C1267b(c1271d, objInvoke, new C1300r0(interfaceC1289m, c1304t0, objM3001d, obj, (AbstractC1301s) c1304t0.f5393a.invoke(objInvoke)), c1271d.f5271c.f5335d, null), continuation);
    }

    /* JADX INFO: renamed from: d */
    public final Object m3001d() {
        return this.f5271c.f5333b.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final Object m3002e(C10644e c10644e, AbstractC9534h abstractC9534h) {
        Object objM3014a = C1280h0.m3014a(this.f5274f, new C1269c(this, c10644e, null), abstractC9534h);
        return objM3014a == EnumC9174a.COROUTINE_SUSPENDED ? objM3014a : Unit.f28134a;
    }

    public /* synthetic */ C1271d(Object obj, C1304t0 c1304t0, Float f11, int i11) {
        this(obj, c1304t0, (i11 & 4) != 0 ? null : f11);
    }
}
