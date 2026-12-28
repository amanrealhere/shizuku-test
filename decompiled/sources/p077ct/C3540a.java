package p077ct;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ct.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3540a {

    /* JADX INFO: renamed from: a */
    public final String f19333a;

    public C3540a(String str) {
        this.f19333a = str;
        if (str.length() == 0) {
            throw new IllegalStateException("Name can't be blank");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C3540a.class == obj.getClass() && AbstractC6405j.m14274b(this.f19333a, ((C3540a) obj).f19333a);
    }

    public final int hashCode() {
        return this.f19333a.hashCode();
    }

    public final String toString() {
        return "AttributeKey: " + this.f19333a;
    }
}
