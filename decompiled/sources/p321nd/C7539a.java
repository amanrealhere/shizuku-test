package p321nd;

import android.content.Context;
import androidx.fragment.app.C0454i2;
import androidx.room.C0656l;
import b10.InterfaceC0978a;
import bo.C1177t;
import bo.C1178u;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import h00.C5265x;
import java.security.SecureRandom;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;
import md.C7249d;
import mu.AbstractC7333p;
import mu.C7339v;
import p099dq.AbstractC4012c;
import p227iz.C5906g;
import p257k3.AbstractC6317a;
import p283ld.C6729b;
import p283ld.C6730c;
import p292lp.AbstractC6808j;
import p292lp.C6790a;
import p292lp.C6792b;
import p292lp.C6806i;
import p390q9.InterfaceC8551b;
import p390q9.InterfaceC8552c;
import p403qr.C8677w1;
import p511vw.InterfaceC10841r;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11817n7;
import p559xq.C12067g;
import p611zd.C13127e;
import p611zd.C13128f;
import ru.EnumC9174a;
import sc.C9450q;
import sc.InterfaceC9435b;
import sr.C9506x;
import su.AbstractC9529c;

/* JADX INFO: renamed from: nd.a */
/* JADX INFO: loaded from: classes.dex */
public final class C7539a implements InterfaceC0978a, InterfaceC9435b, InterfaceC10841r, InterfaceC8552c {

    /* JADX INFO: renamed from: b */
    public static volatile C7539a f31619b;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f31620a;

    public /* synthetic */ C7539a(int i11) {
        this.f31620a = i11;
    }

    /* JADX INFO: renamed from: c */
    public static C9506x m16071c(int i11) {
        return new C9506x(new C5906g(), Math.min(SpenSettingSelectionInfo.FIND_TYPE_MATH, ((i11 + 8191) / SpenSettingSelectionInfo.FIND_TYPE_PAINTING) * SpenSettingSelectionInfo.FIND_TYPE_PAINTING));
    }

