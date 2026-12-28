package p517w1;

import androidx.room.C0637e1;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import p021ay.AbstractC0878d0;
import p021ay.C0904m;
import p021ay.C0915p1;
import p040c0.C1276f0;
import p042c2.AbstractC1426f;
import p042c2.InterfaceC1479w1;
import p135f1.AbstractC4518k;
import p492v0.C10629d;
import p494v2.InterfaceC10641b;
import su.AbstractC9534h;

/* JADX INFO: renamed from: w1.w */
/* JADX INFO: loaded from: classes.dex */
public final class C10918w extends AbstractC4518k implements InterfaceC10641b, InterfaceC1479w1 {

    /* JADX INFO: renamed from: V1 */
    public Object f43510V1;

    /* JADX INFO: renamed from: Z */
    public Object f43511Z;

    /* JADX INFO: renamed from: h2 */
    public AbstractC9534h f43512h2;

    /* JADX INFO: renamed from: i2 */
    public C0915p1 f43513i2;

    /* JADX INFO: renamed from: m2 */
    public C10902g f43517m2;

    /* JADX INFO: renamed from: j2 */
    public C10902g f43514j2 = AbstractC10913r.f43498a;

    /* JADX INFO: renamed from: k2 */
    public final C10629d f43515k2 = new C10629d(new C10916u[16]);

    /* JADX INFO: renamed from: l2 */
    public final C10629d f43516l2 = new C10629d(new C10916u[16]);

    /* JADX INFO: renamed from: n2 */
    public long f43518n2 = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public C10918w(Function2 function2, Object obj, Object obj2) {
        this.f43511Z = obj;
        this.f43510V1 = obj2;
        this.f43512h2 = (AbstractC9534h) function2;
    }

    @Override // p042c2.InterfaceC1479w1
    /* JADX INFO: renamed from: I */
    public final void mo3318I() {
        m20308w0();
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: J */
    public final float mo117J() {
        return AbstractC1426f.m3137v(this).f5756i2.mo117J();
    }

    @Override // p042c2.InterfaceC1479w1
    /* JADX INFO: renamed from: Y */
    public final void mo3319Y() {
        m20308w0();
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: b */
    public final float mo122b() {
        return AbstractC1426f.m3137v(this).f5756i2.mo122b();
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.List] */
    @Override // p042c2.InterfaceC1479w1
    /* JADX INFO: renamed from: c0 */
    public final void mo3092c0(C10902g c10902g, EnumC10903h enumC10903h, long j11) {
        this.f43518n2 = j11;
        if (enumC10903h == EnumC10903h.Initial) {
            this.f43514j2 = c10902g;
        }
        Continuation continuation = null;
        if (this.f43513i2 == null) {
            this.f43513i2 = AbstractC0878d0.m2345C(m11933j0(), null, CoroutineStart.UNDISPATCHED, new C0637e1(this, continuation, 9), 1);
        }
        m20307v0(c10902g, enumC10903h);
        ?? r5 = c10902g.f43465a;
        int size = r5.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!AbstractC10914s.m20302b((C10909n) r5.get(i11))) {
                this.f43517m2 = c10902g;
            }
        }
        c10902g = null;
        this.f43517m2 = c10902g;
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: o0 */
    public final void mo3098o0() {
        m20308w0();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // p042c2.InterfaceC1479w1
    /* JADX INFO: renamed from: r */
    public final void mo3099r() {
        C10902g c10902g = this.f43517m2;
        if (c10902g == null) {
            return;
        }
        ?? r1 = c10902g.f43465a;
        int size = r1.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (((C10909n) r1.get(i11)).f43473d) {
                ArrayList arrayList = new ArrayList(r1.size());
                int size2 = r1.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    C10909n c10909n = (C10909n) r1.get(i12);
                    long j11 = c10909n.f43470a;
                    long j12 = c10909n.f43472c;
                    long j13 = c10909n.f43471b;
                    float f11 = c10909n.f43474e;
                    boolean z9 = c10909n.f43473d;
                    arrayList.add(new C10909n(j11, j13, j12, false, f11, j13, j12, z9, z9, 1, 0L));
                }
                C10902g c10902g2 = new C10902g(arrayList, null);
                this.f43514j2 = c10902g2;
                m20307v0(c10902g2, EnumC10903h.Initial);
                m20307v0(c10902g2, EnumC10903h.Main);
                m20307v0(c10902g2, EnumC10903h.Final);
                this.f43517m2 = null;
                return;
            }
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final void m20307v0(C10902g c10902g, EnumC10903h enumC10903h) {
        C0904m c0904m;
        C10629d c10629d;
        int i11;
        C0904m c0904m2;
        synchronized (this.f43515k2) {
            C10629d c10629d2 = this.f43516l2;
            c10629d2.m19932e(c10629d2.f42457c, this.f43515k2);
        }
        try {
            int i12 = AbstractC10917v.f43509a[enumC10903h.ordinal()];
            if (i12 == 1 || i12 == 2) {
                C10629d c10629d3 = this.f43516l2;
                int i13 = c10629d3.f42457c;
                if (i13 > 0) {
                    Object[] objArr = c10629d3.f42455a;
                    int i14 = 0;
                    do {
                        C10916u c10916u = (C10916u) objArr[i14];
                        if (enumC10903h == c10916u.f43507d && (c0904m = c10916u.f43506c) != null) {
                            c10916u.f43506c = null;
                            c0904m.resumeWith(c10902g);
                        }
                        i14++;
                    } while (i14 < i13);
                }
            } else if (i12 == 3 && (i11 = (c10629d = this.f43516l2).f42457c) > 0) {
                int i15 = i11 - 1;
                Object[] objArr2 = c10629d.f42455a;
                do {
                    C10916u c10916u2 = (C10916u) objArr2[i15];
                    if (enumC10903h == c10916u2.f43507d && (c0904m2 = c10916u2.f43506c) != null) {
                        c10916u2.f43506c = null;
                        c0904m2.resumeWith(c10902g);
                    }
                    i15--;
                } while (i15 >= 0);
            }
        } finally {
            this.f43516l2.m19935h();
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final void m20308w0() {
        C0915p1 c0915p1 = this.f43513i2;
        if (c0915p1 != null) {
            c0915p1.mo2400B(new C1276f0("Pointer input was reset", 7));
            this.f43513i2 = null;
        }
    }
}
