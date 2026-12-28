package p545x9;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: x9.f9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11723f9 {
    /* JADX INFO: renamed from: a */
    public static final String m21015a(String str) {
        char cCharAt;
        AbstractC6405j.m14278f(str, "<this>");
        if (str.length() == 0 || 'a' > (cCharAt = str.charAt(0)) || cCharAt >= '{') {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        sb2.append(Character.toUpperCase(cCharAt));
        sb2.append((CharSequence) str, 1, str.length());
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m21016b(int i11, String str) {
        char cCharAt = str.charAt(i11);
        return 'A' <= cCharAt && cCharAt < '[';
    }

    /* JADX INFO: renamed from: c */
    public static final String m21017c(String str) {
        AbstractC6405j.m14278f(str, "<this>");
        StringBuilder sb2 = new StringBuilder(str.length());
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if ('A' <= cCharAt && cCharAt < '[') {
                cCharAt = Character.toLowerCase(cCharAt);
            }
            sb2.append(cCharAt);
        }
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }
}
