package p149ff;

import android.view.View;
import com.samsung.android.aidrawing.view.body.BodyLayout;
import com.samsung.android.app.smartcapture.R;

/* JADX INFO: renamed from: ff.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnLayoutChangeListenerC4737a implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23088a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BodyLayout f23089b;

    public /* synthetic */ ViewOnLayoutChangeListenerC4737a(BodyLayout bodyLayout, int i11) {
        this.f23088a = i11;
        this.f23089b = bodyLayout;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        int i19 = this.f23088a;
        BodyLayout bodyLayout = this.f23089b;
        switch (i19) {
            case 0:
                int i21 = BodyLayout.f9660y2;
                bodyLayout.m5065g();
                bodyLayout.getBinding().f8779t2.m2126c();
                bodyLayout.getBinding().f8779t2.removeOnLayoutChangeListener(bodyLayout.f9669v2);
                break;
            default:
                int i22 = BodyLayout.f9660y2;
                if (view.getWidth() >= bodyLayout.getResources().getDimensionPixelSize(R.dimen.ai_drawing_footer_button_width)) {
                    bodyLayout.getBinding().f8774o2.setText(bodyLayout.getResources().getText(R.string.ai_drawing_generate));
                } else {
                    bodyLayout.getBinding().f8774o2.setText("");
                }
                break;
        }
    }
}
