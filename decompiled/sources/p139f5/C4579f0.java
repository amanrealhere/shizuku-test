package p139f5;

import ac.AbstractC0220f;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import androidx.media3.session.legacy.MediaMetadataCompat;
import androidx.media3.session.legacy.PlaybackStateCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p010a9.C0179d;
import p028b5.C1034m0;
import p084d5.AbstractC3927a;
import p084d5.C3928b;
import p168g5.BinderC5066m;
import p168g5.C5064k;
import p168g5.C5068o;
import p168g5.HandlerC5065l;

/* JADX INFO: renamed from: f5.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4579f0 implements IBinder.DeathRecipient {

    /* JADX INFO: renamed from: a */
    public final C5064k f22552a = new C5064k(this);

    /* JADX INFO: renamed from: b */
    public HandlerC5065l f22553b;

    /* JADX INFO: renamed from: c */
    public BinderC5066m f22554c;

    /* JADX INFO: renamed from: d */
    public final Handler f22555d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C4614x f22556e;

    public C4579f0(C4614x c4614x, Looper looper) {
        this.f22556e = c4614x;
        this.f22555d = new Handler(looper, new C3928b(2, this));
    }

    /* JADX INFO: renamed from: a */
    public final void m12011a(C5068o c5068o) {
        C4614x c4614x = this.f22556e;
        C4581g0 c4581g0 = c4614x.f22761l;
        c4614x.f22761l = new C4581g0(c5068o, (PlaybackStateCompat) c4581g0.f22562d, (MediaMetadataCompat) c4581g0.f22563e, (List) c4581g0.f22564f, (CharSequence) c4581g0.f22565s, c4581g0.f22559a, c4581g0.f22560b, (Bundle) c4581g0.f22558H);
        m12021k();
    }

    /* JADX INFO: renamed from: b */
    public final void m12012b(boolean z9) {
        C4604s c4604s = this.f22556e.f22764o;
        c4604s.getClass();
        AbstractC3927a.m11354e(Looper.myLooper() == c4604s.f22676d.getLooper());
        InterfaceC4600q interfaceC4600q = c4604s.f22675c;
        new Bundle().putBoolean("androidx.media3.session.ARGUMENT_CAPTIONING_ENABLED", z9);
        new C4607t0(Bundle.EMPTY, "androidx.media3.session.SESSION_COMMAND_ON_CAPTIONING_ENABLED_CHANGED");
        interfaceC4600q.getClass();
        InterfaceC4600q.m12050a();
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        m12019i(8, null, null);
    }

    /* JADX INFO: renamed from: c */
    public final void m12013c(Bundle bundle) {
        C4614x c4614x = this.f22556e;
        C0179d c0179d = c4614x.f22762m;
        c4614x.f22762m = new C0179d((C4599p0) c0179d.f523b, (C4609u0) c0179d.f524c, (C1034m0) c0179d.f525d, (AbstractC0220f) c0179d.f526e, bundle, (C4611v0) null);
        C4604s c4604s = c4614x.f22764o;
        c4604s.getClass();
        AbstractC3927a.m11354e(Looper.myLooper() == c4604s.f22676d.getLooper());
        InterfaceC4600q interfaceC4600q = c4604s.f22675c;
        C4604s c4604s2 = c4614x.f22764o;
        interfaceC4600q.getClass();
    }

    /* JADX INFO: renamed from: d */
    public final void m12014d(MediaMetadataCompat mediaMetadataCompat) {
        C4614x c4614x = this.f22556e;
        C4581g0 c4581g0 = c4614x.f22761l;
        c4614x.f22761l = new C4581g0((C5068o) c4581g0.f22561c, (PlaybackStateCompat) c4581g0.f22562d, mediaMetadataCompat, (List) c4581g0.f22564f, (CharSequence) c4581g0.f22565s, c4581g0.f22559a, c4581g0.f22560b, (Bundle) c4581g0.f22558H);
        m12021k();
    }

    /* JADX INFO: renamed from: e */
    public final void m12015e(PlaybackStateCompat playbackStateCompat) {
        C4614x c4614x = this.f22556e;
        C4581g0 c4581g0 = c4614x.f22761l;
        c4614x.f22761l = new C4581g0((C5068o) c4581g0.f22561c, C4614x.m12072g(playbackStateCompat), (MediaMetadataCompat) c4581g0.f22563e, (List) c4581g0.f22564f, (CharSequence) c4581g0.f22565s, c4581g0.f22559a, c4581g0.f22560b, (Bundle) c4581g0.f22558H);
        m12021k();
    }

    /* JADX INFO: renamed from: f */
    public final void m12016f(List list) {
        List list2;
        C4614x c4614x = this.f22556e;
        C4581g0 c4581g0 = c4614x.f22761l;
        if (list == null) {
            list2 = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj != null) {
                    arrayList.add(obj);
                }
            }
            list2 = arrayList;
        }
        c4614x.f22761l = new C4581g0((C5068o) c4581g0.f22561c, (PlaybackStateCompat) c4581g0.f22562d, (MediaMetadataCompat) c4581g0.f22563e, list2, (CharSequence) c4581g0.f22565s, c4581g0.f22559a, c4581g0.f22560b, (Bundle) c4581g0.f22558H);
        m12021k();
    }

    /* JADX INFO: renamed from: g */
    public final void m12017g(CharSequence charSequence) {
        C4614x c4614x = this.f22556e;
        C4581g0 c4581g0 = c4614x.f22761l;
        c4614x.f22761l = new C4581g0((C5068o) c4581g0.f22561c, (PlaybackStateCompat) c4581g0.f22562d, (MediaMetadataCompat) c4581g0.f22563e, (List) c4581g0.f22564f, charSequence, c4581g0.f22559a, c4581g0.f22560b, (Bundle) c4581g0.f22558H);
        m12021k();
    }

    /* JADX INFO: renamed from: h */
    public final void m12018h(String str, Bundle bundle) {
        if (str == null) {
            return;
        }
        C4604s c4604s = this.f22556e.f22764o;
        c4604s.getClass();
        AbstractC3927a.m11354e(Looper.myLooper() == c4604s.f22676d.getLooper());
        InterfaceC4600q interfaceC4600q = c4604s.f22675c;
        new C4607t0(Bundle.EMPTY, str);
        interfaceC4600q.getClass();
        InterfaceC4600q.m12050a();
    }

    /* JADX INFO: renamed from: i */
    public final void m12019i(int i11, Object obj, Bundle bundle) {
        HandlerC5065l handlerC5065l = this.f22553b;
        if (handlerC5065l != null) {
            Message messageObtainMessage = handlerC5065l.obtainMessage(i11, obj);
            if (bundle != null) {
                messageObtainMessage.setData(bundle);
            }
            messageObtainMessage.sendToTarget();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m12020j(Handler handler) {
        if (handler != null) {
            HandlerC5065l handlerC5065l = new HandlerC5065l(this, handler.getLooper());
            this.f22553b = handlerC5065l;
            handlerC5065l.f23801a = true;
        } else {
            HandlerC5065l handlerC5065l2 = this.f22553b;
            if (handlerC5065l2 != null) {
                handlerC5065l2.f23801a = false;
                handlerC5065l2.removeCallbacksAndMessages(null);
                this.f22553b = null;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m12021k() {
        Handler handler = this.f22555d;
        if (handler.hasMessages(1)) {
            return;
        }
        handler.sendEmptyMessageDelayed(1, 500L);
    }
}
