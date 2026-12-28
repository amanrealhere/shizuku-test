package p578y9;

import p200hv.C5479h;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: y9.md */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12524md {
    /* JADX INFO: renamed from: a */
    public static void m22040a(int i11) {
        if (2 > i11 || i11 >= 37) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "radix ", " was not in valid range ");
            sbM19444j.append(new C5479h(2, 36, 1));
            throw new IllegalArgumentException(sbM19444j.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m22041b(char c11, char c12, boolean z9) {
        if (c11 == c12) {
            return true;
        }
        if (!z9) {
            return false;
        }
        char upperCase = Character.toUpperCase(c11);
        char upperCase2 = Character.toUpperCase(c12);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m22042c(char c11) {
        return Character.isWhitespace(c11) || Character.isSpaceChar(c11);
    }
}
