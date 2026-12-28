package p312n1;

import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: n1.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7440c {

    /* JADX INFO: renamed from: a */
    public final String f31138a;

    /* JADX INFO: renamed from: b */
    public final long f31139b;

    /* JADX INFO: renamed from: c */
    public final int f31140c;

    public AbstractC7440c(int i11, long j11, String str) {
        this.f31138a = str;
        this.f31139b = j11;
        this.f31140c = i11;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i11 < -1 || i11 > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract float mo15966a(int i11);

    /* JADX INFO: renamed from: b */
    public abstract float mo15967b(int i11);

    /* JADX INFO: renamed from: c */
    public boolean mo15968c() {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public abstract long mo15969d(float f11, float f12, float f13);

    /* JADX INFO: renamed from: e */
    public abstract float mo15970e(float f11, float f12, float f13);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC7440c abstractC7440c = (AbstractC7440c) obj;
        if (this.f31140c == abstractC7440c.f31140c && AbstractC6405j.m14274b(this.f31138a, abstractC7440c.f31138a)) {
            return AbstractC7439b.m15964a(this.f31139b, abstractC7440c.f31139b);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public abstract long mo15971f(float f11, float f12, float f13, float f14, AbstractC7440c abstractC7440c);

    public int hashCode() {
        int iHashCode = this.f31138a.hashCode() * 31;
        int i11 = AbstractC7439b.f31137e;
        return AbstractC0073a.m153e(iHashCode, this.f31139b, 31) + this.f31140c;
    }

    public final String toString() {
        return this.f31138a + " (id=" + this.f31140c + ", model=" + ((Object) AbstractC7439b.m15965b(this.f31139b)) + ')';
    }
}
