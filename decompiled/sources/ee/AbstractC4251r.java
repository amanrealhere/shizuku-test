package ee;

/* JADX INFO: renamed from: ee.r */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4251r {

    /* JADX INFO: renamed from: a */
    public final EnumC4252s f21477a;

    public AbstractC4251r(EnumC4252s enumC4252s) {
        this.f21477a = enumC4252s;
    }

    /* JADX INFO: renamed from: b */
    public static void m11726b(StringBuilder sb2, String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        if (sb2.length() > 0) {
            sb2.append('\n');
        }
        sb2.append(str);
    }

    /* JADX INFO: renamed from: c */
    public static void m11727c(StringBuilder sb2, String[] strArr) {
        if (strArr != null) {
            for (String str : strArr) {
                m11726b(sb2, str);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo11723a();

    public final String toString() {
        return mo11723a();
    }
}
