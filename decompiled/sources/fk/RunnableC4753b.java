package fk;

import android.graphics.Bitmap;
import androidx.picker.eyeDropper.SeslEyeDropperActivity;
import androidx.picker.eyeDropper.SeslMagnifyingView;
import com.samsung.android.app.smartcapture.screenwriter.common.ScreenWriterConstants;
import com.samsung.android.app.smartcapture.screenwriter.toolbar.ToolbarController;
import com.samsung.android.sesl.token.SeslTokenTypography;

/* JADX INFO: renamed from: fk.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC4753b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23122a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f23123b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f23124c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f23125d;

    public /* synthetic */ RunnableC4753b(Object obj, int i11, int i12, int i13) {
        this.f23122a = i13;
        this.f23125d = obj;
        this.f23123b = i11;
        this.f23124c = i12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23122a) {
            case 0:
                ToolbarController toolbarController = (ToolbarController) this.f23125d;
                toolbarController.f15622k2.animate().y((toolbarController.f15630s - this.f23123b) - (this.f23124c / 2.0f)).setDuration(SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular).setInterpolator(ScreenWriterConstants.f15448a).start();
                break;
            default:
                SeslEyeDropperActivity seslEyeDropperActivity = (SeslEyeDropperActivity) this.f23125d;
                seslEyeDropperActivity.f2293t2.setImageBitmap(seslEyeDropperActivity.f2292s2);
                SeslMagnifyingView seslMagnifyingView = seslEyeDropperActivity.f2295v2;
                Bitmap bitmap = seslEyeDropperActivity.f2292s2;
                seslEyeDropperActivity.f2296w2.getWidth();
                seslEyeDropperActivity.f2296w2.getHeight();
                int i11 = this.f23123b;
                int i12 = this.f23124c;
                int i13 = seslEyeDropperActivity.f2297x2;
                seslMagnifyingView.f2304a = bitmap;
                seslMagnifyingView.f2305b = i11;
                seslMagnifyingView.f2306c = i12;
                seslMagnifyingView.f2307d = i13;
                seslMagnifyingView.invalidate();
                seslEyeDropperActivity.m1551D(i11, i12, seslEyeDropperActivity.f2292s2.getPixel(i11, i12));
                break;
        }
    }
}
