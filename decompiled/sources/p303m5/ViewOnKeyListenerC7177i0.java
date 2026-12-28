package p303m5;

import android.view.KeyEvent;
import android.view.View;
import com.samsung.android.app.smartcapture.screenshot.ScrollCaptureAbstractMainUiView;
import com.samsung.android.app.smartcapture.screenshot.toolbar.controller.ScreenshotToolbarContainerController;

/* JADX INFO: renamed from: m5.i0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnKeyListenerC7177i0 implements View.OnKeyListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30498a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f30499b;

    public /* synthetic */ ViewOnKeyListenerC7177i0(int i11, Object obj) {
        this.f30498a = i11;
        this.f30499b = obj;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i11, KeyEvent keyEvent) {
        int i12 = this.f30498a;
        Object obj = this.f30499b;
        switch (i12) {
            case 0:
                View view2 = (View) obj;
                if (keyEvent.getAction() != 0) {
                    return false;
                }
                if (i11 == (view.getLayoutDirection() == 1 ? 22 : 21)) {
                    return view2.requestFocus();
                }
                return false;
            case 1:
                ScrollCaptureAbstractMainUiView scrollCaptureAbstractMainUiView = (ScrollCaptureAbstractMainUiView) obj;
                String str = ScrollCaptureAbstractMainUiView.f14775F2;
                scrollCaptureAbstractMainUiView.getClass();
                if (keyEvent.getAction() == 1) {
                    scrollCaptureAbstractMainUiView.onKeyUp(i11, keyEvent);
                }
                return false;
            default:
                ((ScreenshotToolbarContainerController) obj).f15251o.onKeyUp(i11, keyEvent);
                return false;
        }
    }
}
