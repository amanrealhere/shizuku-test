package p079d0;

import a10.C0009b;
import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.widget.EdgeEffect;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p042c2.C1439j0;
import p081d2.AbstractC3763k0;
import p104dv.AbstractC4040a;
import p230j1.InterfaceC5981e;
import p274l1.C6518c;
import p274l1.C6521f;
import p299m1.AbstractC7041c;
import p299m1.C7039b;
import p299m1.InterfaceC7062n;
import p306m8.C7238b;
import p333o1.C7762a;
import p333o1.C7763b;
import p364p1.C8100b;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;
import p578y9.AbstractC12396fa;

/* JADX INFO: renamed from: d0.x */
/* JADX INFO: loaded from: classes.dex */
public final class C3679x extends AbstractC3763k0 implements InterfaceC5981e {

    /* JADX INFO: renamed from: c */
    public final C3643g f19763c;

    /* JADX INFO: renamed from: d */
    public final C3681y f19764d;

    /* JADX INFO: renamed from: e */
    public RenderNode f19765e;

    public C3679x(C3643g c3643g, C3681y c3681y) {
        this.f19763c = c3643g;
        this.f19764d = c3681y;
    }

    /* JADX INFO: renamed from: v */
    public static boolean m10898v(float f11, EdgeEffect edgeEffect, Canvas canvas) {
        if (f11 == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int iSave = canvas.save();
        canvas.rotate(f11);
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    @Override // p230j1.InterfaceC5981e
    /* JADX INFO: renamed from: a */
    public final void mo10889a(C1439j0 c1439j0) {
        boolean zM10898v;
        C7763b c7763b = c1439j0.f5805a;
        long jMo3204c = c7763b.mo3204c();
        C3643g c3643g = this.f19763c;
        boolean zM14536a = C6521f.m14536a(c3643g.f19642f, 0L);
        boolean zM14536a2 = C6521f.m14536a(jMo3204c, c3643g.f19642f);
        c3643g.f19642f = jMo3204c;
        if (!zM14536a2) {
            C3681y c3681y = c3643g.f19638b;
            long jM21909a = AbstractC12396fa.m21909a(AbstractC4040a.m11465b(C6521f.m14539d(jMo3204c)), AbstractC4040a.m11465b(C6521f.m14537b(jMo3204c)));
            c3681y.f19770c = jM21909a;
            EdgeEffect edgeEffect = c3681y.f19771d;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (jM21909a >> 32), (int) (jM21909a & SeslTokenColorPrimitives.basic_token_gray_white));
            }
            EdgeEffect edgeEffect2 = c3681y.f19772e;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (jM21909a >> 32), (int) (jM21909a & SeslTokenColorPrimitives.basic_token_gray_white));
            }
            EdgeEffect edgeEffect3 = c3681y.f19773f;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (jM21909a & SeslTokenColorPrimitives.basic_token_gray_white), (int) (jM21909a >> 32));
            }
            EdgeEffect edgeEffect4 = c3681y.f19774g;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (jM21909a & SeslTokenColorPrimitives.basic_token_gray_white), (int) (jM21909a >> 32));
            }
            EdgeEffect edgeEffect5 = c3681y.f19775h;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (jM21909a >> 32), (int) (jM21909a & SeslTokenColorPrimitives.basic_token_gray_white));
            }
            EdgeEffect edgeEffect6 = c3681y.f19776i;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (jM21909a >> 32), (int) (jM21909a & SeslTokenColorPrimitives.basic_token_gray_white));
            }
            EdgeEffect edgeEffect7 = c3681y.f19777j;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (jM21909a & SeslTokenColorPrimitives.basic_token_gray_white), (int) (jM21909a >> 32));
            }
            EdgeEffect edgeEffect8 = c3681y.f19778k;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (jM21909a & SeslTokenColorPrimitives.basic_token_gray_white), (int) (jM21909a >> 32));
            }
        }
        if (!zM14536a && !zM14536a2) {
            c3643g.m10876g();
            c3643g.m10870a();
        }
        if (C6521f.m14540e(c7763b.mo3204c())) {
            c1439j0.m3203a();
            return;
        }
        c3643g.f19639c.getValue();
        float fMo118N = c1439j0.mo118N(AbstractC3673u.f19740a);
        Canvas canvasM15258a = AbstractC7041c.m15258a(c7763b.f32515b.m15564q());
        C3681y c3681y2 = this.f19764d;
        boolean z9 = C3681y.m10900f(c3681y2.f19771d) || C3681y.m10901g(c3681y2.f19775h) || C3681y.m10900f(c3681y2.f19772e) || C3681y.m10901g(c3681y2.f19776i);
        boolean z11 = C3681y.m10900f(c3681y2.f19773f) || C3681y.m10901g(c3681y2.f19777j) || C3681y.m10900f(c3681y2.f19774g) || C3681y.m10901g(c3681y2.f19778k);
        if (z9 && z11) {
            m10899w().setPosition(0, 0, canvasM15258a.getWidth(), canvasM15258a.getHeight());
        } else if (z9) {
            m10899w().setPosition(0, 0, (AbstractC4040a.m11465b(fMo118N) * 2) + canvasM15258a.getWidth(), canvasM15258a.getHeight());
        } else {
            if (!z11) {
                c1439j0.m3203a();
                return;
            }
            m10899w().setPosition(0, 0, canvasM15258a.getWidth(), (AbstractC4040a.m11465b(fMo118N) * 2) + canvasM15258a.getHeight());
        }
        RecordingCanvas recordingCanvasBeginRecording = m10899w().beginRecording();
        if (C3681y.m10901g(c3681y2.f19777j)) {
            EdgeEffect edgeEffectM10902a = c3681y2.f19777j;
            if (edgeEffectM10902a == null) {
                edgeEffectM10902a = c3681y2.m10902a();
                c3681y2.f19777j = edgeEffectM10902a;
            }
            m10898v(90.0f, edgeEffectM10902a, recordingCanvasBeginRecording);
            edgeEffectM10902a.finish();
        }
        boolean zM10900f = C3681y.m10900f(c3681y2.f19773f);
        C3646h c3646h = C3646h.f19652a;
        if (zM10900f) {
            EdgeEffect edgeEffectM10904c = c3681y2.m10904c();
            zM10898v = m10898v(270.0f, edgeEffectM10904c, recordingCanvasBeginRecording);
            if (C3681y.m10901g(c3681y2.f19773f)) {
                float fM14523e = C6518c.m14523e(c3643g.m10875f());
                EdgeEffect edgeEffectM10902a2 = c3681y2.f19777j;
                if (edgeEffectM10902a2 == null) {
                    edgeEffectM10902a2 = c3681y2.m10902a();
                    c3681y2.f19777j = edgeEffectM10902a2;
                }
                c3646h.m10883c(edgeEffectM10902a2, c3646h.m10882b(edgeEffectM10904c), 1 - fM14523e);
            }
        } else {
            zM10898v = false;
        }
        if (C3681y.m10901g(c3681y2.f19775h)) {
            EdgeEffect edgeEffectM10902a3 = c3681y2.f19775h;
            if (edgeEffectM10902a3 == null) {
                edgeEffectM10902a3 = c3681y2.m10902a();
                c3681y2.f19775h = edgeEffectM10902a3;
            }
            m10898v(180.0f, edgeEffectM10902a3, recordingCanvasBeginRecording);
            edgeEffectM10902a3.finish();
        }
        if (C3681y.m10900f(c3681y2.f19771d)) {
            EdgeEffect edgeEffectM10906e = c3681y2.m10906e();
            zM10898v = m10898v(0.0f, edgeEffectM10906e, recordingCanvasBeginRecording) || zM10898v;
            if (C3681y.m10901g(c3681y2.f19771d)) {
                float fM14522d = C6518c.m14522d(c3643g.m10875f());
                EdgeEffect edgeEffectM10902a4 = c3681y2.f19775h;
                if (edgeEffectM10902a4 == null) {
                    edgeEffectM10902a4 = c3681y2.m10902a();
                    c3681y2.f19775h = edgeEffectM10902a4;
                }
                c3646h.m10883c(edgeEffectM10902a4, c3646h.m10882b(edgeEffectM10906e), fM14522d);
            }
        }
        if (C3681y.m10901g(c3681y2.f19778k)) {
            EdgeEffect edgeEffectM10902a5 = c3681y2.f19778k;
            if (edgeEffectM10902a5 == null) {
                edgeEffectM10902a5 = c3681y2.m10902a();
                c3681y2.f19778k = edgeEffectM10902a5;
            }
            m10898v(270.0f, edgeEffectM10902a5, recordingCanvasBeginRecording);
            edgeEffectM10902a5.finish();
        }
        if (C3681y.m10900f(c3681y2.f19774g)) {
            EdgeEffect edgeEffectM10905d = c3681y2.m10905d();
            zM10898v = m10898v(90.0f, edgeEffectM10905d, recordingCanvasBeginRecording) || zM10898v;
            if (C3681y.m10901g(c3681y2.f19774g)) {
                float fM14523e2 = C6518c.m14523e(c3643g.m10875f());
                EdgeEffect edgeEffectM10902a6 = c3681y2.f19778k;
                if (edgeEffectM10902a6 == null) {
                    edgeEffectM10902a6 = c3681y2.m10902a();
                    c3681y2.f19778k = edgeEffectM10902a6;
                }
                c3646h.m10883c(edgeEffectM10902a6, c3646h.m10882b(edgeEffectM10905d), fM14523e2);
            }
        }
        if (C3681y.m10901g(c3681y2.f19776i)) {
            EdgeEffect edgeEffectM10902a7 = c3681y2.f19776i;
            if (edgeEffectM10902a7 == null) {
                edgeEffectM10902a7 = c3681y2.m10902a();
                c3681y2.f19776i = edgeEffectM10902a7;
            }
            m10898v(0.0f, edgeEffectM10902a7, recordingCanvasBeginRecording);
            edgeEffectM10902a7.finish();
        }
        if (C3681y.m10900f(c3681y2.f19772e)) {
            EdgeEffect edgeEffectM10903b = c3681y2.m10903b();
            boolean z12 = m10898v(180.0f, edgeEffectM10903b, recordingCanvasBeginRecording) || zM10898v;
            if (C3681y.m10901g(c3681y2.f19772e)) {
                float fM14522d2 = C6518c.m14522d(c3643g.m10875f());
                EdgeEffect edgeEffectM10902a8 = c3681y2.f19776i;
                if (edgeEffectM10902a8 == null) {
                    edgeEffectM10902a8 = c3681y2.m10902a();
                    c3681y2.f19776i = edgeEffectM10902a8;
                }
                c3646h.m10883c(edgeEffectM10902a8, c3646h.m10882b(edgeEffectM10903b), 1 - fM14522d2);
            }
            zM10898v = z12;
        }
        if (zM10898v) {
            c3643g.m10876g();
        }
        float f11 = z11 ? 0.0f : fMo118N;
        if (z9) {
            fMo118N = 0.0f;
        }
        EnumC10649j layoutDirection = c1439j0.getLayoutDirection();
        C7039b c7039b = new C7039b();
        c7039b.f30150a = recordingCanvasBeginRecording;
        long jMo3204c2 = c7763b.mo3204c();
        C7238b c7238b = c7763b.f32515b;
        C7762a c7762a = ((C7763b) c7238b.f30699d).f32514a;
        InterfaceC10641b interfaceC10641b = c7762a.f32510a;
        EnumC10649j enumC10649j = c7762a.f32511b;
        InterfaceC7062n interfaceC7062nM15564q = c7238b.m15564q();
        long jM15570w = c7763b.f32515b.m15570w();
        C7238b c7238b2 = c7763b.f32515b;
        C8100b c8100b = (C8100b) c7238b2.f30698c;
        c7238b2.m15548I(c1439j0);
        c7238b2.m15549J(layoutDirection);
        c7238b2.m15547H(c7039b);
        c7238b2.m15550K(jMo3204c2);
        c7238b2.f30698c = null;
        c7039b.save();
        try {
            ((C0009b) c7763b.f32515b.f30697b).m31P(f11, fMo118N);
            try {
                c1439j0.m3203a();
                float f12 = -f11;
                float f13 = -fMo118N;
                ((C0009b) c7763b.f32515b.f30697b).m31P(f12, f13);
                c7039b.mo15256n();
                C7238b c7238b3 = c7763b.f32515b;
                c7238b3.m15548I(interfaceC10641b);
                c7238b3.m15549J(enumC10649j);
                c7238b3.m15547H(interfaceC7062nM15564q);
                c7238b3.m15550K(jM15570w);
                c7238b3.f30698c = c8100b;
                m10899w().endRecording();
                int iSave = canvasM15258a.save();
                canvasM15258a.translate(f12, f13);
                canvasM15258a.drawRenderNode(m10899w());
                canvasM15258a.restoreToCount(iSave);
            } catch (Throwable th2) {
                ((C0009b) c7763b.f32515b.f30697b).m31P(-f11, -fMo118N);
                throw th2;
            }
        } catch (Throwable th3) {
            c7039b.mo15256n();
            C7238b c7238b4 = c7763b.f32515b;
            c7238b4.m15548I(interfaceC10641b);
            c7238b4.m15549J(enumC10649j);
            c7238b4.m15547H(interfaceC7062nM15564q);
            c7238b4.m15550K(jM15570w);
            c7238b4.f30698c = c8100b;
            throw th3;
        }
    }

    /* JADX INFO: renamed from: w */
    public final RenderNode m10899w() {
        RenderNode renderNode = this.f19765e;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNode2 = new RenderNode("AndroidEdgeEffectOverscrollEffect");
        this.f19765e = renderNode2;
        return renderNode2;
    }
}
