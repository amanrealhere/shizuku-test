package e00;

import d00.C3687c;
import d00.C3688d;
import p474u9.AbstractC10118f7;

/* JADX INFO: renamed from: e00.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4162a extends C4163b {

    /* JADX INFO: renamed from: f */
    public static final C4162a f21244f = new C4162a();

    @Override // p474u9.AbstractC10107e7
    /* JADX INFO: renamed from: a */
    public final boolean mo11566a(C3688d c3688d, C3688d c3688d2) {
        if (c3688d.f19788d.length == c3688d2.f19788d.length) {
            C3687c[] c3687cArrM10915s = c3688d.m10915s();
            C3687c[] c3687cArrM10915s2 = c3688d2.m10915s();
            for (int i11 = 0; i11 != c3687cArrM10915s.length; i11++) {
                if (AbstractC10118f7.m19361d(c3687cArrM10915s[i11], c3687cArrM10915s2[i11])) {
                }
            }
            return true;
        }
        return false;
    }
}
