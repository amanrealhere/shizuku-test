package p115e8;

import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.C0436e0;
import androidx.room.C0643g1;
import androidx.room.C0684x;
import b50.AbstractC1064d;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.sec.spac.core.data.local.C3399v;
import com.sec.spac.core.data.local.C3400w;
import com.sec.spac.core.data.local.C3401x;
import com.sec.spac.core.data.local.p075db.dao.LTTDao;
import com.sec.spac.core.data.local.p075db.model.LTTModel;
import com.sec.spac.shaded.google.protobuf.AbstractC3426a;
import com.sec.spac.shaded.google.protobuf.AbstractC3487p0;
import com.sec.spac.shaded.google.protobuf.AbstractC3490q;
import com.sec.spac.shaded.google.protobuf.InterfaceC3480n1;
import d20.InterfaceC3822b;
import f30.C4561e;
import h10.AbstractC5273b;
import h10.C5272a;
import i10.AbstractC5603e;
import i10.C5600b;
import iq.C5825a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.cert.CertificateFactory;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.SecretKeyFactory;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import l00.C6489h0;
import lc.AbstractC6716o;
import lc.C6696b0;
import lc.C6703f;
import lc.C6713l;
import lc.C6723v;
import p004a3.C0076d;
import p008a7.C0157t;
import p042c2.AbstractC1426f;
import p083d4.AbstractC3898n0;
import p099dq.AbstractC4012c;
import p111e4.InterfaceC4189o;
import p129ew.C4328o;
import p131ey.AbstractC4374e1;
import p131ey.C4410q1;
import p191hb.C5370b;
import p191hb.C5377i;
import p191hb.C5378j;
import p191hb.InterfaceC5372d;
import p206i0.C5560i;
import p278l5.InterfaceC6608q;
import p295lx.AbstractC7022x;
import p299m1.C7064p;
import p329nx.C7685c;
import p342oc.AbstractC7853a;
import p342oc.C7860h;
import p342oc.C7869q;
import p342oc.C7872t;
import p342oc.C7873u;
import p382q0.AbstractC8366a1;
import p382q0.AbstractC8416m0;
import p382q0.C8371b1;
import p382q0.C8424o0;
import p382q0.C8464y0;
import p432rv.EnumC9187c;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9225t;
import p432rv.InterfaceC9227u;
import p488uv.C10462u;
import p489uw.C10473f;
import p491v.InterfaceC10494a1;
import p492v0.C10629d;
import p522w9.AbstractC11267qe;
import q00.AbstractC8471a;
import q00.C8473c;
import r00.C8822e;
import r50.C8864h;
import r50.C8879o0;
import r50.InterfaceC8856d;
import r50.InterfaceC8862g;
import ru.EnumC9174a;
import su.AbstractC9529c;
import sv.InterfaceC9542h;
import tm.C9809a;

