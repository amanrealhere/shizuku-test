package sr;

import ac.C0222h;
import androidx.fragment.app.C0468m0;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.sdk.cover.ScoverState;
import gt.C5165g;
import io.grpc.Metadata;
import io.grpc.okhttp.internal.C5697c;
import io.grpc.okhttp.internal.C5699e;
import io.grpc.okhttp.internal.C5700f;
import java.io.EOFException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.IDN;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URI;
import java.net.UnknownHostException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import md.RunnableC7261p;
import p016an.C0275a;
import p042c2.C1474v;
import p20.C8114d;
import p227iz.AbstractC5901b;
import p227iz.C5903d;
import p227iz.C5906g;
import p227iz.C5909j;
import p227iz.C5917r;
import p316n5.C7480a;
import p341ob.C7846j;
import p359ow.C8056e;
import p367p5.RunnableC8139i;
import p403qr.AbstractC8630h;
import p403qr.AbstractC8675w;
import p403qr.C8606a;
import p403qr.C8607a0;
import p403qr.C8610b;
import p403qr.C8626f1;
import p403qr.C8628g0;
import p403qr.C8642l;
import p403qr.C8668t1;
import p403qr.C8671u1;
import p403qr.EnumC8623e1;
import p430rr.AbstractC9023h1;
import p430rr.AbstractC9027h5;
import p430rr.C8982b2;
import p430rr.C8996d2;
import p430rr.C9002e1;
import p430rr.C9035j;
import p430rr.C9062m5;
import p430rr.C9065n1;
import p430rr.C9079p1;
import p430rr.C9097r5;
import p430rr.EnumC8989c2;
import p430rr.EnumC9016g1;
import p430rr.EnumC9055l5;
import p430rr.EnumC9131x;
import p430rr.ExecutorC9006e5;
import p430rr.InterfaceC8990c3;
import p430rr.InterfaceC9001e0;
import p430rr.InterfaceC9083p5;
import p430rr.InterfaceC9125w;
import p430rr.InterfaceC9143z;
import p430rr.RunnableC9043k0;
import p430rr.RunnableC9058m1;
import p485ur.C10400a;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;
import p609zb.InterfaceC13084k;
import q00.AbstractC8471a;
import t00.C9699a;
import tr.C9884i;
import tr.C9885j;
import tr.EnumC9876a;

