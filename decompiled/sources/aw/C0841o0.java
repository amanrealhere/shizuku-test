package aw;

import kotlin.jvm.internal.AbstractC6405j;
import p390q9.AbstractC8554e;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: aw.o0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0841o0 extends AbstractC8554e {

    /* JADX INFO: renamed from: c */
    public final String f3837c;

    public C0841o0(String name) {
        AbstractC6405j.m14278f(name, "name");
        this.f3837c = name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0841o0) && AbstractC6405j.m14274b(this.f3837c, ((C0841o0) obj).f3837c);
    }

    public final int hashCode() {
        return this.f3837c.hashCode();
    }

    public final String toString() {
        return AbstractC8471a.m17550k(new StringBuilder("Class(name="), this.f3837c, ')');
    }
}
