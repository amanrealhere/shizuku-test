package p467u2;

import p299m1.AbstractC7044d0;
import p299m1.C7064p;

/* JADX INFO: renamed from: u2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C10002c implements InterfaceC10010k {

    /* JADX INFO: renamed from: a */
    public final long f40933a;

    public C10002c(long j11) {
        this.f40933a = j11;
        if (j11 == 16) {
            throw new IllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
        }
    }

    @Override // p467u2.InterfaceC10010k
    /* JADX INFO: renamed from: a */
    public final long mo19279a() {
        return this.f40933a;
    }

    @Override // p467u2.InterfaceC10010k
    /* JADX INFO: renamed from: b */
    public final AbstractC7044d0 mo19280b() {
        return null;
    }

    @Override // p467u2.InterfaceC10010k
    /* JADX INFO: renamed from: c */
    public final float mo19281c() {
        return C7064p.m15308d(this.f40933a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C10002c) && C7064p.m15307c(this.f40933a, ((C10002c) obj).f40933a);
    }

    public final int hashCode() {
        int i11 = C7064p.f30211h;
        return Long.hashCode(this.f40933a);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) C7064p.m15313i(this.f40933a)) + ')';
    }
}
