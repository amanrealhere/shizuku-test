package p543x7;

import java.util.ArrayList;
import java.util.List;
import p031b8.C1079b;
import p048c8.C1591o;
import p048c8.EnumC1601y;
import p087d8.AbstractC3957c;
import p576y7.AbstractC12280e;
import p576y7.C12284i;
import p576y7.InterfaceC12276a;

/* JADX INFO: renamed from: x7.v */
/* JADX INFO: loaded from: classes.dex */
public final class C11649v implements InterfaceC11630c, InterfaceC12276a {

    /* JADX INFO: renamed from: a */
    public final boolean f45158a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f45159b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final EnumC1601y f45160c;

    /* JADX INFO: renamed from: d */
    public final C12284i f45161d;

    /* JADX INFO: renamed from: e */
    public final C12284i f45162e;

    /* JADX INFO: renamed from: f */
    public final C12284i f45163f;

    public C11649v(AbstractC3957c abstractC3957c, C1591o c1591o) {
        this.f45158a = c1591o.f6497d;
        this.f45160c = (EnumC1601y) c1591o.f6495b;
        AbstractC12280e abstractC12280eMo2684u0 = c1591o.f6496c.mo2684u0();
        this.f45161d = (C12284i) abstractC12280eMo2684u0;
        AbstractC12280e abstractC12280eMo2684u1 = ((C1079b) c1591o.f6498e).mo2684u0();
        this.f45162e = (C12284i) abstractC12280eMo2684u1;
        AbstractC12280e abstractC12280eMo2684u2 = ((C1079b) c1591o.f6499f).mo2684u0();
        this.f45163f = (C12284i) abstractC12280eMo2684u2;
        abstractC3957c.m11385d(abstractC12280eMo2684u0);
        abstractC3957c.m11385d(abstractC12280eMo2684u1);
        abstractC3957c.m11385d(abstractC12280eMo2684u2);
        abstractC12280eMo2684u0.m21809a(this);
        abstractC12280eMo2684u1.m21809a(this);
        abstractC12280eMo2684u2.m21809a(this);
    }

    @Override // p576y7.InterfaceC12276a
    /* JADX INFO: renamed from: a */
    public final void mo11382a() {
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f45159b;
            if (i11 >= arrayList.size()) {
                return;
            }
            ((InterfaceC12276a) arrayList.get(i11)).mo11382a();
            i11++;
        }
    }

    @Override // p543x7.InterfaceC11630c
    /* JADX INFO: renamed from: b */
    public final void mo11383b(List list, List list2) {
    }

    /* JADX INFO: renamed from: d */
    public final void m20941d(InterfaceC12276a interfaceC12276a) {
        this.f45159b.add(interfaceC12276a);
    }
}
