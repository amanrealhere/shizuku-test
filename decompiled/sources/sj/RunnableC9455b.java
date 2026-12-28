package sj;

import android.content.res.Resources;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView;

/* JADX INFO: renamed from: sj.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC9455b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f38878a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FloatingButtonView f38879b;

    public /* synthetic */ RunnableC9455b(FloatingButtonView floatingButtonView, int i11) {
        this.f38878a = i11;
        this.f38879b = floatingButtonView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float x2;
        float x5;
        float width;
        int width2;
        int i11 = this.f38878a;
        FloatingButtonView floatingButtonView = this.f38879b;
        switch (i11) {
            case 0:
                floatingButtonView.m7255s();
                break;
            case 1:
                floatingButtonView.m7254r();
                break;
            default:
                boolean z9 = floatingButtonView.f14545d3;
                floatingButtonView.f14545d3 = z9;
                floatingButtonView.f14507F2 = floatingButtonView.f14499B2;
                floatingButtonView.f14547e3 = true;
                Resources resources = floatingButtonView.f14538a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_record_time_text_margin_end);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_handler_layout_width);
                int i12 = 0;
                floatingButtonView.f14523Q.setPadding(z9 ? resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_handler_layout_padding_end) : resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_handler_layout_padding_start), 0, z9 ? resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_handler_layout_padding_start) : resources.getDimensionPixelSize(R.dimen.screen_recorder_floating_handler_layout_padding_end), 0);
                floatingButtonView.f14544d.setVisibility(4);
                floatingButtonView.f14523Q.setVisibility(0);
                floatingButtonView.f14516L.setVisibility(0);
                floatingButtonView.f14575s3 = floatingButtonView.f14516L.getHeight();
                if (floatingButtonView.m7248l()) {
                    if (z9) {
                        x2 = floatingButtonView.f14544d.getX() + (floatingButtonView.f14523Q.getX() - floatingButtonView.f14523Q.getTranslationX()) + floatingButtonView.f14544d.getWidth();
                    } else {
                        x2 = (floatingButtonView.f14544d.getX() + (floatingButtonView.f14523Q.getX() - floatingButtonView.f14523Q.getTranslationX())) - dimensionPixelSize2;
                    }
                    x5 = floatingButtonView.f14516L.getX() - floatingButtonView.f14516L.getTranslationX();
                    if (z9) {
                        width2 = floatingButtonView.f14544d.getWidth() + (-dimensionPixelSize) + dimensionPixelSize2;
                    } else {
                        width2 = -(floatingButtonView.f14516L.getWidth() + dimensionPixelSize + dimensionPixelSize2);
                    }
                    width = width2;
                } else {
                    float x11 = floatingButtonView.f14523Q.getX() - floatingButtonView.f14523Q.getTranslationX();
                    int i13 = floatingButtonView.f14501C2;
                    x2 = (z9 ? -(i13 - dimensionPixelSize2) : -(floatingButtonView.f14544d.getWidth() + i13)) + x11;
                    x5 = floatingButtonView.f14516L.getX() - floatingButtonView.f14516L.getTranslationX();
                    width = z9 ? floatingButtonView.f14516L.getWidth() + dimensionPixelSize + dimensionPixelSize2 : (((floatingButtonView.f14516L.getWidth() + dimensionPixelSize) - floatingButtonView.f14544d.getWidth()) - dimensionPixelSize2) - floatingButtonView.f14516L.getWidth();
                }
                float f11 = x5 + width;
                floatingButtonView.f14523Q.setX(x2);
                floatingButtonView.f14516L.setX(f11);
                floatingButtonView.f14523Q.setY(floatingButtonView.f14544d.getY());
                floatingButtonView.f14516L.setY(((floatingButtonView.f14544d.getHeight() - floatingButtonView.f14575s3) / 2.0f) + floatingButtonView.f14544d.getY());
                floatingButtonView.f14523Q.post(new RunnableC9455b(floatingButtonView, i12));
                break;
        }
    }
}
