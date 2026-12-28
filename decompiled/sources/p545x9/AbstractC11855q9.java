package p545x9;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC6405j;
import p455t6.C9758k;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: x9.q9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11855q9 {
    /* JADX INFO: renamed from: a */
    public static C9758k m21188a(String str) {
        String strGroup;
        if (str == null || AbstractC12165o.m21648C(str)) {
            return null;
        }
        Matcher matcher = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(str);
        if (!matcher.matches() || (strGroup = matcher.group(1)) == null) {
            return null;
        }
        int i11 = Integer.parseInt(strGroup);
        String strGroup2 = matcher.group(2);
        if (strGroup2 == null) {
            return null;
        }
        int i12 = Integer.parseInt(strGroup2);
        String strGroup3 = matcher.group(3);
        if (strGroup3 == null) {
            return null;
        }
        int i13 = Integer.parseInt(strGroup3);
        String description = matcher.group(4) != null ? matcher.group(4) : "";
        AbstractC6405j.m14277e(description, "description");
        return new C9758k(description, i11, i12, i13);
    }
}
