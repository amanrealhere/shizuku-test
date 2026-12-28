package p033bk;

import android.view.animation.PathInterpolator;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.data.CapsuleActionType;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForStandAlone;
import com.samsung.android.app.smartcapture.screenwriter.capture.GlobalScreenshot;

/* JADX INFO: renamed from: bk.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1137a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5008a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f5009b;

    public /* synthetic */ RunnableC1137a(MainUiViewForStandAlone mainUiViewForStandAlone, String str) {
        this.f5009b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CapsuleActionType capsuleActionType;
        int i11 = this.f5008a;
        String str = this.f5009b;
        switch (i11) {
            case 0:
                PathInterpolator pathInterpolator = GlobalScreenshot.f15393z;
                FileUtils.m6404f(str);
                break;
            default:
                int i12 = MainUiViewForStandAlone.f14724b3;
                switch (str) {
                    case "Membership":
                        capsuleActionType = CapsuleActionType.WALLET_MEMBERSHIP;
                        break;
                    case "Boardingpass":
                        capsuleActionType = CapsuleActionType.WALLET_BOARDING_PASS;
                        break;
                    case "Coupon":
                        capsuleActionType = CapsuleActionType.WALLET_COUPON;
                        break;
                    default:
                        capsuleActionType = null;
                        break;
                }
                if (capsuleActionType != null) {
                    SmartCaptureSamsungAnalyticsUtils.m6196b("340", "3413", (String) SamsungAnalyticsUtils.f13370a.get(capsuleActionType));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ RunnableC1137a(String str) {
        this.f5009b = str;
    }
}
