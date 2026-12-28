package ee;

import p004a3.C0080h;

/* JADX INFO: renamed from: ee.z */
/* JADX INFO: loaded from: classes.dex */
public final class C4259z extends AbstractC4254u {
    @Override // ee.AbstractC4254u
    /* JADX INFO: renamed from: e */
    public final AbstractC4251r mo11717e(C0080h c0080h) {
        int iIndexOf;
        String strM11728a = AbstractC4254u.m11728a(c0080h);
        if ((strM11728a.startsWith("urlto:") || strM11728a.startsWith("URLTO:")) && (iIndexOf = strM11728a.indexOf(58, 6)) >= 0) {
            return new C4257x(strM11728a.substring(iIndexOf + 1), iIndexOf > 6 ? strM11728a.substring(6, iIndexOf) : null);
        }
        return null;
    }
}
