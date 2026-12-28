package p513vy;

import java.util.Comparator;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: vy.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C10865h implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String a11 = (String) obj;
        String b9 = (String) obj2;
        AbstractC6405j.m14278f(a11, "a");
        AbstractC6405j.m14278f(b9, "b");
        int iMin = Math.min(a11.length(), b9.length());
        for (int i11 = 4; i11 < iMin; i11++) {
            char cCharAt = a11.charAt(i11);
            char cCharAt2 = b9.charAt(i11);
            if (cCharAt != cCharAt2) {
                return AbstractC6405j.m14279g(cCharAt, cCharAt2) < 0 ? -1 : 1;
            }
        }
        int length = a11.length();
        int length2 = b9.length();
        if (length != length2) {
            return length < length2 ? -1 : 1;
        }
        return 0;
    }
}
