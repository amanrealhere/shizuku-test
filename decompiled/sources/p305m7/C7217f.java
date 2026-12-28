package p305m7;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: m7.f */
/* JADX INFO: loaded from: classes.dex */
public final class C7217f implements InterfaceC7218g {

    /* JADX INFO: renamed from: g */
    public IBinder f30638g;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f30638g;
    }

    @Override // p305m7.InterfaceC7218g
    /* JADX INFO: renamed from: q */
    public final void mo15528q(String str) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC7218g.f30639e);
            parcelObtain.writeString(str);
            this.f30638g.transact(2, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p305m7.InterfaceC7218g
    /* JADX INFO: renamed from: z */
    public final void mo15529z(byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC7218g.f30639e);
            parcelObtain.writeByteArray(bArr);
            this.f30638g.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
