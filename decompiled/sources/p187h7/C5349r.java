package p187h7;

import androidx.work.OverwritingInputMerger;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.samsung.android.spen.pen.engine.writingview.SpenWritingView;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p112e5.C4193a;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11084h1;
import p522w9.AbstractC11346v1;
import p606z6.C13032e;
import p606z6.C13038h;
import p606z6.C13066y;
import p606z6.EnumC13024a;
import p606z6.EnumC13039h0;
import p606z6.EnumC13047l0;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: h7.r */
/* JADX INFO: loaded from: classes.dex */
public final class C5349r {

    /* JADX INFO: renamed from: A */
    public static final C4193a f24768A;

    /* JADX INFO: renamed from: z */
    public static final String f24769z;

    /* JADX INFO: renamed from: a */
    public final String f24770a;

    /* JADX INFO: renamed from: b */
    public EnumC13047l0 f24771b;

    /* JADX INFO: renamed from: c */
    public final String f24772c;

    /* JADX INFO: renamed from: d */
    public String f24773d;

    /* JADX INFO: renamed from: e */
    public C13038h f24774e;

    /* JADX INFO: renamed from: f */
    public C13038h f24775f;

    /* JADX INFO: renamed from: g */
    public long f24776g;

    /* JADX INFO: renamed from: h */
    public long f24777h;

    /* JADX INFO: renamed from: i */
    public long f24778i;

    /* JADX INFO: renamed from: j */
    public C13032e f24779j;

    /* JADX INFO: renamed from: k */
    public int f24780k;

    /* JADX INFO: renamed from: l */
    public EnumC13024a f24781l;

    /* JADX INFO: renamed from: m */
    public long f24782m;

    /* JADX INFO: renamed from: n */
    public long f24783n;

    /* JADX INFO: renamed from: o */
    public long f24784o;

    /* JADX INFO: renamed from: p */
    public long f24785p;

    /* JADX INFO: renamed from: q */
    public boolean f24786q;

    /* JADX INFO: renamed from: r */
    public EnumC13039h0 f24787r;

    /* JADX INFO: renamed from: s */
    public final int f24788s;

    /* JADX INFO: renamed from: t */
    public final int f24789t;

    /* JADX INFO: renamed from: u */
    public long f24790u;

    /* JADX INFO: renamed from: v */
    public int f24791v;

    /* JADX INFO: renamed from: w */
    public final int f24792w;

    /* JADX INFO: renamed from: x */
    public String f24793x;

    /* JADX INFO: renamed from: y */
    public final Boolean f24794y;

    static {
        String strM22548g = C13066y.m22548g("WorkSpec");
        AbstractC6405j.m14277e(strM22548g, "tagWithPrefix(...)");
        f24769z = strM22548g;
        f24768A = new C4193a(10);
    }

    public C5349r(String id2, EnumC13047l0 state, String workerClassName, String inputMergerClassName, C13038h input, C13038h output, long j11, long j12, long j13, C13032e constraints, int i11, EnumC13024a backoffPolicy, long j14, long j15, long j16, long j17, boolean z9, EnumC13039h0 outOfQuotaPolicy, int i12, int i13, long j18, int i14, int i15, String str, Boolean bool) {
        AbstractC6405j.m14278f(id2, "id");
        AbstractC6405j.m14278f(state, "state");
        AbstractC6405j.m14278f(workerClassName, "workerClassName");
        AbstractC6405j.m14278f(inputMergerClassName, "inputMergerClassName");
        AbstractC6405j.m14278f(input, "input");
        AbstractC6405j.m14278f(output, "output");
        AbstractC6405j.m14278f(constraints, "constraints");
        AbstractC6405j.m14278f(backoffPolicy, "backoffPolicy");
        AbstractC6405j.m14278f(outOfQuotaPolicy, "outOfQuotaPolicy");
        this.f24770a = id2;
        this.f24771b = state;
        this.f24772c = workerClassName;
        this.f24773d = inputMergerClassName;
        this.f24774e = input;
        this.f24775f = output;
        this.f24776g = j11;
        this.f24777h = j12;
        this.f24778i = j13;
        this.f24779j = constraints;
        this.f24780k = i11;
        this.f24781l = backoffPolicy;
        this.f24782m = j14;
        this.f24783n = j15;
        this.f24784o = j16;
        this.f24785p = j17;
        this.f24786q = z9;
        this.f24787r = outOfQuotaPolicy;
        this.f24788s = i12;
        this.f24789t = i13;
        this.f24790u = j18;
        this.f24791v = i14;
        this.f24792w = i15;
        this.f24793x = str;
        this.f24794y = bool;
    }

