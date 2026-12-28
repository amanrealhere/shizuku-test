package com.sec.spac.shaded.google.protobuf;

import java.util.List;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.e0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3443e0 implements Cloneable {

    /* JADX INFO: renamed from: a */
    public final AbstractC3455h0 f19180a;

    /* JADX INFO: renamed from: b */
    public AbstractC3455h0 f19181b;

    public AbstractC3443e0(AbstractC3455h0 abstractC3455h0) {
        this.f19180a = abstractC3455h0;
        if (abstractC3455h0.m10576k()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f19181b = abstractC3455h0.m10578m();
    }

    /* JADX INFO: renamed from: d */
    public static void m10464d(AbstractC3455h0 abstractC3455h0, AbstractC3455h0 abstractC3455h1) {
        C3468k1 c3468k1 = C3468k1.f19234c;
        c3468k1.getClass();
        c3468k1.m10638a(abstractC3455h0.getClass()).mo10492a(abstractC3455h0, abstractC3455h1);
    }

    /* JADX INFO: renamed from: e */
    public static void m10465e(int i11, List list) {
        String str = "Element at index " + (list.size() - i11) + " is null.";
        for (int size = list.size() - 1; size >= i11; size--) {
            list.remove(size);
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC3455h0 m10466a() {
        AbstractC3455h0 abstractC3455h0M10467b = m10467b();
        abstractC3455h0M10467b.getClass();
        if (AbstractC3455h0.m10570j(abstractC3455h0M10467b, true)) {
            return abstractC3455h0M10467b;
        }
        throw new C3523z1();
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC3455h0 m10467b() {
        if (!this.f19181b.m10576k()) {
            return this.f19181b;
        }
        AbstractC3455h0 abstractC3455h0 = this.f19181b;
        abstractC3455h0.getClass();
        C3468k1 c3468k1 = C3468k1.f19234c;
        c3468k1.getClass();
        c3468k1.m10638a(abstractC3455h0.getClass()).mo10493b(abstractC3455h0);
        abstractC3455h0.m10577l();
        return this.f19181b;
    }

    /* JADX INFO: renamed from: c */
    public final void m10468c() {
        if (this.f19181b.m10576k()) {
            return;
        }
        AbstractC3455h0 abstractC3455h0M10578m = this.f19180a.m10578m();
        m10464d(abstractC3455h0M10578m, this.f19181b);
        this.f19181b = abstractC3455h0M10578m;
    }

    public final Object clone() {
        AbstractC3443e0 abstractC3443e0 = (AbstractC3443e0) this.f19180a.mo2151g(EnumC3451g0.NEW_BUILDER);
        abstractC3443e0.f19181b = m10467b();
        return abstractC3443e0;
    }
}
