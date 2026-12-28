package p463ty;

import sy.EnumC9560a;

/* JADX INFO: renamed from: ty.t */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC9921t {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f40610a;

    static {
        int[] iArr = new int[EnumC9560a.values().length];
        try {
            iArr[EnumC9560a.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC9560a.POLYMORPHIC.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC9560a.ALL_JSON_OBJECTS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f40610a = iArr;
    }
}
