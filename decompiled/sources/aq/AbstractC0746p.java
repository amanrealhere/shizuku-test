package aq;

import com.sec.spac.shaded.google.protobuf.EnumC3477m2;

/* JADX INFO: renamed from: aq.p */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC0746p {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f3621a;

    static {
        int[] iArr = new int[EnumC3477m2.values().length];
        try {
            iArr[EnumC3477m2.NULL_VALUE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC3477m2.NUMBER_VALUE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC3477m2.STRING_VALUE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EnumC3477m2.BOOL_VALUE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[EnumC3477m2.STRUCT_VALUE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[EnumC3477m2.LIST_VALUE.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[EnumC3477m2.KIND_NOT_SET.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        f3621a = iArr;
    }
}
