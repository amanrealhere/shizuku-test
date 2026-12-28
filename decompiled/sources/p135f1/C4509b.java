package p135f1;

import p004a3.AbstractC0073a;
import p494v2.EnumC10649j;

/* JADX INFO: renamed from: f1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C4509b {

    /* JADX INFO: renamed from: a */
    public final float f22158a;

    public C4509b(float f11) {
        this.f22158a = f11;
    }

    /* JADX INFO: renamed from: a */
    public final int m11928a(int i11, int i12, EnumC10649j enumC10649j) {
        float f11 = (i12 - i11) / 2.0f;
        EnumC10649j enumC10649j2 = EnumC10649j.Ltr;
        float f12 = this.f22158a;
        if (enumC10649j != enumC10649j2) {
            f12 *= -1;
        }
        return Math.round((1 + f12) * f11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4509b) && Float.compare(this.f22158a, ((C4509b) obj).f22158a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f22158a);
    }

    public final String toString() {
        return AbstractC0073a.m165q(new StringBuilder("Horizontal(bias="), this.f22158a, ')');
    }
}
