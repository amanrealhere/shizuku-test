package n50;

import java.util.Arrays;
import l50.InterfaceC6619b;
import org.tensorflow.lite.EnumC7962a;
import p522w9.AbstractC11135jf;
import q50.AbstractC8519b;

/* JADX INFO: renamed from: n50.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C7490b implements InterfaceC6619b {

    /* JADX INFO: renamed from: a */
    public final float[] f31333a;

    /* JADX INFO: renamed from: b */
    public final float[] f31334b;

    /* JADX INFO: renamed from: c */
    public final int f31335c;

    /* JADX INFO: renamed from: d */
    public final boolean f31336d;

    public C7490b() {
        float f11 = Float.isInfinite(255.0f) ? 1.0f : 255.0f;
        AbstractC11135jf.m20432a("Stddev cannot be zero.", f11 != 0.0f);
        this.f31336d = f11 == 1.0f;
        this.f31333a = new float[]{0.0f};
        this.f31334b = new float[]{f11};
        this.f31335c = 1;
    }

    @Override // l50.InterfaceC6618a
    /* JADX INFO: renamed from: a */
    public final AbstractC8519b apply(AbstractC8519b abstractC8519b) {
        if (this.f31336d) {
            return abstractC8519b;
        }
        abstractC8519b.m17622b();
        int[] iArr = abstractC8519b.f36096b;
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        int i11 = this.f31335c;
        AbstractC11135jf.m20432a("Number of means (stddevs) is not same with number of channels (size of last axis).", i11 == 1 || (iArrCopyOf.length != 0 && iArrCopyOf[iArrCopyOf.length - 1] == i11));
        float[] fArrMo17625i = abstractC8519b.mo17625i();
        int i12 = 0;
        for (int i13 = 0; i13 < fArrMo17625i.length; i13++) {
            fArrMo17625i[i13] = (fArrMo17625i[i13] - this.f31333a[i12]) / this.f31334b[i12];
            i12 = (i12 + 1) % i11;
        }
        AbstractC8519b abstractC8519bM17618e = abstractC8519b.f36098d ? AbstractC8519b.m17618e(EnumC7962a.FLOAT32) : AbstractC8519b.m17619f(iArrCopyOf, EnumC7962a.FLOAT32);
        abstractC8519bM17618e.mo17628l(iArrCopyOf, fArrMo17625i);
        return abstractC8519bM17618e;
    }

    public C7490b(float[] fArr, float[] fArr2) {
        AbstractC11135jf.m20433b(fArr, "Mean cannot be null");
        AbstractC11135jf.m20433b(fArr2, "Stddev cannot be null");
        AbstractC11135jf.m20432a("Per channel normalization requires same number of means and stddevs", fArr.length == fArr2.length);
        AbstractC11135jf.m20432a("Means and stddevs are empty.", fArr.length > 0);
        this.f31333a = (float[]) fArr.clone();
        this.f31334b = (float[]) fArr2.clone();
        this.f31335c = fArr.length;
        boolean z9 = true;
        for (int i11 = 0; i11 < this.f31335c; i11++) {
            AbstractC11135jf.m20432a("Stddev cannot be zero.", this.f31334b[i11] != 0.0f);
            if (this.f31334b[i11] != 1.0f || this.f31333a[i11] != 0.0f) {
                z9 = false;
            }
        }
        this.f31336d = z9;
    }
}
