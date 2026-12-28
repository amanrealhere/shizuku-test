package p143f9;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.fragment.app.C0468m0;
import as.C0771c;
import ba.C1085a;
import ca.C1610h;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC1716a;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import p004a3.C0076d;
import p005a4.RunnableC0090b;
import p010a9.C0179d;
import p011aa.C0185a;
import p011aa.C0186b;
import p012ab.RunnableC0209u;
import p042c2.C1422d1;
import p084d5.C3929c;
import p088d9.C3971a;
import p088d9.C3973c;
import p088d9.C3974d;
import p115e8.C4206c;
import p116e9.AbstractC4214f;
import p116e9.InterfaceC4211c;
import p116e9.InterfaceC4215g;
import p116e9.InterfaceC4216h;
import p172g9.AbstractC5116s;
import p172g9.C5105h;
import p215i9.C5666c;
import p419r9.HandlerC8928e;
import p504vm.C10762a;
import p600z.C12935e;
import p600z.C12937f;

/* JADX INFO: renamed from: f9.o */
/* JADX INFO: loaded from: classes.dex */
public final class C4682o implements InterfaceC4215g, InterfaceC4216h {

    /* JADX INFO: renamed from: h */
    public final InterfaceC4211c f22901h;

    /* JADX INFO: renamed from: i */
    public final C4669b f22902i;

    /* JADX INFO: renamed from: j */
    public final C4679l f22903j;

    /* JADX INFO: renamed from: m */
    public final int f22906m;

    /* JADX INFO: renamed from: n */
    public final BinderC4692y f22907n;

    /* JADX INFO: renamed from: o */
    public boolean f22908o;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C4671d f22912s;

    /* JADX INFO: renamed from: g */
    public final LinkedList f22900g = new LinkedList();

    /* JADX INFO: renamed from: k */
    public final HashSet f22904k = new HashSet();

    /* JADX INFO: renamed from: l */
    public final HashMap f22905l = new HashMap();

    /* JADX INFO: renamed from: p */
    public final ArrayList f22909p = new ArrayList();

    /* JADX INFO: renamed from: q */
    public C3971a f22910q = null;

    /* JADX INFO: renamed from: r */
    public int f22911r = 0;

    public C4682o(C4671d c4671d, AbstractC4214f abstractC4214f) {
        this.f22912s = c4671d;
        Looper looper = c4671d.f22884m.getLooper();
        C0076d c0076dM11680a = abstractC4214f.m11680a();
        C10762a c10762a = new C10762a((C12937f) c0076dM11680a.f178b, (String) c0076dM11680a.f179c, (String) c0076dM11680a.f180d);
        C0186b c0186b = (C0186b) abstractC4214f.f21332c.f202b;
        AbstractC5116s.m12595e(c0186b);
        InterfaceC4211c interfaceC4211cM456a = c0186b.m456a(abstractC4214f.f21330a, looper, c10762a, abstractC4214f.f21333d, this, this);
        String str = abstractC4214f.f21331b;
        if (str != null && (interfaceC4211cM456a instanceof AbstractC1716a)) {
            ((AbstractC1716a) interfaceC4211cM456a).f6845r = str;
        }
        if (str != null && (interfaceC4211cM456a instanceof AbstractServiceConnectionC4676i)) {
            AbstractC2834b.m8509z(interfaceC4211cM456a);
            throw null;
        }
        this.f22901h = interfaceC4211cM456a;
        this.f22902i = abstractC4214f.f21334e;
        this.f22903j = new C4679l(0);
        this.f22906m = abstractC4214f.f21336g;
        if (!interfaceC4211cM456a.mo2716m()) {
            this.f22907n = null;
            return;
        }
        Context context = c4671d.f22876e;
        HandlerC8928e handlerC8928e = c4671d.f22884m;
        C0076d c0076dM11680a2 = abstractC4214f.m11680a();
        this.f22907n = new BinderC4692y(context, handlerC8928e, new C10762a((C12937f) c0076dM11680a2.f178b, (String) c0076dM11680a2.f179c, (String) c0076dM11680a2.f180d));
    }

