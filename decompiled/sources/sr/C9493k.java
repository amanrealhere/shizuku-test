package sr;

import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.ocr.AbstractC2834b;
import io.grpc.Metadata;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;
import p227iz.C5906g;
import p227iz.C5909j;
import p403qr.AbstractC8630h;
import p403qr.AbstractC8631h0;
import p403qr.AbstractC8634i0;
import p403qr.C8610b;
import p403qr.C8612b1;
import p403qr.C8626f1;
import p403qr.C8668t1;
import p403qr.C8676w0;
import p430rr.AbstractC8986c;
import p430rr.AbstractC9005e4;
import p430rr.AbstractC9023h1;
import p430rr.AbstractC9051l1;
import p430rr.AbstractC9090q5;
import p430rr.C8996d2;
import p430rr.C8998d4;
import p430rr.C9025h3;
import p430rr.C9062m5;
import p430rr.EnumC9131x;
import p430rr.RunnableC8972a;
import p509vt.AbstractC10805b;
import p509vt.C10804a;
import p509vt.C10806c;
import p578y9.AbstractC12580pf;
import tr.C9877b;
import tr.EnumC9876a;

/* JADX INFO: renamed from: sr.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C9493k extends AbstractC9051l1 implements InterfaceC9507y {

    /* JADX INFO: renamed from: A */
    public boolean f38998A;

    /* JADX INFO: renamed from: B */
    public boolean f38999B;

    /* JADX INFO: renamed from: C */
    public boolean f39000C;

    /* JADX INFO: renamed from: D */
    public int f39001D;

    /* JADX INFO: renamed from: E */
    public int f39002E;

    /* JADX INFO: renamed from: F */
    public final C9486d f39003F;

    /* JADX INFO: renamed from: G */
    public final C8626f1 f39004G;

    /* JADX INFO: renamed from: H */
    public final C9498p f39005H;

    /* JADX INFO: renamed from: I */
    public boolean f39006I;

    /* JADX INFO: renamed from: J */
    public final C10806c f39007J;

    /* JADX INFO: renamed from: K */
    public C9508z f39008K;

    /* JADX INFO: renamed from: L */
    public int f39009L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C9494l f39010M;

    /* JADX INFO: renamed from: w */
    public final int f39011w;

    /* JADX INFO: renamed from: x */
    public final Object f39012x;

    /* JADX INFO: renamed from: y */
    public ArrayList f39013y;

    /* JADX INFO: renamed from: z */
    public final C5906g f39014z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9493k(C9494l c9494l, int i11, C9062m5 c9062m5, Object obj, C9486d c9486d, C8626f1 c8626f1, C9498p c9498p, int i12, C8610b c8610b) {
        super(i11, c9062m5, c9494l.f37349b, c8610b);
        this.f39010M = c9494l;
        this.f37580t = StandardCharsets.UTF_8;
        this.f39014z = new C5906g();
        this.f38998A = false;
        this.f38999B = false;
        this.f39000C = false;
        this.f39006I = true;
        this.f39009L = -1;
        AbstractC12580pf.m22112i(obj, "lock");
        this.f39012x = obj;
        this.f39003F = c9486d;
        this.f39004G = c8626f1;
        this.f39005H = c9498p;
        this.f39001D = i12;
        this.f39002E = i12;
        this.f39011w = i12;
        AbstractC10805b.f43109a.getClass();
        this.f39007J = C10804a.f43107a;
    }

    /* JADX INFO: renamed from: k */
    public static void m18636k(C9493k c9493k, Metadata metadata, String str) {
        C8668t1 c8668t1;
        C9494l c9494l = c9493k.f39010M;
        String str2 = c9494l.f39019l;
        C9493k c9493k2 = c9494l.f39020m;
        String str3 = c9494l.f39017j;
        boolean z9 = c9494l.f39023p;
        C9498p c9498p = c9493k.f39005H;
        boolean z11 = c9498p.f39035D == null;
        C9877b c9877b = AbstractC9487e.f38960a;
        AbstractC12580pf.m22112i(metadata, Contract.HEADERS);
        AbstractC12580pf.m22112i(str, "defaultPath");
        AbstractC12580pf.m22112i(str2, "authority");
        metadata.m13224a(AbstractC9023h1.f37433i);
        metadata.m13224a(AbstractC9023h1.f37434j);
        C8676w0 c8676w0 = AbstractC9023h1.f37435k;
        metadata.m13224a(c8676w0);
        ArrayList arrayList = new ArrayList(metadata.f25849b + 7);
        if (z11) {
            arrayList.add(AbstractC9487e.f38961b);
        } else {
            arrayList.add(AbstractC9487e.f38960a);
        }
        if (z9) {
            arrayList.add(AbstractC9487e.f38963d);
        } else {
            arrayList.add(AbstractC9487e.f38962c);
        }
        arrayList.add(new C9877b(C9877b.f40506h, str2));
        arrayList.add(new C9877b(C9877b.f40504f, str));
        arrayList.add(new C9877b(c8676w0.f36299a, str3));
        arrayList.add(AbstractC9487e.f38964e);
        arrayList.add(AbstractC9487e.f38965f);
        Logger logger = AbstractC9090q5.f37691a;
        Charset charset = AbstractC8631h0.f36367a;
        int i11 = metadata.f25849b * 2;
        byte[][] bArr = new byte[i11][];
        Object[] objArr = metadata.f25848a;
        if (objArr instanceof byte[][]) {
            System.arraycopy(objArr, 0, bArr, 0, i11);
        } else {
            for (int i12 = 0; i12 < metadata.f25849b; i12++) {
                int i13 = i12 * 2;
                bArr[i13] = metadata.m13230g(i12);
                int i14 = i13 + 1;
                Object obj = metadata.f25848a[i14];
                if (!(obj instanceof byte[])) {
                    AbstractC2834b.m8509z(obj);
                    throw null;
                }
                bArr[i14] = (byte[]) obj;
            }
        }
        int i15 = 0;
        for (int i16 = 0; i16 < i11; i16 += 2) {
            byte[] bArr2 = bArr[i16];
            byte[] bArr3 = bArr[i16 + 1];
            if (AbstractC9090q5.m18400a(bArr2, AbstractC9090q5.f37692b)) {
                bArr[i15] = bArr2;
                bArr[i15 + 1] = AbstractC8631h0.f36368b.m3473c(bArr3).getBytes(StandardCharsets.US_ASCII);
            } else {
                int length = bArr3.length;
                int i17 = 0;
                while (true) {
                    if (i17 >= length) {
                        bArr[i15] = bArr2;
                        bArr[i15 + 1] = bArr3;
                    } else {
                        byte b9 = bArr3[i17];
                        if (b9 < 32 || b9 > 126) {
                            String str4 = new String(bArr2, StandardCharsets.US_ASCII);
                            Logger logger2 = AbstractC9090q5.f37691a;
                            StringBuilder sbM8501r = AbstractC2834b.m8501r("Metadata key=", str4, ", value=");
                            sbM8501r.append(Arrays.toString(bArr3));
                            sbM8501r.append(" contains invalid ASCII characters");
                            logger2.warning(sbM8501r.toString());
                        } else {
                            i17++;
                        }
                    }
                }
            }
            i15 += 2;
        }
        if (i15 != i11) {
            bArr = (byte[][]) Arrays.copyOfRange(bArr, 0, i15);
        }
        for (int i18 = 0; i18 < bArr.length; i18 += 2) {
            C5909j c5909jM13543g = C5909j.m13543g(bArr[i18]);
            byte[] bArr4 = c5909jM13543g.f26514a;
            if (bArr4.length != 0 && bArr4[0] != 58) {
                arrayList.add(new C9877b(c5909jM13543g, C5909j.m13543g(bArr[i18 + 1])));
            }
        }
        c9493k.f39013y = arrayList;
        String str5 = c9494l.f39019l;
        boolean z12 = C9498p.f39031W;
        C9497o c9497o = c9498p.f39048Q;
        C8668t1 c8668t2 = c9498p.f39075x;
        if (c8668t2 != null) {
            c9493k2.m18262g(c8668t2, EnumC9131x.MISCARRIED, true, new Metadata());
            return;
        }
        if ((c9498p.f39037F instanceof SSLSocket) && !str5.equals(c9498p.f39055d)) {
            if (c9497o.containsKey(str5)) {
                c8668t1 = (C8668t1) c9497o.get(str5);
            } else {
                C8668t1 c8668t1M17841h = c9498p.f39036E.verify(str5, ((SSLSocket) c9498p.f39037F).getSession()) ? C8668t1.f36449e : C8668t1.f36457m.m17841h("HostNameVerifier verification failed for authority '" + str5 + "'");
                if (!c8668t1M17841h.m17839f() && !z12) {
                    C9498p.f39030V.log(Level.WARNING, "HostNameVerifier verification failed for authority '" + str5 + "'. This will be an error in the future.");
                }
                if (c8668t1M17841h.m17839f()) {
                    c8668t1M17841h = C8668t1.f36457m.m17841h("Could not verify authority '" + str5 + "' for the rpc with no X509TrustManager available");
                }
                c9497o.put(str5, c8668t1M17841h);
                c8668t1 = c8668t1M17841h;
            }
            if (!c8668t1.m17839f() && z12) {
                c9493k2.m18262g(c8668t1, EnumC9131x.PROCESSED, true, new Metadata());
                return;
            }
        }
        if (c9498p.f39067p.size() < c9498p.f39038G) {
            c9498p.m18658u(c9494l);
            return;
        }
        c9498p.f39039H.add(c9494l);
        if (!c9498p.f39033B) {
            c9498p.f39033B = true;
            C8996d2 c8996d2 = c9498p.f39041J;
            if (c8996d2 != null) {
                c8996d2.m18301b();
            }
        }
        if (c9494l.f37351d) {
            c9498p.f39049R.m2710T0(c9494l, true);
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m18637l(C9493k c9493k, C5906g c5906g, boolean z9, boolean z11) {
        if (c9493k.f39000C) {
            return;
        }
        if (!c9493k.f39006I) {
            AbstractC12580pf.m22117n("streamId should be set", c9493k.f39009L != -1);
            c9493k.f39004G.m17730m(z9, c9493k.f39008K, c5906g, z11);
        } else {
            c9493k.f39014z.mo2966g(c5906g, (int) c5906g.f26512b);
            c9493k.f38998A |= z9;
            c9493k.f38999B |= z11;
        }
    }

    @Override // p430rr.AbstractC8979b
    /* JADX INFO: renamed from: a */
    public final void mo18256a(int i11) {
        int i12 = this.f39002E - i11;
        this.f39002E = i12;
        float f11 = i12;
        int i13 = this.f39011w;
        if (f11 <= i13 * 0.5f) {
            int i14 = i13 - i12;
            this.f39001D += i14;
            this.f39002E = i12 + i14;
            this.f39003F.m18635l(this.f39009L, i14);
        }
    }

    @Override // p430rr.AbstractC8979b
    /* JADX INFO: renamed from: c */
    public final void mo18258c(boolean z9) {
        if (this.f37330o) {
            this.f39005H.m18647i(this.f39009L, null, EnumC9131x.PROCESSED, false, null, null);
        } else {
            this.f39005H.m18647i(this.f39009L, null, EnumC9131x.PROCESSED, false, EnumC9876a.CANCEL, null);
        }
        AbstractC12580pf.m22117n("status should have been reported on deframer closed", this.f37331p);
        this.f37328m = true;
        if (this.f37332q && z9) {
            m18263h(C8668t1.f36456l.m17841h("Encountered end-of-stream mid-frame"), true, new Metadata());
        }
        RunnableC8972a runnableC8972a = this.f37329n;
        if (runnableC8972a != null) {
            runnableC8972a.run();
            this.f37329n = null;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m18638m(C8668t1 c8668t1, boolean z9, Metadata metadata) throws EOFException {
        if (this.f39000C) {
            return;
        }
        this.f39000C = true;
        if (!this.f39006I) {
            this.f39005H.m18647i(this.f39009L, c8668t1, EnumC9131x.PROCESSED, z9, EnumC9876a.CANCEL, metadata);
            return;
        }
        C9498p c9498p = this.f39005H;
        LinkedList linkedList = c9498p.f39039H;
        C9494l c9494l = this.f39010M;
        linkedList.remove(c9494l);
        c9498p.m18652n(c9494l);
        this.f39013y = null;
        this.f39014z.m13523a();
        this.f39006I = false;
        if (metadata == null) {
            metadata = new Metadata();
        }
        m18263h(c8668t1, true, metadata);
    }

    /* JADX INFO: renamed from: n */
    public final void m18639n(Throwable th2) {
        m18638m(C8668t1.m17836e(th2), true, new Metadata());
    }

    /* JADX INFO: renamed from: o */
    public final void m18640o(int i11, C5906g c5906g, boolean z9) throws Throwable {
        Throwable th2;
        long j11 = c5906g.f26512b;
        int i12 = this.f39001D - (((int) j11) + i11);
        this.f39001D = i12;
        this.f39002E -= i11;
        if (i12 < 0) {
            this.f39003F.m18634j(this.f39009L, EnumC9876a.FLOW_CONTROL_ERROR);
            this.f39005H.m18647i(this.f39009L, C8668t1.f36456l.m17841h("Received data size exceeded our receiving window size"), EnumC9131x.PROCESSED, false, null, null);
            return;
        }
        C9503u c9503u = new C9503u(c5906g);
        C8668t1 c8668t1 = this.f37578r;
        boolean z11 = false;
        if (c8668t1 != null) {
            Charset charset = this.f37580t;
            C8998d4 c8998d4 = AbstractC9005e4.f37387a;
            AbstractC12580pf.m22112i(charset, "charset");
            int i13 = (int) c5906g.f26512b;
            byte[] bArr = new byte[i13];
            c9503u.mo18290j(0, i13, bArr);
            this.f37578r = c8668t1.m17838b("DATA-----------------------------\n".concat(new String(bArr, charset)));
            c9503u.close();
            if (this.f37578r.f36461b.length() > 1000 || z9) {
                m18638m(this.f37578r, false, this.f37579s);
                return;
            }
            return;
        }
        if (!this.f37581u) {
            c9503u.close();
            m18638m(C8668t1.f36456l.m17841h("headers not received before payload"), false, new Metadata());
            return;
        }
        int i14 = (int) j11;
        boolean z12 = true;
        try {
            if (this.f37331p) {
                AbstractC8986c.f37348h.log(Level.INFO, "Received data on closed stream");
                c9503u.close();
            } else {
                try {
                    C9025h3 c9025h3 = this.f37316a;
                    c9025h3.getClass();
                    try {
                        if (c9025h3.isClosed() || c9025h3.f37460i2) {
                            c9503u.close();
                        } else {
                            c9025h3.f37450X.m18298x(c9503u);
                            try {
                                c9025h3.m18322a();
                            } catch (Throwable th3) {
                                th = th3;
                                z12 = false;
                                if (z12) {
                                    c9503u.close();
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    try {
                        m18639n(th5);
                    } catch (Throwable th6) {
                        th2 = th6;
                        if (!z11) {
                            throw th2;
                        }
                        c9503u.close();
                        throw th2;
                    }
                }
            }
            if (z9) {
                if (i14 > 0) {
                    this.f37578r = C8668t1.f36456l.m17841h("Received unexpected EOS on non-empty DATA frame from server");
                } else {
                    this.f37578r = C8668t1.f36456l.m17841h("Received unexpected EOS on empty DATA frame from server");
                }
                Metadata metadata = new Metadata();
                this.f37579s = metadata;
                m18263h(this.f37578r, false, metadata);
            }
        } catch (Throwable th7) {
            th2 = th7;
            z11 = true;
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m18641p(ArrayList arrayList, boolean z9) throws EOFException {
        C8668t1 c8668t1M17838b;
        C8612b1 c8612b1 = AbstractC9051l1.f37577v;
        if (z9) {
            byte[][] bArrM18621a = AbstractC9483a0.m18621a(arrayList);
            int length = bArrM18621a.length / 2;
            Metadata metadata = new Metadata();
            metadata.f25849b = length;
            metadata.f25848a = bArrM18621a;
            if (this.f37578r == null && !this.f37581u) {
                C8668t1 c8668t1M18378j = AbstractC9051l1.m18378j(metadata);
                this.f37578r = c8668t1M18378j;
                if (c8668t1M18378j != null) {
                    this.f37579s = metadata;
                }
            }
            C8668t1 c8668t1 = this.f37578r;
            if (c8668t1 != null) {
                C8668t1 c8668t1M17838b2 = c8668t1.m17838b("trailers: " + metadata);
                this.f37578r = c8668t1M17838b2;
                m18638m(c8668t1M17838b2, false, this.f37579s);
                return;
            }
            C8612b1 c8612b2 = AbstractC8634i0.f36382b;
            C8668t1 c8668t2 = (C8668t1) metadata.m13226c(c8612b2);
            if (c8668t2 != null) {
                c8668t1M17838b = c8668t2.m17841h((String) metadata.m13226c(AbstractC8634i0.f36381a));
            } else if (this.f37581u) {
                c8668t1M17838b = C8668t1.f36451g.m17841h("missing GRPC status in response");
            } else {
                Integer num = (Integer) metadata.m13226c(c8612b1);
                c8668t1M17838b = (num != null ? AbstractC9023h1.m18319f(num.intValue()) : C8668t1.f36456l.m17841h("missing HTTP status code")).m17838b("missing GRPC status, inferred error from HTTP status code");
            }
            metadata.m13224a(c8612b1);
            metadata.m13224a(c8612b2);
            metadata.m13224a(AbstractC8634i0.f36381a);
            if (this.f37331p) {
                AbstractC8986c.f37348h.log(Level.INFO, "Received trailers on closed stream:\n {1}\n {2}", new Object[]{c8668t1M17838b, metadata});
                return;
            }
            for (AbstractC8630h abstractC8630h : this.f37324i.f37596a) {
                abstractC8630h.mo17753f(metadata);
            }
            m18263h(c8668t1M17838b, false, metadata);
            return;
        }
        byte[][] bArrM18621a2 = AbstractC9483a0.m18621a(arrayList);
        int length2 = bArrM18621a2.length / 2;
        Metadata metadata2 = new Metadata();
        metadata2.f25849b = length2;
        metadata2.f25848a = bArrM18621a2;
        C8668t1 c8668t3 = this.f37578r;
        if (c8668t3 != null) {
            this.f37578r = c8668t3.m17838b("headers: " + metadata2);
            return;
        }
        try {
            if (this.f37581u) {
                C8668t1 c8668t1M17841h = C8668t1.f36456l.m17841h("Received headers twice");
                this.f37578r = c8668t1M17841h;
                this.f37578r = c8668t1M17841h.m17838b("headers: " + metadata2);
                this.f37579s = metadata2;
                this.f37580t = AbstractC9051l1.m18377i(metadata2);
                return;
            }
            Integer num2 = (Integer) metadata2.m13226c(c8612b1);
            if (num2 != null && num2.intValue() >= 100 && num2.intValue() < 200) {
                C8668t1 c8668t4 = this.f37578r;
                if (c8668t4 != null) {
                    this.f37578r = c8668t4.m17838b("headers: " + metadata2);
                    this.f37579s = metadata2;
                    this.f37580t = AbstractC9051l1.m18377i(metadata2);
                    return;
                }
                return;
            }
            this.f37581u = true;
            C8668t1 c8668t1M18378j2 = AbstractC9051l1.m18378j(metadata2);
            this.f37578r = c8668t1M18378j2;
            if (c8668t1M18378j2 != null) {
                this.f37578r = c8668t1M18378j2.m17838b("headers: " + metadata2);
                this.f37579s = metadata2;
                this.f37580t = AbstractC9051l1.m18377i(metadata2);
                return;
            }
            metadata2.m13224a(c8612b1);
            metadata2.m13224a(AbstractC8634i0.f36382b);
            metadata2.m13224a(AbstractC8634i0.f36381a);
            m18259d(metadata2);
            C8668t1 c8668t5 = this.f37578r;
            if (c8668t5 != null) {
                this.f37578r = c8668t5.m17838b("headers: " + metadata2);
                this.f37579s = metadata2;
                this.f37580t = AbstractC9051l1.m18377i(metadata2);
            }
        } catch (Throwable th2) {
            C8668t1 c8668t6 = this.f37578r;
            if (c8668t6 != null) {
                this.f37578r = c8668t6.m17838b("headers: " + metadata2);
                this.f37579s = metadata2;
                this.f37580t = AbstractC9051l1.m18377i(metadata2);
            }
            throw th2;
        }
    }
}
