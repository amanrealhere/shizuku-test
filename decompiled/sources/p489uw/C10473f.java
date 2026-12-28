package p489uw;

/* JADX INFO: renamed from: uw.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C10473f implements Comparable {

    /* JADX INFO: renamed from: a */
    public final String f41892a;

    /* JADX INFO: renamed from: b */
    public final boolean f41893b;

    public C10473f(String str, boolean z9) {
        if (str == null) {
            m19771a(0);
            throw null;
        }
        this.f41892a = str;
        this.f41893b = z9;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m19771a(int i11) {
        String str = (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) ? 2 : 3];
        if (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/name/Name";
        } else {
            objArr[0] = "name";
        }
        if (i11 == 1) {
            objArr[1] = "asString";
        } else if (i11 == 2) {
            objArr[1] = "getIdentifier";
        } else if (i11 == 3 || i11 == 4) {
            objArr[1] = "asStringStripSpecialMarkers";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/name/Name";
        }
        switch (i11) {
            case 1:
            case 2:
            case 3:
            case 4:
                break;
            case 5:
                objArr[2] = "identifier";
                break;
            case 6:
                objArr[2] = "isValidIdentifier";
                break;
            case 7:
                objArr[2] = "identifierIfValid";
                break;
            case 8:
                objArr[2] = "special";
                break;
            case 9:
                objArr[2] = "guessByFirstCharacter";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 1 && i11 != 2 && i11 != 3 && i11 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: d */
    public static C10473f m19772d(String str) {
        if (str != null) {
            return str.startsWith("<") ? m19775g(str) : m19773e(str);
        }
        m19771a(9);
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public static C10473f m19773e(String str) {
        if (str != null) {
            return new C10473f(str, false);
        }
        m19771a(5);
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m19774f(String str) {
        if (str == null) {
            m19771a(6);
            throw null;
        }
        if (str.isEmpty() || str.startsWith("<")) {
            return false;
        }
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == '.' || cCharAt == '/' || cCharAt == '\\') {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public static C10473f m19775g(String str) {
        if (str == null) {
            m19771a(8);
            throw null;
        }
        if (str.startsWith("<")) {
            return new C10473f(str, true);
        }
        throw new IllegalArgumentException("special name must start with '<': ".concat(str));
    }

    /* JADX INFO: renamed from: b */
    public final String m19776b() {
        String str = this.f41892a;
        if (str != null) {
            return str;
        }
        m19771a(1);
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public final String m19777c() {
        if (this.f41893b) {
            throw new IllegalStateException("not identifier: " + this);
        }
        String strM19776b = m19776b();
        if (strM19776b != null) {
            return strM19776b;
        }
        m19771a(2);
        throw null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f41892a.compareTo(((C10473f) obj).f41892a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10473f)) {
            return false;
        }
        C10473f c10473f = (C10473f) obj;
        return this.f41893b == c10473f.f41893b && this.f41892a.equals(c10473f.f41892a);
    }

    public final int hashCode() {
        return (this.f41892a.hashCode() * 31) + (this.f41893b ? 1 : 0);
    }

    public final String toString() {
        return this.f41892a;
    }
}
