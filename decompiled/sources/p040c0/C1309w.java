package p040c0;

import aq.C0726b0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p023b0.AbstractC0958b;
import p023b0.AbstractC0963g;
import p023b0.C0961e;
import p023b0.C0962f;
import p522w9.AbstractC11346v1;
import tm.C9809a;

/* JADX INFO: renamed from: c0.w */
/* JADX INFO: loaded from: classes.dex */
public final class C1309w implements InterfaceC1281i {

    /* JADX INFO: renamed from: a */
    public final C0726b0 f5414a;

    /* JADX INFO: renamed from: b */
    public final C1304t0 f5415b;

    /* JADX INFO: renamed from: c */
    public final Object f5416c;

    /* JADX INFO: renamed from: d */
    public final AbstractC1301s f5417d;

    /* JADX INFO: renamed from: e */
    public final AbstractC1301s f5418e;

    /* JADX INFO: renamed from: f */
    public final AbstractC1301s f5419f;

    /* JADX INFO: renamed from: g */
    public final Object f5420g;

    /* JADX INFO: renamed from: h */
    public final long f5421h;

    public C1309w(C1311x c1311x, C1304t0 c1304t0, Object obj, AbstractC1301s abstractC1301s) {
        C0726b0 c0726b0 = new C0726b0(3, c1311x.f5422a);
        this.f5414a = c0726b0;
        this.f5415b = c1304t0;
        this.f5416c = obj;
        AbstractC1301s abstractC1301s2 = (AbstractC1301s) c1304t0.f5393a.invoke(obj);
        this.f5417d = abstractC1301s2;
        this.f5418e = AbstractC1273e.m3007e(abstractC1301s);
        Function1 function1 = c1304t0.f5394b;
        if (((AbstractC1301s) c0726b0.f3522e) == null) {
            c0726b0.f3522e = abstractC1301s2.mo3025c();
        }
        AbstractC1301s abstractC1301s3 = (AbstractC1301s) c0726b0.f3522e;
        if (abstractC1301s3 == null) {
            AbstractC6405j.m14283k("targetVector");
            throw null;
        }
        int iMo3024b = abstractC1301s3.mo3024b();
        int i11 = 0;
        while (i11 < iMo3024b) {
            AbstractC1301s abstractC1301s4 = (AbstractC1301s) c0726b0.f3522e;
            if (abstractC1301s4 == null) {
                AbstractC6405j.m14283k("targetVector");
                throw null;
            }
            C9809a c9809a = (C9809a) c0726b0.f3519b;
            float fMo3023a = abstractC1301s2.mo3023a(i11);
            float fMo3023a2 = abstractC1301s.mo3023a(i11);
            C0962f c0962f = (C0962f) c9809a.f40245b;
            double dM2503b = c0962f.m2503b(fMo3023a2);
            double d11 = AbstractC0963g.f4041a;
            int i12 = i11;
            abstractC1301s4.mo3027e((Math.signum(fMo3023a2) * ((float) (Math.exp((d11 / (d11 - 1.0d)) * dM2503b) * ((double) (c0962f.f4039a * c0962f.f4040b))))) + fMo3023a, i12);
            i11 = i12 + 1;
        }
        AbstractC1301s abstractC1301s5 = (AbstractC1301s) c0726b0.f3522e;
        if (abstractC1301s5 == null) {
            AbstractC6405j.m14283k("targetVector");
            throw null;
        }
        this.f5420g = function1.invoke(abstractC1301s5);
        C0726b0 c0726b1 = this.f5414a;
        AbstractC1301s abstractC1301s6 = this.f5417d;
        if (((AbstractC1301s) c0726b1.f3521d) == null) {
            c0726b1.f3521d = abstractC1301s6.mo3025c();
        }
        AbstractC1301s abstractC1301s7 = (AbstractC1301s) c0726b1.f3521d;
        if (abstractC1301s7 == null) {
            AbstractC6405j.m14283k("velocityVector");
            throw null;
        }
        int iMo3024b2 = abstractC1301s7.mo3024b();
        long jMax = 0;
        for (int i13 = 0; i13 < iMo3024b2; i13++) {
            C9809a c9809a2 = (C9809a) c0726b1.f3519b;
            abstractC1301s6.getClass();
            jMax = Math.max(jMax, ((long) (Math.exp(((C0962f) c9809a2.f40245b).m2503b(abstractC1301s.mo3023a(i13)) / (((double) AbstractC0963g.f4041a) - 1.0d)) * 1000.0d)) * 1000000);
        }
        this.f5421h = jMax;
        AbstractC1301s abstractC1301sM3007e = AbstractC1273e.m3007e(this.f5414a.m2239Y(jMax, this.f5417d, abstractC1301s));
        this.f5419f = abstractC1301sM3007e;
        int iMo3024b3 = abstractC1301sM3007e.mo3024b();
        for (int i14 = 0; i14 < iMo3024b3; i14++) {
            AbstractC1301s abstractC1301s8 = this.f5419f;
            float fMo3023a3 = abstractC1301s8.mo3023a(i14);
            this.f5414a.getClass();
            this.f5414a.getClass();
            abstractC1301s8.mo3027e(AbstractC11346v1.m20595b(fMo3023a3, -0.0f, 0.0f), i14);
        }
    }

