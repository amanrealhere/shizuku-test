package p040c0;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p274l1.C6518c;
import p274l1.C6519d;
import p274l1.C6521f;
import p494v2.C10644e;
import p494v2.C10645f;
import p494v2.C10646g;
import p494v2.C10648i;
import p522w9.AbstractC11247pd;
import p522w9.AbstractC11304sd;
import p578y9.AbstractC12378ea;
import p578y9.AbstractC12396fa;

/* JADX INFO: renamed from: c0.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1296p0 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: H */
    public static final C1296p0 f5353H;

    /* JADX INFO: renamed from: L */
    public static final C1296p0 f5354L;

    /* JADX INFO: renamed from: M */
    public static final C1296p0 f5355M;

    /* JADX INFO: renamed from: Q */
    public static final C1296p0 f5356Q;

    /* JADX INFO: renamed from: V1 */
    public static final C1296p0 f5357V1;

    /* JADX INFO: renamed from: X */
    public static final C1296p0 f5358X;

    /* JADX INFO: renamed from: Y */
    public static final C1296p0 f5359Y;

    /* JADX INFO: renamed from: Z */
    public static final C1296p0 f5360Z;

    /* JADX INFO: renamed from: c */
    public static final C1296p0 f5361c;

    /* JADX INFO: renamed from: d */
    public static final C1296p0 f5362d;

    /* JADX INFO: renamed from: e */
    public static final C1296p0 f5363e;

    /* JADX INFO: renamed from: f */
    public static final C1296p0 f5364f;

    /* JADX INFO: renamed from: h2 */
    public static final C1296p0 f5365h2;

    /* JADX INFO: renamed from: i2 */
    public static final C1296p0 f5366i2;

    /* JADX INFO: renamed from: j2 */
    public static final C1296p0 f5367j2;

    /* JADX INFO: renamed from: k2 */
    public static final C1296p0 f5368k2;

    /* JADX INFO: renamed from: l2 */
    public static final C1296p0 f5369l2;

    /* JADX INFO: renamed from: m2 */
    public static final C1296p0 f5370m2;

    /* JADX INFO: renamed from: s */
    public static final C1296p0 f5371s;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f5372b;

    static {
        int i11 = 1;
        f5361c = new C1296p0(i11, 0);
        f5362d = new C1296p0(i11, 1);
        f5363e = new C1296p0(i11, 2);
        f5364f = new C1296p0(i11, 3);
        f5371s = new C1296p0(i11, 4);
        f5353H = new C1296p0(i11, 5);
        f5354L = new C1296p0(i11, 6);
        f5355M = new C1296p0(i11, 7);
        f5356Q = new C1296p0(i11, 8);
        f5358X = new C1296p0(i11, 9);
        f5359Y = new C1296p0(i11, 10);
        f5360Z = new C1296p0(i11, 11);
        f5357V1 = new C1296p0(i11, 12);
        f5365h2 = new C1296p0(i11, 13);
        f5366i2 = new C1296p0(i11, 14);
        f5367j2 = new C1296p0(i11, 15);
        f5368k2 = new C1296p0(i11, 16);
        f5369l2 = new C1296p0(i11, 17);
        f5370m2 = new C1296p0(i11, 18);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1296p0(int i11, int i12) {
        super(i11);
        this.f5372b = i12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f5372b) {
            case 0:
                return Unit.f28134a;
            case 1:
                long j11 = ((C10645f) obj).f42521a;
                return new C1295p(Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white)));
            case 2:
                C1295p c1295p = (C1295p) obj;
                return new C10645f((((long) Float.floatToRawIntBits(c1295p.f5352b)) & SeslTokenColorPrimitives.basic_token_gray_white) | (((long) Float.floatToRawIntBits(c1295p.f5351a)) << 32));
            case 3:
                return new C1293o(((C10644e) obj).f42520a);
            case 4:
                return new C10644e(((C1293o) obj).f5345a);
            case 5:
                return new C1293o(((Number) obj).floatValue());
            case 6:
                return Float.valueOf(((C1293o) obj).f5345a);
            case 7:
                long j12 = ((C10646g) obj).f42522a;
                return new C1295p((int) (j12 >> 32), (int) (j12 & SeslTokenColorPrimitives.basic_token_gray_white));
            case 8:
                C1295p c1295p2 = (C1295p) obj;
                return new C10646g(AbstractC12378ea.m21897a(Math.round(c1295p2.f5351a), Math.round(c1295p2.f5352b)));
            case 9:
                long j13 = ((C10648i) obj).f42528a;
                return new C1295p((int) (j13 >> 32), (int) (j13 & SeslTokenColorPrimitives.basic_token_gray_white));
            case 10:
                C1295p c1295p3 = (C1295p) obj;
                int iRound = Math.round(c1295p3.f5351a);
                if (iRound < 0) {
                    iRound = 0;
                }
                int iRound2 = Math.round(c1295p3.f5352b);
                return new C10648i(AbstractC12396fa.m21909a(iRound, iRound2 >= 0 ? iRound2 : 0));
            case 11:
                return new C1293o(((Number) obj).intValue());
            case 12:
                return Integer.valueOf((int) ((C1293o) obj).f5345a);
            case 13:
                long j14 = ((C6518c) obj).f28596a;
                return new C1295p(C6518c.m14522d(j14), C6518c.m14523e(j14));
            case 14:
                C1295p c1295p4 = (C1295p) obj;
                return new C6518c(AbstractC11247pd.m20526a(c1295p4.f5351a, c1295p4.f5352b));
            case 15:
                C6519d c6519d = (C6519d) obj;
                return new C1299r(c6519d.f28598a, c6519d.f28599b, c6519d.f28600c, c6519d.f28601d);
            case 16:
                C1299r c1299r = (C1299r) obj;
                return new C6519d(c1299r.f5378a, c1299r.f5379b, c1299r.f5380c, c1299r.f5381d);
            case 17:
                long j15 = ((C6521f) obj).f28610a;
                return new C1295p(C6521f.m14539d(j15), C6521f.m14537b(j15));
            default:
                C1295p c1295p5 = (C1295p) obj;
                return new C6521f(AbstractC11304sd.m20561a(c1295p5.f5351a, c1295p5.f5352b));
        }
    }
}
