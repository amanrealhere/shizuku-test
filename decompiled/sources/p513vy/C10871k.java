package p513vy;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import mu.AbstractC7332o;
import p036bq.C1194e;
import p357ou.C8030a;
import p535wy.AbstractC11571b;

/* JADX INFO: renamed from: vy.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C10871k {

    /* JADX INFO: renamed from: e */
    public static final C10871k f43285e;

    /* JADX INFO: renamed from: f */
    public static final C10871k f43286f;

    /* JADX INFO: renamed from: a */
    public final boolean f43287a;

    /* JADX INFO: renamed from: b */
    public final boolean f43288b;

    /* JADX INFO: renamed from: c */
    public final String[] f43289c;

    /* JADX INFO: renamed from: d */
    public final String[] f43290d;

    static {
        C10867i c10867i = C10867i.f43277r;
        C10867i c10867i2 = C10867i.f43278s;
        C10867i c10867i3 = C10867i.f43279t;
        C10867i c10867i4 = C10867i.f43271l;
        C10867i c10867i5 = C10867i.f43273n;
        C10867i c10867i6 = C10867i.f43272m;
        C10867i c10867i7 = C10867i.f43274o;
        C10867i c10867i8 = C10867i.f43276q;
        C10867i c10867i9 = C10867i.f43275p;
        C10867i[] c10867iArr = {c10867i, c10867i2, c10867i3, c10867i4, c10867i5, c10867i6, c10867i7, c10867i8, c10867i9};
        C10867i[] c10867iArr2 = {c10867i, c10867i2, c10867i3, c10867i4, c10867i5, c10867i6, c10867i7, c10867i8, c10867i9, C10867i.f43269j, C10867i.f43270k, C10867i.f43267h, C10867i.f43268i, C10867i.f43265f, C10867i.f43266g, C10867i.f43264e};
        C1194e c1194e = new C1194e(2);
        c1194e.m2896c((C10867i[]) Arrays.copyOf(c10867iArr, 9));
        EnumC10872k0 enumC10872k0 = EnumC10872k0.TLS_1_3;
        EnumC10872k0 enumC10872k1 = EnumC10872k0.TLS_1_2;
        c1194e.m2898e(enumC10872k0, enumC10872k1);
        c1194e.f5079b = true;
        c1194e.m2894a();
        C1194e c1194e2 = new C1194e(2);
        c1194e2.m2896c((C10867i[]) Arrays.copyOf(c10867iArr2, 16));
        c1194e2.m2898e(enumC10872k0, enumC10872k1);
        c1194e2.f5079b = true;
        f43285e = c1194e2.m2894a();
        C1194e c1194e3 = new C1194e(2);
        c1194e3.m2896c((C10867i[]) Arrays.copyOf(c10867iArr2, 16));
        c1194e3.m2898e(enumC10872k0, enumC10872k1, EnumC10872k0.TLS_1_1, EnumC10872k0.TLS_1_0);
        c1194e3.f5079b = true;
        c1194e3.m2894a();
        f43286f = new C10871k(false, false, null, null);
    }

    public C10871k(boolean z9, boolean z11, String[] strArr, String[] strArr2) {
        this.f43287a = z9;
        this.f43288b = z11;
        this.f43289c = strArr;
        this.f43290d = strArr2;
    }

    /* JADX INFO: renamed from: a */
    public final List m20251a() {
        String[] strArr = this.f43289c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(C10867i.f43261b.m20233c(str));
        }
        return AbstractC7332o.m15762v0(arrayList);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m20252b(SSLSocket sSLSocket) {
        if (!this.f43287a) {
            return false;
        }
        String[] strArr = this.f43290d;
        if (strArr != null && !AbstractC11571b.m20830j(strArr, sSLSocket.getEnabledProtocols(), C8030a.f33998b)) {
            return false;
        }
        String[] strArr2 = this.f43289c;
        return strArr2 == null || AbstractC11571b.m20830j(strArr2, sSLSocket.getEnabledCipherSuites(), C10867i.f43262c);
    }

    /* JADX INFO: renamed from: c */
    public final List m20253c() {
        String[] strArr = this.f43290d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            EnumC10872k0.Companion.getClass();
            arrayList.add(C10870j0.m20250a(str));
        }
        return AbstractC7332o.m15762v0(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C10871k)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C10871k c10871k = (C10871k) obj;
        boolean z9 = c10871k.f43287a;
        boolean z11 = this.f43287a;
        if (z11 != z9) {
            return false;
        }
        if (z11) {
            return Arrays.equals(this.f43289c, c10871k.f43289c) && Arrays.equals(this.f43290d, c10871k.f43290d) && this.f43288b == c10871k.f43288b;
        }
        return true;
    }

    public final int hashCode() {
        if (!this.f43287a) {
            return 17;
        }
        String[] strArr = this.f43289c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f43290d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f43288b ? 1 : 0);
    }

    public final String toString() {
        if (!this.f43287a) {
            return "ConnectionSpec()";
        }
        StringBuilder sb2 = new StringBuilder("ConnectionSpec(cipherSuites=");
        sb2.append(Objects.toString(m20251a(), "[all enabled]"));
        sb2.append(", tlsVersions=");
        sb2.append(Objects.toString(m20253c(), "[all enabled]"));
        sb2.append(", supportsTlsExtensions=");
        return AbstractC2834b.m8497n(sb2, this.f43288b, ')');
    }
}
