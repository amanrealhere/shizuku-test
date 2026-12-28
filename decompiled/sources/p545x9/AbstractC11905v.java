package p545x9;

import at.C0776a;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p355os.C7978e;
import p355os.C7985i;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: x9.v */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11905v {
    /* JADX INFO: renamed from: a */
    public static C7978e m21302a(String str) throws C0776a {
        if (AbstractC12165o.m21648C(str)) {
            return C7978e.f33867f;
        }
        C7985i c7985i = (C7985i) AbstractC7332o.m15729Q(AbstractC11929x.m21315a(str));
        String str2 = c7985i.f33888a;
        List list = c7985i.f33889b;
        int iM21679z = AbstractC12165o.m21679z(str2, '/', 0, 6);
        if (iM21679z == -1) {
            if (AbstractC6405j.m14274b(AbstractC12165o.m21669X(str2).toString(), "*")) {
                return C7978e.f33867f;
            }
            throw new C0776a("Bad Content-Type format: ".concat(str));
        }
        String strSubstring = str2.substring(0, iM21679z);
        AbstractC6405j.m14277e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        String string = AbstractC12165o.m21669X(strSubstring).toString();
        if (string.length() == 0) {
            throw new C0776a("Bad Content-Type format: ".concat(str));
        }
        String strSubstring2 = str2.substring(iM21679z + 1);
        AbstractC6405j.m14277e(strSubstring2, "this as java.lang.String).substring(startIndex)");
        String string2 = AbstractC12165o.m21669X(strSubstring2).toString();
        if (AbstractC12165o.m21673t(string, ' ') || AbstractC12165o.m21673t(string2, ' ')) {
            throw new C0776a("Bad Content-Type format: ".concat(str));
        }
        if (string2.length() == 0 || AbstractC12165o.m21673t(string2, '/')) {
            throw new C0776a("Bad Content-Type format: ".concat(str));
        }
        return new C7978e(string, string2, list);
    }
}
