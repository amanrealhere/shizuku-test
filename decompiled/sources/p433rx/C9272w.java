package p433rx;

import gw.C5195f;

/* JADX INFO: renamed from: rx.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C9272w extends AbstractC9262m {

    /* JADX INFO: renamed from: d */
    public static final C9272w f38235d = new C9272w("must have no value parameters", 0);

    /* JADX INFO: renamed from: e */
    public static final C9272w f38236e = new C9272w("must have a single value parameter", 1);

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f38237c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9272w(String str, int i11) {
        super(str, 1);
        this.f38237c = i11;
    }

    @Override // p433rx.InterfaceC9254e
    /* JADX INFO: renamed from: c */
    public final boolean mo18497c(C5195f c5195f) {
        switch (this.f38237c) {
            case 0:
                return c5195f.mo16231Q().isEmpty();
            default:
                return c5195f.mo16231Q().size() == 1;
        }
    }
}
