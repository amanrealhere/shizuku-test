package p256k2;

import aq.C0725b;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p004a3.C0079g;

/* JADX INFO: renamed from: k2.c */
/* JADX INFO: loaded from: classes.dex */
public final class C6285c implements CharSequence {

    /* JADX INFO: renamed from: a */
    public final String f27776a;

    /* JADX INFO: renamed from: b */
    public final List f27777b;

    /* JADX INFO: renamed from: c */
    public final List f27778c;

    /* JADX INFO: renamed from: d */
    public final List f27779d;

    static {
        C0725b c0725b = AbstractC6308v.f27866a;
    }

    public C6285c(String str, List list, List list2, List list3) {
        this.f27776a = str;
        this.f27777b = list;
        this.f27778c = list2;
        this.f27779d = list3;
        if (list2 != null) {
            List listM15754p0 = AbstractC7332o.m15754p0(list2, new C0079g(16));
            int size = listM15754p0.size();
            int i11 = -1;
            int i12 = 0;
            while (i12 < size) {
                C6283b c6283b = (C6283b) listM15754p0.get(i12);
                int i13 = c6283b.f27770b;
                int i14 = c6283b.f27771c;
                if (i13 < i11) {
                    throw new IllegalArgumentException("ParagraphStyle should not overlap");
                }
                if (i14 > this.f27776a.length()) {
                    throw new IllegalArgumentException(("ParagraphStyle range [" + c6283b.f27770b + ArcCommonLog.TAG_COMMA + i14 + ") is out of boundary").toString());
                }
                i12++;
                i11 = i14;
            }
        }
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i11) {
        return this.f27776a.charAt(i11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6285c)) {
            return false;
        }
        C6285c c6285c = (C6285c) obj;
        return AbstractC6405j.m14274b(this.f27776a, c6285c.f27776a) && AbstractC6405j.m14274b(this.f27777b, c6285c.f27777b) && AbstractC6405j.m14274b(this.f27778c, c6285c.f27778c) && AbstractC6405j.m14274b(this.f27779d, c6285c.f27779d);
    }

    public final int hashCode() {
        int iHashCode = this.f27776a.hashCode() * 31;
        List list = this.f27777b;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List list2 = this.f27778c;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List list3 = this.f27779d;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f27776a.length();
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i11, int i12) {
        if (i11 > i12) {
            throw new IllegalArgumentException(("start (" + i11 + ") should be less or equal to end (" + i12 + ')').toString());
        }
        String str = this.f27776a;
        if (i11 == 0 && i12 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i11, i12);
        AbstractC6405j.m14277e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return new C6285c(strSubstring, AbstractC6287d.m14130a(i11, i12, this.f27777b), AbstractC6287d.m14130a(i11, i12, this.f27778c), AbstractC6287d.m14130a(i11, i12, this.f27779d));
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f27776a;
    }
}
