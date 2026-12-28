package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0398t {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f1726a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f1727b;

    static {
        int[] iArr = new int[EnumC0357f0.values().length];
        f1727b = iArr;
        try {
            iArr[EnumC0357f0.BYTE_STRING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f1727b[EnumC0357f0.MESSAGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f1727b[EnumC0357f0.STRING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[EnumC0401u.values().length];
        f1726a = iArr2;
        try {
            iArr2[EnumC0401u.MAP.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f1726a[EnumC0401u.VECTOR.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f1726a[EnumC0401u.SCALAR.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
