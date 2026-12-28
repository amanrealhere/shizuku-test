package p334o2;

import com.samsung.android.sesl.token.SeslTokenTypography;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: o2.k */
/* JADX INFO: loaded from: classes.dex */
public final class C7780k implements Comparable {

    /* JADX INFO: renamed from: b */
    public static final C7780k f32540b;

    /* JADX INFO: renamed from: c */
    public static final C7780k f32541c;

    /* JADX INFO: renamed from: d */
    public static final C7780k f32542d;

    /* JADX INFO: renamed from: e */
    public static final List f32543e;

    /* JADX INFO: renamed from: a */
    public final int f32544a;

    static {
        C7780k c7780k = new C7780k(100);
        C7780k c7780k2 = new C7780k(200);
        C7780k c7780k3 = new C7780k(300);
        C7780k c7780k4 = new C7780k(SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular);
        C7780k c7780k5 = new C7780k(500);
        C7780k c7780k6 = new C7780k(SeslTokenTypography.FontWeight.basic_token_sys_font_weight_600_semibold);
        f32540b = c7780k6;
        C7780k c7780k7 = new C7780k(700);
        C7780k c7780k8 = new C7780k(800);
        C7780k c7780k9 = new C7780k(900);
        f32541c = c7780k4;
        f32542d = c7780k5;
        f32543e = AbstractC7333p.m15780j(c7780k, c7780k2, c7780k3, c7780k4, c7780k5, c7780k6, c7780k7, c7780k8, c7780k9);
    }

    public C7780k(int i11) {
        this.f32544a = i11;
        if (1 > i11 || i11 >= 1001) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Font weight can be in range [1, 1000]. Current value: ").toString());
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return AbstractC6405j.m14279g(this.f32544a, ((C7780k) obj).f32544a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C7780k) {
            return this.f32544a == ((C7780k) obj).f32544a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f32544a;
    }

    public final String toString() {
        return AbstractC0073a.m166r(new StringBuilder("FontWeight(weight="), this.f32544a, ')');
    }
}
