package p517w1;

import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paManifestList;
import java.util.ArrayList;
import mu.C7339v;
import p274l1.C6518c;

/* JADX INFO: renamed from: w1.n */
/* JADX INFO: loaded from: classes.dex */
public final class C10909n {

    /* JADX INFO: renamed from: a */
    public final long f43470a;

    /* JADX INFO: renamed from: b */
    public final long f43471b;

    /* JADX INFO: renamed from: c */
    public final long f43472c;

    /* JADX INFO: renamed from: d */
    public final boolean f43473d;

    /* JADX INFO: renamed from: e */
    public final float f43474e;

    /* JADX INFO: renamed from: f */
    public final long f43475f;

    /* JADX INFO: renamed from: g */
    public final long f43476g;

    /* JADX INFO: renamed from: h */
    public final boolean f43477h;

    /* JADX INFO: renamed from: i */
    public final int f43478i;

    /* JADX INFO: renamed from: j */
    public final long f43479j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f43480k;

    /* JADX INFO: renamed from: l */
    public final long f43481l;

    /* JADX INFO: renamed from: m */
    public C10897b f43482m;

    public C10909n(long j11, long j12, long j13, boolean z9, float f11, long j14, long j15, boolean z11, boolean z12, int i11, long j16) {
        this.f43470a = j11;
        this.f43471b = j12;
        this.f43472c = j13;
        this.f43473d = z9;
        this.f43474e = f11;
        this.f43475f = j14;
        this.f43476g = j15;
        this.f43477h = z11;
        this.f43478i = i11;
        this.f43479j = j16;
        this.f43481l = 0L;
        C10897b c10897b = new C10897b();
        c10897b.f43445a = z12;
        c10897b.f43446b = z12;
        this.f43482m = c10897b;
    }

    /* JADX INFO: renamed from: a */
    public final void m20299a() {
        C10897b c10897b = this.f43482m;
        c10897b.f43446b = true;
        c10897b.f43445a = true;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m20300b() {
        C10897b c10897b = this.f43482m;
        return c10897b.f43446b || c10897b.f43445a;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("PointerInputChange(id=");
        sb2.append((Object) C10908m.m20298b(this.f43470a));
        sb2.append(", uptimeMillis=");
        sb2.append(this.f43471b);
        sb2.append(", position=");
        sb2.append((Object) C6518c.m14528j(this.f43472c));
        sb2.append(", pressed=");
        sb2.append(this.f43473d);
        sb2.append(", pressure=");
        sb2.append(this.f43474e);
        sb2.append(", previousUptimeMillis=");
        sb2.append(this.f43475f);
        sb2.append(", previousPosition=");
        sb2.append((Object) C6518c.m14528j(this.f43476g));
        sb2.append(", previousPressed=");
        sb2.append(this.f43477h);
        sb2.append(", isConsumed=");
        sb2.append(m20300b());
        sb2.append(", type=");
        int i11 = this.f43478i;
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
        sb2.append(", historical=");
        Object obj = this.f43480k;
        if (obj == null) {
            obj = C7339v.f30921a;
        }
        sb2.append(obj);
        sb2.append(",scrollDelta=");
        sb2.append((Object) C6518c.m14528j(this.f43479j));
        sb2.append(')');
        return sb2.toString();
    }

    public C10909n(long j11, long j12, long j13, boolean z9, float f11, long j14, long j15, boolean z11, int i11, ArrayList arrayList, long j16, long j17) {
        this(j11, j12, j13, z9, f11, j14, j15, z11, false, i11, j16);
        this.f43480k = arrayList;
        this.f43481l = j17;
    }
}
