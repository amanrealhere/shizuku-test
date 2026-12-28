package p333o1;

import kotlin.jvm.internal.AbstractC6405j;
import p274l1.C6521f;
import p299m1.InterfaceC7062n;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;

/* JADX INFO: renamed from: o1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C7762a {

    /* JADX INFO: renamed from: a */
    public InterfaceC10641b f32510a;

    /* JADX INFO: renamed from: b */
    public EnumC10649j f32511b;

    /* JADX INFO: renamed from: c */
    public InterfaceC7062n f32512c;

    /* JADX INFO: renamed from: d */
    public long f32513d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7762a)) {
            return false;
        }
        C7762a c7762a = (C7762a) obj;
        return AbstractC6405j.m14274b(this.f32510a, c7762a.f32510a) && this.f32511b == c7762a.f32511b && AbstractC6405j.m14274b(this.f32512c, c7762a.f32512c) && C6521f.m14536a(this.f32513d, c7762a.f32513d);
    }

    public final int hashCode() {
        return Long.hashCode(this.f32513d) + ((this.f32512c.hashCode() + ((this.f32511b.hashCode() + (this.f32510a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DrawParams(density=" + this.f32510a + ", layoutDirection=" + this.f32511b + ", canvas=" + this.f32512c + ", size=" + ((Object) C6521f.m14541f(this.f32513d)) + ')';
    }
}
