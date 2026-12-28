package l00;

import b50.AbstractC1064d;
import b50.InterfaceC1065e;
import h00.EnumC5244j;
import h00.InterfaceC5264w;

/* JADX INFO: renamed from: l00.o */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6502o implements InterfaceC5264w, InterfaceC1065e {

    /* JADX INFO: renamed from: h2 */
    public static final long[] f28480h2 = {4794697086780616226L, 8158064640168781261L, -5349999486874862801L, -1606136188198331460L, 4131703408338449720L, 6480981068601479193L, -7908458776815382629L, -6116909921290321640L, -2880145864133508542L, 1334009975649890238L, 2608012711638119052L, 6128411473006802146L, 8268148722764581231L, -9160688886553864527L, -7215885187991268811L, -4495734319001033068L, -1973867731355612462L, -1171420211273849373L, 1135362057144423861L, 2597628984639134821L, 3308224258029322869L, 5365058923640841347L, 6679025012923562964L, 8573033837759648693L, -7476448914759557205L, -6327057829258317296L, -5763719355590565569L, -4658551843659510044L, -4116276920077217854L, -3051310485924567259L, 489312712824947311L, 1452737877330783856L, 2861767655752347644L, 3322285676063803686L, 5560940570517711597L, 5996557281743188959L, 7280758554555802590L, 8532644243296465576L, -9096487096722542874L, -7894198246740708037L, -6719396339535248540L, -6333637450476146687L, -4446306890439682159L, -4076793802049405392L, -3345356375505022440L, -2983346525034927856L, -860691631967231958L, 1182934255886127544L, 1847814050463011016L, 2177327727835720531L, 2830643537854262169L, 3796741975233480872L, 4115178125766777443L, 5681478168544905931L, 6601373596472566643L, 7507060721942968483L, 8399075790359081724L, 8693463985226723168L, -8878714635349349518L, -8302665154208450068L, -8016688836872298968L, -6606660893046293015L, -4685533653050689259L, -4147400797238176981L, -3880063495543823972L, -3348786107499101689L, -1523767162380948706L, -757361751448694408L, 500013540394364858L, 748580250866718886L, 1242879168328830382L, 1977374033974150939L, 2944078676154940804L, 3659926193048069267L, 4368137639120453308L, 4836135668995329356L, 5532061633213252278L, 6448918945643986474L, 6902733635092675308L, 7801388544844847127L};

    /* JADX INFO: renamed from: H */
    public long f28481H;

    /* JADX INFO: renamed from: L */
    public long f28482L;

    /* JADX INFO: renamed from: M */
    public long f28483M;

    /* JADX INFO: renamed from: Q */
    public long f28484Q;

    /* JADX INFO: renamed from: V1 */
    public int f28485V1;

    /* JADX INFO: renamed from: X */
    public long f28486X;

    /* JADX INFO: renamed from: Y */
    public long f28487Y;

    /* JADX INFO: renamed from: Z */
    public final long[] f28488Z;

    /* JADX INFO: renamed from: a */
    public final EnumC5244j f28489a;

    /* JADX INFO: renamed from: b */
    public final byte[] f28490b;

    /* JADX INFO: renamed from: c */
    public int f28491c;

    /* JADX INFO: renamed from: d */
    public long f28492d;

    /* JADX INFO: renamed from: e */
    public long f28493e;

    /* JADX INFO: renamed from: f */
    public long f28494f;

    /* JADX INFO: renamed from: s */
    public long f28495s;

    public AbstractC6502o(EnumC5244j enumC5244j) {
        this.f28490b = new byte[8];
        this.f28488Z = new long[80];
        this.f28489a = enumC5244j;
        this.f28491c = 0;
        reset();
    }

    /* JADX INFO: renamed from: a */
    public static long m14453a(long j11, long j12, long j13) {
        return ((~j11) & j13) ^ (j12 & j11);
    }

    /* JADX INFO: renamed from: j */
    public static long m14454j(long j11, long j12, long j13) {
        return ((j11 & j13) ^ (j11 & j12)) ^ (j12 & j13);
    }

    /* JADX INFO: renamed from: k */
    public static long m14455k(long j11) {
        return ((j11 >>> 39) | (j11 << 25)) ^ (((j11 << 36) | (j11 >>> 28)) ^ ((j11 << 30) | (j11 >>> 34)));
    }

    /* JADX INFO: renamed from: l */
    public static long m14456l(long j11) {
        return ((j11 >>> 41) | (j11 << 23)) ^ (((j11 << 50) | (j11 >>> 14)) ^ ((j11 << 46) | (j11 >>> 18)));
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: d */
    public final void mo11226d(byte b9) {
        int i11 = this.f28491c;
        int i12 = i11 + 1;
        this.f28491c = i12;
        byte[] bArr = this.f28490b;
        bArr[i11] = b9;
        if (i12 == bArr.length) {
            this.f28488Z[this.f28485V1] = AbstractC1064d.m2644e(0, bArr);
            int i13 = this.f28485V1 + 1;
            this.f28485V1 = i13;
            if (i13 == 16) {
                m14459o();
            }
            this.f28491c = 0;
        }
        this.f28492d++;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: e */
    public final void mo11227e(int i11, int i12, byte[] bArr) {
        while (this.f28491c != 0 && i12 > 0) {
            mo11226d(bArr[i11]);
            i11++;
            i12--;
        }
        while (true) {
            byte[] bArr2 = this.f28490b;
            if (i12 < bArr2.length) {
                break;
            }
            this.f28488Z[this.f28485V1] = AbstractC1064d.m2644e(i11, bArr);
            int i13 = this.f28485V1 + 1;
            this.f28485V1 = i13;
            if (i13 == 16) {
                m14459o();
            }
            i11 += bArr2.length;
            i12 -= bArr2.length;
            this.f28492d += (long) bArr2.length;
        }
        while (i12 > 0) {
            mo11226d(bArr[i11]);
            i11++;
            i12--;
        }
    }

    @Override // h00.InterfaceC5264w
    /* JADX INFO: renamed from: g */
    public final int mo12732g() {
        return 128;
    }

    /* JADX INFO: renamed from: m */
    public final void m14457m(AbstractC6502o abstractC6502o) {
        byte[] bArr = abstractC6502o.f28490b;
        System.arraycopy(bArr, 0, this.f28490b, 0, bArr.length);
        this.f28491c = abstractC6502o.f28491c;
        this.f28492d = abstractC6502o.f28492d;
        this.f28493e = abstractC6502o.f28493e;
        this.f28494f = abstractC6502o.f28494f;
        this.f28495s = abstractC6502o.f28495s;
        this.f28481H = abstractC6502o.f28481H;
        this.f28482L = abstractC6502o.f28482L;
        this.f28483M = abstractC6502o.f28483M;
        this.f28484Q = abstractC6502o.f28484Q;
        this.f28486X = abstractC6502o.f28486X;
        this.f28487Y = abstractC6502o.f28487Y;
        long[] jArr = abstractC6502o.f28488Z;
        System.arraycopy(jArr, 0, this.f28488Z, 0, jArr.length);
        this.f28485V1 = abstractC6502o.f28485V1;
    }

    /* JADX INFO: renamed from: n */
    public final void m14458n() {
        long j11 = this.f28492d;
        if (j11 > 2305843009213693951L) {
            this.f28493e += j11 >>> 61;
            this.f28492d = j11 & 2305843009213693951L;
        }
        long j12 = this.f28492d << 3;
        long j13 = this.f28493e;
        byte b9 = -128;
        while (true) {
            mo11226d(b9);
            if (this.f28491c == 0) {
                break;
            } else {
                b9 = 0;
            }
        }
        if (this.f28485V1 > 14) {
            m14459o();
        }
        long[] jArr = this.f28488Z;
        jArr[14] = j13;
        jArr[15] = j12;
        m14459o();
    }

    /* JADX INFO: renamed from: o */
    public final void m14459o() {
        long[] jArr;
        long j11 = this.f28492d;
        if (j11 > 2305843009213693951L) {
            this.f28493e += j11 >>> 61;
            this.f28492d = j11 & 2305843009213693951L;
        }
        int i11 = 16;
        while (true) {
            jArr = this.f28488Z;
            if (i11 > 79) {
                break;
            }
            long j12 = jArr[i11 - 2];
            long j13 = ((j12 >>> 6) ^ (((j12 << 45) | (j12 >>> 19)) ^ ((j12 << 3) | (j12 >>> 61)))) + jArr[i11 - 7];
            long j14 = jArr[i11 - 15];
            jArr[i11] = j13 + ((((j14 >>> 8) | (j14 << 56)) ^ ((j14 << 63) | (j14 >>> 1))) ^ (j14 >>> 7)) + jArr[i11 - 16];
            i11++;
        }
        long j15 = this.f28494f;
        long j16 = this.f28495s;
        long j17 = this.f28481H;
        long j18 = this.f28482L;
        long j19 = this.f28483M;
        long j21 = this.f28484Q;
        long j22 = this.f28486X;
        long j23 = j15;
        long j24 = j18;
        long j25 = j16;
        long j26 = j19;
        long j27 = j17;
        long j28 = j21;
        long j29 = this.f28487Y;
        int i12 = 0;
        int i13 = 0;
        while (i12 < 10) {
            long jM14456l = m14456l(j26);
            long jM14453a = m14453a(j26, j28, j22);
            long j31 = j26;
            long j32 = j22;
            long j33 = j28;
            long[] jArr2 = f28480h2;
            int i14 = i13 + 1;
            long j34 = jM14456l + jM14453a + jArr2[i13] + jArr[i13] + j29;
            long j35 = j24 + j34;
            long j36 = j25;
            long j37 = j27;
            long jM14455k = m14455k(j23) + m14454j(j23, j36, j37) + j34;
            long jM14456l2 = m14456l(j35) + m14453a(j35, j31, j33) + jArr2[i14];
            int i15 = i13 + 2;
            long j38 = jM14456l2 + jArr[i14] + j32;
            long j39 = j37 + j38;
            long j41 = j23;
            long jM14455k2 = m14455k(jM14455k) + m14454j(jM14455k, j41, j36) + j38;
            int i16 = i13 + 3;
            long jM14456l3 = m14456l(j39) + m14453a(j39, j35, j31) + jArr2[i15] + jArr[i15] + j33;
            long j42 = j36 + jM14456l3;
            long jM14455k3 = m14455k(jM14455k2) + m14454j(jM14455k2, jM14455k, j41) + jM14456l3;
            int i17 = i13 + 4;
            long jM14456l4 = m14456l(j42) + m14453a(j42, j39, j35) + jArr2[i16] + jArr[i16] + j31;
            long j43 = j41 + jM14456l4;
            long jM14455k4 = m14455k(jM14455k3) + m14454j(jM14455k3, jM14455k2, jM14455k) + jM14456l4;
            int i18 = i13 + 5;
            long jM14456l5 = m14456l(j43) + m14453a(j43, j42, j39) + jArr2[i17] + jArr[i17] + j35;
            long j44 = jM14455k + jM14456l5;
            long jM14455k5 = m14455k(jM14455k4) + m14454j(jM14455k4, jM14455k3, jM14455k2) + jM14456l5;
            int i19 = i13 + 6;
            long jM14456l6 = m14456l(j44) + m14453a(j44, j43, j42) + jArr2[i18] + jArr[i18] + j39;
            long j45 = jM14455k2 + jM14456l6;
            long jM14455k6 = m14455k(jM14455k5) + m14454j(jM14455k5, jM14455k4, jM14455k3) + jM14456l6;
            int i21 = i13 + 7;
            long jM14456l7 = m14456l(j45) + m14453a(j45, j44, j43) + jArr2[i19] + jArr[i19] + j42;
            long j46 = jM14455k3 + jM14456l7;
            long jM14455k7 = m14455k(jM14455k6) + m14454j(jM14455k6, jM14455k5, jM14455k4) + jM14456l7;
            i13 += 8;
            long jM14456l8 = m14456l(j46) + m14453a(j46, j45, j44) + jArr2[i21] + jArr[i21] + j43;
            long j47 = jM14455k4 + jM14456l8;
            long jM14455k8 = jM14456l8 + m14455k(jM14455k7) + m14454j(jM14455k7, jM14455k6, jM14455k5);
            i12++;
            j28 = j46;
            j27 = jM14455k6;
            j26 = j47;
            j29 = j44;
            j25 = jM14455k7;
            j24 = jM14455k5;
            j22 = j45;
            j23 = jM14455k8;
        }
        this.f28494f += j23;
        this.f28495s += j25;
        this.f28481H += j27;
        this.f28482L += j24;
        this.f28483M += j26;
        this.f28484Q += j28;
        this.f28486X += j22;
        this.f28487Y += j29;
        this.f28485V1 = 0;
        for (int i22 = 0; i22 < 16; i22++) {
            jArr[i22] = 0;
        }
    }

    @Override // h00.InterfaceC5263v
    public void reset() {
        this.f28492d = 0L;
        this.f28493e = 0L;
        int i11 = 0;
        this.f28491c = 0;
        int i12 = 0;
        while (true) {
            byte[] bArr = this.f28490b;
            if (i12 >= bArr.length) {
                break;
            }
            bArr[i12] = 0;
            i12++;
        }
        this.f28485V1 = 0;
        while (true) {
            long[] jArr = this.f28488Z;
            if (i11 == jArr.length) {
                return;
            }
            jArr[i11] = 0;
            i11++;
        }
    }

    public AbstractC6502o(AbstractC6502o abstractC6502o) {
        this.f28490b = new byte[8];
        this.f28488Z = new long[80];
        this.f28489a = abstractC6502o.f28489a;
        m14457m(abstractC6502o);
    }
}
