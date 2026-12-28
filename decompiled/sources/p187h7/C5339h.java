package p187h7;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: h7.h */
/* JADX INFO: loaded from: classes.dex */
public final class C5339h {

    /* JADX INFO: renamed from: a */
    public final String f24731a;

    /* JADX INFO: renamed from: b */
    public final int f24732b;

    /* JADX INFO: renamed from: c */
    public final int f24733c;

    public C5339h(String workSpecId, int i11, int i12) {
        AbstractC6405j.m14278f(workSpecId, "workSpecId");
        this.f24731a = workSpecId;
        this.f24732b = i11;
        this.f24733c = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5339h)) {
            return false;
        }
        C5339h c5339h = (C5339h) obj;
        return AbstractC6405j.m14274b(this.f24731a, c5339h.f24731a) && this.f24732b == c5339h.f24732b && this.f24733c == c5339h.f24733c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f24733c) + AbstractC2834b.m8485b(this.f24732b, this.f24731a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SystemIdInfo(workSpecId=");
        sb2.append(this.f24731a);
        sb2.append(", generation=");
        sb2.append(this.f24732b);
        sb2.append(", systemId=");
        return AbstractC0073a.m166r(sb2, this.f24733c, ')');
    }
}
