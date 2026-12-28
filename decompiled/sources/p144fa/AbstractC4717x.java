package p144fa;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p183h3.AbstractC5299c;

/* JADX INFO: renamed from: fa.x */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4717x extends AbstractC5299c {

    /* JADX INFO: renamed from: a */
    public C4718y f23028a;

    /* JADX INFO: renamed from: b */
    public int f23029b = 0;

    public AbstractC4717x() {
    }

    @Override // p183h3.AbstractC5299c
    /* JADX INFO: renamed from: h */
    public boolean mo3645h(CoordinatorLayout coordinatorLayout, View view, int i11) {
        mo12185u(coordinatorLayout, view, i11);
        if (this.f23028a == null) {
            this.f23028a = new C4718y(view);
        }
        C4718y c4718y = this.f23028a;
        View view2 = c4718y.f23030a;
        c4718y.f23031b = view2.getTop();
        c4718y.f23032c = view2.getLeft();
        this.f23028a.m12198a();
        int i12 = this.f23029b;
        if (i12 == 0) {
            return true;
        }
        this.f23028a.m12199b(i12);
        this.f23029b = 0;
        return true;
    }

    /* JADX INFO: renamed from: t */
    public final int m12197t() {
        C4718y c4718y = this.f23028a;
        if (c4718y != null) {
            return c4718y.f23033d;
        }
        return 0;
    }

    /* JADX INFO: renamed from: u */
    public void mo12185u(CoordinatorLayout coordinatorLayout, View view, int i11) {
        coordinatorLayout.m805k(view, i11);
    }

    public AbstractC4717x(int i11) {
    }
}
