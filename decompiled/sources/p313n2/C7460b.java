package p313n2;

import h00.InterfaceC5227a0;
import h00.InterfaceC5238g;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import mu.AbstractC7332o;
import o00.C7749q0;
import o00.C7751r0;
import p336o4.C7809p;
import p366p4.C8119a;
import p500v9.C10736h;

/* JADX INFO: renamed from: n2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C7460b implements InterfaceC5227a0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f31220a;

    /* JADX INFO: renamed from: b */
    public int f31221b;

    /* JADX INFO: renamed from: c */
    public int f31222c;

    /* JADX INFO: renamed from: d */
    public int f31223d;

    /* JADX INFO: renamed from: e */
    public final Object f31224e;

    /* JADX INFO: renamed from: f */
    public Object f31225f;

    /* JADX INFO: renamed from: s */
    public Object f31226s;

    public C7460b(int i11) {
        this.f31220a = i11;
        switch (i11) {
            case 2:
                this.f31224e = new C7751r0(1);
                this.f31225f = new int[2];
                break;
            default:
                this.f31224e = new C10736h(16);
                this.f31225f = new HashMap(0, 0.75f);
                this.f31226s = new LinkedHashSet();
                break;
        }
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: a */
    public void mo307a(InterfaceC5238g interfaceC5238g) {
        C7751r0 c7751r0 = (C7751r0) this.f31224e;
        c7751r0.mo12719a(true, interfaceC5238g);
        c7751r0.getClass();
        this.f31226s = new C7749q0(c7751r0);
        m15988g();
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: b */
    public String mo308b() {
        return "Zuc128Mac";
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: c */
    public int mo309c(int i11, byte[] bArr) {
        int iM16402o;
        m15991j();
        int i12 = this.f31221b;
        int i13 = this.f31223d;
        int i14 = i13 * 8;
        int[] iArr = (int[]) this.f31225f;
        int i15 = this.f31222c;
        int i16 = iArr[i15];
        if (i14 != 0) {
            i16 = (i16 << i14) | (iArr[(i15 + 1) % iArr.length] >>> (32 - i14));
        }
        int i17 = i12 ^ i16;
        this.f31221b = i17;
        if (i13 != 0) {
            iM16402o = ((C7751r0) this.f31224e).m16402o();
        } else {
            int length = (i15 + 1) % iArr.length;
            this.f31222c = length;
            iM16402o = iArr[length];
        }
        int i18 = i17 ^ iM16402o;
        this.f31221b = i18;
        C7749q0.m16397m(i18, 0, bArr);
        reset();
        return 4;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: d */
    public void mo310d(byte b9) {
        m15991j();
        int i11 = this.f31223d * 8;
        int i12 = 128;
        int i13 = 0;
        while (i12 > 0) {
            if ((b9 & i12) != 0) {
                int i14 = i11 + i13;
                int i15 = this.f31221b;
                int[] iArr = (int[]) this.f31225f;
                int i16 = this.f31222c;
                int i17 = iArr[i16];
                if (i14 != 0) {
                    i17 = (i17 << i14) | (iArr[(i16 + 1) % iArr.length] >>> (32 - i14));
                }
                this.f31221b = i15 ^ i17;
            }
            i12 >>= 1;
            i13++;
        }
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: e */
    public void mo311e(int i11, int i12, byte[] bArr) {
        for (int i13 = 0; i13 < i12; i13++) {
            mo310d(bArr[i11 + i13]);
        }
    }

    /* JADX INFO: renamed from: f */
    public Object m15987f(Object obj) {
        synchronized (((C10736h) this.f31224e)) {
            Object obj2 = ((HashMap) this.f31225f).get(obj);
            if (obj2 == null) {
                this.f31223d++;
                return null;
            }
            ((LinkedHashSet) this.f31226s).remove(obj);
            ((LinkedHashSet) this.f31226s).add(obj);
            this.f31222c++;
            return obj2;
        }
    }

    /* JADX INFO: renamed from: g */
    public void m15988g() {
        int i11 = 0;
        this.f31221b = 0;
        while (true) {
            int[] iArr = (int[]) this.f31225f;
            if (i11 >= iArr.length - 1) {
                this.f31222c = iArr.length - 1;
                this.f31223d = 3;
                return;
            } else {
                iArr[i11] = ((C7751r0) this.f31224e).m16402o();
                i11++;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public Object m15989h(Object obj, Object obj2) {
        Object objPut;
        Object objM15719G;
        Object obj3;
        if (obj == null) {
            throw null;
        }
        synchronized (((C10736h) this.f31224e)) {
            try {
                this.f31221b = m15993m() + 1;
                objPut = ((HashMap) this.f31225f).put(obj, obj2);
                if (objPut != null) {
                    this.f31221b = m15993m() - 1;
                }
                if (((LinkedHashSet) this.f31226s).contains(obj)) {
                    ((LinkedHashSet) this.f31226s).remove(obj);
                }
                ((LinkedHashSet) this.f31226s).add(obj);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        while (true) {
            synchronized (((C10736h) this.f31224e)) {
                try {
                    if (m15993m() >= 0 && (!((HashMap) this.f31225f).isEmpty() || m15993m() == 0)) {
                        if (((HashMap) this.f31225f).isEmpty() != ((LinkedHashSet) this.f31226s).isEmpty()) {
                            break;
                        }
                        if (m15993m() <= 16 || ((HashMap) this.f31225f).isEmpty()) {
                            objM15719G = null;
                            obj3 = null;
                        } else {
                            objM15719G = AbstractC7332o.m15719G((LinkedHashSet) this.f31226s);
                            obj3 = ((HashMap) this.f31225f).get(objM15719G);
                            if (obj3 == null) {
                                throw new IllegalStateException("inconsistent state");
                            }
                            AbstractC6419x.m14298c((HashMap) this.f31225f).remove(objM15719G);
                            LinkedHashSet linkedHashSet = (LinkedHashSet) this.f31226s;
                            AbstractC6419x.m14296a(linkedHashSet);
                            linkedHashSet.remove(objM15719G);
                            int iM15993m = m15993m();
                            AbstractC6405j.m14275c(objM15719G);
                            this.f31221b = iM15993m - 1;
                        }
                    } else {
                        break;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            if (objM15719G == null && obj3 == null) {
                return objPut;
            }
            AbstractC6405j.m14275c(objM15719G);
            AbstractC6405j.m14275c(obj3);
        }
        throw new IllegalStateException("map/keySet size inconsistency");
    }

    /* JADX INFO: renamed from: i */
    public Object m15990i(Object obj) {
        Object objRemove;
        synchronized (((C10736h) this.f31224e)) {
            objRemove = ((HashMap) this.f31225f).remove(obj);
            ((LinkedHashSet) this.f31226s).remove(obj);
            if (objRemove != null) {
                this.f31221b = m15993m() - 1;
            }
        }
        return objRemove;
    }

    /* JADX INFO: renamed from: j */
    public void m15991j() {
        int[] iArr = (int[]) this.f31225f;
        int i11 = (this.f31223d + 1) % 4;
        this.f31223d = i11;
        if (i11 == 0) {
            iArr[this.f31222c] = ((C7751r0) this.f31224e).m16402o();
            this.f31222c = (this.f31222c + 1) % iArr.length;
        }
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: k */
    public int mo314k() {
        return 4;
    }

    /* JADX INFO: renamed from: l */
    public boolean m15992l() {
        C8119a c8119aM16550b = ((C7809p) this.f31225f).f32617b.m16550b();
        int iM11258a = c8119aM16550b.m11258a(6);
        return !(iM11258a == 0 || ((ByteBuffer) c8119aM16550b.f20443d).get(iM11258a + c8119aM16550b.f20440a) == 0) || this.f31222c == 65039;
    }

    /* JADX INFO: renamed from: m */
    public int m15993m() {
        int i11;
        synchronized (((C10736h) this.f31224e)) {
            i11 = this.f31221b;
        }
        return i11;
    }

    @Override // h00.InterfaceC5227a0
    public void reset() {
        switch (this.f31220a) {
            case 1:
                this.f31221b = 1;
                this.f31225f = (C7809p) this.f31224e;
                this.f31223d = 0;
                break;
            default:
                C7749q0 c7749q0 = (C7749q0) this.f31226s;
                if (c7749q0 != null) {
                    ((C7751r0) this.f31224e).mo2666f(c7749q0);
                }
                m15988g();
                break;
        }
    }

    public String toString() {
        String str;
        switch (this.f31220a) {
            case 0:
                synchronized (((C10736h) this.f31224e)) {
                    try {
                        int i11 = this.f31222c;
                        int i12 = this.f31223d + i11;
                        str = "LruCache[maxSize=16,hits=" + this.f31222c + ",misses=" + this.f31223d + ",hitRate=" + (i12 != 0 ? (i11 * 100) / i12 : 0) + "%]";
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public C7460b(C7809p c7809p) {
        this.f31220a = 1;
        this.f31221b = 1;
        this.f31224e = c7809p;
        this.f31225f = c7809p;
    }
}
