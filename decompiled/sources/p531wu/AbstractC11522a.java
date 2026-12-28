package p531wu;

/* JADX INFO: renamed from: wu.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC11522a {

    /* JADX INFO: renamed from: a */
    public static final Integer f44554a;

    static {
        Integer num;
        Integer num2 = null;
        try {
            Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            num = obj instanceof Integer ? (Integer) obj : null;
        } catch (Throwable unused) {
        }
        if (num != null && num.intValue() > 0) {
            num2 = num;
        }
        f44554a = num2;
    }
}
