package bd;

/* JADX INFO: renamed from: bd.s */
/* JADX INFO: loaded from: classes.dex */
public final class C1123s implements CharSequence {

    /* JADX INFO: renamed from: a */
    public char[] f4983a;

    /* JADX INFO: renamed from: b */
    public String f4984b;

    @Override // java.lang.CharSequence
    public final char charAt(int i11) {
        return this.f4983a[i11];
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f4983a.length;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i11, int i12) {
        return new String(this.f4983a, i11, i12 - i11);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        if (this.f4984b == null) {
            this.f4984b = new String(this.f4983a);
        }
        return this.f4984b;
    }
}
