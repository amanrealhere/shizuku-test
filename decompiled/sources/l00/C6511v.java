package l00;

import b50.AbstractC1064d;
import b50.InterfaceC1065e;
import h00.AbstractC5254o;
import h00.EnumC5244j;

/* JADX INFO: renamed from: l00.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C6511v extends AbstractC6492j {

    /* JADX INFO: renamed from: H */
    public int f28548H;

    /* JADX INFO: renamed from: L */
    public final int[] f28549L;

    /* JADX INFO: renamed from: M */
    public int f28550M;

    /* JADX INFO: renamed from: e */
    public int f28551e;

    /* JADX INFO: renamed from: f */
    public int f28552f;

    /* JADX INFO: renamed from: s */
    public int f28553s;

    public C6511v() {
        super(EnumC5244j.ANY);
        this.f28549L = new int[16];
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        reset();
    }

    /* JADX INFO: renamed from: n */
    public static int m14478n(int i11, int i12, int i13, int i14, int i15, int i16) {
        return m14486v(i11 + ((i12 ^ i13) ^ i14) + i15, i16);
    }

    /* JADX INFO: renamed from: o */
    public static int m14479o(int i11, int i12, int i13, int i14, int i15, int i16) {
        return m14486v((((~i12) & i14) | (i13 & i12)) + i11 + i15 + 1518500249, i16);
    }

    /* JADX INFO: renamed from: p */
    public static int m14480p(int i11, int i12, int i13, int i14, int i15, int i16) {
        return m14486v(i11 + ((i12 | (~i13)) ^ i14) + i15 + 1859775393, i16);
    }

    /* JADX INFO: renamed from: q */
    public static int m14481q(int i11, int i12, int i13, int i14, int i15, int i16) {
        return m14486v(((((i12 & i14) | (i13 & (~i14))) + i11) + i15) - 1894007588, i16);
    }

    /* JADX INFO: renamed from: r */
    public static int m14482r(int i11, int i12, int i13, int i14, int i15, int i16) {
        return m14486v(i11 + ((i12 ^ i13) ^ i14) + i15, i16);
    }

    /* JADX INFO: renamed from: s */
    public static int m14483s(int i11, int i12, int i13, int i14, int i15, int i16) {
        return m14486v((((~i12) & i14) | (i13 & i12)) + i11 + i15 + 1836072691, i16);
    }

    /* JADX INFO: renamed from: t */
    public static int m14484t(int i11, int i12, int i13, int i14, int i15, int i16) {
        return m14486v(i11 + ((i12 | (~i13)) ^ i14) + i15 + 1548603684, i16);
    }

    /* JADX INFO: renamed from: u */
    public static int m14485u(int i11, int i12, int i13, int i14, int i15, int i16) {
        return m14486v(((i12 & i14) | (i13 & (~i14))) + i11 + i15 + 1352829926, i16);
    }

    /* JADX INFO: renamed from: v */
    public static int m14486v(int i11, int i12) {
        return (i11 >>> (32 - i12)) | (i11 << i12);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "RIPEMD128";
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        m14428j();
        AbstractC1064d.m2618F(this.f28551e, i11, bArr);
        AbstractC1064d.m2618F(this.f28552f, i11 + 4, bArr);
        AbstractC1064d.m2618F(this.f28553s, i11 + 8, bArr);
        AbstractC1064d.m2618F(this.f28548H, i11 + 12, bArr);
        reset();
        return 16;
    }

    @Override // b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C6511v(this);
    }

    @Override // b50.InterfaceC1065e
    /* JADX INFO: renamed from: f */
    public final void mo2666f(InterfaceC1065e interfaceC1065e) {
        m14487w((C6511v) interfaceC1065e);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return 16;
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: k */
    public final void mo14389k() {
        int i11 = this.f28551e;
        int i12 = this.f28552f;
        int i13 = this.f28553s;
        int i14 = this.f28548H;
        int[] iArr = this.f28549L;
        int iM14478n = m14478n(i11, i12, i13, i14, iArr[0], 11);
        int iM14478n2 = m14478n(i14, iM14478n, i12, i13, iArr[1], 14);
        int iM14478n3 = m14478n(i13, iM14478n2, iM14478n, i12, iArr[2], 15);
        int iM14478n4 = m14478n(i12, iM14478n3, iM14478n2, iM14478n, iArr[3], 12);
        int iM14478n5 = m14478n(iM14478n, iM14478n4, iM14478n3, iM14478n2, iArr[4], 5);
        int iM14478n6 = m14478n(iM14478n2, iM14478n5, iM14478n4, iM14478n3, iArr[5], 8);
        int iM14478n7 = m14478n(iM14478n3, iM14478n6, iM14478n5, iM14478n4, iArr[6], 7);
        int iM14478n8 = m14478n(iM14478n4, iM14478n7, iM14478n6, iM14478n5, iArr[7], 9);
        int iM14478n9 = m14478n(iM14478n5, iM14478n8, iM14478n7, iM14478n6, iArr[8], 11);
        int iM14478n10 = m14478n(iM14478n6, iM14478n9, iM14478n8, iM14478n7, iArr[9], 13);
        int iM14478n11 = m14478n(iM14478n7, iM14478n10, iM14478n9, iM14478n8, iArr[10], 14);
        int iM14478n12 = m14478n(iM14478n8, iM14478n11, iM14478n10, iM14478n9, iArr[11], 15);
        int iM14478n13 = m14478n(iM14478n9, iM14478n12, iM14478n11, iM14478n10, iArr[12], 6);
        int iM14478n14 = m14478n(iM14478n10, iM14478n13, iM14478n12, iM14478n11, iArr[13], 7);
        int iM14478n15 = m14478n(iM14478n11, iM14478n14, iM14478n13, iM14478n12, iArr[14], 9);
        int iM14478n16 = m14478n(iM14478n12, iM14478n15, iM14478n14, iM14478n13, iArr[15], 8);
        int iM14479o = m14479o(iM14478n13, iM14478n16, iM14478n15, iM14478n14, iArr[7], 7);
        int iM14479o2 = m14479o(iM14478n14, iM14479o, iM14478n16, iM14478n15, iArr[4], 6);
        int iM14479o3 = m14479o(iM14478n15, iM14479o2, iM14479o, iM14478n16, iArr[13], 8);
        int iM14479o4 = m14479o(iM14478n16, iM14479o3, iM14479o2, iM14479o, iArr[1], 13);
        int iM14479o5 = m14479o(iM14479o, iM14479o4, iM14479o3, iM14479o2, iArr[10], 11);
        int iM14479o6 = m14479o(iM14479o2, iM14479o5, iM14479o4, iM14479o3, iArr[6], 9);
        int iM14479o7 = m14479o(iM14479o3, iM14479o6, iM14479o5, iM14479o4, iArr[15], 7);
        int iM14479o8 = m14479o(iM14479o4, iM14479o7, iM14479o6, iM14479o5, iArr[3], 15);
        int iM14479o9 = m14479o(iM14479o5, iM14479o8, iM14479o7, iM14479o6, iArr[12], 7);
        int iM14479o10 = m14479o(iM14479o6, iM14479o9, iM14479o8, iM14479o7, iArr[0], 12);
        int iM14479o11 = m14479o(iM14479o7, iM14479o10, iM14479o9, iM14479o8, iArr[9], 15);
        int iM14479o12 = m14479o(iM14479o8, iM14479o11, iM14479o10, iM14479o9, iArr[5], 9);
        int iM14479o13 = m14479o(iM14479o9, iM14479o12, iM14479o11, iM14479o10, iArr[2], 11);
        int iM14479o14 = m14479o(iM14479o10, iM14479o13, iM14479o12, iM14479o11, iArr[14], 7);
        int iM14479o15 = m14479o(iM14479o11, iM14479o14, iM14479o13, iM14479o12, iArr[11], 13);
        int iM14479o16 = m14479o(iM14479o12, iM14479o15, iM14479o14, iM14479o13, iArr[8], 12);
        int iM14480p = m14480p(iM14479o13, iM14479o16, iM14479o15, iM14479o14, iArr[3], 11);
        int iM14480p2 = m14480p(iM14479o14, iM14480p, iM14479o16, iM14479o15, iArr[10], 13);
        int iM14480p3 = m14480p(iM14479o15, iM14480p2, iM14480p, iM14479o16, iArr[14], 6);
        int iM14480p4 = m14480p(iM14479o16, iM14480p3, iM14480p2, iM14480p, iArr[4], 7);
        int iM14480p5 = m14480p(iM14480p, iM14480p4, iM14480p3, iM14480p2, iArr[9], 14);
        int iM14480p6 = m14480p(iM14480p2, iM14480p5, iM14480p4, iM14480p3, iArr[15], 9);
        int iM14480p7 = m14480p(iM14480p3, iM14480p6, iM14480p5, iM14480p4, iArr[8], 13);
        int iM14480p8 = m14480p(iM14480p4, iM14480p7, iM14480p6, iM14480p5, iArr[1], 15);
        int iM14480p9 = m14480p(iM14480p5, iM14480p8, iM14480p7, iM14480p6, iArr[2], 14);
        int iM14480p10 = m14480p(iM14480p6, iM14480p9, iM14480p8, iM14480p7, iArr[7], 8);
        int iM14480p11 = m14480p(iM14480p7, iM14480p10, iM14480p9, iM14480p8, iArr[0], 13);
        int iM14480p12 = m14480p(iM14480p8, iM14480p11, iM14480p10, iM14480p9, iArr[6], 6);
        int iM14480p13 = m14480p(iM14480p9, iM14480p12, iM14480p11, iM14480p10, iArr[13], 5);
        int iM14480p14 = m14480p(iM14480p10, iM14480p13, iM14480p12, iM14480p11, iArr[11], 12);
        int iM14480p15 = m14480p(iM14480p11, iM14480p14, iM14480p13, iM14480p12, iArr[5], 7);
        int iM14480p16 = m14480p(iM14480p12, iM14480p15, iM14480p14, iM14480p13, iArr[12], 5);
        int iM14481q = m14481q(iM14480p13, iM14480p16, iM14480p15, iM14480p14, iArr[1], 11);
        int iM14481q2 = m14481q(iM14480p14, iM14481q, iM14480p16, iM14480p15, iArr[9], 12);
        int iM14481q3 = m14481q(iM14480p15, iM14481q2, iM14481q, iM14480p16, iArr[11], 14);
        int iM14481q4 = m14481q(iM14480p16, iM14481q3, iM14481q2, iM14481q, iArr[10], 15);
        int iM14481q5 = m14481q(iM14481q, iM14481q4, iM14481q3, iM14481q2, iArr[0], 14);
        int iM14481q6 = m14481q(iM14481q2, iM14481q5, iM14481q4, iM14481q3, iArr[8], 15);
        int iM14481q7 = m14481q(iM14481q3, iM14481q6, iM14481q5, iM14481q4, iArr[12], 9);
        int iM14481q8 = m14481q(iM14481q4, iM14481q7, iM14481q6, iM14481q5, iArr[4], 8);
        int iM14481q9 = m14481q(iM14481q5, iM14481q8, iM14481q7, iM14481q6, iArr[13], 9);
        int iM14481q10 = m14481q(iM14481q6, iM14481q9, iM14481q8, iM14481q7, iArr[3], 14);
        int iM14481q11 = m14481q(iM14481q7, iM14481q10, iM14481q9, iM14481q8, iArr[7], 5);
        int iM14481q12 = m14481q(iM14481q8, iM14481q11, iM14481q10, iM14481q9, iArr[15], 6);
        int iM14481q13 = m14481q(iM14481q9, iM14481q12, iM14481q11, iM14481q10, iArr[14], 8);
        int iM14481q14 = m14481q(iM14481q10, iM14481q13, iM14481q12, iM14481q11, iArr[5], 6);
        int iM14481q15 = m14481q(iM14481q11, iM14481q14, iM14481q13, iM14481q12, iArr[6], 5);
        int iM14481q16 = m14481q(iM14481q12, iM14481q15, iM14481q14, iM14481q13, iArr[2], 12);
        int iM14485u = m14485u(i11, i12, i13, i14, iArr[5], 8);
        int iM14485u2 = m14485u(i14, iM14485u, i12, i13, iArr[14], 9);
        int iM14485u3 = m14485u(i13, iM14485u2, iM14485u, i12, iArr[7], 9);
        int iM14485u4 = m14485u(i12, iM14485u3, iM14485u2, iM14485u, iArr[0], 11);
        int iM14485u5 = m14485u(iM14485u, iM14485u4, iM14485u3, iM14485u2, iArr[9], 13);
        int iM14485u6 = m14485u(iM14485u2, iM14485u5, iM14485u4, iM14485u3, iArr[2], 15);
        int iM14485u7 = m14485u(iM14485u3, iM14485u6, iM14485u5, iM14485u4, iArr[11], 15);
        int iM14485u8 = m14485u(iM14485u4, iM14485u7, iM14485u6, iM14485u5, iArr[4], 5);
        int iM14485u9 = m14485u(iM14485u5, iM14485u8, iM14485u7, iM14485u6, iArr[13], 7);
        int iM14485u10 = m14485u(iM14485u6, iM14485u9, iM14485u8, iM14485u7, iArr[6], 7);
        int iM14485u11 = m14485u(iM14485u7, iM14485u10, iM14485u9, iM14485u8, iArr[15], 8);
        int iM14485u12 = m14485u(iM14485u8, iM14485u11, iM14485u10, iM14485u9, iArr[8], 11);
        int iM14485u13 = m14485u(iM14485u9, iM14485u12, iM14485u11, iM14485u10, iArr[1], 14);
        int iM14485u14 = m14485u(iM14485u10, iM14485u13, iM14485u12, iM14485u11, iArr[10], 14);
        int iM14485u15 = m14485u(iM14485u11, iM14485u14, iM14485u13, iM14485u12, iArr[3], 12);
        int iM14485u16 = m14485u(iM14485u12, iM14485u15, iM14485u14, iM14485u13, iArr[12], 6);
        int iM14484t = m14484t(iM14485u13, iM14485u16, iM14485u15, iM14485u14, iArr[6], 9);
        int iM14484t2 = m14484t(iM14485u14, iM14484t, iM14485u16, iM14485u15, iArr[11], 13);
        int iM14484t3 = m14484t(iM14485u15, iM14484t2, iM14484t, iM14485u16, iArr[3], 15);
        int iM14484t4 = m14484t(iM14485u16, iM14484t3, iM14484t2, iM14484t, iArr[7], 7);
        int iM14484t5 = m14484t(iM14484t, iM14484t4, iM14484t3, iM14484t2, iArr[0], 12);
        int iM14484t6 = m14484t(iM14484t2, iM14484t5, iM14484t4, iM14484t3, iArr[13], 8);
        int iM14484t7 = m14484t(iM14484t3, iM14484t6, iM14484t5, iM14484t4, iArr[5], 9);
        int iM14484t8 = m14484t(iM14484t4, iM14484t7, iM14484t6, iM14484t5, iArr[10], 11);
        int iM14484t9 = m14484t(iM14484t5, iM14484t8, iM14484t7, iM14484t6, iArr[14], 7);
        int iM14484t10 = m14484t(iM14484t6, iM14484t9, iM14484t8, iM14484t7, iArr[15], 7);
        int iM14484t11 = m14484t(iM14484t7, iM14484t10, iM14484t9, iM14484t8, iArr[8], 12);
        int iM14484t12 = m14484t(iM14484t8, iM14484t11, iM14484t10, iM14484t9, iArr[12], 7);
        int iM14484t13 = m14484t(iM14484t9, iM14484t12, iM14484t11, iM14484t10, iArr[4], 6);
        int iM14484t14 = m14484t(iM14484t10, iM14484t13, iM14484t12, iM14484t11, iArr[9], 15);
        int iM14484t15 = m14484t(iM14484t11, iM14484t14, iM14484t13, iM14484t12, iArr[1], 13);
        int iM14484t16 = m14484t(iM14484t12, iM14484t15, iM14484t14, iM14484t13, iArr[2], 11);
        int iM14483s = m14483s(iM14484t13, iM14484t16, iM14484t15, iM14484t14, iArr[15], 9);
        int iM14483s2 = m14483s(iM14484t14, iM14483s, iM14484t16, iM14484t15, iArr[5], 7);
        int iM14483s3 = m14483s(iM14484t15, iM14483s2, iM14483s, iM14484t16, iArr[1], 15);
        int iM14483s4 = m14483s(iM14484t16, iM14483s3, iM14483s2, iM14483s, iArr[3], 11);
        int iM14483s5 = m14483s(iM14483s, iM14483s4, iM14483s3, iM14483s2, iArr[7], 8);
        int iM14483s6 = m14483s(iM14483s2, iM14483s5, iM14483s4, iM14483s3, iArr[14], 6);
        int iM14483s7 = m14483s(iM14483s3, iM14483s6, iM14483s5, iM14483s4, iArr[6], 6);
        int iM14483s8 = m14483s(iM14483s4, iM14483s7, iM14483s6, iM14483s5, iArr[9], 14);
        int iM14483s9 = m14483s(iM14483s5, iM14483s8, iM14483s7, iM14483s6, iArr[11], 12);
        int iM14483s10 = m14483s(iM14483s6, iM14483s9, iM14483s8, iM14483s7, iArr[8], 13);
        int iM14483s11 = m14483s(iM14483s7, iM14483s10, iM14483s9, iM14483s8, iArr[12], 5);
        int iM14483s12 = m14483s(iM14483s8, iM14483s11, iM14483s10, iM14483s9, iArr[2], 14);
        int iM14483s13 = m14483s(iM14483s9, iM14483s12, iM14483s11, iM14483s10, iArr[10], 13);
        int iM14483s14 = m14483s(iM14483s10, iM14483s13, iM14483s12, iM14483s11, iArr[0], 13);
        int iM14483s15 = m14483s(iM14483s11, iM14483s14, iM14483s13, iM14483s12, iArr[4], 7);
        int iM14483s16 = m14483s(iM14483s12, iM14483s15, iM14483s14, iM14483s13, iArr[13], 5);
        int iM14482r = m14482r(iM14483s13, iM14483s16, iM14483s15, iM14483s14, iArr[8], 15);
        int iM14482r2 = m14482r(iM14483s14, iM14482r, iM14483s16, iM14483s15, iArr[6], 5);
        int iM14482r3 = m14482r(iM14483s15, iM14482r2, iM14482r, iM14483s16, iArr[4], 8);
        int iM14482r4 = m14482r(iM14483s16, iM14482r3, iM14482r2, iM14482r, iArr[1], 11);
        int iM14482r5 = m14482r(iM14482r, iM14482r4, iM14482r3, iM14482r2, iArr[3], 14);
        int iM14482r6 = m14482r(iM14482r2, iM14482r5, iM14482r4, iM14482r3, iArr[11], 14);
        int iM14482r7 = m14482r(iM14482r3, iM14482r6, iM14482r5, iM14482r4, iArr[15], 6);
        int iM14482r8 = m14482r(iM14482r4, iM14482r7, iM14482r6, iM14482r5, iArr[0], 14);
        int iM14482r9 = m14482r(iM14482r5, iM14482r8, iM14482r7, iM14482r6, iArr[5], 6);
        int iM14482r10 = m14482r(iM14482r6, iM14482r9, iM14482r8, iM14482r7, iArr[12], 9);
        int iM14482r11 = m14482r(iM14482r7, iM14482r10, iM14482r9, iM14482r8, iArr[2], 12);
        int iM14482r12 = m14482r(iM14482r8, iM14482r11, iM14482r10, iM14482r9, iArr[13], 9);
        int iM14482r13 = m14482r(iM14482r9, iM14482r12, iM14482r11, iM14482r10, iArr[9], 12);
        int iM14482r14 = m14482r(iM14482r10, iM14482r13, iM14482r12, iM14482r11, iArr[7], 5);
        int iM14482r15 = m14482r(iM14482r11, iM14482r14, iM14482r13, iM14482r12, iArr[10], 15);
        int iM14482r16 = m14482r(iM14482r12, iM14482r15, iM14482r14, iM14482r13, iArr[14], 8);
        int i15 = iM14481q15 + this.f28552f + iM14482r14;
        this.f28552f = this.f28553s + iM14481q14 + iM14482r13;
        this.f28553s = this.f28548H + iM14481q13 + iM14482r16;
        this.f28548H = this.f28551e + iM14481q16 + iM14482r15;
        this.f28551e = i15;
        this.f28550M = 0;
        for (int i16 = 0; i16 != iArr.length; i16++) {
            iArr[i16] = 0;
        }
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: l */
    public final void mo14390l(long j11) {
        if (this.f28550M > 14) {
            mo14389k();
        }
        int[] iArr = this.f28549L;
        iArr[14] = (int) j11;
        iArr[15] = (int) (j11 >>> 32);
    }

    @Override // l00.AbstractC6492j
    /* JADX INFO: renamed from: m */
    public final void mo14391m(int i11, byte[] bArr) {
        int i12 = this.f28550M;
        this.f28550M = i12 + 1;
        this.f28549L[i12] = AbstractC1064d.m2621I(i11, bArr);
        if (this.f28550M == 16) {
            mo14389k();
        }
    }

    @Override // l00.AbstractC6492j, h00.InterfaceC5263v
    public final void reset() {
        super.reset();
        this.f28551e = 1732584193;
        this.f28552f = -271733879;
        this.f28553s = -1732584194;
        this.f28548H = 271733878;
        this.f28550M = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f28549L;
            if (i11 == iArr.length) {
                return;
            }
            iArr[i11] = 0;
            i11++;
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m14487w(C6511v c6511v) {
        m14427a(c6511v);
        this.f28551e = c6511v.f28551e;
        this.f28552f = c6511v.f28552f;
        this.f28553s = c6511v.f28553s;
        this.f28548H = c6511v.f28548H;
        int[] iArr = c6511v.f28549L;
        System.arraycopy(iArr, 0, this.f28549L, 0, iArr.length);
        this.f28550M = c6511v.f28550M;
    }

    public C6511v(C6511v c6511v) {
        super(c6511v.f28429a);
        this.f28549L = new int[16];
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        m14487w(c6511v);
    }
}
