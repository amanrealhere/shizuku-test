package p359ow;

import ac.AbstractC0220f;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC0589d0;
import androidx.recyclerview.widget.C0586c;
import androidx.recyclerview.widget.C0591e0;
import b50.AbstractC1062b;
import b50.AbstractC1064d;
import b50.AbstractC1068h;
import c10.C1340d0;
import c10.C1346f0;
import c10.C1349g0;
import c10.C1352h0;
import cc.C1623e;
import com.google.common.util.concurrent.InterfaceC1738m;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLang;
import g10.C5031p;
import h00.AbstractC5254o;
import h00.C5236f;
import h00.C5248l;
import h00.C5250m;
import h00.InterfaceC5228b;
import io.grpc.Metadata;
import j20.AbstractC5996a0;
import java.lang.reflect.Type;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import l00.C6489h0;
import mu.C7339v;
import p021ay.C0904m;
import p115e8.C4206c;
import p328nw.InterfaceC7675n;
import p328nw.InterfaceC7676o;
import p367p5.AbstractC8125b;
import p367p5.InterfaceC8166v0;
import p367p5.RunnableC8127c;
import p403qr.C8642l;
import p403qr.C8664s0;
import p403qr.InterfaceC8629g1;
import p404qs.C8689c;
import p463ty.C9914m;
import p474u9.AbstractC10237q7;
import p481um.InterfaceC10383a;
import p489uw.C10469b;
import p489uw.C10470c;
import p489uw.C10473f;
import p509vt.AbstractC10805b;
import p521w8.C10945g;
import p521w8.InterfaceC10941c;
import p522w9.AbstractC11246pc;
import p522w9.AbstractC11267qe;
import p532wv.C11524b;
import p544x8.InterfaceC11651b;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12523mc;
import p578y9.AbstractC12541nc;
import p580yb.C12796x;
import p580yb.RunnableC12797y;
import py.InterfaceC8354g;
import q00.AbstractC8476f;
import r50.C8864h;
import r50.C8879o0;
import r50.C8892x;
import r50.InterfaceC8856d;
import r50.InterfaceC8860f;
import r50.InterfaceC8862g;
import rw.C9243e;
import sr.C9493k;
import sr.C9494l;
import w00.AbstractC10895b;
import zm.C13145b;
import zw.C13194f;

