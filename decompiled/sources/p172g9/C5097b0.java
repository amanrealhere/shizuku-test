package p172g9;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.samsung.android.sdk.scs.p071ai.downloader.ModelDownloader;

/* JADX INFO: renamed from: g9.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5097b0 implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5099c0 f23958a;

    public /* synthetic */ C5097b0(C5099c0 c5099c0) {
        this.f23958a = c5099c0;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i11 = message.what;
        if (i11 == 0) {
            synchronized (this.f23958a.f23968a) {
                try {
                    C5123z c5123z = (C5123z) message.obj;
                    ServiceConnectionC5095a0 serviceConnectionC5095a0 = (ServiceConnectionC5095a0) this.f23958a.f23968a.get(c5123z);
                    if (serviceConnectionC5095a0 != null && serviceConnectionC5095a0.f23951a.isEmpty()) {
                        if (serviceConnectionC5095a0.f23953c) {
                            serviceConnectionC5095a0.f23957g.f23970c.removeMessages(1, serviceConnectionC5095a0.f23955e);
                            C5099c0 c5099c0 = serviceConnectionC5095a0.f23957g;
                            c5099c0.f23971d.m14747a(c5099c0.f23969b, serviceConnectionC5095a0);
                            serviceConnectionC5095a0.f23953c = false;
                            serviceConnectionC5095a0.f23952b = 2;
                        }
                        this.f23958a.f23968a.remove(c5123z);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
        if (i11 != 1) {
            return false;
        }
        synchronized (this.f23958a.f23968a) {
            try {
                C5123z c5123z2 = (C5123z) message.obj;
                ServiceConnectionC5095a0 serviceConnectionC5095a1 = (ServiceConnectionC5095a0) this.f23958a.f23968a.get(c5123z2);
                if (serviceConnectionC5095a1 != null && serviceConnectionC5095a1.f23952b == 3) {
                    Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback ".concat(String.valueOf(c5123z2)), new Exception());
                    ComponentName componentName = serviceConnectionC5095a1.f23956f;
                    if (componentName == null) {
                        c5123z2.getClass();
                        componentName = null;
                    }
                    if (componentName == null) {
                        String str = c5123z2.f24052b;
                        AbstractC5116s.m12595e(str);
                        componentName = new ComponentName(str, ModelDownloader.MODEL_FEATURE_UNKNOWN);
                    }
                    serviceConnectionC5095a1.onServiceDisconnected(componentName);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return true;
    }
}
