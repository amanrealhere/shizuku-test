package p334o2;

import ag.C0255a;
import android.graphics.Typeface;
import android.util.Log;
import android.util.SparseArray;
import androidx.collection.LongSparseArray;
import androidx.recyclerview.widget.RecyclerView;
import aq.C0726b0;
import aq.C0731e;
import bd.C1106b;
import bo.C1148c;
import c10.C1351h;
import c10.C1357j;
import c10.C1360k;
import c10.C1363l;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sesl.token.SeslTokenTypography;
import h00.AbstractC5254o;
import h00.C5236f;
import h00.C5248l;
import h00.C5250m;
import h00.InterfaceC5228b;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.Type;
import java.math.BigInteger;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Stack;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.jvm.internal.AbstractC6405j;
import md.C7247b;
import mu.AbstractC7329l;
import p003a2.InterfaceC0052r;
import p004a3.AbstractC0073a;
import p083d4.InterfaceC3867d;
import p099dq.AbstractC4012c;
import p124en.C4275b;
import p145fb.InterfaceC4720a;
import p20.C8114d;
import p306m8.C7238b;
import p328nw.InterfaceC7675n;
import p328nw.InterfaceC7676o;
import p339o8.C7834b;
import p359ow.C8056e;
import p359ow.C8057f;
import p359ow.C8058g;
import p370p8.C8194i;
import p370p8.C8198m;
import p376pp.C8243b;
import p376pp.C8245d;
import p410qz.AbstractC8792t;
import p410qz.C8770l1;
import p410qz.C8807y0;
import p410qz.InterfaceC8753g;
import p420ra.C8930b;
import p430rr.AbstractC9023h1;
import p430rr.C9034i5;
import p430rr.C9048k5;
import p430rr.InterfaceC9041j5;
import p430rr.InterfaceC9053l3;
import p430rr.InterfaceC9083p5;
import p430rr.RunnableC8972a;
import p430rr.RunnableC9003e2;
import p476uc.C10367b;
import p489uw.C10469b;
import p489uw.C10473f;
import p492v0.C10629d;
import p504vm.C10762a;
import p511vw.AbstractC10817d;
import p511vw.C10849z;
import p517w1.C10901f;
import p522w9.AbstractC11246pc;
import p524wc.C11439d;
import p524wc.C11440e;
import p545x9.AbstractC11879s9;
import p554xk.C12033a;
import p578y9.AbstractC12580pf;
import p617zp.InterfaceC13169a;
import q00.AbstractC8471a;
import q00.AbstractC8476f;
import r50.C8864h;
import r50.C8892x;
import r50.InterfaceC8860f;
import sy.AbstractC9575m;
import sy.C9586x;
import t00.C9699a;
import zw.C13194f;

/* JADX INFO: renamed from: o2.n */
/* JADX INFO: loaded from: classes.dex */
public class C7783n implements InterfaceC7675n, InterfaceC3867d, InterfaceC5228b, InterfaceC8860f, InterfaceC4720a, InterfaceC9053l3, InterfaceC13169a {

    /* JADX INFO: renamed from: a */
    public Object f32546a;

    public /* synthetic */ C7783n(Object obj) {
        this.f32546a = obj;
    }

    /* JADX INFO: renamed from: r */
    public static int m16456r(int i11) {
        if (i11 < 128) {
            return 1;
        }
        int i12 = 2;
        while (true) {
            i11 >>>= 8;
            if (i11 == 0) {
                return i12;
            }
            i12++;
        }
    }

    /* JADX INFO: renamed from: t */
    public static int m16457t(int i11, boolean z9) {
        return m16456r(i11) + (z9 ? 1 : 0) + i11;
    }

    /* JADX INFO: renamed from: v */
    public static int m16458v(int i11) {
        if (i11 < 31) {
            return 1;
        }
        int i12 = 2;
        while (true) {
            i11 >>>= 7;
            if (i11 == 0) {
                return i12;
            }
            i12++;
        }
    }

    /* JADX INFO: renamed from: A */
    public AbstractC9575m m16459A(String key, AbstractC9575m element) {
        AbstractC6405j.m14278f(key, "key");
        AbstractC6405j.m14278f(element, "element");
        return (AbstractC9575m) ((LinkedHashMap) this.f32546a).put(key, element);
    }

    @Override // p617zp.InterfaceC13169a
    /* JADX INFO: renamed from: B */
    public void mo14224B(C1148c c1148c, C10762a c10762a, C0731e c0731e) {
        AbstractC4012c.m11452d("AwaitingSetupAck", "Received Chunk on state: AwaitingSetupAck", null);
        throw new C8245d("Received Chunk on state: AwaitingSetupAck", 800300, 0);
    }

