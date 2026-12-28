package p147fd;

import java.sql.Timestamp;
import java.util.Date;
import p193hd.C5412a;
import p193hd.C5414c;
import p610zc.AbstractC13102g0;

/* JADX INFO: renamed from: fd.d */
/* JADX INFO: loaded from: classes.dex */
public final class C4731d extends AbstractC13102g0 {

    /* JADX INFO: renamed from: b */
    public static final C4730c f23071b = new C4730c();

    /* JADX INFO: renamed from: a */
    public final AbstractC13102g0 f23072a;

    public C4731d(AbstractC13102g0 abstractC13102g0) {
        this.f23072a = abstractC13102g0;
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) {
        Date date = (Date) this.f23072a.mo2771b(c5412a);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) {
        this.f23072a.mo2772c(c5414c, (Timestamp) obj);
    }
}
