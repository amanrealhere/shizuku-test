package p008a7;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.session.MediaController;
import android.net.Uri;
import android.os.Handler;
import android.os.RemoteException;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.media3.session.legacy.MediaSessionCompat$Token;
import androidx.room.ExecutorC0625a1;
import androidx.work.impl.WorkDatabase;
import com.samsung.android.aidrawing.view.body.BodyLayoutAnimDelegate;
import com.samsung.android.app.SmartCaptureReceiver;
import com.samsung.android.app.sdk.deepsky.barcode.result.Barcode;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ObjectCapturePopup;
import com.samsung.android.app.sdk.deepsky.textextraction.TextExtraction;
import com.samsung.android.app.sdk.deepsky.textextraction.TextExtractionProvider;
import com.samsung.android.app.sdk.deepsky.textextraction.result.EntityData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper.MultiSelectAreaBarHelper;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.MoreMenuDrawHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.util.OutGlowCapsuleHelper;
import com.samsung.android.app.smartcapture.aiassist.logging.SALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleAction;
import com.samsung.android.app.smartcapture.aiassist.p061vi.AiSelectAnimator;
import com.samsung.android.app.smartcapture.aiassist.util.LockScreenHelper;
import com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.CustomMaxHeightScrollView;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.UserInteractionIAManager;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.pinscreen.controller.FloatingMenuController;
import com.samsung.android.app.smartcapture.pinscreen.controller.text.FloatingWindowTextExtraction;
import com.samsung.android.app.smartcapture.pinscreen.controller.text.TextExtractionHelper;
import com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity;
import com.samsung.android.app.smartcapture.screenwriter.capture.GlobalScreenshot;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.barcode.BarcodeProviderWrapper;
import com.samsung.android.app.smartcapture.toolbar.view.textextraction.FloatingWindowTextExtractionCustomView;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.p071ai.translation.C3058g;
import com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.GuidingLightConfig;
import com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.GuidingLightEffect;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.PresetEffectColor;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkResultCode;
import com.samsung.android.vexfwk.sdk.docscan.VexFwkDocRefiner;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.C0080h;
import p012ab.C0201m;
import p012ab.C0204p;
import p030b7.C1077d;
import p039c.AbstractActivityC1250l;
import p039c.C1244f;
import p039c.C1264z;
import p044c4.InterfaceC1530a;
import p083d4.C3922z;
import p099dq.AbstractC4012c;
import p099dq.C4010a;
import p114e7.C4198a;
import p139f5.C4579f0;
import p139f5.C4606t;
import p139f5.C4610v;
import p139f5.C4614x;
import p139f5.InterfaceC4589k0;
import p139f5.InterfaceC4600q;
import p141f7.AbstractC4628f;
import p143f9.C4679l;
import p168g5.BinderC5066m;
import p168g5.C5057d;
import p168g5.C5064k;
import p168g5.C5067n;
import p168g5.InterfaceC5059f;
import p174gj.RunnableC5137a;
import p181h1.C5269b;
import p181h1.ViewOnAttachStateChangeListenerC5271d;
import p187h7.C5335d;
import p187h7.C5342k;
import p213i7.AbstractC5653g;
import p219ii.C5676a;
import p227iz.InterfaceC5907h;
import p228j.ExecutorC5963t;
import p244jq.C6181a;
import p474u9.AbstractC10319z;
import p624zy.C13224i;

