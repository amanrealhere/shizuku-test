package p081d2;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p028b5.C1047t;
import p042c2.InterfaceC1461q1;
import p274l1.C6517b;
import p274l1.C6518c;
import p299m1.AbstractC7038a0;
import p299m1.AbstractC7041c;
import p299m1.AbstractC7044d0;
import p299m1.AbstractC7058k0;
import p299m1.C7039b;
import p299m1.C7048f0;
import p299m1.InterfaceC7042c0;
import p299m1.InterfaceC7062n;
import p364p1.C8100b;
import p403qr.C8626f1;
import p403qr.C8642l;
import p500v9.C10736h;

/* JADX INFO: renamed from: d2.r1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3792r1 implements InterfaceC1461q1 {

    /* JADX INFO: renamed from: H */
    public C8626f1 f20236H;

    /* JADX INFO: renamed from: X */
    public final C3784p1 f20240X;

    /* JADX INFO: renamed from: Y */
    public int f20241Y;

    /* JADX INFO: renamed from: a */
    public final C3790r f20242a;

    /* JADX INFO: renamed from: b */
    public Function2 f20243b;

    /* JADX INFO: renamed from: c */
    public Function0 f20244c;

    /* JADX INFO: renamed from: d */
    public boolean f20245d;

    /* JADX INFO: renamed from: f */
    public boolean f20247f;

    /* JADX INFO: renamed from: s */
    public boolean f20248s;

    /* JADX INFO: renamed from: e */
    public final C3780o1 f20246e = new C3780o1();

    /* JADX INFO: renamed from: L */
    public final C1047t f20237L = new C1047t(C3728b1.f19923d);

    /* JADX INFO: renamed from: M */
    public final C8642l f20238M = new C8642l((byte) 0, 26);

    /* JADX INFO: renamed from: Q */
    public long f20239Q = AbstractC7058k0.f30200a;

    public C3792r1(C3790r c3790r, Function2 function2, Function0 function0) {
        this.f20242a = c3790r;
        this.f20243b = function2;
        this.f20244c = function0;
        C3784p1 c3784p1 = new C3784p1();
        RenderNode renderNode = c3784p1.f20147a;
        renderNode.setHasOverlappingRendering(true);
        renderNode.setClipToBounds(false);
        this.f20240X = c3784p1;
    }

    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: a */
    public final void mo3283a(C7048f0 c7048f0) {
        Function0 function0;
        int i11 = c7048f0.f30166a | this.f20241Y;
        int i12 = i11 & SpenSettingSelectionInfo.FIND_TYPE_WEB;
        if (i12 != 0) {
            this.f20239Q = c7048f0.f30160M;
        }
        C3784p1 c3784p1 = this.f20240X;
        boolean clipToOutline = c3784p1.f20147a.getClipToOutline();
        C3780o1 c3780o1 = this.f20246e;
        boolean z9 = false;
        boolean z11 = clipToOutline && c3780o1.f20136f;
        if ((i11 & 1) != 0) {
            c3784p1.f20147a.setScaleX(c7048f0.f30167b);
        }
        if ((i11 & 2) != 0) {
            c3784p1.f20147a.setScaleY(c7048f0.f30168c);
        }
        if ((i11 & 4) != 0) {
            c3784p1.f20147a.setAlpha(c7048f0.f30169d);
        }
        if ((i11 & 8) != 0) {
            c3784p1.f20147a.setTranslationX(0.0f);
        }
        if ((i11 & 16) != 0) {
            c3784p1.f20147a.setTranslationY(0.0f);
        }
        if ((i11 & 32) != 0) {
            c3784p1.f20147a.setElevation(c7048f0.f30170e);
        }
        if ((i11 & 64) != 0) {
            c3784p1.f20147a.setAmbientShadowColor(AbstractC7044d0.m15280t(c7048f0.f30171f));
        }
        if ((i11 & 128) != 0) {
            c3784p1.f20147a.setSpotShadowColor(AbstractC7044d0.m15280t(c7048f0.f30173s));
        }
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0) {
            c3784p1.f20147a.setRotationZ(c7048f0.f30158H);
        }
        if ((i11 & 256) != 0) {
            c3784p1.f20147a.setRotationX(0.0f);
        }
        if ((i11 & 512) != 0) {
            c3784p1.f20147a.setRotationY(0.0f);
        }
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0) {
            c3784p1.f20147a.setCameraDistance(c7048f0.f30159L);
        }
        if (i12 != 0) {
            c3784p1.f20147a.setPivotX(AbstractC7058k0.m15297b(this.f20239Q) * c3784p1.f20147a.getWidth());
            c3784p1.f20147a.setPivotY(AbstractC7058k0.m15298c(this.f20239Q) * c3784p1.f20147a.getHeight());
        }
        boolean z12 = c7048f0.f30163X;
        C10736h c10736h = AbstractC7044d0.f30154a;
        boolean z13 = z12 && c7048f0.f30161Q != c10736h;
        if ((i11 & 24576) != 0) {
            c3784p1.f20147a.setClipToOutline(z13);
            c3784p1.f20147a.setClipToBounds(c7048f0.f30163X && c7048f0.f30161Q == c10736h);
        }
        if ((131072 & i11) != 0) {
            C3788q1.f20157a.m11120a(c3784p1.f20147a, null);
        }
        if ((32768 & i11) != 0) {
            RenderNode renderNode = c3784p1.f20147a;
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(true);
        }
        boolean zM11113c = this.f20246e.m11113c(c7048f0.f30172h2, c7048f0.f30169d, z13, c7048f0.f30170e, c7048f0.f30164Y);
        if (c3780o1.f20135e) {
            c3784p1.f20147a.setOutline(c3780o1.m11112b());
        }
        if (z13 && c3780o1.f20136f) {
            z9 = true;
        }
        C3790r c3790r = this.f20242a;
        if (z11 == z9 && (!z9 || !zM11113c)) {
            C3801t2.f20281a.m11153a(c3790r);
        } else if (!this.f20245d && !this.f20247f) {
            c3790r.invalidate();
            m11149j(true);
        }
        if (!this.f20248s && c3784p1.f20147a.getElevation() > 0.0f && (function0 = this.f20244c) != null) {
            function0.invoke();
        }
        if ((i11 & 7963) != 0) {
            this.f20237L.m2594c();
        }
        this.f20241Y = c7048f0.f30166a;
    }

    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: b */
    public final boolean mo3284b(long j11) {
        AbstractC7038a0 abstractC7038a0;
        float fM14522d = C6518c.m14522d(j11);
        float fM14523e = C6518c.m14523e(j11);
        C3784p1 c3784p1 = this.f20240X;
        if (c3784p1.f20147a.getClipToBounds()) {
            if (0.0f > fM14522d || fM14522d >= c3784p1.f20147a.getWidth() || 0.0f > fM14523e || fM14523e >= c3784p1.f20147a.getHeight()) {
                return false;
            }
        } else if (c3784p1.f20147a.getClipToOutline()) {
            C3780o1 c3780o1 = this.f20246e;
            if (c3780o1.f20142l && (abstractC7038a0 = c3780o1.f20132b) != null) {
                return AbstractC3763k0.m11096n(abstractC7038a0, C6518c.m14522d(j11), C6518c.m14523e(j11));
            }
            return true;
        }
        return true;
    }

    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: c */
    public final long mo3285c(long j11, boolean z9) {
        C3784p1 c3784p1 = this.f20240X;
        C1047t c1047t = this.f20237L;
        if (!z9) {
            return AbstractC7044d0.m15273m(c1047t.m2593b(c3784p1), j11);
        }
        float[] fArrM2592a = c1047t.m2592a(c3784p1);
        if (fArrM2592a != null) {
            return AbstractC7044d0.m15273m(fArrM2592a, j11);
        }
        return 9187343241974906880L;
    }

    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: d */
    public final void mo3286d(Function2 function2, Function0 function0) {
        m11149j(false);
        this.f20247f = false;
        this.f20248s = false;
        int i11 = AbstractC7058k0.f30201b;
        this.f20239Q = AbstractC7058k0.f30200a;
        this.f20243b = function2;
        this.f20244c = function0;
    }

    @Override // p042c2.InterfaceC1461q1
    public final void destroy() {
        C3784p1 c3784p1 = this.f20240X;
        if (c3784p1.f20147a.hasDisplayList()) {
            c3784p1.f20147a.discardDisplayList();
        }
        this.f20243b = null;
        this.f20244c = null;
        this.f20247f = true;
        m11149j(false);
        C3790r c3790r = this.f20242a;
        c3790r.f20228t2 = true;
        c3790r.m11146x(this);
    }

    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: e */
    public final void mo3287e(long j11) {
        int i11 = (int) (j11 >> 32);
        int i12 = (int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white);
        float fM15297b = AbstractC7058k0.m15297b(this.f20239Q) * i11;
        C3784p1 c3784p1 = this.f20240X;
        c3784p1.f20147a.setPivotX(fM15297b);
        c3784p1.f20147a.setPivotY(AbstractC7058k0.m15298c(this.f20239Q) * i12);
        if (c3784p1.f20147a.setPosition(c3784p1.f20147a.getLeft(), c3784p1.f20147a.getTop(), c3784p1.f20147a.getLeft() + i11, c3784p1.f20147a.getTop() + i12)) {
            c3784p1.f20147a.setOutline(this.f20246e.m11112b());
            if (!this.f20245d && !this.f20247f) {
                this.f20242a.invalidate();
                m11149j(true);
            }
            this.f20237L.m2594c();
        }
    }

    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: f */
    public final void mo3288f(C6517b c6517b, boolean z9) {
        C3784p1 c3784p1 = this.f20240X;
        C1047t c1047t = this.f20237L;
        if (!z9) {
            AbstractC7044d0.m15274n(c1047t.m2593b(c3784p1), c6517b);
            return;
        }
        float[] fArrM2592a = c1047t.m2592a(c3784p1);
        if (fArrM2592a != null) {
            AbstractC7044d0.m15274n(fArrM2592a, c6517b);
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
        C3784p1 c3784p1 = this.f20240X;
        int left = c3784p1.f20147a.getLeft();
        int top = c3784p1.f20147a.getTop();
        int i11 = (int) (j11 >> 32);
        int i12 = (int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white);
        if (left == i11 && top == i12) {
            return;
        }
        if (left != i11) {
            c3784p1.f20147a.offsetLeftAndRight(i11 - left);
        }
        if (top != i12) {
            c3784p1.f20147a.offsetTopAndBottom(i12 - top);
        }
        C3801t2.f20281a.m11153a(this.f20242a);
        this.f20237L.m2594c();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: h */
    public final void mo3290h() {
        InterfaceC7042c0 interfaceC7042c0;
        boolean z9 = this.f20245d;
        C3784p1 c3784p1 = this.f20240X;
        if (z9 || !c3784p1.f20147a.hasDisplayList()) {
            if (c3784p1.f20147a.getClipToOutline()) {
                C3780o1 c3780o1 = this.f20246e;
                if (c3780o1.f20136f) {
                    c3780o1.m11114d();
                    interfaceC7042c0 = c3780o1.f20134d;
                } else {
                    interfaceC7042c0 = null;
                }
            } else {
                interfaceC7042c0 = null;
            }
            Function2 function2 = this.f20243b;
            if (function2 != null) {
                RenderNode renderNode = c3784p1.f20147a;
                RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
                C8642l c8642l = this.f20238M;
                C7039b c7039b = (C7039b) c8642l.f36396b;
                Canvas canvas = c7039b.f30150a;
                c7039b.f30150a = recordingCanvasBeginRecording;
                if (interfaceC7042c0 != null) {
                    c7039b.save();
                    c7039b.mo15245c(interfaceC7042c0);
                }
                function2.invoke(c7039b, null);
                if (interfaceC7042c0 != null) {
                    c7039b.mo15256n();
                }
                ((C7039b) c8642l.f36396b).f30150a = canvas;
                renderNode.endRecording();
            }
            m11149j(false);
        }
    }

    @Override // p042c2.InterfaceC1461q1
    /* JADX INFO: renamed from: i */
    public final void mo3291i(InterfaceC7062n interfaceC7062n, C8100b c8100b) {
        Canvas canvasM15258a = AbstractC7041c.m15258a(interfaceC7062n);
        boolean zIsHardwareAccelerated = canvasM15258a.isHardwareAccelerated();
        C3784p1 c3784p1 = this.f20240X;
        if (zIsHardwareAccelerated) {
            mo3290h();
            boolean z9 = c3784p1.f20147a.getElevation() > 0.0f;
            this.f20248s = z9;
            if (z9) {
                interfaceC7062n.mo15257p();
            }
            canvasM15258a.drawRenderNode(c3784p1.f20147a);
            if (this.f20248s) {
                interfaceC7062n.mo15248f();
                return;
            }
            return;
        }
        float left = c3784p1.f20147a.getLeft();
        float top = c3784p1.f20147a.getTop();
        float right = c3784p1.f20147a.getRight();
        float bottom = c3784p1.f20147a.getBottom();
        if (c3784p1.f20147a.getAlpha() < 1.0f) {
            C8626f1 c8626f1M15266e = this.f20236H;
            if (c8626f1M15266e == null) {
                c8626f1M15266e = AbstractC7044d0.m15266e();
                this.f20236H = c8626f1M15266e;
            }
            c8626f1M15266e.m17734s(c3784p1.f20147a.getAlpha());
            canvasM15258a.saveLayer(left, top, right, bottom, (Paint) c8626f1M15266e.f36354b);
        } else {
            interfaceC7062n.save();
        }
        interfaceC7062n.mo15255m(left, top);
        interfaceC7062n.mo15250h(this.f20237L.m2593b(c3784p1));
        if (c3784p1.f20147a.getClipToOutline() || c3784p1.f20147a.getClipToBounds()) {
            this.f20246e.m11111a(interfaceC7062n);
        }
        Function2 function2 = this.f20243b;
        if (function2 != null) {
            function2.invoke(interfaceC7062n, null);
        }
        interfaceC7062n.mo15256n();
        m11149j(false);
    }

    @Override // p042c2.InterfaceC1461q1
    public final void invalidate() {
        if (this.f20245d || this.f20247f) {
            return;
        }
        this.f20242a.invalidate();
        m11149j(true);
    }

    /* JADX INFO: renamed from: j */
    public final void m11149j(boolean z9) {
        if (z9 != this.f20245d) {
            this.f20245d = z9;
            this.f20242a.m11138p(this, z9);
        }
    }
}
