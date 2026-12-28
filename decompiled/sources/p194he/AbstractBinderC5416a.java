package p194he;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p522w9.AbstractC11254q1;

/* JADX INFO: renamed from: he.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC5416a extends Binder implements InterfaceC5417b {
    public AbstractBinderC5416a() {
        attachInterface(this, "com.msc.sa.aidl.ISACallback");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
        boolean z9;
        if (i11 >= 1 && i11 <= 16777215) {
            parcel.enforceInterface("com.msc.sa.aidl.ISACallback");
        }
        switch (i11) {
            case 1:
                int i13 = parcel.readInt();
                z9 = parcel.readInt() != 0;
                Parcelable.Creator creator = Bundle.CREATOR;
                mo5020t(i13, z9, (Bundle) AbstractC11254q1.m20538a(parcel));
                parcel2.writeNoException();
                return true;
            case 2:
                parcel.readInt();
                parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                parcel2.writeNoException();
                return true;
            case 3:
                parcel.readInt();
                parcel.readInt();
                Parcelable.Creator creator3 = Bundle.CREATOR;
                parcel2.writeNoException();
                return true;
            case 4:
                parcel.readInt();
                parcel.readInt();
                Parcelable.Creator creator4 = Bundle.CREATOR;
                parcel2.writeNoException();
                return true;
            case 5:
                parcel.readInt();
                parcel.readInt();
                Parcelable.Creator creator5 = Bundle.CREATOR;
                parcel2.writeNoException();
                return true;
            case 6:
                parcel.readInt();
                parcel.readInt();
                Parcelable.Creator creator6 = Bundle.CREATOR;
                parcel2.writeNoException();
                return true;
            case 7:
                parcel.readInt();
                parcel.readInt();
                Parcelable.Creator creator7 = Bundle.CREATOR;
                parcel2.writeNoException();
                return true;
            case 8:
                parcel.readInt();
                parcel.readInt();
                Parcelable.Creator creator8 = Bundle.CREATOR;
                parcel2.writeNoException();
                return true;
            case 9:
                parcel.readInt();
                z9 = parcel.readInt() != 0;
                Parcelable.Creator creator9 = Bundle.CREATOR;
                mo5019p((Bundle) AbstractC11254q1.m20538a(parcel), z9);
                parcel2.writeNoException();
                return true;
            case 10:
                parcel.readInt();
                parcel.readInt();
                Parcelable.Creator creator10 = Bundle.CREATOR;
                mo5018i();
                parcel2.writeNoException();
                return true;
            default:
                return super.onTransact(i11, parcel, parcel2, i12);
        }
    }
}
