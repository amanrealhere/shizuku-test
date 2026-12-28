package p081d2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RenderNode;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import g10.C5020e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p023b0.C0960d;
import p042c2.InterfaceC1461q1;
import p274l1.AbstractC6516a;
import p274l1.C6517b;
import p274l1.C6518c;
import p274l1.C6519d;
import p274l1.C6520e;
import p299m1.AbstractC7038a0;
import p299m1.AbstractC7041c;
import p299m1.AbstractC7044d0;
import p299m1.AbstractC7058k0;
import p299m1.C7048f0;
import p299m1.C7051h;
import p299m1.C7064p;
import p299m1.C7072x;
import p299m1.C7073y;
import p299m1.C7074z;
import p299m1.InterfaceC7042c0;
import p299m1.InterfaceC7062n;
import p299m1.InterfaceC7069u;
import p306m8.C7238b;
import p333o1.C7763b;
import p364p1.C8100b;
import p364p1.C8101c;
import p403qr.C8626f1;
import p494v2.C10646g;
import p494v2.C10648i;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;
import p522w9.AbstractC11247pd;
import p522w9.AbstractC11304sd;
import p578y9.AbstractC12342ca;
import p578y9.AbstractC12396fa;
import p600z.AbstractC12936e0;
import p600z.C12958y;

