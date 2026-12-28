package zw;

import kotlin.jvm.internal.AbstractC6405j;
import p295lx.AbstractC7022x;

/* JADX INFO: renamed from: zw.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C13206r extends AbstractC13208t {

    /* JADX INFO: renamed from: a */
    public final AbstractC7022x f48438a;

    public C13206r(AbstractC7022x abstractC7022x) {
        this.f48438a = abstractC7022x;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C13206r) && AbstractC6405j.m14274b(this.f48438a, ((C13206r) obj).f48438a);
    }

    public final int hashCode() {
        return this.f48438a.hashCode();
    }

    public final String toString() {
        return "LocalClass(type=" + this.f48438a + ')';
    }
}
