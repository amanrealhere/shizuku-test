package rw;

import pw.EnumC8298d1;

/* JADX INFO: renamed from: rw.i */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC9247i {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f38166a;

    static {
        int[] iArr = new int[EnumC8298d1.values().length];
        try {
            iArr[EnumC8298d1.WARNING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC8298d1.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC8298d1.HIDDEN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f38166a = iArr;
    }
}
