package tw;

import p448sw.EnumC9556g;

/* JADX INFO: renamed from: tw.g */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC9899g {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f40567a;

    static {
        int[] iArr = new int[EnumC9556g.values().length];
        try {
            iArr[EnumC9556g.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC9556g.INTERNAL_TO_CLASS_ID.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC9556g.DESC_TO_CLASS_ID.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f40567a = iArr;
    }
}
