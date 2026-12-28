package lc;

import aq.C0726b0;
import com.samsung.android.motionphoto.utils.p066ex.Constants;
import p342oc.C7869q;
import p373pc.InterfaceC8220e;
import p392qc.C8561b;
import p522w9.AbstractC11080gg;
import p545x9.AbstractC11828o6;
import p545x9.AbstractC11840p6;

/* JADX INFO: renamed from: lc.j */
/* JADX INFO: loaded from: classes.dex */
public final class C6711j extends AbstractC6709i implements Comparable {

    /* JADX INFO: renamed from: b */
    public final C7869q f29295b;

    /* JADX INFO: renamed from: c */
    public final C6701e f29296c;

    public C6711j(C7869q c7869q, int i11, C0726b0 c0726b0, InterfaceC8220e interfaceC8220e) {
        super(i11);
        if (c7869q == null) {
            throw new NullPointerException("method == null");
        }
        this.f29295b = c7869q;
        this.f29296c = new C6701e(c7869q, c0726b0, (i11 & 8) != 0, interfaceC8220e);
    }

    @Override // p392qc.InterfaceC8568i
    /* JADX INFO: renamed from: a */
    public final String mo13896a() {
        return this.f29295b.mo13896a();
    }

    @Override // lc.AbstractC6709i
    /* JADX INFO: renamed from: c */
    public final int mo14851c(C6703f c6703f, C8561b c8561b, int i11, int i12) {
        C6723v c6723v = c6703f.f29281i;
        C7869q c7869q = this.f29295b;
        int iM14863l = c6723v.m14863l(c7869q);
        int i13 = iM14863l - i11;
        C6701e c6701e = this.f29296c;
        int iM14868f = c6701e == null ? 0 : c6701e.m14868f();
        boolean z9 = iM14868f != 0;
        int i14 = this.f29292a;
        if (z9 != ((i14 & Constants.XMP_RESERVED_SIZE) == 0)) {
            throw new UnsupportedOperationException("code vs. access_flags mismatch");
        }
        if (c8561b.m17661d()) {
            c8561b.m17659b(0, String.format("  [%x] %s", Integer.valueOf(i12), c7869q.mo13896a()));
            c8561b.m17659b(AbstractC11840p6.m21151a(i13), "    method_idx:   ".concat(AbstractC11828o6.m21130c(iM14863l)));
            c8561b.m17659b(AbstractC11840p6.m21151a(i14), "    access_flags: " + AbstractC11080gg.m20394a(i14, 204287, 3));
            c8561b.m17659b(AbstractC11840p6.m21151a(iM14868f), "    code_off:     ".concat(AbstractC11828o6.m21130c(iM14868f)));
        }
        c8561b.m17669m(i13);
        c8561b.m17669m(i14);
        c8561b.m17669m(iM14868f);
        return iM14863l;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f29295b.compareTo(((C6711j) obj).f29295b);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C6711j) && this.f29295b.compareTo(((C6711j) obj).f29295b) == 0;
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer(100);
        stringBuffer.append(C6711j.class.getName());
        stringBuffer.append('{');
        stringBuffer.append(AbstractC11828o6.m21129b(this.f29292a));
        stringBuffer.append(' ');
        stringBuffer.append(this.f29295b);
        C6701e c6701e = this.f29296c;
        if (c6701e != null) {
            stringBuffer.append(' ');
            stringBuffer.append(c6701e);
        }
        stringBuffer.append('}');
        return stringBuffer.toString();
    }
}
