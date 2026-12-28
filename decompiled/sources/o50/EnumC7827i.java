package o50;

import android.graphics.Bitmap;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.Arrays;
import p522w9.AbstractC11135jf;
import q50.AbstractC8519b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: o50.i */
/* JADX INFO: loaded from: classes2.dex */
public abstract class EnumC7827i {
    private static final /* synthetic */ EnumC7827i[] $VALUES;
    private static final int BATCH_DIM = 0;
    private static final int BATCH_VALUE = 1;
    private static final int CHANNEL_DIM = 3;
    public static final EnumC7827i GRAYSCALE;
    private static final int HEIGHT_DIM = 1;
    public static final EnumC7827i NV12;
    public static final EnumC7827i NV21;
    public static final EnumC7827i RGB;
    private static final int WIDTH_DIM = 2;
    public static final EnumC7827i YUV_420_888;
    public static final EnumC7827i YV12;
    public static final EnumC7827i YV21;
    private final int value;

    static {
        C7819a c7819a = new C7819a("RGB", 0, 0);
        RGB = c7819a;
        C7820b c7820b = new C7820b("GRAYSCALE", 1, 1);
        GRAYSCALE = c7820b;
        C7821c c7821c = new C7821c("NV12", 2, 2);
        NV12 = c7821c;
        C7822d c7822d = new C7822d("NV21", 3, 3);
        NV21 = c7822d;
        C7823e c7823e = new C7823e("YV12", 4, 4);
        YV12 = c7823e;
        C7824f c7824f = new C7824f("YV21", 5, 5);
        YV21 = c7824f;
        C7825g c7825g = new C7825g("YUV_420_888", 6, 6);
        YUV_420_888 = c7825g;
        $VALUES = new EnumC7827i[]{c7819a, c7820b, c7821c, c7822d, c7823e, c7824f, c7825g};
    }

    public EnumC7827i(String str, int i11, int i12) {
        super(str, i11);
        this.value = i12;
    }

    /* JADX INFO: renamed from: a */
    public static int[] m16557a(int i11, int[] iArr) {
        int length = iArr.length + 1;
        int[] iArr2 = new int[length];
        for (int i12 = 0; i12 < i11; i12++) {
            iArr2[i12] = iArr[i12];
        }
        iArr2[i11] = 1;
        for (int i13 = i11 + 1; i13 < length; i13++) {
            iArr2[i13] = iArr[i13 - 1];
        }
        return iArr2;
    }

    /* JADX INFO: renamed from: b */
    public static int m16558b(int i11, int i12) {
        return (((i12 + 1) / 2) * ((i11 + 1) / 2) * 2) + (i11 * i12);
    }

    public static EnumC7827i valueOf(String name) {
        return (EnumC7827i) Enum.valueOf(EnumC7827i.class, name);
    }

    public static EnumC7827i[] values() {
        return (EnumC7827i[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: c */
    public final void m16559c(int i11, int i12, int i13) {
        AbstractC11135jf.m20432a(String.format("The given number of elements (%d) does not match the image (%s) in %d x %d. The expected number of elements should be at least %d.", Integer.valueOf(i11), name(), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(mo16554i(i12, i13))), i11 >= mo16554i(i12, i13));
    }

    /* JADX INFO: renamed from: d */
    public final void m16560d(String str) {
        if (this == RGB || this == GRAYSCALE) {
            return;
        }
        StringBuilder sbM8500q = AbstractC2834b.m8500q(str, " only supports RGB and GRAYSCALE formats, but not ");
        sbM8500q.append(name());
        throw new UnsupportedOperationException(sbM8500q.toString());
    }

    /* JADX INFO: renamed from: e */
    public final void m16561e(int[] iArr) {
        m16560d("assertShape()");
        int[] iArrMo16553h = mo16553h(iArr);
        boolean z9 = false;
        if (iArrMo16553h[0] == 1 && iArrMo16553h[1] > 0 && iArrMo16553h[2] > 0 && iArrMo16553h[3] == mo16552g()) {
            z9 = true;
        }
        AbstractC11135jf.m20432a(mo16555j() + "The provided image shape is " + Arrays.toString(iArr), z9);
    }

    /* JADX INFO: renamed from: f */
    public Bitmap mo16551f(AbstractC8519b abstractC8519b) {
        throw new UnsupportedOperationException("convertTensorBufferToBitmap() is unsupported for the color space type " + name());
    }

    /* JADX INFO: renamed from: g */
    public int mo16552g() {
        throw new UnsupportedOperationException("getChannelValue() is unsupported for the color space type " + name());
    }

    /* JADX INFO: renamed from: h */
    public int[] mo16553h(int[] iArr) {
        throw new UnsupportedOperationException("getNormalizedShape() is unsupported for the color space type " + name());
    }

    /* JADX INFO: renamed from: i */
    public abstract int mo16554i(int i11, int i12);

    /* JADX INFO: renamed from: j */
    public String mo16555j() {
        throw new UnsupportedOperationException("getShapeInfoMessage() is unsupported for the color space type " + name());
    }

    /* JADX INFO: renamed from: k */
    public Bitmap.Config mo16556k() {
        throw new UnsupportedOperationException("toBitmapConfig() is unsupported for the color space type " + name());
    }
}
