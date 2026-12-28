package p494v2;

import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: v2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C10642c implements InterfaceC10641b {

    /* JADX INFO: renamed from: a */
    public final float f42515a;

    /* JADX INFO: renamed from: b */
    public final float f42516b;

    public C10642c(float f11, float f12) {
        this.f42515a = f11;
        this.f42516b = f12;
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: J */
    public final float mo117J() {
        return this.f42516b;
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: b */
    public final float mo122b() {
        return this.f42515a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10642c)) {
            return false;
        }
        C10642c c10642c = (C10642c) obj;
        return Float.compare(this.f42515a, c10642c.f42515a) == 0 && Float.compare(this.f42516b, c10642c.f42516b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f42516b) + (Float.hashCode(this.f42515a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DensityImpl(density=");
        sb2.append(this.f42515a);
        sb2.append(", fontScale=");
        return AbstractC0073a.m165q(sb2, this.f42516b, ')');
    }
}
