package p108e0;

import androidx.compose.foundation.gestures.AbstractC0287a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C6414s;
import p008a7.C0154r0;
import p023b0.C0960d;
import p042c2.AbstractC1426f;
import p079d0.EnumC3670s0;
import p079d0.InterfaceC3684z0;
import p274l1.C6518c;
import p306m8.C7238b;
import p493v1.C10638e;
import p494v2.C10653n;
import p522w9.AbstractC11247pd;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: e0.d1 */
/* JADX INFO: loaded from: classes.dex */
public final class C4104d1 {

    /* JADX INFO: renamed from: a */
    public InterfaceC4157x0 f21025a;

    /* JADX INFO: renamed from: b */
    public InterfaceC3684z0 f21026b;

    /* JADX INFO: renamed from: c */
    public C4129m f21027c;

    /* JADX INFO: renamed from: d */
    public EnumC4118i0 f21028d;

    /* JADX INFO: renamed from: e */
    public boolean f21029e;

    /* JADX INFO: renamed from: f */
    public C7238b f21030f;

    /* JADX INFO: renamed from: g */
    public int f21031g = 1;

    /* JADX INFO: renamed from: h */
    public InterfaceC4130m0 f21032h = AbstractC0287a.f1264a;

    /* JADX INFO: renamed from: i */
    public final C4098b1 f21033i = new C4098b1(this);

    /* JADX INFO: renamed from: j */
    public final C0960d f21034j = new C0960d(15, this);

    public C4104d1(InterfaceC4157x0 interfaceC4157x0, InterfaceC3684z0 interfaceC3684z0, C4129m c4129m, EnumC4118i0 enumC4118i0, boolean z9, C7238b c7238b) {
        this.f21025a = interfaceC4157x0;
        this.f21026b = interfaceC3684z0;
        this.f21027c = c4129m;
        this.f21028d = enumC4118i0;
        this.f21029e = z9;
        this.f21030f = c7238b;
    }

    /* JADX INFO: renamed from: a */
    public static final long m11545a(C4104d1 c4104d1, InterfaceC4130m0 interfaceC4130m0, long j11, int i11) {
        C10638e c10638e = (C10638e) c4104d1.f21030f.f30697b;
        C10638e c10638e2 = null;
        C10638e c10638e3 = (c10638e == null || !c10638e.f22173Y) ? null : (C10638e) AbstractC1426f.m3126k(c10638e);
        long jM19957z0 = c10638e3 != null ? c10638e3.m19957z0(i11, j11) : 0L;
        long jM14525g = C6518c.m14525g(j11, jM19957z0);
        long jM11548d = c4104d1.m11548d(c4104d1.m11551g(interfaceC4130m0.mo11559a(c4104d1.m11550f(c4104d1.m11548d(C6518c.m14519a(c4104d1.f21028d == EnumC4118i0.Horizontal ? 1 : 2, jM14525g))))));
        long jM14525g2 = C6518c.m14525g(jM14525g, jM11548d);
        C10638e c10638e4 = (C10638e) c4104d1.f21030f.f30697b;
        if (c10638e4 != null && c10638e4.f22173Y) {
            c10638e2 = (C10638e) AbstractC1426f.m3126k(c10638e4);
        }
        C10638e c10638e5 = c10638e2;
        return C6518c.m14526h(C6518c.m14526h(jM19957z0, jM11548d), c10638e5 != null ? c10638e5.m19955x0(i11, jM11548d, jM14525g2) : 0L);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m11546b(long j11, AbstractC9529c abstractC9529c) {
        C4159y0 c4159y0;
        C6414s c6414s;
        if (abstractC9529c instanceof C4159y0) {
            c4159y0 = (C4159y0) abstractC9529c;
            int i11 = c4159y0.f21233H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4159y0.f21233H = i11 - Integer.MIN_VALUE;
            } else {
                c4159y0 = new C4159y0(this, abstractC9529c);
            }
        } else {
            c4159y0 = new C4159y0(this, abstractC9529c);
        }
        Object obj = c4159y0.f21235f;
        Object obj2 = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4159y0.f21233H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            C6414s c6414s2 = new C6414s();
            c6414s2.f28154a = j11;
            EnumC3670s0 enumC3670s0 = EnumC3670s0.Default;
            Function2 c4095a1 = new C4095a1(this, c6414s2, j11, null);
            c4159y0.f21234e = c6414s2;
            c4159y0.f21233H = 1;
            if (m11549e(enumC3670s0, c4095a1, c4159y0) == obj2) {
                return obj2;
            }
            c6414s = c6414s2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6414s = c4159y0.f21234e;
            AbstractC11267qe.m20542b(obj);
        }
        return new C10653n(c6414s.f28154a);
    }

    /* JADX INFO: renamed from: c */
    public final float m11547c(float f11) {
        return this.f21029e ? f11 * (-1) : f11;
    }

    /* JADX INFO: renamed from: d */
    public final long m11548d(long j11) {
        return this.f21029e ? C6518c.m14527i(j11, -1.0f) : j11;
    }

    /* JADX INFO: renamed from: e */
    public final Object m11549e(EnumC3670s0 enumC3670s0, Function2 function2, AbstractC9529c abstractC9529c) {
        Object objMo10866f = this.f21025a.mo10866f(enumC3670s0, new C0154r0(this, function2, (Continuation) null), abstractC9529c);
        return objMo10866f == EnumC9174a.COROUTINE_SUSPENDED ? objMo10866f : Unit.f28134a;
    }

    /* JADX INFO: renamed from: f */
    public final float m11550f(long j11) {
        return this.f21028d == EnumC4118i0.Horizontal ? C6518c.m14522d(j11) : C6518c.m14523e(j11);
    }

    /* JADX INFO: renamed from: g */
    public final long m11551g(float f11) {
        if (f11 == 0.0f) {
            return 0L;
        }
        return this.f21028d == EnumC4118i0.Horizontal ? AbstractC11247pd.m20526a(f11, 0.0f) : AbstractC11247pd.m20526a(0.0f, f11);
    }
}
