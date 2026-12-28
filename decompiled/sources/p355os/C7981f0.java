package p355os;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: os.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7981f0 extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f33871b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C7983g0 f33872c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7981f0(C7983g0 c7983g0, int i11) {
        super(0);
        this.f33871b = i11;
        this.f33872c = c7983g0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int iM21679z;
        int i11 = this.f33871b;
        C7983g0 c7983g0 = this.f33872c;
        switch (i11) {
            case 0:
                String str = c7983g0.f33881h;
                int iM21679z2 = AbstractC12165o.m21679z(str, '#', 0, 6) + 1;
                if (iM21679z2 == 0) {
                    return "";
                }
                String strSubstring = str.substring(iM21679z2);
                AbstractC6405j.m14277e(strSubstring, "this as java.lang.String).substring(startIndex)");
                return strSubstring;
            case 1:
                String str2 = c7983g0.f33881h;
                String str3 = c7983g0.f33879f;
                if (str3 == null) {
                    return null;
                }
                if (str3.length() == 0) {
                    return "";
                }
                String strSubstring2 = str2.substring(AbstractC12165o.m21679z(str2, ':', c7983g0.f33874a.f33865a.length() + 3, 4) + 1, AbstractC12165o.m21679z(str2, '@', 0, 6));
                AbstractC6405j.m14277e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                return strSubstring2;
            case 2:
                ArrayList arrayList = c7983g0.f33877d;
                String str4 = c7983g0.f33881h;
                if (arrayList.isEmpty() || (iM21679z = AbstractC12165o.m21679z(str4, '/', c7983g0.f33874a.f33865a.length() + 3, 4)) == -1) {
                    return "";
                }
                int iM21647B = AbstractC12165o.m21647B(str4, new char[]{'?', '#'}, iM21679z, false);
                if (iM21647B == -1) {
                    String strSubstring3 = str4.substring(iM21679z);
                    AbstractC6405j.m14277e(strSubstring3, "this as java.lang.String).substring(startIndex)");
                    return strSubstring3;
                }
                String strSubstring4 = str4.substring(iM21679z, iM21647B);
                AbstractC6405j.m14277e(strSubstring4, "this as java.lang.String…ing(startIndex, endIndex)");
                return strSubstring4;
            case 3:
                String str5 = c7983g0.f33881h;
                int iM21679z3 = AbstractC12165o.m21679z(str5, '/', c7983g0.f33874a.f33865a.length() + 3, 4);
                if (iM21679z3 == -1) {
                    return "";
                }
                int iM21679z4 = AbstractC12165o.m21679z(str5, '#', iM21679z3, 4);
                if (iM21679z4 == -1) {
                    String strSubstring5 = str5.substring(iM21679z3);
                    AbstractC6405j.m14277e(strSubstring5, "this as java.lang.String).substring(startIndex)");
                    return strSubstring5;
                }
                String strSubstring6 = str5.substring(iM21679z3, iM21679z4);
                AbstractC6405j.m14277e(strSubstring6, "this as java.lang.String…ing(startIndex, endIndex)");
                return strSubstring6;
            case 4:
                String str6 = c7983g0.f33881h;
                int iM21679z5 = AbstractC12165o.m21679z(str6, '?', 0, 6) + 1;
                if (iM21679z5 == 0) {
                    return "";
                }
                int iM21679z6 = AbstractC12165o.m21679z(str6, '#', iM21679z5, 4);
                if (iM21679z6 == -1) {
                    String strSubstring7 = str6.substring(iM21679z5);
                    AbstractC6405j.m14277e(strSubstring7, "this as java.lang.String).substring(startIndex)");
                    return strSubstring7;
                }
                String strSubstring8 = str6.substring(iM21679z5, iM21679z6);
                AbstractC6405j.m14277e(strSubstring8, "this as java.lang.String…ing(startIndex, endIndex)");
                return strSubstring8;
            default:
                String str7 = c7983g0.f33881h;
                String str8 = c7983g0.f33878e;
                if (str8 == null) {
                    return null;
                }
                if (str8.length() == 0) {
                    return "";
                }
                int length = c7983g0.f33874a.f33865a.length() + 3;
                String strSubstring9 = str7.substring(length, AbstractC12165o.m21647B(str7, new char[]{':', '@'}, length, false));
                AbstractC6405j.m14277e(strSubstring9, "this as java.lang.String…ing(startIndex, endIndex)");
                return strSubstring9;
        }
    }
}