/* JADX INFO: renamed from: d2.k1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3764k1 implements InterfaceC1461q1 {

    /* JADX INFO: renamed from: L */
    public float[] f20053L;

    /* JADX INFO: renamed from: M */
    public boolean f20054M;

    /* JADX INFO: renamed from: Z */
    public int f20059Z;

    /* JADX INFO: renamed from: a */
    public C8100b f20060a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC7069u f20061b;

    /* JADX INFO: renamed from: c */
    public final C3790r f20062c;

    /* JADX INFO: renamed from: d */
    public Function2 f20063d;

    /* JADX INFO: renamed from: e */
    public Function0 f20064e;

    /* JADX INFO: renamed from: h2 */
    public AbstractC7038a0 f20066h2;

    /* JADX INFO: renamed from: i2 */
    public C7051h f20067i2;

    /* JADX INFO: renamed from: j2 */
    public C8626f1 f20068j2;

    /* JADX INFO: renamed from: k2 */
    public boolean f20069k2;

    /* JADX INFO: renamed from: s */
    public boolean f20071s;

    /* JADX INFO: renamed from: f */
    public long f20065f = AbstractC12396fa.m21909a(EnumC1814f0.EDITION_MAX_VALUE, EnumC1814f0.EDITION_MAX_VALUE);

    /* JADX INFO: renamed from: H */
    public final float[] f20052H = AbstractC7044d0.m15271k();

    /* JADX INFO: renamed from: Q */
    public InterfaceC10641b f20055Q = AbstractC12342ca.m21872a();

    /* JADX INFO: renamed from: X */
    public EnumC10649j f20057X = EnumC10649j.Ltr;

    /* JADX INFO: renamed from: Y */
    public final C7763b f20058Y = new C7763b();

    /* JADX INFO: renamed from: V1 */
    public long f20056V1 = AbstractC7058k0.f30200a;

    /* JADX INFO: renamed from: l2 */
    public final C0960d f20070l2 = new C0960d(13, this);

    public C3764k1(C8100b c8100b, InterfaceC7069u interfaceC7069u, C3790r c3790r, Function2 function2, Function0 function0) {
        this.f20060a = c8100b;
        this.f20061b = interfaceC7069u;
        this.f20062c = c3790r;
        this.f20063d = function2;
        this.f20064e = function0;
    }

    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: a */
    public final void mo3283a(C7048f0 c7048f0) {
        Function0 function0;
        int i11 = c7048f0.f30166a | this.f20059Z;
        this.f20057X = c7048f0.f30162V1;
        this.f20055Q = c7048f0.f30165Z;
        int i12 = i11 & SpenSettingSelectionInfo.FIND_TYPE_WEB;
        if (i12 != 0) {
            this.f20056V1 = c7048f0.f30160M;
        }
        if ((i11 & 1) != 0) {
            C8100b c8100b = this.f20060a;
            float f11 = c7048f0.f30167b;
            C8101c c8101c = c8100b.f34228a;
            if (c8101c.f34259i != f11) {
                c8101c.f34259i = f11;
                c8101c.f34253c.setScaleX(f11);
            }
        }
        if ((i11 & 2) != 0) {
            C8100b c8100b2 = this.f20060a;
            float f12 = c7048f0.f30168c;
            C8101c c8101c2 = c8100b2.f34228a;
            if (c8101c2.f34260j != f12) {
                c8101c2.f34260j = f12;
                c8101c2.f34253c.setScaleY(f12);
            }
        }
        if ((i11 & 4) != 0) {
            C8100b c8100b3 = this.f20060a;
            float f13 = c7048f0.f30169d;
            C8101c c8101c3 = c8100b3.f34228a;
            if (c8101c3.f34257g != f13) {
                c8101c3.f34257g = f13;
                c8101c3.f34253c.setAlpha(f13);
            }
        }
        if ((i11 & 8) != 0) {
            C8101c c8101c4 = this.f20060a.f34228a;
        }
        if ((i11 & 16) != 0) {
            C8101c c8101c5 = this.f20060a.f34228a;
        }
        boolean z9 = true;
        if ((i11 & 32) != 0) {
            C8100b c8100b4 = this.f20060a;
            float f14 = c7048f0.f30170e;
            C8101c c8101c6 = c8100b4.f34228a;
            if (c8101c6.f34261k != f14) {
                c8101c6.f34261k = f14;
                c8101c6.f34253c.setElevation(f14);
                c8100b4.f34234g = true;
                c8100b4.m17181a();
            }
            if (c7048f0.f30170e > 0.0f && !this.f20069k2 && (function0 = this.f20064e) != null) {
                function0.invoke();
            }
        }
        if ((i11 & 64) != 0) {
            C8100b c8100b5 = this.f20060a;
            long j11 = c7048f0.f30171f;
            C8101c c8101c7 = c8100b5.f34228a;
            if (!C7064p.m15307c(j11, c8101c7.f34262l)) {
                c8101c7.f34262l = j11;
                c8101c7.f34253c.setAmbientShadowColor(AbstractC7044d0.m15280t(j11));
            }
        }
        if ((i11 & 128) != 0) {
            C8100b c8100b6 = this.f20060a;
            long j12 = c7048f0.f30173s;
            C8101c c8101c8 = c8100b6.f34228a;
            if (!C7064p.m15307c(j12, c8101c8.f34263m)) {
                c8101c8.f34263m = j12;
                c8101c8.f34253c.setSpotShadowColor(AbstractC7044d0.m15280t(j12));
            }
        }
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
            C8100b c8100b7 = this.f20060a;
            float f15 = c7048f0.f30158H;
            C8101c c8101c9 = c8100b7.f34228a;
            if (c8101c9.f34264n != f15) {
                c8101c9.f34264n = f15;
                c8101c9.f34253c.setRotationZ(f15);
            }
        }
        if ((i11 & 256) != 0) {
            C8101c c8101c10 = this.f20060a.f34228a;
        }
        if ((i11 & 512) != 0) {
            C8101c c8101c11 = this.f20060a.f34228a;
        }
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0) {
            C8100b c8100b8 = this.f20060a;
            float f16 = c7048f0.f30159L;
            C8101c c8101c12 = c8100b8.f34228a;
            if (c8101c12.f34265o != f16) {
                c8101c12.f34265o = f16;
                c8101c12.f34253c.setCameraDistance(f16);
            }
        }
        if (i12 != 0) {
            if (AbstractC7058k0.m15296a(this.f20056V1, AbstractC7058k0.f30200a)) {
                C8100b c8100b9 = this.f20060a;
                if (!C6518c.m14520b(c8100b9.f34248u, 9205357640488583168L)) {
                    c8100b9.f34248u = 9205357640488583168L;
                    RenderNode renderNode = c8100b9.f34228a.f34253c;
                    if (AbstractC11247pd.m20527b(9205357640488583168L)) {
                        renderNode.resetPivot();
                    } else {
                        renderNode.setPivotX(C6518c.m14522d(9205357640488583168L));
                        renderNode.setPivotY(C6518c.m14523e(9205357640488583168L));
                    }
                }
            } else {
                C8100b c8100b10 = this.f20060a;
                long jM20526a = AbstractC11247pd.m20526a(AbstractC7058k0.m15297b(this.f20056V1) * ((int) (this.f20065f >> 32)), AbstractC7058k0.m15298c(this.f20056V1) * ((int) (this.f20065f & SeslTokenColorPrimitives.basic_token_gray_white)));
                if (!C6518c.m14520b(c8100b10.f34248u, jM20526a)) {
                    c8100b10.f34248u = jM20526a;
                    RenderNode renderNode2 = c8100b10.f34228a.f34253c;
                    if (AbstractC11247pd.m20527b(jM20526a)) {
                        renderNode2.resetPivot();
                    } else {
                        renderNode2.setPivotX(C6518c.m14522d(jM20526a));
                        renderNode2.setPivotY(C6518c.m14523e(jM20526a));
                    }
                }
            }
        }
        if ((i11 & 16384) != 0) {
            C8100b c8100b11 = this.f20060a;
            boolean z11 = c7048f0.f30163X;
            if (c8100b11.f34249v != z11) {
                c8100b11.f34249v = z11;
                c8100b11.f34234g = true;
                c8100b11.m17181a();
            }
        }
        if ((131072 & i11) != 0) {
            C8101c c8101c13 = this.f20060a.f34228a;
        }
        if ((32768 & i11) != 0) {
            C8101c c8101c14 = this.f20060a.f34228a;
            if (c8101c14.f34269s != 0) {
                c8101c14.f34269s = 0;
                RenderNode renderNode3 = c8101c14.f34253c;
                if (c8101c14.f34258h == 3) {
                    C8101c.m17187b(renderNode3, 0);
                } else {
                    C8101c.m17187b(renderNode3, 1);
                }
            }
        }
        if (AbstractC6405j.m14274b(this.f20066h2, c7048f0.f30172h2)) {
            z9 = false;
        } else {
            AbstractC7038a0 abstractC7038a0 = c7048f0.f30172h2;
            this.f20066h2 = abstractC7038a0;
            if (abstractC7038a0 != null) {
                C8100b c8100b12 = this.f20060a;
                if (abstractC7038a0 instanceof C7073y) {
                    C6519d c6519d = ((C7073y) abstractC7038a0).f30221a;
                    c8100b12.m17186f(AbstractC11247pd.m20526a(c6519d.f28598a, c6519d.f28599b), AbstractC11304sd.m20561a(c6519d.m14531c(), c6519d.m14530b()), 0.0f);
                } else if (abstractC7038a0 instanceof C7072x) {
                    InterfaceC7042c0 interfaceC7042c0 = ((C7072x) abstractC7038a0).f30220a;
                    c8100b12.f34238k = null;
                    c8100b12.f34236i = 9205357640488583168L;
                    c8100b12.f34235h = 0L;
                    c8100b12.f34237j = 0.0f;
                    c8100b12.f34234g = true;
                    c8100b12.f34241n = false;
                    c8100b12.f34239l = interfaceC7042c0;
                    c8100b12.m17181a();
                } else if (abstractC7038a0 instanceof C7074z) {
                    C7074z c7074z = (C7074z) abstractC7038a0;
                    C7051h c7051h = c7074z.f30223b;
                    if (c7051h != null) {
                        c8100b12.f34238k = null;
                        c8100b12.f34236i = 9205357640488583168L;
                        c8100b12.f34235h = 0L;
                        c8100b12.f34237j = 0.0f;
                        c8100b12.f34234g = true;
                        c8100b12.f34241n = false;
                        c8100b12.f34239l = c7051h;
                        c8100b12.m17181a();
                    } else {
                        C6520e c6520e = c7074z.f30222a;
                        c8100b12.m17186f(AbstractC11247pd.m20526a(c6520e.f28602a, c6520e.f28603b), AbstractC11304sd.m20561a(c6520e.m14535b(), c6520e.m14534a()), AbstractC6516a.m14514b(c6520e.f28609h));
                    }
                }
            }
        }
        this.f20059Z = c7048f0.f30166a;
        if (i11 != 0 || z9) {
            C3801t2.f20281a.m11153a(this.f20062c);
        }
    }

    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: b */
    public final boolean mo3284b(long j11) {
        float fM14522d = C6518c.m14522d(j11);
        float fM14523e = C6518c.m14523e(j11);
        C8100b c8100b = this.f20060a;
        if (c8100b.f34249v) {
            return AbstractC3763k0.m11096n(c8100b.m17183c(), fM14522d, fM14523e);
        }
        return true;
    }

    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: c */
    public final long mo3285c(long j11, boolean z9) {
        if (!z9) {
            return AbstractC7044d0.m15273m(m11104j(), j11);
        }
        float[] fArrM11104j = m11104j();
        float[] fArrM15271k = this.f20053L;
        if (fArrM15271k == null) {
            fArrM15271k = AbstractC7044d0.m15271k();
            this.f20053L = fArrM15271k;
        }
        if (!AbstractC3763k0.m11094l(fArrM11104j, fArrM15271k)) {
            fArrM15271k = null;
        }
        if (fArrM15271k != null) {
            return AbstractC7044d0.m15273m(fArrM15271k, j11);
        }
        return 9187343241974906880L;
    }

    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: d */
    public final void mo3286d(Function2 function2, Function0 function0) {
        InterfaceC7069u interfaceC7069u = this.f20061b;
        if (interfaceC7069u == null) {
            throw new IllegalArgumentException("currently reuse is only supported when we manage the layer lifecycle");
        }
        if (!this.f20060a.f34245r) {
            throw new IllegalArgumentException("layer should have been released before reuse");
        }
        this.f20060a = interfaceC7069u.mo15286b();
        this.f20071s = false;
        this.f20063d = function2;
        this.f20064e = function0;
        this.f20056V1 = AbstractC7058k0.f30200a;
        this.f20069k2 = false;
        this.f20065f = AbstractC12396fa.m21909a(EnumC1814f0.EDITION_MAX_VALUE, EnumC1814f0.EDITION_MAX_VALUE);
        this.f20066h2 = null;
        this.f20059Z = 0;
    }

    @Override // p042c2.InterfaceC1461q1
    public final void destroy() {
        this.f20063d = null;
        this.f20064e = null;
        this.f20071s = true;
        boolean z9 = this.f20054M;
        C3790r c3790r = this.f20062c;
        if (z9) {
            this.f20054M = false;
            c3790r.m11138p(this, false);
        }
        InterfaceC7069u interfaceC7069u = this.f20061b;
        if (interfaceC7069u != null) {
            interfaceC7069u.mo15285a(this.f20060a);
            c3790r.m11146x(this);
        }
    }

    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: e */
    public final void mo3287e(long j11) {
        if (C10648i.m19975a(j11, this.f20065f)) {
            return;
        }
        this.f20065f = j11;
        if (this.f20054M || this.f20071s) {
            return;
        }
        C3790r c3790r = this.f20062c;
        c3790r.invalidate();
        if (true != this.f20054M) {
            this.f20054M = true;
            c3790r.m11138p(this, true);
        }
    }

    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: f */
    public final void mo3288f(C6517b c6517b, boolean z9) {
        if (!z9) {
            AbstractC7044d0.m15274n(m11104j(), c6517b);
            return;
        }
        float[] fArrM11104j = m11104j();
        float[] fArrM15271k = this.f20053L;
        if (fArrM15271k == null) {
            fArrM15271k = AbstractC7044d0.m15271k();
            this.f20053L = fArrM15271k;
        }
        if (!AbstractC3763k0.m11094l(fArrM11104j, fArrM15271k)) {
            fArrM15271k = null;
        }
        if (fArrM15271k != null) {
            AbstractC7044d0.m15274n(fArrM15271k, c6517b);
            return;
        }
        c6517b.f28592a = 0.0f;
        c6517b.f28593b = 0.0f;
        c6517b.f28594c = 0.0f;
        c6517b.f28595d = 0.0f;
    }

    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: g */
    public final void mo3289g(long j11) {
        C8100b c8100b = this.f20060a;
        if (!C10646g.m19971a(c8100b.f34246s, j11)) {
            c8100b.f34246s = j11;
            long j12 = c8100b.f34247t;
            C8101c c8101c = c8100b.f34228a;
            int i11 = (int) (j11 >> 32);
            int i12 = (int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white);
            c8101c.f34253c.setPosition(i11, i12, ((int) (j12 >> 32)) + i11, ((int) (SeslTokenColorPrimitives.basic_token_gray_white & j12)) + i12);
            c8101c.f34254d = AbstractC12396fa.m21910b(j12);
        }
        C3801t2.f20281a.m11153a(this.f20062c);
    }

    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: h */
    public final void mo3290h() {
        if (this.f20054M) {
            if (!AbstractC7058k0.m15296a(this.f20056V1, AbstractC7058k0.f30200a) && !C10648i.m19975a(this.f20060a.f34247t, this.f20065f)) {
                C8100b c8100b = this.f20060a;
                long jM20526a = AbstractC11247pd.m20526a(AbstractC7058k0.m15297b(this.f20056V1) * ((int) (this.f20065f >> 32)), AbstractC7058k0.m15298c(this.f20056V1) * ((int) (this.f20065f & SeslTokenColorPrimitives.basic_token_gray_white)));
                if (!C6518c.m14520b(c8100b.f34248u, jM20526a)) {
                    c8100b.f34248u = jM20526a;
                    RenderNode renderNode = c8100b.f34228a.f34253c;
                    if (AbstractC11247pd.m20527b(jM20526a)) {
                        renderNode.resetPivot();
                    } else {
                        renderNode.setPivotX(C6518c.m14522d(jM20526a));
                        renderNode.setPivotY(C6518c.m14523e(jM20526a));
                    }
                }
            }
            C8100b c8100b2 = this.f20060a;
            InterfaceC10641b interfaceC10641b = this.f20055Q;
            EnumC10649j enumC10649j = this.f20057X;
            long j11 = this.f20065f;
            if (!C10648i.m19975a(c8100b2.f34247t, j11)) {
                c8100b2.f34247t = j11;
                long j12 = c8100b2.f34246s;
                C8101c c8101c = c8100b2.f34228a;
                int i11 = (int) (j12 >> 32);
                int i12 = (int) (j12 & SeslTokenColorPrimitives.basic_token_gray_white);
                c8101c.f34253c.setPosition(i11, i12, ((int) (j11 >> 32)) + i11, ((int) (SeslTokenColorPrimitives.basic_token_gray_white & j11)) + i12);
                c8101c.f34254d = AbstractC12396fa.m21910b(j11);
                if (c8100b2.f34236i == 9205357640488583168L) {
                    c8100b2.f34234g = true;
                    c8100b2.m17181a();
                }
            }
            c8100b2.f34229b = interfaceC10641b;
            c8100b2.f34230c = enumC10649j;
            c8100b2.f34231d = this.f20070l2;
            c8100b2.m17185e();
            if (this.f20054M) {
                this.f20054M = false;
                this.f20062c.m11138p(this, false);
            }
        }
    }

    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: i */
    public final void mo3291i(InterfaceC7062n interfaceC7062n, C8100b c8100b) {
        float f11;
        float f12;
        Canvas canvasM15258a = AbstractC7041c.m15258a(interfaceC7062n);
        if (!canvasM15258a.isHardwareAccelerated()) {
            C8100b c8100b2 = this.f20060a;
            long j11 = c8100b2.f34246s;
            float f13 = (int) (j11 >> 32);
            float f14 = (int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white);
            long j12 = this.f20065f;
            float f15 = ((int) (j12 >> 32)) + f13;
            float f16 = ((int) (j12 & SeslTokenColorPrimitives.basic_token_gray_white)) + f14;
            if (c8100b2.f34228a.f34257g < 1.0f) {
                C8626f1 c8626f1M15266e = this.f20068j2;
                if (c8626f1M15266e == null) {
                    c8626f1M15266e = AbstractC7044d0.m15266e();
                    this.f20068j2 = c8626f1M15266e;
                }
                c8626f1M15266e.m17734s(this.f20060a.f34228a.f34257g);
                Paint paint = (Paint) c8626f1M15266e.f36354b;
                f11 = f13;
                canvasM15258a.saveLayer(f11, f14, f15, f16, paint);
            } else {
                f11 = f13;
                interfaceC7062n.save();
            }
            interfaceC7062n.mo15255m(f11, f14);
            interfaceC7062n.mo15250h(m11104j());
            C8100b c8100b3 = this.f20060a;
            boolean z9 = c8100b3.f34249v;
            if (z9 && z9) {
                AbstractC7038a0 abstractC7038a0M17183c = c8100b3.m17183c();
                if (abstractC7038a0M17183c instanceof C7073y) {
                    InterfaceC7062n.m15303o(interfaceC7062n, ((C7073y) abstractC7038a0M17183c).f30221a);
                } else if (abstractC7038a0M17183c instanceof C7074z) {
                    C7051h c7051hM15267f = this.f20067i2;
                    if (c7051hM15267f == null) {
                        c7051hM15267f = AbstractC7044d0.m15267f();
                        this.f20067i2 = c7051hM15267f;
                    }
                    c7051hM15267f.m15293d();
                    InterfaceC7042c0.m15260b(c7051hM15267f, ((C7074z) abstractC7038a0M17183c).f30222a);
                    interfaceC7062n.mo15245c(c7051hM15267f);
                } else if (abstractC7038a0M17183c instanceof C7072x) {
                    interfaceC7062n.mo15245c(((C7072x) abstractC7038a0M17183c).f30220a);
                }
            }
            Function2 function2 = this.f20063d;
            if (function2 != null) {
                function2.invoke(interfaceC7062n, null);
            }
            interfaceC7062n.mo15256n();
            return;
        }
        mo3290h();
        boolean z11 = false;
        this.f20069k2 = this.f20060a.f34228a.f34261k > 0.0f;
        C7763b c7763b = this.f20058Y;
        C7238b c7238b = c7763b.f32515b;
        c7238b.m15547H(interfaceC7062n);
        c7238b.f30698c = c8100b;
        C8100b c8100b4 = this.f20060a;
        InterfaceC7062n interfaceC7062nM15564q = c7763b.mo3201Q().m15564q();
        C8100b c8100b5 = (C8100b) c7763b.mo3201Q().f30698c;
        C8101c c8101c = c8100b4.f34228a;
        RenderNode renderNode = c8101c.f34253c;
        if (c8100b4.f34245r) {
            return;
        }
        c8100b4.m17181a();
        if (!renderNode.hasDisplayList()) {
            try {
                c8100b4.m17185e();
            } catch (Throwable unused) {
            }
        }
        boolean z12 = c8101c.f34261k > 0.0f;
        if (z12) {
            interfaceC7062nM15564q.mo15257p();
        }
        Canvas canvasM15258a2 = AbstractC7041c.m15258a(interfaceC7062nM15564q);
        boolean zIsHardwareAccelerated = canvasM15258a2.isHardwareAccelerated();
        if (!zIsHardwareAccelerated) {
            canvasM15258a2.save();
            long j13 = c8100b4.f34246s;
            float f17 = (int) (j13 >> 32);
            float f18 = (int) (j13 & SeslTokenColorPrimitives.basic_token_gray_white);
            long j14 = c8100b4.f34247t;
            float f19 = ((int) (j14 >> 32)) + f17;
            float f21 = f18 + ((int) (j14 & SeslTokenColorPrimitives.basic_token_gray_white));
            float f22 = c8101c.f34257g;
            int i11 = c8101c.f34258h;
            if (f22 < 1.0f || i11 != 3 || c8101c.f34269s == 1) {
                C8626f1 c8626f1M15266e2 = c8100b4.f34242o;
                if (c8626f1M15266e2 == null) {
                    c8626f1M15266e2 = AbstractC7044d0.m15266e();
                    c8100b4.f34242o = c8626f1M15266e2;
                }
                c8626f1M15266e2.m17734s(f22);
                c8626f1M15266e2.m17735t(i11);
                c8626f1M15266e2.m17737v(null);
                f12 = f17;
                canvasM15258a2.saveLayer(f12, f18, f19, f21, (Paint) c8626f1M15266e2.f36354b);
            } else {
                canvasM15258a2.save();
                f12 = f17;
            }
            canvasM15258a2.translate(f12, f18);
            Matrix matrix = c8101c.f34255e;
            if (matrix == null) {
                matrix = new Matrix();
                c8101c.f34255e = matrix;
            }
            renderNode.getMatrix(matrix);
            canvasM15258a2.concat(matrix);
        }
        boolean z13 = !zIsHardwareAccelerated && c8100b4.f34249v;
        if (z13) {
            interfaceC7062nM15564q.save();
            AbstractC7038a0 abstractC7038a0M17183c2 = c8100b4.m17183c();
            if (abstractC7038a0M17183c2 instanceof C7073y) {
                InterfaceC7062n.m15303o(interfaceC7062nM15564q, ((C7073y) abstractC7038a0M17183c2).f30221a);
            } else if (abstractC7038a0M17183c2 instanceof C7074z) {
                C7051h c7051hM15267f2 = c8100b4.f34240m;
                if (c7051hM15267f2 != null) {
                    c7051hM15267f2.f30180a.rewind();
                } else {
                    c7051hM15267f2 = AbstractC7044d0.m15267f();
                    c8100b4.f34240m = c7051hM15267f2;
                }
                InterfaceC7042c0.m15260b(c7051hM15267f2, ((C7074z) abstractC7038a0M17183c2).f30222a);
                interfaceC7062nM15564q.mo15245c(c7051hM15267f2);
            } else if (abstractC7038a0M17183c2 instanceof C7072x) {
                interfaceC7062nM15564q.mo15245c(((C7072x) abstractC7038a0M17183c2).f30220a);
            }
        }
        if (c8100b5 != null) {
            C5020e c5020e = c8100b5.f34244q;
            if (!c5020e.f23659c) {
                throw new IllegalArgumentException("Only add dependencies during a tracking");
            }
            C12958y c12958y = (C12958y) c5020e.f23661e;
            if (c12958y != null) {
                c12958y.m22495a(c8100b4);
            } else if (((C8100b) c5020e.f23660d) != null) {
                int i12 = AbstractC12936e0.f47852a;
                C12958y c12958y2 = new C12958y();
                C8100b c8100b6 = (C8100b) c5020e.f23660d;
                AbstractC6405j.m14275c(c8100b6);
                c12958y2.m22495a(c8100b6);
                c12958y2.m22495a(c8100b4);
                c5020e.f23661e = c12958y2;
                c5020e.f23660d = null;
            } else {
                c5020e.f23660d = c8100b4;
            }
            C12958y c12958y3 = (C12958y) c5020e.f23662f;
            if (c12958y3 != null) {
                z11 = !c12958y3.m22504j(c8100b4);
            } else if (((C8100b) c5020e.f23658b) != c8100b4) {
                z11 = true;
            } else {
                c5020e.f23658b = null;
            }
            if (z11) {
                c8100b4.f34243p++;
            }
        }
        AbstractC7041c.m15258a(interfaceC7062nM15564q).drawRenderNode(renderNode);
        if (z13) {
            interfaceC7062nM15564q.mo15256n();
        }
        if (z12) {
            interfaceC7062nM15564q.mo15248f();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvasM15258a2.restore();
    }

    @Override // p042c2.InterfaceC1461q1
    public final void invalidate() {
        if (this.f20054M || this.f20071s) {
            return;
        }
        C3790r c3790r = this.f20062c;
        c3790r.invalidate();
        if (true != this.f20054M) {
            this.f20054M = true;
            c3790r.m11138p(this, true);
        }
    }

    /* JADX INFO: renamed from: j */
    public final float[] m11104j() {
        C8100b c8100b = this.f20060a;
        long j11 = c8100b.f34248u;
        C8101c c8101c = c8100b.f34228a;
        long jM20562b = AbstractC11247pd.m20527b(j11) ? AbstractC11304sd.m20562b(AbstractC12396fa.m21910b(this.f20065f)) : c8100b.f34248u;
        int i11 = 0;
        while (true) {
            float[] fArr = this.f20052H;
            if (i11 >= 4) {
                float[] fArrM15271k = AbstractC7044d0.m15271k();
                AbstractC7044d0.m15282v(fArrM15271k, -C6518c.m14522d(jM20562b), -C6518c.m14523e(jM20562b));
                AbstractC7044d0.m15276p(fArr, fArrM15271k);
                float[] fArrM15271k2 = AbstractC7044d0.m15271k();
                AbstractC7044d0.m15282v(fArrM15271k2, 0.0f, 0.0f);
                double d11 = (((double) 0.0f) * 3.141592653589793d) / 180.0d;
                float fCos = (float) Math.cos(d11);
                float fSin = (float) Math.sin(d11);
                float f11 = fArrM15271k2[1];
                float f12 = fArrM15271k2[2];
                float f13 = fArrM15271k2[5];
                float f14 = fArrM15271k2[6];
                float f15 = fArrM15271k2[9];
                float f16 = fArrM15271k2[10];
                float f17 = fArrM15271k2[13];
                float f18 = fArrM15271k2[14];
                fArrM15271k2[1] = (f11 * fCos) - (f12 * fSin);
                fArrM15271k2[2] = (f12 * fCos) + (f11 * fSin);
                fArrM15271k2[5] = (f13 * fCos) - (f14 * fSin);
                fArrM15271k2[6] = (f14 * fCos) + (f13 * fSin);
                fArrM15271k2[9] = (f15 * fCos) - (f16 * fSin);
                fArrM15271k2[10] = (f16 * fCos) + (f15 * fSin);
                fArrM15271k2[13] = (f17 * fCos) - (f18 * fSin);
                fArrM15271k2[14] = (f18 * fCos) + (f17 * fSin);
                float fCos2 = (float) Math.cos(d11);
                float fSin2 = (float) Math.sin(d11);
                float f19 = fArrM15271k2[0];
                float f21 = fArrM15271k2[2];
                float f22 = fArrM15271k2[4];
                float f23 = fArrM15271k2[6];
                float f24 = fArrM15271k2[8];
                float f25 = fArrM15271k2[10];
                float f26 = fArrM15271k2[12];
                float f27 = fArrM15271k2[14];
                fArrM15271k2[0] = (f21 * fSin2) + (f19 * fCos2);
                fArrM15271k2[2] = (f21 * fCos2) + ((-f19) * fSin2);
                fArrM15271k2[4] = (f23 * fSin2) + (f22 * fCos2);
                fArrM15271k2[6] = (f23 * fCos2) + ((-f22) * fSin2);
                fArrM15271k2[8] = (f25 * fSin2) + (f24 * fCos2);
                fArrM15271k2[10] = (f25 * fCos2) + ((-f24) * fSin2);
                fArrM15271k2[12] = (f27 * fSin2) + (f26 * fCos2);
                fArrM15271k2[14] = (f27 * fCos2) + ((-f26) * fSin2);
                double d12 = (((double) c8101c.f34264n) * 3.141592653589793d) / 180.0d;
                float fCos3 = (float) Math.cos(d12);
                float fSin3 = (float) Math.sin(d12);
                float f28 = fArrM15271k2[0];
                float f29 = fArrM15271k2[4];
                float f31 = -fSin3;
                float f32 = fArrM15271k2[1];
                float f33 = fArrM15271k2[5];
                float f34 = fArrM15271k2[2];
                float f35 = fArrM15271k2[6];
                float f36 = fArrM15271k2[3];
                float f37 = fArrM15271k2[7];
                fArrM15271k2[0] = (fSin3 * f29) + (fCos3 * f28);
                fArrM15271k2[1] = (fSin3 * f33) + (fCos3 * f32);
                fArrM15271k2[2] = (fSin3 * f35) + (fCos3 * f34);
                fArrM15271k2[3] = (fSin3 * f37) + (fCos3 * f36);
                fArrM15271k2[4] = (f29 * fCos3) + (f28 * f31);
                fArrM15271k2[5] = (f33 * fCos3) + (f32 * f31);
                fArrM15271k2[6] = (f35 * fCos3) + (f34 * f31);
                fArrM15271k2[7] = (fCos3 * f37) + (f31 * f36);
                float f38 = c8101c.f34259i;
                float f39 = c8101c.f34260j;
                fArrM15271k2[0] = fArrM15271k2[0] * f38;
                fArrM15271k2[1] = fArrM15271k2[1] * f38;
                fArrM15271k2[2] = fArrM15271k2[2] * f38;
                fArrM15271k2[3] = fArrM15271k2[3] * f38;
                fArrM15271k2[4] = fArrM15271k2[4] * f39;
                fArrM15271k2[5] = fArrM15271k2[5] * f39;
                fArrM15271k2[6] = fArrM15271k2[6] * f39;
                fArrM15271k2[7] = fArrM15271k2[7] * f39;
                fArrM15271k2[8] = fArrM15271k2[8] * 1.0f;
                fArrM15271k2[9] = fArrM15271k2[9] * 1.0f;
                fArrM15271k2[10] = fArrM15271k2[10] * 1.0f;
                fArrM15271k2[11] = fArrM15271k2[11] * 1.0f;
                AbstractC7044d0.m15276p(fArr, fArrM15271k2);
                float[] fArrM15271k3 = AbstractC7044d0.m15271k();
                AbstractC7044d0.m15282v(fArrM15271k3, C6518c.m14522d(jM20562b), C6518c.m14523e(jM20562b));
                AbstractC7044d0.m15276p(fArr, fArrM15271k3);
                return fArr;
            }
            int i12 = 0;
            while (i12 < 4) {
                fArr[(i12 * 4) + i11] = i11 == i12 ? 1.0f : 0.0f;
                i12++;
            }
            i11++;
        }
    }
}
