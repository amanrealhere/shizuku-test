package p430rr;

import a20.C0072c;
import cc.AbstractC1625g;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import p257k3.AbstractC6317a;
import p321nd.C7539a;
import p403qr.AbstractC8630h;
import p403qr.C8633i;
import p403qr.C8668t1;
import p403qr.C8677w1;
import p403qr.InterfaceC8636j;
import p403qr.InterfaceC8637j0;
import p403qr.InterfaceC8669u;
import p578y9.AbstractC12580pf;
import sr.C9506x;

/* JADX INFO: renamed from: rr.j3 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9039j3 implements InterfaceC8995d1 {

    /* JADX INFO: renamed from: H */
    public final C7539a f37529H;

    /* JADX INFO: renamed from: L */
    public final C9062m5 f37530L;

    /* JADX INFO: renamed from: M */
    public boolean f37531M;

    /* JADX INFO: renamed from: Q */
    public int f37532Q;

    /* JADX INFO: renamed from: Y */
    public long f37534Y;

    /* JADX INFO: renamed from: a */
    public final AbstractC8986c f37535a;

    /* JADX INFO: renamed from: c */
    public C9506x f37537c;

    /* JADX INFO: renamed from: d */
    public int f37538d;

    /* JADX INFO: renamed from: b */
    public int f37536b = -1;

    /* JADX INFO: renamed from: e */
    public InterfaceC8636j f37539e = C8633i.f36378b;

    /* JADX INFO: renamed from: f */
    public final C0072c f37540f = new C0072c(3, this);

    /* JADX INFO: renamed from: s */
    public final ByteBuffer f37541s = ByteBuffer.allocate(5);

    /* JADX INFO: renamed from: X */
    public int f37533X = -1;

    public C9039j3(AbstractC8986c abstractC8986c, C7539a c7539a, C9062m5 c9062m5) {
        this.f37535a = abstractC8986c;
        this.f37529H = c7539a;
        this.f37530L = c9062m5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static int m18369g(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (inputStream instanceof InterfaceC8669u) {
            return ((InterfaceC8669u) inputStream).mo12324a(outputStream);
        }
        int i11 = AbstractC1625g.f6575a;
        inputStream.getClass();
        outputStream.getClass();
        byte[] bArr = new byte[SpenSettingSelectionInfo.FIND_TYPE_PAINTING];
        long j11 = 0;
        while (true) {
            int i12 = inputStream.read(bArr);
            if (i12 == -1) {
                break;
            }
            outputStream.write(bArr, 0, i12);
            j11 += (long) i12;
        }
        AbstractC12580pf.m22109f(j11 <= 2147483647L, "Message size overflow: %s", j11);
        return (int) j11;
    }

    /* JADX INFO: renamed from: a */
    public final void m18370a(boolean z9, boolean z11) {
        C9506x c9506x = this.f37537c;
        this.f37537c = null;
        this.f37535a.m18282n(c9506x, z9, z11, this.f37532Q);
        this.f37532Q = 0;
    }

    @Override // p430rr.InterfaceC8995d1
    /* JADX INFO: renamed from: b */
    public final InterfaceC8995d1 mo12449b(InterfaceC8636j interfaceC8636j) {
        this.f37539e = interfaceC8636j;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final void m18371c(C9032i3 c9032i3, boolean z9) {
        ArrayList arrayList = c9032i3.f37474a;
        Iterator it = arrayList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            i11 += ((C9506x) it.next()).f39098c;
        }
        int i12 = this.f37536b;
        if (i12 >= 0 && i11 > i12) {
            C8668t1 c8668t1 = C8668t1.f36454j;
            Locale locale = Locale.US;
            throw c8668t1.m17841h("message too large " + i11 + " > " + i12).m17837a();
        }
        ByteBuffer byteBuffer = this.f37541s;
        byteBuffer.clear();
        byteBuffer.put(z9 ? (byte) 1 : (byte) 0).putInt(i11);
        this.f37529H.getClass();
        C9506x c9506xM16071c = C7539a.m16071c(5);
        c9506xM16071c.m18666a(byteBuffer.array(), 0, byteBuffer.position());
        if (i11 == 0) {
            this.f37537c = c9506xM16071c;
            return;
        }
        int i13 = this.f37532Q - 1;
        AbstractC8986c abstractC8986c = this.f37535a;
        abstractC8986c.m18282n(c9506xM16071c, false, false, i13);
        this.f37532Q = 1;
        for (int i14 = 0; i14 < arrayList.size() - 1; i14++) {
            abstractC8986c.m18282n((C9506x) arrayList.get(i14), false, false, 0);
        }
        this.f37537c = (C9506x) AbstractC2834b.m8491h(1, arrayList);
        this.f37534Y = i11;
    }

    @Override // p430rr.InterfaceC8995d1
    public final void close() {
        if (this.f37531M) {
            return;
        }
        this.f37531M = true;
        C9506x c9506x = this.f37537c;
        if (c9506x != null && c9506x.f39098c == 0) {
            this.f37537c = null;
        }
        m18370a(true, true);
    }

    /* JADX INFO: renamed from: d */
    public final int m18372d(InputStream inputStream) throws IOException {
        C9032i3 c9032i3 = new C9032i3(this);
        OutputStream outputStreamMo17774k = this.f37539e.mo17774k(c9032i3);
        try {
            int iM18369g = m18369g(inputStream, outputStreamMo17774k);
            outputStreamMo17774k.close();
            int i11 = this.f37536b;
            if (i11 < 0 || iM18369g <= i11) {
                m18371c(c9032i3, true);
                return iM18369g;
            }
            C8668t1 c8668t1 = C8668t1.f36454j;
            Locale locale = Locale.US;
            throw c8668t1.m17841h("message too large " + iM18369g + " > " + i11).m17837a();
        } catch (Throwable th2) {
            outputStreamMo17774k.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m18373e(int i11, int i12, byte[] bArr) {
        while (i12 > 0) {
            C9506x c9506x = this.f37537c;
            if (c9506x != null && c9506x.f39097b == 0) {
                m18370a(false, false);
            }
            if (this.f37537c == null) {
                AbstractC12580pf.m22117n("knownLengthPendingAllocation reached 0", this.f37538d > 0);
                int i13 = this.f37538d;
                this.f37529H.getClass();
                C9506x c9506xM16071c = C7539a.m16071c(i13);
                this.f37537c = c9506xM16071c;
                int i14 = this.f37538d;
                this.f37538d = i14 - Math.min(i14, c9506xM16071c.f39097b);
            }
            int iMin = Math.min(i12, this.f37537c.f39097b);
            this.f37537c.m18666a(bArr, i11, iMin);
            i11 += iMin;
            i12 -= iMin;
        }
    }

    @Override // p430rr.InterfaceC8995d1
    /* JADX INFO: renamed from: f */
    public final void mo12451f(int i11) {
        AbstractC12580pf.m22117n("max size already set", this.f37536b == -1);
        this.f37536b = i11;
    }

    @Override // p430rr.InterfaceC8995d1
    public final void flush() {
        C9506x c9506x = this.f37537c;
        if (c9506x == null || c9506x.f39098c <= 0) {
            return;
        }
        m18370a(false, true);
    }

    /* JADX INFO: renamed from: h */
    public final int m18374h(InputStream inputStream, int i11) throws IOException {
        if (i11 == -1) {
            C9032i3 c9032i3 = new C9032i3(this);
            int iM18369g = m18369g(inputStream, c9032i3);
            m18371c(c9032i3, false);
            return iM18369g;
        }
        this.f37534Y = i11;
        int i12 = this.f37536b;
        if (i12 < 0 || i11 <= i12) {
            ByteBuffer byteBuffer = this.f37541s;
            byteBuffer.clear();
            byteBuffer.put((byte) 0).putInt(i11);
            this.f37538d = i11 + 5;
            m18373e(0, byteBuffer.position(), byteBuffer.array());
            return m18369g(inputStream, this.f37540f);
        }
        C8668t1 c8668t1 = C8668t1.f36454j;
        Locale locale = Locale.US;
        throw c8668t1.m17841h("message too large " + i11 + " > " + i12).m17837a();
    }

    @Override // p430rr.InterfaceC8995d1
    public final boolean isClosed() {
        return this.f37531M;
    }

    @Override // p430rr.InterfaceC8995d1
    /* JADX INFO: renamed from: j */
    public final void mo12454j(InputStream inputStream) {
        if (this.f37531M) {
            throw new IllegalStateException("Framer already closed");
        }
        this.f37532Q++;
        int i11 = this.f37533X + 1;
        this.f37533X = i11;
        this.f37534Y = 0L;
        C9062m5 c9062m5 = this.f37530L;
        AbstractC8630h[] abstractC8630hArr = c9062m5.f37596a;
        AbstractC8630h[] abstractC8630hArr2 = c9062m5.f37596a;
        int i12 = 0;
        for (AbstractC8630h abstractC8630h : abstractC8630hArr) {
            abstractC8630h.mo17757j(i11);
        }
        boolean z9 = this.f37539e != C8633i.f36378b;
        try {
            int iAvailable = ((inputStream instanceof InterfaceC8637j0) || (inputStream instanceof ByteArrayInputStream)) ? inputStream.available() : -1;
            int iM18374h = (iAvailable == 0 || !z9) ? m18374h(inputStream, iAvailable) : m18372d(inputStream);
            if (iAvailable != -1 && iM18374h != iAvailable) {
                throw C8668t1.f36456l.m17841h(AbstractC6317a.m14163g(iM18374h, iAvailable, "Message length inaccurate ", " != ")).m17837a();
            }
            long j11 = iM18374h;
            for (AbstractC8630h abstractC8630h2 : abstractC8630hArr2) {
                abstractC8630h2.mo17759l(j11);
            }
            long j12 = this.f37534Y;
            for (AbstractC8630h abstractC8630h3 : abstractC8630hArr2) {
                abstractC8630h3.mo17760m(j12);
            }
            int i13 = this.f37533X;
            long j13 = this.f37534Y;
            AbstractC8630h[] abstractC8630hArr3 = c9062m5.f37596a;
            int length = abstractC8630hArr3.length;
            while (i12 < length) {
                long j14 = j13;
                long j15 = j11;
                abstractC8630hArr3[i12].mo17758k(i13, j14, j15);
                i12++;
                j11 = j15;
                j13 = j14;
            }
        } catch (IOException e2) {
            throw C8668t1.f36456l.m17841h("Failed to frame message").m17840g(e2).m17837a();
        } catch (C8677w1 e11) {
            throw e11;
        } catch (RuntimeException e12) {
            throw C8668t1.f36456l.m17841h("Failed to frame message").m17840g(e12).m17837a();
        }
    }
}
