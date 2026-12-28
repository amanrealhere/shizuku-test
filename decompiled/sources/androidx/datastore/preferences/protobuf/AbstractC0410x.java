package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.x */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0410x implements Cloneable {

    /* JADX INFO: renamed from: a */
    public final AbstractC0341a0 f1752a;

    /* JADX INFO: renamed from: b */
    public AbstractC0341a0 f1753b;

    public AbstractC0410x(AbstractC0341a0 abstractC0341a0) {
        this.f1752a = abstractC0341a0;
        if (abstractC0341a0.m893g()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f1753b = abstractC0341a0.m895i();
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC0341a0 m1228a() {
        AbstractC0341a0 abstractC0341a0M1229b = m1229b();
        abstractC0341a0M1229b.getClass();
        if (AbstractC0341a0.m890f(abstractC0341a0M1229b, true)) {
            return abstractC0341a0M1229b;
        }
        throw new C0370j1();
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC0341a0 m1229b() {
        if (!this.f1753b.m893g()) {
            return this.f1753b;
        }
        AbstractC0341a0 abstractC0341a0 = this.f1753b;
        abstractC0341a0.getClass();
        C0342a1 c0342a1 = C0342a1.f1611c;
        c0342a1.getClass();
        c0342a1.m897a(abstractC0341a0.getClass()).mo906b(abstractC0341a0);
        abstractC0341a0.m894h();
        return this.f1753b;
    }

    /* JADX INFO: renamed from: c */
    public final void m1230c() {
        if (this.f1753b.m893g()) {
            return;
        }
        AbstractC0341a0 abstractC0341a0M895i = this.f1752a.m895i();
        AbstractC0341a0 abstractC0341a0 = this.f1753b;
        C0342a1 c0342a1 = C0342a1.f1611c;
        c0342a1.getClass();
        c0342a1.m897a(abstractC0341a0M895i.getClass()).mo905a(abstractC0341a0M895i, abstractC0341a0);
        this.f1753b = abstractC0341a0M895i;
    }

    public final Object clone() {
        AbstractC0410x abstractC0410x = (AbstractC0410x) this.f1752a.mo892c(EnumC0416z.NEW_BUILDER);
        abstractC0410x.f1753b = m1229b();
        return abstractC0410x;
    }
}