/* JADX INFO: renamed from: e8.c */
/* JADX INFO: loaded from: classes.dex */
public class C4206c implements InterfaceC3822b, ReadWriteProperty, InterfaceC4189o, InterfaceC10494a1, InterfaceC6608q, InterfaceC9225t, InterfaceC8862g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21319a;

    /* JADX INFO: renamed from: b */
    public Object f21320b;

    public /* synthetic */ C4206c(char c11, int i11) {
        this.f21319a = i11;
    }

    /* JADX INFO: renamed from: J */
    public static int[] m11594J(int i11, int i12, byte[] bArr) {
        int[] iArr = new int[i12];
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < i12; i15++) {
            while (i14 < i11) {
                bigIntegerAdd = bigIntegerAdd.shiftLeft(8).add(BigInteger.valueOf(bArr[i13] & 255));
                i13++;
                i14 += 8;
            }
            i14 -= i11;
            iArr[i15] = bigIntegerAdd.shiftRight(i14).mod(BigInteger.valueOf(2L).pow(i11)).intValue();
        }
        return iArr;
    }

    /* JADX INFO: renamed from: O */
    public static String m11595O(String str, EnumC4205b enumC4205b, boolean z9) {
        String str2 = z9 ? ".temp" + enumC4205b.extension : enumC4205b.extension;
        String strReplaceAll = str.replaceAll("\\W+", "");
        int length = 242 - str2.length();
        if (strReplaceAll.length() > length) {
            try {
                byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(strReplaceAll.getBytes());
                StringBuilder sb2 = new StringBuilder();
                for (byte b9 : bArrDigest) {
                    sb2.append(String.format("%02x", Byte.valueOf(b9)));
                }
                strReplaceAll = sb2.toString();
            } catch (NoSuchAlgorithmException unused) {
                strReplaceAll = strReplaceAll.substring(0, length);
            }
        }
        return AbstractC2834b.m8493j("lottie_cache_", strReplaceAll, str2);
    }

    @Override // d20.InterfaceC3822b
    /* JADX INFO: renamed from: A */
    public KeyFactory mo11170A(String str) {
        return KeyFactory.getInstance(str, (Provider) this.f21320b);
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: B */
    public InterfaceC9225t mo11596B() {
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: C */
    public Object m11597C(LTTModel lTTModel, AbstractC9529c abstractC9529c) {
        C3401x c3401x;
        if (abstractC9529c instanceof C3401x) {
            c3401x = (C3401x) abstractC9529c;
            int i11 = c3401x.f19071s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3401x.f19071s = i11 - Integer.MIN_VALUE;
            } else {
                c3401x = new C3401x(this, abstractC9529c);
            }
        } else {
            c3401x = new C3401x(this, abstractC9529c);
        }
        Object objInsert = c3401x.f19069e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3401x.f19071s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objInsert);
            LTTDao lTTDao = (LTTDao) this.f21320b;
            c3401x.f19071s = 1;
            objInsert = lTTDao.insert(lTTModel, c3401x);
            if (objInsert == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objInsert);
        }
        AbstractC4012c.m11451c("LTTLocalDataSource", "insert - long: " + ((Number) objInsert).longValue());
        return objInsert;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: D */
    public Object m11598D(AbstractC9529c abstractC9529c) {
        C3399v c3399v;
        if (abstractC9529c instanceof C3399v) {
            c3399v = (C3399v) abstractC9529c;
            int i11 = c3399v.f19065s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3399v.f19065s = i11 - Integer.MIN_VALUE;
            } else {
                c3399v = new C3399v(this, abstractC9529c);
            }
        } else {
            c3399v = new C3399v(this, abstractC9529c);
        }
        Object objDeleteAll = c3399v.f19063e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3399v.f19065s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objDeleteAll);
            LTTDao lTTDao = (LTTDao) this.f21320b;
            c3399v.f19065s = 1;
            objDeleteAll = lTTDao.deleteAll(c3399v);
            if (objDeleteAll == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objDeleteAll);
        }
        AbstractC4012c.m11451c("LTTLocalDataSource", "deleteAll - count: " + ((Number) objDeleteAll).intValue());
        return objDeleteAll;
    }

    /* JADX INFO: renamed from: E */
    public void m11599E(C4206c c4206c) {
        int i11 = 0;
        while (true) {
            C0076d[] c0076dArr = (C0076d[]) this.f21320b;
            if (i11 >= c0076dArr.length) {
                return;
            }
            C0076d c0076d = c0076dArr[i11];
            C0076d c0076d2 = ((C0076d[]) c4206c.f21320b)[i11];
            int[] iArr = (int[]) c0076d.f178b;
            int[] iArr2 = (int[]) c0076d2.f178b;
            for (int i12 = 0; i12 < 256; i12++) {
                iArr[i12] = iArr[i12] + iArr2[i12];
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: F */
    public InterfaceC5372d m11600F(InterfaceC5372d interfaceC5372d) {
        return interfaceC5372d instanceof C5378j ? interfaceC5372d : new C5370b(-((C5377i) this.f21320b).m12877e(), interfaceC5372d);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: G */
    public Object m11601G(AbstractC9529c abstractC9529c) {
        C3400w c3400w;
        if (abstractC9529c instanceof C3400w) {
            c3400w = (C3400w) abstractC9529c;
            int i11 = c3400w.f19068s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3400w.f19068s = i11 - Integer.MIN_VALUE;
            } else {
                c3400w = new C3400w(this, abstractC9529c);
            }
        } else {
            c3400w = new C3400w(this, abstractC9529c);
        }
        Object first = c3400w.f19066e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3400w.f19068s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(first);
            LTTDao lTTDao = (LTTDao) this.f21320b;
            c3400w.f19068s = 1;
            first = lTTDao.getFirst(c3400w);
            if (first == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(first);
        }
        AbstractC4012c.m11451c("LTTLocalDataSource", "getFirst");
        return first;
    }

    @Override // r50.InterfaceC8862g
    /* JADX INFO: renamed from: H */
    public void mo11602H(InterfaceC8856d interfaceC8856d, Throwable th2) {
        ((C8864h) this.f21320b).completeExceptionally(th2);
    }

    @Override // r50.InterfaceC8862g
    /* JADX INFO: renamed from: I */
    public void mo11603I(InterfaceC8856d interfaceC8856d, C8879o0 c8879o0) {
        C8864h c8864h = (C8864h) this.f21320b;
        if (c8879o0.f37021a.m16616d()) {
            c8864h.complete(c8879o0.f37022b);
        } else {
            c8864h.completeExceptionally(new C0436e0(c8879o0));
        }
    }

    /* JADX INFO: renamed from: K */
    public boolean m11604K(int i11) {
        int i12 = 0;
        while (true) {
            C0076d[] c0076dArr = (C0076d[]) this.f21320b;
            if (i12 >= c0076dArr.length) {
                return false;
            }
            C0076d c0076d = c0076dArr[i12];
            if (i11 > 1047552) {
                c0076d.getClass();
                return true;
            }
            int[] iArr = (int[]) c0076d.f178b;
            for (int i13 = 0; i13 < 256; i13++) {
                int i14 = iArr[i13];
                if (i14 - ((i14 >> 31) & (i14 * 2)) >= i11) {
                    return true;
                }
            }
            i12++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: L */
    public EnumC9174a m11605L(C0643g1 c0643g1, AbstractC9529c abstractC9529c) {
        C0684x c0684x;
        if (abstractC9529c instanceof C0684x) {
            c0684x = (C0684x) abstractC9529c;
            int i11 = c0684x.f3320s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0684x.f3320s = i11 - Integer.MIN_VALUE;
            } else {
                c0684x = new C0684x(this, abstractC9529c);
            }
        } else {
            c0684x = new C0684x(this, abstractC9529c);
        }
        Object obj = c0684x.f3318e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c0684x.f3320s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            C4410q1 c4410q1 = (C4410q1) this.f21320b;
            c0684x.f3320s = 1;
            if (c4410q1.mo2086c(c0643g1, c0684x) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        throw new C0436e0(6);
    }

    /* JADX INFO: renamed from: M */
    public void m11606M() {
        int i11 = 0;
        while (true) {
            C0076d[] c0076dArr = (C0076d[]) this.f21320b;
            if (i11 >= c0076dArr.length) {
                return;
            }
            int[] iArr = (int[]) c0076dArr[i11].f178b;
            for (int i12 = 0; i12 < 256; i12++) {
                int i13 = iArr[i12];
                iArr[i12] = i13 + ((i13 >> 31) & 8380417);
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: N */
    public void m11607N(C4206c c4206c) {
        int i11 = 0;
        while (true) {
            C0076d[] c0076dArr = (C0076d[]) this.f21320b;
            if (i11 >= c0076dArr.length) {
                return;
            }
            System.arraycopy((int[]) c0076dArr[i11].f178b, 0, (int[]) ((C0076d[]) c4206c.f21320b)[i11].f178b, 0, 256);
            i11++;
        }
    }

    /* JADX INFO: renamed from: P */
    public File m11608P(String str) {
        File file = new File(m11614V(), m11595O(str, EnumC4205b.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(m11614V(), m11595O(str, EnumC4205b.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        File file3 = new File(m11614V(), m11595O(str, EnumC4205b.GZIP, false));
        if (file3.exists()) {
            return file3;
        }
        return null;
    }

    /* JADX INFO: renamed from: Q */
    public int m11609Q(AbstractC7853a abstractC7853a) {
        AbstractC6716o abstractC6716o;
        C6703f c6703f = (C6703f) this.f21320b;
        if (abstractC7853a instanceof C7872t) {
            C6696b0 c6696b0 = c6703f.f29277e;
            c6696b0.m14843f();
            abstractC6716o = (AbstractC6716o) ((TreeMap) c6696b0.f29249g).get((C7872t) abstractC7853a);
            if (abstractC6716o == null) {
                throw new IllegalArgumentException("not found");
            }
        } else if (abstractC7853a instanceof C7873u) {
            C6696b0 c6696b1 = c6703f.f29278f;
            c6696b1.m14843f();
            abstractC6716o = (AbstractC6716o) ((TreeMap) c6696b1.f29249g).get(((C7873u) abstractC7853a).f32748a);
            if (abstractC6716o == null) {
                throw new IllegalArgumentException("not found: " + abstractC7853a);
            }
        } else if (abstractC7853a instanceof C7869q) {
            C6723v c6723v = c6703f.f29281i;
            c6723v.m14843f();
            abstractC6716o = (AbstractC6716o) c6723v.f29305f.get((C7869q) abstractC7853a);
            if (abstractC6716o == null) {
                throw new IllegalArgumentException("not found");
            }
        } else if (abstractC7853a instanceof C7860h) {
            C6713l c6713l = c6703f.f29280h;
            c6713l.m14843f();
            abstractC6716o = (AbstractC6716o) c6713l.f29297f.get((C7860h) abstractC7853a);
            if (abstractC6716o == null) {
                throw new IllegalArgumentException("not found");
            }
        } else {
            c6703f.getClass();
            abstractC6716o = null;
        }
        if (abstractC6716o == null) {
            return -1;
        }
        return abstractC6716o.m14857e();
    }

    /* JADX INFO: renamed from: R */
    public void m11610R(Set tableIds) {
        Object value;
        int[] iArr;
        AbstractC6405j.m14278f(tableIds, "tableIds");
        if (tableIds.isEmpty()) {
            return;
        }
        C4410q1 c4410q1 = (C4410q1) this.f21320b;
        do {
            value = c4410q1.getValue();
            int[] iArr2 = (int[]) value;
            int length = iArr2.length;
            iArr = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                iArr[i11] = tableIds.contains(Integer.valueOf(i11)) ? iArr2[i11] + 1 : iArr2[i11];
            }
        } while (!c4410q1.m11856l(value, iArr));
    }

    /* JADX INFO: renamed from: S */
    public void m11611S() {
        int i11;
        int i12 = 0;
        while (true) {
            C0076d[] c0076dArr = (C0076d[]) this.f21320b;
            if (i12 >= c0076dArr.length) {
                return;
            }
            int[] iArr = (int[]) c0076dArr[i12].f178b;
            int i13 = 256;
            for (int i14 = 1; i14 < 256; i14 <<= 1) {
                for (int i15 = 0; i15 < 256; i15 = i11 + i14) {
                    i13--;
                    int i16 = AbstractC5273b.f24485a[i13] * (-1);
                    i11 = i15;
                    while (i11 < i15 + i14) {
                        int i17 = iArr[i11];
                        int i18 = i11 + i14;
                        iArr[i11] = iArr[i18] + i17;
                        int i19 = i17 - iArr[i18];
                        iArr[i18] = i19;
                        iArr[i18] = AbstractC5273b.m12751b(((long) i16) * ((long) i19));
                        i11++;
                    }
                }
            }
            for (int i21 = 0; i21 < 256; i21++) {
                iArr[i21] = AbstractC5273b.m12751b(((long) iArr[i21]) * 41978);
            }
            i12++;
        }
    }

    /* JADX INFO: renamed from: T */
    public long m11612T() {
        C8424o0 c8424o0 = (C8424o0) this.f21320b;
        long j11 = ((C8371b1) c8424o0.f35742k2.f34114a).f35459c;
        if (j11 != 16) {
            return j11;
        }
        C8464y0 c8464y0 = (C8464y0) AbstractC1426f.m3124i(c8424o0, AbstractC8366a1.f35422b);
        if (c8464y0 != null) {
            long j12 = c8464y0.f35914a;
            if (j12 != 16) {
                return j12;
            }
        }
        return ((C7064p) AbstractC1426f.m3124i(c8424o0, AbstractC8416m0.f35693a)).f30212a;
    }

    /* JADX INFO: renamed from: U */
    public void m11613U(C5272a c5272a, byte[] bArr, int i11) {
        int i12 = 0;
        while (true) {
            C0076d[] c0076dArr = (C0076d[]) this.f21320b;
            if (i12 >= c0076dArr.length) {
                return;
            }
            C0076d c0076d = c0076dArr[i12];
            int i13 = (c5272a.f24470d * i12) + i11;
            int[] iArr = (int[]) c0076d.f178b;
            int i14 = ((C5272a) c0076d.f179c).f24478l;
            if (i14 == 95232) {
                for (int i15 = 0; i15 < 64; i15++) {
                    int i16 = (i15 * 3) + i13;
                    int i17 = i15 * 4;
                    byte b9 = (byte) iArr[i17];
                    int i18 = iArr[i17 + 1];
                    bArr[i16] = (byte) (b9 | (i18 << 6));
                    int i19 = iArr[i17 + 2];
                    bArr[i16 + 1] = (byte) (((byte) (i18 >> 2)) | (i19 << 4));
                    bArr[i16 + 2] = (byte) ((iArr[i17 + 3] << 2) | ((byte) (i19 >> 4)));
                }
            } else if (i14 == 261888) {
                for (int i21 = 0; i21 < 128; i21++) {
                    int i22 = i21 * 2;
                    bArr[i13 + i21] = (byte) ((iArr[i22 + 1] << 4) | iArr[i22]);
                }
            }
            i12++;
        }
    }

    /* JADX INFO: renamed from: V */
    public File m11614V() {
        File file = new File(((C0157t) this.f21320b).f455b.getCacheDir(), "lottie_network_cache");
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: W */
    public byte[] m11615W(C5600b[] c5600bArr, byte[] bArr, byte[] bArr2, C9809a c9809a) {
        byte[] bArr3 = (byte[]) c9809a.f40245b;
        char c11 = 2;
        byte[][] bArr4 = new byte[2][];
        AbstractC5603e abstractC5603e = (AbstractC5603e) this.f21320b;
        int i11 = abstractC5603e.f25573h;
        byte[][] bArr5 = new byte[i11][];
        int i12 = abstractC5603e.f25572g;
        int[] iArrM11594J = m11594J(i12, i11, bArr);
        int i13 = 0;
        while (i13 < i11) {
            int i14 = iArrM11594J[i13];
            byte[] bArr6 = c5600bArr[i13].f25553a;
            c9809a.m19040G(0);
            c9809a.m19041H((i13 << i12) + i14);
            bArr4[0] = abstractC5603e.mo13111a(c9809a, bArr2, bArr6);
            byte[][] bArr7 = c5600bArr[i13].f25554b;
            c9809a.m19041H((i13 << i12) + i14);
            int i15 = 0;
            while (i15 < i12) {
                int i16 = i15 + 1;
                c9809a.m19040G(i16);
                char c12 = c11;
                if ((i14 & (1 << i15)) == 0) {
                    c9809a.m19041H(AbstractC1064d.m2643d(28, bArr3) / 2);
                    bArr4[1] = abstractC5603e.mo13112b(bArr2, c9809a, bArr4[0], bArr7[i15]);
                } else {
                    c9809a.m19041H((AbstractC1064d.m2643d(28, bArr3) - 1) / 2);
                    bArr4[1] = abstractC5603e.mo13112b(bArr2, c9809a, bArr7[i15], bArr4[0]);
                }
                bArr4[0] = bArr4[1];
                i15 = i16;
                c11 = c12;
            }
            bArr5[i13] = bArr4[0];
            i13++;
            c11 = c11;
        }
        C9809a c9809a2 = new C9809a(c9809a);
        c9809a2.m19042I(4);
        c9809a2.m19037D(c9809a.m19047z());
        return abstractC5603e.mo13116f(c9809a2, bArr2, AbstractC1064d.m2655p(bArr5));
    }

    /* JADX INFO: renamed from: X */
    public void m11616X(C0076d c0076d, C4206c c4206c) {
        int i11 = 0;
        while (true) {
            C0076d[] c0076dArr = (C0076d[]) this.f21320b;
            if (i11 >= c0076dArr.length) {
                return;
            }
            C0076d c0076d2 = c0076dArr[i11];
            C0076d c0076d3 = ((C0076d[]) c4206c.f21320b)[i11];
            int[] iArr = (int[]) c0076d2.f178b;
            int[] iArr2 = (int[]) c0076d.f178b;
            int[] iArr3 = (int[]) c0076d3.f178b;
            for (int i12 = 0; i12 < 256; i12++) {
                iArr[i12] = AbstractC5273b.m12751b(((long) iArr2[i12]) * ((long) iArr3[i12]));
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m11617Y() {
        int i11 = 0;
        while (true) {
            C0076d[] c0076dArr = (C0076d[]) this.f21320b;
            if (i11 >= c0076dArr.length) {
                return;
            }
            c0076dArr[i11].m198A();
            i11++;
        }
    }

    /* JADX INFO: renamed from: Z */
    public void m11618Z(C4206c c4206c) {
        int i11 = 0;
        while (true) {
            C0076d[] c0076dArr = (C0076d[]) this.f21320b;
            if (i11 >= c0076dArr.length) {
                return;
            }
            C0076d c0076d = c0076dArr[i11];
            C0076d c0076d2 = ((C0076d[]) c4206c.f21320b)[i11];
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

    @Override // d20.InterfaceC3822b
    /* JADX INFO: renamed from: a */
    public Signature mo11171a(String str) {
        return Signature.getInstance(str, (Provider) this.f21320b);
    }

    /* JADX INFO: renamed from: a0 */
    public void m11619a0() {
        int i11 = 0;
        while (true) {
            C0076d[] c0076dArr = (C0076d[]) this.f21320b;
            if (i11 >= c0076dArr.length) {
                return;
            }
            int[] iArr = (int[]) c0076dArr[i11].f178b;
            for (int i12 = 0; i12 < 256; i12++) {
                int i13 = iArr[i12];
                iArr[i12] = i13 - (((OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE + i13) >> 23) * 8380417);
            }
            i11++;
        }
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: b */
    public InterfaceC9225t mo11620b(EnumC9187c kind) {
        AbstractC6405j.m14278f(kind, "kind");
        return this;
    }

    /* JADX INFO: renamed from: b0 */
    public void m11621b0(C4206c c4206c) {
        int i11 = 0;
        while (true) {
            C0076d[] c0076dArr = (C0076d[]) this.f21320b;
            if (i11 >= c0076dArr.length) {
                return;
            }
            C0076d c0076d = c0076dArr[i11];
            C0076d c0076d2 = ((C0076d[]) c4206c.f21320b)[i11];
            int[] iArr = (int[]) c0076d.f178b;
            int[] iArr2 = (int[]) c0076d2.f178b;
            for (int i12 = 0; i12 < 256; i12++) {
                iArr[i12] = iArr[i12] - iArr2[i12];
            }
            i11++;
        }
    }

    @Override // p432rv.InterfaceC9225t
    public InterfaceC9227u build() {
        return (C7685c) this.f21320b;
    }

    @Override // kotlin.properties.ReadWriteProperty
    /* JADX INFO: renamed from: c */
    public void mo11622c(Object obj, KProperty property) {
        AbstractC6405j.m14278f(property, "property");
        this.f21320b = (Long) obj;
    }

    /* JADX INFO: renamed from: c0 */
    public void m11623c0(byte[] bArr, short s5) {
        int i11;
        int i12 = 0;
        while (true) {
            C0076d[] c0076dArr = (C0076d[]) this.f21320b;
            if (i12 >= c0076dArr.length) {
                return;
            }
            C0076d c0076d = c0076dArr[i12];
            short s6 = (short) (s5 + 1);
            C4561e c4561e = (C4561e) c0076d.f180d;
            int i13 = ((C5272a) c0076d.f179c).f24474h;
            if (i13 == 2) {
                c4561e.getClass();
                i11 = 1;
            } else {
                if (i13 != 4) {
                    throw new RuntimeException("Wrong Dilithium Eta!");
                }
                c4561e.getClass();
                i11 = 2;
            }
            c4561e.getClass();
            C6489h0 c6489h0 = c4561e.f22456b;
            int i14 = i11 * 136;
            byte[] bArr2 = new byte[i14];
            c6489h0.reset();
            c6489h0.m14448k(0, bArr.length, bArr);
            c6489h0.m14448k(0, 2, new byte[]{(byte) s5, (byte) (s5 >> 8)});
            c6489h0.mo14405r(0, i14, bArr2);
            for (int iM193D = C0076d.m193D(c0076d, 0, 256, bArr2, i14, i13); iM193D < 256; iM193D += C0076d.m193D(c0076d, iM193D, 256 - iM193D, bArr2, 136, i13)) {
                c6489h0.mo14405r(0, 136, bArr2);
            }
            i12++;
            s5 = s6;
        }
    }

    @Override // d20.InterfaceC3822b
    /* JADX INFO: renamed from: d */
    public MessageDigest mo11172d(String str) {
        return MessageDigest.getInstance(str, (Provider) this.f21320b);
    }

    /* JADX INFO: renamed from: d0 */
    public void m11624d0(int i11, Object obj, InterfaceC3480n1 interfaceC3480n1) {
        AbstractC3426a abstractC3426a = (AbstractC3426a) obj;
        AbstractC3490q abstractC3490q = (AbstractC3490q) this.f21320b;
        abstractC3490q.mo10678x(i11, 2);
        abstractC3490q.mo10680z(abstractC3426a.mo10432b(interfaceC3480n1));
        interfaceC3480n1.mo10498g(abstractC3426a, this);
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: e */
    public InterfaceC9225t mo11625e(List list) {
        return this;
    }

    /* JADX INFO: renamed from: e0 */
    public File m11626e0(String str, InputStream inputStream, EnumC4205b enumC4205b) throws IOException {
        File file = new File(m11614V(), m11595O(str, enumC4205b, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[SpenSettingSelectionInfo.FIND_TYPE_FORMULA];
                while (true) {
                    int i11 = inputStream.read(bArr);
                    if (i11 == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        inputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i11);
                }
            } catch (Throwable th2) {
                fileOutputStream.close();
                throw th2;
            }
        } catch (Throwable th3) {
            inputStream.close();
            throw th3;
        }
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: f */
    public InterfaceC9225t mo11627f(InterfaceC9542h additionalAnnotations) {
        AbstractC6405j.m14278f(additionalAnnotations, "additionalAnnotations");
        return this;
    }

    @Override // p128ev.InterfaceC4306a
    /* JADX INFO: renamed from: g */
    public Object mo11628g(Object obj, KProperty property) {
        AbstractC6405j.m14278f(property, "property");
        Long l11 = (Long) this.f21320b;
        if (l11 != null) {
            return l11;
        }
        throw new IllegalStateException("Property " + property.getName() + " should be initialized before get.");
    }

    @Override // p111e4.InterfaceC4189o
    /* JADX INFO: renamed from: h */
    public boolean mo312h(View view) {
        SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.f21320b;
        if (!swipeDismissBehavior.mo3679t()) {
            return false;
        }
        boolean z9 = view.getLayoutDirection() == 1;
        int i11 = swipeDismissBehavior.f7024d;
        int width = (!(i11 == 0 && z9) && (i11 != 1 || z9)) ? view.getWidth() : -view.getWidth();
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        view.offsetLeftAndRight(width);
        view.setAlpha(0.0f);
        return true;
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: i */
    public InterfaceC9225t mo11629i() {
        return this;
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: j */
    public InterfaceC9225t mo11630j(C4328o visibility) {
        AbstractC6405j.m14278f(visibility, "visibility");
        return this;
    }

    @Override // d20.InterfaceC3822b
    /* JADX INFO: renamed from: k */
    public Cipher mo11173k(String str) {
        return Cipher.getInstance(str, (Provider) this.f21320b);
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: l */
    public InterfaceC9225t mo11631l(AbstractC7022x type) {
        AbstractC6405j.m14278f(type, "type");
        return this;
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: m */
    public InterfaceC9225t mo11632m() {
        return this;
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: n */
    public InterfaceC9225t mo11633n() {
        return this;
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: o */
    public InterfaceC9225t mo11634o() {
        return this;
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: p */
    public InterfaceC9225t mo11635p(C10462u c10462u) {
        return this;
    }

    @Override // d20.InterfaceC3822b
    /* JADX INFO: renamed from: q */
    public Mac mo11174q(String str) {
        return Mac.getInstance(str, (Provider) this.f21320b);
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: r */
    public InterfaceC9225t mo11636r(InterfaceC9209l owner) {
        AbstractC6405j.m14278f(owner, "owner");
        return this;
    }

    @Override // d20.InterfaceC3822b
    /* JADX INFO: renamed from: s */
    public SecureRandom mo11175s() {
        return SecureRandom.getInstance("DEFAULT", (Provider) this.f21320b);
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: t */
    public InterfaceC9225t mo11637t() {
        return this;
    }

    public String toString() {
        String str;
        switch (this.f21319a) {
            case 7:
                StringBuilder sb2 = new StringBuilder("NotNullProperty(");
                if (((Long) this.f21320b) != null) {
                    str = "value=" + ((Long) this.f21320b);
                } else {
                    str = "value not initialized yet";
                }
                return AbstractC8471a.m17550k(sb2, str, ')');
            default:
                return super.toString();
        }
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: u */
    public InterfaceC9225t mo11638u() {
        return this;
    }

    @Override // d20.InterfaceC3822b
    /* JADX INFO: renamed from: v */
    public CertificateFactory mo11176v(String str) {
        return CertificateFactory.getInstance(str, (Provider) this.f21320b);
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: w */
    public InterfaceC9225t mo11639w(EnumC9237z enumC9237z) {
        return this;
    }

    @Override // d20.InterfaceC3822b
    /* JADX INFO: renamed from: x */
    public AlgorithmParameters mo11177x(String str) {
        return AlgorithmParameters.getInstance(str, (Provider) this.f21320b);
    }

    @Override // d20.InterfaceC3822b
    /* JADX INFO: renamed from: y */
    public SecretKeyFactory mo11178y(String str) {
        return SecretKeyFactory.getInstance(str, (Provider) this.f21320b);
    }

    @Override // p432rv.InterfaceC9225t
    /* JADX INFO: renamed from: z */
    public InterfaceC9225t mo11640z(C10473f name) {
        AbstractC6405j.m14278f(name, "name");
        return this;
    }

    public /* synthetic */ C4206c(int i11, Object obj) {
        this.f21319a = i11;
        this.f21320b = obj;
    }

    public C4206c(C5272a c5272a, int i11) {
        this.f21319a = 10;
        this.f21320b = new C0076d[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            ((C0076d[]) this.f21320b)[i12] = new C0076d(c5272a);
        }
    }

    public C4206c(LTTDao lttDao) {
        this.f21319a = 4;
        AbstractC6405j.m14278f(lttDao, "lttDao");
        this.f21320b = lttDao;
    }

    public C4206c(C8822e c8822e, C5825a c5825a) {
        this.f21319a = 12;
        this.f21320b = c8822e;
    }

    public C4206c(AbstractC3490q abstractC3490q) {
        this.f21319a = 5;
        byte[] bArr = AbstractC3487p0.f19263a;
        if (abstractC3490q != null) {
            this.f21320b = abstractC3490q;
            abstractC3490q.f19264a = this;
            return;
        }
        throw new NullPointerException("output");
    }

    public C4206c(boolean z9) {
        this.f21319a = 22;
        this.f21320b = new AtomicBoolean(z9);
    }

    public C4206c(EditText editText) {
        this.f21319a = 28;
        this.f21320b = new C8473c(editText);
    }

    public C4206c(byte b9, int i11) {
        this.f21319a = i11;
        switch (i11) {
            case 13:
                this.f21320b = new C10629d(new C5560i[16]);
                break;
            case 18:
                this.f21320b = new AtomicInteger(0);
                break;
            default:
                this.f21320b = null;
                break;
        }
    }

    public C4206c(int i11) {
        this.f21319a = 1;
        this.f21320b = AbstractC4374e1.m11836c(new int[i11]);
    }
}
