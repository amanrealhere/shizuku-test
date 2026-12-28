package p566xx;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p015ak.C0270e;
import p474u9.AbstractC10177l0;
import p500v9.C10736h;
import p534wx.C11561i;

/* JADX INFO: renamed from: xx.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C12163m implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Pattern f46120a;

    public C12163m(String pattern) {
        AbstractC6405j.m14278f(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        AbstractC6405j.m14277e(patternCompile, "compile(...)");
        this.f46120a = patternCompile;
    }

    /* JADX INFO: renamed from: c */
    public static C11561i m21639c(C12163m c12163m, CharSequence input) {
        c12163m.getClass();
        AbstractC6405j.m14278f(input, "input");
        if (input.length() >= 0) {
            return new C11561i(0, new C0270e(26, c12163m, input), C12162l.f46119a);
        }
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(0, "Start index out of bounds: ", ", input length: ");
        sbM19444j.append(input.length());
        throw new IndexOutOfBoundsException(sbM19444j.toString());
    }

    /* JADX INFO: renamed from: a */
    public final boolean m21640a(String input) {
        AbstractC6405j.m14278f(input, "input");
        return this.f46120a.matcher(input).find();
    }

    /* JADX INFO: renamed from: b */
    public final C12161k m21641b(CharSequence input) {
        AbstractC6405j.m14278f(input, "input");
        Matcher matcher = this.f46120a.matcher(input);
        AbstractC6405j.m14277e(matcher, "matcher(...)");
        if (matcher.find(0)) {
            return new C12161k(matcher, input);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m21642d(CharSequence input) {
        AbstractC6405j.m14278f(input, "input");
        return this.f46120a.matcher(input).matches();
    }

    /* JADX INFO: renamed from: e */
    public final String m21643e(String input, String replacement) {
        AbstractC6405j.m14278f(input, "input");
        AbstractC6405j.m14278f(replacement, "replacement");
        String strReplaceAll = this.f46120a.matcher(input).replaceAll(replacement);
        AbstractC6405j.m14277e(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    /* JADX INFO: renamed from: f */
    public final String m21644f(String input, Function1 function1) {
        AbstractC6405j.m14278f(input, "input");
        C12161k c12161kM21641b = m21641b(input);
        if (c12161kM21641b == null) {
            return input.toString();
        }
        int length = input.length();
        StringBuilder sb2 = new StringBuilder(length);
        int i11 = 0;
        do {
            sb2.append((CharSequence) input, i11, c12161kM21641b.m21636b().f25222a);
            sb2.append((CharSequence) function1.invoke(c12161kM21641b));
            i11 = c12161kM21641b.m21636b().f25223b + 1;
            c12161kM21641b = c12161kM21641b.m21638d();
            if (i11 >= length) {
                break;
            }
        } while (c12161kM21641b != null);
        if (i11 < length) {
            sb2.append((CharSequence) input, i11, length);
        }
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }

    public final String toString() {
        String string = this.f46120a.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }

    public C12163m(String pattern, EnumC12164n option) {
        AbstractC6405j.m14278f(pattern, "pattern");
        AbstractC6405j.m14278f(option, "option");
        Pattern patternCompile = Pattern.compile(pattern, C10736h.m20068b(option.m21645a()));
        AbstractC6405j.m14277e(patternCompile, "compile(...)");
        this.f46120a = patternCompile;
    }

    public C12163m(String pattern, Set set) {
        AbstractC6405j.m14278f(pattern, "pattern");
        Iterator it = set.iterator();
        int iM21645a = 0;
        while (it.hasNext()) {
            iM21645a |= ((EnumC12164n) ((InterfaceC12154d) it.next())).m21645a();
        }
        Pattern patternCompile = Pattern.compile(pattern, C10736h.m20068b(iM21645a));
        AbstractC6405j.m14277e(patternCompile, "compile(...)");
        this.f46120a = patternCompile;
    }
}
