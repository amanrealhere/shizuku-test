package p115e8;

import a10.C0009b;
import a10.InterfaceC0008a;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Parcel;
import android.support.v4.media.session.AbstractC0280b;
import android.util.Log;
import android.view.Window;
import androidx.appcompat.widget.SeslSeekBar;
import androidx.fragment.app.C0436e0;
import androidx.picker.widget.C0581a;
import androidx.picker.widget.SeslNumberPicker;
import androidx.preference.SeekBarPreference;
import au.C0784d;
import b10.InterfaceC0978a;
import b50.AbstractC1062b;
import b50.AbstractC1064d;
import b50.InterfaceC1063c;
import c10.AbstractC1333b;
import c10.C1384s;
import c10.C1388t0;
import c10.C1399x;
import c10.C1402y;
import ca.C1610h;
import ca.C1615m;
import cd.C1660l0;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.sdk.cover.ScoverState;
import com.sec.spac.core.data.local.C3297a0;
import com.sec.spac.core.data.local.C3299b0;
import com.sec.spac.core.data.local.C3301c0;
import com.sec.spac.core.data.local.C3303d0;
import com.sec.spac.core.data.local.C3402y;
import com.sec.spac.core.data.local.C3403z;
import com.sec.spac.core.data.local.p075db.dao.OTTDao;
import com.sec.spac.core.data.local.p075db.model.OTTModel;
import com.sec.spac.shaded.google.protobuf.AbstractC3487p0;
import com.sec.spac.shaded.google.protobuf.C3439d0;
import f30.AbstractC4560d;
import f30.C4561e;
import gd.C5130a;
import h00.AbstractC5254o;
import h00.C5231c0;
import h00.C5248l;
import h00.C5258q;
import h00.C5265x;
import h00.EnumC5244j;
import h00.InterfaceC5230c;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import h10.AbstractC5273b;
import h10.C5272a;
import h50.AbstractC5324b;
import h50.InterfaceC5323a;
import i10.AbstractC5603e;
import j20.AbstractC5996a0;
import j20.AbstractC6013p;
import j20.InterfaceC5995a;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import kotlin.jvm.internal.AbstractC6405j;
import l00.C6489h0;
import o50.AbstractC7826h;
import o50.AbstractC7829k;
import o50.EnumC7827i;
import o50.InterfaceC7828j;
import org.tensorflow.lite.EnumC7962a;
import p004a3.C0076d;
import p012ab.RunnableC0209u;
import p037bu.AbstractC1204b;
import p099dq.AbstractC4012c;
import p127eq.AbstractC4292d;
import p131ey.AbstractC4374e1;
import p131ey.C4410q1;
import p137f3.C4543i;
import p143f9.C4679l;
import p143f9.InterfaceC4677j;
import p188h8.AbstractC5359b;
import p199hs.InterfaceC5462g;
import p228j.LayoutInflaterFactory2C5937f0;
import p233j4.AbstractC6047c1;
import p233j4.C6048d;
import p233j4.C6050d1;
import p233j4.C6060h0;
import p233j4.C6082s0;
import p233j4.C6084t0;
import p257k3.AbstractC6317a;
import p259k9.BinderC6330c;
import p259k9.C6334g;
import p259k9.C6337j;
import p259k9.C6338k;
import p278l5.C6605n0;
import p278l5.InterfaceC6612u;
import p324nn.C7567e;
import p419r9.AbstractC8926c;
import p464u.InterfaceC9958v;
import p464u.MenuC9947k;
import p474u9.AbstractC10177l0;
import p491v.InterfaceC10520e3;
import p491v.InterfaceC10584r2;
import p498v7.AbstractC10709n;
import p498v7.C10688a0;
import p513vy.C10852a0;
import p522w9.AbstractC10980bb;
import p522w9.AbstractC11085h2;
import p522w9.AbstractC11135jf;
import p522w9.AbstractC11267qe;
import p530wt.InterfaceC11515a;
import p578y9.AbstractC12471je;
import p610zc.C13107k;
import p619zr.C13177c;
import p621zt.InterfaceC13183a;
import q00.AbstractC8471a;
import q50.AbstractC8519b;
import r00.C8818a;
import r00.C8820c;
import r00.C8822e;
import ru.EnumC9174a;
import su.AbstractC9529c;
import tm.C9809a;

/* JADX INFO: renamed from: e8.e */
/* JADX INFO: loaded from: classes.dex */
public final class C4208e implements InterfaceC0008a, InterfaceC0978a, JsonDeserializationContext, InterfaceC10584r2, InterfaceC5462g, InterfaceC5230c, InterfaceC9958v, InterfaceC4677j, InterfaceC6612u, InterfaceC10520e3, InterfaceC5232d, InterfaceC7828j {

    /* JADX INFO: renamed from: c */
    public static int f21322c;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21323a;

    /* JADX INFO: renamed from: b */
    public Object f21324b;

    public C4208e(int i11) {
        this.f21323a = i11;
        int i12 = 0;
        switch (i11) {
            case 6:
                byte[] bArr = AbstractC3487p0.f19263a;
                this.f21324b = C3439d0.f19177b;
                break;
            case 7:
                this.f21324b = new ByteArrayOutputStream();
                break;
            case 15:
                this.f21324b = AbstractC5324b.m12802d(C13177c.class);
                break;
            case 18:
                this.f21324b = null;
                f21322c = 0;
                break;
            case 21:
                this.f21324b = AbstractC4374e1.m11836c(C6050d1.f27012b);
                break;
            case 25:
                C10852a0 httpClient = (C10852a0) AbstractC4292d.f21552e.getValue();
                AbstractC6405j.m14278f(httpClient, "httpClient");
                this.f21324b = httpClient;
                break;
            case 27:
                this.f21324b = new C7567e(i12);
                break;
            case 28:
                this.f21324b = null;
                ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                break;
            default:
                this.f21324b = new C9809a(5);
                break;
        }
    }

    /* JADX INFO: renamed from: E */
    public static int m11641E(int i11) {
        return (0 - i11) & 65535;
    }

    /* JADX INFO: renamed from: J */
    public static int m11642J(int i11, byte[] bArr) {
        return ((bArr[i11] << 8) & 65280) + (bArr[i11 + 1] & 255);
    }

