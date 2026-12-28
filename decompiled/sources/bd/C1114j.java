package bd;

/* JADX INFO: renamed from: bd.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1114j extends Number {

    /* JADX INFO: renamed from: a */
    public final String f4955a;

    public C1114j(String str) {
        this.f4955a = str;
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.f4955a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1114j) {
            return this.f4955a.equals(((C1114j) obj).f4955a);
        }
        return false;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.f4955a);
    }

    public final int hashCode() {
        return this.f4955a.hashCode();
    }

    @Override // java.lang.Number
    public final int intValue() {
        String str = this.f4955a;
        try {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(str);
            }
        } catch (NumberFormatException unused2) {
            return AbstractC1112h.m2784j(str).intValue();
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        String str = this.f4955a;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return AbstractC1112h.m2784j(str).longValue();
        }
    }

    public final String toString() {
        return this.f4955a;
    }
}
