package p323nk;

import android.graphics.Rect;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.smartselect.view.CropView;
import com.samsung.android.app.smartcapture.smartselect.view.CropViewSelectListener;
import com.samsung.android.app.smartcapture.smartselect.view.SelectableCropView;

/* JADX INFO: renamed from: nk.g */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC7560g implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f31657a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SelectableCropView f31658b;

    public /* synthetic */ RunnableC7560g(SelectableCropView selectableCropView, int i11) {
        this.f31657a = i11;
        this.f31658b = selectableCropView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f31657a;
        SelectableCropView selectableCropView = this.f31658b;
        switch (i11) {
            case 0:
                int i12 = SelectableCropView.f16292y2;
                selectableCropView.invalidate();
                break;
            case 1:
                int i13 = SelectableCropView.f16292y2;
                selectableCropView.mo7767c();
                selectableCropView.m7799n();
                break;
            default:
                CropViewSelectListener cropViewSelectListener = selectableCropView.f16298d;
                Rect rect = selectableCropView.f16299e;
                cropViewSelectListener.mo7636a(rect, CropView.m7754a(rect), selectableCropView.getResources().getInteger(R.integer.gif_down_scale_high_rate));
                break;
        }
    }
}
