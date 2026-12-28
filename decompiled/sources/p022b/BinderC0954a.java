package p022b;

import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Parcel;
import p603z3.InterfaceC12984b;

/* JADX INFO: renamed from: b.a */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC0954a extends Binder implements InterfaceC12984b {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f4022h = 0;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C0956c f4023g;

    public BinderC0954a(C0956c c0956c) {
        this.f4023g = c0956c;
        attachInterface(this, InterfaceC12984b.f47994f);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
        String str = InterfaceC12984b.f47994f;
        if (i11 >= 1 && i11 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i11 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i11 != 1) {
            return super.onTransact(i11, parcel, parcel2, i12);
        }
        int i13 = parcel.readInt();
        Bundle bundle = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
        C0956c c0956c = this.f4023g;
        Handler handler = c0956c.f4028a;
        if (handler != null) {
            handler.post(new RunnableC0955b(c0956c, i13, bundle));
            return true;
        }
        c0956c.mo595a(i13, bundle);
        return true;
    }
}
