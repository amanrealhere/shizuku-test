package l00;

import b50.AbstractC1064d;
import b50.InterfaceC1065e;
import h00.AbstractC5254o;
import h00.EnumC5244j;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: l00.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C6514y extends AbstractC6492j {

    /* JADX INFO: renamed from: H */
    public int f28571H;

    /* JADX INFO: renamed from: L */
    public int f28572L;

    /* JADX INFO: renamed from: M */
    public int f28573M;

    /* JADX INFO: renamed from: Q */
    public int f28574Q;

    /* JADX INFO: renamed from: V1 */
    public final int[] f28575V1;

    /* JADX INFO: renamed from: X */
    public int f28576X;

    /* JADX INFO: renamed from: Y */
    public int f28577Y;

    /* JADX INFO: renamed from: Z */
    public int f28578Z;

    /* JADX INFO: renamed from: e */
    public int f28579e;

    /* JADX INFO: renamed from: f */
    public int f28580f;

    /* JADX INFO: renamed from: h2 */
    public int f28581h2;

    /* JADX INFO: renamed from: s */
    public int f28582s;

    public C6514y() {
        super(EnumC5244j.ANY);
        this.f28575V1 = new int[16];
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        reset();
    }

    /* JADX INFO: renamed from: n */
    public static int m14505n(int i11, int i12) {
        return (i11 >>> (32 - i12)) | (i11 << i12);
    }

    /* JADX INFO: renamed from: p */
    public static int m14506p(int i11, int i12, int i13) {
        return (i11 ^ i12) ^ i13;
    }

    /* JADX INFO: renamed from: q */
    public static int m14507q(int i11, int i12, int i13) {
        return ((~i11) & i13) | (i12 & i11);
    }

    /* JADX INFO: renamed from: r */
    public static int m14508r(int i11, int i12, int i13) {
        return (i11 | (~i12)) ^ i13;
    }

    /* JADX INFO: renamed from: s */
    public static int m14509s(int i11, int i12, int i13) {
        return (i11 & i13) | (i12 & (~i13));
    }

    /* JADX INFO: renamed from: t */
    public static int m14510t(int i11, int i12, int i13) {
        return i11 ^ (i12 | (~i13));
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "RIPEMD320";
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        m14428j();
        AbstractC1064d.m2618F(this.f28579e, i11, bArr);
        AbstractC1064d.m2618F(this.f28580f, i11 + 4, bArr);
        AbstractC1064d.m2618F(this.f28582s, i11 + 8, bArr);
        AbstractC1064d.m2618F(this.f28571H, i11 + 12, bArr);
        AbstractC1064d.m2618F(this.f28572L, i11 + 16, bArr);
        AbstractC1064d.m2618F(this.f28573M, i11 + 20, bArr);
        AbstractC1064d.m2618F(this.f28574Q, i11 + 24, bArr);
        AbstractC1064d.m2618F(this.f28576X, i11 + 28, bArr);
        AbstractC1064d.m2618F(this.f28577Y, i11 + 32, bArr);
        AbstractC1064d.m2618F(this.f28578Z, i11 + 36, bArr);
        reset();
        return 40;
    }

    @Override // b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C6514y(this);
    }

    @Override // b50.InterfaceC1065e
    /* JADX INFO: renamed from: f */
    public final void mo2666f(InterfaceC1065e interfaceC1065e) {
        m14511o((C6514y) interfaceC1065e);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return 40;
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: k */
    public final void mo14389k() {
        int i11 = this.f28579e;
        int i12 = this.f28580f;
        int i13 = this.f28582s;
        int i14 = this.f28571H;
        int i15 = this.f28572L;
        int i16 = this.f28573M;
        int i17 = this.f28574Q;
        int i18 = this.f28576X;
        int i19 = this.f28577Y;
        int i21 = this.f28578Z;
        int i22 = ((i12 ^ i13) ^ i14) + i11;
        int[] iArr = this.f28575V1;
        int iM14155C = AbstractC6317a.m14155C(i22, iArr[0], 11, i15);
        int iM14505n = m14505n(i13, 10);
        int iM14155C2 = AbstractC6317a.m14155C(((iM14155C ^ i12) ^ iM14505n) + i15, iArr[1], 14, i14);
        int iM14505n2 = m14505n(i12, 10);
        int iM14155C3 = AbstractC6317a.m14155C(((iM14155C2 ^ iM14155C) ^ iM14505n2) + i14, iArr[2], 15, iM14505n);
        int iM14505n3 = m14505n(iM14155C, 10);
        int iM14155C4 = AbstractC6317a.m14155C(((iM14155C3 ^ iM14155C2) ^ iM14505n3) + iM14505n, iArr[3], 12, iM14505n2);
        int iM14505n4 = m14505n(iM14155C2, 10);
        int iM14155C5 = AbstractC6317a.m14155C(((iM14155C4 ^ iM14155C3) ^ iM14505n4) + iM14505n2, iArr[4], 5, iM14505n3);
        int iM14505n5 = m14505n(iM14155C3, 10);
        int iM14155C6 = AbstractC6317a.m14155C(((iM14155C5 ^ iM14155C4) ^ iM14505n5) + iM14505n3, iArr[5], 8, iM14505n4);
        int iM14505n6 = m14505n(iM14155C4, 10);
        int iM14155C7 = AbstractC6317a.m14155C(((iM14155C6 ^ iM14155C5) ^ iM14505n6) + iM14505n4, iArr[6], 7, iM14505n5);
        int iM14505n7 = m14505n(iM14155C5, 10);
        int iM14155C8 = AbstractC6317a.m14155C(((iM14155C7 ^ iM14155C6) ^ iM14505n7) + iM14505n5, iArr[7], 9, iM14505n6);
        int iM14505n8 = m14505n(iM14155C6, 10);
        int iM14155C9 = AbstractC6317a.m14155C(((iM14155C8 ^ iM14155C7) ^ iM14505n8) + iM14505n6, iArr[8], 11, iM14505n7);
        int iM14505n9 = m14505n(iM14155C7, 10);
        int iM14155C10 = AbstractC6317a.m14155C(((iM14155C9 ^ iM14155C8) ^ iM14505n9) + iM14505n7, iArr[9], 13, iM14505n8);
        int iM14505n10 = m14505n(iM14155C8, 10);
        int iM14155C11 = AbstractC6317a.m14155C(((iM14155C10 ^ iM14155C9) ^ iM14505n10) + iM14505n8, iArr[10], 14, iM14505n9);
        int iM14505n11 = m14505n(iM14155C9, 10);
        int iM14155C12 = AbstractC6317a.m14155C(((iM14155C11 ^ iM14155C10) ^ iM14505n11) + iM14505n9, iArr[11], 15, iM14505n10);
        int iM14505n12 = m14505n(iM14155C10, 10);
        int iM14155C13 = AbstractC6317a.m14155C(((iM14155C12 ^ iM14155C11) ^ iM14505n12) + iM14505n10, iArr[12], 6, iM14505n11);
        int iM14505n13 = m14505n(iM14155C11, 10);
        int iM14155C14 = AbstractC6317a.m14155C(((iM14155C13 ^ iM14155C12) ^ iM14505n13) + iM14505n11, iArr[13], 7, iM14505n12);
        int iM14505n14 = m14505n(iM14155C12, 10);
        int iM14155C15 = AbstractC6317a.m14155C(((iM14155C14 ^ iM14155C13) ^ iM14505n14) + iM14505n12, iArr[14], 9, iM14505n13);
        int iM14505n15 = m14505n(iM14155C13, 10);
        int iM14155C16 = AbstractC6317a.m14155C(((iM14155C15 ^ iM14155C14) ^ iM14505n15) + iM14505n13, iArr[15], 8, iM14505n14);
        int iM14505n16 = m14505n(iM14155C14, 10);
        int iM14156D = AbstractC6317a.m14156D((((~i19) | i18) ^ i17) + i16, iArr[5], 1352829926, 8, i21);
        int iM14505n17 = m14505n(i18, 10);
        int iM14156D2 = AbstractC6317a.m14156D((((~iM14505n17) | i17) ^ iM14156D) + i21, iArr[14], 1352829926, 9, i19);
        int iM14505n18 = m14505n(i17, 10);
        int iM14156D3 = AbstractC6317a.m14156D((((~iM14505n18) | iM14156D) ^ iM14156D2) + i19, iArr[7], 1352829926, 9, iM14505n17);
        int iM14505n19 = m14505n(iM14156D, 10);
        int iM14156D4 = AbstractC6317a.m14156D((((~iM14505n19) | iM14156D2) ^ iM14156D3) + iM14505n17, iArr[0], 1352829926, 11, iM14505n18);
        int iM14505n20 = m14505n(iM14156D2, 10);
        int iM14156D5 = AbstractC6317a.m14156D((((~iM14505n20) | iM14156D3) ^ iM14156D4) + iM14505n18, iArr[9], 1352829926, 13, iM14505n19);
        int iM14505n21 = m14505n(iM14156D3, 10);
        int iM14156D6 = AbstractC6317a.m14156D((((~iM14505n21) | iM14156D4) ^ iM14156D5) + iM14505n19, iArr[2], 1352829926, 15, iM14505n20);
        int iM14505n22 = m14505n(iM14156D4, 10);
        int iM14156D7 = AbstractC6317a.m14156D((((~iM14505n22) | iM14156D5) ^ iM14156D6) + iM14505n20, iArr[11], 1352829926, 15, iM14505n21);
        int iM14505n23 = m14505n(iM14156D5, 10);
        int iM14156D8 = AbstractC6317a.m14156D((((~iM14505n23) | iM14156D6) ^ iM14156D7) + iM14505n21, iArr[4], 1352829926, 5, iM14505n22);
        int iM14505n24 = m14505n(iM14156D6, 10);
        int iM14156D9 = AbstractC6317a.m14156D((((~iM14505n24) | iM14156D7) ^ iM14156D8) + iM14505n22, iArr[13], 1352829926, 7, iM14505n23);
        int iM14505n25 = m14505n(iM14156D7, 10);
        int iM14156D10 = AbstractC6317a.m14156D((((~iM14505n25) | iM14156D8) ^ iM14156D9) + iM14505n23, iArr[6], 1352829926, 7, iM14505n24);
        int iM14505n26 = m14505n(iM14156D8, 10);
        int iM14156D11 = AbstractC6317a.m14156D((((~iM14505n26) | iM14156D9) ^ iM14156D10) + iM14505n24, iArr[15], 1352829926, 8, iM14505n25);
        int iM14505n27 = m14505n(iM14156D9, 10);
        int iM14156D12 = AbstractC6317a.m14156D((((~iM14505n27) | iM14156D10) ^ iM14156D11) + iM14505n25, iArr[8], 1352829926, 11, iM14505n26);
        int iM14505n28 = m14505n(iM14156D10, 10);
        int iM14156D13 = AbstractC6317a.m14156D((((~iM14505n28) | iM14156D11) ^ iM14156D12) + iM14505n26, iArr[1], 1352829926, 14, iM14505n27);
        int iM14505n29 = m14505n(iM14156D11, 10);
        int iM14156D14 = AbstractC6317a.m14156D((((~iM14505n29) | iM14156D12) ^ iM14156D13) + iM14505n27, iArr[10], 1352829926, 14, iM14505n28);
        int iM14505n30 = m14505n(iM14156D12, 10);
        int iM14156D15 = AbstractC6317a.m14156D((((~iM14505n30) | iM14156D13) ^ iM14156D14) + iM14505n28, iArr[3], 1352829926, 12, iM14505n29);
        int iM14505n31 = m14505n(iM14156D13, 10);
        int iM14156D16 = AbstractC6317a.m14156D((((~iM14505n31) | iM14156D14) ^ iM14156D15) + iM14505n29, iArr[12], 1352829926, 6, iM14505n30);
        int iM14505n32 = m14505n(iM14156D14, 10);
        int iM14156D17 = AbstractC6317a.m14156D(m14507q(iM14156D16, iM14155C15, iM14505n16) + iM14505n14, iArr[7], 1518500249, 7, iM14505n15);
        int iM14505n33 = m14505n(iM14155C15, 10);
        int iM14156D18 = AbstractC6317a.m14156D(m14507q(iM14156D17, iM14156D16, iM14505n33) + iM14505n15, iArr[4], 1518500249, 6, iM14505n16);
        int iM14505n34 = m14505n(iM14156D16, 10);
        int iM14156D19 = AbstractC6317a.m14156D(m14507q(iM14156D18, iM14156D17, iM14505n34) + iM14505n16, iArr[13], 1518500249, 8, iM14505n33);
        int iM14505n35 = m14505n(iM14156D17, 10);
        int iM14156D20 = AbstractC6317a.m14156D(m14507q(iM14156D19, iM14156D18, iM14505n35) + iM14505n33, iArr[1], 1518500249, 13, iM14505n34);
        int iM14505n36 = m14505n(iM14156D18, 10);
        int iM14156D21 = AbstractC6317a.m14156D(m14507q(iM14156D20, iM14156D19, iM14505n36) + iM14505n34, iArr[10], 1518500249, 11, iM14505n35);
        int iM14505n37 = m14505n(iM14156D19, 10);
        int iM14156D22 = AbstractC6317a.m14156D(m14507q(iM14156D21, iM14156D20, iM14505n37) + iM14505n35, iArr[6], 1518500249, 9, iM14505n36);
        int iM14505n38 = m14505n(iM14156D20, 10);
        int iM14156D23 = AbstractC6317a.m14156D(m14507q(iM14156D22, iM14156D21, iM14505n38) + iM14505n36, iArr[15], 1518500249, 7, iM14505n37);
        int iM14505n39 = m14505n(iM14156D21, 10);
        int iM14156D24 = AbstractC6317a.m14156D(m14507q(iM14156D23, iM14156D22, iM14505n39) + iM14505n37, iArr[3], 1518500249, 15, iM14505n38);
        int iM14505n40 = m14505n(iM14156D22, 10);
        int iM14156D25 = AbstractC6317a.m14156D(m14507q(iM14156D24, iM14156D23, iM14505n40) + iM14505n38, iArr[12], 1518500249, 7, iM14505n39);
        int iM14505n41 = m14505n(iM14156D23, 10);
        int iM14156D26 = AbstractC6317a.m14156D(m14507q(iM14156D25, iM14156D24, iM14505n41) + iM14505n39, iArr[0], 1518500249, 12, iM14505n40);
        int iM14505n42 = m14505n(iM14156D24, 10);
        int iM14156D27 = AbstractC6317a.m14156D(m14507q(iM14156D26, iM14156D25, iM14505n42) + iM14505n40, iArr[9], 1518500249, 15, iM14505n41);
        int iM14505n43 = m14505n(iM14156D25, 10);
        int iM14156D28 = AbstractC6317a.m14156D(m14507q(iM14156D27, iM14156D26, iM14505n43) + iM14505n41, iArr[5], 1518500249, 9, iM14505n42);
        int iM14505n44 = m14505n(iM14156D26, 10);
        int iM14156D29 = AbstractC6317a.m14156D(m14507q(iM14156D28, iM14156D27, iM14505n44) + iM14505n42, iArr[2], 1518500249, 11, iM14505n43);
        int iM14505n45 = m14505n(iM14156D27, 10);
        int iM14156D30 = AbstractC6317a.m14156D(m14507q(iM14156D29, iM14156D28, iM14505n45) + iM14505n43, iArr[14], 1518500249, 7, iM14505n44);
        int iM14505n46 = m14505n(iM14156D28, 10);
        int iM14156D31 = AbstractC6317a.m14156D(m14507q(iM14156D30, iM14156D29, iM14505n46) + iM14505n44, iArr[11], 1518500249, 13, iM14505n45);
        int iM14505n47 = m14505n(iM14156D29, 10);
        int iM14156D32 = AbstractC6317a.m14156D(m14507q(iM14156D31, iM14156D30, iM14505n47) + iM14505n45, iArr[8], 1518500249, 12, iM14505n46);
        int iM14505n48 = m14505n(iM14156D30, 10);
        int iM14156D33 = AbstractC6317a.m14156D(m14509s(iM14155C16, iM14156D15, iM14505n32) + iM14505n30, iArr[6], 1548603684, 9, iM14505n31);
        int iM14505n49 = m14505n(iM14156D15, 10);
        int iM14156D34 = AbstractC6317a.m14156D(m14509s(iM14156D33, iM14155C16, iM14505n49) + iM14505n31, iArr[11], 1548603684, 13, iM14505n32);
        int iM14505n50 = m14505n(iM14155C16, 10);
        int iM14156D35 = AbstractC6317a.m14156D(m14509s(iM14156D34, iM14156D33, iM14505n50) + iM14505n32, iArr[3], 1548603684, 15, iM14505n49);
        int iM14505n51 = m14505n(iM14156D33, 10);
        int iM14156D36 = AbstractC6317a.m14156D(m14509s(iM14156D35, iM14156D34, iM14505n51) + iM14505n49, iArr[7], 1548603684, 7, iM14505n50);
        int iM14505n52 = m14505n(iM14156D34, 10);
        int iM14156D37 = AbstractC6317a.m14156D(m14509s(iM14156D36, iM14156D35, iM14505n52) + iM14505n50, iArr[0], 1548603684, 12, iM14505n51);
        int iM14505n53 = m14505n(iM14156D35, 10);
        int iM14156D38 = AbstractC6317a.m14156D(m14509s(iM14156D37, iM14156D36, iM14505n53) + iM14505n51, iArr[13], 1548603684, 8, iM14505n52);
        int iM14505n54 = m14505n(iM14156D36, 10);
        int iM14156D39 = AbstractC6317a.m14156D(m14509s(iM14156D38, iM14156D37, iM14505n54) + iM14505n52, iArr[5], 1548603684, 9, iM14505n53);
        int iM14505n55 = m14505n(iM14156D37, 10);
        int iM14156D40 = AbstractC6317a.m14156D(m14509s(iM14156D39, iM14156D38, iM14505n55) + iM14505n53, iArr[10], 1548603684, 11, iM14505n54);
        int iM14505n56 = m14505n(iM14156D38, 10);
        int iM14156D41 = AbstractC6317a.m14156D(m14509s(iM14156D40, iM14156D39, iM14505n56) + iM14505n54, iArr[14], 1548603684, 7, iM14505n55);
        int iM14505n57 = m14505n(iM14156D39, 10);
        int iM14156D42 = AbstractC6317a.m14156D(m14509s(iM14156D41, iM14156D40, iM14505n57) + iM14505n55, iArr[15], 1548603684, 7, iM14505n56);
        int iM14505n58 = m14505n(iM14156D40, 10);
        int iM14156D43 = AbstractC6317a.m14156D(m14509s(iM14156D42, iM14156D41, iM14505n58) + iM14505n56, iArr[8], 1548603684, 12, iM14505n57);
        int iM14505n59 = m14505n(iM14156D41, 10);
        int iM14156D44 = AbstractC6317a.m14156D(m14509s(iM14156D43, iM14156D42, iM14505n59) + iM14505n57, iArr[12], 1548603684, 7, iM14505n58);
        int iM14505n60 = m14505n(iM14156D42, 10);
        int iM14156D45 = AbstractC6317a.m14156D(m14509s(iM14156D44, iM14156D43, iM14505n60) + iM14505n58, iArr[4], 1548603684, 6, iM14505n59);
        int iM14505n61 = m14505n(iM14156D43, 10);
        int iM14156D46 = AbstractC6317a.m14156D(m14509s(iM14156D45, iM14156D44, iM14505n61) + iM14505n59, iArr[9], 1548603684, 15, iM14505n60);
        int iM14505n62 = m14505n(iM14156D44, 10);
        int iM14156D47 = AbstractC6317a.m14156D(m14509s(iM14156D46, iM14156D45, iM14505n62) + iM14505n60, iArr[1], 1548603684, 13, iM14505n61);
        int iM14505n63 = m14505n(iM14156D45, 10);
        int iM14156D48 = AbstractC6317a.m14156D(m14509s(iM14156D47, iM14156D46, iM14505n63) + iM14505n61, iArr[2], 1548603684, 11, iM14505n62);
        int iM14505n64 = m14505n(iM14156D46, 10);
        int iM14156D49 = AbstractC6317a.m14156D((((~iM14156D31) | iM14156D32) ^ iM14505n64) + iM14505n46, iArr[3], 1859775393, 11, iM14505n47);
        int iM14505n65 = m14505n(iM14156D31, 10);
        int iM14156D50 = AbstractC6317a.m14156D((((~iM14156D32) | iM14156D49) ^ iM14505n65) + iM14505n47, iArr[10], 1859775393, 13, iM14505n64);
        int iM14505n66 = m14505n(iM14156D32, 10);
        int iM14156D51 = AbstractC6317a.m14156D((((~iM14156D49) | iM14156D50) ^ iM14505n66) + iM14505n64, iArr[14], 1859775393, 6, iM14505n65);
        int iM14505n67 = m14505n(iM14156D49, 10);
        int iM14156D52 = AbstractC6317a.m14156D((((~iM14156D50) | iM14156D51) ^ iM14505n67) + iM14505n65, iArr[4], 1859775393, 7, iM14505n66);
        int iM14505n68 = m14505n(iM14156D50, 10);
        int iM14156D53 = AbstractC6317a.m14156D((((~iM14156D51) | iM14156D52) ^ iM14505n68) + iM14505n66, iArr[9], 1859775393, 14, iM14505n67);
        int iM14505n69 = m14505n(iM14156D51, 10);
        int iM14156D54 = AbstractC6317a.m14156D((((~iM14156D52) | iM14156D53) ^ iM14505n69) + iM14505n67, iArr[15], 1859775393, 9, iM14505n68);
        int iM14505n70 = m14505n(iM14156D52, 10);
        int iM14156D55 = AbstractC6317a.m14156D((((~iM14156D53) | iM14156D54) ^ iM14505n70) + iM14505n68, iArr[8], 1859775393, 13, iM14505n69);
        int iM14505n71 = m14505n(iM14156D53, 10);
        int iM14156D56 = AbstractC6317a.m14156D((((~iM14156D54) | iM14156D55) ^ iM14505n71) + iM14505n69, iArr[1], 1859775393, 15, iM14505n70);
        int iM14505n72 = m14505n(iM14156D54, 10);
        int iM14156D57 = AbstractC6317a.m14156D((((~iM14156D55) | iM14156D56) ^ iM14505n72) + iM14505n70, iArr[2], 1859775393, 14, iM14505n71);
        int iM14505n73 = m14505n(iM14156D55, 10);
        int iM14156D58 = AbstractC6317a.m14156D((((~iM14156D56) | iM14156D57) ^ iM14505n73) + iM14505n71, iArr[7], 1859775393, 8, iM14505n72);
        int iM14505n74 = m14505n(iM14156D56, 10);
        int iM14156D59 = AbstractC6317a.m14156D((((~iM14156D57) | iM14156D58) ^ iM14505n74) + iM14505n72, iArr[0], 1859775393, 13, iM14505n73);
        int iM14505n75 = m14505n(iM14156D57, 10);
        int iM14156D60 = AbstractC6317a.m14156D((((~iM14156D58) | iM14156D59) ^ iM14505n75) + iM14505n73, iArr[6], 1859775393, 6, iM14505n74);
        int iM14505n76 = m14505n(iM14156D58, 10);
        int iM14156D61 = AbstractC6317a.m14156D((((~iM14156D59) | iM14156D60) ^ iM14505n76) + iM14505n74, iArr[13], 1859775393, 5, iM14505n75);
        int iM14505n77 = m14505n(iM14156D59, 10);
        int iM14156D62 = AbstractC6317a.m14156D((((~iM14156D60) | iM14156D61) ^ iM14505n77) + iM14505n75, iArr[11], 1859775393, 12, iM14505n76);
        int iM14505n78 = m14505n(iM14156D60, 10);
        int iM14156D63 = AbstractC6317a.m14156D((((~iM14156D61) | iM14156D62) ^ iM14505n78) + iM14505n76, iArr[5], 1859775393, 7, iM14505n77);
        int iM14505n79 = m14505n(iM14156D61, 10);
        int iM14156D64 = AbstractC6317a.m14156D((((~iM14156D62) | iM14156D63) ^ iM14505n79) + iM14505n77, iArr[12], 1859775393, 5, iM14505n78);
        int iM14505n80 = m14505n(iM14156D62, 10);
        int iM14156D65 = AbstractC6317a.m14156D((((~iM14156D47) | iM14156D48) ^ iM14505n48) + iM14505n62, iArr[15], 1836072691, 9, iM14505n63);
        int iM14505n81 = m14505n(iM14156D47, 10);
        int iM14156D66 = AbstractC6317a.m14156D((((~iM14156D48) | iM14156D65) ^ iM14505n81) + iM14505n63, iArr[5], 1836072691, 7, iM14505n48);
        int iM14505n82 = m14505n(iM14156D48, 10);
        int iM14156D67 = AbstractC6317a.m14156D((((~iM14156D65) | iM14156D66) ^ iM14505n82) + iM14505n48, iArr[1], 1836072691, 15, iM14505n81);
        int iM14505n83 = m14505n(iM14156D65, 10);
        int iM14156D68 = AbstractC6317a.m14156D((((~iM14156D66) | iM14156D67) ^ iM14505n83) + iM14505n81, iArr[3], 1836072691, 11, iM14505n82);
        int iM14505n84 = m14505n(iM14156D66, 10);
        int iM14156D69 = AbstractC6317a.m14156D((((~iM14156D67) | iM14156D68) ^ iM14505n84) + iM14505n82, iArr[7], 1836072691, 8, iM14505n83);
        int iM14505n85 = m14505n(iM14156D67, 10);
        int iM14156D70 = AbstractC6317a.m14156D((((~iM14156D68) | iM14156D69) ^ iM14505n85) + iM14505n83, iArr[14], 1836072691, 6, iM14505n84);
        int iM14505n86 = m14505n(iM14156D68, 10);
        int iM14156D71 = AbstractC6317a.m14156D((((~iM14156D69) | iM14156D70) ^ iM14505n86) + iM14505n84, iArr[6], 1836072691, 6, iM14505n85);
        int iM14505n87 = m14505n(iM14156D69, 10);
        int iM14156D72 = AbstractC6317a.m14156D((((~iM14156D70) | iM14156D71) ^ iM14505n87) + iM14505n85, iArr[9], 1836072691, 14, iM14505n86);
        int iM14505n88 = m14505n(iM14156D70, 10);
        int iM14156D73 = AbstractC6317a.m14156D(m14508r(iM14156D72, iM14156D71, iM14505n88) + iM14505n86, iArr[11], 1836072691, 12, iM14505n87);
        int iM14505n89 = m14505n(iM14156D71, 10);
        int iM14156D74 = AbstractC6317a.m14156D(m14508r(iM14156D73, iM14156D72, iM14505n89) + iM14505n87, iArr[8], 1836072691, 13, iM14505n88);
        int iM14505n90 = m14505n(iM14156D72, 10);
        int iM14156D75 = AbstractC6317a.m14156D(m14508r(iM14156D74, iM14156D73, iM14505n90) + iM14505n88, iArr[12], 1836072691, 5, iM14505n89);
        int iM14505n91 = m14505n(iM14156D73, 10);
        int iM14156D76 = AbstractC6317a.m14156D(m14508r(iM14156D75, iM14156D74, iM14505n91) + iM14505n89, iArr[2], 1836072691, 14, iM14505n90);
        int iM14505n92 = m14505n(iM14156D74, 10);
        int iM14156D77 = AbstractC6317a.m14156D(m14508r(iM14156D76, iM14156D75, iM14505n92) + iM14505n90, iArr[10], 1836072691, 13, iM14505n91);
        int iM14505n93 = m14505n(iM14156D75, 10);
        int iM14156D78 = AbstractC6317a.m14156D(m14508r(iM14156D77, iM14156D76, iM14505n93) + iM14505n91, iArr[0], 1836072691, 13, iM14505n92);
        int iM14505n94 = m14505n(iM14156D76, 10);
        int iM14156D79 = AbstractC6317a.m14156D(m14508r(iM14156D78, iM14156D77, iM14505n94) + iM14505n92, iArr[4], 1836072691, 7, iM14505n93);
        int iM14505n95 = m14505n(iM14156D77, 10);
        int iM14156D80 = AbstractC6317a.m14156D(m14508r(iM14156D79, iM14156D78, iM14505n95) + iM14505n93, iArr[13], 1836072691, 5, iM14505n94);
        int iM14505n96 = m14505n(iM14156D78, 10);
        int iM14156D81 = AbstractC6317a.m14156D(m14509s(iM14156D64, iM14156D63, iM14505n80) + iM14505n94, iArr[1], -1894007588, 11, iM14505n79);
        int iM14505n97 = m14505n(iM14156D63, 10);
        int iM14156D82 = AbstractC6317a.m14156D(m14509s(iM14156D81, iM14156D64, iM14505n97) + iM14505n79, iArr[9], -1894007588, 12, iM14505n80);
        int iM14505n98 = m14505n(iM14156D64, 10);
        int iM14156D83 = AbstractC6317a.m14156D(m14509s(iM14156D82, iM14156D81, iM14505n98) + iM14505n80, iArr[11], -1894007588, 14, iM14505n97);
        int iM14505n99 = m14505n(iM14156D81, 10);
        int iM14156D84 = AbstractC6317a.m14156D(m14509s(iM14156D83, iM14156D82, iM14505n99) + iM14505n97, iArr[10], -1894007588, 15, iM14505n98);
        int iM14505n100 = m14505n(iM14156D82, 10);
        int iM14156D85 = AbstractC6317a.m14156D(m14509s(iM14156D84, iM14156D83, iM14505n100) + iM14505n98, iArr[0], -1894007588, 14, iM14505n99);
        int iM14505n101 = m14505n(iM14156D83, 10);
        int iM14156D86 = AbstractC6317a.m14156D(m14509s(iM14156D85, iM14156D84, iM14505n101) + iM14505n99, iArr[8], -1894007588, 15, iM14505n100);
        int iM14505n102 = m14505n(iM14156D84, 10);
        int iM14156D87 = AbstractC6317a.m14156D(m14509s(iM14156D86, iM14156D85, iM14505n102) + iM14505n100, iArr[12], -1894007588, 9, iM14505n101);
        int iM14505n103 = m14505n(iM14156D85, 10);
        int iM14156D88 = AbstractC6317a.m14156D(m14509s(iM14156D87, iM14156D86, iM14505n103) + iM14505n101, iArr[4], -1894007588, 8, iM14505n102);
        int iM14505n104 = m14505n(iM14156D86, 10);
        int iM14156D89 = AbstractC6317a.m14156D(m14509s(iM14156D88, iM14156D87, iM14505n104) + iM14505n102, iArr[13], -1894007588, 9, iM14505n103);
        int iM14505n105 = m14505n(iM14156D87, 10);
        int iM14156D90 = AbstractC6317a.m14156D(m14509s(iM14156D89, iM14156D88, iM14505n105) + iM14505n103, iArr[3], -1894007588, 14, iM14505n104);
        int iM14505n106 = m14505n(iM14156D88, 10);
        int iM14156D91 = AbstractC6317a.m14156D(m14509s(iM14156D90, iM14156D89, iM14505n106) + iM14505n104, iArr[7], -1894007588, 5, iM14505n105);
        int iM14505n107 = m14505n(iM14156D89, 10);
        int iM14156D92 = AbstractC6317a.m14156D(m14509s(iM14156D91, iM14156D90, iM14505n107) + iM14505n105, iArr[15], -1894007588, 6, iM14505n106);
        int iM14505n108 = m14505n(iM14156D90, 10);
        int iM14156D93 = AbstractC6317a.m14156D(m14509s(iM14156D92, iM14156D91, iM14505n108) + iM14505n106, iArr[14], -1894007588, 8, iM14505n107);
        int iM14505n109 = m14505n(iM14156D91, 10);
        int iM14156D94 = AbstractC6317a.m14156D(m14509s(iM14156D93, iM14156D92, iM14505n109) + iM14505n107, iArr[5], -1894007588, 6, iM14505n108);
        int iM14505n110 = m14505n(iM14156D92, 10);
        int iM14156D95 = AbstractC6317a.m14156D(m14509s(iM14156D94, iM14156D93, iM14505n110) + iM14505n108, iArr[6], -1894007588, 5, iM14505n109);
        int iM14505n111 = m14505n(iM14156D93, 10);
        int iM14156D96 = AbstractC6317a.m14156D(m14509s(iM14156D95, iM14156D94, iM14505n111) + iM14505n109, iArr[2], -1894007588, 12, iM14505n110);
        int iM14505n112 = m14505n(iM14156D94, 10);
        int iM14156D97 = AbstractC6317a.m14156D(m14507q(iM14156D80, iM14156D79, iM14505n96) + iM14505n78, iArr[8], 2053994217, 15, iM14505n95);
        int iM14505n113 = m14505n(iM14156D79, 10);
        int iM14156D98 = AbstractC6317a.m14156D(m14507q(iM14156D97, iM14156D80, iM14505n113) + iM14505n95, iArr[6], 2053994217, 5, iM14505n96);
        int iM14505n114 = m14505n(iM14156D80, 10);
        int iM14156D99 = AbstractC6317a.m14156D(m14507q(iM14156D98, iM14156D97, iM14505n114) + iM14505n96, iArr[4], 2053994217, 8, iM14505n113);
        int iM14505n115 = m14505n(iM14156D97, 10);
        int iM14156D100 = AbstractC6317a.m14156D(m14507q(iM14156D99, iM14156D98, iM14505n115) + iM14505n113, iArr[1], 2053994217, 11, iM14505n114);
        int iM14505n116 = m14505n(iM14156D98, 10);
        int iM14156D101 = AbstractC6317a.m14156D(m14507q(iM14156D100, iM14156D99, iM14505n116) + iM14505n114, iArr[3], 2053994217, 14, iM14505n115);
        int iM14505n117 = m14505n(iM14156D99, 10);
        int iM14156D102 = AbstractC6317a.m14156D(m14507q(iM14156D101, iM14156D100, iM14505n117) + iM14505n115, iArr[11], 2053994217, 14, iM14505n116);
        int iM14505n118 = m14505n(iM14156D100, 10);
        int iM14156D103 = AbstractC6317a.m14156D(m14507q(iM14156D102, iM14156D101, iM14505n118) + iM14505n116, iArr[15], 2053994217, 6, iM14505n117);
        int iM14505n119 = m14505n(iM14156D101, 10);
        int iM14156D104 = AbstractC6317a.m14156D(m14507q(iM14156D103, iM14156D102, iM14505n119) + iM14505n117, iArr[0], 2053994217, 14, iM14505n118);
        int iM14505n120 = m14505n(iM14156D102, 10);
        int iM14156D105 = AbstractC6317a.m14156D(m14507q(iM14156D104, iM14156D103, iM14505n120) + iM14505n118, iArr[5], 2053994217, 6, iM14505n119);
        int iM14505n121 = m14505n(iM14156D103, 10);
        int iM14156D106 = AbstractC6317a.m14156D(m14507q(iM14156D105, iM14156D104, iM14505n121) + iM14505n119, iArr[12], 2053994217, 9, iM14505n120);
        int iM14505n122 = m14505n(iM14156D104, 10);
        int iM14156D107 = AbstractC6317a.m14156D(m14507q(iM14156D106, iM14156D105, iM14505n122) + iM14505n120, iArr[2], 2053994217, 12, iM14505n121);
        int iM14505n123 = m14505n(iM14156D105, 10);
        int iM14156D108 = AbstractC6317a.m14156D(m14507q(iM14156D107, iM14156D106, iM14505n123) + iM14505n121, iArr[13], 2053994217, 9, iM14505n122);
        int iM14505n124 = m14505n(iM14156D106, 10);
        int iM14156D109 = AbstractC6317a.m14156D(m14507q(iM14156D108, iM14156D107, iM14505n124) + iM14505n122, iArr[9], 2053994217, 12, iM14505n123);
        int iM14505n125 = m14505n(iM14156D107, 10);
        int iM14156D110 = AbstractC6317a.m14156D(m14507q(iM14156D109, iM14156D108, iM14505n125) + iM14505n123, iArr[7], 2053994217, 5, iM14505n124);
        int iM14505n126 = m14505n(iM14156D108, 10);
        int iM14156D111 = AbstractC6317a.m14156D(m14507q(iM14156D110, iM14156D109, iM14505n126) + iM14505n124, iArr[10], 2053994217, 15, iM14505n125);
        int iM14505n127 = m14505n(iM14156D109, 10);
        int iM14156D112 = AbstractC6317a.m14156D(m14507q(iM14156D111, iM14156D110, iM14505n127) + iM14505n125, iArr[14], 2053994217, 8, iM14505n126);
        int iM14505n128 = m14505n(iM14156D110, 10);
        int iM14156D113 = AbstractC6317a.m14156D(m14510t(iM14156D96, iM14156D111, iM14505n112) + iM14505n110, iArr[4], -1454113458, 9, iM14505n111);
        int iM14505n129 = m14505n(iM14156D111, 10);
        int iM14156D114 = AbstractC6317a.m14156D(m14510t(iM14156D113, iM14156D96, iM14505n129) + iM14505n111, iArr[0], -1454113458, 15, iM14505n112);
        int iM14505n130 = m14505n(iM14156D96, 10);
        int iM14156D115 = AbstractC6317a.m14156D(m14510t(iM14156D114, iM14156D113, iM14505n130) + iM14505n112, iArr[5], -1454113458, 5, iM14505n129);
        int iM14505n131 = m14505n(iM14156D113, 10);
        int iM14156D116 = AbstractC6317a.m14156D(m14510t(iM14156D115, iM14156D114, iM14505n131) + iM14505n129, iArr[9], -1454113458, 11, iM14505n130);
        int iM14505n132 = m14505n(iM14156D114, 10);
        int iM14156D117 = AbstractC6317a.m14156D(m14510t(iM14156D116, iM14156D115, iM14505n132) + iM14505n130, iArr[7], -1454113458, 6, iM14505n131);
        int iM14505n133 = m14505n(iM14156D115, 10);
        int iM14156D118 = AbstractC6317a.m14156D(m14510t(iM14156D117, iM14156D116, iM14505n133) + iM14505n131, iArr[12], -1454113458, 8, iM14505n132);
        int iM14505n134 = m14505n(iM14156D116, 10);
        int iM14156D119 = AbstractC6317a.m14156D(m14510t(iM14156D118, iM14156D117, iM14505n134) + iM14505n132, iArr[2], -1454113458, 13, iM14505n133);
        int iM14505n135 = m14505n(iM14156D117, 10);
        int iM14156D120 = AbstractC6317a.m14156D(m14510t(iM14156D119, iM14156D118, iM14505n135) + iM14505n133, iArr[10], -1454113458, 12, iM14505n134);
        int iM14505n136 = m14505n(iM14156D118, 10);
        int iM14156D121 = AbstractC6317a.m14156D(m14510t(iM14156D120, iM14156D119, iM14505n136) + iM14505n134, iArr[14], -1454113458, 5, iM14505n135);
        int iM14505n137 = m14505n(iM14156D119, 10);
        int iM14156D122 = AbstractC6317a.m14156D(m14510t(iM14156D121, iM14156D120, iM14505n137) + iM14505n135, iArr[1], -1454113458, 12, iM14505n136);
        int iM14505n138 = m14505n(iM14156D120, 10);
        int iM14156D123 = AbstractC6317a.m14156D(m14510t(iM14156D122, iM14156D121, iM14505n138) + iM14505n136, iArr[3], -1454113458, 13, iM14505n137);
        int iM14505n139 = m14505n(iM14156D121, 10);
        int iM14156D124 = AbstractC6317a.m14156D(m14510t(iM14156D123, iM14156D122, iM14505n139) + iM14505n137, iArr[8], -1454113458, 14, iM14505n138);
        int iM14505n140 = m14505n(iM14156D122, 10);
        int iM14156D125 = AbstractC6317a.m14156D(m14510t(iM14156D124, iM14156D123, iM14505n140) + iM14505n138, iArr[11], -1454113458, 11, iM14505n139);
        int iM14505n141 = m14505n(iM14156D123, 10);
        int iM14156D126 = AbstractC6317a.m14156D(m14510t(iM14156D125, iM14156D124, iM14505n141) + iM14505n139, iArr[6], -1454113458, 8, iM14505n140);
        int iM14505n142 = m14505n(iM14156D124, 10);
        int iM14156D127 = AbstractC6317a.m14156D(m14510t(iM14156D126, iM14156D125, iM14505n142) + iM14505n140, iArr[15], -1454113458, 5, iM14505n141);
        int iM14505n143 = m14505n(iM14156D125, 10);
        int iM14156D128 = AbstractC6317a.m14156D(m14510t(iM14156D127, iM14156D126, iM14505n143) + iM14505n141, iArr[13], -1454113458, 6, iM14505n142);
        int iM14505n144 = m14505n(iM14156D126, 10);
        int iM14155C17 = AbstractC6317a.m14155C(m14506p(iM14156D112, iM14156D95, iM14505n128) + iM14505n126, iArr[12], 8, iM14505n127);
        int iM14505n145 = m14505n(iM14156D95, 10);
        int iM14155C18 = AbstractC6317a.m14155C(m14506p(iM14155C17, iM14156D112, iM14505n145) + iM14505n127, iArr[15], 5, iM14505n128);
        int iM14505n146 = m14505n(iM14156D112, 10);
        int iM14155C19 = AbstractC6317a.m14155C(m14506p(iM14155C18, iM14155C17, iM14505n146) + iM14505n128, iArr[10], 12, iM14505n145);
        int iM14505n147 = m14505n(iM14155C17, 10);
        int iM14155C20 = AbstractC6317a.m14155C(m14506p(iM14155C19, iM14155C18, iM14505n147) + iM14505n145, iArr[4], 9, iM14505n146);
        int iM14505n148 = m14505n(iM14155C18, 10);
        int iM14155C21 = AbstractC6317a.m14155C(m14506p(iM14155C20, iM14155C19, iM14505n148) + iM14505n146, iArr[1], 12, iM14505n147);
        int iM14505n149 = m14505n(iM14155C19, 10);
        int iM14155C22 = AbstractC6317a.m14155C(m14506p(iM14155C21, iM14155C20, iM14505n149) + iM14505n147, iArr[5], 5, iM14505n148);
        int iM14505n150 = m14505n(iM14155C20, 10);
        int iM14155C23 = AbstractC6317a.m14155C(m14506p(iM14155C22, iM14155C21, iM14505n150) + iM14505n148, iArr[8], 14, iM14505n149);
        int iM14505n151 = m14505n(iM14155C21, 10);
        int iM14155C24 = AbstractC6317a.m14155C(m14506p(iM14155C23, iM14155C22, iM14505n151) + iM14505n149, iArr[7], 6, iM14505n150);
        int iM14505n152 = m14505n(iM14155C22, 10);
        int iM14155C25 = AbstractC6317a.m14155C(m14506p(iM14155C24, iM14155C23, iM14505n152) + iM14505n150, iArr[6], 8, iM14505n151);
        int iM14505n153 = m14505n(iM14155C23, 10);
        int iM14155C26 = AbstractC6317a.m14155C(m14506p(iM14155C25, iM14155C24, iM14505n153) + iM14505n151, iArr[2], 13, iM14505n152);
        int iM14505n154 = m14505n(iM14155C24, 10);
        int iM14155C27 = AbstractC6317a.m14155C(m14506p(iM14155C26, iM14155C25, iM14505n154) + iM14505n152, iArr[13], 6, iM14505n153);
        int iM14505n155 = m14505n(iM14155C25, 10);
        int iM14155C28 = AbstractC6317a.m14155C(m14506p(iM14155C27, iM14155C26, iM14505n155) + iM14505n153, iArr[14], 5, iM14505n154);
        int iM14505n156 = m14505n(iM14155C26, 10);
        int iM14155C29 = AbstractC6317a.m14155C(m14506p(iM14155C28, iM14155C27, iM14505n156) + iM14505n154, iArr[0], 15, iM14505n155);
        int iM14505n157 = m14505n(iM14155C27, 10);
        int iM14155C30 = AbstractC6317a.m14155C(m14506p(iM14155C29, iM14155C28, iM14505n157) + iM14505n155, iArr[3], 13, iM14505n156);
        int iM14505n158 = m14505n(iM14155C28, 10);
        int iM14155C31 = AbstractC6317a.m14155C(m14506p(iM14155C30, iM14155C29, iM14505n158) + iM14505n156, iArr[9], 11, iM14505n157);
        int iM14505n159 = m14505n(iM14155C29, 10);
        int iM14155C32 = AbstractC6317a.m14155C(m14506p(iM14155C31, iM14155C30, iM14505n159) + iM14505n157, iArr[11], 11, iM14505n158);
        int iM14505n160 = m14505n(iM14155C30, 10);
        this.f28579e += iM14505n142;
        this.f28580f += iM14156D128;
        this.f28582s += iM14156D127;
        this.f28571H += iM14505n144;
        this.f28572L += iM14505n159;
        this.f28573M += iM14505n158;
        this.f28574Q += iM14155C32;
        this.f28576X += iM14155C31;
        this.f28577Y += iM14505n160;
        this.f28578Z += iM14505n143;
        this.f28581h2 = 0;
        for (int i23 = 0; i23 != iArr.length; i23++) {
            iArr[i23] = 0;
        }
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: l */
    public final void mo14390l(long j11) {
        if (this.f28581h2 > 14) {
            mo14389k();
        }
        int[] iArr = this.f28575V1;
        iArr[14] = (int) j11;
        iArr[15] = (int) (j11 >>> 32);
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: m */
    public final void mo14391m(int i11, byte[] bArr) {
        int i12 = this.f28581h2;
        this.f28581h2 = i12 + 1;
        this.f28575V1[i12] = AbstractC1064d.m2621I(i11, bArr);
        if (this.f28581h2 == 16) {
            mo14389k();
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m14511o(C6514y c6514y) {
        m14427a(c6514y);
        this.f28579e = c6514y.f28579e;
        this.f28580f = c6514y.f28580f;
        this.f28582s = c6514y.f28582s;
        this.f28571H = c6514y.f28571H;
        this.f28572L = c6514y.f28572L;
        this.f28573M = c6514y.f28573M;
        this.f28574Q = c6514y.f28574Q;
        this.f28576X = c6514y.f28576X;
        this.f28577Y = c6514y.f28577Y;
        this.f28578Z = c6514y.f28578Z;
        int[] iArr = c6514y.f28575V1;
        System.arraycopy(iArr, 0, this.f28575V1, 0, iArr.length);
        this.f28581h2 = c6514y.f28581h2;
    }

    @Override // l00.AbstractC6492j, h00.InterfaceC5263v
    public final void reset() {
        super.reset();
        this.f28579e = 1732584193;
        this.f28580f = -271733879;
        this.f28582s = -1732584194;
        this.f28571H = 271733878;
        this.f28572L = -1009589776;
        this.f28573M = 1985229328;
        this.f28574Q = -19088744;
        this.f28576X = -1985229329;
        this.f28577Y = 19088743;
        this.f28578Z = 1009589775;
        this.f28581h2 = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f28575V1;
            if (i11 == iArr.length) {
                return;
            }
            iArr[i11] = 0;
            i11++;
        }
    }

    public C6514y(C6514y c6514y) {
        super(c6514y.f28429a);
        this.f28575V1 = new int[16];
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        m14511o(c6514y);
    }
}
