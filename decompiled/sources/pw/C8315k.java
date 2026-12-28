package pw;

import com.google.protobuf.C2023w5;
import com.samsung.android.ocr.MOCRLang;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import p036bq.C1192c;
import p511vw.AbstractC10811a;
import p511vw.AbstractC10817d;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10835m;

/* JADX INFO: renamed from: pw.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C8315k extends AbstractC10835m {

    /* JADX INFO: renamed from: y2 */
    public static final C8315k f35122y2;

    /* JADX INFO: renamed from: z2 */
    public static final C8287a f35123z2 = new C8287a(3);

    /* JADX INFO: renamed from: H */
    public List f35124H;

    /* JADX INFO: renamed from: L */
    public List f35125L;

    /* JADX INFO: renamed from: M */
    public int f35126M;

    /* JADX INFO: renamed from: Q */
    public List f35127Q;

    /* JADX INFO: renamed from: V1 */
    public int f35128V1;

    /* JADX INFO: renamed from: X */
    public int f35129X;

    /* JADX INFO: renamed from: Y */
    public List f35130Y;

    /* JADX INFO: renamed from: Z */
    public List f35131Z;

    /* JADX INFO: renamed from: b */
    public final AbstractC10817d f35132b;

    /* JADX INFO: renamed from: c */
    public int f35133c;

    /* JADX INFO: renamed from: d */
    public int f35134d;

    /* JADX INFO: renamed from: e */
    public int f35135e;

    /* JADX INFO: renamed from: f */
    public int f35136f;

    /* JADX INFO: renamed from: h2 */
    public List f35137h2;

    /* JADX INFO: renamed from: i2 */
    public List f35138i2;

    /* JADX INFO: renamed from: j2 */
    public List f35139j2;

    /* JADX INFO: renamed from: k2 */
    public List f35140k2;

    /* JADX INFO: renamed from: l2 */
    public List f35141l2;

    /* JADX INFO: renamed from: m2 */
    public List f35142m2;

    /* JADX INFO: renamed from: n2 */
    public int f35143n2;

    /* JADX INFO: renamed from: o2 */
    public int f35144o2;

    /* JADX INFO: renamed from: p2 */
    public C8334t0 f35145p2;

    /* JADX INFO: renamed from: q2 */
    public int f35146q2;

    /* JADX INFO: renamed from: r2 */
    public List f35147r2;

    /* JADX INFO: renamed from: s */
    public List f35148s;

    /* JADX INFO: renamed from: s2 */
    public C8346z0 f35149s2;

    /* JADX INFO: renamed from: t2 */
    public List f35150t2;

    /* JADX INFO: renamed from: u2 */
    public C8307g1 f35151u2;

    /* JADX INFO: renamed from: v2 */
    public List f35152v2;

    /* JADX INFO: renamed from: w2 */
    public byte f35153w2;

    /* JADX INFO: renamed from: x2 */
    public int f35154x2;

    static {
        C8315k c8315k = new C8315k();
        f35122y2 = c8315k;
        c8315k.m17427q();
    }

    public C8315k(C8311i c8311i) {
        super(c8311i);
        this.f35126M = -1;
        this.f35129X = -1;
        this.f35128V1 = -1;
        this.f35143n2 = -1;
        this.f35153w2 = (byte) -1;
        this.f35154x2 = -1;
        this.f35132b = c8311i.f43155a;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: a */
    public final AbstractC10811a mo17390a() {
        return f35122y2;
    }

    @Override // p511vw.InterfaceC10847x
    /* JADX INFO: renamed from: b */
    public final boolean mo17391b() {
        byte b9 = this.f35153w2;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        if ((this.f35133c & 2) != 2) {
            this.f35153w2 = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f35148s.size(); i11++) {
            if (!((C8344y0) this.f35148s.get(i11)).mo17391b()) {
                this.f35153w2 = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < this.f35124H.size(); i12++) {
            if (!((C8334t0) this.f35124H.get(i12)).mo17391b()) {
                this.f35153w2 = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < this.f35130Y.size(); i13++) {
            if (!((C8334t0) this.f35130Y.get(i13)).mo17391b()) {
                this.f35153w2 = (byte) 0;
                return false;
            }
        }
        for (int i14 = 0; i14 < this.f35137h2.size(); i14++) {
            if (!((C8321n) this.f35137h2.get(i14)).mo17391b()) {
                this.f35153w2 = (byte) 0;
                return false;
            }
        }
        for (int i15 = 0; i15 < this.f35138i2.size(); i15++) {
            if (!((C8291b0) this.f35138i2.get(i15)).mo17391b()) {
                this.f35153w2 = (byte) 0;
                return false;
            }
        }
        for (int i16 = 0; i16 < this.f35139j2.size(); i16++) {
            if (!((C8314j0) this.f35139j2.get(i16)).mo17391b()) {
                this.f35153w2 = (byte) 0;
                return false;
            }
        }
        for (int i17 = 0; i17 < this.f35140k2.size(); i17++) {
            if (!((C8338v0) this.f35140k2.get(i17)).mo17391b()) {
                this.f35153w2 = (byte) 0;
                return false;
            }
        }
        for (int i18 = 0; i18 < this.f35141l2.size(); i18++) {
            if (!((C8339w) this.f35141l2.get(i18)).mo17391b()) {
                this.f35153w2 = (byte) 0;
                return false;
            }
        }
        if ((this.f35133c & 16) == 16 && !this.f35145p2.mo17391b()) {
            this.f35153w2 = (byte) 0;
            return false;
        }
        for (int i19 = 0; i19 < this.f35147r2.size(); i19++) {
            if (!((C8308h) this.f35147r2.get(i19)).mo17391b()) {
                this.f35153w2 = (byte) 0;
                return false;
            }
        }
        if ((this.f35133c & 64) == 64 && !this.f35149s2.mo17391b()) {
            this.f35153w2 = (byte) 0;
            return false;
        }
        for (int i21 = 0; i21 < this.f35152v2.size(); i21++) {
            if (!((C8317l) this.f35152v2.get(i21)).mo17391b()) {
                this.f35153w2 = (byte) 0;
                return false;
            }
        }
        if (m20211i()) {
            this.f35153w2 = (byte) 1;
            return true;
        }
        this.f35153w2 = (byte) 0;
        return false;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: c */
    public final int mo17392c() {
        int i11 = this.f35154x2;
        if (i11 != -1) {
            return i11;
        }
        int iM2864c = (this.f35133c & 1) == 1 ? C1192c.m2864c(1, this.f35134d) : 0;
        int iM2865d = 0;
        for (int i12 = 0; i12 < this.f35125L.size(); i12++) {
            iM2865d += C1192c.m2865d(((Integer) this.f35125L.get(i12)).intValue());
        }
        int iM2866e = iM2864c + iM2865d;
        if (!this.f35125L.isEmpty()) {
            iM2866e = iM2866e + 1 + C1192c.m2865d(iM2865d);
        }
        this.f35126M = iM2865d;
        if ((this.f35133c & 2) == 2) {
            iM2866e += C1192c.m2864c(3, this.f35135e);
        }
        if ((this.f35133c & 4) == 4) {
            iM2866e += C1192c.m2864c(4, this.f35136f);
        }
        for (int i13 = 0; i13 < this.f35148s.size(); i13++) {
            iM2866e += C1192c.m2866e(5, (AbstractC10811a) this.f35148s.get(i13));
        }
        for (int i14 = 0; i14 < this.f35124H.size(); i14++) {
            iM2866e += C1192c.m2866e(6, (AbstractC10811a) this.f35124H.get(i14));
        }
        int iM2865d2 = 0;
        for (int i15 = 0; i15 < this.f35127Q.size(); i15++) {
            iM2865d2 += C1192c.m2865d(((Integer) this.f35127Q.get(i15)).intValue());
        }
        int iM2866e2 = iM2866e + iM2865d2;
        if (!this.f35127Q.isEmpty()) {
            iM2866e2 = iM2866e2 + 1 + C1192c.m2865d(iM2865d2);
        }
        this.f35129X = iM2865d2;
        for (int i16 = 0; i16 < this.f35137h2.size(); i16++) {
            iM2866e2 += C1192c.m2866e(8, (AbstractC10811a) this.f35137h2.get(i16));
        }
        for (int i17 = 0; i17 < this.f35138i2.size(); i17++) {
            iM2866e2 += C1192c.m2866e(9, (AbstractC10811a) this.f35138i2.get(i17));
        }
        for (int i18 = 0; i18 < this.f35139j2.size(); i18++) {
            iM2866e2 += C1192c.m2866e(10, (AbstractC10811a) this.f35139j2.get(i18));
        }
        for (int i19 = 0; i19 < this.f35140k2.size(); i19++) {
            iM2866e2 += C1192c.m2866e(11, (AbstractC10811a) this.f35140k2.get(i19));
        }
        for (int i21 = 0; i21 < this.f35141l2.size(); i21++) {
            iM2866e2 += C1192c.m2866e(13, (AbstractC10811a) this.f35141l2.get(i21));
        }
        int iM2865d3 = 0;
        for (int i22 = 0; i22 < this.f35142m2.size(); i22++) {
            iM2865d3 += C1192c.m2865d(((Integer) this.f35142m2.get(i22)).intValue());
        }
        int iM2866e3 = iM2866e2 + iM2865d3;
        if (!this.f35142m2.isEmpty()) {
            iM2866e3 = iM2866e3 + 2 + C1192c.m2865d(iM2865d3);
        }
        this.f35143n2 = iM2865d3;
        if ((this.f35133c & 8) == 8) {
            iM2866e3 += C1192c.m2864c(17, this.f35144o2);
        }
        if ((this.f35133c & 16) == 16) {
            iM2866e3 += C1192c.m2866e(18, this.f35145p2);
        }
        if ((this.f35133c & 32) == 32) {
            iM2866e3 += C1192c.m2864c(19, this.f35146q2);
        }
        for (int i23 = 0; i23 < this.f35130Y.size(); i23++) {
            iM2866e3 += C1192c.m2866e(20, (AbstractC10811a) this.f35130Y.get(i23));
        }
        int iM2865d4 = 0;
        for (int i24 = 0; i24 < this.f35131Z.size(); i24++) {
            iM2865d4 += C1192c.m2865d(((Integer) this.f35131Z.get(i24)).intValue());
        }
        int iM2866e4 = iM2866e3 + iM2865d4;
        if (!this.f35131Z.isEmpty()) {
            iM2866e4 = iM2866e4 + 2 + C1192c.m2865d(iM2865d4);
        }
        this.f35128V1 = iM2865d4;
        for (int i25 = 0; i25 < this.f35147r2.size(); i25++) {
            iM2866e4 += C1192c.m2866e(25, (AbstractC10811a) this.f35147r2.get(i25));
        }
        if ((this.f35133c & 64) == 64) {
            iM2866e4 += C1192c.m2866e(30, this.f35149s2);
        }
        int iM2865d5 = 0;
        for (int i26 = 0; i26 < this.f35150t2.size(); i26++) {
            iM2865d5 += C1192c.m2865d(((Integer) this.f35150t2.get(i26)).intValue());
        }
        int size = (this.f35150t2.size() * 2) + iM2866e4 + iM2865d5;
        if ((this.f35133c & 128) == 128) {
            size += C1192c.m2866e(32, this.f35151u2);
        }
        for (int i27 = 0; i27 < this.f35152v2.size(); i27++) {
            size += C1192c.m2866e(33, (AbstractC10811a) this.f35152v2.get(i27));
        }
        int size2 = this.f35132b.size() + m20212j() + size;
        this.f35154x2 = size2;
        return size2;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17393d() {
        return C8311i.m17420i();
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: e */
    public final AbstractC10831k mo17394e() {
        C8311i c8311iM17420i = C8311i.m17420i();
        c8311iM17420i.m17422k(this);
        return c8311iM17420i;
    }

    @Override // p511vw.AbstractC10811a
    /* JADX INFO: renamed from: f */
    public final void mo17395f(C1192c c1192c) throws IOException {
        mo17392c();
        C2023w5 c2023w5 = new C2023w5(this);
        if ((this.f35133c & 1) == 1) {
            c1192c.m2887t(1, this.f35134d);
        }
        if (this.f35125L.size() > 0) {
            c1192c.m2874C(18);
            c1192c.m2874C(this.f35126M);
        }
        for (int i11 = 0; i11 < this.f35125L.size(); i11++) {
            c1192c.m2888u(((Integer) this.f35125L.get(i11)).intValue());
        }
        if ((this.f35133c & 2) == 2) {
            c1192c.m2887t(3, this.f35135e);
        }
        if ((this.f35133c & 4) == 4) {
            c1192c.m2887t(4, this.f35136f);
        }
        for (int i12 = 0; i12 < this.f35148s.size(); i12++) {
            c1192c.m2889v(5, (AbstractC10811a) this.f35148s.get(i12));
        }
        for (int i13 = 0; i13 < this.f35124H.size(); i13++) {
            c1192c.m2889v(6, (AbstractC10811a) this.f35124H.get(i13));
        }
        if (this.f35127Q.size() > 0) {
            c1192c.m2874C(58);
            c1192c.m2874C(this.f35129X);
        }
        for (int i14 = 0; i14 < this.f35127Q.size(); i14++) {
            c1192c.m2888u(((Integer) this.f35127Q.get(i14)).intValue());
        }
        for (int i15 = 0; i15 < this.f35137h2.size(); i15++) {
            c1192c.m2889v(8, (AbstractC10811a) this.f35137h2.get(i15));
        }
        for (int i16 = 0; i16 < this.f35138i2.size(); i16++) {
            c1192c.m2889v(9, (AbstractC10811a) this.f35138i2.get(i16));
        }
        for (int i17 = 0; i17 < this.f35139j2.size(); i17++) {
            c1192c.m2889v(10, (AbstractC10811a) this.f35139j2.get(i17));
        }
        for (int i18 = 0; i18 < this.f35140k2.size(); i18++) {
            c1192c.m2889v(11, (AbstractC10811a) this.f35140k2.get(i18));
        }
        for (int i19 = 0; i19 < this.f35141l2.size(); i19++) {
            c1192c.m2889v(13, (AbstractC10811a) this.f35141l2.get(i19));
        }
        if (this.f35142m2.size() > 0) {
            c1192c.m2874C(MOCRLang.THAI);
            c1192c.m2874C(this.f35143n2);
        }
        for (int i21 = 0; i21 < this.f35142m2.size(); i21++) {
            c1192c.m2888u(((Integer) this.f35142m2.get(i21)).intValue());
        }
        if ((this.f35133c & 8) == 8) {
            c1192c.m2887t(17, this.f35144o2);
        }
        if ((this.f35133c & 16) == 16) {
            c1192c.m2889v(18, this.f35145p2);
        }
        if ((this.f35133c & 32) == 32) {
            c1192c.m2887t(19, this.f35146q2);
        }
        for (int i22 = 0; i22 < this.f35130Y.size(); i22++) {
            c1192c.m2889v(20, (AbstractC10811a) this.f35130Y.get(i22));
        }
        if (this.f35131Z.size() > 0) {
            c1192c.m2874C(MOCRLang.MALAYALAM);
            c1192c.m2874C(this.f35128V1);
        }
        for (int i23 = 0; i23 < this.f35131Z.size(); i23++) {
            c1192c.m2888u(((Integer) this.f35131Z.get(i23)).intValue());
        }
        for (int i24 = 0; i24 < this.f35147r2.size(); i24++) {
            c1192c.m2889v(25, (AbstractC10811a) this.f35147r2.get(i24));
        }
        if ((this.f35133c & 64) == 64) {
            c1192c.m2889v(30, this.f35149s2);
        }
        for (int i25 = 0; i25 < this.f35150t2.size(); i25++) {
            c1192c.m2887t(31, ((Integer) this.f35150t2.get(i25)).intValue());
        }
        if ((this.f35133c & 128) == 128) {
            c1192c.m2889v(32, this.f35151u2);
        }
        for (int i26 = 0; i26 < this.f35152v2.size(); i26++) {
            c1192c.m2889v(33, (AbstractC10811a) this.f35152v2.get(i26));
        }
        c2023w5.m4721b(19000, c1192c);
        c1192c.m2892y(this.f35132b);
    }

    /* JADX INFO: renamed from: q */
    public final void m17427q() {
        this.f35134d = 6;
        this.f35135e = 0;
        this.f35136f = 0;
        List list = Collections.EMPTY_LIST;
        this.f35148s = list;
        this.f35124H = list;
        this.f35125L = list;
        this.f35127Q = list;
        this.f35130Y = list;
        this.f35131Z = list;
        this.f35137h2 = list;
        this.f35138i2 = list;
        this.f35139j2 = list;
        this.f35140k2 = list;
        this.f35141l2 = list;
        this.f35142m2 = list;
        this.f35144o2 = 0;
        this.f35145p2 = C8334t0.f35250l2;
        this.f35146q2 = 0;
        this.f35147r2 = list;
        this.f35149s2 = C8346z0.f35362s;
        this.f35150t2 = list;
        this.f35151u2 = C8307g1.f35022e;
        this.f35152v2 = list;
    }

    public C8315k() {
        this.f35126M = -1;
        this.f35129X = -1;
        this.f35128V1 = -1;
        this.f35143n2 = -1;
        this.f35153w2 = (byte) -1;
        this.f35154x2 = -1;
        this.f35132b = AbstractC10817d.f43128a;
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v0 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public C8315k(p511vw.C10819e r22, p511vw.C10823g r23) {
        /*
            Method dump skipped, instruction units count: 1604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pw.C8315k.<init>(vw.e, vw.g):void");
    }
}
