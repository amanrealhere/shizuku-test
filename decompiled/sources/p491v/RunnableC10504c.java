package p491v;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: renamed from: v.c */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC10504c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42022a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ActionBarOverlayLayout f42023b;

    public /* synthetic */ RunnableC10504c(ActionBarOverlayLayout actionBarOverlayLayout, int i11) {
        this.f42022a = i11;
        this.f42023b = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f42022a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f42023b;
                actionBarOverlayLayout.m645a();
                actionBarOverlayLayout.f972u2 = actionBarOverlayLayout.f955d.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f973v2);
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f42023b;
                actionBarOverlayLayout2.m645a();
                actionBarOverlayLayout2.f972u2 = actionBarOverlayLayout2.f955d.animate().translationY(-actionBarOverlayLayout2.f955d.getHeight()).setListener(actionBarOverlayLayout2.f973v2);
                break;
        }
    }
}
