package p467u2;

import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: u2.l */
/* JADX INFO: loaded from: classes.dex */
public final class C10011l {

    /* JADX INFO: renamed from: c */
    public static final C10011l f40946c = new C10011l(1.0f, 0.0f);

    /* JADX INFO: renamed from: a */
    public final float f40947a;

    /* JADX INFO: renamed from: b */
    public final float f40948b;

    public C10011l(float f11, float f12) {
        this.f40947a = f11;
        this.f40948b = f12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10011l)) {
            return false;
        }
        C10011l c10011l = (C10011l) obj;
        return this.f40947a == c10011l.f40947a && this.f40948b == c10011l.f40948b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f40948b) + (Float.hashCode(this.f40947a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextGeometricTransform(scaleX=");
        sb2.append(this.f40947a);
        sb2.append(", skewX=");
        return AbstractC0073a.m165q(sb2, this.f40948b, ')');
    }
}
