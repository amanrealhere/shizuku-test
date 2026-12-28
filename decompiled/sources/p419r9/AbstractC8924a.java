package p419r9;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: r9.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8924a implements IInterface {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f37124g;

    /* JADX INFO: renamed from: h */
    public final IBinder f37125h;

    /* JADX INFO: renamed from: i */
    public final String f37126i;

    public /* synthetic */ AbstractC8924a(IBinder iBinder, String str, int i11) {
        this.f37124g = i11;
        this.f37125h = iBinder;
        this.f37126i = str;
    }

    /* JADX INFO: renamed from: H */
    public Parcel m18188H(Parcel parcel, int i11) {
        switch (this.f37124g) {
            case 2:
                Parcel parcelObtain = Parcel.obtain();
                try {
                    try {
                        this.f37125h.transact(i11, parcel, parcelObtain, 0);
                        parcelObtain.readException();
                        parcel.recycle();
                        return parcelObtain;
                    } catch (Throwable th2) {
                        parcel.recycle();
                        throw th2;
                    }
                } catch (RuntimeException e2) {
                    parcelObtain.recycle();
                    throw e2;
                }
            default:
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    try {
                        this.f37125h.transact(i11, parcel, parcelObtain2, 0);
                        parcelObtain2.readException();
                        parcel.recycle();
                        return parcelObtain2;
                    } catch (RuntimeException e11) {
                        parcelObtain2.recycle();
                        throw e11;
                    }
                } catch (Throwable th3) {
                    parcel.recycle();
                    throw th3;
                }
        }
    }

    /* JADX INFO: renamed from: I */
    public void m18189I(Parcel parcel, int i11) {
        switch (this.f37124g) {
            case 2:
                Parcel parcelObtain = Parcel.obtain();
                try {
                    this.f37125h.transact(i11, parcel, parcelObtain, 0);
                    parcelObtain.readException();
                    return;
                } finally {
                    parcel.recycle();
                    parcelObtain.recycle();
                }
            default:
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    this.f37125h.transact(i11, parcel, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return;
                } finally {
                    parcel.recycle();
                    parcelObtain2.recycle();
                }
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        switch (this.f37124g) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.f37125h;
    }

    /* JADX INFO: renamed from: m */
    public void m18190m(Parcel parcel, int i11) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f37125h.transact(i11, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    /* JADX INFO: renamed from: w */
    public Parcel m18191w(Parcel parcel, int i11) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f37125h.transact(i11, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e2) {
                parcelObtain.recycle();
                throw e2;
            }
        } catch (Throwable th2) {
            parcel.recycle();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: x */
    public Parcel m18192x() {
        switch (this.f37124g) {
            case 1:
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(this.f37126i);
                return parcelObtain;
            case 2:
                Parcel parcelObtain2 = Parcel.obtain();
                parcelObtain2.writeInterfaceToken(this.f37126i);
                return parcelObtain2;
            default:
                Parcel parcelObtain3 = Parcel.obtain();
                parcelObtain3.writeInterfaceToken(this.f37126i);
                return parcelObtain3;
        }
    }
}
