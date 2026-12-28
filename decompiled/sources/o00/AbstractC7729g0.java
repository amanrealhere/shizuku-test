package o00;

import c10.C1388t0;
import h00.AbstractC5254o;
import h00.C5231c0;
import h00.C5248l;
import h00.C5258q;
import h00.EnumC5244j;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import java.io.Serializable;
import kotlin.jvm.internal.AbstractC6405j;
import nu.C7657g;
import p432rv.AbstractC9198f1;

/* JADX INFO: renamed from: o00.g0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7729g0 implements InterfaceC5232d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f32320a = 0;

    /* JADX INFO: renamed from: b */
    public boolean f32321b;

    /* JADX INFO: renamed from: c */
    public Serializable f32322c;

    public AbstractC7729g0() {
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    /* JADX INFO: renamed from: A */
    public static void m16332A(int i11, int i12, int i13, int i14, int[] iArr) {
        int i15 = i11 ^ i14;
        int i16 = i13 ^ (i14 & i15);
        int i17 = i12 | i16;
        iArr[3] = i15 ^ i17;
        int i18 = ~i12;
        int i19 = (i15 | i18) ^ i16;
        iArr[0] = i19;
        int i21 = i18 ^ i15;
        int i22 = (i17 & i21) ^ (i19 & i11);
        iArr[2] = i22;
        iArr[1] = (i11 ^ i16) ^ (i21 & i22);
    }

    /* JADX INFO: renamed from: B */
    public static void m16333B(int i11, int i12, int i13, int i14, int[] iArr) {
        int i15 = ~i11;
        int i16 = i11 ^ i12;
        int i17 = i11 ^ i14;
        int i18 = (i13 ^ i15) ^ (i16 | i17);
        iArr[0] = i18;
        int i19 = i14 & i18;
        int i21 = (i16 ^ i18) ^ i19;
        iArr[1] = i21;
        int i22 = i17 ^ (i18 | i15);
        iArr[2] = (i16 | i19) ^ i22;
        iArr[3] = (i22 & i21) ^ (i12 ^ i19);
    }

    /* JADX INFO: renamed from: C */
    public static void m16334C(int i11, int i12, int i13, int i14, int[] iArr) {
        int i15 = ~i11;
        int i16 = i11 ^ i14;
        int i17 = i12 ^ i16;
        int i18 = i13 ^ (i15 | i16);
        int i19 = i12 ^ i18;
        iArr[1] = i19;
        int i21 = (i16 | i19) ^ i14;
        int i22 = (i18 & i21) ^ i17;
        iArr[2] = i22;
        int i23 = i21 ^ i18;
        iArr[0] = i22 ^ i23;
        iArr[3] = (i23 & i17) ^ (~i18);
    }

    /* JADX INFO: renamed from: D */
    public static void m16335D(int i11, int i12, int i13, int i14, int[] iArr) {
        int i15 = i12 ^ i13;
        int i16 = (i13 & i15) ^ i14;
        int i17 = i11 ^ i16;
        int i18 = i12 ^ ((i14 | i15) & i17);
        iArr[1] = i18;
        int i19 = (i11 & i17) ^ i15;
        iArr[3] = i19;
        int i21 = (i18 | i16) ^ i17;
        int i22 = i16 ^ (i19 & i21);
        iArr[2] = i22;
        iArr[0] = (i19 & i22) ^ (~i21);
    }

    /* JADX INFO: renamed from: c */
    public static void m16336c(int[] iArr) {
        int iM16346u = m16346u(iArr[0], 13);
        int iM16346u2 = m16346u(iArr[2], 3);
        int i11 = (iArr[1] ^ iM16346u) ^ iM16346u2;
        int i12 = (iArr[3] ^ iM16346u2) ^ (iM16346u << 3);
        iArr[1] = m16346u(i11, 1);
        int iM16346u3 = m16346u(i12, 7);
        iArr[3] = iM16346u3;
        iArr[0] = m16346u((iM16346u ^ iArr[1]) ^ iM16346u3, 5);
        iArr[2] = m16346u((iArr[3] ^ iM16346u2) ^ (iArr[1] << 7), 22);
    }

    /* JADX INFO: renamed from: h */
    public static void m16337h(int i11, int i12, int i13, int i14, int[] iArr) {
        int i15 = ~i11;
        int i16 = i12 ^ i11;
        int i17 = (i15 | i16) ^ i14;
        int i18 = i13 ^ i17;
        int i19 = i16 ^ i18;
        iArr[2] = i19;
        int i21 = (i16 & i14) ^ i15;
        int i22 = (i19 & i21) ^ i17;
        iArr[1] = i22;
        int i23 = (i11 & i17) ^ (i22 | i18);
        iArr[3] = i23;
        iArr[0] = i23 ^ (i21 ^ i18);
    }

    /* JADX INFO: renamed from: i */
    public static void m16338i(int i11, int i12, int i13, int i14, int[] iArr) {
        int i15 = i14 ^ i12;
        int i16 = i11 ^ (i12 & i15);
        int i17 = i15 ^ i16;
        int i18 = i13 ^ i17;
        iArr[3] = i18;
        int i19 = i12 ^ (i15 & i16);
        int i21 = i16 ^ (i18 | i19);
        iArr[1] = i21;
        int i22 = ~i21;
        int i23 = i19 ^ i18;
        iArr[0] = i22 ^ i23;
        iArr[2] = (i22 | i23) ^ i17;
    }

    /* JADX INFO: renamed from: j */
    public static void m16339j(int i11, int i12, int i13, int i14, int[] iArr) {
        int i15 = i12 ^ i14;
        int i16 = ~i15;
        int i17 = i11 ^ i13;
        int i18 = i13 ^ i15;
        int i19 = (i12 & i18) ^ i17;
        iArr[0] = i19;
        int i21 = (((i11 | i16) ^ i14) | i17) ^ i15;
        iArr[3] = i21;
        int i22 = ~i18;
        int i23 = i21 | i19;
        iArr[1] = i22 ^ i23;
        iArr[2] = (i23 ^ i17) ^ (i14 & i22);
    }

    /* JADX INFO: renamed from: k */
    public static void m16340k(int i11, int i12, int i13, int i14, int[] iArr) {
        int i15 = i11 | i12;
        int i16 = i12 ^ i13;
        int i17 = i11 ^ (i12 & i16);
        int i18 = i13 ^ i17;
        int i19 = i14 | i17;
        int i21 = i16 ^ i19;
        iArr[0] = i21;
        int i22 = (i19 | i16) ^ i14;
        iArr[2] = i18 ^ i22;
        int i23 = i15 ^ i22;
        int i24 = i17 ^ (i21 & i23);
        iArr[3] = i24;
        iArr[1] = i24 ^ (i23 ^ i21);
    }

    /* JADX INFO: renamed from: l */
    public static void m16341l(int i11, int i12, int i13, int i14, int[] iArr) {
        int i15 = i12 ^ ((i13 | i14) & i11);
        int i16 = i13 ^ (i11 & i15);
        int i17 = i14 ^ i16;
        iArr[1] = i17;
        int i18 = ~i11;
        int i19 = (i16 & i17) ^ i15;
        iArr[3] = i19;
        int i21 = i14 ^ (i17 | i18);
        iArr[0] = i19 ^ i21;
        iArr[2] = (i18 ^ i17) ^ (i15 & i21);
    }

    /* JADX INFO: renamed from: m */
    public static void m16342m(int i11, int i12, int i13, int i14, int[] iArr) {
        int i15 = ~i13;
        int i16 = (i12 & i15) ^ i14;
        int i17 = i11 & i16;
        int i18 = (i12 ^ i15) ^ i17;
        iArr[3] = i18;
        int i19 = i18 | i12;
        iArr[1] = i16 ^ (i11 & i19);
        int i21 = i14 | i11;
        iArr[0] = (i15 ^ i19) ^ i21;
        iArr[2] = ((i11 ^ i13) | i17) ^ (i12 & i21);
    }

    /* JADX INFO: renamed from: n */
    public static void m16343n(int i11, int i12, int i13, int i14, int[] iArr) {
        int i15 = ~i11;
        int i16 = i11 ^ i12;
        int i17 = i13 ^ i16;
        int i18 = (i13 | i15) ^ i14;
        iArr[1] = i17 ^ i18;
        int i19 = i16 ^ (i17 & i18);
        int i21 = i18 ^ (i12 | i19);
        iArr[3] = i21;
        int i22 = i12 | i21;
        iArr[0] = i19 ^ i22;
        iArr[2] = (i14 & i15) ^ (i22 ^ i17);
    }

    /* JADX INFO: renamed from: o */
    public static void m16344o(int i11, int i12, int i13, int i14, int[] iArr) {
        int i15 = (i11 & i12) | i13;
        int i16 = (i11 | i12) & i14;
        int i17 = i15 ^ i16;
        iArr[3] = i17;
        int i18 = i12 ^ i16;
        int i19 = ((i17 ^ (~i14)) | i18) ^ i11;
        iArr[1] = i19;
        int i21 = (i18 ^ i13) ^ (i14 | i19);
        iArr[0] = i21;
        iArr[2] = ((i11 & i17) ^ i21) ^ (i15 ^ i19);
    }

    /* JADX INFO: renamed from: r */
    public static void m16345r(int[] iArr) {
        int iM16347v = (m16347v(iArr[2], 22) ^ iArr[3]) ^ (iArr[1] << 7);
        int iM16347v2 = m16347v(iArr[0], 5) ^ iArr[1];
        int i11 = iArr[3];
        int i12 = iM16347v2 ^ i11;
        int iM16347v3 = m16347v(i11, 7);
        int iM16347v4 = m16347v(iArr[1], 1);
        iArr[3] = (iM16347v3 ^ iM16347v) ^ (i12 << 3);
        iArr[1] = (iM16347v4 ^ i12) ^ iM16347v;
        iArr[2] = m16347v(iM16347v, 3);
        iArr[0] = m16347v(i12, 13);
    }

    /* JADX INFO: renamed from: u */
    public static int m16346u(int i11, int i12) {
        return (i11 >>> (-i12)) | (i11 << i12);
    }

    /* JADX INFO: renamed from: v */
    public static int m16347v(int i11, int i12) {
        return (i11 << (-i12)) | (i11 >>> i12);
    }

    /* JADX INFO: renamed from: w */
    public static void m16348w(int i11, int i12, int i13, int i14, int[] iArr) {
        int i15 = i11 ^ i14;
        int i16 = i13 ^ i15;
        int i17 = i12 ^ i16;
        int i18 = (i14 & i11) ^ i17;
        iArr[3] = i18;
        int i19 = i11 ^ (i12 & i15);
        iArr[2] = (i13 | i19) ^ i17;
        int i21 = (i16 ^ i19) & i18;
        iArr[1] = (~i16) ^ i21;
        iArr[0] = (~i19) ^ i21;
    }

    /* JADX INFO: renamed from: x */
    public static void m16349x(int i11, int i12, int i13, int i14, int[] iArr) {
        int i15 = (~i11) ^ i12;
        int i16 = (i11 | i15) ^ i13;
        int i17 = i14 ^ i16;
        iArr[2] = i17;
        int i18 = i12 ^ (i14 | i15);
        int i19 = i17 ^ i15;
        int i21 = (i16 & i18) ^ i19;
        iArr[3] = i21;
        int i22 = i18 ^ i16;
        iArr[1] = i21 ^ i22;
        iArr[0] = i16 ^ (i22 & i19);
    }

    /* JADX INFO: renamed from: y */
    public static void m16350y(int i11, int i12, int i13, int i14, int[] iArr) {
        int i15 = ~i11;
        int i16 = i12 ^ i14;
        int i17 = (i13 & i15) ^ i16;
        iArr[0] = i17;
        int i18 = i13 ^ i15;
        int i19 = i12 & (i13 ^ i17);
        int i21 = i18 ^ i19;
        iArr[3] = i21;
        int i22 = i11 ^ ((i19 | i14) & (i17 | i18));
        iArr[2] = i22;
        iArr[1] = (i22 ^ (i14 | i15)) ^ (i16 ^ i21);
    }

    /* JADX INFO: renamed from: z */
    public static void m16351z(int i11, int i12, int i13, int i14, int[] iArr) {
        int i15 = i11 ^ i12;
        int i16 = i11 & i13;
        int i17 = i11 | i14;
        int i18 = i13 ^ i14;
        int i19 = i16 | (i15 & i17);
        int i21 = i18 ^ i19;
        iArr[2] = i21;
        int i22 = (i17 ^ i12) ^ i19;
        int i23 = i15 ^ (i18 & i22);
        iArr[0] = i23;
        int i24 = i23 & i21;
        iArr[1] = i22 ^ i24;
        iArr[3] = (i12 | i14) ^ (i18 ^ i24);
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [int[], java.io.Serializable] */
    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        if (!(interfaceC5238g instanceof C1388t0)) {
            throw new IllegalArgumentException("invalid parameter passed to " + mo11669b() + " init - " + interfaceC5238g.getClass().getName());
        }
        this.f32321b = z9;
        this.f32322c = mo16331s(((C1388t0) interfaceC5238g).f5653a);
        if (interfaceC5238g instanceof EnumC5244j) {
            throw new IllegalArgumentException("params should not be CryptoServicePurpose");
        }
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public String mo11669b() {
        return "Serpent";
    }

    /* JADX INFO: renamed from: d */
    public Integer mo16352d(AbstractC7729g0 visibility) {
        AbstractC6405j.m14278f(visibility, "visibility");
        C7657g c7657g = AbstractC9198f1.f38070a;
        if (this == visibility) {
            return 0;
        }
        C7657g c7657g2 = AbstractC9198f1.f38070a;
        Integer num = (Integer) c7657g2.get(this);
        Integer num2 = (Integer) c7657g2.get(visibility);
        if (num == null || num2 == null || num.equals(num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo16329e(byte[] bArr, byte[] bArr2, int i11, int i12);

    /* JADX INFO: renamed from: f */
    public abstract void mo16330f(byte[] bArr, byte[] bArr2, int i11, int i12);

    /* JADX INFO: renamed from: g */
    public String mo16353g() {
        return (String) this.f32322c;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public int mo11673p() {
        return 16;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        if (((int[]) this.f32322c) == null) {
            throw new IllegalStateException(mo11669b().concat(" not initialised"));
        }
        if (i11 + 16 > bArr.length) {
            throw new C5258q("input buffer too short");
        }
        if (i12 + 16 > bArr2.length) {
            throw new C5231c0("output buffer too short");
        }
        if (this.f32321b) {
            mo16330f(bArr, bArr2, i11, i12);
            return 16;
        }
        mo16329e(bArr, bArr2, i11, i12);
        return 16;
    }

    @Override // h00.InterfaceC5232d
    public void reset() {
    }

    /* JADX INFO: renamed from: s */
    public abstract int[] mo16331s(byte[] bArr);

    /* JADX INFO: renamed from: t */
    public AbstractC7729g0 mo16354t() {
        return this;
    }

    public String toString() {
        switch (this.f32320a) {
            case 1:
                return mo16353g();
            default:
                return super.toString();
        }
    }

    public AbstractC7729g0(String str, boolean z9) {
        this.f32322c = str;
        this.f32321b = z9;
    }
}
