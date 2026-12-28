package okhttp3;

import java.io.Closeable;
import kotlin.jvm.internal.AbstractC6405j;
import p504vm.C10762a;
import p513vy.AbstractC10866h0;
import p513vy.C10862f0;
import p513vy.C10879r;
import p513vy.C10880s;
import p513vy.C10882u;
import p513vy.EnumC10856c0;
import p624zy.C13219d;

/* JADX INFO: loaded from: classes2.dex */
public final class Response implements Closeable {

    /* JADX INFO: renamed from: H */
    public final Response f32769H;

    /* JADX INFO: renamed from: L */
    public final Response f32770L;

    /* JADX INFO: renamed from: M */
    public final Response f32771M;

    /* JADX INFO: renamed from: Q */
    public final long f32772Q;

    /* JADX INFO: renamed from: X */
    public final long f32773X;

    /* JADX INFO: renamed from: Y */
    public final C13219d f32774Y;

    /* JADX INFO: renamed from: a */
    public final C10762a f32775a;

    /* JADX INFO: renamed from: b */
    public final EnumC10856c0 f32776b;

    /* JADX INFO: renamed from: c */
    public final String f32777c;

    /* JADX INFO: renamed from: d */
    public final int f32778d;

    /* JADX INFO: renamed from: e */
    public final C10879r f32779e;

    /* JADX INFO: renamed from: f */
    public final C10880s f32780f;

    /* JADX INFO: renamed from: s */
    public final AbstractC10866h0 f32781s;

    public Response(C10762a request, EnumC10856c0 protocol, String message, int i11, C10879r c10879r, C10880s c10880s, AbstractC10866h0 abstractC10866h0, Response response, Response response2, Response response3, long j11, long j12, C13219d c13219d) {
        AbstractC6405j.m14278f(request, "request");
        AbstractC6405j.m14278f(protocol, "protocol");
        AbstractC6405j.m14278f(message, "message");
        this.f32775a = request;
        this.f32776b = protocol;
        this.f32777c = message;
        this.f32778d = i11;
        this.f32779e = c10879r;
        this.f32780f = c10880s;
        this.f32781s = abstractC10866h0;
        this.f32769H = response;
        this.f32770L = response2;
        this.f32771M = response3;
        this.f32772Q = j11;
        this.f32773X = j12;
        this.f32774Y = c13219d;
    }

    /* JADX INFO: renamed from: a */
    public static String m16615a(String str, Response response) {
        response.getClass();
        String strM20260e = response.f32780f.m20260e(str);
        if (strM20260e == null) {
            return null;
        }
        return strM20260e;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AbstractC10866h0 abstractC10866h0 = this.f32781s;
        if (abstractC10866h0 == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        abstractC10866h0.close();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m16616d() {
        int i11 = this.f32778d;
        return 200 <= i11 && i11 < 300;
    }

    /* JADX INFO: renamed from: e */
    public final C10862f0 m16617e() {
        C10862f0 c10862f0 = new C10862f0();
        c10862f0.f43240a = this.f32775a;
        c10862f0.f43241b = this.f32776b;
        c10862f0.f43242c = this.f32778d;
        c10862f0.f43243d = this.f32777c;
        c10862f0.f43244e = this.f32779e;
        c10862f0.f43245f = this.f32780f.m20263j();
        c10862f0.f43246g = this.f32781s;
        c10862f0.f43247h = this.f32769H;
        c10862f0.f43248i = this.f32770L;
        c10862f0.f43249j = this.f32771M;
        c10862f0.f43250k = this.f32772Q;
        c10862f0.f43251l = this.f32773X;
        c10862f0.f43252m = this.f32774Y;
        return c10862f0;
    }

    public final String toString() {
        return "Response{protocol=" + this.f32776b + ", code=" + this.f32778d + ", message=" + this.f32777c + ", url=" + ((C10882u) this.f32775a.f42935c) + '}';
    }
}
