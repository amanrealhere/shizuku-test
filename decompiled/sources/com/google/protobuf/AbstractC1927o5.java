package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.o5 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1927o5 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f7899a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f7900b;

    static {
        int[] iArr = new int[EnumC1845h7.values().length];
        f7900b = iArr;
        try {
            iArr[EnumC1845h7.BYTE_STRING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f7900b[EnumC1845h7.MESSAGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f7900b[EnumC1845h7.STRING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[EnumC1939p5.values().length];
        f7899a = iArr2;
        try {
            iArr2[EnumC1939p5.MAP.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f7899a[EnumC1939p5.VECTOR.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f7899a[EnumC1939p5.SCALAR.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
