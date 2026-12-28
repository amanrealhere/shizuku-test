package p028b5;

import java.util.Objects;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.o */
/* JADX INFO: loaded from: classes.dex */
public final class C1037o {

    /* JADX INFO: renamed from: c */
    public static final String f4629c;

    /* JADX INFO: renamed from: d */
    public static final String f4630d;

    /* JADX INFO: renamed from: a */
    public final String f4631a;

    /* JADX INFO: renamed from: b */
    public final String f4632b;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4629c = Integer.toString(0, 36);
        f4630d = Integer.toString(1, 36);
    }

    public C1037o(String str, String str2) {
        this.f4631a = AbstractC3933g.m11368c(str);
        this.f4632b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1037o.class == obj.getClass()) {
            C1037o c1037o = (C1037o) obj;
            String str = c1037o.f4631a;
            int i11 = AbstractC3933g.f20530a;
            if (Objects.equals(this.f4631a, str) && Objects.equals(this.f4632b, c1037o.f4632b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f4632b.hashCode() * 31;
        String str = this.f4631a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
