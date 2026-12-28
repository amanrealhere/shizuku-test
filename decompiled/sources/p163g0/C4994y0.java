package p163g0;

import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p450t0.C9619a1;
import p450t0.C9629d;
import p450t0.C9664o0;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;

/* JADX INFO: renamed from: g0.y0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4994y0 implements InterfaceC4996z0 {

    /* JADX INFO: renamed from: a */
    public final String f23568a;

    /* JADX INFO: renamed from: b */
    public final C9619a1 f23569b;

    public C4994y0(C4953e0 c4953e0, String str) {
        this.f23568a = str;
        this.f23569b = C9629d.m18748F(c4953e0, C9664o0.f39924f);
    }

    @Override // p163g0.InterfaceC4996z0
    /* JADX INFO: renamed from: a */
    public final int mo12374a(InterfaceC10641b interfaceC10641b, EnumC10649j enumC10649j) {
        return m12412e().f23475a;
    }

    @Override // p163g0.InterfaceC4996z0
    /* JADX INFO: renamed from: b */
    public final int mo12375b(InterfaceC10641b interfaceC10641b, EnumC10649j enumC10649j) {
        return m12412e().f23477c;
    }

    @Override // p163g0.InterfaceC4996z0
    /* JADX INFO: renamed from: c */
    public final int mo12376c(InterfaceC10641b interfaceC10641b) {
        return m12412e().f23476b;
    }

    @Override // p163g0.InterfaceC4996z0
    /* JADX INFO: renamed from: d */
    public final int mo12377d(InterfaceC10641b interfaceC10641b) {
        return m12412e().f23478d;
    }

    /* JADX INFO: renamed from: e */
    public final C4953e0 m12412e() {
        return (C4953e0) this.f23569b.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C4994y0) {
            return AbstractC6405j.m14274b(m12412e(), ((C4994y0) obj).m12412e());
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m12413f(C4953e0 c4953e0) {
        this.f23569b.setValue(c4953e0);
    }

    public final int hashCode() {
        return this.f23568a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f23568a);
        sb2.append("(left=");
        sb2.append(m12412e().f23475a);
        sb2.append(", top=");
        sb2.append(m12412e().f23476b);
        sb2.append(", right=");
        sb2.append(m12412e().f23477c);
        sb2.append(", bottom=");
        return AbstractC0073a.m166r(sb2, m12412e().f23478d, ')');
    }
}
