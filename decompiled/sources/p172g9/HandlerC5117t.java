package p172g9;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.AbstractC1716a;
import p088d9.C3971a;
import p116e9.InterfaceC4215g;
import p419r9.HandlerC8928e;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: g9.t */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC5117t extends HandlerC8928e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC1716a f24038a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC5117t(AbstractC1716a abstractC1716a, Looper looper) {
        super(looper, 1);
        this.f24038a = abstractC1716a;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        if (this.f24038a.f6849v.get() != message.arg1) {
            int i11 = message.what;
            if (i11 == 2 || i11 == 1 || i11 == 7) {
                AbstractC5113p abstractC5113p = (AbstractC5113p) message.obj;
                abstractC5113p.getClass();
                abstractC5113p.m12589c();
                return;
            }
            return;
        }
        int i12 = message.what;
        if ((i12 == 1 || i12 == 7 || i12 == 4 || i12 == 5) && !this.f24038a.mo3597d()) {
            AbstractC5113p abstractC5113p2 = (AbstractC5113p) message.obj;
            abstractC5113p2.getClass();
            abstractC5113p2.m12589c();
            return;
        }
        int i13 = message.what;
        if (i13 == 4) {
            AbstractC1716a abstractC1716a = this.f24038a;
            abstractC1716a.f6846s = new C3971a(message.arg2);
            if (!abstractC1716a.f6847t && !TextUtils.isEmpty(abstractC1716a.mo2719r()) && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName(abstractC1716a.mo2719r());
                    AbstractC1716a abstractC1716a2 = this.f24038a;
                    if (!abstractC1716a2.f6847t) {
                        abstractC1716a2.m3608v(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            AbstractC1716a abstractC1716a3 = this.f24038a;
            C3971a c3971a = abstractC1716a3.f6846s;
            if (c3971a == null) {
                c3971a = new C3971a(8);
            }
            abstractC1716a3.f6836i.mo11359a(c3971a);
            System.currentTimeMillis();
            return;
        }
        if (i13 == 5) {
            AbstractC1716a abstractC1716a4 = this.f24038a;
            C3971a c3971a2 = abstractC1716a4.f6846s;
            if (c3971a2 == null) {
                c3971a2 = new C3971a(8);
            }
            abstractC1716a4.f6836i.mo11359a(c3971a2);
            System.currentTimeMillis();
            return;
        }
        if (i13 == 3) {
            Object obj = message.obj;
            this.f24038a.f6836i.mo11359a(new C3971a(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null));
            System.currentTimeMillis();
            return;
        }
        if (i13 == 6) {
            this.f24038a.m3608v(5, null);
            C5105h c5105h = this.f24038a.f6841n;
            if (c5105h != null) {
                ((InterfaceC4215g) c5105h.f24004a).mo11683w(message.arg2);
            }
            System.currentTimeMillis();
            AbstractC1716a.m3593u(this.f24038a, 5, 1, null);
            return;
        }
        if (i13 == 2 && !this.f24038a.mo3594a()) {
            AbstractC5113p abstractC5113p3 = (AbstractC5113p) message.obj;
            abstractC5113p3.getClass();
            abstractC5113p3.m12589c();
            return;
        }
        int i14 = message.what;
        if (i14 != 2 && i14 != 1 && i14 != 7) {
            Log.wtf("GmsClient", AbstractC8471a.m17545f(i14, "Don't know how to handle message: "), new Exception());
            return;
        }
        AbstractC5113p abstractC5113p4 = (AbstractC5113p) message.obj;
        synchronized (abstractC5113p4) {
            try {
                bool = abstractC5113p4.f24028a;
                if (abstractC5113p4.f24029b) {
                    Log.w("GmsClient", "Callback proxy " + abstractC5113p4.toString() + " being reused. This is not safe.");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (bool != null) {
            AbstractC1716a abstractC1716a5 = abstractC5113p4.f24033f;
            int i15 = abstractC5113p4.f24031d;
            if (i15 != 0) {
                abstractC1716a5.m3608v(1, null);
                Bundle bundle = abstractC5113p4.f24032e;
                abstractC5113p4.mo12587a(new C3971a(i15, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
            } else if (!abstractC5113p4.mo12588b()) {
                abstractC1716a5.m3608v(1, null);
                abstractC5113p4.mo12587a(new C3971a(8, null));
            }
        }
        synchronized (abstractC5113p4) {
            abstractC5113p4.f24029b = true;
        }
        abstractC5113p4.m12589c();
    }
}
