package p082d3;

/* JADX INFO: renamed from: d3.h */
/* JADX INFO: loaded from: classes.dex */
public class C3833h extends C3832g {

    /* JADX INFO: renamed from: m */
    public int f20349m;

    public C3833h(AbstractC3845t abstractC3845t) {
        super(abstractC3845t);
        if (abstractC3845t instanceof C3838m) {
            this.f20341e = EnumC3831f.HORIZONTAL_DIMENSION;
        } else {
            this.f20341e = EnumC3831f.VERTICAL_DIMENSION;
        }
    }

    @Override // p082d3.C3832g
    /* JADX INFO: renamed from: d */
    public final void mo11198d(int i11) {
        if (this.f20346j) {
            return;
        }
        this.f20346j = true;
        this.f20343g = i11;
        for (InterfaceC3829d interfaceC3829d : this.f20347k) {
            interfaceC3829d.mo11181a(interfaceC3829d);
        }
    }
}
