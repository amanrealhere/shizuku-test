package p042c2;

import android.os.Handler;
import b50.AbstractC1064d;
import b50.InterfaceC1065e;
import c10.C1347f1;
import com.samsung.android.app.bixby2.Constants;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.sdk.cover.ScoverState;
import h00.AbstractC5254o;
import h00.C5258q;
import h00.C5265x;
import h00.InterfaceC5226a;
import h00.InterfaceC5238g;
import h00.InterfaceC5263v;
import h00.InterfaceC5264w;
import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import p015ak.RunnableC0272g;
import p084d5.AbstractC3927a;
import p135f1.InterfaceC4517j;
import p139f5.C4605s0;
import p421rb.C8940a;
import p492v0.C10629d;
import p580yb.C12774g0;
import p600z.C12935e;

/* JADX INFO: renamed from: c2.d1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1422d1 implements InterfaceC5226a {

    /* JADX INFO: renamed from: a */
    public int f5701a;

    /* JADX INFO: renamed from: b */
    public boolean f5702b;

    /* JADX INFO: renamed from: c */
    public Object f5703c;

    /* JADX INFO: renamed from: d */
    public Object f5704d;

    /* JADX INFO: renamed from: e */
    public Object f5705e;

    /* JADX INFO: renamed from: f */
    public Object f5706f;

    public C1422d1(InterfaceC5226a interfaceC5226a, InterfaceC5263v interfaceC5263v, InterfaceC5263v interfaceC5263v2, byte[] bArr) {
        this.f5703c = interfaceC5226a;
        this.f5704d = interfaceC5263v2;
        this.f5701a = ((InterfaceC5264w) interfaceC5263v2).mo12732g() - 1;
        byte[] bArr2 = new byte[interfaceC5263v.mo11228i()];
        this.f5705e = bArr2;
        interfaceC5263v.reset();
        if (bArr != null) {
            interfaceC5263v.mo11227e(0, bArr.length, bArr);
        }
        interfaceC5263v.mo11225c(0, bArr2);
    }

    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: a */
    public void mo3107a(boolean z9, InterfaceC5238g interfaceC5238g) {
        SecureRandom secureRandom = null;
        SecureRandom secureRandomM12722b = interfaceC5238g instanceof C1347f1 ? ((C1347f1) interfaceC5238g).f5521a : null;
        if (z9) {
            if (secureRandomM12722b == null) {
                secureRandomM12722b = AbstractC5254o.m12722b();
            } else {
                ThreadLocal threadLocal = AbstractC5254o.f24432a;
            }
            secureRandom = secureRandomM12722b;
        }
        this.f5706f = secureRandom;
        this.f5702b = z9;
        ((InterfaceC5226a) this.f5703c).mo3107a(z9, interfaceC5238g);
    }

    /* JADX INFO: renamed from: b */
    public boolean m3108b(int i11, int i12) {
        C10629d c10629d = (C10629d) this.f5704d;
        int i13 = this.f5701a;
        InterfaceC4517j interfaceC4517j = (InterfaceC4517j) c10629d.f42455a[i11 + i13];
        InterfaceC4517j interfaceC4517j2 = (InterfaceC4517j) ((C10629d) this.f5705e).f42455a[i13 + i12];
        C1425e1 c1425e1 = AbstractC1428f1.f5722a;
        return AbstractC6405j.m14274b(interfaceC4517j, interfaceC4517j2) || interfaceC4517j.getClass() == interfaceC4517j2.getClass();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [h00.v, java.lang.Object] */
    /* JADX INFO: renamed from: c */
    public void m3109c(int i11, int i12, int i13, int i14, byte[] bArr, byte[] bArr2) {
        int i15;
        ?? r1 = this.f5704d;
        int iMo11228i = r1.mo11228i();
        byte[] bArr3 = new byte[iMo11228i];
        byte[] bArr4 = new byte[4];
        int i16 = i14 + i13;
        int i17 = i16 - iMo11228i;
        r1.mo11227e(i11, i12, bArr);
        if (i12 > this.f5701a) {
            InterfaceC1065e interfaceC1065e = (InterfaceC1065e) r1;
            InterfaceC1065e interfaceC1065eCopy = interfaceC1065e.copy();
            i15 = 0;
            while (i13 < i17) {
                AbstractC1064d.m2615C(i15, 0, bArr4);
                r1.mo11227e(0, 4, bArr4);
                r1.mo11225c(0, bArr3);
                interfaceC1065e.mo2666f(interfaceC1065eCopy);
                AbstractC1064d.m2640a0(bArr3, iMo11228i, 0, bArr2, i13);
                i13 += iMo11228i;
                i15++;
            }
        } else {
            int i18 = 0;
            while (i13 < i17) {
                AbstractC1064d.m2615C(i18, 0, bArr4);
                r1.mo11227e(0, 4, bArr4);
                r1.mo11225c(0, bArr3);
                r1.mo11227e(i11, i12, bArr);
                AbstractC1064d.m2640a0(bArr3, iMo11228i, 0, bArr2, i13);
                i13 += iMo11228i;
                i18++;
            }
            i15 = i18;
        }
        AbstractC1064d.m2615C(i15, 0, bArr4);
        r1.mo11227e(0, 4, bArr4);
        r1.mo11225c(0, bArr3);
        AbstractC1064d.m2640a0(bArr3, i16 - i13, 0, bArr2, i13);
    }

    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: d */
    public int mo3110d() {
        int iMo3110d = ((InterfaceC5226a) this.f5703c).mo3110d();
        return this.f5702b ? (iMo3110d - 1) - (((byte[]) this.f5705e).length * 2) : iMo3110d;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [h00.v, java.lang.Object] */
    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: e */
    public byte[] mo3111e(int i11, int i12, byte[] bArr) throws C5265x {
        InterfaceC5226a interfaceC5226a = (InterfaceC5226a) this.f5703c;
        ?? r5 = this.f5704d;
        byte[] bArr2 = (byte[]) this.f5705e;
        if (this.f5702b) {
            int iMo3110d = mo3110d();
            if (i12 > iMo3110d) {
                throw new C5258q("input data too long");
            }
            int length = (bArr2.length * 2) + iMo3110d + 1;
            byte[] bArr3 = new byte[length];
            int i13 = length - i12;
            System.arraycopy(bArr, i11, bArr3, i13, i12);
            bArr3[i13 - 1] = 1;
            System.arraycopy(bArr2, 0, bArr3, bArr2.length, bArr2.length);
            int length2 = bArr2.length;
            byte[] bArr4 = new byte[length2];
            ((SecureRandom) this.f5706f).nextBytes(bArr4);
            System.arraycopy(bArr4, 0, bArr3, 0, bArr2.length);
            r5.reset();
            m3109c(0, length2, bArr2.length, length - bArr2.length, bArr4, bArr3);
            m3109c(bArr2.length, length - bArr2.length, 0, bArr2.length, bArr3, bArr3);
            return interfaceC5226a.mo3111e(0, length, bArr3);
        }
        int iMo3112f = mo3112f();
        int iMo3112f2 = interfaceC5226a.mo3112f();
        byte[] bArr5 = new byte[iMo3112f2];
        byte[] bArrMo3111e = interfaceC5226a.mo3111e(i11, i12, bArr);
        int length3 = (iMo3112f | (iMo3112f2 - bArrMo3111e.length)) >> 31;
        int iMin = Math.min(iMo3112f2, bArrMo3111e.length);
        System.arraycopy(bArrMo3111e, 0, bArr5, iMo3112f2 - iMin, iMin);
        Arrays.fill(bArrMo3111e, (byte) 0);
        r5.reset();
        m3109c(bArr2.length, iMo3112f2 - bArr2.length, 0, bArr2.length, bArr5, bArr5);
        m3109c(0, bArr2.length, bArr2.length, iMo3112f2 - bArr2.length, bArr5, bArr5);
        for (int i14 = 0; i14 != bArr2.length; i14++) {
            length3 |= bArr2[i14] ^ bArr5[bArr2.length + i14];
        }
        int i15 = -1;
        for (int length4 = bArr2.length * 2; length4 != iMo3112f2; length4++) {
            i15 += (((-(bArr5[length4] & ScoverState.TYPE_NFC_SMART_COVER)) & i15) >> 31) & length4;
        }
        if (((i15 >> 31) | length3 | (bArr5[i15 + 1] ^ 1)) != 0) {
            Arrays.fill(bArr5, (byte) 0);
            throw new C5265x("data wrong");
        }
        int i16 = i15 + 2;
        int i17 = iMo3112f2 - i16;
        byte[] bArr6 = new byte[i17];
        System.arraycopy(bArr5, i16, bArr6, 0, i17);
        Arrays.fill(bArr5, (byte) 0);
        return bArr6;
    }

    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: f */
    public int mo3112f() {
        int iMo3112f = ((InterfaceC5226a) this.f5703c).mo3112f();
        return this.f5702b ? iMo3112f : (iMo3112f - 1) - (((byte[]) this.f5705e).length * 2);
    }

    /* JADX INFO: renamed from: g */
    public int m3113g() {
        int i11;
        synchronized (this.f5703c) {
            i11 = this.f5701a;
            this.f5701a = i11 + 1;
        }
        return i11;
    }

    /* JADX INFO: renamed from: h */
    public void m3114h() {
        ArrayList arrayList;
        synchronized (this.f5703c) {
            try {
                this.f5702b = true;
                arrayList = new ArrayList(((C12935e) this.f5704d).values());
                ((C12935e) this.f5704d).clear();
                if (((RunnableC0272g) this.f5705e) != null) {
                    Handler handler = (Handler) this.f5706f;
                    handler.getClass();
                    handler.post((RunnableC0272g) this.f5705e);
                    this.f5705e = null;
                    this.f5706f = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C4605s0) it.next()).m12058g();
        }
    }

    /* JADX INFO: renamed from: i */
    public void m3115i(int i11, Object obj) {
        synchronized (this.f5703c) {
            try {
                C4605s0 c4605s0 = (C4605s0) ((C12935e) this.f5704d).remove(Integer.valueOf(i11));
                if (c4605s0 != null) {
                    if (c4605s0.f22681a.getClass() == obj.getClass()) {
                        c4605s0.set(obj);
                    } else {
                        AbstractC3927a.m11358i("SequencedFutureManager", "Type mismatch, expected " + c4605s0.f22681a.getClass() + ", but was " + obj.getClass());
                    }
                }
                if (((RunnableC0272g) this.f5705e) != null && ((C12935e) this.f5704d).isEmpty()) {
                    m3114h();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C1422d1(C8940a c8940a) throws C12774g0 {
        int iIntValue;
        long jLongValue;
        if (c8940a.containsKey("version")) {
            if (c8940a.containsKey(Constants.BixbyResponse.RESULT_SUCCESS)) {
                Object obj = c8940a.get("version");
                if (obj instanceof String) {
                    iIntValue = Integer.parseInt((String) obj);
                } else if (obj instanceof BigDecimal) {
                    iIntValue = ((BigDecimal) obj).intValue();
                } else {
                    iIntValue = ((Integer) obj).intValue();
                }
                this.f5701a = iIntValue;
                boolean zBooleanValue = ((Boolean) c8940a.get(Constants.BixbyResponse.RESULT_SUCCESS)).booleanValue();
                this.f5702b = zBooleanValue;
                if (zBooleanValue) {
                    if (c8940a.containsKey("token_type")) {
                        String str = (String) c8940a.get("token_type");
                        if (c8940a.containsKey("expiration_time")) {
                            Object obj2 = c8940a.get("expiration_time");
                            if (obj2 instanceof String) {
                                jLongValue = Long.parseLong((String) obj2);
                            } else if (obj2 instanceof BigDecimal) {
                                jLongValue = ((BigDecimal) obj2).longValue();
                            } else {
                                jLongValue = ((Long) obj2).longValue();
                            }
                            this.f5703c = Long.valueOf(jLongValue);
                        }
                        if ("urn:ietf:params:oauth:token-type:saml2".equals(str)) {
                            this.f5704d = (String) c8940a.get("saml_response");
                        } else {
                            this.f5704d = (String) c8940a.get("id_token");
                        }
                        String str2 = (String) this.f5704d;
                        if (str2 == null || str2.isEmpty()) {
                            throw new C12774g0("INVALID_EXECUTABLE_RESPONSE", "The executable response does not contain a valid token.", null);
                        }
                        return;
                    }
                    throw new C12774g0("INVALID_EXECUTABLE_RESPONSE", "The executable response is missing the `token_type` field.", null);
                }
                String str3 = (String) c8940a.get("code");
                this.f5705e = str3;
                String str4 = (String) c8940a.get(Contract.MESSAGE);
                this.f5706f = str4;
                if (str3 == null || str3.isEmpty() || str4 == null || str4.isEmpty()) {
                    throw new C12774g0("INVALID_EXECUTABLE_RESPONSE", "The executable response must contain `error` and `message` fields when unsuccessful.", null);
                }
                return;
            }
            throw new C12774g0("INVALID_EXECUTABLE_RESPONSE", "The executable response is missing the `success` field.", null);
        }
        throw new C12774g0("INVALID_EXECUTABLE_RESPONSE", "The executable response is missing the `version` field.", null);
    }
}
