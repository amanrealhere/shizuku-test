package p503vj;

import android.view.WindowManager;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.screenshot.fragment.ServiceFragment;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: vj.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC10761a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42930a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ServiceFragment f42931b;

    public /* synthetic */ RunnableC10761a(ServiceFragment serviceFragment, int i11) {
        this.f42930a = i11;
        this.f42931b = serviceFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f42930a) {
            case 0:
                ServiceFragment serviceFragment = this.f42931b;
                if (serviceFragment.m7365a()) {
                    serviceFragment.m7369g();
                } else if (!serviceFragment.f14898f) {
                    Log.m6502b("ServiceFragment", "stopFragment : DecorView is not unregistered yet!!!");
                }
                break;
            default:
                ServiceFragment serviceFragment2 = this.f42931b;
                try {
                    WindowManager windowManager = (WindowManager) serviceFragment2.f14893a.getSystemService("window");
                    serviceFragment2.f14894b.removeAllViews();
                    windowManager.removeView(serviceFragment2.f14894b);
                    serviceFragment2.f14894b = null;
                    serviceFragment2.f14898f = true;
                } catch (Exception e2) {
                    AbstractC6317a.m14175s(e2, "unregisterUi : e=", "ServiceFragment");
                }
                Log.m6504d("ServiceFragment", "unregisterUi complete");
                break;
        }
    }
}
