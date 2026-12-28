package com.samsung.android.app.smartcapture.aiassist.translate.contextual;

import af.ViewOnClickListenerC0248f;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.WindowInsetsController;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.room.C0624a0;
import ar.C0758b;
import com.samsung.android.app.sdk.deepsky.textextraction.TextExtraction;
import com.samsung.android.app.sdk.deepsky.textextraction.TextExtractionProvider;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrResult;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.LayoutState;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.display.DisplayStateManager;
import com.samsung.android.app.smartcapture.aiassist.controller.display.DisplayStateManager$displayListener$1;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveGestureRouter;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollCallback;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.ScreenStabilizer;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.ScrollInjector;
import com.samsung.android.app.smartcapture.aiassist.controller.util.LifecycleUtils;
import com.samsung.android.app.smartcapture.aiassist.databinding.ActivityContextualTranslationBinding;
import com.samsung.android.app.smartcapture.aiassist.logging.SALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.translate.TranslationOnboardingHelper;
import com.samsung.android.app.smartcapture.aiassist.translate.TranslationOnboardingHost;
import com.samsung.android.app.smartcapture.aiassist.util.BroadcastReceiverUtil;
import com.samsung.android.app.smartcapture.aiassist.view.TranslateOutlineView;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.StatusBarUtils;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.InputStream;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import p015ak.RunnableC0272g;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p081d2.RunnableC3786q;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;
import p083d4.C3899n1;
import p112e5.C4193a;
import p121ei.C4265a;
import p121ei.C4266b;
import p131ey.C4410q1;
import p191hb.C5374f;
import p203hy.AbstractC5528m;
import p228j.AbstractActivityC5956p;
import p252jy.C6237f;
import p261kb.RunnableC6343c;
import p522w9.AbstractC11248pe;
import p545x9.AbstractC11821o;
import p578y9.AbstractC12417gd;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/translate/contextual/ContextualTranslationActivity;", "Lj/p;", "Lcom/samsung/android/app/smartcapture/aiassist/translate/TranslationOnboardingHost;", "<init>", "()V", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ContextualTranslationActivity extends AbstractActivityC5956p implements TranslationOnboardingHost {

    /* JADX INFO: renamed from: W2 */
    public static final Companion f12351W2 = new Companion(0);

    /* JADX INFO: renamed from: X2 */
    public static boolean f12352X2;

    /* JADX INFO: renamed from: A2 */
    public boolean f12353A2;

    /* JADX INFO: renamed from: B2 */
    public boolean f12354B2;

    /* JADX INFO: renamed from: C2 */
    public final ContextualTranslationWindowManager f12355C2;

    /* JADX INFO: renamed from: D2 */
    public final ContextualTranslationOutlineWindow f12356D2;

    /* JADX INFO: renamed from: E2 */
    public final DisplayStateManager f12357E2;

    /* JADX INFO: renamed from: F2 */
    public final ContextualTranslationStateHandler f12358F2;

    /* JADX INFO: renamed from: G2 */
    public final ContextualTranslationStateObserver f12359G2;

    /* JADX INFO: renamed from: H2 */
    public ScrollInjector f12360H2;

    /* JADX INFO: renamed from: I2 */
    public final ScreenStabilizer f12361I2;

    /* JADX INFO: renamed from: J2 */
    public LiveScrollWindow f12362J2;

    /* JADX INFO: renamed from: K2 */
    public volatile int f12363K2;

    /* JADX INFO: renamed from: L2 */
    public ImageOverlayHelper f12364L2;

    /* JADX INFO: renamed from: M2 */
    public Toast f12365M2;

    /* JADX INFO: renamed from: N2 */
    public LayoutState f12366N2;

    /* JADX INFO: renamed from: O2 */
    public boolean f12367O2;

    /* JADX INFO: renamed from: P2 */
    public boolean f12368P2;

    /* JADX INFO: renamed from: Q2 */
    public boolean f12369Q2;

    /* JADX INFO: renamed from: R2 */
    public boolean f12370R2;

    /* JADX INFO: renamed from: S2 */
    public final ContextualTranslationActivity$liveScrollCallback$1 f12371S2;

    /* JADX INFO: renamed from: T2 */
    public final C6866o f12372T2;

    /* JADX INFO: renamed from: U2 */
    public final RunnableC0272g f12373U2;

    /* JADX INFO: renamed from: V2 */
    public final C6866o f12374V2;

    /* JADX INFO: renamed from: s2 */
    public final TranslationOnboardingHelper f12375s2 = new TranslationOnboardingHelper(this);

    /* JADX INFO: renamed from: t2 */
    public final LoggerBase f12376t2;

    /* JADX INFO: renamed from: u2 */
    public ActivityContextualTranslationBinding f12377u2;

    /* JADX INFO: renamed from: v2 */
    public Bitmap f12378v2;

    /* JADX INFO: renamed from: w2 */
    public OcrResult f12379w2;

    /* JADX INFO: renamed from: x2 */
    public View f12380x2;

    /* JADX INFO: renamed from: y2 */
    public String f12381y2;

    /* JADX INFO: renamed from: z2 */
    public String f12382z2;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0014\u0010\r\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\t¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/translate/contextual/ContextualTranslationActivity$Companion;", "", "<init>", "()V", "", "CHECK_END_DELAY_MS", "J", "", "EXTRA_IMAGE_URI", "Ljava/lang/String;", "EXTRA_OCR_RESULT", "RECAPTURE_HIDE_DELAY_MS", "SAVED_SOURCE_LANGUAGE", "SAVED_TARGET_LANGUAGE", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationActivity$liveScrollCallback$1] */
    public ContextualTranslationActivity() {
        Logger.f13199a.getClass();
        this.f12376t2 = Logger.Companion.m6513b("ContextualTranslationActivity");
        ContextualTranslationWindowManager contextualTranslationWindowManager = new ContextualTranslationWindowManager(this, this);
        this.f12355C2 = contextualTranslationWindowManager;
        this.f12356D2 = new ContextualTranslationOutlineWindow(this);
        this.f12357E2 = new DisplayStateManager();
        this.f12358F2 = new ContextualTranslationStateHandler(this);
        this.f12359G2 = new ContextualTranslationStateObserver(this, contextualTranslationWindowManager);
        this.f12361I2 = new ScreenStabilizer();
        this.f12371S2 = new LiveScrollCallback() { // from class: com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationActivity$liveScrollCallback$1
            @Override // com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollCallback
            /* JADX INFO: renamed from: a */
            public final void mo5611a(boolean z9) {
                int i11 = this.f12384a.f12363K2;
                ContextualTranslationActivity contextualTranslationActivity = this.f12384a;
                ScrollInjector scrollInjector = contextualTranslationActivity.f12360H2;
                if (scrollInjector == null) {
                    scrollInjector = new ScrollInjector(contextualTranslationActivity, new C4265a(4, contextualTranslationActivity));
                    contextualTranslationActivity.f12360H2 = scrollInjector;
                }
                C4266b c4266b = new C4266b(this.f12384a, i11, 2);
                Handler handler = scrollInjector.f11509l;
                if (handler == null) {
                    c4266b.invoke();
                } else {
                    handler.post(new RunnableC3786q(1, c4266b));
                }
            }

            @Override // com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollCallback
            /* JADX INFO: renamed from: b */
            public final void mo5612b(boolean z9) {
                SALoggingHelper.f11980a.getClass();
                SALoggingHelper.m5966f(this.f12384a, "Translate", z9);
            }

            @Override // com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollCallback
            /* JADX INFO: renamed from: c */
            public final void mo5613c() {
                LayoutState langManageLayoutState;
                this.f12384a.f12363K2++;
                ContextualTranslationActivity contextualTranslationActivity = this.f12384a;
                contextualTranslationActivity.f12367O2 = true;
                LiveScrollWindow liveScrollWindow = contextualTranslationActivity.f12362J2;
                if (liveScrollWindow != null) {
                    ActivityContextualTranslationBinding activityContextualTranslationBinding = contextualTranslationActivity.f12377u2;
                    if (activityContextualTranslationBinding == null) {
                        AbstractC6405j.m14283k("binding");
                        throw null;
                    }
                    liveScrollWindow.m5832B(activityContextualTranslationBinding.f11938b);
                }
                ImageOverlayHelper imageOverlayHelper = this.f12384a.f12364L2;
                if (imageOverlayHelper != null && (langManageLayoutState = imageOverlayHelper.getLangManageLayoutState()) != null) {
                    LayoutState layoutState = langManageLayoutState != LayoutState.HIDDEN ? langManageLayoutState : null;
                    if (layoutState != null) {
                        this.f12384a.f12366N2 = layoutState;
                    }
                }
                ImageOverlayHelper imageOverlayHelper2 = this.f12384a.f12364L2;
                if (imageOverlayHelper2 != null) {
                    imageOverlayHelper2.cancelCurrentTask();
                }
                this.f12384a.m6064G(true);
            }
        };
        this.f12372T2 = AbstractC11248pe.m20529b(new C4265a(0, this));
        this.f12373U2 = new RunnableC0272g(22, this);
        this.f12374V2 = AbstractC11248pe.m20529b(new C4265a(1, this));
    }

    /* JADX INFO: renamed from: D */
    public final void m6061D() {
        ContextualTranslationOutlineWindow contextualTranslationOutlineWindow = this.f12356D2;
        contextualTranslationOutlineWindow.f12402f = false;
        TranslateOutlineView translateOutlineView = contextualTranslationOutlineWindow.f12400d;
        if (translateOutlineView != null) {
            translateOutlineView.f12802c = false;
            translateOutlineView.removeCallbacks(translateOutlineView.f12803d);
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m6062E(int i11) {
        if (isFinishing() || isDestroyed() || i11 != this.f12363K2) {
            return;
        }
        LiveScrollWindow liveScrollWindow = this.f12362J2;
        if (liveScrollWindow != null) {
            liveScrollWindow.m5849s();
        }
        m6064G(false);
        m6061D();
        this.f12366N2 = null;
    }

    /* JADX INFO: renamed from: F */
    public final void m6063F(boolean z9) {
        if (this.f12354B2) {
            TextExtraction textExtraction = TextExtractionProvider.INSTANCE.with(this).getTextExtraction();
            final ImageOverlayHelper imageOverlayHelper = textExtraction != null ? textExtraction.getImageOverlayHelper(this) : null;
            if (imageOverlayHelper == null || this.f12378v2 == null || this.f12379w2 == null) {
                m6061D();
                finish();
                return;
            }
            ImageOverlayHelper imageOverlayHelper2 = this.f12364L2;
            if (imageOverlayHelper2 != null) {
                imageOverlayHelper2.cancelCurrentTask();
            }
            this.f12364L2 = imageOverlayHelper;
            final int i11 = this.f12363K2;
            this.f12376t2.mo6511c("ImageOverlayHelper init(ocrResult)", new Object[0]);
            Bitmap bitmap = this.f12378v2;
            AbstractC6405j.m14275c(bitmap);
            OcrResult ocrResult = this.f12379w2;
            AbstractC6405j.m14275c(ocrResult);
            imageOverlayHelper.init(bitmap, ocrResult);
            imageOverlayHelper.setNeedToDownloadLangPack(true);
            if (z9) {
                String str = this.f12381y2;
                if (str != null) {
                    imageOverlayHelper.setSourceLanguage(str);
                }
                String str2 = this.f12382z2;
                if (str2 != null) {
                    imageOverlayHelper.setTargetLanguage(str2);
                }
            }
            ImageOverlayHelper.ImageOverlayResultCallback imageOverlayResultCallback = new ImageOverlayHelper.ImageOverlayResultCallback() { // from class: com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationActivity$prepareOverlay$1$imageOverlayCallback$1
                @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper.ImageOverlayResultCallback
                public final void onFail(int i12) {
                    this.f12385a.f12376t2.mo6510b(AbstractC8471a.m17545f(i12, "doImageOverlay fail : "), new Object[0]);
                    if (i11 != this.f12385a.f12363K2) {
                        return;
                    }
                    C6237f c6237f = AbstractC0899k0.f3948a;
                    AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC5528m.f25392a), null, null, new C2312xd94b84e(this.f12385a, i11, i12, imageOverlayHelper, null), 3);
                }

                @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper.ImageOverlayResultCallback
                public final void onSuccess(Bitmap overlaidBitmap) {
                    AbstractC6405j.m14278f(overlaidBitmap, "overlaidBitmap");
                    this.f12385a.f12376t2.mo6511c("doImageOverlay success", new Object[0]);
                    if (i11 != this.f12385a.f12363K2) {
                        return;
                    }
                    C6237f c6237f = AbstractC0899k0.f3948a;
                    AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC5528m.f25392a), null, null, new C2313xc9b78ccd(i11, this.f12385a, overlaidBitmap, imageOverlayHelper, null), 3);
                }
            };
            imageOverlayHelper.doImageOverlay(imageOverlayResultCallback);
            ActivityContextualTranslationBinding activityContextualTranslationBinding = this.f12377u2;
            if (activityContextualTranslationBinding == null) {
                AbstractC6405j.m14283k("binding");
                throw null;
            }
            imageOverlayHelper.initLangManageLayout(activityContextualTranslationBinding.f11940d, new C0758b(this, imageOverlayHelper, imageOverlayResultCallback, 4));
            Pair currentLanguages = imageOverlayHelper.getCurrentLanguages();
            String str3 = (String) currentLanguages.f28131a;
            String str4 = (String) currentLanguages.f28132b;
            this.f12381y2 = str3;
            this.f12382z2 = str4;
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m6064G(boolean z9) {
        BitmapDrawable bitmapDrawable;
        this.f12376t2.mo6511c("revealLiveApp(" + z9 + ")", new Object[0]);
        ActivityContextualTranslationBinding activityContextualTranslationBinding = this.f12377u2;
        if (activityContextualTranslationBinding == null) {
            AbstractC6405j.m14283k("binding");
            throw null;
        }
        activityContextualTranslationBinding.f11938b.setVisibility(z9 ? 4 : 0);
        if (z9) {
            ActivityContextualTranslationBinding activityContextualTranslationBinding2 = this.f12377u2;
            if (activityContextualTranslationBinding2 == null) {
                AbstractC6405j.m14283k("binding");
                throw null;
            }
            activityContextualTranslationBinding2.f11937a.setVisibility(0);
            ActivityContextualTranslationBinding activityContextualTranslationBinding3 = this.f12377u2;
            if (activityContextualTranslationBinding3 == null) {
                AbstractC6405j.m14283k("binding");
                throw null;
            }
            activityContextualTranslationBinding3.f11939c.setVisibility(4);
            ActivityContextualTranslationBinding activityContextualTranslationBinding4 = this.f12377u2;
            if (activityContextualTranslationBinding4 == null) {
                AbstractC6405j.m14283k("binding");
                throw null;
            }
            activityContextualTranslationBinding4.f11940d.setVisibility(4);
            ActivityContextualTranslationBinding activityContextualTranslationBinding5 = this.f12377u2;
            if (activityContextualTranslationBinding5 != null) {
                activityContextualTranslationBinding5.f11937a.setBackground(null);
                return;
            } else {
                AbstractC6405j.m14283k("binding");
                throw null;
            }
        }
        ActivityContextualTranslationBinding activityContextualTranslationBinding6 = this.f12377u2;
        if (activityContextualTranslationBinding6 == null) {
            AbstractC6405j.m14283k("binding");
            throw null;
        }
        FrameLayout frameLayout = activityContextualTranslationBinding6.f11937a;
        Bitmap bitmap = this.f12378v2;
        if (bitmap != null) {
            Resources resources = getResources();
            AbstractC6405j.m14277e(resources, "getResources(...)");
            bitmapDrawable = new BitmapDrawable(resources, bitmap);
        } else {
            bitmapDrawable = null;
        }
        frameLayout.setBackground(bitmapDrawable);
        ActivityContextualTranslationBinding activityContextualTranslationBinding7 = this.f12377u2;
        if (activityContextualTranslationBinding7 == null) {
            AbstractC6405j.m14283k("binding");
            throw null;
        }
        activityContextualTranslationBinding7.f11939c.setVisibility(0);
        ActivityContextualTranslationBinding activityContextualTranslationBinding8 = this.f12377u2;
        if (activityContextualTranslationBinding8 != null) {
            activityContextualTranslationBinding8.f11940d.setVisibility(0);
        } else {
            AbstractC6405j.m14283k("binding");
            throw null;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent event) {
        boolean z9;
        AbstractC6405j.m14278f(event, "event");
        LiveScrollWindow liveScrollWindow = this.f12362J2;
        if (liveScrollWindow != null) {
            if (!liveScrollWindow.f11413E) {
                liveScrollWindow.f11417I = event.getPointerCount();
            }
            if (liveScrollWindow.f11413E && !liveScrollWindow.f11420L) {
                return true;
            }
        }
        if (event.getActionMasked() == 0) {
            LiveTranslateFtuTooltip liveTranslateFtuTooltip = LiveTranslateFtuTooltip.f12415a;
            ActivityContextualTranslationBinding activityContextualTranslationBinding = this.f12377u2;
            if (activityContextualTranslationBinding == null) {
                AbstractC6405j.m14283k("binding");
                throw null;
            }
            FrameLayout frameLayout = activityContextualTranslationBinding.f11937a;
            AbstractC6405j.m14277e(frameLayout, "getRoot(...)");
            liveTranslateFtuTooltip.getClass();
            View viewFindViewById = frameLayout.findViewById(R.id.live_translate_tip);
            if (viewFindViewById == null) {
                z9 = false;
            } else {
                Rect rect = new Rect();
                viewFindViewById.getGlobalVisibleRect(rect);
                if (!rect.contains((int) event.getX(), (int) event.getY())) {
                    viewFindViewById.animate().cancel();
                    frameLayout.removeView(viewFindViewById);
                }
                z9 = true;
            }
            this.f12368P2 = z9;
        }
        Rune.f13043a.getClass();
        if (Rune.m6390i() && !this.f12368P2) {
            if (event.getActionMasked() == 0) {
                this.f12367O2 = false;
            }
            ((LiveGestureRouter) this.f12372T2.getValue()).m5827b(event);
            if (this.f12367O2) {
                return true;
            }
        }
        return super.dispatchTouchEvent(event);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.translate.TranslationOnboardingHost
    /* JADX INFO: renamed from: h, reason: from getter */
    public final TranslationOnboardingHelper getF12375s2() {
        return this.f12375s2;
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        BitmapDrawable bitmapDrawable;
        ContextualTranslationActivity contextualTranslationActivity;
        Bitmap bitmapDecodeStream;
        Rune.f13043a.getClass();
        this.f12369Q2 = Rune.m6390i() && StatusBarUtils.m6749b();
        this.f12370R2 = Rune.m6390i() && NavigationBarUtils.m6740f(this);
        super.onCreate(bundle);
        LoggerBase loggerBase = this.f12376t2;
        loggerBase.m6514d("onCreate()", new Object[0]);
        f12352X2 = true;
        getWindow().setDecorFitsSystemWindows(false);
        View decorView = getWindow().getDecorView();
        C4193a c4193a = new C4193a(1);
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3880h0.m11279i(decorView, c4193a);
        getWindow().clearFlags(134217728);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().setNavigationBarColor(0);
        boolean z9 = bundle != null;
        this.f12353A2 = z9;
        if (z9) {
            this.f12381y2 = bundle != null ? bundle.getString("saved_source_language") : null;
            this.f12382z2 = bundle != null ? bundle.getString("saved_target_language") : null;
        }
        Uri uri = (Uri) getIntent().getParcelableExtra("image_uri", Uri.class);
        if (uri != null) {
            loggerBase.m6514d("IMAGE_URI = " + uri, new Object[0]);
            try {
                InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(uri);
                try {
                    bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
                    AbstractC12417gd.m21935a(inputStreamOpenInputStream, null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12417gd.m21935a(inputStreamOpenInputStream, th2);
                        throw th3;
                    }
                }
            } catch (Exception e2) {
                loggerBase.m6514d(AbstractC2834b.m8492i("Error while decoding bitmap from URI: ", e2.getMessage()), new Object[0]);
                bitmapDecodeStream = null;
            }
            this.f12378v2 = bitmapDecodeStream;
        }
        this.f12379w2 = (OcrResult) getIntent().getParcelableExtra("ocr_result", OcrResult.class);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_contextual_translation, (ViewGroup) null, false);
        int i11 = R.id.close_button;
        FrameLayout frameLayout = (FrameLayout) AbstractC11821o.m21127a(viewInflate, R.id.close_button);
        if (frameLayout != null) {
            i11 = R.id.fullscreenImageView;
            ImageView imageView = (ImageView) AbstractC11821o.m21127a(viewInflate, R.id.fullscreenImageView);
            if (imageView != null) {
                i11 = R.id.lang_manage_layout;
                LinearLayout linearLayout = (LinearLayout) AbstractC11821o.m21127a(viewInflate, R.id.lang_manage_layout);
                if (linearLayout != null) {
                    FrameLayout frameLayout2 = (FrameLayout) viewInflate;
                    this.f12377u2 = new ActivityContextualTranslationBinding(frameLayout2, frameLayout, imageView, linearLayout);
                    setContentView(frameLayout2);
                    ActivityContextualTranslationBinding activityContextualTranslationBinding = this.f12377u2;
                    if (activityContextualTranslationBinding == null) {
                        AbstractC6405j.m14283k("binding");
                        throw null;
                    }
                    FrameLayout frameLayout3 = activityContextualTranslationBinding.f11937a;
                    AbstractC6405j.m14277e(frameLayout3, "getRoot(...)");
                    this.f12380x2 = frameLayout3;
                    Bitmap bitmap = this.f12378v2;
                    if (bitmap != null) {
                        Resources resources = getResources();
                        AbstractC6405j.m14277e(resources, "getResources(...)");
                        bitmapDrawable = new BitmapDrawable(resources, bitmap);
                    } else {
                        bitmapDrawable = null;
                    }
                    frameLayout3.setBackground(bitmapDrawable);
                    this.f12375s2.m6059b(new C0624a0(27, this));
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.SCREEN_OFF");
                    registerReceiver((ContextualTranslationActivity$broadcastReceiver$2$1) this.f12374V2.getValue(), intentFilter, 4);
                    setRequestedOrientation(DexUtils.m6360i(getBaseContext().getDisplay()) ? 0 : 14);
                    ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                    shapeDrawable.getPaint().setColor(getResources().getColor(R.color.ai_select_close_button_bg, null));
                    shapeDrawable.getPaint().setShadowLayer(2.0f, 1.0f, 1.0f, getResources().getColor(R.color.ai_select_close_button_first_drop_shadow_bg, null));
                    ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShape());
                    shapeDrawable2.getPaint().setColor(getResources().getColor(R.color.ai_select_close_button_bg, null));
                    shapeDrawable2.getPaint().setShadowLayer(4.0f, 2.0f, 2.0f, getResources().getColor(R.color.ai_select_close_button_second_drop_shadow_bg, null));
                    ShapeDrawable shapeDrawable3 = new ShapeDrawable(new OvalShape());
                    shapeDrawable3.getPaint().setColor(getResources().getColor(R.color.ai_select_close_button_bg, null));
                    ActivityContextualTranslationBinding activityContextualTranslationBinding2 = this.f12377u2;
                    if (activityContextualTranslationBinding2 == null) {
                        AbstractC6405j.m14283k("binding");
                        throw null;
                    }
                    FrameLayout frameLayout4 = activityContextualTranslationBinding2.f11938b;
                    frameLayout4.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
                    frameLayout4.setClipToOutline(true);
                    frameLayout4.setLayerType(1, null);
                    frameLayout4.setBackground(new LayerDrawable(new ShapeDrawable[]{shapeDrawable, shapeDrawable2, shapeDrawable3}));
                    frameLayout4.setOnClickListener(new ViewOnClickListenerC0248f(8, this));
                    int i12 = 2;
                    if (this.f12370R2 && NavigationBarUtils.m6736b(this) == 2) {
                        ActivityContextualTranslationBinding activityContextualTranslationBinding3 = this.f12377u2;
                        if (activityContextualTranslationBinding3 == null) {
                            AbstractC6405j.m14283k("binding");
                            throw null;
                        }
                        FrameLayout frameLayout5 = activityContextualTranslationBinding3.f11938b;
                        ViewGroup.LayoutParams layoutParams = frameLayout5.getLayoutParams();
                        if (layoutParams == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.ai_select_close_button_phone_landscape_margin_right));
                        frameLayout5.setLayoutParams(marginLayoutParams);
                    }
                    Rune.f13043a.getClass();
                    if (Rune.m6390i()) {
                        LiveScrollWindow liveScrollWindow = new LiveScrollWindow(this, new C4265a(i12, this));
                        contextualTranslationActivity = this;
                        liveScrollWindow.m5833a(new ContextualTranslationActivity$onCreate$5$1(1, 0, ContextualTranslationActivity.class, contextualTranslationActivity, "dispatchTouchEvent", "dispatchTouchEvent(Landroid/view/MotionEvent;)Z"), new Function2() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow$attach$1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                AbstractC6405j.m14278f((MotionEvent) obj, "<unused var>");
                                return null;
                            }
                        });
                        contextualTranslationActivity.f12362J2 = liveScrollWindow;
                    } else {
                        contextualTranslationActivity = this;
                    }
                    DisplayStateManager displayStateManager = contextualTranslationActivity.f12357E2;
                    displayStateManager.m5814b(contextualTranslationActivity);
                    ContextualTranslationWindowManager contextualTranslationWindowManager = contextualTranslationActivity.f12355C2;
                    ContextualTranslateFlexManager contextualTranslateFlexManager = contextualTranslationWindowManager.f12414c;
                    C4410q1 windowState = contextualTranslationWindowManager.f12412a;
                    contextualTranslateFlexManager.getClass();
                    AbstractC6405j.m14278f(windowState, "windowState");
                    LifecycleUtils lifecycleUtils = LifecycleUtils.f11909a;
                    ContextualTranslationActivity contextualTranslationActivity2 = contextualTranslateFlexManager.f12330b;
                    ContextualTranslateFlexManager$observeFlexMode$1 contextualTranslateFlexManager$observeFlexMode$1 = new ContextualTranslateFlexManager$observeFlexMode$1(contextualTranslateFlexManager, windowState, null);
                    lifecycleUtils.getClass();
                    LifecycleUtils.m5954b(contextualTranslationActivity2, contextualTranslateFlexManager$observeFlexMode$1);
                    ContextualTranslationStateObserver contextualTranslationStateObserver = contextualTranslationActivity.f12359G2;
                    contextualTranslationStateObserver.getClass();
                    ContextualTranslationStateHandler stateHandler = contextualTranslationActivity.f12358F2;
                    AbstractC6405j.m14278f(stateHandler, "stateHandler");
                    contextualTranslationStateObserver.f12407c = stateHandler;
                    LifecycleUtils.m5954b(contextualTranslationStateObserver.f12405a, new ContextualTranslationStateObserver$observeWindowState$1(contextualTranslationStateObserver, null));
                    BroadcastReceiverUtil broadcastReceiverUtil = BroadcastReceiverUtil.f12421a;
                    DisplayStateManager$displayListener$1 displayStateManager$displayListener$1 = displayStateManager.f11294i;
                    broadcastReceiverUtil.getClass();
                    BroadcastReceiverUtil.m6072a(contextualTranslationActivity, displayStateManager$displayListener$1);
                    if (!contextualTranslationActivity.f12370R2 && DeviceUtils.m6307c0(contextualTranslationActivity.getWindow().getContext())) {
                        WindowInsetsController windowInsetsController = new C3899n1(contextualTranslationActivity.getWindow(), new C5374f(contextualTranslationActivity.getWindow().getDecorView())).f20465a;
                        windowInsetsController.setSystemBarsBehavior(2);
                        windowInsetsController.hide(2 & (-9));
                    }
                    if (!contextualTranslationActivity.f12369Q2) {
                        WindowInsetsController windowInsetsController2 = new C3899n1(contextualTranslationActivity.getWindow(), new C5374f(contextualTranslationActivity.getWindow().getDecorView())).f20465a;
                        windowInsetsController2.hide(1 & (-9));
                        windowInsetsController2.setSystemBarsBehavior(2);
                        return;
                    } else {
                        contextualTranslationActivity.getWindow().setStatusBarColor(0);
                        LiveScrollWindow liveScrollWindow2 = contextualTranslationActivity.f12362J2;
                        if (liveScrollWindow2 != null) {
                            int i13 = LiveScrollWindow.f11408V;
                            liveScrollWindow2.m5844n(liveScrollWindow2.m5840i());
                            return;
                        }
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i11)));
    }

    @Override // p228j.AbstractActivityC5956p, androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onDestroy() {
        this.f12375s2.m6058a();
        this.f12363K2++;
        ((LiveGestureRouter) this.f12372T2.getValue()).m5826a();
        LiveScrollWindow liveScrollWindow = this.f12362J2;
        if (liveScrollWindow != null) {
            liveScrollWindow.m5836e();
        }
        this.f12362J2 = null;
        super.onDestroy();
        this.f12376t2.m6514d("onDestroy()", new Object[0]);
        f12352X2 = false;
        getWindow().getDecorView().removeCallbacks(this.f12373U2);
        ImageOverlayHelper imageOverlayHelper = this.f12364L2;
        if (imageOverlayHelper != null) {
            imageOverlayHelper.cancelCurrentTask();
        }
        this.f12364L2 = null;
        Toast toast = this.f12365M2;
        if (toast != null) {
            toast.cancel();
        }
        this.f12365M2 = null;
        ContextualTranslationOutlineWindow contextualTranslationOutlineWindow = this.f12356D2;
        contextualTranslationOutlineWindow.m6067c();
        TranslateOutlineView translateOutlineView = contextualTranslationOutlineWindow.f12400d;
        if (translateOutlineView != null) {
            contextualTranslationOutlineWindow.f12400d = null;
            contextualTranslationOutlineWindow.m6066b(translateOutlineView);
        }
        ScrollInjector scrollInjector = this.f12360H2;
        if (scrollInjector != null) {
            Handler handler = scrollInjector.f11509l;
            scrollInjector.f11509l = null;
            if (handler != null) {
                handler.post(new RunnableC6343c(6, scrollInjector, handler));
            }
        }
        this.f12360H2 = null;
        unregisterReceiver((ContextualTranslationActivity$broadcastReceiver$2$1) this.f12374V2.getValue());
        BroadcastReceiverUtil broadcastReceiverUtil = BroadcastReceiverUtil.f12421a;
        DisplayStateManager$displayListener$1 displayStateManager$displayListener$1 = this.f12357E2.f11294i;
        broadcastReceiverUtil.getClass();
        BroadcastReceiverUtil.m6073b(this, displayStateManager$displayListener$1);
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onPause() {
        LiveScrollWindow liveScrollWindow = this.f12362J2;
        if (liveScrollWindow == null || !liveScrollWindow.m5843m()) {
            ContextualTranslationOutlineWindow contextualTranslationOutlineWindow = this.f12356D2;
            TranslateOutlineView translateOutlineView = contextualTranslationOutlineWindow.f12400d;
            if (translateOutlineView != null) {
                contextualTranslationOutlineWindow.f12400d = null;
                contextualTranslationOutlineWindow.f12401e = translateOutlineView;
                translateOutlineView.animate().alpha(0.0f).setDuration(200L).withEndAction(new RunnableC0272g(23, contextualTranslationOutlineWindow)).start();
            }
            LiveScrollWindow liveScrollWindow2 = this.f12362J2;
            if (liveScrollWindow2 != null) {
                liveScrollWindow2.m5853x(false);
            }
        }
        super.onPause();
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onResume() {
        LiveScrollWindow liveScrollWindow;
        super.onResume();
        LiveScrollWindow liveScrollWindow2 = this.f12362J2;
        if (liveScrollWindow2 != null) {
            int i11 = LiveScrollWindow.f11408V;
            liveScrollWindow2.m5845o(null, 0L);
        }
        this.f12356D2.m6068d();
        if (!getWindow().getDecorView().hasWindowFocus() || (liveScrollWindow = this.f12362J2) == null) {
            return;
        }
        liveScrollWindow.m5853x(true);
    }

    @Override // p039c.AbstractActivityC1250l, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        AbstractC6405j.m14278f(outState, "outState");
        super.onSaveInstanceState(outState);
        String str = this.f12381y2;
        if (str != null) {
            outState.putString("saved_source_language", str);
        }
        String str2 = this.f12382z2;
        if (str2 != null) {
            outState.putString("saved_target_language", str2);
        }
    }

    @Override // p228j.AbstractActivityC5956p, androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onStart() {
        super.onStart();
        getWindow().getDecorView().removeCallbacks(this.f12373U2);
        this.f12356D2.m6068d();
    }

    @Override // p228j.AbstractActivityC5956p, androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onStop() {
        super.onStop();
        LiveScrollWindow liveScrollWindow = this.f12362J2;
        if (liveScrollWindow != null) {
            liveScrollWindow.f11414F = false;
            if (liveScrollWindow.m5843m() && liveScrollWindow.m5842l(liveScrollWindow.m5831A())) {
                liveScrollWindow.f11449t = true;
            }
        }
        getWindow().getDecorView().postDelayed(this.f12373U2, 500L);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z9) {
        LiveScrollWindow liveScrollWindow;
        super.onWindowFocusChanged(z9);
        LiveScrollWindow liveScrollWindow2 = this.f12362J2;
        if ((liveScrollWindow2 == null || !liveScrollWindow2.m5843m()) && (liveScrollWindow = this.f12362J2) != null) {
            liveScrollWindow.m5853x(z9);
        }
    }
}
