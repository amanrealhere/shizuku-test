package p237j8;

import com.bumptech.glide.load.ImageHeaderParser$ImageType;

/* JADX INFO: renamed from: j8.a */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC6116a {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f27224a;

    static {
        int[] iArr = new int[ImageHeaderParser$ImageType.values().length];
        f27224a = iArr;
        try {
            iArr[ImageHeaderParser$ImageType.WEBP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f27224a[ImageHeaderParser$ImageType.WEBP_A.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f27224a[ImageHeaderParser$ImageType.ANIMATED_WEBP.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
