package p168g5;

import android.content.Context;
import android.media.browse.MediaBrowser;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Messenger;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import androidx.media3.session.legacy.MediaSessionCompat$Token;
import java.lang.ref.WeakReference;
import p081d2.AbstractC3726b;
import p084d5.AbstractC3927a;
import tm.C9809a;

/* JADX INFO: renamed from: g5.h */
/* JADX INFO: loaded from: classes.dex */
public final class C5061h extends MediaBrowser.ConnectionCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC3726b f23789a;

    public C5061h(AbstractC3726b abstractC3726b) {
        this.f23789a = abstractC3726b;
    }

    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public final void onConnected() {
        InterfaceC5059f interfaceC5059f;
        AbstractC3726b abstractC3726b = this.f23789a;
        C5063j c5063j = (C5063j) abstractC3726b.f19915c;
        if (c5063j != null) {
            HandlerC5060g handlerC5060g = c5063j.f23795d;
            MediaBrowser mediaBrowser = c5063j.f23793b;
            try {
                Bundle extras = mediaBrowser.getExtras();
                if (extras != null) {
                    boolean z9 = false;
                    extras.getInt("extra_service_version", 0);
                    IBinder binder = extras.getBinder("extra_messenger");
                    if (binder != null) {
                        Bundle bundle = c5063j.f23794c;
                        C9809a c9809a = new C9809a(12, z9);
                        c9809a.f40245b = new Messenger(binder);
                        c5063j.f23797f = c9809a;
                        Messenger messenger = new Messenger(handlerC5060g);
                        c5063j.f23798g = messenger;
                        handlerC5060g.getClass();
                        handlerC5060g.f23788b = new WeakReference(messenger);
                        try {
                            Context context = c5063j.f23792a;
                            Bundle bundle2 = new Bundle();
                            bundle2.putString("data_package_name", context.getPackageName());
                            bundle2.putInt("data_calling_pid", Process.myPid());
                            bundle2.putBundle("data_root_hints", bundle);
                            c9809a.m19036C(6, bundle2, messenger);
                        } catch (RemoteException unused) {
                            Log.i("MediaBrowserCompat", "Remote error registering client messenger.");
                        }
                    }
                    IBinder binder2 = extras.getBinder("extra_session_binder");
                    int i11 = AbstractBinderC5058e.f23786g;
                    if (binder2 == null) {
                        interfaceC5059f = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = binder2.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC5059f)) {
                            C5057d c5057d = new C5057d();
                            c5057d.f23785g = binder2;
                            interfaceC5059f = c5057d;
                        } else {
                            interfaceC5059f = (InterfaceC5059f) iInterfaceQueryLocalInterface;
                        }
                    }
                    if (interfaceC5059f != null) {
                        MediaSession.Token sessionToken = mediaBrowser.getSessionToken();
                        AbstractC3927a.m11354e(sessionToken != null);
                        if (sessionToken == null) {
                            throw new IllegalArgumentException("token is not a valid MediaSession.Token object");
                        }
                        c5063j.f23799h = new MediaSessionCompat$Token(sessionToken, interfaceC5059f);
                    }
                }
            } catch (IllegalStateException e2) {
                Log.e("MediaBrowserCompat", "Unexpected IllegalStateException", e2);
            }
        }
        abstractC3726b.mo11029t();
    }

    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public final void onConnectionFailed() {
        this.f23789a.mo11030u();
    }

    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public final void onConnectionSuspended() {
        AbstractC3726b abstractC3726b = this.f23789a;
        C5063j c5063j = (C5063j) abstractC3726b.f19915c;
        if (c5063j != null) {
            c5063j.f23797f = null;
            c5063j.f23798g = null;
            c5063j.f23799h = null;
            HandlerC5060g handlerC5060g = c5063j.f23795d;
            handlerC5060g.getClass();
            handlerC5060g.f23788b = new WeakReference(null);
        }
        abstractC3726b.mo11031v();
    }
}
