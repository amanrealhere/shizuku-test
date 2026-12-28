package p240jc;

import p342oc.C7873u;
import p392qc.AbstractC8564e;
import p474u9.AbstractC10177l0;
import p545x9.AbstractC11828o6;

/* JADX INFO: renamed from: jc.b */
/* JADX INFO: loaded from: classes.dex */
public final class C6125b extends AbstractC8564e implements Comparable {

    /* JADX INFO: renamed from: c */
    public static final C6125b f27241c = new C6125b(0);

    @Override // p392qc.AbstractC8564e, p392qc.InterfaceC8568i
    /* JADX INFO: renamed from: a */
    public final String mo13896a() {
        return m13898h("", "");
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C6125b c6125b) {
        if (this == c6125b) {
            return 0;
        }
        int length = this.f36185b.length;
        int length2 = c6125b.f36185b.length;
        int iMin = Math.min(length, length2);
        for (int i11 = 0; i11 < iMin; i11++) {
            int iCompareTo = ((C6124a) m17672d(i11)).compareTo((C6124a) c6125b.m17672d(i11));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        if (length < length2) {
            return -1;
        }
        return length > length2 ? 1 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0043  */
    /* JADX INFO: renamed from: h */
    public final String m13898h(String str, String str2) {
        StringBuilder sb2 = new StringBuilder(100);
        Object[] objArr = this.f36185b;
        int length = objArr.length;
        AbstractC10177l0.m19458x(sb2, str, str2, "catch ");
        for (int i11 = 0; i11 < length; i11++) {
            C6124a c6124a = (C6124a) m17672d(i11);
            if (i11 != 0) {
                AbstractC10177l0.m19458x(sb2, ",\n", str, "  ");
            }
            if (i11 != length - 1) {
                sb2.append(c6124a.f27239a.f32748a.mo13896a());
            } else {
                int length2 = objArr.length;
                if (length2 == 0 ? false : ((C6124a) m17672d(length2 - 1)).f27239a.equals(C7873u.f32747d)) {
                    sb2.append("<any>");
                } else {
                    sb2.append(c6124a.f27239a.f32748a.mo13896a());
                }
            }
            sb2.append(" -> ");
            int i12 = c6124a.f27240b;
            sb2.append(i12 == ((char) i12) ? AbstractC11828o6.m21129b(i12) : AbstractC11828o6.m21130c(i12));
        }
        return sb2.toString();
    }
}
