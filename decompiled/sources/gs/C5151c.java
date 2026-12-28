package gs;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import ls.C6834a;
import p077ct.C3540a;
import p086d7.C3951i;
import p131ey.C4382h0;
import p154fs.InterfaceC4875u;
import p267ks.C6433f;
import p619zr.C13177c;

/* JADX INFO: renamed from: gs.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5151c implements InterfaceC4875u {
    @Override // p154fs.InterfaceC4875u
    /* JADX INFO: renamed from: a */
    public final void mo12328a(Object obj, C13177c scope) {
        C5155g plugin = (C5155g) obj;
        AbstractC6405j.m14278f(plugin, "plugin");
        AbstractC6405j.m14278f(scope, "scope");
        Continuation continuation = null;
        scope.f48407e.m12629f(C6433f.f28201i, new C3951i(plugin, continuation, 4));
        scope.f48408f.m12629f(C6834a.f29768l, new C4382h0(plugin, continuation, 4));
    }

    @Override // p154fs.InterfaceC4875u
    /* JADX INFO: renamed from: b */
    public final Object mo12329b(Function1 function1) {
        C5150b c5150b = new C5150b();
        function1.invoke(c5150b);
        return new C5155g(c5150b.f24118b, c5150b.f24117a);
    }

    @Override // p154fs.InterfaceC4875u
    public final C3540a getKey() {
        return C5155g.f24134d;
    }
}
