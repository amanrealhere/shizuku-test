package p087d8;

import p009a8.EnumC0167b;

/* JADX INFO: renamed from: d8.n */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC3968n {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f20655a;

    static {
        int[] iArr = new int[EnumC0167b.values().length];
        f20655a = iArr;
        try {
            iArr[EnumC0167b.LEFT_ALIGN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f20655a[EnumC0167b.RIGHT_ALIGN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f20655a[EnumC0167b.CENTER.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
