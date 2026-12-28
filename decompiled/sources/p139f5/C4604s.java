package p139f5;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.HashSet;
import p004a3.AbstractC0073a;
import p028b5.AbstractC1013d0;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;
import p457t9.C9781v;

/* JADX INFO: renamed from: f5.s */
/* JADX INFO: loaded from: classes.dex */
public final class C4604s {

    /* JADX INFO: renamed from: a */
    public boolean f22673a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4602r f22674b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4600q f22675c;

    /* JADX INFO: renamed from: d */
    public final Handler f22676d;

    /* JADX INFO: renamed from: e */
    public final long f22677e;

    /* JADX INFO: renamed from: f */
    public boolean f22678f;

    /* JADX INFO: renamed from: g */
    public final C4567a0 f22679g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC4602r f22680h;

    public C4604s(Context context, C4619z0 c4619z0, InterfaceC4600q interfaceC4600q, Looper looper, C4567a0 c4567a0, C9781v c9781v) {
        InterfaceC4602r c4610v;
        Bundle bundle = Bundle.EMPTY;
        AbstractC3927a.m11353d(c4619z0, "token must not be null");
        StringBuilder sb2 = new StringBuilder("Init ");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" [AndroidXMedia3/1.5.1] [");
        String strM167s = AbstractC0073a.m167s(sb2, AbstractC3933g.f20531b, "]");
        synchronized (AbstractC3927a.f20516a) {
            Log.i("MediaController", AbstractC3927a.m11350a(strM167s, null));
        }
        this.f22677e = -9223372036854775807L;
        this.f22675c = interfaceC4600q;
        this.f22676d = new Handler(looper);
        this.f22679g = c4567a0;
        if (c4619z0.f22775a.mo12004e()) {
            c9781v.getClass();
            c4610v = new C4614x(context, this, c4619z0, looper);
        } else {
            c4610v = new C4610v(context, this, c4619z0, looper);
        }
        this.f22680h = c4610v;
        this.f22674b = c4610v;
        c4610v.mo12066c();
    }

    /* JADX INFO: renamed from: a */
    public final void m12055a() {
        AbstractC3927a.m11354e(Looper.myLooper() == this.f22676d.getLooper());
        AbstractC3927a.m11354e(!this.f22678f);
        this.f22678f = true;
        C4567a0 c4567a0 = this.f22679g;
        c4567a0.f22473c = true;
        C4604s c4604s = c4567a0.f22472b;
        if (c4604s != null) {
            c4567a0.set(c4604s);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m12056b() {
        String str;
        if (!(Looper.myLooper() == this.f22676d.getLooper())) {
            throw new IllegalStateException("MediaController method is called from a wrong thread. See javadoc of MediaController for details.");
        }
        if (this.f22673a) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("Release ");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" [AndroidXMedia3/1.5.1] [");
        sb2.append(AbstractC3933g.f20531b);
        sb2.append("] [");
        HashSet hashSet = AbstractC1013d0.f4326a;
        synchronized (AbstractC1013d0.class) {
            str = AbstractC1013d0.f4327b;
        }
        String strM167s = AbstractC0073a.m167s(sb2, str, "]");
        synchronized (AbstractC3927a.f20516a) {
            Log.i("MediaController", AbstractC3927a.m11350a(strM167s, null));
        }
        this.f22673a = true;
        this.f22676d.removeCallbacksAndMessages(null);
        try {
            this.f22674b.release();
        } catch (Exception e2) {
            synchronized (AbstractC3927a.f20516a) {
                Log.d("MediaController", AbstractC3927a.m11350a("Exception while releasing impl", e2));
            }
        }
        if (this.f22678f) {
            AbstractC3927a.m11354e(Looper.myLooper() == this.f22676d.getLooper());
            this.f22675c.getClass();
        } else {
            this.f22678f = true;
            C4567a0 c4567a0 = this.f22679g;
            c4567a0.getClass();
            c4567a0.setException(new SecurityException("Session rejected the connection request."));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m12057c(Runnable runnable) {
        AbstractC3933g.m11369d(this.f22676d, runnable);
    }
}
