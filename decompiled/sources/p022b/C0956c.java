package p022b;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import p010a9.C0181f;
import p603z3.C12983a;
import p603z3.InterfaceC12984b;

/* JADX INFO: renamed from: b.c */
/* JADX INFO: loaded from: classes.dex */
public class C0956c implements Parcelable {
    public static final Parcelable.Creator<C0956c> CREATOR = new C0181f(12);

    /* JADX INFO: renamed from: a */
    public final Handler f4028a;

    /* JADX INFO: renamed from: b */
    public InterfaceC12984b f4029b;

    public C0956c(Handler handler) {
        this.f4028a = handler;
    }

    /* JADX INFO: renamed from: a */
    public void mo595a(int i11, Bundle bundle) {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        synchronized (this) {
            try {
                if (this.f4029b == null) {
                    this.f4029b = new BinderC0954a(this);
                }
                parcel.writeStrongBinder(this.f4029b.asBinder());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C0956c(Parcel parcel) {
        InterfaceC12984b interfaceC12984b = null;
        this.f4028a = null;
        IBinder strongBinder = parcel.readStrongBinder();
        int i11 = BinderC0954a.f4022h;
        if (strongBinder != null) {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(InterfaceC12984b.f47994f);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC12984b)) {
                interfaceC12984b = (InterfaceC12984b) iInterfaceQueryLocalInterface;
            } else {
                C12983a c12983a = new C12983a();
                c12983a.f47993g = strongBinder;
                interfaceC12984b = c12983a;
            }
        }
        this.f4029b = interfaceC12984b;
    }
}
