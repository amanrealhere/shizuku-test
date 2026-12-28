package p159fx;

import kotlin.jvm.internal.AbstractC6405j;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC7022x;
import p432rv.InterfaceC9196f;

/* JADX INFO: renamed from: fx.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4907c implements InterfaceC4908d {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9196f f23357a;

    public C4907c(InterfaceC9196f interfaceC9196f) {
        this.f23357a = interfaceC9196f;
    }

    public final boolean equals(Object obj) {
        C4907c c4907c = obj instanceof C4907c ? (C4907c) obj : null;
        return AbstractC6405j.m14274b(this.f23357a, c4907c != null ? c4907c.f23357a : null);
    }

    @Override // p159fx.InterfaceC4908d
    public final AbstractC7022x getType() {
        AbstractC6977b0 abstractC6977b0Mo14055n = this.f23357a.mo14055n();
        AbstractC6405j.m14277e(abstractC6977b0Mo14055n, "getDefaultType(...)");
        return abstractC6977b0Mo14055n;
    }

    public final int hashCode() {
        return this.f23357a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Class{");
        AbstractC6977b0 abstractC6977b0Mo14055n = this.f23357a.mo14055n();
        AbstractC6405j.m14277e(abstractC6977b0Mo14055n, "getDefaultType(...)");
        sb2.append(abstractC6977b0Mo14055n);
        sb2.append('}');
        return sb2.toString();
    }
}
