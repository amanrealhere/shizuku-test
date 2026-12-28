package p264kj;

import android.content.res.Resources;
import android.graphics.Point;
import android.view.DisplayCutout;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import android.widget.LinearLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.pinscreen.view.TrashBoxLayout;
import com.samsung.android.app.smartcapture.screenrecorder.partial.PartialRecordingController;
import com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: kj.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnApplyWindowInsetsListenerC6364b implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28073a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f28074b;

    public /* synthetic */ ViewOnApplyWindowInsetsListenerC6364b(int i11, Object obj) {
        this.f28073a = i11;
        this.f28074b = obj;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInset) {
        int i11 = this.f28073a;
        Object obj = this.f28074b;
        switch (i11) {
            case 0:
                TrashBoxLayout trashBoxLayout = (TrashBoxLayout) obj;
                int i12 = TrashBoxLayout.f13863H;
                Resources resources = trashBoxLayout.getResources();
                Point point = trashBoxLayout.f13866c;
                Point pointM6332p = DeviceUtils.m6332p(trashBoxLayout.getContext(), null);
                int i13 = pointM6332p.y;
                AbstractC6405j.m14275c(windowInset);
                int stableInsetBottom = i13 - windowInset.getStableInsetBottom();
                int i14 = pointM6332p.x;
                if (NavigationBarUtils.m6738d(trashBoxLayout.getContext()) && resources.getConfiguration().orientation == 1) {
                    stableInsetBottom -= trashBoxLayout.getResources().getDimensionPixelSize(R.dimen.gesture_navigation_bar_bottom_margin);
                }
                point.x = (i14 - trashBoxLayout.f13868e) / 2;
                int dimensionPixelSize = (stableInsetBottom - trashBoxLayout.f13867d) - trashBoxLayout.getResources().getDimensionPixelSize(R.dimen.remove_layout_bottom_padding);
                point.y = dimensionPixelSize;
                trashBoxLayout.f13864a.setY(dimensionPixelSize);
                trashBoxLayout.setTrashboxVisibility(false);
                break;
            case 1:
                PreviewActivity previewActivity = PreviewActivity.f15897b3;
                ((PreviewActivity) obj).mo7665A(windowInset);
                break;
            case 2:
                PartialRecordingController partialRecordingController = (PartialRecordingController) obj;
                int i15 = PartialRecordingController.f14001p;
                AbstractC6405j.m14278f(view, "<unused var>");
                AbstractC6405j.m14278f(windowInset, "windowInset");
                partialRecordingController.m7059h();
                RoundedCorner roundedCorner = windowInset.getRoundedCorner(0);
                RoundedCorner roundedCorner2 = windowInset.getRoundedCorner(1);
                partialRecordingController.f14015n = Math.max(roundedCorner != null ? roundedCorner.getRadius() : 0, roundedCorner2 != null ? roundedCorner2.getRadius() : 0);
                break;
            default:
                View view2 = (View) obj;
                int stableInsetLeft = windowInset.getStableInsetLeft();
                int stableInsetRight = windowInset.getStableInsetRight();
                DisplayCutout displayCutout = windowInset.getDisplayCutout();
                if (displayCutout != null) {
                    stableInsetLeft += displayCutout.getSafeInsetLeft();
                    stableInsetRight += displayCutout.getSafeInsetRight();
                }
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view2.getLayoutParams();
                layoutParams.leftMargin = stableInsetLeft;
                layoutParams.rightMargin = stableInsetRight;
                break;
        }
        return windowInset;
    }
}
