package p028b5;

import a10.C0009b;
import ac.AbstractC0220f;
import ac.C0216b;
import ac.C0231q;
import ac.C0236v;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import p004a3.C0076d;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1010c0 {

    /* JADX INFO: renamed from: g */
    public static final C1010c0 f4253g;

    /* JADX INFO: renamed from: h */
    public static final String f4254h;

    /* JADX INFO: renamed from: i */
    public static final String f4255i;

    /* JADX INFO: renamed from: j */
    public static final String f4256j;

    /* JADX INFO: renamed from: k */
    public static final String f4257k;

    /* JADX INFO: renamed from: l */
    public static final String f4258l;

    /* JADX INFO: renamed from: m */
    public static final String f4259m;

    /* JADX INFO: renamed from: a */
    public final String f4260a;

    /* JADX INFO: renamed from: b */
    public final C1055x f4261b;

    /* JADX INFO: renamed from: c */
    public final C1053w f4262c;

    /* JADX INFO: renamed from: d */
    public final C1019f0 f4263d;

    /* JADX INFO: renamed from: e */
    public final C1045s f4264e;

    /* JADX INFO: renamed from: f */
    public final C1057y f4265f;

    static {
        C1041q c1041q = new C1041q();
        C0216b c0216b = AbstractC0220f.f671b;
        C0231q c0231q = C0231q.f701e;
        List list = Collections.EMPTY_LIST;
        C0231q c0231q2 = C0231q.f701e;
        C1051v c1051v = new C1051v();
        f4253g = new C1010c0("", new C1045s(c1041q), null, new C1053w(c1051v), C1019f0.f4388J, C1057y.f4783d);
        f4254h = Integer.toString(0, 36);
        f4255i = Integer.toString(1, 36);
        f4256j = Integer.toString(2, 36);
        f4257k = Integer.toString(3, 36);
        f4258l = Integer.toString(4, 36);
        f4259m = Integer.toString(5, 36);
    }

    public C1010c0(String str, C1045s c1045s, C1055x c1055x, C1053w c1053w, C1019f0 c1019f0, C1057y c1057y) {
        this.f4260a = str;
        this.f4261b = c1055x;
        this.f4262c = c1053w;
        this.f4263d = c1019f0;
        this.f4264e = c1045s;
        this.f4265f = c1057y;
    }

    /* JADX INFO: renamed from: a */
    public static C1010c0 m2577a(Bundle bundle) {
        C1045s c1045s;
        C1057y c1057y;
        C0236v c0236vM556a;
        C1049u c1049u;
        C1039p c1039p;
        C0231q c0231qM11356g;
        C0231q c0231qM11356g2;
        C1055x c1055x;
        String string = bundle.getString(f4254h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(f4255i);
        C1053w c1053wM2599a = bundle2 == null ? C1053w.f4746f : C1053w.m2599a(bundle2);
        Bundle bundle3 = bundle.getBundle(f4256j);
        C1019f0 c1019f0M2579a = bundle3 == null ? C1019f0.f4388J : C1019f0.m2579a(bundle3);
        Bundle bundle4 = bundle.getBundle(f4257k);
        boolean z9 = false;
        if (bundle4 == null) {
            c1045s = C1045s.f4670p;
        } else {
            C1041q c1041q = new C1041q();
            String str = C1043r.f4652i;
            C1043r c1043r = C1043r.f4651h;
            long j11 = c1043r.f4659a;
            long j12 = c1043r.f4662d;
            long j13 = c1043r.f4660b;
            long jM11367b = AbstractC3933g.m11367b(bundle4.getLong(str, j11));
            AbstractC3927a.m11352c(jM11367b >= 0);
            c1041q.f4640a = jM11367b;
            long jM11367b2 = AbstractC3933g.m11367b(bundle4.getLong(C1043r.f4653j, c1043r.f4661c));
            AbstractC3927a.m11352c(jM11367b2 == Long.MIN_VALUE || jM11367b2 >= 0);
            c1041q.f4641b = jM11367b2;
            c1041q.f4642c = bundle4.getBoolean(C1043r.f4654k, c1043r.f4663e);
            c1041q.f4643d = bundle4.getBoolean(C1043r.f4655l, c1043r.f4664f);
            c1041q.f4644e = bundle4.getBoolean(C1043r.f4656m, c1043r.f4665g);
            long j14 = bundle4.getLong(C1043r.f4657n, j13);
            if (j14 != j13) {
                AbstractC3927a.m11352c(j14 >= 0);
                c1041q.f4640a = j14;
            }
            long j15 = bundle4.getLong(C1043r.f4658o, j12);
            if (j15 != j12) {
                AbstractC3927a.m11352c(j15 == Long.MIN_VALUE || j15 >= 0);
                c1041q.f4641b = j15;
            }
            c1045s = new C1045s(c1041q);
        }
        C1045s c1045s2 = c1045s;
        Bundle bundle5 = bundle.getBundle(f4258l);
        int i11 = 2;
        if (bundle5 == null) {
            c1057y = C1057y.f4783d;
        } else {
            C0076d c0076d = new C0076d(i11, z9);
            c0076d.f178b = (Uri) bundle5.getParcelable(C1057y.f4784e);
            c0076d.f179c = bundle5.getString(C1057y.f4785f);
            c0076d.f180d = bundle5.getBundle(C1057y.f4786g);
            c1057y = new C1057y(c0076d);
        }
        C1057y c1057y2 = c1057y;
        Bundle bundle6 = bundle.getBundle(f4259m);
        if (bundle6 == null) {
            c1055x = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(C1055x.f4763k);
            if (bundle7 == null) {
                c1049u = null;
            } else {
                String string2 = bundle7.getString(C1049u.f4690i);
                string2.getClass();
                UUID uuidFromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(C1049u.f4691j);
                String str2 = C1049u.f4692k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str2);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    c0236vM556a = C0236v.f713s;
                } else {
                    HashMap map = new HashMap();
                    if (bundle9 != bundle8) {
                        for (String str3 : bundle9.keySet()) {
                            String string3 = bundle9.getString(str3);
                            if (string3 != null) {
                                map.put(str3, string3);
                            }
                        }
                    }
                    c0236vM556a = C0236v.m556a(map);
                }
                boolean z11 = bundle7.getBoolean(C1049u.f4693l, false);
                boolean z12 = bundle7.getBoolean(C1049u.f4694m, false);
                boolean z13 = bundle7.getBoolean(C1049u.f4695n, false);
                String str4 = C1049u.f4696o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str4);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                AbstractC0220f abstractC0220fM522s = AbstractC0220f.m522s(arrayList);
                byte[] byteArray = bundle7.getByteArray(C1049u.f4697p);
                C1047t c1047t = new C1047t();
                c1047t.f4674d = uuidFromString;
                c1047t.f4675e = uri;
                c1047t.f4676f = C0236v.m556a(c0236vM556a);
                c1047t.f4671a = z11;
                c1047t.f4673c = z13;
                c1047t.f4672b = z12;
                c1047t.f4677g = AbstractC0220f.m522s(abstractC0220fM522s);
                c1047t.f4678h = byteArray != null ? Arrays.copyOf(byteArray, byteArray.length) : null;
                c1049u = new C1049u(c1047t);
            }
            Bundle bundle10 = bundle6.getBundle(C1055x.f4764l);
            if (bundle10 == null) {
                c1039p = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(C1039p.f4634b);
                uri2.getClass();
                C0009b c0009b = new C0009b(3, z9);
                c0009b.f33b = uri2;
                c1039p = new C1039p(c0009b);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(C1055x.f4765m);
            if (parcelableArrayList == null) {
                C0216b c0216b = AbstractC0220f.f671b;
                c0231qM11356g = C0231q.f701e;
            } else {
                c0231qM11356g = AbstractC3927a.m11356g(new C1029k(1), parcelableArrayList);
            }
            C0231q c0231q = c0231qM11356g;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(C1055x.f4767o);
            if (parcelableArrayList2 == null) {
                C0216b c0216b2 = AbstractC0220f.f671b;
                c0231qM11356g2 = C0231q.f701e;
            } else {
                c0231qM11356g2 = AbstractC3927a.m11356g(new C1029k(2), parcelableArrayList2);
            }
            C0231q c0231q2 = c0231qM11356g2;
            long j16 = bundle6.getLong(C1055x.f4768p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(C1055x.f4761i);
            uri3.getClass();
            c1055x = new C1055x(uri3, bundle6.getString(C1055x.f4762j), c1049u, c1039p, c0231q, bundle6.getString(C1055x.f4766n), c0231q2, j16);
        }
        return new C1010c0(string, c1045s2, c1055x, c1053wM2599a, c1019f0M2579a, c1057y2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1010c0)) {
            return false;
        }
        C1010c0 c1010c0 = (C1010c0) obj;
        String str = c1010c0.f4260a;
        int i11 = AbstractC3933g.f20530a;
        return Objects.equals(this.f4260a, str) && this.f4264e.equals(c1010c0.f4264e) && Objects.equals(this.f4261b, c1010c0.f4261b) && Objects.equals(this.f4262c, c1010c0.f4262c) && Objects.equals(this.f4263d, c1010c0.f4263d) && Objects.equals(this.f4265f, c1010c0.f4265f);
    }

    public final int hashCode() {
        int iHashCode = this.f4260a.hashCode() * 31;
        C1055x c1055x = this.f4261b;
        return this.f4265f.hashCode() + ((this.f4263d.hashCode() + ((this.f4264e.hashCode() + ((this.f4262c.hashCode() + ((iHashCode + (c1055x != null ? c1055x.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }
}