    /* JADX INFO: renamed from: L */
    public static AbstractC5996a0 m11643L(C1399x c1399x, C1402y c1402y) {
        BigInteger bigInteger;
        C1384s c1384s = c1399x.f5659b;
        if (!c1384s.equals(c1402y.f5659b)) {
            throw new IllegalStateException("ECDH public key has wrong domain parameters");
        }
        AbstractC6013p abstractC6013pM13712d = AbstractC5996a0.m13712d(c1384s.f5640a, c1402y.f5684c);
        if (abstractC6013pM13712d.m13813l()) {
            throw new IllegalStateException("Infinity is not a valid public key for ECDH");
        }
        BigInteger bigIntegerMod = c1399x.f5673c;
        BigInteger bigInteger2 = c1384s.f5644e;
        if (!bigInteger2.equals(InterfaceC5995a.f26860y0)) {
            synchronized (c1384s) {
                try {
                    if (c1384s.f5645f == null) {
                        c1384s.f5645f = AbstractC1062b.m2612j(c1384s.f5643d, c1384s.f5644e);
                    }
                    bigInteger = c1384s.f5645f;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            bigIntegerMod = bigInteger.multiply(bigIntegerMod).mod(c1384s.f5643d);
            abstractC6013pM13712d = AbstractC5996a0.m13710D(abstractC6013pM13712d, bigInteger2);
        }
        AbstractC6013p abstractC6013pM13816p = abstractC6013pM13712d.m13815n(bigIntegerMod).m13816p();
        if (abstractC6013pM13816p.m13813l()) {
            throw new IllegalStateException("Infinity is not a valid agreement value for ECDH");
        }
        abstractC6013pM13816p.m13806b();
        return abstractC6013pM13816p.f26912b;
    }

    /* JADX INFO: renamed from: Q */
    public static int[] m11644Q(byte[] bArr) {
        int i11;
        int[] iArr = new int[52];
        int i12 = 0;
        if (bArr.length < 16) {
            byte[] bArr2 = new byte[16];
            System.arraycopy(bArr, 0, bArr2, 16 - bArr.length, bArr.length);
            bArr = bArr2;
        }
        while (true) {
            if (i12 >= 8) {
                break;
            }
            iArr[i12] = m11642J(i12 * 2, bArr);
            i12++;
        }
        for (i11 = 8; i11 < 52; i11++) {
            int i13 = i11 & 7;
            if (i13 < 6) {
                iArr[i11] = (((iArr[i11 - 7] & 127) << 9) | (iArr[i11 - 6] >> 7)) & 65535;
            } else if (i13 == 6) {
                iArr[i11] = (((iArr[i11 - 7] & 127) << 9) | (iArr[i11 - 14] >> 7)) & 65535;
            } else {
                iArr[i11] = (((iArr[i11 - 15] & 127) << 9) | (iArr[i11 - 14] >> 7)) & 65535;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: V */
    public static int m11645V(int i11, int i12) {
        int i13;
        if (i11 == 0) {
            i13 = 65537 - i12;
        } else if (i12 == 0) {
            i13 = 65537 - i11;
        } else {
            int i14 = i11 * i12;
            int i15 = i14 & 65535;
            int i16 = i14 >>> 16;
            i13 = (i15 - i16) + (i15 < i16 ? 1 : 0);
        }
        return i13 & 65535;
    }

    /* JADX INFO: renamed from: W */
    public static int m11646W(int i11) {
        if (i11 < 2) {
            return i11;
        }
        int i12 = 65537 / i11;
        int i13 = 65537 % i11;
        int i14 = 1;
        while (i13 != 1) {
            int i15 = i11 / i13;
            i11 %= i13;
            i14 = ((i15 * i12) + i14) & 65535;
            if (i11 == 1) {
                return i14;
            }
            int i16 = i13 / i11;
            i13 %= i11;
            i12 = ((i16 * i14) + i12) & 65535;
        }
        return (1 - i12) & 65535;
    }

    /* JADX INFO: renamed from: a0 */
    public static int m11647a0(C0009b c0009b, int i11, int i12, byte[] bArr, int i13) {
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
                ((short[]) c0009b.f33b)[i11 + i14] = s11;
                i14++;
            }
            if (i14 < i12 && s12 < 3329) {
                ((short[]) c0009b.f33b)[i11 + i14] = s12;
                i14++;
            }
            i15 = i16;
        }
        return i14;
    }

    /* JADX INFO: renamed from: e0 */
    public static void m11648e0(int i11, int i12, byte[] bArr) {
        bArr[i12] = (byte) (i11 >>> 8);
        bArr[i12 + 1] = (byte) i11;
    }

    @Override // p464u.InterfaceC9958v
    /* JADX INFO: renamed from: A */
    public boolean mo16A(MenuC9947k menuC9947k) {
        Window.Callback callback = ((LayoutInflaterFactory2C5937f0) this.f21324b).f26635M.getCallback();
        if (callback == null) {
            return true;
        }
        callback.onMenuOpened(OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC, menuC9947k);
        return true;
    }

    /* JADX INFO: renamed from: B */
    public void m11649B() {
        this.f21324b = new float[1];
        f21322c = 1;
    }

    /* JADX INFO: renamed from: C */
    public boolean m11650C(C4208e c4208e) {
        if (c4208e == null) {
            Log.e("ART2Feature", "Invalid feature (null)");
            return false;
        }
        float[] fArr = (float[]) c4208e.f21324b;
        if (fArr == null) {
            Log.e("ART2Feature", "Invalid feature value");
            return false;
        }
        if (f21322c != fArr.length) {
            Log.e("ART2Feature", "Feature size is not equal");
            return false;
        }
        System.arraycopy(fArr, 0, (float[]) this.f21324b, 0, fArr.length);
        return true;
    }

    /* JADX INFO: renamed from: D */
    public byte[] m11651D(byte[] bArr) {
        C8818a c8818a = (C8818a) this.f21324b;
        Charset charset = StandardCharsets.UTF_8;
        byte[] bArrM17564y = AbstractC8471a.m17564y(charset, "UTF_8", "", charset, "getBytes(...)");
        c8818a.getClass();
        return c8818a.m18064c(false, bArrM17564y, bArr, bArr.length);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: F */
    public Object m11652F(long j11, AbstractC9529c abstractC9529c) {
        C3297a0 c3297a0;
        if (abstractC9529c instanceof C3297a0) {
            c3297a0 = (C3297a0) abstractC9529c;
            int i11 = c3297a0.f18806H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3297a0.f18806H = i11 - Integer.MIN_VALUE;
            } else {
                c3297a0 = new C3297a0(this, abstractC9529c);
            }
        } else {
            c3297a0 = new C3297a0(this, abstractC9529c);
        }
        Object countForLtt = c3297a0.f18808f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3297a0.f18806H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(countForLtt);
            OTTDao oTTDao = (OTTDao) this.f21324b;
            c3297a0.f18807e = j11;
            c3297a0.f18806H = 1;
            countForLtt = oTTDao.getCountForLtt(j11, c3297a0);
            if (countForLtt == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = c3297a0.f18807e;
            AbstractC11267qe.m20542b(countForLtt);
        }
        AbstractC4012c.m11451c("OTTLocalDataSource", "getCountForLtt(lttId=" + j11 + ") = " + ((Number) countForLtt).intValue());
        return countForLtt;
    }

    /* JADX INFO: renamed from: G */
    public void m11653G(byte[] bArr, int i11, int[] iArr, int i12, int i13) {
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i14 < i13) {
            if (i15 == 0) {
                i15 += 8;
                i16 = bArr[i11];
                i11++;
            }
            i15 -= ((AbstractC5603e) this.f21324b).f25567b;
            iArr[i12] = (i16 >>> i15) & 15;
            i14++;
            i12++;
        }
    }

    /* JADX INFO: renamed from: H */
    public void m11654H(InterfaceC1063c interfaceC1063c) {
        try {
            ((ByteArrayOutputStream) this.f21324b).write(interfaceC1063c.getEncoded());
        } catch (Exception e2) {
            throw new RuntimeException(e2.getMessage(), e2);
        }
    }

    /* JADX INFO: renamed from: I */
    public void m11655I(byte[] bArr) {
        try {
            ((ByteArrayOutputStream) this.f21324b).write(bArr);
        } catch (Exception e2) {
            throw new RuntimeException(e2.getMessage(), e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: K */
    public Object m11656K(long j11, AbstractC9529c abstractC9529c) {
        C3299b0 c3299b0;
        if (abstractC9529c instanceof C3299b0) {
            c3299b0 = (C3299b0) abstractC9529c;
            int i11 = c3299b0.f18819H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3299b0.f18819H = i11 - Integer.MIN_VALUE;
            } else {
                c3299b0 = new C3299b0(this, abstractC9529c);
            }
        } else {
            c3299b0 = new C3299b0(this, abstractC9529c);
        }
        Object firstForLtt = c3299b0.f18821f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3299b0.f18819H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(firstForLtt);
            OTTDao oTTDao = (OTTDao) this.f21324b;
            c3299b0.f18820e = j11;
            c3299b0.f18819H = 1;
            firstForLtt = oTTDao.getFirstForLtt(j11, c3299b0);
            if (firstForLtt == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = c3299b0.f18820e;
            AbstractC11267qe.m20542b(firstForLtt);
        }
        AbstractC4012c.m11451c("OTTLocalDataSource", "getFirstForLtt(lttId=" + j11 + ") = " + ((OTTModel) firstForLtt));
        return firstForLtt;
    }

    /* JADX INFO: renamed from: M */
    public void m11657M() {
        ((C1615m) ((C9809a) this.f21324b).f40245b).m3465j(null);
    }

    /* JADX INFO: renamed from: N */
    public byte[] m11658N(byte[] bArr, int i11, int i12, byte[] bArr2, C9809a c9809a) {
        if (i12 == 0) {
            return AbstractC1064d.m2647h(bArr);
        }
        if (i11 + i12 > 15) {
            return null;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            AbstractC1064d.m2615C(i11 + i13, 28, (byte[]) c9809a.f40245b);
            bArr = ((AbstractC5603e) this.f21324b).mo13111a(c9809a, bArr2, bArr);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: O */
    public void m11659O() {
        int i11 = 0;
        while (true) {
            C0076d[] c0076dArr = (C0076d[]) this.f21324b;
            if (i11 >= c0076dArr.length) {
                return;
            }
            C0076d c0076d = c0076dArr[i11];
            for (int i12 = 0; i12 < 256; i12++) {
                int[] iArr = (int[]) c0076d.f178b;
                int i13 = iArr[i12];
                iArr[i12] = i13 + ((i13 >> 31) & 8380417);
            }
            c0076d.getClass();
            i11++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: P */
    public Object m11660P(long j11, AbstractC9529c abstractC9529c) {
        C3301c0 c3301c0;
        if (abstractC9529c instanceof C3301c0) {
            c3301c0 = (C3301c0) abstractC9529c;
            int i11 = c3301c0.f18826H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3301c0.f18826H = i11 - Integer.MIN_VALUE;
            } else {
                c3301c0 = new C3301c0(this, abstractC9529c);
            }
        } else {
            c3301c0 = new C3301c0(this, abstractC9529c);
        }
        Object maxTtlForLtt = c3301c0.f18828f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3301c0.f18826H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(maxTtlForLtt);
            OTTDao oTTDao = (OTTDao) this.f21324b;
            c3301c0.f18827e = j11;
            c3301c0.f18826H = 1;
            maxTtlForLtt = oTTDao.getMaxTtlForLtt(j11, c3301c0);
            if (maxTtlForLtt == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = c3301c0.f18827e;
            AbstractC11267qe.m20542b(maxTtlForLtt);
        }
        AbstractC4012c.m11451c("OTTLocalDataSource", "getMaxTtlForLtt(lttId=" + j11 + ") = " + ((Long) maxTtlForLtt));
        return maxTtlForLtt;
    }

    /* JADX INFO: renamed from: R */
    public void m11661R(byte[] bArr) {
        int i11 = 0;
        while (true) {
            C4206c[] c4206cArr = (C4206c[]) this.f21324b;
            if (i11 >= c4206cArr.length) {
                return;
            }
            C4206c c4206c = c4206cArr[i11];
            int i12 = i11 << 8;
            int i13 = 0;
            while (true) {
                C0076d[] c0076dArr = (C0076d[]) c4206c.f21320b;
                if (i13 < c0076dArr.length) {
                    C0076d c0076d = c0076dArr[i13];
                    short s5 = (short) (i12 + i13);
                    C4561e c4561e = (C4561e) c0076d.f180d;
                    c4561e.getClass();
                    C6489h0 c6489h0 = c4561e.f22455a;
                    byte[] bArr2 = new byte[842];
                    c6489h0.reset();
                    c6489h0.m14448k(0, bArr.length, bArr);
                    c6489h0.m14448k(0, 2, new byte[]{(byte) s5, (byte) (s5 >> 8)});
                    int i14 = 840;
                    c6489h0.mo14405r(0, 840, bArr2);
                    int iM195F = C0076d.m195F(c0076d, 0, 256, bArr2, 840);
                    while (iM195F < 256) {
                        int i15 = i14 % 3;
                        for (int i16 = 0; i16 < i15; i16++) {
                            bArr2[i16] = bArr2[(i14 - i15) + i16];
                        }
                        c6489h0.mo14405r(i15, 168, bArr2);
                        i14 = 168 + i15;
                        iM195F += C0076d.m195F(c0076d, iM195F, 256 - iM195F, bArr2, i14);
                    }
                    i13++;
                }
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: S */
    public C10688a0 m11662S(Context context, String str, InputStream inputStream, String str2, String str3) {
        C10688a0 c10688a0M20035f;
        EnumC4205b enumC4205b;
        C4206c c4206c = (C4206c) this.f21324b;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            AbstractC5359b.m12836a();
            EnumC4205b enumC4205b2 = EnumC4205b.ZIP;
            c10688a0M20035f = str3 != null ? AbstractC10709n.m20035f(context, new ZipInputStream(new FileInputStream(c4206c.m11626e0(str, inputStream, enumC4205b2))), str) : AbstractC10709n.m20035f(context, new ZipInputStream(inputStream), null);
            enumC4205b = enumC4205b2;
        } else if (str2.contains("application/gzip") || str2.contains("application/x-gzip") || str.split("\\?")[0].endsWith(".tgs")) {
            AbstractC5359b.m12836a();
            enumC4205b = EnumC4205b.GZIP;
            c10688a0M20035f = str3 != null ? AbstractC10709n.m20032c(new GZIPInputStream(new FileInputStream(c4206c.m11626e0(str, inputStream, enumC4205b))), str) : AbstractC10709n.m20032c(new GZIPInputStream(inputStream), null);
        } else {
            AbstractC5359b.m12836a();
            enumC4205b = EnumC4205b.JSON;
            c10688a0M20035f = str3 != null ? AbstractC10709n.m20032c(new FileInputStream(c4206c.m11626e0(str, inputStream, enumC4205b).getAbsolutePath()), str) : AbstractC10709n.m20032c(inputStream, null);
        }
        if (str3 != null && c10688a0M20035f.f42672a != null) {
            File file = new File(c4206c.m11614V(), C4206c.m11595O(str, enumC4205b, true));
            File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
            boolean zRenameTo = file.renameTo(file2);
            file2.toString();
            AbstractC5359b.m12836a();
            if (!zRenameTo) {
                AbstractC5359b.m12837b("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
            }
        }
        return c10688a0M20035f;
    }

    /* JADX INFO: renamed from: T */
    public AbstractC6047c1 m11663T() {
        return (AbstractC6047c1) ((C4410q1) this.f21324b).getValue();
    }

    /* JADX INFO: renamed from: U */
    public void m11664U() {
        int i11;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            C0076d[] c0076dArr = (C0076d[]) this.f21324b;
            if (i13 >= c0076dArr.length) {
                return;
            }
            C0076d c0076d = c0076dArr[i13];
            int[] iArr = (int[]) c0076d.f178b;
            int[] iArrM2660u = AbstractC1064d.m2660u(i12, iArr.length, iArr);
            int i14 = 1;
            int i15 = 256;
            while (i14 < 256) {
                for (int i16 = i12; i16 < 256; i16 = i11 + i14) {
                    i15--;
                    int i17 = AbstractC4560d.f22454a[i15] * (-1);
                    i11 = i16;
                    while (i11 < i16 + i14) {
                        int i18 = iArrM2660u[i11];
                        int i19 = i11 + i14;
                        iArrM2660u[i11] = iArrM2660u[i19] + i18;
                        int i21 = i18 - iArrM2660u[i19];
                        iArrM2660u[i19] = i21;
                        iArrM2660u[i19] = AbstractC4560d.m11995a(((long) i17) * ((long) i21));
                        i11++;
                    }
                }
                i14 <<= 1;
                i12 = 0;
            }
            for (int i22 = 0; i22 < 256; i22++) {
                iArrM2660u[i22] = AbstractC4560d.m11995a(((long) iArrM2660u[i22]) * 41978);
            }
            c0076d.f178b = iArrM2660u;
            i13++;
            i12 = 0;
        }
    }

    /* JADX INFO: renamed from: X */
    public void m11665X(C4206c c4206c, C4206c c4206c2) {
        int i11;
        C0076d[] c0076dArr = (C0076d[]) c4206c2.f21320b;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            C4206c[] c4206cArr = (C4206c[]) this.f21324b;
            if (i13 >= c4206cArr.length) {
                return;
            }
            C0076d c0076d = ((C0076d[]) c4206c.f21320b)[i13];
            C4206c c4206c3 = c4206cArr[i13];
            int[] iArr = (int[]) c0076d.f178b;
            int i14 = ((C5272a) c0076d.f179c).f24473g;
            int[] iArr2 = (int[]) ((C0076d[]) c4206c3.f21320b)[i12].f178b;
            int[] iArr3 = (int[]) c0076dArr[i12].f178b;
            int i15 = i12;
            while (true) {
                i11 = 256;
                if (i15 >= 256) {
                    break;
                }
                iArr[i15] = AbstractC5273b.m12751b(((long) iArr2[i15]) * ((long) iArr3[i15]));
                i15++;
            }
            int i16 = 1;
            while (i16 < i14) {
                int[] iArr4 = (int[]) ((C0076d[]) c4206c3.f21320b)[i16].f178b;
                int[] iArr5 = (int[]) c0076dArr[i16].f178b;
                int i17 = i12;
                while (i17 < i11) {
                    int i18 = i17;
                    iArr[i18] = AbstractC5273b.m12751b(((long) iArr4[i17]) * ((long) iArr5[i17])) + iArr[i17];
                    i17 = i18 + 1;
                    i11 = 256;
                }
                i16++;
                i12 = 0;
                i11 = 256;
            }
            i13++;
            i12 = 0;
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m11666Y(C4208e c4208e) {
        int i11 = 0;
        while (true) {
            C0076d[] c0076dArr = (C0076d[]) this.f21324b;
            if (i11 >= c0076dArr.length) {
                return;
            }
            C0076d c0076d = c0076dArr[i11];
            C0076d c0076d2 = ((C0076d[]) c4208e.f21324b)[i11];
            int[] iArr = (int[]) c0076d.f178b;
            int[] iArr2 = (int[]) c0076d2.f178b;
            for (int i12 = 0; i12 < 256; i12++) {
                int i13 = iArr[i12];
                int i14 = i13 + 4095;
                iArr[i12] = i14 >> 13;
                iArr2[i12] = i13 - (i14 & (-8192));
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: Z */
    public void m11667Z() {
        int i11 = 0;
        while (true) {
            C0076d[] c0076dArr = (C0076d[]) this.f21324b;
            if (i11 >= c0076dArr.length) {
                return;
            }
            C0076d c0076d = c0076dArr[i11];
            for (int i12 = 0; i12 < 256; i12++) {
                int[] iArr = (int[]) c0076d.f178b;
                int i13 = iArr[i12];
                iArr[i12] = i13 - (((OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE + i13) >> 23) * 8380417);
            }
            c0076d.getClass();
            i11++;
        }
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        int[] iArrM11644Q;
        if (!(interfaceC5238g instanceof C1388t0)) {
            throw new IllegalArgumentException(AbstractC6317a.m14166j(interfaceC5238g, "invalid parameter passed to IDEA init - "));
        }
        byte[] bArr = ((C1388t0) interfaceC5238g).f5653a;
        if (z9) {
            iArrM11644Q = m11644Q(bArr);
        } else {
            int[] iArrM11644Q2 = m11644Q(bArr);
            int[] iArr = new int[52];
            int iM11646W = m11646W(iArrM11644Q2[0]);
            int iM11641E = m11641E(iArrM11644Q2[1]);
            int iM11641E2 = m11641E(iArrM11644Q2[2]);
            iArr[51] = m11646W(iArrM11644Q2[3]);
            iArr[50] = iM11641E2;
            iArr[49] = iM11641E;
            int i11 = 48;
            iArr[48] = iM11646W;
            int i12 = 4;
            for (int i13 = 1; i13 < 8; i13++) {
                int i14 = iArrM11644Q2[i12];
                iArr[i11 - 1] = iArrM11644Q2[i12 + 1];
                iArr[i11 - 2] = i14;
                int iM11646W2 = m11646W(iArrM11644Q2[i12 + 2]);
                int iM11641E3 = m11641E(iArrM11644Q2[i12 + 3]);
                int i15 = i12 + 5;
                int iM11641E4 = m11641E(iArrM11644Q2[i12 + 4]);
                i12 += 6;
                iArr[i11 - 3] = m11646W(iArrM11644Q2[i15]);
                iArr[i11 - 4] = iM11641E3;
                iArr[i11 - 5] = iM11641E4;
                i11 -= 6;
                iArr[i11] = iM11646W2;
            }
            int i16 = iArrM11644Q2[i12];
            iArr[i11 - 1] = iArrM11644Q2[i12 + 1];
            iArr[i11 - 2] = i16;
            int iM11646W3 = m11646W(iArrM11644Q2[i12 + 2]);
            int iM11641E5 = m11641E(iArrM11644Q2[i12 + 3]);
            int iM11641E6 = m11641E(iArrM11644Q2[i12 + 4]);
            iArr[i11 - 3] = m11646W(iArrM11644Q2[i12 + 5]);
            iArr[i11 - 4] = iM11641E6;
            iArr[i11 - 5] = iM11641E5;
            iArr[i11 - 6] = iM11646W3;
            iArrM11644Q = iArr;
        }
        this.f21324b = iArrM11644Q;
        if (interfaceC5238g instanceof EnumC5244j) {
            throw new IllegalArgumentException("params should not be CryptoServicePurpose");
        }
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    @Override // p143f9.InterfaceC4677j
    public void accept(Object obj, Object obj2) {
        BinderC6330c binderC6330c = new BinderC6330c((C1610h) obj2);
        C6334g c6334g = (C6334g) ((C6338k) obj).m3606q();
        BinderC6330c binderC6330c2 = (BinderC6330c) this.f21324b;
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(c6334g.f37126i);
        AbstractC8926c.m18196d(parcelObtain, binderC6330c);
        AbstractC8926c.m18196d(parcelObtain, binderC6330c2);
        c6334g.m18190m(parcelObtain, 6);
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public String mo11669b() {
        return "IDEA";
    }

    /* JADX INFO: renamed from: b0 */
    public void m11670b0(InterfaceC11515a interfaceC11515a) {
        C0784d c0784d = new C0784d(AbstractC1204b.f5106a);
        interfaceC11515a.mo10785b(c0784d);
        try {
            ((InterfaceC13183a) this.f21324b).run();
            if (c0784d.m2315a()) {
                return;
            }
            interfaceC11515a.onComplete();
        } catch (Throwable th2) {
            AbstractC12471je.m21986a(th2);
            if (c0784d.m2315a()) {
                AbstractC10980bb.m20340b(th2);
            } else {
                interfaceC11515a.onError(th2);
            }
        }
    }

    @Override // p491v.InterfaceC10520e3
    /* JADX INFO: renamed from: c */
    public void mo5107c() {
        ((SeekBarPreference) this.f21324b).f2613U2 = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    /* JADX INFO: renamed from: c0 */
    public void m11671c0(AbstractC6047c1 newState) {
        Object value;
        AbstractC6047c1 abstractC6047c1;
        AbstractC6405j.m14278f(newState, "newState");
        C4410q1 c4410q1 = (C4410q1) this.f21324b;
        do {
            value = c4410q1.getValue();
            abstractC6047c1 = (AbstractC6047c1) value;
            if ((abstractC6047c1 instanceof C6084t0) || AbstractC6405j.m14274b(abstractC6047c1, C6050d1.f27012b)) {
                abstractC6047c1 = newState;
            } else if (abstractC6047c1 instanceof C6048d) {
                if (newState.f27003a > ((C6048d) abstractC6047c1).f27003a) {
                    abstractC6047c1 = newState;
                }
            } else if (!(abstractC6047c1 instanceof C6060h0)) {
                if (!(abstractC6047c1 instanceof C6082s0)) {
                    throw new C0436e0(7);
                }
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
        } while (!c4410q1.m11856l(value, abstractC6047c1));
    }

    public Object clone() {
        switch (this.f21323a) {
            case 29:
                Bitmap bitmap = (Bitmap) this.f21324b;
                return new C4208e(bitmap.copy(bitmap.getConfig(), bitmap.isMutable()));
            default:
                return super.clone();
        }
    }

    @Override // p464u.InterfaceC9958v
    /* JADX INFO: renamed from: d */
    public void mo35d(MenuC9947k menuC9947k, boolean z9) {
        ((LayoutInflaterFactory2C5937f0) this.f21324b).m13602r(menuC9947k);
    }

    /* JADX INFO: renamed from: d0 */
    public void m11672d0(int i11) {
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.f21324b;
        byteArrayOutputStream.write((byte) (i11 >>> 24));
        byteArrayOutputStream.write((byte) (i11 >>> 16));
        byteArrayOutputStream.write((byte) (i11 >>> 8));
        byteArrayOutputStream.write((byte) i11);
    }

    @Override // p491v.InterfaceC10520e3
    /* JADX INFO: renamed from: e */
    public void mo5108e(SeslSeekBar seslSeekBar) {
        int progress;
        SeekBarPreference seekBarPreference = (SeekBarPreference) this.f21324b;
        seekBarPreference.f2613U2 = false;
        int progress2 = seslSeekBar.getProgress();
        int i11 = seekBarPreference.f2610R2;
        if (progress2 + i11 == seekBarPreference.f2609Q2 || (progress = seslSeekBar.getProgress() + i11) == seekBarPreference.f2609Q2) {
            return;
        }
        seekBarPreference.m1642a(Integer.valueOf(progress));
        seekBarPreference.m1663G(progress, false);
    }

    @Override // o50.InterfaceC7828j
    /* JADX INFO: renamed from: f */
    public AbstractC8519b mo2878f(EnumC7962a enumC7962a) {
        boolean z9;
        AbstractC8519b abstractC8519bM17618e = AbstractC8519b.m17618e(enumC7962a);
        Bitmap bitmap = (Bitmap) this.f21324b;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i11 = width * height;
        int[] iArr = new int[i11];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int[] iArr2 = {height, width, 3};
        int i12 = AbstractC7829k.f32639a[abstractC8519bM17618e.mo17624h().ordinal()];
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("The type of TensorBuffer, " + abstractC8519bM17618e.f36095a + ", is unsupported.");
            }
            float[] fArr = new float[i11 * 3];
            int i13 = 0;
            for (int i14 = 0; i14 < i11; i14++) {
                int i15 = iArr[i14];
                fArr[i13] = (i15 >> 16) & ScoverState.TYPE_NFC_SMART_COVER;
                int i16 = i13 + 2;
                fArr[i13 + 1] = (i15 >> 8) & ScoverState.TYPE_NFC_SMART_COVER;
                i13 += 3;
                fArr[i16] = i15 & ScoverState.TYPE_NFC_SMART_COVER;
            }
            abstractC8519bM17618e.mo17628l(iArr2, fArr);
            return abstractC8519bM17618e;
        }
        byte[] bArr = new byte[i11 * 3];
        int i17 = 0;
        for (int i18 = 0; i18 < i11; i18++) {
            int i19 = iArr[i18];
            bArr[i17] = (byte) ((i19 >> 16) & ScoverState.TYPE_NFC_SMART_COVER);
            int i21 = i17 + 2;
            bArr[i17 + 1] = (byte) ((i19 >> 8) & ScoverState.TYPE_NFC_SMART_COVER);
            i17 += 3;
            bArr[i21] = (byte) (i19 & ScoverState.TYPE_NFC_SMART_COVER);
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.nativeOrder());
        int i22 = 0;
        while (true) {
            if (i22 >= 3) {
                z9 = true;
                break;
            }
            if (iArr2[i22] < 0) {
                z9 = false;
                break;
            }
            i22++;
        }
        AbstractC11135jf.m20432a("Values in TensorBuffer shape should be non-negative.", z9);
        int iM17617c = AbstractC8519b.m17617c(iArr2);
        AbstractC11135jf.m20432a("The size of byte buffer and the shape do not match. Expected: " + (abstractC8519bM17618e.mo17627k() * iM17617c) + " Actual: " + byteBufferWrap.limit(), byteBufferWrap.limit() == abstractC8519bM17618e.mo17627k() * iM17617c);
        if (!abstractC8519bM17618e.f36098d && !Arrays.equals(iArr2, abstractC8519bM17618e.f36096b)) {
            throw new IllegalArgumentException();
        }
        abstractC8519bM17618e.f36096b = (int[]) iArr2.clone();
        abstractC8519bM17618e.f36097c = iM17617c;
        byteBufferWrap.rewind();
        abstractC8519bM17618e.f36095a = byteBufferWrap;
        return abstractC8519bM17618e;
    }

    @Override // a10.InterfaceC0008a
    /* JADX INFO: renamed from: g */
    public void mo14g(long[] jArr) {
        long[] jArr2 = new long[8];
        AbstractC0280b.m615b(((long[][]) this.f21324b)[((int) (jArr[7] >>> 56)) & ScoverState.TYPE_NFC_SMART_COVER], jArr2);
        for (int i11 = 62; i11 >= 0; i11--) {
            long j11 = jArr2[0];
            long j12 = jArr2[1];
            long j13 = jArr2[2];
            long j14 = jArr2[3];
            long j15 = jArr2[4];
            long j16 = jArr2[5];
            long j17 = jArr2[6];
            long j18 = jArr2[7];
            long j19 = j18 >>> 56;
            jArr2[0] = ((((j11 << 8) ^ j19) ^ (j19 << 2)) ^ (j19 << 5)) ^ (j19 << 8);
            jArr2[1] = (j12 << 8) | (j11 >>> 56);
            jArr2[2] = (j13 << 8) | (j12 >>> 56);
            jArr2[3] = (j14 << 8) | (j13 >>> 56);
            jArr2[4] = (j15 << 8) | (j14 >>> 56);
            jArr2[5] = (j16 << 8) | (j15 >>> 56);
            jArr2[6] = (j17 << 8) | (j16 >>> 56);
            jArr2[7] = (j18 << 8) | (j17 >>> 56);
            AbstractC0280b.m614a(((long[][]) this.f21324b)[((int) (jArr[i11 >>> 3] >>> ((i11 & 7) << 3))) & ScoverState.TYPE_NFC_SMART_COVER], jArr2, jArr2);
        }
        AbstractC0280b.m615b(jArr2, jArr);
    }

    @Override // h00.InterfaceC5230c
    public int getFieldSize() {
        return ((C1399x) this.f21324b).f5659b.f5640a.mo13767k();
    }

    @Override // p491v.InterfaceC10520e3
    /* JADX INFO: renamed from: h */
    public void mo5109h(SeslSeekBar seslSeekBar, int i11, boolean z9) {
        SeekBarPreference seekBarPreference = (SeekBarPreference) this.f21324b;
        if (z9) {
            if (seekBarPreference.f2616X2 || !seekBarPreference.f2613U2) {
                int progress = seslSeekBar.getProgress() + seekBarPreference.f2610R2;
                if (progress != seekBarPreference.f2609Q2) {
                    seekBarPreference.m1642a(Integer.valueOf(progress));
                    seekBarPreference.m1663G(progress, false);
                }
            }
        }
    }

    @Override // h00.InterfaceC5230c
    /* JADX INFO: renamed from: i */
    public BigInteger mo313i(AbstractC1333b abstractC1333b) {
        return m11643L((C1399x) this.f21324b, (C1402y) abstractC1333b).mo13729L();
    }

    @Override // o50.InterfaceC7828j
    /* JADX INFO: renamed from: j */
    public Bitmap mo2879j() {
        return (Bitmap) this.f21324b;
    }

    @Override // com.google.gson.JsonDeserializationContext
    /* JADX INFO: renamed from: k */
    public Object mo3817k(JsonElement jsonElement, Type type) {
        C13107k c13107k = ((C1660l0) this.f21324b).f6645c;
        c13107k.getClass();
        return c13107k.m22568a(jsonElement, C5130a.get(type));
    }

    @Override // b10.InterfaceC0978a
    /* JADX INFO: renamed from: l */
    public int mo2522l(int i11, byte[] bArr) {
        byte length = (byte) (bArr.length - i11);
        while (i11 < bArr.length - 1) {
            SecureRandom secureRandom = (SecureRandom) this.f21324b;
            if (secureRandom == null) {
                bArr[i11] = 0;
            } else {
                bArr[i11] = (byte) secureRandom.nextInt();
            }
            i11++;
        }
        bArr[i11] = length;
        return length;
    }

    @Override // p199hs.InterfaceC5462g
    /* JADX INFO: renamed from: m */
    public void mo4964m(String message) {
        AbstractC6405j.m14278f(message, "message");
        ((InterfaceC5323a) this.f21324b).mo12796b(message);
    }

    @Override // b10.InterfaceC0978a
    /* JADX INFO: renamed from: n */
    public int mo2523n(byte[] bArr) throws C5265x {
        int i11 = bArr[bArr.length - 1] & 255;
        if ((((bArr.length - i11) | (i11 - 1)) >> 31) == 0) {
            return i11;
        }
        throw new C5265x("pad block corrupted");
    }

    @Override // o50.InterfaceC7828j
    /* JADX INFO: renamed from: o */
    public EnumC7827i mo2883o() {
        Bitmap.Config config = ((Bitmap) this.f21324b).getConfig();
        int i11 = AbstractC7826h.f32638a[config.ordinal()];
        if (i11 == 1) {
            return EnumC7827i.RGB;
        }
        if (i11 == 2) {
            return EnumC7827i.GRAYSCALE;
        }
        throw new IllegalArgumentException("Bitmap configuration: " + config + ", is not supported yet.");
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public int mo11673p() {
        return 8;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        int[] iArr = (int[]) this.f21324b;
        if (iArr == null) {
            throw new IllegalStateException("IDEA engine not initialised");
        }
        if (i11 + 8 > bArr.length) {
            throw new C5258q("input buffer too short");
        }
        if (i12 + 8 > bArr2.length) {
            throw new C5231c0("output buffer too short");
        }
        int iM11642J = m11642J(i11, bArr);
        int iM11642J2 = m11642J(i11 + 2, bArr);
        int iM11642J3 = m11642J(i11 + 4, bArr);
        int iM11642J4 = m11642J(i11 + 6, bArr);
        int i13 = 0;
        int i14 = iM11642J3;
        int i15 = iM11642J2;
        int i16 = iM11642J;
        int i17 = 0;
        while (i13 < 8) {
            int iM11645V = m11645V(i16, iArr[i17]);
            int i18 = (i15 + iArr[i17 + 1]) & 65535;
            int i19 = (i14 + iArr[i17 + 2]) & 65535;
            int iM11645V2 = m11645V(iM11642J4, iArr[i17 + 3]);
            int i21 = i17 + 5;
            int iM11645V3 = m11645V(i19 ^ iM11645V, iArr[i17 + 4]);
            i17 += 6;
            int iM11645V4 = m11645V(((i18 ^ iM11645V2) + iM11645V3) & 65535, iArr[i21]);
            int i22 = 65535 & (iM11645V3 + iM11645V4);
            i16 = iM11645V ^ iM11645V4;
            iM11642J4 = iM11645V2 ^ i22;
            int i23 = i19 ^ iM11645V4;
            i13++;
            i14 = i18 ^ i22;
            i15 = i23;
        }
        m11648e0(m11645V(i16, iArr[i17]), i12, bArr2);
        m11648e0(i14 + iArr[i17 + 1], i12 + 2, bArr2);
        m11648e0(i15 + iArr[i17 + 2], i12 + 4, bArr2);
        m11648e0(m11645V(iM11642J4, iArr[i17 + 3]), i12 + 6, bArr2);
        return 8;
    }

    @Override // h00.InterfaceC5230c
    /* JADX INFO: renamed from: r */
    public void mo321r(AbstractC1333b abstractC1333b) {
        C1399x c1399x = (C1399x) abstractC1333b;
        this.f21324b = c1399x;
        AbstractC11085h2.m20396a("ECDH", c1399x);
        AbstractC5254o.m12721a();
    }

    @Override // h00.InterfaceC5232d
    public void reset() {
    }

    @Override // b10.InterfaceC0978a
    /* JADX INFO: renamed from: s */
    public void mo2524s(SecureRandom secureRandom) {
        this.f21324b = secureRandom;
    }

    @Override // p278l5.InterfaceC6612u
    /* JADX INFO: renamed from: t */
    public void mo50t(SeslNumberPicker seslNumberPicker, int i11, int i12) {
        C6605n0 c6605n0 = (C6605n0) this.f21324b;
        SeslNumberPicker seslNumberPicker2 = c6605n0.f28886k;
        if (!c6605n0.f28880e && !c6605n0.f28900y) {
            boolean z9 = false;
            int i13 = c6605n0.f28899x == 'K' ? 0 : 12;
            if ((i11 == 11 && i12 == i13) || (i11 == i13 && i12 == 11)) {
                c6605n0.f28881f = seslNumberPicker2.getValue() != 0;
                seslNumberPicker2.setEnabled(false);
                C0581a c0581a = seslNumberPicker2.f2405a;
                if (c0581a.f2487i0 && c0581a.f2500p != c0581a.f2498o) {
                    z9 = true;
                }
                c0581a.m1591B(z9);
                c6605n0.f28901z = true;
                new Handler().postDelayed(new RunnableC0209u(22, this), 500L);
            }
        }
        c6605n0.m14672e();
    }

    public String toString() {
        switch (this.f21323a) {
            case 9:
                C0076d[] c0076dArr = (C0076d[]) this.f21324b;
                String strM19441g = "[";
                for (int i11 = 0; i11 < c0076dArr.length; i11++) {
                    strM19441g = strM19441g + i11 + " " + c0076dArr[i11].toString();
                    if (i11 != c0076dArr.length - 1) {
                        strM19441g = AbstractC10177l0.m19441g(strM19441g, ",\n");
                    }
                }
                return AbstractC10177l0.m19441g(strM19441g, "]");
            default:
                return super.toString();
        }
    }

    @Override // a10.InterfaceC0008a
    /* JADX INFO: renamed from: u */
    public void mo15u(long[] jArr) {
        long[][] jArr2 = (long[][]) this.f21324b;
        if (jArr2 == null) {
            this.f21324b = (long[][]) Array.newInstance((Class<?>) Long.TYPE, 256, 8);
        } else {
            long[] jArr3 = jArr2[1];
            if (((jArr[0] ^ jArr3[0]) | (jArr[1] ^ jArr3[1]) | (jArr[2] ^ jArr3[2]) | (jArr[3] ^ jArr3[3]) | (jArr[4] ^ jArr3[4]) | (jArr[5] ^ jArr3[5]) | (jArr[6] ^ jArr3[6]) | (jArr[7] ^ jArr3[7])) == 0) {
                return;
            }
        }
        AbstractC0280b.m615b(jArr, ((long[][]) this.f21324b)[1]);
        for (int i11 = 2; i11 < 256; i11 += 2) {
            long[][] jArr4 = (long[][]) this.f21324b;
            long[] jArr5 = jArr4[i11 >> 1];
            long[] jArr6 = jArr4[i11];
            long j11 = jArr5[0];
            long j12 = jArr5[1];
            long j13 = jArr5[2];
            long j14 = jArr5[3];
            long j15 = jArr5[4];
            long j16 = jArr5[5];
            long j17 = jArr5[6];
            long j18 = jArr5[7];
            jArr6[0] = (j11 << 1) ^ ((j18 >> 63) & 293);
            jArr6[1] = (j12 << 1) | (j11 >>> 63);
            jArr6[2] = (j13 << 1) | (j12 >>> 63);
            jArr6[3] = (j14 << 1) | (j13 >>> 63);
            jArr6[4] = (j15 << 1) | (j14 >>> 63);
            jArr6[5] = (j16 << 1) | (j15 >>> 63);
            jArr6[6] = (j17 << 1) | (j16 >>> 63);
            jArr6[7] = (j18 << 1) | (j17 >>> 63);
            AbstractC0280b.m614a(jArr6, jArr4[1], jArr4[i11 + 1]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0078  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x00ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v12, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00a5 -> B:24:0x00a8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    /* JADX INFO: renamed from: v */
    public java.io.Serializable m11675v(java.util.List r8, java.lang.String r9, java.lang.String r10, su.AbstractC9529c r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof p292lp.C6823q0
            if (r0 == 0) goto L13
            r0 = r11
            lp.q0 r0 = (p292lp.C6823q0) r0
            int r1 = r0.f29717Q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f29717Q = r1
            goto L18
        L13:
            lp.q0 r0 = new lp.q0
            r0.<init>(r7, r11)
        L18:
            java.lang.Object r11 = r0.f29715L
            ru.a r1 = ru.EnumC9174a.COROUTINE_SUSPENDED
            int r2 = r0.f29717Q
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.util.Iterator r7 = r0.f29714H
            java.lang.String r8 = r0.f29720s
            java.lang.String r9 = r0.f29719f
            e8.e r10 = r0.f29718e
            p522w9.AbstractC11267qe.m20542b(r11)
            r6 = r10
            r10 = r8
            r8 = r6
            goto La8
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3b:
            p522w9.AbstractC11267qe.m20542b(r11)
            java.util.Iterator r8 = r8.iterator()
            r6 = r8
            r8 = r7
            r7 = r6
        L45:
            boolean r11 = r7.hasNext()
            r2 = 0
            if (r11 == 0) goto Lad
            java.lang.Object r11 = r7.next()
            java.lang.String r11 = (java.lang.String) r11
            r0.f29718e = r8
            r0.f29719f = r9
            r0.f29720s = r10
            r0.f29714H = r7
            r0.f29717Q = r3
            r8.getClass()
            java.lang.String r4 = "baseUrl"
            kotlin.jvm.internal.AbstractC6405j.m14278f(r11, r4)
            java.lang.String r4 = "sha256"
            kotlin.jvm.internal.AbstractC6405j.m14278f(r10, r4)
            java.lang.String r4 = "fileName"
            kotlin.jvm.internal.AbstractC6405j.m14278f(r9, r4)
            r4 = 0
            java.lang.String r5 = "/"
            boolean r4 = p566xx.AbstractC12172v.m21686g(r11, r5, r4)
            if (r4 == 0) goto L78
            goto L7c
        L78:
            java.lang.String r11 = r11.concat(r5)
        L7c:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r11)
            java.lang.String r11 = "targets/"
            r4.append(r11)
            r4.append(r10)
            java.lang.String r11 = "."
            r4.append(r11)
            r4.append(r9)
            java.lang.String r11 = r4.toString()
            jy.f r4 = p021ay.AbstractC0899k0.f3948a
            jy.e r4 = p252jy.ExecutorC6236e.f27668c
            androidx.lifecycle.r r5 = new androidx.lifecycle.r
            r5.<init>(r11, r8, r2)
            java.lang.Object r11 = p021ay.AbstractC0878d0.m2355M(r4, r5, r0)
            if (r11 != r1) goto La8
            return r1
        La8:
            byte[] r11 = (byte[]) r11
            if (r11 == 0) goto L45
            return r11
        Lad:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p115e8.C4208e.m11675v(java.util.List, java.lang.String, java.lang.String, su.c):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    /* JADX WARN: Code duplicated, block: B:20:0x006e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0087 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x008c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v10, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0085 -> B:24:0x0088). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    /* JADX INFO: renamed from: w */
    public java.io.Serializable m11676w(java.util.List r8, java.lang.String r9, su.AbstractC9529c r10) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r10 instanceof p292lp.C6821p0
            if (r0 == 0) goto L13
            r0 = r10
            lp.p0 r0 = (p292lp.C6821p0) r0
            int r1 = r0.f29697M
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f29697M = r1
            goto L18
        L13:
            lp.p0 r0 = new lp.p0
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f29695H
            ru.a r1 = ru.EnumC9174a.COROUTINE_SUSPENDED
            int r2 = r0.f29697M
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.util.Iterator r7 = r0.f29700s
            java.lang.String r8 = r0.f29699f
            e8.e r9 = r0.f29698e
            p522w9.AbstractC11267qe.m20542b(r10)
            r6 = r9
            r9 = r8
            r8 = r6
            goto L88
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            p522w9.AbstractC11267qe.m20542b(r10)
            java.util.Iterator r8 = r8.iterator()
            r6 = r8
            r8 = r7
            r7 = r6
        L42:
            boolean r10 = r7.hasNext()
            r2 = 0
            if (r10 == 0) goto L8d
            java.lang.Object r10 = r7.next()
            java.lang.String r10 = (java.lang.String) r10
            r0.f29698e = r8
            r0.f29699f = r9
            r0.f29700s = r7
            r0.f29697M = r3
            r8.getClass()
            java.lang.String r4 = "baseUrl"
            kotlin.jvm.internal.AbstractC6405j.m14278f(r10, r4)
            java.lang.String r4 = "fileName"
            kotlin.jvm.internal.AbstractC6405j.m14278f(r9, r4)
            r4 = 0
            java.lang.String r5 = "/"
            boolean r4 = p566xx.AbstractC12172v.m21686g(r10, r5, r4)
            if (r4 == 0) goto L6e
            goto L72
        L6e:
            java.lang.String r10 = r10.concat(r5)
        L72:
            java.lang.String r4 = "metadata/"
            java.lang.String r10 = p474u9.AbstractC10177l0.m19442h(r10, r4, r9)
            jy.f r4 = p021ay.AbstractC0899k0.f3948a
            jy.e r4 = p252jy.ExecutorC6236e.f27668c
            androidx.lifecycle.r r5 = new androidx.lifecycle.r
            r5.<init>(r10, r8, r2)
            java.lang.Object r10 = p021ay.AbstractC0878d0.m2355M(r4, r5, r0)
            if (r10 != r1) goto L88
            return r1
        L88:
            byte[] r10 = (byte[]) r10
            if (r10 == 0) goto L42
            return r10
        L8d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p115e8.C4208e.m11676w(java.util.List, java.lang.String, su.c):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: x */
    public Object m11677x(long j11, AbstractC9529c abstractC9529c) {
        C3403z c3403z;
        if (abstractC9529c instanceof C3403z) {
            c3403z = (C3403z) abstractC9529c;
            int i11 = c3403z.f19075H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3403z.f19075H = i11 - Integer.MIN_VALUE;
            } else {
                c3403z = new C3403z(this, abstractC9529c);
            }
        } else {
            c3403z = new C3403z(this, abstractC9529c);
        }
        Object objDeleteById = c3403z.f19077f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3403z.f19075H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objDeleteById);
            OTTDao oTTDao = (OTTDao) this.f21324b;
            c3403z.f19076e = j11;
            c3403z.f19075H = 1;
            objDeleteById = oTTDao.deleteById(j11, c3403z);
            if (objDeleteById == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = c3403z.f19076e;
            AbstractC11267qe.m20542b(objDeleteById);
        }
        AbstractC4012c.m11451c("OTTLocalDataSource", "deleteById - id: " + j11 + ", count: " + ((Number) objDeleteById).intValue());
        return objDeleteById;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: y */
    public Object m11678y(OTTModel oTTModel, AbstractC9529c abstractC9529c) {
        C3303d0 c3303d0;
        if (abstractC9529c instanceof C3303d0) {
            c3303d0 = (C3303d0) abstractC9529c;
            int i11 = c3303d0.f18836s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3303d0.f18836s = i11 - Integer.MIN_VALUE;
            } else {
                c3303d0 = new C3303d0(this, abstractC9529c);
            }
        } else {
            c3303d0 = new C3303d0(this, abstractC9529c);
        }
        Object objInsert = c3303d0.f18834e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3303d0.f18836s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objInsert);
            OTTDao oTTDao = (OTTDao) this.f21324b;
            c3303d0.f18836s = 1;
            objInsert = oTTDao.insert(oTTModel, c3303d0);
            if (objInsert == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objInsert);
        }
        AbstractC4012c.m11451c("OTTLocalDataSource", "insert - long: " + ((Number) objInsert).longValue());
        return objInsert;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: z */
    public Object m11679z(AbstractC9529c abstractC9529c) {
        C3402y c3402y;
        if (abstractC9529c instanceof C3402y) {
            c3402y = (C3402y) abstractC9529c;
            int i11 = c3402y.f19074s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3402y.f19074s = i11 - Integer.MIN_VALUE;
            } else {
                c3402y = new C3402y(this, abstractC9529c);
            }
        } else {
            c3402y = new C3402y(this, abstractC9529c);
        }
        Object objDeleteAll = c3402y.f19072e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3402y.f19074s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objDeleteAll);
            OTTDao oTTDao = (OTTDao) this.f21324b;
            c3402y.f19074s = 1;
            objDeleteAll = oTTDao.deleteAll(c3402y);
            if (objDeleteAll == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objDeleteAll);
        }
        AbstractC4012c.m11451c("OTTLocalDataSource", "deleteAll - count: " + ((Number) objDeleteAll).intValue());
        return objDeleteAll;
    }

    public /* synthetic */ C4208e(int i11, Object obj) {
        this.f21323a = i11;
        this.f21324b = obj;
    }

    public /* synthetic */ C4208e(int i11, Object obj, Object obj2) {
        this.f21323a = i11;
        this.f21324b = obj;
    }

    public /* synthetic */ C4208e(int i11, boolean z9) {
        this.f21323a = i11;
    }

    public C4208e(C4543i c4543i) {
        this.f21323a = 9;
        int i11 = c4543i.f22290b;
        this.f21324b = new C0076d[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            ((C0076d[]) this.f21324b)[i12] = new C0076d(c4543i);
        }
    }

    public C4208e(C5272a c5272a) {
        this.f21323a = 13;
        int i11 = c5272a.f24472f;
        int i12 = c5272a.f24473g;
        this.f21324b = new C4206c[i11];
        for (int i13 = 0; i13 < i11; i13++) {
            ((C4206c[]) this.f21324b)[i13] = new C4206c(c5272a, i12);
        }
    }

    public /* synthetic */ C4208e(C6337j c6337j, BinderC6330c binderC6330c) {
        this.f21323a = 22;
        this.f21324b = binderC6330c;
    }

    public C4208e(OTTDao ottDao) {
        this.f21323a = 5;
        AbstractC6405j.m14278f(ottDao, "ottDao");
        this.f21324b = ottDao;
    }

    public C4208e(C4679l c4679l, byte[] bArr) {
        this.f21323a = 23;
        C8822e c8822e = (C8822e) c4679l.f22897b;
        byte[] enc = (byte[]) c4679l.f22898c;
        int length = bArr.length;
        AbstractC6405j.m14278f(enc, "enc");
        Charset charset = StandardCharsets.UTF_8;
        byte[] bArrM18067a = ((C8820c) c8822e.f3520c).m18067a(length, "sec", (byte[]) c8822e.f3521d, (byte[]) c8822e.f3522e, AbstractC8471a.m17564y(charset, "UTF_8", "application/arcane-ohttp", charset, "getBytes(...)"));
        byte[] bArr2 = new byte[enc.length + length];
        System.arraycopy(enc, 0, bArr2, 0, enc.length);
        System.arraycopy(bArr, 0, bArr2, enc.length, length);
        byte[] bArrM17599b = ((C8820c) c8822e.f3520c).f36780a.m17599b(bArr2, bArrM18067a);
        byte[] bytes = "key".getBytes(charset);
        AbstractC6405j.m14277e(bytes, "getBytes(...)");
        byte[] bArrM2229O = c8822e.m2229O(16, bArrM17599b, bytes);
        byte[] bytes2 = "nonce".getBytes(charset);
        AbstractC6405j.m14277e(bytes2, "getBytes(...)");
        this.f21324b = new C8818a(bArrM2229O, c8822e.m2229O(16, bArrM17599b, bytes2));
    }

    public C4208e(Bitmap bitmap) {
        this.f21323a = 29;
        AbstractC11135jf.m20433b(bitmap, "Cannot load null bitmap.");
        AbstractC11135jf.m20432a("Only supports loading ARGB_8888 bitmaps.", bitmap.getConfig().equals(Bitmap.Config.ARGB_8888));
        this.f21324b = bitmap;
    }
}
