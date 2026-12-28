package com.samsung.android.aidrawing.application;

import af.C0244b;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.util.Property;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.samsung.android.aidrawing.base.Component;
import com.samsung.android.aidrawing.base.p054sa.AiDrawingSamsungAnalyticsUtils;
import com.samsung.android.aidrawing.common.AILogRequester;
import com.samsung.android.aidrawing.common.data.PanelDrawingMode;
import com.samsung.android.aidrawing.common.data.PanelState;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate;
import com.samsung.android.aidrawing.common.flow.state.StateFlow;
import com.samsung.android.aidrawing.common.flow.state.StateFlowDelegate;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.rune.AiDrawingRune;
import com.samsung.android.aidrawing.common.state.ModeStateManager;
import com.samsung.android.aidrawing.common.utils.AiDrawingKiller;
import com.samsung.android.aidrawing.common.utils.DeviceUtils;
import com.samsung.android.aidrawing.common.utils.DisplayRefreshRateUtils;
import com.samsung.android.aidrawing.common.utils.DisplayUtils;
import com.samsung.android.aidrawing.common.utils.FoldStateWatcher;
import com.samsung.android.aidrawing.common.utils.TraceUtils;
import com.samsung.android.aidrawing.databinding.ActivityDrawingBinding;
import com.samsung.android.aidrawing.databinding.AiDrawingBodyLayoutBinding;
import com.samsung.android.aidrawing.databinding.AiDrawingBodyLayoutBindingImpl;
import com.samsung.android.aidrawing.databinding.AiDrawingDebugCapsuleLayoutBinding;
import com.samsung.android.aidrawing.debug.DebugCapsuleComponent;
import com.samsung.android.aidrawing.executor.ExecutorComponent;
import com.samsung.android.aidrawing.imageaction.ImageActionComponent;
import com.samsung.android.aidrawing.imagen.ImagenComponent;
import com.samsung.android.aidrawing.saccount.AiDrawingSaActivity;
import com.samsung.android.aidrawing.saccount.AiFeatureController;
import com.samsung.android.aidrawing.saccount.SAccountTokenManager;
import com.samsung.android.aidrawing.saccount.receiver.SASignOutBroadcastReceiver;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsProvider;
import com.samsung.android.aidrawing.view.ImageLocationInfo;
import com.samsung.android.aidrawing.view.SpenNoteDocSizeInfo;
import com.samsung.android.aidrawing.view.ViewComponent;
import com.samsung.android.aidrawing.view.ViewComponent$toolbarStatusCallback$1;
import com.samsung.android.aidrawing.view.adapter.ResultViewPagerAdapter;
import com.samsung.android.aidrawing.view.anim.AiDrawingAnimator;
import com.samsung.android.aidrawing.view.anim.PanelAnimator;
import com.samsung.android.aidrawing.view.body.BodyLayout;
import com.samsung.android.aidrawing.view.body.BodyLayoutAnimDelegate;
import com.samsung.android.aidrawing.view.body.controller.BodyLayoutController;
import com.samsung.android.aidrawing.view.body.viewmodel.BodyLayoutViewModel;
import com.samsung.android.aidrawing.view.indicator.IndicatorDelegate;
import com.samsung.android.aidrawing.view.rootview.RootAnimDelegate;
import com.samsung.android.aidrawing.view.rootview.RootViewController;
import com.samsung.android.aidrawing.view.rootview.RootViewParams;
import com.samsung.android.aidrawing.view.size.PageImageParams;
import com.samsung.android.aidrawing.view.size.PageImageParamsFactory;
import com.samsung.android.aidrawing.view.spen.SPenSdkManager;
import com.samsung.android.aidrawing.view.spen.SpenDrawingView;
import com.samsung.android.aidrawing.view.spen.UndoRedoHelper;
import com.samsung.android.aidrawing.view.spen.data.PenInputMode;
import com.samsung.android.aidrawing.view.util.BlurViewUtil;
import com.samsung.android.aidrawing.view.viewmodel.StylePopupViewModel;
import com.samsung.android.aidrawing.widget.AiDrawingDialog;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.spen.pen.Spen;
import com.samsung.android.view.SemWindowManager;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p008a7.RunnableC0129f;
import p021ay.C0915p1;
import p127eq.C4291c;
import p149ff.ViewOnLayoutChangeListenerC4737a;
import p195hi.C5422b;
import p210i4.AbstractC5631e;
import p210i4.C5632f;
import p228j.AbstractActivityC5956p;
import p228j.C5944j;
import p416r6.AbstractC8907m;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/application/DrawingActivity;", "Lj/p;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DrawingActivity extends AbstractActivityC5956p {

    /* JADX INFO: renamed from: B2 */
    public static final /* synthetic */ int f8378B2 = 0;

    /* JADX INFO: renamed from: A2 */
    public C0915p1 f8379A2;

    /* JADX INFO: renamed from: s2 */
    public final LoggerBase f8380s2;

    /* JADX INFO: renamed from: t2 */
    public ActivityDrawingBinding f8381t2;

    /* JADX INFO: renamed from: u2 */
    public ComponentManager f8382u2;

    /* JADX INFO: renamed from: v2 */
    public SPenSdkManager f8383v2;

    /* JADX INFO: renamed from: w2 */
    public SASignOutBroadcastReceiver f8384w2;

    /* JADX INFO: renamed from: x2 */
    public RectF f8385x2;

    /* JADX INFO: renamed from: y2 */
    public String f8386y2;

    /* JADX INFO: renamed from: z2 */
    public ViewComponent f8387z2;

    public DrawingActivity() {
        Logger.f8663a.getClass();
        this.f8380s2 = Logger.Companion.m4849a("DrawingActivity");
    }

    /* JADX INFO: renamed from: D */
    public final void m4788D(boolean z9) {
        Intent intent = new Intent(this, (Class<?>) AiDrawingSaActivity.class);
        intent.setFlags(880836608);
        intent.putExtra("need_confirm_ai_info_only", z9);
        if (z9) {
            Uri uri = (Uri) getIntent().getParcelableExtra("initialImage", Uri.class);
            intent.putExtra("imageRect", this.f8385x2);
            intent.putExtra("initialImage", uri);
        }
        startActivity(intent);
    }

    @Override // android.app.Activity
    public final void finish() {
        DrawingActivity drawingActivity;
        RootViewController rootViewController;
        TraceUtils.m4901a("aidrawingFinished");
        FlowFactory.f8474a.getClass();
        StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
        this.f8380s2.m4853d(AbstractC0073a.m158j(stateFlowDelegate.f8632Q.f8613x.f21943a.getValue(), "finishAndRemoveTaskIfNeeded() isFolded="), new Object[0]);
        finishAndRemoveTask();
        StateFlow stateFlow = stateFlowDelegate.f8632Q;
        if (((Boolean) stateFlow.f8580A.f21943a.getValue()).booleanValue()) {
            AILogRequester aILogRequester = AILogRequester.f8452a;
            String packageName = getPackageName();
            AbstractC6405j.m14277e(packageName, "getPackageName(...)");
            long jCurrentTimeMillis = System.currentTimeMillis();
            aILogRequester.getClass();
            drawingActivity = this;
            AILogRequester.m4800b(-3, 0L, jCurrentTimeMillis, drawingActivity, packageName, null);
        } else {
            drawingActivity = this;
        }
        ViewComponent viewComponent = drawingActivity.f8387z2;
        if (viewComponent == null || (rootViewController = viewComponent.f9535g) == null) {
            return;
        }
        C0244b c0244b = new C0244b(0);
        RootAnimDelegate rootAnimDelegate = rootViewController.f9762f;
        rootAnimDelegate.getClass();
        PanelAnimator panelAnimator = rootAnimDelegate.f9756c;
        final ActivityDrawingBinding activityDrawingBinding = rootAnimDelegate.f9755b;
        final C4291c c4291c = new C4291c(c0244b);
        panelAnimator.getClass();
        PathInterpolator pathInterpolator = new PathInterpolator(0.17f, 0.17f, 0.4f, 1.0f);
        View view = activityDrawingBinding.f25716e;
        AbstractC6405j.m14277e(view, "getRoot(...)");
        Property SCALE_X = View.SCALE_X;
        AbstractC6405j.m14277e(SCALE_X, "SCALE_X");
        ObjectAnimator objectAnimatorM5054e = AiDrawingAnimator.m5054e(view, SCALE_X, 1.0f, 0.95f, pathInterpolator, panelAnimator.f9616f);
        Property SCALE_Y = View.SCALE_Y;
        AbstractC6405j.m14277e(SCALE_Y, "SCALE_Y");
        ObjectAnimator objectAnimatorM5054e2 = AiDrawingAnimator.m5054e(view, SCALE_Y, 1.0f, 0.95f, pathInterpolator, panelAnimator.f9616f);
        ObjectAnimator objectAnimatorM5051b = AiDrawingAnimator.m5051b(panelAnimator, view, 1.0f, 0.0f, 0, pathInterpolator, (long) (panelAnimator.f9616f * panelAnimator.f9619i));
        DrawingActivity drawingActivity2 = panelAnimator.f9614d;
        ConstraintLayout mainLayoutBg = activityDrawingBinding.f8758j2;
        AbstractC6405j.m14277e(mainLayoutBg, "mainLayoutBg");
        ValueAnimator valueAnimatorM5052c = AiDrawingAnimator.m5052c(drawingActivity2, mainLayoutBg, 250 - ((Number) stateFlow.f8581B.f21943a.getValue()).intValue(), 0, panelAnimator.f9616f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorM5054e, objectAnimatorM5054e2, objectAnimatorM5051b, valueAnimatorM5052c);
        animatorSet.addListener(new Animator.AnimatorListener(c4291c, activityDrawingBinding) { // from class: com.samsung.android.aidrawing.view.anim.PanelAnimator$startRootDisappearAnimation$lambda$0$$inlined$doOnEnd$1

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ActivityDrawingBinding f9630a;

            {
                this.f9630a = activityDrawingBinding;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                new BlurViewUtil();
                ActivityDrawingBinding activityDrawingBinding2 = this.f9630a;
                ConstraintLayout mainLayoutBg2 = activityDrawingBinding2.f8758j2;
                AbstractC6405j.m14277e(mainLayoutBg2, "mainLayoutBg");
                BlurViewUtil.m5166a(mainLayoutBg2);
                activityDrawingBinding2.f25716e.setVisibility(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
        animatorSet.start();
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onBackPressed() {
        AiDrawingDialog.f9872h.getClass();
        AiDrawingDialog.m5171b(2L, this, AiDrawingDialog.Companion.m5175a());
    }

    @Override // p228j.AbstractActivityC5956p, p039c.AbstractActivityC1250l, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        AbstractC6405j.m14278f(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        DisplayUtils displayUtils = DisplayUtils.f8715a;
        String string = getResources().getConfiguration().toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        displayUtils.getClass();
        DisplayUtils.m4897i(string);
        FlowFactory.f8474a.getClass();
        StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
        if (((Boolean) stateFlowDelegate.f8632Q.f8615z.f21943a.getValue()).booleanValue() != newConfig.isNightModeActive()) {
            stateFlowDelegate.f8631P.m4818H(newConfig.isNightModeActive());
            SharedFlowDelegate sharedFlowDelegate = FlowFactory.f8476c;
            sharedFlowDelegate.f8552d.m4809a(FlowEvent.InitSpenDoc.f8497a, "");
            AiDrawingDialog.f9872h.getClass();
            AiDrawingDialog aiDrawingDialogM5175a = AiDrawingDialog.Companion.m5175a();
            AlertDialog alertDialog = aiDrawingDialogM5175a.f9875b;
            if (alertDialog != null) {
                alertDialog.dismiss();
                AiDrawingDialog.m5171b(aiDrawingDialogM5175a.f9880g, this, aiDrawingDialogM5175a);
            }
            sharedFlowDelegate.f8552d.m4809a(FlowEvent.RestoreRootView.f8506a, "");
            return;
        }
        ViewComponent viewComponent = this.f8387z2;
        if (viewComponent != null) {
            RootViewController rootViewController = viewComponent.f9535g;
            rootViewController.m5101c();
            BodyLayoutController bodyLayoutController = rootViewController.f9766j;
            bodyLayoutController.getClass();
            BodyLayout bodyLayout = bodyLayoutController.f9693e;
            bodyLayout.getClass();
            PageImageParamsFactory pageImageParamsFactory = PageImageParamsFactory.f9791a;
            Context context = bodyLayout.getContext();
            AbstractC6405j.m14277e(context, "getContext(...)");
            pageImageParamsFactory.getClass();
            PageImageParams pageImageParamsM5121a = PageImageParamsFactory.m5121a(context);
            bodyLayout.f9665r2 = pageImageParamsM5121a;
            bodyLayout.f9668u2 = pageImageParamsM5121a.mo5112a();
            bodyLayout.m5064f();
            bodyLayoutController.m5075b();
            bodyLayout.m5064f();
            bodyLayout.getBinding().f8779t2.addOnLayoutChangeListener(bodyLayout.f9669v2);
            RecyclerView.Adapter adapter = bodyLayout.getBinding().f8779t2.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
            IndicatorDelegate indicatorDelegate = bodyLayout.f9667t2;
            if (indicatorDelegate == null) {
                AbstractC6405j.m14283k("indicatorDelegate");
                throw null;
            }
            indicatorDelegate.m5092a();
            rootViewController.m5106h();
        }
        ModeStateManager.f8683a.getClass();
        if (ModeStateManager.m4863c() && ModeStateManager.m4861a()) {
            FlowFactory.f8476c.f8552d.m4809a(FlowEvent.UpdateDrawableArea.f8538a, "");
        }
        SharedFlowDelegate sharedFlowDelegate2 = FlowFactory.f8476c;
        sharedFlowDelegate2.f8552d.m4809a(FlowEvent.UpdateToolbarItem.f8545a, "");
        sharedFlowDelegate2.f8552d.m4809a(FlowEvent.UpdateFooterLocationRect.f8539a, "");
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        AiDrawingAppInfo.f8368a.m4787b(this);
        Intent intent = getIntent();
        String event = intent != null ? intent.getStringExtra("drawingMode") : null;
        Intent intent2 = getIntent();
        boolean booleanExtra = intent2 != null ? intent2.getBooleanExtra("forceReset", false) : false;
        Intent intent3 = getIntent();
        String stringExtra = intent3 != null ? intent3.getStringExtra("ftu_status") : null;
        this.f8386y2 = stringExtra;
        AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
        AiDrawingSamsungAnalyticsUtils.m4798h(stringExtra);
        Intent intent4 = getIntent();
        this.f8385x2 = intent4 != null ? (RectF) intent4.getParcelableExtra("imageRect", RectF.class) : null;
        this.f8380s2.m4853d(AbstractC2834b.m8492i("onCreate() - DrawingMode=", event), new Object[0]);
        FlowFactory.f8474a.getClass();
        StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
        if (!AbstractC6405j.m14274b(event, stateFlowDelegate.f8632Q.f8585F.f21943a.getValue()) || booleanExtra) {
            stateFlowDelegate.f8633a.m4853d("stateFlowDelegate init()", new Object[0]);
            StateFlowDelegate.Emitter emitter = stateFlowDelegate.f8631P;
            emitter.m4819I();
            emitter.m4812B(null);
            Bitmap bitmap = (Bitmap) stateFlowDelegate.f8632Q.f8593d.f21943a.getValue();
            if (bitmap != null) {
                emitter.m4815E(bitmap);
            } else {
                emitter.m4815E(null);
            }
            emitter.m4837r(null);
            C7339v c7339v = C7339v.f30921a;
            emitter.m4813C(c7339v);
            emitter.m4841v(null);
            StateFlowDelegate stateFlowDelegate2 = StateFlowDelegate.this;
            stateFlowDelegate2.f8633a.m4853d("emitOriginRevealImageState", new Object[0]);
            stateFlowDelegate2.f8641i.mo4803e(null);
            emitter.m4822c(0);
            emitter.m4823d(0);
            emitter.m4827h("");
            emitter.m4811A(c7339v);
            emitter.m4844y(null);
            emitter.m4845z(null);
            emitter.m4843x(null);
            emitter.m4842w(null);
            emitter.m4828i(false);
            emitter.m4832m();
            emitter.m4814D(new ImageLocationInfo(0.0f, 0.0f, 0, 0));
            emitter.m4830k(false);
            emitter.m4821b(PenInputMode.NONE);
            emitter.m4825f(-1);
            emitter.m4840u(new SpenNoteDocSizeInfo(0, 0));
            StateFlowDelegate stateFlowDelegate3 = StateFlowDelegate.this;
            stateFlowDelegate3.f8633a.m4853d("emit currentSpenDrawingViewIdentity = ".concat(""), new Object[0]);
            stateFlowDelegate3.f8656x.mo4803e("");
            emitter.m4833n(0);
            emitter.m4824e(PanelState.CREATED);
            emitter.m4835p(false);
            emitter.m4834o(14);
            emitter.m4818H(false);
            emitter.m4836q(false);
            emitter.m4817G(0);
            emitter.m4829j(new Rect());
            emitter.m4831l(false);
            emitter.m4820a(null);
            emitter.m4838s(false);
            emitter.m4826g(false);
            emitter.m4816F("");
            emitter.m4839t("");
            PanelDrawingMode.f8464a.getClass();
            if (AbstractC6405j.m14274b(event, PanelDrawingMode.f8467d) || AbstractC6405j.m14274b(event, PanelDrawingMode.f8466c)) {
                StateFlowDelegate.Emitter emitter2 = stateFlowDelegate.f8631P;
                emitter2.getClass();
                AbstractC6405j.m14278f(event, "event");
                StateFlowDelegate stateFlowDelegate4 = StateFlowDelegate.this;
                stateFlowDelegate4.f8633a.m4853d("emit PanelDrawingMode = ".concat(event), new Object[0]);
                stateFlowDelegate4.f8625J.mo4803e(event);
            }
        }
        SASignOutBroadcastReceiver sASignOutBroadcastReceiver = new SASignOutBroadcastReceiver();
        getApplicationContext().registerReceiver(sASignOutBroadcastReceiver, sASignOutBroadcastReceiver.f9413b, null, null, 2);
        this.f8384w2 = sASignOutBroadcastReceiver;
        SAccountTokenManager sAccountTokenManager = SAccountTokenManager.f9392a;
        sAccountTokenManager.getClass();
        int i11 = 1;
        SAccountTokenManager.f9399h = true;
        AlertDialog alertDialog = SAccountTokenManager.f9408q;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        SAccountTokenManager.m5013s();
        AiDrawingRune.f8676a.getClass();
        if (!AiDrawingRune.f8677b) {
            super.finish();
            return;
        }
        TraceUtils.m4901a("aidrawingOnCreate");
        this.f8380s2.m4853d("onCreateInterval()", new Object[0]);
        DisplayUtils displayUtils = DisplayUtils.f8715a;
        String string = getResources().getConfiguration().toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        displayUtils.getClass();
        DisplayUtils.m4897i(string);
        boolean z9 = DisplayUtils.m4889a(this) == 0;
        sAccountTokenManager.m5017q(this);
        SPenSdkManager sPenSdkManager = new SPenSdkManager();
        Context applicationContext = getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        try {
            if (sPenSdkManager.f9818b == null) {
                sPenSdkManager.f9818b = new Spen();
            }
            Spen spen = sPenSdkManager.f9818b;
            if (spen != null) {
                spen.initialize(applicationContext, 1);
            }
        } catch (Exception e2) {
            sPenSdkManager.f9817a.m4851b(e2, "initSPenSDK: Exception occurred.", new Object[0]);
        }
        this.f8383v2 = sPenSdkManager;
        FlowFactory.f8474a.getClass();
        StateFlowDelegate stateFlowDelegate5 = FlowFactory.f8475b;
        stateFlowDelegate5.f8631P.m4838s(z9);
        LayoutInflater layoutInflater = getLayoutInflater();
        int i12 = ActivityDrawingBinding.f8756m2;
        ActivityDrawingBinding activityDrawingBinding = (ActivityDrawingBinding) AbstractC5631e.m13150c(layoutInflater, R.layout.activity_drawing, null, false);
        AbstractC6405j.m14277e(activityDrawingBinding, "inflate(...)");
        this.f8381t2 = activityDrawingBinding;
        if (this.f8387z2 == null) {
            this.f8387z2 = new ViewComponent(this, activityDrawingBinding);
        }
        ViewComponent viewComponent = this.f8387z2;
        int i13 = 6;
        int i14 = 2;
        if (viewComponent != null) {
            RootViewController rootViewController = viewComponent.f9535g;
            RootViewParams rootViewParams = rootViewController.f9761e;
            if (rootViewParams.f9772b != null && rootViewParams.f9771a != null) {
                ActivityDrawingBinding activityDrawingBinding2 = rootViewController.f9758b;
                rootViewController.f9759c.m4853d("setInitialImage", new Object[0]);
                RootViewParams rootViewParams2 = rootViewController.f9761e;
                Bitmap bitmap2 = rootViewParams2.f9771a;
                if (bitmap2 != null) {
                    stateFlowDelegate5.f8631P.m4812B(bitmap2);
                    activityDrawingBinding2.f8760l2.setImage(bitmap2);
                    activityDrawingBinding2.f8757i2.f8880b.setImageBitmap(bitmap2);
                } else {
                    stateFlowDelegate5.f8631P.m4812B(null);
                    activityDrawingBinding2.f8760l2.setImage(null);
                    activityDrawingBinding2.f8757i2.f8880b.setImageBitmap(null);
                }
                RectF rectF = rootViewParams2.f9772b;
                if (rectF != null) {
                    ImageView imageView = activityDrawingBinding2.f8757i2.f8880b;
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    layoutParams.width = (int) rectF.width();
                    layoutParams.height = (int) rectF.height();
                    imageView.requestLayout();
                }
            }
            BodyLayoutController bodyLayoutController = rootViewController.f9766j;
            bodyLayoutController.f9690b.mo4926q(bodyLayoutController.f9694f);
            SpenDrawingView spenDrawingView = bodyLayoutController.f9690b.f8783x2;
            spenDrawingView.f9820a.m4853d(AbstractC2834b.m8492i("initSpenPreference currentViewIdentity=", spenDrawingView.getIdentity()), new Object[0]);
            StateFlowDelegate.Emitter emitter3 = stateFlowDelegate5.f8631P;
            String event2 = spenDrawingView.getIdentity();
            emitter3.getClass();
            AbstractC6405j.m14278f(event2, "event");
            StateFlowDelegate stateFlowDelegate6 = StateFlowDelegate.this;
            stateFlowDelegate6.f8633a.m4853d("emit currentSpenDrawingViewIdentity = ".concat(event2), new Object[0]);
            stateFlowDelegate6.f8656x.mo4803e(event2);
            spenDrawingView.setBackgroundColor(0);
            spenDrawingView.setHapticSoundEnabled(false);
            spenDrawingView.m5140j(true);
            spenDrawingView.setToolTypeAction(1, 2);
            spenDrawingView.setToolTypeAction(2, 2);
            spenDrawingView.setToolTypeAction(6, 8);
            spenDrawingView.setToolTypeAction(4, 8);
            spenDrawingView.setToolTipEnabled(false);
            spenDrawingView.setScrollable(false);
            spenDrawingView.setZoomable(false);
            spenDrawingView.setFrontBufferRenderingEnabled(false);
            spenDrawingView.setInputMethodServiceInkWindowMode(false);
            spenDrawingView.setPredictionEnabled(false);
            spenDrawingView.setHapticSoundEnabled(true);
            bodyLayoutController.f9699k = new UndoRedoHelper();
            bodyLayoutController.f9693e.setBodyBinding(bodyLayoutController.f9690b);
            BodyLayout bodyLayout = bodyLayoutController.f9693e;
            BodyLayoutViewModel bodyLayoutViewModel = bodyLayoutController.f9694f;
            Context applicationContext2 = bodyLayoutController.f9689a.getApplicationContext();
            AbstractC6405j.m14277e(applicationContext2, "getApplicationContext(...)");
            StylePopupViewModel stylePopupViewModel = new StylePopupViewModel(applicationContext2);
            bodyLayout.getClass();
            AbstractC6405j.m14278f(bodyLayoutViewModel, "bodyLayoutViewModel");
            bodyLayout.getBinding().mo4926q(bodyLayoutViewModel);
            AiDrawingBodyLayoutBindingImpl aiDrawingBodyLayoutBindingImpl = (AiDrawingBodyLayoutBindingImpl) bodyLayout.getBinding();
            aiDrawingBodyLayoutBindingImpl.f8767E2 = stylePopupViewModel;
            synchronized (aiDrawingBodyLayoutBindingImpl) {
                aiDrawingBodyLayoutBindingImpl.f8815h3 |= 2;
            }
            aiDrawingBodyLayoutBindingImpl.m13147c(4);
            aiDrawingBodyLayoutBindingImpl.m13166n();
            final BodyLayout bodyLayout2 = bodyLayoutController.f9693e;
            bodyLayout2.m5064f();
            ((ArrayList) bodyLayout2.getBinding().f8779t2.f3396c.f37088b).add(new AbstractC8907m() { // from class: com.samsung.android.aidrawing.view.body.BodyLayout$setOnPageChangeCallback$1
                @Override // p416r6.AbstractC8907m
                /* JADX INFO: renamed from: a */
                public final void mo5072a(int i15) {
                    if (i15 == 0) {
                        FlowFactory.f8474a.getClass();
                        if (((Number) FlowFactory.f8475b.f8632Q.f8598i.f21943a.getValue()).intValue() == 0) {
                            BodyLayout bodyLayout3 = bodyLayout2;
                            bodyLayout3.getBinding().f8783x2.setVisibility(bodyLayout3.getDrawingViewVisibility());
                        }
                    }
                }

                @Override // p416r6.AbstractC8907m
                /* JADX INFO: renamed from: c */
                public final void mo5073c(int i15) throws Throwable {
                    C5632f c5632f;
                    BodyLayout bodyLayout3 = bodyLayout2;
                    RecyclerView.Adapter adapter = bodyLayout3.getBinding().f8779t2.getAdapter();
                    AbstractC6405j.m14276d(adapter, "null cannot be cast to non-null type com.samsung.android.aidrawing.view.adapter.ResultViewPagerAdapter");
                    if (!((ResultViewPagerAdapter) adapter).f9551a.isEmpty()) {
                        RecyclerView.Adapter adapter2 = bodyLayout3.getBinding().f8779t2.getAdapter();
                        AbstractC6405j.m14276d(adapter2, "null cannot be cast to non-null type com.samsung.android.aidrawing.view.adapter.ResultViewPagerAdapter");
                        Bitmap bitmap3 = (Bitmap) ((ResultViewPagerAdapter) adapter2).f9551a.get(i15);
                        if (bitmap3 != null) {
                            FlowFactory.f8474a.getClass();
                            FlowFactory.f8475b.f8631P.m4815E(bitmap3);
                        } else if (i15 == 0) {
                            FlowFactory.f8474a.getClass();
                            StateFlowDelegate stateFlowDelegate7 = FlowFactory.f8475b;
                            stateFlowDelegate7.f8631P.m4815E((Bitmap) stateFlowDelegate7.f8632Q.f8593d.f21943a.getValue());
                        }
                    }
                    StylePopupViewModel stylePopupViewModel2 = bodyLayout3.getBinding().f8767E2;
                    if (stylePopupViewModel2 != null && (c5632f = stylePopupViewModel2.f9871c) != null) {
                        c5632f.m13151d(i15);
                    }
                    FlowFactory.f8474a.getClass();
                    StateFlowDelegate stateFlowDelegate8 = FlowFactory.f8475b;
                    int iIntValue = ((Number) stateFlowDelegate8.f8632Q.f8598i.f21943a.getValue()).intValue();
                    stateFlowDelegate8.f8631P.m4823d(i15);
                    if (i15 == 0) {
                        if (iIntValue == 1) {
                            bodyLayout3.getBinding().f8783x2.setVisibility(bodyLayout3.getDrawingViewVisibility());
                        }
                        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.ShowToolbarPenButtons.f8531a, "");
                    } else {
                        bodyLayout3.getBinding().f8783x2.setVisibility(4);
                        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.HideToolbarButtons.f8495a, "");
                    }
                    bodyLayout3.m5068j();
                }
            });
            bodyLayout2.m5065g();
            bodyLayout2.getBinding().f8772m2.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC4737a(bodyLayout2, i11));
            DisplayRefreshRateUtils displayRefreshRateUtils = DisplayRefreshRateUtils.f8713a;
            Display display = bodyLayoutController.f9689a.getDisplay();
            float refreshRate = display != null ? display.getRefreshRate() : 0.0f;
            displayRefreshRateUtils.getClass();
            DisplayRefreshRateUtils.f8714b = refreshRate;
            BodyLayoutAnimDelegate bodyLayoutAnimDelegate = bodyLayoutController.f9698j;
            LinearLayout linearLayout = bodyLayoutAnimDelegate.f9680e.f8775p2;
            linearLayout.post(new RunnableC0129f(17, bodyLayoutAnimDelegate, linearLayout));
            rootViewController.f9758b.f8760l2.getBinding().f8889j2.f8768i2.addOnLayoutChangeListener(rootViewController.f9767k);
            viewComponent.f9535g.m5101c();
            RootViewController rootViewController2 = viewComponent.f9535g;
            ViewComponent$toolbarStatusCallback$1 toolbarStatusCallback = viewComponent.f9537i;
            rootViewController2.getClass();
            AbstractC6405j.m14278f(toolbarStatusCallback, "toolbarStatusCallback");
            BodyLayoutController bodyLayoutController2 = rootViewController2.f9766j;
            bodyLayoutController2.getClass();
            UndoRedoHelper undoRedoHelper = bodyLayoutController2.f9699k;
            if (undoRedoHelper != null) {
                undoRedoHelper.f9831d = toolbarStatusCallback;
            }
        }
        ActivityDrawingBinding activityDrawingBinding3 = this.f8381t2;
        if (activityDrawingBinding3 == null) {
            AbstractC6405j.m14283k("binding");
            throw null;
        }
        ComponentManager componentManager = new ComponentManager(this, activityDrawingBinding3);
        ArrayList arrayList = componentManager.f8373a;
        if (componentManager.f8374b == null) {
            AiDrawingBodyLayoutBinding bodyLayout3 = activityDrawingBinding3.f8760l2.getBinding().f8889j2;
            AbstractC6405j.m14277e(bodyLayout3, "bodyLayout");
            ImagenComponent imagenComponent = new ImagenComponent(this, bodyLayout3);
            arrayList.add(imagenComponent);
            componentManager.f8374b = imagenComponent;
        }
        if (componentManager.f8375c == null) {
            ExecutorComponent executorComponent = new ExecutorComponent(this);
            arrayList.add(executorComponent);
            componentManager.f8375c = executorComponent;
        }
        if (componentManager.f8376d == null) {
            AiDrawingBodyLayoutBinding bodyLayout4 = activityDrawingBinding3.f8760l2.getBinding().f8889j2;
            AbstractC6405j.m14277e(bodyLayout4, "bodyLayout");
            ImageActionComponent imageActionComponent = new ImageActionComponent(this, bodyLayout4);
            arrayList.add(imageActionComponent);
            componentManager.f8376d = imageActionComponent;
        }
        AiDrawingKiller.f8685a.getClass();
        AiDrawingKiller.m4867a();
        if (componentManager.f8377e == null) {
            AiDrawingDebugCapsuleLayoutBinding debugCapsule = activityDrawingBinding3.f8760l2.getBinding().f8890k2;
            AbstractC6405j.m14277e(debugCapsule, "debugCapsule");
            DebugCapsuleComponent debugCapsuleComponent = new DebugCapsuleComponent(this, debugCapsule);
            arrayList.add(debugCapsuleComponent);
            componentManager.f8377e = debugCapsuleComponent;
        }
        this.f8382u2 = componentManager;
        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.InitComponents.f8496a, "onCreate");
        this.f8379A2 = CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6492d(new DrawingActivity$startEventCollector$1(this, null)), null, new C5422b(i13, this), 7);
        ActivityDrawingBinding activityDrawingBinding4 = this.f8381t2;
        if (activityDrawingBinding4 == null) {
            AbstractC6405j.m14283k("binding");
            throw null;
        }
        setContentView(activityDrawingBinding4.f25716e);
        stateFlowDelegate5.f8631P.m4818H(getApplicationContext().getResources().getConfiguration().isNightModeActive());
        FoldStateWatcher.f8722a.getClass();
        FoldStateWatcher.m4898a();
        TraceUtils.m4902b("aidrawingOnCreate");
        getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, new C5944j(i14, this));
    }

    @Override // p228j.AbstractActivityC5956p, androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onDestroy() {
        this.f8380s2.m4853d("onDestroy", new Object[0]);
        AiDrawingDialog.f9872h.getClass();
        AlertDialog alertDialog = AiDrawingDialog.Companion.m5175a().f9875b;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        AlertDialog alertDialog2 = AiDrawingDialog.Companion.m5175a().f9876c;
        if (alertDialog2 != null) {
            alertDialog2.dismiss();
        }
        AlertDialog alertDialog3 = AiDrawingDialog.Companion.m5175a().f9877d;
        if (alertDialog3 != null) {
            alertDialog3.dismiss();
        }
        AiDrawingDialog aiDrawingDialogM5175a = AiDrawingDialog.Companion.m5175a();
        AlertDialog alertDialog4 = aiDrawingDialogM5175a.f9879f;
        if (alertDialog4 != null) {
            alertDialog4.dismiss();
        }
        aiDrawingDialogM5175a.f9879f = null;
        ComponentManager componentManager = this.f8382u2;
        if (componentManager != null) {
            Iterator it = componentManager.f8373a.iterator();
            while (it.hasNext()) {
                ((Component) it.next()).mo4789a();
            }
            componentManager.f8374b = null;
            componentManager.f8375c = null;
            componentManager.f8376d = null;
            componentManager.f8377e = null;
        }
        ViewComponent viewComponent = this.f8387z2;
        if (viewComponent != null) {
            viewComponent.mo4789a();
        }
        SPenSdkManager sPenSdkManager = this.f8383v2;
        if (sPenSdkManager != null) {
            Spen.INSTANCE.trimCache(this, 5);
            sPenSdkManager.f9818b = null;
        }
        C0915p1 c0915p1 = this.f8379A2;
        if (c0915p1 != null) {
            c0915p1.mo2419e(null);
        }
        this.f8379A2 = null;
        getApplicationContext().unregisterReceiver(this.f8384w2);
        TraceUtils.m4902b("aidrawingFinished");
        super.onDestroy();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00a9  */
    @Override // androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onResume() {
        super.onResume();
        DisplayUtils displayUtils = DisplayUtils.f8715a;
        String string = getResources().getConfiguration().toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        displayUtils.getClass();
        DisplayUtils.m4897i(string);
        SAccountTokenManager.f9392a.getClass();
        int iIntValue = 1;
        if (SAccountTokenManager.m5006j(this)) {
            AiFeatureController aiFeatureController = AiFeatureController.f9390a;
            Context applicationContext = getApplicationContext();
            AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
            aiFeatureController.getClass();
            if (AiFeatureController.m4995c(applicationContext)) {
                if (!new AiDrawingSettingsProvider(this).m5035a() && !AiFeatureController.m4996d(this)) {
                    Intent intent = new Intent().setPackage("com.samsung.android.app.smartcapture");
                    AbstractC6405j.m14277e(intent, "setPackage(...)");
                    intent.addCategory("android.intent.category.DEFAULT");
                    intent.setAction("com.samsung.android.drawing.START_FTU_DIALOG");
                    intent.setFlags(268468224);
                    intent.putExtra("ftu_status", this.f8386y2);
                    intent.putExtra("launchDrawingPanel", true);
                    startActivity(intent);
                }
                DeviceUtils.f8709a.getClass();
                if (DeviceUtils.f8712d == 113 || !SemWindowManager.getInstance().isFolded()) {
                    FlowFactory.f8474a.getClass();
                    iIntValue = ((Number) FlowFactory.f8475b.f8632Q.f8614y.f21943a.getValue()).intValue();
                }
                setRequestedOrientation(iIntValue);
            }
            this.f8380s2.m4853d("Samsung account is logged in but ai info is not confirmed.", new Object[0]);
            m4788D(true);
        } else {
            m4788D(false);
        }
        finish();
        DeviceUtils.f8709a.getClass();
        if (DeviceUtils.f8712d == 113) {
            FlowFactory.f8474a.getClass();
            iIntValue = ((Number) FlowFactory.f8475b.f8632Q.f8614y.f21943a.getValue()).intValue();
        } else {
            FlowFactory.f8474a.getClass();
            iIntValue = ((Number) FlowFactory.f8475b.f8632Q.f8614y.f21943a.getValue()).intValue();
        }
        setRequestedOrientation(iIntValue);
    }

    @Override // p228j.AbstractActivityC5956p, androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onStop() {
        RootViewController rootViewController;
        ViewComponent viewComponent = this.f8387z2;
        if (viewComponent != null && (rootViewController = viewComponent.f9535g) != null) {
            int rotation = rootViewController.f9757a.getWindowManager().getDefaultDisplay().getRotation();
            int i11 = 1;
            if (rotation != 0) {
                if (rotation == 1) {
                    i11 = 0;
                } else if (rotation == 2) {
                    i11 = 9;
                } else if (rotation == 3) {
                    i11 = 8;
                }
            }
            FlowFactory.f8474a.getClass();
            FlowFactory.f8475b.f8631P.m4834o(i11);
        }
        FlowFactory.f8474a.getClass();
        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.SaveUndoRedoHistory.f8511a, "");
        super.onStop();
    }
}
