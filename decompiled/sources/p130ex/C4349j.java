package p130ex;

import kotlin.jvm.functions.Function0;
import mu.AbstractC7332o;

/* JADX INFO: renamed from: ex.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C4349j implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21710a;

    /* JADX INFO: renamed from: b */
    public final Function0 f21711b;

    public /* synthetic */ C4349j(int i11, Function0 function0) {
        this.f21710a = i11;
        this.f21711b = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f21710a;
        Function0 function0 = this.f21711b;
        switch (i11) {
            case 0:
                InterfaceC4354o interfaceC4354o = (InterfaceC4354o) function0.invoke();
                return interfaceC4354o instanceof C4350k ? ((C4350k) interfaceC4354o).m11806h() : interfaceC4354o;
            default:
                return AbstractC7332o.m15711A0((Iterable) function0.invoke());
        }
    }
}
