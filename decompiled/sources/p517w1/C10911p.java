package p517w1;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paManifestList;
import java.util.ArrayList;
import p004a3.AbstractC0073a;
import p274l1.C6518c;

/* JADX INFO: renamed from: w1.p */
/* JADX INFO: loaded from: classes.dex */
public final class C10911p {

    /* JADX INFO: renamed from: a */
    public final long f43486a;

    /* JADX INFO: renamed from: b */
    public final long f43487b;

    /* JADX INFO: renamed from: c */
    public final long f43488c;

    /* JADX INFO: renamed from: d */
    public final long f43489d;

    /* JADX INFO: renamed from: e */
    public final boolean f43490e;

    /* JADX INFO: renamed from: f */
    public final float f43491f;

    /* JADX INFO: renamed from: g */
    public final int f43492g;

    /* JADX INFO: renamed from: h */
    public final boolean f43493h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f43494i;

    /* JADX INFO: renamed from: j */
    public final long f43495j;

    /* JADX INFO: renamed from: k */
    public final long f43496k;

    public C10911p(long j11, long j12, long j13, long j14, boolean z9, float f11, int i11, boolean z11, ArrayList arrayList, long j15, long j16) {
        this.f43486a = j11;
        this.f43487b = j12;
        this.f43488c = j13;
        this.f43489d = j14;
        this.f43490e = z9;
        this.f43491f = f11;
        this.f43492g = i11;
        this.f43493h = z11;
        this.f43494i = arrayList;
        this.f43495j = j15;
        this.f43496k = j16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10911p)) {
            return false;
        }
        C10911p c10911p = (C10911p) obj;
        return C10908m.m20297a(this.f43486a, c10911p.f43486a) && this.f43487b == c10911p.f43487b && C6518c.m14520b(this.f43488c, c10911p.f43488c) && C6518c.m14520b(this.f43489d, c10911p.f43489d) && this.f43490e == c10911p.f43490e && Float.compare(this.f43491f, c10911p.f43491f) == 0 && this.f43492g == c10911p.f43492g && this.f43493h == c10911p.f43493h && this.f43494i.equals(c10911p.f43494i) && C6518c.m14520b(this.f43495j, c10911p.f43495j) && C6518c.m14520b(this.f43496k, c10911p.f43496k);
    }

    public final int hashCode() {
        return Long.hashCode(this.f43496k) + AbstractC0073a.m153e((this.f43494i.hashCode() + AbstractC0073a.m151c(AbstractC2834b.m8485b(this.f43492g, AbstractC0073a.m149a(this.f43491f, AbstractC0073a.m151c(AbstractC0073a.m153e(AbstractC0073a.m153e(AbstractC0073a.m153e(Long.hashCode(this.f43486a) * 31, this.f43487b, 31), this.f43488c, 31), this.f43489d, 31), 31, this.f43490e), 31), 31), 31, this.f43493h)) * 31, this.f43495j, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("PointerInputEventData(id=");
        sb2.append((Object) C10908m.m20298b(this.f43486a));
        sb2.append(", uptime=");
        sb2.append(this.f43487b);
        sb2.append(", positionOnScreen=");
        sb2.append((Object) C6518c.m14528j(this.f43488c));
        sb2.append(", position=");
        sb2.append((Object) C6518c.m14528j(this.f43489d));
        sb2.append(", down=");
        sb2.append(this.f43490e);
        sb2.append(", pressure=");
        sb2.append(this.f43491f);
        sb2.append(", type=");
        int i11 = this.f43492g;
        if (i11 == 1) {
            str = "Touch";
        } else if (i11 == 2) {
            str = "Mouse";
        } else if (i11 != 3) {
            str = i11 != 4 ? C2paManifestList.UNKNOWN_VALUE : "Eraser";
        } else {
            str = "Stylus";
        }
        sb2.append((Object) str);
        sb2.append(", activeHover=");
        sb2.append(this.f43493h);
        sb2.append(", historical=");
        sb2.append(this.f43494i);
        sb2.append(", scrollDelta=");
        sb2.append((Object) C6518c.m14528j(this.f43495j));
        sb2.append(", originalEventPosition=");
        sb2.append((Object) C6518c.m14528j(this.f43496k));
        sb2.append(')');
        return sb2.toString();
    }
}