    @Override // p040c0.InterfaceC1281i
    /* JADX INFO: renamed from: g */
    public final boolean mo3015g() {
        return false;
    }

    @Override // p040c0.InterfaceC1281i
    /* JADX INFO: renamed from: h */
    public final long mo3016h() {
        return this.f5421h;
    }

    @Override // p040c0.InterfaceC1281i
    /* JADX INFO: renamed from: i */
    public final C1304t0 mo3017i() {
        return this.f5415b;
    }

    @Override // p040c0.InterfaceC1281i
    /* JADX INFO: renamed from: j */
    public final AbstractC1301s mo3018j(long j11) {
        if (m3019k(j11)) {
            return this.f5419f;
        }
        return this.f5414a.m2239Y(j11, this.f5417d, this.f5418e);
    }

    @Override // p040c0.InterfaceC1281i
    /* JADX INFO: renamed from: l */
    public final Object mo3020l(long j11) {
        if (m3019k(j11)) {
            return this.f5420g;
        }
        Function1 function1 = this.f5415b.f5394b;
        C0726b0 c0726b0 = this.f5414a;
        AbstractC1301s abstractC1301s = (AbstractC1301s) c0726b0.f3520c;
        AbstractC1301s abstractC1301s2 = this.f5417d;
        if (abstractC1301s == null) {
            c0726b0.f3520c = abstractC1301s2.mo3025c();
        }
        AbstractC1301s abstractC1301s3 = (AbstractC1301s) c0726b0.f3520c;
        if (abstractC1301s3 == null) {
            AbstractC6405j.m14283k("valueVector");
            throw null;
        }
        int iMo3024b = abstractC1301s3.mo3024b();
        for (int i11 = 0; i11 < iMo3024b; i11++) {
            AbstractC1301s abstractC1301s4 = (AbstractC1301s) c0726b0.f3520c;
            if (abstractC1301s4 == null) {
                AbstractC6405j.m14283k("valueVector");
                throw null;
            }
            C9809a c9809a = (C9809a) c0726b0.f3519b;
            float fMo3023a = abstractC1301s2.mo3023a(i11);
            long j12 = j11 / 1000000;
            C0961e c0961eM2502a = ((C0962f) c9809a.f40245b).m2502a(this.f5418e.mo3023a(i11));
            long j13 = c0961eM2502a.f4038c;
            abstractC1301s4.mo3027e((Math.signum(c0961eM2502a.f4036a) * c0961eM2502a.f4037b * AbstractC0958b.m2501a(j13 > 0 ? j12 / j13 : 1.0f).f4030a) + fMo3023a, i11);
        }
        AbstractC1301s abstractC1301s5 = (AbstractC1301s) c0726b0.f3520c;
        if (abstractC1301s5 != null) {
            return function1.invoke(abstractC1301s5);
        }
        AbstractC6405j.m14283k("valueVector");
        throw null;
    }

    @Override // p040c0.InterfaceC1281i
    /* JADX INFO: renamed from: m */
    public final Object mo3021m() {
        return this.f5420g;
    }
}
