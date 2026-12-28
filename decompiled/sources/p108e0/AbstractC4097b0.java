package p108e0;

import androidx.lifecycle.C0548l0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import p042c2.AbstractC1450n;
import p042c2.InterfaceC1444l;
import p042c2.InterfaceC1479w1;
import p106dy.C4061j;
import p134f0.C4454a;
import p134f0.C4455b;
import p134f0.C4456c;
import p134f0.C4462i;
import p517w1.AbstractC10913r;
import p517w1.C10902g;
import p517w1.C10918w;
import p517w1.EnumC10903h;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: e0.b0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4097b0 extends AbstractC1450n implements InterfaceC1479w1, InterfaceC1444l {

    /* JADX INFO: renamed from: h2 */
    public EnumC4118i0 f21005h2;

    /* JADX INFO: renamed from: i2 */
    public AbstractC6406k f21006i2;

    /* JADX INFO: renamed from: j2 */
    public boolean f21007j2;

    /* JADX INFO: renamed from: k2 */
    public C4462i f21008k2;

    /* JADX INFO: renamed from: l2 */
    public C4061j f21009l2;

    /* JADX INFO: renamed from: m2 */
    public C4455b f21010m2;

    /* JADX INFO: renamed from: n2 */
    public boolean f21011n2;

    /* JADX INFO: renamed from: o2 */
    public C10918w f21012o2;

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC4097b0(Function1 function1, boolean z9, C4462i c4462i, EnumC4118i0 enumC4118i0) {
        this.f21005h2 = enumC4118i0;
        this.f21006i2 = (AbstractC6406k) function1;
        this.f21007j2 = z9;
        this.f21008k2 = c4462i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: A0 */
    public static final Object m11533A0(AbstractC4097b0 abstractC4097b0, C4144r c4144r, AbstractC9529c abstractC9529c) {
        C4160z c4160z;
        if (abstractC9529c instanceof C4160z) {
            c4160z = (C4160z) abstractC9529c;
            int i11 = c4160z.f21238L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4160z.f21238L = i11 - Integer.MIN_VALUE;
            } else {
                c4160z = new C4160z(abstractC4097b0, abstractC9529c);
            }
        } else {
            c4160z = new C4160z(abstractC4097b0, abstractC9529c);
        }
        Object obj = c4160z.f21241s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4160z.f21238L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            C4455b c4455b = abstractC4097b0.f21010m2;
            if (c4455b != null) {
                C4462i c4462i = abstractC4097b0.f21008k2;
                if (c4462i != null) {
                    C4456c c4456c = new C4456c(c4455b);
                    c4160z.f21239e = abstractC4097b0;
                    c4160z.f21240f = c4144r;
                    c4160z.f21238L = 1;
                    if (c4462i.m11867a(c4456c, c4160z) == enumC9174a) {
                        return enumC9174a;
                    }
                }
            }
            abstractC4097b0.mo11539E0(c4144r.f21162a);
            return Unit.f28134a;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c4144r = c4160z.f21240f;
        abstractC4097b0 = c4160z.f21239e;
        AbstractC11267qe.m20542b(obj);
        abstractC4097b0.f21010m2 = null;
        abstractC4097b0.mo11539E0(c4144r.f21162a);
        return Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: y0 */
    public static final Object m11534y0(AbstractC4097b0 abstractC4097b0, AbstractC9529c abstractC9529c) {
        C4156x c4156x;
        if (abstractC9529c instanceof C4156x) {
            c4156x = (C4156x) abstractC9529c;
            int i11 = c4156x.f21223H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4156x.f21223H = i11 - Integer.MIN_VALUE;
            } else {
                c4156x = new C4156x(abstractC4097b0, abstractC9529c);
            }
        } else {
            c4156x = new C4156x(abstractC4097b0, abstractC9529c);
        }
        Object obj = c4156x.f21225f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4156x.f21223H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            C4455b c4455b = abstractC4097b0.f21010m2;
            if (c4455b != null) {
                C4462i c4462i = abstractC4097b0.f21008k2;
                if (c4462i != null) {
                    C4454a c4454a = new C4454a(c4455b);
                    c4156x.f21224e = abstractC4097b0;
                    c4156x.f21223H = 1;
                    if (c4462i.m11867a(c4454a, c4156x) == enumC9174a) {
                        return enumC9174a;
                    }
                }
            }
            abstractC4097b0.mo11539E0(0L);
            return Unit.f28134a;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        abstractC4097b0 = c4156x.f21224e;
        AbstractC11267qe.m20542b(obj);
        abstractC4097b0.f21010m2 = null;
        abstractC4097b0.mo11539E0(0L);
        return Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: z0 */
    public static final Object m11535z0(AbstractC4097b0 abstractC4097b0, C4141q c4141q, AbstractC9529c abstractC9529c) {
        C4158y c4158y;
        C4462i c4462i;
        C4455b c4455b;
        AbstractC4097b0 abstractC4097b1;
        C4455b c4455b2;
        if (abstractC9529c instanceof C4158y) {
            c4158y = (C4158y) abstractC9529c;
            int i11 = c4158y.f21229M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4158y.f21229M = i11 - Integer.MIN_VALUE;
            } else {
                c4158y = new C4158y(abstractC4097b0, abstractC9529c);
            }
        } else {
            c4158y = new C4158y(abstractC4097b0, abstractC9529c);
        }
        Object obj = c4158y.f21227H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4158y.f21229M;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            C4455b c4455b3 = abstractC4097b0.f21010m2;
            if (c4455b3 != null && (c4462i = abstractC4097b0.f21008k2) != null) {
                C4454a c4454a = new C4454a(c4455b3);
                c4158y.f21230e = abstractC4097b0;
                c4158y.f21231f = c4141q;
                c4158y.f21229M = 1;
                if (c4462i.m11867a(c4454a, c4158y) != enumC9174a) {
                }
                return enumC9174a;
            }
            abstractC4097b0.f21010m2 = c4455b;
            abstractC4097b0.mo11538D0(c4141q.f21155a);
            return Unit.f28134a;
        }
        if (i12 == 1) {
            c4141q = c4158y.f21231f;
            abstractC4097b0 = c4158y.f21230e;
            AbstractC11267qe.m20542b(obj);
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4455b2 = c4158y.f21232s;
            c4141q = c4158y.f21231f;
            abstractC4097b1 = c4158y.f21230e;
            AbstractC11267qe.m20542b(obj);
        }
        c4455b = c4455b2;
        abstractC4097b0 = abstractC4097b1;
        abstractC4097b0.f21010m2 = c4455b;
        abstractC4097b0.mo11538D0(c4141q.f21155a);
        return Unit.f28134a;
        c4455b = new C4455b();
        C4462i c4462i2 = abstractC4097b0.f21008k2;
        if (c4462i2 != null) {
            c4158y.f21230e = abstractC4097b0;
            c4158y.f21231f = c4141q;
            c4158y.f21232s = c4455b;
            c4158y.f21229M = 2;
            if (c4462i2.m11867a(c4455b, c4158y) != enumC9174a) {
                abstractC4097b1 = abstractC4097b0;
                c4455b2 = c4455b;
                c4455b = c4455b2;
                abstractC4097b0 = abstractC4097b1;
            }
            return enumC9174a;
        }
        abstractC4097b0.f21010m2 = c4455b;
        abstractC4097b0.mo11538D0(c4141q.f21155a);
        return Unit.f28134a;
    }

    /* JADX INFO: renamed from: B0 */
    public final void m11536B0() {
        C4455b c4455b = this.f21010m2;
        if (c4455b != null) {
            C4462i c4462i = this.f21008k2;
            if (c4462i != null) {
                c4462i.m11868b(new C4454a(c4455b));
            }
            this.f21010m2 = null;
        }
    }

    /* JADX INFO: renamed from: C0 */
    public abstract Object mo11537C0(C4094a0 c4094a0, C4094a0 c4094a1);

    /* JADX INFO: renamed from: D0 */
    public abstract void mo11538D0(long j11);

    /* JADX INFO: renamed from: E0 */
    public abstract void mo11539E0(long j11);

    /* JADX INFO: renamed from: F0 */
    public abstract boolean mo11540F0();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: G0 */
    public final void m11541G0(Function1 function1, boolean z9, C4462i c4462i, EnumC4118i0 enumC4118i0, boolean z11) {
        C10918w c10918w;
        this.f21006i2 = (AbstractC6406k) function1;
        boolean z12 = true;
        if (this.f21007j2 != z9) {
            this.f21007j2 = z9;
            if (!z9) {
                m11536B0();
                C10918w c10918w2 = this.f21012o2;
                if (c10918w2 != null) {
                    m3265w0(c10918w2);
                }
                this.f21012o2 = null;
            }
            z11 = true;
        }
        if (!AbstractC6405j.m14274b(this.f21008k2, c4462i)) {
            m11536B0();
            this.f21008k2 = c4462i;
        }
        if (this.f21005h2 != enumC4118i0) {
            this.f21005h2 = enumC4118i0;
        } else {
            z12 = z11;
        }
        if (!z12 || (c10918w = this.f21012o2) == null) {
            return;
        }
        c10918w.m20308w0();
    }

    @Override // p042c2.InterfaceC1479w1
    /* JADX INFO: renamed from: c0 */
    public void mo3092c0(C10902g c10902g, EnumC10903h enumC10903h, long j11) {
        if (this.f21007j2 && this.f21012o2 == null) {
            C0548l0 c0548l0 = new C0548l0(this, (Continuation) null, 13);
            C10902g c10902g2 = AbstractC10913r.f43498a;
            C10918w c10918w = new C10918w(c0548l0, null, null);
            m3264v0(c10918w);
            this.f21012o2 = c10918w;
        }
        C10918w c10918w2 = this.f21012o2;
        if (c10918w2 != null) {
            c10918w2.mo3092c0(c10902g, enumC10903h, j11);
        }
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: o0 */
    public final void mo3098o0() {
        this.f21011n2 = false;
        m11536B0();
    }

    @Override // p042c2.InterfaceC1479w1
    /* JADX INFO: renamed from: r */
    public final void mo3099r() {
        C10918w c10918w = this.f21012o2;
        if (c10918w != null) {
            c10918w.mo3099r();
        }
    }
}