    /* JADX INFO: renamed from: a */
    public final C3973c m12162a(C3973c[] c3973cArr) {
        if (c3973cArr == null || c3973cArr.length == 0) {
            return null;
        }
        C3973c[] c3973cArrMo3602j = this.f22901h.mo3602j();
        if (c3973cArrMo3602j == null) {
            c3973cArrMo3602j = new C3973c[0];
        }
        C12935e c12935e = new C12935e(c3973cArrMo3602j.length);
        for (C3973c c3973c : c3973cArrMo3602j) {
            c12935e.put(c3973c.f20687a, Long.valueOf(c3973c.m11405a()));
        }
        for (C3973c c3973c2 : c3973cArr) {
            Long l11 = (Long) c12935e.get(c3973c2.f20687a);
            if (l11 == null || l11.longValue() < c3973c2.m11405a()) {
                return c3973c2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m12163b(C3971a c3971a) {
        HashSet hashSet = this.f22904k;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
        } else {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (AbstractC5116s.m12598h(c3971a, C3971a.f20679e)) {
                this.f22901h.mo3598e();
            }
            throw null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m12164c(Status status) {
        AbstractC5116s.m12592b(this.f22912s.f22884m);
        m12165d(status, null, false);
    }

    /* JADX INFO: renamed from: d */
    public final void m12165d(Status status, Exception exc, boolean z9) {
        AbstractC5116s.m12592b(this.f22912s.f22884m);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f22900g.iterator();
        while (it.hasNext()) {
            AbstractC4686s abstractC4686s = (AbstractC4686s) it.next();
            if (!z9 || abstractC4686s.f22917a == 2) {
                if (status != null) {
                    abstractC4686s.mo12112c(status);
                } else {
                    abstractC4686s.mo12113d(exc);
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m12166e() {
        LinkedList linkedList = this.f22900g;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC4686s abstractC4686s = (AbstractC4686s) arrayList.get(i11);
            if (!this.f22901h.mo3594a()) {
                return;
            }
            if (m12170i(abstractC4686s)) {
                linkedList.remove(abstractC4686s);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m12167f() {
        InterfaceC4211c interfaceC4211c = this.f22901h;
        C4671d c4671d = this.f22912s;
        AbstractC5116s.m12592b(c4671d.f22884m);
        this.f22910q = null;
        m12163b(C3971a.f20679e);
        HandlerC8928e handlerC8928e = c4671d.f22884m;
        if (this.f22908o) {
            C4669b c4669b = this.f22902i;
            handlerC8928e.removeMessages(11, c4669b);
            handlerC8928e.removeMessages(9, c4669b);
            this.f22908o = false;
        }
        Iterator it = this.f22905l.values().iterator();
        while (it.hasNext()) {
            C4690w c4690w = (C4690w) it.next();
            if (m12162a((C3973c[]) c4690w.f22930a.f1982d) != null) {
                it.remove();
            } else {
                try {
                    C0468m0 c0468m0 = c4690w.f22930a;
                    ((C0179d) ((C1422d1) c0468m0.f1983e).f5703c).accept(interfaceC4211c, new C1610h());
                } catch (DeadObjectException unused) {
                    mo11683w(3);
                    interfaceC4211c.mo3596c("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException unused2) {
                    it.remove();
                }
            }
        }
        m12166e();
        m12169h();
    }

    /* JADX INFO: renamed from: g */
    public final void m12168g(int i11) {
        C4671d c4671d = this.f22912s;
        HandlerC8928e handlerC8928e = c4671d.f22884m;
        AbstractC5116s.m12592b(c4671d.f22884m);
        this.f22910q = null;
        this.f22908o = true;
        String strMo3603k = this.f22901h.mo3603k();
        C4679l c4679l = this.f22903j;
        c4679l.getClass();
        StringBuilder sb2 = new StringBuilder("The connection to Google Play services was lost");
        if (i11 == 1) {
            sb2.append(" due to service disconnection.");
        } else if (i11 == 3) {
            sb2.append(" due to dead object exception.");
        }
        if (strMo3603k != null) {
            sb2.append(" Last reason for disconnect: ");
            sb2.append(strMo3603k);
        }
        c4679l.m12143P(true, new Status(20, sb2.toString(), null, null));
        C4669b c4669b = this.f22902i;
        handlerC8928e.sendMessageDelayed(Message.obtain(handlerC8928e, 9, c4669b), 5000L);
        handlerC8928e.sendMessageDelayed(Message.obtain(handlerC8928e, 11, c4669b), 120000L);
        ((SparseIntArray) c4671d.f22878g.f22897b).clear();
        Iterator it = this.f22905l.values().iterator();
        while (it.hasNext()) {
            ((C4690w) it.next()).getClass();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m12169h() {
        C4671d c4671d = this.f22912s;
        HandlerC8928e handlerC8928e = c4671d.f22884m;
        C4669b c4669b = this.f22902i;
        handlerC8928e.removeMessages(12, c4669b);
        handlerC8928e.sendMessageDelayed(handlerC8928e.obtainMessage(12, c4669b), c4671d.f22872a);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m12170i(AbstractC4686s abstractC4686s) {
        if (abstractC4686s == null) {
            C4679l c4679l = this.f22903j;
            InterfaceC4211c interfaceC4211c = this.f22901h;
            abstractC4686s.mo12115f(c4679l, interfaceC4211c.mo2716m());
            try {
                abstractC4686s.mo12114e(this);
                return true;
            } catch (DeadObjectException unused) {
                mo11683w(1);
                interfaceC4211c.mo3596c("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        C3973c c3973cM12162a = m12162a(abstractC4686s.mo12111b(this));
        if (c3973cM12162a == null) {
            C4679l c4679l2 = this.f22903j;
            InterfaceC4211c interfaceC4211c2 = this.f22901h;
            abstractC4686s.mo12115f(c4679l2, interfaceC4211c2.mo2716m());
            try {
                abstractC4686s.mo12114e(this);
                return true;
            } catch (DeadObjectException unused2) {
                mo11683w(1);
                interfaceC4211c2.mo3596c("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        Log.w("GoogleApiManager", this.f22901h.getClass().getName() + " could not execute call because it requires feature (" + c3973cM12162a.f20687a + ArcCommonLog.TAG_COMMA + c3973cM12162a.m11405a() + ").");
        if (!this.f22912s.f22885n || !abstractC4686s.mo12110a(this)) {
            abstractC4686s.mo12113d(new C0771c(c3973cM12162a));
            return true;
        }
        C4683p c4683p = new C4683p(this.f22902i, c3973cM12162a);
        int iIndexOf = this.f22909p.indexOf(c4683p);
        if (iIndexOf >= 0) {
            C4683p c4683p2 = (C4683p) this.f22909p.get(iIndexOf);
            this.f22912s.f22884m.removeMessages(15, c4683p2);
            HandlerC8928e handlerC8928e = this.f22912s.f22884m;
            handlerC8928e.sendMessageDelayed(Message.obtain(handlerC8928e, 15, c4683p2), 5000L);
            return false;
        }
        this.f22909p.add(c4683p);
        HandlerC8928e handlerC8928e2 = this.f22912s.f22884m;
        handlerC8928e2.sendMessageDelayed(Message.obtain(handlerC8928e2, 15, c4683p), 5000L);
        HandlerC8928e handlerC8928e3 = this.f22912s.f22884m;
        handlerC8928e3.sendMessageDelayed(Message.obtain(handlerC8928e3, 16, c4683p), 120000L);
        C3971a c3971a = new C3971a(2, null);
        if (m12171j(c3971a)) {
            return false;
        }
        this.f22912s.m12120b(c3971a, this.f22906m);
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m12171j(C3971a c3971a) {
        synchronized (C4671d.f22870q) {
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final void m12172k() {
        C4671d c4671d = this.f22912s;
        AbstractC5116s.m12592b(c4671d.f22884m);
        InterfaceC4211c interfaceC4211c = this.f22901h;
        if (interfaceC4211c.mo3594a() || interfaceC4211c.mo3597d()) {
            return;
        }
        try {
            C4679l c4679l = c4671d.f22878g;
            Context context = c4671d.f22876e;
            SparseIntArray sparseIntArray = (SparseIntArray) c4679l.f22897b;
            AbstractC5116s.m12595e(context);
            int iMo2715i = interfaceC4211c.mo2715i();
            int iM11413c = ((SparseIntArray) c4679l.f22897b).get(iMo2715i, -1);
            if (iM11413c == -1) {
                iM11413c = 0;
                int i11 = 0;
                while (true) {
                    if (i11 >= sparseIntArray.size()) {
                        iM11413c = -1;
                        break;
                    }
                    int iKeyAt = sparseIntArray.keyAt(i11);
                    if (iKeyAt > iMo2715i && sparseIntArray.get(iKeyAt) == 0) {
                        break;
                    } else {
                        i11++;
                    }
                }
                if (iM11413c == -1) {
                    iM11413c = ((C3974d) c4679l.f22898c).m11413c(context, iMo2715i);
                }
                sparseIntArray.put(iMo2715i, iM11413c);
            }
            if (iM11413c != 0) {
                C3971a c3971a = new C3971a(iM11413c, null);
                Log.w("GoogleApiManager", "The service for " + interfaceC4211c.getClass().getName() + " is not available: " + c3971a.toString());
                m12174n(c3971a, null);
                return;
            }
            C3929c c3929c = new C3929c();
            c3929c.f20524f = c4671d;
            c3929c.f20522d = null;
            c3929c.f20523e = null;
            c3929c.f20519a = false;
            c3929c.f20520b = interfaceC4211c;
            c3929c.f20521c = this.f22902i;
            if (interfaceC4211c.mo2716m()) {
                BinderC4692y binderC4692y = this.f22907n;
                AbstractC5116s.m12595e(binderC4692y);
                Handler handler = binderC4692y.f22935j;
                C10762a c10762a = binderC4692y.f22938m;
                C1085a c1085a = binderC4692y.f22939n;
                if (c1085a != null) {
                    c1085a.mo3600g();
                }
                c10762a.f42939s = Integer.valueOf(System.identityHashCode(binderC4692y));
                binderC4692y.f22939n = (C1085a) binderC4692y.f22936k.m456a(binderC4692y.f22934i, handler.getLooper(), c10762a, (C0185a) c10762a.f42938f, binderC4692y, binderC4692y);
                binderC4692y.f22940o = c3929c;
                Set set = binderC4692y.f22937l;
                if (set == null || set.isEmpty()) {
                    handler.post(new RunnableC0209u(11, binderC4692y));
                } else {
                    C1085a c1085a2 = binderC4692y.f22939n;
                    c1085a2.getClass();
                    c1085a2.mo3599f(new C5105h(c1085a2));
                }
            }
            try {
                interfaceC4211c.mo3599f(c3929c);
            } catch (SecurityException e2) {
                m12174n(new C3971a(10), e2);
            }
        } catch (IllegalStateException e11) {
            m12174n(new C3971a(10), e11);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m12173l(AbstractC4686s abstractC4686s) {
        AbstractC5116s.m12592b(this.f22912s.f22884m);
        boolean zMo3594a = this.f22901h.mo3594a();
        LinkedList linkedList = this.f22900g;
        if (zMo3594a) {
            if (m12170i(abstractC4686s)) {
                m12169h();
                return;
            } else {
                linkedList.add(abstractC4686s);
                return;
            }
        }
        linkedList.add(abstractC4686s);
        C3971a c3971a = this.f22910q;
        if (c3971a == null || c3971a.f20681b == 0 || c3971a.f20682c == null) {
            m12172k();
        } else {
            m12174n(c3971a, null);
        }
    }

    @Override // p116e9.InterfaceC4216h
    /* JADX INFO: renamed from: m */
    public final void mo11685m(C3971a c3971a) {
        m12174n(c3971a, null);
    }

    /* JADX INFO: renamed from: n */
    public final void m12174n(C3971a c3971a, RuntimeException runtimeException) {
        C1085a c1085a;
        AbstractC5116s.m12592b(this.f22912s.f22884m);
        BinderC4692y binderC4692y = this.f22907n;
        if (binderC4692y != null && (c1085a = binderC4692y.f22939n) != null) {
            c1085a.mo3600g();
        }
        AbstractC5116s.m12592b(this.f22912s.f22884m);
        this.f22910q = null;
        ((SparseIntArray) this.f22912s.f22878g.f22897b).clear();
        m12163b(c3971a);
        if ((this.f22901h instanceof C5666c) && c3971a.f20681b != 24) {
            C4671d c4671d = this.f22912s;
            c4671d.f22873b = true;
            HandlerC8928e handlerC8928e = c4671d.f22884m;
            handlerC8928e.sendMessageDelayed(handlerC8928e.obtainMessage(19), 300000L);
        }
        if (c3971a.f20681b == 4) {
            m12164c(C4671d.f22869p);
            return;
        }
        if (this.f22900g.isEmpty()) {
            this.f22910q = c3971a;
            return;
        }
        if (runtimeException != null) {
            AbstractC5116s.m12592b(this.f22912s.f22884m);
            m12165d(null, runtimeException, false);
            return;
        }
        if (!this.f22912s.f22885n) {
            m12164c(C4671d.m12117c(this.f22902i, c3971a));
            return;
        }
        m12165d(C4671d.m12117c(this.f22902i, c3971a), null, true);
        if (this.f22900g.isEmpty() || m12171j(c3971a) || this.f22912s.m12120b(c3971a, this.f22906m)) {
            return;
        }
        if (c3971a.f20681b == 18) {
            this.f22908o = true;
        }
        if (!this.f22908o) {
            m12164c(C4671d.m12117c(this.f22902i, c3971a));
            return;
        }
        C4671d c4671d2 = this.f22912s;
        C4669b c4669b = this.f22902i;
        HandlerC8928e handlerC8928e2 = c4671d2.f22884m;
        handlerC8928e2.sendMessageDelayed(Message.obtain(handlerC8928e2, 9, c4669b), 5000L);
    }

    /* JADX INFO: renamed from: o */
    public final void m12175o(C3971a c3971a) {
        AbstractC5116s.m12592b(this.f22912s.f22884m);
        InterfaceC4211c interfaceC4211c = this.f22901h;
        interfaceC4211c.mo3596c("onSignInFailed for " + interfaceC4211c.getClass().getName() + " with " + String.valueOf(c3971a));
        m12174n(c3971a, null);
    }

    /* JADX INFO: renamed from: p */
    public final void m12176p() {
        AbstractC5116s.m12592b(this.f22912s.f22884m);
        Status status = C4671d.f22868o;
        m12164c(status);
        this.f22903j.m12143P(false, status);
        for (C4674g c4674g : (C4674g[]) this.f22905l.keySet().toArray(new C4674g[0])) {
            m12173l(new C4693z(c4674g, new C1610h()));
        }
        m12163b(new C3971a(4));
        InterfaceC4211c interfaceC4211c = this.f22901h;
        if (interfaceC4211c.mo3594a()) {
            interfaceC4211c.mo3604l(new C4206c(8, this));
        }
    }

    @Override // p116e9.InterfaceC4215g
    /* JADX INFO: renamed from: w */
    public final void mo11683w(int i11) {
        Looper looperMyLooper = Looper.myLooper();
        HandlerC8928e handlerC8928e = this.f22912s.f22884m;
        if (looperMyLooper == handlerC8928e.getLooper()) {
            m12168g(i11);
        } else {
            handlerC8928e.post(new RunnableC0090b(i11, 1, this));
        }
    }

    @Override // p116e9.InterfaceC4215g
    /* JADX INFO: renamed from: x */
    public final void mo11684x() {
        Looper looperMyLooper = Looper.myLooper();
        HandlerC8928e handlerC8928e = this.f22912s.f22884m;
        if (looperMyLooper == handlerC8928e.getLooper()) {
            m12167f();
        } else {
            handlerC8928e.post(new RunnableC0209u(9, this));
        }
    }
}
