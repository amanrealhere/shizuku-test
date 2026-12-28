package je;

import android.content.Context;
import android.util.Log;
import aq.C0749s;
import b50.AbstractC1062b;
import c10.AbstractC1333b;
import c10.AbstractC1393v;
import c10.C1347f1;
import c10.C1384s;
import c10.C1399x;
import c10.C1402y;
import ca.C1612j;
import ca.C1615m;
import com.samsung.ai_select_object_detection.Yolov11Ncnn;
import h00.AbstractC5254o;
import h00.C5248l;
import h00.C5250m;
import h00.C5258q;
import h00.InterfaceC5238g;
import h00.InterfaceC5256p;
import j20.AbstractC5996a0;
import j20.AbstractC6013p;
import j20.C6014q;
import j20.InterfaceC5995a;
import java.io.InputStream;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Vector;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import p255k1.AbstractC6258e;
import p255k1.C6274u;
import p255k1.EnumC6272s;
import p257k3.AbstractC6317a;
import p492v0.C10629d;
import p522w9.AbstractC11246pc;
import p522w9.AbstractC11345v0;
import p578y9.AbstractC12687ve;
import p591yo.C12817a;
import p600z.AbstractC12934d0;
import p600z.C12957x;

/* JADX INFO: renamed from: je.a */
/* JADX INFO: loaded from: classes.dex */
public final class C6146a implements InterfaceC5256p {

    /* JADX INFO: renamed from: d */
    public static volatile C6146a f27437d;

    /* JADX INFO: renamed from: a */
    public boolean f27438a;

    /* JADX INFO: renamed from: b */
    public Object f27439b;

    /* JADX INFO: renamed from: c */
    public Object f27440c;

