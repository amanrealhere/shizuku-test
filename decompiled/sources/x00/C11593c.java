package x00;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import b50.InterfaceC1065e;
import c10.C1388t0;
import h00.InterfaceC5227a0;
import h00.InterfaceC5238g;
import h00.InterfaceC5257p0;
import l00.AbstractC6503o0;
import l00.C6480d;

/* JADX INFO: renamed from: x00.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C11593c implements InterfaceC5227a0, InterfaceC5257p0, InterfaceC1065e {

    /* JADX INFO: renamed from: s */
    public static final byte[] f44857s = new byte[100];

    /* JADX INFO: renamed from: a */
    public final C6480d f44858a;

    /* JADX INFO: renamed from: b */
    public int f44859b;

    /* JADX INFO: renamed from: c */
    public int f44860c;

    /* JADX INFO: renamed from: d */
    public byte[] f44861d;

    /* JADX INFO: renamed from: e */
    public boolean f44862e;

    /* JADX INFO: renamed from: f */
    public boolean f44863f;

    public C11593c(int i11, byte[] bArr) {
        this.f44858a = new C6480d(i11, AbstractC1071k.m2676d("KMAC"), bArr);
        this.f44859b = i11;
        this.f44860c = (i11 * 2) / 8;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: a */
    public final void mo307a(InterfaceC5238g interfaceC5238g) {
        byte[] bArrM2647h = AbstractC1064d.m2647h(((C1388t0) interfaceC5238g).f5653a);
        this.f44861d = bArrM2647h;
        if (bArrM2647h.length > 255) {
            throw new IllegalArgumentException("key length must be between 0 and 2040 bits");
        }
        this.f44862e = true;
        reset();
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: b */
    public final String mo308b() {
        return "KMAC" + this.f44858a.mo11224b().substring(6);
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: c */
    public final int mo309c(int i11, byte[] bArr) {
        boolean z9 = this.f44863f;
        C6480d c6480d = this.f44858a;
        if (z9) {
            if (!this.f44862e) {
                throw new IllegalStateException("KMAC not initialized");
            }
            byte[] bArrM14462c = AbstractC6503o0.m14462c(((long) this.f44860c) * 8);
            c6480d.m14448k(0, bArrM14462c.length, bArrM14462c);
        }
        int iMo12729h = c6480d.mo12729h(i11, this.f44860c, bArr);
        reset();
        return iMo12729h;
    }

    @Override // b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C11593c(this);
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: d */
    public final void mo310d(byte b9) {
        if (!this.f44862e) {
            throw new IllegalStateException("KMAC not initialized");
        }
        this.f44858a.mo11226d(b9);
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: e */
    public final void mo311e(int i11, int i12, byte[] bArr) {
        if (!this.f44862e) {
            throw new IllegalStateException("KMAC not initialized");
        }
        this.f44858a.m14448k(i11, i12, bArr);
    }

    @Override // b50.InterfaceC1065e
    /* JADX INFO: renamed from: f */
    public final void mo2666f(InterfaceC1065e interfaceC1065e) {
        C11593c c11593c = (C11593c) interfaceC1065e;
        this.f44858a.mo2666f(c11593c.f44858a);
        this.f44859b = c11593c.f44859b;
        this.f44860c = c11593c.f44860c;
        this.f44862e = c11593c.f44862e;
        this.f44863f = c11593c.f44863f;
    }

    @Override // h00.InterfaceC5264w
    /* JADX INFO: renamed from: g */
    public final int mo12732g() {
        return this.f44858a.mo12732g();
    }

    @Override // h00.InterfaceC5257p0
    /* JADX INFO: renamed from: h */
    public final int mo12729h(int i11, int i12, byte[] bArr) {
        boolean z9 = this.f44863f;
        C6480d c6480d = this.f44858a;
        if (z9) {
            if (!this.f44862e) {
                throw new IllegalStateException("KMAC not initialized");
            }
            byte[] bArrM14462c = AbstractC6503o0.m14462c(((long) i12) * 8);
            c6480d.m14448k(0, bArrM14462c.length, bArrM14462c);
        }
        int iMo12729h = c6480d.mo12729h(0, i12, bArr);
        reset();
        return iMo12729h;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return this.f44860c;
    }

    /* JADX INFO: renamed from: j */
    public final void m20903j(int i11, byte[] bArr) {
        byte[] bArrM14461b = AbstractC6503o0.m14461b(i11);
        mo311e(0, bArrM14461b.length, bArrM14461b);
        byte[] bArrM2652m = AbstractC1064d.m2652m(AbstractC6503o0.m14461b(((long) bArr.length) * 8), bArr);
        mo311e(0, bArrM2652m.length, bArrM2652m);
        int length = i11 - ((bArrM14461b.length + bArrM2652m.length) % i11);
        if (length <= 0 || length == i11) {
            return;
        }
        while (true) {
            byte[] bArr2 = f44857s;
            if (length <= 100) {
                mo311e(0, length, bArr2);
                return;
            } else {
                mo311e(0, 100, bArr2);
                length -= 100;
            }
        }
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: k */
    public final int mo314k() {
        return this.f44860c;
    }

    @Override // h00.InterfaceC5227a0
    public final void reset() {
        this.f44858a.reset();
        byte[] bArr = this.f44861d;
        if (bArr != null) {
            m20903j(this.f44859b == 128 ? 168 : 136, bArr);
        }
        this.f44863f = true;
    }

    public C11593c(C11593c c11593c) {
        this.f44858a = new C6480d(c11593c.f44858a);
        this.f44859b = c11593c.f44859b;
        this.f44860c = c11593c.f44860c;
        this.f44861d = c11593c.f44861d;
        this.f44862e = c11593c.f44862e;
        this.f44863f = c11593c.f44863f;
    }
}
