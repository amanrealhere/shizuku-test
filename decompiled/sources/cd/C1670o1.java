package cd;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import p193hd.C5412a;
import p193hd.C5414c;
import p610zc.AbstractC13102g0;
import p610zc.C13117u;

/* JADX INFO: renamed from: cd.o1 */
/* JADX INFO: loaded from: classes.dex */
public class C1670o1 extends AbstractC13102g0 {
    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) {
        try {
            return new AtomicInteger(c5412a.mo3502M());
        } catch (NumberFormatException e2) {
            throw new C13117u(e2);
        }
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
        c5414c.mo3524L(((AtomicInteger) obj).get());
    }
}
