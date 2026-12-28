package org.bouncycastle.jce.provider;

import b50.AbstractC1064d;
import f00.C4468a0;
import f00.C4470b0;
import f00.C4500s;
import f00.C4502u;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8801w;
import p410qz.InterfaceC8753g;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class PKIXNameConstraintValidator {

    /* JADX INFO: renamed from: a */
    public final C4470b0 f33766a;

    public PKIXNameConstraintValidator() {
        C4470b0 c4470b0 = new C4470b0();
        c4470b0.f21998a = new HashSet();
        c4470b0.f21999b = new HashSet();
        c4470b0.f22000c = new HashSet();
        c4470b0.f22001d = new HashSet();
        c4470b0.f22002e = new HashSet();
        c4470b0.f22003f = new HashSet();
        this.f33766a = c4470b0;
    }

    /* JADX INFO: renamed from: a */
    public final void m16965a(C4502u c4502u) {
        C4470b0 c4470b0 = this.f33766a;
        c4470b0.getClass();
        C4500s c4500s = c4502u.f22127a;
        InterfaceC8753g interfaceC8753g = c4500s.f22123a;
        int i11 = c4500s.f22124b;
        if (i11 == 0) {
            HashSet hashSet = c4470b0.f22003f;
            C4468a0 c4468a0M11869q = C4468a0.m11869q(interfaceC8753g);
            HashSet hashSet2 = hashSet != null ? new HashSet(hashSet) : new HashSet();
            hashSet2.add(c4468a0M11869q);
            c4470b0.f22003f = hashSet2;
            return;
        }
        if (i11 == 1) {
            Set<String> set = c4470b0.f22000c;
            String strM11873g = C4470b0.m11873g(interfaceC8753g);
            if (set.isEmpty()) {
                set.add(strM11873g);
            } else {
                HashSet hashSet3 = new HashSet();
                for (String str : set) {
                    if (str.indexOf(64) != -1) {
                        String strSubstring = str.substring(str.indexOf(64) + 1);
                        if (strM11873g.indexOf(64) == -1) {
                            if (!strM11873g.startsWith(".") ? !strSubstring.equalsIgnoreCase(strM11873g) : !C4470b0.m11884r(strSubstring, strM11873g)) {
                            }
                            hashSet3.add(strM11873g);
                        } else if (str.equalsIgnoreCase(strM11873g)) {
                            hashSet3.add(str);
                        }
                        hashSet3.add(str);
                        hashSet3.add(strM11873g);
                    } else if (str.startsWith(".")) {
                        if (strM11873g.indexOf(64) != -1) {
                            if (C4470b0.m11884r(strM11873g.substring(strM11873g.indexOf(64) + 1), str)) {
                                hashSet3.add(str);
                            } else {
                                hashSet3.add(str);
                                hashSet3.add(strM11873g);
                            }
                        } else if (strM11873g.startsWith(".")) {
                            if (!C4470b0.m11875i(strM11873g, str)) {
                                if (C4470b0.m11884r(strM11873g, str)) {
                                    hashSet3.add(str);
                                } else {
                                    hashSet3.add(str);
                                }
                            }
                            hashSet3.add(strM11873g);
                        } else if (C4470b0.m11884r(strM11873g, str)) {
                            hashSet3.add(str);
                        } else {
                            hashSet3.add(str);
                            hashSet3.add(strM11873g);
                        }
                    } else if (strM11873g.indexOf(64) == -1) {
                        if (strM11873g.startsWith(".")) {
                            if (!C4470b0.m11884r(str, strM11873g)) {
                            }
                            hashSet3.add(strM11873g);
                        } else if (str.equalsIgnoreCase(strM11873g)) {
                            hashSet3.add(str);
                        }
                        hashSet3.add(str);
                        hashSet3.add(strM11873g);
                    } else if (strM11873g.substring(strM11873g.indexOf(64) + 1).equalsIgnoreCase(str)) {
                        hashSet3.add(str);
                    } else {
                        hashSet3.add(str);
                        hashSet3.add(strM11873g);
                    }
                }
                set = hashSet3;
            }
            c4470b0.f22000c = set;
            return;
        }
        if (i11 == 2) {
            Set<String> set2 = c4470b0.f21999b;
            String strM11873g2 = C4470b0.m11873g(interfaceC8753g);
            if (set2.isEmpty()) {
                set2.add(strM11873g2);
            } else {
                HashSet hashSet4 = new HashSet();
                for (String str2 : set2) {
                    if (!C4470b0.m11875i(strM11873g2, str2)) {
                        boolean zM11884r = C4470b0.m11884r(strM11873g2, str2);
                        hashSet4.add(str2);
                        if (zM11884r) {
                        }
                    }
                    hashSet4.add(strM11873g2);
                }
                set2 = hashSet4;
            }
            c4470b0.f21999b = set2;
            return;
        }
        if (i11 == 4) {
            Set set3 = c4470b0.f21998a;
            AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(interfaceC8753g);
            if (!set3.isEmpty()) {
                HashSet hashSet5 = new HashSet();
                Iterator it = set3.iterator();
                while (it.hasNext()) {
                    AbstractC8801w abstractC8801wM18046D2 = AbstractC8801w.m18046D(it.next());
                    if (C4470b0.m11883q(abstractC8801wM18046D, abstractC8801wM18046D2)) {
                        hashSet5.add(abstractC8801wM18046D2);
                    } else {
                        if (!C4470b0.m11883q(abstractC8801wM18046D2, abstractC8801wM18046D)) {
                            hashSet5.add(abstractC8801wM18046D2);
                        }
                        hashSet5.add(abstractC8801wM18046D);
                    }
                }
                set3 = hashSet5;
            } else if (abstractC8801wM18046D != null) {
                set3.add(abstractC8801wM18046D);
            }
            c4470b0.f21998a = set3;
            return;
        }
        if (i11 != 6) {
            if (i11 != 7) {
                throw new IllegalStateException(AbstractC8471a.m17545f(i11, "Unknown tag encountered: "));
            }
            Set<byte[]> set4 = c4470b0.f22002e;
            byte[] bArr = AbstractC8786r.m18027B(interfaceC8753g).f36714a;
            if (!set4.isEmpty()) {
                HashSet hashSet6 = new HashSet();
                for (byte[] bArr2 : set4) {
                    HashSet hashSet7 = new HashSet();
                    boolean zEquals = Arrays.equals(bArr2, bArr);
                    hashSet7.add(bArr2);
                    if (!zEquals) {
                        hashSet7.add(bArr);
                    }
                    hashSet6.addAll(hashSet7);
                }
                set4 = hashSet6;
            } else if (bArr != null) {
                set4.add(bArr);
            }
            c4470b0.f22002e = set4;
            return;
        }
        Set<String> set5 = c4470b0.f22001d;
        String strM11873g3 = C4470b0.m11873g(interfaceC8753g);
        if (set5.isEmpty()) {
            set5.add(strM11873g3);
        } else {
            HashSet hashSet8 = new HashSet();
            for (String str3 : set5) {
                if (str3.indexOf(64) != -1) {
                    String strSubstring2 = str3.substring(str3.indexOf(64) + 1);
                    if (strM11873g3.indexOf(64) == -1) {
                        if (!strM11873g3.startsWith(".") ? !strSubstring2.equalsIgnoreCase(strM11873g3) : !C4470b0.m11884r(strSubstring2, strM11873g3)) {
                        }
                        hashSet8.add(strM11873g3);
                    } else if (str3.equalsIgnoreCase(strM11873g3)) {
                        hashSet8.add(str3);
                    }
                    hashSet8.add(str3);
                    hashSet8.add(strM11873g3);
                } else if (str3.startsWith(".")) {
                    if (strM11873g3.indexOf(64) != -1) {
                        if (C4470b0.m11884r(strM11873g3.substring(strM11873g3.indexOf(64) + 1), str3)) {
                            hashSet8.add(str3);
                        } else {
                            hashSet8.add(str3);
                            hashSet8.add(strM11873g3);
                        }
                    } else if (strM11873g3.startsWith(".")) {
                        if (!C4470b0.m11875i(strM11873g3, str3)) {
                            if (C4470b0.m11884r(strM11873g3, str3)) {
                                hashSet8.add(str3);
                            } else {
                                hashSet8.add(str3);
                            }
                        }
                        hashSet8.add(strM11873g3);
                    } else if (C4470b0.m11884r(strM11873g3, str3)) {
                        hashSet8.add(str3);
                    } else {
                        hashSet8.add(str3);
                        hashSet8.add(strM11873g3);
                    }
                } else if (strM11873g3.indexOf(64) == -1) {
                    if (strM11873g3.startsWith(".")) {
                        if (!C4470b0.m11884r(str3, strM11873g3)) {
                        }
                        hashSet8.add(strM11873g3);
                    } else if (str3.equalsIgnoreCase(strM11873g3)) {
                        hashSet8.add(str3);
                    }
                    hashSet8.add(str3);
                    hashSet8.add(strM11873g3);
                } else if (strM11873g3.substring(strM11873g3.indexOf(64) + 1).equalsIgnoreCase(str3)) {
                    hashSet8.add(str3);
                } else {
                    hashSet8.add(str3);
                    hashSet8.add(strM11873g3);
                }
            }
            set5 = hashSet8;
        }
        c4470b0.f22001d = set5;
    }

    /* JADX WARN: Code duplicated, block: B:173:0x037c  */
    /* JADX WARN: Code duplicated, block: B:189:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:246:0x017b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0178  */
    /* JADX INFO: renamed from: b */
    public final void m16966b(C4502u[] c4502uArr) {
        Iterator it;
        int i11;
        int i12;
        int i13;
        Iterator it2;
        byte[] bArrM2652m;
        C4470b0 c4470b0 = this.f33766a;
        c4470b0.getClass();
        HashMap map = new HashMap();
        int i14 = 0;
        for (int i15 = 0; i15 != c4502uArr.length; i15++) {
            C4502u c4502u = c4502uArr[i15];
            Integer numValueOf = Integer.valueOf(c4502u.f22127a.f22124b);
            Set hashSet = (Set) map.get(numValueOf);
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(numValueOf, hashSet);
            }
            hashSet.add(c4502u);
        }
        Iterator it3 = map.entrySet().iterator();
        while (it3.hasNext()) {
            Map.Entry entry = (Map.Entry) it3.next();
            int iIntValue = ((Integer) entry.getKey()).intValue();
            Set set = (Set) entry.getValue();
            if (iIntValue != 0) {
                int i16 = 1;
                if (iIntValue != 1) {
                    int i17 = 2;
                    if (iIntValue == 2) {
                        it = it3;
                        i11 = i14;
                        HashSet<String> hashSet2 = c4470b0.f22005h;
                        HashSet hashSet3 = new HashSet();
                        Iterator it4 = set.iterator();
                        while (it4.hasNext()) {
                            String strM11873g = C4470b0.m11873g(((C4502u) it4.next()).f22127a.f22123a);
                            if (hashSet2 == null) {
                                hashSet3.add(strM11873g);
                            } else {
                                for (String str : hashSet2) {
                                    if (C4470b0.m11875i(strM11873g, str)) {
                                        hashSet3.add(str);
                                    } else if (C4470b0.m11884r(strM11873g, str)) {
                                        hashSet3.add(strM11873g);
                                    }
                                }
                            }
                        }
                        c4470b0.f22005h = hashSet3;
                    } else if (iIntValue == 4) {
                        it = it3;
                        i11 = i14;
                        HashSet<AbstractC8801w> hashSet4 = c4470b0.f22004g;
                        HashSet hashSet5 = new HashSet();
                        Iterator it5 = set.iterator();
                        while (it5.hasNext()) {
                            AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(((C4502u) it5.next()).f22127a.f22123a);
                            if (hashSet4 != null) {
                                for (AbstractC8801w abstractC8801w : hashSet4) {
                                    if (C4470b0.m11883q(abstractC8801wM18046D, abstractC8801w)) {
                                        hashSet5.add(abstractC8801wM18046D);
                                    } else if (C4470b0.m11883q(abstractC8801w, abstractC8801wM18046D)) {
                                        hashSet5.add(abstractC8801w);
                                    }
                                }
                            } else if (abstractC8801wM18046D != null) {
                                hashSet5.add(abstractC8801wM18046D);
                            }
                        }
                        c4470b0.f22004g = hashSet5;
                    } else if (iIntValue == 6) {
                        it = it3;
                        i11 = i14;
                        HashSet<String> hashSet6 = c4470b0.f22007j;
                        HashSet hashSet7 = new HashSet();
                        Iterator it6 = set.iterator();
                        while (it6.hasNext()) {
                            String strM11873g2 = C4470b0.m11873g(((C4502u) it6.next()).f22127a.f22123a);
                            if (hashSet6 == null) {
                                hashSet7.add(strM11873g2);
                            } else {
                                for (String str2 : hashSet6) {
                                    if (str2.indexOf(64) != -1) {
                                        String strSubstring = str2.substring(str2.indexOf(64) + 1);
                                        if (strM11873g2.indexOf(64) != -1) {
                                            if (str2.equalsIgnoreCase(strM11873g2)) {
                                                hashSet7.add(str2);
                                            }
                                        } else if (strM11873g2.startsWith(".")) {
                                            if (C4470b0.m11884r(strSubstring, strM11873g2)) {
                                                hashSet7.add(str2);
                                            }
                                        } else if (strSubstring.equalsIgnoreCase(strM11873g2)) {
                                            hashSet7.add(str2);
                                        }
                                    } else if (str2.startsWith(".")) {
                                        if (strM11873g2.indexOf(64) != -1) {
                                            if (C4470b0.m11884r(strM11873g2.substring(strM11873g2.indexOf(64) + 1), str2)) {
                                                hashSet7.add(strM11873g2);
                                            }
                                        } else if (strM11873g2.startsWith(".")) {
                                            if (C4470b0.m11875i(strM11873g2, str2)) {
                                                hashSet7.add(str2);
                                            } else if (C4470b0.m11884r(strM11873g2, str2)) {
                                                hashSet7.add(strM11873g2);
                                            }
                                        } else if (C4470b0.m11884r(strM11873g2, str2)) {
                                            hashSet7.add(strM11873g2);
                                        }
                                    } else if (strM11873g2.indexOf(64) != -1) {
                                        if (strM11873g2.substring(strM11873g2.indexOf(64) + 1).equalsIgnoreCase(str2)) {
                                            hashSet7.add(strM11873g2);
                                        }
                                    } else if (strM11873g2.startsWith(".")) {
                                        if (C4470b0.m11884r(str2, strM11873g2)) {
                                            hashSet7.add(str2);
                                        }
                                    } else if (str2.equalsIgnoreCase(strM11873g2)) {
                                        hashSet7.add(str2);
                                    }
                                }
                            }
                        }
                        c4470b0.f22007j = hashSet7;
                    } else {
                        if (iIntValue != 7) {
                            throw new IllegalStateException(AbstractC8471a.m17545f(iIntValue, "Unknown tag encountered: "));
                        }
                        HashSet<byte[]> hashSet8 = c4470b0.f22008k;
                        HashSet hashSet9 = new HashSet();
                        Iterator it7 = set.iterator();
                        while (it7.hasNext()) {
                            byte[] bArr = AbstractC8786r.m18027B(((C4502u) it7.next()).f22127a.f22123a).f36714a;
                            if (hashSet8 == null) {
                                hashSet9.add(bArr);
                            } else {
                                for (byte[] bArr2 : hashSet8) {
                                    if (bArr2.length != bArr.length) {
                                        it2 = it3;
                                        i12 = i14;
                                        i13 = i17;
                                    } else {
                                        int length = bArr2.length / i17;
                                        byte[] bArr3 = new byte[length];
                                        byte[] bArr4 = new byte[length];
                                        System.arraycopy(bArr2, i14, bArr3, i14, length);
                                        System.arraycopy(bArr2, length, bArr4, i14, length);
                                        byte[] bArr5 = new byte[length];
                                        byte[] bArr6 = new byte[length];
                                        System.arraycopy(bArr, i14, bArr5, i14, length);
                                        System.arraycopy(bArr, length, bArr6, i14, length);
                                        byte[][] bArr7 = {bArr3, bArr4, bArr5, bArr6};
                                        byte[] bArr8 = bArr7[i14];
                                        byte[] bArr9 = bArr7[i16];
                                        byte[] bArr10 = bArr7[i17];
                                        byte[] bArr11 = bArr7[3];
                                        i12 = i14;
                                        int length2 = bArr8.length;
                                        i13 = i17;
                                        byte[] bArr12 = new byte[length2];
                                        byte[] bArr13 = new byte[length2];
                                        byte[] bArr14 = new byte[length2];
                                        int i18 = i16;
                                        byte[] bArr15 = new byte[length2];
                                        it2 = it3;
                                        int i19 = i12;
                                        while (i19 < length2) {
                                            int i21 = i19;
                                            bArr12[i21] = (byte) (bArr8[i19] & bArr9[i19]);
                                            byte b9 = bArr8[i21];
                                            byte b11 = bArr9[i21];
                                            bArr13[i21] = (byte) ((b9 & b11) | (~b11));
                                            bArr14[i21] = (byte) (bArr10[i21] & bArr11[i21]);
                                            byte b12 = bArr10[i21];
                                            byte b13 = bArr11[i21];
                                            bArr15[i21] = (byte) ((b12 & b13) | (~b13));
                                            i19 = i21 + 1;
                                        }
                                        byte[][] bArr16 = {bArr12, bArr13, bArr14, bArr15};
                                        byte[] bArr17 = bArr16[i12];
                                        byte[] bArr18 = bArr16[i18];
                                        byte[] bArr19 = bArr16[i13];
                                        byte[] bArr20 = bArr16[3];
                                        if (C4470b0.m11872f(bArr18, bArr20) >= 0) {
                                            bArr18 = bArr20;
                                        }
                                        if (C4470b0.m11872f(C4470b0.m11872f(bArr17, bArr19) > 0 ? bArr17 : bArr19, bArr18) != i18) {
                                            byte[] bArr21 = new byte[bArr17.length];
                                            for (int i22 = i12; i22 < bArr17.length; i22++) {
                                                bArr21[i22] = (byte) (bArr17[i22] | bArr19[i22]);
                                            }
                                            byte[] bArr22 = new byte[bArr9.length];
                                            for (int i23 = i12; i23 < bArr9.length; i23++) {
                                                bArr22[i23] = (byte) (bArr9[i23] | bArr11[i23]);
                                            }
                                            bArrM2652m = AbstractC1064d.m2652m(bArr21, bArr22);
                                        }
                                        if (bArrM2652m != null) {
                                            hashSet9.add(bArrM2652m);
                                        }
                                        i16 = 1;
                                        i14 = i12;
                                        i17 = i13;
                                        it3 = it2;
                                    }
                                    bArrM2652m = null;
                                    if (bArrM2652m != null) {
                                        hashSet9.add(bArrM2652m);
                                    }
                                    i16 = 1;
                                    i14 = i12;
                                    i17 = i13;
                                    it3 = it2;
                                }
                            }
                            i16 = 1;
                            i14 = i14;
                            i17 = i17;
                            it3 = it3;
                        }
                        it = it3;
                        i11 = i14;
                        c4470b0.f22008k = hashSet9;
                    }
                } else {
                    it = it3;
                    i11 = i14;
                    HashSet<String> hashSet10 = c4470b0.f22006i;
                    HashSet hashSet11 = new HashSet();
                    Iterator it8 = set.iterator();
                    while (it8.hasNext()) {
                        String strM11873g3 = C4470b0.m11873g(((C4502u) it8.next()).f22127a.f22123a);
                        if (hashSet10 == null) {
                            hashSet11.add(strM11873g3);
                        } else {
                            for (String str3 : hashSet10) {
                                if (strM11873g3.indexOf(64) != -1) {
                                    String strSubstring2 = strM11873g3.substring(strM11873g3.indexOf(64) + 1);
                                    if (str3.indexOf(64) == -1 ? !(!str3.startsWith(".") ? !strSubstring2.equalsIgnoreCase(str3) : !C4470b0.m11884r(strSubstring2, str3)) : strM11873g3.equalsIgnoreCase(str3)) {
                                        hashSet11.add(strM11873g3);
                                    }
                                } else if (strM11873g3.startsWith(".")) {
                                    if (str3.indexOf(64) != -1) {
                                        if (C4470b0.m11884r(str3.substring(str3.indexOf(64) + 1), strM11873g3)) {
                                            hashSet11.add(str3);
                                        }
                                    } else if (str3.startsWith(".")) {
                                        if (C4470b0.m11875i(str3, strM11873g3)) {
                                            hashSet11.add(strM11873g3);
                                        } else if (C4470b0.m11884r(str3, strM11873g3)) {
                                            hashSet11.add(str3);
                                        }
                                    } else if (C4470b0.m11884r(str3, strM11873g3)) {
                                        hashSet11.add(str3);
                                    }
                                } else if (str3.indexOf(64) != -1) {
                                    if (str3.substring(str3.indexOf(64) + 1).equalsIgnoreCase(strM11873g3)) {
                                        hashSet11.add(str3);
                                    }
                                } else if (str3.startsWith(".")) {
                                    if (C4470b0.m11884r(strM11873g3, str3)) {
                                        hashSet11.add(strM11873g3);
                                    }
                                } else if (strM11873g3.equalsIgnoreCase(str3)) {
                                    hashSet11.add(strM11873g3);
                                }
                            }
                        }
                    }
                    c4470b0.f22006i = hashSet11;
                }
            } else {
                it = it3;
                i11 = i14;
                HashSet hashSet12 = c4470b0.f22009l;
                HashSet hashSet13 = new HashSet();
                Iterator it9 = set.iterator();
                while (it9.hasNext()) {
                    C4468a0 c4468a0M11869q = C4468a0.m11869q(((C4502u) it9.next()).f22127a.f22123a);
                    if (c4468a0M11869q != null) {
                        if (hashSet12 == null) {
                            hashSet13.add(c4468a0M11869q);
                        } else {
                            Iterator it10 = hashSet12.iterator();
                            while (it10.hasNext()) {
                                if (c4468a0M11869q.equals(C4468a0.m11869q(it10.next()))) {
                                    hashSet13.add(c4468a0M11869q);
                                }
                            }
                        }
                    }
                }
                c4470b0.f22009l = hashSet13;
            }
            i14 = i11;
            it3 = it;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof PKIXNameConstraintValidator) {
            return this.f33766a.equals(((PKIXNameConstraintValidator) obj).f33766a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f33766a.hashCode();
    }

    public final String toString() {
        return this.f33766a.toString();
    }
}
