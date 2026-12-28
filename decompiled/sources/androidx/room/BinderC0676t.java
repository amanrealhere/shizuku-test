package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: androidx.room.t */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC0676t extends Binder implements InterfaceC0653k {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f3295h = 0;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ MultiInstanceInvalidationService f3296g;

    public BinderC0676t(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f3296g = multiInstanceInvalidationService;
        attachInterface(this, InterfaceC0653k.f3203b);
    }

    @Override // androidx.room.InterfaceC0653k
    /* JADX INFO: renamed from: A */
    public final void mo2074A(String[] tables, int i11) {
        AbstractC6405j.m14278f(tables, "tables");
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f3296g;
        synchronized (multiInstanceInvalidationService.f3113c) {
            try {
                String str = (String) multiInstanceInvalidationService.f3112b.get(Integer.valueOf(i11));
                if (str == null) {
                    Log.w("ROOM", "Remote invalidation client ID not registered");
                    return;
                }
                int iBeginBroadcast = multiInstanceInvalidationService.f3113c.beginBroadcast();
                for (int i12 = 0; i12 < iBeginBroadcast; i12++) {
                    try {
                        Object broadcastCookie = multiInstanceInvalidationService.f3113c.getBroadcastCookie(i12);
                        AbstractC6405j.m14276d(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                        Integer num = (Integer) broadcastCookie;
                        int iIntValue = num.intValue();
                        String str2 = (String) multiInstanceInvalidationService.f3112b.get(num);
                        if (i11 != iIntValue && str.equals(str2)) {
                            try {
                                ((InterfaceC0647i) multiInstanceInvalidationService.f3113c.getBroadcastItem(i12)).mo2072c(tables);
                            } catch (RemoteException e2) {
                                Log.w("ROOM", "Error invoking a remote callback", e2);
                            }
                        }
                    } catch (Throwable th2) {
                        multiInstanceInvalidationService.f3113c.finishBroadcast();
                        throw th2;
                    }
                }
                multiInstanceInvalidationService.f3113c.finishBroadcast();
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // androidx.room.InterfaceC0653k
    /* JADX INFO: renamed from: F */
    public final void mo2075F(InterfaceC0647i callback, int i11) {
        AbstractC6405j.m14278f(callback, "callback");
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f3296g;
        synchronized (multiInstanceInvalidationService.f3113c) {
            multiInstanceInvalidationService.f3113c.unregister(callback);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // androidx.room.InterfaceC0653k
    /* JADX INFO: renamed from: j */
    public final int mo2076j(InterfaceC0647i callback, String str) {
        AbstractC6405j.m14278f(callback, "callback");
        int i11 = 0;
        if (str == null) {
            return 0;
        }
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f3296g;
        synchronized (multiInstanceInvalidationService.f3113c) {
            try {
                int i12 = multiInstanceInvalidationService.f3111a + 1;
                multiInstanceInvalidationService.f3111a = i12;
                if (multiInstanceInvalidationService.f3113c.register(callback, Integer.valueOf(i12))) {
                    multiInstanceInvalidationService.f3112b.put(Integer.valueOf(i12), str);
                    i11 = i12;
                } else {
                    multiInstanceInvalidationService.f3111a--;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i11;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
        String str = InterfaceC0653k.f3203b;
        if (i11 >= 1 && i11 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i11 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        InterfaceC0647i interfaceC0647i = null;
        InterfaceC0647i interfaceC0647i2 = null;
        if (i11 == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(InterfaceC0647i.f3186a);
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC0647i)) {
                    C0644h c0644h = new C0644h();
                    c0644h.f3180g = strongBinder;
                    interfaceC0647i = c0644h;
                } else {
                    interfaceC0647i = (InterfaceC0647i) iInterfaceQueryLocalInterface;
                }
            }
            int iMo2076j = mo2076j(interfaceC0647i, parcel.readString());
            parcel2.writeNoException();
            parcel2.writeInt(iMo2076j);
            return true;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                return super.onTransact(i11, parcel, parcel2, i12);
            }
            mo2074A(parcel.createStringArray(), parcel.readInt());
            return true;
        }
        IBinder strongBinder2 = parcel.readStrongBinder();
        if (strongBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(InterfaceC0647i.f3186a);
            if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof InterfaceC0647i)) {
                C0644h c0644h2 = new C0644h();
                c0644h2.f3180g = strongBinder2;
                interfaceC0647i2 = c0644h2;
            } else {
                interfaceC0647i2 = (InterfaceC0647i) iInterfaceQueryLocalInterface2;
            }
        }
        mo2075F(interfaceC0647i2, parcel.readInt());
        parcel2.writeNoException();
        return true;
    }
}
