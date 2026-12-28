package p187h7;

import p606z6.EnumC13024a;
import p606z6.EnumC13039h0;
import p606z6.EnumC13047l0;
import p606z6.EnumC13067z;

/* JADX INFO: renamed from: h7.z */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC5357z {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f24810a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f24811b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int[] f24812c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int[] f24813d;

    static {
        int[] iArr = new int[EnumC13047l0.values().length];
        try {
            iArr[EnumC13047l0.ENQUEUED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC13047l0.RUNNING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC13047l0.SUCCEEDED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EnumC13047l0.FAILED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[EnumC13047l0.BLOCKED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[EnumC13047l0.CANCELLED.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f24810a = iArr;
        int[] iArr2 = new int[EnumC13024a.values().length];
        try {
            iArr2[EnumC13024a.EXPONENTIAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[EnumC13024a.LINEAR.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        f24811b = iArr2;
        int[] iArr3 = new int[EnumC13067z.values().length];
        try {
            iArr3[EnumC13067z.NOT_REQUIRED.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[EnumC13067z.CONNECTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr3[EnumC13067z.UNMETERED.ordinal()] = 3;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr3[EnumC13067z.NOT_ROAMING.ordinal()] = 4;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr3[EnumC13067z.METERED.ordinal()] = 5;
        } catch (NoSuchFieldError unused13) {
        }
        f24812c = iArr3;
        int[] iArr4 = new int[EnumC13039h0.values().length];
        try {
            iArr4[EnumC13039h0.RUN_AS_NON_EXPEDITED_WORK_REQUEST.ordinal()] = 1;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr4[EnumC13039h0.DROP_WORK_REQUEST.ordinal()] = 2;
        } catch (NoSuchFieldError unused15) {
        }
        f24813d = iArr4;
    }
}
