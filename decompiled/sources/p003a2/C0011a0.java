package p003a2;

import java.util.List;
import kotlin.jvm.functions.Function2;
import p042c2.AbstractC1424e0;
import p494v2.C10640a;

/* JADX INFO: renamed from: a2.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0011a0 extends AbstractC1424e0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0023e0 f35b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Function2 f36c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0011a0(C0023e0 c0023e0, Function2 function2, String str) {
        super(str);
        this.f35b = c0023e0;
        this.f36c = function2;
    }

    @Override // p003a2.InterfaceC0035i0
    /* JADX INFO: renamed from: a */
    public final InterfaceC0037j0 mo56a(InterfaceC0039k0 interfaceC0039k0, List list, long j11) {
        C0023e0 c0023e0 = this.f35b;
        C0066y c0066y = c0023e0.f56H;
        c0066y.f136a = interfaceC0039k0.getLayoutDirection();
        c0066y.f137b = interfaceC0039k0.mo122b();
        c0066y.f138c = interfaceC0039k0.mo117J();
        boolean zMo111M = interfaceC0039k0.mo111M();
        Function2 function2 = this.f36c;
        if (zMo111M || c0023e0.f64a.f5751c == null) {
            c0023e0.f67d = 0;
            InterfaceC0037j0 interfaceC0037j0 = (InterfaceC0037j0) function2.invoke(c0066y, new C10640a(j11));
            return new C0068z(interfaceC0037j0, c0023e0, c0023e0.f67d, interfaceC0037j0, 1);
        }
        c0023e0.f68e = 0;
        InterfaceC0037j0 interfaceC0037j1 = (InterfaceC0037j0) function2.invoke(c0023e0.f57L, new C10640a(j11));
        return new C0068z(interfaceC0037j1, c0023e0, c0023e0.f68e, interfaceC0037j1, 0);
    }
}
