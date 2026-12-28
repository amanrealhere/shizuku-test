package d30;

import b50.AbstractC1064d;
import ca.C1603a;
import com.samsung.android.sdk.cover.ScoverState;
import h00.InterfaceC5263v;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p004a3.AbstractC0073a;
import p080d1.C3705k;
import p115e8.C4208e;
import p474u9.AbstractC10150i6;
import p474u9.AbstractC10161j6;
import p474u9.AbstractC10226p6;
import p474u9.AbstractC10256s6;

/* JADX INFO: renamed from: d30.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C3847b extends AbstractC3852g {

    /* JADX INFO: renamed from: b */
    public final int f20377b;

    /* JADX INFO: renamed from: c */
    public final boolean f20378c;

    /* JADX INFO: renamed from: d */
    public final List f20379d;

    /* JADX INFO: renamed from: e */
    public final List f20380e;

    /* JADX INFO: renamed from: f */
    public final long f20381f;

    /* JADX INFO: renamed from: s */
    public final long f20382s;

    public C3847b(int i11, ArrayList arrayList, ArrayList arrayList2, long j11, long j12, boolean z9) {
        super(true);
        this.f20382s = 0L;
        this.f20377b = i11;
        this.f20379d = Collections.unmodifiableList(arrayList);
        this.f20380e = Collections.unmodifiableList(arrayList2);
        this.f20382s = j11;
        this.f20381f = j12;
        this.f20378c = z9;
    }

    /* JADX INFO: renamed from: a */
    public static C3847b m11229a(Object obj) {
        Throwable th2;
        if (obj instanceof C3847b) {
            return (C3847b) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            if (dataInputStream.readInt() != 0) {
                throw new IllegalStateException("unknown version for hss private key");
            }
            int i11 = dataInputStream.readInt();
            long j11 = dataInputStream.readLong();
            long j12 = dataInputStream.readLong();
            boolean z9 = dataInputStream.readBoolean();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i12 = 0; i12 < i11; i12++) {
                arrayList.add(C3854i.m11233e(obj));
            }
            for (int i13 = 0; i13 < i11 - 1; i13++) {
                arrayList2.add(C3856k.m11241a(obj));
            }
            return new C3847b(i11, arrayList, arrayList2, j11, j12, z9);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return m11229a(AbstractC10256s6.m19524a((InputStream) obj));
            }
            throw new IllegalArgumentException(AbstractC0073a.m158j(obj, "cannot parse "));
        }
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                try {
                    C3847b c3847bM11229a = m11229a(dataInputStream3);
                    dataInputStream3.close();
                    return c3847bM11229a;
                } catch (Exception unused) {
                    C3854i c3854iM11233e = C3854i.m11233e(obj);
                    C3847b c3847b = new C3847b(c3854iM11233e, c3854iM11233e.m11237d(), c3854iM11233e.f20405e);
                    dataInputStream3.close();
                    return c3847b;
                }
            } catch (Throwable th3) {
                th2 = th3;
                dataInputStream2 = dataInputStream3;
                if (dataInputStream2 == null) {
                    throw th2;
                }
                dataInputStream2.close();
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized C3848c m11230b() {
        return new C3848c(this.f20377b, ((C3854i) this.f20379d.get(0)).m11238f());
    }

    public final Object clone() {
        try {
            return m11229a(getEncoded());
        } catch (Exception e2) {
            throw new RuntimeException(e2.getMessage(), e2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3847b.class != obj.getClass()) {
            return false;
        }
        C3847b c3847b = (C3847b) obj;
        if (this.f20377b == c3847b.f20377b && this.f20378c == c3847b.f20378c && this.f20381f == c3847b.f20381f && this.f20382s == c3847b.f20382s && this.f20379d.equals(c3847b.f20379d)) {
            return this.f20380e.equals(c3847b.f20380e);
        }
        return false;
    }

    @Override // b50.InterfaceC1063c
    public final synchronized byte[] getEncoded() {
        C4208e c4208e;
        try {
            c4208e = new C4208e(7);
            c4208e.m11672d0(0);
            c4208e.m11672d0(this.f20377b);
            long j11 = this.f20382s;
            c4208e.m11672d0((int) (j11 >>> 32));
            c4208e.m11672d0((int) j11);
            long j12 = this.f20381f;
            c4208e.m11672d0((int) (j12 >>> 32));
            c4208e.m11672d0((int) j12);
            ((ByteArrayOutputStream) c4208e.f21324b).write(this.f20378c ? 1 : 0);
            Iterator it = this.f20379d.iterator();
            while (it.hasNext()) {
                c4208e.m11654H((C3854i) it.next());
            }
            Iterator it2 = this.f20380e.iterator();
            while (it2.hasNext()) {
                c4208e.m11654H((C3856k) it2.next());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return ((ByteArrayOutputStream) c4208e.f21324b).toByteArray();
    }

    public final int hashCode() {
        return m11230b().hashCode();
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0248 A[EDGE_INSN: B:109:0x0248->B:51:0x0248 BREAK  A[LOOP:3: B:48:0x021f->B:50:0x0229], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0192 A[LOOP:2: B:45:0x0190->B:46:0x0192, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x0229 A[LOOP:3: B:48:0x021f->B:50:0x0229, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x027e A[LOOP:4: B:54:0x0278->B:56:0x027e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:59:0x028d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0299  */
    /* JADX WARN: Code duplicated, block: B:62:0x029b  */
    /* JADX WARN: Code duplicated, block: B:65:0x02b8 A[LOOP:6: B:64:0x02b6->B:65:0x02b8, LOOP_END] */
    public C3847b(C3854i c3854i, long j11, long j12) {
        List list;
        boolean z9;
        int i11;
        int i12;
        int i13;
        byte[][] bArr;
        int i14;
        byte[] bArr2;
        int i15;
        int i16;
        int i17;
        byte[] bArr3;
        InterfaceC5263v interfaceC5263vM19394a;
        C3705k c3705k;
        int i18;
        int i19;
        int i21;
        int i22;
        ByteArrayOutputStream byteArrayOutputStream;
        int i23;
        byte[] byteArray;
        int i24;
        boolean z11;
        int i25;
        boolean z12;
        int i26;
        int i27;
        super(true);
        this.f20382s = 0L;
        this.f20377b = 1;
        this.f20379d = Collections.singletonList(c3854i);
        this.f20380e = Collections.EMPTY_LIST;
        long j13 = j11;
        this.f20382s = j13;
        this.f20381f = j12;
        this.f20378c = false;
        synchronized (this) {
            list = this.f20379d;
        }
        int size = list.size();
        long[] jArr = new long[size];
        synchronized (this) {
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            int i28 = ((C3854i) list.get(size2)).f20403c.f20419c;
            jArr[size2] = ((long) ((1 << i28) - 1)) & j13;
            j13 >>>= i28;
        }
        C3854i[] c3854iArr = (C3854i[]) list.toArray(new C3854i[list.size()]);
        List list2 = this.f20380e;
        C3856k[] c3856kArr = (C3856k[]) list2.toArray(new C3856k[list2.size()]);
        C3854i c3854i2 = (C3854i) this.f20379d.get(0);
        long jM11237d = c3854iArr[0].m11237d() - 1;
        long j14 = jArr[0];
        if (jM11237d != j14) {
            c3854iArr[0] = AbstractC10161j6.m19413a(c3854i2.f20403c, c3854i2.f20404d, (int) j14, AbstractC1064d.m2647h(c3854i2.f20402b), AbstractC1064d.m2647h(c3854i2.f20406f));
            z9 = true;
        } else {
            z9 = false;
        }
        int i29 = 1;
        while (i29 < size) {
            int i31 = i29 - 1;
            C3854i c3854i3 = c3854iArr[i31];
            int i32 = c3854i3.f20404d.f20387b;
            byte[] bArr4 = new byte[16];
            byte[] bArr5 = new byte[i32];
            C3705k c3705k2 = new C3705k(AbstractC1064d.m2647h(c3854i3.f20402b), AbstractC1064d.m2647h(c3854i3.f20406f), AbstractC10150i6.m19395b(c3854i3.f20404d));
            C3854i[] c3854iArr2 = c3854iArr;
            C3856k[] c3856kArr2 = c3856kArr;
            c3705k2.f19835a = (int) jArr[i31];
            c3705k2.f19836b = -2;
            c3705k2.m10952g(0, true, bArr5);
            byte[] bArr6 = new byte[i32];
            c3705k2.m10952g(0, false, bArr6);
            System.arraycopy(bArr6, 0, bArr4, 0, 16);
            boolean z13 = i29 >= size + (-1) ? jArr[i29] == ((long) c3854iArr2[i29].m11237d()) : jArr[i29] == ((long) (c3854iArr2[i29].m11237d() - 1));
            if (Arrays.equals(bArr4, AbstractC1064d.m2647h(c3854iArr2[i29].f20402b)) && AbstractC1064d.m2657r(bArr5, AbstractC1064d.m2647h(c3854iArr2[i29].f20406f))) {
                if (!z13) {
                    c3854iArr2[i29] = AbstractC10161j6.m19413a(((C3854i) list.get(i29)).f20403c, ((C3854i) list.get(i29)).f20404d, (int) jArr[i29], bArr4, bArr5);
                    z9 = true;
                }
                z11 = true;
            } else {
                C3854i c3854iM19413a = AbstractC10161j6.m19413a(((C3854i) list.get(i29)).f20403c, ((C3854i) list.get(i29)).f20404d, (int) jArr[i29], bArr4, bArr5);
                c3854iArr2[i29] = c3854iM19413a;
                C3854i c3854i4 = c3854iArr2[i31];
                byte[] bArrM11240b = c3854iM19413a.m11238f().m11240b();
                int i33 = c3854i4.f20403c.f20419c;
                int iM11237d = c3854i4.m11237d();
                try {
                    synchronized (c3854i4) {
                        i11 = c3854i4.f20400M;
                        if (i11 < c3854i4.f20405e) {
                            C3850e c3850e = c3854i4.f20404d;
                            byte[] bArr7 = c3854i4.f20402b;
                            byte[] bArr8 = c3854i4.f20406f;
                            synchronized (c3854i4) {
                                i12 = 1;
                                c3854i4.f20400M++;
                            }
                            i13 = (1 << i33) + iM11237d;
                            bArr = new byte[i33][];
                            i14 = 0;
                            while (i14 < i33) {
                                bArr[i14] = c3854i4.m11235b((i13 / (i12 << i14)) ^ 1);
                                i14++;
                                i33 = i33;
                                i12 = 1;
                            }
                            C3857l c3857l = c3854i4.f20403c;
                            int i34 = c3850e.f20387b;
                            byte[] bArr9 = new byte[i34];
                            list = list;
                            C3705k c3705k3 = new C3705k(bArr7, bArr8, AbstractC10150i6.m19394a(i34, c3850e.f20391f));
                            c3705k3.f19835a = i11;
                            c3705k3.f19836b = -3;
                            c3705k3.m10952g(0, false, bArr9);
                            InterfaceC5263v interfaceC5263vM19394a2 = AbstractC10150i6.m19394a(c3850e.f20387b, c3850e.f20391f);
                            size = size;
                            interfaceC5263vM19394a2.mo11227e(0, bArr7.length, bArr7);
                            AbstractC10226p6.m19489a(i11, interfaceC5263vM19394a2);
                            interfaceC5263vM19394a2.mo11226d((byte) 16777089);
                            interfaceC5263vM19394a2.mo11226d((byte) (-32383));
                            interfaceC5263vM19394a2.mo11227e(0, i34, bArr9);
                            interfaceC5263vM19394a2.mo11227e(0, bArrM11240b.length, bArrM11240b);
                            bArr2 = new byte[34];
                            interfaceC5263vM19394a2.mo11225c(0, bArr2);
                            i15 = c3850e.f20387b;
                            i16 = c3850e.f20389d;
                            i17 = c3850e.f20388c;
                            bArr3 = new byte[i16 * i15];
                            interfaceC5263vM19394a = AbstractC10150i6.m19394a(i15, c3850e.f20391f);
                            jArr = jArr;
                            i29 = i29;
                            c3705k = new C3705k(bArr7, bArr8, AbstractC10150i6.m19394a(c3850e.f20387b, c3850e.f20391f));
                            c3705k.f19835a = i11;
                            i18 = (1 << i17) - 1;
                            i19 = 0;
                            i21 = 0;
                            while (true) {
                                i22 = i18;
                                if (i19 < (i15 * 8) / i17) {
                                    break;
                                }
                                i21 = (i21 + i22) - ((bArr2[(i19 * i17) / 8] >>> (((~i19) & ((8 / i17) - 1)) * i17)) & i22);
                                i19++;
                                i18 = i22;
                            }
                            int i35 = i21 << c3850e.f20390e;
                            bArr2[i15] = (byte) ((i35 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER);
                            bArr2[i15 + 1] = (byte) i35;
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            byteArrayOutputStream.write(bArr7);
                            byteArrayOutputStream.write((byte) (i11 >>> 24));
                            byteArrayOutputStream.write((byte) (i11 >>> 16));
                            byteArrayOutputStream.write((byte) (i11 >>> 8));
                            byteArrayOutputStream.write((byte) i11);
                            i23 = i15 + 23;
                            while (byteArrayOutputStream.size() < i23) {
                                byteArrayOutputStream.write(0);
                            }
                            byteArray = byteArrayOutputStream.toByteArray();
                            c3705k.f19836b = 0;
                            i24 = 0;
                            while (i24 < i16) {
                                i25 = i16;
                                AbstractC1064d.m2634V((short) i24, byteArray, 20);
                                if (i24 < i25 - 1) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                c3705k.m10952g(23, z12, byteArray);
                                i27 = 0;
                                for (i26 = (bArr2[(i24 * i17) / 8] >>> (((~i24) & ((8 / i17) - 1)) * i17)) & i22; i27 < i26; i26 = i26) {
                                    byteArray[22] = (byte) i27;
                                    interfaceC5263vM19394a.mo11227e(0, i23, byteArray);
                                    interfaceC5263vM19394a.mo11225c(23, byteArray);
                                    i27++;
                                }
                                System.arraycopy(byteArray, 23, bArr3, i15 * i24, i15);
                                i24++;
                                i16 = i25;
                            }
                            z11 = true;
                            c3856kArr2[i31] = new C3856k(i11, new C3851f(c3850e, bArr9, bArr3), c3857l, bArr);
                            z9 = true;
                        } else {
                            throw new C1603a("ots private key exhausted", 7);
                        }
                    }
                    byteArrayOutputStream.write(bArr7);
                    byteArrayOutputStream.write((byte) (i11 >>> 24));
                    byteArrayOutputStream.write((byte) (i11 >>> 16));
                    byteArrayOutputStream.write((byte) (i11 >>> 8));
                    byteArrayOutputStream.write((byte) i11);
                    i23 = i15 + 23;
                    while (byteArrayOutputStream.size() < i23) {
                        byteArrayOutputStream.write(0);
                    }
                    byteArray = byteArrayOutputStream.toByteArray();
                    c3705k.f19836b = 0;
                    i24 = 0;
                    while (i24 < i16) {
                        i25 = i16;
                        AbstractC1064d.m2634V((short) i24, byteArray, 20);
                        if (i24 < i25 - 1) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        c3705k.m10952g(23, z12, byteArray);
                        i27 = 0;
                        while (i27 < i26) {
                            byteArray[22] = (byte) i27;
                            interfaceC5263vM19394a.mo11227e(0, i23, byteArray);
                            interfaceC5263vM19394a.mo11225c(23, byteArray);
                            i27++;
                        }
                        System.arraycopy(byteArray, 23, bArr3, i15 * i24, i15);
                        i24++;
                        i16 = i25;
                    }
                    z11 = true;
                    c3856kArr2[i31] = new C3856k(i11, new C3851f(c3850e, bArr9, bArr3), c3857l, bArr);
                    z9 = true;
                } catch (Exception e2) {
                    throw new RuntimeException(e2.getMessage(), e2);
                }
                i13 = (1 << i33) + iM11237d;
                bArr = new byte[i33][];
                i14 = 0;
                while (i14 < i33) {
                    bArr[i14] = c3854i4.m11235b((i13 / (i12 << i14)) ^ 1);
                    i14++;
                    i33 = i33;
                    i12 = 1;
                }
                C3857l c3857l2 = c3854i4.f20403c;
                int i36 = c3850e.f20387b;
                byte[] bArr10 = new byte[i36];
                list = list;
                C3705k c3705k4 = new C3705k(bArr7, bArr8, AbstractC10150i6.m19394a(i36, c3850e.f20391f));
                c3705k4.f19835a = i11;
                c3705k4.f19836b = -3;
                c3705k4.m10952g(0, false, bArr10);
                InterfaceC5263v interfaceC5263vM19394a3 = AbstractC10150i6.m19394a(c3850e.f20387b, c3850e.f20391f);
                size = size;
                interfaceC5263vM19394a3.mo11227e(0, bArr7.length, bArr7);
                AbstractC10226p6.m19489a(i11, interfaceC5263vM19394a3);
                interfaceC5263vM19394a3.mo11226d((byte) 16777089);
                interfaceC5263vM19394a3.mo11226d((byte) (-32383));
                interfaceC5263vM19394a3.mo11227e(0, i36, bArr10);
                interfaceC5263vM19394a3.mo11227e(0, bArrM11240b.length, bArrM11240b);
                bArr2 = new byte[34];
                interfaceC5263vM19394a3.mo11225c(0, bArr2);
                i15 = c3850e.f20387b;
                i16 = c3850e.f20389d;
                i17 = c3850e.f20388c;
                bArr3 = new byte[i16 * i15];
                interfaceC5263vM19394a = AbstractC10150i6.m19394a(i15, c3850e.f20391f);
                jArr = jArr;
                i29 = i29;
                c3705k = new C3705k(bArr7, bArr8, AbstractC10150i6.m19394a(c3850e.f20387b, c3850e.f20391f));
                c3705k.f19835a = i11;
                i18 = (1 << i17) - 1;
                i19 = 0;
                i21 = 0;
                while (true) {
                    i22 = i18;
                    if (i19 < (i15 * 8) / i17) {
                        break;
                        break;
                    }
                    i21 = (i21 + i22) - ((bArr2[(i19 * i17) / 8] >>> (((~i19) & ((8 / i17) - 1)) * i17)) & i22);
                    i19++;
                    i18 = i22;
                }
                int i37 = i21 << c3850e.f20390e;
                bArr2[i15] = (byte) ((i37 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER);
                bArr2[i15 + 1] = (byte) i37;
                byteArrayOutputStream = new ByteArrayOutputStream();
            }
            i29++;
            size = size;
            c3854iArr = c3854iArr2;
            c3856kArr = c3856kArr2;
            list = list;
            jArr = jArr;
        }
        C3854i[] c3854iArr3 = c3854iArr;
        C3856k[] c3856kArr3 = c3856kArr;
        if (z9) {
            synchronized (this) {
                this.f20379d = Collections.unmodifiableList(Arrays.asList(c3854iArr3));
                this.f20380e = Collections.unmodifiableList(Arrays.asList(c3856kArr3));
            }
        }
    }
}
