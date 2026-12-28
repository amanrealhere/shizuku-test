package p082d3;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: d3.g */
/* JADX INFO: loaded from: classes.dex */
public class C3832g implements InterfaceC3829d {

    /* JADX INFO: renamed from: d */
    public final AbstractC3845t f20340d;

    /* JADX INFO: renamed from: f */
    public int f20342f;

    /* JADX INFO: renamed from: g */
    public int f20343g;

    /* JADX INFO: renamed from: a */
    public AbstractC3845t f20337a = null;

    /* JADX INFO: renamed from: b */
    public boolean f20338b = false;

    /* JADX INFO: renamed from: c */
    public boolean f20339c = false;

    /* JADX INFO: renamed from: e */
    public EnumC3831f f20341e = EnumC3831f.UNKNOWN;

    /* JADX INFO: renamed from: h */
    public int f20344h = 1;

    /* JADX INFO: renamed from: i */
    public C3833h f20345i = null;

    /* JADX INFO: renamed from: j */
    public boolean f20346j = false;

    /* JADX INFO: renamed from: k */
    public final ArrayList f20347k = new ArrayList();

    /* JADX INFO: renamed from: l */
    public final ArrayList f20348l = new ArrayList();

    public C3832g(AbstractC3845t abstractC3845t) {
        this.f20340d = abstractC3845t;
    }

    @Override // p082d3.InterfaceC3829d
    /* JADX INFO: renamed from: a */
    public final void mo11181a(InterfaceC3829d interfaceC3829d) {
        ArrayList<C3832g> arrayList = this.f20348l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((C3832g) it.next()).f20346j) {
                return;
            }
        }
        this.f20339c = true;
        AbstractC3845t abstractC3845t = this.f20337a;
        if (abstractC3845t != null) {
            abstractC3845t.mo11181a(this);
        }
        if (this.f20338b) {
            this.f20340d.mo11181a(this);
            return;
        }
        C3832g c3832g = null;
        int i11 = 0;
        for (C3832g c3832g2 : arrayList) {
            if (!(c3832g2 instanceof C3833h)) {
                i11++;
                c3832g = c3832g2;
            }
        }
        if (c3832g != null && i11 == 1 && c3832g.f20346j) {
            C3833h c3833h = this.f20345i;
            if (c3833h != null) {
                if (!c3833h.f20346j) {
                    return;
                } else {
                    this.f20342f = this.f20344h * c3833h.f20343g;
                }
            }
            mo11198d(c3832g.f20343g + this.f20342f);
        }
        AbstractC3845t abstractC3845t2 = this.f20337a;
        if (abstractC3845t2 != null) {
            abstractC3845t2.mo11181a(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11196b(AbstractC3845t abstractC3845t) {
        this.f20347k.add(abstractC3845t);
        if (this.f20346j) {
            abstractC3845t.mo11181a(abstractC3845t);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m11197c() {
        this.f20348l.clear();
        this.f20347k.clear();
        this.f20346j = false;
        this.f20343g = 0;
        this.f20339c = false;
        this.f20338b = false;
    }

    /* JADX INFO: renamed from: d */
    public void mo11198d(int i11) {
        if (this.f20346j) {
            return;
        }
        this.f20346j = true;
        this.f20343g = i11;
        for (InterfaceC3829d interfaceC3829d : this.f20347k) {
            interfaceC3829d.mo11181a(interfaceC3829d);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f20340d.f20366b.f6167h0);
        sb2.append(":");
        sb2.append(this.f20341e);
        sb2.append("(");
        sb2.append(this.f20346j ? Integer.valueOf(this.f20343g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f20348l.size());
        sb2.append(":d=");
        sb2.append(this.f20347k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
