package org.tensorflow.lite;

/* JADX INFO: renamed from: org.tensorflow.lite.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC7963b {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f33824a;

    static {
        int[] iArr = new int[EnumC7962a.values().length];
        f33824a = iArr;
        try {
            iArr[EnumC7962a.FLOAT32.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f33824a[EnumC7962a.INT32.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f33824a[EnumC7962a.INT16.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f33824a[EnumC7962a.INT8.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f33824a[EnumC7962a.UINT8.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f33824a[EnumC7962a.INT64.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f33824a[EnumC7962a.BOOL.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f33824a[EnumC7962a.STRING.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
    }
}
