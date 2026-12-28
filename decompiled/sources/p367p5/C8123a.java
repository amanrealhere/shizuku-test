package p367p5;

/* JADX INFO: renamed from: p5.a */
/* JADX INFO: loaded from: classes.dex */
public final class C8123a {

    /* JADX INFO: renamed from: a */
    public int f34372a;

    /* JADX INFO: renamed from: b */
    public int f34373b;

    /* JADX INFO: renamed from: c */
    public Object f34374c;

    /* JADX INFO: renamed from: d */
    public int f34375d;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C8123a)) {
                return false;
            }
            C8123a c8123a = (C8123a) obj;
            int i11 = this.f34372a;
            if (i11 != c8123a.f34372a) {
                return false;
            }
            if (i11 != 8 || Math.abs(this.f34375d - this.f34373b) != 1 || this.f34375d != c8123a.f34373b || this.f34373b != c8123a.f34375d) {
                if (this.f34375d != c8123a.f34375d || this.f34373b != c8123a.f34373b) {
                    return false;
                }
                Object obj2 = this.f34374c;
                if (obj2 != null) {
                    if (!obj2.equals(c8123a.f34374c)) {
                        return false;
                    }
                } else if (c8123a.f34374c != null) {
                    return false;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        return (((this.f34372a * 31) + this.f34373b) * 31) + this.f34375d;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[");
        int i11 = this.f34372a;
        if (i11 == 1) {
            str = "add";
        } else if (i11 == 2) {
            str = "rm";
        } else if (i11 != 4) {
            str = i11 != 8 ? "??" : "mv";
        } else {
            str = "up";
        }
        sb2.append(str);
        sb2.append(",s:");
        sb2.append(this.f34373b);
        sb2.append("c:");
        sb2.append(this.f34375d);
        sb2.append(",p:");
        sb2.append(this.f34374c);
        sb2.append("]");
        return sb2.toString();
    }
}
