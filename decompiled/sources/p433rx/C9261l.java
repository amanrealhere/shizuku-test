package p433rx;

import gw.C5195f;

/* JADX INFO: renamed from: rx.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C9261l extends AbstractC9262m {

    /* JADX INFO: renamed from: d */
    public static final C9261l f38199d = new C9261l("must be a member function", 0);

    /* JADX INFO: renamed from: e */
    public static final C9261l f38200e = new C9261l("must be a member or an extension function", 1);

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f38201c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9261l(String str, int i11) {
        super(str, 0);
        this.f38201c = i11;
    }

    @Override // p433rx.InterfaceC9254e
    /* JADX INFO: renamed from: c */
    public final boolean mo18497c(C5195f c5195f) {
        switch (this.f38201c) {
            case 0:
                return c5195f.f41830Q != null;
            default:
                return (c5195f.f41830Q == null && c5195f.f41829M == null) ? false : true;
        }
    }
}
