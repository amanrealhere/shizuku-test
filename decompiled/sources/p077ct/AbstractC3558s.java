package p077ct;

/* JADX INFO: renamed from: ct.s */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3558s {

    /* JADX INFO: renamed from: a */
    public static final boolean f19389a;

    /* JADX INFO: renamed from: b */
    public static final boolean f19390b;

    /* JADX INFO: renamed from: c */
    public static final boolean f19391c;

    static {
        EnumC3557r enumC3557r = EnumC3557r.Jvm;
        boolean z9 = false;
        f19389a = enumC3557r == EnumC3557r.Browser;
        f19390b = enumC3557r == EnumC3557r.Native;
        String property = System.getProperty("io.ktor.development");
        if (property != null && Boolean.parseBoolean(property)) {
            z9 = true;
        }
        f19391c = z9;
    }
}
