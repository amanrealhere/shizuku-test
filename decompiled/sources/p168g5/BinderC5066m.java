package p168g5;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.media3.session.legacy.MediaMetadataCompat;
import androidx.media3.session.legacy.MediaSessionCompat$QueueItem;
import androidx.media3.session.legacy.ParcelableVolumeInfo;
import androidx.media3.session.legacy.PlaybackStateCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p139f5.C4579f0;

/* JADX INFO: renamed from: g5.m */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC5066m extends Binder implements InterfaceC5056c {

    /* JADX INFO: renamed from: g */
    public final WeakReference f23803g;

    public BinderC5066m(C4579f0 c4579f0) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.f23803g = new WeakReference(c4579f0);
    }

    @Override // p168g5.InterfaceC5056c
    /* JADX INFO: renamed from: C */
    public final void mo12521C(ParcelableVolumeInfo parcelableVolumeInfo) {
        throw new AssertionError();
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // p168g5.InterfaceC5056c
    /* JADX INFO: renamed from: f */
    public final void mo12522f(Bundle bundle) {
        throw new AssertionError();
    }

    @Override // p168g5.InterfaceC5056c
    /* JADX INFO: renamed from: g */
    public final void mo12523g(ArrayList arrayList) {
        throw new AssertionError();
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
        if (i11 == 1598968902) {
            parcel2.getClass();
            parcel2.writeString("android.support.v4.media.session.IMediaControllerCallback");
            return true;
        }
        WeakReference weakReference = this.f23803g;
        switch (i11) {
            case 1:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                String string = parcel.readString();
                Bundle bundle = parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null;
                C4579f0 c4579f0 = (C4579f0) weakReference.get();
                if (c4579f0 != null) {
                    c4579f0.m12019i(1, string, bundle);
                }
                return true;
            case 2:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                mo12525u();
                return true;
            case 3:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                PlaybackStateCompat playbackStateCompatCreateFromParcel = parcel.readInt() != 0 ? PlaybackStateCompat.CREATOR.createFromParcel(parcel) : null;
                C4579f0 c4579f1 = (C4579f0) weakReference.get();
                if (c4579f1 != null) {
                    c4579f1.m12019i(2, playbackStateCompatCreateFromParcel, null);
                    return true;
                }
                return true;
            case 4:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                mo12526v(parcel.readInt() != 0 ? MediaMetadataCompat.CREATOR.createFromParcel(parcel) : null);
                return true;
            case 5:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                mo12523g(parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR));
                return true;
            case 6:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                mo12524s(parcel.readInt() != 0 ? (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel) : null);
                return true;
            case 7:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                mo12522f(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                return true;
            case 8:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                mo12521C(parcel.readInt() != 0 ? ParcelableVolumeInfo.CREATOR.createFromParcel(parcel) : null);
                return true;
            case 9:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                int i13 = parcel.readInt();
                C4579f0 c4579f2 = (C4579f0) weakReference.get();
                if (c4579f2 != null) {
                    c4579f2.m12019i(9, Integer.valueOf(i13), null);
                    return true;
                }
                return true;
            case 10:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                parcel.readInt();
                return true;
            case 11:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                boolean z9 = parcel.readInt() != 0;
                C4579f0 c4579f3 = (C4579f0) weakReference.get();
                if (c4579f3 != null) {
                    c4579f3.m12019i(11, Boolean.valueOf(z9), null);
                    return true;
                }
                return true;
            case 12:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                int i14 = parcel.readInt();
                C4579f0 c4579f4 = (C4579f0) weakReference.get();
                if (c4579f4 != null) {
                    c4579f4.m12019i(12, Integer.valueOf(i14), null);
                    return true;
                }
                return true;
            case 13:
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                C4579f0 c4579f5 = (C4579f0) weakReference.get();
                if (c4579f5 != null) {
                    c4579f5.m12019i(13, null, null);
                    return true;
                }
                return true;
            default:
                return super.onTransact(i11, parcel, parcel2, i12);
        }
    }

    @Override // p168g5.InterfaceC5056c
    /* JADX INFO: renamed from: s */
    public final void mo12524s(CharSequence charSequence) {
        throw new AssertionError();
    }

    @Override // p168g5.InterfaceC5056c
    /* JADX INFO: renamed from: u */
    public final void mo12525u() {
        throw new AssertionError();
    }

    @Override // p168g5.InterfaceC5056c
    /* JADX INFO: renamed from: v */
    public final void mo12526v(MediaMetadataCompat mediaMetadataCompat) {
        throw new AssertionError();
    }
}
