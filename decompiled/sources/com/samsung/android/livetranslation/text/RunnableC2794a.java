package com.samsung.android.livetranslation.text;

import android.util.Log;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualActionController;
import com.samsung.android.app.smartcapture.aiassist.controller.HeroHighlighter;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.InvalidCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewHelper;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.MoreButtonLayout;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForStandAlone;
import com.samsung.android.app.smartcapture.toolbar.view.objectdetection.ObjectCaptureMenuProvider;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paClient;
import com.samsung.android.sesl.visualeffect.lighteffects.processinglight.ProcessingLightEffect;
import java.time.LocalTime;
import p522w9.AbstractC11267qe;

/* JADX INFO: renamed from: com.samsung.android.livetranslation.text.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2794a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17873a;

    public /* synthetic */ RunnableC2794a(int i11) {
        this.f17873a = i11;
    }

    /* JADX INFO: renamed from: a */
    private final void m8423a() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17873a) {
            case 0:
                LiveTranslation.lambda$_captureRequestCallback$1();
                break;
            case 1:
                Log.i(ProcessingLightEffect.TAG, "Stop Animation - onStart");
                break;
            case 2:
                Log.i(ProcessingLightEffect.TAG, "Stop Animation - onCancel");
                break;
            case 3:
                int i11 = OverlayViewController.f12734l;
                break;
            case 4:
                int i12 = PreInteractionView.f12752v2;
                break;
            case 5:
                int i13 = MoreButtonLayout.f12811s;
                break;
            case 6:
                String str = ObjectCaptureMenuProvider.f17770d;
                Log.v("ObjectCaptureMenuProvider", "This runnable is not set");
                break;
            case 7:
                String str2 = ObjectCaptureMenuProvider.f17770d;
                Log.v("ObjectCaptureMenuProvider", "This runnable is not set");
                break;
            case 8:
                String str3 = ObjectCaptureMenuProvider.f17770d;
                Log.v("ObjectCaptureMenuProvider", "This runnable is not set");
                break;
            case 9:
                break;
            case 10:
                int i14 = TextExtractionViewHelper.f11838s;
                break;
            case 11:
                int i15 = MainUiViewForStandAlone.f14724b3;
                break;
            case 12:
                LocalTime localTime = ContextualActionController.f10222i;
                break;
            case 13:
                C2paEmbedder.f13120a.getClass();
                C2paEmbedder.f13123d.removeCallbacks(C2paEmbedder.f13125f);
                C2paClient c2paClient = C2paEmbedder.f13124e;
                if (c2paClient != null) {
                    try {
                        c2paClient.release();
                    } catch (Throwable th2) {
                        AbstractC11267qe.m20541a(th2);
                    }
                }
                C2paEmbedder.f13124e = null;
                break;
            case 14:
                int i16 = HeroHighlighter.f10469d;
                break;
            case 15:
                int i17 = CapsuleController.f10768B;
                break;
            default:
                String str4 = InvalidCapsuleAdaptor.f10891m;
                break;
        }
    }
}
