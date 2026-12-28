package p265kk;

import android.R;
import android.view.ContextThemeWrapper;
import android.widget.Toast;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity;

/* JADX INFO: renamed from: kk.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC6368d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28080a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ShapePreviewActivity f28081b;

    public /* synthetic */ RunnableC6368d(ShapePreviewActivity shapePreviewActivity, int i11) {
        this.f28080a = i11;
        this.f28081b = shapePreviewActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f28080a;
        ShapePreviewActivity shapePreviewActivity = this.f28081b;
        switch (i11) {
            case 0:
                int i12 = ShapePreviewActivity.f16024W3;
                Toast.makeText(new ContextThemeWrapper(shapePreviewActivity.f15934a, R.style.Theme.DeviceDefault.Light), shapePreviewActivity.getResources().getString(com.samsung.android.app.smartcapture.R.string.unable_to_detect_shape), 0).show();
                break;
            case 1:
                int i13 = ShapePreviewActivity.f16024W3;
                if (!shapePreviewActivity.f15917O2 && !shapePreviewActivity.f15949p2.isEnabled()) {
                    shapePreviewActivity.m7735a0();
                }
                Log.m6504d("ShapePreviewActivity", "SaveRawImageFileAsyncTask onPostExecute : showMetaTextIcon()");
                break;
            case 2:
                shapePreviewActivity.f16047e3.setImageBitmap(shapePreviewActivity.f16068z3);
                break;
            default:
                shapePreviewActivity.f16063u3.m7704e();
                break;
        }
    }
}
