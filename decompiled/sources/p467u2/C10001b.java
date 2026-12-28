package p467u2;

import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p299m1.AbstractC7044d0;
import p299m1.AbstractC7061m;
import p299m1.C7064p;

/* JADX INFO: renamed from: u2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C10001b implements InterfaceC10010k {

    /* JADX INFO: renamed from: a */
    public final float f40932a;

    public C10001b(AbstractC7061m abstractC7061m, float f11) {
        this.f40932a = f11;
    }

    @Override // p467u2.InterfaceC10010k
    /* JADX INFO: renamed from: a */
    public final long mo19279a() {
        int i11 = C7064p.f30211h;
        return C7064p.f30210g;
    }

    @Override // p467u2.InterfaceC10010k
    /* JADX INFO: renamed from: b */
    public final AbstractC7044d0 mo19280b() {
        return null;
    }

    @Override // p467u2.InterfaceC10010k
    /* JADX INFO: renamed from: c */
    public final float mo19281c() {
        return this.f40932a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10001b) {
            return AbstractC6405j.m14274b(null, null) && Float.compare(this.f40932a, ((C10001b) obj).f40932a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BrushStyle(value=");
        sb2.append((Object) null);
        sb2.append(", alpha=");
        return AbstractC0073a.m165q(sb2, this.f40932a, ')');
    }
}
