package f00;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.C1383r1;
import c50.AbstractC1559c;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.lib.episode.EternalContract;
import d00.C3688d;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;
import p410qz.AbstractC8804x;
import p410qz.C8737a1;
import p410qz.C8740b1;
import p410qz.C8752f1;
import p410qz.C8756h;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;
import p410qz.InterfaceC8806y;
import p599yz.InterfaceC12916o;

/* JADX INFO: renamed from: f00.n0 */
/* JADX INFO: loaded from: classes2.dex */
public class C4494n0 extends AbstractC8774n {

    /* JADX INFO: renamed from: H */
    public static final Boolean f22072H;

    /* JADX INFO: renamed from: L */
    public static final Boolean f22073L;

    /* JADX INFO: renamed from: s */
    public static final Hashtable f22074s;

    /* JADX INFO: renamed from: a */
    public final Vector f22075a = new Vector();

    /* JADX INFO: renamed from: b */
    public final Vector f22076b = new Vector();

    /* JADX INFO: renamed from: c */
    public final Vector f22077c = new Vector();

    /* JADX INFO: renamed from: d */
    public AbstractC8801w f22078d;

    /* JADX INFO: renamed from: e */
    public boolean f22079e;

    /* JADX INFO: renamed from: f */
    public int f22080f;

