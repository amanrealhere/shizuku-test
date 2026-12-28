package p036bq;

import p266ko.EnumC6393k;

/* JADX INFO: renamed from: bq.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC1193d {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f5077a;

    static {
        int[] iArr = new int[EnumC6393k.values().length];
        try {
            iArr[EnumC6393k.PAYLOAD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC6393k.END.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC6393k.TYPE_NOT_SET.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f5077a = iArr;
    }
}
