package p250jw;

import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import p295lx.AbstractC6977b0;
import p295lx.EnumC7023x0;

/* JADX INFO: renamed from: jw.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6199a {

    /* JADX INFO: renamed from: a */
    public final EnumC7023x0 f27542a;

    /* JADX INFO: renamed from: b */
    public final EnumC6200b f27543b;

    /* JADX INFO: renamed from: c */
    public final boolean f27544c;

    /* JADX INFO: renamed from: d */
    public final boolean f27545d;

    /* JADX INFO: renamed from: e */
    public final Set f27546e;

    /* JADX INFO: renamed from: f */
    public final AbstractC6977b0 f27547f;

    public C6199a(EnumC7023x0 howThisTypeIsUsed, EnumC6200b flexibility, boolean z9, boolean z11, Set set, AbstractC6977b0 abstractC6977b0) {
        AbstractC6405j.m14278f(howThisTypeIsUsed, "howThisTypeIsUsed");
        AbstractC6405j.m14278f(flexibility, "flexibility");
        this.f27542a = howThisTypeIsUsed;
        this.f27543b = flexibility;
        this.f27544c = z9;
        this.f27545d = z11;
        this.f27546e = set;
        this.f27547f = abstractC6977b0;
    }

    /* JADX INFO: renamed from: a */
    public static C6199a m14008a(C6199a c6199a, EnumC6200b enumC6200b, boolean z9, Set set, AbstractC6977b0 abstractC6977b0, int i11) {
        EnumC7023x0 howThisTypeIsUsed = c6199a.f27542a;
        if ((i11 & 2) != 0) {
            enumC6200b = c6199a.f27543b;
        }
        EnumC6200b flexibility = enumC6200b;
        if ((i11 & 4) != 0) {
            z9 = c6199a.f27544c;
        }
        boolean z11 = z9;
        boolean z12 = c6199a.f27545d;
        if ((i11 & 16) != 0) {
            set = c6199a.f27546e;
        }
        Set set2 = set;
        if ((i11 & 32) != 0) {
            abstractC6977b0 = c6199a.f27547f;
        }
        c6199a.getClass();
        AbstractC6405j.m14278f(howThisTypeIsUsed, "howThisTypeIsUsed");
        AbstractC6405j.m14278f(flexibility, "flexibility");
        return new C6199a(howThisTypeIsUsed, flexibility, z11, z12, set2, abstractC6977b0);
    }

    /* JADX INFO: renamed from: b */
    public final C6199a m14009b(EnumC6200b flexibility) {
        AbstractC6405j.m14278f(flexibility, "flexibility");
        return m14008a(this, flexibility, false, null, null, 61);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6199a)) {
            return false;
        }
        C6199a c6199a = (C6199a) obj;
        return AbstractC6405j.m14274b(c6199a.f27547f, this.f27547f) && c6199a.f27542a == this.f27542a && c6199a.f27543b == this.f27543b && c6199a.f27544c == this.f27544c && c6199a.f27545d == this.f27545d;
    }

    public final int hashCode() {
        AbstractC6977b0 abstractC6977b0 = this.f27547f;
        int iHashCode = abstractC6977b0 != null ? abstractC6977b0.hashCode() : 0;
        int iHashCode2 = this.f27542a.hashCode() + (iHashCode * 31) + iHashCode;
        int iHashCode3 = this.f27543b.hashCode() + (iHashCode2 * 31) + iHashCode2;
        int i11 = (iHashCode3 * 31) + (this.f27544c ? 1 : 0) + iHashCode3;
        return (i11 * 31) + (this.f27545d ? 1 : 0) + i11;
    }

    public final String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.f27542a + ", flexibility=" + this.f27543b + ", isRaw=" + this.f27544c + ", isForAnnotationParameter=" + this.f27545d + ", visitedTypeParameters=" + this.f27546e + ", defaultType=" + this.f27547f + ')';
    }

    public /* synthetic */ C6199a(EnumC7023x0 enumC7023x0, boolean z9, boolean z11, Set set, int i11) {
        this(enumC7023x0, EnumC6200b.INFLEXIBLE, (i11 & 4) != 0 ? false : z9, (i11 & 8) != 0 ? false : z11, (i11 & 16) != 0 ? null : set, null);
    }
}
