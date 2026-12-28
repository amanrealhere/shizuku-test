package p594yr;

import p403qr.AbstractC8618d;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: yr.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C12863n {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f47596a;

    /* JADX INFO: renamed from: b */
    public final C12866q f47597b;

    /* JADX INFO: renamed from: c */
    public final AbstractC8618d f47598c;

    public C12863n(C12866q c12866q, AbstractC8618d abstractC8618d, int i11) {
        this.f47596a = i11;
        switch (i11) {
            case 1:
                AbstractC12580pf.m22108e(c12866q.f47614e != null, "success rate ejection config is null");
                this.f47597b = c12866q;
                this.f47598c = abstractC8618d;
                break;
            default:
                this.f47597b = c12866q;
                this.f47598c = abstractC8618d;
                break;
        }
    }
}
