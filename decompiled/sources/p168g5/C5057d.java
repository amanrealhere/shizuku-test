package p168g5;

import android.os.IBinder;
import android.os.Parcel;
import androidx.media3.session.legacy.PlaybackStateCompat;

/* JADX INFO: renamed from: g5.d */
/* JADX INFO: loaded from: classes.dex */
public final class C5057d implements InterfaceC5059f {

    /* JADX INFO: renamed from: g */
    public IBinder f23785g;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f23785g;
    }

    /* JADX INFO: renamed from: m */
    public final PlaybackStateCompat m12527m() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (!this.f23785g.transact(28, parcelObtain, parcelObtain2, 0)) {
                int i11 = AbstractBinderC5058e.f23786g;
            }
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0 ? PlaybackStateCompat.CREATOR.createFromParcel(parcelObtain2) : null;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m12528w(BinderC5066m binderC5066m) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcelObtain.writeStrongBinder(binderC5066m);
            if (!this.f23785g.transact(3, parcelObtain, parcelObtain2, 0)) {
                int i11 = AbstractBinderC5058e.f23786g;
            }
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m12529x(BinderC5066m binderC5066m) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcelObtain.writeStrongBinder(binderC5066m);
            if (!this.f23785g.transact(4, parcelObtain, parcelObtain2, 0)) {
                int i11 = AbstractBinderC5058e.f23786g;
            }
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
