package p355os;

import java.util.Set;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7341x;
import p003a2.C0056t;
import p474u9.AbstractC10285v5;

/* JADX INFO: renamed from: os.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C7982g implements InterfaceC7989m {

    /* JADX INFO: renamed from: c */
    public static final C7982g f33873c = new C7982g();

    @Override // p077ct.InterfaceC3559t
    public final Set entries() {
        return C7341x.f30923a;
    }

    @Override // p077ct.InterfaceC3559t
    /* JADX INFO: renamed from: l */
    public final boolean mo10781l() {
        return true;
    }

    @Override // p077ct.InterfaceC3559t
    /* JADX INFO: renamed from: m */
    public final void mo10782m(Function2 function2) {
        AbstractC10285v5.m19547a(this, (C0056t) function2);
    }

    @Override // p077ct.InterfaceC3559t
    /* JADX INFO: renamed from: n */
    public final String mo10783n(String name) {
        AbstractC6405j.m14278f(name, "name");
        return null;
    }

    public final String toString() {
        return "Headers " + C7341x.f30923a;
    }
}
