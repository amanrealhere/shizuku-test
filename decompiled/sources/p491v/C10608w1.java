package p491v;

import android.widget.AbsListView;

/* JADX INFO: renamed from: v.w1 */
/* JADX INFO: loaded from: classes.dex */
public final class C10608w1 implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C10618y1 f42359a;

    public C10608w1(C10618y1 c10618y1) {
        this.f42359a = c10618y1;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i11, int i12, int i13) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i11) {
        C10618y1 c10618y1 = this.f42359a;
        RunnableC10603v1 runnableC10603v1 = c10618y1.f42398j2;
        C10499b0 c10499b0 = c10618y1.f42406r2;
        if (i11 != 1 || c10499b0.getInputMethodMode() == 2 || c10499b0.getContentView() == null) {
            return;
        }
        c10618y1.f42402n2.removeCallbacks(runnableC10603v1);
        runnableC10603v1.run();
    }
}
