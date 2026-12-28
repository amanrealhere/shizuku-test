package p027b4;

/* JADX INFO: renamed from: b4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0993a {

    /* JADX INFO: renamed from: e */
    public static final byte[] f4132e = new byte[1792];

    /* JADX INFO: renamed from: a */
    public final String f4133a;

    /* JADX INFO: renamed from: b */
    public final int f4134b;

    /* JADX INFO: renamed from: c */
    public int f4135c;

    /* JADX INFO: renamed from: d */
    public char f4136d;

    static {
        for (int i11 = 0; i11 < 1792; i11++) {
            f4132e[i11] = Character.getDirectionality(i11);
        }
    }

    public C0993a(String str) {
        this.f4133a = str;
        this.f4134b = str.length();
    }

    /* JADX INFO: renamed from: a */
    public final byte m2539a() {
        int i11 = this.f4135c - 1;
        String str = this.f4133a;
        char cCharAt = str.charAt(i11);
        this.f4136d = cCharAt;
        if (Character.isLowSurrogate(cCharAt)) {
            int iCodePointBefore = Character.codePointBefore(str, this.f4135c);
            this.f4135c -= Character.charCount(iCodePointBefore);
            return Character.getDirectionality(iCodePointBefore);
        }
        this.f4135c--;
        char c11 = this.f4136d;
        return c11 < 1792 ? f4132e[c11] : Character.getDirectionality(c11);
    }
}
