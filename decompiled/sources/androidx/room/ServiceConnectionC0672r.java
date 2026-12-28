package androidx.room;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: androidx.room.r */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC0672r implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0674s f3278a;

    public ServiceConnectionC0672r(C0674s c0674s) {
        this.f3278a = c0674s;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName name, IBinder service) {
        InterfaceC0653k interfaceC0653k;
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(service, "service");
        int i11 = BinderC0676t.f3295h;
        IInterface iInterfaceQueryLocalInterface = service.queryLocalInterface(InterfaceC0653k.f3203b);
        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC0653k)) {
            C0650j c0650j = new C0650j();
            c0650j.f3192g = service;
            interfaceC0653k = c0650j;
        } else {
            interfaceC0653k = (InterfaceC0653k) iInterfaceQueryLocalInterface;
        }
        C0674s c0674s = this.f3278a;
        c0674s.f3287g = interfaceC0653k;
        try {
            c0674s.f3286f = interfaceC0653k.mo2076j(c0674s.f3290j, c0674s.f3281a);
        } catch (RemoteException e2) {
            Log.w("ROOM", "Cannot register multi-instance invalidation callback", e2);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName name) {
        AbstractC6405j.m14278f(name, "name");
        this.f3278a.f3287g = null;
    }
}
