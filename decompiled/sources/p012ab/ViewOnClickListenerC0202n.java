package p012ab;

import android.view.View;
import android.widget.PopupWindow;
import com.samsung.android.app.smartcapture.R;

/* JADX INFO: renamed from: ab.n */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0202n implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f586a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0214z f587b;

    public /* synthetic */ ViewOnClickListenerC0202n(C0214z c0214z, int i11) {
        this.f586a = i11;
        this.f587b = c0214z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i11 = this.f586a;
        C0214z c0214z = this.f587b;
        switch (i11) {
            case 0:
                int id2 = view.getId();
                C0214z.m485b(c0214z, id2 == R.id.bottom_view ? 1 : id2 == R.id.side_view ? 2 : 4, false, 14);
                PopupWindow popupWindow = c0214z.f615F2;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                }
                break;
            default:
                C0214z.m484a(c0214z);
                break;
        }
    }
}