    public C6146a(int i11) {
        switch (i11) {
            case 4:
                long[] jArr = AbstractC12934d0.f47848a;
                this.f27439b = new C12957x();
                this.f27440c = new C10629d(new Function0[16]);
                break;
            case 5:
            default:
                this.f27439b = new Object();
                break;
            case 6:
                this.f27439b = new Object();
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m13924b(C6146a c6146a) {
        ((C12957x) c6146a.f27439b).m22486a();
        int i11 = 0;
        c6146a.f27438a = false;
        C10629d c10629d = (C10629d) c6146a.f27440c;
        int i12 = c10629d.f42457c;
        if (i12 > 0) {
            Object[] objArr = c10629d.f42455a;
            do {
                ((Function0) objArr[i11]).invoke();
                i11++;
            } while (i11 < i12);
        }
        c10629d.m19935h();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[LOOP:0: B:5:0x000f->B:19:0x0060, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0063 A[SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static final void m13925c(C6146a c6146a) {
        C12957x c12957x = (C12957x) c6146a.f27439b;
        Object[] objArr = c12957x.f47922b;
        long[] jArr = c12957x.f47921a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j11 = jArr[i11];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j11) < 128) {
                            C6274u c6274u = (C6274u) objArr[(i11 << 3) + i13];
                            c6274u.getClass();
                            EnumC6272s enumC6272s = (EnumC6272s) ((C12957x) AbstractC6258e.m14083E(c6274u).f27439b).m22490e(c6274u);
                            if (enumC6272s == null) {
                                AbstractC12687ve.m22204c("committing a node that was not updated in the current transaction");
                                throw null;
                            }
                            c6274u.f27739h2 = enumC6272s;
                        }
                        j11 >>= 8;
                    }
                    if (i12 == 8) {
                        if (i11 != length) {
                            i11++;
                        }
                    }
                } else if (i11 != length) {
                    i11++;
                }
            }
        }
        c12957x.m22486a();
        c6146a.f27438a = false;
        ((C10629d) c6146a.f27440c).m19935h();
    }

    @Override // h00.InterfaceC5256p
    /* JADX INFO: renamed from: a */
    public void mo208a(boolean z9, InterfaceC5238g interfaceC5238g) {
        this.f27438a = z9;
        SecureRandom secureRandomM12722b = null;
        if (z9) {
            if (interfaceC5238g instanceof C1347f1) {
                C1347f1 c1347f1 = (C1347f1) interfaceC5238g;
                secureRandomM12722b = c1347f1.f5521a;
                interfaceC5238g = c1347f1.f5522b;
            }
            this.f27439b = (C1399x) interfaceC5238g;
            if (secureRandomM12722b == null) {
                secureRandomM12722b = AbstractC5254o.m12722b();
            } else {
                ThreadLocal threadLocal = AbstractC5254o.f24432a;
            }
        } else {
            this.f27439b = (C1402y) interfaceC5238g;
        }
        this.f27440c = secureRandomM12722b;
        AbstractC11345v0.m20592a("ECNR", (AbstractC1393v) this.f27439b, z9);
        AbstractC5254o.m12721a();
    }

    /* JADX INFO: renamed from: d */
    public void m13926d() {
        ((StringBuilder) this.f27439b).append((CharSequence) "\n");
        this.f27438a = true;
    }

    /* JADX INFO: renamed from: e */
    public boolean m13927e(Context context) {
        Vector vector = (Vector) this.f27440c;
        try {
            vector.clear();
            InputStream inputStreamOpen = context.getAssets().open("ai-select.txt");
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            inputStreamOpen.close();
            Collections.addAll(vector, new String(bArr).split("\r\n"));
            Log.i("a", "label size: " + vector.size());
            return true;
        } catch (Exception e2) {
            Log.e("a", e2.getMessage());
            return false;
        }
    }

    @Override // h00.InterfaceC5256p
    /* JADX INFO: renamed from: f */
    public BigInteger[] mo213f(byte[] bArr) {
        BigInteger bigIntegerM2606d;
        C5250m c5250m;
        BigInteger bigIntegerMod;
        if (!this.f27438a) {
            throw new IllegalStateException("not initialised for signing");
        }
        BigInteger order = getOrder();
        BigInteger bigInteger = new BigInteger(1, bArr);
        C1399x c1399x = (C1399x) ((AbstractC1393v) this.f27439b);
        if (bigInteger.compareTo(order) >= 0) {
            throw new C5258q("input too large for ECNR key");
        }
        do {
            C1384s c1384s = c1399x.f5659b;
            SecureRandom secureRandomM12722b = (SecureRandom) this.f27440c;
            c1384s.f5643d.bitLength();
            if (secureRandomM12722b == null) {
                secureRandomM12722b = AbstractC5254o.m12722b();
            } else {
                ThreadLocal threadLocal = AbstractC5254o.f24432a;
            }
            AbstractC11246pc.m20524a(c1384s.f5640a);
            ((C5248l) AbstractC5254o.f24436e.get()).getClass();
            BigInteger bigInteger2 = c1384s.f5643d;
            int iBitLength = bigInteger2.bitLength();
            int i11 = iBitLength >>> 2;
            while (true) {
                bigIntegerM2606d = AbstractC1062b.m2606d(iBitLength, secureRandomM12722b);
                if (bigIntegerM2606d.compareTo(InterfaceC5995a.f26860y0) >= 0 && bigIntegerM2606d.compareTo(bigInteger2) < 0 && AbstractC5996a0.m13716l(bigIntegerM2606d) >= i11) {
                    break;
                }
            }
            c5250m = new C5250m(new C1402y(new C6014q(0).m13743w(c1384s.f5642c, bigIntegerM2606d), c1384s), new C1399x(bigIntegerM2606d, c1384s));
            AbstractC6013p abstractC6013p = ((C1402y) ((AbstractC1333b) c5250m.f24428a)).f5684c;
            abstractC6013p.m13806b();
            bigIntegerMod = abstractC6013p.f26912b.mo13729L().add(bigInteger).mod(order);
        } while (bigIntegerMod.equals(InterfaceC5995a.f26859x0));
        return new BigInteger[]{bigIntegerMod, ((C1399x) ((AbstractC1333b) c5250m.f24429b)).f5673c.subtract(bigIntegerMod.multiply(c1399x.f5673c)).mod(order)};
    }

    @Override // h00.InterfaceC5256p
    /* JADX INFO: renamed from: g */
    public boolean mo214g(BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        if (this.f27438a) {
            throw new IllegalStateException("not initialised for verifying");
        }
        C1402y c1402y = (C1402y) ((AbstractC1393v) this.f27439b);
        C1384s c1384s = c1402y.f5659b;
        BigInteger bigInteger3 = c1384s.f5643d;
        int iBitLength = bigInteger3.bitLength();
        BigInteger bigInteger4 = new BigInteger(1, bArr);
        if (bigInteger4.bitLength() > iBitLength) {
            throw new C5258q("input too large for ECNR key.");
        }
        BigInteger bigInteger5 = c1384s.f5643d;
        BigInteger bigIntegerMod = null;
        if (bigInteger.compareTo(InterfaceC5995a.f26860y0) >= 0 && bigInteger.compareTo(bigInteger5) < 0 && bigInteger2.compareTo(InterfaceC5995a.f26859x0) >= 0 && bigInteger2.compareTo(bigInteger5) < 0) {
            AbstractC6013p abstractC6013pM13816p = AbstractC5996a0.m13711J(c1384s.f5642c, bigInteger2, c1402y.f5684c, bigInteger).m13816p();
            if (!abstractC6013pM13816p.m13813l()) {
                abstractC6013pM13816p.m13806b();
                bigIntegerMod = bigInteger.subtract(abstractC6013pM13816p.f26912b.mo13729L()).mod(bigInteger5);
            }
        }
        return bigIntegerMod != null && bigIntegerMod.equals(bigInteger4.mod(bigInteger3));
    }

    @Override // h00.InterfaceC5256p
    public BigInteger getOrder() {
        return ((AbstractC1393v) this.f27439b).f5659b.f5643d;
    }

    /* JADX INFO: renamed from: h */
    public void m13928h() {
        Yolov11Ncnn yolov11Ncnn = (Yolov11Ncnn) this.f27439b;
        if (yolov11Ncnn != null) {
            long j11 = yolov11Ncnn.f8361a;
            if (j11 != 0) {
                yolov11Ncnn.release(j11);
                yolov11Ncnn.f8361a = 0L;
            }
            this.f27439b = null;
        }
        Yolov11Ncnn yolov11Ncnn2 = new Yolov11Ncnn();
        yolov11Ncnn2.f8361a = 0L;
        long jCurrentTimeMillis = System.currentTimeMillis();
        AtomicBoolean atomicBoolean = Yolov11Ncnn.f8360b;
        if (!atomicBoolean.get() && atomicBoolean.compareAndSet(false, true)) {
            try {
                System.loadLibrary("yolov11ncnn");
            } catch (Throwable th2) {
                throw new RuntimeException("Load yolov11ncnn.so failed, please check it exists in apk file.", th2);
            }
        }
        Log.i("YOLO", "library load elapse " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        yolov11Ncnn2.f8361a = yolov11Ncnn2.init();
        Log.i("YOLO", "modle load elapse " + (System.currentTimeMillis() - jCurrentTimeMillis2) + " ms");
        this.f27439b = yolov11Ncnn2;
    }

    /* JADX INFO: renamed from: i */
    public void m13929i() {
        StringBuilder sb2 = (StringBuilder) this.f27440c;
        int length = sb2.length();
        if (length == 0) {
            throw new IllegalArgumentException(" Outdent() without matching Indent().");
        }
        sb2.setLength(length - 2);
    }

    /* JADX INFO: renamed from: j */
    public void m13930j(CharSequence charSequence) {
        StringBuilder sb2 = (StringBuilder) this.f27439b;
        if (this.f27438a) {
            this.f27438a = false;
            sb2.append((CharSequence) this.f27440c);
        }
        sb2.append(charSequence);
    }

    /* JADX INFO: renamed from: k */
    public void m13931k(C0749s c0749s) {
        boolean z9;
        synchronized (this.f27439b) {
            if (((C0749s) this.f27440c) != null) {
                throw new C12817a("SpacCancellationSignal is already bound to a request. Create one signal per request.");
            }
            this.f27440c = c0749s;
            z9 = this.f27438a;
        }
        if (z9) {
            try {
                c0749s.invoke("Request cancelled by caller");
            } catch (Exception e2) {
                AbstractC6317a.m14176t("Cancellation listener failed: ", e2.getMessage(), "SpacCancellationSignal", e2);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m13932l(ScheduledFuture scheduledFuture) {
        boolean z9;
        synchronized (this.f27439b) {
            try {
                z9 = this.f27438a;
                if (!z9) {
                    this.f27440c = scheduledFuture;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z9) {
            scheduledFuture.cancel(false);
        }
    }

    /* JADX INFO: renamed from: m */
    public void m13933m(C1612j c1612j) {
        synchronized (this.f27439b) {
            try {
                if (((ArrayDeque) this.f27440c) == null) {
                    this.f27440c = new ArrayDeque();
                }
                ((ArrayDeque) this.f27440c).add(c1612j);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public void m13934n(C1615m c1615m) {
        C1612j c1612j;
        synchronized (this.f27439b) {
            if (((ArrayDeque) this.f27440c) != null && !this.f27438a) {
                this.f27438a = true;
                while (true) {
                    synchronized (this.f27439b) {
                        try {
                            c1612j = (C1612j) ((ArrayDeque) this.f27440c).poll();
                            if (c1612j == null) {
                                this.f27438a = false;
                                return;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    c1612j.m3455a(c1615m);
                }
            }
        }
    }

    public C6146a(StringBuilder sb2) {
        this.f27440c = new StringBuilder();
        this.f27438a = false;
        this.f27439b = sb2;
    }

    public C6146a(Object obj) {
        this.f27439b = obj;
    }
}
