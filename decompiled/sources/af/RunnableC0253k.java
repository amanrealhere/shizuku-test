package af;

import androidx.core.widget.NestedScrollView;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsFragment;

/* JADX INFO: renamed from: af.k */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0253k implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f751a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ NestedScrollView f752b;

    public /* synthetic */ RunnableC0253k(NestedScrollView nestedScrollView, int i11) {
        this.f751a = i11;
        this.f752b = nestedScrollView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f751a;
        NestedScrollView nestedScrollView = this.f752b;
        switch (i11) {
            case 0:
                int i12 = AiDrawingSettingsFragment.f9466D2;
                nestedScrollView.computeScroll();
                nestedScrollView.scrollTo(0, 0);
                break;
            default:
                nestedScrollView.invalidate();
                break;
        }
    }
}
