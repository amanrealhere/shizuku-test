package p028b5;

import ac.C0231q;
import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import p084d5.AbstractC3927a;

/* JADX INFO: renamed from: b5.v0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1052v0 {

    /* JADX INFO: renamed from: A */
    public static final String f4715A;

    /* JADX INFO: renamed from: B */
    public static final String f4716B;

    /* JADX INFO: renamed from: C */
    public static final String f4717C;

    /* JADX INFO: renamed from: D */
    public static final String f4718D;

    /* JADX INFO: renamed from: E */
    public static final String f4719E;

    /* JADX INFO: renamed from: p */
    public static final Object f4720p = new Object();

    /* JADX INFO: renamed from: q */
    public static final Object f4721q = new Object();

    /* JADX INFO: renamed from: r */
    public static final C1010c0 f4722r;

    /* JADX INFO: renamed from: s */
    public static final String f4723s;

    /* JADX INFO: renamed from: t */
    public static final String f4724t;

    /* JADX INFO: renamed from: u */
    public static final String f4725u;

    /* JADX INFO: renamed from: v */
    public static final String f4726v;

    /* JADX INFO: renamed from: w */
    public static final String f4727w;

    /* JADX INFO: renamed from: x */
    public static final String f4728x;

    /* JADX INFO: renamed from: y */
    public static final String f4729y;

    /* JADX INFO: renamed from: z */
    public static final String f4730z;

    /* JADX INFO: renamed from: b */
    public Object f4732b;

    /* JADX INFO: renamed from: d */
    public long f4734d;

    /* JADX INFO: renamed from: e */
    public long f4735e;

    /* JADX INFO: renamed from: f */
    public long f4736f;

    /* JADX INFO: renamed from: g */
    public boolean f4737g;

    /* JADX INFO: renamed from: h */
    public boolean f4738h;

    /* JADX INFO: renamed from: i */
    public C1053w f4739i;

    /* JADX INFO: renamed from: j */
    public boolean f4740j;

    /* JADX INFO: renamed from: k */
    public long f4741k;

    /* JADX INFO: renamed from: l */
    public long f4742l;

    /* JADX INFO: renamed from: m */
    public int f4743m;

    /* JADX INFO: renamed from: n */
    public int f4744n;

    /* JADX INFO: renamed from: o */
    public long f4745o;

    /* JADX INFO: renamed from: a */
    public Object f4731a = f4720p;

    /* JADX INFO: renamed from: c */
    public C1010c0 f4733c = f4722r;

    static {
        C1055x c1055x;
        C1041q c1041q = new C1041q();
        C1047t c1047t = new C1047t();
        List list = Collections.EMPTY_LIST;
        C0231q c0231q = C0231q.f701e;
        C1051v c1051v = new C1051v();
        C1057y c1057y = C1057y.f4783d;
        Uri uri = Uri.EMPTY;
        AbstractC3927a.m11354e(((Uri) c1047t.f4675e) == null || ((UUID) c1047t.f4674d) != null);
        C1049u c1049u = null;
        if (uri != null) {
            if (((UUID) c1047t.f4674d) != null) {
                c1049u = new C1049u(c1047t);
            }
            c1055x = new C1055x(uri, null, c1049u, null, list, null, c0231q, -9223372036854775807L);
        } else {
            c1055x = null;
        }
        f4722r = new C1010c0("androidx.media3.common.Timeline", new C1045s(c1041q), c1055x, new C1053w(c1051v), C1019f0.f4388J, c1057y);
        f4723s = Integer.toString(1, 36);
        f4724t = Integer.toString(2, 36);
        f4725u = Integer.toString(3, 36);
        f4726v = Integer.toString(4, 36);
        f4727w = Integer.toString(5, 36);
        f4728x = Integer.toString(6, 36);
        f4729y = Integer.toString(7, 36);
        f4730z = Integer.toString(8, 36);
        f4715A = Integer.toString(9, 36);
        f4716B = Integer.toString(10, 36);
        f4717C = Integer.toString(11, 36);
        f4718D = Integer.toString(12, 36);
        f4719E = Integer.toString(13, 36);
    }

    /* JADX INFO: renamed from: a */
    public final void m2598a(Object obj, C1010c0 c1010c0, long j11, long j12, long j13, boolean z9, boolean z11, C1053w c1053w, long j14, long j15, int i11, int i12, long j16) {
        this.f4731a = obj;
        this.f4733c = c1010c0 != null ? c1010c0 : f4722r;
        if (c1010c0 != null) {
            C1055x c1055x = c1010c0.f4261b;
        }
        this.f4732b = null;
        this.f4734d = j11;
        this.f4735e = j12;
        this.f4736f = j13;
        this.f4737g = z9;
        this.f4738h = z11;
        this.f4739i = c1053w;
        this.f4741k = j14;
        this.f4742l = j15;
        this.f4743m = i11;
        this.f4744n = i12;
        this.f4745o = j16;
        this.f4740j = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C1052v0.class.equals(obj.getClass())) {
            return false;
        }
        C1052v0 c1052v0 = (C1052v0) obj;
        return Objects.equals(this.f4731a, c1052v0.f4731a) && Objects.equals(this.f4733c, c1052v0.f4733c) && Objects.equals(this.f4739i, c1052v0.f4739i) && this.f4734d == c1052v0.f4734d && this.f4735e == c1052v0.f4735e && this.f4736f == c1052v0.f4736f && this.f4737g == c1052v0.f4737g && this.f4738h == c1052v0.f4738h && this.f4740j == c1052v0.f4740j && this.f4741k == c1052v0.f4741k && this.f4742l == c1052v0.f4742l && this.f4743m == c1052v0.f4743m && this.f4744n == c1052v0.f4744n && this.f4745o == c1052v0.f4745o;
    }

    public final int hashCode() {
        int iHashCode = (this.f4733c.hashCode() + ((this.f4731a.hashCode() + 217) * 31)) * 961;
        C1053w c1053w = this.f4739i;
        int iHashCode2 = c1053w == null ? 0 : c1053w.hashCode();
        long j11 = this.f4734d;
        int i11 = (((iHashCode + iHashCode2) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f4735e;
        int i12 = (i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        long j13 = this.f4736f;
        int i13 = (((((((i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31) + (this.f4737g ? 1 : 0)) * 31) + (this.f4738h ? 1 : 0)) * 31) + (this.f4740j ? 1 : 0)) * 31;
        long j14 = this.f4741k;
        int i14 = (i13 + ((int) (j14 ^ (j14 >>> 32)))) * 31;
        long j15 = this.f4742l;
        int i15 = (((((i14 + ((int) (j15 ^ (j15 >>> 32)))) * 31) + this.f4743m) * 31) + this.f4744n) * 31;
        long j16 = this.f4745o;
        return i15 + ((int) (j16 ^ (j16 >>> 32)));
    }
}
