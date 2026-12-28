package p522w9;

import kotlin.jvm.internal.AbstractC6405j;
import p489uw.C10469b;
import p489uw.C10470c;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: w9.ve */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11359ve {
    /* JADX INFO: renamed from: a */
    public static final C10469b m20607a(String str) {
        String strSubstring;
        boolean zM21694o = AbstractC12172v.m21694o(str, ".", false);
        if (zM21694o) {
            str = str.substring(1);
            AbstractC6405j.m14277e(str, "substring(...)");
        }
        int iM21651F = AbstractC12165o.m21651F(str, '/', 0, 6);
        if (iM21651F == -1) {
            strSubstring = "";
        } else {
            strSubstring = str.substring(0, iM21651F);
            AbstractC6405j.m14277e(strSubstring, "substring(...)");
        }
        return new C10469b(new C10470c(AbstractC12172v.m21692m(strSubstring, '/', '.')), new C10470c(AbstractC12165o.m21665T('/', str, str)), zM21694o);
    }
}
