package l00;

import b50.AbstractC1064d;
import b50.InterfaceC1065e;
import h00.AbstractC5254o;
import h00.EnumC5244j;

/* JADX INFO: renamed from: l00.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C6513x extends AbstractC6492j {

    /* JADX INFO: renamed from: H */
    public int f28561H;

    /* JADX INFO: renamed from: L */
    public int f28562L;

    /* JADX INFO: renamed from: M */
    public int f28563M;

    /* JADX INFO: renamed from: Q */
    public int f28564Q;

    /* JADX INFO: renamed from: X */
    public int f28565X;

    /* JADX INFO: renamed from: Y */
    public final int[] f28566Y;

    /* JADX INFO: renamed from: Z */
    public int f28567Z;

    /* JADX INFO: renamed from: e */
    public int f28568e;

    /* JADX INFO: renamed from: f */
    public int f28569f;

    /* JADX INFO: renamed from: s */
    public int f28570s;

    public C6513x() {
        super(EnumC5244j.ANY);
        this.f28566Y = new int[16];
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        reset();
    }

    /* JADX INFO: renamed from: n */
    public static int m14495n(int i11, int i12, int i13, int i14, int i15, int i16) {
        return m14503v(i11 + ((i12 ^ i13) ^ i14) + i15, i16);
    }

    /* JADX INFO: renamed from: o */
    public static int m14496o(int i11, int i12, int i13, int i14, int i15, int i16) {
        return m14503v((((~i12) & i14) | (i13 & i12)) + i11 + i15 + 1518500249, i16);
    }

    /* JADX INFO: renamed from: p */
    public static int m14497p(int i11, int i12, int i13, int i14, int i15, int i16) {
        return m14503v(i11 + ((i12 | (~i13)) ^ i14) + i15 + 1859775393, i16);
    }

    /* JADX INFO: renamed from: q */
    public static int m14498q(int i11, int i12, int i13, int i14, int i15, int i16) {
        return m14503v(((((i12 & i14) | (i13 & (~i14))) + i11) + i15) - 1894007588, i16);
    }

    /* JADX INFO: renamed from: r */
    public static int m14499r(int i11, int i12, int i13, int i14, int i15, int i16) {
        return m14503v(i11 + ((i12 ^ i13) ^ i14) + i15, i16);
    }

    /* JADX INFO: renamed from: s */
    public static int m14500s(int i11, int i12, int i13, int i14, int i15, int i16) {
        return m14503v((((~i12) & i14) | (i13 & i12)) + i11 + i15 + 1836072691, i16);
    }

    /* JADX INFO: renamed from: t */
    public static int m14501t(int i11, int i12, int i13, int i14, int i15, int i16) {
        return m14503v(i11 + ((i12 | (~i13)) ^ i14) + i15 + 1548603684, i16);
    }

    /* JADX INFO: renamed from: u */
    public static int m14502u(int i11, int i12, int i13, int i14, int i15, int i16) {
        return m14503v(((i12 & i14) | (i13 & (~i14))) + i11 + i15 + 1352829926, i16);
    }

    /* JADX INFO: renamed from: v */
    public static int m14503v(int i11, int i12) {
        return (i11 >>> (32 - i12)) | (i11 << i12);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "RIPEMD256";
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        m14428j();
        AbstractC1064d.m2618F(this.f28568e, i11, bArr);
        AbstractC1064d.m2618F(this.f28569f, i11 + 4, bArr);
        AbstractC1064d.m2618F(this.f28570s, i11 + 8, bArr);
        AbstractC1064d.m2618F(this.f28561H, i11 + 12, bArr);
        AbstractC1064d.m2618F(this.f28562L, i11 + 16, bArr);
        AbstractC1064d.m2618F(this.f28563M, i11 + 20, bArr);
        AbstractC1064d.m2618F(this.f28564Q, i11 + 24, bArr);
        AbstractC1064d.m2618F(this.f28565X, i11 + 28, bArr);
        reset();
        return 32;
    }

    @Override // b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C6513x(this);
    }

    @Override // b50.InterfaceC1065e
    /* JADX INFO: renamed from: f */
    public final void mo2666f(InterfaceC1065e interfaceC1065e) {
        m14504w((C6513x) interfaceC1065e);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return 32;
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: k */
    public final void mo14389k() {
        int i11 = this.f28568e;
        int i12 = this.f28569f;
        int i13 = this.f28570s;
        int i14 = this.f28561H;
        int i15 = this.f28562L;
        int i16 = this.f28563M;
        int i17 = this.f28564Q;
        int i18 = this.f28565X;
        int[] iArr = this.f28566Y;
        int iM14495n = m14495n(i11, i12, i13, i14, iArr[0], 11);
        int iM14495n2 = m14495n(i14, iM14495n, i12, i13, iArr[1], 14);
        int iM14495n3 = m14495n(i13, iM14495n2, iM14495n, i12, iArr[2], 15);
        int iM14495n4 = m14495n(i12, iM14495n3, iM14495n2, iM14495n, iArr[3], 12);
        int iM14495n5 = m14495n(iM14495n, iM14495n4, iM14495n3, iM14495n2, iArr[4], 5);
        int iM14495n6 = m14495n(iM14495n2, iM14495n5, iM14495n4, iM14495n3, iArr[5], 8);
        int iM14495n7 = m14495n(iM14495n3, iM14495n6, iM14495n5, iM14495n4, iArr[6], 7);
        int iM14495n8 = m14495n(iM14495n4, iM14495n7, iM14495n6, iM14495n5, iArr[7], 9);
        int iM14495n9 = m14495n(iM14495n5, iM14495n8, iM14495n7, iM14495n6, iArr[8], 11);
        int iM14495n10 = m14495n(iM14495n6, iM14495n9, iM14495n8, iM14495n7, iArr[9], 13);
        int iM14495n11 = m14495n(iM14495n7, iM14495n10, iM14495n9, iM14495n8, iArr[10], 14);
        int iM14495n12 = m14495n(iM14495n8, iM14495n11, iM14495n10, iM14495n9, iArr[11], 15);
        int iM14495n13 = m14495n(iM14495n9, iM14495n12, iM14495n11, iM14495n10, iArr[12], 6);
        int iM14495n14 = m14495n(iM14495n10, iM14495n13, iM14495n12, iM14495n11, iArr[13], 7);
        int iM14495n15 = m14495n(iM14495n11, iM14495n14, iM14495n13, iM14495n12, iArr[14], 9);
        int iM14495n16 = m14495n(iM14495n12, iM14495n15, iM14495n14, iM14495n13, iArr[15], 8);
        int iM14502u = m14502u(i15, i16, i17, i18, iArr[5], 8);
        int iM14502u2 = m14502u(i18, iM14502u, i16, i17, iArr[14], 9);
        int iM14502u3 = m14502u(i17, iM14502u2, iM14502u, i16, iArr[7], 9);
        int iM14502u4 = m14502u(i16, iM14502u3, iM14502u2, iM14502u, iArr[0], 11);
        int iM14502u5 = m14502u(iM14502u, iM14502u4, iM14502u3, iM14502u2, iArr[9], 13);
        int iM14502u6 = m14502u(iM14502u2, iM14502u5, iM14502u4, iM14502u3, iArr[2], 15);
        int iM14502u7 = m14502u(iM14502u3, iM14502u6, iM14502u5, iM14502u4, iArr[11], 15);
        int iM14502u8 = m14502u(iM14502u4, iM14502u7, iM14502u6, iM14502u5, iArr[4], 5);
        int iM14502u9 = m14502u(iM14502u5, iM14502u8, iM14502u7, iM14502u6, iArr[13], 7);
        int iM14502u10 = m14502u(iM14502u6, iM14502u9, iM14502u8, iM14502u7, iArr[6], 7);
        int iM14502u11 = m14502u(iM14502u7, iM14502u10, iM14502u9, iM14502u8, iArr[15], 8);
        int iM14502u12 = m14502u(iM14502u8, iM14502u11, iM14502u10, iM14502u9, iArr[8], 11);
        int iM14502u13 = m14502u(iM14502u9, iM14502u12, iM14502u11, iM14502u10, iArr[1], 14);
        int iM14502u14 = m14502u(iM14502u10, iM14502u13, iM14502u12, iM14502u11, iArr[10], 14);
        int iM14502u15 = m14502u(iM14502u11, iM14502u14, iM14502u13, iM14502u12, iArr[3], 12);
        int iM14502u16 = m14502u(iM14502u12, iM14502u15, iM14502u14, iM14502u13, iArr[12], 6);
        int iM14496o = m14496o(iM14502u13, iM14495n16, iM14495n15, iM14495n14, iArr[7], 7);
        int iM14496o2 = m14496o(iM14495n14, iM14496o, iM14495n16, iM14495n15, iArr[4], 6);
        int iM14496o3 = m14496o(iM14495n15, iM14496o2, iM14496o, iM14495n16, iArr[13], 8);
        int iM14496o4 = m14496o(iM14495n16, iM14496o3, iM14496o2, iM14496o, iArr[1], 13);
        int iM14496o5 = m14496o(iM14496o, iM14496o4, iM14496o3, iM14496o2, iArr[10], 11);
        int iM14496o6 = m14496o(iM14496o2, iM14496o5, iM14496o4, iM14496o3, iArr[6], 9);
        int iM14496o7 = m14496o(iM14496o3, iM14496o6, iM14496o5, iM14496o4, iArr[15], 7);
        int iM14496o8 = m14496o(iM14496o4, iM14496o7, iM14496o6, iM14496o5, iArr[3], 15);
        int iM14496o9 = m14496o(iM14496o5, iM14496o8, iM14496o7, iM14496o6, iArr[12], 7);
        int iM14496o10 = m14496o(iM14496o6, iM14496o9, iM14496o8, iM14496o7, iArr[0], 12);
        int iM14496o11 = m14496o(iM14496o7, iM14496o10, iM14496o9, iM14496o8, iArr[9], 15);
        int iM14496o12 = m14496o(iM14496o8, iM14496o11, iM14496o10, iM14496o9, iArr[5], 9);
        int iM14496o13 = m14496o(iM14496o9, iM14496o12, iM14496o11, iM14496o10, iArr[2], 11);
        int iM14496o14 = m14496o(iM14496o10, iM14496o13, iM14496o12, iM14496o11, iArr[14], 7);
        int iM14496o15 = m14496o(iM14496o11, iM14496o14, iM14496o13, iM14496o12, iArr[11], 13);
        int iM14496o16 = m14496o(iM14496o12, iM14496o15, iM14496o14, iM14496o13, iArr[8], 12);
        int iM14501t = m14501t(iM14495n13, iM14502u16, iM14502u15, iM14502u14, iArr[6], 9);
        int iM14501t2 = m14501t(iM14502u14, iM14501t, iM14502u16, iM14502u15, iArr[11], 13);
        int iM14501t3 = m14501t(iM14502u15, iM14501t2, iM14501t, iM14502u16, iArr[3], 15);
        int iM14501t4 = m14501t(iM14502u16, iM14501t3, iM14501t2, iM14501t, iArr[7], 7);
        int iM14501t5 = m14501t(iM14501t, iM14501t4, iM14501t3, iM14501t2, iArr[0], 12);
        int iM14501t6 = m14501t(iM14501t2, iM14501t5, iM14501t4, iM14501t3, iArr[13], 8);
        int iM14501t7 = m14501t(iM14501t3, iM14501t6, iM14501t5, iM14501t4, iArr[5], 9);
        int iM14501t8 = m14501t(iM14501t4, iM14501t7, iM14501t6, iM14501t5, iArr[10], 11);
        int iM14501t9 = m14501t(iM14501t5, iM14501t8, iM14501t7, iM14501t6, iArr[14], 7);
        int iM14501t10 = m14501t(iM14501t6, iM14501t9, iM14501t8, iM14501t7, iArr[15], 7);
        int iM14501t11 = m14501t(iM14501t7, iM14501t10, iM14501t9, iM14501t8, iArr[8], 12);
        int iM14501t12 = m14501t(iM14501t8, iM14501t11, iM14501t10, iM14501t9, iArr[12], 7);
        int iM14501t13 = m14501t(iM14501t9, iM14501t12, iM14501t11, iM14501t10, iArr[4], 6);
        int iM14501t14 = m14501t(iM14501t10, iM14501t13, iM14501t12, iM14501t11, iArr[9], 15);
        int iM14501t15 = m14501t(iM14501t11, iM14501t14, iM14501t13, iM14501t12, iArr[1], 13);
        int iM14501t16 = m14501t(iM14501t12, iM14501t15, iM14501t14, iM14501t13, iArr[2], 11);
        int iM14497p = m14497p(iM14496o13, iM14501t16, iM14496o15, iM14496o14, iArr[3], 11);
        int iM14497p2 = m14497p(iM14496o14, iM14497p, iM14501t16, iM14496o15, iArr[10], 13);
        int iM14497p3 = m14497p(iM14496o15, iM14497p2, iM14497p, iM14501t16, iArr[14], 6);
        int iM14497p4 = m14497p(iM14501t16, iM14497p3, iM14497p2, iM14497p, iArr[4], 7);
        int iM14497p5 = m14497p(iM14497p, iM14497p4, iM14497p3, iM14497p2, iArr[9], 14);
        int iM14497p6 = m14497p(iM14497p2, iM14497p5, iM14497p4, iM14497p3, iArr[15], 9);
        int iM14497p7 = m14497p(iM14497p3, iM14497p6, iM14497p5, iM14497p4, iArr[8], 13);
        int iM14497p8 = m14497p(iM14497p4, iM14497p7, iM14497p6, iM14497p5, iArr[1], 15);
        int iM14497p9 = m14497p(iM14497p5, iM14497p8, iM14497p7, iM14497p6, iArr[2], 14);
        int iM14497p10 = m14497p(iM14497p6, iM14497p9, iM14497p8, iM14497p7, iArr[7], 8);
        int iM14497p11 = m14497p(iM14497p7, iM14497p10, iM14497p9, iM14497p8, iArr[0], 13);
        int iM14497p12 = m14497p(iM14497p8, iM14497p11, iM14497p10, iM14497p9, iArr[6], 6);
        int iM14497p13 = m14497p(iM14497p9, iM14497p12, iM14497p11, iM14497p10, iArr[13], 5);
        int iM14497p14 = m14497p(iM14497p10, iM14497p13, iM14497p12, iM14497p11, iArr[11], 12);
        int iM14497p15 = m14497p(iM14497p11, iM14497p14, iM14497p13, iM14497p12, iArr[5], 7);
        int iM14497p16 = m14497p(iM14497p12, iM14497p15, iM14497p14, iM14497p13, iArr[12], 5);
        int iM14500s = m14500s(iM14501t13, iM14496o16, iM14501t15, iM14501t14, iArr[15], 9);
        int iM14500s2 = m14500s(iM14501t14, iM14500s, iM14496o16, iM14501t15, iArr[5], 7);
        int iM14500s3 = m14500s(iM14501t15, iM14500s2, iM14500s, iM14496o16, iArr[1], 15);
        int iM14500s4 = m14500s(iM14496o16, iM14500s3, iM14500s2, iM14500s, iArr[3], 11);
        int iM14500s5 = m14500s(iM14500s, iM14500s4, iM14500s3, iM14500s2, iArr[7], 8);
        int iM14500s6 = m14500s(iM14500s2, iM14500s5, iM14500s4, iM14500s3, iArr[14], 6);
        int iM14500s7 = m14500s(iM14500s3, iM14500s6, iM14500s5, iM14500s4, iArr[6], 6);
        int iM14500s8 = m14500s(iM14500s4, iM14500s7, iM14500s6, iM14500s5, iArr[9], 14);
        int iM14500s9 = m14500s(iM14500s5, iM14500s8, iM14500s7, iM14500s6, iArr[11], 12);
        int iM14500s10 = m14500s(iM14500s6, iM14500s9, iM14500s8, iM14500s7, iArr[8], 13);
        int iM14500s11 = m14500s(iM14500s7, iM14500s10, iM14500s9, iM14500s8, iArr[12], 5);
        int iM14500s12 = m14500s(iM14500s8, iM14500s11, iM14500s10, iM14500s9, iArr[2], 14);
        int iM14500s13 = m14500s(iM14500s9, iM14500s12, iM14500s11, iM14500s10, iArr[10], 13);
        int iM14500s14 = m14500s(iM14500s10, iM14500s13, iM14500s12, iM14500s11, iArr[0], 13);
        int iM14500s15 = m14500s(iM14500s11, iM14500s14, iM14500s13, iM14500s12, iArr[4], 7);
        int iM14500s16 = m14500s(iM14500s12, iM14500s15, iM14500s14, iM14500s13, iArr[13], 5);
        int iM14498q = m14498q(iM14497p13, iM14497p16, iM14500s15, iM14497p14, iArr[1], 11);
        int iM14498q2 = m14498q(iM14497p14, iM14498q, iM14497p16, iM14500s15, iArr[9], 12);
        int iM14498q3 = m14498q(iM14500s15, iM14498q2, iM14498q, iM14497p16, iArr[11], 14);
        int iM14498q4 = m14498q(iM14497p16, iM14498q3, iM14498q2, iM14498q, iArr[10], 15);
        int iM14498q5 = m14498q(iM14498q, iM14498q4, iM14498q3, iM14498q2, iArr[0], 14);
        int iM14498q6 = m14498q(iM14498q2, iM14498q5, iM14498q4, iM14498q3, iArr[8], 15);
        int iM14498q7 = m14498q(iM14498q3, iM14498q6, iM14498q5, iM14498q4, iArr[12], 9);
        int iM14498q8 = m14498q(iM14498q4, iM14498q7, iM14498q6, iM14498q5, iArr[4], 8);
        int iM14498q9 = m14498q(iM14498q5, iM14498q8, iM14498q7, iM14498q6, iArr[13], 9);
        int iM14498q10 = m14498q(iM14498q6, iM14498q9, iM14498q8, iM14498q7, iArr[3], 14);
        int iM14498q11 = m14498q(iM14498q7, iM14498q10, iM14498q9, iM14498q8, iArr[7], 5);
        int iM14498q12 = m14498q(iM14498q8, iM14498q11, iM14498q10, iM14498q9, iArr[15], 6);
        int iM14498q13 = m14498q(iM14498q9, iM14498q12, iM14498q11, iM14498q10, iArr[14], 8);
        int iM14498q14 = m14498q(iM14498q10, iM14498q13, iM14498q12, iM14498q11, iArr[5], 6);
        int iM14498q15 = m14498q(iM14498q11, iM14498q14, iM14498q13, iM14498q12, iArr[6], 5);
        int iM14498q16 = m14498q(iM14498q12, iM14498q15, iM14498q14, iM14498q13, iArr[2], 12);
        int iM14499r = m14499r(iM14500s13, iM14500s16, iM14497p15, iM14500s14, iArr[8], 15);
        int iM14499r2 = m14499r(iM14500s14, iM14499r, iM14500s16, iM14497p15, iArr[6], 5);
        int iM14499r3 = m14499r(iM14497p15, iM14499r2, iM14499r, iM14500s16, iArr[4], 8);
        int iM14499r4 = m14499r(iM14500s16, iM14499r3, iM14499r2, iM14499r, iArr[1], 11);
        int iM14499r5 = m14499r(iM14499r, iM14499r4, iM14499r3, iM14499r2, iArr[3], 14);
        int iM14499r6 = m14499r(iM14499r2, iM14499r5, iM14499r4, iM14499r3, iArr[11], 14);
        int iM14499r7 = m14499r(iM14499r3, iM14499r6, iM14499r5, iM14499r4, iArr[15], 6);
        int iM14499r8 = m14499r(iM14499r4, iM14499r7, iM14499r6, iM14499r5, iArr[0], 14);
        int iM14499r9 = m14499r(iM14499r5, iM14499r8, iM14499r7, iM14499r6, iArr[5], 6);
        int iM14499r10 = m14499r(iM14499r6, iM14499r9, iM14499r8, iM14499r7, iArr[12], 9);
        int iM14499r11 = m14499r(iM14499r7, iM14499r10, iM14499r9, iM14499r8, iArr[2], 12);
        int iM14499r12 = m14499r(iM14499r8, iM14499r11, iM14499r10, iM14499r9, iArr[13], 9);
        int iM14499r13 = m14499r(iM14499r9, iM14499r12, iM14499r11, iM14499r10, iArr[9], 12);
        int iM14499r14 = m14499r(iM14499r10, iM14499r13, iM14499r12, iM14499r11, iArr[7], 5);
        int iM14499r15 = m14499r(iM14499r11, iM14499r14, iM14499r13, iM14499r12, iArr[10], 15);
        int iM14499r16 = m14499r(iM14499r12, iM14499r15, iM14499r14, iM14499r13, iArr[14], 8);
        this.f28568e += iM14498q13;
        this.f28569f += iM14498q16;
        this.f28570s += iM14498q15;
        this.f28561H += iM14499r14;
        this.f28562L += iM14499r13;
        this.f28563M += iM14499r16;
        this.f28564Q += iM14499r15;
        this.f28565X += iM14498q14;
        this.f28567Z = 0;
        for (int i19 = 0; i19 != iArr.length; i19++) {
            iArr[i19] = 0;
        }
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: l */
    public final void mo14390l(long j11) {
        if (this.f28567Z > 14) {
            mo14389k();
        }
        int[] iArr = this.f28566Y;
        iArr[14] = (int) j11;
        iArr[15] = (int) (j11 >>> 32);
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: m */
    public final void mo14391m(int i11, byte[] bArr) {
        int i12 = this.f28567Z;
        this.f28567Z = i12 + 1;
        this.f28566Y[i12] = AbstractC1064d.m2621I(i11, bArr);
        if (this.f28567Z == 16) {
            mo14389k();
        }
    }

    @Override // l00.AbstractC6492j, h00.InterfaceC5263v
    public final void reset() {
        super.reset();
        this.f28568e = 1732584193;
        this.f28569f = -271733879;
        this.f28570s = -1732584194;
        this.f28561H = 271733878;
        this.f28562L = 1985229328;
        this.f28563M = -19088744;
        this.f28564Q = -1985229329;
        this.f28565X = 19088743;
        this.f28567Z = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f28566Y;
            if (i11 == iArr.length) {
                return;
            }
            iArr[i11] = 0;
            i11++;
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m14504w(C6513x c6513x) {
        m14427a(c6513x);
        this.f28568e = c6513x.f28568e;
        this.f28569f = c6513x.f28569f;
        this.f28570s = c6513x.f28570s;
        this.f28561H = c6513x.f28561H;
        this.f28562L = c6513x.f28562L;
        this.f28563M = c6513x.f28563M;
        this.f28564Q = c6513x.f28564Q;
        this.f28565X = c6513x.f28565X;
        int[] iArr = c6513x.f28566Y;
        System.arraycopy(iArr, 0, this.f28566Y, 0, iArr.length);
        this.f28567Z = c6513x.f28567Z;
    }

    public C6513x(C6513x c6513x) {
        super(c6513x.f28429a);
        this.f28566Y = new int[16];
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        m14504w(c6513x);
    }
}
