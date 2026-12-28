package p180h0;

import ac.AbstractC0220f;
import androidx.appcompat.widget.ActionBarContextView;
import c10.C1359j1;
import c10.C1388t0;
import h00.AbstractC5254o;
import h00.C5248l;
import h00.EnumC5244j;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import java.net.Inet4Address;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.List;
import p083d4.InterfaceC3911t0;
import p257k3.AbstractC6317a;
import p295lx.AbstractC6977b0;
import p403qr.C8606a;
import p403qr.C8672v;
import p430rr.C9088q3;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: h0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C5201a implements InterfaceC5232d, InterfaceC3911t0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24283a;

    /* JADX INFO: renamed from: b */
    public int f24284b;

    /* JADX INFO: renamed from: c */
    public boolean f24285c;

    /* JADX INFO: renamed from: d */
    public Object f24286d;

    public C5201a() {
        this.f24283a = 2;
        this.f24284b = 12;
        this.f24286d = null;
    }

    /* JADX INFO: renamed from: c */
    public static long m12657c(int i11, byte[] bArr) {
        long j11 = 0;
        for (int i12 = 7; i12 >= 0; i12--) {
            j11 = (j11 << 8) + ((long) (bArr[i12 + i11] & 255));
        }
        return j11;
    }

    /* JADX INFO: renamed from: d */
    public static int m12658d(int i11, byte[] bArr) {
        return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: g */
    public static List m12659g(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return arrayList2;
        }
        if (arrayList2.isEmpty()) {
            return arrayList;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + arrayList.size());
        for (int i11 = 0; i11 < Math.max(arrayList.size(), arrayList2.size()); i11++) {
            if (i11 < arrayList.size()) {
                arrayList3.add((C9088q3) arrayList.get(i11));
            }
            if (i11 < arrayList2.size()) {
                arrayList3.add((C9088q3) arrayList2.get(i11));
            }
        }
        return arrayList3;
    }

    /* JADX INFO: renamed from: i */
    private final void m12660i() {
    }

    /* JADX INFO: renamed from: j */
    private final void m12661j() {
    }

    /* JADX INFO: renamed from: k */
    public static long m12662k(long j11, long j12) {
        long j13 = j12 & 63;
        return (j11 >>> ((int) (64 - j13))) | (j11 << ((int) j13));
    }

    /* JADX INFO: renamed from: l */
    public static int m12663l(int i11, int i12) {
        int i13 = i12 & 31;
        return (i11 >>> (32 - i13)) | (i11 << i13);
    }

    /* JADX INFO: renamed from: r */
    public static void m12664r(long j11, int i11, byte[] bArr) {
        for (int i12 = 0; i12 < 8; i12++) {
            bArr[i12 + i11] = (byte) j11;
            j11 >>>= 8;
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m12665s(int i11, int i12, byte[] bArr) {
        bArr[i12] = (byte) i11;
        bArr[i12 + 1] = (byte) (i11 >> 8);
        bArr[i12 + 2] = (byte) (i11 >> 16);
        bArr[i12 + 3] = (byte) (i11 >> 24);
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        switch (this.f24283a) {
            case 2:
                if (interfaceC5238g instanceof C1359j1) {
                    C1359j1 c1359j1 = (C1359j1) interfaceC5238g;
                    this.f24284b = c1359j1.f5556b;
                    m12670n(c1359j1.f5555a);
                } else {
                    if (!(interfaceC5238g instanceof C1388t0)) {
                        throw new IllegalArgumentException(AbstractC6317a.m14166j(interfaceC5238g, "invalid parameter passed to RC532 init - "));
                    }
                    m12670n(((C1388t0) interfaceC5238g).f5653a);
                }
                this.f24285c = z9;
                if (interfaceC5238g instanceof EnumC5244j) {
                    throw new IllegalArgumentException("params should not be CryptoServicePurpose");
                }
                ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                return;
            default:
                if (!(interfaceC5238g instanceof C1359j1)) {
                    throw new IllegalArgumentException(AbstractC6317a.m14166j(interfaceC5238g, "invalid parameter passed to RC564 init - "));
                }
                C1359j1 c1359j2 = (C1359j1) interfaceC5238g;
                this.f24285c = z9;
                this.f24284b = c1359j2.f5556b;
                byte[] bArr = c1359j2.f5555a;
                int length = (bArr.length + 7) / 8;
                long[] jArr = new long[length];
                for (int i11 = 0; i11 != bArr.length; i11++) {
                    int i12 = i11 / 8;
                    jArr[i12] = jArr[i12] + (((long) (bArr[i11] & 255)) << ((i11 % 8) * 8));
                }
                long[] jArr2 = new long[(this.f24284b + 1) * 2];
                this.f24286d = jArr2;
                jArr2[0] = -5196783011329398165L;
                int i13 = 1;
                while (true) {
                    long[] jArr3 = (long[]) this.f24286d;
                    if (i13 >= jArr3.length) {
                        int length2 = length > jArr3.length ? length * 3 : jArr3.length * 3;
                        long jM12662k = 0;
                        long jM12662k2 = 0;
                        int length3 = 0;
                        int i14 = 0;
                        for (int i15 = 0; i15 < length2; i15++) {
                            long[] jArr4 = (long[]) this.f24286d;
                            jM12662k = m12662k(jArr4[length3] + jM12662k + jM12662k2, 3L);
                            jArr4[length3] = jM12662k;
                            jM12662k2 = m12662k(jArr[i14] + jM12662k + jM12662k2, jM12662k2 + jM12662k);
                            jArr[i14] = jM12662k2;
                            length3 = (length3 + 1) % ((long[]) this.f24286d).length;
                            i14 = (i14 + 1) % length;
                        }
                        if (interfaceC5238g instanceof EnumC5244j) {
                            throw new IllegalArgumentException("params should not be CryptoServicePurpose");
                        }
                        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                        return;
                    }
                    jArr3[i13] = jArr3[i13 - 1] - 7046029254386353131L;
                    i13++;
                }
                break;
        }
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public String mo11669b() {
        switch (this.f24283a) {
            case 2:
                return "RC5-32";
            default:
                return "RC5-64";
        }
    }

    /* JADX INFO: renamed from: e */
    public SocketAddress m12666e() {
        if (m12668h()) {
            return ((C9088q3) ((List) this.f24286d).get(this.f24284b)).f37690b;
        }
        throw new IllegalStateException("Index is past the end of the address group list");
    }

    /* JADX INFO: renamed from: f */
    public boolean m12667f() {
        if (!m12668h()) {
            return false;
        }
        this.f24284b++;
        return m12668h();
    }

    /* JADX INFO: renamed from: h */
    public boolean m12668h() {
        return this.f24284b < ((List) this.f24286d).size();
    }

    /* JADX INFO: renamed from: m */
    public boolean m12669m(SocketAddress socketAddress) {
        AbstractC12580pf.m22112i(socketAddress, "needle");
        for (int i11 = 0; i11 < ((List) this.f24286d).size(); i11++) {
            if (((C9088q3) ((List) this.f24286d).get(i11)).f37690b.equals(socketAddress)) {
                this.f24284b = i11;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public void m12670n(byte[] bArr) {
        int[] iArr;
        int length = (bArr.length + 3) / 4;
        int[] iArr2 = new int[length];
        for (int i11 = 0; i11 != bArr.length; i11++) {
            int i12 = i11 / 4;
            iArr2[i12] = iArr2[i12] + ((bArr[i11] & 255) << ((i11 % 4) * 8));
        }
        int[] iArr3 = new int[(this.f24284b + 1) * 2];
        this.f24286d = iArr3;
        iArr3[0] = -1209970333;
        int i13 = 1;
        while (true) {
            iArr = (int[]) this.f24286d;
            if (i13 >= iArr.length) {
                break;
            }
            iArr[i13] = iArr[i13 - 1] - 1640531527;
            i13++;
        }
        int length2 = length > iArr.length ? length * 3 : iArr.length * 3;
        int length3 = 0;
        int iM12663l = 0;
        int iM12663l2 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < length2; i15++) {
            int[] iArr4 = (int[]) this.f24286d;
            iM12663l = m12663l(iArr4[length3] + iM12663l + iM12663l2, 3);
            iArr4[length3] = iM12663l;
            iM12663l2 = m12663l(iArr2[i14] + iM12663l + iM12663l2, iM12663l2 + iM12663l);
            iArr2[i14] = iM12663l2;
            length3 = (length3 + 1) % ((int[]) this.f24286d).length;
            i14 = (i14 + 1) % length;
        }
    }

    /* JADX INFO: renamed from: o */
    public void m12671o(AbstractC0220f abstractC0220f) {
        List listM12659g;
        AbstractC12580pf.m22112i(abstractC0220f, "newGroups");
        if (this.f24285c) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Boolean bool = null;
            for (int i11 = 0; i11 < abstractC0220f.size(); i11++) {
                C8672v c8672v = (C8672v) abstractC0220f.get(i11);
                int i12 = 0;
                while (true) {
                    List list = c8672v.f36469a;
                    C8606a c8606a = c8672v.f36470b;
                    if (i12 < list.size()) {
                        SocketAddress socketAddress = (SocketAddress) c8672v.f36469a.get(i12);
                        if ((socketAddress instanceof InetSocketAddress) && (((InetSocketAddress) socketAddress).getAddress() instanceof Inet4Address)) {
                            if (bool == null) {
                                bool = Boolean.FALSE;
                            }
                            arrayList.add(new C9088q3(socketAddress, c8606a));
                        } else {
                            if (bool == null) {
                                bool = Boolean.TRUE;
                            }
                            arrayList2.add(new C9088q3(socketAddress, c8606a));
                        }
                        i12++;
                    }
                }
            }
            listM12659g = (bool == null || !bool.booleanValue()) ? m12659g(arrayList, arrayList2) : m12659g(arrayList2, arrayList);
        } else {
            ArrayList arrayList3 = new ArrayList();
            for (int i13 = 0; i13 < abstractC0220f.size(); i13++) {
                C8672v c8672v2 = (C8672v) abstractC0220f.get(i13);
                for (int i14 = 0; i14 < c8672v2.f36469a.size(); i14++) {
                    arrayList3.add(new C9088q3((SocketAddress) c8672v2.f36469a.get(i14), c8672v2.f36470b));
                }
            }
            listM12659g = arrayList3;
        }
        this.f24286d = listM12659g;
        this.f24284b = 0;
    }

    @Override // p083d4.InterfaceC3911t0
    public void onAnimationCancel() {
        this.f24285c = true;
    }

    @Override // p083d4.InterfaceC3911t0
    public void onAnimationEnd() {
        if (this.f24285c) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.f24286d;
        actionBarContextView.f929f = null;
        super/*android.view.View*/.setVisibility(this.f24284b);
    }

    @Override // p083d4.InterfaceC3911t0
    public void onAnimationStart() {
        super/*android.view.View*/.setVisibility(0);
        this.f24285c = false;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public int mo11673p() {
        switch (this.f24283a) {
            case 2:
                return 8;
            default:
                return 16;
        }
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        switch (this.f24283a) {
            case 2:
                if (this.f24285c) {
                    int iM12658d = m12658d(i11, bArr) + ((int[]) this.f24286d)[0];
                    int iM12658d2 = m12658d(i11 + 4, bArr) + ((int[]) this.f24286d)[1];
                    for (int i13 = 1; i13 <= this.f24284b; i13++) {
                        int i14 = i13 * 2;
                        iM12658d = m12663l(iM12658d ^ iM12658d2, iM12658d2) + ((int[]) this.f24286d)[i14];
                        iM12658d2 = m12663l(iM12658d2 ^ iM12658d, iM12658d) + ((int[]) this.f24286d)[i14 + 1];
                    }
                    m12665s(iM12658d, i12, bArr2);
                    m12665s(iM12658d2, i12 + 4, bArr2);
                    return 8;
                }
                int iM12658d3 = m12658d(i11, bArr);
                int iM12658d4 = m12658d(i11 + 4, bArr);
                for (int i15 = this.f24284b; i15 >= 1; i15--) {
                    int[] iArr = (int[]) this.f24286d;
                    int i16 = i15 * 2;
                    int i17 = iM12658d4 - iArr[i16 + 1];
                    int i18 = iM12658d3 & 31;
                    iM12658d4 = ((i17 << (32 - i18)) | (i17 >>> i18)) ^ iM12658d3;
                    int i19 = iM12658d3 - iArr[i16];
                    int i21 = iM12658d4 & 31;
                    iM12658d3 = ((i19 << (32 - i21)) | (i19 >>> i21)) ^ iM12658d4;
                }
                m12665s(iM12658d3 - ((int[]) this.f24286d)[0], i12, bArr2);
                m12665s(iM12658d4 - ((int[]) this.f24286d)[1], i12 + 4, bArr2);
                return 8;
            default:
                int i22 = 1;
                if (this.f24285c) {
                    long jM12657c = m12657c(i11, bArr) + ((long[]) this.f24286d)[0];
                    long jM12657c2 = m12657c(i11 + 8, bArr) + ((long[]) this.f24286d)[1];
                    for (int i23 = 1; i23 <= this.f24284b; i23++) {
                        int i24 = i23 * 2;
                        jM12657c = m12662k(jM12657c ^ jM12657c2, jM12657c2) + ((long[]) this.f24286d)[i24];
                        jM12657c2 = m12662k(jM12657c2 ^ jM12657c, jM12657c) + ((long[]) this.f24286d)[i24 + 1];
                    }
                    m12664r(jM12657c, i12, bArr2);
                    m12664r(jM12657c2, i12 + 8, bArr2);
                    return 16;
                }
                long jM12657c3 = m12657c(i11, bArr);
                long jM12657c4 = m12657c(i11 + 8, bArr);
                int i25 = this.f24284b;
                while (i25 >= i22) {
                    long[] jArr = (long[]) this.f24286d;
                    int i26 = i25 * 2;
                    long j11 = jM12657c4 - jArr[i26 + 1];
                    long j12 = jM12657c3 & 63;
                    jM12657c4 = ((j11 >>> ((int) j12)) | (j11 << ((int) (64 - j12)))) ^ jM12657c3;
                    long j13 = jM12657c3 - jArr[i26];
                    long j14 = jM12657c4 & 63;
                    jM12657c3 = ((j13 << ((int) (64 - j14))) | (j13 >>> ((int) j14))) ^ jM12657c4;
                    i25--;
                    i22 = i22;
                }
                m12664r(jM12657c3 - ((long[]) this.f24286d)[0], i12, bArr2);
                m12664r(jM12657c4 - ((long[]) this.f24286d)[i22], i12 + 8, bArr2);
                return 16;
        }
    }

    @Override // h00.InterfaceC5232d
    public void reset() {
        int i11 = this.f24283a;
    }

    public /* synthetic */ C5201a(int i11) {
        this.f24283a = i11;
    }

    public C5201a(AbstractC6977b0 abstractC6977b0, int i11, boolean z9) {
        this.f24283a = 1;
        this.f24286d = abstractC6977b0;
        this.f24284b = i11;
        this.f24285c = z9;
    }

    public C5201a(ActionBarContextView actionBarContextView) {
        this.f24283a = 5;
        this.f24286d = actionBarContextView;
        this.f24285c = false;
    }
}
