package p139f5;

import ac.AbstractC0220f;
import ac.C0218d;
import ac.C0231q;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.Process;
import android.os.RemoteException;
import android.util.SparseBooleanArray;
import com.google.common.util.concurrent.C1740o;
import com.google.common.util.concurrent.EnumC1736k;
import com.google.common.util.concurrent.ListenableFuture;
import com.samsung.android.sdk.scs.p071ai.language.service.C3026e;
import java.util.List;
import java.util.Objects;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import p004a3.C0076d;
import p004a3.C0080h;
import p015ak.RunnableC0272g;
import p028b5.C1027j;
import p028b5.C1034m0;
import p039c.RunnableC1247i;
import p042c2.C1422d1;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;
import p084d5.C3929c;
import p084d5.C3930d;
import p112e5.C4193a;
import p474u9.AbstractC10155j0;
import p474u9.AbstractC10163j8;
import p600z.C12935e;
import p600z.C12937f;

/* JADX INFO: renamed from: f5.v */
/* JADX INFO: loaded from: classes.dex */
public final class C4610v implements InterfaceC4602r, InterfaceC4616y {

    /* JADX INFO: renamed from: a */
    public final C4604s f22694a;

    /* JADX INFO: renamed from: b */
    public final C1422d1 f22695b;

    /* JADX INFO: renamed from: c */
    public final BinderC4591l0 f22696c;

    /* JADX INFO: renamed from: d */
    public final Context f22697d;

    /* JADX INFO: renamed from: e */
    public final C4619z0 f22698e;

    /* JADX INFO: renamed from: f */
    public final Bundle f22699f;

    /* JADX INFO: renamed from: g */
    public final C3026e f22700g;

    /* JADX INFO: renamed from: h */
    public final C3929c f22701h;

    /* JADX INFO: renamed from: i */
    public final C0080h f22702i;

    /* JADX INFO: renamed from: j */
    public final C12937f f22703j;

    /* JADX INFO: renamed from: k */
    public C4619z0 f22704k;

    /* JADX INFO: renamed from: l */
    public ServiceConnectionC4573c0 f22705l;

    /* JADX INFO: renamed from: m */
    public boolean f22706m;

    /* JADX INFO: renamed from: n */
    public C4599p0 f22707n;

    /* JADX INFO: renamed from: o */
    public AbstractC0220f f22708o;

    /* JADX INFO: renamed from: p */
    public AbstractC0220f f22709p;

    /* JADX INFO: renamed from: q */
    public C0231q f22710q;

    /* JADX INFO: renamed from: r */
    public C4609u0 f22711r;

    /* JADX INFO: renamed from: s */
    public C1034m0 f22712s;

    /* JADX INFO: renamed from: t */
    public C1034m0 f22713t;

    /* JADX INFO: renamed from: u */
    public C1034m0 f22714u;

    /* JADX INFO: renamed from: v */
    public InterfaceC4584i f22715v;

    /* JADX INFO: renamed from: w */
    public C4599p0 f22716w;

    /* JADX INFO: renamed from: x */
    public C4595n0 f22717x;

    /* JADX INFO: renamed from: y */
    public final C4604s f22718y;

