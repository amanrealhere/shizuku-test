package p465u0;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import p040c0.C1308v0;
import p042c2.C1474v;
import p450t0.C9629d;
import p450t0.C9663o;
import p545x9.AbstractC11820na;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: u0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C9965b {

    /* JADX INFO: renamed from: a */
    public final C9663o f40820a;

    /* JADX INFO: renamed from: b */
    public C9963a f40821b;

    /* JADX INFO: renamed from: c */
    public boolean f40822c;

    /* JADX INFO: renamed from: f */
    public int f40825f;

    /* JADX INFO: renamed from: g */
    public int f40826g;

    /* JADX INFO: renamed from: l */
    public int f40831l;

    /* JADX INFO: renamed from: d */
    public final C1474v f40823d = new C1474v(1, false);

    /* JADX INFO: renamed from: e */
    public final boolean f40824e = true;

    /* JADX INFO: renamed from: h */
    public final C1308v0 f40827h = new C1308v0(2);

    /* JADX INFO: renamed from: i */
    public int f40828i = -1;

    /* JADX INFO: renamed from: j */
    public int f40829j = -1;

    /* JADX INFO: renamed from: k */
    public int f40830k = -1;

    public C9965b(C9663o c9663o, C9963a c9963a) {
        this.f40820a = c9663o;
        this.f40821b = c9963a;
    }

    /* JADX INFO: renamed from: a */
    public final void m19251a() {
        m19253c();
        C1308v0 c1308v0 = this.f40827h;
        if (c1308v0.f5413b.isEmpty()) {
            this.f40826g++;
        } else {
            ArrayList arrayList = c1308v0.f5413b;
            arrayList.remove(arrayList.size() - 1);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m19252b() {
        Throwable th2;
        int i11;
        int i12 = this.f40826g;
        if (i12 > 0) {
            C9970d0 c9970d0 = this.f40821b.f40818a;
            C9964a0 c9964a0 = C9964a0.f40819c;
            int i13 = c9964a0.f40836b;
            c9970d0.m19264h(c9964a0);
            AbstractC11820na.m21125a(c9970d0, 0, i12);
            int i14 = c9970d0.f40844g;
            th2 = null;
            int i15 = c9964a0.f40835a;
            i11 = 1;
            if (i14 != C9970d0.m19257a(c9970d0, i15) || c9970d0.f40845h != C9970d0.m19257a(c9970d0, i13)) {
                StringBuilder sb2 = new StringBuilder();
                int i16 = 0;
                for (int i17 = 0; i17 < i15; i17++) {
                    if (((1 << i17) & c9970d0.f40844g) != 0) {
                        if (i16 > 0) {
                            sb2.append(ArcCommonLog.TAG_COMMA);
                        }
                        sb2.append(c9964a0.mo19250b(i17));
                        i16++;
                    }
                }
                String string = sb2.toString();
                StringBuilder sbM17553n = AbstractC8471a.m17553n(string, "StringBuilder().apply(builderAction).toString()");
                int i18 = 0;
                int i19 = 0;
                while (i19 < i13) {
                    int i21 = i13;
                    if (((1 << i19) & c9970d0.f40845h) != 0) {
                        if (i16 > 0) {
                            sbM17553n.append(ArcCommonLog.TAG_COMMA);
                        }
                        sbM17553n.append(c9964a0.mo19256c(i19));
                        i18++;
                    }
                    i19++;
                    i13 = i21;
                }
                String string2 = sbM17553n.toString();
                AbstractC6405j.m14277e(string2, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb3 = new StringBuilder("Error while pushing ");
                sb3.append(c9964a0);
                sb3.append(". Not all arguments were provided. Missing ");
                AbstractC8471a.m17561v(sb3, i16, " int arguments (", string, ") and ");
                AbstractC8471a.m17536A(sb3, i18, " object arguments (", string2, ").");
                throw null;
            }
            this.f40826g = 0;
        } else {
            th2 = null;
            i11 = 1;
        }
        C1308v0 c1308v0 = this.f40827h;
        ArrayList arrayList = c1308v0.f5413b;
        ArrayList arrayList2 = c1308v0.f5413b;
        if (arrayList.isEmpty()) {
            return;
        }
        C9963a c9963a = this.f40821b;
        int size = arrayList2.size();
        Object[] objArr = new Object[size];
        for (int i22 = 0; i22 < size; i22++) {
            objArr[i22] = arrayList2.get(i22);
        }
        c9963a.getClass();
        if (size != 0) {
            C9970d0 c9970d1 = c9963a.f40818a;
            C9973g c9973g = C9973g.f40848c;
            int i23 = c9973g.f40836b;
            int i24 = c9973g.f40835a;
            c9970d1.m19264h(c9973g);
            AbstractC11820na.m21126b(c9970d1, 0, objArr);
            if (c9970d1.f40844g != C9970d0.m19257a(c9970d1, i24) || c9970d1.f40845h != C9970d0.m19257a(c9970d1, i23)) {
                StringBuilder sb4 = new StringBuilder();
                int i25 = 0;
                for (int i26 = 0; i26 < i24; i26++) {
                    if (((i11 << i26) & c9970d1.f40844g) != 0) {
                        if (i25 > 0) {
                            sb4.append(ArcCommonLog.TAG_COMMA);
                        }
                        sb4.append(c9973g.mo19250b(i26));
                        i25++;
                    }
                }
                String string3 = sb4.toString();
                StringBuilder sbM17553n2 = AbstractC8471a.m17553n(string3, "StringBuilder().apply(builderAction).toString()");
                int i27 = 0;
                int i28 = 0;
                while (i27 < i23) {
                    int i29 = i23;
                    if (((i11 << i27) & c9970d1.f40845h) != 0) {
                        if (i25 > 0) {
                            sbM17553n2.append(ArcCommonLog.TAG_COMMA);
                        }
                        sbM17553n2.append(c9973g.mo19256c(i27));
                        i28++;
                    }
                    i27++;
                    i23 = i29;
                }
                String string4 = sbM17553n2.toString();
                AbstractC6405j.m14277e(string4, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb5 = new StringBuilder("Error while pushing ");
                sb5.append(c9973g);
                sb5.append(". Not all arguments were provided. Missing ");
                AbstractC8471a.m17561v(sb5, i25, " int arguments (", string3, ") and ");
                AbstractC8471a.m17536A(sb5, i28, " object arguments (", string4, ").");
                throw th2;
            }
        }
        arrayList2.clear();
    }

    /* JADX INFO: renamed from: c */
    public final void m19253c() {
        int i11 = this.f40831l;
        if (i11 > 0) {
            int i12 = this.f40828i;
            int i13 = 1;
            if (i12 >= 0) {
                m19252b();
                C9970d0 c9970d0 = this.f40821b.f40818a;
                C9986t c9986t = C9986t.f40865c;
                int i14 = c9986t.f40836b;
                c9970d0.m19264h(c9986t);
                AbstractC11820na.m21125a(c9970d0, 0, i12);
                AbstractC11820na.m21125a(c9970d0, 1, i11);
                int i15 = c9970d0.f40844g;
                int i16 = c9986t.f40835a;
                if (i15 != C9970d0.m19257a(c9970d0, i16) || c9970d0.f40845h != C9970d0.m19257a(c9970d0, i14)) {
                    StringBuilder sb2 = new StringBuilder();
                    int i17 = 0;
                    int i18 = 0;
                    while (i17 < i16) {
                        int i19 = i13;
                        if (((i13 << i17) & c9970d0.f40844g) != 0) {
                            if (i18 > 0) {
                                sb2.append(ArcCommonLog.TAG_COMMA);
                            }
                            sb2.append(c9986t.mo19250b(i17));
                            i18++;
                        }
                        i17++;
                        i13 = i19;
                    }
                    int i21 = i13;
                    String string = sb2.toString();
                    StringBuilder sbM17553n = AbstractC8471a.m17553n(string, "StringBuilder().apply(builderAction).toString()");
                    int i22 = 0;
                    int i23 = 0;
                    while (i22 < i14) {
                        int i24 = i14;
                        if (((i21 << i22) & c9970d0.f40845h) != 0) {
                            if (i18 > 0) {
                                sbM17553n.append(ArcCommonLog.TAG_COMMA);
                            }
                            sbM17553n.append(c9986t.mo19256c(i22));
                            i23++;
                        }
                        i22++;
                        i14 = i24;
                    }
                    String string2 = sbM17553n.toString();
                    AbstractC6405j.m14277e(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                    sb3.append(c9986t);
                    sb3.append(". Not all arguments were provided. Missing ");
                    AbstractC8471a.m17561v(sb3, i18, " int arguments (", string, ") and ");
                    AbstractC8471a.m17536A(sb3, i23, " object arguments (", string2, ").");
                    throw null;
                }
                this.f40828i = -1;
            } else {
                int i25 = this.f40830k;
                int i26 = this.f40829j;
                m19252b();
                C9970d0 c9970d1 = this.f40821b.f40818a;
                C9983q c9983q = C9983q.f40862c;
                int i27 = c9983q.f40836b;
                c9970d1.m19264h(c9983q);
                AbstractC11820na.m21125a(c9970d1, 1, i25);
                AbstractC11820na.m21125a(c9970d1, 0, i26);
                AbstractC11820na.m21125a(c9970d1, 2, i11);
                int i28 = c9970d1.f40844g;
                int i29 = c9983q.f40835a;
                if (i28 != C9970d0.m19257a(c9970d1, i29) || c9970d1.f40845h != C9970d0.m19257a(c9970d1, i27)) {
                    StringBuilder sb4 = new StringBuilder();
                    int i31 = 0;
                    for (int i32 = 0; i32 < i29; i32++) {
                        if (((1 << i32) & c9970d1.f40844g) != 0) {
                            if (i31 > 0) {
                                sb4.append(ArcCommonLog.TAG_COMMA);
                            }
                            sb4.append(c9983q.mo19250b(i32));
                            i31++;
                        }
                    }
                    String string3 = sb4.toString();
                    StringBuilder sbM17553n2 = AbstractC8471a.m17553n(string3, "StringBuilder().apply(builderAction).toString()");
                    int i33 = 0;
                    int i34 = 0;
                    while (i33 < i27) {
                        int i35 = i27;
                        if (((1 << i33) & c9970d1.f40845h) != 0) {
                            if (i31 > 0) {
                                sbM17553n2.append(ArcCommonLog.TAG_COMMA);
                            }
                            sbM17553n2.append(c9983q.mo19256c(i33));
                            i34++;
                        }
                        i33++;
                        i27 = i35;
                    }
                    String string4 = sbM17553n2.toString();
                    AbstractC6405j.m14277e(string4, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb5 = new StringBuilder("Error while pushing ");
                    sb5.append(c9983q);
                    sb5.append(". Not all arguments were provided. Missing ");
                    AbstractC8471a.m17561v(sb5, i31, " int arguments (", string3, ") and ");
                    AbstractC8471a.m17536A(sb5, i34, " object arguments (", string4, ").");
                    throw null;
                }
                this.f40829j = -1;
                this.f40830k = -1;
            }
            this.f40831l = 0;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m19254d(boolean z9) {
        C9663o c9663o = this.f40820a;
        int i11 = z9 ? c9663o.f39883F.f39934i : c9663o.f39883F.f39932g;
        int i12 = i11 - this.f40825f;
        if (i12 < 0) {
            C9629d.m18778s("Tried to seek backward");
            throw null;
        }
        if (i12 > 0) {
            C9970d0 c9970d0 = this.f40821b.f40818a;
            C9969d c9969d = C9969d.f40837c;
            int i13 = c9969d.f40836b;
            c9970d0.m19264h(c9969d);
            AbstractC11820na.m21125a(c9970d0, 0, i12);
            int i14 = c9970d0.f40844g;
            int i15 = c9969d.f40835a;
            if (i14 == C9970d0.m19257a(c9970d0, i15) && c9970d0.f40845h == C9970d0.m19257a(c9970d0, i13)) {
                this.f40825f = i11;
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            int i16 = 0;
            for (int i17 = 0; i17 < i15; i17++) {
                if (((1 << i17) & c9970d0.f40844g) != 0) {
                    if (i16 > 0) {
                        sb2.append(ArcCommonLog.TAG_COMMA);
                    }
                    sb2.append(c9969d.mo19250b(i17));
                    i16++;
                }
            }
            String string = sb2.toString();
            StringBuilder sbM17553n = AbstractC8471a.m17553n(string, "StringBuilder().apply(builderAction).toString()");
            int i18 = 0;
            for (int i19 = 0; i19 < i13; i19++) {
                if (((1 << i19) & c9970d0.f40845h) != 0) {
                    if (i16 > 0) {
                        sbM17553n.append(ArcCommonLog.TAG_COMMA);
                    }
                    sbM17553n.append(c9969d.mo19256c(i19));
                    i18++;
                }
            }
            String string2 = sbM17553n.toString();
            AbstractC6405j.m14277e(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(c9969d);
            sb3.append(". Not all arguments were provided. Missing ");
            AbstractC8471a.m17561v(sb3, i16, " int arguments (", string, ") and ");
            AbstractC8471a.m17536A(sb3, i18, " object arguments (", string2, ").");
            throw null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m19255e(int i11, int i12) {
        if (i12 > 0) {
            if (!(i11 >= 0)) {
                C9629d.m18778s("Invalid remove index " + i11);
                throw null;
            }
            if (this.f40828i == i11) {
                this.f40831l += i12;
                return;
            }
            m19253c();
            this.f40828i = i11;
            this.f40831l = i12;
        }
    }
}