/* JADX INFO: renamed from: a7.f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0129f implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f345a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f346b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f347c;

    public /* synthetic */ RunnableC0129f(int i11, Object obj, Object obj2) {
        this.f345a = i11;
        this.f346b = obj;
        this.f347c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f345a) {
            case 0:
                C0131g c0131g = (C0131g) this.f346b;
                C5342k c5342k = (C5342k) this.f347c;
                synchronized (c0131g.f363k) {
                    try {
                        Iterator it = c0131g.f362j.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC0121b) it.next()).mo348a(c5342k, false);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            case 1:
                ScreenWriterActivity screenWriterActivity = (ScreenWriterActivity) this.f346b;
                ViewGroup viewGroup = (ViewGroup) this.f347c;
                boolean z9 = ScreenWriterActivity.f15264M3;
                screenWriterActivity.getClass();
                viewGroup.setVisibility(0);
                screenWriterActivity.findViewById(R.id.flash_annotate_toolbar_container).setVisibility(4);
                return;
            case 2:
                ScreenWriterActivity.m7461d((ScreenWriterActivity) this.f346b, (KeyguardManager) this.f347c);
                return;
            case 3:
                ScreenWriterActivity screenWriterActivity2 = (ScreenWriterActivity) this.f346b;
                String str = (String) this.f347c;
                boolean z11 = ScreenWriterActivity.f15264M3;
                screenWriterActivity2.m7469G(str);
                return;
            case 4:
                Runnable runnable = (Runnable) this.f346b;
                ExecutorC0625a1 executorC0625a1 = (ExecutorC0625a1) this.f347c;
                try {
                    runnable.run();
                    return;
                } finally {
                    executorC0625a1.m2048a();
                }
            case 5:
                ((C1077d) this.f346b).f4832b.m265I((C0143m) this.f347c, 3);
                return;
            case 6:
                CustomMaxHeightScrollView customMaxHeightScrollView = (CustomMaxHeightScrollView) this.f346b;
                MoreMenuDrawHelper moreMenuDrawHelper = (MoreMenuDrawHelper) this.f347c;
                int i11 = MoreMenuDrawHelper.f11037m;
                AiSelectAnimator aiSelectAnimator = AiSelectAnimator.f12476a;
                AbstractC6405j.m14275c(customMaxHeightScrollView);
                boolean z12 = moreMenuDrawHelper.f11048k;
                aiSelectAnimator.getClass();
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(customMaxHeightScrollView.getContext(), z12 ? R.anim.more_button_show_scale_up : R.anim.more_button_show_scale_down);
                animationLoadAnimation.setInterpolator(AiSelectAnimator.f12478c);
                customMaxHeightScrollView.startAnimation(animationLoadAnimation);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(customMaxHeightScrollView, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(200L);
                objectAnimatorOfFloat.start();
                Rune rune = Rune.f13043a;
                return;
            case 7:
                GlobalScreenshot globalScreenshot = (GlobalScreenshot) this.f346b;
                View view = (View) this.f347c;
                PathInterpolator pathInterpolator = GlobalScreenshot.f15393z;
                globalScreenshot.getClass();
                if (view.isAttachedToWindow()) {
                    globalScreenshot.f15396c.removeView(view);
                    return;
                }
                return;
            case 8:
                AbstractActivityC1250l abstractActivityC1250l = (AbstractActivityC1250l) this.f346b;
                C1264z c1264z = (C1264z) this.f347c;
                int i12 = AbstractActivityC1250l.f5204l2;
                abstractActivityC1250l.f5213a.mo1512a(new C1244f(c1264z, abstractActivityC1250l));
                return;
            case 9:
                SmartCaptureReceiver.lambda$prepareScreenAiEngine$0((Context) this.f346b, (BroadcastReceiver.PendingResult) this.f347c);
                return;
            case 10:
                ObjectCapturePopup.requestAccessibilityFocusForFirstAction$lambda$11((ObjectCapturePopup) this.f346b, (View) this.f347c);
                return;
            case 11:
                VexFwkDocRefiner.batchRefineDocument$lambda$18$lambda$17$lambda$16((VexFwkDocRefiner.VexFwkBatchRefineCallback) this.f346b, (VexFwkResultCode) this.f347c);
                return;
            case 12:
                C0080h c0080h = (C0080h) this.f346b;
                C0204p c0204p = (C0204p) this.f347c;
                C3922z c3922z = new C3922z((View) c0080h.f202b);
                Iterator it2 = ((LinkedList) c0080h.f203c).iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1530a) it2.next()).accept(c3922z);
                }
                c0204p.accept(c3922z);
                int i13 = C3922z.f20509c;
                return;
            case 13:
                C4606t c4606t = (C4606t) this.f346b;
                InterfaceC4600q interfaceC4600q = (InterfaceC4600q) this.f347c;
                int i14 = c4606t.f22682a;
                InterfaceC4600q interfaceC4600q2 = interfaceC4600q;
                c4606t.f22683b.getClass();
                switch (i14) {
                    case 0:
                        interfaceC4600q2.getClass();
                        return;
                    default:
                        interfaceC4600q2.getClass();
                        return;
                }
            case 14:
                C4614x c4614x = (C4614x) this.f346b;
                C4679l c4679l = new C4679l(c4614x.f22750a, (MediaSessionCompat$Token) this.f347c);
                c4614x.f22756g = c4679l;
                C4579f0 c4579f0 = c4614x.f22754e;
                Handler handler = c4614x.f22764o.f22676d;
                if (c4579f0 == null) {
                    throw new IllegalArgumentException("callback must not be null");
                }
                if (!((Set) c4679l.f22898c).add(c4579f0)) {
                    Log.w("MediaControllerCompat", "the callback has already been registered");
                    return;
                }
                if (handler == null) {
                    handler = new Handler();
                }
                c4579f0.m12020j(handler);
                C5067n c5067n = (C5067n) c4679l.f22897b;
                MediaController mediaController = c5067n.f2286a;
                C5064k c5064k = c4579f0.f22552a;
                c5064k.getClass();
                mediaController.registerCallback(c5064k, handler);
                synchronized (c5067n.f2287b) {
                    InterfaceC5059f interfaceC5059fM1542a = c5067n.f2290e.m1542a();
                    if (interfaceC5059fM1542a != null) {
                        BinderC5066m binderC5066m = new BinderC5066m(c4579f0);
                        c5067n.f2289d.put(c4579f0, binderC5066m);
                        c4579f0.f22554c = binderC5066m;
                        try {
                            ((C5057d) interfaceC5059fM1542a).m12528w(binderC5066m);
                            c4579f0.m12019i(13, null, null);
                        } catch (RemoteException e2) {
                            Log.e("MediaControllerCompat", "Dead object in registerCallback.", e2);
                        }
                    } else {
                        c4579f0.f22554c = null;
                        c5067n.f2288c.add(c4579f0);
                    }
                    break;
                }
                return;
            case 15:
                C4610v c4610v = (C4610v) this.f346b;
                InterfaceC4589k0 interfaceC4589k0 = (InterfaceC4589k0) this.f347c;
                if (c4610v.f22706m) {
                    return;
                }
                interfaceC4589k0.mo573d(c4610v);
                return;
            case 16:
                List list = (List) this.f346b;
                AbstractC4628f abstractC4628f = (AbstractC4628f) this.f347c;
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    ((C4198a) it3.next()).m11590a(abstractC4628f.f22786d);
                }
                return;
            case 17:
                BodyLayoutAnimDelegate bodyLayoutAnimDelegate = (BodyLayoutAnimDelegate) this.f346b;
                LinearLayout linearLayout = (LinearLayout) this.f347c;
                int i15 = BodyLayoutAnimDelegate.f9678k;
                Context context = linearLayout.getContext();
                AbstractC6405j.m14277e(context, "getContext(...)");
                GuidingLightEffect guidingLightEffect = new GuidingLightEffect(context, linearLayout, GuidingLightConfig.INSTANCE.getVI_CONFIG_DEFAULT_LIGHT(), true);
                bodyLayoutAnimDelegate.f9684i = guidingLightEffect;
                guidingLightEffect.setCornerRadiusPixel(linearLayout.getContext().getResources().getDimension(R.dimen.ai_drawing_footer_button_radius_2));
                guidingLightEffect.setColorState(PresetEffectColor.State.Processing);
                guidingLightEffect.setDefaultTouchInteraction(true);
                guidingLightEffect.show(GuidingLightEffect.ShowAnimationType.SIZE);
                return;
            case 18:
                FloatingMenuController floatingMenuController = (FloatingMenuController) this.f346b;
                String str2 = (String) this.f347c;
                View view2 = floatingMenuController.f13527g;
                AbstractC6405j.m14275c(view2);
                view2.announceForAccessibility(str2);
                return;
            case 19:
                FloatingWindowTextExtraction floatingWindowTextExtraction = (FloatingWindowTextExtraction) this.f346b;
                final RunnableC5137a runnableC5137a = (RunnableC5137a) this.f347c;
                FloatingWindowTextExtractionCustomView floatingWindowTextExtractionCustomView = floatingWindowTextExtraction.f13667a;
                if (floatingWindowTextExtractionCustomView != null) {
                    Uri uri = floatingWindowTextExtraction.f13669c;
                    TextData textData = floatingWindowTextExtraction.f13670d;
                    String str3 = floatingWindowTextExtraction.f13671e;
                    com.samsung.android.app.smartcapture.baseutil.log.Log.m6504d("FloatingWindowTextExtractionCustomView", "initVTHelper() uri=" + uri);
                    floatingWindowTextExtractionCustomView.f17792e = uri;
                    floatingWindowTextExtractionCustomView.f17787V1 = textData;
                    floatingWindowTextExtractionCustomView.m8339a();
                    TextExtraction textExtraction = TextExtractionProvider.with(floatingWindowTextExtractionCustomView.f17788a).getTextExtraction();
                    if (textExtraction != null) {
                        floatingWindowTextExtractionCustomView.f17789b = textExtraction.getTextExtractionDrawHelper(floatingWindowTextExtractionCustomView.f17788a);
                        com.samsung.android.app.smartcapture.baseutil.log.Log.m6504d("FloatingWindowTextExtractionCustomView", "textExtraction = " + textExtraction + ", mTextExtractionDrawHelper = " + floatingWindowTextExtractionCustomView.f17789b);
                        floatingWindowTextExtractionCustomView.f17789b.init(floatingWindowTextExtractionCustomView);
                        floatingWindowTextExtractionCustomView.f17789b.setBitmap(floatingWindowTextExtractionCustomView.f17790c, true);
                        floatingWindowTextExtractionCustomView.f17789b.setBitmapRect(floatingWindowTextExtractionCustomView.f17791d);
                        floatingWindowTextExtractionCustomView.f17789b.setMultiSelectEnabled(false);
                        Bitmap bitmapM6472i = ImageUtils.m6472i(str3);
                        if (bitmapM6472i != null) {
                            BarcodeProviderWrapper barcodeProviderWrapper = BarcodeProviderWrapper.f16970a;
                            Context context2 = floatingWindowTextExtractionCustomView.f17788a;
                            barcodeProviderWrapper.getClass();
                            List<Barcode> listM8048a = BarcodeProviderWrapper.m8048a(context2, bitmapM6472i, 1);
                            bitmapM6472i.recycle();
                            if (listM8048a.isEmpty()) {
                                floatingWindowTextExtractionCustomView.f17789b.setTextData(floatingWindowTextExtractionCustomView.f17787V1);
                            } else {
                                floatingWindowTextExtractionCustomView.f17789b.setTextData(floatingWindowTextExtractionCustomView.f17787V1);
                                floatingWindowTextExtractionCustomView.f17789b.setBarcodeList(listM8048a);
                            }
                        } else {
                            floatingWindowTextExtractionCustomView.f17789b.setTextData(floatingWindowTextExtractionCustomView.f17787V1);
                        }
                    }
                    TextExtractionDrawHelper textExtractionHelper = floatingWindowTextExtractionCustomView.getTextExtractionHelper();
                    floatingWindowTextExtraction.f13668b = textExtractionHelper;
                    if (textExtractionHelper != null) {
                        textExtractionHelper.setDimEnabled(true);
                        textExtractionHelper.setDragAndDropEnabled(false);
                        textExtractionHelper.setMagnifierEnabled(false);
                        textExtractionHelper.startTextSelectionByButton();
                        textExtractionHelper.setOnToolbarMenuClickListener(new TextExtractionDrawHelper.OnToolbarMenuClickListener() { // from class: com.samsung.android.app.smartcapture.pinscreen.controller.text.FloatingWindowTextExtraction$3$1$1
                            @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper.OnToolbarMenuClickListener
                            public final void onExternalAppCalled() {
                                runnableC5137a.run();
                            }
                        });
                        textExtractionHelper.selectAll();
                        floatingWindowTextExtractionCustomView.setContentDescription(textExtractionHelper.getSelectedText());
                    }
                    C3058g c3058g = floatingWindowTextExtraction.f13673g;
                    AbstractC6405j.m14275c(c3058g);
                    TextExtractionHelper textExtractionHelper2 = (TextExtractionHelper) c3058g.f18460b;
                    View view3 = (View) c3058g.f18461c;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) c3058g.f18462d;
                    if (textExtractionHelper2.f13735s && textExtractionHelper2.m6983c(view3, layoutParams)) {
                        int dimensionPixelSize = textExtractionHelper2.f13717a.getResources().getDimensionPixelSize(R.dimen.pin_ui_floating_menu_container_height);
                        int bottom = textExtractionHelper2.f13719c.getThumbFrameView().getBottom();
                        Rect rect = textExtractionHelper2.f13727k;
                        AbstractC6405j.m14275c(rect);
                        layoutParams.bottomMargin = (bottom - rect.top) - dimensionPixelSize;
                        view3.setLayoutParams(layoutParams);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                C5269b.m12734a((ViewOnAttachStateChangeListenerC5271d) this.f346b, (LongSparseArray) this.f347c);
                return;
            case 21:
                ((MultiSelectAreaBarHelper) this.f346b).updatePosition((View) this.f347c);
                return;
            case 22:
                View view4 = (View) this.f346b;
                View view5 = (View) this.f347c;
                OutGlowCapsuleHelper outGlowCapsuleHelper = OutGlowCapsuleHelper.f11277a;
                Context context3 = view4.getContext();
                AbstractC6405j.m14277e(context3, "getContext(...)");
                outGlowCapsuleHelper.getClass();
                int i16 = context3.getResources().getConfiguration().uiMode & 48;
                GuidingLightConfig guidingLightConfigCopy$default = i16 != 16 ? i16 != 32 ? GuidingLightConfig.copy$default(GuidingLightConfig.NUDGE_LIGHT, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134217727, null) : GuidingLightConfig.copy$default(GuidingLightConfig.NUDGE_LIGHT, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134217727, null) : GuidingLightConfig.copy$default(GuidingLightConfig.NUDGE_DARK, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134217727, null);
                guidingLightConfigCopy$default.setShape(GuidingLightConfig.Shape.Circle);
                Context context4 = view4.getContext();
                AbstractC6405j.m14277e(context4, "getContext(...)");
                GuidingLightEffect guidingLightEffect2 = new GuidingLightEffect(context4, view4, guidingLightConfigCopy$default);
                guidingLightEffect2.setCircleRadius(view5.getHeight() * 0.5f);
                guidingLightEffect2.setGlobalLuminance(1.5f);
                guidingLightEffect2.setBoundarySmoothWidth(0.008f);
                guidingLightEffect2.setDefaultTouchInteraction(false);
                guidingLightEffect2.setLightMovement(GuidingLightEffect.Movement.NONE);
                GuidingLightEffect.show$default(guidingLightEffect2, null, 1, null);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.5f, 1.25f);
                valueAnimatorOfFloat.setStartDelay(600L);
                valueAnimatorOfFloat.setDuration(350L);
                valueAnimatorOfFloat.setInterpolator(OutGlowCapsuleHelper.f11282f);
                valueAnimatorOfFloat.addUpdateListener(new C0201m(7, guidingLightEffect2, view5));
                OutGlowCapsuleHelper.f11283g.put(Integer.valueOf(view5.hashCode()), view5);
                OutGlowCapsuleHelper.f11280d.put(Integer.valueOf(view5.hashCode()), valueAnimatorOfFloat);
                OutGlowCapsuleHelper.f11279c.put(valueAnimatorOfFloat, guidingLightEffect2);
                valueAnimatorOfFloat.start();
                return;
            case 23:
                C0120a0 c0120a0 = (C0120a0) this.f346b;
                String string = ((UUID) this.f347c).toString();
                AbstractC6405j.m14277e(string, "toString(...)");
                AbstractC5653g.m13178b(c0120a0, string);
                return;
            case 24:
                WorkDatabase workDatabase = (WorkDatabase) this.f346b;
                C0120a0 c0120a1 = (C0120a0) this.f347c;
                Iterator it4 = ((List) AbstractC10319z.m19575c(workDatabase.mo2143h().f24803a, true, false, new C4010a(14))).iterator();
                while (it4.hasNext()) {
                    AbstractC5653g.m13178b(c0120a1, (String) it4.next());
                }
                c0120a1.f314b.f3424d.getClass();
                workDatabase.mo2138c().m12816b(new C5335d("last_cancel_all_time_ms", Long.valueOf(System.currentTimeMillis())));
                return;
            case 25:
                PreInteractionView.m6153a((PreInteractionView) this.f346b, (List) this.f347c);
                return;
            case 26:
                PreInteractionView preInteractionView = (PreInteractionView) this.f346b;
                EntityData.EntityInfo entityInfo = (EntityData.EntityInfo) this.f347c;
                int i17 = PreInteractionView.f12752v2;
                SALoggingHelper.f11980a.getClass();
                SALoggingHelper.m5969i("Copy");
                String text = entityInfo.getText();
                Object systemService = preInteractionView.getContext().getSystemService("clipboard");
                AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                try {
                    ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(null, text));
                    CapsuleAction capsuleAction = CapsuleAction.COPY;
                    SALoggingHelper.m5962b(capsuleAction);
                    UserInteractionIAManager.Companion companion = UserInteractionIAManager.f12865g;
                    Context context5 = preInteractionView.getContext();
                    AbstractC6405j.m14277e(context5, "getContext(...)");
                    companion.getClass();
                    UserInteractionIAManager userInteractionIAManagerM6210a = UserInteractionIAManager.Companion.m6210a(context5);
                    userInteractionIAManagerM6210a.m6208c("ENTITY");
                    userInteractionIAManagerM6210a.m6209d(capsuleAction.getLoggingDetail());
                    return;
                } catch (Throwable th3) {
                    preInteractionView.f12758a.mo6510b(AbstractC2834b.m8492i("copyEntityText, failed to copy: ", th3.getMessage()), new Object[0]);
                    return;
                }
            case 27:
                PreInteractionView preInteractionView2 = (PreInteractionView) this.f346b;
                BarcodeEntity barcodeEntity = (BarcodeEntity) this.f347c;
                int i18 = PreInteractionView.f12752v2;
                SALoggingHelper.f11980a.getClass();
                SALoggingHelper.m5969i("QR code options");
                if (preInteractionView2.textExtractionViewModel != null) {
                    LockScreenHelper lockScreenHelper = LockScreenHelper.f12442a;
                    Context context6 = preInteractionView2.getContext();
                    AbstractC6405j.m14277e(context6, "getContext(...)");
                    LockScreenHelper.m6095a(lockScreenHelper, context6, new C5676a(preInteractionView2, barcodeEntity));
                    return;
                }
                return;
            case 28:
                ExecutorC5963t executorC5963t = (ExecutorC5963t) this.f346b;
                Runnable runnable2 = (Runnable) this.f347c;
                executorC5963t.getClass();
                try {
                    runnable2.run();
                    return;
                } finally {
                    executorC5963t.m13670a();
                }
            default:
                C6181a c6181a = (C6181a) this.f346b;
                c6181a.f27506f = (InterfaceC5907h) this.f347c;
                AbstractC4012c.m11451c("OhttpClient", "Request body sink ready");
                c6181a.f27504d.countDown();
                try {
                    c6181a.f27505e.get();
                    AbstractC4012c.m11451c("OhttpClient", "Request body sending completed");
                    return;
                } catch (InterruptedException e11) {
                    Thread.currentThread().interrupt();
                    AbstractC4012c.m11452d("OhttpClient", "Request body sending interrupted", e11);
                    C13224i c13224i = c6181a.f27500M;
                    if (c13224i != null) {
                        c13224i.cancel();
                    }
                    return;
                } catch (ExecutionException e12) {
                    AbstractC4012c.m11452d("OhttpClient", "Request body sending execution error: " + e12.getMessage(), e12);
                    C13224i c13224i2 = c6181a.f27500M;
                    if (c13224i2 != null) {
                        c13224i2.cancel();
                    }
                    return;
                } finally {
                    c6181a.m13993s();
                }
        }
    }
}
