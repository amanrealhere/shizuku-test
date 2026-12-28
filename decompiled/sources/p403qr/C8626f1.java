package p403qr;

import android.graphics.Paint;
import android.graphics.Shader;
import c10.C1385s0;
import c10.C1388t0;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import h00.C5231c0;
import h00.InterfaceC5227a0;
import h00.InterfaceC5238g;
import h00.InterfaceC5261t;
import h00.InterfaceC5262u;
import h00.InterfaceC5263v;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import kotlin.coroutines.CoroutineContext;
import l00.AbstractC6502o;
import nc.C7531k;
import nc.C7533m;
import p106dy.EnumC4052c;
import p131ey.InterfaceC4387j;
import p142f8.C4652l;
import p227iz.C5906g;
import p240jc.AbstractC6137n;
import p240jc.EnumC6136m;
import p299m1.AbstractC7044d0;
import p299m1.AbstractC7049g;
import p299m1.C7057k;
import p299m1.C7060l0;
import p373pc.C8218c;
import p578y9.AbstractC12562of;
import p578y9.AbstractC12580pf;
import sr.C9486d;
import sr.C9508z;

/* JADX INFO: renamed from: qr.f1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8626f1 implements InterfaceC5261t, InterfaceC5227a0 {

    /* JADX INFO: renamed from: e */
    public static C8626f1 f36352e;

    /* JADX INFO: renamed from: a */
    public int f36353a;

    /* JADX INFO: renamed from: b */
    public Object f36354b;

    /* JADX INFO: renamed from: c */
    public Object f36355c;

    /* JADX INFO: renamed from: d */
    public Object f36356d;

    public C8626f1(InterfaceC5263v interfaceC5263v) {
        this.f36354b = interfaceC5263v;
        this.f36353a = interfaceC5263v.mo11228i();
    }

    /* JADX INFO: renamed from: g */
    public static void m17722g(int i11, byte[] bArr) {
        bArr[0] = (byte) (i11 >>> 24);
        bArr[1] = (byte) (i11 >>> 16);
        bArr[2] = (byte) (i11 >>> 8);
        bArr[3] = (byte) i11;
    }

    /* JADX INFO: renamed from: j */
    public static void m17723j(int i11, EnumC6136m enumC6136m, C7531k c7531k) {
        int i12 = c7531k.f31435a;
        if (i11 < 0) {
            throw new IllegalArgumentException("address < 0");
        }
        if (enumC6136m == null) {
            throw new NullPointerException("disposition == null");
        }
        try {
            throw new NullPointerException("spec.getLocalItem() == null");
        } catch (NullPointerException unused) {
            throw new NullPointerException("spec == null");
        }
    }

    /* JADX INFO: renamed from: n */
    public static C7531k m17724n(C7531k c7531k) {
        if (c7531k == null || c7531k.f31436b.getType() != C8218c.f34700h2) {
            return c7531k;
        }
        return C7531k.m16056d(c7531k.f31435a, C8218c.f34703k2);
    }

    /* JADX INFO: renamed from: o */
    public static synchronized C8626f1 m17725o() {
        try {
            if (f36352e == null) {
                C8626f1 c8626f1 = new C8626f1();
                c8626f1.f36354b = new Object();
                c8626f1.f36355c = new HashSet();
                c8626f1.f36356d = new C8664s0[5];
                f36352e = c8626f1;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f36352e;
    }

    /* JADX INFO: renamed from: A */
    public void m17726A(C9508z c9508z, int i11) {
        if (c9508z == null) {
            ((C9508z) this.f36356d).m18667a(i11);
            m17727B();
            return;
        }
        c9508z.m18667a(i11);
        C4652l c4652l = new C4652l(8);
        c9508z.m18669c(Math.min(c9508z.f39101c, ((C9508z) c9508z.f39105g.f36356d).f39101c), c4652l);
        if (c4652l.f22831b > 0) {
            try {
                ((C9486d) this.f36355c).flush();
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: B */
    public void m17727B() {
        /*
            r13 = this;
            java.lang.Object r0 = r13.f36354b
            sr.p r0 = (sr.C9498p) r0
            sr.z[] r1 = r0.m18648j()
            java.util.List r2 = java.util.Arrays.asList(r1)
            java.util.Collections.shuffle(r2)
            java.lang.Object r2 = r13.f36356d
            sr.z r2 = (sr.C9508z) r2
            int r2 = r2.f39101c
            int r3 = r1.length
        L16:
            r4 = 0
            if (r3 <= 0) goto L6a
            if (r2 <= 0) goto L6a
            float r5 = (float) r2
            float r6 = (float) r3
            float r5 = r5 / r6
            double r5 = (double) r5
            double r5 = java.lang.Math.ceil(r5)
            int r5 = (int) r5
            r6 = r4
            r7 = r6
        L26:
            if (r7 >= r3) goto L68
            if (r2 <= 0) goto L68
            r8 = r1[r7]
            int r9 = r8.f39101c
            iz.g r10 = r8.f39099a
            long r11 = r10.f26512b
            int r11 = (int) r11
            int r9 = java.lang.Math.min(r9, r11)
            int r9 = java.lang.Math.max(r4, r9)
            int r11 = r8.f39102d
            int r9 = r9 - r11
            int r9 = java.lang.Math.min(r9, r5)
            int r9 = java.lang.Math.min(r2, r9)
            if (r9 <= 0) goto L4e
            int r11 = r8.f39102d
            int r11 = r11 + r9
            r8.f39102d = r11
            int r2 = r2 - r9
        L4e:
            int r9 = r8.f39101c
            long r10 = r10.f26512b
            int r10 = (int) r10
            int r9 = java.lang.Math.min(r9, r10)
            int r9 = java.lang.Math.max(r4, r9)
            int r10 = r8.f39102d
            int r9 = r9 - r10
            if (r9 <= 0) goto L65
            int r9 = r6 + 1
            r1[r6] = r8
            r6 = r9
        L65:
            int r7 = r7 + 1
            goto L26
        L68:
            r3 = r6
            goto L16
        L6a:
            f8.l r1 = new f8.l
            r2 = 8
            r1.<init>(r2)
            sr.z[] r0 = r0.m18648j()
            int r2 = r0.length
            r3 = r4
        L77:
            if (r3 >= r2) goto L85
            r5 = r0[r3]
            int r6 = r5.f39102d
            r5.m18669c(r6, r1)
            r5.f39102d = r4
            int r3 = r3 + 1
            goto L77
        L85:
            int r0 = r1.f22831b
            if (r0 <= 0) goto L98
            java.lang.Object r13 = r13.f36355c     // Catch: java.io.IOException -> L91
            sr.d r13 = (sr.C9486d) r13     // Catch: java.io.IOException -> L91
            r13.flush()     // Catch: java.io.IOException -> L91
            return
        L91:
            r13 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r13)
            throw r0
        L98:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p403qr.C8626f1.m17727B():void");
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: a */
    public void mo307a(InterfaceC5238g interfaceC5238g) {
        byte[] bArr = (byte[]) this.f36355c;
        AbstractC6502o abstractC6502o = (AbstractC6502o) this.f36354b;
        abstractC6502o.reset();
        byte[] bArr2 = ((C1388t0) interfaceC5238g).f5653a;
        if (bArr2.length > 64) {
            abstractC6502o.mo11227e(0, bArr2.length, bArr2);
            abstractC6502o.mo11225c(0, bArr);
            for (int i11 = this.f36353a; i11 < bArr.length; i11++) {
                bArr[i11] = 0;
            }
        } else {
            System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
            for (int length = bArr2.length; length < bArr.length; length++) {
                bArr[length] = 0;
            }
        }
        byte[] bArr3 = new byte[bArr.length];
        this.f36356d = bArr3;
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        for (int i12 = 0; i12 < bArr.length; i12++) {
            bArr[i12] = (byte) (bArr[i12] ^ 54);
        }
        int i13 = 0;
        while (true) {
            byte[] bArr4 = (byte[]) this.f36356d;
            if (i13 >= bArr4.length) {
                abstractC6502o.mo11227e(0, bArr.length, bArr);
                return;
            } else {
                bArr4[i13] = (byte) (bArr4[i13] ^ 92);
                i13++;
            }
        }
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: b */
    public String mo308b() {
        return ((AbstractC6502o) this.f36354b).mo11224b() + "/HMAC";
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: c */
    public int mo309c(int i11, byte[] bArr) {
        int i12 = this.f36353a;
        byte[] bArr2 = new byte[i12];
        AbstractC6502o abstractC6502o = (AbstractC6502o) this.f36354b;
        abstractC6502o.mo11225c(0, bArr2);
        byte[] bArr3 = (byte[]) this.f36356d;
        abstractC6502o.mo11227e(0, bArr3.length, bArr3);
        abstractC6502o.mo11227e(0, i12, bArr2);
        int iMo11225c = abstractC6502o.mo11225c(0, bArr);
        reset();
        return iMo11225c;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: d */
    public void mo310d(byte b9) {
        ((AbstractC6502o) this.f36354b).mo11226d(b9);
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: e */
    public void mo311e(int i11, int i12, byte[] bArr) {
        ((AbstractC6502o) this.f36354b).mo11227e(i11, i12, bArr);
    }

    @Override // h00.InterfaceC5261t
    /* JADX INFO: renamed from: f */
    public void mo535f(InterfaceC5262u interfaceC5262u) {
        if (!(interfaceC5262u instanceof C1385s0)) {
            throw new IllegalArgumentException("KDF parameters required for generator");
        }
        C1385s0 c1385s0 = (C1385s0) interfaceC5262u;
        this.f36355c = c1385s0.f5647b;
        this.f36356d = c1385s0.f5646a;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [h00.v, java.lang.Object] */
    @Override // h00.InterfaceC5261t
    /* JADX INFO: renamed from: h */
    public int mo537h(int i11, byte[] bArr) {
        int i12;
        int i13 = this.f36353a;
        ?? r1 = this.f36354b;
        if (i11 <= 0) {
            throw new IllegalArgumentException("len must be > 0");
        }
        if (bArr.length - i11 < 0) {
            throw new C5231c0("output buffer too small");
        }
        byte[] bArr2 = new byte[i13];
        byte[] bArr3 = new byte[4];
        r1.reset();
        int i14 = 1;
        int i15 = 0;
        if (i11 > i13) {
            while (true) {
                m17722g(i14, bArr3);
                r1.mo11227e(0, 4, bArr3);
                byte[] bArr4 = (byte[]) this.f36355c;
                r1.mo11227e(0, bArr4.length, bArr4);
                byte[] bArr5 = (byte[]) this.f36356d;
                r1.mo11227e(0, bArr5.length, bArr5);
                r1.mo11225c(0, bArr2);
                System.arraycopy(bArr2, 0, bArr, i15, i13);
                i15 += i13;
                i12 = i14 + 1;
                if (i14 >= i11 / i13) {
                    break;
                }
                i14 = i12;
            }
            i14 = i12;
        }
        if (i15 < i11) {
            m17722g(i14, bArr3);
            r1.mo11227e(0, 4, bArr3);
            byte[] bArr6 = (byte[]) this.f36355c;
            r1.mo11227e(0, bArr6.length, bArr6);
            byte[] bArr7 = (byte[]) this.f36356d;
            r1.mo11227e(0, bArr7.length, bArr7);
            r1.mo11225c(0, bArr2);
            System.arraycopy(bArr2, 0, bArr, i15, i11 - i15);
        }
        return i11;
    }

    /* JADX INFO: renamed from: i */
    public void m17728i(int i11, int i12) {
        int i13;
        C7531k c7531k;
        int[] iArr = (int[]) this.f36356d;
        boolean z9 = iArr == null;
        if (i11 != 0 || z9) {
            if (i11 < 0) {
                throw new RuntimeException("shouldn't happen");
            }
            if (z9 || i12 >= iArr.length) {
                int i14 = i12 + 1;
                C7533m c7533m = new C7533m(i14);
                int[] iArr2 = new int[i14];
                Arrays.fill(iArr2, -1);
                if (!z9) {
                    C7533m c7533m2 = (C7533m) this.f36355c;
                    int length = c7533m2.f31438b.length;
                    for (int i15 = 0; i15 < length; i15++) {
                        C7531k c7531kM16066d = c7533m2.m16066d(i15);
                        if (c7531kM16066d != null) {
                            C7531k[] c7531kArr = c7533m.f31438b;
                            c7533m.m17678c();
                            c7533m.f31439c = -1;
                            try {
                                int i16 = c7531kM16066d.f31435a;
                                c7531kArr[i16] = c7531kM16066d;
                                if (i16 > 0 && (c7531k = c7531kArr[(i13 = i16 - 1)]) != null && c7531k.m16058c() == 2) {
                                    c7531kArr[i13] = null;
                                }
                                if (c7531kM16066d.m16058c() == 2) {
                                    c7531kArr[i16 + 1] = null;
                                }
                            } catch (ArrayIndexOutOfBoundsException unused) {
                                throw new IllegalArgumentException("spec.getReg() out of range");
                            }
                        }
                    }
                    int[] iArr3 = (int[]) this.f36356d;
                    System.arraycopy(iArr3, 0, iArr2, 0, iArr3.length);
                }
                this.f36355c = c7533m;
                this.f36356d = iArr2;
            }
        }
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: k */
    public int mo314k() {
        return this.f36353a;
    }

    /* JADX INFO: renamed from: l */
    public void m17729l(int i11, EnumC6136m enumC6136m, C7531k c7531k) {
        if (enumC6136m == EnumC6136m.START) {
            throw new RuntimeException("shouldn't happen");
        }
        int i12 = ((int[]) this.f36356d)[c7531k.f31435a];
        if (i12 >= 0) {
            ((AbstractC6137n) ((ArrayList) this.f36354b).get(i12)).getClass();
            if (i11 == 0) {
                throw null;
            }
        }
        int i13 = c7531k.f31435a;
        C7531k c7531kM17724n = m17724n(c7531k);
        m17728i(i11, i13);
        if (((int[]) this.f36356d)[i13] >= 0) {
            return;
        }
        ArrayList arrayList = (ArrayList) this.f36354b;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
        }
        C7533m c7533m = (C7533m) this.f36355c;
        c7533m.getClass();
        try {
            c7533m.f31438b[c7531kM17724n.f31435a] = null;
            c7533m.f31439c = -1;
            arrayList.set(size, null);
            this.f36353a++;
            for (int i14 = size - 1; i14 >= 0; i14--) {
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new IllegalArgumentException("bogus reg");
        }
    }

    /* JADX INFO: renamed from: m */
    public void m17730m(boolean z9, C9508z c9508z, C5906g c5906g, boolean z11) {
        AbstractC12580pf.m22112i(c5906g, TextConst.KEY_PARAM_SOURCE);
        int iMin = Math.min(c9508z.f39101c, ((C9508z) c9508z.f39105g.f36356d).f39101c);
        C5906g c5906g2 = c9508z.f39099a;
        boolean z12 = c5906g2.f26512b > 0;
        int i11 = (int) c5906g.f26512b;
        if (z12 || iMin < i11) {
            if (!z12 && iMin > 0) {
                c9508z.m18668b(iMin, c5906g, false);
            }
            c5906g2.mo2966g(c5906g, (int) c5906g.f26512b);
            c9508z.f39104f = z9 | c9508z.f39104f;
        } else {
            c9508z.m18668b(i11, c5906g, z9);
        }
        if (z11) {
            try {
                ((C9486d) this.f36355c).flush();
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public int m17731p() {
        Paint.Cap strokeCap = ((Paint) this.f36354b).getStrokeCap();
        int i11 = strokeCap == null ? -1 : AbstractC7049g.f30174a[strokeCap.ordinal()];
        if (i11 == 1) {
            return 0;
        }
        if (i11 != 2) {
            return i11 != 3 ? 0 : 2;
        }
        return 1;
    }

    /* JADX INFO: renamed from: q */
    public int m17732q() {
        Paint.Join strokeJoin = ((Paint) this.f36354b).getStrokeJoin();
        int i11 = strokeJoin == null ? -1 : AbstractC7049g.f30175b[strokeJoin.ordinal()];
        if (i11 == 1) {
            return 0;
        }
        if (i11 != 2) {
            return i11 != 3 ? 0 : 1;
        }
        return 2;
    }

    /* JADX INFO: renamed from: r */
    public C8664s0 m17733r(String str, String str2, String str3, ArrayList arrayList, ArrayList arrayList2) {
        C8664s0 c8664s0;
        AbstractC12580pf.m22108e(!AbstractC12562of.m22086a(str), "missing metric name");
        synchronized (this.f36354b) {
            try {
                if (((HashSet) this.f36355c).contains(str)) {
                    throw new IllegalStateException("Metric with name " + str + " already exists");
                }
                int i11 = this.f36353a;
                int i12 = i11 + 1;
                C8664s0[] c8664s0Arr = (C8664s0[]) this.f36356d;
                if (i12 == c8664s0Arr.length) {
                    this.f36356d = (C8664s0[]) Arrays.copyOf(c8664s0Arr, c8664s0Arr.length + 5);
                }
                c8664s0 = new C8664s0(i11, str, arrayList, arrayList2);
                ((C8664s0[]) this.f36356d)[i11] = c8664s0;
                ((HashSet) this.f36355c).add(str);
                this.f36353a++;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c8664s0;
    }

    @Override // h00.InterfaceC5227a0
    public void reset() {
        AbstractC6502o abstractC6502o = (AbstractC6502o) this.f36354b;
        abstractC6502o.reset();
        byte[] bArr = (byte[]) this.f36355c;
        abstractC6502o.mo11227e(0, bArr.length, bArr);
    }

    /* JADX INFO: renamed from: s */
    public void m17734s(float f11) {
        ((Paint) this.f36354b).setAlpha((int) Math.rint(f11 * 255.0f));
    }

    /* JADX INFO: renamed from: t */
    public void m17735t(int i11) {
        if (this.f36353a == i11) {
            return;
        }
        this.f36353a = i11;
        C7060l0.f30203a.m15302a((Paint) this.f36354b, i11);
    }

    /* JADX INFO: renamed from: u */
    public void m17736u(long j11) {
        ((Paint) this.f36354b).setColor(AbstractC7044d0.m15280t(j11));
    }

    /* JADX INFO: renamed from: v */
    public void m17737v(C7057k c7057k) {
        this.f36356d = c7057k;
        ((Paint) this.f36354b).setColorFilter(c7057k != null ? c7057k.f30197a : null);
    }

    /* JADX INFO: renamed from: w */
    public void m17738w(Shader shader) {
        this.f36355c = shader;
        ((Paint) this.f36354b).setShader(shader);
    }

    /* JADX INFO: renamed from: x */
    public void m17739x(int i11) {
        Paint.Cap cap;
        Paint paint = (Paint) this.f36354b;
        if (i11 == 2) {
            cap = Paint.Cap.SQUARE;
        } else if (i11 == 1) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = i11 == 0 ? Paint.Cap.BUTT : Paint.Cap.BUTT;
        }
        paint.setStrokeCap(cap);
    }

    /* JADX INFO: renamed from: y */
    public void m17740y(int i11) {
        Paint.Join join;
        Paint paint = (Paint) this.f36354b;
        if (i11 == 0) {
            join = Paint.Join.MITER;
        } else if (i11 == 2) {
            join = Paint.Join.BEVEL;
        } else {
            join = i11 == 1 ? Paint.Join.ROUND : Paint.Join.MITER;
        }
        paint.setStrokeJoin(join);
    }

    /* JADX INFO: renamed from: z */
    public void m17741z(int i11) {
        ((Paint) this.f36354b).setStyle(i11 == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    public C8626f1(AbstractC6502o abstractC6502o) {
        this.f36355c = new byte[64];
        this.f36356d = new byte[64];
        this.f36354b = abstractC6502o;
        this.f36353a = abstractC6502o.mo11228i();
    }

    public C8626f1(Paint paint) {
        this.f36354b = paint;
        this.f36353a = 3;
    }

    public C8626f1(int i11, EnumC4052c enumC4052c, InterfaceC4387j interfaceC4387j, CoroutineContext coroutineContext) {
        this.f36354b = interfaceC4387j;
        this.f36353a = i11;
        this.f36355c = enumC4052c;
        this.f36356d = coroutineContext;
    }
}