    static {
        C8783q c8783q = new C8783q("2.5.4.6");
        C8783q c8783q2 = new C8783q("2.5.4.10");
        C8783q c8783q3 = new C8783q("2.5.4.11");
        C8783q c8783q4 = new C8783q("2.5.4.12");
        C8783q c8783q5 = new C8783q("2.5.4.3");
        C8783q c8783q6 = new C8783q("2.5.4.5");
        C8783q c8783q7 = new C8783q("2.5.4.9");
        C8783q c8783q8 = new C8783q("2.5.4.7");
        C8783q c8783q9 = new C8783q("2.5.4.8");
        C8783q c8783q10 = new C8783q("2.5.4.4");
        C8783q c8783q11 = new C8783q("2.5.4.42");
        C8783q c8783q12 = new C8783q("2.5.4.43");
        C8783q c8783q13 = new C8783q("2.5.4.44");
        C8783q c8783q14 = new C8783q("2.5.4.45");
        C8783q c8783q15 = new C8783q("2.5.4.15");
        C8783q c8783q16 = new C8783q("2.5.4.17");
        C8783q c8783q17 = new C8783q("2.5.4.46");
        C8783q c8783q18 = new C8783q("2.5.4.65");
        C8783q c8783q19 = new C8783q("1.3.6.1.5.5.7.9.1");
        C8783q c8783q20 = new C8783q("1.3.6.1.5.5.7.9.2");
        C8783q c8783q21 = new C8783q("1.3.6.1.5.5.7.9.3");
        C8783q c8783q22 = new C8783q("1.3.6.1.5.5.7.9.4");
        C8783q c8783q23 = new C8783q("1.3.6.1.5.5.7.9.5");
        C8783q c8783q24 = new C8783q("1.3.36.8.3.14");
        C8783q c8783q25 = new C8783q("2.5.4.16");
        new C8783q("2.5.4.54");
        C8783q c8783q26 = InterfaceC4496o0.f22081i;
        C8783q c8783q27 = InterfaceC4496o0.f22082j;
        C8783q c8783q28 = InterfaceC12916o.f47718C1;
        C8783q c8783q29 = InterfaceC12916o.f47719D1;
        C8783q c8783q30 = InterfaceC12916o.f47720E1;
        C8783q c8783q31 = new C8783q("0.9.2342.19200300.100.1.25");
        C8783q c8783q32 = new C8783q("0.9.2342.19200300.100.1.1");
        Hashtable hashtable = new Hashtable();
        f22074s = hashtable;
        Hashtable hashtable2 = new Hashtable();
        Hashtable hashtable3 = new Hashtable();
        Hashtable hashtable4 = new Hashtable();
        f22072H = new Boolean(true);
        f22073L = new Boolean(false);
        hashtable.put(c8783q, "C");
        hashtable.put(c8783q2, "O");
        hashtable.put(c8783q4, "T");
        hashtable.put(c8783q3, "OU");
        hashtable.put(c8783q5, "CN");
        hashtable.put(c8783q8, "L");
        hashtable.put(c8783q9, "ST");
        hashtable.put(c8783q6, "SERIALNUMBER");
        hashtable.put(c8783q28, "E");
        hashtable.put(c8783q31, "DC");
        hashtable.put(c8783q32, "UID");
        hashtable.put(c8783q7, "STREET");
        hashtable.put(c8783q10, "SURNAME");
        hashtable.put(c8783q11, "GIVENNAME");
        hashtable.put(c8783q12, "INITIALS");
        hashtable.put(c8783q13, "GENERATION");
        hashtable.put(c8783q30, "unstructuredAddress");
        hashtable.put(c8783q29, "unstructuredName");
        hashtable.put(c8783q14, "UniqueIdentifier");
        hashtable.put(c8783q17, "DN");
        hashtable.put(c8783q18, "Pseudonym");
        hashtable.put(c8783q25, "PostalAddress");
        hashtable.put(c8783q24, "NameAtBirth");
        hashtable.put(c8783q22, "CountryOfCitizenship");
        hashtable.put(c8783q23, "CountryOfResidence");
        hashtable.put(c8783q21, "Gender");
        hashtable.put(c8783q20, "PlaceOfBirth");
        hashtable.put(c8783q19, "DateOfBirth");
        hashtable.put(c8783q16, "PostalCode");
        hashtable.put(c8783q15, "BusinessCategory");
        hashtable.put(c8783q26, "TelephoneNumber");
        hashtable.put(c8783q27, "Name");
        hashtable2.put(c8783q, "C");
        hashtable2.put(c8783q2, "O");
        hashtable2.put(c8783q3, "OU");
        hashtable2.put(c8783q5, "CN");
        hashtable2.put(c8783q8, "L");
        hashtable2.put(c8783q9, "ST");
        hashtable2.put(c8783q7, "STREET");
        hashtable2.put(c8783q31, "DC");
        hashtable2.put(c8783q32, "UID");
        hashtable3.put(c8783q, "C");
        hashtable3.put(c8783q2, "O");
        hashtable3.put(c8783q3, "OU");
        hashtable3.put(c8783q5, "CN");
        hashtable3.put(c8783q8, "L");
        hashtable3.put(c8783q9, "ST");
        hashtable3.put(c8783q7, "STREET");
        hashtable4.put("c", c8783q);
        hashtable4.put("o", c8783q2);
        hashtable4.put("t", c8783q4);
        hashtable4.put("ou", c8783q3);
        hashtable4.put("cn", c8783q5);
        hashtable4.put("l", c8783q8);
        hashtable4.put("st", c8783q9);
        hashtable4.put("sn", c8783q6);
        hashtable4.put("serialnumber", c8783q6);
        hashtable4.put("street", c8783q7);
        hashtable4.put("emailaddress", c8783q28);
        hashtable4.put("dc", c8783q31);
        hashtable4.put("e", c8783q28);
        hashtable4.put(EternalContract.EXTRA_UID, c8783q32);
        hashtable4.put("surname", c8783q10);
        hashtable4.put("givenname", c8783q11);
        hashtable4.put("initials", c8783q12);
        hashtable4.put("generation", c8783q13);
        hashtable4.put("unstructuredaddress", c8783q30);
        hashtable4.put("unstructuredname", c8783q29);
        hashtable4.put("uniqueidentifier", c8783q14);
        hashtable4.put("dn", c8783q17);
        hashtable4.put("pseudonym", c8783q18);
        hashtable4.put("postaladdress", c8783q25);
        hashtable4.put("nameofbirth", c8783q24);
        hashtable4.put("countryofcitizenship", c8783q22);
        hashtable4.put("countryofresidence", c8783q23);
        hashtable4.put("gender", c8783q21);
        hashtable4.put("placeofbirth", c8783q20);
        hashtable4.put("dateofbirth", c8783q19);
        hashtable4.put("postalcode", c8783q16);
        hashtable4.put("businesscategory", c8783q15);
        hashtable4.put("telephonenumber", c8783q26);
        hashtable4.put("name", c8783q27);
    }

