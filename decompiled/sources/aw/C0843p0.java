package aw;

import kotlin.jvm.internal.AbstractC6405j;
import p390q9.AbstractC8554e;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: aw.p0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0843p0 extends AbstractC8554e {

    /* JADX INFO: renamed from: c */
    public final String f3838c;

    public C0843p0(String name) {
        AbstractC6405j.m14278f(name, "name");
        this.f3838c = name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0843p0) && AbstractC6405j.m14274b(this.f3838c, ((C0843p0) obj).f3838c);
    }

    public final int hashCode() {
        return this.f3838c.hashCode();
    }

    public final String toString() {
        return AbstractC8471a.m17550k(new StringBuilder("TypeAlias(name="), this.f3838c, ')');
    }
}
