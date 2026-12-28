package p323nk;

import android.content.res.Resources;
import android.graphics.Rect;
import android.widget.LinearLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.smartselect.util.SmartSelectAnimator;
import com.samsung.android.app.smartcapture.smartselect.view.GifResizableCropView;

/* JADX INFO: renamed from: nk.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC7554a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f31640a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ GifResizableCropView f31641b;

    public /* synthetic */ RunnableC7554a(GifResizableCropView gifResizableCropView, int i11) {
        this.f31640a = i11;
        this.f31641b = gifResizableCropView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f31640a;
        GifResizableCropView gifResizableCropView = this.f31641b;
        switch (i11) {
            case 0:
                int i12 = GifResizableCropView.f16147D3;
                Resources resources = gifResizableCropView.getResources();
                gifResizableCropView.f16164T2.measure(0, 0);
                int measuredWidth = gifResizableCropView.f16164T2.getMeasuredWidth();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.gif_record_image_width);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.gif_file_size_container_margin);
                gifResizableCropView.f16162R2.setX(gifResizableCropView.f16267d.centerX() - ((dimensionPixelSize + measuredWidth) / 2.0f));
                LinearLayout linearLayout = gifResizableCropView.f16162R2;
                linearLayout.setY((gifResizableCropView.f16267d.bottom - linearLayout.getHeight()) - dimensionPixelSize2);
                gifResizableCropView.f16163S2.measure(0, 0);
                gifResizableCropView.f16163S2.setX(((measuredWidth / 2.0f) + gifResizableCropView.f16164T2.getX()) - (gifResizableCropView.f16163S2.getMeasuredWidth() / 2.0f));
                int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.gif_file_size_text_min_width);
                int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.gif_file_size_text_max_width);
                if (gifResizableCropView.f16267d.width() < dimensionPixelSize3) {
                    Log.m6501a("GifResizableCropView", "small case");
                    Rect rect = gifResizableCropView.f16267d;
                    int i13 = rect.left;
                    if (i13 <= dimensionPixelSize4) {
                        gifResizableCropView.f16162R2.setX(rect.right + dimensionPixelSize2);
                        gifResizableCropView.f16163S2.setX(gifResizableCropView.f16164T2.getX());
                    } else {
                        LinearLayout linearLayout2 = gifResizableCropView.f16162R2;
                        linearLayout2.setX((i13 - dimensionPixelSize2) - linearLayout2.getWidth());
                        gifResizableCropView.f16163S2.setX(gifResizableCropView.f16164T2.getX() + (measuredWidth - gifResizableCropView.f16163S2.getMeasuredWidth()));
                    }
                }
                break;
            case 1:
                SmartSelectAnimator.m7750c(gifResizableCropView.f16153I2, 200, 0.0f, 1.0f);
                break;
            default:
                gifResizableCropView.onClick(gifResizableCropView.f16158N2);
                break;
        }
    }
}
