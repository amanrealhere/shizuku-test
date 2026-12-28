package p028b5;

import ac.AbstractC0220f;
import ac.C0216b;
import ac.C0218d;
import android.net.Uri;
import co.AbstractC1708a;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.x */
/* JADX INFO: loaded from: classes.dex */
public final class C1055x {

    /* JADX INFO: renamed from: i */
    public static final String f4761i;

    /* JADX INFO: renamed from: j */
    public static final String f4762j;

    /* JADX INFO: renamed from: k */
    public static final String f4763k;

    /* JADX INFO: renamed from: l */
    public static final String f4764l;

    /* JADX INFO: renamed from: m */
    public static final String f4765m;

    /* JADX INFO: renamed from: n */
    public static final String f4766n;

    /* JADX INFO: renamed from: o */
    public static final String f4767o;

    /* JADX INFO: renamed from: p */
    public static final String f4768p;

    /* JADX INFO: renamed from: a */
    public final Uri f4769a;

    /* JADX INFO: renamed from: b */
    public final String f4770b;

    /* JADX INFO: renamed from: c */
    public final C1049u f4771c;

    /* JADX INFO: renamed from: d */
    public final C1039p f4772d;

    /* JADX INFO: renamed from: e */
    public final List f4773e;

    /* JADX INFO: renamed from: f */
    public final String f4774f;

    /* JADX INFO: renamed from: g */
    public final AbstractC0220f f4775g;

    /* JADX INFO: renamed from: h */
    public final long f4776h;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4761i = Integer.toString(0, 36);
        f4762j = Integer.toString(1, 36);
        f4763k = Integer.toString(2, 36);
        f4764l = Integer.toString(3, 36);
        f4765m = Integer.toString(4, 36);
        f4766n = Integer.toString(5, 36);
        f4767o = Integer.toString(6, 36);
        f4768p = Integer.toString(7, 36);
    }

    public C1055x(Uri uri, String str, C1049u c1049u, C1039p c1039p, List list, String str2, AbstractC0220f abstractC0220f, long j11) {
        this.f4769a = uri;
        this.f4770b = AbstractC1026i0.m2582c(str);
        this.f4771c = c1049u;
        this.f4772d = c1039p;
        this.f4773e = list;
        this.f4774f = str2;
        this.f4775g = abstractC0220f;
        C0216b c0216b = AbstractC0220f.f671b;
        AbstractC1708a.m3538b(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i11 = 0;
        int i12 = 0;
        while (i11 < abstractC0220f.size()) {
            C1007b0 c1007b0 = (C1007b0) abstractC0220f.get(i11);
            C1004a0 c1004a0 = new C1004a0();
            c1004a0.f4178c = c1007b0.f4207a;
            c1004a0.f4179d = c1007b0.f4208b;
            c1004a0.f4180e = c1007b0.f4209c;
            c1004a0.f4176a = c1007b0.f4210d;
            c1004a0.f4177b = c1007b0.f4211e;
            c1004a0.f4181f = c1007b0.f4212f;
            c1004a0.f4182g = c1007b0.f4213g;
            C1059z c1059z = new C1059z(c1004a0);
            int i13 = i12 + 1;
            int iM512d = C0218d.m512d(objArrCopyOf.length, i13);
            if (iM512d > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM512d);
            }
            objArrCopyOf[i12] = c1059z;
            i11++;
            i12 = i13;
        }
        AbstractC0220f.m520q(i12, objArrCopyOf);
        this.f4776h = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1055x)) {
            return false;
        }
        C1055x c1055x = (C1055x) obj;
        if (!this.f4769a.equals(c1055x.f4769a)) {
            return false;
        }
        String str = c1055x.f4770b;
        int i11 = AbstractC3933g.f20530a;
        return Objects.equals(this.f4770b, str) && Objects.equals(this.f4771c, c1055x.f4771c) && Objects.equals(this.f4772d, c1055x.f4772d) && this.f4773e.equals(c1055x.f4773e) && Objects.equals(this.f4774f, c1055x.f4774f) && this.f4775g.equals(c1055x.f4775g) && Long.valueOf(this.f4776h).equals(Long.valueOf(c1055x.f4776h));
    }

    public final int hashCode() {
        int iHashCode = this.f4769a.hashCode() * 31;
        String str = this.f4770b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C1049u c1049u = this.f4771c;
        int iHashCode3 = (iHashCode2 + (c1049u == null ? 0 : c1049u.hashCode())) * 31;
        C1039p c1039p = this.f4772d;
        int iHashCode4 = (this.f4773e.hashCode() + ((iHashCode3 + (c1039p == null ? 0 : c1039p.hashCode())) * 31)) * 31;
        String str2 = this.f4774f;
        return (int) ((((long) ((this.f4775g.hashCode() + ((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31)) * 31) + this.f4776h);
    }
}
