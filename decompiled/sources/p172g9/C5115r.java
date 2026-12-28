package p172g9;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p168g5.C5069p;

/* JADX INFO: renamed from: g9.r */
/* JADX INFO: loaded from: classes.dex */
public final class C5115r implements IInterface {

    /* JADX INFO: renamed from: g */
    public final IBinder f24034g;

    public C5115r(IBinder iBinder) {
        this.f24034g = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f24034g;
    }

    /* JADX INFO: renamed from: m */
    public final void m12590m(BinderC5118u binderC5118u, C5100d c5100d) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(binderC5118u);
            parcelObtain.writeInt(1);
            C5069p.m12530a(c5100d, parcelObtain, 0);
            this.f24034g.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
