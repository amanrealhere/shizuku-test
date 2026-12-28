package p433rx;

import gw.C5195f;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: rx.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C9271v extends AbstractC9262m {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f38233c = 1;

    /* JADX INFO: renamed from: d */
    public final int f38234d;

    /* JADX WARN: Illegal instructions before constructor call */
    public C9271v(int i11) {
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "must have at least ", " value parameter");
        sbM19444j.append(i11 > 1 ? "s" : "");
        super(sbM19444j.toString(), 1);
        this.f38234d = i11;
    }

    @Override // p433rx.InterfaceC9254e
    /* JADX INFO: renamed from: c */
    public final boolean mo18497c(C5195f c5195f) {
        switch (this.f38233c) {
            case 0:
                return c5195f.mo16231Q().size() >= this.f38234d;
            default:
                return c5195f.mo16231Q().size() == this.f38234d;
        }
    }

    public C9271v() {
        super("must have exactly 2 value parameters", 1);
        this.f38234d = 2;
    }
}
