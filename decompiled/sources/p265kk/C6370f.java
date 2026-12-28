package p265kk;

import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.app.smartcapture.smartselect.preview.PreviewToolbarController;
import com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity;

/* JADX INFO: renamed from: kk.f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6370f implements PreviewToolbarController.OnPreviewToolbarButtonClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ShapePreviewActivity f28086a;

    public /* synthetic */ C6370f(ShapePreviewActivity shapePreviewActivity) {
        this.f28086a = shapePreviewActivity;
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewToolbarController.OnPreviewToolbarButtonClickListener
    /* JADX INFO: renamed from: a */
    public boolean mo7706a(int i11) {
        int i12 = ShapePreviewActivity.f16024W3;
        ShapePreviewActivity shapePreviewActivity = this.f28086a;
        if (!shapePreviewActivity.m7692j()) {
            return false;
        }
        if (i11 == R.id.smart_select_preview_pin_confirm_button) {
            if (!shapePreviewActivity.m7693l()) {
                return true;
            }
            shapePreviewActivity.f16063u3.f15983b.setVisibility(8);
            return true;
        }
        if (i11 != R.id.copy_screen_container) {
            return true;
        }
        CaptureUtils.m6722g(shapePreviewActivity.getBaseContext(), shapePreviewActivity.f15952s, false);
        return true;
    }
}
