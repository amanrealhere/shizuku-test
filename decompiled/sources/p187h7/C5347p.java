package p187h7;

import kotlin.jvm.internal.AbstractC6405j;
import p606z6.EnumC13047l0;

/* JADX INFO: renamed from: h7.p */
/* JADX INFO: loaded from: classes.dex */
public final class C5347p {

    /* JADX INFO: renamed from: a */
    public String f24749a;

    /* JADX INFO: renamed from: b */
    public EnumC13047l0 f24750b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5347p)) {
            return false;
        }
        C5347p c5347p = (C5347p) obj;
        return AbstractC6405j.m14274b(this.f24749a, c5347p.f24749a) && this.f24750b == c5347p.f24750b;
    }

    public final int hashCode() {
        return this.f24750b.hashCode() + (this.f24749a.hashCode() * 31);
    }

    public final String toString() {
        return "IdAndState(id=" + this.f24749a + ", state=" + this.f24750b + ')';
    }
}
