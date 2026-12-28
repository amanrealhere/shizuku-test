package p545x9;

/* JADX INFO: renamed from: x9.p */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11833p {
    /* JADX INFO: renamed from: a */
    public static String m21150a(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb2 = new StringBuilder(str2.length() + str.length());
        for (int i11 = 0; i11 < str.length(); i11++) {
            sb2.append(str.charAt(i11));
            if (str2.length() > i11) {
                sb2.append(str2.charAt(i11));
            }
        }
        return sb2.toString();
    }
}
