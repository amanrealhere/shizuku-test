package p208i2;

import kotlin.jvm.internal.AbstractC6405j;
import lu.InterfaceC6856e;

/* JADX INFO: renamed from: i2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C5604a {

    /* JADX INFO: renamed from: a */
    public final String f25576a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6856e f25577b;

    public C5604a(String str, InterfaceC6856e interfaceC6856e) {
        this.f25576a = str;
        this.f25577b = interfaceC6856e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5604a)) {
            return false;
        }
        C5604a c5604a = (C5604a) obj;
        return AbstractC6405j.m14274b(this.f25576a, c5604a.f25576a) && AbstractC6405j.m14274b(this.f25577b, c5604a.f25577b);
    }

    public final int hashCode() {
        String str = this.f25576a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        InterfaceC6856e interfaceC6856e = this.f25577b;
        return iHashCode + (interfaceC6856e != null ? interfaceC6856e.hashCode() : 0);
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.f25576a + ", action=" + this.f25577b + ')';
    }
}
