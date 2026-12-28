package p264kj;

import android.view.MotionEvent;
import android.view.View;
import com.samsung.android.app.smartcapture.pinscreen.view.PinGuideTourLayout;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForScreenWrite;

/* JADX INFO: renamed from: kj.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnTouchListenerC6363a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28072a;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f28072a) {
            case 0:
                int i11 = PinGuideTourLayout.f13849f;
                break;
            case 1:
                int i12 = MainUiViewForScreenWrite.f14706P2;
                break;
        }
        return true;
    }
}
