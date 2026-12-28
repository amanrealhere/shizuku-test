package p474u9;

import ao.C0701g;
import ao.C0706l;
import io.grpc.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p127eq.AbstractC4293e;
import p127eq.C4290b;
import p403qr.C8677w1;
import p403qr.EnumC8665s1;

/* JADX INFO: renamed from: u9.r7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10247r7 {
    /* JADX INFO: renamed from: a */
    public static final C4290b m19517a(C8677w1 c8677w1) {
        String strM2183t;
        String strM2184u;
        AbstractC6405j.m14278f(c8677w1, "<this>");
        Metadata metadata = c8677w1.f36481b;
        C0706l c0706l = metadata != null ? (C0706l) metadata.m13226c(AbstractC4293e.f21554b) : null;
        EnumC8665s1 enumC8665s1 = c8677w1.f36480a.f36460a;
        AbstractC6405j.m14277e(enumC8665s1, "getCode(...)");
        if (c0706l == null || (strM2183t = c0706l.m2183t()) == null || strM2183t.length() <= 0) {
            strM2183t = null;
        }
        if (c0706l == null || (strM2184u = c0706l.m2184u()) == null || strM2184u.length() <= 0) {
            strM2184u = null;
        }
        return new C4290b(enumC8665s1, strM2183t, strM2184u, metadata != null ? (C0701g) metadata.m13226c(AbstractC4293e.f21553a) : null);
    }
}
