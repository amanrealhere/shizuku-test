package p305m7;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: m7.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC7213b extends Binder implements InterfaceC7214c {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f30634g = 0;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
        String str = InterfaceC7214c.f30635c;
        if (i11 >= 1 && i11 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i11 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i11 == 1) {
            BinderC7221j binderC7221j = (BinderC7221j) this;
            binderC7221j.mo15524h(BinderC7227p.m15536m(parcel.readStrongBinder()), parcel.createByteArray());
        } else if (i11 == 2) {
            BinderC7221j binderC7221j2 = (BinderC7221j) this;
            binderC7221j2.mo15523b(BinderC7227p.m15536m(parcel.readStrongBinder()), parcel.createByteArray());
        } else {
            if (i11 != 3) {
                return super.onTransact(i11, parcel, parcel2, i12);
            }
            BinderC7221j binderC7221j3 = (BinderC7221j) this;
            binderC7221j3.mo15525k(BinderC7227p.m15536m(parcel.readStrongBinder()), parcel.createByteArray());
        }
        return true;
    }
}