    /* JADX INFO: renamed from: b */
    public static C5349r m12820b(C5349r c5349r, String str, EnumC13047l0 enumC13047l0, String str2, C13038h c13038h, int i11, long j11, int i12, int i13, long j12, int i14, int i15) {
        String id2 = (i15 & 1) != 0 ? c5349r.f24770a : str;
        EnumC13047l0 state = (i15 & 2) != 0 ? c5349r.f24771b : enumC13047l0;
        String workerClassName = (i15 & 4) != 0 ? c5349r.f24772c : str2;
        String inputMergerClassName = c5349r.f24773d;
        C13038h input = (i15 & 16) != 0 ? c5349r.f24774e : c13038h;
        C13038h output = c5349r.f24775f;
        long j13 = c5349r.f24776g;
        long j14 = c5349r.f24777h;
        long j15 = c5349r.f24778i;
        C13032e constraints = c5349r.f24779j;
        int i16 = (i15 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 ? c5349r.f24780k : i11;
        EnumC13024a backoffPolicy = c5349r.f24781l;
        long j16 = c5349r.f24782m;
        long j17 = (i15 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0 ? c5349r.f24783n : j11;
        long j18 = c5349r.f24784o;
        long j19 = c5349r.f24785p;
        boolean z9 = c5349r.f24786q;
        EnumC13039h0 outOfQuotaPolicy = c5349r.f24787r;
        int i17 = (i15 & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0 ? c5349r.f24788s : i12;
        int i18 = (i15 & SpenSettingSelectionInfo.FIND_TYPE_PLOT) != 0 ? c5349r.f24789t : i13;
        long j21 = (i15 & SpenSettingSelectionInfo.FIND_TYPE_MATH) != 0 ? c5349r.f24790u : j12;
        int i19 = (i15 & 2097152) != 0 ? c5349r.f24791v : i14;
        int i21 = c5349r.f24792w;
        String str3 = c5349r.f24793x;
        Boolean bool = c5349r.f24794y;
        c5349r.getClass();
        AbstractC6405j.m14278f(id2, "id");
        AbstractC6405j.m14278f(state, "state");
        AbstractC6405j.m14278f(workerClassName, "workerClassName");
        AbstractC6405j.m14278f(inputMergerClassName, "inputMergerClassName");
        AbstractC6405j.m14278f(input, "input");
        AbstractC6405j.m14278f(output, "output");
        AbstractC6405j.m14278f(constraints, "constraints");
        AbstractC6405j.m14278f(backoffPolicy, "backoffPolicy");
        AbstractC6405j.m14278f(outOfQuotaPolicy, "outOfQuotaPolicy");
        return new C5349r(id2, state, workerClassName, inputMergerClassName, input, output, j13, j14, j15, constraints, i16, backoffPolicy, j16, j17, j18, j19, z9, outOfQuotaPolicy, i17, i18, j21, i19, i21, str3, bool);
    }

    /* JADX INFO: renamed from: a */
    public final long m12821a() {
        return AbstractC11084h1.m20395a(this.f24771b == EnumC13047l0.ENQUEUED && this.f24780k > 0, this.f24780k, this.f24781l, this.f24782m, this.f24783n, this.f24788s, m12822c(), this.f24776g, this.f24778i, this.f24777h, this.f24790u);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m12822c() {
        return this.f24777h != 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m12823d(long j11) {
        String str = f24769z;
        if (j11 < 900000) {
            C13066y.m22547e().m22554h(str, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        long j12 = j11 < 900000 ? 900000L : j11;
        long j13 = j11 < 900000 ? 900000L : j11;
        if (j12 < 900000) {
            C13066y.m22547e().m22554h(str, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        this.f24777h = j12 >= 900000 ? j12 : 900000L;
        if (j13 < 300000) {
            C13066y.m22547e().m22554h(str, "Flex duration lesser than minimum allowed value; Changed to 300000");
        }
        if (j13 > this.f24777h) {
            C13066y.m22547e().m22554h(str, "Flex duration greater than interval duration; Changed to " + j12);
        }
        this.f24778i = AbstractC11346v1.m20597d(j13, 300000L, this.f24777h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5349r)) {
            return false;
        }
        C5349r c5349r = (C5349r) obj;
        return AbstractC6405j.m14274b(this.f24770a, c5349r.f24770a) && this.f24771b == c5349r.f24771b && AbstractC6405j.m14274b(this.f24772c, c5349r.f24772c) && AbstractC6405j.m14274b(this.f24773d, c5349r.f24773d) && AbstractC6405j.m14274b(this.f24774e, c5349r.f24774e) && AbstractC6405j.m14274b(this.f24775f, c5349r.f24775f) && this.f24776g == c5349r.f24776g && this.f24777h == c5349r.f24777h && this.f24778i == c5349r.f24778i && AbstractC6405j.m14274b(this.f24779j, c5349r.f24779j) && this.f24780k == c5349r.f24780k && this.f24781l == c5349r.f24781l && this.f24782m == c5349r.f24782m && this.f24783n == c5349r.f24783n && this.f24784o == c5349r.f24784o && this.f24785p == c5349r.f24785p && this.f24786q == c5349r.f24786q && this.f24787r == c5349r.f24787r && this.f24788s == c5349r.f24788s && this.f24789t == c5349r.f24789t && this.f24790u == c5349r.f24790u && this.f24791v == c5349r.f24791v && this.f24792w == c5349r.f24792w && AbstractC6405j.m14274b(this.f24793x, c5349r.f24793x) && AbstractC6405j.m14274b(this.f24794y, c5349r.f24794y);
    }

    public final int hashCode() {
        int iM8485b = AbstractC2834b.m8485b(this.f24792w, AbstractC2834b.m8485b(this.f24791v, AbstractC0073a.m153e(AbstractC2834b.m8485b(this.f24789t, AbstractC2834b.m8485b(this.f24788s, (this.f24787r.hashCode() + AbstractC0073a.m151c(AbstractC0073a.m153e(AbstractC0073a.m153e(AbstractC0073a.m153e(AbstractC0073a.m153e((this.f24781l.hashCode() + AbstractC2834b.m8485b(this.f24780k, (this.f24779j.hashCode() + AbstractC0073a.m153e(AbstractC0073a.m153e(AbstractC0073a.m153e((this.f24775f.hashCode() + ((this.f24774e.hashCode() + AbstractC6317a.m14159c(AbstractC6317a.m14159c((this.f24771b.hashCode() + (this.f24770a.hashCode() * 31)) * 31, 31, this.f24772c), 31, this.f24773d)) * 31)) * 31, this.f24776g, 31), this.f24777h, 31), this.f24778i, 31)) * 31, 31)) * 31, this.f24782m, 31), this.f24783n, 31), this.f24784o, 31), this.f24785p, 31), 31, this.f24786q)) * 31, 31), 31), this.f24790u, 31), 31), 31);
        String str = this.f24793x;
        int iHashCode = (iM8485b + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.f24794y;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return AbstractC8471a.m17550k(new StringBuilder("{WorkSpec: "), this.f24770a, '}');
    }

    public /* synthetic */ C5349r(String str, EnumC13047l0 enumC13047l0, String str2, String str3, C13038h c13038h, C13038h c13038h2, long j11, long j12, long j13, C13032e c13032e, int i11, EnumC13024a enumC13024a, long j14, long j15, long j16, long j17, boolean z9, EnumC13039h0 enumC13039h0, int i12, long j18, int i13, int i14, String str4, Boolean bool, int i15) {
        this(str, (i15 & 2) != 0 ? EnumC13047l0.ENQUEUED : enumC13047l0, str2, (i15 & 8) != 0 ? OverwritingInputMerger.class.getName() : str3, (i15 & 16) != 0 ? C13038h.f48185b : c13038h, (i15 & 32) != 0 ? C13038h.f48185b : c13038h2, (i15 & 64) != 0 ? 0L : j11, (i15 & 128) != 0 ? 0L : j12, (i15 & 256) != 0 ? 0L : j13, (i15 & 512) != 0 ? C13032e.f48162j : c13032e, (i15 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 ? 0 : i11, (i15 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 ? EnumC13024a.EXPONENTIAL : enumC13024a, (i15 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0 ? 30000L : j14, (i15 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0 ? -1L : j15, (i15 & 16384) == 0 ? j16 : 0L, (32768 & i15) != 0 ? -1L : j17, (65536 & i15) != 0 ? false : z9, (131072 & i15) != 0 ? EnumC13039h0.RUN_AS_NON_EXPEDITED_WORK_REQUEST : enumC13039h0, (262144 & i15) != 0 ? 0 : i12, 0, (1048576 & i15) != 0 ? Long.MAX_VALUE : j18, (2097152 & i15) != 0 ? 0 : i13, (4194304 & i15) != 0 ? -256 : i14, (8388608 & i15) != 0 ? null : str4, (i15 & SpenWritingView.CAPTURE_BACKGROUND) != 0 ? Boolean.FALSE : bool);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C5349r(String id2, String workerClassName_) {
        this(id2, (EnumC13047l0) null, workerClassName_, (String) null, (C13038h) null, (C13038h) null, 0L, 0L, 0L, (C13032e) null, 0, (EnumC13024a) null, 0L, 0L, 0L, 0L, false, (EnumC13039h0) null, 0, 0L, 0, 0, (String) null, (Boolean) null, 33554426);
        AbstractC6405j.m14278f(id2, "id");
        AbstractC6405j.m14278f(workerClassName_, "workerClassName_");
    }
}
