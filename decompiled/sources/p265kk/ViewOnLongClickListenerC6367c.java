package p265kk;

import android.view.View;
import com.samsung.android.app.settings.OpenSourceLicensesActivity;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;

/* JADX INFO: renamed from: kk.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnLongClickListenerC6367c implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28079a;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        switch (this.f28079a) {
            case 0:
                SmartCaptureSamsungAnalyticsUtils.m6195a("331", "3313");
                return false;
            default:
                int i11 = OpenSourceLicensesActivity.f9966w2;
                return true;
        }
    }
}
