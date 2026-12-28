package p121ei;

import android.graphics.Bitmap;
import androidx.fragment.app.AbstractActivityC0464l0;
import com.samsung.android.app.sdk.deepsky.textextraction.TextExtraction;
import com.samsung.android.app.sdk.deepsky.textextraction.TextExtractionProvider;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrResult;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow;
import com.samsung.android.app.smartcapture.aiassist.databinding.ActivityContextualTranslationBinding;
import com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationActivity;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import p039c.RunnableC1247i;
import p522w9.AbstractC11267qe;

/* JADX INFO: renamed from: ei.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4266b implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21511a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ContextualTranslationActivity f21512b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f21513c;

    public /* synthetic */ C4266b(int i11, ContextualTranslationActivity contextualTranslationActivity) {
        this.f21511a = 0;
        this.f21513c = i11;
        this.f21512b = contextualTranslationActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object objM20541a;
        Object objM20541a2;
        boolean z9 = true;
        final int i11 = 0;
        final int i12 = 2;
        switch (this.f21511a) {
            case 0:
                return Boolean.valueOf(this.f21513c != this.f21512b.f12363K2);
            case 1:
                final ContextualTranslationActivity contextualTranslationActivity = this.f21512b;
                final int i13 = this.f21513c;
                ContextualTranslationActivity.Companion companion = ContextualTranslationActivity.f12351W2;
                if (!contextualTranslationActivity.isFinishing() && !contextualTranslationActivity.isDestroyed() && i13 == contextualTranslationActivity.f12363K2) {
                    contextualTranslationActivity.runOnUiThread(new Runnable() { // from class: ei.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i11) {
                                case 0:
                                    ContextualTranslationActivity contextualTranslationActivity2 = contextualTranslationActivity;
                                    int i14 = i13;
                                    ContextualTranslationActivity.Companion companion2 = ContextualTranslationActivity.f12351W2;
                                    if (contextualTranslationActivity2.isFinishing() || contextualTranslationActivity2.isDestroyed() || i14 != contextualTranslationActivity2.f12363K2) {
                                        return;
                                    }
                                    ActivityContextualTranslationBinding activityContextualTranslationBinding = contextualTranslationActivity2.f12377u2;
                                    if (activityContextualTranslationBinding != null) {
                                        activityContextualTranslationBinding.f11937a.setVisibility(4);
                                        return;
                                    } else {
                                        AbstractC6405j.m14283k("binding");
                                        throw null;
                                    }
                                case 1:
                                    ContextualTranslationActivity contextualTranslationActivity3 = contextualTranslationActivity;
                                    int i15 = i13;
                                    ContextualTranslationActivity.Companion companion3 = ContextualTranslationActivity.f12351W2;
                                    contextualTranslationActivity3.m6062E(i15);
                                    return;
                                default:
                                    ContextualTranslationActivity contextualTranslationActivity4 = contextualTranslationActivity;
                                    int i16 = i13;
                                    if (contextualTranslationActivity4.isFinishing() || contextualTranslationActivity4.isDestroyed() || i16 != contextualTranslationActivity4.f12363K2) {
                                        return;
                                    }
                                    LiveScrollWindow liveScrollWindow = contextualTranslationActivity4.f12362J2;
                                    int i17 = 1;
                                    if (liveScrollWindow != null) {
                                        AbstractActivityC0464l0 abstractActivityC0464l0 = liveScrollWindow.f11430a;
                                        if (liveScrollWindow.m5843m() && !abstractActivityC0464l0.isFinishing() && !abstractActivityC0464l0.isDestroyed()) {
                                            liveScrollWindow.m5850t(true);
                                        }
                                    }
                                    int i18 = contextualTranslationActivity4.f12363K2;
                                    contextualTranslationActivity4.f12361I2.m5858b(contextualTranslationActivity4, new C4266b(i18, contextualTranslationActivity4), new C4266b(contextualTranslationActivity4, i18, i17));
                                    return;
                            }
                        }
                    });
                    Thread.sleep(50L);
                    if (i13 == contextualTranslationActivity.f12363K2) {
                        try {
                            objM20541a = CaptureUtils.m6716a(contextualTranslationActivity);
                        } catch (Throwable th2) {
                            objM20541a = AbstractC11267qe.m20541a(th2);
                        }
                        boolean z11 = objM20541a instanceof C6864m;
                        Object obj = objM20541a;
                        if (z11) {
                            obj = null;
                        }
                        final Bitmap bitmap = (Bitmap) obj;
                        contextualTranslationActivity.runOnUiThread(new RunnableC1247i(contextualTranslationActivity, i13, bitmap, 2));
                        if (bitmap == null) {
                            final boolean z12 = z9 ? 1 : 0;
                            contextualTranslationActivity.runOnUiThread(new Runnable() { // from class: ei.c
                                @Override // java.lang.Runnable
                                public final void run() {
                                    switch (z12) {
                                        case 0:
                                            ContextualTranslationActivity contextualTranslationActivity2 = contextualTranslationActivity;
                                            int i14 = i13;
                                            ContextualTranslationActivity.Companion companion2 = ContextualTranslationActivity.f12351W2;
                                            if (contextualTranslationActivity2.isFinishing() || contextualTranslationActivity2.isDestroyed() || i14 != contextualTranslationActivity2.f12363K2) {
                                                return;
                                            }
                                            ActivityContextualTranslationBinding activityContextualTranslationBinding = contextualTranslationActivity2.f12377u2;
                                            if (activityContextualTranslationBinding != null) {
                                                activityContextualTranslationBinding.f11937a.setVisibility(4);
                                                return;
                                            } else {
                                                AbstractC6405j.m14283k("binding");
                                                throw null;
                                            }
                                        case 1:
                                            ContextualTranslationActivity contextualTranslationActivity3 = contextualTranslationActivity;
                                            int i15 = i13;
                                            ContextualTranslationActivity.Companion companion3 = ContextualTranslationActivity.f12351W2;
                                            contextualTranslationActivity3.m6062E(i15);
                                            return;
                                        default:
                                            ContextualTranslationActivity contextualTranslationActivity4 = contextualTranslationActivity;
                                            int i16 = i13;
                                            if (contextualTranslationActivity4.isFinishing() || contextualTranslationActivity4.isDestroyed() || i16 != contextualTranslationActivity4.f12363K2) {
                                                return;
                                            }
                                            LiveScrollWindow liveScrollWindow = contextualTranslationActivity4.f12362J2;
                                            int i17 = 1;
                                            if (liveScrollWindow != null) {
                                                AbstractActivityC0464l0 abstractActivityC0464l0 = liveScrollWindow.f11430a;
                                                if (liveScrollWindow.m5843m() && !abstractActivityC0464l0.isFinishing() && !abstractActivityC0464l0.isDestroyed()) {
                                                    liveScrollWindow.m5850t(true);
                                                }
                                            }
                                            int i18 = contextualTranslationActivity4.f12363K2;
                                            contextualTranslationActivity4.f12361I2.m5858b(contextualTranslationActivity4, new C4266b(i18, contextualTranslationActivity4), new C4266b(contextualTranslationActivity4, i18, i17));
                                            return;
                                    }
                                }
                            });
                        } else if (i13 == contextualTranslationActivity.f12363K2) {
                            try {
                                TextExtraction textExtraction = TextExtractionProvider.INSTANCE.with(contextualTranslationActivity).getTextExtraction();
                                objM20541a2 = textExtraction != null ? textExtraction.extractVisionText(bitmap) : null;
                            } catch (Throwable th3) {
                                objM20541a2 = AbstractC11267qe.m20541a(th3);
                            }
                            final OcrResult ocrResult = (OcrResult) (objM20541a2 instanceof C6864m ? null : objM20541a2);
                            contextualTranslationActivity.runOnUiThread(new Runnable() { // from class: ei.d
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ContextualTranslationActivity contextualTranslationActivity2 = contextualTranslationActivity;
                                    int i14 = i13;
                                    OcrResult ocrResult2 = ocrResult;
                                    Bitmap bitmap2 = bitmap;
                                    ContextualTranslationActivity.Companion companion2 = ContextualTranslationActivity.f12351W2;
                                    if (contextualTranslationActivity2.isFinishing() || contextualTranslationActivity2.isDestroyed() || i14 != contextualTranslationActivity2.f12363K2) {
                                        return;
                                    }
                                    if (ocrResult2 == null) {
                                        contextualTranslationActivity2.m6062E(i14);
                                        return;
                                    }
                                    ActivityContextualTranslationBinding activityContextualTranslationBinding = contextualTranslationActivity2.f12377u2;
                                    if (activityContextualTranslationBinding == null) {
                                        AbstractC6405j.m14283k("binding");
                                        throw null;
                                    }
                                    activityContextualTranslationBinding.f11938b.setVisibility(0);
                                    contextualTranslationActivity2.f12378v2 = bitmap2;
                                    contextualTranslationActivity2.f12379w2 = ocrResult2;
                                    contextualTranslationActivity2.m6063F(true);
                                }
                            });
                        }
                    }
                    break;
                }
                return Unit.f28134a;
            default:
                final ContextualTranslationActivity contextualTranslationActivity2 = this.f21512b;
                final int i14 = this.f21513c;
                contextualTranslationActivity2.runOnUiThread(new Runnable() { // from class: ei.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i12) {
                            case 0:
                                ContextualTranslationActivity contextualTranslationActivity3 = contextualTranslationActivity2;
                                int i15 = i14;
                                ContextualTranslationActivity.Companion companion2 = ContextualTranslationActivity.f12351W2;
                                if (contextualTranslationActivity3.isFinishing() || contextualTranslationActivity3.isDestroyed() || i15 != contextualTranslationActivity3.f12363K2) {
                                    return;
                                }
                                ActivityContextualTranslationBinding activityContextualTranslationBinding = contextualTranslationActivity3.f12377u2;
                                if (activityContextualTranslationBinding != null) {
                                    activityContextualTranslationBinding.f11937a.setVisibility(4);
                                    return;
                                } else {
                                    AbstractC6405j.m14283k("binding");
                                    throw null;
                                }
                            case 1:
                                ContextualTranslationActivity contextualTranslationActivity4 = contextualTranslationActivity2;
                                int i16 = i14;
                                ContextualTranslationActivity.Companion companion3 = ContextualTranslationActivity.f12351W2;
                                contextualTranslationActivity4.m6062E(i16);
                                return;
                            default:
                                ContextualTranslationActivity contextualTranslationActivity5 = contextualTranslationActivity2;
                                int i17 = i14;
                                if (contextualTranslationActivity5.isFinishing() || contextualTranslationActivity5.isDestroyed() || i17 != contextualTranslationActivity5.f12363K2) {
                                    return;
                                }
                                LiveScrollWindow liveScrollWindow = contextualTranslationActivity5.f12362J2;
                                int i18 = 1;
                                if (liveScrollWindow != null) {
                                    AbstractActivityC0464l0 abstractActivityC0464l0 = liveScrollWindow.f11430a;
                                    if (liveScrollWindow.m5843m() && !abstractActivityC0464l0.isFinishing() && !abstractActivityC0464l0.isDestroyed()) {
                                        liveScrollWindow.m5850t(true);
                                    }
                                }
                                int i19 = contextualTranslationActivity5.f12363K2;
                                contextualTranslationActivity5.f12361I2.m5858b(contextualTranslationActivity5, new C4266b(i19, contextualTranslationActivity5), new C4266b(contextualTranslationActivity5, i19, i18));
                                return;
                        }
                    }
                });
                return Unit.f28134a;
        }
    }

    public /* synthetic */ C4266b(ContextualTranslationActivity contextualTranslationActivity, int i11, int i12) {
        this.f21511a = i12;
        this.f21512b = contextualTranslationActivity;
        this.f21513c = i11;
    }
}
