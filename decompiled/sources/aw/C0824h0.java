package aw;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: aw.h0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0824h0 extends AbstractC0815e0 {

    /* JADX INFO: renamed from: a */
    public final String f3806a;

    public C0824h0(String value) {
        AbstractC6405j.m14278f(value, "value");
        this.f3806a = value;
    }

    @Override // aw.AbstractC0815e0
    /* JADX INFO: renamed from: a */
    public final Object mo2316a() {
        return this.f3806a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0824h0) && AbstractC6405j.m14274b(this.f3806a, ((C0824h0) obj).f3806a);
    }

    public final int hashCode() {
        return this.f3806a.hashCode();
    }
}
