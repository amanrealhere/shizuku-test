package p163g0;

import kotlin.jvm.internal.AbstractC6405j;
import p135f1.C4509b;
import p494v2.EnumC10649j;

/* JADX INFO: renamed from: g0.v */
/* JADX INFO: loaded from: classes.dex */
public final class C4987v {

    /* JADX INFO: renamed from: a */
    public final C4509b f23554a;

    public C4987v(C4509b c4509b) {
        this.f23554a = c4509b;
    }

    /* JADX INFO: renamed from: a */
    public final int m12410a(int i11, EnumC10649j enumC10649j) {
        return this.f23554a.m11928a(0, i11, enumC10649j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4987v) && AbstractC6405j.m14274b(this.f23554a, ((C4987v) obj).f23554a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f23554a.f22158a);
    }

    public final String toString() {
        return "HorizontalCrossAxisAlignment(horizontal=" + this.f23554a + ')';
    }
}
