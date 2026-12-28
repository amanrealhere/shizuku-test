package aw;

import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: aw.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0812d0 extends AbstractC0837m0 {

    /* JADX INFO: renamed from: a */
    public final String f3795a;

    public C0812d0(String className) {
        AbstractC6405j.m14278f(className, "className");
        this.f3795a = className;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0812d0) && AbstractC6405j.m14274b(this.f3795a, ((C0812d0) obj).f3795a);
    }

    public final int hashCode() {
        return this.f3795a.hashCode();
    }

    public final String toString() {
        return AbstractC8471a.m17550k(new StringBuilder("KClassValue("), this.f3795a, ')');
    }
}
