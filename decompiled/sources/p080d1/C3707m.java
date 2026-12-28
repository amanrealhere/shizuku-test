package p080d1;

import bv.InterfaceC1205a;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.ArrayList;
import java.util.Iterator;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p534wx.AbstractC11565m;

/* JADX INFO: renamed from: d1.m */
/* JADX INFO: loaded from: classes.dex */
public final class C3707m implements Iterable, InterfaceC1205a {

    /* JADX INFO: renamed from: e */
    public static final C3707m f19846e = new C3707m(0, 0, 0, null);

    /* JADX INFO: renamed from: a */
    public final long f19847a;

    /* JADX INFO: renamed from: b */
    public final long f19848b;

    /* JADX INFO: renamed from: c */
    public final int f19849c;

    /* JADX INFO: renamed from: d */
    public final int[] f19850d;

    public C3707m(long j11, long j12, int i11, int[] iArr) {
        this.f19847a = j11;
        this.f19848b = j12;
        this.f19849c = i11;
        this.f19850d = iArr;
    }

    /* JADX INFO: renamed from: e */
    public final C3707m m10955e(C3707m c3707m) {
        int[] iArr;
        C3707m c3707m2 = f19846e;
        if (c3707m == c3707m2) {
            return this;
        }
        if (this == c3707m2) {
            return c3707m2;
        }
        int i11 = c3707m.f19849c;
        int i12 = c3707m.f19849c;
        int[] iArr2 = c3707m.f19850d;
        long j11 = c3707m.f19848b;
        long j12 = c3707m.f19847a;
        int i13 = this.f19849c;
        if (i11 == i13 && iArr2 == (iArr = this.f19850d)) {
            return new C3707m(this.f19847a & (~j12), this.f19848b & (~j11), i13, iArr);
        }
        if (iArr2 != null) {
            for (int i14 : iArr2) {
                this = this.m10956f(i14);
            }
        }
        if (j11 != 0) {
            for (int i15 = 0; i15 < 64; i15++) {
                if (((1 << i15) & j11) != 0) {
                    this = this.m10956f(i15 + i12);
                }
            }
        }
        if (j12 != 0) {
            for (int i16 = 0; i16 < 64; i16++) {
                if (((1 << i16) & j12) != 0) {
                    this = this.m10956f(i16 + 64 + i12);
                }
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final C3707m m10956f(int i11) {
        int[] iArr;
        int iM10990b;
        int i12 = this.f19849c;
        int i13 = i11 - i12;
        if (i13 >= 0 && i13 < 64) {
            long j11 = 1 << i13;
            long j12 = this.f19848b;
            if ((j12 & j11) != 0) {
                return new C3707m(this.f19847a, j12 & (~j11), i12, this.f19850d);
            }
        } else if (i13 >= 64 && i13 < 128) {
            long j13 = 1 << (i13 - 64);
            long j14 = this.f19847a;
            if ((j14 & j13) != 0) {
                return new C3707m((~j13) & j14, this.f19848b, i12, this.f19850d);
            }
        } else if (i13 < 0 && (iArr = this.f19850d) != null && (iM10990b = AbstractC3715u.m10990b(i11, iArr)) >= 0) {
            int length = iArr.length;
            int i14 = length - 1;
            if (i14 == 0) {
                return new C3707m(this.f19847a, this.f19848b, this.f19849c, null);
            }
            int[] iArr2 = new int[i14];
            if (iM10990b > 0) {
                AbstractC7329l.m15692i(0, 0, iArr, iArr2, iM10990b);
            }
            if (iM10990b < i14) {
                AbstractC7329l.m15692i(iM10990b, iM10990b + 1, iArr, iArr2, length);
            }
            return new C3707m(this.f19847a, this.f19848b, this.f19849c, iArr2);
        }
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m10957h(int i11) {
        int[] iArr;
        int i12 = i11 - this.f19849c;
        if (i12 >= 0 && i12 < 64) {
            return (this.f19848b & (1 << i12)) != 0;
        }
        if (i12 < 64 || i12 >= 128) {
            return i12 <= 0 && (iArr = this.f19850d) != null && AbstractC3715u.m10990b(i11, iArr) >= 0;
        }
        return (this.f19847a & (1 << (i12 - 64))) != 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return AbstractC11565m.m20820a(new C3706l(this, null));
    }

    /* JADX INFO: renamed from: j */
    public final C3707m m10958j(C3707m c3707m) {
        int[] iArr;
        C3707m c3707mM10959k = this;
        C3707m c3707mM10959k2 = c3707m;
        C3707m c3707m2 = f19846e;
        if (c3707mM10959k2 == c3707m2) {
            return c3707mM10959k;
        }
        if (c3707mM10959k == c3707m2) {
            return c3707mM10959k2;
        }
        int i11 = c3707mM10959k2.f19849c;
        int i12 = c3707mM10959k2.f19849c;
        int[] iArr2 = c3707mM10959k2.f19850d;
        long j11 = c3707mM10959k2.f19848b;
        long j12 = c3707mM10959k2.f19847a;
        long j13 = c3707mM10959k.f19848b;
        long j14 = c3707mM10959k.f19847a;
        int i13 = c3707mM10959k.f19849c;
        if (i11 == i13 && iArr2 == (iArr = c3707mM10959k.f19850d)) {
            return new C3707m(j14 | j12, j13 | j11, i13, iArr);
        }
        int i14 = 0;
        int[] iArr3 = c3707mM10959k.f19850d;
        if (iArr3 != null) {
            if (iArr2 != null) {
                for (int i15 : iArr2) {
                    c3707mM10959k = c3707mM10959k.m10959k(i15);
                }
            }
            if (j11 != 0) {
                for (int i16 = 0; i16 < 64; i16++) {
                    if (((1 << i16) & j11) != 0) {
                        c3707mM10959k = c3707mM10959k.m10959k(i16 + i12);
                    }
                }
            }
            if (j12 != 0) {
                while (i14 < 64) {
                    if (((1 << i14) & j12) != 0) {
                        c3707mM10959k = c3707mM10959k.m10959k(i14 + 64 + i12);
                    }
                    i14++;
                }
            }
            return c3707mM10959k;
        }
        if (iArr3 != null) {
            for (int i17 : iArr3) {
                c3707mM10959k2 = c3707mM10959k2.m10959k(i17);
            }
        }
        int i18 = c3707mM10959k.f19849c;
        if (j13 != 0) {
            for (int i19 = 0; i19 < 64; i19++) {
                if (((1 << i19) & j13) != 0) {
                    c3707mM10959k2 = c3707mM10959k2.m10959k(i19 + i18);
                }
            }
        }
        if (j14 != 0) {
            while (i14 < 64) {
                if (((1 << i14) & j14) != 0) {
                    c3707mM10959k2 = c3707mM10959k2.m10959k(i14 + 64 + i18);
                }
                i14++;
            }
        }
        return c3707mM10959k2;
    }

    /* JADX INFO: renamed from: k */
    public final C3707m m10959k(int i11) {
        int i12;
        long j11;
        int i13 = this.f19849c;
        int i14 = i11 - i13;
        long j12 = this.f19847a;
        long j13 = this.f19848b;
        int[] iArr = this.f19850d;
        if (i14 >= 0 && i14 < 64) {
            long j14 = 1 << i14;
            if ((j13 & j14) == 0) {
                return new C3707m(j12, j13 | j14, i13, iArr);
            }
        } else if (i14 >= 64 && i14 < 128) {
            long j15 = 1 << (i14 - 64);
            if ((j12 & j15) == 0) {
                return new C3707m(j15 | j12, j13, i13, iArr);
            }
        } else if (i14 < 128) {
            if (iArr == null) {
                return new C3707m(j12, j13, i13, new int[]{i11});
            }
            int iM10990b = AbstractC3715u.m10990b(i11, iArr);
            if (iM10990b < 0) {
                int i15 = -(iM10990b + 1);
                int length = iArr.length;
                int[] iArr2 = new int[length + 1];
                AbstractC7329l.m15692i(0, 0, iArr, iArr2, i15);
                AbstractC7329l.m15692i(i15 + 1, i15, iArr, iArr2, length);
                iArr2[i15] = i11;
                return new C3707m(this.f19847a, this.f19848b, this.f19849c, iArr2);
            }
        } else if (!m10957h(i11)) {
            int i16 = ((i11 + 1) / 64) * 64;
            int i17 = this.f19849c;
            ArrayList arrayList = null;
            long j16 = j12;
            while (true) {
                if (i17 >= i16) {
                    i12 = i17;
                    j11 = j13;
                    break;
                }
                if (j13 != 0) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        if (iArr != null) {
                            for (int i18 : iArr) {
                                arrayList.add(Integer.valueOf(i18));
                            }
                        }
                    }
                    for (int i19 = 0; i19 < 64; i19++) {
                        if ((j13 & (1 << i19)) != 0) {
                            arrayList.add(Integer.valueOf(i19 + i17));
                        }
                    }
                }
                if (j16 == 0) {
                    i12 = i16;
                    j11 = 0;
                    break;
                }
                i17 += 64;
                j13 = j16;
                j16 = 0;
            }
            return new C3707m(j16, j11, i12, arrayList != null ? AbstractC7332o.m15760u0(arrayList) : iArr).m10959k(i11);
        }
        return this;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(" [");
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append((CharSequence) "");
        int size = arrayList.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = arrayList.get(i12);
            i11++;
            if (i11 > 1) {
                sb3.append((CharSequence) ArcCommonLog.TAG_COMMA);
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb3.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb3.append(((Character) obj).charValue());
            } else {
                sb3.append((CharSequence) String.valueOf(obj));
            }
        }
        sb3.append((CharSequence) "");
        sb2.append(sb3.toString());
        sb2.append(']');
        return sb2.toString();
    }
}