    public C4494n0(AbstractC8801w abstractC8801w) {
        Vector vector;
        this.f22078d = abstractC8801w;
        Enumeration enumerationMo18043G = abstractC8801w.mo18043G();
        while (enumerationMo18043G.hasMoreElements()) {
            AbstractC8804x abstractC8804xM18051C = AbstractC8804x.m18051C(((InterfaceC8753g) enumerationMo18043G.nextElement()).mo2505f());
            int i11 = 0;
            while (true) {
                InterfaceC8753g[] interfaceC8753gArr = abstractC8804xM18051C.f36745a;
                if (i11 < interfaceC8753gArr.length) {
                    AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(interfaceC8753gArr[i11].mo2505f());
                    if (abstractC8801wM18046D.size() != 2) {
                        throw new IllegalArgumentException("badly sized pair");
                    }
                    this.f22075a.addElement(C8783q.m18012F(abstractC8801wM18046D.mo18042F(0)));
                    InterfaceC8753g interfaceC8753gMo18042F = abstractC8801wM18046D.mo18042F(1);
                    if (!(interfaceC8753gMo18042F instanceof InterfaceC8806y) || (interfaceC8753gMo18042F instanceof C8752f1)) {
                        try {
                            Vector vector2 = this.f22076b;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("#");
                            byte[] bArrM18007m = interfaceC8753gMo18042F.mo2505f().m18007m("DER");
                            C1383r1 c1383r1 = AbstractC1559c.f6369a;
                            byte[] bArrM3439d = AbstractC1559c.m3439d(0, bArrM18007m.length, bArrM18007m);
                            int length = bArrM3439d.length;
                            char[] cArr = new char[length];
                            for (int i12 = 0; i12 != length; i12++) {
                                cArr[i12] = (char) (bArrM3439d[i12] & 255);
                            }
                            sb2.append(new String(cArr));
                            vector2.addElement(sb2.toString());
                        } catch (IOException unused) {
                            throw new IllegalArgumentException("cannot encode value");
                        }
                    } else {
                        String strMo10909h = ((InterfaceC8806y) interfaceC8753gMo18042F).mo10909h();
                        if (strMo10909h.length() <= 0 || strMo10909h.charAt(0) != '#') {
                            vector = this.f22076b;
                        } else {
                            vector = this.f22076b;
                            strMo10909h = "\\".concat(strMo10909h);
                        }
                        vector.addElement(strMo10909h);
                    }
                    this.f22077c.addElement(i11 != 0 ? f22072H : f22073L);
                    i11++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m11912q(StringBuffer stringBuffer, Hashtable hashtable, C8783q c8783q, String str) {
        String strM18019E = (String) hashtable.get(c8783q);
        if (strM18019E == null) {
            strM18019E = c8783q.m18019E();
        }
        stringBuffer.append(strM18019E);
        stringBuffer.append('=');
        int length = stringBuffer.length();
        stringBuffer.append(str);
        int length2 = stringBuffer.length();
        if (str.length() >= 2 && str.charAt(0) == '\\' && str.charAt(1) == '#') {
            length += 2;
        }
        while (length < length2 && stringBuffer.charAt(length) == ' ') {
            stringBuffer.insert(length, "\\");
            length += 2;
            length2++;
        }
        while (true) {
            length2--;
            if (length2 <= length || stringBuffer.charAt(length2) != ' ') {
                break;
            } else {
                stringBuffer.insert(length2, '\\');
            }
        }
        while (length <= length2) {
            char cCharAt = stringBuffer.charAt(length);
            if (cCharAt != '\"' && cCharAt != '\\' && cCharAt != '+' && cCharAt != ',') {
                switch (cCharAt) {
                    case ';':
                    case '<':
                    case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                    case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                        break;
                    default:
                        length++;
                        break;
                }
            }
            stringBuffer.insert(length, "\\");
            length += 2;
            length2++;
        }
    }

    /* JADX INFO: renamed from: r */
    public static String m11913r(String str) {
        String strM2677e = AbstractC1071k.m2677e(str.trim());
        if (strM2677e.length() > 0 && strM2677e.charAt(0) == '#') {
            try {
                InterfaceC8753g interfaceC8753gM18030y = AbstractC8792t.m18030y(AbstractC1559c.m3437b(strM2677e.length() - 1, strM2677e));
                if (interfaceC8753gM18030y instanceof InterfaceC8806y) {
                    return AbstractC1071k.m2677e(((InterfaceC8806y) interfaceC8753gM18030y).mo10909h().trim());
                }
            } catch (IOException e2) {
                throw AbstractC1064d.m2614B(e2, "unknown encoding in name");
            }
        }
        return strM2677e;
    }

    /* JADX INFO: renamed from: s */
    public static String m11914s(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        if (str.length() != 0) {
            char cCharAt = str.charAt(0);
            stringBuffer.append(cCharAt);
            int i11 = 1;
            while (i11 < str.length()) {
                char cCharAt2 = str.charAt(i11);
                if (cCharAt != ' ' || cCharAt2 != ' ') {
                    stringBuffer.append(cCharAt2);
                }
                i11++;
                cCharAt = cCharAt2;
            }
        }
        return stringBuffer.toString();
    }

    @Override // p410qz.AbstractC8774n
    public final boolean equals(Object obj) {
        C4494n0 c4494n0;
        C4494n0 c4494n1;
        int i11;
        int i12;
        int i13;
        if (obj != this) {
            if ((obj instanceof C4494n0) || (obj instanceof AbstractC8801w)) {
                if (!mo2505f().m18033x(((InterfaceC8753g) obj).mo2505f())) {
                    try {
                        if (obj instanceof C4494n0) {
                            c4494n0 = (C4494n0) obj;
                        } else {
                            if (obj instanceof C3688d) {
                                c4494n1 = new C4494n0(AbstractC8801w.m18046D(((C3688d) obj).f19789e));
                            } else if (obj != null) {
                                c4494n1 = new C4494n0(AbstractC8801w.m18046D(obj));
                            } else {
                                c4494n0 = null;
                            }
                            c4494n0 = c4494n1;
                        }
                        Vector vector = this.f22075a;
                        int size = vector.size();
                        Vector vector2 = c4494n0.f22075a;
                        if (size == vector2.size()) {
                            if (size != 0) {
                                boolean[] zArr = new boolean[size];
                                if (vector.elementAt(0).equals(vector2.elementAt(0))) {
                                    i13 = 1;
                                    i11 = 0;
                                    i12 = size;
                                } else {
                                    i11 = size - 1;
                                    i12 = -1;
                                    i13 = -1;
                                }
                                while (i11 != i12) {
                                    C8783q c8783q = (C8783q) vector.elementAt(i11);
                                    String str = (String) this.f22076b.elementAt(i11);
                                    for (int i14 = 0; i14 < size; i14++) {
                                        if (!zArr[i14] && c8783q.m18033x((C8783q) vector2.elementAt(i14))) {
                                            String str2 = (String) c4494n0.f22076b.elementAt(i14);
                                            String strM11913r = m11913r(str);
                                            String strM11913r2 = m11913r(str2);
                                            if (strM11913r.equals(strM11913r2) || m11914s(strM11913r).equals(m11914s(strM11913r2))) {
                                                zArr[i14] = true;
                                                i11 += i13;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } catch (IllegalArgumentException unused) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        if (this.f22078d == null) {
            C8756h c8756h = new C8756h();
            C8756h c8756h2 = new C8756h();
            Vector vector = this.f22075a;
            if (vector.size() != 0) {
                throw null;
            }
            C8740b1 c8740b1 = new C8740b1(c8756h2, true);
            c8740b1.f36622d = -1;
            c8756h.m17969a(c8740b1);
            C8737a1 c8737a1 = new C8737a1(c8756h);
            c8737a1.f36616c = -1;
            this.f22078d = c8737a1;
        }
        return this.f22078d;
    }

    @Override // p410qz.AbstractC8774n
    public final int hashCode() {
        if (this.f22079e) {
            return this.f22080f;
        }
        this.f22079e = true;
        int i11 = 0;
        while (true) {
            Vector vector = this.f22075a;
            if (i11 == vector.size()) {
                return this.f22080f;
            }
            String strM11914s = m11914s(m11913r((String) this.f22076b.elementAt(i11)));
            int iHashCode = vector.elementAt(i11).hashCode() ^ this.f22080f;
            this.f22080f = iHashCode;
            this.f22080f = iHashCode ^ strM11914s.hashCode();
            i11++;
        }
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        Vector vector = new Vector();
        StringBuffer stringBuffer2 = null;
        int i11 = 0;
        while (true) {
            Vector vector2 = this.f22075a;
            if (i11 >= vector2.size()) {
                break;
            }
            boolean zBooleanValue = ((Boolean) this.f22077c.elementAt(i11)).booleanValue();
            Hashtable hashtable = f22074s;
            Vector vector3 = this.f22076b;
            if (zBooleanValue) {
                stringBuffer2.append('+');
                m11912q(stringBuffer2, hashtable, (C8783q) vector2.elementAt(i11), (String) vector3.elementAt(i11));
            } else {
                stringBuffer2 = new StringBuffer();
                m11912q(stringBuffer2, hashtable, (C8783q) vector2.elementAt(i11), (String) vector3.elementAt(i11));
                vector.addElement(stringBuffer2);
            }
            i11++;
        }
        boolean z9 = true;
        for (int i12 = 0; i12 < vector.size(); i12++) {
            if (z9) {
                z9 = false;
            } else {
                stringBuffer.append(',');
            }
            stringBuffer.append(vector.elementAt(i12).toString());
        }
        return stringBuffer.toString();
    }
}
