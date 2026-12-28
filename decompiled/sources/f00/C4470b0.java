package f00;

import b50.AbstractC1064d;
import b50.AbstractC1068h;
import b50.AbstractC1071k;
import c10.C1383r1;
import c50.AbstractC1559c;
import d00.C3685a;
import d00.C3687c;
import d00.C3688d;
import e00.C4164c;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8801w;
import p410qz.C8796u0;
import p410qz.C8809z0;
import p410qz.InterfaceC8753g;
import p410qz.InterfaceC8806y;
import p474u9.AbstractC10118f7;

/* JADX INFO: renamed from: f00.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4470b0 {

    /* JADX INFO: renamed from: a */
    public Set f21998a;

    /* JADX INFO: renamed from: b */
    public Set f21999b;

    /* JADX INFO: renamed from: c */
    public Set f22000c;

    /* JADX INFO: renamed from: d */
    public Set f22001d;

    /* JADX INFO: renamed from: e */
    public Set f22002e;

    /* JADX INFO: renamed from: f */
    public HashSet f22003f;

    /* JADX INFO: renamed from: g */
    public HashSet f22004g;

    /* JADX INFO: renamed from: h */
    public HashSet f22005h;

    /* JADX INFO: renamed from: i */
    public HashSet f22006i;

    /* JADX INFO: renamed from: j */
    public HashSet f22007j;

    /* JADX INFO: renamed from: k */
    public HashSet f22008k;

    /* JADX INFO: renamed from: l */
    public HashSet f22009l;

    /* JADX INFO: renamed from: e */
    public static boolean m11871e(Collection collection, Collection collection2) {
        boolean z9;
        boolean zEquals;
        if (collection == collection2) {
            return true;
        }
        if (collection == null || collection2 == null || collection.size() != collection2.size()) {
            return false;
        }
        for (Object obj : collection) {
            Iterator it = collection2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z9 = false;
                    break;
                }
                Object next = it.next();
                if (obj == next) {
                    zEquals = true;
                } else if (obj == null || next == null) {
                    zEquals = false;
                } else {
                    zEquals = ((obj instanceof byte[]) && (next instanceof byte[])) ? Arrays.equals((byte[]) obj, (byte[]) next) : obj.equals(next);
                }
                if (zEquals) {
                    z9 = true;
                    break;
                }
            }
            if (!z9) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static int m11872f(byte[] bArr, byte[] bArr2) {
        for (int i11 = 0; i11 < bArr.length; i11++) {
            int i12 = bArr[i11] & 255;
            int i13 = bArr2[i11] & 255;
            if (i12 < i13) {
                return -1;
            }
            if (i12 > i13) {
                return 1;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public static String m11873g(InterfaceC8753g interfaceC8753g) {
        return AbstractC1071k.m2673a(C8796u0.m18041B(interfaceC8753g).f36730a);
    }

    /* JADX INFO: renamed from: h */
    public static int m11874h(Collection collection) {
        int iM2664y = 0;
        if (collection == null) {
            return 0;
        }
        for (Object obj : collection) {
            iM2664y = (obj instanceof byte[] ? AbstractC1064d.m2664y((byte[]) obj) : obj.hashCode()) + iM2664y;
        }
        return iM2664y;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m11875i(String str, String str2) {
        String strM11882p = m11882p(str2);
        String strM11882p2 = m11882p(str);
        return strM11882p.equalsIgnoreCase(strM11882p2) || m11884r(strM11882p, strM11882p2);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:? A[LOOP:0: B:3:0x0004->B:23:?, LOOP_END, SYNTHETIC] */
    /* JADX INFO: renamed from: j */
    public static boolean m11876j(String str, Set set) {
        String strM11882p;
        boolean zM11884r;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String strSubstring = (String) it.next();
            int iIndexOf = strSubstring.indexOf(64);
            if (iIndexOf > 0) {
                strM11882p = m11882p(str);
            } else {
                strM11882p = m11882p(str.substring(str.indexOf(64) + 1));
                if (iIndexOf == 0) {
                    strSubstring = strSubstring.substring(1);
                } else {
                    if (strSubstring.startsWith(".")) {
                        zM11884r = m11884r(strM11882p, strSubstring);
                    }
                    if (zM11884r) {
                        return true;
                    }
                }
            }
            zM11884r = strM11882p.equalsIgnoreCase(m11882p(strSubstring));
            if (zM11884r) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m11877k(Set set, byte[] bArr) {
        boolean zEquals;
        byte[] bArr2;
        Iterator it = set.iterator();
        do {
            zEquals = false;
            if (!it.hasNext()) {
                return false;
            }
            byte[] bArr3 = (byte[]) it.next();
            if (m11878l(bArr)) {
                bArr2 = new byte[4];
                System.arraycopy(bArr, 12, bArr2, 0, 4);
            } else {
                bArr2 = bArr;
            }
            if (bArr3.length == 32) {
                byte[] bArr4 = new byte[16];
                byte[] bArr5 = new byte[16];
                System.arraycopy(bArr3, 0, bArr4, 0, 16);
                System.arraycopy(bArr3, 16, bArr5, 0, 16);
                if (m11878l(bArr4)) {
                    int i11 = 0;
                    while (true) {
                        if (i11 >= 12) {
                            bArr3 = new byte[8];
                            System.arraycopy(bArr4, 12, bArr3, 0, 4);
                            System.arraycopy(bArr5, 12, bArr3, 4, 4);
                            break;
                        }
                        if (bArr5[i11] != -1) {
                            break;
                        }
                        i11++;
                    }
                }
            }
            int length = bArr2.length;
            if (length == bArr3.length / 2) {
                byte[] bArr6 = new byte[length];
                System.arraycopy(bArr3, length, bArr6, 0, length);
                byte[] bArr7 = new byte[length];
                byte[] bArr8 = new byte[length];
                for (int i12 = 0; i12 < length; i12++) {
                    bArr7[i12] = (byte) (bArr3[i12] & bArr6[i12]);
                    bArr8[i12] = (byte) (bArr2[i12] & bArr6[i12]);
                }
                zEquals = Arrays.equals(bArr7, bArr8);
            }
        } while (!zEquals);
        return true;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m11878l(byte[] bArr) {
        if (bArr != null && bArr.length == 16) {
            for (int i11 = 0; i11 < 10; i11++) {
                if (bArr[i11] != 0) {
                    return false;
                }
            }
            if (bArr[10] == -1 && bArr[11] == -1) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m11879m(String str, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            int iIndexOf = str.indexOf(58);
            String strSubstring = iIndexOf >= 0 ? str.substring(iIndexOf + 1) : str;
            if (strSubstring.startsWith("//")) {
                strSubstring = strSubstring.substring(2);
            }
            for (int i11 = 0; i11 < strSubstring.length(); i11++) {
                char cCharAt = strSubstring.charAt(i11);
                if (cCharAt == '/' || cCharAt == '?' || cCharAt == '#') {
                    strSubstring = strSubstring.substring(0, i11);
                    break;
                }
            }
            int iLastIndexOf = strSubstring.lastIndexOf(64);
            if (iLastIndexOf >= 0) {
                strSubstring = strSubstring.substring(iLastIndexOf + 1);
            }
            if (strSubstring.startsWith("[")) {
                int iIndexOf2 = strSubstring.indexOf(93);
                strSubstring = iIndexOf2 > 0 ? strSubstring.substring(1, iIndexOf2) : strSubstring.substring(1);
            } else {
                int iLastIndexOf2 = strSubstring.lastIndexOf(58);
                if (iLastIndexOf2 >= 0) {
                    strSubstring = strSubstring.substring(0, iLastIndexOf2);
                }
            }
            String strM11882p = m11882p(strSubstring);
            if (str2.startsWith(".") ? m11884r(strM11882p, str2) : strM11882p.equalsIgnoreCase(m11882p(str2))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public static String m11880n(Set set) {
        StringBuilder sbM170v = AbstractC0073a.m170v("[");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            boolean z9 = true;
            if (sbM170v.length() > 1) {
                sbM170v.append(",");
            }
            byte[] bArr = (byte[]) it.next();
            StringBuilder sb2 = new StringBuilder();
            for (int i11 = 0; i11 < bArr.length / 2; i11++) {
                if (sb2.length() > 0) {
                    sb2.append(".");
                }
                sb2.append(Integer.toString(bArr[i11] & 255));
            }
            sb2.append("/");
            for (int length = bArr.length / 2; length < bArr.length; length++) {
                if (z9) {
                    z9 = false;
                } else {
                    sb2.append(".");
                }
                sb2.append(Integer.toString(bArr[length] & 255));
            }
            sbM170v.append(sb2.toString());
        }
        sbM170v.append("]");
        return sbM170v.toString();
    }

    /* JADX INFO: renamed from: o */
    public static String m11881o(HashSet hashSet) {
        StringBuilder sbM170v = AbstractC0073a.m170v("[");
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (sbM170v.length() > 1) {
                sbM170v.append(",");
            }
            C4468a0 c4468a0M11869q = C4468a0.m11869q(it.next());
            sbM170v.append(c4468a0M11869q.f21994a.m18019E());
            sbM170v.append(":");
            try {
                byte[] encoded = c4468a0M11869q.f21995b.mo2505f().getEncoded();
                C1383r1 c1383r1 = AbstractC1559c.f6369a;
                sbM170v.append(AbstractC1559c.m3440e(0, encoded.length, encoded));
            } catch (IOException e2) {
                sbM170v.append(e2.toString());
            }
        }
        sbM170v.append("]");
        return sbM170v.toString();
    }

    /* JADX INFO: renamed from: p */
    public static String m11882p(String str) {
        return (str == null || str.length() <= 1 || str.charAt(str.length() - 1) != '.') ? str : AbstractC6317a.m14162f(1, 0, str);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x0099  */
    /* JADX INFO: renamed from: q */
    public static boolean m11883q(AbstractC8801w abstractC8801w, AbstractC8801w abstractC8801w2) {
        boolean z9;
        boolean zM19361d;
        if (abstractC8801w2.size() >= 1 && abstractC8801w2.size() <= abstractC8801w.size()) {
            if (!AbstractC1068h.m2669c("org.bouncycastle.x509.sgp22_name_constraints")) {
                for (int i11 = 0; i11 < abstractC8801w2.size(); i11++) {
                    if (AbstractC10118f7.m19361d(C3687c.m10910r(abstractC8801w2.mo18042F(i11)), C3687c.m10910r(abstractC8801w.mo18042F(i11)))) {
                    }
                }
                return true;
            }
            int size = abstractC8801w.size();
            C3687c[] c3687cArr = new C3687c[size];
            for (int i12 = 0; i12 < size; i12++) {
                c3687cArr[i12] = C3687c.m10910r(abstractC8801w.mo18042F(i12));
            }
            for (int i13 = 0; i13 < abstractC8801w2.size(); i13++) {
                C3687c c3687cM10910r = C3687c.m10910r(abstractC8801w2.mo18042F(i13));
                int i14 = 0;
                while (true) {
                    if (i14 >= size) {
                        z9 = false;
                        break;
                    }
                    C3687c c3687c = c3687cArr[i14];
                    if (c3687cM10910r.f19783a.f36745a.length != c3687c.f19783a.f36745a.length) {
                        zM19361d = false;
                    } else {
                        C3685a c3685aM10911q = c3687cM10910r.m10911q();
                        C3685a c3685aM10911q2 = c3687c.m10911q();
                        if (!c3685aM10911q.f19780a.m18033x(c3685aM10911q2.f19780a)) {
                            zM19361d = false;
                        } else if (c3687cM10910r.f19783a.f36745a.length == 1 && c3685aM10911q.f19780a.m18033x(C4164c.f21250b)) {
                            InterfaceC8753g interfaceC8753g = c3685aM10911q2.f19781b;
                            InterfaceC8753g interfaceC8753g2 = c3685aM10911q.f19781b;
                            if ((interfaceC8753g instanceof C8809z0) && (interfaceC8753g2 instanceof InterfaceC8806y)) {
                                zM19361d = AbstractC1071k.m2673a(((C8809z0) interfaceC8753g).f36753a).startsWith(((InterfaceC8806y) interfaceC8753g2).mo10909h());
                            } else {
                                zM19361d = AbstractC10118f7.m19361d(c3687cM10910r, c3687c);
                            }
                        } else {
                            zM19361d = AbstractC10118f7.m19361d(c3687cM10910r, c3687c);
                        }
                    }
                    if (zM19361d) {
                        z9 = true;
                        break;
                    }
                    i14++;
                }
                if (z9) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public static boolean m11884r(String str, String str2) {
        if (str2.startsWith(".")) {
            str2 = str2.substring(1);
        }
        String strM11882p = m11882p(str);
        String[] strArrM2675c = AbstractC1071k.m2675c(m11882p(str2));
        String[] strArrM2675c2 = AbstractC1071k.m2675c(strM11882p);
        if (strArrM2675c2.length > strArrM2675c.length) {
            int length = strArrM2675c2.length - strArrM2675c.length;
            if (!strArrM2675c2[length - 1].equals("")) {
                for (int i11 = 0; i11 < strArrM2675c.length; i11++) {
                    if (strArrM2675c[i11].equalsIgnoreCase(strArrM2675c2[length + i11])) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m11885a(C4500s c4500s) throws C4506y {
        InterfaceC8753g interfaceC8753g = c4500s.f22123a;
        int i11 = c4500s.f22124b;
        if (i11 == 0) {
            HashSet hashSet = this.f22003f;
            C4468a0 c4468a0M11869q = C4468a0.m11869q(interfaceC8753g);
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                if (C4468a0.m11869q(it.next()).equals(c4468a0M11869q)) {
                    throw new C4506y("OtherName is from an excluded subtree.");
                }
            }
            return;
        }
        if (i11 == 1) {
            String strM11873g = m11873g(interfaceC8753g);
            Set set = this.f22000c;
            if (set.isEmpty()) {
                return;
            }
            if (strM11873g.indexOf(64) != strM11873g.lastIndexOf(64) && !AbstractC1068h.m2669c("org.bouncycastle.x509.allow_lenient_rfc822_name")) {
                throw new C4506y("Subject email address is ambiguous (multiple '@').");
            }
            if (m11876j(strM11873g, set)) {
                throw new C4506y("Email address is from an excluded subtree.");
            }
            return;
        }
        if (i11 == 2) {
            Set set2 = this.f21999b;
            String strM11873g2 = m11873g(interfaceC8753g);
            Iterator it2 = set2.iterator();
            while (it2.hasNext()) {
                if (m11875i((String) it2.next(), strM11873g2)) {
                    throw new C4506y("DNS is from an excluded subtree.");
                }
            }
            return;
        }
        if (i11 == 4) {
            C3688d c3688dM10913q = C3688d.m10913q(interfaceC8753g);
            Set set3 = this.f21998a;
            AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(c3688dM10913q);
            Iterator it3 = set3.iterator();
            while (it3.hasNext()) {
                if (m11883q(abstractC8801wM18046D, (AbstractC8801w) it3.next())) {
                    throw new C4506y("Subject distinguished name is from an excluded subtree");
                }
            }
            return;
        }
        if (i11 != 6) {
            if (i11 == 7 && m11877k(this.f22002e, AbstractC8786r.m18027B(interfaceC8753g).f36714a)) {
                throw new C4506y("IP is from an excluded subtree.");
            }
        } else {
            if (m11879m(m11873g(interfaceC8753g), this.f22001d)) {
                throw new C4506y("URI is from an excluded subtree.");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11886b(C4500s c4500s) throws C4506y {
        InterfaceC8753g interfaceC8753g = c4500s.f22123a;
        int i11 = c4500s.f22124b;
        if (i11 == 0) {
            HashSet hashSet = this.f22009l;
            C4468a0 c4468a0M11869q = C4468a0.m11869q(interfaceC8753g);
            if (hashSet != null) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    if (C4468a0.m11869q(it.next()).equals(c4468a0M11869q)) {
                        return;
                    }
                }
                throw new C4506y("Subject OtherName is not from a permitted subtree.");
            }
            return;
        }
        if (i11 == 1) {
            m11888d(m11873g(interfaceC8753g));
            return;
        }
        if (i11 == 2) {
            HashSet hashSet2 = this.f22005h;
            String strM11873g = m11873g(interfaceC8753g);
            if (hashSet2 != null) {
                if (strM11873g.length() == 0 && hashSet2.size() == 0) {
                    return;
                }
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    if (m11875i((String) it2.next(), strM11873g)) {
                        return;
                    }
                }
                throw new C4506y("DNS is not from a permitted subtree.");
            }
            return;
        }
        if (i11 == 4) {
            m11887c(C3688d.m10913q(interfaceC8753g));
            return;
        }
        if (i11 == 6) {
            HashSet hashSet3 = this.f22007j;
            String strM11873g2 = m11873g(interfaceC8753g);
            if (hashSet3 != null) {
                if ((strM11873g2.length() != 0 || hashSet3.size() != 0) && !m11879m(strM11873g2, hashSet3)) {
                    throw new C4506y("URI is not from a permitted subtree.");
                }
                return;
            }
            return;
        }
        if (i11 != 7) {
            return;
        }
        HashSet hashSet4 = this.f22008k;
        byte[] bArr = AbstractC8786r.m18027B(interfaceC8753g).f36714a;
        if (hashSet4 != null) {
            if ((bArr.length != 0 || hashSet4.size() != 0) && !m11877k(hashSet4, bArr)) {
                throw new C4506y("IP is not from a permitted subtree.");
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m11887c(C3688d c3688d) throws C4506y {
        HashSet hashSet = this.f22004g;
        AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(c3688d);
        if (hashSet != null) {
            if (hashSet.isEmpty() && abstractC8801wM18046D.size() == 0) {
                return;
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                if (m11883q(abstractC8801wM18046D, (AbstractC8801w) it.next())) {
                    return;
                }
            }
            throw new C4506y("Subject distinguished name is not from a permitted subtree");
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m11888d(String str) throws C4506y {
        HashSet hashSet = this.f22006i;
        if (hashSet != null) {
            if (str.length() == 0 && hashSet.size() == 0) {
                return;
            }
            if (str.indexOf(64) != str.lastIndexOf(64) && !AbstractC1068h.m2669c("org.bouncycastle.x509.allow_lenient_rfc822_name")) {
                throw new C4506y("Subject email address is ambiguous (multiple '@').");
            }
            if (!m11876j(str, hashSet)) {
                throw new C4506y("Subject email address is not from a permitted subtree.");
            }
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4470b0)) {
            return false;
        }
        C4470b0 c4470b0 = (C4470b0) obj;
        return m11871e(c4470b0.f21998a, this.f21998a) && m11871e(c4470b0.f21999b, this.f21999b) && m11871e(c4470b0.f22000c, this.f22000c) && m11871e(c4470b0.f22002e, this.f22002e) && m11871e(c4470b0.f22001d, this.f22001d) && m11871e(c4470b0.f22003f, this.f22003f) && m11871e(c4470b0.f22004g, this.f22004g) && m11871e(c4470b0.f22005h, this.f22005h) && m11871e(c4470b0.f22006i, this.f22006i) && m11871e(c4470b0.f22008k, this.f22008k) && m11871e(c4470b0.f22007j, this.f22007j) && m11871e(c4470b0.f22009l, this.f22009l);
    }

    public final int hashCode() {
        return m11874h(this.f22009l) + m11874h(this.f22007j) + m11874h(this.f22008k) + m11874h(this.f22006i) + m11874h(this.f22005h) + m11874h(this.f22004g) + m11874h(this.f22003f) + m11874h(this.f22001d) + m11874h(this.f22002e) + m11874h(this.f22000c) + m11874h(this.f21999b) + m11874h(this.f21998a);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("permitted:");
        String str = AbstractC1071k.f4808a;
        sb2.append(str);
        if (this.f22004g != null) {
            sb2.append("DN:");
            sb2.append(str);
            sb2.append(this.f22004g.toString());
            sb2.append(str);
        }
        if (this.f22005h != null) {
            sb2.append("DNS:");
            sb2.append(str);
            sb2.append(this.f22005h.toString());
            sb2.append(str);
        }
        if (this.f22006i != null) {
            sb2.append("Email:");
            sb2.append(str);
            sb2.append(this.f22006i.toString());
            sb2.append(str);
        }
        if (this.f22007j != null) {
            sb2.append("URI:");
            sb2.append(str);
            sb2.append(this.f22007j.toString());
            sb2.append(str);
        }
        if (this.f22008k != null) {
            sb2.append("IP:");
            sb2.append(str);
            sb2.append(m11880n(this.f22008k));
            sb2.append(str);
        }
        if (this.f22009l != null) {
            sb2.append("OtherName:");
            sb2.append(str);
            sb2.append(m11881o(this.f22009l));
            sb2.append(str);
        }
        sb2.append("excluded:");
        sb2.append(str);
        if (!this.f21998a.isEmpty()) {
            sb2.append("DN:");
            sb2.append(str);
            sb2.append(this.f21998a.toString());
            sb2.append(str);
        }
        if (!this.f21999b.isEmpty()) {
            sb2.append("DNS:");
            sb2.append(str);
            sb2.append(this.f21999b.toString());
            sb2.append(str);
        }
        if (!this.f22000c.isEmpty()) {
            sb2.append("Email:");
            sb2.append(str);
            sb2.append(this.f22000c.toString());
            sb2.append(str);
        }
        if (!this.f22001d.isEmpty()) {
            sb2.append("URI:");
            sb2.append(str);
            sb2.append(this.f22001d.toString());
            sb2.append(str);
        }
        if (!this.f22002e.isEmpty()) {
            sb2.append("IP:");
            sb2.append(str);
            sb2.append(m11880n(this.f22002e));
            sb2.append(str);
        }
        if (!this.f22003f.isEmpty()) {
            sb2.append("OtherName:");
            sb2.append(str);
            sb2.append(m11881o(this.f22003f));
            sb2.append(str);
        }
        return sb2.toString();
    }
}
