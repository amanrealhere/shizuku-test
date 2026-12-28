package org.bouncycastle.jcajce.provider.util;

import b50.AbstractC1071k;
import com.samsung.android.security.keystore.AttestationUtils;
import h00.InterfaceC5263v;
import j10.AbstractC5985a;
import java.util.HashMap;
import java.util.HashSet;
import l00.C6477b0;
import l00.C6479c0;
import l00.C6481d0;
import l00.C6485f0;
import l00.C6487g0;
import l00.C6489h0;
import l00.C6507r;
import l00.C6515z;
import p410qz.C8783q;
import p536wz.InterfaceC11575d;
import p599yz.InterfaceC12916o;
import w10.InterfaceC10920b;

/* JADX INFO: loaded from: classes2.dex */
public class DigestFactory {

    /* JADX INFO: renamed from: a */
    public static final HashSet f33704a;

    /* JADX INFO: renamed from: b */
    public static final HashSet f33705b;

    /* JADX INFO: renamed from: c */
    public static final HashSet f33706c;

    /* JADX INFO: renamed from: d */
    public static final HashSet f33707d;

    /* JADX INFO: renamed from: e */
    public static final HashSet f33708e;

    /* JADX INFO: renamed from: f */
    public static final HashSet f33709f;

    /* JADX INFO: renamed from: g */
    public static final HashSet f33710g;

    /* JADX INFO: renamed from: h */
    public static final HashSet f33711h;

    /* JADX INFO: renamed from: i */
    public static final HashSet f33712i;

    /* JADX INFO: renamed from: j */
    public static final HashSet f33713j;

    /* JADX INFO: renamed from: k */
    public static final HashSet f33714k;

    /* JADX INFO: renamed from: l */
    public static final HashSet f33715l;

    /* JADX INFO: renamed from: m */
    public static final HashSet f33716m;

    /* JADX INFO: renamed from: n */
    public static final HashSet f33717n;

    /* JADX INFO: renamed from: o */
    public static final HashMap f33718o;

