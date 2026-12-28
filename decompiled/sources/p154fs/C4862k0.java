package p154fs;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p076cs.C3529c;
import p076cs.InterfaceC3532f;
import p077ct.C3540a;
import p619zr.C13177c;

/* JADX INFO: renamed from: fs.k0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4862k0 implements InterfaceC4875u, InterfaceC3532f {
    @Override // p154fs.InterfaceC4875u
    /* JADX INFO: renamed from: a */
    public final void mo12328a(Object obj, C13177c scope) {
        C4864l0 plugin = (C4864l0) obj;
        AbstractC6405j.m14278f(plugin, "plugin");
        AbstractC6405j.m14278f(scope, "scope");
        C4841a c4841a = C4856h0.f23235b;
        C4856h0 c4856h0 = (C4856h0) AbstractC4876v.m12340a(scope);
        c4856h0.f23237a.add(new C3529c(plugin, scope, null, 4));
    }

    @Override // p154fs.InterfaceC4875u
    /* JADX INFO: renamed from: b */
    public final Object mo12329b(Function1 function1) {
        C4858i0 c4858i0 = new C4858i0();
        function1.invoke(c4858i0);
        return new C4864l0(c4858i0.f23239a, c4858i0.f23240b, c4858i0.f23241c);
    }

    @Override // p154fs.InterfaceC4875u
    public final C3540a getKey() {
        return C4864l0.f23254e;
    }
}
