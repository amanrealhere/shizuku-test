package p040c0;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: c0.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1300r0 implements InterfaceC1281i {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1312x0 f5382a;

    /* JADX INFO: renamed from: b */
    public final C1304t0 f5383b;

    /* JADX INFO: renamed from: c */
    public final Object f5384c;

    /* JADX INFO: renamed from: d */
    public final Object f5385d;

    /* JADX INFO: renamed from: e */
    public final AbstractC1301s f5386e;

    /* JADX INFO: renamed from: f */
    public final AbstractC1301s f5387f;

    /* JADX INFO: renamed from: g */
    public final AbstractC1301s f5388g;

    /* JADX INFO: renamed from: h */
    public long f5389h;

    /* JADX INFO: renamed from: i */
    public AbstractC1301s f5390i;

    public C1300r0(InterfaceC1289m interfaceC1289m, C1304t0 c1304t0, Object obj, Object obj2, AbstractC1301s abstractC1301s) {
        this.f5382a = interfaceC1289m.mo2993a(c1304t0);
        this.f5383b = c1304t0;
        this.f5384c = obj2;
        this.f5385d = obj;
        this.f5386e = (AbstractC1301s) c1304t0.f5393a.invoke(obj);
        Function1 function1 = c1304t0.f5393a;
        this.f5387f = (AbstractC1301s) function1.invoke(obj2);
        this.f5388g = abstractC1301s != null ? AbstractC1273e.m3007e(abstractC1301s) : ((AbstractC1301s) function1.invoke(obj)).mo3025c();
        this.f5389h = -1L;
    }

    @Override // p040c0.InterfaceC1281i
    /* JADX INFO: renamed from: g */
    public final boolean mo3015g() {
        return this.f5382a.mo3032g();
    }

    @Override // p040c0.InterfaceC1281i
    /* JADX INFO: renamed from: h */
    public final long mo3016h() {
        if (this.f5389h < 0) {
            this.f5389h = this.f5382a.mo2251f(this.f5386e, this.f5387f, this.f5388g);
        }
        return this.f5389h;
    }

    @Override // p040c0.InterfaceC1281i
    /* JADX INFO: renamed from: i */
    public final C1304t0 mo3017i() {
        return this.f5383b;
    }

    @Override // p040c0.InterfaceC1281i
    /* JADX INFO: renamed from: j */
    public final AbstractC1301s mo3018j(long j11) {
        if (!m3019k(j11)) {
            return this.f5382a.mo325v(j11, this.f5386e, this.f5387f, this.f5388g);
        }
        AbstractC1301s abstractC1301s = this.f5390i;
        if (abstractC1301s != null) {
            return abstractC1301s;
        }
        AbstractC1301s abstractC1301sMo2258j = this.f5382a.mo2258j(this.f5386e, this.f5387f, this.f5388g);
        this.f5390i = abstractC1301sMo2258j;
        return abstractC1301sMo2258j;
    }

    @Override // p040c0.InterfaceC1281i
    /* JADX INFO: renamed from: l */
    public final Object mo3020l(long j11) {
        if (m3019k(j11)) {
            return this.f5384c;
        }
        AbstractC1301s abstractC1301sMo318o = this.f5382a.mo318o(j11, this.f5386e, this.f5387f, this.f5388g);
        int iMo3024b = abstractC1301sMo318o.mo3024b();
        for (int i11 = 0; i11 < iMo3024b; i11++) {
            if (Float.isNaN(abstractC1301sMo318o.mo3023a(i11))) {
                throw new IllegalStateException("AnimationVector cannot contain a NaN. " + abstractC1301sMo318o + ". Animation: " + this + ", playTimeNanos: " + j11);
            }
        }
        return this.f5383b.f5394b.invoke(abstractC1301sMo318o);
    }

    @Override // p040c0.InterfaceC1281i
    /* JADX INFO: renamed from: m */
    public final Object mo3021m() {
        return this.f5384c;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.f5385d + " -> " + this.f5384c + ",initial velocity: " + this.f5388g + ", duration: " + (mo3016h() / 1000000) + " ms,animationSpec: " + this.f5382a;
    }
}
