package com.samsung.android.app.smartcapture.aiassist.translate.contextual;

import android.view.View;
import android.view.WindowManager;
import com.samsung.android.app.smartcapture.aiassist.controller.util.InitializeUtils;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.OutlineRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.shader.ColorShader;
import com.samsung.android.app.smartcapture.aiassist.p061vi.shader.OutLineShader;
import com.samsung.android.app.smartcapture.aiassist.view.TranslateOutlineView;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import lu.C6866o;
import p008a7.C0153r;
import p522w9.AbstractC11248pe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/translate/contextual/ContextualTranslationOutlineWindow;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ContextualTranslationOutlineWindow {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f12396h = 0;

    /* JADX INFO: renamed from: a */
    public final ContextualTranslationActivity f12397a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f12398b;

    /* JADX INFO: renamed from: c */
    public final C6866o f12399c;

    /* JADX INFO: renamed from: d */
    public TranslateOutlineView f12400d;

    /* JADX INFO: renamed from: e */
    public TranslateOutlineView f12401e;

    /* JADX INFO: renamed from: f */
    public boolean f12402f;

    /* JADX INFO: renamed from: g */
    public boolean f12403g;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/translate/contextual/ContextualTranslationOutlineWindow$Companion;", "", "<init>", "()V", "WINDOW_TITLE", "", "FADE_DURATION_MS", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public ContextualTranslationOutlineWindow(ContextualTranslationActivity contextualTranslationActivity) {
        this.f12397a = contextualTranslationActivity;
        Logger.f13199a.getClass();
        this.f12398b = Logger.Companion.m6513b("ContextualTranslationOutlineWindow");
        this.f12399c = AbstractC11248pe.m20529b(new C0153r(21, this));
    }

    /* JADX INFO: renamed from: a */
    public final void m6065a() {
        this.f12403g = true;
        TranslateOutlineView translateOutlineView = this.f12400d;
        if (translateOutlineView != null) {
            OutlineRenderer outlineRenderer = translateOutlineView.f12800a;
            if (outlineRenderer.f12600c) {
                return;
            }
            outlineRenderer.f12600c = true;
            outlineRenderer.f12617t.cancel();
            outlineRenderer.f12591B.cancel();
            View view = (View) outlineRenderer.f12598a.get();
            if (view != null) {
                view.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m6066b(TranslateOutlineView translateOutlineView) {
        try {
            ((WindowManager) this.f12399c.getValue()).removeViewImmediate(translateOutlineView);
        } catch (Exception e2) {
            this.f12398b.mo6510b(AbstractC2834b.m8492i("failed to remove the outline window : ", e2.getMessage()), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m6067c() {
        TranslateOutlineView translateOutlineView = this.f12401e;
        if (translateOutlineView == null) {
            return;
        }
        this.f12401e = null;
        translateOutlineView.animate().cancel();
        m6066b(translateOutlineView);
    }

    /* JADX INFO: renamed from: d */
    public final void m6068d() {
        if (this.f12400d != null) {
            return;
        }
        m6067c();
        TranslateOutlineView translateOutlineView = new TranslateOutlineView(this.f12397a);
        try {
            WindowManager windowManager = (WindowManager) this.f12399c.getValue();
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2038, 792, -3);
            layoutParams.layoutInDisplayCutoutMode = 3;
            layoutParams.setFitInsetsTypes(0);
            layoutParams.setTitle("ContextualTranslateOutline");
            InitializeUtils.f11908a.getClass();
            InitializeUtils.m5952c(layoutParams);
            windowManager.addView(translateOutlineView, layoutParams);
            this.f12400d = translateOutlineView;
            translateOutlineView.setAlpha(0.0f);
            translateOutlineView.animate().alpha(1.0f).setDuration(200L).start();
            boolean z9 = this.f12403g;
            OutlineRenderer outlineRenderer = translateOutlineView.f12800a;
            if (z9) {
                outlineRenderer.f12600c = true;
                outlineRenderer.f12599b = 1;
                OutLineShader outLineShader = outlineRenderer.f12608k;
                outLineShader.setFloatUniform("uStartPoint", 0.0f, 1.0f);
                ColorShader colorShader = outlineRenderer.f12609l;
                colorShader.setFloatUniform("uStartPoint", 0.0f, 1.0f);
                outLineShader.setFloatUniform("uDistance", 3.5f);
                colorShader.setFloatUniform("uDistance", 3.5f);
                outlineRenderer.f12594E = 0.6f;
                outlineRenderer.m6129e(1.0f);
            } else {
                outlineRenderer.m6131g();
            }
            if (this.f12402f) {
                this.f12402f = false;
                translateOutlineView.m6180a();
            }
        } catch (Exception e2) {
            this.f12398b.mo6510b(AbstractC2834b.m8492i("failed to add the outline window : ", e2.getMessage()), new Object[0]);
        }
    }
}
