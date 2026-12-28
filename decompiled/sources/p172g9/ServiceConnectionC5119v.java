package p172g9;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.internal.AbstractC1716a;

/* JADX INFO: renamed from: g9.v */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC5119v implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final int f24041a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC1716a f24042b;

    public ServiceConnectionC5119v(AbstractC1716a abstractC1716a, int i11) {
        this.f24042b = abstractC1716a;
        this.f24041a = i11;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i11;
        int i12;
        if (iBinder == null) {
            AbstractC1716a abstractC1716a = this.f24042b;
            synchronized (abstractC1716a.f6833f) {
                i11 = abstractC1716a.f6840m;
            }
            if (i11 == 3) {
                abstractC1716a.f6847t = true;
                i12 = 5;
            } else {
                i12 = 4;
            }
            HandlerC5117t handlerC5117t = abstractC1716a.f6832e;
            handlerC5117t.sendMessage(handlerC5117t.obtainMessage(i12, abstractC1716a.f6849v.get(), 16));
            return;
        }
        synchronized (this.f24042b.f6834g) {
            try {
                AbstractC1716a abstractC1716a2 = this.f24042b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                abstractC1716a2.f6835h = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof C5115r)) ? new C5115r(iBinder) : (C5115r) iInterfaceQueryLocalInterface;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        AbstractC1716a abstractC1716a3 = this.f24042b;
        int i13 = this.f24041a;
        C5121x c5121x = new C5121x(abstractC1716a3, 0);
        HandlerC5117t handlerC5117t2 = abstractC1716a3.f6832e;
        handlerC5117t2.sendMessage(handlerC5117t2.obtainMessage(7, i13, -1, c5121x));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC1716a abstractC1716a;
        synchronized (this.f24042b.f6834g) {
            abstractC1716a = this.f24042b;
            abstractC1716a.f6835h = null;
        }
        int i11 = this.f24041a;
        HandlerC5117t handlerC5117t = abstractC1716a.f6832e;
        handlerC5117t.sendMessage(handlerC5117t.obtainMessage(6, i11, 1));
    }
}
