package p493v1;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;
import p003a2.C0069z0;
import p027b4.C0998f;
import p042c2.AbstractC1426f;
import p042c2.InterfaceC1415b2;
import p108e0.C4104d1;
import p135f1.AbstractC4518k;
import p274l1.C6518c;
import p306m8.C7238b;
import p494v2.C10653n;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: v1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C10638e extends AbstractC4518k implements InterfaceC1415b2 {

    /* JADX INFO: renamed from: V1 */
    public final C7238b f42505V1;

    /* JADX INFO: renamed from: Z */
    public final C0998f f42506Z;

    /* JADX INFO: renamed from: h2 */
    public final String f42507h2 = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";

    public C10638e(C0998f c0998f, C7238b c7238b) {
        this.f42506Z = c0998f;
        this.f42505V1 = c7238b;
    }

    @Override // p042c2.InterfaceC1415b2
    /* JADX INFO: renamed from: g */
    public final Object mo3081g() {
        return this.f42507h2;
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: n0 */
    public final void mo3097n0() {
        C7238b c7238b = this.f42505V1;
        c7238b.f30697b = this;
        c7238b.f30698c = new C0069z0(29, this);
        c7238b.f30699d = m11933j0();
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: o0 */
    public final void mo3098o0() {
        C7238b c7238b = this.f42505V1;
        if (((C10638e) c7238b.f30697b) == this) {
            c7238b.f30697b = null;
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final CoroutineScope m19953v0() {
        C10638e c10638e = this.f22173Y ? (C10638e) AbstractC1426f.m3126k(this) : null;
        if (c10638e != null) {
            return c10638e.m19953v0();
        }
        CoroutineScope coroutineScope = (CoroutineScope) this.f42505V1.f30699d;
        if (coroutineScope != null) {
            return coroutineScope;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: w0 */
    public final Object m19954w0(long j11, long j12, AbstractC9529c abstractC9529c) {
        C10636c c10636c;
        long j13;
        long j14;
        long j15;
        long j16;
        if (abstractC9529c instanceof C10636c) {
            c10636c = (C10636c) abstractC9529c;
            int i11 = c10636c.f42496M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c10636c.f42496M = i11 - Integer.MIN_VALUE;
            } else {
                c10636c = new C10636c(this, abstractC9529c);
            }
        } else {
            c10636c = new C10636c(this, abstractC9529c);
        }
        C10636c c10636c2 = c10636c;
        Object objM2567u = c10636c2.f42494H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c10636c2.f42496M;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM2567u);
            c10636c2.f42497e = this;
            c10636c2.f42498f = j11;
            c10636c2.f42499s = j12;
            c10636c2.f42496M = 1;
            objM2567u = this.f42506Z.m2567u(j11, j12, c10636c2);
            if (objM2567u != enumC9174a) {
                j13 = j12;
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            long j17 = c10636c2.f42499s;
            long j18 = c10636c2.f42498f;
            C10638e c10638e = c10636c2.f42497e;
            AbstractC11267qe.m20542b(objM2567u);
            this = c10638e;
            j11 = j18;
            j13 = j17;
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j16 = c10636c2.f42498f;
            AbstractC11267qe.m20542b(objM2567u);
        }
        j15 = ((C10653n) objM2567u).f42534a;
        j14 = j16;
        return new C10653n(C10653n.m19988e(j14, j15));
        j14 = ((C10653n) objM2567u).f42534a;
        boolean z9 = this.f22173Y;
        C10638e c10638e2 = (z9 && z9) ? (C10638e) AbstractC1426f.m3126k(this) : null;
        if (c10638e2 != null) {
            long jM19988e = C10653n.m19988e(j11, j14);
            long jM19987d = C10653n.m19987d(j13, j14);
            c10636c2.f42497e = null;
            c10636c2.f42498f = j14;
            c10636c2.f42496M = 2;
            objM2567u = c10638e2.m19954w0(jM19988e, jM19987d, c10636c2);
            if (objM2567u != enumC9174a) {
                j16 = j14;
                j15 = ((C10653n) objM2567u).f42534a;
                j14 = j16;
            }
            return enumC9174a;
        }
        j15 = 0;
        return new C10653n(C10653n.m19988e(j14, j15));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002c  */
    /* JADX INFO: renamed from: x0 */
    public final long m19955x0(int i11, long j11, long j12) {
        long jM11551g;
        C0998f c0998f = this.f42506Z;
        if (c0998f.f4148b) {
            C4104d1 c4104d1 = (C4104d1) c0998f.f4149c;
            if (c4104d1.f21025a.mo10865b()) {
                jM11551g = 0;
            } else {
                jM11551g = c4104d1.m11551g(c4104d1.m11547c(c4104d1.f21025a.mo10869m(c4104d1.m11547c(c4104d1.m11550f(j12)))));
            }
        } else {
            jM11551g = 0;
        }
        boolean z9 = this.f22173Y;
        C10638e c10638e = null;
        if (z9 && z9) {
            c10638e = (C10638e) AbstractC1426f.m3126k(this);
        }
        C10638e c10638e2 = c10638e;
        return C6518c.m14526h(jM11551g, c10638e2 != null ? c10638e2.m19955x0(i11, C6518c.m14526h(j11, jM11551g), C6518c.m14525g(j12, jM11551g)) : 0L);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005e, code lost:
    
        if (r14 == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007d, code lost:
    
        if (r14 == r1) goto L29;
     */
    /* JADX INFO: renamed from: y0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m19956y0(long j11, Continuation continuation) {
        C10637d c10637d;
        long j12;
        C10638e c10638e;
        long j13;
        if (continuation instanceof C10637d) {
            c10637d = (C10637d) continuation;
            int i11 = c10637d.f42501L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c10637d.f42501L = i11 - Integer.MIN_VALUE;
            } else {
                c10637d = new C10637d(this, (AbstractC9529c) continuation);
            }
        } else {
            c10637d = new C10637d(this, (AbstractC9529c) continuation);
        }
        Object objM19956y0 = c10637d.f42504s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c10637d.f42501L;
        if (i12 != 0) {
            if (i12 == 1) {
                j11 = c10637d.f42503f;
                this = c10637d.f42502e;
                AbstractC11267qe.m20542b(objM19956y0);
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j13 = c10637d.f42503f;
                AbstractC11267qe.m20542b(objM19956y0);
            }
            return new C10653n(C10653n.m19988e(j13, ((C10653n) objM19956y0).f42534a));
        }
        AbstractC11267qe.m20542b(objM19956y0);
        boolean z9 = this.f22173Y;
        C10638e c10638e2 = (z9 && z9) ? (C10638e) AbstractC1426f.m3126k(this) : null;
        if (c10638e2 != null) {
            c10637d.f42502e = this;
            c10637d.f42503f = j11;
            c10637d.f42501L = 1;
            objM19956y0 = c10638e2.m19956y0(j11, c10637d);
        } else {
            j12 = j11;
            c10638e = this;
            j13 = 0;
            C0998f c0998f = c10638e.f42506Z;
            C10653n.m19987d(j12, j13);
            c10637d.f42502e = null;
            c10637d.f42503f = j13;
            c10637d.f42501L = 2;
            objM19956y0 = new C10653n(0L);
        }
        return enumC9174a;
        c10638e = this;
        j13 = ((C10653n) objM19956y0).f42534a;
        j12 = j11;
        C0998f c0998f2 = c10638e.f42506Z;
        C10653n.m19987d(j12, j13);
        c10637d.f42502e = null;
        c10637d.f42503f = j13;
        c10637d.f42501L = 2;
        objM19956y0 = new C10653n(0L);
    }

    /* JADX INFO: renamed from: z0 */
    public final long m19957z0(int i11, long j11) {
        boolean z9 = this.f22173Y;
        C10638e c10638e = null;
        if (z9 && z9) {
            c10638e = (C10638e) AbstractC1426f.m3126k(this);
        }
        long jM19957z0 = c10638e != null ? c10638e.m19957z0(i11, j11) : 0L;
        C6518c.m14525g(j11, jM19957z0);
        return C6518c.m14526h(jM19957z0, 0L);
    }
}
