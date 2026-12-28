package no;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: no.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C7570a implements InterfaceC7572c {

    /* JADX INFO: renamed from: g */
    public IBinder f31670g;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f31670g;
    }

    /* JADX INFO: renamed from: m */
    public final int m16100m(String str, String str2) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.sec.android.diagmonagent.sa.IDMAInterface");
            parcelObtain.writeInt(0);
            parcelObtain.writeString("414-399-1005648");
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            this.f31670g.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    /* JADX INFO: renamed from: w */
    public final int m16101w(long j11, String str, String str2) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.sec.android.diagmonagent.sa.IDMAInterface");
            parcelObtain.writeInt(0);
            parcelObtain.writeString("414-399-1005648");
            parcelObtain.writeString(str);
            parcelObtain.writeLong(j11);
            parcelObtain.writeString(str2);
            this.f31670g.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
