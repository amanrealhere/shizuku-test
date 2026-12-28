package p494v2;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: v2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C10647h {

    /* JADX INFO: renamed from: e */
    public static final C10647h f42523e = new C10647h(0, 0, 0, 0);

    /* JADX INFO: renamed from: a */
    public final int f42524a;

    /* JADX INFO: renamed from: b */
    public final int f42525b;

    /* JADX INFO: renamed from: c */
    public final int f42526c;

    /* JADX INFO: renamed from: d */
    public final int f42527d;

    public C10647h(int i11, int i12, int i13, int i14) {
        this.f42524a = i11;
        this.f42525b = i12;
        this.f42526c = i13;
        this.f42527d = i14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10647h)) {
            return false;
        }
        C10647h c10647h = (C10647h) obj;
        return this.f42524a == c10647h.f42524a && this.f42525b == c10647h.f42525b && this.f42526c == c10647h.f42526c && this.f42527d == c10647h.f42527d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f42527d) + AbstractC2834b.m8485b(this.f42526c, AbstractC2834b.m8485b(this.f42525b, Integer.hashCode(this.f42524a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IntRect.fromLTRB(");
        sb2.append(this.f42524a);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(this.f42525b);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(this.f42526c);
        sb2.append(ArcCommonLog.TAG_COMMA);
        return AbstractC0073a.m166r(sb2, this.f42527d, ')');
    }
}
