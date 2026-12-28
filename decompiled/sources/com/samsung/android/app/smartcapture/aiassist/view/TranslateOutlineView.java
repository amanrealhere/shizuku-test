package com.samsung.android.app.smartcapture.aiassist.view;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.WindowInsets;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.CircleRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.OutlineRenderer;
import com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationActivity;
import fj.RunnableC4750h;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/view/TranslateOutlineView;", "Landroid/view/View;", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TranslateOutlineView extends View {

    /* JADX INFO: renamed from: a */
    public final OutlineRenderer f12800a;

    /* JADX INFO: renamed from: b */
    public final CircleRenderer f12801b;

    /* JADX INFO: renamed from: c */
    public boolean f12802c;

    /* JADX INFO: renamed from: d */
    public final RunnableC4750h f12803d;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/view/TranslateOutlineView$Companion;", "", "<init>", "()V", "LIGHT_FRAME_OUT_RATIO", "", "LIGHT_TARGET_Y_RATIO", "LIGHT_START_DELAY_MS", "", "LIGHT_REPEAT_INTERVAL_MS", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public TranslateOutlineView(ContextualTranslationActivity contextualTranslationActivity) {
        super(contextualTranslationActivity, null, 0);
        this.f12800a = new OutlineRenderer(this);
        this.f12801b = new CircleRenderer(this);
        this.f12803d = new RunnableC4750h(7, this);
    }

    /* JADX INFO: renamed from: a */
    public final void m6180a() {
        if (this.f12802c) {
            return;
        }
        this.f12802c = true;
        if (!isLaidOut() || isLayoutRequested()) {
            addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.samsung.android.app.smartcapture.aiassist.view.TranslateOutlineView$startLoadingLightAnimation$$inlined$doOnLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                    view.removeOnLayoutChangeListener(this);
                    TranslateOutlineView translateOutlineView = this.f12804a;
                    translateOutlineView.postDelayed(translateOutlineView.f12803d, 150L);
                }
            });
        } else {
            postDelayed(this.f12803d, 150L);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.f12802c = false;
        removeCallbacks(this.f12803d);
        this.f12801b.m6120a();
        this.f12800a.m6126b();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        if (canvas.isHardwareAccelerated()) {
            this.f12801b.m6121b(canvas);
            this.f12800a.m6127c(canvas);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        Context context;
        WindowInsets rootWindowInsets = getRootWindowInsets();
        OutlineRenderer outlineRenderer = this.f12800a;
        if (rootWindowInsets != null) {
            outlineRenderer.m6125a(rootWindowInsets);
        }
        View view = (View) outlineRenderer.f12598a.get();
        if (view != null && (context = view.getContext()) != null) {
            outlineRenderer.m6132h(context);
        }
        super.onLayout(z9, i11, i12, i13, i14);
    }
}