    static {
        HashSet hashSet = new HashSet();
        f33704a = hashSet;
        HashSet hashSet2 = new HashSet();
        f33705b = hashSet2;
        HashSet hashSet3 = new HashSet();
        f33706c = hashSet3;
        HashSet hashSet4 = new HashSet();
        f33707d = hashSet4;
        HashSet hashSet5 = new HashSet();
        f33708e = hashSet5;
        HashSet hashSet6 = new HashSet();
        f33709f = hashSet6;
        HashSet hashSet7 = new HashSet();
        f33710g = hashSet7;
        HashSet hashSet8 = new HashSet();
        f33711h = hashSet8;
        HashSet hashSet9 = new HashSet();
        f33712i = hashSet9;
        HashSet hashSet10 = new HashSet();
        f33713j = hashSet10;
        HashSet hashSet11 = new HashSet();
        f33714k = hashSet11;
        HashSet hashSet12 = new HashSet();
        f33715l = hashSet12;
        HashSet hashSet13 = new HashSet();
        f33716m = hashSet13;
        HashSet hashSet14 = new HashSet();
        f33717n = hashSet14;
        HashMap map = new HashMap();
        f33718o = map;
        hashSet.add("MD5");
        C8783q c8783q = InterfaceC12916o.f47778r1;
        hashSet.add(c8783q.m18019E());
        hashSet2.add("SHA1");
        hashSet2.add("SHA-1");
        C8783q c8783q2 = InterfaceC10920b.f43526f;
        hashSet2.add(c8783q2.m18019E());
        hashSet3.add("SHA224");
        hashSet3.add("SHA-224");
        C8783q c8783q3 = InterfaceC11575d.f44757d;
        hashSet3.add(c8783q3.m18019E());
        hashSet4.add("SHA256");
        hashSet4.add(AttestationUtils.PUBKEY_DIGEST_ALGORITHM);
        C8783q c8783q4 = InterfaceC11575d.f44751a;
        hashSet4.add(c8783q4.m18019E());
        hashSet5.add("SHA384");
        hashSet5.add("SHA-384");
        C8783q c8783q5 = InterfaceC11575d.f44753b;
        hashSet5.add(c8783q5.m18019E());
        hashSet6.add("SHA512");
        hashSet6.add("SHA-512");
        C8783q c8783q6 = InterfaceC11575d.f44755c;
        hashSet6.add(c8783q6.m18019E());
        hashSet7.add("SHA512(224)");
        hashSet7.add("SHA-512(224)");
        C8783q c8783q7 = InterfaceC11575d.f44759e;
        hashSet7.add(c8783q7.m18019E());
        hashSet8.add("SHA512(256)");
        hashSet8.add("SHA-512(256)");
        C8783q c8783q8 = InterfaceC11575d.f44761f;
        hashSet8.add(c8783q8.m18019E());
        hashSet9.add("SHA3-224");
        C8783q c8783q9 = InterfaceC11575d.f44763g;
        hashSet9.add(c8783q9.m18019E());
        hashSet10.add("SHA3-256");
        C8783q c8783q10 = InterfaceC11575d.f44765h;
        hashSet10.add(c8783q10.m18019E());
        hashSet11.add("SHA3-384");
        C8783q c8783q11 = InterfaceC11575d.f44767i;
        hashSet11.add(c8783q11.m18019E());
        hashSet12.add("SHA3-512");
        C8783q c8783q12 = InterfaceC11575d.f44769j;
        hashSet12.add(c8783q12.m18019E());
        hashSet13.add("SHAKE128");
        C8783q c8783q13 = InterfaceC11575d.f44771k;
        hashSet13.add(c8783q13.m18019E());
        hashSet14.add("SHAKE256");
        C8783q c8783q14 = InterfaceC11575d.f44773l;
        hashSet14.add(c8783q14.m18019E());
        map.put("MD5", c8783q);
        map.put(c8783q.m18019E(), c8783q);
        map.put("SHA1", c8783q2);
        map.put("SHA-1", c8783q2);
        map.put(c8783q2.m18019E(), c8783q2);
        map.put("SHA224", c8783q3);
        map.put("SHA-224", c8783q3);
        map.put(c8783q3.m18019E(), c8783q3);
        map.put("SHA256", c8783q4);
        map.put(AttestationUtils.PUBKEY_DIGEST_ALGORITHM, c8783q4);
        map.put(c8783q4.m18019E(), c8783q4);
        map.put("SHA384", c8783q5);
        map.put("SHA-384", c8783q5);
        map.put(c8783q5.m18019E(), c8783q5);
        map.put("SHA512", c8783q6);
        map.put("SHA-512", c8783q6);
        map.put(c8783q6.m18019E(), c8783q6);
        map.put("SHA512(224)", c8783q7);
        map.put("SHA-512(224)", c8783q7);
        map.put(c8783q7.m18019E(), c8783q7);
        map.put("SHA512(256)", c8783q8);
        map.put("SHA-512(256)", c8783q8);
        map.put(c8783q8.m18019E(), c8783q8);
        map.put("SHA3-224", c8783q9);
        map.put(c8783q9.m18019E(), c8783q9);
        map.put("SHA3-256", c8783q10);
        map.put(c8783q10.m18019E(), c8783q10);
        map.put("SHA3-384", c8783q11);
        map.put(c8783q11.m18019E(), c8783q11);
        map.put("SHA3-512", c8783q12);
        map.put(c8783q12.m18019E(), c8783q12);
        map.put("SHAKE128", c8783q13);
        map.put(c8783q13.m18019E(), c8783q13);
        map.put("SHAKE256", c8783q14);
        map.put(c8783q14.m18019E(), c8783q14);
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC5263v m16928a(String str) {
        String strM2680h = AbstractC1071k.m2680h(str);
        if (f33705b.contains(strM2680h)) {
            int i11 = AbstractC5985a.f26833a;
            return new C6515z();
        }
        if (f33704a.contains(strM2680h)) {
            int i12 = AbstractC5985a.f26833a;
            return new C6507r();
        }
        if (f33706c.contains(strM2680h)) {
            int i13 = AbstractC5985a.f26833a;
            return new C6477b0();
        }
        if (f33707d.contains(strM2680h)) {
            int i14 = AbstractC5985a.f26833a;
            return new C6479c0();
        }
        if (f33708e.contains(strM2680h)) {
            int i15 = AbstractC5985a.f26833a;
            return new C6481d0();
        }
        if (f33709f.contains(strM2680h)) {
            int i16 = AbstractC5985a.f26833a;
            return new C6485f0();
        }
        if (f33710g.contains(strM2680h)) {
            int i17 = AbstractC5985a.f26833a;
            return new C6487g0(224, 0);
        }
        if (f33711h.contains(strM2680h)) {
            int i18 = AbstractC5985a.f26833a;
            return new C6487g0(256, 0);
        }
        if (f33712i.contains(strM2680h)) {
            return AbstractC5985a.m13688a();
        }
        if (f33713j.contains(strM2680h)) {
            return AbstractC5985a.m13689b();
        }
        if (f33714k.contains(strM2680h)) {
            return AbstractC5985a.m13690c();
        }
        if (f33715l.contains(strM2680h)) {
            return AbstractC5985a.m13691d();
        }
        if (f33716m.contains(strM2680h)) {
            int i19 = AbstractC5985a.f26833a;
            return new C6489h0(128);
        }
        if (!f33717n.contains(strM2680h)) {
            return null;
        }
        int i21 = AbstractC5985a.f26833a;
        return new C6489h0(256);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m16929b(String str, String str2) {
        HashSet hashSet = f33705b;
        if (hashSet.contains(str) && hashSet.contains(str2)) {
            return true;
        }
        HashSet hashSet2 = f33706c;
        if (hashSet2.contains(str) && hashSet2.contains(str2)) {
            return true;
        }
        HashSet hashSet3 = f33707d;
        if (hashSet3.contains(str) && hashSet3.contains(str2)) {
            return true;
        }
        HashSet hashSet4 = f33708e;
        if (hashSet4.contains(str) && hashSet4.contains(str2)) {
            return true;
        }
        HashSet hashSet5 = f33709f;
        if (hashSet5.contains(str) && hashSet5.contains(str2)) {
            return true;
        }
        HashSet hashSet6 = f33710g;
        if (hashSet6.contains(str) && hashSet6.contains(str2)) {
            return true;
        }
        HashSet hashSet7 = f33711h;
        if (hashSet7.contains(str) && hashSet7.contains(str2)) {
            return true;
        }
        HashSet hashSet8 = f33712i;
        if (hashSet8.contains(str) && hashSet8.contains(str2)) {
            return true;
        }
        HashSet hashSet9 = f33713j;
        if (hashSet9.contains(str) && hashSet9.contains(str2)) {
            return true;
        }
        HashSet hashSet10 = f33714k;
        if (hashSet10.contains(str) && hashSet10.contains(str2)) {
            return true;
        }
        HashSet hashSet11 = f33715l;
        if (hashSet11.contains(str) && hashSet11.contains(str2)) {
            return true;
        }
        HashSet hashSet12 = f33704a;
        return hashSet12.contains(str) && hashSet12.contains(str2);
    }
}
