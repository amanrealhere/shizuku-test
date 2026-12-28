package p578y9;

import kotlin.jvm.internal.AbstractC6405j;
import p489uw.C10469b;
import p489uw.C10470c;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: y9.s1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12620s1 {
    /* JADX INFO: renamed from: a */
    public static C10469b m22153a(String string, boolean z9) {
        String strM21691l;
        AbstractC6405j.m14278f(string, "string");
        int iM21679z = AbstractC12165o.m21679z(string, '`', 0, 6);
        if (iM21679z == -1) {
            iM21679z = string.length();
        }
        int iM21650E = AbstractC12165o.m21650E(iM21679z, 4, string, "/");
        String str = "";
        if (iM21650E == -1) {
            strM21691l = AbstractC12172v.m21691l(string, "`", "", false);
        } else {
            String strSubstring = string.substring(0, iM21650E);
            AbstractC6405j.m14277e(strSubstring, "substring(...)");
            String strM21692m = AbstractC12172v.m21692m(strSubstring, '/', '.');
            String strSubstring2 = string.substring(iM21650E + 1);
            AbstractC6405j.m14277e(strSubstring2, "substring(...)");
            strM21691l = AbstractC12172v.m21691l(strSubstring2, "`", "", false);
            str = strM21692m;
        }
        return new C10469b(new C10470c(str), new C10470c(strM21691l), z9);
    }

    /* JADX INFO: renamed from: b */
    public static C10469b m22154b(C10470c topLevelFqName) {
        AbstractC6405j.m14278f(topLevelFqName, "topLevelFqName");
        return new C10469b(topLevelFqName.m19761b(), topLevelFqName.f41884a.m19768g());
    }
}
