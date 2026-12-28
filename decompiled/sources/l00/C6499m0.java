package l00;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import b50.InterfaceC1065e;
import h00.InterfaceC5247k0;
import h00.InterfaceC5257p0;

/* JADX INFO: renamed from: l00.m0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6499m0 implements InterfaceC5257p0, InterfaceC5247k0 {

    /* JADX INFO: renamed from: d */
    public static final byte[] f28465d = AbstractC1071k.m2676d("TupleHash");

    /* JADX INFO: renamed from: a */
    public final C6480d f28466a;

    /* JADX INFO: renamed from: b */
    public int f28467b;

    /* JADX INFO: renamed from: c */
    public boolean f28468c;

    public C6499m0(int i11, int i12) {
        this.f28466a = new C6480d(i11, f28465d, null);
        this.f28467b = (i12 + 7) / 8;
        reset();
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "TupleHash" + this.f28466a.mo11224b().substring(6);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        boolean z9 = this.f28468c;
        C6480d c6480d = this.f28466a;
        if (z9) {
            byte[] bArrM14462c = AbstractC6503o0.m14462c(((long) this.f28467b) * 8);
            c6480d.m14448k(0, bArrM14462c.length, bArrM14462c);
            this.f28468c = false;
        }
        int iMo12729h = c6480d.mo12729h(i11, this.f28467b, bArr);
        reset();
        return iMo12729h;
    }

    @Override // b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C6499m0(this);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: d */
    public final void mo11226d(byte b9) {
        byte[] bArrM2652m = AbstractC1064d.m2652m(AbstractC6503o0.m14461b(8L), new byte[]{b9});
        this.f28466a.m14448k(0, bArrM2652m.length, bArrM2652m);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: e */
    public final void mo11227e(int i11, int i12, byte[] bArr) {
        byte[] bArrM2652m = bArr.length == i12 ? AbstractC1064d.m2652m(AbstractC6503o0.m14461b(i12 * 8), bArr) : AbstractC1064d.m2652m(AbstractC6503o0.m14461b(i12 * 8), AbstractC1064d.m2659t(i11, i12 + i11, bArr));
        this.f28466a.m14448k(0, bArrM2652m.length, bArrM2652m);
    }

    @Override // b50.InterfaceC1065e
    /* JADX INFO: renamed from: f */
    public final void mo2666f(InterfaceC1065e interfaceC1065e) {
        C6499m0 c6499m0 = (C6499m0) interfaceC1065e;
        C6480d c6480d = c6499m0.f28466a;
        C6480d c6480d2 = this.f28466a;
        c6480d2.mo2666f(c6480d);
        this.f28467b = (c6480d2.f28476f * 2) / 8;
        this.f28468c = c6499m0.f28468c;
    }

    @Override // h00.InterfaceC5264w
    /* JADX INFO: renamed from: g */
    public final int mo12732g() {
        return this.f28466a.mo12732g();
    }

    @Override // h00.InterfaceC5257p0
    /* JADX INFO: renamed from: h */
    public final int mo12729h(int i11, int i12, byte[] bArr) {
        boolean z9 = this.f28468c;
        C6480d c6480d = this.f28466a;
        if (z9) {
            byte[] bArrM14462c = AbstractC6503o0.m14462c(((long) this.f28467b) * 8);
            c6480d.m14448k(0, bArrM14462c.length, bArrM14462c);
            this.f28468c = false;
        }
        int iMo12729h = c6480d.mo12729h(0, i12, bArr);
        reset();
        return iMo12729h;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return this.f28467b;
    }

    @Override // h00.InterfaceC5263v
    public final void reset() {
        this.f28466a.reset();
        this.f28468c = true;
    }

    public C6499m0(C6499m0 c6499m0) {
        this.f28466a = new C6480d(c6499m0.f28466a);
        this.f28467b = c6499m0.f28467b;
        this.f28468c = c6499m0.f28468c;
    }
}
