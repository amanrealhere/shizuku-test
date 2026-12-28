package p545x9;

import aq.C0726b0;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import java.util.Iterator;
import p040c0.C1308v0;
import p417r7.AbstractC8915c;
import p417r7.C8914b;
import p442s7.AbstractC9417d;
import p442s7.C9422i;
import p456t7.C9759a;
import p472u7.C10050d;

/* JADX INFO: renamed from: x9.s8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11878s8 {
    /* JADX INFO: renamed from: a */
    public static void m21248a(C9422i c9422i, String str, String str2) {
        C9422i c9422i2 = new C9422i("[]", str2, null);
        C9422i c9422i3 = new C9422i("xml:lang", str, null);
        c9422i2.m18553c(c9422i3);
        if ("x-default".equals(c9422i3.f38803b)) {
            c9422i.m18551a(1, c9422i2);
        } else {
            c9422i.m18552b(c9422i2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m21249b(C9422i c9422i) {
        C9422i c9422i2 = c9422i.f38804c;
        if (c9422i.m18559j().m19313c(32)) {
            c9422i2.m18567r(c9422i);
        } else {
            ((ArrayList) c9422i2.m18557h()).remove(c9422i);
            if (c9422i2.f38805d.isEmpty()) {
                c9422i2.f38805d = null;
            }
        }
        if (c9422i2.m18563n() || !c9422i2.m18559j().m19313c(Integer.MIN_VALUE)) {
            return;
        }
        C9422i c9422i3 = c9422i2.f38804c;
        ((ArrayList) c9422i3.m18557h()).remove(c9422i2);
        if (c9422i3.f38805d.isEmpty()) {
            c9422i3.f38805d = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static C9422i m21250c(C9422i c9422i, String str, boolean z9) {
        if (!c9422i.m18559j().m19313c(Integer.MIN_VALUE) && !c9422i.m18559j().m19313c(256)) {
            if (!c9422i.f38808s) {
                throw new C8914b("Named children only allowed for schemas and structs", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
            }
            if (c9422i.m18559j().m19313c(512)) {
                throw new C8914b("Named children not allowed for arrays", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
            }
            if (z9) {
                c9422i.m18559j().m19316g(true);
            }
        }
        C9422i c9422iM18550f = C9422i.m18550f(str, c9422i.m18557h());
        if (c9422iM18550f != null || !z9) {
            return c9422iM18550f;
        }
        C9422i c9422i2 = new C9422i(str, null, new C10050d());
        c9422i2.f38808s = true;
        c9422i.m18552b(c9422i2);
        return c9422i2;
    }

    /* JADX INFO: renamed from: d */
    public static C9422i m21251d(C9422i c9422i, C1308v0 c1308v0, boolean z9, C10050d c10050d) {
        C9422i c9422i2;
        ArrayList arrayList = c1308v0.f5413b;
        if (arrayList.size() == 0) {
            throw new C8914b("Empty XMPPath", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
        }
        C9422i c9422iM21252e = m21252e(c9422i, c1308v0.m3031d(0).f40131a, null, z9);
        if (c9422iM21252e != null) {
            if (c9422iM21252e.f38808s) {
                c9422iM21252e.f38808s = false;
                c9422i2 = c9422iM21252e;
            } else {
                c9422i2 = null;
            }
            for (int i11 = 1; i11 < arrayList.size(); i11++) {
                try {
                    c9422iM21252e = m21253f(c9422iM21252e, c1308v0.m3031d(i11), z9);
                    if (c9422iM21252e != null) {
                        if (c9422iM21252e.f38808s) {
                            c9422iM21252e.f38808s = false;
                            if (i11 == 1 && c1308v0.m3031d(i11).f40133c && c1308v0.m3031d(i11).f40134d != 0) {
                                c9422iM21252e.m18559j().m19314e(c1308v0.m3031d(i11).f40134d, true);
                            } else if (i11 < arrayList.size() - 1 && c1308v0.m3031d(i11).f40132b == 1 && !c9422iM21252e.m18559j().m19315f()) {
                                c9422iM21252e.m18559j().m19316g(true);
                            }
                            if (c9422i2 == null) {
                                c9422i2 = c9422iM21252e;
                            }
                        }
                    } else if (z9) {
                        m21249b(c9422i2);
                        return null;
                    }
                } catch (C8914b e2) {
                    if (c9422i2 != null) {
                        m21249b(c9422i2);
                    }
                    throw e2;
                }
            }
            if (c9422i2 != null) {
                C10050d c10050dM18559j = c9422iM21252e.m18559j();
                if (c10050d != null) {
                    int i12 = c10050dM18559j.f41088a | c10050d.f41088a;
                    c10050dM18559j.m19312b(i12);
                    c10050dM18559j.f41088a = i12;
                } else {
                    c10050dM18559j.getClass();
                }
                c9422iM21252e.f38807f = c9422iM21252e.m18559j();
            }
            return c9422iM21252e;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static C9422i m21252e(C9422i c9422i, String str, String str2, boolean z9) {
        C9422i c9422iM18550f = C9422i.m18550f(str, c9422i.m18557h());
        if (c9422iM18550f != null || !z9) {
            return c9422iM18550f;
        }
        C10050d c10050d = new C10050d();
        c10050d.m19314e(Integer.MIN_VALUE, true);
        C9422i c9422i2 = new C9422i(str, null, c10050d);
        c9422i2.f38808s = true;
        C0726b0 c0726b0 = AbstractC8915c.f37108a;
        String strM2236V = c0726b0.m2236V(str);
        if (strM2236V == null) {
            if (str2 == null || str2.length() == 0) {
                throw new C8914b("Unregistered schema namespace URI", 101);
            }
            strM2236V = c0726b0.m2252f0(str, str2);
        }
        c9422i2.f38803b = strM2236V;
        c9422i.m18552b(c9422i2);
        return c9422i2;
    }

    /* JADX INFO: renamed from: f */
    public static C9422i m21253f(C9422i c9422i, C9759a c9759a, boolean z9) throws C8914b {
        int iM18558i;
        int i11 = c9759a.f40132b;
        if (i11 == 1) {
            return m21250c(c9422i, c9759a.f40131a, z9);
        }
        if (i11 == 2) {
            String strSubstring = c9759a.f40131a.substring(1);
            C9422i c9422iM18550f = C9422i.m18550f(strSubstring, c9422i.f38806e);
            if (c9422iM18550f != null || !z9) {
                return c9422iM18550f;
            }
            C9422i c9422i2 = new C9422i(strSubstring, null, null);
            c9422i2.f38808s = true;
            c9422i.m18553c(c9422i2);
            return c9422i2;
        }
        if (!c9422i.m18559j().m19313c(512)) {
            throw new C8914b("Indexing applied to non-array", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
        }
        if (i11 != 3) {
            if (i11 != 4) {
                int i12 = -1;
                if (i11 == 6) {
                    String[] strArrM18539f = AbstractC9417d.m18539f(c9759a.f40131a);
                    String str = strArrM18539f[0];
                    String str2 = strArrM18539f[1];
                    for (int i13 = 1; i13 <= c9422i.m18558i() && i12 < 0; i13++) {
                        C9422i c9422iM18556g = c9422i.m18556g(i13);
                        if (!c9422iM18556g.m18559j().m19313c(256)) {
                            throw new C8914b("Field selector must be used on array of struct", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
                        }
                        for (int i14 = 1; i14 <= c9422iM18556g.m18558i(); i14++) {
                            C9422i c9422iM18556g2 = c9422iM18556g.m18556g(i14);
                            if (str.equals(c9422iM18556g2.f38802a) && str2.equals(c9422iM18556g2.f38803b)) {
                                i12 = i13;
                                break;
                            }
                        }
                    }
                } else {
                    if (i11 != 5) {
                        throw new C8914b("Unknown array indexing step in FollowXPathStep", 9);
                    }
                    String[] strArrM18539f2 = AbstractC9417d.m18539f(c9759a.f40131a);
                    String str3 = strArrM18539f2[0];
                    String str4 = strArrM18539f2[1];
                    int i15 = c9759a.f40134d;
                    if ("xml:lang".equals(str3)) {
                        int iM21254g = m21254g(c9422i, AbstractC9417d.m18538e(str4));
                        if (iM21254g >= 0 || (i15 & SpenSettingSelectionInfo.FIND_TYPE_WEB) <= 0) {
                            iM18558i = iM21254g;
                        } else {
                            C9422i c9422i3 = new C9422i("[]", null, null);
                            c9422i3.m18553c(new C9422i("xml:lang", "x-default", null));
                            c9422i.m18551a(1, c9422i3);
                            iM18558i = 1;
                        }
                    } else {
                        iM18558i = 1;
                        loop2: while (true) {
                            if (iM18558i < c9422i.m18558i()) {
                                Iterator itM18566q = c9422i.m18556g(iM18558i).m18566q();
                                while (itM18566q.hasNext()) {
                                    C9422i c9422i4 = (C9422i) itM18566q.next();
                                    if (str3.equals(c9422i4.f38802a) && str4.equals(c9422i4.f38803b)) {
                                        break loop2;
                                    }
                                }
                                iM18558i++;
                            }
                        }
                    }
                }
                iM18558i = i12;
                break;
            }
            iM18558i = c9422i.m18558i();
        } else {
            String str5 = c9759a.f40131a;
            try {
                iM18558i = Integer.parseInt(str5.substring(1, str5.length() - 1));
                if (iM18558i < 1) {
                    throw new C8914b("Array index must be larger than zero", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
                }
                if (z9 && iM18558i == c9422i.m18558i() + 1) {
                    C9422i c9422i5 = new C9422i("[]", null, null);
                    c9422i5.f38808s = true;
                    c9422i.m18552b(c9422i5);
                }
            } catch (NumberFormatException unused) {
                throw new C8914b("Array index not digits.", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
            }
        }
        if (1 > iM18558i || iM18558i > c9422i.m18558i()) {
            return null;
        }
        return c9422i.m18556g(iM18558i);
    }

    /* JADX INFO: renamed from: g */
    public static int m21254g(C9422i c9422i, String str) {
        if (!c9422i.m18559j().m19313c(512)) {
            throw new C8914b("Language item must be used on array", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
        }
        for (int i11 = 1; i11 <= c9422i.m18558i(); i11++) {
            C9422i c9422iM18556g = c9422i.m18556g(i11);
            if (c9422iM18556g.m18564o() && "xml:lang".equals(c9422iM18556g.m18561l(1).f38802a) && str.equals(c9422iM18556g.m18561l(1).f38803b)) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: h */
    public static void m21255h(C9422i c9422i) {
        if (c9422i.m18559j().m19313c(SpenSettingSelectionInfo.FIND_TYPE_WEB)) {
            for (int i11 = 2; i11 <= c9422i.m18558i(); i11++) {
                C9422i c9422iM18556g = c9422i.m18556g(i11);
                if (c9422iM18556g.m18564o() && "x-default".equals(c9422iM18556g.m18561l(1).f38803b)) {
                    try {
                        ((ArrayList) c9422i.m18557h()).remove(i11 - 1);
                        if (c9422i.f38805d.isEmpty()) {
                            c9422i.f38805d = null;
                        }
                        c9422i.m18551a(1, c9422iM18556g);
                    } catch (C8914b unused) {
                    }
                    if (i11 == 2) {
                        c9422i.m18556g(2).f38803b = c9422iM18556g.f38803b;
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static C10050d m21256i(C10050d c10050d, Object obj) {
        if (c10050d == null) {
            c10050d = new C10050d();
        }
        if (c10050d.m19313c(SpenSettingSelectionInfo.FIND_TYPE_WEB)) {
            c10050d.m19314e(SpenSettingSelectionInfo.FIND_TYPE_TABLE, true);
        }
        if (c10050d.m19313c(SpenSettingSelectionInfo.FIND_TYPE_TABLE)) {
            c10050d.m19314e(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, true);
        }
        if (c10050d.m19313c(SpenSettingSelectionInfo.FIND_TYPE_FORMULA)) {
            c10050d.m19314e(512, true);
        }
        if (c10050d.m19315f() && obj != null && obj.toString().length() > 0) {
            throw new C8914b("Structs and arrays can't have values", Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER);
        }
        c10050d.mo19311a(c10050d.f41088a);
        return c10050d;
    }
}
