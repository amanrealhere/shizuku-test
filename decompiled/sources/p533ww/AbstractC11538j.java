package p533ww;

/* JADX INFO: renamed from: ww.j */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC11538j {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f44593a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f44594b;

    static {
        int[] iArr = new int[EnumC11552x.values().length];
        try {
            iArr[EnumC11552x.PLAIN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC11552x.HTML.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f44593a = iArr;
        int[] iArr2 = new int[EnumC11548t.values().length];
        try {
            iArr2[EnumC11548t.ALL.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[EnumC11548t.ONLY_NON_SYNTHESIZED.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[EnumC11548t.NONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        f44594b = iArr2;
    }
}
