package p180h0;

import androidx.compose.foundation.lazy.layout.C0291a;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.List;
import p003a2.AbstractC0053r0;
import p003a2.AbstractC0055s0;
import p003a2.AbstractC0059u0;
import p003a2.C0057t0;
import p135f1.C4509b;
import p494v2.C10646g;
import p494v2.EnumC10649j;
import p578y9.AbstractC12378ea;

/* JADX INFO: renamed from: h0.q */
/* JADX INFO: loaded from: classes.dex */
public final class C5217q {

    /* JADX INFO: renamed from: a */
    public final int f24361a;

    /* JADX INFO: renamed from: b */
    public final List f24362b;

    /* JADX INFO: renamed from: c */
    public final C4509b f24363c;

    /* JADX INFO: renamed from: d */
    public final EnumC10649j f24364d;

    /* JADX INFO: renamed from: e */
    public final int f24365e;

    /* JADX INFO: renamed from: f */
    public final long f24366f;

    /* JADX INFO: renamed from: g */
    public final Object f24367g;

    /* JADX INFO: renamed from: h */
    public final Object f24368h;

    /* JADX INFO: renamed from: i */
    public final C0291a f24369i;

    /* JADX INFO: renamed from: j */
    public int f24370j;

    /* JADX INFO: renamed from: k */
    public final int f24371k;

    /* JADX INFO: renamed from: l */
    public final int f24372l;

    /* JADX INFO: renamed from: m */
    public final int f24373m;

    /* JADX INFO: renamed from: n */
    public int f24374n = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: o */
    public final int[] f24375o;

    public C5217q(int i11, List list, C4509b c4509b, EnumC10649j enumC10649j, int i12, int i13, int i14, long j11, Object obj, Object obj2, C0291a c0291a, long j12) {
        this.f24361a = i11;
        this.f24362b = list;
        this.f24363c = c4509b;
        this.f24364d = enumC10649j;
        this.f24365e = i14;
        this.f24366f = j11;
        this.f24367g = obj;
        this.f24368h = obj2;
        this.f24369i = c0291a;
        int size = list.size();
        int i15 = 0;
        int iMax = 0;
        for (int i16 = 0; i16 < size; i16++) {
            AbstractC0055s0 abstractC0055s0 = (AbstractC0055s0) list.get(i16);
            i15 += abstractC0055s0.f105b;
            iMax = Math.max(iMax, abstractC0055s0.f104a);
        }
        this.f24371k = i15;
        int i17 = i15 + this.f24365e;
        this.f24372l = i17 >= 0 ? i17 : 0;
        this.f24373m = iMax;
        this.f24375o = new int[this.f24362b.size() * 2];
    }

    /* JADX INFO: renamed from: a */
    public final long m12678a(int i11) {
        int i12 = i11 * 2;
        int[] iArr = this.f24375o;
        return AbstractC12378ea.m21897a(iArr[i12], iArr[i12 + 1]);
    }

    /* JADX INFO: renamed from: b */
    public final void m12679b(AbstractC0053r0 abstractC0053r0) {
        C0057t0 c0057t0 = C0057t0.f111c;
        if (this.f24374n == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first");
        }
        List list = this.f24362b;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC0055s0 abstractC0055s0 = (AbstractC0055s0) list.get(i11);
            int i12 = abstractC0055s0.f105b;
            long jM12678a = m12678a(i11);
            AbstractC2834b.m8509z(this.f24369i.f1301a.m22490e(this.f24367g));
            long jM19973c = C10646g.m19973c(jM12678a, this.f24366f);
            int i13 = AbstractC0059u0.f116b;
            abstractC0053r0.getClass();
            AbstractC0053r0.m126a(abstractC0053r0, abstractC0055s0);
            abstractC0055s0.mo108a0(C10646g.m19973c(jM19973c, abstractC0055s0.f108e), 0.0f, c0057t0);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m12680c(int i11, int i12, int i13) {
        this.f24370j = i11;
        this.f24374n = i13;
        List list = this.f24362b;
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            AbstractC0055s0 abstractC0055s0 = (AbstractC0055s0) list.get(i14);
            int i15 = i14 * 2;
            C4509b c4509b = this.f24363c;
            if (c4509b == null) {
                throw new IllegalArgumentException("null horizontalAlignment when isVertical == true");
            }
            int iM11928a = c4509b.m11928a(abstractC0055s0.f104a, i12, this.f24364d);
            int[] iArr = this.f24375o;
            iArr[i15] = iM11928a;
            iArr[i15 + 1] = i11;
            i11 += abstractC0055s0.f105b;
        }
    }
}
