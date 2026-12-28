package p265kk;

import android.view.View;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectResult;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity;
import com.samsung.android.app.smartcapture.toolbar.view.objectdetection.ObjectCaptureHandler;

/* JADX INFO: renamed from: kk.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC6366b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28077a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PreviewActivity f28078b;

    public /* synthetic */ RunnableC6366b(PreviewActivity previewActivity, int i11) {
        this.f28077a = i11;
        this.f28078b = previewActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f28077a;
        PreviewActivity previewActivity = this.f28078b;
        switch (i11) {
            case 0:
                FileUtils.m6400b(previewActivity.f15952s, previewActivity.f15907H);
                break;
            case 1:
                PreviewActivity previewActivity2 = PreviewActivity.f15897b3;
                previewActivity.finish();
                View viewFindViewById = previewActivity.findViewById(R.id.progress_dialog);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(8);
                }
                previewActivity.overridePendingTransition(0, 0);
                break;
            default:
                ObjectCaptureHandler objectCaptureHandler = previewActivity.f15921R2;
                ObjectResult objectResult = objectCaptureHandler.f17750m;
                previewActivity.mo7697w((objectResult == null || objectResult.getOutput() == null) ? null : objectCaptureHandler.f17750m.getOutput().getObjBitmap());
                break;
        }
    }
}
