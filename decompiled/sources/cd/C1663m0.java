package cd;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import p193hd.C5412a;
import p193hd.C5414c;
import p610zc.AbstractC13102g0;

/* JADX INFO: renamed from: cd.m0 */
/* JADX INFO: loaded from: classes.dex */
public class C1663m0 extends AbstractC13102g0 {
    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) {
        return new AtomicBoolean(c5412a.mo3500J());
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
        c5414c.mo3528U(((AtomicBoolean) obj).get());
    }
}
