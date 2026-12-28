package p494v2;

import p004a3.AbstractC0073a;
import p518w2.InterfaceC10921a;

/* JADX INFO: renamed from: v2.k */
/* JADX INFO: loaded from: classes.dex */
public final class C10650k implements InterfaceC10921a {

    /* JADX INFO: renamed from: a */
    public final float f42529a;

    public C10650k(float f11) {
        this.f42529a = f11;
    }

    @Override // p518w2.InterfaceC10921a
    /* JADX INFO: renamed from: a */
    public final float mo19977a(float f11) {
        return f11 / this.f42529a;
    }

    @Override // p518w2.InterfaceC10921a
    /* JADX INFO: renamed from: b */
    public final float mo19978b(float f11) {
        return f11 * this.f42529a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C10650k) && Float.compare(this.f42529a, ((C10650k) obj).f42529a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f42529a);
    }

    public final String toString() {
        return AbstractC0073a.m165q(new StringBuilder("LinearFontScaleConverter(fontScale="), this.f42529a, ')');
    }
}
