package p543x7;

import p048c8.EnumC1587k;

/* JADX INFO: renamed from: x7.l */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC11639l {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f45097a;

    static {
        int[] iArr = new int[EnumC1587k.values().length];
        f45097a = iArr;
        try {
            iArr[EnumC1587k.MERGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f45097a[EnumC1587k.ADD.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f45097a[EnumC1587k.SUBTRACT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f45097a[EnumC1587k.INTERSECT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f45097a[EnumC1587k.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
