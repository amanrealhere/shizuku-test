package p430rr;

import java.util.List;
import java.util.Random;
import p306m8.C7238b;
import p403qr.AbstractC8618d;
import p403qr.C8606a;
import p403qr.C8640k0;
import p403qr.C8643l0;
import p403qr.C8646m0;
import p403qr.C8649n0;
import p403qr.C8668t1;
import p403qr.EnumC8645m;

/* JADX INFO: renamed from: rr.z3 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9147z3 extends AbstractC8618d {

    /* JADX INFO: renamed from: m */
    public static final C8646m0 f38002m = C8646m0.m17813b("pick_first: attempting to connect");

    /* JADX INFO: renamed from: j */
    public final AbstractC8618d f38003j;

    /* JADX INFO: renamed from: k */
    public AbstractC8618d f38004k;

    /* JADX INFO: renamed from: l */
    public EnumC8645m f38005l = EnumC8645m.IDLE;

    public C9147z3(AbstractC8618d abstractC8618d) {
        this.f38003j = abstractC8618d;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: G */
    public final void mo17701G() {
        AbstractC8618d abstractC8618d = this.f38004k;
        if (abstractC8618d != null) {
            abstractC8618d.mo17701G();
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: I */
    public final void mo17702I() {
        AbstractC8618d abstractC8618d = this.f38004k;
        if (abstractC8618d != null) {
            abstractC8618d.mo17702I();
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: f */
    public final C8668t1 mo17707f(C8649n0 c8649n0) {
        Boolean bool;
        List listM18433Q = c8649n0.f36415a;
        if (listM18433Q.isEmpty()) {
            C8668t1 c8668t1M17841h = C8668t1.f36457m.m17841h("NameResolver returned no usable address. addrs=" + listM18433Q + ", attrs=" + c8649n0.f36416b);
            mo17716r(c8668t1M17841h);
            return c8668t1M17841h;
        }
        Object obj = c8649n0.f36417c;
        if ((obj instanceof C9135x3) && (bool = ((C9135x3) obj).f37972a) != null && bool.booleanValue()) {
            listM18433Q = C9123v3.m18433Q(listM18433Q, new Random());
        }
        AbstractC8618d abstractC8618d = this.f38004k;
        if (abstractC8618d == null) {
            C8640k0 c8640k0 = new C8640k0();
            c8640k0.f36392b = C8606a.f36290b;
            c8640k0.f36393c = C8640k0.f36390d;
            c8640k0.m17779c(listM18433Q);
            C7238b c7238bM17778b = c8640k0.m17778b();
            AbstractC8618d abstractC8618d2 = this.f38003j;
            AbstractC8618d abstractC8618dMo17708i = abstractC8618d2.mo17708i(c7238bM17778b);
            abstractC8618dMo17708i.mo17704L(new C9081p3(1, this, abstractC8618dMo17708i));
            this.f38004k = abstractC8618dMo17708i;
            EnumC8645m enumC8645m = EnumC8645m.CONNECTING;
            C8643l0 c8643l0 = new C8643l0(f38002m);
            this.f38005l = enumC8645m;
            abstractC8618d2.mo17706N(enumC8645m, c8643l0);
            abstractC8618dMo17708i.mo17701G();
        } else {
            abstractC8618d.mo17705M(listM18433Q);
        }
        return C8668t1.f36449e;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: r */
    public final void mo17716r(C8668t1 c8668t1) {
        AbstractC8618d abstractC8618d = this.f38004k;
        if (abstractC8618d != null) {
            abstractC8618d.mo17702I();
            this.f38004k = null;
        }
        EnumC8645m enumC8645m = EnumC8645m.TRANSIENT_FAILURE;
        C8643l0 c8643l0 = new C8643l0(C8646m0.m17812a(c8668t1));
        this.f38005l = enumC8645m;
        this.f38003j.mo17706N(enumC8645m, c8643l0);
    }
}
