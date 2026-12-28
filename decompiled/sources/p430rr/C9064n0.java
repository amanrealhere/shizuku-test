package p430rr;

import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import io.grpc.Metadata;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p040c0.C1308v0;
import p403qr.AbstractC8630h;
import p403qr.C8657q;
import p403qr.C8660r;
import p403qr.C8666t;
import p403qr.C8668t1;
import p403qr.InterfaceC8636j;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: rr.n0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9064n0 implements InterfaceC9125w {

    /* JADX INFO: renamed from: b */
    public volatile boolean f37601b;

    /* JADX INFO: renamed from: c */
    public InterfaceC9137y f37602c;

    /* JADX INFO: renamed from: d */
    public InterfaceC9125w f37603d;

    /* JADX INFO: renamed from: e */
    public C8668t1 f37604e;

    /* JADX INFO: renamed from: g */
    public C9092r0 f37606g;

    /* JADX INFO: renamed from: h */
    public long f37607h;

    /* JADX INFO: renamed from: i */
    public long f37608i;

    /* JADX INFO: renamed from: k */
    public final C8977a4 f37610k;

    /* JADX INFO: renamed from: m */
    public final AbstractC8630h[] f37612m;

    /* JADX INFO: renamed from: n */
    public volatile C8668t1 f37613n;

    /* JADX INFO: renamed from: o */
    public String f37614o;

    /* JADX INFO: renamed from: p */
    public String f37615p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ C9071o0 f37616q;

    /* JADX INFO: renamed from: f */
    public List f37605f = new ArrayList();

    /* JADX INFO: renamed from: j */
    public ArrayList f37609j = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final String f37600a = "connecting_and_lb";

    /* JADX INFO: renamed from: l */
    public final C8657q f37611l = C8657q.m17821b();

    public C9064n0(C9071o0 c9071o0, C8977a4 c8977a4, AbstractC8630h[] abstractC8630hArr, String str, String str2) {
        this.f37616q = c9071o0;
        this.f37610k = c8977a4;
        this.f37612m = abstractC8630hArr;
        this.f37614o = str;
        this.f37615p = str2;
        if (str != null) {
            for (AbstractC8630h abstractC8630h : abstractC8630hArr) {
                abstractC8630h.mo17763p(str, str2 != null ? str2 : "");
            }
        }
    }

    @Override // p430rr.InterfaceC9069n5
    /* JADX INFO: renamed from: a */
    public final void mo18302a(int i11) {
        AbstractC12580pf.m22117n("May only be called after start", this.f37602c != null);
        if (this.f37601b) {
            this.f37603d.mo18302a(i11);
        } else {
            m18384n(new RunnableC9078p0(this, i11, 0));
        }
    }

    @Override // p430rr.InterfaceC9069n5
    /* JADX INFO: renamed from: b */
    public final void mo18303b(InterfaceC8636j interfaceC8636j) {
        AbstractC12580pf.m22117n("May only be called before start", this.f37602c == null);
        this.f37609j.add(new RunnableC9043k0(2, this, interfaceC8636j));
    }

    @Override // p430rr.InterfaceC9069n5
    /* JADX INFO: renamed from: c */
    public final boolean mo18273c() {
        if (this.f37601b) {
            return this.f37603d.mo18273c();
        }
        return false;
    }

    @Override // p430rr.InterfaceC9069n5
    /* JADX INFO: renamed from: d */
    public final void mo18304d(InputStream inputStream) {
        AbstractC12580pf.m22117n("May only be called after start", this.f37602c != null);
        AbstractC12580pf.m22112i(inputStream, Contract.MESSAGE);
        if (this.f37601b) {
            this.f37603d.mo18304d(inputStream);
        } else {
            m18384n(new RunnableC9043k0(5, this, inputStream));
        }
    }

    @Override // p430rr.InterfaceC9069n5
    /* JADX INFO: renamed from: e */
    public final void mo18305e() {
        AbstractC12580pf.m22117n("May only be called before start", this.f37602c == null);
        this.f37609j.add(new RunnableC9085q0(this, 0));
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: f */
    public final void mo18274f(int i11) {
        AbstractC12580pf.m22117n("May only be called before start", this.f37602c == null);
        this.f37609j.add(new RunnableC9078p0(this, i11, 2));
    }

    @Override // p430rr.InterfaceC9069n5
    public final void flush() {
        AbstractC12580pf.m22117n("May only be called after start", this.f37602c != null);
        if (this.f37601b) {
            this.f37603d.flush();
        } else {
            m18384n(new RunnableC9085q0(this, 2));
        }
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: g */
    public final void mo18275g(C8668t1 c8668t1) {
        boolean z9 = false;
        boolean z11 = true;
        AbstractC12580pf.m22117n("May only be called after start", this.f37602c != null);
        AbstractC12580pf.m22112i(c8668t1, "reason");
        synchronized (this) {
            try {
                InterfaceC9125w interfaceC9125w = this.f37603d;
                if (interfaceC9125w == null) {
                    C9046k3 c9046k3 = C9046k3.f37559a;
                    if (interfaceC9125w != null) {
                        z11 = false;
                    }
                    AbstractC12580pf.m22116m("realStream already set to %s", interfaceC9125w, z11);
                    this.f37603d = c9046k3;
                    this.f37608i = System.nanoTime();
                    this.f37604e = c8668t1;
                } else {
                    z9 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z9) {
            m18384n(new RunnableC9043k0(6, this, c8668t1));
        } else {
            m18385o();
            m18386p();
            for (AbstractC8630h abstractC8630h : this.f37612m) {
                abstractC8630h.mo17764q(c8668t1);
            }
            this.f37602c.mo15556g(c8668t1, EnumC9131x.PROCESSED, new Metadata());
        }
        synchronized (this.f37616q.f37631b) {
            try {
                C9071o0 c9071o0 = this.f37616q;
                if (c9071o0.f37636g != null) {
                    boolean zRemove = c9071o0.f37638i.remove(this);
                    if (!this.f37616q.m18392h() && zRemove) {
                        C9071o0 c9071o1 = this.f37616q;
                        c9071o1.f37633d.m17846b(c9071o1.f37635f);
                        if (((C8668t1) this.f37616q.f37639j.f35951b) != null) {
                            C9071o0 c9071o2 = this.f37616q;
                            c9071o2.f37633d.m17846b(c9071o2.f37636g);
                            this.f37616q.f37636g = null;
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        this.f37616q.f37633d.m17845a();
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: h */
    public final void mo18276h() {
        AbstractC12580pf.m22117n("May only be called after start", this.f37602c != null);
        m18384n(new RunnableC9085q0(this, 3));
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: i */
    public final void mo18277i(int i11) {
        AbstractC12580pf.m22117n("May only be called before start", this.f37602c == null);
        this.f37609j.add(new RunnableC9078p0(this, i11, 1));
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: j */
    public final void mo18278j(C8660r c8660r) {
        AbstractC12580pf.m22117n("May only be called before start", this.f37602c == null);
        this.f37609j.add(new RunnableC9043k0(4, this, c8660r));
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: k */
    public final void mo18279k(InterfaceC9137y interfaceC9137y) {
        C8668t1 c8668t1;
        boolean z9;
        AbstractC12580pf.m22112i(interfaceC9137y, "listener");
        AbstractC12580pf.m22117n("already started", this.f37602c == null);
        synchronized (this) {
            try {
                c8668t1 = this.f37604e;
                z9 = this.f37601b;
                if (!z9) {
                    C9092r0 c9092r0 = new C9092r0(interfaceC9137y);
                    this.f37606g = c9092r0;
                    interfaceC9137y = c9092r0;
                }
                this.f37602c = interfaceC9137y;
                this.f37607h = System.nanoTime();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c8668t1 != null) {
            interfaceC9137y.mo15556g(c8668t1, EnumC9131x.PROCESSED, new Metadata());
        } else if (z9) {
            m18387q(interfaceC9137y);
        }
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: l */
    public final void mo18280l(C1308v0 c1308v0) {
        if (this.f37610k.f37308a.m17685b()) {
            c1308v0.f5413b.add("wait_for_ready");
            C8668t1 c8668t1 = this.f37613n;
            if (c8668t1 != null && !c8668t1.m17839f()) {
                c1308v0.m3029b(c8668t1, "Last Pick Failure");
            }
        }
        synchronized (this) {
            try {
                if (this.f37602c == null) {
                    return;
                }
                if (this.f37603d != null) {
                    c1308v0.m3029b("" + (this.f37608i - this.f37607h) + "ns", this.f37600a + "_delay");
                    this.f37603d.mo18280l(c1308v0);
                } else {
                    c1308v0.m3029b("" + (System.nanoTime() - this.f37607h) + "ns", this.f37600a + "_delay");
                    c1308v0.f5413b.add("was_still_waiting");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p430rr.InterfaceC9125w
    /* JADX INFO: renamed from: m */
    public final void mo18281m(C8666t c8666t) {
        AbstractC12580pf.m22117n("May only be called before start", this.f37602c == null);
        AbstractC12580pf.m22112i(c8666t, "decompressorRegistry");
        this.f37609j.add(new RunnableC9043k0(3, this, c8666t));
    }

    /* JADX INFO: renamed from: n */
    public final void m18384n(Runnable runnable) {
        AbstractC12580pf.m22117n("May only be called after start", this.f37602c != null);
        synchronized (this) {
            try {
                if (this.f37601b) {
                    runnable.run();
                } else {
                    this.f37605f.add(runnable);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002f A[Catch: all -> 0x002d, TryCatch #1 {all -> 0x002d, blocks: (B:11:0x001f, B:13:0x0027, B:14:0x002b, B:18:0x002f, B:19:0x0033), top: B:41:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:23:0x003e A[LOOP:3: B:21:0x0038->B:23:0x003e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x004f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x001f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0027 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0057, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005f, code lost:
    
        if (r0.hasNext() == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0061, code lost:
    
        ((java.lang.Runnable) r0.next()).run();
     */
    /* JADX INFO: renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m18385o() {
        C9092r0 c9092r0;
        List arrayList;
        Iterator it;
        List list;
        List arrayList2 = new ArrayList();
        while (true) {
            synchronized (this) {
                if (this.f37605f.isEmpty()) {
                    break;
                }
                list = this.f37605f;
                this.f37605f = arrayList2;
            }
            if (c9092r0 != null) {
                return;
            }
            arrayList = new ArrayList();
            while (true) {
                synchronized (c9092r0) {
                    try {
                        if (c9092r0.f37701c.isEmpty()) {
                            c9092r0.f37701c = null;
                            c9092r0.f37700b = true;
                            return;
                        } else {
                            List list2 = c9092r0.f37701c;
                            c9092r0.f37701c = arrayList;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                it = list2.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                list2.clear();
                arrayList = list2;
            }
            list.clear();
            arrayList2 = list;
        }
        this.f37605f = null;
        this.f37601b = true;
        c9092r0 = this.f37606g;
        if (c9092r0 != null) {
            return;
        }
        arrayList = new ArrayList();
        while (true) {
            synchronized (c9092r0) {
                if (c9092r0.f37701c.isEmpty()) {
                    c9092r0.f37701c = null;
                    c9092r0.f37700b = true;
                    return;
                }
                List list3 = c9092r0.f37701c;
                c9092r0.f37701c = arrayList;
                it = list3.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                list3.clear();
                arrayList = list3;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final synchronized void m18386p() {
        try {
            if (this.f37614o != null) {
                for (AbstractC8630h abstractC8630h : this.f37612m) {
                    abstractC8630h.mo17761n();
                }
                this.f37614o = null;
                this.f37615p = null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m18387q(InterfaceC9137y interfaceC9137y) {
        Iterator it = this.f37609j.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f37609j = null;
        this.f37603d.mo18279k(interfaceC9137y);
    }

    /* JADX INFO: renamed from: r */
    public final RunnableC9085q0 m18388r(InterfaceC9125w interfaceC9125w) {
        synchronized (this) {
            try {
                if (this.f37603d != null) {
                    return null;
                }
                AbstractC12580pf.m22112i(interfaceC9125w, "stream");
                InterfaceC9125w interfaceC9125w2 = this.f37603d;
                AbstractC12580pf.m22116m("realStream already set to %s", interfaceC9125w2, interfaceC9125w2 == null);
                this.f37603d = interfaceC9125w;
                this.f37608i = System.nanoTime();
                InterfaceC9137y interfaceC9137y = this.f37602c;
                if (interfaceC9137y == null) {
                    this.f37605f = null;
                    this.f37601b = true;
                }
                if (interfaceC9137y == null) {
                    return null;
                }
                m18387q(interfaceC9137y);
                return new RunnableC9085q0(this, 1);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
