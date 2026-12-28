package p305m7;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: m7.a */
/* JADX INFO: loaded from: classes.dex */
public final class C7212a implements InterfaceC7214c {

    /* JADX INFO: renamed from: g */
    public IBinder f30633g;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f30633g;
    }

    @Override // p305m7.InterfaceC7214c
    /* JADX INFO: renamed from: b */
    public final void mo15523b(InterfaceC7218g interfaceC7218g, byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC7214c.f30635c);
            parcelObtain.writeByteArray(bArr);
            parcelObtain.writeStrongInterface(interfaceC7218g);
            this.f30633g.transact(2, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p305m7.InterfaceC7214c
    /* JADX INFO: renamed from: h */
    public final void mo15524h(InterfaceC7218g interfaceC7218g, byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC7214c.f30635c);
            parcelObtain.writeByteArray(bArr);
            parcelObtain.writeStrongInterface(interfaceC7218g);
            this.f30633g.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p305m7.InterfaceC7214c
    /* JADX INFO: renamed from: k */
    public final void mo15525k(InterfaceC7218g interfaceC7218g, byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC7214c.f30635c);
            parcelObtain.writeByteArray(bArr);
            parcelObtain.writeStrongInterface(interfaceC7218g);
            this.f30633g.transact(3, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
