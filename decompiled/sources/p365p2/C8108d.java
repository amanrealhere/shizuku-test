package p365p2;

import aq.C0725b;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p041c1.AbstractC1329n;
import p256k2.C6284b0;
import p256k2.C6285c;
import p522w9.AbstractC11346v1;
import p522w9.AbstractC11375wc;

/* JADX INFO: renamed from: p2.d */
/* JADX INFO: loaded from: classes.dex */
public final class C8108d {

    /* JADX INFO: renamed from: a */
    public final C6285c f34293a;

    /* JADX INFO: renamed from: b */
    public final long f34294b;

    /* JADX INFO: renamed from: c */
    public final C6284b0 f34295c;

    static {
        C0725b c0725b = AbstractC1329n.f5463a;
    }

    public C8108d(C6285c c6285c, long j11) {
        this.f34293a = c6285c;
        int length = c6285c.f27776a.length();
        int i11 = C6284b0.f27774c;
        int i12 = (int) (j11 >> 32);
        int iM20596c = AbstractC11346v1.m20596c(i12, 0, length);
        int i13 = (int) (SeslTokenColorPrimitives.basic_token_gray_white & j11);
        int iM20596c2 = AbstractC11346v1.m20596c(i13, 0, length);
        this.f34294b = (iM20596c == i12 && iM20596c2 == i13) ? j11 : AbstractC11375wc.m20632a(iM20596c, iM20596c2);
        this.f34295c = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8108d)) {
            return false;
        }
        C8108d c8108d = (C8108d) obj;
        long j11 = c8108d.f34294b;
        int i11 = C6284b0.f27774c;
        return this.f34294b == j11 && AbstractC6405j.m14274b(this.f34295c, c8108d.f34295c) && AbstractC6405j.m14274b(this.f34293a, c8108d.f34293a);
    }

    public final int hashCode() {
        int iHashCode = this.f34293a.hashCode() * 31;
        int i11 = C6284b0.f27774c;
        int iM153e = AbstractC0073a.m153e(iHashCode, this.f34294b, 31);
        C6284b0 c6284b0 = this.f34295c;
        return iM153e + (c6284b0 != null ? Long.hashCode(c6284b0.f27775a) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.f34293a) + "', selection=" + ((Object) C6284b0.m14125a(this.f34294b)) + ", composition=" + this.f34295c + ')';
    }
}
