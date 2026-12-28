package p261kb;

import android.R;
import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: renamed from: kb.k */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnKeyListenerC6351k implements View.OnKeyListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27993a;

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i11, KeyEvent keyEvent) {
        switch (this.f27993a) {
            case 0:
                return false;
            default:
                if (keyEvent.getAction() != 0) {
                    return false;
                }
                if (i11 != (view.getLayoutDirection() == 1 ? 21 : 22) || !view.isFocused()) {
                    return false;
                }
                View viewFindViewById = view.findViewById(R.id.widget_frame);
                View viewFindViewById2 = view.findViewById(R.id.switch_widget);
                if (viewFindViewById2 == null || (viewFindViewById != null && viewFindViewById.getVisibility() != 0)) {
                    View viewFindViewById3 = view.findViewById(com.samsung.android.app.smartcapture.R.id.widget_frame);
                    viewFindViewById2 = view.findViewById(com.samsung.android.app.smartcapture.R.id.switch_widget);
                    if (viewFindViewById2 == null || viewFindViewById3 == null || viewFindViewById3.getVisibility() != 0) {
                        viewFindViewById2 = null;
                    }
                }
                if (viewFindViewById2 != null) {
                    return viewFindViewById2.requestFocus();
                }
                return false;
        }
    }
}
