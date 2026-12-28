package p079d0;

import kotlin.Unit;
import p021ay.AbstractC0878d0;
import p042c2.InterfaceC1479w1;
import p134f0.C4459f;
import p134f0.C4460g;
import p134f0.C4462i;
import p135f1.AbstractC4518k;
import p517w1.C10902g;
import p517w1.EnumC10903h;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: d0.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3650i0 extends AbstractC4518k implements InterfaceC1479w1 {

    /* JADX INFO: renamed from: V1 */
    public C4459f f19664V1;

    /* JADX INFO: renamed from: Z */
    public C4462i f19665Z;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: v0 */
    public static final Object m10884v0(C3650i0 c3650i0, AbstractC9529c abstractC9529c) {
        C3641f0 c3641f0;
        C4459f c4459f;
        if (abstractC9529c instanceof C3641f0) {
            c3641f0 = (C3641f0) abstractC9529c;
            int i11 = c3641f0.f19623L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3641f0.f19623L = i11 - Integer.MIN_VALUE;
            } else {
                c3641f0 = new C3641f0(c3650i0, abstractC9529c);
            }
        } else {
            c3641f0 = new C3641f0(c3650i0, abstractC9529c);
        }
        Object obj = c3641f0.f19626s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3641f0.f19623L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            if (c3650i0.f19664V1 == null) {
                c4459f = new C4459f();
                C4462i c4462i = c3650i0.f19665Z;
                c3641f0.f19624e = c3650i0;
                c3641f0.f19625f = c4459f;
                c3641f0.f19623L = 1;
                if (c4462i.m11867a(c4459f, c3641f0) == enumC9174a) {
                    return enumC9174a;
                }
            }
            return Unit.f28134a;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C4459f c4459f2 = c3641f0.f19625f;
        C3650i0 c3650i1 = c3641f0.f19624e;
        AbstractC11267qe.m20542b(obj);
        c4459f = c4459f2;
        c3650i0 = c3650i1;
        c3650i0.f19664V1 = c4459f;
        return Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: w0 */
    public static final Object m10885w0(C3650i0 c3650i0, AbstractC9529c abstractC9529c) {
        C3644g0 c3644g0;
        if (abstractC9529c instanceof C3644g0) {
            c3644g0 = (C3644g0) abstractC9529c;
            int i11 = c3644g0.f19644H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3644g0.f19644H = i11 - Integer.MIN_VALUE;
            } else {
                c3644g0 = new C3644g0(c3650i0, abstractC9529c);
            }
        } else {
            c3644g0 = new C3644g0(c3650i0, abstractC9529c);
        }
        Object obj = c3644g0.f19646f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3644g0.f19644H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            C4459f c4459f = c3650i0.f19664V1;
            if (c4459f != null) {
                C4460g c4460g = new C4460g(c4459f);
                C4462i c4462i = c3650i0.f19665Z;
                c3644g0.f19645e = c3650i0;
                c3644g0.f19644H = 1;
                if (c4462i.m11867a(c4460g, c3644g0) == enumC9174a) {
                    return enumC9174a;
                }
            }
            return Unit.f28134a;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c3650i0 = c3644g0.f19645e;
        AbstractC11267qe.m20542b(obj);
        c3650i0.f19664V1 = null;
        return Unit.f28134a;
    }

    @Override // p042c2.InterfaceC1479w1
    /* JADX INFO: renamed from: c0 */
    public final void mo3092c0(C10902g c10902g, EnumC10903h enumC10903h, long j11) {
        if (enumC10903h == EnumC10903h.Main) {
            int i11 = c10902g.f43466b;
            if (i11 == 4) {
                AbstractC0878d0.m2345C(m11933j0(), null, null, new C3647h0(this, null, 0), 3);
            } else if (i11 == 5) {
                AbstractC0878d0.m2345C(m11933j0(), null, null, new C3647h0(this, null, 1), 3);
            }
        }
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: o0 */
    public final void mo3098o0() {
        m10886x0();
    }

    @Override // p042c2.InterfaceC1479w1
    /* JADX INFO: renamed from: r */
    public final void mo3099r() {
        m10886x0();
    }

    /* JADX INFO: renamed from: x0 */
    public final void m10886x0() {
        C4459f c4459f = this.f19664V1;
        if (c4459f != null) {
            this.f19665Z.m11868b(new C4460g(c4459f));
            this.f19664V1 = null;
        }
    }
}
