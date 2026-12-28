package androidx.core.widget;

import android.graphics.Rect;
import android.view.View;
import com.samsung.android.app.settings.BaseScreenshotSettingsActivity;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForScreenWrite;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForStandAlone;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: androidx.core.widget.g */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0315g implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1566a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f1567b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f1568c;

    public /* synthetic */ RunnableC0315g(View view, int i11, boolean z9) {
        this.f1566a = i11;
        this.f1568c = view;
        this.f1567b = z9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f1566a;
        boolean z9 = this.f1567b;
        View view = this.f1568c;
        switch (i11) {
            case 0:
                ((NestedScrollView) view).lambda$seslSetFadingEdgeEnabled$1(z9);
                break;
            case 1:
                int i12 = BaseScreenshotSettingsActivity.f9957v2;
                view.setSystemGestureExclusionRects(z9 ? List.of(new Rect(0, 0, view.getWidth(), view.getHeight())) : Collections.EMPTY_LIST);
                break;
            case 2:
                MainUiViewForScreenWrite mainUiViewForScreenWrite = (MainUiViewForScreenWrite) view;
                int i13 = MainUiViewForScreenWrite.f14706P2;
                mainUiViewForScreenWrite.getClass();
                Log.m6504d("MainUiViewForScreenWrite", "Scroll button state updated");
                mainUiViewForScreenWrite.f14707H2.setEnabled(z9);
                break;
            default:
                MainUiViewForStandAlone mainUiViewForStandAlone = (MainUiViewForStandAlone) view;
                int i14 = MainUiViewForStandAlone.f14724b3;
                mainUiViewForStandAlone.getClass();
                Log.m6504d("MainUiViewForStandAlone", "Scroll button state updated");
                mainUiViewForStandAlone.f14732O2.m7454d(z9);
                break;
        }
    }
}
