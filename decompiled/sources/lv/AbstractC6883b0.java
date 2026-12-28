package lv;

import p359ow.EnumC8053b;

/* JADX INFO: renamed from: lv.b0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC6883b0 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f29872a;

    static {
        int[] iArr = new int[EnumC8053b.values().length];
        try {
            iArr[EnumC8053b.FILE_FACADE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC8053b.MULTIFILE_CLASS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC8053b.MULTIFILE_CLASS_PART.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EnumC8053b.SYNTHETIC_CLASS.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[EnumC8053b.UNKNOWN.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[EnumC8053b.CLASS.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f29872a = iArr;
    }
}
