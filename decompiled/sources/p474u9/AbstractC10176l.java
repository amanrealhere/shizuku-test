package p474u9;

import ac.C0222h;
import java.net.ProtocolException;
import kotlin.jvm.internal.AbstractC6405j;
import p513vy.EnumC10856c0;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: u9.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10176l {
    /* JADX INFO: renamed from: a */
    public static C0222h m19432a(String statusLine) throws ProtocolException {
        EnumC10856c0 enumC10856c0;
        int i11;
        String strSubstring;
        AbstractC6405j.m14278f(statusLine, "statusLine");
        if (AbstractC12172v.m21694o(statusLine, "HTTP/1.", false)) {
            i11 = 9;
            if (statusLine.length() < 9 || statusLine.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(statusLine));
            }
            int iCharAt = statusLine.charAt(7) - '0';
            if (iCharAt == 0) {
                enumC10856c0 = EnumC10856c0.HTTP_1_0;
            } else {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                }
                enumC10856c0 = EnumC10856c0.HTTP_1_1;
            }
        } else {
            if (!AbstractC12172v.m21694o(statusLine, "ICY ", false)) {
                throw new ProtocolException("Unexpected status line: ".concat(statusLine));
            }
            enumC10856c0 = EnumC10856c0.HTTP_1_0;
            i11 = 4;
        }
        int i12 = i11 + 3;
        if (statusLine.length() < i12) {
            throw new ProtocolException("Unexpected status line: ".concat(statusLine));
        }
        try {
            String strSubstring2 = statusLine.substring(i11, i12);
            AbstractC6405j.m14277e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            int i13 = Integer.parseInt(strSubstring2);
            if (statusLine.length() <= i12) {
                strSubstring = "";
            } else {
                if (statusLine.charAt(i12) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                }
                strSubstring = statusLine.substring(i11 + 4);
                AbstractC6405j.m14277e(strSubstring, "this as java.lang.String).substring(startIndex)");
            }
            return new C0222h(enumC10856c0, i13, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(statusLine));
        }
    }
}
