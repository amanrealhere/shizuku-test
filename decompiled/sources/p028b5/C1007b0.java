package p028b5;

import android.net.Uri;
import java.util.Objects;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.b0 */
/* JADX INFO: loaded from: classes.dex */
public class C1007b0 {

    /* JADX INFO: renamed from: h */
    public static final String f4200h;

    /* JADX INFO: renamed from: i */
    public static final String f4201i;

    /* JADX INFO: renamed from: j */
    public static final String f4202j;

    /* JADX INFO: renamed from: k */
    public static final String f4203k;

    /* JADX INFO: renamed from: l */
    public static final String f4204l;

    /* JADX INFO: renamed from: m */
    public static final String f4205m;

    /* JADX INFO: renamed from: n */
    public static final String f4206n;

    /* JADX INFO: renamed from: a */
    public final Uri f4207a;

    /* JADX INFO: renamed from: b */
    public final String f4208b;

    /* JADX INFO: renamed from: c */
    public final String f4209c;

    /* JADX INFO: renamed from: d */
    public final int f4210d;

    /* JADX INFO: renamed from: e */
    public final int f4211e;

    /* JADX INFO: renamed from: f */
    public final String f4212f;

    /* JADX INFO: renamed from: g */
    public final String f4213g;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4200h = Integer.toString(0, 36);
        f4201i = Integer.toString(1, 36);
        f4202j = Integer.toString(2, 36);
        f4203k = Integer.toString(3, 36);
        f4204l = Integer.toString(4, 36);
        f4205m = Integer.toString(5, 36);
        f4206n = Integer.toString(6, 36);
    }

    public C1007b0(C1004a0 c1004a0) {
        this.f4207a = (Uri) c1004a0.f4178c;
        this.f4208b = (String) c1004a0.f4179d;
        this.f4209c = (String) c1004a0.f4180e;
        this.f4210d = c1004a0.f4176a;
        this.f4211e = c1004a0.f4177b;
        this.f4212f = (String) c1004a0.f4181f;
        this.f4213g = (String) c1004a0.f4182g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1007b0)) {
            return false;
        }
        C1007b0 c1007b0 = (C1007b0) obj;
        if (this.f4207a.equals(c1007b0.f4207a)) {
            String str = c1007b0.f4208b;
            int i11 = AbstractC3933g.f20530a;
            if (Objects.equals(this.f4208b, str) && Objects.equals(this.f4209c, c1007b0.f4209c) && this.f4210d == c1007b0.f4210d && this.f4211e == c1007b0.f4211e && Objects.equals(this.f4212f, c1007b0.f4212f) && Objects.equals(this.f4213g, c1007b0.f4213g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f4207a.hashCode() * 31;
        String str = this.f4208b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f4209c;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f4210d) * 31) + this.f4211e) * 31;
        String str3 = this.f4212f;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f4213g;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }
}
