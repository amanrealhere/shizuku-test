package p328nw;

import p202hx.EnumC5487b;

/* JADX INFO: renamed from: nw.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC7664c {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f32112a;

    static {
        int[] iArr = new int[EnumC5487b.values().length];
        try {
            iArr[EnumC5487b.PROPERTY_GETTER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC5487b.PROPERTY_SETTER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EnumC5487b.PROPERTY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f32112a = iArr;
    }
}
