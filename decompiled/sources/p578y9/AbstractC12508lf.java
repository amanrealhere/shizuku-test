package p578y9;

/* JADX INFO: renamed from: y9.lf */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12508lf {
    /* JADX INFO: renamed from: a */
    public static boolean m22024a(char c11) {
        return c11 >= 'A' && c11 <= 'Z';
    }

    /* JADX INFO: renamed from: b */
    public static String m22025b(String str) {
        int length = str.length();
        int i11 = 0;
        while (i11 < length) {
            if (m22024a(str.charAt(i11))) {
                char[] charArray = str.toCharArray();
                while (i11 < length) {
                    char c11 = charArray[i11];
                    if (m22024a(c11)) {
                        charArray[i11] = (char) (c11 ^ ' ');
                    }
                    i11++;
                }
                return String.valueOf(charArray);
            }
            i11++;
        }
        return str;
    }
}
