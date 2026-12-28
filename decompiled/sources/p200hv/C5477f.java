package p200hv;

import bv.InterfaceC1205a;
import p578y9.AbstractC12602r1;

/* JADX INFO: renamed from: hv.f */
/* JADX INFO: loaded from: classes2.dex */
public class C5477f implements Iterable, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final int f25222a;

    /* JADX INFO: renamed from: b */
    public final int f25223b;

    /* JADX INFO: renamed from: c */
    public final int f25224c;

    public C5477f(int i11, int i12, int i13) {
        if (i13 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i13 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f25222a = i11;
        this.f25223b = AbstractC12602r1.m22135a(i11, i12, i13);
        this.f25224c = i13;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final C5478g iterator() {
        return new C5478g(this.f25222a, this.f25223b, this.f25224c);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C5477f)) {
            return false;
        }
        if (isEmpty() && ((C5477f) obj).isEmpty()) {
            return true;
        }
        C5477f c5477f = (C5477f) obj;
        return this.f25222a == c5477f.f25222a && this.f25223b == c5477f.f25223b && this.f25224c == c5477f.f25224c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f25222a * 31) + this.f25223b) * 31) + this.f25224c;
    }

    public boolean isEmpty() {
        int i11 = this.f25224c;
        int i12 = this.f25223b;
        int i13 = this.f25222a;
        if (i11 > 0) {
            return i13 > i12;
        }
        return i13 < i12;
    }

    public String toString() {
        StringBuilder sb2;
        int i11 = this.f25223b;
        int i12 = this.f25222a;
        int i13 = this.f25224c;
        if (i13 > 0) {
            sb2 = new StringBuilder();
            sb2.append(i12);
            sb2.append("..");
            sb2.append(i11);
            sb2.append(" step ");
        } else {
            sb2 = new StringBuilder();
            sb2.append(i12);
            sb2.append(" downTo ");
            sb2.append(i11);
            sb2.append(" step ");
            i13 = -i13;
        }
        sb2.append(i13);
        return sb2.toString();
    }
}
