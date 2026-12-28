package p474u9;

import b50.AbstractC1071k;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import java.math.BigInteger;
import p410qz.AbstractC8741c;
import p410qz.AbstractC8771m;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8804x;
import p410qz.AbstractC8808z;
import p410qz.C8736a0;
import p410qz.C8737a1;
import p410qz.C8740b1;
import p410qz.C8743c1;
import p410qz.C8746d1;
import p410qz.C8747e;
import p410qz.C8748e0;
import p410qz.C8749e1;
import p410qz.C8754g0;
import p410qz.C8755g1;
import p410qz.C8758h1;
import p410qz.C8759i;
import p410qz.C8760i0;
import p410qz.C8761i1;
import p410qz.C8762j;
import p410qz.C8763j0;
import p410qz.C8768l;
import p410qz.C8775n0;
import p410qz.C8777o;
import p410qz.C8778o0;
import p410qz.C8783q;
import p410qz.C8784q0;
import p410qz.C8793t0;
import p410qz.C8795u;
import p410qz.C8796u0;
import p410qz.C8802w0;
import p410qz.C8809z0;
import p410qz.InterfaceC8753g;
import p545x9.AbstractC11757i7;

/* JADX INFO: renamed from: u9.v */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10279v {
    /* JADX INFO: renamed from: a */
    public static void m19545a(String str, AbstractC8792t abstractC8792t, StringBuilder sb2) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6 = AbstractC1071k.f4808a;
        sb2.append(str);
        if (abstractC8792t instanceof AbstractC8771m) {
            sb2.append("NULL");
            sb2.append(str6);
            return;
        }
        int i11 = 0;
        if (abstractC8792t instanceof AbstractC8801w) {
            if (abstractC8792t instanceof C8754g0) {
                str5 = "BER Sequence";
            } else {
                str5 = abstractC8792t instanceof C8737a1 ? "DER Sequence" : "Sequence";
            }
            sb2.append(str5);
            sb2.append(str6);
            AbstractC8801w abstractC8801w = (AbstractC8801w) abstractC8792t;
            String strM19441g = AbstractC10177l0.m19441g(str, "    ");
            int size = abstractC8801w.size();
            while (i11 < size) {
                m19545a(strM19441g, abstractC8801w.mo18042F(i11).mo2505f(), sb2);
                i11++;
            }
            return;
        }
        if (abstractC8792t instanceof AbstractC8804x) {
            if (abstractC8792t instanceof C8760i0) {
                str4 = "BER Set";
            } else {
                str4 = abstractC8792t instanceof C8740b1 ? "DER Set" : "Set";
            }
            sb2.append(str4);
            sb2.append(str6);
            InterfaceC8753g[] interfaceC8753gArr = ((AbstractC8804x) abstractC8792t).f36745a;
            String strM19441g2 = AbstractC10177l0.m19441g(str, "    ");
            int length = interfaceC8753gArr.length;
            while (i11 < length) {
                m19545a(strM19441g2, interfaceC8753gArr[i11].mo2505f(), sb2);
                i11++;
            }
            return;
        }
        if (abstractC8792t instanceof AbstractC8808z) {
            if (abstractC8792t instanceof C8763j0) {
                str3 = "BER Tagged ";
            } else {
                str3 = abstractC8792t instanceof C8746d1 ? "DER Tagged " : "Tagged ";
            }
            sb2.append(str3);
            AbstractC8808z abstractC8808z = (AbstractC8808z) abstractC8792t;
            sb2.append(AbstractC11757i7.m21071b(abstractC8808z.f36749b, abstractC8808z.f36750c));
            if (!abstractC8808z.m18060G()) {
                sb2.append(" IMPLICIT");
            }
            sb2.append(str6);
            String str7 = str + "    ";
            InterfaceC8753g interfaceC8753g = abstractC8808z.f36751d;
            m19545a(str7, (interfaceC8753g instanceof AbstractC8774n ? (AbstractC8774n) interfaceC8753g : interfaceC8753g.mo2505f()).mo2505f(), sb2);
            return;
        }
        if (abstractC8792t instanceof C8783q) {
            sb2.append("ObjectIdentifier(" + ((C8783q) abstractC8792t).m18019E() + ")" + str6);
            return;
        }
        if (abstractC8792t instanceof C8795u) {
            sb2.append("RelativeOID(" + ((C8795u) abstractC8792t).m18040C() + ")" + str6);
            return;
        }
        if (abstractC8792t instanceof C8747e) {
            sb2.append("Boolean(" + ((C8747e) abstractC8792t).m17963C() + ")" + str6);
            return;
        }
        if (abstractC8792t instanceof C8768l) {
            sb2.append("Integer(" + ((C8768l) abstractC8792t).m17999D() + ")" + str6);
            return;
        }
        if (abstractC8792t instanceof AbstractC8786r) {
            byte[] bArr = ((AbstractC8786r) abstractC8792t).f36714a;
            sb2.append(abstractC8792t instanceof C8748e0 ? "BER Constructed Octet String[" : "DER Octet String[");
            sb2.append(bArr.length + "]" + str6);
            return;
        }
        if (abstractC8792t instanceof AbstractC8741c) {
            AbstractC8741c abstractC8741c = (AbstractC8741c) abstractC8792t;
            if (abstractC8741c instanceof C8778o0) {
                str2 = "DER Bit String[";
            } else {
                str2 = abstractC8741c instanceof C8761i1 ? "DL Bit String[" : "BER Bit String[";
            }
            sb2.append(str2);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(abstractC8741c.f36626a.length - 1);
            sb3.append(ArcCommonLog.TAG_COMMA);
            sb3.append(abstractC8741c.mo17958k());
            sb3.append("]");
            sb3.append(str6);
            sb2.append(sb3.toString());
            return;
        }
        if (abstractC8792t instanceof C8796u0) {
            sb2.append("IA5String(" + AbstractC1071k.m2673a(((C8796u0) abstractC8792t).f36730a) + ") " + str6);
            return;
        }
        if (abstractC8792t instanceof C8749e1) {
            sb2.append("UTF8String(" + AbstractC1071k.m2674b(((C8749e1) abstractC8792t).f36639a) + ") " + str6);
            return;
        }
        if (abstractC8792t instanceof C8802w0) {
            sb2.append("NumericString(" + AbstractC1071k.m2673a(((C8802w0) abstractC8792t).f36742a) + ") " + str6);
            return;
        }
        if (abstractC8792t instanceof C8809z0) {
            sb2.append("PrintableString(" + AbstractC1071k.m2673a(((C8809z0) abstractC8792t).f36753a) + ") " + str6);
            return;
        }
        if (abstractC8792t instanceof C8758h1) {
            sb2.append("VisibleString(" + AbstractC1071k.m2673a(((C8758h1) abstractC8792t).f36654a) + ") " + str6);
            return;
        }
        if (abstractC8792t instanceof C8775n0) {
            sb2.append("BMPString(" + ((C8775n0) abstractC8792t).mo10909h() + ") " + str6);
            return;
        }
        if (abstractC8792t instanceof C8743c1) {
            sb2.append("T61String(" + AbstractC1071k.m2673a(((C8743c1) abstractC8792t).f36630a) + ") " + str6);
            return;
        }
        if (abstractC8792t instanceof C8793t0) {
            sb2.append("GraphicString(" + AbstractC1071k.m2673a(((C8793t0) abstractC8792t).f36722a) + ") " + str6);
            return;
        }
        if (abstractC8792t instanceof C8755g1) {
            sb2.append("VideotexString(" + AbstractC1071k.m2673a(((C8755g1) abstractC8792t).f36646a) + ") " + str6);
            return;
        }
        if (abstractC8792t instanceof C8736a0) {
            sb2.append("UTCTime(" + ((C8736a0) abstractC8792t).m17938C() + ") " + str6);
            return;
        }
        if (abstractC8792t instanceof C8762j) {
            sb2.append("GeneralizedTime(" + ((C8762j) abstractC8792t).m17982G() + ") " + str6);
            return;
        }
        if (abstractC8792t instanceof C8759i) {
            sb2.append("DER Enumerated(" + new BigInteger(((C8759i) abstractC8792t).f36657a) + ")" + str6);
            return;
        }
        if (abstractC8792t instanceof C8777o) {
            sb2.append("ObjectDescriptor(" + AbstractC1071k.m2673a(((C8777o) abstractC8792t).f36693a.f36722a) + ") " + str6);
            return;
        }
        if (!(abstractC8792t instanceof C8784q0)) {
            sb2.append(abstractC8792t.toString() + str6);
            return;
        }
        C8784q0 c8784q0 = (C8784q0) abstractC8792t;
        C8768l c8768l = c8784q0.f36704b;
        C8783q c8783q = c8784q0.f36703a;
        sb2.append("External " + str6);
        String str8 = str + "    ";
        if (c8783q != null) {
            StringBuilder sbM8500q = AbstractC2834b.m8500q(str8, "Direct Reference: ");
            sbM8500q.append(c8783q.m18019E());
            sbM8500q.append(str6);
            sb2.append(sbM8500q.toString());
        }
        if (c8768l != null) {
            StringBuilder sbM8500q2 = AbstractC2834b.m8500q(str8, "Indirect Reference: ");
            sbM8500q2.append(c8768l.toString());
            sbM8500q2.append(str6);
            sb2.append(sbM8500q2.toString());
        }
        AbstractC8792t abstractC8792t2 = c8784q0.f36705c;
        if (abstractC8792t2 != null) {
            m19545a(str8, abstractC8792t2, sb2);
        }
        StringBuilder sbM8500q3 = AbstractC2834b.m8500q(str8, "Encoding: ");
        sbM8500q3.append(c8784q0.f36706d);
        sbM8500q3.append(str6);
        sb2.append(sbM8500q3.toString());
        m19545a(str8, c8784q0.f36707e, sb2);
    }

    /* JADX INFO: renamed from: b */
    public static String m19546b(InterfaceC8753g interfaceC8753g) {
        StringBuilder sb2;
        AbstractC8792t abstractC8792tMo2505f;
        if (!(interfaceC8753g instanceof AbstractC8792t)) {
            if (interfaceC8753g != null) {
                abstractC8792tMo2505f = interfaceC8753g.mo2505f();
            } else {
                sb2 = new StringBuilder("unknown object type ");
                sb2.append(interfaceC8753g.toString());
            }
            return sb2.toString();
        }
        abstractC8792tMo2505f = (AbstractC8792t) interfaceC8753g;
        sb2 = new StringBuilder();
        m19545a("", abstractC8792tMo2505f, sb2);
        return sb2.toString();
    }
}
