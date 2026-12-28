package p566xx;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p083d4.C3903p0;
import p187h7.C5351t;
import p534wx.AbstractC11564l;
import p578y9.AbstractC12524md;

/* JADX INFO: renamed from: xx.p */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12166p {
    /* JADX INFO: renamed from: a */
    public static void m21680a(Appendable appendable, Object obj, Function1 function1) throws IOException {
        AbstractC6405j.m14278f(appendable, "<this>");
        if (function1 != null) {
            appendable.append((CharSequence) function1.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            appendable.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            appendable.append(((Character) obj).charValue());
        } else {
            appendable.append(obj.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m21681b(String str) {
        AbstractC6405j.m14278f(str, "<this>");
        return AbstractC11564l.m20816i(AbstractC11564l.m20817j(new C3903p0(8, str), new C5351t("    ", 14)), "\n");
    }

    /* JADX INFO: renamed from: c */
    public static String m21682c(String str) throws IOException {
        int length;
        AbstractC6405j.m14278f(str, "<this>");
        List listM21652G = AbstractC12165o.m21652G(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM21652G) {
            if (!AbstractC12165o.m21648C((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            length = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length2 = str2.length();
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (!AbstractC12524md.m22042c(str2.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = str2.length();
            }
            arrayList2.add(Integer.valueOf(length));
        }
        Integer num = (Integer) AbstractC7332o.m15735W(arrayList2);
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listM21652G.size();
        int iM15778h = AbstractC7333p.m15778h(listM21652G);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listM21652G) {
            int i11 = length + 1;
            if (length < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            String str3 = (String) obj2;
            String strM21674u = ((length == 0 || length == iM15778h) && AbstractC12165o.m21648C(str3)) ? null : AbstractC12165o.m21674u(iIntValue, str3);
            if (strM21674u != null) {
                arrayList3.add(strM21674u);
            }
            length = i11;
        }
        StringBuilder sb2 = new StringBuilder(length3);
        AbstractC7332o.m15726N(arrayList3, sb2, "\n", null, null, null, 124);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public static String m21683d(String str) throws IOException {
        AbstractC6405j.m14278f(str, "<this>");
        if (AbstractC12165o.m21648C("|")) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List listM21652G = AbstractC12165o.m21652G(str);
        int length = str.length();
        listM21652G.size();
        int iM15778h = AbstractC7333p.m15778h(listM21652G);
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (Object obj : listM21652G) {
            int i12 = i11 + 1;
            String strSubstring = null;
            if (i11 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            String str2 = (String) obj;
            if ((i11 != 0 && i11 != iM15778h) || !AbstractC12165o.m21648C(str2)) {
                int length2 = str2.length();
                int i13 = 0;
                while (true) {
                    if (i13 >= length2) {
                        i13 = -1;
                        break;
                    }
                    if (!AbstractC12524md.m22042c(str2.charAt(i13))) {
                        break;
                    }
                    i13++;
                }
                if (i13 != -1 && AbstractC12172v.m21693n(i13, str2, "|", false)) {
                    strSubstring = str2.substring("|".length() + i13);
                    AbstractC6405j.m14277e(strSubstring, "substring(...)");
                }
                if (strSubstring == null) {
                    strSubstring = str2;
                }
            }
            if (strSubstring != null) {
                arrayList.add(strSubstring);
            }
            i11 = i12;
        }
        StringBuilder sb2 = new StringBuilder(length);
        AbstractC7332o.m15726N(arrayList, sb2, "\n", null, null, null, 124);
        return sb2.toString();
    }
}