/* JADX INFO: renamed from: ow.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C8055d implements InterfaceC7675n, InterfaceC8166v0, InterfaceC5228b, InterfaceC8860f, InterfaceC8862g, InterfaceC8629g1, InterfaceC11651b, InterfaceC1738m, InterfaceC10383a {

    /* JADX INFO: renamed from: a */
    public Object f34114a;

    public /* synthetic */ C8055d(Object obj) {
        this.f34114a = obj;
    }

    /* JADX INFO: renamed from: G */
    public static /* synthetic */ List m17118G(C8055d c8055d, CharSequence charSequence, int i11, int i12, Function2 function2, int i13) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = charSequence.length();
        }
        return c8055d.m17125F(charSequence, i11, i12, (i13 & 8) == 0, function2);
    }

    /* JADX INFO: renamed from: h */
    public static void m17119h(C8055d c8055d, C8055d c8055d2, C8055d c8055d3) {
        for (int i11 = 0; i11 < 64; i11++) {
            short[] sArr = (short[]) c8055d.f34114a;
            int i12 = i11 * 4;
            short[] sArr2 = (short[]) c8055d2.f34114a;
            short s5 = sArr2[i12];
            int i13 = i12 + 1;
            short s6 = sArr2[i13];
            short[] sArr3 = (short[]) c8055d3.f34114a;
            short s11 = sArr3[i12];
            short s12 = sArr3[i13];
            int i14 = i11 + 64;
            short[] sArr4 = AbstractC10895b.f43442a;
            AbstractC10895b.m20289a(sArr, i12, s5, s6, s11, s12, sArr4[i14]);
            short[] sArr5 = (short[]) c8055d.f34114a;
            int i15 = i12 + 2;
            short[] sArr6 = (short[]) c8055d2.f34114a;
            short s13 = sArr6[i15];
            int i16 = i12 + 3;
            short s14 = sArr6[i16];
            short[] sArr7 = (short[]) c8055d3.f34114a;
            AbstractC10895b.m20289a(sArr5, i15, s13, s14, sArr7[i15], sArr7[i16], (short) (sArr4[i14] * (-1)));
        }
    }

    @Override // p367p5.InterfaceC8166v0
    /* JADX INFO: renamed from: A */
    public int mo17120A() {
        AbstractC0589d0 abstractC0589d0 = (AbstractC0589d0) this.f34114a;
        return abstractC0589d0.f2942n - abstractC0589d0.m1971L();
    }

    /* JADX INFO: renamed from: B */
    public int m17121B() {
        return ((List) ((RunnableC8127c) this.f34114a).f34381c).size();
    }

    /* JADX INFO: renamed from: C */
    public boolean m17122C() {
        return Settings.System.getInt(((Context) ((C5031p) this.f34114a).f23749e).getContentResolver(), "samsung_errorlog_agree", 0) == 1;
    }

    /* JADX INFO: renamed from: D */
    public void m17123D() {
        short[] sArr;
        short[] sArr2 = (short[]) this.f34114a;
        int i11 = 2;
        int i12 = 0;
        while (true) {
            sArr = AbstractC10895b.f43443b;
            if (i11 > 128) {
                break;
            }
            int i13 = 0;
            while (i13 < 256) {
                int i14 = i12 + 1;
                short s5 = sArr[i12];
                int i15 = i13;
                while (i15 < i13 + i11) {
                    short s6 = sArr2[i15];
                    int i16 = i15 + i11;
                    short s11 = sArr2[i16];
                    short s12 = (short) (s6 + s11);
                    sArr2[i15] = (short) (s12 - ((short) (((short) ((s12 * 20159) >> 26)) * 3329)));
                    sArr2[i16] = AbstractC10895b.m20290b(((short) (s6 - s11)) * s5);
                    i15++;
                }
                i13 = i15 + i11;
                i12 = i14;
            }
            i11 <<= 1;
        }
        for (int i17 = 0; i17 < 256; i17++) {
            sArr2[i17] = AbstractC10895b.m20290b(sArr2[i17] * sArr[127]);
        }
    }

    /* JADX INFO: renamed from: E */
    public void m17124E() {
        for (int i11 = 0; i11 < 256; i11++) {
            short[] sArr = (short[]) this.f34114a;
            short s5 = sArr[i11];
            sArr[i11] = (short) (s5 - ((short) (((short) ((s5 * 20159) >> 26)) * 3329)));
        }
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: F */
    public List m17125F(CharSequence sequence, int i11, int i12, boolean z9, Function2 function2) {
        AbstractC6405j.m14278f(sequence, "sequence");
        if (sequence.length() == 0) {
            throw new IllegalArgumentException("Couldn't search in char tree for empty string");
        }
        C8689c c8689c = (C8689c) this.f34114a;
        while (i11 < i12) {
            char cCharAt = sequence.charAt(i11);
            if (((Boolean) function2.invoke(Character.valueOf(cCharAt), Integer.valueOf(cCharAt))).booleanValue()) {
                break;
            }
            C8689c[] c8689cArr = c8689c.f36503d;
            C8689c c8689c2 = c8689cArr[cCharAt];
            if (c8689c2 == null) {
                c8689c = z9 ? c8689cArr[Character.toLowerCase(cCharAt)] : null;
                if (c8689c == null) {
                    return C7339v.f30921a;
                }
            } else {
                c8689c = c8689c2;
            }
            i11++;
        }
        return c8689c.f36501b;
    }

    @Override // r50.InterfaceC8862g
    /* JADX INFO: renamed from: H */
    public void mo11602H(InterfaceC8856d interfaceC8856d, Throwable th2) {
        ((C0904m) this.f34114a).resumeWith(AbstractC11267qe.m20541a(th2));
    }

    @Override // r50.InterfaceC8862g
    /* JADX INFO: renamed from: I */
    public void mo11603I(InterfaceC8856d interfaceC8856d, C8879o0 c8879o0) {
        ((C0904m) this.f34114a).resumeWith(c8879o0);
    }

    @Override // p367p5.InterfaceC8166v0
    /* JADX INFO: renamed from: J */
    public View mo17126J(int i11) {
        return ((AbstractC0589d0) this.f34114a).m1985v(i11);
    }

    @Override // h00.InterfaceC5228b
    /* JADX INFO: renamed from: K */
    public void mo2525K(C5236f c5236f) {
        C1340d0 c1340d0 = (C1340d0) c5236f;
        this.f34114a = c1340d0;
        AbstractC11246pc.m20525b(c1340d0.f5510c.f5519b);
        C1346f0 c1346f0 = ((C1340d0) this.f34114a).f5510c;
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    @Override // p367p5.InterfaceC8166v0
    /* JADX INFO: renamed from: L */
    public int mo17127L(View view) {
        return AbstractC0589d0.m1951F(view) + ((ViewGroup.MarginLayoutParams) ((C0591e0) view.getLayoutParams())).rightMargin;
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: M */
    public InterfaceC7676o mo422M(C10473f c10473f) {
        String strM19776b = c10473f.m19776b();
        if ("d1".equals(strM19776b)) {
            return new C8054c(0, this);
        }
        if ("d2".equals(strM19776b)) {
            return new C8054c(1, this);
        }
        return null;
    }

    /* JADX INFO: renamed from: N */
    public void m17128N(String str, String str2) {
        ((HashMap) this.f34114a).put(str, str2);
    }

    /* JADX INFO: renamed from: O */
    public void m17129O(String str) {
        if (TextUtils.isEmpty(str)) {
            AbstractC10237q7.m19506i("Failure to build Log : Event id cannot be null");
        }
        m17128N("en", str);
    }

    /* JADX INFO: renamed from: P */
    public void m17130P(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m17128N("pn", str);
    }

    /* JADX INFO: renamed from: Q */
    public void m17131Q(Metadata metadata, byte[] bArr) {
        AbstractC10805b.m20142c();
        try {
            String str = "/" + ((C9494l) this.f34114a).f39016i.f31295b;
            if (bArr != null) {
                ((C9494l) this.f34114a).f39023p = true;
                str = str + "?" + C1623e.f6569d.m3473c(bArr);
            }
            synchronized (((C9494l) this.f34114a).f39020m.f39012x) {
                C9493k.m18636k(((C9494l) this.f34114a).f39020m, metadata, str);
            }
            AbstractC10805b.f43109a.getClass();
        } catch (Throwable th2) {
            try {
                AbstractC10805b.f43109a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m17132a(C8055d c8055d) {
        for (int i11 = 0; i11 < 256; i11++) {
            short[] sArr = (short[]) this.f34114a;
            sArr[i11] = (short) (sArr[i11] + ((short[]) c8055d.f34114a)[i11]);
        }
    }

    @Override // p403qr.InterfaceC8629g1
    /* JADX INFO: renamed from: b */
    public void mo17133b(C8664s0 c8664s0, List list, List list2) {
        super.mo17133b(c8664s0, list, list2);
        Iterator it = ((AbstractC0220f) this.f34114a).iterator();
        if (it.hasNext()) {
            throw AbstractC2834b.m8490g(it);
        }
    }

    @Override // r50.InterfaceC8860f
    /* JADX INFO: renamed from: c */
    public Type mo16471c() {
        return (Type) this.f34114a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m17134d(int i11, int i12) {
        RunnableC8127c runnableC8127c = (RunnableC8127c) this.f34114a;
        Object obj = ((List) runnableC8127c.f34381c).get(i11);
        Object obj2 = ((List) runnableC8127c.f34382d).get(i12);
        if (obj != null && obj2 != null) {
            return ((AbstractC8125b) ((C0586c) runnableC8127c.f34383e).f2917b.f28243c).mo6019b(obj, obj2);
        }
        if (obj == null && obj2 == null) {
            return true;
        }
        throw new AssertionError();
    }

    @Override // r50.InterfaceC8860f
    /* JADX INFO: renamed from: e */
    public Object mo16472e(C8892x c8892x) {
        C8864h c8864h = new C8864h(c8892x);
        c8892x.mo18138l(new C4206c(29, c8864h));
        return c8864h;
    }

    @Override // p544x8.InterfaceC11651b
    public Object execute() {
        C10945g c10945g = (C10945g) ((InterfaceC10941c) this.f34114a);
        long jMo12872a = c10945g.f43590b.mo12872a() - c10945g.f43592d.f43580d;
        SQLiteDatabase sQLiteDatabaseM20320a = c10945g.m20320a();
        sQLiteDatabaseM20320a.beginTransaction();
        try {
            int iDelete = sQLiteDatabaseM20320a.delete("events", "timestamp_ms < ?", new String[]{String.valueOf(jMo12872a)});
            sQLiteDatabaseM20320a.setTransactionSuccessful();
            return Integer.valueOf(iDelete);
        } finally {
            sQLiteDatabaseM20320a.endTransaction();
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m17135f(int i11, int i12) {
        RunnableC8127c runnableC8127c = (RunnableC8127c) this.f34114a;
        Object obj = ((List) runnableC8127c.f34381c).get(i11);
        Object obj2 = ((List) runnableC8127c.f34382d).get(i12);
        if (obj == null || obj2 == null) {
            return obj == null && obj2 == null;
        }
        return ((AbstractC8125b) ((C0586c) runnableC8127c.f34383e).f2917b.f28243c).mo6020c(obj, obj2);
    }

    @Override // p367p5.InterfaceC8166v0
    /* JADX INFO: renamed from: g */
    public int mo17136g() {
        return mo17120A();
    }

    @Override // p403qr.InterfaceC8629g1
    /* JADX INFO: renamed from: i */
    public void mo17137i(C8664s0 c8664s0, long j11, List list, List list2) {
        super.mo17137i(c8664s0, j11, list, list2);
        Iterator it = ((AbstractC0220f) this.f34114a).iterator();
        if (it.hasNext()) {
            throw AbstractC2834b.m8490g(it);
        }
    }

    /* JADX INFO: renamed from: j */
    public HashMap m17138j() {
        HashMap map = (HashMap) this.f34114a;
        if (!map.containsKey("en")) {
            AbstractC10237q7.m19506i("Failure to build Log : Event name cannot be null");
            return null;
        }
        m17128N("t", "ev");
        m17128N("ts", String.valueOf(System.currentTimeMillis()));
        return new HashMap(map);
    }

    @Override // p367p5.InterfaceC8166v0
    /* JADX INFO: renamed from: k */
    public int mo17139k(View view) {
        return AbstractC0589d0.m1948C(view) - ((ViewGroup.MarginLayoutParams) ((C0591e0) view.getLayoutParams())).leftMargin;
    }

    /* JADX INFO: renamed from: l */
    public void m17140l() {
        for (int i11 = 0; i11 < 256; i11++) {
            short[] sArr = (short[]) this.f34114a;
            short s5 = (short) (sArr[i11] - 3329);
            sArr[i11] = (short) (s5 + ((s5 >> 15) & 3329));
        }
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: m */
    public void mo440m() {
    }

    /* JADX INFO: renamed from: n */
    public C8642l m17141n(C10469b classId, C9243e metadataVersion) {
        C11524b c11524bM22064a;
        AbstractC6405j.m14278f(classId, "classId");
        AbstractC6405j.m14278f(metadataVersion, "metadataVersion");
        String strM21692m = AbstractC12172v.m21692m(classId.f41881b.f41884a.f41887a, '.', '$');
        C10470c c10470c = classId.f41880a;
        if (!c10470c.f41884a.m19765c()) {
            strM21692m = c10470c + '.' + strM21692m;
        }
        Class clsM22039a = AbstractC12523mc.m22039a((ClassLoader) this.f34114a, strM21692m);
        if (clsM22039a == null || (c11524bM22064a = AbstractC12541nc.m22064a(clsM22039a)) == null) {
            return null;
        }
        return new C8642l(29, c11524bM22064a);
    }

    /* JADX INFO: renamed from: o */
    public Object m17142o(InterfaceC8354g descriptor, C9914m c9914m) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        Map map = (Map) ((ConcurrentHashMap) this.f34114a).get(descriptor);
        Object obj = map != null ? map.get(c9914m) : null;
        if (obj == null) {
            return null;
        }
        return obj;
    }

    @Override // com.google.common.util.concurrent.InterfaceC1738m
    public void onFailure(Throwable th2) {
        ((RunnableC12797y) this.f34114a).setException(th2);
    }

    @Override // p481um.InterfaceC10383a
    public void onResult(Object obj) {
        C13145b c13145b = (C13145b) this.f34114a;
        c13145b.m22606g();
        c13145b.m22605f();
    }

    @Override // com.google.common.util.concurrent.InterfaceC1738m
    public void onSuccess(Object obj) {
        ((RunnableC12797y) this.f34114a).set((C12796x) obj);
    }

    /* JADX INFO: renamed from: p */
    public void m17143p(int i11, int i12) {
        RunnableC8127c runnableC8127c = (RunnableC8127c) this.f34114a;
        Object obj = ((List) runnableC8127c.f34381c).get(i11);
        Object obj2 = ((List) runnableC8127c.f34382d).get(i12);
        if (obj == null || obj2 == null) {
            throw new AssertionError();
        }
        Object obj3 = ((C0586c) runnableC8127c.f34383e).f2917b.f28243c;
    }

    /* JADX INFO: renamed from: q */
    public int m17144q() {
        return ((List) ((RunnableC8127c) this.f34114a).f34382d).size();
    }

    /* JADX INFO: renamed from: r */
    public void m17145r(byte b9, C6489h0 c6489h0, byte[] bArr) {
        byte[] bArr2 = new byte[128];
        c6489h0.m14448k(32, 32, bArr);
        c6489h0.mo11226d(b9);
        c6489h0.mo12729h(0, 128, bArr2);
        for (int i11 = 0; i11 < 32; i11++) {
            int iM2621I = AbstractC1064d.m2621I(i11 * 4, bArr2);
            int i12 = (iM2621I & 1431655765) + ((iM2621I >>> 1) & 1431655765);
            for (int i13 = 0; i13 < 8; i13++) {
                int i14 = i13 * 4;
                ((short[]) this.f34114a)[(i11 * 8) + i13] = (short) (((short) ((i12 >>> i14) & 3)) - ((short) ((i12 >>> (i14 + 2)) & 3)));
            }
        }
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: s */
    public void mo446s(C10473f c10473f, C10469b c10469b, C10473f c10473f2) {
    }

    @Override // p367p5.InterfaceC8166v0
    /* JADX INFO: renamed from: t */
    public int mo17146t() {
        return ((AbstractC0589d0) this.f34114a).m1969K();
    }

    @Override // h00.InterfaceC5228b
    /* JADX INFO: renamed from: u */
    public C5250m mo2526u() {
        BigInteger bigIntegerM2607e;
        BigInteger bit;
        BigInteger bigInteger = AbstractC8476f.f35954a;
        C1346f0 c1346f0 = ((C1340d0) this.f34114a).f5510c;
        BigInteger bigInteger2 = c1346f0.f5519b;
        BigInteger bigInteger3 = c1346f0.f5518a;
        int i11 = c1346f0.f5520c;
        int i12 = MOCRLang.GURMUKHI;
        if (i11 != 0 && i11 < 160) {
            i12 = i11;
        }
        if (i11 != 0) {
            if (i11 >= bigInteger2.bitLength()) {
                throw new IllegalArgumentException("when l value specified, it must be less than bitlength(p)");
            }
            if (i11 < i12) {
                throw new IllegalArgumentException("when l value specified, it may not be less than m value");
            }
        }
        if (i12 >= bigInteger2.bitLength() && !AbstractC1068h.m2669c("org.bouncycastle.dh.allow_unsafe_p_value")) {
            throw new IllegalArgumentException("unsafe p value so small specific l required");
        }
        SecureRandom secureRandom = ((C1340d0) this.f34114a).f24422a;
        if (i11 != 0) {
            int i13 = i11 >>> 2;
            do {
                bit = AbstractC1062b.m2606d(i11, secureRandom).setBit(i11 - 1);
            } while (AbstractC5996a0.m13716l(bit) < i13);
        } else {
            BigInteger bigInteger4 = AbstractC8476f.f35955b;
            BigInteger bigIntegerShiftLeft = i12 != 0 ? AbstractC8476f.f35954a.shiftLeft(i12 - 1) : bigInteger4;
            BigInteger bigIntegerSubtract = bigInteger2.subtract(bigInteger4);
            int iBitLength = bigIntegerSubtract.bitLength() >>> 2;
            do {
                bigIntegerM2607e = AbstractC1062b.m2607e(bigIntegerShiftLeft, bigIntegerSubtract, secureRandom);
            } while (AbstractC5996a0.m13716l(bigIntegerM2607e) < iBitLength);
            bit = bigIntegerM2607e;
        }
        return new C5250m(new C1352h0(bigInteger3.modPow(bit, bigInteger2), c1346f0), new C1349g0(bit, c1346f0));
    }

    @Override // p367p5.InterfaceC8166v0
    /* JADX INFO: renamed from: v */
    public int mo17147v() {
        return ((AbstractC0589d0) this.f34114a).m1969K();
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: w */
    public void mo450w(C10473f c10473f, C13194f c13194f) {
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: x */
    public InterfaceC7675n mo451x(C10469b c10469b, C10473f c10473f) {
        return null;
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: y */
    public void mo452y(C10473f c10473f, Object obj) {
        C8058g c8058g = (C8058g) this.f34114a;
        String strM19776b = c10473f.m19776b();
        if ("k".equals(strM19776b)) {
            if (obj instanceof Integer) {
                EnumC8053b.Companion.getClass();
                EnumC8053b enumC8053b = (EnumC8053b) EnumC8053b.entryById.get((Integer) obj);
                if (enumC8053b == null) {
                    enumC8053b = EnumC8053b.UNKNOWN;
                }
                c8058g.f34128s = enumC8053b;
                return;
            }
            return;
        }
        if ("mv".equals(strM19776b)) {
            if (obj instanceof int[]) {
                c8058g.f34122a = (int[]) obj;
            }
        } else {
            if ("xs".equals(strM19776b)) {
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.isEmpty()) {
                        return;
                    }
                    c8058g.f34123b = str;
                    return;
                }
                return;
            }
            if (!"xi".equals(strM19776b)) {
                "pn".equals(strM19776b);
            } else if (obj instanceof Integer) {
                c8058g.f34124c = ((Integer) obj).intValue();
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public void m17148z(byte b9, C6489h0 c6489h0, byte[] bArr) {
        byte[] bArr2 = new byte[192];
        c6489h0.m14448k(32, 32, bArr);
        c6489h0.mo11226d(b9);
        c6489h0.mo12729h(0, 192, bArr2);
        for (int i11 = 0; i11 < 64; i11++) {
            int iM2624L = AbstractC1064d.m2624L(i11 * 3, bArr2);
            int i12 = (iM2624L & 2396745) + ((iM2624L >>> 1) & 2396745) + ((iM2624L >>> 2) & 2396745);
            for (int i13 = 0; i13 < 4; i13++) {
                int i14 = i13 * 6;
                ((short[]) this.f34114a)[(i11 * 4) + i13] = (short) (((short) ((i12 >>> i14) & 7)) - ((short) ((i12 >>> (i14 + 3)) & 7)));
            }
        }
    }

    public C8055d(int i11) {
        switch (i11) {
            case 13:
                this.f34114a = new ConcurrentHashMap(16);
                break;
            case 16:
                this.f34114a = new short[256];
                break;
            case 22:
                this.f34114a = new LinkedHashSet();
                break;
            default:
                this.f34114a = new HashMap();
                break;
        }
    }
}
