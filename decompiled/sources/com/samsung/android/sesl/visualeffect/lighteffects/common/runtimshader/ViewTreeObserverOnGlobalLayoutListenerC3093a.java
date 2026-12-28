package com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader;

import android.view.ViewTreeObserver;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.Toolbar;
import com.samsung.android.aidrawing.view.spen.DrawingViewTouchController;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper.MultiSelectAreaBarHelper;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForScreenWrite;
import p081d2.C3790r;
import p234j5.C6099a;
import p261kb.RunnableC6343c;
import p491v.C10547k0;

/* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewTreeObserverOnGlobalLayoutListenerC3093a implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18483a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18484b;

    public /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC3093a(int i11, Object obj) {
        this.f18483a = i11;
        this.f18484b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i11 = this.f18483a;
        Object obj = this.f18484b;
        switch (i11) {
            case 0:
                VibeRenderEffectBase.invalidationListener$lambda$0((VibeRenderEffectBase) obj);
                break;
            case 1:
                ((C3790r) obj).m11130C();
                break;
            case 2:
                ((MultiSelectAreaBarHelper) obj).refreshPosition();
                break;
            case 3:
                ((DrawingViewTouchController) obj).m5129a();
                break;
            case 4:
                MainUiViewForScreenWrite mainUiViewForScreenWrite = (MainUiViewForScreenWrite) obj;
                int i12 = MainUiViewForScreenWrite.f14706P2;
                Log.m6501a("MainUiViewForScreenWrite", "onGlobalLayout : Layout completed.");
                if (!mainUiViewForScreenWrite.f14712M2) {
                    Log.m6504d("MainUiViewForScreenWrite", "onGlobalLayout() mEstimateScrollAreaFirst is false.");
                    mainUiViewForScreenWrite.f14712M2 = true;
                    mainUiViewForScreenWrite.m7332g(new C6099a(20, mainUiViewForScreenWrite));
                }
                break;
            case 5:
                AppCompatSpinner appCompatSpinner = (AppCompatSpinner) obj;
                int[] iArr = AppCompatSpinner.f1000h2;
                if (!appCompatSpinner.getInternalPopup().isShowing()) {
                    appCompatSpinner.f1011f.mo19818k(appCompatSpinner.getTextDirection(), appCompatSpinner.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = appCompatSpinner.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(appCompatSpinner.f1003M);
                    appCompatSpinner.f1003M = null;
                }
                break;
            case 6:
                C10547k0 c10547k0 = (C10547k0) obj;
                c10547k0.m19823s();
                c10547k0.show();
                break;
            default:
                Toolbar toolbar = (Toolbar) obj;
                int i13 = Toolbar.f1168X2;
                toolbar.post(new RunnableC6343c(26, toolbar, toolbar));
                break;
        }
    }
}
