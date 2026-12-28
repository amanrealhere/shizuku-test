package p196hj;

import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.samsung.android.app.smartcapture.pinscreen.pin.PinUiService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: hj.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5427a implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25125a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PinUiService f25126b;

    public /* synthetic */ C5427a(PinUiService pinUiService, int i11) {
        this.f25125a = i11;
        this.f25126b = pinUiService;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f25125a) {
            case 0:
                PinUiService.m6989a(this.f25126b);
                break;
            default:
                PinUiService pinUiService = this.f25126b;
                Messenger messenger = pinUiService.f13803e;
                if (messenger != null) {
                    try {
                        messenger.send(Message.obtain((Handler) null, 2));
                    } catch (RemoteException e2) {
                        pinUiService.f13799a.mo6510b("onPinUiVisible RemoteException occurred: " + e2, new Object[0]);
                    }
                }
                break;
        }
        return Unit.f28134a;
    }
}
