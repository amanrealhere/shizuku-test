package i10;

import ac.C0222h;
import b50.AbstractC1064d;
import b50.InterfaceC1065e;
import c10.C1388t0;
import c10.C1391u0;
import h00.InterfaceC5263v;
import l00.C6479c0;
import l00.C6485f0;
import p124en.C4275b;
import tm.C9809a;
import x00.C11592b;

/* JADX INFO: renamed from: i10.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5601c extends AbstractC5603e {

    /* JADX INFO: renamed from: k */
    public final C11592b f25555k;

    /* JADX INFO: renamed from: l */
    public final C0222h f25556l;

    /* JADX INFO: renamed from: m */
    public final byte[] f25557m;

    /* JADX INFO: renamed from: n */
    public final Object f25558n;

    /* JADX INFO: renamed from: o */
    public final byte[] f25559o;

    /* JADX INFO: renamed from: p */
    public final int f25560p;

    /* JADX INFO: renamed from: q */
    public final C6479c0 f25561q;

    /* JADX INFO: renamed from: r */
    public final byte[] f25562r;

    /* JADX INFO: renamed from: s */
    public InterfaceC1065e f25563s;

    /* JADX INFO: renamed from: t */
    public InterfaceC1065e f25564t;

    /* JADX WARN: Type inference failed for: r1v9, types: [h00.v, java.lang.Object] */
    public C5601c(int i11, int i12, int i13, int i14, int i15) {
        int i16;
        super(i11, i12, i13, i14, i15);
        this.f25561q = new C6479c0();
        this.f25562r = new byte[32];
        if (i11 == 16) {
            this.f25558n = new C6479c0();
            this.f25555k = new C11592b(new C6479c0());
            this.f25556l = new C0222h(new C6479c0());
            i16 = 64;
        } else {
            this.f25558n = new C6485f0();
            this.f25555k = new C11592b(new C6485f0());
            this.f25556l = new C0222h(new C6485f0());
            i16 = 128;
        }
        this.f25560p = i16;
        this.f25557m = new byte[this.f25555k.f44851b];
        this.f25559o = new byte[this.f25558n.mo11228i()];
    }

    /* JADX INFO: renamed from: j */
    public static void m13110j(InterfaceC5263v interfaceC5263v, C9809a c9809a) {
        byte[] bArr = (byte[]) c9809a.f40245b;
        interfaceC5263v.mo11227e(3, 1, bArr);
        interfaceC5263v.mo11227e(8, 8, bArr);
        interfaceC5263v.mo11227e(19, 1, bArr);
        interfaceC5263v.mo11227e(20, 12, bArr);
    }

    @Override // i10.AbstractC5603e
    /* JADX INFO: renamed from: a */
    public final byte[] mo13111a(C9809a c9809a, byte[] bArr, byte[] bArr2) {
        InterfaceC1065e interfaceC1065e = this.f25564t;
        C6479c0 c6479c0 = this.f25561q;
        c6479c0.mo2666f(interfaceC1065e);
        m13110j(c6479c0, c9809a);
        c6479c0.mo11227e(0, bArr2.length, bArr2);
        byte[] bArr3 = this.f25562r;
        c6479c0.mo11225c(0, bArr3);
        return AbstractC1064d.m2659t(0, this.f25566a, bArr3);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [h00.v, java.lang.Object] */
    @Override // i10.AbstractC5603e
    /* JADX INFO: renamed from: b */
    public final byte[] mo13112b(byte[] bArr, C9809a c9809a, byte[] bArr2, byte[] bArr3) {
        ?? r5 = this.f25558n;
        ((InterfaceC1065e) r5).mo2666f(this.f25563s);
        m13110j(r5, c9809a);
        r5.mo11227e(0, bArr2.length, bArr2);
        r5.mo11227e(0, bArr3.length, bArr3);
        byte[] bArr4 = this.f25559o;
        r5.mo11225c(0, bArr4);
        return AbstractC1064d.m2659t(0, this.f25566a, bArr4);
    }

    /* JADX WARN: Type inference failed for: r14v0, types: [h00.v, java.lang.Object] */
    @Override // i10.AbstractC5603e
    /* JADX INFO: renamed from: c */
    public final C4275b mo13113c(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        int i11 = ((this.f25572g * this.f25573h) + 7) / 8;
        int i12 = this.f25571f;
        int i13 = this.f25574i;
        int i14 = i13 / i12;
        int i15 = i13 - i14;
        int i16 = (i14 + 7) / 8;
        int i17 = (i15 + 7) / 8;
        int i18 = i11 + i16 + i17;
        byte[] bArr6 = new byte[i18];
        ?? r14 = this.f25558n;
        byte[] bArr7 = new byte[r14.mo11228i()];
        r14.mo11227e(0, bArr.length, bArr);
        r14.mo11227e(0, bArr2.length, bArr2);
        r14.mo11227e(0, bArr3.length, bArr3);
        if (bArr4 != null) {
            r14.mo11227e(0, bArr4.length, bArr4);
        }
        r14.mo11227e(0, bArr5.length, bArr5);
        r14.mo11225c(0, bArr7);
        byte[] bArrM2653n = AbstractC1064d.m2653n(bArr, bArr2, bArr7);
        byte[] bArr8 = new byte[i18];
        int length = bArrM2653n.length;
        C1391u0 c1391u0 = new C1391u0();
        byte[] bArr9 = new byte[length];
        c1391u0.f5657a = bArr9;
        System.arraycopy(bArrM2653n, 0, bArr9, 0, length);
        C0222h c0222h = this.f25556l;
        c0222h.mo535f(c1391u0);
        c0222h.mo537h(i18, bArr8);
        AbstractC1064d.m2638Z(i18, bArr6, bArr8);
        byte[] bArr10 = new byte[8];
        System.arraycopy(bArr8, i11, bArr10, 8 - i17, i17);
        long jM2644e = AbstractC1064d.m2644e(0, bArr10) & ((-1) >>> (64 - i15));
        byte[] bArr11 = new byte[4];
        System.arraycopy(bArr8, i17 + i11, bArr11, 4 - i16, i16);
        return new C4275b(jM2644e, AbstractC1064d.m2643d(0, bArr11) & ((-1) >>> (32 - i14)), AbstractC1064d.m2659t(0, i11, bArr8));
    }

    @Override // i10.AbstractC5603e
    /* JADX INFO: renamed from: d */
    public final byte[] mo13114d(C9809a c9809a, byte[] bArr, byte[] bArr2) {
        int length = bArr2.length;
        InterfaceC1065e interfaceC1065e = this.f25564t;
        C6479c0 c6479c0 = this.f25561q;
        c6479c0.mo2666f(interfaceC1065e);
        m13110j(c6479c0, c9809a);
        c6479c0.mo11227e(0, bArr2.length, bArr2);
        byte[] bArr3 = this.f25562r;
        c6479c0.mo11225c(0, bArr3);
        return AbstractC1064d.m2659t(0, length, bArr3);
    }

    @Override // i10.AbstractC5603e
    /* JADX INFO: renamed from: e */
    public final byte[] mo13115e(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        C1388t0 c1388t0 = new C1388t0(bArr);
        C11592b c11592b = this.f25555k;
        c11592b.mo307a(c1388t0);
        c11592b.mo311e(0, bArr2.length, bArr2);
        if (bArr3 != null) {
            c11592b.mo311e(0, bArr3.length, bArr3);
        }
        c11592b.mo311e(0, bArr4.length, bArr4);
        byte[] bArr5 = this.f25557m;
        c11592b.mo309c(0, bArr5);
        return AbstractC1064d.m2659t(0, this.f25566a, bArr5);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [h00.v, java.lang.Object] */
    @Override // i10.AbstractC5603e
    /* JADX INFO: renamed from: f */
    public final byte[] mo13116f(C9809a c9809a, byte[] bArr, byte[] bArr2) {
        ?? r5 = this.f25558n;
        ((InterfaceC1065e) r5).mo2666f(this.f25563s);
        m13110j(r5, c9809a);
        r5.mo11227e(0, bArr2.length, bArr2);
        byte[] bArr3 = this.f25559o;
        r5.mo11225c(0, bArr3);
        return AbstractC1064d.m2659t(0, this.f25566a, bArr3);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [h00.v, java.lang.Object] */
    @Override // i10.AbstractC5603e
    /* JADX INFO: renamed from: g */
    public final void mo13117g(byte[] bArr) {
        int i11 = this.f25560p;
        byte[] bArr2 = new byte[i11];
        int length = bArr.length;
        ?? r5 = this.f25558n;
        r5.mo11227e(0, length, bArr);
        r5.mo11227e(0, i11 - this.f25566a, bArr2);
        this.f25563s = ((InterfaceC1065e) r5).copy();
        r5.reset();
        int length2 = bArr.length;
        C6479c0 c6479c0 = this.f25561q;
        c6479c0.mo11227e(0, length2, bArr);
        c6479c0.mo11227e(0, 64 - bArr.length, bArr2);
        this.f25564t = c6479c0.copy();
        c6479c0.reset();
    }
}
