package p225iw;

import java.util.Collection;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p130ex.InterfaceC4354o;
import p432rv.InterfaceC9196f;
import p490ux.AbstractC10488k;

/* JADX INFO: renamed from: iw.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5868c0 extends AbstractC10488k {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC9196f f26386b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Set f26387c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Function1 f26388d;

    public C5868c0(InterfaceC9196f interfaceC9196f, Set set, Function1 function1) {
        this.f26386b = interfaceC9196f;
        this.f26387c = set;
        this.f26388d = function1;
    }

    @Override // p490ux.AbstractC10488k
    /* JADX INFO: renamed from: c */
    public final boolean mo2938c(Object obj) {
        InterfaceC9196f current = (InterfaceC9196f) obj;
        AbstractC6405j.m14278f(current, "current");
        if (current == this.f26386b) {
            return true;
        }
        InterfaceC4354o interfaceC4354oMo13442L = current.mo13442L();
        AbstractC6405j.m14277e(interfaceC4354oMo13442L, "getStaticScope(...)");
        if (!(interfaceC4354oMo13442L instanceof AbstractC5872e0)) {
            return true;
        }
        this.f26387c.addAll((Collection) this.f26388d.invoke(interfaceC4354oMo13442L));
        return false;
    }

    @Override // p490ux.AbstractC10488k
    /* JADX INFO: renamed from: j */
    public final /* bridge */ /* synthetic */ Object mo2939j() {
        return Unit.f28134a;
    }
}
