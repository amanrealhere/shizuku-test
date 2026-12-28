package p463ty;

/* JADX INFO: renamed from: ty.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C9905d {

    /* JADX INFO: renamed from: a */
    public static final char[] f40576a = new char[117];

    /* JADX INFO: renamed from: b */
    public static final byte[] f40577b = new byte[126];

    static {
        for (int i11 = 0; i11 < 32; i11++) {
        }
        m19158a('b', 8);
        m19158a('t', 9);
        m19158a('n', 10);
        m19158a('f', 12);
        m19158a('r', 13);
        m19158a('/', 47);
        m19158a('\"', 34);
        m19158a('\\', 92);
        byte[] bArr = f40577b;
        for (int i12 = 0; i12 < 33; i12++) {
            bArr[i12] = 127;
        }
        bArr[9] = 3;
        bArr[10] = 3;
        bArr[13] = 3;
        bArr[32] = 3;
        bArr[44] = 4;
        bArr[58] = 5;
        bArr[123] = 6;
        bArr[125] = 7;
        bArr[91] = 8;
        bArr[93] = 9;
        bArr[34] = 1;
        bArr[92] = 2;
    }

    /* JADX INFO: renamed from: a */
    public static void m19158a(char c11, int i11) {
        if (c11 != 'u') {
            f40576a[c11] = (char) i11;
        }
    }
}
