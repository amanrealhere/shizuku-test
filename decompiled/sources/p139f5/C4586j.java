package p139f5;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: f5.j */
/* JADX INFO: loaded from: classes.dex */
public final class C4586j implements InterfaceC4590l {

    /* JADX INFO: renamed from: g */
    public IBinder f22574g;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f22574g;
    }

    /* JADX INFO: renamed from: m */
    public final void m12023m(InterfaceC4578f interfaceC4578f, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSessionService");
            parcelObtain.writeStrongInterface(interfaceC4578f);
            parcelObtain.writeInt(1);
            bundle.writeToParcel(parcelObtain, 0);
            this.f22574g.transact(3001, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