    @Override // p390q9.InterfaceC8552c
    /* JADX INFO: renamed from: a */
    public C0454i2 mo16072a(Context context, String str, InterfaceC8551b interfaceC8551b) {
        C0454i2 c0454i2 = new C0454i2();
        int iMo12098i = interfaceC8551b.mo12098i(context, str, true);
        c0454i2.f1921b = iMo12098i;
        if (iMo12098i != 0) {
            c0454i2.f1922c = 1;
            return c0454i2;
        }
        int iMo12099r = interfaceC8551b.mo12099r(context, str);
        c0454i2.f1920a = iMo12099r;
        if (iMo12099r != 0) {
            c0454i2.f1922c = -1;
        }
        return c0454i2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: b */
    public Object m16073b(String str, int i11, AbstractC9529c abstractC9529c) {
        C6790a c6790a;
        C7339v c7339v;
        C7339v c7339v2;
        if (abstractC9529c instanceof C6790a) {
            c6790a = (C6790a) abstractC9529c;
            int i12 = c6790a.f29541H;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c6790a.f29541H = i12 - Integer.MIN_VALUE;
            } else {
                c6790a = new C6790a(this, abstractC9529c);
            }
        } else {
            c6790a = new C6790a(this, abstractC9529c);
        }
        C6790a c6790a2 = c6790a;
        Object obj = c6790a2.f29543f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = c6790a2.f29541H;
        Continuation continuation = null;
        if (i13 == 0) {
            AbstractC11267qe.m20542b(obj);
            c7339v = C7339v.f30921a;
            try {
                AbstractC4012c.m11453e("AttestationDataSource", "Prefetch Attestation");
                C1177t c1177tM2856v = C1178u.m2856v();
                c1177tM2856v.m10468c();
                C1178u.m2853s((C1178u) c1177tM2856v.f19181b, str);
                c1177tM2856v.m10468c();
                C1178u.m2854t((C1178u) c1177tM2856v.f19181b, i11);
                C1178u c1178u = (C1178u) c1177tM2856v.m10466a();
                C12067g c12067g = C12067g.f45921a;
                List listM15779i = C12067g.f45931k;
                if (listM15779i.isEmpty()) {
                    String str2 = C12067g.f45923c;
                    if (str2.length() <= 0) {
                        str2 = null;
                    }
                    listM15779i = str2 != null ? AbstractC7333p.m15779i(str2) : c7339v;
                }
                String str3 = C12067g.f45923c;
                C0656l c0656l = new C0656l(1, c12067g, C12067g.class, "updateGatewayServerTarget", "updateGatewayServerTarget(Ljava/lang/String;)V", 0, 10);
                C6792b c6792b = new C6792b(c1178u, str, continuation, 0);
                c6790a2.f29542e = c7339v;
                c6790a2.f29541H = 1;
                ConcurrentHashMap concurrentHashMap = AbstractC6808j.f29637a;
                Object objM14990d = AbstractC6808j.m14990d(listM15779i, str3, c0656l, "Gateway", C6806i.f29627a, c6792b, c6790a2);
                if (objM14990d == enumC9174a) {
                    return enumC9174a;
                }
                c7339v2 = c7339v;
                obj = objM14990d;
            } catch (C8677w1 e2) {
                e = e2;
                AbstractC4012c.m11452d("AttestationDataSource", "Prefetch Attestation: " + e.f36480a, null);
                return c7339v;
            } catch (Exception e11) {
                e = e11;
                AbstractC6317a.m14177u("Prefetch Attestation: ", e.getMessage(), "AttestationDataSource", null);
                return c7339v;
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c7339v2 = c6790a2.f29542e;
            try {
                AbstractC11267qe.m20542b(obj);
            } catch (C8677w1 e12) {
                e = e12;
                c7339v = c7339v2;
                AbstractC4012c.m11452d("AttestationDataSource", "Prefetch Attestation: " + e.f36480a, null);
                return c7339v;
            } catch (Exception e13) {
                e = e13;
                c7339v = c7339v2;
                AbstractC6317a.m14177u("Prefetch Attestation: ", e.getMessage(), "AttestationDataSource", null);
                return c7339v;
            }
        }
        return (List) obj;
    }

    /* JADX INFO: renamed from: d */
    public short m16074d(short s5, short s6) {
        short sM16080j = m16080j(s5, s5);
        short sM16079i = m16079i(sM16080j, sM16080j);
        return m16080j(m16079i(m16078h(AbstractC11817n7.m21118a(m16078h(AbstractC11817n7.m21118a(m16079i(m16078h(AbstractC11817n7.m21118a(m16078h(AbstractC11817n7.m21118a(sM16079i)))), sM16079i))))), sM16079i), s6);
    }

    /* JADX INFO: renamed from: e */
    public short m16075e(short s5) {
        return m16074d(s5, (short) 1);
    }

    /* JADX INFO: renamed from: f */
    public short m16076f(short s5, short s6) {
        int i11 = (s6 & 1) * s5;
        for (int i12 = 1; i12 < 13; i12++) {
            i11 ^= ((1 << i12) & s6) * s5;
        }
        return m16078h(i11);
    }

    /* JADX INFO: renamed from: g */
    public int m16077g(short s5, short s6) {
        int i11 = (s6 & 1) * s5;
        for (int i12 = 1; i12 < 13; i12++) {
            i11 ^= ((1 << i12) & s6) * s5;
        }
        return i11;
    }

    /* JADX INFO: renamed from: h */
    public short m16078h(int i11) {
        int i12 = i11 & 8191;
        int i13 = i11 >>> 13;
        int i14 = ((i13 << 4) ^ (i13 << 3)) ^ (i13 << 1);
        int i15 = i14 >>> 13;
        return (short) ((((i12 ^ i13) ^ i15) ^ (i14 & 8191)) ^ (((i15 << 4) ^ (i15 << 3)) ^ (i15 << 1)));
    }

    /* JADX INFO: renamed from: i */
    public short m16079i(short s5, short s6) {
        long j11 = s5;
        long j12 = s6;
        long j13 = (j12 << 18) * (64 & j11);
        long j14 = j11 ^ (j11 << 21);
        long j15 = ((j12 << 15) * (j14 & 8589934624L)) ^ (((((j13 ^ ((268435457 & j14) * j12)) ^ ((j12 << 3) * (536870914 & j14))) ^ ((j12 << 6) * (1073741828 & j14))) ^ ((j12 << 9) * (2147483656L & j14))) ^ ((j12 << 12) * (4294967312L & j14)));
        long j16 = 2305834213120671744L & j15;
        long j17 = j15 ^ ((j16 >>> 26) ^ (((j16 >>> 18) ^ (j16 >>> 20)) ^ (j16 >>> 24)));
        long j18 = 8796025913344L & j17;
        return m16078h(((int) (j17 ^ ((j18 >>> 26) ^ (((j18 >>> 18) ^ (j18 >>> 20)) ^ (j18 >>> 24))))) & 67108863);
    }

    /* JADX INFO: renamed from: j */
    public short m16080j(short s5, short s6) {
        long j11 = s5;
        long j12 = s6;
        long j13 = (j12 << 6) * (64 & j11);
        long j14 = j11 ^ (j11 << 7);
        long j15 = ((j12 << 5) * (j14 & 524320)) ^ (((((j13 ^ ((16385 & j14) * j12)) ^ ((j12 << 1) * (32770 & j14))) ^ ((j12 << 2) * (65540 & j14))) ^ ((j12 << 3) * (131080 & j14))) ^ ((j12 << 4) * (262160 & j14)));
        long j16 = 137371844608L & j15;
        return m16078h(((int) (j15 ^ ((j16 >>> 26) ^ (((j16 >>> 18) ^ (j16 >>> 20)) ^ (j16 >>> 24))))) & 67108863);
    }

    /* JADX INFO: renamed from: k */
    public void m16081k(int i11, int[] iArr, short[] sArr, short[] sArr2, int[] iArr2) {
        iArr2[0] = AbstractC11817n7.m21118a(sArr2[0]);
        for (int i12 = 1; i12 < i11; i12++) {
            int i13 = i12 + i12;
            iArr2[i13 - 1] = 0;
            iArr2[i13] = AbstractC11817n7.m21118a(sArr2[i12]);
        }
        for (int i14 = (i11 - 1) * 2; i14 >= i11; i14--) {
            int i15 = iArr2[i14];
            for (int i16 : iArr) {
                int i17 = (i14 - i11) + i16;
                iArr2[i17] = iArr2[i17] ^ i15;
            }
        }
        for (int i18 = 0; i18 < i11; i18++) {
            sArr[i18] = m16078h(iArr2[i18]);
        }
    }

    @Override // b10.InterfaceC0978a
    /* JADX INFO: renamed from: l */
    public int mo2522l(int i11, byte[] bArr) {
        byte length = (byte) (bArr.length - i11);
        while (i11 < bArr.length) {
            bArr[i11] = length;
            i11++;
        }
        return length;
    }

    @Override // b10.InterfaceC0978a
    /* JADX INFO: renamed from: n */
    public int mo2523n(byte[] bArr) throws C5265x {
        byte b9 = bArr[bArr.length - 1];
        int i11 = b9 & 255;
        int length = bArr.length - i11;
        int i12 = ((i11 - 1) | length) >> 31;
        for (int i13 = 0; i13 < bArr.length; i13++) {
            i12 |= (bArr[i13] ^ b9) & (~((i13 - length) >> 31));
        }
        if (i12 == 0) {
            return i11;
        }
        throw new C5265x("pad block corrupted");
    }

    @Override // b10.InterfaceC0978a
    /* JADX INFO: renamed from: s */
    public void mo2524s(SecureRandom secureRandom) {
    }

    @Override // sc.InterfaceC9435b
    /* JADX INFO: renamed from: w */
    public Object mo11427w(C9450q c9450q) {
        switch (this.f31620a) {
            case 8:
                return new C6730c(c9450q.mo18603c(C6729b.class));
            default:
                return new C13127e((C13128f) c9450q.mo18602a(C13128f.class), (C7249d) c9450q.mo18602a(C7249d.class));
        }
    }
}