    public C4610v(Context context, C4604s c4604s, C4619z0 c4619z0, Looper looper) {
        Bundle bundle = Bundle.EMPTY;
        Bundle bundle2 = Bundle.EMPTY;
        this.f22707n = C4599p0.f22602F;
        int i11 = C3930d.f20525c;
        this.f22711r = C4609u0.f22691b;
        C0231q c0231q = C0231q.f701e;
        this.f22708o = c0231q;
        this.f22709p = c0231q;
        this.f22710q = c0231q;
        C1034m0 c1034m0 = C1034m0.f4608b;
        this.f22712s = c1034m0;
        this.f22713t = c1034m0;
        this.f22714u = m12062g(c1034m0, c1034m0);
        this.f22701h = new C3929c(looper, new C4193a(2));
        this.f22694a = c4604s;
        AbstractC3927a.m11353d(c4619z0, "token must not be null");
        this.f22697d = context;
        C1422d1 c1422d1 = new C1422d1();
        c1422d1.f5703c = new Object();
        c1422d1.f5704d = new C12935e(0);
        this.f22695b = c1422d1;
        this.f22696c = new BinderC4591l0(this);
        this.f22703j = new C12937f(null);
        this.f22698e = c4619z0;
        this.f22699f = bundle2;
        this.f22700g = new C3026e(1, this);
        this.f22705l = c4619z0.f22775a.getType() != 0 ? new ServiceConnectionC4573c0(this, bundle2) : null;
        this.f22702i = new C0080h(this, looper);
        this.f22718y = c4604s;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
    /* JADX INFO: renamed from: g */
    public static C1034m0 m12062g(C1034m0 c1034m0, C1034m0 c1034m1) {
        C1034m0 c1034m2;
        if (c1034m0 != null) {
            C1027j c1027j = c1034m0.f4610a;
            if (c1034m1 == null) {
                c1034m2 = C1034m0.f4608b;
            } else {
                SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                for (int i11 = 0; i11 < c1027j.f4486a.size(); i11++) {
                    if (c1034m1.f4610a.f4486a.get(c1027j.m2583a(i11))) {
                        sparseBooleanArray.append(c1027j.m2583a(i11), true);
                    }
                }
                c1034m2 = new C1034m0(new C1027j(sparseBooleanArray));
            }
        } else {
            c1034m2 = C1034m0.f4608b;
        }
        if (c1034m2.f4610a.f4486a.get(32)) {
            return c1034m2;
        }
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        C1027j c1027j2 = c1034m2.f4610a;
        for (int i12 = 0; i12 < c1027j2.f4486a.size(); i12++) {
            int iM2583a = c1027j2.m2583a(i12);
            AbstractC3927a.m11354e(!false);
            sparseBooleanArray2.append(iM2583a, true);
        }
        AbstractC3927a.m11354e(!false);
        sparseBooleanArray2.append(32, true);
        AbstractC3927a.m11354e(!false);
        return new C1034m0(new C1027j(sparseBooleanArray2));
    }

    /* JADX INFO: renamed from: i */
    public static C0231q m12063i(List list, List list2, C4609u0 c4609u0, C1034m0 c1034m0) {
        int i11;
        List list3 = list.isEmpty() ? list2 : list;
        String str = C4569b.f22484j;
        C0218d c0218d = new C0218d(0);
        for (int i12 = 0; i12 < list3.size(); i12++) {
            C4569b c4569b = (C4569b) list3.get(i12);
            C4607t0 c4607t0 = c4569b.f22493a;
            if ((c4607t0 == null || !c4609u0.f22693a.contains(c4607t0)) && ((i11 = c4569b.f22494b) == -1 || !c1034m0.f4610a.f4486a.get(i11))) {
                if (c4569b.f22501i) {
                    c4569b = new C4569b(c4569b.f22493a, c4569b.f22494b, c4569b.f22495c, c4569b.f22496d, c4569b.f22497e, c4569b.f22498f, new Bundle(c4569b.f22499g), false, c4569b.f22500h);
                }
                c0218d.m513a(c4569b);
            } else {
                c0218d.m513a(c4569b);
            }
        }
        c0218d.f667c = true;
        return AbstractC0220f.m520q(c0218d.f666b, c0218d.f665a);
    }

    @Override // p139f5.InterfaceC4616y
    /* JADX INFO: renamed from: a */
    public final boolean mo12064a() {
        return this.f22715v != null;
    }

    @Override // p139f5.InterfaceC4616y
    /* JADX INFO: renamed from: b */
    public final C4609u0 mo12065b() {
        return this.f22711r;
    }

    @Override // p139f5.InterfaceC4616y
    /* JADX INFO: renamed from: c */
    public final void mo12066c() {
        InterfaceC4584i interfaceC4584i;
        C4619z0 c4619z0 = this.f22698e;
        InterfaceC4617y0 interfaceC4617y0 = c4619z0.f22775a;
        InterfaceC4617y0 interfaceC4617y1 = c4619z0.f22775a;
        int type = interfaceC4617y0.getType();
        Context context = this.f22697d;
        Bundle bundle = this.f22699f;
        if (type == 0) {
            this.f22705l = null;
            Object objMo12003d = interfaceC4617y1.mo12003d();
            if (objMo12003d == null) {
                throw new IllegalStateException();
            }
            IBinder iBinder = (IBinder) objMo12003d;
            int i11 = AbstractBinderC4582h.f22566g;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaSession");
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC4584i)) {
                C4580g c4580g = new C4580g();
                c4580g.f22557g = iBinder;
                interfaceC4584i = c4580g;
            } else {
                interfaceC4584i = (InterfaceC4584i) iInterfaceQueryLocalInterface;
            }
            int iM3113g = this.f22695b.m3113g();
            String packageName = context.getPackageName();
            int iMyPid = Process.myPid();
            this.f22694a.getClass();
            C4572c c4572c = new C4572c(iMyPid, packageName, bundle);
            try {
                BinderC4591l0 binderC4591l0 = this.f22696c;
                Bundle bundleM12009a = c4572c.m12009a();
                C4580g c4580g2 = (C4580g) interfaceC4584i;
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(binderC4591l0);
                    parcelObtain.writeInt(iM3113g);
                    AbstractC10163j8.m19415a(parcelObtain, bundleM12009a);
                    c4580g2.f22557g.transact(3015, parcelObtain, null, 1);
                    return;
                } finally {
                    parcelObtain.recycle();
                }
            } catch (RemoteException e2) {
                AbstractC3927a.m11357h(e2, "MCImplBase", "Failed to call connection request.");
            }
        } else {
            this.f22705l = new ServiceConnectionC4573c0(this, bundle);
            int i12 = AbstractC3933g.f20530a >= 29 ? 4097 : 1;
            Intent intent = new Intent("androidx.media3.session.MediaSessionService");
            intent.setClassName(interfaceC4617y1.mo12006g(), interfaceC4617y1.mo12000a());
            if (context.bindService(intent, this.f22705l, i12)) {
                return;
            }
            AbstractC3927a.m11358i("MCImplBase", "bind to " + c4619z0 + " failed");
        }
        C4604s c4604s = this.f22718y;
        Objects.requireNonNull(c4604s);
        c4604s.m12057c(new RunnableC0272g(25, c4604s));
    }

    @Override // p139f5.InterfaceC4616y
    /* JADX INFO: renamed from: d */
    public final Bundle mo12067d() {
        return this.f22699f;
    }

    @Override // p139f5.InterfaceC4602r
    /* JADX INFO: renamed from: e */
    public final ListenableFuture mo12052e(C4593m0 c4593m0) {
        return m12068h(SQLiteDatabase.SQLITE_MAX_LIKE_PATTERN_LENGTH, new C0080h(26, this, c4593m0, false));
    }

    @Override // p139f5.InterfaceC4602r
    /* JADX INFO: renamed from: f */
    public final ListenableFuture mo12053f(String str, C4593m0 c4593m0) {
        return m12068h(50006, new C0076d(this, str, c4593m0));
    }

    /* JADX INFO: renamed from: h */
    public final ListenableFuture m12068h(int i11, InterfaceC4608u interfaceC4608u) {
        InterfaceC4584i interfaceC4584i;
        int iM3113g;
        C4605s0 c4605s0;
        C1422d1 c1422d1 = this.f22695b;
        if (this.f22711r.m12061a(i11)) {
            interfaceC4584i = this.f22715v;
        } else {
            AbstractC3927a.m11358i("MCImplBase", "Controller isn't allowed to call command, commandCode=" + i11);
            interfaceC4584i = null;
        }
        if (interfaceC4584i == null) {
            return AbstractC10155j0.m19408b(C4596o.m12045b(-4));
        }
        C4596o c4596oM12045b = C4596o.m12045b(1);
        synchronized (c1422d1.f5703c) {
            try {
                iM3113g = c1422d1.m3113g();
                c4605s0 = new C4605s0(iM3113g, c4596oM12045b);
                if (c1422d1.f5702b) {
                    c4605s0.m12058g();
                } else {
                    ((C12935e) c1422d1.f5704d).put(Integer.valueOf(iM3113g), c4605s0);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        try {
            interfaceC4608u.mo219m(interfaceC4584i, iM3113g);
            return c4605s0;
        } catch (RemoteException e2) {
            AbstractC3927a.m11357h(e2, "MCImplBase", "Cannot connect to the service or the session is gone");
            c1422d1.m3115i(iM3113g, C4596o.m12045b(-100));
            return c4605s0;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m12069j(int i11, C1740o c1740o) {
        c1740o.addListener(new RunnableC1247i(this, c1740o, i11, 3), EnumC1736k.INSTANCE);
    }

    @Override // p139f5.InterfaceC4616y
    public final void release() {
        InterfaceC4584i interfaceC4584i = this.f22715v;
        if (this.f22706m) {
            return;
        }
        this.f22706m = true;
        this.f22704k = null;
        C0080h c0080h = this.f22702i;
        Handler handler = (Handler) c0080h.f202b;
        if (handler.hasMessages(1)) {
            c0080h.m289z();
        }
        handler.removeCallbacksAndMessages(null);
        this.f22715v = null;
        if (interfaceC4584i != null) {
            int iM3113g = this.f22695b.m3113g();
            try {
                ((C4580g) interfaceC4584i).f22557g.unlinkToDeath(this.f22700g, 0);
                BinderC4591l0 binderC4591l0 = this.f22696c;
                C4580g c4580g = (C4580g) interfaceC4584i;
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(binderC4591l0);
                    parcelObtain.writeInt(iM3113g);
                    c4580g.f22557g.transact(3035, parcelObtain, null, 1);
                    parcelObtain.recycle();
                } catch (Throwable th2) {
                    parcelObtain.recycle();
                    throw th2;
                }
            } catch (RemoteException unused) {
            }
        }
        this.f22701h.m11363e();
        C1422d1 c1422d1 = this.f22695b;
        RunnableC0272g runnableC0272g = new RunnableC0272g(26, this);
        synchronized (c1422d1.f5703c) {
            try {
                int i11 = AbstractC3933g.f20530a;
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper == null) {
                    throw new IllegalStateException();
                }
                Handler handler2 = new Handler(looperMyLooper, null);
                c1422d1.f5706f = handler2;
                c1422d1.f5705e = runnableC0272g;
                if (((C12935e) c1422d1.f5704d).isEmpty()) {
                    c1422d1.m3114h();
                } else {
                    handler2.postDelayed(new RunnableC0272g(27, c1422d1), 30000L);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
