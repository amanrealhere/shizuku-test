package r50;

import aw.C0849s0;
import az.C0953h;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import okhttp3.Call;
import okhttp3.Response;
import p010a9.C0179d;
import p031b8.C1080c;
import p227iz.C5906g;
import p227iz.C5909j;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;
import p499v8.C10725d;
import p504vm.C10762a;
import p513vy.AbstractC10860e0;
import p513vy.AbstractC10866h0;
import p513vy.C10852a0;
import p513vy.C10858d0;
import p513vy.C10862f0;
import p513vy.C10877p;
import p513vy.C10881t;
import p513vy.C10882u;
import p513vy.C10884w;
import p513vy.C10886y;
import p513vy.InterfaceC10859e;
import p535wy.AbstractC11571b;
import p624zy.C13224i;
import q00.C8473c;

/* JADX INFO: renamed from: r50.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C8892x implements InterfaceC8856d {

    /* JADX INFO: renamed from: H */
    public Throwable f37048H;

    /* JADX INFO: renamed from: L */
    public boolean f37049L;

    /* JADX INFO: renamed from: a */
    public final C8877n0 f37050a;

    /* JADX INFO: renamed from: b */
    public final Object f37051b;

    /* JADX INFO: renamed from: c */
    public final Object[] f37052c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC10859e f37053d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC8870k f37054e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f37055f;

    /* JADX INFO: renamed from: s */
    public C13224i f37056s;

    public C8892x(C8877n0 c8877n0, Object obj, Object[] objArr, InterfaceC10859e interfaceC10859e, InterfaceC8870k interfaceC8870k) {
        this.f37050a = c8877n0;
        this.f37051b = obj;
        this.f37052c = objArr;
        this.f37053d = interfaceC10859e;
        this.f37054e = interfaceC8870k;
    }

    @Override // r50.InterfaceC8856d
    /* JADX INFO: renamed from: D */
    public final synchronized C10762a mo18137D() {
        try {
        } catch (IOException e2) {
            throw new RuntimeException("Unable to create request.", e2);
        }
        return ((C13224i) m18174b()).f48488b;
    }

    /* JADX INFO: renamed from: a */
    public final C13224i m18173a() {
        C10882u c10882uM20266a;
        C8877n0 c8877n0 = this.f37050a;
        AbstractC8887s0[] abstractC8887s0Arr = c8877n0.f37017j;
        Object[] objArr = this.f37052c;
        int length = objArr.length;
        if (length != abstractC8887s0Arr.length) {
            throw new IllegalArgumentException(AbstractC6317a.m14169m(AbstractC10177l0.m19444j(length, "Argument count (", ") doesn't match expected count ("), abstractC8887s0Arr.length, ")"));
        }
        C8873l0 c8873l0 = new C8873l0(c8877n0.f37010c, c8877n0.f37009b, c8877n0.f37011d, c8877n0.f37012e, c8877n0.f37013f, c8877n0.f37014g, c8877n0.f37015h, c8877n0.f37016i);
        if (c8877n0.f37018k) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i11 = 0; i11 < length; i11++) {
            arrayList.add(objArr[i11]);
            abstractC8887s0Arr[i11].mo18134a(c8873l0, objArr[i11]);
        }
        C10881t c10881t = c8873l0.f36972d;
        if (c10881t != null) {
            c10882uM20266a = c10881t.m20266a();
        } else {
            String link = c8873l0.f36971c;
            C10882u c10882u = c8873l0.f36970b;
            c10882u.getClass();
            AbstractC6405j.m14278f(link, "link");
            C10881t c10881tM20275f = c10882u.m20275f(link);
            c10882uM20266a = c10881tM20275f != null ? c10881tM20275f.m20266a() : null;
            if (c10882uM20266a == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + c10882u + ", Relative: " + c8873l0.f36971c);
            }
        }
        AbstractC10860e0 c8871k0 = c8873l0.f36979k;
        if (c8871k0 == null) {
            C0849s0 c0849s0 = c8873l0.f36978j;
            if (c0849s0 != null) {
                c8871k0 = new C10877p(c0849s0.f3848a, c0849s0.f3849b);
            } else {
                C10725d c10725d = c8873l0.f36977i;
                if (c10725d != null) {
                    ArrayList arrayList2 = (ArrayList) c10725d.f42841d;
                    if (arrayList2.isEmpty()) {
                        throw new IllegalStateException("Multipart body must have at least one part.");
                    }
                    c8871k0 = new C10886y((C5909j) c10725d.f42839b, (C10884w) c10725d.f42840c, AbstractC11571b.m20844x(arrayList2));
                } else if (c8873l0.f36976h) {
                    long j11 = 0;
                    AbstractC11571b.m20823c(j11, j11, j11);
                    c8871k0 = new C10858d0(null, 0, new byte[0]);
                }
            }
        }
        C10884w c10884w = c8873l0.f36975g;
        C1080c c1080c = c8873l0.f36974f;
        if (c10884w != null) {
            if (c8871k0 != null) {
                c8871k0 = new C8871k0(c8871k0, c10884w);
            } else {
                c1080c.m2688b("Content-Type", c10884w.f43343a);
            }
        }
        C0179d c0179d = c8873l0.f36973e;
        c0179d.getClass();
        c0179d.f523b = c10882uM20266a;
        c0179d.f525d = c1080c.m2691e().m20263j();
        c0179d.m413D(c8873l0.f36969a, c8871k0);
        c0179d.m420K(C8882q.class, new C8882q(this.f37051b, c8877n0.f37008a, arrayList));
        return ((C10852a0) this.f37053d).m20227b(c0179d.m434g());
    }

    /* JADX INFO: renamed from: b */
    public final Call m18174b() throws IOException {
        C13224i c13224i = this.f37056s;
        if (c13224i != null) {
            return c13224i;
        }
        Throwable th2 = this.f37048H;
        if (th2 != null) {
            if (th2 instanceof IOException) {
                throw ((IOException) th2);
            }
            if (th2 instanceof RuntimeException) {
                throw ((RuntimeException) th2);
            }
            throw ((Error) th2);
        }
        try {
            C13224i c13224iM18173a = m18173a();
            this.f37056s = c13224iM18173a;
            return c13224iM18173a;
        } catch (IOException | Error | RuntimeException e2) {
            AbstractC8887s0.m18171r(e2);
            this.f37048H = e2;
            throw e2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final C8879o0 m18175c(Response response) throws IOException {
        AbstractC10866h0 abstractC10866h0 = response.f32781s;
        C10862f0 c10862f0M16617e = response.m16617e();
        c10862f0M16617e.f43246g = new C8891w(abstractC10866h0.mo2499e(), abstractC10866h0.mo2498d());
        Response responseM20246a = c10862f0M16617e.m20246a();
        int i11 = responseM20246a.f32778d;
        if (i11 < 200 || i11 >= 300) {
            try {
                C5906g c5906g = new C5906g();
                abstractC10866h0.mo2500h().mo13518V(c5906g);
                C0953h c0953h = new C0953h(abstractC10866h0.mo2499e(), abstractC10866h0.mo2498d(), c5906g, 1);
                if (responseM20246a.m16616d()) {
                    throw new IllegalArgumentException("rawResponse should not be successful response");
                }
                C8879o0 c8879o0 = new C8879o0(responseM20246a, null, c0953h);
                abstractC10866h0.close();
                return c8879o0;
            } catch (Throwable th2) {
                abstractC10866h0.close();
                throw th2;
            }
        }
        if (i11 == 204 || i11 == 205) {
            abstractC10866h0.close();
            if (responseM20246a.m16616d()) {
                return new C8879o0(responseM20246a, null, null);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        }
        C8890v c8890v = new C8890v(abstractC10866h0);
        try {
            Object objMo17158n = this.f37054e.mo17158n(c8890v);
            if (responseM20246a.m16616d()) {
                return new C8879o0(responseM20246a, objMo17158n, null);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        } catch (RuntimeException e2) {
            IOException iOException = c8890v.f37045d;
            if (iOException == null) {
                throw e2;
            }
            throw iOException;
        }
    }

    @Override // r50.InterfaceC8856d
    public final void cancel() {
        C13224i c13224i;
        this.f37055f = true;
        synchronized (this) {
            c13224i = this.f37056s;
        }
        if (c13224i != null) {
            c13224i.cancel();
        }
    }

    public final Object clone() {
        return new C8892x(this.f37050a, this.f37051b, this.f37052c, this.f37053d, this.f37054e);
    }

    @Override // r50.InterfaceC8856d
    public final C8879o0 execute() {
        Call callM18174b;
        synchronized (this) {
            if (this.f37049L) {
                throw new IllegalStateException("Already executed.");
            }
            this.f37049L = true;
            callM18174b = m18174b();
        }
        if (this.f37055f) {
            ((C13224i) callM18174b).cancel();
        }
        return m18175c(((C13224i) callM18174b).m22686f());
    }

    @Override // r50.InterfaceC8856d
    public final boolean isCanceled() {
        boolean z9 = true;
        if (this.f37055f) {
            return true;
        }
        synchronized (this) {
            try {
                C13224i c13224i = this.f37056s;
                if (c13224i == null || !c13224i.f48493h2) {
                    z9 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z9;
    }

    @Override // r50.InterfaceC8856d
    /* JADX INFO: renamed from: l */
    public final void mo18138l(InterfaceC8862g interfaceC8862g) {
        C13224i c13224i;
        Throwable th2;
        synchronized (this) {
            try {
                if (this.f37049L) {
                    throw new IllegalStateException("Already executed.");
                }
                this.f37049L = true;
                c13224i = this.f37056s;
                th2 = this.f37048H;
                if (c13224i == null && th2 == null) {
                    try {
                        C13224i c13224iM18173a = m18173a();
                        this.f37056s = c13224iM18173a;
                        c13224i = c13224iM18173a;
                    } catch (Throwable th3) {
                        th2 = th3;
                        AbstractC8887s0.m18171r(th2);
                        this.f37048H = th2;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (th2 != null) {
            interfaceC8862g.mo11602H(this, th2);
            return;
        }
        if (this.f37055f) {
            c13224i.cancel();
        }
        c13224i.m22685e(new C8473c(14, this, interfaceC8862g, false));
    }

    @Override // r50.InterfaceC8856d
    /* JADX INFO: renamed from: clone */
    public final InterfaceC8856d mo22736clone() {
        return new C8892x(this.f37050a, this.f37051b, this.f37052c, this.f37053d, this.f37054e);
    }
}
