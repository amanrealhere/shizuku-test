package p008a7;

import android.content.Context;
import android.os.Trace;
import androidx.work.Configuration;
import androidx.work.impl.WorkDatabase;
import aq.C0726b0;
import com.google.protobuf.AbstractC1880k6;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.security.keystore.AttestationUtils;
import com.sec.spac.core.domain.model.TokenRequest;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.interfaces.RSAPublicKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p042c2.AbstractC1414b1;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1428f1;
import p042c2.AbstractC1440j1;
import p042c2.AbstractC1443k1;
import p042c2.C1409a0;
import p042c2.C1416c;
import p042c2.C1425e1;
import p042c2.C1433h0;
import p042c2.C1471u;
import p042c2.C1488z1;
import p042c2.InterfaceC1461q1;
import p042c2.InterfaceC1483y;
import p099dq.AbstractC4012c;
import p135f1.AbstractC4518k;
import p135f1.InterfaceC4517j;
import p170g7.InterfaceC5089a;
import p187h7.C5349r;
import p257k3.AbstractC6317a;
import p450t0.InterfaceC9648j;
import p450t0.InterfaceC9656l1;
import p499v8.C10725d;
import p558xp.C12059a;
import p578y9.AbstractC12327bd;
import p578y9.AbstractC12381ed;
import p578y9.AbstractC12687ve;
import p600z.C12948o;
import p600z.C12954u;
import p600z.C12958y;

