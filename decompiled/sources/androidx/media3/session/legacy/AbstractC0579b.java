package androidx.media3.session.legacy;

import android.content.Context;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.RemoteException;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import p139f5.C4579f0;
import p168g5.BinderC5066m;
import p168g5.C5057d;
import p168g5.C5064k;
import p168g5.InterfaceC5059f;

/* JADX INFO: renamed from: androidx.media3.session.legacy.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0579b {

    /* JADX INFO: renamed from: a */
    public final MediaController f2286a;

    /* JADX INFO: renamed from: b */
    public final Object f2287b = new Object();

    /* JADX INFO: renamed from: c */
    public final ArrayList f2288c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final HashMap f2289d = new HashMap();

    /* JADX INFO: renamed from: e */
    public final MediaSessionCompat$Token f2290e;

    public AbstractC0579b(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.f2290e = mediaSessionCompat$Token;
        Object obj = mediaSessionCompat$Token.f2258b;
        obj.getClass();
        MediaController mediaController = new MediaController(context, (MediaSession.Token) obj);
        this.f2286a = mediaController;
        if (mediaSessionCompat$Token.m1542a() == null) {
            ResultReceiverC0577x50fd9e4a resultReceiverC0577x50fd9e4a = new ResultReceiverC0577x50fd9e4a(null);
            resultReceiverC0577x50fd9e4a.f2244a = new WeakReference(this);
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, resultReceiverC0577x50fd9e4a);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1549a() {
        InterfaceC5059f interfaceC5059fM1542a = this.f2290e.m1542a();
        if (interfaceC5059fM1542a == null) {
            return;
        }
        ArrayList<C4579f0> arrayList = this.f2288c;
        for (C4579f0 c4579f0 : arrayList) {
            BinderC5066m binderC5066m = new BinderC5066m(c4579f0);
            this.f2289d.put(c4579f0, binderC5066m);
            c4579f0.f22554c = binderC5066m;
            try {
                ((C5057d) interfaceC5059fM1542a).m12528w(binderC5066m);
                c4579f0.m12019i(13, null, null);
            } catch (RemoteException e2) {
                Log.e("MediaControllerCompat", "Dead object in registerCallback.", e2);
            }
        }
        arrayList.clear();
    }

    /* JADX INFO: renamed from: b */
    public final void m1550b(C4579f0 c4579f0) {
        MediaController mediaController = this.f2286a;
        C5064k c5064k = c4579f0.f22552a;
        c5064k.getClass();
        mediaController.unregisterCallback(c5064k);
        synchronized (this.f2287b) {
            InterfaceC5059f interfaceC5059fM1542a = this.f2290e.m1542a();
            if (interfaceC5059fM1542a != null) {
                try {
                    BinderC5066m binderC5066m = (BinderC5066m) this.f2289d.remove(c4579f0);
                    if (binderC5066m != null) {
                        c4579f0.f22554c = null;
                        ((C5057d) interfaceC5059fM1542a).m12529x(binderC5066m);
                    }
                } catch (RemoteException e2) {
                    Log.e("MediaControllerCompat", "Dead object in unregisterCallback.", e2);
                }
            } else {
                this.f2288c.remove(c4579f0);
            }
        }
    }
}
