package p180h0;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import mu.AbstractC7332o;
import p003a2.InterfaceC0037j0;
import p108e0.EnumC4118i0;
import p203hy.C5518c;
import p494v2.InterfaceC10641b;

/* JADX INFO: renamed from: h0.p */
/* JADX INFO: loaded from: classes.dex */
public final class C5216p implements InterfaceC0037j0 {

    /* JADX INFO: renamed from: a */
    public final C5217q f24344a;

    /* JADX INFO: renamed from: b */
    public int f24345b;

    /* JADX INFO: renamed from: c */
    public boolean f24346c;

    /* JADX INFO: renamed from: d */
    public float f24347d;

    /* JADX INFO: renamed from: e */
    public final float f24348e;

    /* JADX INFO: renamed from: f */
    public final boolean f24349f;

    /* JADX INFO: renamed from: g */
    public final C5518c f24350g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC10641b f24351h;

    /* JADX INFO: renamed from: i */
    public final long f24352i;

    /* JADX INFO: renamed from: j */
    public final Object f24353j;

    /* JADX INFO: renamed from: k */
    public final int f24354k;

    /* JADX INFO: renamed from: l */
    public final int f24355l;

    /* JADX INFO: renamed from: m */
    public final int f24356m;

    /* JADX INFO: renamed from: n */
    public final EnumC4118i0 f24357n;

    /* JADX INFO: renamed from: o */
    public final int f24358o;

    /* JADX INFO: renamed from: p */
    public final int f24359p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ InterfaceC0037j0 f24360q;

    public C5216p(C5217q c5217q, int i11, boolean z9, float f11, InterfaceC0037j0 interfaceC0037j0, float f12, boolean z11, C5518c c5518c, InterfaceC10641b interfaceC10641b, long j11, List list, int i12, int i13, int i14, EnumC4118i0 enumC4118i0, int i15, int i16) {
        this.f24344a = c5217q;
        this.f24345b = i11;
        this.f24346c = z9;
        this.f24347d = f11;
        this.f24348e = f12;
        this.f24349f = z11;
        this.f24350g = c5518c;
        this.f24351h = interfaceC10641b;
        this.f24352i = j11;
        this.f24353j = list;
        this.f24354k = i12;
        this.f24355l = i13;
        this.f24356m = i14;
        this.f24357n = enumC4118i0;
        this.f24358o = i15;
        this.f24359p = i16;
        this.f24360q = interfaceC0037j0;
    }

    @Override // p003a2.InterfaceC0037j0
    /* JADX INFO: renamed from: a */
    public final Map mo101a() {
        return this.f24360q.mo101a();
    }

    @Override // p003a2.InterfaceC0037j0
    /* JADX INFO: renamed from: b */
    public final void mo102b() {
        this.f24360q.mo102b();
    }

    @Override // p003a2.InterfaceC0037j0
    /* JADX INFO: renamed from: c */
    public final Function1 mo103c() {
        return this.f24360q.mo103c();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: d */
    public final boolean m12677d(int i11, boolean z9) {
        C5217q c5217q;
        if (!this.f24349f) {
            ?? r1 = this.f24353j;
            if (!r1.isEmpty() && (c5217q = this.f24344a) != null) {
                int i12 = c5217q.f24372l;
                int i13 = this.f24345b - i11;
                if (i13 >= 0 && i13 < i12) {
                    C5217q c5217q2 = (C5217q) AbstractC7332o.m15720H(r1);
                    C5217q c5217q3 = (C5217q) AbstractC7332o.m15729Q(r1);
                    c5217q2.getClass();
                    c5217q3.getClass();
                    int i14 = this.f24355l;
                    int i15 = this.f24354k;
                    if (i11 >= 0 ? Math.min(i15 - c5217q2.f24370j, i14 - c5217q3.f24370j) > i11 : Math.min((c5217q2.f24370j + c5217q2.f24372l) - i15, (c5217q3.f24370j + c5217q3.f24372l) - i14) > (-i11)) {
                        this.f24345b -= i11;
                        int size = r1.size();
                        for (int i16 = 0; i16 < size; i16++) {
                            C5217q c5217q4 = (C5217q) r1.get(i16);
                            int[] iArr = c5217q4.f24375o;
                            c5217q4.f24370j += i11;
                            int length = iArr.length;
                            for (int i17 = 0; i17 < length; i17++) {
                                if (i17 % 2 == 1) {
                                    iArr[i17] = iArr[i17] + i11;
                                }
                            }
                            if (z9) {
                                int size2 = c5217q4.f24362b.size();
                                for (int i18 = 0; i18 < size2; i18++) {
                                    AbstractC2834b.m8509z(c5217q4.f24369i.f1301a.m22490e(c5217q4.f24367g));
                                }
                            }
                        }
                        this.f24347d = i11;
                        if (!this.f24346c && i11 > 0) {
                            this.f24346c = true;
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p003a2.InterfaceC0037j0
    public final int getHeight() {
        return this.f24360q.getHeight();
    }

    @Override // p003a2.InterfaceC0037j0
    public final int getWidth() {
        return this.f24360q.getWidth();
    }
}
