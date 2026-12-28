package p256k2;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: k2.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6282a0 {

    /* JADX INFO: renamed from: a */
    public final C6309w f27765a;

    /* JADX INFO: renamed from: b */
    public final C6309w f27766b;

    /* JADX INFO: renamed from: c */
    public final C6309w f27767c;

    /* JADX INFO: renamed from: d */
    public final C6309w f27768d;

    public C6282a0(C6309w c6309w, C6309w c6309w2, C6309w c6309w3, C6309w c6309w4) {
        this.f27765a = c6309w;
        this.f27766b = c6309w2;
        this.f27767c = c6309w3;
        this.f27768d = c6309w4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C6282a0)) {
            return false;
        }
        C6282a0 c6282a0 = (C6282a0) obj;
        return AbstractC6405j.m14274b(this.f27765a, c6282a0.f27765a) && AbstractC6405j.m14274b(this.f27766b, c6282a0.f27766b) && AbstractC6405j.m14274b(this.f27767c, c6282a0.f27767c) && AbstractC6405j.m14274b(this.f27768d, c6282a0.f27768d);
    }

    public final int hashCode() {
        C6309w c6309w = this.f27765a;
        int iHashCode = (c6309w != null ? c6309w.hashCode() : 0) * 31;
        C6309w c6309w2 = this.f27766b;
        int iHashCode2 = (iHashCode + (c6309w2 != null ? c6309w2.hashCode() : 0)) * 31;
        C6309w c6309w3 = this.f27767c;
        int iHashCode3 = (iHashCode2 + (c6309w3 != null ? c6309w3.hashCode() : 0)) * 31;
        C6309w c6309w4 = this.f27768d;
        return iHashCode3 + (c6309w4 != null ? c6309w4.hashCode() : 0);
    }
}
