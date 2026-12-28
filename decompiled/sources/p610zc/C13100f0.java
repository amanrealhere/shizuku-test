package p610zc;

import java.io.IOException;
import p193hd.C5412a;
import p193hd.C5414c;
import p193hd.EnumC5413b;

/* JADX INFO: renamed from: zc.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C13100f0 extends AbstractC13102g0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC13102g0 f48273a;

    public C13100f0(AbstractC13102g0 abstractC13102g0) {
        this.f48273a = abstractC13102g0;
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) throws IOException {
        if (c5412a.mo3509g0() != EnumC5413b.NULL) {
            return this.f48273a.mo2771b(c5412a);
        }
        c5412a.mo3505W();
        return null;
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
        if (obj == null) {
            c5414c.mo3536t();
        } else {
            this.f48273a.mo2772c(c5414c, obj);
        }
    }

    public final String toString() {
        return "NullSafeTypeAdapter[" + this.f48273a + "]";
    }
}