/* JADX INFO: renamed from: a7.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0138j0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f384a;

    /* JADX INFO: renamed from: b */
    public final Object f385b;

    /* JADX INFO: renamed from: c */
    public Object f386c;

    /* JADX INFO: renamed from: d */
    public Object f387d;

    /* JADX INFO: renamed from: e */
    public Object f388e;

    /* JADX INFO: renamed from: f */
    public Object f389f;

    /* JADX INFO: renamed from: g */
    public Object f390g;

    /* JADX INFO: renamed from: h */
    public Object f391h;

    /* JADX INFO: renamed from: i */
    public Object f392i;

    public C0138j0(int i11) {
        this.f384a = i11;
        switch (i11) {
            case 5:
                this.f385b = new HashMap();
                this.f389f = new HashMap();
                this.f391h = new HashMap();
                this.f392i = new HashMap();
                break;
            default:
                this.f385b = new int[16];
                this.f386c = new int[16];
                this.f387d = new int[16];
                this.f388e = new int[16];
                this.f389f = new int[16];
                this.f390g = new int[16];
                this.f391h = new int[16];
                this.f392i = new int[16];
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m358b(C0138j0 c0138j0, AbstractC4518k abstractC4518k, AbstractC1440j1 abstractC1440j1) {
        for (AbstractC4518k abstractC4518k2 = abstractC4518k.f22178e; abstractC4518k2 != null; abstractC4518k2 = abstractC4518k2.f22178e) {
            if (abstractC4518k2 == AbstractC1428f1.f5722a) {
                C1433h0 c1433h0M3184t = ((C1433h0) c0138j0.f385b).m3184t();
                abstractC1440j1.f5814Z = c1433h0M3184t != null ? (C1471u) c1433h0M3184t.f5763p2.f386c : null;
                c0138j0.f387d = abstractC1440j1;
                return;
            } else {
                if ((abstractC4518k2.f22176c & 2) != 0) {
                    return;
                }
                abstractC4518k2.mo3263u0(abstractC1440j1);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC4518k m359c(InterfaceC4517j interfaceC4517j, AbstractC4518k abstractC4518k) {
        AbstractC4518k abstractC4518kMo733f;
        if (interfaceC4517j instanceof AbstractC1414b1) {
            abstractC4518kMo733f = ((AbstractC1414b1) interfaceC4517j).mo733f();
            abstractC4518kMo733f.f22176c = AbstractC1443k1.m3255g(abstractC4518kMo733f);
        } else {
            C1416c c1416c = new C1416c();
            c1416c.f22176c = AbstractC1443k1.m3253e(interfaceC4517j);
            c1416c.f5698Z = interfaceC4517j;
            c1416c.f5699h2 = new HashSet();
            abstractC4518kMo733f = c1416c;
        }
        if (abstractC4518kMo733f.f22173Y) {
            AbstractC12687ve.m22203b("A ModifierNodeElement cannot return an already attached node from create() ");
            throw null;
        }
        abstractC4518kMo733f.f22169L = true;
        AbstractC4518k abstractC4518k2 = abstractC4518k.f22179f;
        if (abstractC4518k2 != null) {
            abstractC4518k2.f22178e = abstractC4518kMo733f;
            abstractC4518kMo733f.f22179f = abstractC4518k2;
        }
        abstractC4518k.f22179f = abstractC4518kMo733f;
        abstractC4518kMo733f.f22178e = abstractC4518k;
        return abstractC4518kMo733f;
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC4518k m360d(AbstractC4518k abstractC4518k) {
        boolean z9 = abstractC4518k.f22173Y;
        if (z9) {
            C12954u c12954u = AbstractC1443k1.f5832a;
            if (!z9) {
                AbstractC12687ve.m22203b("autoInvalidateRemovedNode called on unattached node");
                throw null;
            }
            AbstractC1443k1.m3250b(abstractC4518k, -1, 2);
            abstractC4518k.mo3261s0();
            abstractC4518k.mo3258m0();
        }
        AbstractC4518k abstractC4518k2 = abstractC4518k.f22179f;
        AbstractC4518k abstractC4518k3 = abstractC4518k.f22178e;
        if (abstractC4518k2 != null) {
            abstractC4518k2.f22178e = abstractC4518k3;
            abstractC4518k.f22179f = null;
        }
        if (abstractC4518k3 != null) {
            abstractC4518k3.f22179f = abstractC4518k2;
            abstractC4518k.f22178e = null;
        }
        AbstractC6405j.m14275c(abstractC4518k3);
        return abstractC4518k3;
    }

    /* JADX INFO: renamed from: m */
    public static void m361m(InterfaceC4517j interfaceC4517j, InterfaceC4517j interfaceC4517j2, AbstractC4518k abstractC4518k) {
        if ((interfaceC4517j instanceof AbstractC1414b1) && (interfaceC4517j2 instanceof AbstractC1414b1)) {
            C1425e1 c1425e1 = AbstractC1428f1.f5722a;
            AbstractC6405j.m14276d(abstractC4518k, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
            ((AbstractC1414b1) interfaceC4517j2).mo734g(abstractC4518k);
            if (abstractC4518k.f22173Y) {
                AbstractC1443k1.m3252d(abstractC4518k);
                return;
            } else {
                abstractC4518k.f22170M = true;
                return;
            }
        }
        if (!(abstractC4518k instanceof C1416c)) {
            throw new IllegalStateException("Unknown Modifier.Node type");
        }
        C1416c c1416c = (C1416c) abstractC4518k;
        if (c1416c.f22173Y) {
            c1416c.m3102w0();
        }
        c1416c.f5698Z = interfaceC4517j2;
        c1416c.f22176c = AbstractC1443k1.m3253e(interfaceC4517j2);
        if (c1416c.f22173Y) {
            c1416c.m3101v0(false);
        }
        if (abstractC4518k.f22173Y) {
            AbstractC1443k1.m3252d(abstractC4518k);
        } else {
            abstractC4518k.f22170M = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public byte[] m362a(byte[] bArr) {
        TokenRequest tokenRequest;
        AbstractC4012c.m11453e("BlindTokenManager", "Generating LTT Request");
        try {
            byte[] bArr2 = AbstractC12327bd.f46635d;
            AbstractC6405j.m14275c(bArr2);
            byte[] bArr3 = new byte[32];
            new SecureRandom().nextBytes(bArr3);
            byte[] bArrDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM).digest(bArr3);
            AbstractC6405j.m14277e(bArrDigest, "digest(...)");
            byte[] bArr4 = new byte[32];
            new SecureRandom().nextBytes(bArr4);
            byte[] bArrDigest2 = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM).digest(bArr4);
            AbstractC6405j.m14277e(bArrDigest2, "digest(...)");
            this.f388e = new TokenRequest(new byte[]{0, 2}, bArr2, bArrDigest, bArrDigest2);
            AbstractC4012c.m11453e("BlindTokenManager", "Generation Successful");
            tokenRequest = (TokenRequest) this.f388e;
        } catch (Exception e2) {
            AbstractC4012c.m11452d("BlindTokenManager", "Generation Failed", null);
            e2.printStackTrace();
            tokenRequest = null;
        }
        if (tokenRequest == null) {
            return null;
        }
        AbstractC4012c.m11453e("BlindTokenManager", "Blinding LTT Request");
        try {
            PublicKey publicKey = AbstractC12327bd.f46632a;
            AbstractC6405j.m14276d(publicKey, "null cannot be cast to non-null type java.security.interfaces.RSAPublicKey");
            C12059a c12059a = new C12059a(AbstractC12381ed.m21901c((RSAPublicKey) publicKey, bArr));
            byte[] bArrM21481b = c12059a.m21481b(tokenRequest.m10304a());
            this.f386c = c12059a;
            AbstractC4012c.m11453e("BlindTokenManager", "Blinding Successful");
            return bArrM21481b;
        } catch (Exception e11) {
            AbstractC6317a.m14177u("Blinding Failed: ", e11.getMessage(), "BlindTokenManager", null);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m363e() {
        Set set = (Set) this.f385b;
        if (set.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                InterfaceC9656l1 interfaceC9656l1 = (InterfaceC9656l1) it.next();
                it.remove();
                interfaceC9656l1.mo3034b();
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m364f() {
        ArrayList arrayList = (ArrayList) this.f390g;
        Set set = (Set) this.f385b;
        m366h(Integer.MIN_VALUE);
        ArrayList arrayList2 = (ArrayList) this.f386c;
        if (!arrayList2.isEmpty()) {
            Trace.beginSection("Compose:onForgotten");
            try {
                C12958y c12958y = (C12958y) this.f388e;
                int size = arrayList2.size();
                while (true) {
                    size--;
                    if (-1 >= size) {
                        break;
                    }
                    Object obj = arrayList2.get(size);
                    if (obj instanceof InterfaceC9656l1) {
                        set.remove(obj);
                        ((InterfaceC9656l1) obj).mo3035c();
                    }
                    if (obj instanceof InterfaceC9648j) {
                        if (c12958y == null || !c12958y.m22497c(obj)) {
                            ((InterfaceC9648j) obj).mo71b();
                        } else {
                            ((InterfaceC9648j) obj).mo70a();
                        }
                    }
                }
                Trace.endSection();
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:onRemembered");
        try {
            int size2 = arrayList.size();
            for (int i11 = 0; i11 < size2; i11++) {
                InterfaceC9656l1 interfaceC9656l1 = (InterfaceC9656l1) arrayList.get(i11);
                set.remove(interfaceC9656l1);
                interfaceC9656l1.mo3036d();
            }
            Trace.endSection();
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m365g(int i11) {
        return (((AbstractC4518k) this.f389f).f22177d & i11) != 0;
    }

    /* JADX INFO: renamed from: h */
    public void m366h(int i11) {
        int i12;
        int i13;
        C12948o c12948o = (C12948o) this.f392i;
        ArrayList arrayList = (ArrayList) this.f389f;
        if (arrayList.isEmpty()) {
            return;
        }
        int i14 = 0;
        ArrayList arrayListM15782l = null;
        int i15 = 0;
        C12948o c12948o2 = null;
        C12948o c12948o3 = null;
        while (i15 < c12948o.f47878b) {
            if (i11 <= c12948o.m22448b(i15)) {
                Object objRemove = arrayList.remove(i15);
                int iM22449c = c12948o.m22449c(i15);
                int iM22449c2 = ((C12948o) this.f391h).m22449c(i15);
                if (arrayListM15782l == null) {
                    arrayListM15782l = AbstractC7333p.m15782l(objRemove);
                    c12948o3 = new C12948o();
                    c12948o3.m22447a(iM22449c);
                    c12948o2 = new C12948o();
                    c12948o2.m22447a(iM22449c2);
                } else {
                    AbstractC6405j.m14276d(c12948o2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                    AbstractC6405j.m14276d(c12948o3, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                    arrayListM15782l.add(objRemove);
                    c12948o3.m22447a(iM22449c);
                    c12948o2.m22447a(iM22449c2);
                }
            } else {
                i15++;
            }
        }
        if (arrayListM15782l != null) {
            AbstractC6405j.m14276d(c12948o2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
            AbstractC6405j.m14276d(c12948o3, "null cannot be cast to non-null type androidx.collection.MutableIntList");
            int size = arrayListM15782l.size() - 1;
            while (i14 < size) {
                int i16 = i14 + 1;
                int size2 = arrayListM15782l.size();
                for (int i17 = i16; i17 < size2; i17++) {
                    int iM22448b = c12948o3.m22448b(i14);
                    int iM22448b2 = c12948o3.m22448b(i17);
                    if (iM22448b < iM22448b2 || (iM22448b2 == iM22448b && c12948o2.m22448b(i14) < c12948o2.m22448b(i17))) {
                        Object obj = arrayListM15782l.get(i14);
                        arrayListM15782l.set(i14, arrayListM15782l.get(i17));
                        arrayListM15782l.set(i17, obj);
                        int iM22448b3 = c12948o2.m22448b(i14);
                        int iM22448b4 = c12948o2.m22448b(i17);
                        if (i14 < 0 || i14 >= (i12 = c12948o2.f47878b)) {
                            throw new IndexOutOfBoundsException("Index must be between 0 and size");
                        }
                        int[] iArr = c12948o2.f47877a;
                        int i18 = iArr[i14];
                        iArr[i14] = iM22448b4;
                        if (i17 < 0 || i17 >= i12) {
                            throw new IndexOutOfBoundsException("Index must be between 0 and size");
                        }
                        int i19 = iArr[i17];
                        iArr[i17] = iM22448b3;
                        int iM22448b5 = c12948o3.m22448b(i14);
                        int iM22448b6 = c12948o3.m22448b(i17);
                        if (i14 < 0 || i14 >= (i13 = c12948o3.f47878b)) {
                            throw new IndexOutOfBoundsException("Index must be between 0 and size");
                        }
                        int[] iArr2 = c12948o3.f47877a;
                        int i21 = iArr2[i14];
                        iArr2[i14] = iM22448b6;
                        if (i17 < 0 || i17 >= i13) {
                            throw new IndexOutOfBoundsException("Index must be between 0 and size");
                        }
                        int i22 = iArr2[i17];
                        iArr2[i17] = iM22448b5;
                    }
                }
                i14 = i16;
            }
            ((ArrayList) this.f386c).addAll(arrayListM15782l);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m367i(Object obj, int i11, int i12, int i13) {
        m366h(i11);
        if (i13 < 0 || i13 >= i11) {
            ((ArrayList) this.f386c).add(obj);
            return;
        }
        ((ArrayList) this.f389f).add(obj);
        ((C12948o) this.f391h).m22447a(i12);
        ((C12948o) this.f392i).m22447a(i13);
    }

    /* JADX INFO: renamed from: j */
    public void m368j() {
        for (AbstractC4518k abstractC4518k = (AbstractC4518k) this.f389f; abstractC4518k != null; abstractC4518k = abstractC4518k.f22179f) {
            abstractC4518k.mo3260r0();
            if (abstractC4518k.f22169L) {
                AbstractC1443k1.m3249a(abstractC4518k);
            }
            if (abstractC4518k.f22170M) {
                AbstractC1443k1.m3252d(abstractC4518k);
            }
            abstractC4518k.f22169L = false;
            abstractC4518k.f22170M = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:158:0x013b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00f4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:36:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:39:0x0104 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x0117  */
    /* JADX WARN: Code duplicated, block: B:47:0x0121  */
    /* JADX WARN: Code duplicated, block: B:52:0x0139  */
    /* JADX WARN: Code duplicated, block: B:74:0x0189  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:76:0x0191
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX INFO: renamed from: k */
    public void m369k(int r32, p492v0.C10629d r33, p492v0.C10629d r34, p135f1.AbstractC4518k r35, boolean r36) {
        /*
            Method dump skipped, instruction units count: 876
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p008a7.C0138j0.m369k(int, v0.d, v0.d, f1.k, boolean):void");
    }

    /* JADX INFO: renamed from: l */
    public void m370l() {
        C1409a0 c1409a0;
        InterfaceC1461q1 interfaceC1461q1;
        C1433h0 c1433h0 = (C1433h0) this.f385b;
        AbstractC1440j1 abstractC1440j1 = (C1471u) this.f386c;
        for (AbstractC4518k abstractC4518k = ((C1488z1) this.f388e).f22178e; abstractC4518k != null; abstractC4518k = abstractC4518k.f22178e) {
            InterfaceC1483y interfaceC1483yM3122g = AbstractC1426f.m3122g(abstractC4518k);
            if (interfaceC1483yM3122g != null) {
                AbstractC1440j1 abstractC1440j2 = abstractC4518k.f22168H;
                if (abstractC1440j2 != null) {
                    c1409a0 = (C1409a0) abstractC1440j2;
                    InterfaceC1483y interfaceC1483y = c1409a0.f5692A2;
                    c1409a0.m3075X0(interfaceC1483yM3122g);
                    if (interfaceC1483y != abstractC4518k && (interfaceC1461q1 = c1409a0.f5829v2) != null) {
                        interfaceC1461q1.invalidate();
                    }
                } else {
                    c1409a0 = new C1409a0(c1433h0, interfaceC1483yM3122g);
                    abstractC4518k.mo3263u0(c1409a0);
                }
                abstractC1440j1.f5814Z = c1409a0;
                c1409a0.f5813Y = abstractC1440j1;
                abstractC1440j1 = c1409a0;
            } else {
                abstractC4518k.mo3263u0(abstractC1440j1);
            }
        }
        C1433h0 c1433h0M3184t = c1433h0.m3184t();
        abstractC1440j1.f5814Z = c1433h0M3184t != null ? (C1471u) c1433h0M3184t.f5763p2.f386c : null;
        this.f387d = abstractC1440j1;
    }

    public String toString() {
        switch (this.f384a) {
            case 1:
                StringBuilder sb2 = new StringBuilder("[");
                AbstractC4518k abstractC4518k = (AbstractC4518k) this.f389f;
                C1488z1 c1488z1 = (C1488z1) this.f388e;
                if (abstractC4518k == c1488z1) {
                    sb2.append("]");
                } else {
                    while (abstractC4518k != null && abstractC4518k != c1488z1) {
                        sb2.append(String.valueOf(abstractC4518k));
                        if (abstractC4518k.f22179f == c1488z1) {
                            sb2.append("]");
                        } else {
                            sb2.append(",");
                            abstractC4518k = abstractC4518k.f22179f;
                        }
                    }
                }
                String string = sb2.toString();
                AbstractC6405j.m14277e(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            default:
                return super.toString();
        }
    }

    public C0138j0(C1433h0 c1433h0) {
        this.f384a = 1;
        this.f385b = c1433h0;
        C1471u c1471u = new C1471u(c1433h0);
        this.f386c = c1471u;
        this.f387d = c1471u;
        C1488z1 c1488z1 = c1471u.f5944A2;
        this.f388e = c1488z1;
        this.f389f = c1488z1;
    }

    public C0138j0(Context context, Configuration configuration, C0726b0 c0726b0, InterfaceC5089a foregroundProcessor, WorkDatabase workDatabase, C5349r c5349r, ArrayList arrayList) {
        this.f384a = 0;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(configuration, "configuration");
        AbstractC6405j.m14278f(foregroundProcessor, "foregroundProcessor");
        this.f385b = configuration;
        this.f386c = c0726b0;
        this.f387d = foregroundProcessor;
        this.f388e = workDatabase;
        this.f389f = c5349r;
        this.f390g = arrayList;
        Context applicationContext = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        this.f391h = applicationContext;
        this.f392i = new C10725d(14);
    }

    public C0138j0(Set set) {
        this.f384a = 4;
        this.f385b = set;
        this.f390g = new ArrayList();
        this.f386c = new ArrayList();
        this.f387d = new ArrayList();
        this.f389f = new ArrayList();
        this.f391h = new C12948o();
        this.f392i = new C12948o();
    }

    public C0138j0(String str, Class cls, Class cls2) {
        this.f384a = 2;
        this.f385b = AbstractC1880k6.m4215D(cls, AbstractC2834b.m8493j("get", str, "List"), new Class[0]);
        this.f386c = AbstractC1880k6.m4215D(cls2, AbstractC2834b.m8493j("get", str, "List"), new Class[0]);
        String strM8492i = AbstractC2834b.m8492i("get", str);
        Class cls3 = Integer.TYPE;
        Method methodM4215D = AbstractC1880k6.m4215D(cls, strM8492i, new Class[]{cls3});
        this.f387d = methodM4215D;
        this.f388e = AbstractC1880k6.m4215D(cls2, AbstractC2834b.m8492i("get", str), new Class[]{cls3});
        Class<?> returnType = methodM4215D.getReturnType();
        AbstractC1880k6.m4215D(cls2, AbstractC2834b.m8492i("set", str), new Class[]{cls3, returnType});
        this.f389f = AbstractC1880k6.m4215D(cls2, AbstractC2834b.m8492i("add", str), new Class[]{returnType});
        this.f390g = AbstractC1880k6.m4215D(cls, AbstractC2834b.m8493j("get", str, "Count"), new Class[0]);
        this.f391h = AbstractC1880k6.m4215D(cls2, AbstractC2834b.m8493j("get", str, "Count"), new Class[0]);
        this.f392i = AbstractC1880k6.m4215D(cls2, AbstractC2834b.m8492i(ExtensionConst.VALUE_SCS_OP_CLEAR, str), new Class[0]);
    }
}
