package p163g0;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import p004a3.AbstractC0073a;
import p083d4.C3896m1;
import p301m3.C7141d;
import p450t0.C9619a1;
import p450t0.C9629d;
import p450t0.C9664o0;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;

/* JADX INFO: renamed from: g0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C4940a implements InterfaceC4996z0 {

    /* JADX INFO: renamed from: a */
    public final int f23427a;

    /* JADX INFO: renamed from: b */
    public final String f23428b;

    /* JADX INFO: renamed from: c */
    public final C9619a1 f23429c;

    /* JADX INFO: renamed from: d */
    public final C9619a1 f23430d;

    public C4940a(int i11, String str) {
        this.f23427a = i11;
        this.f23428b = str;
        C9664o0 c9664o0 = C9664o0.f39924f;
        this.f23429c = C9629d.m18748F(C7141d.f30399e, c9664o0);
        this.f23430d = C9629d.m18748F(Boolean.TRUE, c9664o0);
    }

    @Override // p163g0.InterfaceC4996z0
    /* JADX INFO: renamed from: a */
    public final int mo12374a(InterfaceC10641b interfaceC10641b, EnumC10649j enumC10649j) {
        return m12378e().f30400a;
    }

    @Override // p163g0.InterfaceC4996z0
    /* JADX INFO: renamed from: b */
    public final int mo12375b(InterfaceC10641b interfaceC10641b, EnumC10649j enumC10649j) {
        return m12378e().f30402c;
    }

    @Override // p163g0.InterfaceC4996z0
    /* JADX INFO: renamed from: c */
    public final int mo12376c(InterfaceC10641b interfaceC10641b) {
        return m12378e().f30401b;
    }

    @Override // p163g0.InterfaceC4996z0
    /* JADX INFO: renamed from: d */
    public final int mo12377d(InterfaceC10641b interfaceC10641b) {
        return m12378e().f30403d;
    }

    /* JADX INFO: renamed from: e */
    public final C7141d m12378e() {
        return (C7141d) this.f23429c.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4940a) {
            return this.f23427a == ((C4940a) obj).f23427a;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m12379f(C3896m1 c3896m1, int i11) {
        int i12 = this.f23427a;
        if (i11 == 0 || (i11 & i12) != 0) {
            this.f23429c.setValue(c3896m1.f20458a.mo11294f(i12));
            this.f23430d.setValue(Boolean.valueOf(c3896m1.f20458a.mo11296m(i12)));
        }
    }

    public final int hashCode() {
        return this.f23427a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f23428b);
        sb2.append('(');
        sb2.append(m12378e().f30400a);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(m12378e().f30401b);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(m12378e().f30402c);
        sb2.append(ArcCommonLog.TAG_COMMA);
        return AbstractC0073a.m166r(sb2, m12378e().f30403d, ')');
    }
}
