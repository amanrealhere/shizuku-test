package p623zx;

import java.io.Serializable;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12151a;
import p578y9.AbstractC12688vf;

/* JADX INFO: renamed from: zx.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C13215a implements Comparable, Serializable {

    /* JADX INFO: renamed from: c */
    public static final C13215a f48441c = new C13215a(0, 0);

    /* JADX INFO: renamed from: a */
    public final long f48442a;

    /* JADX INFO: renamed from: b */
    public final long f48443b;

    public C13215a(long j11, long j12) {
        this.f48442a = j11;
        this.f48443b = j12;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C13215a other = (C13215a) obj;
        AbstractC6405j.m14278f(other, "other");
        long j11 = other.f48442a;
        long j12 = this.f48442a;
        return j12 != j11 ? Long.compareUnsigned(j12, j11) : Long.compareUnsigned(this.f48443b, other.f48443b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13215a)) {
            return false;
        }
        C13215a c13215a = (C13215a) obj;
        return this.f48442a == c13215a.f48442a && this.f48443b == c13215a.f48443b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f48442a ^ this.f48443b);
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        AbstractC12688vf.m22206b(this.f48442a, bArr, 0, 0, 4);
        bArr[8] = 45;
        AbstractC12688vf.m22206b(this.f48442a, bArr, 9, 4, 6);
        bArr[13] = 45;
        AbstractC12688vf.m22206b(this.f48442a, bArr, 14, 6, 8);
        bArr[18] = 45;
        AbstractC12688vf.m22206b(this.f48443b, bArr, 19, 0, 2);
        bArr[23] = 45;
        AbstractC12688vf.m22206b(this.f48443b, bArr, 24, 2, 8);
        return new String(bArr, AbstractC12151a.f46090a);
    }
}
