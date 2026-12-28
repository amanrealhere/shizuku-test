package p305m7;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: m7.d */
/* JADX INFO: loaded from: classes.dex */
public final class C7215d implements InterfaceC7216e {

    /* JADX INFO: renamed from: g */
    public IBinder f30636g;

    @Override // p305m7.InterfaceC7216e
    /* JADX INFO: renamed from: B */
    public final void mo15526B(InterfaceC7218g interfaceC7218g, byte[] bArr) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC7216e.f30637d);
            parcelObtain.writeByteArray(bArr);
            parcelObtain.writeStrongInterface(interfaceC7218g);
            this.f30636g.transact(3, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // p305m7.InterfaceC7216e
    /* JADX INFO: renamed from: G */
    public final void mo15527G(String str, byte[] bArr, InterfaceC7218g interfaceC7218g) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC7216e.f30637d);
            parcelObtain.writeString("ScreenshotWorker");
            parcelObtain.writeByteArray(bArr);
            parcelObtain.writeStrongInterface(interfaceC7218g);
            this.f30636g.transact(2, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f30636g;
    }
}
