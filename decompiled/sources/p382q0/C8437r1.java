package p382q0;

import kotlin.jvm.internal.AbstractC6405j;
import p273l0.C6472d;

/* JADX INFO: renamed from: q0.r1 */
/* JADX INFO: loaded from: classes.dex */
public final class C8437r1 {

    /* JADX INFO: renamed from: a */
    public final C6472d f35792a;

    /* JADX INFO: renamed from: b */
    public final C6472d f35793b;

    /* JADX INFO: renamed from: c */
    public final C6472d f35794c;

    /* JADX INFO: renamed from: d */
    public final C6472d f35795d;

    /* JADX INFO: renamed from: e */
    public final C6472d f35796e;

    public C8437r1() {
        C6472d c6472d = AbstractC8433q1.f35777a;
        C6472d c6472d2 = AbstractC8433q1.f35778b;
        C6472d c6472d3 = AbstractC8433q1.f35779c;
        C6472d c6472d4 = AbstractC8433q1.f35780d;
        C6472d c6472d5 = AbstractC8433q1.f35781e;
        this.f35792a = c6472d;
        this.f35793b = c6472d2;
        this.f35794c = c6472d3;
        this.f35795d = c6472d4;
        this.f35796e = c6472d5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8437r1)) {
            return false;
        }
        C8437r1 c8437r1 = (C8437r1) obj;
        return AbstractC6405j.m14274b(this.f35792a, c8437r1.f35792a) && AbstractC6405j.m14274b(this.f35793b, c8437r1.f35793b) && AbstractC6405j.m14274b(this.f35794c, c8437r1.f35794c) && AbstractC6405j.m14274b(this.f35795d, c8437r1.f35795d) && AbstractC6405j.m14274b(this.f35796e, c8437r1.f35796e);
    }

    public final int hashCode() {
        return this.f35796e.hashCode() + ((this.f35795d.hashCode() + ((this.f35794c.hashCode() + ((this.f35793b.hashCode() + (this.f35792a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.f35792a + ", small=" + this.f35793b + ", medium=" + this.f35794c + ", large=" + this.f35795d + ", extraLarge=" + this.f35796e + ')';
    }
}
