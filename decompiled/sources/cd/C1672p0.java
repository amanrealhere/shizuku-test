package cd;

import java.io.IOException;
import p193hd.C5412a;
import p193hd.C5414c;
import p193hd.EnumC5413b;
import p610zc.AbstractC13102g0;
import p610zc.C13117u;

/* JADX INFO: renamed from: cd.p0 */
/* JADX INFO: loaded from: classes.dex */
public class C1672p0 extends AbstractC13102g0 {
    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) throws IOException {
        if (c5412a.mo3509g0() == EnumC5413b.NULL) {
            c5412a.mo3505W();
            return null;
        }
        try {
            return Long.valueOf(c5412a.mo3503P());
        } catch (NumberFormatException e2) {
            throw new C13117u(e2);
        }
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
        Number number = (Number) obj;
        if (number == null) {
            c5414c.mo3536t();
        } else {
            c5414c.mo3524L(number.longValue());
        }
    }
}
