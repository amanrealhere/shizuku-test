package p295lx;

import mx.C7398f;

/* JADX INFO: renamed from: lx.p0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7007p0 {
    /* JADX INFO: renamed from: a */
    public abstract EnumC6981c1 mo15189a();

    /* JADX INFO: renamed from: b */
    public abstract AbstractC7022x mo15190b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo15191c();

    /* JADX INFO: renamed from: d */
    public abstract AbstractC7007p0 mo15192d(C7398f c7398f);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC7007p0)) {
            return false;
        }
        AbstractC7007p0 abstractC7007p0 = (AbstractC7007p0) obj;
        return mo15191c() == abstractC7007p0.mo15191c() && mo15189a() == abstractC7007p0.mo15189a() && mo15190b().equals(abstractC7007p0.mo15190b());
    }

    public final int hashCode() {
        int iHashCode = mo15189a().hashCode();
        if (AbstractC7027z0.m15237l(mo15190b())) {
            return (iHashCode * 31) + 19;
        }
        return (iHashCode * 31) + (mo15191c() ? 17 : mo15190b().hashCode());
    }

    public final String toString() {
        if (mo15191c()) {
            return "*";
        }
        if (mo15189a() == EnumC6981c1.INVARIANT) {
            return mo15190b().toString();
        }
        return mo15189a() + " " + mo15190b();
    }
}
