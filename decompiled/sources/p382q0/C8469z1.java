package p382q0;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6406k;
import p274l1.C6518c;
import p274l1.C6521f;
import p299m1.C7064p;
import p333o1.InterfaceC7765d;
import p522w9.AbstractC11247pd;
import p522w9.AbstractC11304sd;
import p578y9.AbstractC12667uc;

/* JADX INFO: renamed from: q0.z1 */
/* JADX INFO: loaded from: classes.dex */
public final class C8469z1 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ float f35932H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ Function2 f35933L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ Function3 f35934M;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C8418m2 f35935b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f35936c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f35937d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f35938e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long f35939f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ float f35940s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8469z1(C8418m2 c8418m2, long j11, long j12, long j13, long j14, float f11, float f12, Function2 function2, Function3 function3) {
        super(1);
        this.f35935b = c8418m2;
        this.f35936c = j11;
        this.f35937d = j12;
        this.f35938e = j13;
        this.f35939f = j14;
        this.f35940s = f11;
        this.f35932H = f12;
        this.f35933L = function2;
        this.f35934M = function3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fMo118N;
        float f11;
        float f12;
        Function2 function2;
        InterfaceC7765d interfaceC7765d = (InterfaceC7765d) obj;
        C8372b2 c8372b2 = C8372b2.f35460a;
        C8418m2 c8418m2 = this.f35935b;
        float[] fArr = c8418m2.f35700d;
        float fM17512b = c8418m2.m17512b();
        float fMo116E = interfaceC7765d.mo116E(c8418m2.f35703g.m18963d());
        float fMo115D = interfaceC7765d.mo115D(0);
        float fMo116E2 = interfaceC7765d.mo116E(c8418m2.f35704h.m18963d());
        long jM20526a = AbstractC11247pd.m20526a(0.0f, C6518c.m14523e(interfaceC7765d.mo3202V()));
        long jM20526a2 = AbstractC11247pd.m20526a(C6521f.m14539d(interfaceC7765d.mo3204c()), C6518c.m14523e(interfaceC7765d.mo3202V()));
        float fMo118N2 = interfaceC7765d.mo118N(fMo116E);
        long jM20526a3 = AbstractC11247pd.m20526a(((C6518c.m14522d(jM20526a2) - C6518c.m14522d(jM20526a)) * fM17512b) + C6518c.m14522d(jM20526a), C6518c.m14523e(interfaceC7765d.mo3202V()));
        long jM20526a4 = AbstractC11247pd.m20526a(((C6518c.m14522d(jM20526a2) - C6518c.m14522d(jM20526a)) * 0.0f) + C6518c.m14522d(jM20526a), C6518c.m14523e(interfaceC7765d.mo3202V()));
        float f13 = 2;
        float f14 = fMo118N2 / f13;
        float fMo118N3 = interfaceC7765d.mo118N(this.f35932H);
        float f15 = this.f35940s;
        if (Float.compare(f15, 0) > 0) {
            interfaceC7765d.mo118N(fMo115D);
            interfaceC7765d.mo118N(f15);
            fMo118N = interfaceC7765d.mo118N(f15) + (interfaceC7765d.mo118N(fMo116E2) / f13);
        } else {
            fMo118N = 0.0f;
        }
        float fM14522d = C6518c.m14522d(jM20526a3);
        float fM14522d2 = (C6518c.m14522d(jM20526a2) - fMo118N) - f14;
        Function2 function3 = this.f35933L;
        if (fM14522d < fM14522d2) {
            float fM14522d3 = C6518c.m14522d(jM20526a3) + fMo118N;
            float fM14522d4 = C6518c.m14522d(jM20526a2);
            f11 = fMo118N2;
            function2 = function3;
            f12 = 0.0f;
            C8372b2.m17488d(interfaceC7765d, AbstractC11247pd.m20526a(fM14522d3, 0.0f), AbstractC11304sd.m20561a(fM14522d4 - fM14522d3, fMo118N2), this.f35936c, fMo118N3, f14);
            fMo118N3 = fMo118N3;
            f14 = f14;
            if (function2 != null) {
                function2.invoke(interfaceC7765d, new C6518c(AbstractC11247pd.m20526a(fM14522d4 - f14, C6518c.m14523e(interfaceC7765d.mo3202V()))));
            }
        } else {
            f11 = fMo118N2;
            f12 = 0.0f;
            function2 = function3;
        }
        float fM14522d5 = (C6518c.m14522d(jM20526a3) - fMo118N) - f12;
        if (fM14522d5 > f14) {
            float f16 = f12;
            C8372b2.m17488d(interfaceC7765d, AbstractC11247pd.m20526a(f16, f16), AbstractC11304sd.m20561a(fM14522d5, f11), this.f35937d, f14, fMo118N3);
        }
        long jM20526a5 = AbstractC11247pd.m20526a(C6518c.m14522d(jM20526a) + f14, C6518c.m14523e(jM20526a));
        long jM20526a6 = AbstractC11247pd.m20526a(C6518c.m14522d(jM20526a2) - f14, C6518c.m14523e(jM20526a2));
        C6518c.m14522d(jM20526a4);
        C6518c.m14522d(jM20526a4);
        float fM14522d6 = C6518c.m14522d(jM20526a3) - fMo118N;
        float fM14522d7 = C6518c.m14522d(jM20526a3) + fMo118N;
        int length = fArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            float f17 = fArr[i11];
            int i13 = i12 + 1;
            boolean z9 = true;
            long j11 = jM20526a5;
            if (function2 == null || i12 != fArr.length - 1) {
                if (f17 <= fM17512b && f17 >= 0.0f) {
                    z9 = false;
                }
                function2 = function2;
                long jM20526a7 = AbstractC11247pd.m20526a(C6518c.m14522d((((long) Float.floatToRawIntBits(AbstractC12667uc.m22182b(Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (jM20526a6 >> 32)), f17))) << 32) | (((long) Float.floatToRawIntBits(AbstractC12667uc.m22182b(Float.intBitsToFloat((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white)), Float.intBitsToFloat((int) (jM20526a6 & SeslTokenColorPrimitives.basic_token_gray_white)), f17))) & SeslTokenColorPrimitives.basic_token_gray_white)), C6518c.m14523e(interfaceC7765d.mo3202V()));
                float fM14522d8 = C6518c.m14522d(jM20526a7);
                if (fM14522d8 < fM14522d6 || fM14522d8 > fM14522d7) {
                    this.f35934M.invoke(interfaceC7765d, new C6518c(jM20526a7), new C7064p(z9 ? this.f35938e : this.f35939f));
                }
            }
            i11++;
            i12 = i13;
            jM20526a5 = j11;
        }
        return Unit.f28134a;
    }
}
