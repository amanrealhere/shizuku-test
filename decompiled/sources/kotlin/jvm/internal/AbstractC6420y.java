package kotlin.jvm.internal;

import p224iv.EnumC5861y;

/* JADX INFO: renamed from: kotlin.jvm.internal.y */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC6420y {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f28158a;

    static {
        int[] iArr = new int[EnumC5861y.values().length];
        try {
            iArr[EnumC5861y.INVARIANT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC5861y.f26365IN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC5861y.OUT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f28158a = iArr;
    }
}
