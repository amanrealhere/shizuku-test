package vu;

/* JADX INFO: renamed from: vu.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10807a {

    /* JADX INFO: renamed from: a */
    public static final Integer f43112a;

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
        f43112a = num2;
    }
}
