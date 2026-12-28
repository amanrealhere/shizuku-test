package p355os;

import java.util.Set;
import kotlin.jvm.functions.Function2;
import mu.C7341x;
import p474u9.AbstractC10285v5;

/* JADX INFO: renamed from: os.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C7984h implements InterfaceC8001y {

    /* JADX INFO: renamed from: c */
    public static final C7984h f33887c = new C7984h();

    @Override // p077ct.InterfaceC3559t
    public final Set entries() {
        return C7341x.f30923a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof InterfaceC8001y) && ((InterfaceC8001y) obj).isEmpty();
    }

    @Override // p077ct.InterfaceC3559t
    public final boolean isEmpty() {
        return true;
    }

    @Override // p077ct.InterfaceC3559t
    /* JADX INFO: renamed from: l */
    public final boolean mo10781l() {
        return true;
    }

    @Override // p077ct.InterfaceC3559t
    /* JADX INFO: renamed from: m */
    public final void mo10782m(Function2 function2) {
        AbstractC10285v5.m19547a(this, function2);
    }

    public final String toString() {
        return "Parameters " + C7341x.f30923a;
    }
}
