package p491v;

import androidx.appcompat.widget.Toolbar;
import p464u.C9949m;

/* JADX INFO: renamed from: v.r3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC10585r3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42305a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Toolbar f42306b;

    public /* synthetic */ RunnableC10585r3(Toolbar toolbar, int i11) {
        this.f42305a = i11;
        this.f42306b = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f42305a;
        Toolbar toolbar = this.f42306b;
        switch (i11) {
            case 0:
                C10600u3 c10600u3 = toolbar.f1177H2;
                C9949m c9949m = c10600u3 == null ? null : c10600u3.f42347b;
                if (c9949m != null) {
                    c9949m.collapseActionView();
                }
                break;
            default:
                toolbar.m721p();
                break;
        }
    }
}
