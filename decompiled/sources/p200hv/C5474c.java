package p200hv;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: hv.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5474c extends AbstractC5472a {
    static {
        new C5474c((char) 1, (char) 0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5474c)) {
            return false;
        }
        char c11 = this.f25213a;
        char c12 = this.f25214b;
        if (AbstractC6405j.m14279g(c11, c12) > 0) {
            C5474c c5474c = (C5474c) obj;
            if (AbstractC6405j.m14279g(c5474c.f25213a, c5474c.f25214b) > 0) {
                return true;
            }
        }
        C5474c c5474c2 = (C5474c) obj;
        return c11 == c5474c2.f25213a && c12 == c5474c2.f25214b;
    }

    public final int hashCode() {
        char c11 = this.f25213a;
        char c12 = this.f25214b;
        if (AbstractC6405j.m14279g(c11, c12) > 0) {
            return -1;
        }
        return (c11 * 31) + c12;
    }

    public final String toString() {
        return this.f25213a + ".." + this.f25214b;
    }
}
