package p594yr;

import java.lang.reflect.Array;
import java.net.SocketAddress;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import p306m8.C7238b;
import p403qr.AbstractC8618d;
import p403qr.C8606a;
import p403qr.C8640k0;
import p403qr.C8648n;
import p403qr.C8668t1;
import p403qr.C8672v;
import p403qr.EnumC8614c;
import p403qr.EnumC8645m;
import p403qr.InterfaceC8655p0;
import p430rr.C9081p3;
import p578y9.AbstractC12580pf;
import q00.C8473c;
import t00.C9699a;

/* JADX INFO: renamed from: yr.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C12870u extends AbstractC12849b {

    /* JADX INFO: renamed from: j */
    public final AbstractC8618d f47622j;

    /* JADX INFO: renamed from: k */
    public C12861l f47623k;

    /* JADX INFO: renamed from: l */
    public boolean f47624l;

    /* JADX INFO: renamed from: m */
    public C8648n f47625m;

    /* JADX INFO: renamed from: n */
    public InterfaceC8655p0 f47626n;

    /* JADX INFO: renamed from: o */
    public final AbstractC8618d f47627o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C12871v f47628p;

    public C12870u(C12871v c12871v, C7238b c7238b, C12858i c12858i) {
        this.f47628p = c12871v;
        C8473c c8473c = AbstractC8618d.f36339e;
        InterfaceC8655p0 interfaceC8655p0 = (InterfaceC8655p0) c7238b.m15569v(c8473c);
        if (interfaceC8655p0 != null) {
            this.f47626n = interfaceC8655p0;
            C9081p3 c9081p3 = new C9081p3(3, this, interfaceC8655p0);
            c7238b.getClass();
            C8640k0 c8640k0 = new C8640k0();
            c8640k0.f36392b = C8606a.f36290b;
            c8640k0.f36393c = C8640k0.f36390d;
            c8640k0.m17779c((List) c7238b.f30697b);
            C8606a c8606a = (C8606a) c7238b.f30698c;
            AbstractC12580pf.m22112i(c8606a, "attrs");
            c8640k0.f36392b = c8606a;
            Object[][] objArr = (Object[][]) c7238b.f30699d;
            Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, objArr.length, 2);
            c8640k0.f36393c = objArr2;
            System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
            c8640k0.m17777a(c8473c, c9081p3);
            this.f47622j = c12858i.mo17708i(c8640k0.m17778b());
        } else {
            this.f47622j = c12858i.mo17708i(c7238b);
        }
        this.f47627o = this.f47622j.mo17711l();
    }

    @Override // p594yr.AbstractC12849b, p403qr.AbstractC8618d
    /* JADX INFO: renamed from: I */
    public final void mo17702I() {
        C12861l c12861l = this.f47623k;
        if (c12861l != null) {
            this.f47623k = null;
            c12861l.f47594f.remove(this);
        }
        super.mo17702I();
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: L */
    public final void mo17704L(InterfaceC8655p0 interfaceC8655p0) {
        if (this.f47626n != null) {
            mo22349O().mo17704L(interfaceC8655p0);
            return;
        }
        this.f47626n = interfaceC8655p0;
        mo22349O().mo17704L(new C9081p3(3, this, interfaceC8655p0));
    }

    @Override // p594yr.AbstractC12849b, p403qr.AbstractC8618d
    /* JADX INFO: renamed from: M */
    public final void mo17705M(List list) {
        C12871v c12871v = this.f47628p;
        if (C12871v.m22364O(mo17710k()) && C12871v.m22364O(list)) {
            C12862m c12862m = c12871v.f47630j;
            if (c12862m.f47595c.containsValue(this.f47623k)) {
                C12861l c12861l = this.f47623k;
                c12861l.getClass();
                this.f47623k = null;
                c12861l.f47594f.remove(this);
            }
            SocketAddress socketAddress = (SocketAddress) ((C8672v) list.get(0)).f36469a.get(0);
            if (c12871v.f47631k.containsKey(socketAddress)) {
                ((C12861l) c12871v.f47631k.get(socketAddress)).m22357a(this);
            }
        } else if (!C12871v.m22364O(mo17710k()) || C12871v.m22364O(list)) {
            if (!C12871v.m22364O(mo17710k()) && C12871v.m22364O(list)) {
                SocketAddress socketAddress2 = (SocketAddress) ((C8672v) list.get(0)).f36469a.get(0);
                if (c12871v.f47631k.containsKey(socketAddress2)) {
                    ((C12861l) c12871v.f47631k.get(socketAddress2)).m22357a(this);
                }
            }
        } else if (c12871v.f47631k.containsKey(m17709j().f36469a.get(0))) {
            C12861l c12861l2 = (C12861l) c12871v.f47631k.get(m17709j().f36469a.get(0));
            c12861l2.getClass();
            this.f47623k = null;
            c12861l2.f47594f.remove(this);
            C9699a c9699a = c12861l2.f47590b;
            ((AtomicLong) c9699a.f40026b).set(0L);
            ((AtomicLong) c9699a.f40027c).set(0L);
            C9699a c9699a2 = c12861l2.f47591c;
            ((AtomicLong) c9699a2.f40026b).set(0L);
            ((AtomicLong) c9699a2.f40027c).set(0L);
        }
        this.f47622j.mo17705M(list);
    }

    @Override // p594yr.AbstractC12849b
    /* JADX INFO: renamed from: O */
    public final AbstractC8618d mo22349O() {
        return this.f47622j;
    }

    /* JADX INFO: renamed from: P */
    public final void m22363P() {
        this.f47624l = true;
        InterfaceC8655p0 interfaceC8655p0 = this.f47626n;
        C8668t1 c8668t1M17841h = C8668t1.f36457m.m17841h("The subchannel has been ejected by outlier detection");
        AbstractC12580pf.m22108e(true ^ c8668t1M17841h.m17839f(), "The error status must not be OK");
        interfaceC8655p0.mo17819a(new C8648n(EnumC8645m.TRANSIENT_FAILURE, c8668t1M17841h));
        this.f47627o.mo17718v(EnumC8614c.INFO, "Subchannel ejected: {0}", this);
    }

    @Override // p403qr.AbstractC8618d
    public final C8606a getAttributes() {
        C12861l c12861l = this.f47623k;
        AbstractC8618d abstractC8618d = this.f47622j;
        if (c12861l == null) {
            return abstractC8618d.getAttributes();
        }
        C8606a attributes = abstractC8618d.getAttributes();
        attributes.getClass();
        IdentityHashMap identityHashMap = attributes.f36291a;
        C12861l c12861l2 = this.f47623k;
        IdentityHashMap identityHashMap2 = new IdentityHashMap(identityHashMap.size() + 1);
        identityHashMap2.putAll(identityHashMap);
        identityHashMap2.put(C12871v.f47629s, c12861l2);
        return new C8606a(identityHashMap2);
    }

    @Override // p594yr.AbstractC12849b
    public final String toString() {
        return "OutlierDetectionSubchannel{addresses=" + this.f47622j.mo17710k() + '}';
    }
}
