package p605z5;

import androidx.room.EnumC0628b1;

/* JADX INFO: renamed from: z5.w */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC13020w {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f48140a;

    static {
        int[] iArr = new int[EnumC0628b1.values().length];
        try {
            iArr[EnumC0628b1.DEFERRED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC0628b1.IMMEDIATE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC0628b1.EXCLUSIVE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f48140a = iArr;
    }
}
