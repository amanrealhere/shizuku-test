package p240jc;

import nc.C7532l;
import nc.C7536p;
import p342oc.AbstractC7853a;

/* JADX INFO: renamed from: jc.f */
/* JADX INFO: loaded from: classes.dex */
public final class C6129f extends AbstractC6134k {

    /* JADX INFO: renamed from: f */
    public final AbstractC7853a f27246f;

    /* JADX INFO: renamed from: g */
    public int f27247g;

    /* JADX INFO: renamed from: h */
    public int f27248h;

    public C6129f(C6132i c6132i, C7536p c7536p, C7532l c7532l, AbstractC7853a abstractC7853a) {
        super(c6132i, c7536p, c7532l);
        if (abstractC7853a == null) {
            throw new NullPointerException("constant == null");
        }
        this.f27246f = abstractC7853a;
        this.f27247g = -1;
        this.f27248h = -1;
    }

    @Override // p240jc.AbstractC6130g
    /* JADX INFO: renamed from: a */
    public final String mo13900a() {
        return this.f27246f.mo13896a();
    }

    @Override // p240jc.AbstractC6134k, p240jc.AbstractC6130g
    /* JADX INFO: renamed from: g */
    public final AbstractC6130g mo13903g(C6132i c6132i) {
        C6129f c6129f = new C6129f(c6132i, this.f27251c, this.f27252d, this.f27246f);
        int i11 = this.f27247g;
        if (i11 >= 0) {
            c6129f.m13906n(i11);
        }
        int i12 = this.f27248h;
        if (i12 >= 0) {
            c6129f.m13905m(i12);
        }
        return c6129f;
    }

    @Override // p240jc.AbstractC6130g
    /* JADX INFO: renamed from: i */
    public final AbstractC6130g mo13902i(C7532l c7532l) {
        C6129f c6129f = new C6129f(this.f27250b, this.f27251c, c7532l, this.f27246f);
        int i11 = this.f27247g;
        if (i11 >= 0) {
            c6129f.m13906n(i11);
        }
        int i12 = this.f27248h;
        if (i12 >= 0) {
            c6129f.m13905m(i12);
        }
        return c6129f;
    }

    /* JADX INFO: renamed from: l */
    public final int m13904l() {
        int i11 = this.f27247g;
        if (i11 >= 0) {
            return i11;
        }
        throw new RuntimeException("index not yet set for " + this.f27246f);
    }

    /* JADX INFO: renamed from: m */
    public final void m13905m(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("index < 0");
        }
        if (this.f27248h >= 0) {
            throw new RuntimeException("class index already set");
        }
        this.f27248h = i11;
    }

    /* JADX INFO: renamed from: n */
    public final void m13906n(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("index < 0");
        }
        if (this.f27247g >= 0) {
            throw new RuntimeException("index already set");
        }
        this.f27247g = i11;
    }
}
