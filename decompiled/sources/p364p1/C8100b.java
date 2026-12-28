package p364p1;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import g10.C5020e;
import kotlin.jvm.internal.AbstractC6406k;
import p274l1.AbstractC6516a;
import p274l1.C6518c;
import p274l1.C6519d;
import p274l1.C6520e;
import p274l1.C6521f;
import p299m1.AbstractC7038a0;
import p299m1.C7039b;
import p299m1.C7051h;
import p299m1.C7072x;
import p299m1.C7073y;
import p299m1.C7074z;
import p299m1.InterfaceC7042c0;
import p306m8.C7238b;
import p333o1.AbstractC7764c;
import p333o1.C7763b;
import p334o2.C7774e;
import p403qr.C8626f1;
import p403qr.C8642l;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;
import p522w9.AbstractC11209nd;
import p578y9.AbstractC12396fa;
import p600z.AbstractC12936e0;
import p600z.C12958y;

/* JADX INFO: renamed from: p1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C8100b {

    /* JADX INFO: renamed from: a */
    public final C8101c f34228a;

    /* JADX INFO: renamed from: f */
    public Outline f34233f;

    /* JADX INFO: renamed from: j */
    public float f34237j;

    /* JADX INFO: renamed from: k */
    public AbstractC7038a0 f34238k;

    /* JADX INFO: renamed from: l */
    public InterfaceC7042c0 f34239l;

    /* JADX INFO: renamed from: m */
    public C7051h f34240m;

    /* JADX INFO: renamed from: n */
    public boolean f34241n;

    /* JADX INFO: renamed from: o */
    public C8626f1 f34242o;

    /* JADX INFO: renamed from: p */
    public int f34243p;

    /* JADX INFO: renamed from: r */
    public boolean f34245r;

    /* JADX INFO: renamed from: s */
    public long f34246s;

    /* JADX INFO: renamed from: t */
    public long f34247t;

    /* JADX INFO: renamed from: u */
    public long f34248u;

    /* JADX INFO: renamed from: v */
    public boolean f34249v;

    /* JADX INFO: renamed from: w */
    public RectF f34250w;

    /* JADX INFO: renamed from: b */
    public InterfaceC10641b f34229b = AbstractC7764c.f32518a;

    /* JADX INFO: renamed from: c */
    public EnumC10649j f34230c = EnumC10649j.Ltr;

    /* JADX INFO: renamed from: d */
    public AbstractC6406k f34231d = C8099a.f34227b;

    /* JADX INFO: renamed from: e */
    public final C7774e f34232e = new C7774e(2, this);

    /* JADX INFO: renamed from: g */
    public boolean f34234g = true;

    /* JADX INFO: renamed from: h */
    public long f34235h = 0;

    /* JADX INFO: renamed from: i */
    public long f34236i = 9205357640488583168L;

    /* JADX INFO: renamed from: q */
    public final C5020e f34244q = new C5020e(6);

    static {
        int i11 = AbstractC8102d.f34270a;
        int i12 = AbstractC8102d.f34270a;
    }

    public C8100b(C8101c c8101c) {
        this.f34228a = c8101c;
        c8101c.m17189c(false);
        this.f34246s = 0L;
        this.f34247t = 0L;
        this.f34248u = 9205357640488583168L;
    }

    /* JADX INFO: renamed from: a */
    public final void m17181a() {
        C8101c c8101c = this.f34228a;
        RenderNode renderNode = c8101c.f34253c;
        if (this.f34234g) {
            boolean z9 = this.f34249v;
            if (z9 || c8101c.f34261k > 0.0f) {
                InterfaceC7042c0 interfaceC7042c0 = this.f34239l;
                if (interfaceC7042c0 != null) {
                    RectF rectF = this.f34250w;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.f34250w = rectF;
                    }
                    if (!(interfaceC7042c0 instanceof C7051h)) {
                        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                    }
                    ((C7051h) interfaceC7042c0).f30180a.computeBounds(rectF, false);
                    Outline outline = this.f34233f;
                    if (outline == null) {
                        outline = new Outline();
                        this.f34233f = outline;
                    }
                    C8103e.f34271a.m17190a(outline, interfaceC7042c0);
                    this.f34241n = !outline.canClip();
                    this.f34239l = interfaceC7042c0;
                    outline.setAlpha(c8101c.f34257g);
                    Math.round(rectF.width());
                    Math.round(rectF.height());
                    renderNode.setOutline(outline);
                    c8101c.f34256f = true;
                    c8101c.m17188a();
                    if (this.f34241n && this.f34249v) {
                        c8101c.m17189c(false);
                        renderNode.discardDisplayList();
                    } else {
                        c8101c.m17189c(this.f34249v);
                    }
                } else {
                    c8101c.m17189c(z9);
                    Outline outline2 = this.f34233f;
                    if (outline2 == null) {
                        outline2 = new Outline();
                        this.f34233f = outline2;
                    }
                    Outline outline3 = outline2;
                    long jM21910b = AbstractC12396fa.m21910b(this.f34247t);
                    long j11 = this.f34235h;
                    long j12 = this.f34236i;
                    long j13 = j12 == 9205357640488583168L ? jM21910b : j12;
                    outline3.setRoundRect(Math.round(C6518c.m14522d(j11)), Math.round(C6518c.m14523e(j11)), Math.round(C6521f.m14539d(j13) + C6518c.m14522d(j11)), Math.round(C6521f.m14537b(j13) + C6518c.m14523e(j11)), this.f34237j);
                    outline3.setAlpha(c8101c.f34257g);
                    Math.round(C6521f.m14539d(j13));
                    Math.round(C6521f.m14537b(j13));
                    renderNode.setOutline(outline3);
                    c8101c.f34256f = true;
                    c8101c.m17188a();
                }
            } else {
                c8101c.m17189c(false);
                renderNode.setOutline(null);
                c8101c.f34256f = false;
                c8101c.m17188a();
            }
        }
        this.f34234g = false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x005e A[LOOP:0: B:14:0x0027->B:24:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0061 A[EDGE_INSN: B:29:0x0061->B:25:0x0061 BREAK  A[LOOP:0: B:14:0x0027->B:24:0x005e], SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final void m17182b() {
        if (this.f34245r && this.f34243p == 0) {
            C5020e c5020e = this.f34244q;
            C8100b c8100b = (C8100b) c5020e.f23660d;
            if (c8100b != null) {
                c8100b.m17184d();
                c5020e.f23660d = null;
            }
            C12958y c12958y = (C12958y) c5020e.f23661e;
            if (c12958y != null) {
                Object[] objArr = c12958y.f47928b;
                long[] jArr = c12958y.f47927a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i11 = 0;
                    while (true) {
                        long j11 = jArr[i11];
                        if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i11 != length) {
                                break;
                                break;
                            }
                            i11++;
                        } else {
                            int i12 = 8 - ((~(i11 - length)) >>> 31);
                            for (int i13 = 0; i13 < i12; i13++) {
                                if ((255 & j11) < 128) {
                                    ((C8100b) objArr[(i11 << 3) + i13]).m17184d();
                                }
                                j11 >>= 8;
                            }
                            if (i12 != 8) {
                                break;
                            } else if (i11 != length) {
                                break;
                            } else {
                                i11++;
                            }
                        }
                    }
                }
                c12958y.m22496b();
            }
            this.f34228a.f34253c.discardDisplayList();
        }
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC7038a0 m17183c() {
        AbstractC7038a0 c7073y;
        AbstractC7038a0 abstractC7038a0 = this.f34238k;
        InterfaceC7042c0 interfaceC7042c0 = this.f34239l;
        if (abstractC7038a0 != null) {
            return abstractC7038a0;
        }
        if (interfaceC7042c0 != null) {
            C7072x c7072x = new C7072x(interfaceC7042c0);
            this.f34238k = c7072x;
            return c7072x;
        }
        long jM21910b = AbstractC12396fa.m21910b(this.f34247t);
        long j11 = this.f34235h;
        long j12 = this.f34236i;
        if (j12 != 9205357640488583168L) {
            jM21910b = j12;
        }
        float fM14522d = C6518c.m14522d(j11);
        float fM14523e = C6518c.m14523e(j11);
        float fM14539d = C6521f.m14539d(jM21910b) + fM14522d;
        float fM14537b = C6521f.m14537b(jM21910b) + fM14523e;
        float f11 = this.f34237j;
        if (f11 > 0.0f) {
            long jM20504a = AbstractC11209nd.m20504a(f11, f11);
            long jM20504a2 = AbstractC11209nd.m20504a(AbstractC6516a.m14514b(jM20504a), AbstractC6516a.m14515c(jM20504a));
            c7073y = new C7074z(new C6520e(fM14522d, fM14523e, fM14539d, fM14537b, jM20504a2, jM20504a2, jM20504a2, jM20504a2));
        } else {
            c7073y = new C7073y(new C6519d(fM14522d, fM14523e, fM14539d, fM14537b));
        }
        this.f34238k = c7073y;
        return c7073y;
    }

    /* JADX INFO: renamed from: d */
    public final void m17184d() {
        this.f34243p--;
        m17182b();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00bd A[LOOP:0: B:22:0x0086->B:32:0x00bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c0 A[EDGE_INSN: B:41:0x00c0->B:33:0x00c0 BREAK  A[LOOP:0: B:22:0x0086->B:32:0x00bd], SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public final void m17185e() {
        C5020e c5020e = this.f34244q;
        c5020e.f23658b = (C8100b) c5020e.f23660d;
        C12958y c12958y = (C12958y) c5020e.f23661e;
        if (c12958y != null && c12958y.m22502h()) {
            C12958y c12958y2 = (C12958y) c5020e.f23662f;
            if (c12958y2 == null) {
                int i11 = AbstractC12936e0.f47852a;
                c12958y2 = new C12958y();
                c5020e.f23662f = c12958y2;
            }
            c12958y2.m22503i(c12958y);
            c12958y.m22496b();
        }
        c5020e.f23659c = true;
        InterfaceC10641b interfaceC10641b = this.f34229b;
        EnumC10649j enumC10649j = this.f34230c;
        C7774e c7774e = this.f34232e;
        C8101c c8101c = this.f34228a;
        C7763b c7763b = c8101c.f34252b;
        RenderNode renderNode = c8101c.f34253c;
        RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
        try {
            C8642l c8642l = c8101c.f34251a;
            C7039b c7039b = (C7039b) c8642l.f36396b;
            Canvas canvas = c7039b.f30150a;
            c7039b.f30150a = recordingCanvasBeginRecording;
            C7238b c7238b = c7763b.f32515b;
            c7238b.m15548I(interfaceC10641b);
            c7238b.m15549J(enumC10649j);
            c7238b.f30698c = this;
            c7238b.m15550K(c8101c.f34254d);
            c7238b.m15547H(c7039b);
            c7774e.invoke(c7763b);
            ((C7039b) c8642l.f36396b).f30150a = canvas;
            renderNode.endRecording();
            c5020e.f23659c = false;
            C8100b c8100b = (C8100b) c5020e.f23658b;
            if (c8100b != null) {
                c8100b.m17184d();
            }
            C12958y c12958y3 = (C12958y) c5020e.f23662f;
            if (c12958y3 == null || !c12958y3.m22502h()) {
                return;
            }
            Object[] objArr = c12958y3.f47928b;
            long[] jArr = c12958y3.f47927a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i12 = 0;
                while (true) {
                    long j11 = jArr[i12];
                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i12 != length) {
                            break;
                            break;
                        }
                        i12++;
                    } else {
                        int i13 = 8 - ((~(i12 - length)) >>> 31);
                        for (int i14 = 0; i14 < i13; i14++) {
                            if ((255 & j11) < 128) {
                                ((C8100b) objArr[(i12 << 3) + i14]).m17184d();
                            }
                            j11 >>= 8;
                        }
                        if (i13 != 8) {
                            break;
                        } else if (i12 != length) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                }
            }
            c12958y3.m22496b();
        } catch (Throwable th2) {
            renderNode.endRecording();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m17186f(long j11, long j12, float f11) {
        if (C6518c.m14520b(this.f34235h, j11) && C6521f.m14536a(this.f34236i, j12) && this.f34237j == f11 && this.f34239l == null) {
            return;
        }
        this.f34238k = null;
        this.f34239l = null;
        this.f34234g = true;
        this.f34241n = false;
        this.f34235h = j11;
        this.f34236i = j12;
        this.f34237j = f11;
        m17181a();
    }
}
