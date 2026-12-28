package p028b5;

import ac.AbstractC0220f;
import android.text.TextUtils;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: b5.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1033m {

    /* JADX INFO: renamed from: K */
    public static final C1033m f4537K = new C1033m(new C1031l());

    /* JADX INFO: renamed from: L */
    public static final String f4538L = Integer.toString(0, 36);

    /* JADX INFO: renamed from: M */
    public static final String f4539M = Integer.toString(1, 36);

    /* JADX INFO: renamed from: N */
    public static final String f4540N = Integer.toString(2, 36);

    /* JADX INFO: renamed from: O */
    public static final String f4541O = Integer.toString(3, 36);

    /* JADX INFO: renamed from: P */
    public static final String f4542P = Integer.toString(4, 36);

    /* JADX INFO: renamed from: Q */
    public static final String f4543Q = Integer.toString(5, 36);

    /* JADX INFO: renamed from: R */
    public static final String f4544R = Integer.toString(6, 36);

    /* JADX INFO: renamed from: S */
    public static final String f4545S = Integer.toString(7, 36);

    /* JADX INFO: renamed from: T */
    public static final String f4546T = Integer.toString(8, 36);

    /* JADX INFO: renamed from: U */
    public static final String f4547U = Integer.toString(9, 36);

    /* JADX INFO: renamed from: V */
    public static final String f4548V = Integer.toString(10, 36);

    /* JADX INFO: renamed from: W */
    public static final String f4549W = Integer.toString(11, 36);

    /* JADX INFO: renamed from: X */
    public static final String f4550X = Integer.toString(12, 36);

    /* JADX INFO: renamed from: Y */
    public static final String f4551Y = Integer.toString(13, 36);

    /* JADX INFO: renamed from: Z */
    public static final String f4552Z = Integer.toString(14, 36);

    /* JADX INFO: renamed from: a0 */
    public static final String f4553a0 = Integer.toString(15, 36);

    /* JADX INFO: renamed from: b0 */
    public static final String f4554b0 = Integer.toString(16, 36);

    /* JADX INFO: renamed from: c0 */
    public static final String f4555c0 = Integer.toString(17, 36);

    /* JADX INFO: renamed from: d0 */
    public static final String f4556d0 = Integer.toString(18, 36);

    /* JADX INFO: renamed from: e0 */
    public static final String f4557e0 = Integer.toString(19, 36);

    /* JADX INFO: renamed from: f0 */
    public static final String f4558f0 = Integer.toString(20, 36);

    /* JADX INFO: renamed from: g0 */
    public static final String f4559g0 = Integer.toString(21, 36);

    /* JADX INFO: renamed from: h0 */
    public static final String f4560h0 = Integer.toString(22, 36);

    /* JADX INFO: renamed from: i0 */
    public static final String f4561i0 = Integer.toString(23, 36);

    /* JADX INFO: renamed from: j0 */
    public static final String f4562j0 = Integer.toString(24, 36);

    /* JADX INFO: renamed from: k0 */
    public static final String f4563k0 = Integer.toString(25, 36);

    /* JADX INFO: renamed from: l0 */
    public static final String f4564l0 = Integer.toString(26, 36);

    /* JADX INFO: renamed from: m0 */
    public static final String f4565m0 = Integer.toString(27, 36);

    /* JADX INFO: renamed from: n0 */
    public static final String f4566n0 = Integer.toString(28, 36);

    /* JADX INFO: renamed from: o0 */
    public static final String f4567o0 = Integer.toString(29, 36);

    /* JADX INFO: renamed from: p0 */
    public static final String f4568p0 = Integer.toString(30, 36);

    /* JADX INFO: renamed from: q0 */
    public static final String f4569q0 = Integer.toString(31, 36);

    /* JADX INFO: renamed from: r0 */
    public static final String f4570r0 = Integer.toString(32, 36);

    /* JADX INFO: renamed from: s0 */
    public static final String f4571s0 = Integer.toString(33, 36);

    /* JADX INFO: renamed from: A */
    public final int f4572A;

    /* JADX INFO: renamed from: B */
    public final int f4573B;

    /* JADX INFO: renamed from: C */
    public final int f4574C;

    /* JADX INFO: renamed from: D */
    public final int f4575D;

    /* JADX INFO: renamed from: E */
    public final int f4576E;

    /* JADX INFO: renamed from: F */
    public final int f4577F;

    /* JADX INFO: renamed from: G */
    public final int f4578G;

    /* JADX INFO: renamed from: H */
    public final int f4579H;

    /* JADX INFO: renamed from: I */
    public final int f4580I;

    /* JADX INFO: renamed from: J */
    public int f4581J;

    /* JADX INFO: renamed from: a */
    public final String f4582a;

    /* JADX INFO: renamed from: b */
    public final String f4583b;

    /* JADX INFO: renamed from: c */
    public final AbstractC0220f f4584c;

    /* JADX INFO: renamed from: d */
    public final String f4585d;

    /* JADX INFO: renamed from: e */
    public final int f4586e;

    /* JADX INFO: renamed from: f */
    public final int f4587f;

    /* JADX INFO: renamed from: g */
    public final int f4588g;

    /* JADX INFO: renamed from: h */
    public final int f4589h;

    /* JADX INFO: renamed from: i */
    public final int f4590i;

    /* JADX INFO: renamed from: j */
    public final int f4591j;

    /* JADX INFO: renamed from: k */
    public final String f4592k;

    /* JADX INFO: renamed from: l */
    public final C1024h0 f4593l;

    /* JADX INFO: renamed from: m */
    public final String f4594m;

    /* JADX INFO: renamed from: n */
    public final String f4595n;

    /* JADX INFO: renamed from: o */
    public final int f4596o;

    /* JADX INFO: renamed from: p */
    public final List f4597p;

    /* JADX INFO: renamed from: q */
    public final C1025i f4598q;

    /* JADX INFO: renamed from: r */
    public final long f4599r;

    /* JADX INFO: renamed from: s */
    public final int f4600s;

    /* JADX INFO: renamed from: t */
    public final int f4601t;

    /* JADX INFO: renamed from: u */
    public final float f4602u;

    /* JADX INFO: renamed from: v */
    public final int f4603v;

    /* JADX INFO: renamed from: w */
    public final float f4604w;

    /* JADX INFO: renamed from: x */
    public final byte[] f4605x;

    /* JADX INFO: renamed from: y */
    public final int f4606y;

    /* JADX INFO: renamed from: z */
    public final C1018f f4607z;

    public C1033m(C1031l c1031l) {
        boolean z9;
        String str;
        this.f4582a = c1031l.f4506a;
        String strM11368c = AbstractC3933g.m11368c(c1031l.f4509d);
        this.f4585d = strM11368c;
        if (c1031l.f4508c.isEmpty() && c1031l.f4507b != null) {
            this.f4584c = AbstractC0220f.m523v(new C1037o(strM11368c, c1031l.f4507b));
            this.f4583b = c1031l.f4507b;
        } else if (c1031l.f4508c.isEmpty() || c1031l.f4507b != null) {
            if (!c1031l.f4508c.isEmpty() || c1031l.f4507b != null) {
                int i11 = 0;
                while (true) {
                    if (i11 >= c1031l.f4508c.size()) {
                        z9 = false;
                        break;
                    } else {
                        if (((C1037o) c1031l.f4508c.get(i11)).f4632b.equals(c1031l.f4507b)) {
                            z9 = true;
                            break;
                        }
                        i11++;
                    }
                }
            } else {
                z9 = true;
                break;
            }
            AbstractC3927a.m11354e(z9);
            this.f4584c = c1031l.f4508c;
            this.f4583b = c1031l.f4507b;
        } else {
            AbstractC0220f abstractC0220f = c1031l.f4508c;
            this.f4584c = abstractC0220f;
            Iterator it = abstractC0220f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = ((C1037o) abstractC0220f.get(0)).f4632b;
                    break;
                }
                C1037o c1037o = (C1037o) it.next();
                if (TextUtils.equals(c1037o.f4631a, strM11368c)) {
                    str = c1037o.f4632b;
                    break;
                }
            }
            this.f4583b = str;
        }
        this.f4586e = c1031l.f4510e;
        int i12 = c1031l.f4512g;
        if (!(i12 == 0 || (c1031l.f4511f & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) != 0)) {
            throw new IllegalStateException("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set");
        }
        this.f4587f = c1031l.f4511f;
        this.f4588g = i12;
        int i13 = c1031l.f4513h;
        this.f4589h = i13;
        int i14 = c1031l.f4514i;
        this.f4590i = i14;
        this.f4591j = i14 != -1 ? i14 : i13;
        this.f4592k = c1031l.f4515j;
        this.f4593l = c1031l.f4516k;
        this.f4594m = c1031l.f4517l;
        this.f4595n = c1031l.f4518m;
        this.f4596o = c1031l.f4519n;
        List list = c1031l.f4520o;
        this.f4597p = list == null ? Collections.EMPTY_LIST : list;
        C1025i c1025i = c1031l.f4521p;
        this.f4598q = c1025i;
        this.f4599r = c1031l.f4522q;
        this.f4600s = c1031l.f4523r;
        this.f4601t = c1031l.f4524s;
        this.f4602u = c1031l.f4525t;
        int i15 = c1031l.f4526u;
        this.f4603v = i15 == -1 ? 0 : i15;
        float f11 = c1031l.f4527v;
        this.f4604w = f11 == -1.0f ? 1.0f : f11;
        this.f4605x = c1031l.f4528w;
        this.f4606y = c1031l.f4529x;
        this.f4607z = c1031l.f4530y;
        this.f4572A = c1031l.f4531z;
        this.f4573B = c1031l.f4498A;
        this.f4574C = c1031l.f4499B;
        int i16 = c1031l.f4500C;
        this.f4575D = i16 == -1 ? 0 : i16;
        int i17 = c1031l.f4501D;
        this.f4576E = i17 != -1 ? i17 : 0;
        this.f4577F = c1031l.f4502E;
        this.f4578G = c1031l.f4503F;
        this.f4579H = c1031l.f4504G;
        int i18 = c1031l.f4505H;
        if (i18 != 0 || c1025i == null) {
            this.f4580I = i18;
        } else {
            this.f4580I = 1;
        }
    }

    public final boolean equals(Object obj) {
        int i11;
        if (this == obj) {
            return true;
        }
        if (obj != null && C1033m.class == obj.getClass()) {
            C1033m c1033m = (C1033m) obj;
            List list = c1033m.f4597p;
            int i12 = this.f4581J;
            if ((i12 == 0 || (i11 = c1033m.f4581J) == 0 || i12 == i11) && this.f4586e == c1033m.f4586e && this.f4587f == c1033m.f4587f && this.f4588g == c1033m.f4588g && this.f4589h == c1033m.f4589h && this.f4590i == c1033m.f4590i && this.f4596o == c1033m.f4596o && this.f4599r == c1033m.f4599r && this.f4600s == c1033m.f4600s && this.f4601t == c1033m.f4601t && this.f4603v == c1033m.f4603v && this.f4606y == c1033m.f4606y && this.f4572A == c1033m.f4572A && this.f4573B == c1033m.f4573B && this.f4574C == c1033m.f4574C && this.f4575D == c1033m.f4575D && this.f4576E == c1033m.f4576E && this.f4577F == c1033m.f4577F && this.f4578G == c1033m.f4578G && this.f4579H == c1033m.f4579H && this.f4580I == c1033m.f4580I && Float.compare(this.f4602u, c1033m.f4602u) == 0 && Float.compare(this.f4604w, c1033m.f4604w) == 0 && Objects.equals(this.f4582a, c1033m.f4582a) && Objects.equals(this.f4583b, c1033m.f4583b) && this.f4584c.equals(c1033m.f4584c) && Objects.equals(this.f4592k, c1033m.f4592k) && Objects.equals(this.f4594m, c1033m.f4594m) && Objects.equals(this.f4595n, c1033m.f4595n) && Objects.equals(this.f4585d, c1033m.f4585d) && Arrays.equals(this.f4605x, c1033m.f4605x) && Objects.equals(this.f4593l, c1033m.f4593l) && Objects.equals(this.f4607z, c1033m.f4607z) && Objects.equals(this.f4598q, c1033m.f4598q)) {
                List list2 = this.f4597p;
                if (list2.size() == list.size()) {
                    for (int i13 = 0; i13 < list2.size(); i13++) {
                        if (Arrays.equals((byte[]) list2.get(i13), (byte[]) list.get(i13))) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f4581J == 0) {
            String str = this.f4582a;
            int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f4583b;
            int iHashCode2 = (this.f4584c.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
            String str3 = this.f4585d;
            int iHashCode3 = (((((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f4586e) * 31) + this.f4587f) * 31) + this.f4588g) * 31) + this.f4589h) * 31) + this.f4590i) * 31;
            String str4 = this.f4592k;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            C1024h0 c1024h0 = this.f4593l;
            int iHashCode5 = (iHashCode4 + (c1024h0 == null ? 0 : c1024h0.hashCode())) * 961;
            String str5 = this.f4594m;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f4595n;
            this.f4581J = ((((((((((((((((((((Float.floatToIntBits(this.f4604w) + ((((Float.floatToIntBits(this.f4602u) + ((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.f4596o) * 31) + ((int) this.f4599r)) * 31) + this.f4600s) * 31) + this.f4601t) * 31)) * 31) + this.f4603v) * 31)) * 31) + this.f4606y) * 31) + this.f4572A) * 31) + this.f4573B) * 31) + this.f4574C) * 31) + this.f4575D) * 31) + this.f4576E) * 31) + this.f4577F) * 31) + this.f4578G) * 31) + this.f4579H) * 31) + this.f4580I;
        }
        return this.f4581J;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Format(");
        sb2.append(this.f4582a);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(this.f4583b);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(this.f4594m);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(this.f4595n);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(this.f4592k);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(this.f4591j);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(this.f4585d);
        sb2.append(", [");
        sb2.append(this.f4600s);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(this.f4601t);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(this.f4602u);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(this.f4607z);
        sb2.append("], [");
        sb2.append(this.f4572A);
        sb2.append(ArcCommonLog.TAG_COMMA);
        return AbstractC6317a.m14169m(sb2, this.f4573B, "])");
    }
}
