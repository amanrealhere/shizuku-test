package aq;

import p403qr.EnumC8665s1;

/* JADX INFO: renamed from: aq.f */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC0733f {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f3535a;

    static {
        int[] iArr = new int[EnumC8665s1.values().length];
        try {
            iArr[EnumC8665s1.UNAVAILABLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC8665s1.DEADLINE_EXCEEDED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC8665s1.ABORTED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EnumC8665s1.CANCELLED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[EnumC8665s1.INVALID_ARGUMENT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[EnumC8665s1.FAILED_PRECONDITION.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[EnumC8665s1.OUT_OF_RANGE.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[EnumC8665s1.RESOURCE_EXHAUSTED.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[EnumC8665s1.UNAUTHENTICATED.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[EnumC8665s1.PERMISSION_DENIED.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr[EnumC8665s1.NOT_FOUND.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr[EnumC8665s1.INTERNAL.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr[EnumC8665s1.UNKNOWN.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr[EnumC8665s1.DATA_LOSS.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr[EnumC8665s1.UNIMPLEMENTED.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        f3535a = iArr;
    }
}
