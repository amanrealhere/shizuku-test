package zw;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import p295lx.AbstractC7022x;
import p329nx.C7694l;
import p329nx.EnumC7693k;
import p432rv.InterfaceC9182a0;

/* JADX INFO: renamed from: zw.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C13198j extends AbstractC13195g {

    /* JADX INFO: renamed from: b */
    public final String f48433b;

    public C13198j(String str) {
        super(Unit.f28134a);
        this.f48433b = str;
    }

    @Override // zw.AbstractC13195g
    /* JADX INFO: renamed from: a */
    public final AbstractC7022x mo22665a(InterfaceC9182a0 module) {
        AbstractC6405j.m14278f(module, "module");
        return C7694l.m16251c(EnumC7693k.ERROR_CONSTANT_VALUE, this.f48433b);
    }

    @Override // zw.AbstractC13195g
    /* JADX INFO: renamed from: b */
    public final Object mo22666b() {
        throw new UnsupportedOperationException();
    }

    @Override // zw.AbstractC13195g
    public final String toString() {
        return this.f48433b;
    }
}
