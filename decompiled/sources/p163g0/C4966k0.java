package p163g0;

import kotlin.jvm.internal.AbstractC6405j;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;
import p522w9.AbstractC11291s0;

/* JADX INFO: renamed from: g0.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4966k0 implements InterfaceC4996z0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4996z0 f23500a;

    /* JADX INFO: renamed from: b */
    public final int f23501b;

    public C4966k0(C4940a c4940a, int i11) {
        this.f23500a = c4940a;
        this.f23501b = i11;
    }

    @Override // p163g0.InterfaceC4996z0
    /* JADX INFO: renamed from: a */
    public final int mo12374a(InterfaceC10641b interfaceC10641b, EnumC10649j enumC10649j) {
        if (((enumC10649j == EnumC10649j.Ltr ? 8 : 2) & this.f23501b) != 0) {
            return this.f23500a.mo12374a(interfaceC10641b, enumC10649j);
        }
        return 0;
    }

    @Override // p163g0.InterfaceC4996z0
    /* JADX INFO: renamed from: b */
    public final int mo12375b(InterfaceC10641b interfaceC10641b, EnumC10649j enumC10649j) {
        if (((enumC10649j == EnumC10649j.Ltr ? 4 : 1) & this.f23501b) != 0) {
            return this.f23500a.mo12375b(interfaceC10641b, enumC10649j);
        }
        return 0;
    }

    @Override // p163g0.InterfaceC4996z0
    /* JADX INFO: renamed from: c */
    public final int mo12376c(InterfaceC10641b interfaceC10641b) {
        if ((this.f23501b & 16) != 0) {
            return this.f23500a.mo12376c(interfaceC10641b);
        }
        return 0;
    }

    @Override // p163g0.InterfaceC4996z0
    /* JADX INFO: renamed from: d */
    public final int mo12377d(InterfaceC10641b interfaceC10641b) {
        if ((this.f23501b & 32) != 0) {
            return this.f23500a.mo12377d(interfaceC10641b);
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4966k0)) {
            return false;
        }
        C4966k0 c4966k0 = (C4966k0) obj;
        return AbstractC6405j.m14274b(this.f23500a, c4966k0.f23500a) && this.f23501b == c4966k0.f23501b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f23501b) + (this.f23500a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(this.f23500a);
        sb2.append(" only ");
        StringBuilder sb3 = new StringBuilder("WindowInsetsSides(");
        StringBuilder sb4 = new StringBuilder();
        int i11 = this.f23501b;
        int i12 = AbstractC11291s0.f44150a;
        if ((i11 & i12) == i12) {
            AbstractC11291s0.m20553a(sb4, "Start");
        }
        int i13 = AbstractC11291s0.f44152c;
        if ((i11 & i13) == i13) {
            AbstractC11291s0.m20553a(sb4, "Left");
        }
        if ((i11 & 16) == 16) {
            AbstractC11291s0.m20553a(sb4, "Top");
        }
        int i14 = AbstractC11291s0.f44151b;
        if ((i11 & i14) == i14) {
            AbstractC11291s0.m20553a(sb4, "End");
        }
        int i15 = AbstractC11291s0.f44153d;
        if ((i11 & i15) == i15) {
            AbstractC11291s0.m20553a(sb4, "Right");
        }
        if ((i11 & 32) == 32) {
            AbstractC11291s0.m20553a(sb4, "Bottom");
        }
        String string = sb4.toString();
        AbstractC6405j.m14277e(string, "StringBuilder().apply(builderAction).toString()");
        sb3.append(string);
        sb3.append(')');
        sb2.append((Object) sb3.toString());
        sb2.append(')');
        return sb2.toString();
    }
}
