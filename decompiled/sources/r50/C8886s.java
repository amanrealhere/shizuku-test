package r50;

import ag.C0255a;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.C0436e0;
import androidx.viewpager2.widget.ViewPager2;
import aq.C0731e;
import bo.C1148c;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sdk.cover.ScoverState;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.AbstractC6405j;
import l00.C6489h0;
import p021ay.C0904m;
import p099dq.AbstractC4012c;
import p111e4.InterfaceC4189o;
import p20.C8114d;
import p263kd.C6359a;
import p319n8.C7514b;
import p359ow.C8055d;
import p359ow.C8056e;
import p376pp.C8245d;
import p416r6.C8908n;
import p474u9.C10087c9;
import p504vm.C10762a;
import p521w8.C10944f;
import p521w8.C10945g;
import p521w8.InterfaceC10943e;
import p522w9.AbstractC11267qe;
import p522w9.C11431ze;
import p578y9.AbstractC12363dd;
import p592yp.C12820a;
import p617zp.InterfaceC13169a;
import sd.InterfaceC9451a;
import w00.C10894a;

/* JADX INFO: renamed from: r50.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C8886s implements InterfaceC8862g, InterfaceC4189o, InterfaceC9451a, InterfaceC10943e, InterfaceC13169a {

    /* JADX INFO: renamed from: a */
    public Object f37036a;

    public /* synthetic */ C8886s(Object obj) {
        this.f37036a = obj;
    }

    /* JADX INFO: renamed from: e */
    public static int m18150e(C8055d c8055d, int i11, int i12, byte[] bArr, int i13) {
        int i14 = 0;
        int i15 = 0;
        while (i14 < i12) {
            int i16 = i15 + 3;
            if (i16 > i13) {
                break;
            }
            short s5 = (short) (bArr[i15] & 255);
            short s6 = (short) (bArr[i15 + 1] & 255);
            short s11 = (short) ((s5 | (s6 << 8)) & 4095);
            short s12 = (short) (((((short) (bArr[i15 + 2] & 255)) << 4) | (s6 >> 4)) & 4095);
            if (s11 < 3329) {
                ((short[]) c8055d.f34114a)[i11 + i14] = s11;
                i14++;
            }
            if (i14 < i12 && s12 < 3329) {
                ((short[]) c8055d.f34114a)[i11 + i14] = s12;
                i14++;
            }
            i15 = i16;
        }
        return i14;
    }

    @Override // p617zp.InterfaceC13169a
    /* JADX INFO: renamed from: B */
    public void mo14224B(C1148c c1148c, C10762a c10762a, C0731e c0731e) throws BadPaddingException, IllegalBlockSizeException {
        byte[] bArrM10584v = c1148c.m2807v().m10584v();
        boolean zM2808w = c1148c.m2808w();
        C12820a c12820a = (C12820a) c10762a.f42936d;
        if (c12820a == null) {
            AbstractC6405j.m14283k("decapsulator");
            throw null;
        }
        Cipher cipherM21887a = AbstractC12363dd.m21887a(2, (byte[]) c12820a.f47409c, c12820a.f47408b, (SecretKeySpec) c12820a.f47410d, zM2808w);
        c12820a.f47408b++;
        byte[] bArrDoFinal = cipherM21887a.doFinal(bArrM10584v);
        AbstractC6405j.m14277e(bArrDoFinal, "doFinal(...)");
        c0731e.invoke(bArrDoFinal, Boolean.valueOf(c1148c.m2808w()));
        if (c1148c.m2808w()) {
            ((C8114d) this.f37036a).f34309b = new C6359a(23);
        }
    }

    @Override // r50.InterfaceC8862g
    /* JADX INFO: renamed from: H */
    public void mo11602H(InterfaceC8856d interfaceC8856d, Throwable th2) {
        ((C0904m) this.f37036a).resumeWith(AbstractC11267qe.m20541a(th2));
    }

    @Override // r50.InterfaceC8862g
    /* JADX INFO: renamed from: I */
    public void mo11603I(InterfaceC8856d interfaceC8856d, C8879o0 c8879o0) {
        C0904m c0904m = (C0904m) this.f37036a;
        if (c8879o0.f37021a.m16616d()) {
            c0904m.resumeWith(c8879o0.f37022b);
        } else {
            c0904m.resumeWith(AbstractC11267qe.m20541a(new C0436e0(c8879o0)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.List] */
    /* JADX INFO: renamed from: a */
    public ArrayList m18151a() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        Context context = (Context) this.f37036a;
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) MlKitComponentDiscoveryService.class), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", MlKitComponentDiscoveryService.class + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new C10087c9(8, (String) it.next()));
        }
        return arrayList2;
    }

    @Override // p521w8.InterfaceC10943e
    public Object apply(Object obj) {
        HashMap map = (HashMap) this.f37036a;
        Cursor cursor = (Cursor) obj;
        C7514b c7514b = C10945g.f43588e;
        while (cursor.moveToNext()) {
            long j11 = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j11));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j11), hashSet);
            }
            hashSet.add(new C10944f(cursor.getString(1), cursor.getString(2)));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [ow.d[]] */
    /* JADX WARN: Type inference failed for: r11v0, types: [ow.d] */
    /* JADX WARN: Type inference failed for: r12v1, types: [ow.d] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r14v9, types: [ow.d] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [ow.d] */
    /* JADX WARN: Type inference failed for: r1v10, types: [ow.d] */
    /* JADX WARN: Type inference failed for: r1v14, types: [ow.d] */
    /* JADX WARN: Type inference failed for: r1v15, types: [ow.d] */
    /* JADX WARN: Type inference failed for: r2v59, types: [ow.d] */
    /* JADX WARN: Type inference failed for: r2v68, types: [ow.d] */
    /* JADX WARN: Type inference failed for: r2v69, types: [ow.d] */
    /* JADX WARN: Type inference failed for: r3v11, types: [ow.d] */
    /* JADX WARN: Type inference failed for: r7v1, types: [ow.d[]] */
    /* JADX WARN: Type inference failed for: r7v46, types: [ow.d] */
    /* JADX WARN: Type inference failed for: r7v5, types: [ow.d] */
    /* JADX WARN: Type inference failed for: r9v19, types: [ow.d] */
    /* JADX WARN: Type inference failed for: r9v2, types: [ow.d[]] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [byte, int] */
    /* JADX WARN: Type inference failed for: r9v54 */
    /* JADX WARN: Type inference failed for: r9v55 */
    /* JADX WARN: Type inference failed for: r9v56 */
    /* JADX WARN: Type inference failed for: r9v57 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v60 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [byte, int] */
    /* JADX INFO: renamed from: b */
    public byte[] m18152b(int i11, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int i12;
        char c11;
        ?? r11;
        char c12;
        char c13;
        char c14;
        byte[] bArr4;
        C10894a c10894a = (C10894a) this.f37036a;
        int i13 = c10894a.f43433b;
        C8056e c8056e = new C8056e(i13);
        ?? r12 = (C8055d[]) c8056e.f34116b;
        C8056e c8056e2 = new C8056e(i13);
        ?? r13 = (C8055d[]) new C8056e(i13).f34116b;
        ?? r14 = (C8055d[]) new C8056e(i13).f34116b;
        ?? c8055d = new C8055d(16);
        ?? c8055d2 = new C8055d(16);
        short[] sArr = (short[]) c8055d2.f34114a;
        short[] sArr2 = new short[256];
        int i14 = c10894a.f43434c;
        int i15 = 32;
        byte[] bArr5 = new byte[32];
        c8056e2.m17151O(i11, bArr);
        int i16 = i11 + i14;
        int i17 = 0;
        System.arraycopy(bArr, i16, bArr5, 0, 32);
        int i18 = 0;
        while (true) {
            i12 = i17;
            if (i18 >= i15) {
                break;
            }
            int i19 = bArr2[i18] & ScoverState.TYPE_NFC_SMART_COVER;
            int i21 = i12;
            for (int i22 = 8; i21 < i22; i22 = 8) {
                sArr2[(i18 * 8) + i21] = (short) (((short) (-((i19 >> i21) & 1))) & 1665);
                i21++;
            }
            i18++;
            i17 = i12;
            i15 = 32;
        }
        C8056e[] c8056eArr = new C8056e[i13];
        for (int i23 = i12; i23 < i13; i23++) {
            c8056eArr[i23] = new C8056e(i13);
        }
        m18153c(c8056eArr, bArr5, true);
        C6489h0 c6489h0 = new C6489h0(256);
        char c15 = 2;
        if (c10894a.f43437f == 2) {
            int i24 = i12;
            r11 = i24;
            while (i24 < i13) {
                ?? r15 = r12[i24];
                char c16 = c15;
                byte b9 = (byte) ((r11 == true ? 1 : 0) + 1);
                r15.m17145r(r11 == true ? (byte) 1 : (byte) 0, c6489h0, bArr3);
                i24++;
                r11 = b9;
                c15 = c16;
            }
            c11 = c15;
        } else {
            c11 = 2;
            int i25 = i12;
            r11 = i25;
            while (i25 < i13) {
                r12[i25].m17148z(r11, c6489h0, bArr3);
                i25++;
                r11 = (byte) (r11 + 1);
            }
        }
        int i26 = i12;
        ?? r16 = r11;
        while (i26 < i13) {
            r13[i26].m17145r(r16, c6489h0, bArr3);
            i26++;
            r16 = (byte) (r16 + 1);
        }
        c8055d.m17145r(r16, c6489h0, bArr3);
        c8056e.m17153R();
        for (int i27 = i12; i27 < i13; i27++) {
            C8056e.m17149Q(r14[i27], c8056eArr[i27], c8056e, c10894a);
        }
        C8056e.m17149Q(c8055d2, c8056e2, c8056e, c10894a);
        for (int i28 = i12; i28 < r14.length; i28++) {
            r14[i28].m17123D();
        }
        c8055d2.m17123D();
        for (int i29 = i12; i29 < r14.length; i29++) {
            r14[i29].m17132a(r13[i29]);
        }
        c8055d2.m17132a(c8055d);
        for (int i31 = i12; i31 < 256; i31++) {
            sArr[i31] = (short) (sArr[i31] + sArr2[i31]);
        }
        for (int i32 = i12; i32 < r14.length; i32++) {
            r14[i32].m17124E();
        }
        c8055d2.m17124E();
        int i33 = c10894a.f43436e;
        byte[] bArr6 = new byte[c10894a.f43441j];
        for (int i34 = i12; i34 < r14.length; i34++) {
            r14[i34].m17140l();
        }
        char c17 = 3;
        if (r14.length == 4) {
            int i35 = 8;
            short[] sArr3 = new short[8];
            int i36 = i12;
            int i37 = i36;
            while (i36 < r14.length) {
                int i38 = i12;
                while (i38 < 32) {
                    int i39 = i12;
                    while (i39 < i35) {
                        sArr3[i39] = (short) (((((((long) ((short[]) r14[i36].f34114a)[(i38 * 8) + i39]) << 11) + 1664) * 645084) >> 31) & 2047);
                        i39++;
                        i35 = 8;
                    }
                    short s5 = sArr3[i12];
                    bArr6[i37] = (byte) s5;
                    short s6 = sArr3[1];
                    bArr6[i37 + 1] = (byte) ((s5 >> 8) | (s6 << 3));
                    short s11 = sArr3[c11];
                    bArr6[i37 + 2] = (byte) ((s6 >> 5) | (s11 << 6));
                    bArr6[i37 + 3] = (byte) (s11 >> 2);
                    int i41 = s11 >> 10;
                    short s12 = sArr3[3];
                    bArr6[i37 + 4] = (byte) (i41 | (s12 << 1));
                    int i42 = s12 >> 7;
                    short s13 = sArr3[4];
                    bArr6[i37 + 5] = (byte) (i42 | (s13 << 4));
                    int i43 = s13 >> 4;
                    short s14 = sArr3[5];
                    bArr6[i37 + 6] = (byte) (i43 | (s14 << 7));
                    bArr6[i37 + 7] = (byte) (s14 >> 1);
                    int i44 = s14 >> 9;
                    short s15 = sArr3[6];
                    bArr6[i37 + 8] = (byte) (i44 | (s15 << 2));
                    int i45 = s15 >> 6;
                    short s16 = sArr3[7];
                    bArr6[i37 + 9] = (byte) (i45 | (s16 << 5));
                    bArr6[i37 + 10] = (byte) (s16 >> 3);
                    i37 += 11;
                    i38++;
                    i35 = 8;
                }
                i36++;
                i35 = 8;
            }
            c12 = 7;
            c13 = 5;
            c14 = 6;
        } else {
            c12 = 7;
            c13 = 5;
            c14 = 6;
            short[] sArr4 = new short[4];
            int i46 = i12;
            int i47 = i46;
            c8055d2 = c8055d2;
            while (i46 < r14.length) {
                int i48 = i12;
                ?? r17 = c8055d2;
                while (i48 < 64) {
                    int i49 = i12;
                    ?? r18 = r17;
                    while (i49 < 4) {
                        sArr4[i49] = (short) (((((((long) ((short[]) r14[i46].f34114a)[(i48 * 4) + i49]) << 10) + 1665) * 1290167) >> 32) & 1023);
                        i49++;
                        r18 = r18;
                        c17 = c17;
                    }
                    char c18 = c17;
                    ?? r19 = r18;
                    short s17 = sArr4[i12];
                    bArr6[i47] = (byte) s17;
                    short s18 = sArr4[1];
                    bArr6[i47 + 1] = (byte) ((s17 >> 8) | (s18 << 2));
                    short s19 = sArr4[c11];
                    bArr6[i47 + 2] = (byte) ((s18 >> 6) | (s19 << 4));
                    int i51 = s19 >> 4;
                    short s21 = sArr4[c18];
                    bArr6[i47 + 3] = (byte) (i51 | (s21 << 6));
                    bArr6[i47 + 4] = (byte) (s21 >> 2);
                    i47 += 5;
                    i48++;
                    r17 = r19;
                    c17 = c18;
                }
                i46++;
                c8055d2 = r17;
            }
        }
        char c19 = c17;
        ?? r110 = c8055d2;
        if (i13 == 4) {
            int i52 = 8;
            byte[] bArr7 = new byte[8];
            bArr4 = new byte[MOCRLang.GURMUKHI];
            r110.m17140l();
            int i53 = i12;
            int i54 = i53;
            while (i53 < 32) {
                int i55 = i12;
                while (i55 < i52) {
                    bArr7[i55] = (byte) (((((sArr[(i53 * 8) + i55] << 5) + 1664) * 40318) >> 27) & 31);
                    i55++;
                    i52 = 8;
                }
                bArr4[i54] = (byte) (bArr7[i12] | (bArr7[1] << 5));
                bArr4[i54 + 1] = (byte) ((bArr7[1] >> 3) | (bArr7[c11] << 2) | (bArr7[c19] << 7));
                bArr4[i54 + 2] = (byte) ((bArr7[c19] >> 1) | (bArr7[4] << 4));
                bArr4[i54 + 3] = (byte) ((bArr7[4] >> 4) | (bArr7[c13] << 1) | (bArr7[c14] << 6));
                bArr4[i54 + 4] = (byte) ((bArr7[c14] >> 2) | (bArr7[c12] << 3));
                i54 += 5;
                i53++;
                i52 = 8;
            }
        } else {
            byte[] bArr8 = new byte[8];
            bArr4 = new byte[128];
            r110.m17140l();
            int i56 = i12;
            int i57 = i56;
            while (i56 < 32) {
                for (int i58 = i12; i58 < 8; i58++) {
                    bArr8[i58] = (byte) (((((sArr[(i56 * 8) + i58] << 4) + 1665) * 80635) >> 28) & 15);
                }
                bArr4[i57] = (byte) (bArr8[i12] | (bArr8[1] << 4));
                bArr4[i57 + 1] = (byte) (bArr8[c11] | (bArr8[c19] << 4));
                bArr4[i57 + 2] = (byte) (bArr8[4] | (bArr8[c13] << 4));
                bArr4[i57 + 3] = (byte) (bArr8[c14] | (bArr8[c12] << 4));
                i57 += 4;
                i56++;
            }
        }
        System.arraycopy(bArr4, i12, bArr6, i33, c10894a.f43435d);
        return bArr6;
    }

    /* JADX INFO: renamed from: c */
    public void m18153c(C8056e[] c8056eArr, byte[] bArr, boolean z9) {
        byte b9;
        int i11 = ((C10894a) this.f37036a).f43433b;
        C6489h0 c6489h0 = new C6489h0(128);
        byte[] bArr2 = new byte[506];
        for (int i12 = 0; i12 < i11; i12++) {
            for (int i13 = 0; i13 < i11; i13++) {
                c6489h0.reset();
                c6489h0.m14448k(0, 32, bArr);
                if (z9) {
                    c6489h0.mo11226d((byte) i12);
                    b9 = (byte) i13;
                } else {
                    c6489h0.mo11226d((byte) i13);
                    b9 = (byte) i12;
                }
                c6489h0.mo11226d(b9);
                int i14 = 504;
                c6489h0.mo14405r(0, 504, bArr2);
                int iM18150e = m18150e(((C8055d[]) c8056eArr[i12].f34116b)[i13], 0, 256, bArr2, 504);
                while (iM18150e < 256) {
                    int i15 = i14 % 3;
                    for (int i16 = 0; i16 < i15; i16++) {
                        bArr2[i16] = bArr2[(i14 - i15) + i16];
                    }
                    c6489h0.mo14405r(i15, 336, bArr2);
                    i14 = i15 + 168;
                    iM18150e += m18150e(((C8055d[]) c8056eArr[i12].f34116b)[i13], iM18150e, 256 - iM18150e, bArr2, i14);
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public InputStream m18154d() {
        InputStream inputStream = (InputStream) this.f37036a;
        this.f37036a = null;
        return inputStream;
    }

    @Override // sd.InterfaceC9451a
    /* JADX INFO: renamed from: f */
    public Rect mo17191f() {
        C11431ze c11431ze = (C11431ze) this.f37036a;
        if (c11431ze.f44335e == null) {
            return null;
        }
        int i11 = 0;
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        while (true) {
            Point[] pointArr = c11431ze.f44335e;
            if (i11 >= pointArr.length) {
                return new Rect(iMin, iMin2, iMax, iMax2);
            }
            Point point = pointArr[i11];
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
            i11++;
        }
    }

    @Override // sd.InterfaceC9451a
    /* JADX INFO: renamed from: g */
    public String mo17192g() {
        return ((C11431ze) this.f37036a).f44332b;
    }

    @Override // sd.InterfaceC9451a
    public int getFormat() {
        return ((C11431ze) this.f37036a).f44331a;
    }

    @Override // p111e4.InterfaceC4189o
    /* JADX INFO: renamed from: h */
    public boolean mo312h(View view) {
        C8908n c8908n = (C8908n) this.f37036a;
        int currentItem = ((ViewPager2) view).getCurrentItem() - 1;
        ViewPager2 viewPager2 = c8908n.f37095d;
        if (viewPager2.f3405m2) {
            viewPager2.m2130g(currentItem, true);
        }
        return true;
    }

    @Override // p617zp.InterfaceC13169a
    /* JADX INFO: renamed from: i */
    public void mo14226i(byte[] bArr, C10762a c10762a, C0255a c0255a) {
        AbstractC4012c.m11452d("ReceivingChunksAwaitingFinal", "Received Setup on state: ReceivingChunksAwaitingFinal", null);
        throw new C8245d("Received Setup on state: ReceivingChunksAwaitingFinal", 800300, 0);
    }

    @Override // sd.InterfaceC9451a
    /* JADX INFO: renamed from: j */
    public int mo17194j() {
        return ((C11431ze) this.f37036a).f44334d;
    }

    @Override // sd.InterfaceC9451a
    /* JADX INFO: renamed from: l */
    public Point[] mo17195l() {
        return ((C11431ze) this.f37036a).f44335e;
    }

    public /* synthetic */ C8886s(Object obj, Object obj2) {
        this.f37036a = obj;
    }
}
