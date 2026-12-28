package l00;

import b50.AbstractC1064d;
import b50.InterfaceC1065e;
import h00.AbstractC5254o;
import h00.EnumC5244j;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: l00.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C6512w extends AbstractC6492j {

    /* JADX INFO: renamed from: H */
    public int f28554H;

    /* JADX INFO: renamed from: L */
    public int f28555L;

    /* JADX INFO: renamed from: M */
    public final int[] f28556M;

    /* JADX INFO: renamed from: Q */
    public int f28557Q;

    /* JADX INFO: renamed from: e */
    public int f28558e;

    /* JADX INFO: renamed from: f */
    public int f28559f;

    /* JADX INFO: renamed from: s */
    public int f28560s;

    public C6512w() {
        this(EnumC5244j.ANY);
    }

    /* JADX INFO: renamed from: n */
    public static int m14488n(int i11, int i12) {
        return (i11 >>> (32 - i12)) | (i11 << i12);
    }

    /* JADX INFO: renamed from: p */
    public static int m14489p(int i11, int i12, int i13) {
        return (i11 ^ i12) ^ i13;
    }

    /* JADX INFO: renamed from: q */
    public static int m14490q(int i11, int i12, int i13) {
        return ((~i11) & i13) | (i12 & i11);
    }

    /* JADX INFO: renamed from: r */
    public static int m14491r(int i11, int i12, int i13) {
        return (i11 | (~i12)) ^ i13;
    }

    /* JADX INFO: renamed from: s */
    public static int m14492s(int i11, int i12, int i13) {
        return (i11 & i13) | (i12 & (~i13));
    }

    /* JADX INFO: renamed from: t */
    public static int m14493t(int i11, int i12, int i13) {
        return i11 ^ (i12 | (~i13));
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "RIPEMD160";
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        m14428j();
        AbstractC1064d.m2618F(this.f28558e, i11, bArr);
        AbstractC1064d.m2618F(this.f28559f, i11 + 4, bArr);
        AbstractC1064d.m2618F(this.f28560s, i11 + 8, bArr);
        AbstractC1064d.m2618F(this.f28554H, i11 + 12, bArr);
        AbstractC1064d.m2618F(this.f28555L, i11 + 16, bArr);
        reset();
        return 20;
    }

    @Override // b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C6512w(this);
    }

    @Override // b50.InterfaceC1065e
    /* JADX INFO: renamed from: f */
    public final void mo2666f(InterfaceC1065e interfaceC1065e) {
        m14494o((C6512w) interfaceC1065e);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return 20;
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: k */
    public final void mo14389k() {
        int i11 = this.f28558e;
        int i12 = this.f28559f;
        int i13 = this.f28560s;
        int i14 = this.f28554H;
        int i15 = this.f28555L;
        int[] iArr = this.f28556M;
        int iM14182z = AbstractC6317a.m14182z(((i12 ^ i13) ^ i14) + i11, iArr[0], 11, i15);
        int iM14488n = m14488n(i13, 10);
        int iM14182z2 = AbstractC6317a.m14182z(((iM14182z ^ i12) ^ iM14488n) + i15, iArr[1], 14, i14);
        int iM14488n2 = m14488n(i12, 10);
        int iM14182z3 = AbstractC6317a.m14182z(((iM14182z2 ^ iM14182z) ^ iM14488n2) + i14, iArr[2], 15, iM14488n);
        int iM14488n3 = m14488n(iM14182z, 10);
        int iM14182z4 = AbstractC6317a.m14182z(((iM14182z3 ^ iM14182z2) ^ iM14488n3) + iM14488n, iArr[3], 12, iM14488n2);
        int iM14488n4 = m14488n(iM14182z2, 10);
        int iM14182z5 = AbstractC6317a.m14182z(((iM14182z4 ^ iM14182z3) ^ iM14488n4) + iM14488n2, iArr[4], 5, iM14488n3);
        int iM14488n5 = m14488n(iM14182z3, 10);
        int iM14182z6 = AbstractC6317a.m14182z(((iM14182z5 ^ iM14182z4) ^ iM14488n5) + iM14488n3, iArr[5], 8, iM14488n4);
        int iM14488n6 = m14488n(iM14182z4, 10);
        int iM14182z7 = AbstractC6317a.m14182z(((iM14182z6 ^ iM14182z5) ^ iM14488n6) + iM14488n4, iArr[6], 7, iM14488n5);
        int iM14488n7 = m14488n(iM14182z5, 10);
        int iM14182z8 = AbstractC6317a.m14182z(((iM14182z7 ^ iM14182z6) ^ iM14488n7) + iM14488n5, iArr[7], 9, iM14488n6);
        int iM14488n8 = m14488n(iM14182z6, 10);
        int iM14182z9 = AbstractC6317a.m14182z(((iM14182z8 ^ iM14182z7) ^ iM14488n8) + iM14488n6, iArr[8], 11, iM14488n7);
        int iM14488n9 = m14488n(iM14182z7, 10);
        int iM14182z10 = AbstractC6317a.m14182z(((iM14182z9 ^ iM14182z8) ^ iM14488n9) + iM14488n7, iArr[9], 13, iM14488n8);
        int iM14488n10 = m14488n(iM14182z8, 10);
        int iM14182z11 = AbstractC6317a.m14182z(((iM14182z10 ^ iM14182z9) ^ iM14488n10) + iM14488n8, iArr[10], 14, iM14488n9);
        int iM14488n11 = m14488n(iM14182z9, 10);
        int iM14182z12 = AbstractC6317a.m14182z(((iM14182z11 ^ iM14182z10) ^ iM14488n11) + iM14488n9, iArr[11], 15, iM14488n10);
        int iM14488n12 = m14488n(iM14182z10, 10);
        int iM14182z13 = AbstractC6317a.m14182z(((iM14182z12 ^ iM14182z11) ^ iM14488n12) + iM14488n10, iArr[12], 6, iM14488n11);
        int iM14488n13 = m14488n(iM14182z11, 10);
        int iM14182z14 = AbstractC6317a.m14182z(((iM14182z13 ^ iM14182z12) ^ iM14488n13) + iM14488n11, iArr[13], 7, iM14488n12);
        int iM14488n14 = m14488n(iM14182z12, 10);
        int iM14182z15 = AbstractC6317a.m14182z(((iM14182z14 ^ iM14182z13) ^ iM14488n14) + iM14488n12, iArr[14], 9, iM14488n13);
        int iM14488n15 = m14488n(iM14182z13, 10);
        int iM14182z16 = AbstractC6317a.m14182z(((iM14182z15 ^ iM14182z14) ^ iM14488n15) + iM14488n13, iArr[15], 8, iM14488n14);
        int iM14488n16 = m14488n(iM14182z14, 10);
        int iM14153A = AbstractC6317a.m14153A((((~i14) | i13) ^ i12) + i11, iArr[5], 1352829926, 8, i15);
        int iM14488n17 = m14488n(i13, 10);
        int iM14153A2 = AbstractC6317a.m14153A((((~iM14488n17) | i12) ^ iM14153A) + i15, iArr[14], 1352829926, 9, i14);
        int iM14488n18 = m14488n(i12, 10);
        int iM14153A3 = AbstractC6317a.m14153A((((~iM14488n18) | iM14153A) ^ iM14153A2) + i14, iArr[7], 1352829926, 9, iM14488n17);
        int iM14488n19 = m14488n(iM14153A, 10);
        int iM14153A4 = AbstractC6317a.m14153A((((~iM14488n19) | iM14153A2) ^ iM14153A3) + iM14488n17, iArr[0], 1352829926, 11, iM14488n18);
        int iM14488n20 = m14488n(iM14153A2, 10);
        int iM14153A5 = AbstractC6317a.m14153A((((~iM14488n20) | iM14153A3) ^ iM14153A4) + iM14488n18, iArr[9], 1352829926, 13, iM14488n19);
        int iM14488n21 = m14488n(iM14153A3, 10);
        int iM14153A6 = AbstractC6317a.m14153A((((~iM14488n21) | iM14153A4) ^ iM14153A5) + iM14488n19, iArr[2], 1352829926, 15, iM14488n20);
        int iM14488n22 = m14488n(iM14153A4, 10);
        int iM14153A7 = AbstractC6317a.m14153A((((~iM14488n22) | iM14153A5) ^ iM14153A6) + iM14488n20, iArr[11], 1352829926, 15, iM14488n21);
        int iM14488n23 = m14488n(iM14153A5, 10);
        int iM14153A8 = AbstractC6317a.m14153A((((~iM14488n23) | iM14153A6) ^ iM14153A7) + iM14488n21, iArr[4], 1352829926, 5, iM14488n22);
        int iM14488n24 = m14488n(iM14153A6, 10);
        int iM14153A9 = AbstractC6317a.m14153A((((~iM14488n24) | iM14153A7) ^ iM14153A8) + iM14488n22, iArr[13], 1352829926, 7, iM14488n23);
        int iM14488n25 = m14488n(iM14153A7, 10);
        int iM14153A10 = AbstractC6317a.m14153A((((~iM14488n25) | iM14153A8) ^ iM14153A9) + iM14488n23, iArr[6], 1352829926, 7, iM14488n24);
        int iM14488n26 = m14488n(iM14153A8, 10);
        int iM14153A11 = AbstractC6317a.m14153A((((~iM14488n26) | iM14153A9) ^ iM14153A10) + iM14488n24, iArr[15], 1352829926, 8, iM14488n25);
        int iM14488n27 = m14488n(iM14153A9, 10);
        int iM14153A12 = AbstractC6317a.m14153A((((~iM14488n27) | iM14153A10) ^ iM14153A11) + iM14488n25, iArr[8], 1352829926, 11, iM14488n26);
        int iM14488n28 = m14488n(iM14153A10, 10);
        int iM14153A13 = AbstractC6317a.m14153A((((~iM14488n28) | iM14153A11) ^ iM14153A12) + iM14488n26, iArr[1], 1352829926, 14, iM14488n27);
        int iM14488n29 = m14488n(iM14153A11, 10);
        int iM14153A14 = AbstractC6317a.m14153A((((~iM14488n29) | iM14153A12) ^ iM14153A13) + iM14488n27, iArr[10], 1352829926, 14, iM14488n28);
        int iM14488n30 = m14488n(iM14153A12, 10);
        int iM14153A15 = AbstractC6317a.m14153A((((~iM14488n30) | iM14153A13) ^ iM14153A14) + iM14488n28, iArr[3], 1352829926, 12, iM14488n29);
        int iM14488n31 = m14488n(iM14153A13, 10);
        int iM14153A16 = AbstractC6317a.m14153A((((~iM14488n31) | iM14153A14) ^ iM14153A15) + iM14488n29, iArr[12], 1352829926, 6, iM14488n30);
        int iM14488n32 = m14488n(iM14153A14, 10);
        int iM14153A17 = AbstractC6317a.m14153A(m14490q(iM14182z16, iM14182z15, iM14488n16) + iM14488n14, iArr[7], 1518500249, 7, iM14488n15);
        int iM14488n33 = m14488n(iM14182z15, 10);
        int iM14153A18 = AbstractC6317a.m14153A(m14490q(iM14153A17, iM14182z16, iM14488n33) + iM14488n15, iArr[4], 1518500249, 6, iM14488n16);
        int iM14488n34 = m14488n(iM14182z16, 10);
        int iM14153A19 = AbstractC6317a.m14153A(m14490q(iM14153A18, iM14153A17, iM14488n34) + iM14488n16, iArr[13], 1518500249, 8, iM14488n33);
        int iM14488n35 = m14488n(iM14153A17, 10);
        int iM14153A20 = AbstractC6317a.m14153A(m14490q(iM14153A19, iM14153A18, iM14488n35) + iM14488n33, iArr[1], 1518500249, 13, iM14488n34);
        int iM14488n36 = m14488n(iM14153A18, 10);
        int iM14153A21 = AbstractC6317a.m14153A(m14490q(iM14153A20, iM14153A19, iM14488n36) + iM14488n34, iArr[10], 1518500249, 11, iM14488n35);
        int iM14488n37 = m14488n(iM14153A19, 10);
        int iM14153A22 = AbstractC6317a.m14153A(m14490q(iM14153A21, iM14153A20, iM14488n37) + iM14488n35, iArr[6], 1518500249, 9, iM14488n36);
        int iM14488n38 = m14488n(iM14153A20, 10);
        int iM14153A23 = AbstractC6317a.m14153A(m14490q(iM14153A22, iM14153A21, iM14488n38) + iM14488n36, iArr[15], 1518500249, 7, iM14488n37);
        int iM14488n39 = m14488n(iM14153A21, 10);
        int iM14153A24 = AbstractC6317a.m14153A(m14490q(iM14153A23, iM14153A22, iM14488n39) + iM14488n37, iArr[3], 1518500249, 15, iM14488n38);
        int iM14488n40 = m14488n(iM14153A22, 10);
        int iM14153A25 = AbstractC6317a.m14153A(m14490q(iM14153A24, iM14153A23, iM14488n40) + iM14488n38, iArr[12], 1518500249, 7, iM14488n39);
        int iM14488n41 = m14488n(iM14153A23, 10);
        int iM14153A26 = AbstractC6317a.m14153A(m14490q(iM14153A25, iM14153A24, iM14488n41) + iM14488n39, iArr[0], 1518500249, 12, iM14488n40);
        int iM14488n42 = m14488n(iM14153A24, 10);
        int iM14153A27 = AbstractC6317a.m14153A(m14490q(iM14153A26, iM14153A25, iM14488n42) + iM14488n40, iArr[9], 1518500249, 15, iM14488n41);
        int iM14488n43 = m14488n(iM14153A25, 10);
        int iM14153A28 = AbstractC6317a.m14153A(m14490q(iM14153A27, iM14153A26, iM14488n43) + iM14488n41, iArr[5], 1518500249, 9, iM14488n42);
        int iM14488n44 = m14488n(iM14153A26, 10);
        int iM14153A29 = AbstractC6317a.m14153A(m14490q(iM14153A28, iM14153A27, iM14488n44) + iM14488n42, iArr[2], 1518500249, 11, iM14488n43);
        int iM14488n45 = m14488n(iM14153A27, 10);
        int iM14153A30 = AbstractC6317a.m14153A(m14490q(iM14153A29, iM14153A28, iM14488n45) + iM14488n43, iArr[14], 1518500249, 7, iM14488n44);
        int iM14488n46 = m14488n(iM14153A28, 10);
        int iM14153A31 = AbstractC6317a.m14153A(m14490q(iM14153A30, iM14153A29, iM14488n46) + iM14488n44, iArr[11], 1518500249, 13, iM14488n45);
        int iM14488n47 = m14488n(iM14153A29, 10);
        int iM14153A32 = AbstractC6317a.m14153A(m14490q(iM14153A31, iM14153A30, iM14488n47) + iM14488n45, iArr[8], 1518500249, 12, iM14488n46);
        int iM14488n48 = m14488n(iM14153A30, 10);
        int iM14153A33 = AbstractC6317a.m14153A(m14492s(iM14153A16, iM14153A15, iM14488n32) + iM14488n30, iArr[6], 1548603684, 9, iM14488n31);
        int iM14488n49 = m14488n(iM14153A15, 10);
        int iM14153A34 = AbstractC6317a.m14153A(m14492s(iM14153A33, iM14153A16, iM14488n49) + iM14488n31, iArr[11], 1548603684, 13, iM14488n32);
        int iM14488n50 = m14488n(iM14153A16, 10);
        int iM14153A35 = AbstractC6317a.m14153A(m14492s(iM14153A34, iM14153A33, iM14488n50) + iM14488n32, iArr[3], 1548603684, 15, iM14488n49);
        int iM14488n51 = m14488n(iM14153A33, 10);
        int iM14153A36 = AbstractC6317a.m14153A(m14492s(iM14153A35, iM14153A34, iM14488n51) + iM14488n49, iArr[7], 1548603684, 7, iM14488n50);
        int iM14488n52 = m14488n(iM14153A34, 10);
        int iM14153A37 = AbstractC6317a.m14153A(m14492s(iM14153A36, iM14153A35, iM14488n52) + iM14488n50, iArr[0], 1548603684, 12, iM14488n51);
        int iM14488n53 = m14488n(iM14153A35, 10);
        int iM14153A38 = AbstractC6317a.m14153A(m14492s(iM14153A37, iM14153A36, iM14488n53) + iM14488n51, iArr[13], 1548603684, 8, iM14488n52);
        int iM14488n54 = m14488n(iM14153A36, 10);
        int iM14153A39 = AbstractC6317a.m14153A(m14492s(iM14153A38, iM14153A37, iM14488n54) + iM14488n52, iArr[5], 1548603684, 9, iM14488n53);
        int iM14488n55 = m14488n(iM14153A37, 10);
        int iM14153A40 = AbstractC6317a.m14153A(m14492s(iM14153A39, iM14153A38, iM14488n55) + iM14488n53, iArr[10], 1548603684, 11, iM14488n54);
        int iM14488n56 = m14488n(iM14153A38, 10);
        int iM14153A41 = AbstractC6317a.m14153A(m14492s(iM14153A40, iM14153A39, iM14488n56) + iM14488n54, iArr[14], 1548603684, 7, iM14488n55);
        int iM14488n57 = m14488n(iM14153A39, 10);
        int iM14153A42 = AbstractC6317a.m14153A(m14492s(iM14153A41, iM14153A40, iM14488n57) + iM14488n55, iArr[15], 1548603684, 7, iM14488n56);
        int iM14488n58 = m14488n(iM14153A40, 10);
        int iM14153A43 = AbstractC6317a.m14153A(m14492s(iM14153A42, iM14153A41, iM14488n58) + iM14488n56, iArr[8], 1548603684, 12, iM14488n57);
        int iM14488n59 = m14488n(iM14153A41, 10);
        int iM14153A44 = AbstractC6317a.m14153A(m14492s(iM14153A43, iM14153A42, iM14488n59) + iM14488n57, iArr[12], 1548603684, 7, iM14488n58);
        int iM14488n60 = m14488n(iM14153A42, 10);
        int iM14153A45 = AbstractC6317a.m14153A(m14492s(iM14153A44, iM14153A43, iM14488n60) + iM14488n58, iArr[4], 1548603684, 6, iM14488n59);
        int iM14488n61 = m14488n(iM14153A43, 10);
        int iM14153A46 = AbstractC6317a.m14153A(m14492s(iM14153A45, iM14153A44, iM14488n61) + iM14488n59, iArr[9], 1548603684, 15, iM14488n60);
        int iM14488n62 = m14488n(iM14153A44, 10);
        int iM14153A47 = AbstractC6317a.m14153A(m14492s(iM14153A46, iM14153A45, iM14488n62) + iM14488n60, iArr[1], 1548603684, 13, iM14488n61);
        int iM14488n63 = m14488n(iM14153A45, 10);
        int iM14153A48 = AbstractC6317a.m14153A(m14492s(iM14153A47, iM14153A46, iM14488n63) + iM14488n61, iArr[2], 1548603684, 11, iM14488n62);
        int iM14488n64 = m14488n(iM14153A46, 10);
        int iM14153A49 = AbstractC6317a.m14153A((((~iM14153A31) | iM14153A32) ^ iM14488n48) + iM14488n46, iArr[3], 1859775393, 11, iM14488n47);
        int iM14488n65 = m14488n(iM14153A31, 10);
        int iM14153A50 = AbstractC6317a.m14153A((((~iM14153A32) | iM14153A49) ^ iM14488n65) + iM14488n47, iArr[10], 1859775393, 13, iM14488n48);
        int iM14488n66 = m14488n(iM14153A32, 10);
        int iM14153A51 = AbstractC6317a.m14153A((((~iM14153A49) | iM14153A50) ^ iM14488n66) + iM14488n48, iArr[14], 1859775393, 6, iM14488n65);
        int iM14488n67 = m14488n(iM14153A49, 10);
        int iM14153A52 = AbstractC6317a.m14153A((((~iM14153A50) | iM14153A51) ^ iM14488n67) + iM14488n65, iArr[4], 1859775393, 7, iM14488n66);
        int iM14488n68 = m14488n(iM14153A50, 10);
        int iM14153A53 = AbstractC6317a.m14153A((((~iM14153A51) | iM14153A52) ^ iM14488n68) + iM14488n66, iArr[9], 1859775393, 14, iM14488n67);
        int iM14488n69 = m14488n(iM14153A51, 10);
        int iM14153A54 = AbstractC6317a.m14153A((((~iM14153A52) | iM14153A53) ^ iM14488n69) + iM14488n67, iArr[15], 1859775393, 9, iM14488n68);
        int iM14488n70 = m14488n(iM14153A52, 10);
        int iM14153A55 = AbstractC6317a.m14153A((((~iM14153A53) | iM14153A54) ^ iM14488n70) + iM14488n68, iArr[8], 1859775393, 13, iM14488n69);
        int iM14488n71 = m14488n(iM14153A53, 10);
        int iM14153A56 = AbstractC6317a.m14153A((((~iM14153A54) | iM14153A55) ^ iM14488n71) + iM14488n69, iArr[1], 1859775393, 15, iM14488n70);
        int iM14488n72 = m14488n(iM14153A54, 10);
        int iM14153A57 = AbstractC6317a.m14153A((((~iM14153A55) | iM14153A56) ^ iM14488n72) + iM14488n70, iArr[2], 1859775393, 14, iM14488n71);
        int iM14488n73 = m14488n(iM14153A55, 10);
        int iM14153A58 = AbstractC6317a.m14153A((((~iM14153A56) | iM14153A57) ^ iM14488n73) + iM14488n71, iArr[7], 1859775393, 8, iM14488n72);
        int iM14488n74 = m14488n(iM14153A56, 10);
        int iM14153A59 = AbstractC6317a.m14153A((((~iM14153A57) | iM14153A58) ^ iM14488n74) + iM14488n72, iArr[0], 1859775393, 13, iM14488n73);
        int iM14488n75 = m14488n(iM14153A57, 10);
        int iM14153A60 = AbstractC6317a.m14153A((((~iM14153A58) | iM14153A59) ^ iM14488n75) + iM14488n73, iArr[6], 1859775393, 6, iM14488n74);
        int iM14488n76 = m14488n(iM14153A58, 10);
        int iM14153A61 = AbstractC6317a.m14153A((((~iM14153A59) | iM14153A60) ^ iM14488n76) + iM14488n74, iArr[13], 1859775393, 5, iM14488n75);
        int iM14488n77 = m14488n(iM14153A59, 10);
        int iM14153A62 = AbstractC6317a.m14153A((((~iM14153A60) | iM14153A61) ^ iM14488n77) + iM14488n75, iArr[11], 1859775393, 12, iM14488n76);
        int iM14488n78 = m14488n(iM14153A60, 10);
        int iM14153A63 = AbstractC6317a.m14153A((((~iM14153A61) | iM14153A62) ^ iM14488n78) + iM14488n76, iArr[5], 1859775393, 7, iM14488n77);
        int iM14488n79 = m14488n(iM14153A61, 10);
        int iM14153A64 = AbstractC6317a.m14153A((((~iM14153A62) | iM14153A63) ^ iM14488n79) + iM14488n77, iArr[12], 1859775393, 5, iM14488n78);
        int iM14488n80 = m14488n(iM14153A62, 10);
        int iM14153A65 = AbstractC6317a.m14153A((((~iM14153A47) | iM14153A48) ^ iM14488n64) + iM14488n62, iArr[15], 1836072691, 9, iM14488n63);
        int iM14488n81 = m14488n(iM14153A47, 10);
        int iM14153A66 = AbstractC6317a.m14153A((((~iM14153A48) | iM14153A65) ^ iM14488n81) + iM14488n63, iArr[5], 1836072691, 7, iM14488n64);
        int iM14488n82 = m14488n(iM14153A48, 10);
        int iM14153A67 = AbstractC6317a.m14153A((((~iM14153A65) | iM14153A66) ^ iM14488n82) + iM14488n64, iArr[1], 1836072691, 15, iM14488n81);
        int iM14488n83 = m14488n(iM14153A65, 10);
        int iM14153A68 = AbstractC6317a.m14153A((((~iM14153A66) | iM14153A67) ^ iM14488n83) + iM14488n81, iArr[3], 1836072691, 11, iM14488n82);
        int iM14488n84 = m14488n(iM14153A66, 10);
        int iM14153A69 = AbstractC6317a.m14153A((((~iM14153A67) | iM14153A68) ^ iM14488n84) + iM14488n82, iArr[7], 1836072691, 8, iM14488n83);
        int iM14488n85 = m14488n(iM14153A67, 10);
        int iM14153A70 = AbstractC6317a.m14153A((((~iM14153A68) | iM14153A69) ^ iM14488n85) + iM14488n83, iArr[14], 1836072691, 6, iM14488n84);
        int iM14488n86 = m14488n(iM14153A68, 10);
        int iM14153A71 = AbstractC6317a.m14153A((((~iM14153A69) | iM14153A70) ^ iM14488n86) + iM14488n84, iArr[6], 1836072691, 6, iM14488n85);
        int iM14488n87 = m14488n(iM14153A69, 10);
        int iM14153A72 = AbstractC6317a.m14153A((((~iM14153A70) | iM14153A71) ^ iM14488n87) + iM14488n85, iArr[9], 1836072691, 14, iM14488n86);
        int iM14488n88 = m14488n(iM14153A70, 10);
        int iM14153A73 = AbstractC6317a.m14153A((((~iM14153A71) | iM14153A72) ^ iM14488n88) + iM14488n86, iArr[11], 1836072691, 12, iM14488n87);
        int iM14488n89 = m14488n(iM14153A71, 10);
        int iM14153A74 = AbstractC6317a.m14153A((((~iM14153A72) | iM14153A73) ^ iM14488n89) + iM14488n87, iArr[8], 1836072691, 13, iM14488n88);
        int iM14488n90 = m14488n(iM14153A72, 10);
        int iM14153A75 = AbstractC6317a.m14153A((((~iM14153A73) | iM14153A74) ^ iM14488n90) + iM14488n88, iArr[12], 1836072691, 5, iM14488n89);
        int iM14488n91 = m14488n(iM14153A73, 10);
        int iM14153A76 = AbstractC6317a.m14153A((((~iM14153A74) | iM14153A75) ^ iM14488n91) + iM14488n89, iArr[2], 1836072691, 14, iM14488n90);
        int iM14488n92 = m14488n(iM14153A74, 10);
        int iM14153A77 = AbstractC6317a.m14153A((((~iM14153A75) | iM14153A76) ^ iM14488n92) + iM14488n90, iArr[10], 1836072691, 13, iM14488n91);
        int iM14488n93 = m14488n(iM14153A75, 10);
        int iM14153A78 = AbstractC6317a.m14153A(m14491r(iM14153A77, iM14153A76, iM14488n93) + iM14488n91, iArr[0], 1836072691, 13, iM14488n92);
        int iM14488n94 = m14488n(iM14153A76, 10);
        int iM14153A79 = AbstractC6317a.m14153A(m14491r(iM14153A78, iM14153A77, iM14488n94) + iM14488n92, iArr[4], 1836072691, 7, iM14488n93);
        int iM14488n95 = m14488n(iM14153A77, 10);
        int iM14153A80 = AbstractC6317a.m14153A(m14491r(iM14153A79, iM14153A78, iM14488n95) + iM14488n93, iArr[13], 1836072691, 5, iM14488n94);
        int iM14488n96 = m14488n(iM14153A78, 10);
        int iM14153A81 = AbstractC6317a.m14153A(m14492s(iM14153A64, iM14153A63, iM14488n80) + iM14488n78, iArr[1], -1894007588, 11, iM14488n79);
        int iM14488n97 = m14488n(iM14153A63, 10);
        int iM14153A82 = AbstractC6317a.m14153A(m14492s(iM14153A81, iM14153A64, iM14488n97) + iM14488n79, iArr[9], -1894007588, 12, iM14488n80);
        int iM14488n98 = m14488n(iM14153A64, 10);
        int iM14153A83 = AbstractC6317a.m14153A(m14492s(iM14153A82, iM14153A81, iM14488n98) + iM14488n80, iArr[11], -1894007588, 14, iM14488n97);
        int iM14488n99 = m14488n(iM14153A81, 10);
        int iM14153A84 = AbstractC6317a.m14153A(m14492s(iM14153A83, iM14153A82, iM14488n99) + iM14488n97, iArr[10], -1894007588, 15, iM14488n98);
        int iM14488n100 = m14488n(iM14153A82, 10);
        int iM14153A85 = AbstractC6317a.m14153A(m14492s(iM14153A84, iM14153A83, iM14488n100) + iM14488n98, iArr[0], -1894007588, 14, iM14488n99);
        int iM14488n101 = m14488n(iM14153A83, 10);
        int iM14153A86 = AbstractC6317a.m14153A(m14492s(iM14153A85, iM14153A84, iM14488n101) + iM14488n99, iArr[8], -1894007588, 15, iM14488n100);
        int iM14488n102 = m14488n(iM14153A84, 10);
        int iM14153A87 = AbstractC6317a.m14153A(m14492s(iM14153A86, iM14153A85, iM14488n102) + iM14488n100, iArr[12], -1894007588, 9, iM14488n101);
        int iM14488n103 = m14488n(iM14153A85, 10);
        int iM14153A88 = AbstractC6317a.m14153A(m14492s(iM14153A87, iM14153A86, iM14488n103) + iM14488n101, iArr[4], -1894007588, 8, iM14488n102);
        int iM14488n104 = m14488n(iM14153A86, 10);
        int iM14153A89 = AbstractC6317a.m14153A(m14492s(iM14153A88, iM14153A87, iM14488n104) + iM14488n102, iArr[13], -1894007588, 9, iM14488n103);
        int iM14488n105 = m14488n(iM14153A87, 10);
        int iM14153A90 = AbstractC6317a.m14153A(m14492s(iM14153A89, iM14153A88, iM14488n105) + iM14488n103, iArr[3], -1894007588, 14, iM14488n104);
        int iM14488n106 = m14488n(iM14153A88, 10);
        int iM14153A91 = AbstractC6317a.m14153A(m14492s(iM14153A90, iM14153A89, iM14488n106) + iM14488n104, iArr[7], -1894007588, 5, iM14488n105);
        int iM14488n107 = m14488n(iM14153A89, 10);
        int iM14153A92 = AbstractC6317a.m14153A(m14492s(iM14153A91, iM14153A90, iM14488n107) + iM14488n105, iArr[15], -1894007588, 6, iM14488n106);
        int iM14488n108 = m14488n(iM14153A90, 10);
        int iM14153A93 = AbstractC6317a.m14153A(m14492s(iM14153A92, iM14153A91, iM14488n108) + iM14488n106, iArr[14], -1894007588, 8, iM14488n107);
        int iM14488n109 = m14488n(iM14153A91, 10);
        int iM14153A94 = AbstractC6317a.m14153A(m14492s(iM14153A93, iM14153A92, iM14488n109) + iM14488n107, iArr[5], -1894007588, 6, iM14488n108);
        int iM14488n110 = m14488n(iM14153A92, 10);
        int iM14153A95 = AbstractC6317a.m14153A(m14492s(iM14153A94, iM14153A93, iM14488n110) + iM14488n108, iArr[6], -1894007588, 5, iM14488n109);
        int iM14488n111 = m14488n(iM14153A93, 10);
        int iM14153A96 = AbstractC6317a.m14153A(m14492s(iM14153A95, iM14153A94, iM14488n111) + iM14488n109, iArr[2], -1894007588, 12, iM14488n110);
        int iM14488n112 = m14488n(iM14153A94, 10);
        int iM14153A97 = AbstractC6317a.m14153A(m14490q(iM14153A80, iM14153A79, iM14488n96) + iM14488n94, iArr[8], 2053994217, 15, iM14488n95);
        int iM14488n113 = m14488n(iM14153A79, 10);
        int iM14153A98 = AbstractC6317a.m14153A(m14490q(iM14153A97, iM14153A80, iM14488n113) + iM14488n95, iArr[6], 2053994217, 5, iM14488n96);
        int iM14488n114 = m14488n(iM14153A80, 10);
        int iM14153A99 = AbstractC6317a.m14153A(m14490q(iM14153A98, iM14153A97, iM14488n114) + iM14488n96, iArr[4], 2053994217, 8, iM14488n113);
        int iM14488n115 = m14488n(iM14153A97, 10);
        int iM14153A100 = AbstractC6317a.m14153A(m14490q(iM14153A99, iM14153A98, iM14488n115) + iM14488n113, iArr[1], 2053994217, 11, iM14488n114);
        int iM14488n116 = m14488n(iM14153A98, 10);
        int iM14153A101 = AbstractC6317a.m14153A(m14490q(iM14153A100, iM14153A99, iM14488n116) + iM14488n114, iArr[3], 2053994217, 14, iM14488n115);
        int iM14488n117 = m14488n(iM14153A99, 10);
        int iM14153A102 = AbstractC6317a.m14153A(m14490q(iM14153A101, iM14153A100, iM14488n117) + iM14488n115, iArr[11], 2053994217, 14, iM14488n116);
        int iM14488n118 = m14488n(iM14153A100, 10);
        int iM14153A103 = AbstractC6317a.m14153A(m14490q(iM14153A102, iM14153A101, iM14488n118) + iM14488n116, iArr[15], 2053994217, 6, iM14488n117);
        int iM14488n119 = m14488n(iM14153A101, 10);
        int iM14153A104 = AbstractC6317a.m14153A(m14490q(iM14153A103, iM14153A102, iM14488n119) + iM14488n117, iArr[0], 2053994217, 14, iM14488n118);
        int iM14488n120 = m14488n(iM14153A102, 10);
        int iM14153A105 = AbstractC6317a.m14153A(m14490q(iM14153A104, iM14153A103, iM14488n120) + iM14488n118, iArr[5], 2053994217, 6, iM14488n119);
        int iM14488n121 = m14488n(iM14153A103, 10);
        int iM14153A106 = AbstractC6317a.m14153A(m14490q(iM14153A105, iM14153A104, iM14488n121) + iM14488n119, iArr[12], 2053994217, 9, iM14488n120);
        int iM14488n122 = m14488n(iM14153A104, 10);
        int iM14153A107 = AbstractC6317a.m14153A(m14490q(iM14153A106, iM14153A105, iM14488n122) + iM14488n120, iArr[2], 2053994217, 12, iM14488n121);
        int iM14488n123 = m14488n(iM14153A105, 10);
        int iM14153A108 = AbstractC6317a.m14153A(m14490q(iM14153A107, iM14153A106, iM14488n123) + iM14488n121, iArr[13], 2053994217, 9, iM14488n122);
        int iM14488n124 = m14488n(iM14153A106, 10);
        int iM14153A109 = AbstractC6317a.m14153A(m14490q(iM14153A108, iM14153A107, iM14488n124) + iM14488n122, iArr[9], 2053994217, 12, iM14488n123);
        int iM14488n125 = m14488n(iM14153A107, 10);
        int iM14153A110 = AbstractC6317a.m14153A(m14490q(iM14153A109, iM14153A108, iM14488n125) + iM14488n123, iArr[7], 2053994217, 5, iM14488n124);
        int iM14488n126 = m14488n(iM14153A108, 10);
        int iM14153A111 = AbstractC6317a.m14153A(m14490q(iM14153A110, iM14153A109, iM14488n126) + iM14488n124, iArr[10], 2053994217, 15, iM14488n125);
        int iM14488n127 = m14488n(iM14153A109, 10);
        int iM14153A112 = AbstractC6317a.m14153A(m14490q(iM14153A111, iM14153A110, iM14488n127) + iM14488n125, iArr[14], 2053994217, 8, iM14488n126);
        int iM14488n128 = m14488n(iM14153A110, 10);
        int iM14153A113 = AbstractC6317a.m14153A(m14493t(iM14153A96, iM14153A95, iM14488n112) + iM14488n110, iArr[4], -1454113458, 9, iM14488n111);
        int iM14488n129 = m14488n(iM14153A95, 10);
        int iM14153A114 = AbstractC6317a.m14153A(m14493t(iM14153A113, iM14153A96, iM14488n129) + iM14488n111, iArr[0], -1454113458, 15, iM14488n112);
        int iM14488n130 = m14488n(iM14153A96, 10);
        int iM14153A115 = AbstractC6317a.m14153A(m14493t(iM14153A114, iM14153A113, iM14488n130) + iM14488n112, iArr[5], -1454113458, 5, iM14488n129);
        int iM14488n131 = m14488n(iM14153A113, 10);
        int iM14153A116 = AbstractC6317a.m14153A(m14493t(iM14153A115, iM14153A114, iM14488n131) + iM14488n129, iArr[9], -1454113458, 11, iM14488n130);
        int iM14488n132 = m14488n(iM14153A114, 10);
        int iM14153A117 = AbstractC6317a.m14153A(m14493t(iM14153A116, iM14153A115, iM14488n132) + iM14488n130, iArr[7], -1454113458, 6, iM14488n131);
        int iM14488n133 = m14488n(iM14153A115, 10);
        int iM14153A118 = AbstractC6317a.m14153A(m14493t(iM14153A117, iM14153A116, iM14488n133) + iM14488n131, iArr[12], -1454113458, 8, iM14488n132);
        int iM14488n134 = m14488n(iM14153A116, 10);
        int iM14153A119 = AbstractC6317a.m14153A(m14493t(iM14153A118, iM14153A117, iM14488n134) + iM14488n132, iArr[2], -1454113458, 13, iM14488n133);
        int iM14488n135 = m14488n(iM14153A117, 10);
        int iM14153A120 = AbstractC6317a.m14153A(m14493t(iM14153A119, iM14153A118, iM14488n135) + iM14488n133, iArr[10], -1454113458, 12, iM14488n134);
        int iM14488n136 = m14488n(iM14153A118, 10);
        int iM14153A121 = AbstractC6317a.m14153A(m14493t(iM14153A120, iM14153A119, iM14488n136) + iM14488n134, iArr[14], -1454113458, 5, iM14488n135);
        int iM14488n137 = m14488n(iM14153A119, 10);
        int iM14153A122 = AbstractC6317a.m14153A(m14493t(iM14153A121, iM14153A120, iM14488n137) + iM14488n135, iArr[1], -1454113458, 12, iM14488n136);
        int iM14488n138 = m14488n(iM14153A120, 10);
        int iM14153A123 = AbstractC6317a.m14153A(m14493t(iM14153A122, iM14153A121, iM14488n138) + iM14488n136, iArr[3], -1454113458, 13, iM14488n137);
        int iM14488n139 = m14488n(iM14153A121, 10);
        int iM14153A124 = AbstractC6317a.m14153A(m14493t(iM14153A123, iM14153A122, iM14488n139) + iM14488n137, iArr[8], -1454113458, 14, iM14488n138);
        int iM14488n140 = m14488n(iM14153A122, 10);
        int iM14153A125 = AbstractC6317a.m14153A(m14493t(iM14153A124, iM14153A123, iM14488n140) + iM14488n138, iArr[11], -1454113458, 11, iM14488n139);
        int iM14488n141 = m14488n(iM14153A123, 10);
        int iM14153A126 = AbstractC6317a.m14153A(m14493t(iM14153A125, iM14153A124, iM14488n141) + iM14488n139, iArr[6], -1454113458, 8, iM14488n140);
        int iM14488n142 = m14488n(iM14153A124, 10);
        int iM14153A127 = AbstractC6317a.m14153A(m14493t(iM14153A126, iM14153A125, iM14488n142) + iM14488n140, iArr[15], -1454113458, 5, iM14488n141);
        int iM14488n143 = m14488n(iM14153A125, 10);
        int iM14153A128 = AbstractC6317a.m14153A(m14493t(iM14153A127, iM14153A126, iM14488n143) + iM14488n141, iArr[13], -1454113458, 6, iM14488n142);
        int iM14488n144 = m14488n(iM14153A126, 10);
        int iM14182z17 = AbstractC6317a.m14182z(m14489p(iM14153A112, iM14153A111, iM14488n128) + iM14488n126, iArr[12], 8, iM14488n127);
        int iM14488n145 = m14488n(iM14153A111, 10);
        int iM14182z18 = AbstractC6317a.m14182z(m14489p(iM14182z17, iM14153A112, iM14488n145) + iM14488n127, iArr[15], 5, iM14488n128);
        int iM14488n146 = m14488n(iM14153A112, 10);
        int iM14182z19 = AbstractC6317a.m14182z(m14489p(iM14182z18, iM14182z17, iM14488n146) + iM14488n128, iArr[10], 12, iM14488n145);
        int iM14488n147 = m14488n(iM14182z17, 10);
        int iM14182z20 = AbstractC6317a.m14182z(m14489p(iM14182z19, iM14182z18, iM14488n147) + iM14488n145, iArr[4], 9, iM14488n146);
        int iM14488n148 = m14488n(iM14182z18, 10);
        int iM14182z21 = AbstractC6317a.m14182z(m14489p(iM14182z20, iM14182z19, iM14488n148) + iM14488n146, iArr[1], 12, iM14488n147);
        int iM14488n149 = m14488n(iM14182z19, 10);
        int iM14182z22 = AbstractC6317a.m14182z(m14489p(iM14182z21, iM14182z20, iM14488n149) + iM14488n147, iArr[5], 5, iM14488n148);
        int iM14488n150 = m14488n(iM14182z20, 10);
        int iM14182z23 = AbstractC6317a.m14182z(m14489p(iM14182z22, iM14182z21, iM14488n150) + iM14488n148, iArr[8], 14, iM14488n149);
        int iM14488n151 = m14488n(iM14182z21, 10);
        int iM14182z24 = AbstractC6317a.m14182z(m14489p(iM14182z23, iM14182z22, iM14488n151) + iM14488n149, iArr[7], 6, iM14488n150);
        int iM14488n152 = m14488n(iM14182z22, 10);
        int iM14182z25 = AbstractC6317a.m14182z(m14489p(iM14182z24, iM14182z23, iM14488n152) + iM14488n150, iArr[6], 8, iM14488n151);
        int iM14488n153 = m14488n(iM14182z23, 10);
        int iM14182z26 = AbstractC6317a.m14182z(m14489p(iM14182z25, iM14182z24, iM14488n153) + iM14488n151, iArr[2], 13, iM14488n152);
        int iM14488n154 = m14488n(iM14182z24, 10);
        int iM14182z27 = AbstractC6317a.m14182z(m14489p(iM14182z26, iM14182z25, iM14488n154) + iM14488n152, iArr[13], 6, iM14488n153);
        int iM14488n155 = m14488n(iM14182z25, 10);
        int iM14182z28 = AbstractC6317a.m14182z(m14489p(iM14182z27, iM14182z26, iM14488n155) + iM14488n153, iArr[14], 5, iM14488n154);
        int iM14488n156 = m14488n(iM14182z26, 10);
        int iM14182z29 = AbstractC6317a.m14182z(m14489p(iM14182z28, iM14182z27, iM14488n156) + iM14488n154, iArr[0], 15, iM14488n155);
        int iM14488n157 = m14488n(iM14182z27, 10);
        int iM14182z30 = AbstractC6317a.m14182z(m14489p(iM14182z29, iM14182z28, iM14488n157) + iM14488n155, iArr[3], 13, iM14488n156);
        int iM14488n158 = m14488n(iM14182z28, 10);
        int iM14182z31 = AbstractC6317a.m14182z(m14489p(iM14182z30, iM14182z29, iM14488n158) + iM14488n156, iArr[9], 11, iM14488n157);
        int iM14488n159 = m14488n(iM14182z29, 10);
        int iM14182z32 = AbstractC6317a.m14182z(m14489p(iM14182z31, iM14182z30, iM14488n159) + iM14488n157, iArr[11], 11, iM14488n158);
        int iM14488n160 = iM14153A127 + this.f28559f + m14488n(iM14182z30, 10);
        this.f28559f = this.f28560s + iM14488n144 + iM14488n159;
        this.f28560s = this.f28554H + iM14488n143 + iM14488n158;
        this.f28554H = this.f28555L + iM14488n142 + iM14182z32;
        this.f28555L = this.f28558e + iM14153A128 + iM14182z31;
        this.f28558e = iM14488n160;
        this.f28557Q = 0;
        for (int i16 = 0; i16 != iArr.length; i16++) {
            iArr[i16] = 0;
        }
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: l */
    public final void mo14390l(long j11) {
        if (this.f28557Q > 14) {
            mo14389k();
        }
        int[] iArr = this.f28556M;
        iArr[14] = (int) j11;
        iArr[15] = (int) (j11 >>> 32);
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: m */
    public final void mo14391m(int i11, byte[] bArr) {
        int i12 = this.f28557Q;
        this.f28557Q = i12 + 1;
        this.f28556M[i12] = AbstractC1064d.m2621I(i11, bArr);
        if (this.f28557Q == 16) {
            mo14389k();
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m14494o(C6512w c6512w) {
        m14427a(c6512w);
        this.f28558e = c6512w.f28558e;
        this.f28559f = c6512w.f28559f;
        this.f28560s = c6512w.f28560s;
        this.f28554H = c6512w.f28554H;
        this.f28555L = c6512w.f28555L;
        int[] iArr = c6512w.f28556M;
        System.arraycopy(iArr, 0, this.f28556M, 0, iArr.length);
        this.f28557Q = c6512w.f28557Q;
    }

    @Override // l00.AbstractC6492j, h00.InterfaceC5263v
    public final void reset() {
        super.reset();
        this.f28558e = 1732584193;
        this.f28559f = -271733879;
        this.f28560s = -1732584194;
        this.f28554H = 271733878;
        this.f28555L = -1009589776;
        this.f28557Q = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f28556M;
            if (i11 == iArr.length) {
                return;
            }
            iArr[i11] = 0;
            i11++;
        }
    }

    public C6512w(EnumC5244j enumC5244j) {
        super(enumC5244j);
        this.f28556M = new int[16];
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        reset();
    }

    public C6512w(C6512w c6512w) {
        super(c6512w);
        this.f28556M = new int[16];
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        m14494o(c6512w);
    }
}
