package p202hx;

import p432rv.EnumC9187c;
import pw.EnumC8294c0;
import pw.EnumC8310h1;

/* JADX INFO: renamed from: hx.z */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC5515z {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f25353a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f25354b;

    static {
        int[] iArr = new int[EnumC8294c0.values().length];
        try {
            iArr[EnumC8294c0.DECLARATION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC8294c0.FAKE_OVERRIDE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC8294c0.DELEGATION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EnumC8294c0.SYNTHESIZED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f25353a = iArr;
        int[] iArr2 = new int[EnumC9187c.values().length];
        try {
            iArr2[EnumC9187c.DECLARATION.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[EnumC9187c.FAKE_OVERRIDE.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[EnumC9187c.DELEGATION.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[EnumC9187c.SYNTHESIZED.ordinal()] = 4;
        } catch (NoSuchFieldError unused8) {
        }
        int[] iArr3 = new int[EnumC8310h1.values().length];
        try {
            iArr3[EnumC8310h1.INTERNAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[EnumC8310h1.PRIVATE.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr3[EnumC8310h1.PRIVATE_TO_THIS.ordinal()] = 3;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr3[EnumC8310h1.PROTECTED.ordinal()] = 4;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr3[EnumC8310h1.PUBLIC.ordinal()] = 5;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr3[EnumC8310h1.LOCAL.ordinal()] = 6;
        } catch (NoSuchFieldError unused14) {
        }
        f25354b = iArr3;
    }
}
