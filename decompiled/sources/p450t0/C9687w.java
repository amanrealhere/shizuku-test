package p450t0;

import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: t0.w */
/* JADX INFO: loaded from: classes.dex */
public final class C9687w extends AbstractC9635e1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f40007b = 0;

    /* JADX INFO: renamed from: c */
    public final Object f40008c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9687w(Function0 function0) {
        super(function0);
        C9664o0 c9664o0 = C9664o0.f39924f;
        this.f40008c = c9664o0;
    }

    @Override // p450t0.AbstractC9635e1
    /* JADX INFO: renamed from: a */
    public final C9638f1 mo18739a(Object obj) {
        switch (this.f40007b) {
            case 0:
                return new C9638f1(this, obj, obj == null, null, true);
            default:
                return new C9638f1(this, obj, obj == null, (InterfaceC9689w1) this.f40008c, true);
        }
    }

    @Override // p450t0.AbstractC9635e1
    /* JADX INFO: renamed from: b */
    public InterfaceC9628c2 mo18786b() {
        switch (this.f40007b) {
            case 0:
                return (C9690x) this.f40008c;
            default:
                return super.mo18786b();
        }
    }

    public C9687w() {
        super(C9617a.f39740d);
        this.f40008c = new C9690x();
    }
}
