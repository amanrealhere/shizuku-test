package androidx.room;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: androidx.room.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0650j implements InterfaceC0653k {

    /* JADX INFO: renamed from: g */
    public IBinder f3192g;

    @Override // androidx.room.InterfaceC0653k
    /* JADX INFO: renamed from: A */
    public final void mo2074A(String[] strArr, int i11) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC0653k.f3203b);
            parcelObtain.writeInt(i11);
            parcelObtain.writeStringArray(strArr);
            this.f3192g.transact(3, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // androidx.room.InterfaceC0653k
    /* JADX INFO: renamed from: F */
    public final void mo2075F(InterfaceC0647i interfaceC0647i, int i11) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC0653k.f3203b);
            parcelObtain.writeStrongInterface(interfaceC0647i);
            parcelObtain.writeInt(i11);
            this.f3192g.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f3192g;
    }

    @Override // androidx.room.InterfaceC0653k
    /* JADX INFO: renamed from: j */
    public final int mo2076j(InterfaceC0647i interfaceC0647i, String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(InterfaceC0653k.f3203b);
            parcelObtain.writeStrongInterface(interfaceC0647i);
            parcelObtain.writeString(str);
            this.f3192g.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