    /* JADX INFO: renamed from: C */
    public void m16460C() {
        C10629d c10629d = (C10629d) this.f32546a;
        int i11 = 0;
        while (i11 < c10629d.f42457c) {
            C10901f c10901f = (C10901f) c10629d.f42455a[i11];
            if (c10901f.f43459b.f22173Y) {
                i11++;
                c10901f.m16460C();
            } else {
                c10901f.m20293P();
                c10629d.m19942o(i11);
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public void m16461D(int i11) throws IOException {
        ((OutputStream) this.f32546a).write(i11);
    }

    /* JADX INFO: renamed from: E */
    public void m16462E(byte[] bArr, int i11, int i12) throws IOException {
        ((OutputStream) this.f32546a).write(bArr, i11, i12);
    }

    /* JADX INFO: renamed from: F */
    public void m16463F(int i11) throws IOException {
        OutputStream outputStream = (OutputStream) this.f32546a;
        if (i11 < 128) {
            outputStream.write(i11);
            return;
        }
        int i12 = 5;
        byte[] bArr = new byte[5];
        while (true) {
            int i13 = i12 - 1;
            bArr[i13] = (byte) i11;
            i11 >>>= 8;
            if (i11 == 0) {
                int i14 = i12 - 2;
                bArr[i14] = (byte) ((5 - i13) | 128);
                outputStream.write(bArr, i14, 6 - i13);
                return;
            }
            i12 = i13;
        }
    }

    /* JADX INFO: renamed from: G */
    public void mo16464G(InterfaceC8753g[] interfaceC8753gArr) {
        for (InterfaceC8753g interfaceC8753g : interfaceC8753gArr) {
            interfaceC8753g.mo2505f().mo17940r(this, true);
        }
    }

    /* JADX INFO: renamed from: H */
    public void m16465H(int i11, boolean z9, byte[] bArr) throws IOException {
        m16468L(i11, z9);
        m16463F(bArr.length);
        m16462E(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: I */
    public void m16466I(boolean z9, int i11, InterfaceC8753g[] interfaceC8753gArr) throws IOException {
        m16468L(i11, z9);
        m16461D(128);
        mo16464G(interfaceC8753gArr);
        m16461D(0);
        m16461D(0);
    }

    /* JADX INFO: renamed from: J */
    public void m16467J(int i11, int i12) throws IOException {
        OutputStream outputStream = (OutputStream) this.f32546a;
        if (i12 < 31) {
            outputStream.write(i11 | i12);
            return;
        }
        byte[] bArr = new byte[6];
        int i13 = 5;
        bArr[5] = (byte) (i12 & 127);
        while (i12 > 127) {
            i12 >>>= 7;
            i13--;
            bArr[i13] = (byte) ((i12 & 127) | 128);
        }
        int i14 = i13 - 1;
        bArr[i14] = (byte) (i11 | 31);
        outputStream.write(bArr, i14, 6 - i14);
    }

    @Override // h00.InterfaceC5228b
    /* JADX INFO: renamed from: K */
    public void mo2525K(C5236f c5236f) {
        C1351h c1351h = (C1351h) c5236f;
        this.f32546a = c1351h;
        AbstractC11246pc.m20525b(c1351h.f5527c.f5535b);
        C1357j c1357j = ((C1351h) this.f32546a).f5527c;
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    /* JADX INFO: renamed from: L */
    public void m16468L(int i11, boolean z9) throws IOException {
        if (z9) {
            m16461D(i11);
        }
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: M */
    public InterfaceC7676o mo422M(C10473f c10473f) {
        String strM19776b = c10473f.m19776b();
        if ("data".equals(strM19776b) || "filePartClassNames".equals(strM19776b)) {
            return new C8057f(this, 0);
        }
        if ("strings".equals(strM19776b)) {
            return new C8057f(this, 1);
        }
        return null;
    }

    /* JADX INFO: renamed from: N */
    public void mo16469N(AbstractC8792t abstractC8792t) {
        abstractC8792t.mo17940r(this, true);
    }

    /* JADX INFO: renamed from: O */
    public void mo16470O(AbstractC8792t[] abstractC8792tArr) {
        for (AbstractC8792t abstractC8792t : abstractC8792tArr) {
            abstractC8792t.mo17940r(this, true);
        }
    }

    @Override // p430rr.InterfaceC9053l3
    /* JADX INFO: renamed from: a */
    public Object mo12372a() {
        Object obj;
        InterfaceC9041j5 interfaceC9041j5 = (InterfaceC9041j5) this.f32546a;
        C9048k5 c9048k5 = C9048k5.f37567d;
        synchronized (c9048k5) {
            try {
                C9034i5 c9034i5 = (C9034i5) c9048k5.f37568a.get(interfaceC9041j5);
                if (c9034i5 == null) {
                    c9034i5 = new C9034i5(interfaceC9041j5.create());
                    c9048k5.f37568a.put(interfaceC9041j5, c9034i5);
                }
                ScheduledFuture scheduledFuture = c9034i5.f37486c;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                    c9034i5.f37486c = null;
                }
                c9034i5.f37485b++;
                obj = c9034i5.f37484a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }

    @Override // p083d4.InterfaceC3867d
    /* JADX INFO: renamed from: b */
    public boolean mo878b(float f11) {
        int i11;
        int i12;
        RecyclerView recyclerView = (RecyclerView) this.f32546a;
        if (recyclerView.f2794j2.mo1735f()) {
            i12 = (int) f11;
            i11 = 0;
        } else if (recyclerView.f2794j2.mo1733e()) {
            i11 = (int) f11;
            i12 = 0;
        } else {
            i11 = 0;
            i12 = 0;
        }
        if (i11 == 0 && i12 == 0) {
            return false;
        }
        recyclerView.m1801R0();
        return recyclerView.m1804T(i11, i12, 0, EnumC1814f0.EDITION_MAX_VALUE);
    }

    @Override // r50.InterfaceC8860f
    /* JADX INFO: renamed from: c */
    public Type mo16471c() {
        return (Type) this.f32546a;
    }

    @Override // p430rr.InterfaceC9053l3
    /* JADX INFO: renamed from: d */
    public void mo12373d(Object obj) {
        InterfaceC9041j5 interfaceC9041j5 = (InterfaceC9041j5) this.f32546a;
        C9048k5 c9048k5 = C9048k5.f37567d;
        synchronized (c9048k5) {
            try {
                C9034i5 c9034i5 = (C9034i5) c9048k5.f37568a.get(interfaceC9041j5);
                if (c9034i5 == null) {
                    throw new IllegalArgumentException("No cached instance found for " + interfaceC9041j5);
                }
                AbstractC12580pf.m22108e(obj == c9034i5.f37484a, "Releasing the wrong instance");
                AbstractC12580pf.m22117n("Refcount has already reached zero", c9034i5.f37485b > 0);
                int i11 = c9034i5.f37485b - 1;
                c9034i5.f37485b = i11;
                if (i11 == 0) {
                    AbstractC12580pf.m22117n("Destroy task already scheduled", c9034i5.f37486c == null);
                    if (c9048k5.f37570c == null) {
                        c9048k5.f37569b.getClass();
                        c9048k5.f37570c = Executors.newSingleThreadScheduledExecutor(AbstractC9023h1.m18317d("grpc-shared-destroyer-%d"));
                    }
                    c9034i5.f37486c = c9048k5.f37570c.schedule(new RunnableC9003e2(new RunnableC8972a(c9048k5, c9034i5, interfaceC9041j5, obj, 3)), 1L, TimeUnit.SECONDS);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // r50.InterfaceC8860f
    /* JADX INFO: renamed from: e */
    public Object mo16472e(C8892x c8892x) {
        C8864h c8864h = new C8864h(c8892x);
        c8892x.mo18138l(new C8056e(7, c8864h));
        return c8864h;
    }

    @Override // p083d4.InterfaceC3867d
    /* JADX INFO: renamed from: f */
    public float mo879f() {
        float f11;
        RecyclerView recyclerView = (RecyclerView) this.f32546a;
        if (recyclerView.f2794j2.mo1735f()) {
            f11 = recyclerView.f2744V2;
        } else {
            if (!recyclerView.f2794j2.mo1733e()) {
                return 0.0f;
            }
            f11 = recyclerView.f2740U2;
        }
        return -f11;
    }

    @Override // p083d4.InterfaceC3867d
    /* JADX INFO: renamed from: g */
    public void mo880g() {
        ((RecyclerView) this.f32546a).m1801R0();
    }

    /* JADX INFO: renamed from: h */
    public C4275b m16473h(C7238b c7238b) throws IOException {
        C7834b c7834b = (C7834b) this.f32546a;
        URL url = (URL) c7238b.f30697b;
        AbstractC11879s9.m21257a("CctTransportBackend", "Making request to: %s", url);
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(c7834b.f32653g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/2.3.3 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) c7238b.f30699d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    C7783n c7783n = c7834b.f32647a;
                    C8194i c8194i = (C8194i) c7238b.f30698c;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    C11439d c11439d = (C11439d) c7783n.f32546a;
                    C11440e c11440e = new C11440e(bufferedWriter, c11439d.f44347a, c11439d.f44348b, c11439d.f44349c, c11439d.f44350d);
                    c11440e.m20695e(c8194i);
                    c11440e.m20697g();
                    c11440e.f44352b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Log.i("TransportRuntime.".concat("CctTransportBackend"), AbstractC8471a.m17545f(responseCode, "Status Code: "));
                    Log.i("TransportRuntime.".concat("CctTransportBackend"), "Content-Type: " + httpURLConnection.getHeaderField("Content-Type"));
                    Log.i("TransportRuntime.".concat("CctTransportBackend"), "Content-Encoding: " + httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new C4275b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new C4275b(responseCode, (URL) null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            C4275b c4275b = new C4275b(responseCode, (URL) null, C8198m.m17303a(new BufferedReader(new InputStreamReader(gZIPInputStream))).f34632a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return c4275b;
                        } catch (Throwable th2) {
                            if (gZIPInputStream != null) {
                                try {
                                    gZIPInputStream.close();
                                } catch (Throwable unused) {
                                }
                            }
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        throw th3;
                    }
                } catch (Throwable th4) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable unused3) {
                    }
                    throw th4;
                }
            } catch (Throwable th5) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable unused4) {
                    }
                }
                throw th5;
            }
        } catch (ConnectException | UnknownHostException e2) {
            Log.e("TransportRuntime.".concat("CctTransportBackend"), "Couldn't open connection, returning with 500", e2);
            return new C4275b(500, (URL) null, 0L);
        } catch (IOException | C10367b e11) {
            Log.e("TransportRuntime.".concat("CctTransportBackend"), "Couldn't encode request, returning with 400", e11);
            return new C4275b(SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular, (URL) null, 0L);
        }
    }

    @Override // p617zp.InterfaceC13169a
    /* JADX INFO: renamed from: i */
    public void mo14226i(byte[] bArr, C10762a c10762a, C0255a c0255a) {
        AbstractC4012c.m11453e("AwaitingSetupAck", "Received Setup on state: AwaitingSetupAck");
        c0255a.invoke(bArr);
        String strM15670D = AbstractC7329l.m15670D(bArr, "", new C12033a(2), 30);
        if (!((HashMap) c10762a.f42939s).containsKey(strM15670D)) {
            throw new C8243b(800003, 6, AbstractC2834b.m8492i("Key Id: ", strM15670D), false);
        }
        c10762a.f42934b = strM15670D;
        C8114d c8114d = (C8114d) this.f32546a;
        c8114d.f34309b = new C8056e(27, c8114d);
    }

    /* JADX INFO: renamed from: j */
    public C9586x m16474j() {
        return new C9586x((LinkedHashMap) this.f32546a);
    }

    /* JADX INFO: renamed from: k */
    public boolean mo16475k(LongSparseArray longSparseArray, InterfaceC0052r interfaceC0052r, C9699a c9699a, boolean z9) {
        C10629d c10629d = (C10629d) this.f32546a;
        int i11 = c10629d.f42457c;
        if (i11 <= 0) {
            return false;
        }
        Object[] objArr = c10629d.f42455a;
        int i12 = 0;
        boolean z11 = false;
        do {
            z11 = ((C10901f) objArr[i12]).mo16475k(longSparseArray, interfaceC0052r, c9699a, z9) || z11;
            i12++;
        } while (i12 < i11);
        return z11;
    }

    /* JADX INFO: renamed from: l */
    public void mo16476l(C9699a c9699a) {
        C10629d c10629d = (C10629d) this.f32546a;
        int i11 = c10629d.f42457c;
        while (true) {
            i11--;
            if (-1 >= i11) {
                return;
            }
            if (((C10901f) c10629d.f42455a[i11]).f43460c.f267b == 0) {
                c10629d.m19942o(i11);
            }
        }
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: m */
    public void mo440m() {
    }

    /* JADX INFO: renamed from: n */
    public C0726b0 m16477n() {
        return new C0726b0((InterfaceC9083p5) this.f32546a);
    }

    /* JADX INFO: renamed from: o */
    public void m16478o(AbstractC10817d abstractC10817d) {
        if (!abstractC10817d.mo20161l()) {
            if (!(abstractC10817d instanceof C10849z)) {
                String strValueOf = String.valueOf(abstractC10817d.getClass());
                throw new IllegalArgumentException(AbstractC0073a.m167s(new StringBuilder(strValueOf.length() + 49), "Has a new type of ByteString been created? Found ", strValueOf));
            }
            C10849z c10849z = (C10849z) abstractC10817d;
            m16478o(c10849z.f43175c);
            m16478o(c10849z.f43176d);
            return;
        }
        int size = abstractC10817d.size();
        int[] iArr = C10849z.f43173H;
        int iBinarySearch = Arrays.binarySearch(iArr, size);
        if (iBinarySearch < 0) {
            iBinarySearch = (-(iBinarySearch + 1)) - 1;
        }
        int i11 = iArr[iBinarySearch + 1];
        Stack stack = (Stack) this.f32546a;
        if (stack.isEmpty() || ((AbstractC10817d) stack.peek()).size() >= i11) {
            stack.push(abstractC10817d);
            return;
        }
        int i12 = iArr[iBinarySearch];
        AbstractC10817d c10849z2 = (AbstractC10817d) stack.pop();
        while (!stack.isEmpty() && ((AbstractC10817d) stack.peek()).size() < i12) {
            c10849z2 = new C10849z((AbstractC10817d) stack.pop(), c10849z2);
        }
        C10849z c10849z3 = new C10849z(c10849z2, abstractC10817d);
        while (!stack.isEmpty()) {
            int[] iArr2 = C10849z.f43173H;
            int iBinarySearch2 = Arrays.binarySearch(iArr2, c10849z3.f43174b);
            if (iBinarySearch2 < 0) {
                iBinarySearch2 = (-(iBinarySearch2 + 1)) - 1;
            }
            if (((AbstractC10817d) stack.peek()).size() >= iArr2[iBinarySearch2 + 1]) {
                break;
            } else {
                c10849z3 = new C10849z((AbstractC10817d) stack.pop(), c10849z3);
            }
        }
        stack.push(c10849z3);
    }

    /* JADX INFO: renamed from: p */
    public C8807y0 mo16479p() {
        return new C8807y0((OutputStream) this.f32546a);
    }

    /* JADX INFO: renamed from: q */
    public C8770l1 mo16480q() {
        return new C8770l1((OutputStream) this.f32546a);
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: s */
    public void mo446s(C10473f c10473f, C10469b c10469b, C10473f c10473f2) {
    }

    @Override // h00.InterfaceC5228b
    /* JADX INFO: renamed from: u */
    public C5250m mo2526u() {
        BigInteger bigInteger = AbstractC8476f.f35954a;
        C1351h c1351h = (C1351h) this.f32546a;
        C1357j c1357j = c1351h.f5527c;
        BigInteger bigIntegerM17588a = AbstractC8476f.m17588a(c1357j, c1351h.f24422a);
        return new C5250m(new C1363l(c1357j.f5534a.modPow(bigIntegerM17588a, c1357j.f5535b), c1357j), new C1360k(bigIntegerM17588a, c1357j));
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: w */
    public void mo450w(C10473f c10473f, C13194f c13194f) {
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: x */
    public InterfaceC7675n mo451x(C10469b c10469b, C10473f c10473f) {
        return null;
    }

    @Override // p328nw.InterfaceC7675n
    /* JADX INFO: renamed from: y */
    public void mo452y(C10473f c10473f, Object obj) {
        C8058g c8058g = (C8058g) this.f32546a;
        String strM19776b = c10473f.m19776b();
        if ("version".equals(strM19776b)) {
            if (obj instanceof int[]) {
                c8058g.f34122a = (int[]) obj;
            }
        } else if ("multifileClassName".equals(strM19776b)) {
            c8058g.f34123b = obj instanceof String ? (String) obj : null;
        }
    }

    @Override // p145fb.InterfaceC4720a
    /* JADX INFO: renamed from: z */
    public void mo12203z(Typeface typeface) {
        C8930b c8930b = (C8930b) this.f32546a;
        if (c8930b.m18225z(typeface)) {
            c8930b.m18212l(false);
        }
    }

    public C7783n(int i11) {
        switch (i11) {
            case 13:
                this.f32546a = new LinkedHashMap();
                break;
            case 14:
            case 15:
            case 16:
            default:
                this.f32546a = new C7247b(13);
                break;
            case 17:
                this.f32546a = new C1106b("PayloadWriterVisitorImpl");
                break;
            case 18:
                this.f32546a = new SparseArray(10);
                break;
            case 19:
                this.f32546a = new Stack();
                break;
            case 20:
                this.f32546a = new C10629d(new C10901f[16]);
                break;
        }
    }
}
