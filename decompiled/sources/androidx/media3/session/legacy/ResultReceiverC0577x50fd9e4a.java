package androidx.media3.session.legacy;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import android.os.ResultReceiver;
import androidx.versionedparcelable.ParcelImpl;
import java.lang.ref.WeakReference;
import p168g5.AbstractBinderC5058e;
import p168g5.C5057d;
import p168g5.InterfaceC5059f;
import p317n6.AbstractC7491a;
import p317n6.InterfaceC7494d;

/* JADX INFO: renamed from: androidx.media3.session.legacy.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver */
/* JADX INFO: loaded from: classes.dex */
class ResultReceiverC0577x50fd9e4a extends ResultReceiver {

    /* JADX INFO: renamed from: a */
    public WeakReference f2244a;

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i11, Bundle bundle) {
        InterfaceC5059f interfaceC5059f;
        AbstractC0579b abstractC0579b = (AbstractC0579b) this.f2244a.get();
        if (abstractC0579b == null || bundle == null) {
            return;
        }
        synchronized (abstractC0579b.f2287b) {
            MediaSessionCompat$Token mediaSessionCompat$Token = abstractC0579b.f2290e;
            IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
            int i12 = AbstractBinderC5058e.f23786g;
            InterfaceC7494d interfaceC7494d = null;
            if (binder == null) {
                interfaceC5059f = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC5059f)) {
                    C5057d c5057d = new C5057d();
                    c5057d.f23785g = binder;
                    interfaceC5059f = c5057d;
                } else {
                    interfaceC5059f = (InterfaceC5059f) iInterfaceQueryLocalInterface;
                }
            }
            synchronized (mediaSessionCompat$Token.f2257a) {
                mediaSessionCompat$Token.f2259c = interfaceC5059f;
            }
            MediaSessionCompat$Token mediaSessionCompat$Token2 = abstractC0579b.f2290e;
            try {
                Bundle bundle2 = (Bundle) bundle.getParcelable("android.support.v4.media.session.SESSION_TOKEN2");
                if (bundle2 != null) {
                    bundle2.setClassLoader(AbstractC7491a.class.getClassLoader());
                    Parcelable parcelable = bundle2.getParcelable("a");
                    if (!(parcelable instanceof ParcelImpl)) {
                        throw new IllegalArgumentException("Invalid parcel");
                    }
                    interfaceC7494d = ((ParcelImpl) parcelable).f3332a;
                }
            } catch (RuntimeException unused) {
            }
            synchronized (mediaSessionCompat$Token2.f2257a) {
                mediaSessionCompat$Token2.f2260d = interfaceC7494d;
            }
            abstractC0579b.m1549a();
        }
    }
}
