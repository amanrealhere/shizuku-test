package h00;

import java.security.Permission;
import java.util.HashSet;

/* JADX INFO: renamed from: h00.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C5246k extends Permission {

    /* JADX INFO: renamed from: a */
    public final HashSet f24425a;

    public C5246k(String str) {
        super(str);
        HashSet hashSet = new HashSet();
        this.f24425a = hashSet;
        hashSet.add(str);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C5246k) && this.f24425a.equals(((C5246k) obj).f24425a);
    }

    @Override // java.security.Permission
    public final String getActions() {
        return this.f24425a.toString();
    }

    public final int hashCode() {
        return this.f24425a.hashCode();
    }

    @Override // java.security.Permission
    public final boolean implies(Permission permission) {
        if (!(permission instanceof C5246k)) {
            return false;
        }
        C5246k c5246k = (C5246k) permission;
        return getName().equals(c5246k.getName()) || this.f24425a.containsAll(c5246k.f24425a);
    }
}
