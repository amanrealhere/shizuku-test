package tj;

import android.view.View;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForScreenWrite;

/* JADX INFO: renamed from: tj.g */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC9802g implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40220a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MainUiViewForScreenWrite f40221b;

    public /* synthetic */ ViewOnClickListenerC9802g(MainUiViewForScreenWrite mainUiViewForScreenWrite, int i11) {
        this.f40220a = i11;
        this.f40221b = mainUiViewForScreenWrite;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i11 = this.f40220a;
        MainUiViewForScreenWrite mainUiViewForScreenWrite = this.f40221b;
        switch (i11) {
            case 0:
                int i12 = MainUiViewForScreenWrite.f14706P2;
                mainUiViewForScreenWrite.m7284E(false);
                break;
            case 1:
                int i13 = MainUiViewForScreenWrite.f14706P2;
                mainUiViewForScreenWrite.getClass();
                Log.m6504d("MainUiViewForScreenWrite", "onClickThumbnail");
                mainUiViewForScreenWrite.f14785Q.setOnClickListener(null);
                mainUiViewForScreenWrite.m7280A();
                break;
            default:
                int i14 = MainUiViewForScreenWrite.f14706P2;
                mainUiViewForScreenWrite.getClass();
                Log.m6504d("MainUiViewForScreenWrite", "setupActionListener : Done button clicked");
                mainUiViewForScreenWrite.m7280A();
                break;
        }
    }
}
