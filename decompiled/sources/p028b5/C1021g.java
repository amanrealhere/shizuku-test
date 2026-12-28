package p028b5;

import androidx.datastore.preferences.protobuf.C0371k;
import java.util.Objects;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1021g {

    /* JADX INFO: renamed from: e */
    public static final C1021g f4466e = new C0371k(0).m1056b();

    /* JADX INFO: renamed from: f */
    public static final String f4467f;

    /* JADX INFO: renamed from: g */
    public static final String f4468g;

    /* JADX INFO: renamed from: h */
    public static final String f4469h;

    /* JADX INFO: renamed from: i */
    public static final String f4470i;

    /* JADX INFO: renamed from: a */
    public final int f4471a;

    /* JADX INFO: renamed from: b */
    public final int f4472b;

    /* JADX INFO: renamed from: c */
    public final int f4473c;

    /* JADX INFO: renamed from: d */
    public final String f4474d;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4467f = Integer.toString(0, 36);
        f4468g = Integer.toString(1, 36);
        f4469h = Integer.toString(2, 36);
        f4470i = Integer.toString(3, 36);
    }

    public C1021g(C0371k c0371k) {
        this.f4471a = c0371k.f1675b;
        this.f4472b = c0371k.f1676c;
        this.f4473c = c0371k.f1677d;
        this.f4474d = (String) c0371k.f1678e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1021g)) {
            return false;
        }
        C1021g c1021g = (C1021g) obj;
        if (this.f4471a == c1021g.f4471a && this.f4472b == c1021g.f4472b && this.f4473c == c1021g.f4473c) {
            String str = c1021g.f4474d;
            int i11 = AbstractC3933g.f20530a;
            if (Objects.equals(this.f4474d, str)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = (((((527 + this.f4471a) * 31) + this.f4472b) * 31) + this.f4473c) * 31;
        String str = this.f4474d;
        return i11 + (str == null ? 0 : str.hashCode());
    }
}
