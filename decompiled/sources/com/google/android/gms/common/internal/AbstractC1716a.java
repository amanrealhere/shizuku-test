package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.C0673r0;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import p012ab.RunnableC0209u;
import p088d9.C3971a;
import p088d9.C3973c;
import p088d9.C3974d;
import p088d9.C3975e;
import p115e8.C4206c;
import p116e9.InterfaceC4211c;
import p116e9.InterfaceC4215g;
import p116e9.InterfaceC4216h;
import p143f9.C4682o;
import p172g9.AbstractC5113p;
import p172g9.AbstractC5116s;
import p172g9.BinderC5118u;
import p172g9.C5099c0;
import p172g9.C5100d;
import p172g9.C5105h;
import p172g9.C5115r;
import p172g9.C5120w;
import p172g9.C5121x;
import p172g9.C5122y;
import p172g9.C5123z;
import p172g9.HandlerC5117t;
import p172g9.InterfaceC5096b;
import p172g9.InterfaceC5102e;
import p172g9.ServiceConnectionC5119v;
import p259k9.C6338k;
import p419r9.AbstractC8924a;
import p504vm.C10762a;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1716a implements InterfaceC4211c {

    /* JADX INFO: renamed from: x */
    public static final C3973c[] f6827x = new C3973c[0];

    /* JADX INFO: renamed from: a */
    public volatile String f6828a;

    /* JADX INFO: renamed from: b */
    public C0673r0 f6829b;

    /* JADX INFO: renamed from: c */
    public final Context f6830c;

    /* JADX INFO: renamed from: d */
    public final C5099c0 f6831d;

    /* JADX INFO: renamed from: e */
    public final HandlerC5117t f6832e;

    /* JADX INFO: renamed from: f */
    public final Object f6833f;

    /* JADX INFO: renamed from: g */
    public final Object f6834g;

    /* JADX INFO: renamed from: h */
    public C5115r f6835h;

    /* JADX INFO: renamed from: i */
    public InterfaceC5096b f6836i;

    /* JADX INFO: renamed from: j */
    public IInterface f6837j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f6838k;

    /* JADX INFO: renamed from: l */
    public ServiceConnectionC5119v f6839l;

    /* JADX INFO: renamed from: m */
    public int f6840m;

    /* JADX INFO: renamed from: n */
    public final C5105h f6841n;

    /* JADX INFO: renamed from: o */
    public final C5105h f6842o;

    /* JADX INFO: renamed from: p */
    public final int f6843p;

    /* JADX INFO: renamed from: q */
    public final String f6844q;

    /* JADX INFO: renamed from: r */
    public volatile String f6845r;

    /* JADX INFO: renamed from: s */
    public C3971a f6846s;

    /* JADX INFO: renamed from: t */
    public boolean f6847t;

    /* JADX INFO: renamed from: u */
    public volatile C5122y f6848u;

    /* JADX INFO: renamed from: v */
    public final AtomicInteger f6849v;

    /* JADX INFO: renamed from: w */
    public final Set f6850w;

    public AbstractC1716a(Context context, Looper looper, int i11, C10762a c10762a, InterfaceC4215g interfaceC4215g, InterfaceC4216h interfaceC4216h) {
        synchronized (C5099c0.f23965g) {
            try {
                if (C5099c0.f23966h == null) {
                    C5099c0.f23966h = new C5099c0(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C5099c0 c5099c0 = C5099c0.f23966h;
        Object obj = C3974d.f20690c;
        AbstractC5116s.m12595e(interfaceC4215g);
        AbstractC5116s.m12595e(interfaceC4216h);
        C5105h c5105h = new C5105h(interfaceC4215g);
        C5105h c5105h2 = new C5105h(interfaceC4216h);
        String str = (String) c10762a.f42935c;
        this.f6828a = null;
        this.f6833f = new Object();
        this.f6834g = new Object();
        this.f6838k = new ArrayList();
        this.f6840m = 1;
        this.f6846s = null;
        this.f6847t = false;
        this.f6848u = null;
        this.f6849v = new AtomicInteger(0);
        AbstractC5116s.m12596f(context, "Context must not be null");
        this.f6830c = context;
        AbstractC5116s.m12596f(looper, "Looper must not be null");
        AbstractC5116s.m12596f(c5099c0, "Supervisor must not be null");
        this.f6831d = c5099c0;
        this.f6832e = new HandlerC5117t(this, looper);
        this.f6843p = i11;
        this.f6841n = c5105h;
        this.f6842o = c5105h2;
        this.f6844q = str;
        Set set = (Set) c10762a.f42937e;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.f6850w = set;
    }

    /* JADX INFO: renamed from: u */
    public static /* bridge */ /* synthetic */ boolean m3593u(AbstractC1716a abstractC1716a, int i11, int i12, IInterface iInterface) {
        synchronized (abstractC1716a.f6833f) {
            try {
                if (abstractC1716a.f6840m != i11) {
                    return false;
                }
                abstractC1716a.m3608v(i12, iInterface);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p116e9.InterfaceC4211c
    /* JADX INFO: renamed from: a */
    public final boolean mo3594a() {
        boolean z9;
        synchronized (this.f6833f) {
            z9 = this.f6840m == 4;
        }
        return z9;
    }

    @Override // p116e9.InterfaceC4211c
    /* JADX INFO: renamed from: b */
    public final Set mo3595b() {
        return mo2716m() ? this.f6850w : Collections.EMPTY_SET;
    }

    @Override // p116e9.InterfaceC4211c
    /* JADX INFO: renamed from: c */
    public final void mo3596c(String str) {
        this.f6828a = str;
        mo3600g();
    }

    @Override // p116e9.InterfaceC4211c
    /* JADX INFO: renamed from: d */
    public final boolean mo3597d() {
        boolean z9;
        synchronized (this.f6833f) {
            int i11 = this.f6840m;
            z9 = true;
            if (i11 != 2 && i11 != 3) {
                z9 = false;
            }
        }
        return z9;
    }

    @Override // p116e9.InterfaceC4211c
    /* JADX INFO: renamed from: e */
    public final void mo3598e() {
        if (!mo3594a() || this.f6829b == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
    }

    @Override // p116e9.InterfaceC4211c
    /* JADX INFO: renamed from: f */
    public final void mo3599f(InterfaceC5096b interfaceC5096b) {
        this.f6836i = interfaceC5096b;
        m3608v(2, null);
    }

    @Override // p116e9.InterfaceC4211c
    /* JADX INFO: renamed from: g */
    public final void mo3600g() {
        this.f6849v.incrementAndGet();
        synchronized (this.f6838k) {
            try {
                int size = this.f6838k.size();
                for (int i11 = 0; i11 < size; i11++) {
                    AbstractC5113p abstractC5113p = (AbstractC5113p) this.f6838k.get(i11);
                    synchronized (abstractC5113p) {
                        abstractC5113p.f24028a = null;
                    }
                }
                this.f6838k.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.f6834g) {
            this.f6835h = null;
        }
        m3608v(1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p116e9.InterfaceC4211c
    /* JADX INFO: renamed from: h */
    public final void mo3601h(InterfaceC5102e interfaceC5102e, Set set) {
        Bundle bundleMo2718p = mo2718p();
        String str = this.f6845r;
        int i11 = C3975e.f20692a;
        Scope[] scopeArr = C5100d.f23974V1;
        Bundle bundle = new Bundle();
        int i12 = this.f6843p;
        C3973c[] c3973cArr = C5100d.f23975h2;
        C5100d c5100d = new C5100d(6, i12, i11, null, null, scopeArr, bundle, null, c3973cArr, c3973cArr, true, 0, false, str);
        c5100d.f23986d = this.f6830c.getPackageName();
        c5100d.f23989s = bundleMo2718p;
        if (set != null) {
            c5100d.f23988f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (mo2716m()) {
            c5100d.f23976H = new Account("<<default account>>", "com.google");
            if (interfaceC5102e != 0) {
                c5100d.f23987e = ((AbstractC8924a) interfaceC5102e).f37125h;
            }
        }
        c5100d.f23977L = f6827x;
        c5100d.f23978M = mo3605o();
        if (this instanceof C6338k) {
            c5100d.f23981Y = true;
        }
        try {
            try {
                synchronized (this.f6834g) {
                    try {
                        C5115r c5115r = this.f6835h;
                        if (c5115r != null) {
                            c5115r.m12590m(new BinderC5118u(this, this.f6849v.get()), c5100d);
                        } else {
                            Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (RemoteException | RuntimeException e2) {
                Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
                int i13 = this.f6849v.get();
                C5120w c5120w = new C5120w(this, 8, null, null);
                HandlerC5117t handlerC5117t = this.f6832e;
                handlerC5117t.sendMessage(handlerC5117t.obtainMessage(1, i13, -1, c5120w));
            }
        } catch (DeadObjectException e11) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e11);
            int i14 = this.f6849v.get();
            HandlerC5117t handlerC5117t2 = this.f6832e;
            handlerC5117t2.sendMessage(handlerC5117t2.obtainMessage(6, i14, 3));
        } catch (SecurityException e12) {
            throw e12;
        }
    }

    @Override // p116e9.InterfaceC4211c
    /* JADX INFO: renamed from: j */
    public final C3973c[] mo3602j() {
        C5122y c5122y = this.f6848u;
        if (c5122y == null) {
            return null;
        }
        return c5122y.f24047b;
    }

    @Override // p116e9.InterfaceC4211c
    /* JADX INFO: renamed from: k */
    public final String mo3603k() {
        return this.f6828a;
    }

    @Override // p116e9.InterfaceC4211c
    /* JADX INFO: renamed from: l */
    public final void mo3604l(C4206c c4206c) {
        ((C4682o) c4206c.f21320b).f22912s.f22884m.post(new RunnableC0209u(10, c4206c));
    }

    @Override // p116e9.InterfaceC4211c
    /* JADX INFO: renamed from: m */
    public boolean mo2716m() {
        return false;
    }

    /* JADX INFO: renamed from: n */
    public abstract IInterface mo2717n(IBinder iBinder);

    /* JADX INFO: renamed from: o */
    public C3973c[] mo3605o() {
        return f6827x;
    }

    /* JADX INFO: renamed from: p */
    public Bundle mo2718p() {
        return new Bundle();
    }

    /* JADX INFO: renamed from: q */
    public final IInterface m3606q() {
        IInterface iInterface;
        synchronized (this.f6833f) {
            try {
                if (this.f6840m == 5) {
                    throw new DeadObjectException();
                }
                if (!mo3594a()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                iInterface = this.f6837j;
                AbstractC5116s.m12596f(iInterface, "Client is connected but service is null");
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iInterface;
    }

    /* JADX INFO: renamed from: r */
    public abstract String mo2719r();

    /* JADX INFO: renamed from: s */
    public abstract String mo2720s();

    /* JADX INFO: renamed from: t */
    public boolean mo3607t() {
        return mo2715i() >= 211700000;
    }

    /* JADX INFO: renamed from: v */
    public final void m3608v(int i11, IInterface iInterface) {
        C0673r0 c0673r0;
        if ((i11 == 4) != (iInterface != null)) {
            throw new IllegalArgumentException();
        }
        synchronized (this.f6833f) {
            try {
                this.f6840m = i11;
                this.f6837j = iInterface;
                if (i11 == 1) {
                    ServiceConnectionC5119v serviceConnectionC5119v = this.f6839l;
                    if (serviceConnectionC5119v != null) {
                        C5099c0 c5099c0 = this.f6831d;
                        String str = this.f6829b.f3279a;
                        AbstractC5116s.m12595e(str);
                        this.f6829b.getClass();
                        if (this.f6844q == null) {
                            this.f6830c.getClass();
                        }
                        c5099c0.m12577a(str, serviceConnectionC5119v, this.f6829b.f3280b);
                        this.f6839l = null;
                    }
                } else if (i11 == 2 || i11 == 3) {
                    ServiceConnectionC5119v serviceConnectionC5119v2 = this.f6839l;
                    if (serviceConnectionC5119v2 != null && (c0673r0 = this.f6829b) != null) {
                        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + c0673r0.f3279a + " on com.google.android.gms");
                        C5099c0 c5099c1 = this.f6831d;
                        String str2 = this.f6829b.f3279a;
                        AbstractC5116s.m12595e(str2);
                        this.f6829b.getClass();
                        if (this.f6844q == null) {
                            this.f6830c.getClass();
                        }
                        c5099c1.m12577a(str2, serviceConnectionC5119v2, this.f6829b.f3280b);
                        this.f6849v.incrementAndGet();
                    }
                    ServiceConnectionC5119v serviceConnectionC5119v3 = new ServiceConnectionC5119v(this, this.f6849v.get());
                    this.f6839l = serviceConnectionC5119v3;
                    String strMo2720s = mo2720s();
                    boolean zMo3607t = mo3607t();
                    this.f6829b = new C0673r0(strMo2720s, zMo3607t);
                    if (zMo3607t && mo2715i() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f6829b.f3279a)));
                    }
                    C5099c0 c5099c2 = this.f6831d;
                    String str3 = this.f6829b.f3279a;
                    AbstractC5116s.m12595e(str3);
                    this.f6829b.getClass();
                    String name = this.f6844q;
                    if (name == null) {
                        name = this.f6830c.getClass().getName();
                    }
                    if (!c5099c2.m12578b(new C5123z(str3, this.f6829b.f3280b), serviceConnectionC5119v3, name)) {
                        Log.w("GmsClient", "unable to connect to service: " + this.f6829b.f3279a + " on com.google.android.gms");
                        int i12 = this.f6849v.get();
                        C5121x c5121x = new C5121x(this, 16);
                        HandlerC5117t handlerC5117t = this.f6832e;
                        handlerC5117t.sendMessage(handlerC5117t.obtainMessage(7, i12, -1, c5121x));
                    }
                } else if (i11 == 4) {
                    AbstractC5116s.m12595e(iInterface);
                    System.currentTimeMillis();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
