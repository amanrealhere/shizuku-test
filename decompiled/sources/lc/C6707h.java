package lc;

import p342oc.C7860h;
import p392qc.C8561b;
import p522w9.AbstractC11080gg;
import p545x9.AbstractC11828o6;
import p545x9.AbstractC11840p6;

/* JADX INFO: renamed from: lc.h */
/* JADX INFO: loaded from: classes.dex */
public final class C6707h extends AbstractC6709i implements Comparable {

    /* JADX INFO: renamed from: b */
    public final C7860h f29291b;

    public C6707h(C7860h c7860h, int i11) {
        super(i11);
        if (c7860h == null) {
            throw new NullPointerException("field == null");
        }
        this.f29291b = c7860h;
    }

    @Override // p392qc.InterfaceC8568i
    /* JADX INFO: renamed from: a */
    public final String mo13896a() {
        return this.f29291b.mo13896a();
    }

    @Override // lc.AbstractC6709i
    /* JADX INFO: renamed from: c */
    public final int mo14851c(C6703f c6703f, C8561b c8561b, int i11, int i12) {
        C6713l c6713l = c6703f.f29280h;
        C7860h c7860h = this.f29291b;
        int iM14855l = c6713l.m14855l(c7860h);
        int i13 = iM14855l - i11;
        boolean zM17661d = c8561b.m17661d();
        int i14 = this.f29292a;
        if (zM17661d) {
            c8561b.m17659b(0, String.format("  [%x] %s", Integer.valueOf(i12), c7860h.mo13896a()));
            c8561b.m17659b(AbstractC11840p6.m21151a(i13), "    field_idx:    ".concat(AbstractC11828o6.m21130c(iM14855l)));
            c8561b.m17659b(AbstractC11840p6.m21151a(i14), "    access_flags: " + AbstractC11080gg.m20394a(i14, 20703, 2));
        }
        c8561b.m17669m(i13);
        c8561b.m17669m(i14);
        return iM14855l;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f29291b.compareTo(((C6707h) obj).f29291b);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C6707h) && this.f29291b.compareTo(((C6707h) obj).f29291b) == 0;
    }

    public final int hashCode() {
        return this.f29291b.hashCode();
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer(100);
        stringBuffer.append(C6707h.class.getName());
        stringBuffer.append('{');
        stringBuffer.append(AbstractC11828o6.m21129b(this.f29292a));
        stringBuffer.append(' ');
        stringBuffer.append(this.f29291b);
        stringBuffer.append('}');
        return stringBuffer.toString();
    }
}
