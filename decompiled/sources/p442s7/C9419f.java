package p442s7;

import com.adobe.internal.xmp.XMPMeta;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.Iterator;
import p004a3.AbstractC0073a;
import p040c0.C1308v0;
import p111e4.C4178d;
import p417r7.AbstractC8913a;
import p417r7.C8914b;
import p472u7.C10050d;
import p545x9.AbstractC11674b8;
import p545x9.AbstractC11830o8;
import p545x9.AbstractC11854q8;
import p545x9.AbstractC11867r9;
import p545x9.AbstractC11878s8;

/* JADX INFO: renamed from: s7.f */
/* JADX INFO: loaded from: classes.dex */
public final class C9419f implements XMPMeta {

    /* JADX INFO: renamed from: a */
    public C9422i f38794a = new C9422i(null, null, null);

    /* JADX INFO: renamed from: c */
    public static void m18541c(C9422i c9422i, Object obj, C10050d c10050d) throws C8914b {
        String string;
        C10050d c10050dM18559j = c9422i.m18559j();
        int i11 = c10050dM18559j.f41088a | c10050d.f41088a;
        c10050dM18559j.m19312b(i11);
        c10050dM18559j.f41088a = i11;
        String string2 = null;
        if ((c9422i.m18559j().f41088a & 7936) != 0) {
            if (obj != null && obj.toString().length() > 0) {
                throw new C8914b("Composite nodes can't have values", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
            }
            if ((c9422i.m18559j().f41088a & 7936) != 0 && (c10050d.f41088a & 7936) != (c9422i.m18559j().f41088a & 7936)) {
                throw new C8914b("Requested and existing composite form mismatch", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
            }
            c9422i.f38805d = null;
            return;
        }
        if (obj == null) {
            string = null;
        } else if (obj instanceof Boolean) {
            string = ((Boolean) obj).booleanValue() ? "True" : "False";
        } else if (obj instanceof Integer) {
            string = String.valueOf(((Integer) obj).intValue());
        } else if (obj instanceof Long) {
            string = String.valueOf(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            string = String.valueOf(((Double) obj).doubleValue());
        } else if (obj instanceof C9418e) {
            string = AbstractC11830o8.m21148a((C9418e) obj);
        } else if (obj instanceof GregorianCalendar) {
            int i12 = AbstractC8913a.f37106a;
            string = AbstractC11830o8.m21148a(new C9418e((GregorianCalendar) obj));
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            byte[] bArr2 = AbstractC9414a.f38776a;
            byte[] bArr3 = new byte[((bArr.length + 2) / 3) * 4];
            int i13 = 0;
            int i14 = 0;
            while (true) {
                int i15 = i13 + 3;
                if (i15 > bArr.length) {
                    break;
                }
                int i16 = (bArr[i13 + 2] & 255) | ((bArr[i13 + 1] & 255) << 8) | ((bArr[i13] & 255) << 16);
                bArr3[i14] = bArr2[(i16 & 16515072) >> 18];
                bArr3[i14 + 1] = bArr2[(i16 & 258048) >> 12];
                int i17 = i14 + 3;
                bArr3[i14 + 2] = bArr2[(i16 & 4032) >> 6];
                i14 += 4;
                bArr3[i17] = bArr2[i16 & 63];
                i13 = i15;
            }
            if (bArr.length - i13 == 2) {
                int i18 = ((bArr[i13 + 1] & 255) << 8) | ((bArr[i13] & 255) << 16);
                bArr3[i14] = bArr2[(i18 & 16515072) >> 18];
                bArr3[i14 + 1] = bArr2[(i18 & 258048) >> 12];
                bArr3[i14 + 2] = bArr2[(i18 & 4032) >> 6];
                bArr3[i14 + 3] = 61;
            } else if (bArr.length - i13 == 1) {
                int i19 = (bArr[i13] & 255) << 16;
                bArr3[i14] = bArr2[(i19 & 16515072) >> 18];
                bArr3[i14 + 1] = bArr2[(i19 & 258048) >> 12];
                bArr3[i14 + 2] = 61;
                bArr3[i14 + 3] = 61;
            }
            string = new String(bArr3);
        } else {
            string = obj.toString();
        }
        if (string != null) {
            boolean[] zArr = AbstractC9417d.f38781a;
            StringBuffer stringBuffer = new StringBuffer(string);
            for (int i21 = 0; i21 < stringBuffer.length(); i21++) {
                if (AbstractC9417d.m18534a(stringBuffer.charAt(i21))) {
                    stringBuffer.setCharAt(i21, ' ');
                }
            }
            string2 = stringBuffer.toString();
        }
        if (c9422i.m18559j().m19313c(32) && "xml:lang".equals(c9422i.f38802a)) {
            c9422i.f38803b = AbstractC9417d.m18538e(string2);
        } else {
            c9422i.f38803b = string2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m18542a(C10050d c10050d, C10050d c10050d2) throws C8914b {
        C9422i c9422i = this.f38794a;
        AbstractC11854q8.m21187c("http://ns.google.com/photos/1.0/container/");
        AbstractC11854q8.m21185a("Directory");
        if ((c10050d.f41088a & (-7681)) != 0) {
            throw new C8914b("Only array form flags allowed for arrayOptions", Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER);
        }
        C10050d c10050dM21256i = AbstractC11878s8.m21256i(c10050d, null);
        C1308v0 c1308v0M21222a = AbstractC11867r9.m21222a("http://ns.google.com/photos/1.0/container/", "Directory");
        C9422i c9422iM21251d = AbstractC11878s8.m21251d(c9422i, c1308v0M21222a, false, null);
        if (c9422iM21251d != null) {
            if (!c9422iM21251d.m18559j().m19313c(512)) {
                throw new C8914b("The named property is not an array", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
            }
        } else {
            if (!c10050dM21256i.m19313c(512)) {
                throw new C8914b("Explicit arrayOptions required to create new array", Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER);
            }
            c9422iM21251d = AbstractC11878s8.m21251d(c9422i, c1308v0M21222a, true, c10050dM21256i);
            if (c9422iM21251d == null) {
                throw new C8914b("Failure creating array node", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
            }
        }
        C9422i c9422i2 = new C9422i("[]", null, null);
        C10050d c10050dM21256i2 = AbstractC11878s8.m21256i(c10050d2, null);
        int iM18558i = c9422iM21251d.m18558i() + 1;
        if (1 > iM18558i) {
            throw new C8914b("Array index out of bounds", Configuration.ScreenAiEngineConfiguration.FORCEAFTERONEUI95_FIELD_NUMBER);
        }
        c9422iM21251d.m18551a(iM18558i, c9422i2);
        m18541c(c9422i2, null, c10050dM21256i2);
    }

    /* JADX INFO: renamed from: b */
    public final void m18543b(String str) throws C8914b {
        int i11;
        C9422i c9422i;
        boolean z9;
        C9422i c9422i2;
        char c11;
        Object[] objArr;
        AbstractC11854q8.m21187c("http://purl.org/dc/elements/1.1/");
        AbstractC11854q8.m21185a("rights");
        String strM18538e = AbstractC9417d.m18538e("");
        String strM18538e2 = AbstractC9417d.m18538e("x-default");
        C9422i c9422iM21251d = AbstractC11878s8.m21251d(this.f38794a, AbstractC11867r9.m21222a("http://purl.org/dc/elements/1.1/", "rights"), true, new C10050d(7680));
        if (c9422iM21251d == null) {
            throw new C8914b("Failed to find or create array node", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
        }
        if (!c9422iM21251d.m18559j().m19313c(SpenSettingSelectionInfo.FIND_TYPE_WEB)) {
            if (c9422iM21251d.m18563n() || !c9422iM21251d.m18559j().m19313c(SpenSettingSelectionInfo.FIND_TYPE_TABLE)) {
                throw new C8914b("Specified property is no alt-text array", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
            }
            c9422iM21251d.m18559j().m19314e(SpenSettingSelectionInfo.FIND_TYPE_WEB, true);
        }
        Iterator itM18565p = c9422iM21251d.m18565p();
        while (true) {
            i11 = 0;
            c9422i = null;
            if (!itM18565p.hasNext()) {
                z9 = false;
                c9422i2 = null;
                break;
            }
            c9422i2 = (C9422i) itM18565p.next();
            if (!c9422i2.m18564o() || !"xml:lang".equals(c9422i2.m18561l(1).f38802a)) {
                throw new C8914b("Language qualifier must be first", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
            }
            if ("x-default".equals(c9422i2.m18561l(1).f38803b)) {
                z9 = true;
                break;
            }
        }
        if (c9422i2 != null && c9422iM21251d.m18558i() > 1) {
            ((ArrayList) c9422iM21251d.m18557h()).remove(c9422i2);
            if (c9422iM21251d.f38805d.isEmpty()) {
                c9422iM21251d.f38805d = null;
            }
            c9422iM21251d.m18551a(1, c9422i2);
        }
        if (!c9422iM21251d.m18559j().m19313c(SpenSettingSelectionInfo.FIND_TYPE_WEB)) {
            throw new C8914b("Localized text array is not alt-text", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
        }
        if (c9422iM21251d.m18563n()) {
            Iterator itM18565p2 = c9422iM21251d.m18565p();
            c11 = 0;
            C9422i c9422i3 = null;
            while (true) {
                if (!itM18565p2.hasNext()) {
                    if (i11 != 1) {
                        if (i11 <= 1) {
                            if (c9422i3 == null) {
                                objArr = new Object[]{new Integer(5), c9422iM21251d.m18556g(1)};
                                break;
                            } else {
                                objArr = new Object[]{new Integer(4), c9422i3};
                                break;
                            }
                        }
                        objArr = new Object[]{new Integer(3), c9422i};
                        break;
                    }
                    objArr = new Object[]{new Integer(2), c9422i};
                    break;
                }
                C9422i c9422i4 = (C9422i) itM18565p2.next();
                if (c9422i4.m18559j().m19315f()) {
                    throw new C8914b("Alt-text array item is not simple", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
                }
                if (!c9422i4.m18564o() || !"xml:lang".equals(c9422i4.m18561l(1).f38802a)) {
                    throw new C8914b("Alt-text array item has no language qualifier", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
                }
                String str2 = c9422i4.m18561l(1).f38803b;
                if (strM18538e2.equals(str2)) {
                    objArr = new Object[]{new Integer(1), c9422i4};
                    break;
                } else if (strM18538e != null && str2.startsWith(strM18538e)) {
                    if (c9422i == null) {
                        c9422i = c9422i4;
                    }
                    i11++;
                } else if ("x-default".equals(str2)) {
                    c9422i3 = c9422i4;
                }
            }
        } else {
            objArr = new Object[]{new Integer(0), null};
            c11 = 0;
        }
        int iIntValue = ((Integer) objArr[c11]).intValue();
        C9422i c9422i5 = (C9422i) objArr[1];
        boolean zEquals = "x-default".equals(strM18538e2);
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue == 2) {
                    if (z9 && c9422i2 != c9422i5 && c9422i2 != null && c9422i2.f38803b.equals(c9422i5.f38803b)) {
                        c9422i2.f38803b = str;
                    }
                    c9422i5.f38803b = str;
                } else if (iIntValue == 3) {
                    AbstractC11878s8.m21248a(c9422iM21251d, strM18538e2, str);
                    if (zEquals) {
                    }
                } else if (iIntValue == 4) {
                    if (c9422i2 != null && c9422iM21251d.m18558i() == 1) {
                        c9422i2.f38803b = str;
                    }
                    AbstractC11878s8.m21248a(c9422iM21251d, strM18538e2, str);
                } else {
                    if (iIntValue != 5) {
                        throw new C8914b("Unexpected result from ChooseLocalizedText", 9);
                    }
                    AbstractC11878s8.m21248a(c9422iM21251d, strM18538e2, str);
                    if (zEquals) {
                    }
                }
            } else if (zEquals) {
                Iterator itM18565p3 = c9422iM21251d.m18565p();
                while (itM18565p3.hasNext()) {
                    C9422i c9422i6 = (C9422i) itM18565p3.next();
                    if (c9422i6 != c9422i2) {
                        if (c9422i6.f38803b.equals(c9422i2 != null ? c9422i2.f38803b : null)) {
                            c9422i6.f38803b = str;
                        }
                    }
                }
                if (c9422i2 != null) {
                    c9422i2.f38803b = str;
                }
            } else {
                if (z9 && c9422i2 != c9422i5 && c9422i2 != null && c9422i2.f38803b.equals(c9422i5.f38803b)) {
                    c9422i2.f38803b = str;
                }
                c9422i5.f38803b = str;
            }
            if (z9 && c9422iM21251d.m18558i() == 1) {
                AbstractC11878s8.m21248a(c9422iM21251d, "x-default", str);
                return;
            }
        }
        AbstractC11878s8.m21248a(c9422iM21251d, "x-default", str);
        if (!zEquals) {
            AbstractC11878s8.m21248a(c9422iM21251d, strM18538e2, str);
        }
        z9 = true;
        if (z9) {
        }
    }

    public final Object clone() {
        C9422i c9422iM18555e = this.f38794a.m18555e();
        C9419f c9419f = new C9419f();
        c9419f.f38794a = c9422iM18555e;
        return c9419f;
    }

    /* JADX INFO: renamed from: d */
    public final void m18544d(String str, String str2, Object obj) throws C8914b {
        AbstractC11854q8.m21187c(str);
        AbstractC11854q8.m21186b(str2);
        C10050d c10050dM21256i = AbstractC11878s8.m21256i(null, obj);
        C9422i c9422iM21251d = AbstractC11878s8.m21251d(this.f38794a, AbstractC11867r9.m21222a(str, str2), true, c10050dM21256i);
        if (c9422iM21251d == null) {
            throw new C8914b("Specified property does not exist", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
        }
        m18541c(c9422iM21251d, obj, c10050dM21256i);
    }

    /* JADX INFO: renamed from: e */
    public final void m18545e(String str, String str2, String str3) throws C8914b {
        AbstractC11854q8.m21187c("http://ns.google.com/photos/1.0/container/");
        if (str == null || str.length() == 0) {
            throw new C8914b("Empty array name", 4);
        }
        StringBuilder sbM170v = AbstractC0073a.m170v(str);
        sbM170v.append(AbstractC11674b8.m20960b(str2));
        m18544d("http://ns.google.com/photos/1.0/container/", sbM170v.toString(), str3);
    }

    @Override // com.adobe.internal.xmp.XMPMeta
    /* JADX INFO: renamed from: h */
    public final int mo3552h() throws C8914b {
        AbstractC11854q8.m21187c("http://ns.google.com/photos/1.0/container/");
        AbstractC11854q8.m21185a("Container:Directory");
        C9422i c9422iM21251d = AbstractC11878s8.m21251d(this.f38794a, AbstractC11867r9.m21222a("http://ns.google.com/photos/1.0/container/", "Container:Directory"), false, null);
        if (c9422iM21251d == null) {
            return 0;
        }
        if (c9422iM21251d.m18559j().m19313c(512)) {
            return c9422iM21251d.m18558i();
        }
        throw new C8914b("The named property is not an array", LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
    }

    @Override // com.adobe.internal.xmp.XMPMeta
    /* JADX INFO: renamed from: j */
    public final C4178d mo3553j(String str, String str2) throws C8914b {
        AbstractC11854q8.m21187c("http://ns.google.com/photos/1.0/container/");
        if (str == null || str.length() == 0) {
            throw new C8914b("Empty array name", 4);
        }
        StringBuilder sbM170v = AbstractC0073a.m170v(str);
        sbM170v.append(AbstractC11674b8.m20960b(str2));
        return mo3554x("http://ns.google.com/photos/1.0/container/", sbM170v.toString());
    }

    @Override // com.adobe.internal.xmp.XMPMeta
    /* JADX INFO: renamed from: x */
    public final C4178d mo3554x(String str, String str2) throws C8914b {
        AbstractC11854q8.m21187c(str);
        AbstractC11854q8.m21186b(str2);
        C9422i c9422iM21251d = AbstractC11878s8.m21251d(this.f38794a, AbstractC11867r9.m21222a(str, str2), false, null);
        if (c9422iM21251d == null) {
            return null;
        }
        String str3 = c9422iM21251d.f38803b;
        if (str3 == null && !c9422iM21251d.m18559j().m19315f()) {
            str3 = "";
        }
        return new C4178d(1, str3);
    }
}
