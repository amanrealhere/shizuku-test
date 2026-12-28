package p083d4;

import android.view.View;
import java.util.Objects;
import p301m3.C7141d;

/* JADX INFO: renamed from: d4.k1 */
/* JADX INFO: loaded from: classes.dex */
public class C3890k1 {

    /* JADX INFO: renamed from: b */
    public static final C3896m1 f20453b = new C3863b1().mo11247b().f20458a.mo11268a().f20458a.mo11262b().f20458a.mo11263c();

    /* JADX INFO: renamed from: a */
    public final C3896m1 f20454a;

    public C3890k1(C3896m1 c3896m1) {
        this.f20454a = c3896m1;
    }

    /* JADX INFO: renamed from: a */
    public C3896m1 mo11268a() {
        return this.f20454a;
    }

    /* JADX INFO: renamed from: b */
    public C3896m1 mo11262b() {
        return this.f20454a;
    }

    /* JADX INFO: renamed from: c */
    public C3896m1 mo11263c() {
        return this.f20454a;
    }

    /* JADX INFO: renamed from: d */
    public void mo11282d(View view) {
    }

    /* JADX INFO: renamed from: e */
    public C3870e mo11269e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3890k1)) {
            return false;
        }
        C3890k1 c3890k1 = (C3890k1) obj;
        return mo11254l() == c3890k1.mo11254l() && mo11265k() == c3890k1.mo11265k() && Objects.equals(mo11253i(), c3890k1.mo11253i()) && Objects.equals(mo11264h(), c3890k1.mo11264h()) && Objects.equals(mo11269e(), c3890k1.mo11269e());
    }

    /* JADX INFO: renamed from: f */
    public C7141d mo11294f(int i11) {
        return C7141d.f30399e;
    }

    /* JADX INFO: renamed from: g */
    public C7141d mo11295g(int i11) {
        if ((i11 & 8) == 0) {
            return C7141d.f30399e;
        }
        throw new IllegalArgumentException("Unable to query the maximum insets for IME");
    }

    /* JADX INFO: renamed from: h */
    public C7141d mo11264h() {
        return C7141d.f30399e;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(mo11254l()), Boolean.valueOf(mo11265k()), mo11253i(), mo11264h(), mo11269e());
    }

    /* JADX INFO: renamed from: i */
    public C7141d mo11253i() {
        return C7141d.f30399e;
    }

    /* JADX INFO: renamed from: j */
    public C3896m1 mo11270j(int i11, int i12, int i13, int i14) {
        return f20453b;
    }

    /* JADX INFO: renamed from: k */
    public boolean mo11265k() {
        return false;
    }

    /* JADX INFO: renamed from: l */
    public boolean mo11254l() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public boolean mo11296m(int i11) {
        return true;
    }

    /* JADX INFO: renamed from: n */
    public void mo11255n(C7141d[] c7141dArr) {
    }

    /* JADX INFO: renamed from: o */
    public void mo11256o(C3896m1 c3896m1) {
    }

    /* JADX INFO: renamed from: p */
    public void mo11257p(int i11) {
    }
}
