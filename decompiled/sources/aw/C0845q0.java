package aw;

import p004a3.AbstractC0073a;
import p390q9.AbstractC8554e;

/* JADX INFO: renamed from: aw.q0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0845q0 extends AbstractC8554e {

    /* JADX INFO: renamed from: c */
    public final int f3839c;

    public C0845q0(int i11) {
        this.f3839c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0845q0) && this.f3839c == ((C0845q0) obj).f3839c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3839c);
    }

    public final String toString() {
        return AbstractC0073a.m166r(new StringBuilder("TypeParameter(id="), this.f3839c, ')');
    }
}
