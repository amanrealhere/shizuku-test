package p279l6;

import java.util.ArrayList;

/* JADX INFO: renamed from: l6.k */
/* JADX INFO: loaded from: classes.dex */
public final class C6640k extends AbstractC6652v {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f28968a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f28969b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f28970c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ArrayList f28971d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C6643m f28972e;

    public C6640k(C6643m c6643m, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f28972e = c6643m;
        this.f28968a = obj;
        this.f28969b = arrayList;
        this.f28970c = obj2;
        this.f28971d = arrayList2;
    }

    @Override // p279l6.AbstractC6652v, p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: a */
    public final void mo5666a(AbstractC6651u abstractC6651u) {
        C6643m c6643m = this.f28972e;
        Object obj = this.f28968a;
        if (obj != null) {
            c6643m.m14721z(obj, this.f28969b, null);
        }
        Object obj2 = this.f28970c;
        if (obj2 != null) {
            c6643m.m14721z(obj2, this.f28971d, null);
        }
    }

    @Override // p279l6.AbstractC6652v, p279l6.InterfaceC6649s
    /* JADX INFO: renamed from: b */
    public final void mo5667b(AbstractC6651u abstractC6651u) {
        abstractC6651u.mo14687J(this);
    }
}
