package p419r9;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: r9.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC8925b extends Binder implements IInterface {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f37127h = 0;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f37128g;

    public AbstractBinderC8925b(String str, int i11) {
        this.f37128g = i11;
        switch (i11) {
            case 1:
                attachInterface(this, str);
                break;
            default:
                attachInterface(this, str);
                break;
        }
    }

    /* JADX INFO: renamed from: H */
    public abstract boolean mo2721H(int i11, Parcel parcel, Parcel parcel2);

    /* JADX INFO: renamed from: I */
    public boolean mo11430I(int i11, Parcel parcel, Parcel parcel2) {
        return false;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int i11 = this.f37128g;
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
        switch (this.f37128g) {
            case 0:
                if (i11 <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i11, parcel, parcel2, i12)) {
                    return true;
                }
                return mo2721H(i11, parcel, parcel2);
            case 1:
                if (i11 <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i11, parcel, parcel2, i12)) {
                    return true;
                }
                return mo11430I(i11, parcel, parcel2);
            default:
                return super.onTransact(i11, parcel, parcel2, i12);
        }
    }
}
