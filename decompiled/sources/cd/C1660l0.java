package cd;

import bd.AbstractC1112h;
import com.google.gson.JsonElement;
import gd.C5130a;
import java.io.IOException;
import p115e8.C4208e;
import p193hd.C5412a;
import p193hd.C5414c;
import p610zc.AbstractC13102g0;
import p610zc.C13107k;
import p610zc.C13112p;
import p610zc.InterfaceC13104h0;
import p610zc.InterfaceC13110n;
import p610zc.InterfaceC13116t;

/* JADX INFO: renamed from: cd.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1660l0 extends AbstractC1654j0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC13116t f6643a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC13110n f6644b;

    /* JADX INFO: renamed from: c */
    public final C13107k f6645c;

    /* JADX INFO: renamed from: d */
    public final C5130a f6646d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC13104h0 f6647e;

    /* JADX INFO: renamed from: f */
    public final C4208e f6648f = new C4208e(4, this);

    /* JADX INFO: renamed from: g */
    public final boolean f6649g;

    /* JADX INFO: renamed from: h */
    public volatile AbstractC13102g0 f6650h;

    public C1660l0(InterfaceC13116t interfaceC13116t, InterfaceC13110n interfaceC13110n, C13107k c13107k, C5130a c5130a, InterfaceC13104h0 interfaceC13104h0, boolean z9) {
        this.f6643a = interfaceC13116t;
        this.f6644b = interfaceC13110n;
        this.f6645c = c13107k;
        this.f6646d = c5130a;
        this.f6647e = interfaceC13104h0;
        this.f6649g = z9;
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) {
        InterfaceC13110n interfaceC13110n = this.f6644b;
        if (interfaceC13110n == null) {
            AbstractC13102g0 abstractC13102g0M22575h = this.f6650h;
            if (abstractC13102g0M22575h == null) {
                abstractC13102g0M22575h = this.f6645c.m22575h(this.f6647e, this.f6646d);
                this.f6650h = abstractC13102g0M22575h;
            }
            return abstractC13102g0M22575h.mo2771b(c5412a);
        }
        JsonElement jsonElementM2783i = AbstractC1112h.m2783i(c5412a);
        if (this.f6649g) {
            jsonElementM2783i.getClass();
            if (jsonElementM2783i instanceof C13112p) {
                return null;
            }
        }
        return interfaceC13110n.deserialize(jsonElementM2783i, this.f6646d.getType(), this.f6648f);
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
        InterfaceC13116t interfaceC13116t = this.f6643a;
        if (interfaceC13116t == null) {
            AbstractC13102g0 abstractC13102g0M22575h = this.f6650h;
            if (abstractC13102g0M22575h == null) {
                abstractC13102g0M22575h = this.f6645c.m22575h(this.f6647e, this.f6646d);
                this.f6650h = abstractC13102g0M22575h;
            }
            abstractC13102g0M22575h.mo2772c(c5414c, obj);
            return;
        }
        if (this.f6649g && obj == null) {
            c5414c.mo3536t();
            return;
        }
        JsonElement jsonElementMo10034a = interfaceC13116t.mo10034a(obj, this.f6646d.getType(), this.f6648f);
        C1677r.f6667a.getClass();
        C1677r.m3497g(jsonElementMo10034a, c5414c);
    }

    @Override // cd.AbstractC1654j0
    /* JADX INFO: renamed from: d */
    public final AbstractC13102g0 mo3490d() {
        if (this.f6643a != null) {
            return this;
        }
        AbstractC13102g0 abstractC13102g0 = this.f6650h;
        if (abstractC13102g0 != null) {
            return abstractC13102g0;
        }
        AbstractC13102g0 abstractC13102g0M22575h = this.f6645c.m22575h(this.f6647e, this.f6646d);
        this.f6650h = abstractC13102g0M22575h;
        return abstractC13102g0M22575h;
    }
}