/* JADX INFO: renamed from: sr.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C9498p implements InterfaceC9001e0, InterfaceC9143z {

    /* JADX INFO: renamed from: U */
    public static final Map f39029U;

    /* JADX INFO: renamed from: V */
    public static final Logger f39030V;

    /* JADX INFO: renamed from: W */
    public static final boolean f39031W;

    /* JADX INFO: renamed from: A */
    public boolean f39032A;

    /* JADX INFO: renamed from: B */
    public boolean f39033B;

    /* JADX INFO: renamed from: C */
    public final SocketFactory f39034C;

    /* JADX INFO: renamed from: D */
    public final SSLSocketFactory f39035D;

    /* JADX INFO: renamed from: E */
    public final HostnameVerifier f39036E;

    /* JADX INFO: renamed from: F */
    public Socket f39037F;

    /* JADX INFO: renamed from: G */
    public int f39038G;

    /* JADX INFO: renamed from: H */
    public final LinkedList f39039H;

    /* JADX INFO: renamed from: I */
    public final C5697c f39040I;

    /* JADX INFO: renamed from: J */
    public C8996d2 f39041J;

    /* JADX INFO: renamed from: K */
    public boolean f39042K;

    /* JADX INFO: renamed from: L */
    public long f39043L;

    /* JADX INFO: renamed from: M */
    public long f39044M;

    /* JADX INFO: renamed from: N */
    public final RunnableC8139i f39045N;

    /* JADX INFO: renamed from: O */
    public final int f39046O;

    /* JADX INFO: renamed from: P */
    public final C9097r5 f39047P;

    /* JADX INFO: renamed from: Q */
    public final C9497o f39048Q;

    /* JADX INFO: renamed from: R */
    public final C9079p1 f39049R;

    /* JADX INFO: renamed from: S */
    public final C8607a0 f39050S;

    /* JADX INFO: renamed from: T */
    public final int f39051T;

    /* JADX INFO: renamed from: a */
    public Socket f39052a;

    /* JADX INFO: renamed from: b */
    public SSLSession f39053b;

    /* JADX INFO: renamed from: c */
    public final InetSocketAddress f39054c;

    /* JADX INFO: renamed from: d */
    public final String f39055d;

    /* JADX INFO: renamed from: e */
    public final String f39056e;

    /* JADX INFO: renamed from: f */
    public final Random f39057f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC13084k f39058g;

    /* JADX INFO: renamed from: h */
    public final int f39059h;

    /* JADX INFO: renamed from: i */
    public final C9885j f39060i;

    /* JADX INFO: renamed from: j */
    public C0275a f39061j;

    /* JADX INFO: renamed from: k */
    public C9486d f39062k;

    /* JADX INFO: renamed from: l */
    public C8626f1 f39063l;

    /* JADX INFO: renamed from: m */
    public final Object f39064m;

    /* JADX INFO: renamed from: n */
    public final C8628g0 f39065n;

    /* JADX INFO: renamed from: o */
    public int f39066o;

    /* JADX INFO: renamed from: p */
    public final HashMap f39067p;

    /* JADX INFO: renamed from: q */
    public final Executor f39068q;

    /* JADX INFO: renamed from: r */
    public final ExecutorC9006e5 f39069r;

    /* JADX INFO: renamed from: s */
    public final ScheduledExecutorService f39070s;

    /* JADX INFO: renamed from: t */
    public final int f39071t;

    /* JADX INFO: renamed from: u */
    public int f39072u;

    /* JADX INFO: renamed from: v */
    public RunnableC9496n f39073v;

    /* JADX INFO: renamed from: w */
    public C8606a f39074w;

    /* JADX INFO: renamed from: x */
    public C8668t1 f39075x;

    /* JADX INFO: renamed from: y */
    public boolean f39076y;

    /* JADX INFO: renamed from: z */
    public C9065n1 f39077z;

    static {
        EnumMap enumMap = new EnumMap(EnumC9876a.class);
        EnumC9876a enumC9876a = EnumC9876a.NO_ERROR;
        C8668t1 c8668t1 = C8668t1.f36456l;
        enumMap.put(enumC9876a, c8668t1.m17841h("No error: A GRPC status of OK should have been sent"));
        enumMap.put(EnumC9876a.PROTOCOL_ERROR, c8668t1.m17841h("Protocol error"));
        enumMap.put(EnumC9876a.INTERNAL_ERROR, c8668t1.m17841h("Internal error"));
        enumMap.put(EnumC9876a.FLOW_CONTROL_ERROR, c8668t1.m17841h("Flow control error"));
        enumMap.put(EnumC9876a.STREAM_CLOSED, c8668t1.m17841h("Stream closed"));
        enumMap.put(EnumC9876a.FRAME_TOO_LARGE, c8668t1.m17841h("Frame too large"));
        enumMap.put(EnumC9876a.REFUSED_STREAM, C8668t1.f36457m.m17841h("Refused stream"));
        enumMap.put(EnumC9876a.CANCEL, C8668t1.f36450f.m17841h("Cancelled"));
        enumMap.put(EnumC9876a.COMPRESSION_ERROR, c8668t1.m17841h("Compression error"));
        enumMap.put(EnumC9876a.CONNECT_ERROR, c8668t1.m17841h("Connect error"));
        enumMap.put(EnumC9876a.ENHANCE_YOUR_CALM, C8668t1.f36454j.m17841h("Enhance your calm"));
        enumMap.put(EnumC9876a.INADEQUATE_SECURITY, C8668t1.f36453i.m17841h("Inadequate security"));
        f39029U = Collections.unmodifiableMap(enumMap);
        f39030V = Logger.getLogger(C9498p.class.getName());
        Logger logger = AbstractC9023h1.f37425a;
        f39031W = AbstractC8675w.m17843a("GRPC_ENABLE_PER_RPC_AUTHORITY_CHECK", false);
        try {
            Class.forName("javax.net.ssl.X509ExtendedTrustManager").getMethod("checkServerTrusted", X509Certificate[].class, String.class, Socket.class);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
        }
    }

    public C9498p(C9491i c9491i, InetSocketAddress inetSocketAddress, String str, C8606a c8606a, C8607a0 c8607a0, RunnableC8139i runnableC8139i) {
        C9035j c9035j = AbstractC9023h1.f37442r;
        C9885j c9885j = new C9885j();
        this.f39057f = new Random();
        Object obj = new Object();
        this.f39064m = obj;
        this.f39067p = new HashMap();
        this.f39038G = 0;
        this.f39039H = new LinkedList();
        this.f39048Q = new C9497o();
        this.f39049R = new C9079p1(this, 2);
        this.f39051T = 30000;
        AbstractC12580pf.m22112i(inetSocketAddress, "address");
        this.f39054c = inetSocketAddress;
        this.f39055d = str;
        this.f39071t = c9491i.f38968H;
        this.f39059h = c9491i.f38972X;
        Executor executor = c9491i.f38976b;
        AbstractC12580pf.m22112i(executor, "executor");
        this.f39068q = executor;
        this.f39069r = new ExecutorC9006e5(c9491i.f38976b);
        ScheduledExecutorService scheduledExecutorService = c9491i.f38978d;
        AbstractC12580pf.m22112i(scheduledExecutorService, "scheduledExecutorService");
        this.f39070s = scheduledExecutorService;
        this.f39066o = 3;
        this.f39034C = SocketFactory.getDefault();
        this.f39035D = c9491i.f38980f;
        this.f39036E = C5700f.f25869a;
        C5697c c5697c = c9491i.f38981s;
        AbstractC12580pf.m22112i(c5697c, "connectionSpec");
        this.f39040I = c5697c;
        AbstractC12580pf.m22112i(c9035j, "stopwatchFactory");
        this.f39058g = c9035j;
        this.f39060i = c9885j;
        this.f39056e = "grpc-java-okhttp/1.84.0";
        this.f39050S = c8607a0;
        this.f39045N = runnableC8139i;
        this.f39046O = c9491i.f38973Y;
        C8114d c8114d = c9491i.f38979e;
        c8114d.getClass();
        this.f39047P = new C9097r5((InterfaceC9083p5) c8114d.f34309b);
        this.f39065n = C8628g0.m17747a(inetSocketAddress.toString(), C9498p.class);
        C8606a c8606a2 = C8606a.f36290b;
        C5165g c5165g = AbstractC9027h5.f37466b;
        IdentityHashMap identityHashMap = new IdentityHashMap(c8606a2.f36291a.size() + 1);
        identityHashMap.putAll(c8606a2.f36291a);
        identityHashMap.put(c5165g, c8606a);
        this.f39074w = new C8606a(identityHashMap);
        synchronized (obj) {
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m18642f(C9498p c9498p, EnumC9876a enumC9876a, String str) {
        c9498p.m18656s(0, enumC9876a, m18645w(enumC9876a).m17838b(str));
    }

    /* JADX INFO: renamed from: g */
    public static Socket m18643g(C9498p c9498p, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, String str, String str2) throws C8671u1 {
        Socket socketCreateSocket;
        SocketFactory socketFactory = c9498p.f39034C;
        try {
            socketCreateSocket = inetSocketAddress2.getAddress() != null ? socketFactory.createSocket(inetSocketAddress2.getAddress(), inetSocketAddress2.getPort()) : socketFactory.createSocket(inetSocketAddress2.getHostName(), inetSocketAddress2.getPort());
            try {
                socketCreateSocket.setTcpNoDelay(true);
                socketCreateSocket.setSoTimeout(c9498p.f39051T);
                C5903d c5903dM13499i = AbstractC5901b.m13499i(socketCreateSocket);
                C5917r c5917rM13492b = AbstractC5901b.m13492b(AbstractC5901b.m13497g(socketCreateSocket));
                C9699a c9699aM18646h = c9498p.m18646h(inetSocketAddress, str, str2);
                C8642l c8642l = (C8642l) c9699aM18646h.f40027c;
                C10400a c10400a = (C10400a) c9699aM18646h.f40026b;
                Locale locale = Locale.US;
                c5917rM13492b.mo13505C("CONNECT " + c10400a.f41634a + ":" + c10400a.f41635b + " HTTP/1.1");
                c5917rM13492b.mo13505C("\r\n");
                String[] strArr = (String[]) c8642l.f36396b;
                String[] strArr2 = (String[]) c8642l.f36396b;
                int length = strArr.length / 2;
                for (int i11 = 0; i11 < length; i11++) {
                    int i12 = i11 * 2;
                    c5917rM13492b.mo13505C((i12 < 0 || i12 >= strArr2.length) ? null : strArr2[i12]);
                    c5917rM13492b.mo13505C(": ");
                    int i13 = i12 + 1;
                    c5917rM13492b.mo13505C((i13 < 0 || i13 >= strArr2.length) ? null : strArr2[i13]);
                    c5917rM13492b.mo13505C("\r\n");
                }
                c5917rM13492b.mo13505C("\r\n");
                c5917rM13492b.flush();
                C0222h c0222hM530r = C0222h.m530r(m18644p(c5903dM13499i));
                int i14 = c0222hM530r.f676b;
                while (!m18644p(c5903dM13499i).equals("")) {
                }
                if (i14 >= 200 && i14 < 300) {
                    socketCreateSocket.setSoTimeout(0);
                    return socketCreateSocket;
                }
                C5906g c5906g = new C5906g();
                try {
                    socketCreateSocket.shutdownOutput();
                    c5903dM13499i.mo2962O(c5906g, 1024L);
                } catch (IOException e2) {
                    c5906g.m13537k0("Unable to read body: " + e2.toString());
                }
                try {
                    socketCreateSocket.close();
                } catch (IOException unused) {
                }
                Locale locale2 = Locale.US;
                throw new C8671u1(C8668t1.f36457m.m17841h("Response returned from proxy was not successful (expected 2xx, got " + i14 + " " + ((String) c0222hM530r.f678d) + "). Response body:\n" + c5906g.m13513M()), null);
            } catch (IOException e11) {
                e = e11;
                if (socketCreateSocket != null) {
                    AbstractC9023h1.m18315b(socketCreateSocket);
                }
                throw new C8671u1(C8668t1.f36457m.m17841h("Failed trying to connect with proxy").m17840g(e), null);
            }
        } catch (IOException e12) {
            e = e12;
            socketCreateSocket = null;
        }
    }

    /* JADX INFO: renamed from: p */
    public static String m18644p(C5903d c5903d) throws EOFException {
        C5906g c5906g = new C5906g();
        while (c5903d.mo2962O(c5906g, 1L) != -1) {
            if (c5906g.m13507F(c5906g.f26512b - 1) == 10) {
                return c5906g.mo13541v(Long.MAX_VALUE);
            }
        }
        throw new EOFException("\\n not found: " + c5906g.mo13534i(c5906g.f26512b).mo13547d());
    }

    /* JADX INFO: renamed from: w */
    public static C8668t1 m18645w(EnumC9876a enumC9876a) {
        C8668t1 c8668t1 = (C8668t1) f39029U.get(enumC9876a);
        if (c8668t1 != null) {
            return c8668t1;
        }
        return C8668t1.f36451g.m17841h("Unknown http2 error code: " + enumC9876a.httpCode);
    }

    @Override // p430rr.InterfaceC8997d3
    /* JADX INFO: renamed from: a */
    public final void mo18266a(C8668t1 c8668t1) {
        synchronized (this.f39064m) {
            try {
                if (this.f39075x != null) {
                    return;
                }
                this.f39075x = c8668t1;
                this.f39061j.m593q(c8668t1, EnumC9055l5.SUBCHANNEL_SHUTDOWN);
                m18659v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p430rr.InterfaceC8997d3
    /* JADX INFO: renamed from: b */
    public final void mo18267b(C8668t1 c8668t1) {
        m18655r(c8668t1);
    }

    @Override // p430rr.InterfaceC9143z
    /* JADX INFO: renamed from: c */
    public final InterfaceC9125w mo18375c(C7480a c7480a, Metadata metadata, C8610b c8610b, AbstractC8630h[] abstractC8630hArr) {
        C9494l c9494l;
        AbstractC12580pf.m22112i(c7480a, "method");
        AbstractC12580pf.m22112i(metadata, Contract.HEADERS);
        C8606a c8606a = this.f39074w;
        C9062m5 c9062m5 = new C9062m5(abstractC8630hArr);
        for (AbstractC8630h abstractC8630h : abstractC8630hArr) {
            abstractC8630h.mo17765r(c8606a, metadata);
        }
        synchronized (this.f39064m) {
            c9494l = new C9494l(c7480a, metadata, this.f39062k, this, this.f39063l, this.f39064m, this.f39071t, this.f39059h, this.f39055d, this.f39056e, c9062m5, this.f39047P, c8610b);
        }
        return c9494l;
    }

    @Override // p430rr.InterfaceC8997d3
    /* JADX INFO: renamed from: d */
    public final Runnable mo18268d(InterfaceC8990c3 interfaceC8990c3) {
        this.f39061j = (C0275a) interfaceC8990c3;
        if (this.f39042K) {
            C8996d2 c8996d2 = new C8996d2(new C8056e(10, this), this.f39070s, this.f39043L, this.f39044M);
            this.f39041J = c8996d2;
            synchronized (c8996d2) {
            }
        }
        C9485c c9485c = new C9485c(this.f39069r, this);
        C9885j c9885j = this.f39060i;
        C5917r c5917rM13492b = AbstractC5901b.m13492b(c9485c);
        c9885j.getClass();
        C9484b c9484b = new C9484b(c9485c, new C9884i(c5917rM13492b));
        synchronized (this.f39064m) {
            C9486d c9486d = new C9486d(this, c9484b);
            this.f39062k = c9486d;
            C8626f1 c8626f1 = new C8626f1();
            c8626f1.f36354b = this;
            c8626f1.f36355c = c9486d;
            c8626f1.f36353a = 65535;
            c8626f1.f36356d = new C9508z(c8626f1, 0, 65535, null);
            this.f39063l = c8626f1;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        CountDownLatch countDownLatch2 = new CountDownLatch(1);
        CyclicBarrier cyclicBarrier = new CyclicBarrier(2);
        this.f39069r.execute(new RunnableC7261p(this, countDownLatch, cyclicBarrier, c9485c, countDownLatch2));
        this.f39068q.execute(new RunnableC9043k0(21, cyclicBarrier, countDownLatch2, false));
        try {
            m18654q();
            countDownLatch.countDown();
            this.f39069r.execute(new RunnableC8139i(15, this));
            return null;
        } catch (Throwable th2) {
            countDownLatch.countDown();
            throw th2;
        }
    }

    @Override // p403qr.InterfaceC8625f0
    /* JADX INFO: renamed from: e */
    public final C8628g0 mo17721e() {
        return this.f39065n;
    }

    @Override // p430rr.InterfaceC9001e0
    public final C8606a getAttributes() {
        return this.f39074w;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0199 A[EDGE_INSN: B:108:0x0199->B:160:0x0243 BREAK  A[LOOP:9: B:147:0x0220->B:158:0x023f]] */
    /* JADX WARN: Code duplicated, block: B:109:0x019c  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:128:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:135:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:138:0x0200  */
    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    /* JADX WARN: Code duplicated, block: B:203:0x012c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x0156 A[EDGE_INSN: B:209:0x0156->B:93:0x0156 BREAK  A[LOOP:3: B:87:0x013b->B:91:0x014b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x01c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x01e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x01dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x01d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x01cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x012c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:80:0x0119 A[LOOP:7: B:52:0x00d1->B:80:0x0119, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:88:0x013d  */
    /* JADX WARN: Code duplicated, block: B:91:0x014b A[LOOP:3: B:87:0x013b->B:91:0x014b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:95:0x015a  */
    /* JADX INFO: renamed from: h */
    public final C9699a m18646h(InetSocketAddress inetSocketAddress, String str, String str2) {
        String strSubstring;
        String strM13513M;
        int i11;
        int i12;
        InetAddress byAddress;
        byte[] address;
        int i13;
        int i14;
        int i15;
        int i16;
        C5906g c5906g;
        int i17;
        int i18;
        int i19;
        int i21;
        int i22;
        int i23;
        char cCharAt;
        int i24;
        int i25;
        int i26;
        int iM19647a;
        char c11;
        int i27;
        C7846j c7846j = new C7846j();
        c7846j.f32711d = -1;
        c7846j.f32709b = "https";
        String hostName = inetSocketAddress.getHostName();
        if (hostName == null) {
            throw new IllegalArgumentException("host == null");
        }
        int length = hostName.length();
        int i28 = 0;
        int iCharCount = 0;
        while (true) {
            if (iCharCount >= length) {
                strSubstring = hostName.substring(0, length);
                break;
            }
            if (hostName.charAt(iCharCount) == '%') {
                C5906g c5906g2 = new C5906g();
                c5906g2.m13536j0(0, iCharCount, hostName);
                while (iCharCount < length) {
                    int iCodePointAt = hostName.codePointAt(iCharCount);
                    if (iCodePointAt != 37 || (i27 = iCharCount + 2) >= length) {
                        c5906g2.m13538l0(iCodePointAt);
                    } else {
                        int iM19647a2 = C10400a.m19647a(hostName.charAt(iCharCount + 1));
                        int iM19647a3 = C10400a.m19647a(hostName.charAt(i27));
                        if (iM19647a2 == -1 || iM19647a3 == -1) {
                            c5906g2.m13538l0(iCodePointAt);
                        } else {
                            c5906g2.m13524a0((iM19647a2 << 4) + iM19647a3);
                            iCharCount = i27;
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt);
                }
                strSubstring = c5906g2.m13513M();
                break;
            }
            iCharCount++;
        }
        if (!strSubstring.startsWith("[") || !strSubstring.endsWith("]")) {
            try {
                String lowerCase = IDN.toASCII(strSubstring).toLowerCase(Locale.US);
                if (!lowerCase.isEmpty()) {
                    int i29 = 0;
                    while (true) {
                        if (i29 >= lowerCase.length()) {
                            strM13513M = lowerCase;
                            break;
                        }
                        char cCharAt2 = lowerCase.charAt(i29);
                        if (cCharAt2 > 31 && cCharAt2 < 127 && " #%/:?@[\\]".indexOf(cCharAt2) == -1) {
                            i29++;
                        }
                    }
                }
            } catch (IllegalArgumentException unused) {
            }
            strM13513M = null;
            break;
        }
        int length2 = strSubstring.length() - 1;
        int i31 = 16;
        byte[] bArr = new byte[16];
        int i32 = -1;
        int i33 = -1;
        int i34 = 0;
        int i35 = 1;
        while (true) {
            try {
                if (i35 < length2) {
                    if (i34 != i31) {
                        int i36 = i35 + 2;
                        char c12 = 2;
                        if (i36 > length2 || !strSubstring.regionMatches(i35, "::", i28, 2)) {
                            if (i34 == 0) {
                                i24 = i35;
                                i25 = 0;
                                while (i24 < length2) {
                                    iM19647a = C10400a.m19647a(strSubstring.charAt(i24));
                                    c11 = c12;
                                    if (iM19647a == -1) {
                                        break;
                                        break;
                                    }
                                    i25 = (i25 << 4) + iM19647a;
                                    i24++;
                                    c12 = c11;
                                }
                                i26 = i24 - i35;
                                if (i26 == 0) {
                                }
                            } else if (strSubstring.regionMatches(i35, ":", i28, 1)) {
                                i35++;
                                i24 = i35;
                                i25 = 0;
                                while (i24 < length2) {
                                    iM19647a = C10400a.m19647a(strSubstring.charAt(i24));
                                    c11 = c12;
                                    if (iM19647a == -1) {
                                        break;
                                    }
                                    i25 = (i25 << 4) + iM19647a;
                                    i24++;
                                    c12 = c11;
                                }
                                i26 = i24 - i35;
                                if (i26 == 0 && i26 <= 4) {
                                    int i37 = i34 + 1;
                                    bArr[i34] = (byte) (255 & (i25 >>> 8));
                                    i34 += 2;
                                    bArr[i37] = (byte) (i25 & ScoverState.TYPE_NFC_SMART_COVER);
                                    i33 = i35;
                                    i31 = 16;
                                    i35 = i24;
                                    i28 = 0;
                                }
                            } else {
                                if (strSubstring.regionMatches(i35, ".", i28, 1)) {
                                    int i38 = i34 - 2;
                                    int i39 = i38;
                                    int i41 = i33;
                                    while (true) {
                                        if (i41 >= length2) {
                                            int i42 = i32;
                                            if (i39 == i34 + 2) {
                                                i34 += 2;
                                                i32 = i42;
                                                i11 = 16;
                                            }
                                        } else if (i39 != 16) {
                                            if (i39 == i38) {
                                                i19 = i41;
                                                i21 = 0;
                                                while (true) {
                                                    i22 = i38;
                                                    if (i19 < length2) {
                                                        cCharAt = strSubstring.charAt(i19);
                                                        i23 = i32;
                                                        if (cCharAt < '0' && cCharAt <= '9') {
                                                            if ((i21 != 0 || i41 == i19) && (i21 = ((i21 * 10) + cCharAt) - 48) <= 255) {
                                                                i19++;
                                                                i38 = i22;
                                                                i32 = i23;
                                                            }
                                                        }
                                                    } else {
                                                        i23 = i32;
                                                    }
                                                    if (i19 - i41 == 0) {
                                                        bArr[i39] = (byte) i21;
                                                        i39++;
                                                        i41 = i19;
                                                        i38 = i22;
                                                        i32 = i23;
                                                    }
                                                }
                                            } else if (strSubstring.charAt(i41) == '.') {
                                                i41++;
                                                i19 = i41;
                                                i21 = 0;
                                                while (true) {
                                                    i22 = i38;
                                                    if (i19 < length2) {
                                                        cCharAt = strSubstring.charAt(i19);
                                                        i23 = i32;
                                                        if (cCharAt < '0') {
                                                        }
                                                    } else {
                                                        i23 = i32;
                                                    }
                                                    if (i19 - i41 == 0) {
                                                        bArr[i39] = (byte) i21;
                                                        i39++;
                                                        i41 = i19;
                                                        i38 = i22;
                                                        i32 = i23;
                                                    }
                                                    i19++;
                                                    i38 = i22;
                                                    i32 = i23;
                                                }
                                            }
                                        }
                                    }
                                }
                                byAddress = null;
                                if (byAddress == null) {
                                    strM13513M = null;
                                    break;
                                }
                                address = byAddress.getAddress();
                                i13 = 16;
                                if (address.length == 16) {
                                    throw new AssertionError();
                                }
                                i14 = i12;
                                i15 = i14;
                                i16 = -1;
                                while (i14 < address.length) {
                                    i17 = i14;
                                    while (i17 < i13 && address[i17] == 0 && address[i17 + 1] == 0) {
                                        i17 += 2;
                                        i13 = 16;
                                    }
                                    i18 = i17 - i14;
                                    if (i18 > i15) {
                                        i16 = i14;
                                        i15 = i18;
                                    }
                                    i14 = i17 + 2;
                                    i13 = 16;
                                }
                                c5906g = new C5906g();
                                while (i12 < address.length) {
                                    if (i12 == i16) {
                                        c5906g.m13524a0(58);
                                        i12 += i15;
                                        if (i12 == 16) {
                                            c5906g.m13524a0(58);
                                        }
                                    } else {
                                        if (i12 > 0) {
                                            c5906g.m13524a0(58);
                                        }
                                        c5906g.m13532g0(((address[i12] & 255) << 8) | (address[i12 + 1] & 255));
                                        i12 += 2;
                                    }
                                }
                                strM13513M = c5906g.m13513M();
                            }
                            i12 = 0;
                            byAddress = null;
                            if (byAddress == null) {
                                strM13513M = null;
                                break;
                            }
                            address = byAddress.getAddress();
                            i13 = 16;
                            if (address.length == 16) {
                                throw new AssertionError();
                            }
                            i14 = i12;
                            i15 = i14;
                            i16 = -1;
                            while (i14 < address.length) {
                                i17 = i14;
                                while (i17 < i13) {
                                    i17 += 2;
                                    i13 = 16;
                                }
                                i18 = i17 - i14;
                                if (i18 > i15) {
                                    i16 = i14;
                                    i15 = i18;
                                }
                                i14 = i17 + 2;
                                i13 = 16;
                            }
                            c5906g = new C5906g();
                            while (i12 < address.length) {
                                if (i12 == i16) {
                                    c5906g.m13524a0(58);
                                    i12 += i15;
                                    if (i12 == 16) {
                                        c5906g.m13524a0(58);
                                    }
                                } else {
                                    if (i12 > 0) {
                                        c5906g.m13524a0(58);
                                    }
                                    c5906g.m13532g0(((address[i12] & 255) << 8) | (address[i12 + 1] & 255));
                                    i12 += 2;
                                }
                            }
                            strM13513M = c5906g.m13513M();
                        } else if (i32 == -1) {
                            i34 += 2;
                            if (i36 == length2) {
                                i32 = i34;
                                i11 = 16;
                            } else {
                                i35 = i36;
                                i32 = i34;
                                i24 = i35;
                                i25 = 0;
                                while (i24 < length2) {
                                    iM19647a = C10400a.m19647a(strSubstring.charAt(i24));
                                    c11 = c12;
                                    if (iM19647a == -1) {
                                        break;
                                        break;
                                    }
                                    i25 = (i25 << 4) + iM19647a;
                                    i24++;
                                    c12 = c11;
                                }
                                i26 = i24 - i35;
                                if (i26 == 0) {
                                }
                                i12 = 0;
                                byAddress = null;
                                if (byAddress == null) {
                                    strM13513M = null;
                                    break;
                                }
                                address = byAddress.getAddress();
                                i13 = 16;
                                if (address.length == 16) {
                                    throw new AssertionError();
                                }
                                i14 = i12;
                                i15 = i14;
                                i16 = -1;
                                while (i14 < address.length) {
                                    i17 = i14;
                                    while (i17 < i13) {
                                        i17 += 2;
                                        i13 = 16;
                                    }
                                    i18 = i17 - i14;
                                    if (i18 > i15) {
                                        i16 = i14;
                                        i15 = i18;
                                    }
                                    i14 = i17 + 2;
                                    i13 = 16;
                                }
                                c5906g = new C5906g();
                                while (i12 < address.length) {
                                    if (i12 == i16) {
                                        c5906g.m13524a0(58);
                                        i12 += i15;
                                        if (i12 == 16) {
                                            c5906g.m13524a0(58);
                                        }
                                    } else {
                                        if (i12 > 0) {
                                            c5906g.m13524a0(58);
                                        }
                                        c5906g.m13532g0(((address[i12] & 255) << 8) | (address[i12 + 1] & 255));
                                        i12 += 2;
                                    }
                                }
                                strM13513M = c5906g.m13513M();
                            }
                        }
                    }
                    i12 = i28;
                    byAddress = null;
                    if (byAddress == null) {
                        strM13513M = null;
                        break;
                    }
                    address = byAddress.getAddress();
                    i13 = 16;
                    if (address.length == 16) {
                        throw new AssertionError();
                    }
                    i14 = i12;
                    i15 = i14;
                    i16 = -1;
                    while (i14 < address.length) {
                        i17 = i14;
                        while (i17 < i13) {
                            i17 += 2;
                            i13 = 16;
                        }
                        i18 = i17 - i14;
                        if (i18 > i15) {
                            i16 = i14;
                            i15 = i18;
                        }
                        i14 = i17 + 2;
                        i13 = 16;
                    }
                    c5906g = new C5906g();
                    while (i12 < address.length) {
                        if (i12 == i16) {
                            c5906g.m13524a0(58);
                            i12 += i15;
                            if (i12 == 16) {
                                c5906g.m13524a0(58);
                            }
                        } else {
                            if (i12 > 0) {
                                c5906g.m13524a0(58);
                            }
                            c5906g.m13532g0(((address[i12] & 255) << 8) | (address[i12 + 1] & 255));
                            i12 += 2;
                        }
                    }
                    strM13513M = c5906g.m13513M();
                } else {
                    i11 = i31;
                }
                if (i34 != i11) {
                    if (i32 != -1) {
                        int i43 = i34 - i32;
                        System.arraycopy(bArr, i32, bArr, 16 - i43, i43);
                        i12 = 0;
                        Arrays.fill(bArr, i32, (16 - i34) + i32, (byte) 0);
                    }
                    i12 = 0;
                    byAddress = null;
                    if (byAddress == null) {
                        strM13513M = null;
                        break;
                    }
                    address = byAddress.getAddress();
                    i13 = 16;
                    if (address.length == 16) {
                        throw new AssertionError();
                    }
                    i14 = i12;
                    i15 = i14;
                    i16 = -1;
                    while (i14 < address.length) {
                        i17 = i14;
                        while (i17 < i13) {
                            i17 += 2;
                            i13 = 16;
                        }
                        i18 = i17 - i14;
                        if (i18 > i15) {
                            i16 = i14;
                            i15 = i18;
                        }
                        i14 = i17 + 2;
                        i13 = 16;
                    }
                    c5906g = new C5906g();
                    while (i12 < address.length) {
                        if (i12 == i16) {
                            c5906g.m13524a0(58);
                            i12 += i15;
                            if (i12 == 16) {
                                c5906g.m13524a0(58);
                            }
                        } else {
                            if (i12 > 0) {
                                c5906g.m13524a0(58);
                            }
                            c5906g.m13532g0(((address[i12] & 255) << 8) | (address[i12 + 1] & 255));
                            i12 += 2;
                        }
                    }
                    strM13513M = c5906g.m13513M();
                } else {
                    i12 = 0;
                }
                byAddress = InetAddress.getByAddress(bArr);
                if (byAddress == null) {
                    strM13513M = null;
                    break;
                }
                address = byAddress.getAddress();
                i13 = 16;
                if (address.length == 16) {
                    throw new AssertionError();
                }
                i14 = i12;
                i15 = i14;
                i16 = -1;
                while (i14 < address.length) {
                    i17 = i14;
                    while (i17 < i13) {
                        i17 += 2;
                        i13 = 16;
                    }
                    i18 = i17 - i14;
                    if (i18 > i15) {
                        i16 = i14;
                        i15 = i18;
                    }
                    i14 = i17 + 2;
                    i13 = 16;
                }
                c5906g = new C5906g();
                while (i12 < address.length) {
                    if (i12 == i16) {
                        c5906g.m13524a0(58);
                        i12 += i15;
                        if (i12 == 16) {
                            c5906g.m13524a0(58);
                        }
                    } else {
                        if (i12 > 0) {
                            c5906g.m13524a0(58);
                        }
                        c5906g.m13532g0(((address[i12] & 255) << 8) | (address[i12 + 1] & 255));
                        i12 += 2;
                    }
                }
                strM13513M = c5906g.m13513M();
            } catch (UnknownHostException unused2) {
                throw new AssertionError();
            }
        }
        if (strM13513M == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(hostName));
        }
        c7846j.f32710c = strM13513M;
        int port = inetSocketAddress.getPort();
        if (port <= 0 || port > 65535) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(port, "unexpected port: "));
        }
        c7846j.f32711d = port;
        if (c7846j.f32710c == null) {
            throw new IllegalStateException("host == null");
        }
        C10400a c10400a = new C10400a(c7846j);
        C9699a c9699a = new C9699a((char) 0, 7);
        c9699a.f40027c = new C5699e();
        c9699a.f40026b = c10400a;
        c9699a.m18974B0("Host", c10400a.f41634a + ":" + c10400a.f41635b);
        c9699a.m18974B0("User-Agent", this.f39056e);
        if (str != null && str2 != null) {
            try {
                c9699a.m18974B0("Proxy-Authorization", "Basic " + C5909j.m13543g((str + ":" + str2).getBytes("ISO-8859-1")).mo13544a());
            } catch (UnsupportedEncodingException unused3) {
                throw new AssertionError();
            }
        }
        if (((C10400a) c9699a.f40026b) != null) {
            return new C9699a(c9699a);
        }
        throw new IllegalStateException("url == null");
    }

    /* JADX INFO: renamed from: i */
    public final void m18647i(int i11, C8668t1 c8668t1, EnumC9131x enumC9131x, boolean z9, EnumC9876a enumC9876a, Metadata metadata) {
        synchronized (this.f39064m) {
            try {
                C9494l c9494l = (C9494l) this.f39067p.remove(Integer.valueOf(i11));
                if (c9494l != null) {
                    if (enumC9876a != null) {
                        this.f39062k.m18634j(i11, EnumC9876a.CANCEL);
                    }
                    if (c8668t1 != null) {
                        C9493k c9493k = c9494l.f39020m;
                        if (metadata == null) {
                            metadata = new Metadata();
                        }
                        c9493k.m18262g(c8668t1, enumC9131x, z9, metadata);
                    }
                    if (!m18657t()) {
                        m18659v();
                    }
                    m18652n(c9494l);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final C9508z[] m18648j() {
        C9508z[] c9508zArr;
        C9508z c9508z;
        synchronized (this.f39064m) {
            c9508zArr = new C9508z[this.f39067p.size()];
            Iterator it = this.f39067p.values().iterator();
            int i11 = 0;
            while (it.hasNext()) {
                int i12 = i11 + 1;
                C9493k c9493k = ((C9494l) it.next()).f39020m;
                synchronized (c9493k.f39012x) {
                    c9508z = c9493k.f39008K;
                }
                c9508zArr[i11] = c9508z;
                i11 = i12;
            }
        }
        return c9508zArr;
    }

    /* JADX INFO: renamed from: k */
    public final int m18649k() {
        URI uriM18314a = AbstractC9023h1.m18314a(this.f39055d);
        return uriM18314a.getPort() != -1 ? uriM18314a.getPort() : this.f39054c.getPort();
    }

    /* JADX INFO: renamed from: l */
    public final C8668t1 m18650l() {
        synchronized (this.f39064m) {
            try {
                C8668t1 c8668t1 = this.f39075x;
                if (c8668t1 != null) {
                    return c8668t1;
                }
                return C8668t1.f36457m.m17841h("Connection closed");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000c  */
    /* JADX INFO: renamed from: m */
    public final boolean m18651m(int i11) {
        boolean z9;
        synchronized (this.f39064m) {
            if (i11 < this.f39066o) {
                z9 = true;
                if ((i11 & 1) != 1) {
                    z9 = false;
                }
            } else {
                z9 = false;
            }
        }
        return z9;
    }

    /* JADX INFO: renamed from: n */
    public final void m18652n(C9494l c9494l) {
        if (this.f39033B && this.f39039H.isEmpty() && this.f39067p.isEmpty()) {
            this.f39033B = false;
            C8996d2 c8996d2 = this.f39041J;
            if (c8996d2 != null) {
                synchronized (c8996d2) {
                    try {
                        EnumC8989c2 enumC8989c2 = c8996d2.f37371d;
                        if (enumC8989c2 == EnumC8989c2.PING_SCHEDULED || enumC8989c2 == EnumC8989c2.PING_DELAYED) {
                            c8996d2.f37371d = EnumC8989c2.IDLE;
                        }
                        if (c8996d2.f37371d == EnumC8989c2.PING_SENT) {
                            c8996d2.f37371d = EnumC8989c2.IDLE_AND_PING_SENT;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
        if (c9494l.f37351d) {
            this.f39049R.m2710T0(c9494l, false);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m18653o(Exception exc) {
        m18656s(0, EnumC9876a.INTERNAL_ERROR, C8668t1.f36457m.m17840g(exc));
    }

    /* JADX INFO: renamed from: q */
    public final void m18654q() {
        synchronized (this.f39064m) {
            try {
                C9486d c9486d = this.f39062k;
                c9486d.getClass();
                try {
                    c9486d.f38958b.m18623d();
                } catch (IOException e2) {
                    c9486d.f38957a.m18653o(e2);
                }
                C1474v c1474v = new C1474v(2, false);
                c1474v.m3311g(7, this.f39059h);
                C9486d c9486d2 = this.f39062k;
                c9486d2.f38959c.m17584v(EnumC9499q.OUTBOUND, c1474v);
                try {
                    c9486d2.f38958b.m18627l(c1474v);
                } catch (IOException e11) {
                    c9486d2.f38957a.m18653o(e11);
                }
                int i11 = this.f39059h;
                if (i11 > 65535) {
                    this.f39062k.m18635l(0, i11 - 65535);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m18655r(C8668t1 c8668t1) {
        mo18266a(c8668t1);
        synchronized (this.f39064m) {
            try {
                Iterator it = this.f39067p.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    it.remove();
                    ((C9494l) entry.getValue()).f39020m.m18263h(c8668t1, false, new Metadata());
                    m18652n((C9494l) entry.getValue());
                }
                for (C9494l c9494l : this.f39039H) {
                    c9494l.f39020m.m18262g(c8668t1, EnumC9131x.MISCARRIED, true, new Metadata());
                    m18652n(c9494l);
                }
                this.f39039H.clear();
                m18659v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m18656s(int i11, EnumC9876a enumC9876a, C8668t1 c8668t1) {
        synchronized (this.f39064m) {
            try {
                if (this.f39075x == null) {
                    this.f39075x = c8668t1;
                    this.f39061j.m593q(c8668t1, new C9002e1(enumC9876a == null ? EnumC9016g1.NO_ERROR : EnumC9016g1.m18312a(enumC9876a.httpCode)));
                }
                if (enumC9876a != null && !this.f39076y) {
                    this.f39076y = true;
                    this.f39062k.m18632e(enumC9876a, new byte[0]);
                }
                Iterator it = this.f39067p.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (((Integer) entry.getKey()).intValue() > i11) {
                        it.remove();
                        ((C9494l) entry.getValue()).f39020m.m18262g(c8668t1, EnumC9131x.REFUSED, false, new Metadata());
                        m18652n((C9494l) entry.getValue());
                    }
                }
                for (C9494l c9494l : this.f39039H) {
                    c9494l.f39020m.m18262g(c8668t1, EnumC9131x.MISCARRIED, true, new Metadata());
                    m18652n(c9494l);
                }
                this.f39039H.clear();
                m18659v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m18657t() {
        boolean z9 = false;
        while (true) {
            LinkedList linkedList = this.f39039H;
            if (linkedList.isEmpty() || this.f39067p.size() >= this.f39038G) {
                break;
            }
            m18658u((C9494l) linkedList.poll());
            z9 = true;
        }
        return z9;
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1368f(this.f39065n.f36365c, "logId");
        c0468m0M22073b.m1372j(this.f39054c, "address");
        return c0468m0M22073b.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m18658u(C9494l c9494l) {
        AbstractC12580pf.m22117n("StreamId already assigned", c9494l.f39020m.f39009L == -1);
        this.f39067p.put(Integer.valueOf(this.f39066o), c9494l);
        if (!this.f39033B) {
            this.f39033B = true;
            C8996d2 c8996d2 = this.f39041J;
            if (c8996d2 != null) {
                c8996d2.m18301b();
            }
        }
        if (c9494l.f37351d) {
            this.f39049R.m2710T0(c9494l, true);
        }
        C9493k c9493k = c9494l.f39020m;
        int i11 = this.f39066o;
        AbstractC12580pf.m22115l(i11, "the stream has been started with id %s", c9493k.f39009L == -1);
        c9493k.f39009L = i11;
        C8626f1 c8626f1 = c9493k.f39004G;
        c9493k.f39008K = new C9508z(c8626f1, i11, c8626f1.f36353a, c9493k);
        C9493k c9493k2 = c9493k.f39010M.f39020m;
        AbstractC12580pf.m22118o(c9493k2.f37326k != null);
        synchronized (c9493k2.f37317b) {
            AbstractC12580pf.m22117n("Already allocated", !c9493k2.f37321f);
            c9493k2.f37321f = true;
        }
        c9493k2.m18261f();
        C9097r5 c9097r5 = c9493k2.f37318c;
        c9097r5.getClass();
        c9097r5.f37714a.mo18358c();
        if (c9493k.f39006I) {
            C9486d c9486d = c9493k.f39003F;
            boolean z9 = c9493k.f39010M.f39023p;
            int i12 = c9493k.f39009L;
            ArrayList arrayList = c9493k.f39013y;
            c9486d.getClass();
            try {
                C9884i c9884i = c9486d.f38958b.f38941a;
                synchronized (c9884i) {
                    if (c9884i.f40543e) {
                        throw new IOException("closed");
                    }
                    c9884i.m19122d(i12, arrayList, z9);
                }
            } catch (IOException e2) {
                c9486d.f38957a.m18653o(e2);
            }
            for (AbstractC8630h abstractC8630h : c9493k.f39010M.f39018k.f37596a) {
                abstractC8630h.mo17756i();
            }
            c9493k.f39013y = null;
            C5906g c5906g = c9493k.f39014z;
            if (c5906g.f26512b > 0) {
                c9493k.f39004G.m17730m(c9493k.f38998A, c9493k.f39008K, c5906g, c9493k.f38999B);
            }
            c9493k.f39006I = false;
        }
        EnumC8623e1 enumC8623e1 = (EnumC8623e1) c9494l.f39016i.f31297d;
        if ((enumC8623e1 != EnumC8623e1.UNARY && enumC8623e1 != EnumC8623e1.SERVER_STREAMING) || c9494l.f39023p) {
            this.f39062k.flush();
        }
        int i13 = this.f39066o;
        if (i13 < 2147483645) {
            this.f39066o = i13 + 2;
        } else {
            this.f39066o = EnumC1814f0.EDITION_MAX_VALUE;
            m18656s(EnumC1814f0.EDITION_MAX_VALUE, EnumC9876a.NO_ERROR, C8668t1.f36457m.m17841h("Stream ids exhausted"));
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m18659v() {
        if (this.f39075x == null || !this.f39067p.isEmpty() || !this.f39039H.isEmpty() || this.f39032A) {
            return;
        }
        this.f39032A = true;
        C8996d2 c8996d2 = this.f39041J;
        if (c8996d2 != null) {
            synchronized (c8996d2) {
                try {
                    EnumC8989c2 enumC8989c2 = c8996d2.f37371d;
                    EnumC8989c2 enumC8989c3 = EnumC8989c2.DISCONNECTED;
                    if (enumC8989c2 != enumC8989c3) {
                        c8996d2.f37371d = enumC8989c3;
                        ScheduledFuture scheduledFuture = c8996d2.f37372e;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        ScheduledFuture scheduledFuture2 = c8996d2.f37373f;
                        if (scheduledFuture2 != null) {
                            scheduledFuture2.cancel(false);
                            c8996d2.f37373f = null;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        C9065n1 c9065n1 = this.f39077z;
        if (c9065n1 != null) {
            C8668t1 c8668t1M18650l = m18650l();
            synchronized (c9065n1) {
                try {
                    if (!c9065n1.f37621d) {
                        c9065n1.f37621d = true;
                        c9065n1.f37622e = c8668t1M18650l;
                        LinkedHashMap linkedHashMap = c9065n1.f37620c;
                        c9065n1.f37620c = null;
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            try {
                                ((Executor) entry.getValue()).execute(new RunnableC9058m1((C8982b2) entry.getKey(), c8668t1M18650l));
                            } catch (Throwable th3) {
                                C9065n1.f37617g.log(Level.SEVERE, "Failed to execute PingCallback", th3);
                            }
                        }
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            this.f39077z = null;
        }
        if (!this.f39076y) {
            this.f39076y = true;
            this.f39062k.m18632e(EnumC9876a.NO_ERROR, new byte[0]);
        }
        this.f39062k.close();
    }
}
