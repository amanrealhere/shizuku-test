package p241jf;

import com.samsung.android.aidrawing.common.data.PanelState;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.utils.HardwareKeyWatcher;
import com.samsung.android.aidrawing.view.rootview.RootViewController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: jf.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6148a implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27444a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RootViewController f27445b;

    public /* synthetic */ C6148a(RootViewController rootViewController, int i11) {
        this.f27444a = i11;
        this.f27445b = rootViewController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f27444a) {
            case 0:
                HardwareKeyWatcher hardwareKeyWatcher = this.f27445b.f9760d.f9769b;
                HardwareKeyWatcher.InnerReceiver innerReceiver = hardwareKeyWatcher.f8731e;
                if (innerReceiver != null && !hardwareKeyWatcher.f8732f) {
                    hardwareKeyWatcher.f8727a.registerReceiver(innerReceiver, hardwareKeyWatcher.f8729c, 4);
                    hardwareKeyWatcher.f8732f = true;
                }
                break;
            default:
                RootViewController rootViewController = this.f27445b;
                rootViewController.getClass();
                FlowFactory.f8474a.getClass();
                FlowFactory.f8475b.f8631P.m4824e(PanelState.MAXIMIZED);
                HardwareKeyWatcher hardwareKeyWatcher2 = rootViewController.f9760d.f9769b;
                HardwareKeyWatcher.InnerReceiver innerReceiver2 = hardwareKeyWatcher2.f8731e;
                if (innerReceiver2 != null && !hardwareKeyWatcher2.f8732f) {
                    hardwareKeyWatcher2.f8727a.registerReceiver(innerReceiver2, hardwareKeyWatcher2.f8729c, 4);
                    hardwareKeyWatcher2.f8732f = true;
                }
                break;
        }
        return Unit.f28134a;
    }
}
