package com.samsung.android.app.smartcapture.aiassist.controller;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.ComponentCaller;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.media.SoundPool;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.util.Pair;
import android.view.Display;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.fragment.app.C0421a1;
import androidx.lifecycle.AbstractC0522b1;
import androidx.lifecycle.AbstractC0568v0;
import androidx.lifecycle.C0531e1;
import androidx.lifecycle.EnumC0555p;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.bixby.BixbyResponseServiceManager;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualActionController;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleType;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleView;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.button.TranslateButtonClickListener;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.AddToMyCollectionFtuTooltip;
import com.samsung.android.app.smartcapture.aiassist.controller.display.DisplayStateManager;
import com.samsung.android.app.smartcapture.aiassist.controller.display.DisplayStateManager$displayListener$1;
import com.samsung.android.app.smartcapture.aiassist.controller.event.CrossDisplayDragDetector;
import com.samsung.android.app.smartcapture.aiassist.controller.event.DeferredActionDownHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.event.PendingTouchHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.firsttimeuse.FirstTimeUsageActivityByEdgeHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.firsttimeuse.FirstToUsageActivityToUsePalmSwipeHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.GestureState;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.GestureStateManager;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.LongPressGestureHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.SelectGestureHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.TouchGestureScrollHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.launchsound.AiSelectLaunchSound;
import com.samsung.android.app.smartcapture.aiassist.controller.launchsound.NormalModeStrategy;
import com.samsung.android.app.smartcapture.aiassist.controller.launchsound.SilentModeStrategy;
import com.samsung.android.app.smartcapture.aiassist.controller.launchsound.SoundStrategy;
import com.samsung.android.app.smartcapture.aiassist.controller.launchsound.SoundStrategyFactory;
import com.samsung.android.app.smartcapture.aiassist.controller.launchsound.VibrateModeStrategy;
import com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.LaunchValidator;
import com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.LaunchValidatorParams;
import com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.handler.AccountValidationHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.handler.DeviceLockedValidationHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.handler.EdmRestrictionValidationHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.handler.FlipModelFoldedValidationHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.handler.IncomingCallStateValidationHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.handler.MdmRestrictionValidationHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.handler.NotIntendedOperationValidationHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveGestureRouter;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollCallback;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow$attach$view$1;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.ScreenStabilizer;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.ScrollInjector;
import com.samsung.android.app.smartcapture.aiassist.controller.objectcapture.ObjectCaptureDataManager;
import com.samsung.android.app.smartcapture.aiassist.controller.screenentity.ScreenEntityProcessor;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.LongPressStrategyFactory;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.ObjectLongPressProcessor;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.SelectionHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.SelectionUtils;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.TextLongPressProcessor;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryRectController;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropHandlerViewController;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropHandlerViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.SelectionMethod;
import com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateObserver;
import com.samsung.android.app.smartcapture.aiassist.controller.state.GuideViewUiState;
import com.samsung.android.app.smartcapture.aiassist.controller.state.WebDataState;
import com.samsung.android.app.smartcapture.aiassist.controller.state.WindowState;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewController;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.util.InitializeUtils;
import com.samsung.android.app.smartcapture.aiassist.controller.window.AiSelectWindowManager;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectMainLayoutBinding;
import com.samsung.android.app.smartcapture.aiassist.logging.AiCraftLoggingManager;
import com.samsung.android.app.smartcapture.aiassist.logging.DelayedSALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.logging.SALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.aiassist.p061vi.AiSelectAnimator;
import com.samsung.android.app.smartcapture.aiassist.p061vi.TouchTracker;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.BackgroundRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.ProcessingRenderer;
import com.samsung.android.app.smartcapture.aiassist.receiver.LangPackDownloadReceiver;
import com.samsung.android.app.smartcapture.aiassist.receiver.SmartSelectCloseReceiver;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindContextualCapsuleListener;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindLayout;
import com.samsung.android.app.smartcapture.aiassist.setting.FirstTimeUseAiSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.setting.FirstTimeUseAiSelectByPalmSwipeActivity;
import com.samsung.android.app.smartcapture.aiassist.translate.TranslationOnboardingHelper;
import com.samsung.android.app.smartcapture.aiassist.translate.TranslationOnboardingHost;
import com.samsung.android.app.smartcapture.aiassist.util.BroadcastReceiverUtil;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import com.samsung.android.app.smartcapture.aiassist.util.InvisibleWatermarkEmbedder;
import com.samsung.android.app.smartcapture.aiassist.util.PreferenceUtil;
import com.samsung.android.app.smartcapture.aiassist.util.TouchEventUtils;
import com.samsung.android.app.smartcapture.aiassist.view.GuideTextView;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayView;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.ExternalSearchButtonLayout;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.TextButtonLayout;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.ContextualIAManager;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.IntelligentAnalyticsHelperWrapper;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.IntelligentAnalyticsManager;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.ScreenAiEngineIAManager;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.UserInteractionIAManager;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.device.ExternalEventDetector;
import com.samsung.android.app.smartcapture.baseutil.device.TentStateManager;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.jobs.CancellableJobsUtils;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.baseutil.setting.ScreenshotCaptureSound;
import com.samsung.android.app.smartcapture.baseutil.textextraction.TextExtractionDrawHelperWrapper;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.app.smartcapture.baseutil.view.ExcludingScreenCapture;
import com.samsung.android.app.smartcapture.baseutil.view.StatusBarUtils;
import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.livetranslation.text.RunnableC2794a;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.p064ia.support.IaLog;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sdk.scs.p071ai.asr.tasks.C2962a;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.samsung.android.vexfwk.sdk.watermark.VexFwkInvisibleWatermark;
import com.sec.spac.core.data.local.p075db.dao.C3341b0;
import fj.RunnableC4750h;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6417v;
import lu.C6866o;
import mh.RunnableC7272e;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p010a9.C0179d;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0915p1;
import p081d2.RunnableC3786q;
import p083d4.C3899n1;
import p144fa.C4702i;
import p191hb.C5374f;
import p228j.C5944j;
import p234j5.C6099a;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p257k3.AbstractC6317a;
import p261kb.RunnableC6343c;
import p405qu.C8703g;
import p426rm.C8956d;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10315y5;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import p526wg.C11449a;
import p526wg.C11450b;
import p526wg.C11452d;
import p526wg.C11455g;
import p526wg.RunnableC11451c;
import p566xx.AbstractC12165o;
import p574y4.C12266a;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001\bB\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/AiAssistSmartSelectActivity;", "Landroidx/fragment/app/l0;", "", "Lcom/samsung/android/app/smartcapture/baseutil/device/ExternalEventDetector$EventListener;", "Lcom/samsung/android/app/smartcapture/aiassist/rewind/RewindContextualCapsuleListener;", "Lcom/samsung/android/app/smartcapture/aiassist/translate/TranslationOnboardingHost;", "<init>", "()V", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiAssistSmartSelectActivity extends Hilt_AiAssistSmartSelectActivity implements ExternalEventDetector.EventListener, RewindContextualCapsuleListener, TranslationOnboardingHost {

    /* JADX INFO: renamed from: q4 */
    public static final Companion f10317q4 = new Companion(0);

    /* JADX INFO: renamed from: r4 */
    public static AiAssistSmartSelectActivity f10318r4;

    /* JADX INFO: renamed from: A2 */
    public final C0179d f10319A2;

    /* JADX INFO: renamed from: A3 */
    public TranslateButtonClickListener f10320A3;

    /* JADX INFO: renamed from: B2 */
    public final C0179d f10321B2;

    /* JADX INFO: renamed from: B3 */
    public ToastManager f10322B3;

    /* JADX INFO: renamed from: C2 */
    public final C0179d f10323C2;

    /* JADX INFO: renamed from: C3 */
    public ScreenBoundaryInfo f10324C3;

    /* JADX INFO: renamed from: D2 */
    public final C0179d f10325D2;

    /* JADX INFO: renamed from: D3 */
    public AiSelectLaunchSound f10326D3;

    /* JADX INFO: renamed from: E2 */
    public final C0179d f10327E2;

    /* JADX INFO: renamed from: E3 */
    public boolean f10328E3;

    /* JADX INFO: renamed from: F2 */
    public final CropBoundaryHolder f10329F2;

    /* JADX INFO: renamed from: F3 */
    public Toast f10330F3;

    /* JADX INFO: renamed from: G2 */
    public FrameLayout f10331G2;

    /* JADX INFO: renamed from: G3 */
    public boolean f10332G3;

    /* JADX INFO: renamed from: H2 */
    public ScrollInjector f10333H2;

    /* JADX INFO: renamed from: H3 */
    public boolean f10334H3;

    /* JADX INFO: renamed from: I2 */
    public LiveScrollWindow f10335I2;

    /* JADX INFO: renamed from: I3 */
    public boolean f10336I3;

    /* JADX INFO: renamed from: J2 */
    public boolean f10337J2;

    /* JADX INFO: renamed from: J3 */
    public ExternalEventDetector f10338J3;

    /* JADX INFO: renamed from: K2 */
    public final CrossDisplayDragDetector f10339K2;

    /* JADX INFO: renamed from: K3 */
    public boolean f10340K3;

    /* JADX INFO: renamed from: L2 */
    public boolean f10341L2;

    /* JADX INFO: renamed from: L3 */
    public AiSelectWindowManager f10342L3;

    /* JADX INFO: renamed from: M2 */
    public boolean f10343M2;

    /* JADX INFO: renamed from: M3 */
    public FirstTimeUsageActivityByEdgeHandler f10344M3;

    /* JADX INFO: renamed from: N2 */
    public ScreenStabilizer f10345N2;

    /* JADX INFO: renamed from: N3 */
    public FirstToUsageActivityToUsePalmSwipeHandler f10346N3;

    /* JADX INFO: renamed from: O2 */
    public volatile boolean f10347O2;

    /* JADX INFO: renamed from: O3 */
    public LaunchValidator f10348O3;

    /* JADX INFO: renamed from: P2 */
    public volatile int f10349P2;

    /* JADX INFO: renamed from: P3 */
    public final C11450b f10350P3;

    /* JADX INFO: renamed from: Q2 */
    public boolean f10351Q2;

    /* JADX INFO: renamed from: Q3 */
    public final SmartSelectCloseReceiver f10352Q3;

    /* JADX INFO: renamed from: R2 */
    public final AiAssistSmartSelectActivity$liveScrollCallback$1 f10353R2;

    /* JADX INFO: renamed from: R3 */
    public Boolean f10354R3;

    /* JADX INFO: renamed from: S2 */
    public final C6866o f10355S2;

    /* JADX INFO: renamed from: S3 */
    public boolean f10356S3;

    /* JADX INFO: renamed from: T2 */
    public final C6866o f10357T2;

    /* JADX INFO: renamed from: T3 */
    public boolean f10358T3;

    /* JADX INFO: renamed from: U2 */
    public SurfaceControl[] f10359U2;

    /* JADX INFO: renamed from: U3 */
    public boolean f10360U3;

    /* JADX INFO: renamed from: V2 */
    public final RunnableC11451c f10361V2;

    /* JADX INFO: renamed from: V3 */
    public final C11455g f10362V3;

    /* JADX INFO: renamed from: W2 */
    public final RunnableC11451c f10363W2;

    /* JADX INFO: renamed from: W3 */
    public Context f10364W3;

    /* JADX INFO: renamed from: X2 */
    public final RunnableC11451c f10365X2;

    /* JADX INFO: renamed from: X3 */
    public Display f10366X3;

    /* JADX INFO: renamed from: Y2 */
    public boolean f10367Y2;

    /* JADX INFO: renamed from: Y3 */
    public ContextualActionController f10368Y3;

    /* JADX INFO: renamed from: Z2 */
    public int f10369Z2;

    /* JADX INFO: renamed from: Z3 */
    public HeroHighlighter f10370Z3;

    /* JADX INFO: renamed from: a3 */
    public final RunnableC11451c f10371a3;

    /* JADX INFO: renamed from: a4 */
    public LongPressGestureHandler f10372a4;

    /* JADX INFO: renamed from: b3 */
    public boolean f10373b3;

    /* JADX INFO: renamed from: b4 */
    public SelectGestureHandler f10374b4;

    /* JADX INFO: renamed from: c3 */
    public boolean f10375c3;

    /* JADX INFO: renamed from: c4 */
    public final C6866o f10376c4;

    /* JADX INFO: renamed from: d3 */
    public AiSelectMainLayoutBinding f10377d3;

    /* JADX INFO: renamed from: d4 */
    public boolean f10378d4;

    /* JADX INFO: renamed from: e3 */
    public CropBoundaryRectController f10379e3;

    /* JADX INFO: renamed from: e4 */
    public boolean f10380e4;

    /* JADX INFO: renamed from: f3 */
    public AiCraftLoggingManager f10381f3;

    /* JADX INFO: renamed from: f4 */
    public boolean f10382f4;

    /* JADX INFO: renamed from: g3 */
    public Bitmap f10383g3;

    /* JADX INFO: renamed from: g4 */
    public boolean f10384g4;

    /* JADX INFO: renamed from: h3 */
    public IntelligentAnalyticsManager f10385h3;

    /* JADX INFO: renamed from: h4 */
    public long f10386h4;

    /* JADX INFO: renamed from: i3 */
    public DisplayStateManager f10387i3;

    /* JADX INFO: renamed from: i4 */
    public boolean f10388i4;

    /* JADX INFO: renamed from: j3 */
    public GestureStateManager f10389j3;

    /* JADX INFO: renamed from: j4 */
    public boolean f10390j4;

    /* JADX INFO: renamed from: k3 */
    public OverlayViewController f10391k3;

    /* JADX INFO: renamed from: k4 */
    public boolean f10392k4;

    /* JADX INFO: renamed from: l3 */
    public CropHandlerViewController f10393l3;

    /* JADX INFO: renamed from: l4 */
    public boolean f10394l4;

    /* JADX INFO: renamed from: m3 */
    public final AiAssistSmartSelectActivity$selectionHandlerInterface$1 f10395m3;

    /* JADX INFO: renamed from: m4 */
    public final NewTaskOnTopWatcher f10396m4;

    /* JADX INFO: renamed from: n3 */
    public SelectionHandler f10397n3;

    /* JADX INFO: renamed from: n4 */
    public final AiAssistSmartSelectActivity$checkLiveScrollTarget$1 f10398n4;

    /* JADX INFO: renamed from: o3 */
    public TextLongPressProcessor f10399o3;

    /* JADX INFO: renamed from: o4 */
    public final C6866o f10400o4;

    /* JADX INFO: renamed from: p3 */
    public ObjectLongPressProcessor f10401p3;

    /* JADX INFO: renamed from: p4 */
    public final PendingTouchHandler f10402p4;

    /* JADX INFO: renamed from: q3 */
    public AiSelectStateObserver f10403q3;

    /* JADX INFO: renamed from: r3 */
    public AiSelectStateHandler f10404r3;

    /* JADX INFO: renamed from: s3 */
    public AiSelectStateHandler.Factory f10405s3;

    /* JADX INFO: renamed from: t3 */
    public DataCollector f10406t3;

    /* JADX INFO: renamed from: u3 */
    public LongPressStrategyFactory f10407u3;

    /* JADX INFO: renamed from: v2 */
    public final TranslationOnboardingHelper f10408v2 = new TranslationOnboardingHelper(this);

    /* JADX INFO: renamed from: v3 */
    public ScreenEntityProcessor f10409v3;

    /* JADX INFO: renamed from: w2 */
    public long f10410w2;

    /* JADX INFO: renamed from: w3 */
    public TextButtonToggleController f10411w3;

    /* JADX INFO: renamed from: x2 */
    public final LoggerBase f10412x2;

    /* JADX INFO: renamed from: x3 */
    public TouchGestureScrollHandler f10413x3;

    /* JADX INFO: renamed from: y2 */
    public final C0179d f10414y2;

    /* JADX INFO: renamed from: y3 */
    public float f10415y3;

    /* JADX INFO: renamed from: z2 */
    public final C0179d f10416z2;

    /* JADX INFO: renamed from: z3 */
    public BixbyResponseServiceManager f10417z3;

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0014\u0010\r\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\tR\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\tR\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0006R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0006R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0006R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0006R\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0006R\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0006R\u0014\u0010\u001c\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\tR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/AiAssistSmartSelectActivity$Companion;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "", "RECAPTURE_HIDE_DELAY_MS", "J", "OUTLINE_TOUCH_HIDE_DELAY_MS", "PALM_SWIPE_RESTORE_WINDOW_MS", "POP_UP_HIDE_DELAY_MS", "UNFREEZE_DELAY_MS", "CLOSE_BUTTON_FADE_IN_MS", "", "MOVE_THRESHOLD", "I", "HIDE_KEYBOARD_WAIT_DELAY", "AI_SELECT_CALLER_APP_NAME", "AI_SELECT_CALLER_APP_NAME_OTHERS", "AI_SELECT_CALLER_APP_NAME_PALM_SWIPE", "ACTION_EDGE_HANDLE_STATE", "EDGE_HANDLER_SHOWN", "WALLPAPER_EDIT_CLASS_NAME", "GALAXY_ADVANCED_INTELLIGENCE_CLASS_NAME", "LANGPACK_SETTING_CLASS_NAME", "PHOTO_RETOUCHING_CLASS_NAME", "CHECK_END_SERVICE_DELAY_TIME", "instance", "Ljava/lang/Object;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity$onStop$1 */
    @Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", "", "it"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity$onStop$1", m18691f = "AiAssistSmartSelectActivity.kt", m18692l = {1282}, m18693m = "invokeSuspend", m18694v = 1)
    final class C22381 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: e */
        public int f10424e;

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            return new C22381(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C22381) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.f10424e;
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                this.f10424e = 1;
                if (AbstractC0878d0.m2373o(500L, this) == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            return Unit.f28134a;
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity$onStop$2 */
    @Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", "", "it"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity$onStop$2", m18691f = "AiAssistSmartSelectActivity.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
    final class C22392 extends AbstractC9534h implements Function2 {
        public C22392(Continuation continuation) {
            super(2, continuation);
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            return AiAssistSmartSelectActivity.this.new C22392(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C22392 c22392 = (C22392) create((Unit) obj, (Continuation) obj2);
            Unit unit = Unit.f28134a;
            c22392.invokeSuspend(unit);
            return unit;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            AbstractC11267qe.m20542b(obj);
            AiAssistSmartSelectActivity.m5582A(AiAssistSmartSelectActivity.this);
            return Unit.f28134a;
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity$liveScrollCallback$1] */
    /* JADX WARN: Type inference failed for: r0v31, types: [wg.g] */
    /* JADX WARN: Type inference failed for: r0v37, types: [com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity$checkLiveScrollTarget$1] */
    public AiAssistSmartSelectActivity() {
        Logger.f13199a.getClass();
        this.f10412x2 = Logger.Companion.m6513b("AiAssistSmartSelectActivity");
        C2240x81a8410a c2240x81a8410a = new C2240x81a8410a(this);
        C6417v c6417v = AbstractC6416u.f28156a;
        this.f10414y2 = new C0179d(c6417v.mo14287b(AiSelectUiViewModel.class), new C2250x81a8410b(this), c2240x81a8410a, new C2253x81a8410c(this));
        this.f10416z2 = new C0179d(c6417v.mo14287b(CropHandlerViewModel.class), new C2255x81a8410e(this), new C2254x81a8410d(this), new C2256x81a8410f(this));
        this.f10319A2 = new C0179d(c6417v.mo14287b(TextExtractionViewModel.class), new C2258x81a84111(this), new C2257x81a84110(this), new C2259x81a84112(this));
        this.f10321B2 = new C0179d(c6417v.mo14287b(CapsuleUiViewModel.class), new C2242xb35fe067(this), new C2241xb35fe066(this), new C2243xb35fe068(this));
        this.f10323C2 = new C0179d(c6417v.mo14287b(ObjectCaptureViewModel.class), new C2245xb35fe06a(this), new C2244xb35fe069(this), new C2246xb35fe06b(this));
        this.f10325D2 = new C0179d(c6417v.mo14287b(ScreenCaptureViewModel.class), new C2248xb35fe06d(this), new C2247xb35fe06c(this), new C2249xb35fe06e(this));
        final int i11 = 1;
        this.f10327E2 = new C0179d(c6417v.mo14287b(ScreenAiViewModel.class), new C2251xb35fe085(this), new Function0() { // from class: wg.g
            /* JADX WARN: Code duplicated, block: B:21:0x0058  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i12 = i11;
                final AiAssistSmartSelectActivity aiAssistSmartSelectActivity = this;
                switch (i12) {
                    case 0:
                        AiAssistSmartSelectActivity.Companion companion = AiAssistSmartSelectActivity.f10317q4;
                        Boolean boolValueOf = null;
                        boolean z9 = true;
                        if (!DeviceUtils.m6307c0(aiAssistSmartSelectActivity.getApplicationContext()) || DeviceUtils.m6309d0(aiAssistSmartSelectActivity.getApplicationContext())) {
                            aiAssistSmartSelectActivity.f10356S3 = false;
                            CropHandlerViewController cropHandlerViewController = aiAssistSmartSelectActivity.f10393l3;
                            if (cropHandlerViewController != null) {
                                RunnableC7272e runnableC7272e = cropHandlerViewController.f11698w;
                                Handler handler = cropHandlerViewController.f11697v;
                                WindowInsets rootWindowInsets = cropHandlerViewController.f11677b.getRootWindowInsets();
                                if (AbstractC6405j.m14274b(rootWindowInsets != null ? Boolean.valueOf(rootWindowInsets.isVisible(WindowInsets.Type.statusBars())) : null, Boolean.TRUE)) {
                                    z9 = false;
                                } else {
                                    if (handler.hasCallbacks(runnableC7272e)) {
                                        handler.removeCallbacks(runnableC7272e);
                                    }
                                    handler.post(runnableC7272e);
                                    cropHandlerViewController.f11680e.mo6511c("Show status bar.", new Object[0]);
                                }
                                boolValueOf = Boolean.valueOf(z9);
                            }
                            aiAssistSmartSelectActivity.f10354R3 = boolValueOf;
                        } else {
                            CropHandlerViewController cropHandlerViewController2 = aiAssistSmartSelectActivity.f10393l3;
                            if (cropHandlerViewController2 != null) {
                                Handler handler2 = cropHandlerViewController2.f11697v;
                                RunnableC7272e runnableC7272e2 = cropHandlerViewController2.f11698w;
                                boolean zHasCallbacks = handler2.hasCallbacks(runnableC7272e2);
                                handler2.removeCallbacks(runnableC7272e2);
                                if (!zHasCallbacks) {
                                    WindowInsets rootWindowInsets2 = cropHandlerViewController2.f11677b.getRootWindowInsets();
                                    if (!AbstractC6405j.m14274b(rootWindowInsets2 != null ? Boolean.valueOf(rootWindowInsets2.isVisible(WindowInsets.Type.statusBars())) : null, Boolean.TRUE)) {
                                        z9 = false;
                                    }
                                }
                            } else {
                                z9 = false;
                            }
                            aiAssistSmartSelectActivity.f10356S3 = z9;
                            aiAssistSmartSelectActivity.f10354R3 = null;
                        }
                        return Unit.f28134a;
                    default:
                        AiAssistSmartSelectActivity.Companion companion2 = AiAssistSmartSelectActivity.f10317q4;
                        return new C0531e1() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity$screenAiViewModel$2$1
                            @Override // androidx.lifecycle.C0531e1, androidx.lifecycle.InterfaceC0528d1
                            /* JADX INFO: renamed from: a */
                            public final AbstractC0522b1 mo1337a(Class cls) {
                                return new ScreenAiViewModel(aiAssistSmartSelectActivity);
                            }
                        };
                }
            }
        }, new C2252xb35fe086(this));
        m2984v(new C0421a1(2), new C6099a(28, this));
        this.f10329F2 = CropBoundaryHolder.f11650c.m5889a();
        this.f10339K2 = new CrossDisplayDragDetector();
        this.f10353R2 = new LiveScrollCallback() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity$liveScrollCallback$1
            @Override // com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollCallback
            /* JADX INFO: renamed from: a */
            public final void mo5611a(boolean z9) {
                if (z9) {
                    this.f10423a.f10351Q2 = true;
                }
                int i12 = this.f10423a.f10349P2;
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity = this.f10423a;
                ScrollInjector scrollInjector = aiAssistSmartSelectActivity.f10333H2;
                if (scrollInjector == null) {
                    scrollInjector = new ScrollInjector(aiAssistSmartSelectActivity, new C11449a(10, aiAssistSmartSelectActivity));
                    aiAssistSmartSelectActivity.f10333H2 = scrollInjector;
                }
                C4702i c4702i = new C4702i(this.f10423a, i12, z9, 1);
                Handler handler = scrollInjector.f11509l;
                if (handler == null) {
                    c4702i.invoke();
                } else {
                    handler.post(new RunnableC3786q(1, c4702i));
                }
            }

            @Override // com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollCallback
            /* JADX INFO: renamed from: b */
            public final void mo5612b(boolean z9) {
                SALoggingHelper.f11980a.getClass();
                SALoggingHelper.m5966f(this.f10423a, "NA", z9);
            }

            @Override // com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollCallback
            /* JADX INFO: renamed from: c */
            public final void mo5613c() {
                SurfaceControl[] surfaceControlArr;
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity = this.f10423a;
                AiAssistSmartSelectActivity.Companion companion = AiAssistSmartSelectActivity.f10317q4;
                aiAssistSmartSelectActivity.m5585B();
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding = aiAssistSmartSelectActivity.f10377d3;
                if (aiSelectMainLayoutBinding == null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                aiSelectMainLayoutBinding.f11951r2.m6160g();
                aiAssistSmartSelectActivity.f10337J2 = true;
                aiAssistSmartSelectActivity.f10341L2 = true;
                aiAssistSmartSelectActivity.f10349P2++;
                aiAssistSmartSelectActivity.f10332G3 = true;
                Toast toast = aiAssistSmartSelectActivity.f10330F3;
                if (toast != null) {
                    toast.cancel();
                }
                aiAssistSmartSelectActivity.f10347O2 = false;
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding2 = aiAssistSmartSelectActivity.f10377d3;
                if (aiSelectMainLayoutBinding2 == null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                aiSelectMainLayoutBinding2.f25716e.animate().cancel();
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding3 = aiAssistSmartSelectActivity.f10377d3;
                if (aiSelectMainLayoutBinding3 == null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                aiSelectMainLayoutBinding3.f25716e.setAlpha(1.0f);
                aiAssistSmartSelectActivity.m5586C();
                if (aiAssistSmartSelectActivity.f10406t3 != null) {
                    DataCollector dataCollectorM5593K = aiAssistSmartSelectActivity.m5593K();
                    dataCollectorM5593K.f12079a.clear();
                    dataCollectorM5593K.f12080b.clear();
                }
                TextExtractionViewModel textExtractionViewModelM5603U = aiAssistSmartSelectActivity.m5603U();
                textExtractionViewModelM5603U.f11876L = false;
                textExtractionViewModelM5603U.f11875H = null;
                TextExtractionViewHelper textExtractionViewHelper = textExtractionViewModelM5603U.f11878Q;
                if (textExtractionViewHelper != null) {
                    textExtractionViewHelper.f11852n = null;
                }
                aiAssistSmartSelectActivity.m5600R().m5639m();
                aiAssistSmartSelectActivity.f10369Z2 = aiAssistSmartSelectActivity.f10349P2;
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding4 = aiAssistSmartSelectActivity.f10377d3;
                if (aiSelectMainLayoutBinding4 == null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                aiSelectMainLayoutBinding4.f25716e.removeCallbacks(aiAssistSmartSelectActivity.f10371a3);
                if (aiAssistSmartSelectActivity.f10367Y2) {
                    AiSelectMainLayoutBinding aiSelectMainLayoutBinding5 = aiAssistSmartSelectActivity.f10377d3;
                    if (aiSelectMainLayoutBinding5 == null) {
                        AbstractC6405j.m14283k("binding");
                        throw null;
                    }
                    aiSelectMainLayoutBinding5.f25716e.removeCallbacks(aiAssistSmartSelectActivity.f10365X2);
                    InitializeUtils initializeUtils = InitializeUtils.f11908a;
                    Window window = aiAssistSmartSelectActivity.getWindow();
                    AbstractC6405j.m14277e(window, "getWindow(...)");
                    initializeUtils.getClass();
                    InitializeUtils.m5951b(window, false);
                    AiSelectMainLayoutBinding aiSelectMainLayoutBinding6 = aiAssistSmartSelectActivity.f10377d3;
                    if (aiSelectMainLayoutBinding6 == null) {
                        AbstractC6405j.m14283k("binding");
                        throw null;
                    }
                    aiSelectMainLayoutBinding6.f25716e.postDelayed(aiAssistSmartSelectActivity.f10371a3, 32L);
                } else {
                    aiAssistSmartSelectActivity.f10371a3.run();
                }
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding7 = aiAssistSmartSelectActivity.f10377d3;
                if (aiSelectMainLayoutBinding7 == null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                View view = aiSelectMainLayoutBinding7.f25716e;
                FrameLayout frameLayout = aiAssistSmartSelectActivity.f10331G2;
                LiveScrollWindow liveScrollWindow = aiAssistSmartSelectActivity.f10335I2;
                ArrayList<View> arrayListM15704u = AbstractC7329l.m15704u(new View[]{view, frameLayout, liveScrollWindow != null ? liveScrollWindow.f11436g : null});
                ArrayList arrayList = new ArrayList();
                for (View view2 : arrayListM15704u) {
                    ExcludingScreenCapture.f13454a.getClass();
                    SurfaceControl surfaceControlM6733c = ExcludingScreenCapture.m6733c(view2);
                    if (surfaceControlM6733c != null) {
                        arrayList.add(surfaceControlM6733c);
                    }
                }
                if (arrayList.size() == arrayListM15704u.size()) {
                    surfaceControlArr = (SurfaceControl[]) arrayList.toArray(new SurfaceControl[0]);
                } else {
                    aiAssistSmartSelectActivity.f10412x2.mo6509a("could not resolve every window, the recapture has to hide the overlay", new Object[0]);
                    surfaceControlArr = new SurfaceControl[0];
                }
                aiAssistSmartSelectActivity.f10359U2 = surfaceControlArr;
                aiAssistSmartSelectActivity.m5607Y(true);
                LiveScrollWindow liveScrollWindow2 = aiAssistSmartSelectActivity.f10335I2;
                if (liveScrollWindow2 != null) {
                    int i12 = LiveScrollWindow.f11408V;
                    liveScrollWindow2.m5832B(null);
                }
                OverlayViewController overlayViewController = aiAssistSmartSelectActivity.f10391k3;
                if (overlayViewController != null) {
                    overlayViewController.m6147d();
                }
            }
        };
        this.f10355S2 = AbstractC11248pe.m20529b(new C11449a(4, this));
        this.f10357T2 = AbstractC11248pe.m20529b(new C11449a(5, this));
        this.f10359U2 = new SurfaceControl[0];
        this.f10361V2 = new RunnableC11451c(0, this);
        this.f10363W2 = new RunnableC11451c(1, this);
        this.f10365X2 = new RunnableC11451c(2, this);
        this.f10369Z2 = -1;
        this.f10371a3 = new RunnableC11451c(3, this);
        this.f10395m3 = new AiAssistSmartSelectActivity$selectionHandlerInterface$1(this);
        this.f10415y3 = 20.0f;
        this.f10350P3 = new C11450b(2, this);
        this.f10352Q3 = new SmartSelectCloseReceiver(new C11450b(3, this));
        final int i12 = 0;
        this.f10362V3 = new Function0() { // from class: wg.g
            /* JADX WARN: Code duplicated, block: B:21:0x0058  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i13 = i12;
                final AiAssistSmartSelectActivity aiAssistSmartSelectActivity = this;
                switch (i13) {
                    case 0:
                        AiAssistSmartSelectActivity.Companion companion = AiAssistSmartSelectActivity.f10317q4;
                        Boolean boolValueOf = null;
                        boolean z9 = true;
                        if (!DeviceUtils.m6307c0(aiAssistSmartSelectActivity.getApplicationContext()) || DeviceUtils.m6309d0(aiAssistSmartSelectActivity.getApplicationContext())) {
                            aiAssistSmartSelectActivity.f10356S3 = false;
                            CropHandlerViewController cropHandlerViewController = aiAssistSmartSelectActivity.f10393l3;
                            if (cropHandlerViewController != null) {
                                RunnableC7272e runnableC7272e = cropHandlerViewController.f11698w;
                                Handler handler = cropHandlerViewController.f11697v;
                                WindowInsets rootWindowInsets = cropHandlerViewController.f11677b.getRootWindowInsets();
                                if (AbstractC6405j.m14274b(rootWindowInsets != null ? Boolean.valueOf(rootWindowInsets.isVisible(WindowInsets.Type.statusBars())) : null, Boolean.TRUE)) {
                                    z9 = false;
                                } else {
                                    if (handler.hasCallbacks(runnableC7272e)) {
                                        handler.removeCallbacks(runnableC7272e);
                                    }
                                    handler.post(runnableC7272e);
                                    cropHandlerViewController.f11680e.mo6511c("Show status bar.", new Object[0]);
                                }
                                boolValueOf = Boolean.valueOf(z9);
                            }
                            aiAssistSmartSelectActivity.f10354R3 = boolValueOf;
                        } else {
                            CropHandlerViewController cropHandlerViewController2 = aiAssistSmartSelectActivity.f10393l3;
                            if (cropHandlerViewController2 != null) {
                                Handler handler2 = cropHandlerViewController2.f11697v;
                                RunnableC7272e runnableC7272e2 = cropHandlerViewController2.f11698w;
                                boolean zHasCallbacks = handler2.hasCallbacks(runnableC7272e2);
                                handler2.removeCallbacks(runnableC7272e2);
                                if (!zHasCallbacks) {
                                    WindowInsets rootWindowInsets2 = cropHandlerViewController2.f11677b.getRootWindowInsets();
                                    if (!AbstractC6405j.m14274b(rootWindowInsets2 != null ? Boolean.valueOf(rootWindowInsets2.isVisible(WindowInsets.Type.statusBars())) : null, Boolean.TRUE)) {
                                        z9 = false;
                                    }
                                }
                            } else {
                                z9 = false;
                            }
                            aiAssistSmartSelectActivity.f10356S3 = z9;
                            aiAssistSmartSelectActivity.f10354R3 = null;
                        }
                        return Unit.f28134a;
                    default:
                        AiAssistSmartSelectActivity.Companion companion2 = AiAssistSmartSelectActivity.f10317q4;
                        return new C0531e1() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity$screenAiViewModel$2$1
                            @Override // androidx.lifecycle.C0531e1, androidx.lifecycle.InterfaceC0528d1
                            /* JADX INFO: renamed from: a */
                            public final AbstractC0522b1 mo1337a(Class cls) {
                                return new ScreenAiViewModel(aiAssistSmartSelectActivity);
                            }
                        };
                }
            }
        };
        this.f10376c4 = AbstractC11248pe.m20529b(new C11449a(1, this));
        this.f10396m4 = new NewTaskOnTopWatcher(this, new C11449a(2, this), new AiAssistSmartSelectActivity$newTaskOnTopWatcher$2(0, 0, AiAssistSmartSelectActivity.class, this, "handleFinishingForTopActivity", "handleFinishingForTopActivity()V"), new AiAssistSmartSelectActivity$newTaskOnTopWatcher$3(0, 0, AiAssistSmartSelectActivity.class, this, "finishBehindNewTask", "finishBehindNewTask()V"));
        this.f10398n4 = new Runnable() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity$checkLiveScrollTarget$1
            @Override // java.lang.Runnable
            public final void run() {
                if (this.f10418a.isFinishing() || this.f10418a.isDestroyed()) {
                    return;
                }
                LiveScrollWindow liveScrollWindow = this.f10418a.f10335I2;
                if (liveScrollWindow != null && liveScrollWindow.f11452w) {
                    this.f10418a.getWindow().getDecorView().postDelayed(this, 500L);
                    return;
                }
                LiveScrollWindow liveScrollWindow2 = this.f10418a.f10335I2;
                if (liveScrollWindow2 == null || !liveScrollWindow2.m5843m()) {
                    return;
                }
                LiveScrollWindow liveScrollWindow3 = this.f10418a.f10335I2;
                if (liveScrollWindow3 == null || !liveScrollWindow3.m5854y()) {
                    this.f10418a.getWindow().getDecorView().postDelayed(this, 500L);
                } else {
                    this.f10418a.f10412x2.mo6511c("Finish Ai Select because live scroll target left foreground", new Object[0]);
                    AiAssistSmartSelectActivity.m5583G(this.f10418a, false, null, false, 6);
                }
            }
        };
        this.f10400o4 = AbstractC11248pe.m20529b(new C11449a(3, this));
        this.f10402p4 = new PendingTouchHandler(new C11450b(0, this));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0067  */
    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0077  */
    /* JADX WARN: Code duplicated, block: B:32:0x007f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0087  */
    /* JADX WARN: Code duplicated, block: B:35:0x008f  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: A */
    public static final void m5582A(AiAssistSmartSelectActivity aiAssistSmartSelectActivity) {
        LiveScrollWindow liveScrollWindow;
        String className;
        if (aiAssistSmartSelectActivity.isFinishing()) {
            aiAssistSmartSelectActivity.f10412x2.m6514d("Ai selection activity is already finishing.", new Object[0]);
            return;
        }
        LiveScrollWindow liveScrollWindow2 = aiAssistSmartSelectActivity.f10335I2;
        if ((liveScrollWindow2 != null && liveScrollWindow2.m5843m()) || ((liveScrollWindow = aiAssistSmartSelectActivity.f10335I2) != null && liveScrollWindow.f11452w)) {
            aiAssistSmartSelectActivity.f10412x2.m6514d("Keep Ai Select during live scroll handoff", new Object[0]);
            return;
        }
        LoggerBase loggerBase = aiAssistSmartSelectActivity.f10412x2;
        List listM6346w = DeviceUtils.m6346w(aiAssistSmartSelectActivity.getBaseContext(), 1);
        if (listM6346w != null) {
            ComponentName componentName = ((ActivityManager.RunningTaskInfo) listM6346w.get(0)).topActivity;
            if (componentName != null) {
                className = componentName.getClassName();
            }
            AbstractC6405j.m14275c(className);
            if (AbstractC12165o.m21672s(className, "photoretouching", false)) {
                loggerBase.m6514d("Don't terminate Ai Select due to open Photo Editor", new Object[0]);
            } else if (AbstractC12165o.m21672s(className, "LanguagePackSettingsActivity", false)) {
                loggerBase.m6514d("Don't terminate AI Select due to open LangPack Setting", new Object[0]);
            } else {
                if (AbstractC12165o.m21672s(className, "com.samsung.android.app.dressroom.presentation.preview.activity.EditMainActivity", false)) {
                    loggerBase.m6514d("Terminate AiSelection without toast when open wallpaper edit activity", new Object[0]);
                } else if (AbstractC12165o.m21672s(className, "com.samsung.android.settings.usefulfeature.intelligence.intelligenceservice.IntelligenceServiceActivity", false)) {
                    loggerBase.m6514d("Terminate AiSelection without toast when open Galaxy Advanced Intelligent page", new Object[0]);
                }
                m5583G(aiAssistSmartSelectActivity, false, null, false, 6);
            }
            if (DeviceUtils.m6304b(aiAssistSmartSelectActivity.getBaseContext())) {
                aiAssistSmartSelectActivity.f10412x2.m6514d("Ai select is finished because foreground app was changed", new Object[0]);
                m5583G(aiAssistSmartSelectActivity, true, null, false, 6);
            }
        }
        Log.m6501a("DeviceUtils", "getClassNameOfTopActivity(): runningTaskInfo is null");
        className = null;
        AbstractC6405j.m14275c(className);
        if (AbstractC12165o.m21672s(className, "photoretouching", false)) {
            loggerBase.m6514d("Don't terminate Ai Select due to open Photo Editor", new Object[0]);
        } else if (AbstractC12165o.m21672s(className, "LanguagePackSettingsActivity", false)) {
            loggerBase.m6514d("Don't terminate AI Select due to open LangPack Setting", new Object[0]);
        } else {
            if (AbstractC12165o.m21672s(className, "com.samsung.android.app.dressroom.presentation.preview.activity.EditMainActivity", false)) {
                loggerBase.m6514d("Terminate AiSelection without toast when open wallpaper edit activity", new Object[0]);
            } else if (AbstractC12165o.m21672s(className, "com.samsung.android.settings.usefulfeature.intelligence.intelligenceservice.IntelligenceServiceActivity", false)) {
                loggerBase.m6514d("Terminate AiSelection without toast when open Galaxy Advanced Intelligent page", new Object[0]);
            }
            m5583G(aiAssistSmartSelectActivity, false, null, false, 6);
        }
        if (DeviceUtils.m6304b(aiAssistSmartSelectActivity.getBaseContext())) {
            aiAssistSmartSelectActivity.f10412x2.m6514d("Ai select is finished because foreground app was changed", new Object[0]);
            m5583G(aiAssistSmartSelectActivity, true, null, false, 6);
        }
    }

    /* JADX INFO: renamed from: G */
    public static /* synthetic */ void m5583G(AiAssistSmartSelectActivity aiAssistSmartSelectActivity, boolean z9, String str, boolean z11, int i11) {
        if ((i11 & 2) != 0) {
            str = "";
        }
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        aiAssistSmartSelectActivity.m5589F(str, z9, z11);
    }

    /* JADX INFO: renamed from: z */
    public static void m5584z(AiAssistSmartSelectActivity aiAssistSmartSelectActivity) {
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding = aiAssistSmartSelectActivity.f10377d3;
        if (aiSelectMainLayoutBinding != null) {
            aiSelectMainLayoutBinding.f25716e.setVisibility(0);
        } else {
            AbstractC6405j.m14283k("binding");
            throw null;
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m5585B() {
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding = this.f10377d3;
        if (aiSelectMainLayoutBinding != null) {
            aiSelectMainLayoutBinding.f25716e.removeCallbacks(this.f10361V2);
        } else {
            AbstractC6405j.m14283k("binding");
            throw null;
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m5586C() {
        TextExtractionDrawHelper textExtractionDrawHelper;
        String selectedText;
        if (m5603U().f11878Q != null) {
            TextExtractionViewHelper textExtractionViewHelper = m5603U().f11878Q;
            if (textExtractionViewHelper == null) {
                AbstractC6405j.m14283k("textExtractionViewHelper");
                throw null;
            }
            TextExtractionDrawHelperWrapper textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
            String str = "";
            if (textExtractionDrawHelperWrapper != null && (textExtractionDrawHelper = (TextExtractionDrawHelper) AbstractC10315y5.m19571a(textExtractionDrawHelperWrapper.f13442a)) != null && (selectedText = textExtractionDrawHelper.getSelectedText()) != null) {
                str = selectedText;
            }
            textExtractionViewHelper.f11850l = str;
            if (textExtractionDrawHelperWrapper != null) {
                textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
            }
            m5603U().m5940k();
        }
        CapsuleController capsuleController = m5591I().f10823d;
        if (capsuleController == null) {
            AbstractC6405j.m14283k("capsuleController");
            throw null;
        }
        int i11 = CapsuleController.f10768B;
        capsuleController.m5674c(true);
        CapsuleController capsuleController2 = m5591I().f10823d;
        if (capsuleController2 == null) {
            AbstractC6405j.m14283k("capsuleController");
            throw null;
        }
        capsuleController2.f10782m = -1L;
        CapsuleController capsuleController3 = m5591I().f10823d;
        if (capsuleController3 == null) {
            AbstractC6405j.m14283k("capsuleController");
            throw null;
        }
        capsuleController3.f10780k.f10724j.m5658a(0);
        CapsuleController capsuleController4 = m5591I().f10823d;
        if (capsuleController4 == null) {
            AbstractC6405j.m14283k("capsuleController");
            throw null;
        }
        capsuleController4.f10776g.f10854a = 0;
        TextButtonLayout textButtonLayout = capsuleController4.f10780k.f10727m.f11074j;
        textButtonLayout.isDisplayed = false;
        textButtonLayout.isChecked = false;
        textButtonLayout.setVisibility(8);
        CapsuleController capsuleController5 = m5591I().f10823d;
        if (capsuleController5 == null) {
            AbstractC6405j.m14283k("capsuleController");
            throw null;
        }
        ExternalSearchButtonLayout externalSearchButtonLayout = capsuleController5.f10780k.f10727m.f11075k;
        externalSearchButtonLayout.isDisplayed = false;
        externalSearchButtonLayout.setVisibility(8);
        RectF rectF = new RectF();
        CropBoundaryHolder cropBoundaryHolder = this.f10329F2;
        cropBoundaryHolder.getClass();
        cropBoundaryHolder.f11653b = rectF;
        RectF rectF2 = new RectF();
        cropBoundaryHolder.f11652a = rectF2;
        CropBoundaryRectController cropBoundaryRectController = this.f10379e3;
        if (cropBoundaryRectController != null) {
            cropBoundaryRectController.m5891b(cropBoundaryHolder.f11653b, rectF2, false);
        }
        m5592J().m5907f();
        OverlayViewController overlayViewController = this.f10391k3;
        if (overlayViewController != null) {
            overlayViewController.m6150g();
        }
        OverlayViewController overlayViewController2 = this.f10391k3;
        if (overlayViewController2 != null) {
            overlayViewController2.f12735a.m6142a();
        }
        OverlayViewController overlayViewController3 = this.f10391k3;
        if (overlayViewController3 != null) {
            TouchTracker touchTracker = overlayViewController3.f12737c;
            touchTracker.f12529b.clear();
            touchTracker.f12530c.clear();
            Path path = overlayViewController3.f12742h;
            path.reset();
            Path path2 = overlayViewController3.f12743i;
            path2.reset();
            overlayViewController3.f12735a.m6143b(path, path2);
        }
        TouchGestureScrollHandler touchGestureScrollHandler = this.f10413x3;
        if (touchGestureScrollHandler == null) {
            AbstractC6405j.m14283k("touchGestureScrollHandler");
            throw null;
        }
        touchGestureScrollHandler.f11390r = false;
        m5602T().f11630r.clear();
        m5598P().m5822a();
        m5596N().f11341b = GestureState.IdleState.f11331a;
    }

    /* JADX INFO: renamed from: D */
    public final void m5587D() {
        if (AbstractC6405j.m14274b(getIntent().getStringExtra("AI_SELECT_CALLER_APP_NAME"), "CAPTURE(PALM_SWIPE)")) {
            int i11 = 0;
            this.f10412x2.mo6511c("palm touch entry, show save screenshot capsule", new Object[0]);
            AiSelectMainLayoutBinding aiSelectMainLayoutBinding = this.f10377d3;
            if (aiSelectMainLayoutBinding == null) {
                AbstractC6405j.m14283k("binding");
                throw null;
            }
            PreInteractionView preInteractionView = aiSelectMainLayoutBinding.f11951r2;
            ContextualActionController contextualActionController = this.f10368Y3;
            if (contextualActionController == null) {
                AbstractC6405j.m14283k("contextualActionController");
                throw null;
            }
            AbstractC6405j.m14277e(preInteractionView, "preInteractionView");
            C11449a c11449a = new C11449a(i11, this);
            View viewInflate = contextualActionController.f10227e.inflate(R.layout.ai_select_capsule_contextual_capsule_view, (ViewGroup) preInteractionView, false);
            AbstractC6405j.m14276d(viewInflate, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleView");
            ContextualCapsuleView contextualCapsuleView = (ContextualCapsuleView) viewInflate;
            contextualCapsuleView.m5560e(c11449a);
            preInteractionView.m6161h(new ContextualCapsuleAdaptor(contextualActionController.f10223a, new RunnableC2794a(12), new C8956d(21), contextualCapsuleView, ContextualCapsuleType.CONTEXTUAL_SAVE_SCREENSHOT));
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m5588E(int i11) {
        if (i11 != this.f10349P2) {
            return;
        }
        this.f10347O2 = false;
        runOnUiThread(new RunnableC11451c(6, this));
    }

    /* JADX INFO: renamed from: F */
    public final void m5589F(String str, boolean z9, boolean z11) {
        BroadcastReceiverUtil broadcastReceiverUtil = BroadcastReceiverUtil.f12421a;
        DisplayStateManager$displayListener$1 displayStateManager$displayListener$1 = m5594L().f11294i;
        LangPackDownloadReceiver langPackDownloadReceiver = (LangPackDownloadReceiver) this.f10376c4.getValue();
        broadcastReceiverUtil.getClass();
        BroadcastReceiverUtil.m6074c(this, displayStateManager$displayListener$1, this.f10352Q3, langPackDownloadReceiver);
        ToastManager toastManager = this.f10322B3;
        if (toastManager == null) {
            AbstractC6405j.m14283k("toastManager");
            throw null;
        }
        toastManager.m5653a(this, str, z9);
        this.f10412x2.mo6511c("complete statusbar service to release flags", new Object[0]);
        CommonUtil commonUtil = CommonUtil.f12429a;
        Context applicationContext = getApplicationContext();
        commonUtil.getClass();
        CommonUtil.m6084e(applicationContext);
        ScreenBoundaryInfo.f11993o.getClass();
        ScreenBoundaryInfo.f11996r = null;
        ToastManager.f10695c.getClass();
        ToastManager.f10696d = null;
        if (this.f10340K3) {
            TentStateManager.m6373a(getBaseContext().getApplicationContext()).m6376d();
            this.f10340K3 = false;
        }
        f10318r4 = null;
        if (z11) {
            finishAffinity();
        } else {
            finish();
        }
    }

    /* JADX INFO: renamed from: H */
    public final AiSelectUiViewModel m5590H() {
        return (AiSelectUiViewModel) this.f10414y2.getValue();
    }

    /* JADX INFO: renamed from: I */
    public final CapsuleUiViewModel m5591I() {
        return (CapsuleUiViewModel) this.f10321B2.getValue();
    }

    /* JADX INFO: renamed from: J */
    public final CropHandlerViewModel m5592J() {
        return (CropHandlerViewModel) this.f10416z2.getValue();
    }

    /* JADX INFO: renamed from: K */
    public final DataCollector m5593K() {
        DataCollector dataCollector = this.f10406t3;
        if (dataCollector != null) {
            return dataCollector;
        }
        AbstractC6405j.m14283k("dataCollector");
        throw null;
    }

    /* JADX INFO: renamed from: L */
    public final DisplayStateManager m5594L() {
        DisplayStateManager displayStateManager = this.f10387i3;
        if (displayStateManager != null) {
            return displayStateManager;
        }
        AbstractC6405j.m14283k("displayStateManager");
        throw null;
    }

    /* JADX INFO: renamed from: M */
    public final FirstTimeUsageActivityByEdgeHandler m5595M() {
        FirstTimeUsageActivityByEdgeHandler firstTimeUsageActivityByEdgeHandler = this.f10344M3;
        if (firstTimeUsageActivityByEdgeHandler != null) {
            return firstTimeUsageActivityByEdgeHandler;
        }
        AbstractC6405j.m14283k("firstTimeUseActivityHandler");
        throw null;
    }

    /* JADX INFO: renamed from: N */
    public final GestureStateManager m5596N() {
        GestureStateManager gestureStateManager = this.f10389j3;
        if (gestureStateManager != null) {
            return gestureStateManager;
        }
        AbstractC6405j.m14283k("gestureStateManager");
        throw null;
    }

    /* JADX INFO: renamed from: O */
    public final LaunchValidator m5597O() {
        LaunchValidator launchValidator = this.f10348O3;
        if (launchValidator != null) {
            return launchValidator;
        }
        AbstractC6405j.m14283k("launchValidator");
        throw null;
    }

    /* JADX INFO: renamed from: P */
    public final LongPressGestureHandler m5598P() {
        LongPressGestureHandler longPressGestureHandler = this.f10372a4;
        if (longPressGestureHandler != null) {
            return longPressGestureHandler;
        }
        AbstractC6405j.m14283k("longPressGestureHandler");
        throw null;
    }

    /* JADX INFO: renamed from: Q */
    public final ObjectCaptureViewModel m5599Q() {
        return (ObjectCaptureViewModel) this.f10323C2.getValue();
    }

    /* JADX INFO: renamed from: R */
    public final ScreenAiViewModel m5600R() {
        return (ScreenAiViewModel) this.f10327E2.getValue();
    }

    /* JADX INFO: renamed from: S */
    public final Bitmap m5601S() {
        Bitmap bitmap = this.f10383g3;
        if (bitmap != null) {
            return bitmap;
        }
        AbstractC6405j.m14283k("screenshot");
        throw null;
    }

    /* JADX INFO: renamed from: T */
    public final SelectionHandler m5602T() {
        SelectionHandler selectionHandler = this.f10397n3;
        if (selectionHandler != null) {
            return selectionHandler;
        }
        AbstractC6405j.m14283k("selectionHandler");
        throw null;
    }

    /* JADX INFO: renamed from: U */
    public final TextExtractionViewModel m5603U() {
        return (TextExtractionViewModel) this.f10319A2.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0147  */
    /* JADX WARN: Code duplicated, block: B:103:0x0164  */
    /* JADX WARN: Code duplicated, block: B:106:0x0181  */
    /* JADX WARN: Code duplicated, block: B:108:0x0185  */
    /* JADX WARN: Code duplicated, block: B:110:0x0190  */
    /* JADX WARN: Code duplicated, block: B:112:0x0198  */
    /* JADX WARN: Code duplicated, block: B:115:0x019e  */
    /* JADX WARN: Code duplicated, block: B:118:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:121:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:124:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:126:0x01be  */
    /* JADX WARN: Code duplicated, block: B:130:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:133:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:135:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:137:0x01df  */
    /* JADX WARN: Code duplicated, block: B:140:0x0205  */
    /* JADX WARN: Code duplicated, block: B:155:0x023e  */
    /* JADX WARN: Code duplicated, block: B:158:0x0247  */
    /* JADX WARN: Code duplicated, block: B:160:0x0255  */
    /* JADX WARN: Code duplicated, block: B:167:0x0269  */
    /* JADX WARN: Code duplicated, block: B:169:0x026d  */
    /* JADX WARN: Code duplicated, block: B:171:0x0271  */
    /* JADX WARN: Code duplicated, block: B:175:0x027b  */
    /* JADX WARN: Code duplicated, block: B:178:0x028e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0294  */
    /* JADX WARN: Code duplicated, block: B:182:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:183:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:185:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:188:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:189:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:191:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:193:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:195:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:200:0x02df  */
    /* JADX WARN: Code duplicated, block: B:203:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:207:0x0301  */
    /* JADX WARN: Code duplicated, block: B:211:0x0315  */
    /* JADX WARN: Code duplicated, block: B:213:0x0321  */
    /* JADX WARN: Code duplicated, block: B:215:0x0325  */
    /* JADX WARN: Code duplicated, block: B:218:0x0333  */
    /* JADX WARN: Code duplicated, block: B:219:0x0335  */
    /* JADX WARN: Code duplicated, block: B:221:0x0339  */
    /* JADX WARN: Code duplicated, block: B:224:0x0347  */
    /* JADX WARN: Code duplicated, block: B:226:0x0353  */
    /* JADX WARN: Code duplicated, block: B:229:0x0364  */
    /* JADX WARN: Code duplicated, block: B:231:0x036a  */
    /* JADX WARN: Code duplicated, block: B:233:0x0370  */
    /* JADX WARN: Code duplicated, block: B:236:0x0378  */
    /* JADX WARN: Code duplicated, block: B:238:0x037e  */
    /* JADX WARN: Code duplicated, block: B:240:0x0382  */
    /* JADX WARN: Code duplicated, block: B:242:0x0388  */
    /* JADX WARN: Code duplicated, block: B:243:0x038c  */
    /* JADX WARN: Code duplicated, block: B:245:0x0394  */
    /* JADX WARN: Code duplicated, block: B:246:0x0397  */
    /* JADX WARN: Code duplicated, block: B:248:0x039d  */
    /* JADX WARN: Code duplicated, block: B:249:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:251:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:252:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:254:0x03af  */
    /* JADX WARN: Code duplicated, block: B:259:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:261:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:262:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:264:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:267:0x0400  */
    /* JADX WARN: Code duplicated, block: B:271:0x040a  */
    /* JADX WARN: Code duplicated, block: B:272:0x0410  */
    /* JADX WARN: Code duplicated, block: B:274:0x0414  */
    /* JADX WARN: Code duplicated, block: B:276:0x041e  */
    /* JADX WARN: Code duplicated, block: B:286:0x0447  */
    /* JADX WARN: Code duplicated, block: B:288:0x044b  */
    /* JADX WARN: Code duplicated, block: B:290:0x044f  */
    /* JADX WARN: Code duplicated, block: B:291:0x0457  */
    /* JADX WARN: Code duplicated, block: B:293:0x045b  */
    /* JADX WARN: Code duplicated, block: B:294:0x0464  */
    /* JADX WARN: Code duplicated, block: B:297:0x0469  */
    /* JADX WARN: Code duplicated, block: B:299:0x046f  */
    /* JADX WARN: Code duplicated, block: B:304:0x0487  */
    /* JADX WARN: Code duplicated, block: B:305:0x048a  */
    /* JADX WARN: Code duplicated, block: B:307:0x048e  */
    /* JADX WARN: Code duplicated, block: B:309:0x0499  */
    /* JADX WARN: Code duplicated, block: B:30:0x0060  */
    /* JADX WARN: Code duplicated, block: B:311:0x049f  */
    /* JADX WARN: Code duplicated, block: B:315:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:317:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:319:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:322:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:325:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:327:0x04df  */
    /* JADX WARN: Code duplicated, block: B:329:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:333:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:335:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:337:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:346:0x0526  */
    /* JADX WARN: Code duplicated, block: B:355:0x0553  */
    /* JADX WARN: Code duplicated, block: B:356:0x0555  */
    /* JADX WARN: Code duplicated, block: B:359:0x055a  */
    /* JADX WARN: Code duplicated, block: B:361:0x0565  */
    /* JADX WARN: Code duplicated, block: B:364:0x0571  */
    /* JADX WARN: Code duplicated, block: B:366:0x0575  */
    /* JADX WARN: Code duplicated, block: B:368:0x0582  */
    /* JADX WARN: Code duplicated, block: B:371:0x0590  */
    /* JADX WARN: Code duplicated, block: B:373:0x0596  */
    /* JADX WARN: Code duplicated, block: B:376:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:378:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:380:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:382:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:383:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:385:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:386:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:388:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:389:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:392:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:394:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:396:0x0601  */
    /* JADX WARN: Code duplicated, block: B:398:0x0609  */
    /* JADX WARN: Code duplicated, block: B:400:0x060f  */
    /* JADX WARN: Code duplicated, block: B:408:0x0625  */
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:410:0x0640  */
    /* JADX WARN: Code duplicated, block: B:414:0x064d  */
    /* JADX WARN: Code duplicated, block: B:416:0x065a  */
    /* JADX WARN: Code duplicated, block: B:418:0x0660  */
    /* JADX WARN: Code duplicated, block: B:420:0x0664  */
    /* JADX WARN: Code duplicated, block: B:422:0x0668  */
    /* JADX WARN: Code duplicated, block: B:424:0x066c  */
    /* JADX WARN: Code duplicated, block: B:439:0x02fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:440:? A[LOOP:0: B:201:0x02e3->B:440:?, LOOP_END, SYNTHETIC] */
    /* JADX INFO: renamed from: V */
    public final boolean m5604V(MotionEvent motionEvent) throws Throwable {
        ObjectCaptureDataManager objectCaptureDataManager;
        LoggerBase loggerBase;
        int actionMasked;
        CropHandlerViewController cropHandlerViewController;
        boolean z9;
        OverlayViewController overlayViewController;
        boolean z11;
        boolean z12;
        CropHandlerViewController cropHandlerViewController2;
        TextExtractionViewModel textExtractionViewModelM5603U;
        GestureStateManager gestureStateManager;
        Rune rune;
        boolean z13;
        SelectionHandler selectionHandlerM5602T;
        LoggerBase loggerBase2;
        Throwable th2;
        Boolean bool;
        TextExtractionViewModel textExtractionViewModel;
        int iFindPointerIndex;
        int i11;
        TextExtractionViewModel textExtractionViewModel2;
        int i12;
        boolean z14;
        TextExtractionViewModel textExtractionViewModel3;
        RectF rectFM5938i;
        TextExtractionViewModel textExtractionViewModel4;
        boolean z15;
        MotionEvent motionEventM5888a;
        boolean zM5887e;
        boolean zBooleanValue;
        GestureStateManager gestureStateManager2;
        TextExtractionViewModel textExtractionViewModel5;
        GestureStateManager gestureStateManager3;
        SelectionHandler selectionHandlerM5602T2;
        boolean z16;
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding;
        OverlayViewController overlayViewController2;
        TextExtractionViewHelper textExtractionViewHelper;
        TextExtractionDrawHelperWrapper textExtractionDrawHelperWrapper;
        String str;
        TextExtractionDrawHelper textExtractionDrawHelper;
        String selectedText;
        boolean z17;
        LoggerBase loggerBase3;
        boolean z18;
        OverlayViewController overlayViewController3;
        GestureState gestureState;
        SelectionMethod selectionMethod;
        CropBoundaryRectController cropBoundaryRectController;
        OverlayViewController overlayViewController4;
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding2;
        GuideTextView aiSelectGuideText;
        boolean z19;
        ArrayList arrayList;
        Iterator it;
        boolean z21;
        OverlayViewController overlayViewController5;
        TouchGestureScrollHandler touchGestureScrollHandler;
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding3;
        PreInteractionView preInteractionView;
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding4;
        OverlayViewController overlayViewController6;
        OverlayViewController overlayViewController7;
        OverlayViewController overlayViewController8;
        boolean z22;
        boolean z23;
        if (!this.f10347O2) {
            RunnableC11451c runnableC11451c = this.f10363W2;
            int actionMasked2 = motionEvent.getActionMasked();
            if (actionMasked2 == 0) {
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding5 = this.f10377d3;
                if (aiSelectMainLayoutBinding5 == null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                aiSelectMainLayoutBinding5.f25716e.removeCallbacks(runnableC11451c);
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding6 = this.f10377d3;
                if (aiSelectMainLayoutBinding6 == null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                PreInteractionView preInteractionView2 = aiSelectMainLayoutBinding6.f11951r2;
                if (preInteractionView2.getVisibility() == 4) {
                    preInteractionView2.m6160g();
                }
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding7 = this.f10377d3;
                if (aiSelectMainLayoutBinding7 == null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                if (aiSelectMainLayoutBinding7.f11951r2.getVisibility() != 0) {
                    z22 = false;
                } else {
                    AiSelectMainLayoutBinding aiSelectMainLayoutBinding8 = this.f10377d3;
                    if (aiSelectMainLayoutBinding8 == null) {
                        AbstractC6405j.m14283k("binding");
                        throw null;
                    }
                    if (aiSelectMainLayoutBinding8.f11951r2.m6166n() && this.f10329F2.f11653b.isEmpty()) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                }
                this.f10380e4 = z22;
                if (z22) {
                    AiSelectMainLayoutBinding aiSelectMainLayoutBinding9 = this.f10377d3;
                    if (aiSelectMainLayoutBinding9 == null) {
                        AbstractC6405j.m14283k("binding");
                        throw null;
                    }
                    if (aiSelectMainLayoutBinding9.f11951r2.m6168p()) {
                        z23 = true;
                    } else {
                        z23 = false;
                    }
                } else {
                    z23 = false;
                }
                this.f10384g4 = z23;
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding10 = this.f10377d3;
                if (aiSelectMainLayoutBinding10 == null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                PreInteractionView preInteractionView3 = aiSelectMainLayoutBinding10.f11951r2;
                if (preInteractionView3.getVisibility() == 0) {
                    preInteractionView3.setVisibility(4);
                }
            } else if (!this.f10378d4) {
                if (actionMasked2 == 1) {
                    this.f10380e4 = false;
                    AiSelectMainLayoutBinding aiSelectMainLayoutBinding11 = this.f10377d3;
                    if (aiSelectMainLayoutBinding11 == null) {
                        AbstractC6405j.m14283k("binding");
                        throw null;
                    }
                    aiSelectMainLayoutBinding11.f11951r2.m6160g();
                } else if (actionMasked2 == 3) {
                    AiSelectMainLayoutBinding aiSelectMainLayoutBinding12 = this.f10377d3;
                    if (aiSelectMainLayoutBinding12 == null) {
                        AbstractC6405j.m14283k("binding");
                        throw null;
                    }
                    aiSelectMainLayoutBinding12.f25716e.removeCallbacks(runnableC11451c);
                    AiSelectMainLayoutBinding aiSelectMainLayoutBinding13 = this.f10377d3;
                    if (aiSelectMainLayoutBinding13 == null) {
                        AbstractC6405j.m14283k("binding");
                        throw null;
                    }
                    aiSelectMainLayoutBinding13.f25716e.postDelayed(runnableC11451c, 2000L);
                } else {
                    AiSelectMainLayoutBinding aiSelectMainLayoutBinding14 = this.f10377d3;
                    if (aiSelectMainLayoutBinding14 == null) {
                        AbstractC6405j.m14283k("binding");
                        throw null;
                    }
                    PreInteractionView preInteractionView4 = aiSelectMainLayoutBinding14.f11951r2;
                    if (preInteractionView4.getVisibility() == 0) {
                        preInteractionView4.setVisibility(4);
                    }
                }
            }
            CancellableJobsUtils.f13147a.getClass();
            CancellableJobsUtils.m6486a();
            TextExtractionViewController textExtractionViewController = m5603U().f11877M;
            if (textExtractionViewController != null) {
                textExtractionViewController.f11837a.setImportantForAccessibility(2);
            }
            AiSelectMainLayoutBinding aiSelectMainLayoutBinding15 = this.f10377d3;
            if (aiSelectMainLayoutBinding15 == null) {
                AbstractC6405j.m14283k("binding");
                throw null;
            }
            RewindLayout rewindLayout = aiSelectMainLayoutBinding15.f11953t2;
            AbstractC6405j.m14277e(rewindLayout, "rewindLayout");
            if (rewindLayout.getVisibility() == 0) {
                return false;
            }
            SelectionHandler selectionHandlerM5602T3 = m5602T();
            if (selectionHandlerM5602T3.f11632t != 1) {
                objectCaptureDataManager = m5599Q().f10523b;
                objectCaptureDataManager.getClass();
                if (!objectCaptureDataManager.f11521c.f17623a.handleTouchEvent(motionEvent)) {
                    this.f10412x2.m6514d(AbstractC6317a.m14163g(motionEvent.getAction(), motionEvent.getActionMasked(), "motion event : action = ", ", mask = "), new Object[0]);
                    if (motionEvent.getAction() == 0) {
                        ScreenAiViewModel screenAiViewModelM5600R = m5600R();
                        C12266a c12266aM1523h = AbstractC0568v0.m1523h(screenAiViewModelM5600R);
                        C6237f c6237f = AbstractC0899k0.f3948a;
                        AbstractC0878d0.m2345C(c12266aM1523h, ExecutorC6236e.f27668c, null, new ScreenAiViewModel$onTouchDown$1(screenAiViewModelM5600R, null), 2);
                    }
                    loggerBase = this.f10412x2;
                    actionMasked = motionEvent.getActionMasked();
                    if (actionMasked == 0) {
                        this.f10388i4 = true;
                        this.f10378d4 = false;
                        cropHandlerViewController = this.f10393l3;
                        if (cropHandlerViewController == null && cropHandlerViewController.f11690o) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        this.f10390j4 = z9;
                        overlayViewController = this.f10391k3;
                        if (overlayViewController != null || overlayViewController.f12735a.f12706H.f12638l <= 0.0f) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        this.f10392k4 = z11;
                        if (overlayViewController != null || overlayViewController.f12735a.f12715e.f12599b == 2) {
                            z12 = false;
                        } else {
                            z12 = true;
                        }
                        this.f10394l4 = z12;
                    } else if (!this.f10388i4) {
                        TouchEventUtils.f12474a.getClass();
                        if (TouchEventUtils.m6107a(motionEvent)) {
                            this.f10388i4 = true;
                            this.f10378d4 = false;
                            cropHandlerViewController = this.f10393l3;
                            if (cropHandlerViewController == null) {
                                z9 = false;
                            } else {
                                z9 = false;
                            }
                            this.f10390j4 = z9;
                            overlayViewController = this.f10391k3;
                            if (overlayViewController != null) {
                                z11 = false;
                            } else {
                                z11 = false;
                            }
                            this.f10392k4 = z11;
                            if (overlayViewController != null) {
                                z12 = false;
                            } else {
                                z12 = false;
                            }
                            this.f10394l4 = z12;
                        }
                    }
                    if (actionMasked == 1) {
                        this.f10388i4 = false;
                    }
                    if (!this.f10378d4) {
                        TouchEventUtils.f12474a.getClass();
                        if (TouchEventUtils.m6107a(motionEvent)) {
                            this.f10378d4 = true;
                            m5585B();
                            overlayViewController5 = this.f10391k3;
                            if (overlayViewController5 != null) {
                                TouchTracker touchTracker = overlayViewController5.f12737c;
                                touchTracker.f12529b.clear();
                                touchTracker.f12530c.clear();
                                Path path = overlayViewController5.f12742h;
                                path.reset();
                                Path path2 = overlayViewController5.f12743i;
                                path2.reset();
                                overlayViewController5.f12735a.m6143b(path, path2);
                            }
                            m5598P().m5822a();
                            touchGestureScrollHandler = this.f10413x3;
                            if (touchGestureScrollHandler != null) {
                                AbstractC6405j.m14283k("touchGestureScrollHandler");
                                throw null;
                            }
                            touchGestureScrollHandler.f11390r = false;
                            m5602T().f11630r.clear();
                            if (this.f10394l4 && (overlayViewController8 = this.f10391k3) != null) {
                                overlayViewController8.m6147d();
                            }
                            if (this.f10392k4 && ((overlayViewController7 = this.f10391k3) == null || overlayViewController7.f12735a.f12706H.f12638l <= 0.0f)) {
                                loggerBase.mo6511c("Clear the selection a palm touch has already taken down", new Object[0]);
                                m5586C();
                                this.f10390j4 = false;
                            }
                            aiSelectMainLayoutBinding3 = this.f10377d3;
                            if (aiSelectMainLayoutBinding3 != null) {
                                AbstractC6405j.m14283k("binding");
                                throw null;
                            }
                            preInteractionView = aiSelectMainLayoutBinding3.f11951r2;
                            if (preInteractionView.getVisibility() == 4) {
                                preInteractionView.setVisibility(0);
                                loggerBase.mo6511c("Restore the contextual capsules a palm touch has hidden", new Object[0]);
                                aiSelectMainLayoutBinding4 = this.f10377d3;
                                if (aiSelectMainLayoutBinding4 != null) {
                                    AbstractC6405j.m14283k("binding");
                                    throw null;
                                }
                                if (aiSelectMainLayoutBinding4.f11951r2.m6166n() && !this.f10332G3 && (overlayViewController6 = this.f10391k3) != null) {
                                    overlayViewController6.m6151h();
                                }
                            }
                        }
                    }
                    if (!this.f10378d4) {
                        textExtractionViewModelM5603U = m5603U();
                        gestureStateManager = textExtractionViewModelM5603U.f11884c;
                        rune = Rune.f13043a;
                        rune.getClass();
                        if (Rune.m6393l()) {
                            if (textExtractionViewModelM5603U.m5943n()) {
                                gestureStateManager.getClass();
                                rune.getClass();
                                if (Rune.m6393l()) {
                                    z21 = gestureStateManager.f11341b instanceof GestureState.LazyTextExtractionPreparingState;
                                } else {
                                    z21 = false;
                                }
                                if (!z21) {
                                    gestureStateManager.f11341b = GestureState.LazyTextExtractionPreparingState.f11334a;
                                }
                            }
                            gestureStateManager.getClass();
                            rune.getClass();
                            if (Rune.m6393l()) {
                                z19 = gestureStateManager.f11341b instanceof GestureState.LazyTextExtractionPreparingState;
                            } else {
                                z19 = false;
                            }
                            if (z19) {
                                arrayList = gestureStateManager.f11340a;
                                if (arrayList == null && arrayList.isEmpty()) {
                                    PendingTouchHandler pendingTouchHandler = this.f10402p4;
                                    if (m5596N().f11341b instanceof GestureState.InitializeState) {
                                        z13 = true;
                                    } else {
                                        aiSelectMainLayoutBinding2 = this.f10377d3;
                                        if (aiSelectMainLayoutBinding2 != null) {
                                            AbstractC6405j.m14283k("binding");
                                            throw null;
                                        }
                                        aiSelectGuideText = aiSelectMainLayoutBinding2.f11944k2;
                                        AbstractC6405j.m14277e(aiSelectGuideText, "aiSelectGuideText");
                                        if (aiSelectGuideText.getVisibility() == 0) {
                                            z13 = true;
                                        } else {
                                            z13 = false;
                                        }
                                    }
                                    pendingTouchHandler.m5819a(motionEvent, z13);
                                    if (!(m5596N().f11341b instanceof GestureState.InitializeState)) {
                                        selectionHandlerM5602T = m5602T();
                                        loggerBase2 = selectionHandlerM5602T.f11615c;
                                        if (motionEvent.getAction() == 0) {
                                            selectionHandlerM5602T.f11636x = false;
                                            selectionHandlerM5602T.f11637y = motionEvent.getPointerId(0);
                                            selectionHandlerM5602T.f11638z = false;
                                        }
                                        if (selectionHandlerM5602T.f11638z) {
                                            if (motionEvent.getActionMasked() != 1) {
                                                selectionHandlerM5602T.f11638z = false;
                                            } else {
                                                selectionHandlerM5602T.f11638z = false;
                                            }
                                            bool = Boolean.TRUE;
                                        } else {
                                            if (motionEvent.getPointerCount() < 2) {
                                                th2 = null;
                                                bool = null;
                                            } else {
                                                textExtractionViewModel = selectionHandlerM5602T.f11618f;
                                                if (textExtractionViewModel != null) {
                                                    AbstractC6405j.m14283k("textExtractionViewModel");
                                                    throw null;
                                                }
                                                if (textExtractionViewModel.m5944o()) {
                                                    iFindPointerIndex = motionEvent.findPointerIndex(selectionHandlerM5602T.f11637y);
                                                    if (iFindPointerIndex < 0) {
                                                        bool = Boolean.TRUE;
                                                    } else {
                                                        if (motionEvent.getActionMasked() == 2) {
                                                            i11 = 2;
                                                        } else if (motionEvent.getActionMasked() == 3) {
                                                            i11 = 3;
                                                        } else {
                                                            if (motionEvent.getActionMasked() == 6) {
                                                            }
                                                            th2 = null;
                                                            bool = Boolean.TRUE;
                                                        }
                                                        textExtractionViewModel2 = selectionHandlerM5602T.f11618f;
                                                        if (textExtractionViewModel2 != null) {
                                                            AbstractC6405j.m14283k("textExtractionViewModel");
                                                            throw null;
                                                        }
                                                        RectF rectFM5938i2 = textExtractionViewModel2.m5938i();
                                                        th2 = null;
                                                        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), i11, motionEvent.getX(iFindPointerIndex) - rectFM5938i2.left, motionEvent.getY(iFindPointerIndex) - rectFM5938i2.top, motionEvent.getMetaState());
                                                        i12 = i11;
                                                        AbstractC6405j.m14277e(motionEventObtain, "obtain(...)");
                                                        selectionHandlerM5602T.m5887e(motionEventObtain);
                                                        if (i12 == 1) {
                                                            z14 = true;
                                                        } else {
                                                            z14 = false;
                                                        }
                                                        selectionHandlerM5602T.f11638z = z14;
                                                        bool = Boolean.TRUE;
                                                    }
                                                } else {
                                                    th2 = null;
                                                    bool = null;
                                                }
                                            }
                                            if (bool != null) {
                                                zBooleanValue = bool.booleanValue();
                                            } else {
                                                textExtractionViewModel3 = selectionHandlerM5602T.f11618f;
                                                if (textExtractionViewModel3 != null) {
                                                    AbstractC6405j.m14283k("textExtractionViewModel");
                                                    throw th2;
                                                }
                                                rectFM5938i = textExtractionViewModel3.m5938i();
                                                if (motionEvent.getAction() == 1) {
                                                    textExtractionViewModel4 = selectionHandlerM5602T.f11618f;
                                                    if (textExtractionViewModel4 != null) {
                                                        AbstractC6405j.m14283k("textExtractionViewModel");
                                                        throw th2;
                                                    }
                                                    if (textExtractionViewModel4.f11890j2) {
                                                        if (selectionHandlerM5602T.f11632t == 4) {
                                                            loggerBase2.m6514d("process text selection : is long press mode", new Object[0]);
                                                            z15 = true;
                                                        } else {
                                                            z15 = false;
                                                        }
                                                        if (selectionHandlerM5602T.f11636x) {
                                                            SelectionUtils.f11646a.getClass();
                                                            motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                            if (motionEventM5888a != null) {
                                                                zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                if (zM5887e) {
                                                                    gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                }
                                                                selectionHandlerM5602T.f11636x = zM5887e;
                                                                zBooleanValue = zM5887e;
                                                            } else {
                                                                selectionHandlerM5602T.f11636x = false;
                                                            }
                                                        } else {
                                                            if (motionEvent.getAction() == 0) {
                                                                SelectionUtils.f11646a.getClass();
                                                                if (rectFM5938i.contains(motionEvent.getX(), motionEvent.getY())) {
                                                                    SelectionUtils.f11646a.getClass();
                                                                    motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                                    if (motionEventM5888a != null) {
                                                                        zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                        if (zM5887e) {
                                                                            gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                        }
                                                                        selectionHandlerM5602T.f11636x = zM5887e;
                                                                        zBooleanValue = zM5887e;
                                                                    }
                                                                }
                                                                selectionHandlerM5602T.f11636x = false;
                                                            }
                                                            textExtractionViewModel5 = selectionHandlerM5602T.f11618f;
                                                            if (textExtractionViewModel5 != null) {
                                                                AbstractC6405j.m14283k("textExtractionViewModel");
                                                                throw th2;
                                                            }
                                                            textExtractionViewModel5.f11890j2 = z15;
                                                            selectionHandlerM5602T.f11636x = false;
                                                        }
                                                    } else {
                                                        loggerBase2.m6514d("process text selection : mode is not text selection", new Object[0]);
                                                    }
                                                    zBooleanValue = false;
                                                } else {
                                                    textExtractionViewModel4 = selectionHandlerM5602T.f11618f;
                                                    if (textExtractionViewModel4 != null) {
                                                        AbstractC6405j.m14283k("textExtractionViewModel");
                                                        throw th2;
                                                    }
                                                    if (textExtractionViewModel4.f11890j2) {
                                                        loggerBase2.m6514d("process text selection : mode is not text selection", new Object[0]);
                                                    } else {
                                                        if (selectionHandlerM5602T.f11632t == 4) {
                                                            loggerBase2.m6514d("process text selection : is long press mode", new Object[0]);
                                                            z15 = true;
                                                        } else {
                                                            z15 = false;
                                                        }
                                                        if (selectionHandlerM5602T.f11636x) {
                                                            SelectionUtils.f11646a.getClass();
                                                            motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                            if (motionEventM5888a != null) {
                                                                zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                if (zM5887e) {
                                                                    gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                }
                                                                selectionHandlerM5602T.f11636x = zM5887e;
                                                                zBooleanValue = zM5887e;
                                                            } else {
                                                                selectionHandlerM5602T.f11636x = false;
                                                            }
                                                        } else {
                                                            if (motionEvent.getAction() == 0) {
                                                                SelectionUtils.f11646a.getClass();
                                                                if (rectFM5938i.contains(motionEvent.getX(), motionEvent.getY())) {
                                                                    SelectionUtils.f11646a.getClass();
                                                                    motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                                    if (motionEventM5888a != null) {
                                                                        zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                        if (zM5887e) {
                                                                            gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                        }
                                                                        selectionHandlerM5602T.f11636x = zM5887e;
                                                                        zBooleanValue = zM5887e;
                                                                    }
                                                                }
                                                                selectionHandlerM5602T.f11636x = false;
                                                            }
                                                            textExtractionViewModel5 = selectionHandlerM5602T.f11618f;
                                                            if (textExtractionViewModel5 != null) {
                                                                AbstractC6405j.m14283k("textExtractionViewModel");
                                                                throw th2;
                                                            }
                                                            textExtractionViewModel5.f11890j2 = z15;
                                                            selectionHandlerM5602T.f11636x = false;
                                                        }
                                                    }
                                                    zBooleanValue = false;
                                                }
                                            }
                                            if (!zBooleanValue) {
                                                selectionHandlerM5602T2 = m5602T();
                                                if (selectionHandlerM5602T2.f11632t == 3) {
                                                    z16 = false;
                                                } else {
                                                    z16 = false;
                                                }
                                                if (!z16) {
                                                    if (((GestureDetector) this.f10400o4.getValue()).onTouchEvent(motionEvent)) {
                                                        if (motionEvent.getAction() != 1) {
                                                            z17 = true;
                                                        } else {
                                                            z17 = true;
                                                        }
                                                        if (z17) {
                                                            loggerBase3 = this.f10412x2;
                                                            if (motionEvent.getAction() != 3) {
                                                            }
                                                            if (motionEvent.getAction() != 6) {
                                                            }
                                                            if (m5602T().f11632t == 3) {
                                                                z18 = true;
                                                            } else {
                                                                z18 = false;
                                                            }
                                                            if (!z18) {
                                                                m5599Q().m5623f();
                                                                overlayViewController3 = this.f10391k3;
                                                                if (overlayViewController3 != null) {
                                                                    overlayViewController3.f12735a.shouldDrawRenderer = true;
                                                                }
                                                                if (m5602T().f11632t == 2) {
                                                                    cropBoundaryRectController = this.f10379e3;
                                                                    if (cropBoundaryRectController != null) {
                                                                        AbstractC6405j.m14283k("cropBoundaryRectController");
                                                                        throw th2;
                                                                    }
                                                                    CropBoundaryHolder cropBoundaryHolder = this.f10329F2;
                                                                    cropBoundaryRectController.m5891b(cropBoundaryHolder.f11653b, cropBoundaryHolder.f11652a, true);
                                                                    overlayViewController4 = this.f10391k3;
                                                                    if (overlayViewController4 != null) {
                                                                        OverlayView overlayView = overlayViewController4.f12735a;
                                                                        overlayView.f12717h2 = false;
                                                                        overlayView.invalidate();
                                                                    }
                                                                    m5602T().f11632t = 0;
                                                                    return true;
                                                                }
                                                                if (m5602T().f11632t != 4) {
                                                                    m5598P().m5822a();
                                                                    if (m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState) {
                                                                        loggerBase3.m6514d("Ignore touch down event because move is started in text selection area .", new Object[0]);
                                                                        m5596N().f11341b = GestureState.SelectedState.f11339a;
                                                                        return true;
                                                                    }
                                                                    m5591I().m5691i(m5596N());
                                                                    gestureState = m5596N().f11341b;
                                                                    if (gestureState instanceof GestureState.ResizedWithHandlerState) {
                                                                        selectionMethod = SelectionMethod.SELECTION_METHOD_RESIZE_HANDLER;
                                                                    } else if (gestureState instanceof GestureState.ResizedWithLineState) {
                                                                        selectionMethod = SelectionMethod.SELECTION_METHOD_RESIZE_LINE;
                                                                    } else if (gestureState instanceof GestureState.MovingSelectionAreaState) {
                                                                        selectionMethod = SelectionMethod.SELECTION_METHOD_MOVE;
                                                                    } else {
                                                                        selectionMethod = SelectionMethod.SELECTION_METHOD_DRAWING;
                                                                    }
                                                                    SelectionHandler.m5883c(m5602T(), motionEvent, selectionMethod);
                                                                    return true;
                                                                }
                                                            }
                                                        } else if (motionEvent.getAction() == 0) {
                                                            if (!(m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                                                                textExtractionViewHelper = m5603U().f11878Q;
                                                                if (textExtractionViewHelper != null) {
                                                                    AbstractC6405j.m14283k("textExtractionViewHelper");
                                                                    throw th2;
                                                                }
                                                                textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
                                                                str = "";
                                                                if (textExtractionDrawHelperWrapper != null) {
                                                                    str = selectedText;
                                                                }
                                                                textExtractionViewHelper.f11850l = str;
                                                                if (textExtractionDrawHelperWrapper != null) {
                                                                    textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
                                                                }
                                                                m5603U().m5940k();
                                                            }
                                                            m5585B();
                                                            aiSelectMainLayoutBinding = this.f10377d3;
                                                            if (aiSelectMainLayoutBinding != null) {
                                                                AbstractC6405j.m14283k("binding");
                                                                throw th2;
                                                            }
                                                            aiSelectMainLayoutBinding.f25716e.postDelayed(this.f10361V2, 120L);
                                                            overlayViewController2 = this.f10391k3;
                                                            if (overlayViewController2 != null) {
                                                                overlayViewController2.f12735a.m6142a();
                                                                return true;
                                                            }
                                                        }
                                                    } else if (motionEvent.getAction() == 0) {
                                                        if (!(m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                                                            textExtractionViewHelper = m5603U().f11878Q;
                                                            if (textExtractionViewHelper != null) {
                                                                AbstractC6405j.m14283k("textExtractionViewHelper");
                                                                throw th2;
                                                            }
                                                            textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
                                                            str = "";
                                                            if (textExtractionDrawHelperWrapper != null) {
                                                                str = selectedText;
                                                            }
                                                            textExtractionViewHelper.f11850l = str;
                                                            if (textExtractionDrawHelperWrapper != null) {
                                                                textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
                                                            }
                                                            m5603U().m5940k();
                                                        }
                                                        m5585B();
                                                        aiSelectMainLayoutBinding = this.f10377d3;
                                                        if (aiSelectMainLayoutBinding != null) {
                                                            AbstractC6405j.m14283k("binding");
                                                            throw th2;
                                                        }
                                                        aiSelectMainLayoutBinding.f25716e.postDelayed(this.f10361V2, 120L);
                                                        overlayViewController2 = this.f10391k3;
                                                        if (overlayViewController2 != null) {
                                                            overlayViewController2.f12735a.m6142a();
                                                            return true;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        th2 = null;
                                        if (bool != null) {
                                            zBooleanValue = bool.booleanValue();
                                        } else {
                                            textExtractionViewModel3 = selectionHandlerM5602T.f11618f;
                                            if (textExtractionViewModel3 != null) {
                                                AbstractC6405j.m14283k("textExtractionViewModel");
                                                throw th2;
                                            }
                                            rectFM5938i = textExtractionViewModel3.m5938i();
                                            if (motionEvent.getAction() == 1) {
                                                textExtractionViewModel4 = selectionHandlerM5602T.f11618f;
                                                if (textExtractionViewModel4 != null) {
                                                    AbstractC6405j.m14283k("textExtractionViewModel");
                                                    throw th2;
                                                }
                                                if (textExtractionViewModel4.f11890j2) {
                                                    loggerBase2.m6514d("process text selection : mode is not text selection", new Object[0]);
                                                } else {
                                                    if (selectionHandlerM5602T.f11632t == 4) {
                                                        loggerBase2.m6514d("process text selection : is long press mode", new Object[0]);
                                                        z15 = true;
                                                    } else {
                                                        z15 = false;
                                                    }
                                                    if (selectionHandlerM5602T.f11636x) {
                                                        SelectionUtils.f11646a.getClass();
                                                        motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                        if (motionEventM5888a != null) {
                                                            zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                            if (zM5887e) {
                                                                gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                            }
                                                            selectionHandlerM5602T.f11636x = zM5887e;
                                                            zBooleanValue = zM5887e;
                                                        } else {
                                                            selectionHandlerM5602T.f11636x = false;
                                                        }
                                                    } else {
                                                        if (motionEvent.getAction() == 0) {
                                                            SelectionUtils.f11646a.getClass();
                                                            if (rectFM5938i.contains(motionEvent.getX(), motionEvent.getY())) {
                                                                SelectionUtils.f11646a.getClass();
                                                                motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                                if (motionEventM5888a != null) {
                                                                    zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                    if (zM5887e) {
                                                                        gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                    }
                                                                    selectionHandlerM5602T.f11636x = zM5887e;
                                                                    zBooleanValue = zM5887e;
                                                                }
                                                            }
                                                            selectionHandlerM5602T.f11636x = false;
                                                        }
                                                        textExtractionViewModel5 = selectionHandlerM5602T.f11618f;
                                                        if (textExtractionViewModel5 != null) {
                                                            AbstractC6405j.m14283k("textExtractionViewModel");
                                                            throw th2;
                                                        }
                                                        textExtractionViewModel5.f11890j2 = z15;
                                                        selectionHandlerM5602T.f11636x = false;
                                                    }
                                                }
                                                zBooleanValue = false;
                                            } else {
                                                textExtractionViewModel4 = selectionHandlerM5602T.f11618f;
                                                if (textExtractionViewModel4 != null) {
                                                    AbstractC6405j.m14283k("textExtractionViewModel");
                                                    throw th2;
                                                }
                                                if (textExtractionViewModel4.f11890j2) {
                                                    loggerBase2.m6514d("process text selection : mode is not text selection", new Object[0]);
                                                } else {
                                                    if (selectionHandlerM5602T.f11632t == 4) {
                                                        loggerBase2.m6514d("process text selection : is long press mode", new Object[0]);
                                                        z15 = true;
                                                    } else {
                                                        z15 = false;
                                                    }
                                                    if (selectionHandlerM5602T.f11636x) {
                                                        SelectionUtils.f11646a.getClass();
                                                        motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                        if (motionEventM5888a != null) {
                                                            zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                            if (zM5887e) {
                                                                gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                            }
                                                            selectionHandlerM5602T.f11636x = zM5887e;
                                                            zBooleanValue = zM5887e;
                                                        } else {
                                                            selectionHandlerM5602T.f11636x = false;
                                                        }
                                                    } else {
                                                        if (motionEvent.getAction() == 0) {
                                                            SelectionUtils.f11646a.getClass();
                                                            if (rectFM5938i.contains(motionEvent.getX(), motionEvent.getY())) {
                                                                SelectionUtils.f11646a.getClass();
                                                                motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                                if (motionEventM5888a != null) {
                                                                    zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                    if (zM5887e) {
                                                                        gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                    }
                                                                    selectionHandlerM5602T.f11636x = zM5887e;
                                                                    zBooleanValue = zM5887e;
                                                                }
                                                            }
                                                            selectionHandlerM5602T.f11636x = false;
                                                        }
                                                        textExtractionViewModel5 = selectionHandlerM5602T.f11618f;
                                                        if (textExtractionViewModel5 != null) {
                                                            AbstractC6405j.m14283k("textExtractionViewModel");
                                                            throw th2;
                                                        }
                                                        textExtractionViewModel5.f11890j2 = z15;
                                                        selectionHandlerM5602T.f11636x = false;
                                                    }
                                                }
                                                zBooleanValue = false;
                                            }
                                        }
                                        if (!zBooleanValue) {
                                            selectionHandlerM5602T2 = m5602T();
                                            if (selectionHandlerM5602T2.f11632t == 3) {
                                                z16 = false;
                                            } else {
                                                z16 = false;
                                            }
                                            if (!z16) {
                                                if (((GestureDetector) this.f10400o4.getValue()).onTouchEvent(motionEvent)) {
                                                    if (motionEvent.getAction() != 1) {
                                                        z17 = true;
                                                    } else {
                                                        z17 = true;
                                                    }
                                                    if (z17) {
                                                        loggerBase3 = this.f10412x2;
                                                        if (motionEvent.getAction() != 3) {
                                                        }
                                                        if (motionEvent.getAction() != 6) {
                                                        }
                                                        if (m5602T().f11632t == 3) {
                                                            z18 = true;
                                                        } else {
                                                            z18 = false;
                                                        }
                                                        if (!z18) {
                                                            m5599Q().m5623f();
                                                            overlayViewController3 = this.f10391k3;
                                                            if (overlayViewController3 != null) {
                                                                overlayViewController3.f12735a.shouldDrawRenderer = true;
                                                            }
                                                            if (m5602T().f11632t == 2) {
                                                                cropBoundaryRectController = this.f10379e3;
                                                                if (cropBoundaryRectController != null) {
                                                                    AbstractC6405j.m14283k("cropBoundaryRectController");
                                                                    throw th2;
                                                                }
                                                                CropBoundaryHolder cropBoundaryHolder2 = this.f10329F2;
                                                                cropBoundaryRectController.m5891b(cropBoundaryHolder2.f11653b, cropBoundaryHolder2.f11652a, true);
                                                                overlayViewController4 = this.f10391k3;
                                                                if (overlayViewController4 != null) {
                                                                    OverlayView overlayView2 = overlayViewController4.f12735a;
                                                                    overlayView2.f12717h2 = false;
                                                                    overlayView2.invalidate();
                                                                }
                                                                m5602T().f11632t = 0;
                                                                return true;
                                                            }
                                                            if (m5602T().f11632t != 4) {
                                                                m5598P().m5822a();
                                                                if (m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState) {
                                                                    loggerBase3.m6514d("Ignore touch down event because move is started in text selection area .", new Object[0]);
                                                                    m5596N().f11341b = GestureState.SelectedState.f11339a;
                                                                    return true;
                                                                }
                                                                m5591I().m5691i(m5596N());
                                                                gestureState = m5596N().f11341b;
                                                                if (gestureState instanceof GestureState.ResizedWithHandlerState) {
                                                                    selectionMethod = SelectionMethod.SELECTION_METHOD_RESIZE_HANDLER;
                                                                } else if (gestureState instanceof GestureState.ResizedWithLineState) {
                                                                    selectionMethod = SelectionMethod.SELECTION_METHOD_RESIZE_LINE;
                                                                } else if (gestureState instanceof GestureState.MovingSelectionAreaState) {
                                                                    selectionMethod = SelectionMethod.SELECTION_METHOD_MOVE;
                                                                } else {
                                                                    selectionMethod = SelectionMethod.SELECTION_METHOD_DRAWING;
                                                                }
                                                                SelectionHandler.m5883c(m5602T(), motionEvent, selectionMethod);
                                                                return true;
                                                            }
                                                        }
                                                    } else if (motionEvent.getAction() == 0) {
                                                        if (!(m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                                                            textExtractionViewHelper = m5603U().f11878Q;
                                                            if (textExtractionViewHelper != null) {
                                                                AbstractC6405j.m14283k("textExtractionViewHelper");
                                                                throw th2;
                                                            }
                                                            textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
                                                            str = "";
                                                            if (textExtractionDrawHelperWrapper != null) {
                                                                str = selectedText;
                                                            }
                                                            textExtractionViewHelper.f11850l = str;
                                                            if (textExtractionDrawHelperWrapper != null) {
                                                                textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
                                                            }
                                                            m5603U().m5940k();
                                                        }
                                                        m5585B();
                                                        aiSelectMainLayoutBinding = this.f10377d3;
                                                        if (aiSelectMainLayoutBinding != null) {
                                                            AbstractC6405j.m14283k("binding");
                                                            throw th2;
                                                        }
                                                        aiSelectMainLayoutBinding.f25716e.postDelayed(this.f10361V2, 120L);
                                                        overlayViewController2 = this.f10391k3;
                                                        if (overlayViewController2 != null) {
                                                            overlayViewController2.f12735a.m6142a();
                                                            return true;
                                                        }
                                                    }
                                                } else if (motionEvent.getAction() == 0) {
                                                    if (!(m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                                                        textExtractionViewHelper = m5603U().f11878Q;
                                                        if (textExtractionViewHelper != null) {
                                                            AbstractC6405j.m14283k("textExtractionViewHelper");
                                                            throw th2;
                                                        }
                                                        textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
                                                        str = "";
                                                        if (textExtractionDrawHelperWrapper != null) {
                                                            str = selectedText;
                                                        }
                                                        textExtractionViewHelper.f11850l = str;
                                                        if (textExtractionDrawHelperWrapper != null) {
                                                            textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
                                                        }
                                                        m5603U().m5940k();
                                                    }
                                                    m5585B();
                                                    aiSelectMainLayoutBinding = this.f10377d3;
                                                    if (aiSelectMainLayoutBinding != null) {
                                                        AbstractC6405j.m14283k("binding");
                                                        throw th2;
                                                    }
                                                    aiSelectMainLayoutBinding.f25716e.postDelayed(this.f10361V2, 120L);
                                                    overlayViewController2 = this.f10391k3;
                                                    if (overlayViewController2 != null) {
                                                        overlayViewController2.f12735a.m6142a();
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        if (((Number) it.next()).longValue() == motionEvent.getDownTime()) {
                                            if (motionEvent.getAction() != 1 || motionEvent.getAction() == 3) {
                                                gestureStateManager.f11340a.remove(Long.valueOf(motionEvent.getDownTime()));
                                                return true;
                                            }
                                        }
                                    }
                                    PendingTouchHandler pendingTouchHandler2 = this.f10402p4;
                                    if (m5596N().f11341b instanceof GestureState.InitializeState) {
                                        z13 = true;
                                    } else {
                                        aiSelectMainLayoutBinding2 = this.f10377d3;
                                        if (aiSelectMainLayoutBinding2 != null) {
                                            AbstractC6405j.m14283k("binding");
                                            throw null;
                                        }
                                        aiSelectGuideText = aiSelectMainLayoutBinding2.f11944k2;
                                        AbstractC6405j.m14277e(aiSelectGuideText, "aiSelectGuideText");
                                        if (aiSelectGuideText.getVisibility() == 0) {
                                            z13 = true;
                                        } else {
                                            z13 = false;
                                        }
                                    }
                                    pendingTouchHandler2.m5819a(motionEvent, z13);
                                    if (!(m5596N().f11341b instanceof GestureState.InitializeState)) {
                                        selectionHandlerM5602T = m5602T();
                                        loggerBase2 = selectionHandlerM5602T.f11615c;
                                        if (motionEvent.getAction() == 0) {
                                            selectionHandlerM5602T.f11636x = false;
                                            selectionHandlerM5602T.f11637y = motionEvent.getPointerId(0);
                                            selectionHandlerM5602T.f11638z = false;
                                        }
                                        if (selectionHandlerM5602T.f11638z) {
                                            if (motionEvent.getActionMasked() != 1 || motionEvent.getActionMasked() == 3) {
                                                selectionHandlerM5602T.f11638z = false;
                                            }
                                            bool = Boolean.TRUE;
                                        } else {
                                            if (motionEvent.getPointerCount() < 2) {
                                                th2 = null;
                                                bool = null;
                                            } else {
                                                textExtractionViewModel = selectionHandlerM5602T.f11618f;
                                                if (textExtractionViewModel != null) {
                                                    AbstractC6405j.m14283k("textExtractionViewModel");
                                                    throw null;
                                                }
                                                if (textExtractionViewModel.m5944o()) {
                                                    th2 = null;
                                                    bool = null;
                                                } else {
                                                    iFindPointerIndex = motionEvent.findPointerIndex(selectionHandlerM5602T.f11637y);
                                                    if (iFindPointerIndex < 0) {
                                                        bool = Boolean.TRUE;
                                                    } else {
                                                        if (motionEvent.getActionMasked() == 2) {
                                                            i11 = 2;
                                                        } else if (motionEvent.getActionMasked() == 3) {
                                                            i11 = 3;
                                                        } else if (motionEvent.getActionMasked() == 6 || motionEvent.getActionIndex() != iFindPointerIndex) {
                                                            th2 = null;
                                                            bool = Boolean.TRUE;
                                                        } else {
                                                            i11 = 1;
                                                        }
                                                        textExtractionViewModel2 = selectionHandlerM5602T.f11618f;
                                                        if (textExtractionViewModel2 != null) {
                                                            AbstractC6405j.m14283k("textExtractionViewModel");
                                                            throw null;
                                                        }
                                                        RectF rectFM5938i3 = textExtractionViewModel2.m5938i();
                                                        th2 = null;
                                                        MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), i11, motionEvent.getX(iFindPointerIndex) - rectFM5938i3.left, motionEvent.getY(iFindPointerIndex) - rectFM5938i3.top, motionEvent.getMetaState());
                                                        i12 = i11;
                                                        AbstractC6405j.m14277e(motionEventObtain2, "obtain(...)");
                                                        selectionHandlerM5602T.m5887e(motionEventObtain2);
                                                        if (i12 == 1) {
                                                            z14 = true;
                                                        } else {
                                                            z14 = false;
                                                        }
                                                        selectionHandlerM5602T.f11638z = z14;
                                                        bool = Boolean.TRUE;
                                                    }
                                                }
                                            }
                                            if (bool != null) {
                                                zBooleanValue = bool.booleanValue();
                                            } else {
                                                textExtractionViewModel3 = selectionHandlerM5602T.f11618f;
                                                if (textExtractionViewModel3 != null) {
                                                    AbstractC6405j.m14283k("textExtractionViewModel");
                                                    throw th2;
                                                }
                                                rectFM5938i = textExtractionViewModel3.m5938i();
                                                if (motionEvent.getAction() == 1 || (gestureStateManager3 = selectionHandlerM5602T.f11626n) == null || !(gestureStateManager3.f11341b instanceof GestureState.SelectedState)) {
                                                    textExtractionViewModel4 = selectionHandlerM5602T.f11618f;
                                                    if (textExtractionViewModel4 != null) {
                                                        AbstractC6405j.m14283k("textExtractionViewModel");
                                                        throw th2;
                                                    }
                                                    if (textExtractionViewModel4.f11890j2) {
                                                        loggerBase2.m6514d("process text selection : mode is not text selection", new Object[0]);
                                                    } else {
                                                        if (selectionHandlerM5602T.f11632t == 4) {
                                                            loggerBase2.m6514d("process text selection : is long press mode", new Object[0]);
                                                            z15 = true;
                                                        } else {
                                                            z15 = false;
                                                        }
                                                        if (selectionHandlerM5602T.f11636x) {
                                                            SelectionUtils.f11646a.getClass();
                                                            motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                            if (motionEventM5888a != null) {
                                                                zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                if (zM5887e && (gestureStateManager2 = selectionHandlerM5602T.f11626n) != null) {
                                                                    gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                }
                                                                selectionHandlerM5602T.f11636x = zM5887e;
                                                                zBooleanValue = zM5887e;
                                                            } else {
                                                                selectionHandlerM5602T.f11636x = false;
                                                            }
                                                        } else {
                                                            if (motionEvent.getAction() == 0) {
                                                                SelectionUtils.f11646a.getClass();
                                                                if (rectFM5938i.contains(motionEvent.getX(), motionEvent.getY())) {
                                                                    SelectionUtils.f11646a.getClass();
                                                                    motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                                    if (motionEventM5888a != null) {
                                                                        zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                        if (zM5887e) {
                                                                            gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                        }
                                                                        selectionHandlerM5602T.f11636x = zM5887e;
                                                                        zBooleanValue = zM5887e;
                                                                    }
                                                                }
                                                                selectionHandlerM5602T.f11636x = false;
                                                            }
                                                            textExtractionViewModel5 = selectionHandlerM5602T.f11618f;
                                                            if (textExtractionViewModel5 != null) {
                                                                AbstractC6405j.m14283k("textExtractionViewModel");
                                                                throw th2;
                                                            }
                                                            textExtractionViewModel5.f11890j2 = z15;
                                                            selectionHandlerM5602T.f11636x = false;
                                                        }
                                                    }
                                                    zBooleanValue = false;
                                                } else {
                                                    SelectionUtils.f11646a.getClass();
                                                    if (rectFM5938i.contains(motionEvent.getX(), motionEvent.getY())) {
                                                        MotionEvent motionEventM5888a2 = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                        if (motionEventM5888a2 != null) {
                                                            selectionHandlerM5602T.m5887e(motionEventM5888a2);
                                                        }
                                                    } else {
                                                        textExtractionViewModel4 = selectionHandlerM5602T.f11618f;
                                                        if (textExtractionViewModel4 != null) {
                                                            AbstractC6405j.m14283k("textExtractionViewModel");
                                                            throw th2;
                                                        }
                                                        if (textExtractionViewModel4.f11890j2) {
                                                            loggerBase2.m6514d("process text selection : mode is not text selection", new Object[0]);
                                                        } else {
                                                            if (selectionHandlerM5602T.f11632t == 4) {
                                                                loggerBase2.m6514d("process text selection : is long press mode", new Object[0]);
                                                                z15 = true;
                                                            } else {
                                                                z15 = false;
                                                            }
                                                            if (selectionHandlerM5602T.f11636x) {
                                                                SelectionUtils.f11646a.getClass();
                                                                motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                                if (motionEventM5888a != null) {
                                                                    zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                    if (zM5887e) {
                                                                        gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                    }
                                                                    selectionHandlerM5602T.f11636x = zM5887e;
                                                                    zBooleanValue = zM5887e;
                                                                } else {
                                                                    selectionHandlerM5602T.f11636x = false;
                                                                }
                                                            } else {
                                                                if (motionEvent.getAction() == 0) {
                                                                    SelectionUtils.f11646a.getClass();
                                                                    if (rectFM5938i.contains(motionEvent.getX(), motionEvent.getY())) {
                                                                        SelectionUtils.f11646a.getClass();
                                                                        motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                                        if (motionEventM5888a != null) {
                                                                            zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                            if (zM5887e) {
                                                                                gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                            }
                                                                            selectionHandlerM5602T.f11636x = zM5887e;
                                                                            zBooleanValue = zM5887e;
                                                                        }
                                                                    }
                                                                    selectionHandlerM5602T.f11636x = false;
                                                                }
                                                                textExtractionViewModel5 = selectionHandlerM5602T.f11618f;
                                                                if (textExtractionViewModel5 != null) {
                                                                    AbstractC6405j.m14283k("textExtractionViewModel");
                                                                    throw th2;
                                                                }
                                                                textExtractionViewModel5.f11890j2 = z15;
                                                                selectionHandlerM5602T.f11636x = false;
                                                            }
                                                        }
                                                    }
                                                    zBooleanValue = false;
                                                }
                                            }
                                            if (!zBooleanValue) {
                                                selectionHandlerM5602T2 = m5602T();
                                                if (selectionHandlerM5602T2.f11632t == 3 || !selectionHandlerM5602T2.f11614b.f11653b.contains(motionEvent.getX(), motionEvent.getY())) {
                                                    z16 = false;
                                                } else {
                                                    z16 = true;
                                                }
                                                if (!z16) {
                                                    if (((GestureDetector) this.f10400o4.getValue()).onTouchEvent(motionEvent)) {
                                                        if (motionEvent.getAction() != 1 || motionEvent.getAction() == 3) {
                                                            z17 = true;
                                                        } else {
                                                            z17 = false;
                                                        }
                                                        if (z17) {
                                                            loggerBase3 = this.f10412x2;
                                                            if (motionEvent.getAction() != 3 && (motionEvent.getFlags() & 32) == 32) {
                                                                loggerBase3.mo6511c("cancel event was occurred due to unintentional touch event (palm touch, grip device)", new Object[0]);
                                                                m5598P().m5822a();
                                                                OverlayViewController overlayViewController9 = this.f10391k3;
                                                                if (overlayViewController9 != null) {
                                                                    overlayViewController9.m6152i();
                                                                }
                                                                m5596N().f11341b = GestureState.IdleState.f11331a;
                                                                return true;
                                                            }
                                                            if (motionEvent.getAction() != 6 && (motionEvent.getFlags() & 32) == 32) {
                                                                loggerBase3.mo6511c("cancel event was occurred by multiple touch event", new Object[0]);
                                                                m5598P().m5822a();
                                                                OverlayViewController overlayViewController10 = this.f10391k3;
                                                                if (overlayViewController10 != null) {
                                                                    overlayViewController10.m6152i();
                                                                }
                                                                m5596N().f11341b = GestureState.IdleState.f11331a;
                                                                return true;
                                                            }
                                                            if (m5602T().f11632t == 3) {
                                                                z18 = true;
                                                            } else {
                                                                z18 = false;
                                                            }
                                                            if (!z18) {
                                                                m5599Q().m5623f();
                                                                overlayViewController3 = this.f10391k3;
                                                                if (overlayViewController3 != null) {
                                                                    overlayViewController3.f12735a.shouldDrawRenderer = true;
                                                                }
                                                                if (m5602T().f11632t == 2) {
                                                                    cropBoundaryRectController = this.f10379e3;
                                                                    if (cropBoundaryRectController != null) {
                                                                        AbstractC6405j.m14283k("cropBoundaryRectController");
                                                                        throw th2;
                                                                    }
                                                                    CropBoundaryHolder cropBoundaryHolder3 = this.f10329F2;
                                                                    cropBoundaryRectController.m5891b(cropBoundaryHolder3.f11653b, cropBoundaryHolder3.f11652a, true);
                                                                    overlayViewController4 = this.f10391k3;
                                                                    if (overlayViewController4 != null) {
                                                                        OverlayView overlayView3 = overlayViewController4.f12735a;
                                                                        overlayView3.f12717h2 = false;
                                                                        overlayView3.invalidate();
                                                                    }
                                                                    m5602T().f11632t = 0;
                                                                    return true;
                                                                }
                                                                if (m5602T().f11632t != 4) {
                                                                    m5598P().m5822a();
                                                                    if (m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState) {
                                                                        loggerBase3.m6514d("Ignore touch down event because move is started in text selection area .", new Object[0]);
                                                                        m5596N().f11341b = GestureState.SelectedState.f11339a;
                                                                        return true;
                                                                    }
                                                                    m5591I().m5691i(m5596N());
                                                                    gestureState = m5596N().f11341b;
                                                                    if (gestureState instanceof GestureState.ResizedWithHandlerState) {
                                                                        selectionMethod = SelectionMethod.SELECTION_METHOD_RESIZE_HANDLER;
                                                                    } else if (gestureState instanceof GestureState.ResizedWithLineState) {
                                                                        selectionMethod = SelectionMethod.SELECTION_METHOD_RESIZE_LINE;
                                                                    } else if (gestureState instanceof GestureState.MovingSelectionAreaState) {
                                                                        selectionMethod = SelectionMethod.SELECTION_METHOD_MOVE;
                                                                    } else {
                                                                        selectionMethod = SelectionMethod.SELECTION_METHOD_DRAWING;
                                                                    }
                                                                    SelectionHandler.m5883c(m5602T(), motionEvent, selectionMethod);
                                                                    return true;
                                                                }
                                                            }
                                                        } else if (motionEvent.getAction() == 0) {
                                                            if (!(m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                                                                textExtractionViewHelper = m5603U().f11878Q;
                                                                if (textExtractionViewHelper != null) {
                                                                    AbstractC6405j.m14283k("textExtractionViewHelper");
                                                                    throw th2;
                                                                }
                                                                textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
                                                                str = "";
                                                                if (textExtractionDrawHelperWrapper != null) {
                                                                    str = selectedText;
                                                                }
                                                                textExtractionViewHelper.f11850l = str;
                                                                if (textExtractionDrawHelperWrapper != null) {
                                                                    textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
                                                                }
                                                                m5603U().m5940k();
                                                            }
                                                            m5585B();
                                                            aiSelectMainLayoutBinding = this.f10377d3;
                                                            if (aiSelectMainLayoutBinding != null) {
                                                                AbstractC6405j.m14283k("binding");
                                                                throw th2;
                                                            }
                                                            aiSelectMainLayoutBinding.f25716e.postDelayed(this.f10361V2, 120L);
                                                            overlayViewController2 = this.f10391k3;
                                                            if (overlayViewController2 != null) {
                                                                overlayViewController2.f12735a.m6142a();
                                                                return true;
                                                            }
                                                        }
                                                    } else if (motionEvent.getAction() == 0) {
                                                        if (!(m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                                                            textExtractionViewHelper = m5603U().f11878Q;
                                                            if (textExtractionViewHelper != null) {
                                                                AbstractC6405j.m14283k("textExtractionViewHelper");
                                                                throw th2;
                                                            }
                                                            textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
                                                            str = "";
                                                            if (textExtractionDrawHelperWrapper != null && (textExtractionDrawHelper = (TextExtractionDrawHelper) AbstractC10315y5.m19571a(textExtractionDrawHelperWrapper.f13442a)) != null && (selectedText = textExtractionDrawHelper.getSelectedText()) != null) {
                                                                str = selectedText;
                                                            }
                                                            textExtractionViewHelper.f11850l = str;
                                                            if (textExtractionDrawHelperWrapper != null) {
                                                                textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
                                                            }
                                                            m5603U().m5940k();
                                                        }
                                                        m5585B();
                                                        aiSelectMainLayoutBinding = this.f10377d3;
                                                        if (aiSelectMainLayoutBinding != null) {
                                                            AbstractC6405j.m14283k("binding");
                                                            throw th2;
                                                        }
                                                        aiSelectMainLayoutBinding.f25716e.postDelayed(this.f10361V2, 120L);
                                                        overlayViewController2 = this.f10391k3;
                                                        if (overlayViewController2 != null) {
                                                            overlayViewController2.f12735a.m6142a();
                                                            return true;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        th2 = null;
                                        if (bool != null) {
                                            zBooleanValue = bool.booleanValue();
                                        } else {
                                            textExtractionViewModel3 = selectionHandlerM5602T.f11618f;
                                            if (textExtractionViewModel3 != null) {
                                                AbstractC6405j.m14283k("textExtractionViewModel");
                                                throw th2;
                                            }
                                            rectFM5938i = textExtractionViewModel3.m5938i();
                                            if (motionEvent.getAction() == 1) {
                                                textExtractionViewModel4 = selectionHandlerM5602T.f11618f;
                                                if (textExtractionViewModel4 != null) {
                                                    AbstractC6405j.m14283k("textExtractionViewModel");
                                                    throw th2;
                                                }
                                                if (textExtractionViewModel4.f11890j2) {
                                                    loggerBase2.m6514d("process text selection : mode is not text selection", new Object[0]);
                                                } else {
                                                    if (selectionHandlerM5602T.f11632t == 4) {
                                                        loggerBase2.m6514d("process text selection : is long press mode", new Object[0]);
                                                        z15 = true;
                                                    } else {
                                                        z15 = false;
                                                    }
                                                    if (selectionHandlerM5602T.f11636x) {
                                                        SelectionUtils.f11646a.getClass();
                                                        motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                        if (motionEventM5888a != null) {
                                                            zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                            if (zM5887e) {
                                                                gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                            }
                                                            selectionHandlerM5602T.f11636x = zM5887e;
                                                            zBooleanValue = zM5887e;
                                                        } else {
                                                            selectionHandlerM5602T.f11636x = false;
                                                        }
                                                    } else {
                                                        if (motionEvent.getAction() == 0) {
                                                            SelectionUtils.f11646a.getClass();
                                                            if (rectFM5938i.contains(motionEvent.getX(), motionEvent.getY())) {
                                                                SelectionUtils.f11646a.getClass();
                                                                motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                                if (motionEventM5888a != null) {
                                                                    zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                    if (zM5887e) {
                                                                        gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                    }
                                                                    selectionHandlerM5602T.f11636x = zM5887e;
                                                                    zBooleanValue = zM5887e;
                                                                }
                                                            }
                                                            selectionHandlerM5602T.f11636x = false;
                                                        }
                                                        textExtractionViewModel5 = selectionHandlerM5602T.f11618f;
                                                        if (textExtractionViewModel5 != null) {
                                                            AbstractC6405j.m14283k("textExtractionViewModel");
                                                            throw th2;
                                                        }
                                                        textExtractionViewModel5.f11890j2 = z15;
                                                        selectionHandlerM5602T.f11636x = false;
                                                    }
                                                }
                                                zBooleanValue = false;
                                            } else {
                                                textExtractionViewModel4 = selectionHandlerM5602T.f11618f;
                                                if (textExtractionViewModel4 != null) {
                                                    AbstractC6405j.m14283k("textExtractionViewModel");
                                                    throw th2;
                                                }
                                                if (textExtractionViewModel4.f11890j2) {
                                                    loggerBase2.m6514d("process text selection : mode is not text selection", new Object[0]);
                                                } else {
                                                    if (selectionHandlerM5602T.f11632t == 4) {
                                                        loggerBase2.m6514d("process text selection : is long press mode", new Object[0]);
                                                        z15 = true;
                                                    } else {
                                                        z15 = false;
                                                    }
                                                    if (selectionHandlerM5602T.f11636x) {
                                                        SelectionUtils.f11646a.getClass();
                                                        motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                        if (motionEventM5888a != null) {
                                                            zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                            if (zM5887e) {
                                                                gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                            }
                                                            selectionHandlerM5602T.f11636x = zM5887e;
                                                            zBooleanValue = zM5887e;
                                                        } else {
                                                            selectionHandlerM5602T.f11636x = false;
                                                        }
                                                    } else {
                                                        if (motionEvent.getAction() == 0) {
                                                            SelectionUtils.f11646a.getClass();
                                                            if (rectFM5938i.contains(motionEvent.getX(), motionEvent.getY())) {
                                                                SelectionUtils.f11646a.getClass();
                                                                motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                                if (motionEventM5888a != null) {
                                                                    zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                    if (zM5887e) {
                                                                        gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                    }
                                                                    selectionHandlerM5602T.f11636x = zM5887e;
                                                                    zBooleanValue = zM5887e;
                                                                }
                                                            }
                                                            selectionHandlerM5602T.f11636x = false;
                                                        }
                                                        textExtractionViewModel5 = selectionHandlerM5602T.f11618f;
                                                        if (textExtractionViewModel5 != null) {
                                                            AbstractC6405j.m14283k("textExtractionViewModel");
                                                            throw th2;
                                                        }
                                                        textExtractionViewModel5.f11890j2 = z15;
                                                        selectionHandlerM5602T.f11636x = false;
                                                    }
                                                }
                                                zBooleanValue = false;
                                            }
                                        }
                                        if (!zBooleanValue) {
                                            selectionHandlerM5602T2 = m5602T();
                                            if (selectionHandlerM5602T2.f11632t == 3) {
                                                z16 = false;
                                            } else {
                                                z16 = false;
                                            }
                                            if (!z16) {
                                                if (((GestureDetector) this.f10400o4.getValue()).onTouchEvent(motionEvent)) {
                                                    if (motionEvent.getAction() != 1) {
                                                        z17 = true;
                                                    } else {
                                                        z17 = true;
                                                    }
                                                    if (z17) {
                                                        loggerBase3 = this.f10412x2;
                                                        if (motionEvent.getAction() != 3) {
                                                        }
                                                        if (motionEvent.getAction() != 6) {
                                                        }
                                                        if (m5602T().f11632t == 3) {
                                                            z18 = true;
                                                        } else {
                                                            z18 = false;
                                                        }
                                                        if (!z18) {
                                                            m5599Q().m5623f();
                                                            overlayViewController3 = this.f10391k3;
                                                            if (overlayViewController3 != null) {
                                                                overlayViewController3.f12735a.shouldDrawRenderer = true;
                                                            }
                                                            if (m5602T().f11632t == 2) {
                                                                cropBoundaryRectController = this.f10379e3;
                                                                if (cropBoundaryRectController != null) {
                                                                    AbstractC6405j.m14283k("cropBoundaryRectController");
                                                                    throw th2;
                                                                }
                                                                CropBoundaryHolder cropBoundaryHolder4 = this.f10329F2;
                                                                cropBoundaryRectController.m5891b(cropBoundaryHolder4.f11653b, cropBoundaryHolder4.f11652a, true);
                                                                overlayViewController4 = this.f10391k3;
                                                                if (overlayViewController4 != null) {
                                                                    OverlayView overlayView4 = overlayViewController4.f12735a;
                                                                    overlayView4.f12717h2 = false;
                                                                    overlayView4.invalidate();
                                                                }
                                                                m5602T().f11632t = 0;
                                                                return true;
                                                            }
                                                            if (m5602T().f11632t != 4) {
                                                                m5598P().m5822a();
                                                                if (m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState) {
                                                                    loggerBase3.m6514d("Ignore touch down event because move is started in text selection area .", new Object[0]);
                                                                    m5596N().f11341b = GestureState.SelectedState.f11339a;
                                                                    return true;
                                                                }
                                                                m5591I().m5691i(m5596N());
                                                                gestureState = m5596N().f11341b;
                                                                if (gestureState instanceof GestureState.ResizedWithHandlerState) {
                                                                    selectionMethod = SelectionMethod.SELECTION_METHOD_RESIZE_HANDLER;
                                                                } else if (gestureState instanceof GestureState.ResizedWithLineState) {
                                                                    selectionMethod = SelectionMethod.SELECTION_METHOD_RESIZE_LINE;
                                                                } else if (gestureState instanceof GestureState.MovingSelectionAreaState) {
                                                                    selectionMethod = SelectionMethod.SELECTION_METHOD_MOVE;
                                                                } else {
                                                                    selectionMethod = SelectionMethod.SELECTION_METHOD_DRAWING;
                                                                }
                                                                SelectionHandler.m5883c(m5602T(), motionEvent, selectionMethod);
                                                                return true;
                                                            }
                                                        }
                                                    } else if (motionEvent.getAction() == 0) {
                                                        if (!(m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                                                            textExtractionViewHelper = m5603U().f11878Q;
                                                            if (textExtractionViewHelper != null) {
                                                                AbstractC6405j.m14283k("textExtractionViewHelper");
                                                                throw th2;
                                                            }
                                                            textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
                                                            str = "";
                                                            if (textExtractionDrawHelperWrapper != null) {
                                                                str = selectedText;
                                                            }
                                                            textExtractionViewHelper.f11850l = str;
                                                            if (textExtractionDrawHelperWrapper != null) {
                                                                textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
                                                            }
                                                            m5603U().m5940k();
                                                        }
                                                        m5585B();
                                                        aiSelectMainLayoutBinding = this.f10377d3;
                                                        if (aiSelectMainLayoutBinding != null) {
                                                            AbstractC6405j.m14283k("binding");
                                                            throw th2;
                                                        }
                                                        aiSelectMainLayoutBinding.f25716e.postDelayed(this.f10361V2, 120L);
                                                        overlayViewController2 = this.f10391k3;
                                                        if (overlayViewController2 != null) {
                                                            overlayViewController2.f12735a.m6142a();
                                                            return true;
                                                        }
                                                    }
                                                } else if (motionEvent.getAction() == 0) {
                                                    if (!(m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                                                        textExtractionViewHelper = m5603U().f11878Q;
                                                        if (textExtractionViewHelper != null) {
                                                            AbstractC6405j.m14283k("textExtractionViewHelper");
                                                            throw th2;
                                                        }
                                                        textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
                                                        str = "";
                                                        if (textExtractionDrawHelperWrapper != null) {
                                                            str = selectedText;
                                                        }
                                                        textExtractionViewHelper.f11850l = str;
                                                        if (textExtractionDrawHelperWrapper != null) {
                                                            textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
                                                        }
                                                        m5603U().m5940k();
                                                    }
                                                    m5585B();
                                                    aiSelectMainLayoutBinding = this.f10377d3;
                                                    if (aiSelectMainLayoutBinding != null) {
                                                        AbstractC6405j.m14283k("binding");
                                                        throw th2;
                                                    }
                                                    aiSelectMainLayoutBinding.f25716e.postDelayed(this.f10361V2, 120L);
                                                    overlayViewController2 = this.f10391k3;
                                                    if (overlayViewController2 != null) {
                                                        overlayViewController2.f12735a.m6142a();
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (motionEvent.getAction() == 0) {
                                gestureStateManager.f11340a.add(Long.valueOf(motionEvent.getDownTime()));
                                return true;
                            }
                        } else {
                            PendingTouchHandler pendingTouchHandler3 = this.f10402p4;
                            if (m5596N().f11341b instanceof GestureState.InitializeState) {
                                z13 = true;
                            } else {
                                aiSelectMainLayoutBinding2 = this.f10377d3;
                                if (aiSelectMainLayoutBinding2 != null) {
                                    AbstractC6405j.m14283k("binding");
                                    throw null;
                                }
                                aiSelectGuideText = aiSelectMainLayoutBinding2.f11944k2;
                                AbstractC6405j.m14277e(aiSelectGuideText, "aiSelectGuideText");
                                if (aiSelectGuideText.getVisibility() == 0) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                            }
                            pendingTouchHandler3.m5819a(motionEvent, z13);
                            if (!(m5596N().f11341b instanceof GestureState.InitializeState)) {
                                selectionHandlerM5602T = m5602T();
                                loggerBase2 = selectionHandlerM5602T.f11615c;
                                if (motionEvent.getAction() == 0) {
                                    selectionHandlerM5602T.f11636x = false;
                                    selectionHandlerM5602T.f11637y = motionEvent.getPointerId(0);
                                    selectionHandlerM5602T.f11638z = false;
                                }
                                if (selectionHandlerM5602T.f11638z) {
                                    if (motionEvent.getActionMasked() != 1) {
                                        selectionHandlerM5602T.f11638z = false;
                                    } else {
                                        selectionHandlerM5602T.f11638z = false;
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (motionEvent.getPointerCount() < 2) {
                                        th2 = null;
                                        bool = null;
                                    } else {
                                        textExtractionViewModel = selectionHandlerM5602T.f11618f;
                                        if (textExtractionViewModel != null) {
                                            AbstractC6405j.m14283k("textExtractionViewModel");
                                            throw null;
                                        }
                                        if (textExtractionViewModel.m5944o()) {
                                            th2 = null;
                                            bool = null;
                                        } else {
                                            iFindPointerIndex = motionEvent.findPointerIndex(selectionHandlerM5602T.f11637y);
                                            if (iFindPointerIndex < 0) {
                                                bool = Boolean.TRUE;
                                            } else {
                                                if (motionEvent.getActionMasked() == 2) {
                                                    i11 = 2;
                                                } else if (motionEvent.getActionMasked() == 3) {
                                                    i11 = 3;
                                                } else {
                                                    if (motionEvent.getActionMasked() == 6) {
                                                    }
                                                    th2 = null;
                                                    bool = Boolean.TRUE;
                                                }
                                                textExtractionViewModel2 = selectionHandlerM5602T.f11618f;
                                                if (textExtractionViewModel2 != null) {
                                                    AbstractC6405j.m14283k("textExtractionViewModel");
                                                    throw null;
                                                }
                                                RectF rectFM5938i4 = textExtractionViewModel2.m5938i();
                                                th2 = null;
                                                MotionEvent motionEventObtain3 = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), i11, motionEvent.getX(iFindPointerIndex) - rectFM5938i4.left, motionEvent.getY(iFindPointerIndex) - rectFM5938i4.top, motionEvent.getMetaState());
                                                i12 = i11;
                                                AbstractC6405j.m14277e(motionEventObtain3, "obtain(...)");
                                                selectionHandlerM5602T.m5887e(motionEventObtain3);
                                                if (i12 == 1) {
                                                    z14 = true;
                                                } else {
                                                    z14 = false;
                                                }
                                                selectionHandlerM5602T.f11638z = z14;
                                                bool = Boolean.TRUE;
                                            }
                                        }
                                    }
                                    if (bool != null) {
                                        zBooleanValue = bool.booleanValue();
                                    } else {
                                        textExtractionViewModel3 = selectionHandlerM5602T.f11618f;
                                        if (textExtractionViewModel3 != null) {
                                            AbstractC6405j.m14283k("textExtractionViewModel");
                                            throw th2;
                                        }
                                        rectFM5938i = textExtractionViewModel3.m5938i();
                                        if (motionEvent.getAction() == 1) {
                                            textExtractionViewModel4 = selectionHandlerM5602T.f11618f;
                                            if (textExtractionViewModel4 != null) {
                                                AbstractC6405j.m14283k("textExtractionViewModel");
                                                throw th2;
                                            }
                                            if (textExtractionViewModel4.f11890j2) {
                                                loggerBase2.m6514d("process text selection : mode is not text selection", new Object[0]);
                                            } else {
                                                if (selectionHandlerM5602T.f11632t == 4) {
                                                    loggerBase2.m6514d("process text selection : is long press mode", new Object[0]);
                                                    z15 = true;
                                                } else {
                                                    z15 = false;
                                                }
                                                if (selectionHandlerM5602T.f11636x) {
                                                    SelectionUtils.f11646a.getClass();
                                                    motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                    if (motionEventM5888a != null) {
                                                        zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                        if (zM5887e) {
                                                            gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                        }
                                                        selectionHandlerM5602T.f11636x = zM5887e;
                                                        zBooleanValue = zM5887e;
                                                    } else {
                                                        selectionHandlerM5602T.f11636x = false;
                                                    }
                                                } else {
                                                    if (motionEvent.getAction() == 0) {
                                                        SelectionUtils.f11646a.getClass();
                                                        if (rectFM5938i.contains(motionEvent.getX(), motionEvent.getY())) {
                                                            SelectionUtils.f11646a.getClass();
                                                            motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                            if (motionEventM5888a != null) {
                                                                zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                if (zM5887e) {
                                                                    gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                }
                                                                selectionHandlerM5602T.f11636x = zM5887e;
                                                                zBooleanValue = zM5887e;
                                                            }
                                                        }
                                                        selectionHandlerM5602T.f11636x = false;
                                                    }
                                                    textExtractionViewModel5 = selectionHandlerM5602T.f11618f;
                                                    if (textExtractionViewModel5 != null) {
                                                        AbstractC6405j.m14283k("textExtractionViewModel");
                                                        throw th2;
                                                    }
                                                    textExtractionViewModel5.f11890j2 = z15;
                                                    selectionHandlerM5602T.f11636x = false;
                                                }
                                            }
                                            zBooleanValue = false;
                                        } else {
                                            textExtractionViewModel4 = selectionHandlerM5602T.f11618f;
                                            if (textExtractionViewModel4 != null) {
                                                AbstractC6405j.m14283k("textExtractionViewModel");
                                                throw th2;
                                            }
                                            if (textExtractionViewModel4.f11890j2) {
                                                loggerBase2.m6514d("process text selection : mode is not text selection", new Object[0]);
                                            } else {
                                                if (selectionHandlerM5602T.f11632t == 4) {
                                                    loggerBase2.m6514d("process text selection : is long press mode", new Object[0]);
                                                    z15 = true;
                                                } else {
                                                    z15 = false;
                                                }
                                                if (selectionHandlerM5602T.f11636x) {
                                                    SelectionUtils.f11646a.getClass();
                                                    motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                    if (motionEventM5888a != null) {
                                                        zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                        if (zM5887e) {
                                                            gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                        }
                                                        selectionHandlerM5602T.f11636x = zM5887e;
                                                        zBooleanValue = zM5887e;
                                                    } else {
                                                        selectionHandlerM5602T.f11636x = false;
                                                    }
                                                } else {
                                                    if (motionEvent.getAction() == 0) {
                                                        SelectionUtils.f11646a.getClass();
                                                        if (rectFM5938i.contains(motionEvent.getX(), motionEvent.getY())) {
                                                            SelectionUtils.f11646a.getClass();
                                                            motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                            if (motionEventM5888a != null) {
                                                                zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                if (zM5887e) {
                                                                    gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                }
                                                                selectionHandlerM5602T.f11636x = zM5887e;
                                                                zBooleanValue = zM5887e;
                                                            }
                                                        }
                                                        selectionHandlerM5602T.f11636x = false;
                                                    }
                                                    textExtractionViewModel5 = selectionHandlerM5602T.f11618f;
                                                    if (textExtractionViewModel5 != null) {
                                                        AbstractC6405j.m14283k("textExtractionViewModel");
                                                        throw th2;
                                                    }
                                                    textExtractionViewModel5.f11890j2 = z15;
                                                    selectionHandlerM5602T.f11636x = false;
                                                }
                                            }
                                            zBooleanValue = false;
                                        }
                                    }
                                    if (!zBooleanValue) {
                                        selectionHandlerM5602T2 = m5602T();
                                        if (selectionHandlerM5602T2.f11632t == 3) {
                                            z16 = false;
                                        } else {
                                            z16 = false;
                                        }
                                        if (!z16) {
                                            if (((GestureDetector) this.f10400o4.getValue()).onTouchEvent(motionEvent)) {
                                                if (motionEvent.getAction() != 1) {
                                                    z17 = true;
                                                } else {
                                                    z17 = true;
                                                }
                                                if (z17) {
                                                    loggerBase3 = this.f10412x2;
                                                    if (motionEvent.getAction() != 3) {
                                                    }
                                                    if (motionEvent.getAction() != 6) {
                                                    }
                                                    if (m5602T().f11632t == 3) {
                                                        z18 = true;
                                                    } else {
                                                        z18 = false;
                                                    }
                                                    if (!z18) {
                                                        m5599Q().m5623f();
                                                        overlayViewController3 = this.f10391k3;
                                                        if (overlayViewController3 != null) {
                                                            overlayViewController3.f12735a.shouldDrawRenderer = true;
                                                        }
                                                        if (m5602T().f11632t == 2) {
                                                            cropBoundaryRectController = this.f10379e3;
                                                            if (cropBoundaryRectController != null) {
                                                                AbstractC6405j.m14283k("cropBoundaryRectController");
                                                                throw th2;
                                                            }
                                                            CropBoundaryHolder cropBoundaryHolder5 = this.f10329F2;
                                                            cropBoundaryRectController.m5891b(cropBoundaryHolder5.f11653b, cropBoundaryHolder5.f11652a, true);
                                                            overlayViewController4 = this.f10391k3;
                                                            if (overlayViewController4 != null) {
                                                                OverlayView overlayView5 = overlayViewController4.f12735a;
                                                                overlayView5.f12717h2 = false;
                                                                overlayView5.invalidate();
                                                            }
                                                            m5602T().f11632t = 0;
                                                            return true;
                                                        }
                                                        if (m5602T().f11632t != 4) {
                                                            m5598P().m5822a();
                                                            if (m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState) {
                                                                loggerBase3.m6514d("Ignore touch down event because move is started in text selection area .", new Object[0]);
                                                                m5596N().f11341b = GestureState.SelectedState.f11339a;
                                                                return true;
                                                            }
                                                            m5591I().m5691i(m5596N());
                                                            gestureState = m5596N().f11341b;
                                                            if (gestureState instanceof GestureState.ResizedWithHandlerState) {
                                                                selectionMethod = SelectionMethod.SELECTION_METHOD_RESIZE_HANDLER;
                                                            } else if (gestureState instanceof GestureState.ResizedWithLineState) {
                                                                selectionMethod = SelectionMethod.SELECTION_METHOD_RESIZE_LINE;
                                                            } else if (gestureState instanceof GestureState.MovingSelectionAreaState) {
                                                                selectionMethod = SelectionMethod.SELECTION_METHOD_MOVE;
                                                            } else {
                                                                selectionMethod = SelectionMethod.SELECTION_METHOD_DRAWING;
                                                            }
                                                            SelectionHandler.m5883c(m5602T(), motionEvent, selectionMethod);
                                                            return true;
                                                        }
                                                    }
                                                } else if (motionEvent.getAction() == 0) {
                                                    if (!(m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                                                        textExtractionViewHelper = m5603U().f11878Q;
                                                        if (textExtractionViewHelper != null) {
                                                            AbstractC6405j.m14283k("textExtractionViewHelper");
                                                            throw th2;
                                                        }
                                                        textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
                                                        str = "";
                                                        if (textExtractionDrawHelperWrapper != null) {
                                                            str = selectedText;
                                                        }
                                                        textExtractionViewHelper.f11850l = str;
                                                        if (textExtractionDrawHelperWrapper != null) {
                                                            textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
                                                        }
                                                        m5603U().m5940k();
                                                    }
                                                    m5585B();
                                                    aiSelectMainLayoutBinding = this.f10377d3;
                                                    if (aiSelectMainLayoutBinding != null) {
                                                        AbstractC6405j.m14283k("binding");
                                                        throw th2;
                                                    }
                                                    aiSelectMainLayoutBinding.f25716e.postDelayed(this.f10361V2, 120L);
                                                    overlayViewController2 = this.f10391k3;
                                                    if (overlayViewController2 != null) {
                                                        overlayViewController2.f12735a.m6142a();
                                                        return true;
                                                    }
                                                }
                                            } else if (motionEvent.getAction() == 0) {
                                                if (!(m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                                                    textExtractionViewHelper = m5603U().f11878Q;
                                                    if (textExtractionViewHelper != null) {
                                                        AbstractC6405j.m14283k("textExtractionViewHelper");
                                                        throw th2;
                                                    }
                                                    textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
                                                    str = "";
                                                    if (textExtractionDrawHelperWrapper != null) {
                                                        str = selectedText;
                                                    }
                                                    textExtractionViewHelper.f11850l = str;
                                                    if (textExtractionDrawHelperWrapper != null) {
                                                        textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
                                                    }
                                                    m5603U().m5940k();
                                                }
                                                m5585B();
                                                aiSelectMainLayoutBinding = this.f10377d3;
                                                if (aiSelectMainLayoutBinding != null) {
                                                    AbstractC6405j.m14283k("binding");
                                                    throw th2;
                                                }
                                                aiSelectMainLayoutBinding.f25716e.postDelayed(this.f10361V2, 120L);
                                                overlayViewController2 = this.f10391k3;
                                                if (overlayViewController2 != null) {
                                                    overlayViewController2.f12735a.m6142a();
                                                    return true;
                                                }
                                            }
                                        }
                                    }
                                }
                                th2 = null;
                                if (bool != null) {
                                    zBooleanValue = bool.booleanValue();
                                } else {
                                    textExtractionViewModel3 = selectionHandlerM5602T.f11618f;
                                    if (textExtractionViewModel3 != null) {
                                        AbstractC6405j.m14283k("textExtractionViewModel");
                                        throw th2;
                                    }
                                    rectFM5938i = textExtractionViewModel3.m5938i();
                                    if (motionEvent.getAction() == 1) {
                                        textExtractionViewModel4 = selectionHandlerM5602T.f11618f;
                                        if (textExtractionViewModel4 != null) {
                                            AbstractC6405j.m14283k("textExtractionViewModel");
                                            throw th2;
                                        }
                                        if (textExtractionViewModel4.f11890j2) {
                                            loggerBase2.m6514d("process text selection : mode is not text selection", new Object[0]);
                                        } else {
                                            if (selectionHandlerM5602T.f11632t == 4) {
                                                loggerBase2.m6514d("process text selection : is long press mode", new Object[0]);
                                                z15 = true;
                                            } else {
                                                z15 = false;
                                            }
                                            if (selectionHandlerM5602T.f11636x) {
                                                SelectionUtils.f11646a.getClass();
                                                motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                if (motionEventM5888a != null) {
                                                    zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                    if (zM5887e) {
                                                        gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                    }
                                                    selectionHandlerM5602T.f11636x = zM5887e;
                                                    zBooleanValue = zM5887e;
                                                } else {
                                                    selectionHandlerM5602T.f11636x = false;
                                                }
                                            } else {
                                                if (motionEvent.getAction() == 0) {
                                                    SelectionUtils.f11646a.getClass();
                                                    if (rectFM5938i.contains(motionEvent.getX(), motionEvent.getY())) {
                                                        SelectionUtils.f11646a.getClass();
                                                        motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                        if (motionEventM5888a != null) {
                                                            zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                            if (zM5887e) {
                                                                gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                            }
                                                            selectionHandlerM5602T.f11636x = zM5887e;
                                                            zBooleanValue = zM5887e;
                                                        }
                                                    }
                                                    selectionHandlerM5602T.f11636x = false;
                                                }
                                                textExtractionViewModel5 = selectionHandlerM5602T.f11618f;
                                                if (textExtractionViewModel5 != null) {
                                                    AbstractC6405j.m14283k("textExtractionViewModel");
                                                    throw th2;
                                                }
                                                textExtractionViewModel5.f11890j2 = z15;
                                                selectionHandlerM5602T.f11636x = false;
                                            }
                                        }
                                        zBooleanValue = false;
                                    } else {
                                        textExtractionViewModel4 = selectionHandlerM5602T.f11618f;
                                        if (textExtractionViewModel4 != null) {
                                            AbstractC6405j.m14283k("textExtractionViewModel");
                                            throw th2;
                                        }
                                        if (textExtractionViewModel4.f11890j2) {
                                            loggerBase2.m6514d("process text selection : mode is not text selection", new Object[0]);
                                        } else {
                                            if (selectionHandlerM5602T.f11632t == 4) {
                                                loggerBase2.m6514d("process text selection : is long press mode", new Object[0]);
                                                z15 = true;
                                            } else {
                                                z15 = false;
                                            }
                                            if (selectionHandlerM5602T.f11636x) {
                                                SelectionUtils.f11646a.getClass();
                                                motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                if (motionEventM5888a != null) {
                                                    zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                    if (zM5887e) {
                                                        gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                    }
                                                    selectionHandlerM5602T.f11636x = zM5887e;
                                                    zBooleanValue = zM5887e;
                                                } else {
                                                    selectionHandlerM5602T.f11636x = false;
                                                }
                                            } else {
                                                if (motionEvent.getAction() == 0) {
                                                    SelectionUtils.f11646a.getClass();
                                                    if (rectFM5938i.contains(motionEvent.getX(), motionEvent.getY())) {
                                                        SelectionUtils.f11646a.getClass();
                                                        motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                        if (motionEventM5888a != null) {
                                                            zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                            if (zM5887e) {
                                                                gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                            }
                                                            selectionHandlerM5602T.f11636x = zM5887e;
                                                            zBooleanValue = zM5887e;
                                                        }
                                                    }
                                                    selectionHandlerM5602T.f11636x = false;
                                                }
                                                textExtractionViewModel5 = selectionHandlerM5602T.f11618f;
                                                if (textExtractionViewModel5 != null) {
                                                    AbstractC6405j.m14283k("textExtractionViewModel");
                                                    throw th2;
                                                }
                                                textExtractionViewModel5.f11890j2 = z15;
                                                selectionHandlerM5602T.f11636x = false;
                                            }
                                        }
                                        zBooleanValue = false;
                                    }
                                }
                                if (!zBooleanValue) {
                                    selectionHandlerM5602T2 = m5602T();
                                    if (selectionHandlerM5602T2.f11632t == 3) {
                                        z16 = false;
                                    } else {
                                        z16 = false;
                                    }
                                    if (!z16) {
                                        if (((GestureDetector) this.f10400o4.getValue()).onTouchEvent(motionEvent)) {
                                            if (motionEvent.getAction() != 1) {
                                                z17 = true;
                                            } else {
                                                z17 = true;
                                            }
                                            if (z17) {
                                                loggerBase3 = this.f10412x2;
                                                if (motionEvent.getAction() != 3) {
                                                }
                                                if (motionEvent.getAction() != 6) {
                                                }
                                                if (m5602T().f11632t == 3) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                if (!z18) {
                                                    m5599Q().m5623f();
                                                    overlayViewController3 = this.f10391k3;
                                                    if (overlayViewController3 != null) {
                                                        overlayViewController3.f12735a.shouldDrawRenderer = true;
                                                    }
                                                    if (m5602T().f11632t == 2) {
                                                        cropBoundaryRectController = this.f10379e3;
                                                        if (cropBoundaryRectController != null) {
                                                            AbstractC6405j.m14283k("cropBoundaryRectController");
                                                            throw th2;
                                                        }
                                                        CropBoundaryHolder cropBoundaryHolder6 = this.f10329F2;
                                                        cropBoundaryRectController.m5891b(cropBoundaryHolder6.f11653b, cropBoundaryHolder6.f11652a, true);
                                                        overlayViewController4 = this.f10391k3;
                                                        if (overlayViewController4 != null) {
                                                            OverlayView overlayView6 = overlayViewController4.f12735a;
                                                            overlayView6.f12717h2 = false;
                                                            overlayView6.invalidate();
                                                        }
                                                        m5602T().f11632t = 0;
                                                        return true;
                                                    }
                                                    if (m5602T().f11632t != 4) {
                                                        m5598P().m5822a();
                                                        if (m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState) {
                                                            loggerBase3.m6514d("Ignore touch down event because move is started in text selection area .", new Object[0]);
                                                            m5596N().f11341b = GestureState.SelectedState.f11339a;
                                                            return true;
                                                        }
                                                        m5591I().m5691i(m5596N());
                                                        gestureState = m5596N().f11341b;
                                                        if (gestureState instanceof GestureState.ResizedWithHandlerState) {
                                                            selectionMethod = SelectionMethod.SELECTION_METHOD_RESIZE_HANDLER;
                                                        } else if (gestureState instanceof GestureState.ResizedWithLineState) {
                                                            selectionMethod = SelectionMethod.SELECTION_METHOD_RESIZE_LINE;
                                                        } else if (gestureState instanceof GestureState.MovingSelectionAreaState) {
                                                            selectionMethod = SelectionMethod.SELECTION_METHOD_MOVE;
                                                        } else {
                                                            selectionMethod = SelectionMethod.SELECTION_METHOD_DRAWING;
                                                        }
                                                        SelectionHandler.m5883c(m5602T(), motionEvent, selectionMethod);
                                                        return true;
                                                    }
                                                }
                                            } else if (motionEvent.getAction() == 0) {
                                                if (!(m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                                                    textExtractionViewHelper = m5603U().f11878Q;
                                                    if (textExtractionViewHelper != null) {
                                                        AbstractC6405j.m14283k("textExtractionViewHelper");
                                                        throw th2;
                                                    }
                                                    textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
                                                    str = "";
                                                    if (textExtractionDrawHelperWrapper != null) {
                                                        str = selectedText;
                                                    }
                                                    textExtractionViewHelper.f11850l = str;
                                                    if (textExtractionDrawHelperWrapper != null) {
                                                        textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
                                                    }
                                                    m5603U().m5940k();
                                                }
                                                m5585B();
                                                aiSelectMainLayoutBinding = this.f10377d3;
                                                if (aiSelectMainLayoutBinding != null) {
                                                    AbstractC6405j.m14283k("binding");
                                                    throw th2;
                                                }
                                                aiSelectMainLayoutBinding.f25716e.postDelayed(this.f10361V2, 120L);
                                                overlayViewController2 = this.f10391k3;
                                                if (overlayViewController2 != null) {
                                                    overlayViewController2.f12735a.m6142a();
                                                    return true;
                                                }
                                            }
                                        } else if (motionEvent.getAction() == 0) {
                                            if (!(m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                                                textExtractionViewHelper = m5603U().f11878Q;
                                                if (textExtractionViewHelper != null) {
                                                    AbstractC6405j.m14283k("textExtractionViewHelper");
                                                    throw th2;
                                                }
                                                textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
                                                str = "";
                                                if (textExtractionDrawHelperWrapper != null) {
                                                    str = selectedText;
                                                }
                                                textExtractionViewHelper.f11850l = str;
                                                if (textExtractionDrawHelperWrapper != null) {
                                                    textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
                                                }
                                                m5603U().m5940k();
                                            }
                                            m5585B();
                                            aiSelectMainLayoutBinding = this.f10377d3;
                                            if (aiSelectMainLayoutBinding != null) {
                                                AbstractC6405j.m14283k("binding");
                                                throw th2;
                                            }
                                            aiSelectMainLayoutBinding.f25716e.postDelayed(this.f10361V2, 120L);
                                            overlayViewController2 = this.f10391k3;
                                            if (overlayViewController2 != null) {
                                                overlayViewController2.f12735a.m6142a();
                                                return true;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (actionMasked == 1 && this.f10390j4 && (((cropHandlerViewController2 = this.f10393l3) == null || !cropHandlerViewController2.f11690o) && !this.f10329F2.f11653b.isEmpty())) {
                        loggerBase.mo6511c("Display crop handler view if palm touch was operated", new Object[0]);
                        m5592J().m5910i();
                    }
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                selectionHandlerM5602T3.f11615c.mo6511c("extracting captured object is cancelled", new Object[0]);
                ScreenAiViewModel screenAiViewModel = selectionHandlerM5602T3.f11629q;
                if (screenAiViewModel != null) {
                    screenAiViewModel.m5638l();
                }
                selectionHandlerM5602T3.f11632t = 0;
                objectCaptureDataManager = m5599Q().f10523b;
                objectCaptureDataManager.getClass();
                if (!objectCaptureDataManager.f11521c.f17623a.handleTouchEvent(motionEvent)) {
                    this.f10412x2.m6514d(AbstractC6317a.m14163g(motionEvent.getAction(), motionEvent.getActionMasked(), "motion event : action = ", ", mask = "), new Object[0]);
                    if (motionEvent.getAction() == 0) {
                        ScreenAiViewModel screenAiViewModelM5600R2 = m5600R();
                        C12266a c12266aM1523h2 = AbstractC0568v0.m1523h(screenAiViewModelM5600R2);
                        C6237f c6237f2 = AbstractC0899k0.f3948a;
                        AbstractC0878d0.m2345C(c12266aM1523h2, ExecutorC6236e.f27668c, null, new ScreenAiViewModel$onTouchDown$1(screenAiViewModelM5600R2, null), 2);
                    }
                    loggerBase = this.f10412x2;
                    actionMasked = motionEvent.getActionMasked();
                    if (actionMasked == 0) {
                        this.f10388i4 = true;
                        this.f10378d4 = false;
                        cropHandlerViewController = this.f10393l3;
                        if (cropHandlerViewController == null) {
                            z9 = false;
                        } else {
                            z9 = false;
                        }
                        this.f10390j4 = z9;
                        overlayViewController = this.f10391k3;
                        if (overlayViewController != null) {
                            z11 = false;
                        } else {
                            z11 = false;
                        }
                        this.f10392k4 = z11;
                        if (overlayViewController != null) {
                            z12 = false;
                        } else {
                            z12 = false;
                        }
                        this.f10394l4 = z12;
                    } else if (!this.f10388i4) {
                        TouchEventUtils.f12474a.getClass();
                        if (TouchEventUtils.m6107a(motionEvent)) {
                            this.f10388i4 = true;
                            this.f10378d4 = false;
                            cropHandlerViewController = this.f10393l3;
                            if (cropHandlerViewController == null) {
                                z9 = false;
                            } else {
                                z9 = false;
                            }
                            this.f10390j4 = z9;
                            overlayViewController = this.f10391k3;
                            if (overlayViewController != null) {
                                z11 = false;
                            } else {
                                z11 = false;
                            }
                            this.f10392k4 = z11;
                            if (overlayViewController != null) {
                                z12 = false;
                            } else {
                                z12 = false;
                            }
                            this.f10394l4 = z12;
                        }
                    }
                    if (actionMasked == 1) {
                        this.f10388i4 = false;
                    }
                    if (!this.f10378d4) {
                        TouchEventUtils.f12474a.getClass();
                        if (TouchEventUtils.m6107a(motionEvent)) {
                            this.f10378d4 = true;
                            m5585B();
                            overlayViewController5 = this.f10391k3;
                            if (overlayViewController5 != null) {
                                TouchTracker touchTracker2 = overlayViewController5.f12737c;
                                touchTracker2.f12529b.clear();
                                touchTracker2.f12530c.clear();
                                Path path3 = overlayViewController5.f12742h;
                                path3.reset();
                                Path path4 = overlayViewController5.f12743i;
                                path4.reset();
                                overlayViewController5.f12735a.m6143b(path3, path4);
                            }
                            m5598P().m5822a();
                            touchGestureScrollHandler = this.f10413x3;
                            if (touchGestureScrollHandler != null) {
                                AbstractC6405j.m14283k("touchGestureScrollHandler");
                                throw null;
                            }
                            touchGestureScrollHandler.f11390r = false;
                            m5602T().f11630r.clear();
                            if (this.f10394l4) {
                                overlayViewController8.m6147d();
                            }
                            if (this.f10392k4) {
                                loggerBase.mo6511c("Clear the selection a palm touch has already taken down", new Object[0]);
                                m5586C();
                                this.f10390j4 = false;
                            }
                            aiSelectMainLayoutBinding3 = this.f10377d3;
                            if (aiSelectMainLayoutBinding3 != null) {
                                AbstractC6405j.m14283k("binding");
                                throw null;
                            }
                            preInteractionView = aiSelectMainLayoutBinding3.f11951r2;
                            if (preInteractionView.getVisibility() == 4) {
                                preInteractionView.setVisibility(0);
                                loggerBase.mo6511c("Restore the contextual capsules a palm touch has hidden", new Object[0]);
                                aiSelectMainLayoutBinding4 = this.f10377d3;
                                if (aiSelectMainLayoutBinding4 != null) {
                                    AbstractC6405j.m14283k("binding");
                                    throw null;
                                }
                                if (aiSelectMainLayoutBinding4.f11951r2.m6166n()) {
                                    overlayViewController6.m6151h();
                                }
                            }
                        }
                    }
                    if (!this.f10378d4) {
                        textExtractionViewModelM5603U = m5603U();
                        gestureStateManager = textExtractionViewModelM5603U.f11884c;
                        rune = Rune.f13043a;
                        rune.getClass();
                        if (Rune.m6393l()) {
                            if (textExtractionViewModelM5603U.m5943n()) {
                                gestureStateManager.getClass();
                                rune.getClass();
                                if (Rune.m6393l()) {
                                    z21 = false;
                                } else {
                                    z21 = gestureStateManager.f11341b instanceof GestureState.LazyTextExtractionPreparingState;
                                }
                                if (!z21) {
                                    gestureStateManager.f11341b = GestureState.LazyTextExtractionPreparingState.f11334a;
                                }
                            }
                            gestureStateManager.getClass();
                            rune.getClass();
                            if (Rune.m6393l()) {
                                z19 = false;
                            } else {
                                z19 = gestureStateManager.f11341b instanceof GestureState.LazyTextExtractionPreparingState;
                            }
                            if (z19) {
                                arrayList = gestureStateManager.f11340a;
                                if (arrayList == null) {
                                    it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        if (((Number) it.next()).longValue() == motionEvent.getDownTime()) {
                                            if (motionEvent.getAction() != 1) {
                                            }
                                            gestureStateManager.f11340a.remove(Long.valueOf(motionEvent.getDownTime()));
                                            return true;
                                        }
                                    }
                                    PendingTouchHandler pendingTouchHandler4 = this.f10402p4;
                                    if (m5596N().f11341b instanceof GestureState.InitializeState) {
                                        z13 = true;
                                    } else {
                                        aiSelectMainLayoutBinding2 = this.f10377d3;
                                        if (aiSelectMainLayoutBinding2 != null) {
                                            AbstractC6405j.m14283k("binding");
                                            throw null;
                                        }
                                        aiSelectGuideText = aiSelectMainLayoutBinding2.f11944k2;
                                        AbstractC6405j.m14277e(aiSelectGuideText, "aiSelectGuideText");
                                        if (aiSelectGuideText.getVisibility() == 0) {
                                            z13 = true;
                                        } else {
                                            z13 = false;
                                        }
                                    }
                                    pendingTouchHandler4.m5819a(motionEvent, z13);
                                    if (!(m5596N().f11341b instanceof GestureState.InitializeState)) {
                                        selectionHandlerM5602T = m5602T();
                                        loggerBase2 = selectionHandlerM5602T.f11615c;
                                        if (motionEvent.getAction() == 0) {
                                            selectionHandlerM5602T.f11636x = false;
                                            selectionHandlerM5602T.f11637y = motionEvent.getPointerId(0);
                                            selectionHandlerM5602T.f11638z = false;
                                        }
                                        if (selectionHandlerM5602T.f11638z) {
                                            if (motionEvent.getActionMasked() != 1) {
                                                selectionHandlerM5602T.f11638z = false;
                                            } else {
                                                selectionHandlerM5602T.f11638z = false;
                                            }
                                            bool = Boolean.TRUE;
                                        } else {
                                            if (motionEvent.getPointerCount() < 2) {
                                                th2 = null;
                                                bool = null;
                                            } else {
                                                textExtractionViewModel = selectionHandlerM5602T.f11618f;
                                                if (textExtractionViewModel != null) {
                                                    AbstractC6405j.m14283k("textExtractionViewModel");
                                                    throw null;
                                                }
                                                if (textExtractionViewModel.m5944o()) {
                                                    th2 = null;
                                                    bool = null;
                                                } else {
                                                    iFindPointerIndex = motionEvent.findPointerIndex(selectionHandlerM5602T.f11637y);
                                                    if (iFindPointerIndex < 0) {
                                                        bool = Boolean.TRUE;
                                                    } else {
                                                        if (motionEvent.getActionMasked() == 2) {
                                                            i11 = 2;
                                                        } else if (motionEvent.getActionMasked() == 3) {
                                                            i11 = 3;
                                                        } else {
                                                            if (motionEvent.getActionMasked() == 6) {
                                                            }
                                                            th2 = null;
                                                            bool = Boolean.TRUE;
                                                        }
                                                        textExtractionViewModel2 = selectionHandlerM5602T.f11618f;
                                                        if (textExtractionViewModel2 != null) {
                                                            AbstractC6405j.m14283k("textExtractionViewModel");
                                                            throw null;
                                                        }
                                                        RectF rectFM5938i5 = textExtractionViewModel2.m5938i();
                                                        th2 = null;
                                                        MotionEvent motionEventObtain4 = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), i11, motionEvent.getX(iFindPointerIndex) - rectFM5938i5.left, motionEvent.getY(iFindPointerIndex) - rectFM5938i5.top, motionEvent.getMetaState());
                                                        i12 = i11;
                                                        AbstractC6405j.m14277e(motionEventObtain4, "obtain(...)");
                                                        selectionHandlerM5602T.m5887e(motionEventObtain4);
                                                        if (i12 == 1) {
                                                            z14 = true;
                                                        } else {
                                                            z14 = false;
                                                        }
                                                        selectionHandlerM5602T.f11638z = z14;
                                                        bool = Boolean.TRUE;
                                                    }
                                                }
                                            }
                                            if (bool != null) {
                                                zBooleanValue = bool.booleanValue();
                                            } else {
                                                textExtractionViewModel3 = selectionHandlerM5602T.f11618f;
                                                if (textExtractionViewModel3 != null) {
                                                    AbstractC6405j.m14283k("textExtractionViewModel");
                                                    throw th2;
                                                }
                                                rectFM5938i = textExtractionViewModel3.m5938i();
                                                if (motionEvent.getAction() == 1) {
                                                    textExtractionViewModel4 = selectionHandlerM5602T.f11618f;
                                                    if (textExtractionViewModel4 != null) {
                                                        AbstractC6405j.m14283k("textExtractionViewModel");
                                                        throw th2;
                                                    }
                                                    if (textExtractionViewModel4.f11890j2) {
                                                        loggerBase2.m6514d("process text selection : mode is not text selection", new Object[0]);
                                                    } else {
                                                        if (selectionHandlerM5602T.f11632t == 4) {
                                                            loggerBase2.m6514d("process text selection : is long press mode", new Object[0]);
                                                            z15 = true;
                                                        } else {
                                                            z15 = false;
                                                        }
                                                        if (selectionHandlerM5602T.f11636x) {
                                                            SelectionUtils.f11646a.getClass();
                                                            motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                            if (motionEventM5888a != null) {
                                                                zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                if (zM5887e) {
                                                                    gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                }
                                                                selectionHandlerM5602T.f11636x = zM5887e;
                                                                zBooleanValue = zM5887e;
                                                            } else {
                                                                selectionHandlerM5602T.f11636x = false;
                                                            }
                                                        } else {
                                                            if (motionEvent.getAction() == 0) {
                                                                SelectionUtils.f11646a.getClass();
                                                                if (rectFM5938i.contains(motionEvent.getX(), motionEvent.getY())) {
                                                                    SelectionUtils.f11646a.getClass();
                                                                    motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                                    if (motionEventM5888a != null) {
                                                                        zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                        if (zM5887e) {
                                                                            gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                        }
                                                                        selectionHandlerM5602T.f11636x = zM5887e;
                                                                        zBooleanValue = zM5887e;
                                                                    }
                                                                }
                                                                selectionHandlerM5602T.f11636x = false;
                                                            }
                                                            textExtractionViewModel5 = selectionHandlerM5602T.f11618f;
                                                            if (textExtractionViewModel5 != null) {
                                                                AbstractC6405j.m14283k("textExtractionViewModel");
                                                                throw th2;
                                                            }
                                                            textExtractionViewModel5.f11890j2 = z15;
                                                            selectionHandlerM5602T.f11636x = false;
                                                        }
                                                    }
                                                    zBooleanValue = false;
                                                } else {
                                                    textExtractionViewModel4 = selectionHandlerM5602T.f11618f;
                                                    if (textExtractionViewModel4 != null) {
                                                        AbstractC6405j.m14283k("textExtractionViewModel");
                                                        throw th2;
                                                    }
                                                    if (textExtractionViewModel4.f11890j2) {
                                                        loggerBase2.m6514d("process text selection : mode is not text selection", new Object[0]);
                                                    } else {
                                                        if (selectionHandlerM5602T.f11632t == 4) {
                                                            loggerBase2.m6514d("process text selection : is long press mode", new Object[0]);
                                                            z15 = true;
                                                        } else {
                                                            z15 = false;
                                                        }
                                                        if (selectionHandlerM5602T.f11636x) {
                                                            SelectionUtils.f11646a.getClass();
                                                            motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                            if (motionEventM5888a != null) {
                                                                zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                if (zM5887e) {
                                                                    gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                }
                                                                selectionHandlerM5602T.f11636x = zM5887e;
                                                                zBooleanValue = zM5887e;
                                                            } else {
                                                                selectionHandlerM5602T.f11636x = false;
                                                            }
                                                        } else {
                                                            if (motionEvent.getAction() == 0) {
                                                                SelectionUtils.f11646a.getClass();
                                                                if (rectFM5938i.contains(motionEvent.getX(), motionEvent.getY())) {
                                                                    SelectionUtils.f11646a.getClass();
                                                                    motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                                    if (motionEventM5888a != null) {
                                                                        zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                        if (zM5887e) {
                                                                            gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                        }
                                                                        selectionHandlerM5602T.f11636x = zM5887e;
                                                                        zBooleanValue = zM5887e;
                                                                    }
                                                                }
                                                                selectionHandlerM5602T.f11636x = false;
                                                            }
                                                            textExtractionViewModel5 = selectionHandlerM5602T.f11618f;
                                                            if (textExtractionViewModel5 != null) {
                                                                AbstractC6405j.m14283k("textExtractionViewModel");
                                                                throw th2;
                                                            }
                                                            textExtractionViewModel5.f11890j2 = z15;
                                                            selectionHandlerM5602T.f11636x = false;
                                                        }
                                                    }
                                                    zBooleanValue = false;
                                                }
                                            }
                                            if (!zBooleanValue) {
                                                selectionHandlerM5602T2 = m5602T();
                                                if (selectionHandlerM5602T2.f11632t == 3) {
                                                    z16 = false;
                                                } else {
                                                    z16 = false;
                                                }
                                                if (!z16) {
                                                    if (((GestureDetector) this.f10400o4.getValue()).onTouchEvent(motionEvent)) {
                                                        if (motionEvent.getAction() != 1) {
                                                            z17 = true;
                                                        } else {
                                                            z17 = true;
                                                        }
                                                        if (z17) {
                                                            loggerBase3 = this.f10412x2;
                                                            if (motionEvent.getAction() != 3) {
                                                            }
                                                            if (motionEvent.getAction() != 6) {
                                                            }
                                                            if (m5602T().f11632t == 3) {
                                                                z18 = true;
                                                            } else {
                                                                z18 = false;
                                                            }
                                                            if (!z18) {
                                                                m5599Q().m5623f();
                                                                overlayViewController3 = this.f10391k3;
                                                                if (overlayViewController3 != null) {
                                                                    overlayViewController3.f12735a.shouldDrawRenderer = true;
                                                                }
                                                                if (m5602T().f11632t == 2) {
                                                                    cropBoundaryRectController = this.f10379e3;
                                                                    if (cropBoundaryRectController != null) {
                                                                        AbstractC6405j.m14283k("cropBoundaryRectController");
                                                                        throw th2;
                                                                    }
                                                                    CropBoundaryHolder cropBoundaryHolder7 = this.f10329F2;
                                                                    cropBoundaryRectController.m5891b(cropBoundaryHolder7.f11653b, cropBoundaryHolder7.f11652a, true);
                                                                    overlayViewController4 = this.f10391k3;
                                                                    if (overlayViewController4 != null) {
                                                                        OverlayView overlayView7 = overlayViewController4.f12735a;
                                                                        overlayView7.f12717h2 = false;
                                                                        overlayView7.invalidate();
                                                                    }
                                                                    m5602T().f11632t = 0;
                                                                    return true;
                                                                }
                                                                if (m5602T().f11632t != 4) {
                                                                    m5598P().m5822a();
                                                                    if (m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState) {
                                                                        loggerBase3.m6514d("Ignore touch down event because move is started in text selection area .", new Object[0]);
                                                                        m5596N().f11341b = GestureState.SelectedState.f11339a;
                                                                        return true;
                                                                    }
                                                                    m5591I().m5691i(m5596N());
                                                                    gestureState = m5596N().f11341b;
                                                                    if (gestureState instanceof GestureState.ResizedWithHandlerState) {
                                                                        selectionMethod = SelectionMethod.SELECTION_METHOD_RESIZE_HANDLER;
                                                                    } else if (gestureState instanceof GestureState.ResizedWithLineState) {
                                                                        selectionMethod = SelectionMethod.SELECTION_METHOD_RESIZE_LINE;
                                                                    } else if (gestureState instanceof GestureState.MovingSelectionAreaState) {
                                                                        selectionMethod = SelectionMethod.SELECTION_METHOD_MOVE;
                                                                    } else {
                                                                        selectionMethod = SelectionMethod.SELECTION_METHOD_DRAWING;
                                                                    }
                                                                    SelectionHandler.m5883c(m5602T(), motionEvent, selectionMethod);
                                                                    return true;
                                                                }
                                                            }
                                                        } else if (motionEvent.getAction() == 0) {
                                                            if (!(m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                                                                textExtractionViewHelper = m5603U().f11878Q;
                                                                if (textExtractionViewHelper != null) {
                                                                    AbstractC6405j.m14283k("textExtractionViewHelper");
                                                                    throw th2;
                                                                }
                                                                textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
                                                                str = "";
                                                                if (textExtractionDrawHelperWrapper != null) {
                                                                    str = selectedText;
                                                                }
                                                                textExtractionViewHelper.f11850l = str;
                                                                if (textExtractionDrawHelperWrapper != null) {
                                                                    textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
                                                                }
                                                                m5603U().m5940k();
                                                            }
                                                            m5585B();
                                                            aiSelectMainLayoutBinding = this.f10377d3;
                                                            if (aiSelectMainLayoutBinding != null) {
                                                                AbstractC6405j.m14283k("binding");
                                                                throw th2;
                                                            }
                                                            aiSelectMainLayoutBinding.f25716e.postDelayed(this.f10361V2, 120L);
                                                            overlayViewController2 = this.f10391k3;
                                                            if (overlayViewController2 != null) {
                                                                overlayViewController2.f12735a.m6142a();
                                                                return true;
                                                            }
                                                        }
                                                    } else if (motionEvent.getAction() == 0) {
                                                        if (!(m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                                                            textExtractionViewHelper = m5603U().f11878Q;
                                                            if (textExtractionViewHelper != null) {
                                                                AbstractC6405j.m14283k("textExtractionViewHelper");
                                                                throw th2;
                                                            }
                                                            textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
                                                            str = "";
                                                            if (textExtractionDrawHelperWrapper != null) {
                                                                str = selectedText;
                                                            }
                                                            textExtractionViewHelper.f11850l = str;
                                                            if (textExtractionDrawHelperWrapper != null) {
                                                                textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
                                                            }
                                                            m5603U().m5940k();
                                                        }
                                                        m5585B();
                                                        aiSelectMainLayoutBinding = this.f10377d3;
                                                        if (aiSelectMainLayoutBinding != null) {
                                                            AbstractC6405j.m14283k("binding");
                                                            throw th2;
                                                        }
                                                        aiSelectMainLayoutBinding.f25716e.postDelayed(this.f10361V2, 120L);
                                                        overlayViewController2 = this.f10391k3;
                                                        if (overlayViewController2 != null) {
                                                            overlayViewController2.f12735a.m6142a();
                                                            return true;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        th2 = null;
                                        if (bool != null) {
                                            zBooleanValue = bool.booleanValue();
                                        } else {
                                            textExtractionViewModel3 = selectionHandlerM5602T.f11618f;
                                            if (textExtractionViewModel3 != null) {
                                                AbstractC6405j.m14283k("textExtractionViewModel");
                                                throw th2;
                                            }
                                            rectFM5938i = textExtractionViewModel3.m5938i();
                                            if (motionEvent.getAction() == 1) {
                                                textExtractionViewModel4 = selectionHandlerM5602T.f11618f;
                                                if (textExtractionViewModel4 != null) {
                                                    AbstractC6405j.m14283k("textExtractionViewModel");
                                                    throw th2;
                                                }
                                                if (textExtractionViewModel4.f11890j2) {
                                                    loggerBase2.m6514d("process text selection : mode is not text selection", new Object[0]);
                                                } else {
                                                    if (selectionHandlerM5602T.f11632t == 4) {
                                                        loggerBase2.m6514d("process text selection : is long press mode", new Object[0]);
                                                        z15 = true;
                                                    } else {
                                                        z15 = false;
                                                    }
                                                    if (selectionHandlerM5602T.f11636x) {
                                                        SelectionUtils.f11646a.getClass();
                                                        motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                        if (motionEventM5888a != null) {
                                                            zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                            if (zM5887e) {
                                                                gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                            }
                                                            selectionHandlerM5602T.f11636x = zM5887e;
                                                            zBooleanValue = zM5887e;
                                                        } else {
                                                            selectionHandlerM5602T.f11636x = false;
                                                        }
                                                    } else {
                                                        if (motionEvent.getAction() == 0) {
                                                            SelectionUtils.f11646a.getClass();
                                                            if (rectFM5938i.contains(motionEvent.getX(), motionEvent.getY())) {
                                                                SelectionUtils.f11646a.getClass();
                                                                motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                                if (motionEventM5888a != null) {
                                                                    zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                    if (zM5887e) {
                                                                        gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                    }
                                                                    selectionHandlerM5602T.f11636x = zM5887e;
                                                                    zBooleanValue = zM5887e;
                                                                }
                                                            }
                                                            selectionHandlerM5602T.f11636x = false;
                                                        }
                                                        textExtractionViewModel5 = selectionHandlerM5602T.f11618f;
                                                        if (textExtractionViewModel5 != null) {
                                                            AbstractC6405j.m14283k("textExtractionViewModel");
                                                            throw th2;
                                                        }
                                                        textExtractionViewModel5.f11890j2 = z15;
                                                        selectionHandlerM5602T.f11636x = false;
                                                    }
                                                }
                                                zBooleanValue = false;
                                            } else {
                                                textExtractionViewModel4 = selectionHandlerM5602T.f11618f;
                                                if (textExtractionViewModel4 != null) {
                                                    AbstractC6405j.m14283k("textExtractionViewModel");
                                                    throw th2;
                                                }
                                                if (textExtractionViewModel4.f11890j2) {
                                                    loggerBase2.m6514d("process text selection : mode is not text selection", new Object[0]);
                                                } else {
                                                    if (selectionHandlerM5602T.f11632t == 4) {
                                                        loggerBase2.m6514d("process text selection : is long press mode", new Object[0]);
                                                        z15 = true;
                                                    } else {
                                                        z15 = false;
                                                    }
                                                    if (selectionHandlerM5602T.f11636x) {
                                                        SelectionUtils.f11646a.getClass();
                                                        motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                        if (motionEventM5888a != null) {
                                                            zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                            if (zM5887e) {
                                                                gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                            }
                                                            selectionHandlerM5602T.f11636x = zM5887e;
                                                            zBooleanValue = zM5887e;
                                                        } else {
                                                            selectionHandlerM5602T.f11636x = false;
                                                        }
                                                    } else {
                                                        if (motionEvent.getAction() == 0) {
                                                            SelectionUtils.f11646a.getClass();
                                                            if (rectFM5938i.contains(motionEvent.getX(), motionEvent.getY())) {
                                                                SelectionUtils.f11646a.getClass();
                                                                motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                                if (motionEventM5888a != null) {
                                                                    zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                    if (zM5887e) {
                                                                        gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                    }
                                                                    selectionHandlerM5602T.f11636x = zM5887e;
                                                                    zBooleanValue = zM5887e;
                                                                }
                                                            }
                                                            selectionHandlerM5602T.f11636x = false;
                                                        }
                                                        textExtractionViewModel5 = selectionHandlerM5602T.f11618f;
                                                        if (textExtractionViewModel5 != null) {
                                                            AbstractC6405j.m14283k("textExtractionViewModel");
                                                            throw th2;
                                                        }
                                                        textExtractionViewModel5.f11890j2 = z15;
                                                        selectionHandlerM5602T.f11636x = false;
                                                    }
                                                }
                                                zBooleanValue = false;
                                            }
                                        }
                                        if (!zBooleanValue) {
                                            selectionHandlerM5602T2 = m5602T();
                                            if (selectionHandlerM5602T2.f11632t == 3) {
                                                z16 = false;
                                            } else {
                                                z16 = false;
                                            }
                                            if (!z16) {
                                                if (((GestureDetector) this.f10400o4.getValue()).onTouchEvent(motionEvent)) {
                                                    if (motionEvent.getAction() != 1) {
                                                        z17 = true;
                                                    } else {
                                                        z17 = true;
                                                    }
                                                    if (z17) {
                                                        loggerBase3 = this.f10412x2;
                                                        if (motionEvent.getAction() != 3) {
                                                        }
                                                        if (motionEvent.getAction() != 6) {
                                                        }
                                                        if (m5602T().f11632t == 3) {
                                                            z18 = true;
                                                        } else {
                                                            z18 = false;
                                                        }
                                                        if (!z18) {
                                                            m5599Q().m5623f();
                                                            overlayViewController3 = this.f10391k3;
                                                            if (overlayViewController3 != null) {
                                                                overlayViewController3.f12735a.shouldDrawRenderer = true;
                                                            }
                                                            if (m5602T().f11632t == 2) {
                                                                cropBoundaryRectController = this.f10379e3;
                                                                if (cropBoundaryRectController != null) {
                                                                    AbstractC6405j.m14283k("cropBoundaryRectController");
                                                                    throw th2;
                                                                }
                                                                CropBoundaryHolder cropBoundaryHolder8 = this.f10329F2;
                                                                cropBoundaryRectController.m5891b(cropBoundaryHolder8.f11653b, cropBoundaryHolder8.f11652a, true);
                                                                overlayViewController4 = this.f10391k3;
                                                                if (overlayViewController4 != null) {
                                                                    OverlayView overlayView8 = overlayViewController4.f12735a;
                                                                    overlayView8.f12717h2 = false;
                                                                    overlayView8.invalidate();
                                                                }
                                                                m5602T().f11632t = 0;
                                                                return true;
                                                            }
                                                            if (m5602T().f11632t != 4) {
                                                                m5598P().m5822a();
                                                                if (m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState) {
                                                                    loggerBase3.m6514d("Ignore touch down event because move is started in text selection area .", new Object[0]);
                                                                    m5596N().f11341b = GestureState.SelectedState.f11339a;
                                                                    return true;
                                                                }
                                                                m5591I().m5691i(m5596N());
                                                                gestureState = m5596N().f11341b;
                                                                if (gestureState instanceof GestureState.ResizedWithHandlerState) {
                                                                    selectionMethod = SelectionMethod.SELECTION_METHOD_RESIZE_HANDLER;
                                                                } else if (gestureState instanceof GestureState.ResizedWithLineState) {
                                                                    selectionMethod = SelectionMethod.SELECTION_METHOD_RESIZE_LINE;
                                                                } else if (gestureState instanceof GestureState.MovingSelectionAreaState) {
                                                                    selectionMethod = SelectionMethod.SELECTION_METHOD_MOVE;
                                                                } else {
                                                                    selectionMethod = SelectionMethod.SELECTION_METHOD_DRAWING;
                                                                }
                                                                SelectionHandler.m5883c(m5602T(), motionEvent, selectionMethod);
                                                                return true;
                                                            }
                                                        }
                                                    } else if (motionEvent.getAction() == 0) {
                                                        if (!(m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                                                            textExtractionViewHelper = m5603U().f11878Q;
                                                            if (textExtractionViewHelper != null) {
                                                                AbstractC6405j.m14283k("textExtractionViewHelper");
                                                                throw th2;
                                                            }
                                                            textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
                                                            str = "";
                                                            if (textExtractionDrawHelperWrapper != null) {
                                                                str = selectedText;
                                                            }
                                                            textExtractionViewHelper.f11850l = str;
                                                            if (textExtractionDrawHelperWrapper != null) {
                                                                textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
                                                            }
                                                            m5603U().m5940k();
                                                        }
                                                        m5585B();
                                                        aiSelectMainLayoutBinding = this.f10377d3;
                                                        if (aiSelectMainLayoutBinding != null) {
                                                            AbstractC6405j.m14283k("binding");
                                                            throw th2;
                                                        }
                                                        aiSelectMainLayoutBinding.f25716e.postDelayed(this.f10361V2, 120L);
                                                        overlayViewController2 = this.f10391k3;
                                                        if (overlayViewController2 != null) {
                                                            overlayViewController2.f12735a.m6142a();
                                                            return true;
                                                        }
                                                    }
                                                } else if (motionEvent.getAction() == 0) {
                                                    if (!(m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                                                        textExtractionViewHelper = m5603U().f11878Q;
                                                        if (textExtractionViewHelper != null) {
                                                            AbstractC6405j.m14283k("textExtractionViewHelper");
                                                            throw th2;
                                                        }
                                                        textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
                                                        str = "";
                                                        if (textExtractionDrawHelperWrapper != null) {
                                                            str = selectedText;
                                                        }
                                                        textExtractionViewHelper.f11850l = str;
                                                        if (textExtractionDrawHelperWrapper != null) {
                                                            textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
                                                        }
                                                        m5603U().m5940k();
                                                    }
                                                    m5585B();
                                                    aiSelectMainLayoutBinding = this.f10377d3;
                                                    if (aiSelectMainLayoutBinding != null) {
                                                        AbstractC6405j.m14283k("binding");
                                                        throw th2;
                                                    }
                                                    aiSelectMainLayoutBinding.f25716e.postDelayed(this.f10361V2, 120L);
                                                    overlayViewController2 = this.f10391k3;
                                                    if (overlayViewController2 != null) {
                                                        overlayViewController2.f12735a.m6142a();
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        if (((Number) it.next()).longValue() == motionEvent.getDownTime()) {
                                            if (motionEvent.getAction() != 1) {
                                            }
                                            gestureStateManager.f11340a.remove(Long.valueOf(motionEvent.getDownTime()));
                                            return true;
                                        }
                                    }
                                    PendingTouchHandler pendingTouchHandler5 = this.f10402p4;
                                    if (m5596N().f11341b instanceof GestureState.InitializeState) {
                                        z13 = true;
                                    } else {
                                        aiSelectMainLayoutBinding2 = this.f10377d3;
                                        if (aiSelectMainLayoutBinding2 != null) {
                                            AbstractC6405j.m14283k("binding");
                                            throw null;
                                        }
                                        aiSelectGuideText = aiSelectMainLayoutBinding2.f11944k2;
                                        AbstractC6405j.m14277e(aiSelectGuideText, "aiSelectGuideText");
                                        if (aiSelectGuideText.getVisibility() == 0) {
                                            z13 = true;
                                        } else {
                                            z13 = false;
                                        }
                                    }
                                    pendingTouchHandler5.m5819a(motionEvent, z13);
                                    if (!(m5596N().f11341b instanceof GestureState.InitializeState)) {
                                        selectionHandlerM5602T = m5602T();
                                        loggerBase2 = selectionHandlerM5602T.f11615c;
                                        if (motionEvent.getAction() == 0) {
                                            selectionHandlerM5602T.f11636x = false;
                                            selectionHandlerM5602T.f11637y = motionEvent.getPointerId(0);
                                            selectionHandlerM5602T.f11638z = false;
                                        }
                                        if (selectionHandlerM5602T.f11638z) {
                                            if (motionEvent.getActionMasked() != 1) {
                                                selectionHandlerM5602T.f11638z = false;
                                            } else {
                                                selectionHandlerM5602T.f11638z = false;
                                            }
                                            bool = Boolean.TRUE;
                                        } else {
                                            if (motionEvent.getPointerCount() < 2) {
                                                th2 = null;
                                                bool = null;
                                            } else {
                                                textExtractionViewModel = selectionHandlerM5602T.f11618f;
                                                if (textExtractionViewModel != null) {
                                                    AbstractC6405j.m14283k("textExtractionViewModel");
                                                    throw null;
                                                }
                                                if (textExtractionViewModel.m5944o()) {
                                                    th2 = null;
                                                    bool = null;
                                                } else {
                                                    iFindPointerIndex = motionEvent.findPointerIndex(selectionHandlerM5602T.f11637y);
                                                    if (iFindPointerIndex < 0) {
                                                        bool = Boolean.TRUE;
                                                    } else {
                                                        if (motionEvent.getActionMasked() == 2) {
                                                            i11 = 2;
                                                        } else if (motionEvent.getActionMasked() == 3) {
                                                            i11 = 3;
                                                        } else {
                                                            if (motionEvent.getActionMasked() == 6) {
                                                            }
                                                            th2 = null;
                                                            bool = Boolean.TRUE;
                                                        }
                                                        textExtractionViewModel2 = selectionHandlerM5602T.f11618f;
                                                        if (textExtractionViewModel2 != null) {
                                                            AbstractC6405j.m14283k("textExtractionViewModel");
                                                            throw null;
                                                        }
                                                        RectF rectFM5938i6 = textExtractionViewModel2.m5938i();
                                                        th2 = null;
                                                        MotionEvent motionEventObtain5 = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), i11, motionEvent.getX(iFindPointerIndex) - rectFM5938i6.left, motionEvent.getY(iFindPointerIndex) - rectFM5938i6.top, motionEvent.getMetaState());
                                                        i12 = i11;
                                                        AbstractC6405j.m14277e(motionEventObtain5, "obtain(...)");
                                                        selectionHandlerM5602T.m5887e(motionEventObtain5);
                                                        if (i12 == 1) {
                                                            z14 = true;
                                                        } else {
                                                            z14 = false;
                                                        }
                                                        selectionHandlerM5602T.f11638z = z14;
                                                        bool = Boolean.TRUE;
                                                    }
                                                }
                                            }
                                            if (bool != null) {
                                                zBooleanValue = bool.booleanValue();
                                            } else {
                                                textExtractionViewModel3 = selectionHandlerM5602T.f11618f;
                                                if (textExtractionViewModel3 != null) {
                                                    AbstractC6405j.m14283k("textExtractionViewModel");
                                                    throw th2;
                                                }
                                                rectFM5938i = textExtractionViewModel3.m5938i();
                                                if (motionEvent.getAction() == 1) {
                                                    textExtractionViewModel4 = selectionHandlerM5602T.f11618f;
                                                    if (textExtractionViewModel4 != null) {
                                                        AbstractC6405j.m14283k("textExtractionViewModel");
                                                        throw th2;
                                                    }
                                                    if (textExtractionViewModel4.f11890j2) {
                                                        loggerBase2.m6514d("process text selection : mode is not text selection", new Object[0]);
                                                    } else {
                                                        if (selectionHandlerM5602T.f11632t == 4) {
                                                            loggerBase2.m6514d("process text selection : is long press mode", new Object[0]);
                                                            z15 = true;
                                                        } else {
                                                            z15 = false;
                                                        }
                                                        if (selectionHandlerM5602T.f11636x) {
                                                            SelectionUtils.f11646a.getClass();
                                                            motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                            if (motionEventM5888a != null) {
                                                                zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                if (zM5887e) {
                                                                    gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                }
                                                                selectionHandlerM5602T.f11636x = zM5887e;
                                                                zBooleanValue = zM5887e;
                                                            } else {
                                                                selectionHandlerM5602T.f11636x = false;
                                                            }
                                                        } else {
                                                            if (motionEvent.getAction() == 0) {
                                                                SelectionUtils.f11646a.getClass();
                                                                if (rectFM5938i.contains(motionEvent.getX(), motionEvent.getY())) {
                                                                    SelectionUtils.f11646a.getClass();
                                                                    motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                                    if (motionEventM5888a != null) {
                                                                        zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                        if (zM5887e) {
                                                                            gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                        }
                                                                        selectionHandlerM5602T.f11636x = zM5887e;
                                                                        zBooleanValue = zM5887e;
                                                                    }
                                                                }
                                                                selectionHandlerM5602T.f11636x = false;
                                                            }
                                                            textExtractionViewModel5 = selectionHandlerM5602T.f11618f;
                                                            if (textExtractionViewModel5 != null) {
                                                                AbstractC6405j.m14283k("textExtractionViewModel");
                                                                throw th2;
                                                            }
                                                            textExtractionViewModel5.f11890j2 = z15;
                                                            selectionHandlerM5602T.f11636x = false;
                                                        }
                                                    }
                                                    zBooleanValue = false;
                                                } else {
                                                    textExtractionViewModel4 = selectionHandlerM5602T.f11618f;
                                                    if (textExtractionViewModel4 != null) {
                                                        AbstractC6405j.m14283k("textExtractionViewModel");
                                                        throw th2;
                                                    }
                                                    if (textExtractionViewModel4.f11890j2) {
                                                        loggerBase2.m6514d("process text selection : mode is not text selection", new Object[0]);
                                                    } else {
                                                        if (selectionHandlerM5602T.f11632t == 4) {
                                                            loggerBase2.m6514d("process text selection : is long press mode", new Object[0]);
                                                            z15 = true;
                                                        } else {
                                                            z15 = false;
                                                        }
                                                        if (selectionHandlerM5602T.f11636x) {
                                                            SelectionUtils.f11646a.getClass();
                                                            motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                            if (motionEventM5888a != null) {
                                                                zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                if (zM5887e) {
                                                                    gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                }
                                                                selectionHandlerM5602T.f11636x = zM5887e;
                                                                zBooleanValue = zM5887e;
                                                            } else {
                                                                selectionHandlerM5602T.f11636x = false;
                                                            }
                                                        } else {
                                                            if (motionEvent.getAction() == 0) {
                                                                SelectionUtils.f11646a.getClass();
                                                                if (rectFM5938i.contains(motionEvent.getX(), motionEvent.getY())) {
                                                                    SelectionUtils.f11646a.getClass();
                                                                    motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                                    if (motionEventM5888a != null) {
                                                                        zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                        if (zM5887e) {
                                                                            gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                        }
                                                                        selectionHandlerM5602T.f11636x = zM5887e;
                                                                        zBooleanValue = zM5887e;
                                                                    }
                                                                }
                                                                selectionHandlerM5602T.f11636x = false;
                                                            }
                                                            textExtractionViewModel5 = selectionHandlerM5602T.f11618f;
                                                            if (textExtractionViewModel5 != null) {
                                                                AbstractC6405j.m14283k("textExtractionViewModel");
                                                                throw th2;
                                                            }
                                                            textExtractionViewModel5.f11890j2 = z15;
                                                            selectionHandlerM5602T.f11636x = false;
                                                        }
                                                    }
                                                    zBooleanValue = false;
                                                }
                                            }
                                            if (!zBooleanValue) {
                                                selectionHandlerM5602T2 = m5602T();
                                                if (selectionHandlerM5602T2.f11632t == 3) {
                                                    z16 = false;
                                                } else {
                                                    z16 = false;
                                                }
                                                if (!z16) {
                                                    if (((GestureDetector) this.f10400o4.getValue()).onTouchEvent(motionEvent)) {
                                                        if (motionEvent.getAction() != 1) {
                                                            z17 = true;
                                                        } else {
                                                            z17 = true;
                                                        }
                                                        if (z17) {
                                                            loggerBase3 = this.f10412x2;
                                                            if (motionEvent.getAction() != 3) {
                                                            }
                                                            if (motionEvent.getAction() != 6) {
                                                            }
                                                            if (m5602T().f11632t == 3) {
                                                                z18 = true;
                                                            } else {
                                                                z18 = false;
                                                            }
                                                            if (!z18) {
                                                                m5599Q().m5623f();
                                                                overlayViewController3 = this.f10391k3;
                                                                if (overlayViewController3 != null) {
                                                                    overlayViewController3.f12735a.shouldDrawRenderer = true;
                                                                }
                                                                if (m5602T().f11632t == 2) {
                                                                    cropBoundaryRectController = this.f10379e3;
                                                                    if (cropBoundaryRectController != null) {
                                                                        AbstractC6405j.m14283k("cropBoundaryRectController");
                                                                        throw th2;
                                                                    }
                                                                    CropBoundaryHolder cropBoundaryHolder9 = this.f10329F2;
                                                                    cropBoundaryRectController.m5891b(cropBoundaryHolder9.f11653b, cropBoundaryHolder9.f11652a, true);
                                                                    overlayViewController4 = this.f10391k3;
                                                                    if (overlayViewController4 != null) {
                                                                        OverlayView overlayView9 = overlayViewController4.f12735a;
                                                                        overlayView9.f12717h2 = false;
                                                                        overlayView9.invalidate();
                                                                    }
                                                                    m5602T().f11632t = 0;
                                                                    return true;
                                                                }
                                                                if (m5602T().f11632t != 4) {
                                                                    m5598P().m5822a();
                                                                    if (m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState) {
                                                                        loggerBase3.m6514d("Ignore touch down event because move is started in text selection area .", new Object[0]);
                                                                        m5596N().f11341b = GestureState.SelectedState.f11339a;
                                                                        return true;
                                                                    }
                                                                    m5591I().m5691i(m5596N());
                                                                    gestureState = m5596N().f11341b;
                                                                    if (gestureState instanceof GestureState.ResizedWithHandlerState) {
                                                                        selectionMethod = SelectionMethod.SELECTION_METHOD_RESIZE_HANDLER;
                                                                    } else if (gestureState instanceof GestureState.ResizedWithLineState) {
                                                                        selectionMethod = SelectionMethod.SELECTION_METHOD_RESIZE_LINE;
                                                                    } else if (gestureState instanceof GestureState.MovingSelectionAreaState) {
                                                                        selectionMethod = SelectionMethod.SELECTION_METHOD_MOVE;
                                                                    } else {
                                                                        selectionMethod = SelectionMethod.SELECTION_METHOD_DRAWING;
                                                                    }
                                                                    SelectionHandler.m5883c(m5602T(), motionEvent, selectionMethod);
                                                                    return true;
                                                                }
                                                            }
                                                        } else if (motionEvent.getAction() == 0) {
                                                            if (!(m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                                                                textExtractionViewHelper = m5603U().f11878Q;
                                                                if (textExtractionViewHelper != null) {
                                                                    AbstractC6405j.m14283k("textExtractionViewHelper");
                                                                    throw th2;
                                                                }
                                                                textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
                                                                str = "";
                                                                if (textExtractionDrawHelperWrapper != null) {
                                                                    str = selectedText;
                                                                }
                                                                textExtractionViewHelper.f11850l = str;
                                                                if (textExtractionDrawHelperWrapper != null) {
                                                                    textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
                                                                }
                                                                m5603U().m5940k();
                                                            }
                                                            m5585B();
                                                            aiSelectMainLayoutBinding = this.f10377d3;
                                                            if (aiSelectMainLayoutBinding != null) {
                                                                AbstractC6405j.m14283k("binding");
                                                                throw th2;
                                                            }
                                                            aiSelectMainLayoutBinding.f25716e.postDelayed(this.f10361V2, 120L);
                                                            overlayViewController2 = this.f10391k3;
                                                            if (overlayViewController2 != null) {
                                                                overlayViewController2.f12735a.m6142a();
                                                                return true;
                                                            }
                                                        }
                                                    } else if (motionEvent.getAction() == 0) {
                                                        if (!(m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                                                            textExtractionViewHelper = m5603U().f11878Q;
                                                            if (textExtractionViewHelper != null) {
                                                                AbstractC6405j.m14283k("textExtractionViewHelper");
                                                                throw th2;
                                                            }
                                                            textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
                                                            str = "";
                                                            if (textExtractionDrawHelperWrapper != null) {
                                                                str = selectedText;
                                                            }
                                                            textExtractionViewHelper.f11850l = str;
                                                            if (textExtractionDrawHelperWrapper != null) {
                                                                textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
                                                            }
                                                            m5603U().m5940k();
                                                        }
                                                        m5585B();
                                                        aiSelectMainLayoutBinding = this.f10377d3;
                                                        if (aiSelectMainLayoutBinding != null) {
                                                            AbstractC6405j.m14283k("binding");
                                                            throw th2;
                                                        }
                                                        aiSelectMainLayoutBinding.f25716e.postDelayed(this.f10361V2, 120L);
                                                        overlayViewController2 = this.f10391k3;
                                                        if (overlayViewController2 != null) {
                                                            overlayViewController2.f12735a.m6142a();
                                                            return true;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        th2 = null;
                                        if (bool != null) {
                                            zBooleanValue = bool.booleanValue();
                                        } else {
                                            textExtractionViewModel3 = selectionHandlerM5602T.f11618f;
                                            if (textExtractionViewModel3 != null) {
                                                AbstractC6405j.m14283k("textExtractionViewModel");
                                                throw th2;
                                            }
                                            rectFM5938i = textExtractionViewModel3.m5938i();
                                            if (motionEvent.getAction() == 1) {
                                                textExtractionViewModel4 = selectionHandlerM5602T.f11618f;
                                                if (textExtractionViewModel4 != null) {
                                                    AbstractC6405j.m14283k("textExtractionViewModel");
                                                    throw th2;
                                                }
                                                if (textExtractionViewModel4.f11890j2) {
                                                    loggerBase2.m6514d("process text selection : mode is not text selection", new Object[0]);
                                                } else {
                                                    if (selectionHandlerM5602T.f11632t == 4) {
                                                        loggerBase2.m6514d("process text selection : is long press mode", new Object[0]);
                                                        z15 = true;
                                                    } else {
                                                        z15 = false;
                                                    }
                                                    if (selectionHandlerM5602T.f11636x) {
                                                        SelectionUtils.f11646a.getClass();
                                                        motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                        if (motionEventM5888a != null) {
                                                            zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                            if (zM5887e) {
                                                                gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                            }
                                                            selectionHandlerM5602T.f11636x = zM5887e;
                                                            zBooleanValue = zM5887e;
                                                        } else {
                                                            selectionHandlerM5602T.f11636x = false;
                                                        }
                                                    } else {
                                                        if (motionEvent.getAction() == 0) {
                                                            SelectionUtils.f11646a.getClass();
                                                            if (rectFM5938i.contains(motionEvent.getX(), motionEvent.getY())) {
                                                                SelectionUtils.f11646a.getClass();
                                                                motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                                if (motionEventM5888a != null) {
                                                                    zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                    if (zM5887e) {
                                                                        gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                    }
                                                                    selectionHandlerM5602T.f11636x = zM5887e;
                                                                    zBooleanValue = zM5887e;
                                                                }
                                                            }
                                                            selectionHandlerM5602T.f11636x = false;
                                                        }
                                                        textExtractionViewModel5 = selectionHandlerM5602T.f11618f;
                                                        if (textExtractionViewModel5 != null) {
                                                            AbstractC6405j.m14283k("textExtractionViewModel");
                                                            throw th2;
                                                        }
                                                        textExtractionViewModel5.f11890j2 = z15;
                                                        selectionHandlerM5602T.f11636x = false;
                                                    }
                                                }
                                                zBooleanValue = false;
                                            } else {
                                                textExtractionViewModel4 = selectionHandlerM5602T.f11618f;
                                                if (textExtractionViewModel4 != null) {
                                                    AbstractC6405j.m14283k("textExtractionViewModel");
                                                    throw th2;
                                                }
                                                if (textExtractionViewModel4.f11890j2) {
                                                    loggerBase2.m6514d("process text selection : mode is not text selection", new Object[0]);
                                                } else {
                                                    if (selectionHandlerM5602T.f11632t == 4) {
                                                        loggerBase2.m6514d("process text selection : is long press mode", new Object[0]);
                                                        z15 = true;
                                                    } else {
                                                        z15 = false;
                                                    }
                                                    if (selectionHandlerM5602T.f11636x) {
                                                        SelectionUtils.f11646a.getClass();
                                                        motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                        if (motionEventM5888a != null) {
                                                            zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                            if (zM5887e) {
                                                                gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                            }
                                                            selectionHandlerM5602T.f11636x = zM5887e;
                                                            zBooleanValue = zM5887e;
                                                        } else {
                                                            selectionHandlerM5602T.f11636x = false;
                                                        }
                                                    } else {
                                                        if (motionEvent.getAction() == 0) {
                                                            SelectionUtils.f11646a.getClass();
                                                            if (rectFM5938i.contains(motionEvent.getX(), motionEvent.getY())) {
                                                                SelectionUtils.f11646a.getClass();
                                                                motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                                if (motionEventM5888a != null) {
                                                                    zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                    if (zM5887e) {
                                                                        gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                    }
                                                                    selectionHandlerM5602T.f11636x = zM5887e;
                                                                    zBooleanValue = zM5887e;
                                                                }
                                                            }
                                                            selectionHandlerM5602T.f11636x = false;
                                                        }
                                                        textExtractionViewModel5 = selectionHandlerM5602T.f11618f;
                                                        if (textExtractionViewModel5 != null) {
                                                            AbstractC6405j.m14283k("textExtractionViewModel");
                                                            throw th2;
                                                        }
                                                        textExtractionViewModel5.f11890j2 = z15;
                                                        selectionHandlerM5602T.f11636x = false;
                                                    }
                                                }
                                                zBooleanValue = false;
                                            }
                                        }
                                        if (!zBooleanValue) {
                                            selectionHandlerM5602T2 = m5602T();
                                            if (selectionHandlerM5602T2.f11632t == 3) {
                                                z16 = false;
                                            } else {
                                                z16 = false;
                                            }
                                            if (!z16) {
                                                if (((GestureDetector) this.f10400o4.getValue()).onTouchEvent(motionEvent)) {
                                                    if (motionEvent.getAction() != 1) {
                                                        z17 = true;
                                                    } else {
                                                        z17 = true;
                                                    }
                                                    if (z17) {
                                                        loggerBase3 = this.f10412x2;
                                                        if (motionEvent.getAction() != 3) {
                                                        }
                                                        if (motionEvent.getAction() != 6) {
                                                        }
                                                        if (m5602T().f11632t == 3) {
                                                            z18 = true;
                                                        } else {
                                                            z18 = false;
                                                        }
                                                        if (!z18) {
                                                            m5599Q().m5623f();
                                                            overlayViewController3 = this.f10391k3;
                                                            if (overlayViewController3 != null) {
                                                                overlayViewController3.f12735a.shouldDrawRenderer = true;
                                                            }
                                                            if (m5602T().f11632t == 2) {
                                                                cropBoundaryRectController = this.f10379e3;
                                                                if (cropBoundaryRectController != null) {
                                                                    AbstractC6405j.m14283k("cropBoundaryRectController");
                                                                    throw th2;
                                                                }
                                                                CropBoundaryHolder cropBoundaryHolder10 = this.f10329F2;
                                                                cropBoundaryRectController.m5891b(cropBoundaryHolder10.f11653b, cropBoundaryHolder10.f11652a, true);
                                                                overlayViewController4 = this.f10391k3;
                                                                if (overlayViewController4 != null) {
                                                                    OverlayView overlayView10 = overlayViewController4.f12735a;
                                                                    overlayView10.f12717h2 = false;
                                                                    overlayView10.invalidate();
                                                                }
                                                                m5602T().f11632t = 0;
                                                                return true;
                                                            }
                                                            if (m5602T().f11632t != 4) {
                                                                m5598P().m5822a();
                                                                if (m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState) {
                                                                    loggerBase3.m6514d("Ignore touch down event because move is started in text selection area .", new Object[0]);
                                                                    m5596N().f11341b = GestureState.SelectedState.f11339a;
                                                                    return true;
                                                                }
                                                                m5591I().m5691i(m5596N());
                                                                gestureState = m5596N().f11341b;
                                                                if (gestureState instanceof GestureState.ResizedWithHandlerState) {
                                                                    selectionMethod = SelectionMethod.SELECTION_METHOD_RESIZE_HANDLER;
                                                                } else if (gestureState instanceof GestureState.ResizedWithLineState) {
                                                                    selectionMethod = SelectionMethod.SELECTION_METHOD_RESIZE_LINE;
                                                                } else if (gestureState instanceof GestureState.MovingSelectionAreaState) {
                                                                    selectionMethod = SelectionMethod.SELECTION_METHOD_MOVE;
                                                                } else {
                                                                    selectionMethod = SelectionMethod.SELECTION_METHOD_DRAWING;
                                                                }
                                                                SelectionHandler.m5883c(m5602T(), motionEvent, selectionMethod);
                                                                return true;
                                                            }
                                                        }
                                                    } else if (motionEvent.getAction() == 0) {
                                                        if (!(m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                                                            textExtractionViewHelper = m5603U().f11878Q;
                                                            if (textExtractionViewHelper != null) {
                                                                AbstractC6405j.m14283k("textExtractionViewHelper");
                                                                throw th2;
                                                            }
                                                            textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
                                                            str = "";
                                                            if (textExtractionDrawHelperWrapper != null) {
                                                                str = selectedText;
                                                            }
                                                            textExtractionViewHelper.f11850l = str;
                                                            if (textExtractionDrawHelperWrapper != null) {
                                                                textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
                                                            }
                                                            m5603U().m5940k();
                                                        }
                                                        m5585B();
                                                        aiSelectMainLayoutBinding = this.f10377d3;
                                                        if (aiSelectMainLayoutBinding != null) {
                                                            AbstractC6405j.m14283k("binding");
                                                            throw th2;
                                                        }
                                                        aiSelectMainLayoutBinding.f25716e.postDelayed(this.f10361V2, 120L);
                                                        overlayViewController2 = this.f10391k3;
                                                        if (overlayViewController2 != null) {
                                                            overlayViewController2.f12735a.m6142a();
                                                            return true;
                                                        }
                                                    }
                                                } else if (motionEvent.getAction() == 0) {
                                                    if (!(m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                                                        textExtractionViewHelper = m5603U().f11878Q;
                                                        if (textExtractionViewHelper != null) {
                                                            AbstractC6405j.m14283k("textExtractionViewHelper");
                                                            throw th2;
                                                        }
                                                        textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
                                                        str = "";
                                                        if (textExtractionDrawHelperWrapper != null) {
                                                            str = selectedText;
                                                        }
                                                        textExtractionViewHelper.f11850l = str;
                                                        if (textExtractionDrawHelperWrapper != null) {
                                                            textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
                                                        }
                                                        m5603U().m5940k();
                                                    }
                                                    m5585B();
                                                    aiSelectMainLayoutBinding = this.f10377d3;
                                                    if (aiSelectMainLayoutBinding != null) {
                                                        AbstractC6405j.m14283k("binding");
                                                        throw th2;
                                                    }
                                                    aiSelectMainLayoutBinding.f25716e.postDelayed(this.f10361V2, 120L);
                                                    overlayViewController2 = this.f10391k3;
                                                    if (overlayViewController2 != null) {
                                                        overlayViewController2.f12735a.m6142a();
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (motionEvent.getAction() == 0) {
                                gestureStateManager.f11340a.add(Long.valueOf(motionEvent.getDownTime()));
                                return true;
                            }
                        } else {
                            PendingTouchHandler pendingTouchHandler6 = this.f10402p4;
                            if (m5596N().f11341b instanceof GestureState.InitializeState) {
                                z13 = true;
                            } else {
                                aiSelectMainLayoutBinding2 = this.f10377d3;
                                if (aiSelectMainLayoutBinding2 != null) {
                                    AbstractC6405j.m14283k("binding");
                                    throw null;
                                }
                                aiSelectGuideText = aiSelectMainLayoutBinding2.f11944k2;
                                AbstractC6405j.m14277e(aiSelectGuideText, "aiSelectGuideText");
                                if (aiSelectGuideText.getVisibility() == 0) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                            }
                            pendingTouchHandler6.m5819a(motionEvent, z13);
                            if (!(m5596N().f11341b instanceof GestureState.InitializeState)) {
                                selectionHandlerM5602T = m5602T();
                                loggerBase2 = selectionHandlerM5602T.f11615c;
                                if (motionEvent.getAction() == 0) {
                                    selectionHandlerM5602T.f11636x = false;
                                    selectionHandlerM5602T.f11637y = motionEvent.getPointerId(0);
                                    selectionHandlerM5602T.f11638z = false;
                                }
                                if (selectionHandlerM5602T.f11638z) {
                                    if (motionEvent.getActionMasked() != 1) {
                                        selectionHandlerM5602T.f11638z = false;
                                    } else {
                                        selectionHandlerM5602T.f11638z = false;
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (motionEvent.getPointerCount() < 2) {
                                        th2 = null;
                                        bool = null;
                                    } else {
                                        textExtractionViewModel = selectionHandlerM5602T.f11618f;
                                        if (textExtractionViewModel != null) {
                                            AbstractC6405j.m14283k("textExtractionViewModel");
                                            throw null;
                                        }
                                        if (textExtractionViewModel.m5944o()) {
                                            th2 = null;
                                            bool = null;
                                        } else {
                                            iFindPointerIndex = motionEvent.findPointerIndex(selectionHandlerM5602T.f11637y);
                                            if (iFindPointerIndex < 0) {
                                                bool = Boolean.TRUE;
                                            } else {
                                                if (motionEvent.getActionMasked() == 2) {
                                                    i11 = 2;
                                                } else if (motionEvent.getActionMasked() == 3) {
                                                    i11 = 3;
                                                } else {
                                                    if (motionEvent.getActionMasked() == 6) {
                                                    }
                                                    th2 = null;
                                                    bool = Boolean.TRUE;
                                                }
                                                textExtractionViewModel2 = selectionHandlerM5602T.f11618f;
                                                if (textExtractionViewModel2 != null) {
                                                    AbstractC6405j.m14283k("textExtractionViewModel");
                                                    throw null;
                                                }
                                                RectF rectFM5938i7 = textExtractionViewModel2.m5938i();
                                                th2 = null;
                                                MotionEvent motionEventObtain6 = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), i11, motionEvent.getX(iFindPointerIndex) - rectFM5938i7.left, motionEvent.getY(iFindPointerIndex) - rectFM5938i7.top, motionEvent.getMetaState());
                                                i12 = i11;
                                                AbstractC6405j.m14277e(motionEventObtain6, "obtain(...)");
                                                selectionHandlerM5602T.m5887e(motionEventObtain6);
                                                if (i12 == 1) {
                                                    z14 = true;
                                                } else {
                                                    z14 = false;
                                                }
                                                selectionHandlerM5602T.f11638z = z14;
                                                bool = Boolean.TRUE;
                                            }
                                        }
                                    }
                                    if (bool != null) {
                                        zBooleanValue = bool.booleanValue();
                                    } else {
                                        textExtractionViewModel3 = selectionHandlerM5602T.f11618f;
                                        if (textExtractionViewModel3 != null) {
                                            AbstractC6405j.m14283k("textExtractionViewModel");
                                            throw th2;
                                        }
                                        rectFM5938i = textExtractionViewModel3.m5938i();
                                        if (motionEvent.getAction() == 1) {
                                            textExtractionViewModel4 = selectionHandlerM5602T.f11618f;
                                            if (textExtractionViewModel4 != null) {
                                                AbstractC6405j.m14283k("textExtractionViewModel");
                                                throw th2;
                                            }
                                            if (textExtractionViewModel4.f11890j2) {
                                                loggerBase2.m6514d("process text selection : mode is not text selection", new Object[0]);
                                            } else {
                                                if (selectionHandlerM5602T.f11632t == 4) {
                                                    loggerBase2.m6514d("process text selection : is long press mode", new Object[0]);
                                                    z15 = true;
                                                } else {
                                                    z15 = false;
                                                }
                                                if (selectionHandlerM5602T.f11636x) {
                                                    SelectionUtils.f11646a.getClass();
                                                    motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                    if (motionEventM5888a != null) {
                                                        zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                        if (zM5887e) {
                                                            gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                        }
                                                        selectionHandlerM5602T.f11636x = zM5887e;
                                                        zBooleanValue = zM5887e;
                                                    } else {
                                                        selectionHandlerM5602T.f11636x = false;
                                                    }
                                                } else {
                                                    if (motionEvent.getAction() == 0) {
                                                        SelectionUtils.f11646a.getClass();
                                                        if (rectFM5938i.contains(motionEvent.getX(), motionEvent.getY())) {
                                                            SelectionUtils.f11646a.getClass();
                                                            motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                            if (motionEventM5888a != null) {
                                                                zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                if (zM5887e) {
                                                                    gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                }
                                                                selectionHandlerM5602T.f11636x = zM5887e;
                                                                zBooleanValue = zM5887e;
                                                            }
                                                        }
                                                        selectionHandlerM5602T.f11636x = false;
                                                    }
                                                    textExtractionViewModel5 = selectionHandlerM5602T.f11618f;
                                                    if (textExtractionViewModel5 != null) {
                                                        AbstractC6405j.m14283k("textExtractionViewModel");
                                                        throw th2;
                                                    }
                                                    textExtractionViewModel5.f11890j2 = z15;
                                                    selectionHandlerM5602T.f11636x = false;
                                                }
                                            }
                                            zBooleanValue = false;
                                        } else {
                                            textExtractionViewModel4 = selectionHandlerM5602T.f11618f;
                                            if (textExtractionViewModel4 != null) {
                                                AbstractC6405j.m14283k("textExtractionViewModel");
                                                throw th2;
                                            }
                                            if (textExtractionViewModel4.f11890j2) {
                                                loggerBase2.m6514d("process text selection : mode is not text selection", new Object[0]);
                                            } else {
                                                if (selectionHandlerM5602T.f11632t == 4) {
                                                    loggerBase2.m6514d("process text selection : is long press mode", new Object[0]);
                                                    z15 = true;
                                                } else {
                                                    z15 = false;
                                                }
                                                if (selectionHandlerM5602T.f11636x) {
                                                    SelectionUtils.f11646a.getClass();
                                                    motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                    if (motionEventM5888a != null) {
                                                        zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                        if (zM5887e) {
                                                            gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                        }
                                                        selectionHandlerM5602T.f11636x = zM5887e;
                                                        zBooleanValue = zM5887e;
                                                    } else {
                                                        selectionHandlerM5602T.f11636x = false;
                                                    }
                                                } else {
                                                    if (motionEvent.getAction() == 0) {
                                                        SelectionUtils.f11646a.getClass();
                                                        if (rectFM5938i.contains(motionEvent.getX(), motionEvent.getY())) {
                                                            SelectionUtils.f11646a.getClass();
                                                            motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                            if (motionEventM5888a != null) {
                                                                zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                                if (zM5887e) {
                                                                    gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                                }
                                                                selectionHandlerM5602T.f11636x = zM5887e;
                                                                zBooleanValue = zM5887e;
                                                            }
                                                        }
                                                        selectionHandlerM5602T.f11636x = false;
                                                    }
                                                    textExtractionViewModel5 = selectionHandlerM5602T.f11618f;
                                                    if (textExtractionViewModel5 != null) {
                                                        AbstractC6405j.m14283k("textExtractionViewModel");
                                                        throw th2;
                                                    }
                                                    textExtractionViewModel5.f11890j2 = z15;
                                                    selectionHandlerM5602T.f11636x = false;
                                                }
                                            }
                                            zBooleanValue = false;
                                        }
                                    }
                                    if (!zBooleanValue) {
                                        selectionHandlerM5602T2 = m5602T();
                                        if (selectionHandlerM5602T2.f11632t == 3) {
                                            z16 = false;
                                        } else {
                                            z16 = false;
                                        }
                                        if (!z16) {
                                            if (((GestureDetector) this.f10400o4.getValue()).onTouchEvent(motionEvent)) {
                                                if (motionEvent.getAction() != 1) {
                                                    z17 = true;
                                                } else {
                                                    z17 = true;
                                                }
                                                if (z17) {
                                                    loggerBase3 = this.f10412x2;
                                                    if (motionEvent.getAction() != 3) {
                                                    }
                                                    if (motionEvent.getAction() != 6) {
                                                    }
                                                    if (m5602T().f11632t == 3) {
                                                        z18 = true;
                                                    } else {
                                                        z18 = false;
                                                    }
                                                    if (!z18) {
                                                        m5599Q().m5623f();
                                                        overlayViewController3 = this.f10391k3;
                                                        if (overlayViewController3 != null) {
                                                            overlayViewController3.f12735a.shouldDrawRenderer = true;
                                                        }
                                                        if (m5602T().f11632t == 2) {
                                                            cropBoundaryRectController = this.f10379e3;
                                                            if (cropBoundaryRectController != null) {
                                                                AbstractC6405j.m14283k("cropBoundaryRectController");
                                                                throw th2;
                                                            }
                                                            CropBoundaryHolder cropBoundaryHolder11 = this.f10329F2;
                                                            cropBoundaryRectController.m5891b(cropBoundaryHolder11.f11653b, cropBoundaryHolder11.f11652a, true);
                                                            overlayViewController4 = this.f10391k3;
                                                            if (overlayViewController4 != null) {
                                                                OverlayView overlayView11 = overlayViewController4.f12735a;
                                                                overlayView11.f12717h2 = false;
                                                                overlayView11.invalidate();
                                                            }
                                                            m5602T().f11632t = 0;
                                                            return true;
                                                        }
                                                        if (m5602T().f11632t != 4) {
                                                            m5598P().m5822a();
                                                            if (m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState) {
                                                                loggerBase3.m6514d("Ignore touch down event because move is started in text selection area .", new Object[0]);
                                                                m5596N().f11341b = GestureState.SelectedState.f11339a;
                                                                return true;
                                                            }
                                                            m5591I().m5691i(m5596N());
                                                            gestureState = m5596N().f11341b;
                                                            if (gestureState instanceof GestureState.ResizedWithHandlerState) {
                                                                selectionMethod = SelectionMethod.SELECTION_METHOD_RESIZE_HANDLER;
                                                            } else if (gestureState instanceof GestureState.ResizedWithLineState) {
                                                                selectionMethod = SelectionMethod.SELECTION_METHOD_RESIZE_LINE;
                                                            } else if (gestureState instanceof GestureState.MovingSelectionAreaState) {
                                                                selectionMethod = SelectionMethod.SELECTION_METHOD_MOVE;
                                                            } else {
                                                                selectionMethod = SelectionMethod.SELECTION_METHOD_DRAWING;
                                                            }
                                                            SelectionHandler.m5883c(m5602T(), motionEvent, selectionMethod);
                                                            return true;
                                                        }
                                                    }
                                                } else if (motionEvent.getAction() == 0) {
                                                    if (!(m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                                                        textExtractionViewHelper = m5603U().f11878Q;
                                                        if (textExtractionViewHelper != null) {
                                                            AbstractC6405j.m14283k("textExtractionViewHelper");
                                                            throw th2;
                                                        }
                                                        textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
                                                        str = "";
                                                        if (textExtractionDrawHelperWrapper != null) {
                                                            str = selectedText;
                                                        }
                                                        textExtractionViewHelper.f11850l = str;
                                                        if (textExtractionDrawHelperWrapper != null) {
                                                            textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
                                                        }
                                                        m5603U().m5940k();
                                                    }
                                                    m5585B();
                                                    aiSelectMainLayoutBinding = this.f10377d3;
                                                    if (aiSelectMainLayoutBinding != null) {
                                                        AbstractC6405j.m14283k("binding");
                                                        throw th2;
                                                    }
                                                    aiSelectMainLayoutBinding.f25716e.postDelayed(this.f10361V2, 120L);
                                                    overlayViewController2 = this.f10391k3;
                                                    if (overlayViewController2 != null) {
                                                        overlayViewController2.f12735a.m6142a();
                                                        return true;
                                                    }
                                                }
                                            } else if (motionEvent.getAction() == 0) {
                                                if (!(m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                                                    textExtractionViewHelper = m5603U().f11878Q;
                                                    if (textExtractionViewHelper != null) {
                                                        AbstractC6405j.m14283k("textExtractionViewHelper");
                                                        throw th2;
                                                    }
                                                    textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
                                                    str = "";
                                                    if (textExtractionDrawHelperWrapper != null) {
                                                        str = selectedText;
                                                    }
                                                    textExtractionViewHelper.f11850l = str;
                                                    if (textExtractionDrawHelperWrapper != null) {
                                                        textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
                                                    }
                                                    m5603U().m5940k();
                                                }
                                                m5585B();
                                                aiSelectMainLayoutBinding = this.f10377d3;
                                                if (aiSelectMainLayoutBinding != null) {
                                                    AbstractC6405j.m14283k("binding");
                                                    throw th2;
                                                }
                                                aiSelectMainLayoutBinding.f25716e.postDelayed(this.f10361V2, 120L);
                                                overlayViewController2 = this.f10391k3;
                                                if (overlayViewController2 != null) {
                                                    overlayViewController2.f12735a.m6142a();
                                                    return true;
                                                }
                                            }
                                        }
                                    }
                                }
                                th2 = null;
                                if (bool != null) {
                                    zBooleanValue = bool.booleanValue();
                                } else {
                                    textExtractionViewModel3 = selectionHandlerM5602T.f11618f;
                                    if (textExtractionViewModel3 != null) {
                                        AbstractC6405j.m14283k("textExtractionViewModel");
                                        throw th2;
                                    }
                                    rectFM5938i = textExtractionViewModel3.m5938i();
                                    if (motionEvent.getAction() == 1) {
                                        textExtractionViewModel4 = selectionHandlerM5602T.f11618f;
                                        if (textExtractionViewModel4 != null) {
                                            AbstractC6405j.m14283k("textExtractionViewModel");
                                            throw th2;
                                        }
                                        if (textExtractionViewModel4.f11890j2) {
                                            loggerBase2.m6514d("process text selection : mode is not text selection", new Object[0]);
                                        } else {
                                            if (selectionHandlerM5602T.f11632t == 4) {
                                                loggerBase2.m6514d("process text selection : is long press mode", new Object[0]);
                                                z15 = true;
                                            } else {
                                                z15 = false;
                                            }
                                            if (selectionHandlerM5602T.f11636x) {
                                                SelectionUtils.f11646a.getClass();
                                                motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                if (motionEventM5888a != null) {
                                                    zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                    if (zM5887e) {
                                                        gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                    }
                                                    selectionHandlerM5602T.f11636x = zM5887e;
                                                    zBooleanValue = zM5887e;
                                                } else {
                                                    selectionHandlerM5602T.f11636x = false;
                                                }
                                            } else {
                                                if (motionEvent.getAction() == 0) {
                                                    SelectionUtils.f11646a.getClass();
                                                    if (rectFM5938i.contains(motionEvent.getX(), motionEvent.getY())) {
                                                        SelectionUtils.f11646a.getClass();
                                                        motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                        if (motionEventM5888a != null) {
                                                            zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                            if (zM5887e) {
                                                                gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                            }
                                                            selectionHandlerM5602T.f11636x = zM5887e;
                                                            zBooleanValue = zM5887e;
                                                        }
                                                    }
                                                    selectionHandlerM5602T.f11636x = false;
                                                }
                                                textExtractionViewModel5 = selectionHandlerM5602T.f11618f;
                                                if (textExtractionViewModel5 != null) {
                                                    AbstractC6405j.m14283k("textExtractionViewModel");
                                                    throw th2;
                                                }
                                                textExtractionViewModel5.f11890j2 = z15;
                                                selectionHandlerM5602T.f11636x = false;
                                            }
                                        }
                                        zBooleanValue = false;
                                    } else {
                                        textExtractionViewModel4 = selectionHandlerM5602T.f11618f;
                                        if (textExtractionViewModel4 != null) {
                                            AbstractC6405j.m14283k("textExtractionViewModel");
                                            throw th2;
                                        }
                                        if (textExtractionViewModel4.f11890j2) {
                                            loggerBase2.m6514d("process text selection : mode is not text selection", new Object[0]);
                                        } else {
                                            if (selectionHandlerM5602T.f11632t == 4) {
                                                loggerBase2.m6514d("process text selection : is long press mode", new Object[0]);
                                                z15 = true;
                                            } else {
                                                z15 = false;
                                            }
                                            if (selectionHandlerM5602T.f11636x) {
                                                SelectionUtils.f11646a.getClass();
                                                motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                if (motionEventM5888a != null) {
                                                    zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                    if (zM5887e) {
                                                        gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                    }
                                                    selectionHandlerM5602T.f11636x = zM5887e;
                                                    zBooleanValue = zM5887e;
                                                } else {
                                                    selectionHandlerM5602T.f11636x = false;
                                                }
                                            } else {
                                                if (motionEvent.getAction() == 0) {
                                                    SelectionUtils.f11646a.getClass();
                                                    if (rectFM5938i.contains(motionEvent.getX(), motionEvent.getY())) {
                                                        SelectionUtils.f11646a.getClass();
                                                        motionEventM5888a = SelectionUtils.m5888a(motionEvent, rectFM5938i);
                                                        if (motionEventM5888a != null) {
                                                            zM5887e = selectionHandlerM5602T.m5887e(motionEventM5888a);
                                                            if (zM5887e) {
                                                                gestureStateManager2.f11341b = GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState.f11332a;
                                                            }
                                                            selectionHandlerM5602T.f11636x = zM5887e;
                                                            zBooleanValue = zM5887e;
                                                        }
                                                    }
                                                    selectionHandlerM5602T.f11636x = false;
                                                }
                                                textExtractionViewModel5 = selectionHandlerM5602T.f11618f;
                                                if (textExtractionViewModel5 != null) {
                                                    AbstractC6405j.m14283k("textExtractionViewModel");
                                                    throw th2;
                                                }
                                                textExtractionViewModel5.f11890j2 = z15;
                                                selectionHandlerM5602T.f11636x = false;
                                            }
                                        }
                                        zBooleanValue = false;
                                    }
                                }
                                if (!zBooleanValue) {
                                    selectionHandlerM5602T2 = m5602T();
                                    if (selectionHandlerM5602T2.f11632t == 3) {
                                        z16 = false;
                                    } else {
                                        z16 = false;
                                    }
                                    if (!z16) {
                                        if (((GestureDetector) this.f10400o4.getValue()).onTouchEvent(motionEvent)) {
                                            if (motionEvent.getAction() != 1) {
                                                z17 = true;
                                            } else {
                                                z17 = true;
                                            }
                                            if (z17) {
                                                loggerBase3 = this.f10412x2;
                                                if (motionEvent.getAction() != 3) {
                                                }
                                                if (motionEvent.getAction() != 6) {
                                                }
                                                if (m5602T().f11632t == 3) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                if (!z18) {
                                                    m5599Q().m5623f();
                                                    overlayViewController3 = this.f10391k3;
                                                    if (overlayViewController3 != null) {
                                                        overlayViewController3.f12735a.shouldDrawRenderer = true;
                                                    }
                                                    if (m5602T().f11632t == 2) {
                                                        cropBoundaryRectController = this.f10379e3;
                                                        if (cropBoundaryRectController != null) {
                                                            AbstractC6405j.m14283k("cropBoundaryRectController");
                                                            throw th2;
                                                        }
                                                        CropBoundaryHolder cropBoundaryHolder12 = this.f10329F2;
                                                        cropBoundaryRectController.m5891b(cropBoundaryHolder12.f11653b, cropBoundaryHolder12.f11652a, true);
                                                        overlayViewController4 = this.f10391k3;
                                                        if (overlayViewController4 != null) {
                                                            OverlayView overlayView12 = overlayViewController4.f12735a;
                                                            overlayView12.f12717h2 = false;
                                                            overlayView12.invalidate();
                                                        }
                                                        m5602T().f11632t = 0;
                                                        return true;
                                                    }
                                                    if (m5602T().f11632t != 4) {
                                                        m5598P().m5822a();
                                                        if (m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState) {
                                                            loggerBase3.m6514d("Ignore touch down event because move is started in text selection area .", new Object[0]);
                                                            m5596N().f11341b = GestureState.SelectedState.f11339a;
                                                            return true;
                                                        }
                                                        m5591I().m5691i(m5596N());
                                                        gestureState = m5596N().f11341b;
                                                        if (gestureState instanceof GestureState.ResizedWithHandlerState) {
                                                            selectionMethod = SelectionMethod.SELECTION_METHOD_RESIZE_HANDLER;
                                                        } else if (gestureState instanceof GestureState.ResizedWithLineState) {
                                                            selectionMethod = SelectionMethod.SELECTION_METHOD_RESIZE_LINE;
                                                        } else if (gestureState instanceof GestureState.MovingSelectionAreaState) {
                                                            selectionMethod = SelectionMethod.SELECTION_METHOD_MOVE;
                                                        } else {
                                                            selectionMethod = SelectionMethod.SELECTION_METHOD_DRAWING;
                                                        }
                                                        SelectionHandler.m5883c(m5602T(), motionEvent, selectionMethod);
                                                        return true;
                                                    }
                                                }
                                            } else if (motionEvent.getAction() == 0) {
                                                if (!(m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                                                    textExtractionViewHelper = m5603U().f11878Q;
                                                    if (textExtractionViewHelper != null) {
                                                        AbstractC6405j.m14283k("textExtractionViewHelper");
                                                        throw th2;
                                                    }
                                                    textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
                                                    str = "";
                                                    if (textExtractionDrawHelperWrapper != null) {
                                                        str = selectedText;
                                                    }
                                                    textExtractionViewHelper.f11850l = str;
                                                    if (textExtractionDrawHelperWrapper != null) {
                                                        textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
                                                    }
                                                    m5603U().m5940k();
                                                }
                                                m5585B();
                                                aiSelectMainLayoutBinding = this.f10377d3;
                                                if (aiSelectMainLayoutBinding != null) {
                                                    AbstractC6405j.m14283k("binding");
                                                    throw th2;
                                                }
                                                aiSelectMainLayoutBinding.f25716e.postDelayed(this.f10361V2, 120L);
                                                overlayViewController2 = this.f10391k3;
                                                if (overlayViewController2 != null) {
                                                    overlayViewController2.f12735a.m6142a();
                                                    return true;
                                                }
                                            }
                                        } else if (motionEvent.getAction() == 0) {
                                            if (!(m5596N().f11341b instanceof GestureState.IgnoreDrawingEventByTextAndTranslateSelectionState)) {
                                                textExtractionViewHelper = m5603U().f11878Q;
                                                if (textExtractionViewHelper != null) {
                                                    AbstractC6405j.m14283k("textExtractionViewHelper");
                                                    throw th2;
                                                }
                                                textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
                                                str = "";
                                                if (textExtractionDrawHelperWrapper != null) {
                                                    str = selectedText;
                                                }
                                                textExtractionViewHelper.f11850l = str;
                                                if (textExtractionDrawHelperWrapper != null) {
                                                    textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
                                                }
                                                m5603U().m5940k();
                                            }
                                            m5585B();
                                            aiSelectMainLayoutBinding = this.f10377d3;
                                            if (aiSelectMainLayoutBinding != null) {
                                                AbstractC6405j.m14283k("binding");
                                                throw th2;
                                            }
                                            aiSelectMainLayoutBinding.f25716e.postDelayed(this.f10361V2, 120L);
                                            overlayViewController2 = this.f10391k3;
                                            if (overlayViewController2 != null) {
                                                overlayViewController2.f12735a.m6142a();
                                                return true;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (actionMasked == 1) {
                        loggerBase.mo6511c("Display crop handler view if palm touch was operated", new Object[0]);
                        m5592J().m5910i();
                    }
                }
            }
        } else if (motionEvent.getActionMasked() == 0) {
            this.f10337J2 = true;
            return true;
        }
        return true;
    }

    /* JADX INFO: renamed from: W */
    public final void m5605W() {
        OverlayViewController overlayViewController;
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding = this.f10377d3;
        if (aiSelectMainLayoutBinding == null) {
            AbstractC6405j.m14283k("binding");
            throw null;
        }
        PreInteractionView preInteractionView = aiSelectMainLayoutBinding.f11951r2;
        AbstractC6405j.m14277e(preInteractionView, "preInteractionView");
        if (this.f10382f4) {
            this.f10382f4 = false;
            if (preInteractionView.getVisibility() == 0) {
                if (this.f10384g4) {
                    m5587D();
                    return;
                }
                return;
            }
            if (this.f10329F2.f11653b.isEmpty()) {
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding2 = this.f10377d3;
                if (aiSelectMainLayoutBinding2 == null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                aiSelectMainLayoutBinding2.f25716e.removeCallbacks(this.f10363W2);
                if (preInteractionView.getVisibility() != 4) {
                    preInteractionView.m6171s();
                    if (this.f10384g4) {
                        m5587D();
                    }
                    if (this.f10383g3 != null) {
                        m5600R().m5644s(getApplicationContext(), m5601S());
                        return;
                    }
                    return;
                }
                preInteractionView.setVisibility(0);
                this.f10378d4 = true;
                if (!preInteractionView.m6166n() || (overlayViewController = this.f10391k3) == null) {
                    return;
                }
                overlayViewController.m6151h();
            }
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m5606X() {
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding = this.f10377d3;
        if (aiSelectMainLayoutBinding == null) {
            AbstractC6405j.m14283k("binding");
            throw null;
        }
        aiSelectMainLayoutBinding.f25716e.removeCallbacks(this.f10371a3);
        AiSelectWindowManager aiSelectWindowManager = this.f10342L3;
        if (aiSelectWindowManager == null) {
            AbstractC6405j.m14283k("aiSelectWindowManager");
            throw null;
        }
        FrameLayout frameLayout = this.f10331G2;
        Bitmap bitmapM5601S = m5601S();
        aiSelectWindowManager.f11932e.getClass();
        if (frameLayout != null) {
            ((ImageView) frameLayout.findViewById(R.id.background_view)).setImageDrawable(new BitmapDrawable(bitmapM5601S));
        }
        OverlayViewController overlayViewController = this.f10391k3;
        if (overlayViewController != null) {
            overlayViewController.m6149f(m5601S());
        }
        LiveScrollWindow liveScrollWindow = this.f10335I2;
        if (liveScrollWindow != null) {
            liveScrollWindow.m5849s();
        }
        Rune.f13043a.getClass();
        if (((Boolean) Rune.f13078o0.getValue()).booleanValue()) {
            AiSelectMainLayoutBinding aiSelectMainLayoutBinding2 = this.f10377d3;
            if (aiSelectMainLayoutBinding2 == null) {
                AbstractC6405j.m14283k("binding");
                throw null;
            }
            aiSelectMainLayoutBinding2.f11951r2.m6171s();
        }
        m5600R().m5644s(getApplicationContext(), m5601S());
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX INFO: renamed from: Y */
    public final void m5607Y(boolean z9) {
        if (this.f10375c3 == z9) {
            return;
        }
        this.f10375c3 = z9;
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding = this.f10377d3;
        if (aiSelectMainLayoutBinding == null) {
            AbstractC6405j.m14283k("binding");
            throw null;
        }
        View viewFindViewById = aiSelectMainLayoutBinding.f11949p2.findViewById(R.id.capsule_root_layout);
        boolean z11 = false;
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(z9 ? 4 : 0);
        }
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding2 = this.f10377d3;
        if (aiSelectMainLayoutBinding2 == null) {
            AbstractC6405j.m14283k("binding");
            throw null;
        }
        aiSelectMainLayoutBinding2.f11947n2.animate().cancel();
        if (!z9) {
            if (this.f10373b3) {
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding3 = this.f10377d3;
                if (aiSelectMainLayoutBinding3 == null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                aiSelectMainLayoutBinding3.f11947n2.setAlpha(0.0f);
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding4 = this.f10377d3;
                if (aiSelectMainLayoutBinding4 == null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                aiSelectMainLayoutBinding4.f11947n2.setVisibility(0);
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding5 = this.f10377d3;
                if (aiSelectMainLayoutBinding5 != null) {
                    aiSelectMainLayoutBinding5.f11947n2.animate().alpha(1.0f).setDuration(180L).start();
                    return;
                } else {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
            }
            return;
        }
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding6 = this.f10377d3;
        if (aiSelectMainLayoutBinding6 == null) {
            AbstractC6405j.m14283k("binding");
            throw null;
        }
        if (aiSelectMainLayoutBinding6.f11947n2.getVisibility() == 0) {
            AiSelectUiViewModel aiSelectUiViewModelM5590H = m5590H();
            if (DeviceUtils.m6291P()) {
                z11 = true;
            } else {
                Object value = aiSelectUiViewModelM5590H.f10450d.getValue();
                GuideViewUiState.HideAll hideAll = value instanceof GuideViewUiState.HideAll ? (GuideViewUiState.HideAll) value : null;
                if (hideAll == null || !hideAll.f11810b) {
                    z11 = true;
                }
            }
        }
        this.f10373b3 = z11;
        if (z11) {
            AiSelectMainLayoutBinding aiSelectMainLayoutBinding7 = this.f10377d3;
            if (aiSelectMainLayoutBinding7 != null) {
                aiSelectMainLayoutBinding7.f11947n2.setVisibility(4);
            } else {
                AbstractC6405j.m14283k("binding");
                throw null;
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent event) {
        AbstractC6405j.m14278f(event, "event");
        this.f10386h4 = event.getEventTime();
        LiveScrollWindow liveScrollWindow = this.f10335I2;
        if (liveScrollWindow != null) {
            if (!liveScrollWindow.f11413E) {
                liveScrollWindow.f11417I = event.getPointerCount();
            }
            if (liveScrollWindow.f11413E && !liveScrollWindow.f11420L) {
                return true;
            }
        }
        if (this.f10341L2) {
            this.f10341L2 = false;
            MotionEvent motionEventObtain = MotionEvent.obtain(event);
            motionEventObtain.setAction(3);
            this.f10343M2 = true;
            try {
                super.dispatchTouchEvent(motionEventObtain);
                this.f10343M2 = false;
                motionEventObtain.recycle();
            } catch (Throwable th2) {
                this.f10343M2 = false;
                motionEventObtain.recycle();
                throw th2;
            }
        }
        if (event.getActionMasked() == 0) {
            this.f10337J2 = false;
        }
        return this.f10337J2 ? onTouchEvent(event) : super.dispatchTouchEvent(event);
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.device.ExternalEventDetector.EventListener
    /* JADX INFO: renamed from: e */
    public final void mo5608e(int i11) {
        if (i11 == 1 && this.f5213a.f2218d == EnumC0555p.RESUMED) {
            this.f10412x2.mo6511c("onCallStateChanged : Call is ringing!", new Object[0]);
            String string = getString(Rune.f13062g0 ? R.string.toast_ai_select_not_usable : R.string.toast_smart_select_not_usable);
            AbstractC6405j.m14277e(string, "getString(...)");
            m5583G(this, true, string, false, 4);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context getApplicationContext() {
        Context context = this.f10364W3;
        if (context == null) {
            Context applicationContext = super.getApplicationContext();
            AbstractC6405j.m14275c(applicationContext);
            return applicationContext;
        }
        if (context != null) {
            return context;
        }
        AbstractC6405j.m14283k("externalDisplayContext");
        throw null;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.translate.TranslationOnboardingHost
    /* JADX INFO: renamed from: h, reason: from getter */
    public final TranslationOnboardingHelper getF12375s2() {
        return this.f10408v2;
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.device.ExternalEventDetector.EventListener
    /* JADX INFO: renamed from: j */
    public final void mo5610j(boolean z9) {
    }

    public final void onActivityResult(int i11, int i12, Intent intent, ComponentCaller caller) {
        CropHandlerViewController cropHandlerViewController;
        AbstractC6405j.m14278f(caller, "caller");
        if (i11 == 1) {
            this.f10412x2.mo6511c("Drawing Assist is finished. Recover capsule visibility.", new Object[0]);
            this.f10360U3 = false;
            m5591I().m5696n();
            Boolean bool = this.f10354R3;
            if (bool != null) {
                if (bool.equals(Boolean.TRUE) && (cropHandlerViewController = this.f10393l3) != null) {
                    cropHandlerViewController.f11697v.removeCallbacks(cropHandlerViewController.f11698w);
                    cropHandlerViewController.f11694s.m19034A(1);
                    cropHandlerViewController.f11680e.mo6511c("Hide status bar", new Object[0]);
                }
                this.f10354R3 = null;
            }
            if (this.f10356S3) {
                CropHandlerViewController cropHandlerViewController2 = this.f10393l3;
                if (cropHandlerViewController2 != null) {
                    Handler handler = cropHandlerViewController2.f11697v;
                    RunnableC7272e runnableC7272e = cropHandlerViewController2.f11698w;
                    handler.removeCallbacks(runnableC7272e);
                    handler.post(runnableC7272e);
                    cropHandlerViewController2.f11680e.mo6511c("Show status bar.", new Object[0]);
                }
                this.f10356S3 = false;
            }
        }
        super.onActivityResult(i11, i12, intent, caller);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f10324C3 = ScreenBoundaryInfo.Companion.m5981a(ScreenBoundaryInfo.f11993o, this);
        m5600R().m5640n(this);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    @Override // p039c.AbstractActivityC1250l, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        String str;
        boolean z9;
        AbstractC6405j.m14278f(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        DisplayStateManager displayStateManagerM5594L = m5594L();
        if (displayStateManagerM5594L.f11290e != newConfig.isNightModeActive()) {
            str = "AI select was finished due to change in dark mode";
        } else if (displayStateManagerM5594L.f11291f != newConfig.densityDpi) {
            str = "AI select was finished due to changed densityDpi";
        } else {
            str = displayStateManagerM5594L.f11287b != newConfig.orientation ? "AI select was finished due to orientation changed" : "";
        }
        if (str.length() > 0) {
            this.f10412x2.mo6511c(str, new Object[0]);
            if (this.f10360U3) {
                DisplayStateManager displayStateManagerM5594L2 = m5594L();
                if (displayStateManagerM5594L2.f11290e == newConfig.isNightModeActive() && displayStateManagerM5594L2.f11291f == newConfig.densityDpi && displayStateManagerM5594L2.f11287b != newConfig.orientation) {
                    z9 = true;
                } else {
                    z9 = false;
                }
            } else {
                z9 = false;
            }
            m5583G(this, !z9, null, false, 6);
        }
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.device.ExternalEventDetector.EventListener
    public final void onCoverStateChanged(ScoverState scoverState) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v37, types: [android.view.View, com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow$setScrollIndicator$view$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.samsung.android.app.smartcapture.aiassist.controller.Hilt_AiAssistSmartSelectActivity, androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        Pair pair;
        Object next;
        String str;
        SoundStrategy silentModeStrategy;
        DisplayManager displayManager;
        LoggerBase loggerBase = this.f10412x2;
        loggerBase.mo6511c("onCreate()", new Object[0]);
        Rune.f13043a.getClass();
        int i11 = 1;
        this.f10358T3 = Rune.m6387f() && !StatusBarUtils.m6749b();
        super.onCreate(bundle);
        CrossDisplayDragDetector crossDisplayDragDetector = this.f10339K2;
        crossDisplayDragDetector.getClass();
        if (crossDisplayDragDetector.f11303c == null && (displayManager = (DisplayManager) getSystemService(DisplayManager.class)) != null) {
            crossDisplayDragDetector.f11303c = displayManager;
            displayManager.registerDisplayListener(crossDisplayDragDetector.f11305e, null);
            crossDisplayDragDetector.m5816b();
        }
        if (this.f10358T3) {
            Window window = getWindow();
            View decorView = getWindow().getDecorView();
            HashMap map = DeviceUtils.f12964a;
            new C3899n1(window, new C5374f(decorView)).f20465a.hide(1 & (-9));
        }
        SALoggingHelper.f11980a.getClass();
        SALoggingHelper.f11985f = getApplicationContext();
        SALoggingHelper.f11982c = "Force close";
        SALoggingHelper.f11981b = 0;
        DelayedSALoggingHelper.f11966i.getClass();
        DelayedSALoggingHelper.Companion.m5960a(this);
        this.f10410w2 = System.currentTimeMillis();
        try {
            File file = new File(getFilesDir(), "TEMP_IMAGE_FOR_GEN_EDITOR.jpeg");
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception e2) {
            loggerBase.mo6510b(AbstractC10177l0.m19440f(e2, "Failed to delete temporary file: "), new Object[0]);
        }
        SelectionHandler selectionHandlerM5602T = m5602T();
        CapsuleUiViewModel capsuleUiViewModelM5591I = m5591I();
        TextExtractionViewModel textExtractionViewModelM5603U = m5603U();
        long j11 = this.f10410w2;
        AiAssistSmartSelectActivity$selectionHandlerInterface$1 selectionHandlerInterface = this.f10395m3;
        AbstractC6405j.m14278f(selectionHandlerInterface, "selectionHandlerInterface");
        selectionHandlerM5602T.f11616d = selectionHandlerInterface;
        selectionHandlerM5602T.f11617e = capsuleUiViewModelM5591I;
        selectionHandlerM5602T.f11618f = textExtractionViewModelM5603U;
        selectionHandlerM5602T.f11619g = j11;
        Context contextCreateDisplayContext = getBaseContext().createDisplayContext(getBaseContext().getDisplay());
        AbstractC6405j.m14277e(contextCreateDisplayContext, "createDisplayContext(...)");
        this.f10364W3 = contextCreateDisplayContext;
        Display display = getBaseContext().getDisplay();
        AbstractC6405j.m14277e(display, "getDisplay(...)");
        this.f10366X3 = display;
        if (DeviceUtils.m6341t0() && !this.f10340K3) {
            TentStateManager.m6373a(getBaseContext().getApplicationContext()).m6375c();
            this.f10340K3 = true;
        }
        String stringExtra = getIntent().getStringExtra("AI_SELECT_CALLER_APP_NAME");
        this.f5213a.mo1512a(m5590H());
        this.f10328E3 = getIntent().getBooleanExtra("isAnimationPresentOnScreen", true);
        ExternalEventDetector externalEventDetector = new ExternalEventDetector(getBaseContext());
        this.f10338J3 = externalEventDetector;
        externalEventDetector.m6363a(this);
        this.f10342L3 = new AiSelectWindowManager(this, this);
        Rune.f13043a.getClass();
        this.f10348O3 = new LaunchValidator(this, new C11450b(i11, this));
        LaunchValidator launchValidatorM5597O = m5597O();
        AccountValidationHandler accountValidationHandler = new AccountValidationHandler();
        IncomingCallStateValidationHandler incomingCallStateValidationHandler = new IncomingCallStateValidationHandler();
        accountValidationHandler.f11404a = incomingCallStateValidationHandler;
        NotIntendedOperationValidationHandler notIntendedOperationValidationHandler = new NotIntendedOperationValidationHandler();
        incomingCallStateValidationHandler.f11404a = notIntendedOperationValidationHandler;
        DeviceLockedValidationHandler deviceLockedValidationHandler = new DeviceLockedValidationHandler();
        notIntendedOperationValidationHandler.f11404a = deviceLockedValidationHandler;
        FlipModelFoldedValidationHandler flipModelFoldedValidationHandler = new FlipModelFoldedValidationHandler();
        deviceLockedValidationHandler.f11404a = flipModelFoldedValidationHandler;
        EdmRestrictionValidationHandler edmRestrictionValidationHandler = new EdmRestrictionValidationHandler();
        flipModelFoldedValidationHandler.f11404a = edmRestrictionValidationHandler;
        edmRestrictionValidationHandler.f11404a = new MdmRestrictionValidationHandler();
        LaunchValidatorParams launchValidatorParamsMo5824a = accountValidationHandler.mo5824a(launchValidatorM5597O.f11396a);
        if (launchValidatorParamsMo5824a != null) {
            launchValidatorM5597O.f11398c = launchValidatorParamsMo5824a;
            launchValidatorM5597O.f11399d = true;
            launchValidatorM5597O.f11400e = launchValidatorParamsMo5824a.f11403c;
        }
        if (!m5597O().f11399d) {
            SALoggingHelper sALoggingHelper = SALoggingHelper.f11980a;
            String str2 = stringExtra == null ? "OTHERS" : stringExtra;
            sALoggingHelper.getClass();
            String strM5961a = SALoggingHelper.m5961a(str2);
            Context context = SALoggingHelper.f11985f;
            if (context == null) {
                AbstractC6405j.m14283k(StateHandler.KEY_APP_STATE);
                throw null;
            }
            SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(context, 901), "9015", strM5961a);
            IntelligentAnalyticsManager intelligentAnalyticsManager = this.f10385h3;
            if (intelligentAnalyticsManager == null) {
                AbstractC6405j.m14283k("intelligentAnalyticsManager");
                throw null;
            }
            String str3 = stringExtra == null ? "OTHERS" : stringExtra;
            Context context2 = intelligentAnalyticsManager.f12855a;
            if (context2 == null) {
                AbstractC6405j.m14283k("context");
                throw null;
            }
            ComponentName componentNameM6278C = DeviceUtils.m6278C(context2);
            String packageName = componentNameM6278C != null ? componentNameM6278C.getPackageName() : null;
            if (str3.length() == 0) {
                str3 = "OTHERS";
            }
            IntelligentAnalyticsHelperWrapper intelligentAnalyticsHelperWrapperM6206a = intelligentAnalyticsManager.m6206a();
            IaLog iaLogBuild = new IaLog.Builder("screen_ai_ui_start").putLog("called_method", str3).putLog("top_activity", packageName).build();
            AbstractC6405j.m14277e(iaLogBuild, "build(...)");
            intelligentAnalyticsHelperWrapperM6206a.mo6205b(iaLogBuild);
            List listM6279D = DeviceUtils.m6279D(this);
            if (listM6279D != null && (pair = (Pair) AbstractC7332o.m15722J(listM6279D)) != null) {
                SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(this, 901), "9012", ((ComponentName) pair.first).getPackageName());
                String packageName2 = ((ComponentName) pair.first).getPackageName();
                int iHashCode = packageName2.hashCode();
                if (iHashCode != -1697186121) {
                    if (iHashCode == 522830646 && packageName2.equals("com.sec.android.app.launcher")) {
                        if (listM6279D.size() > 1) {
                            Iterator it = listM6279D.subList(1, listM6279D.size()).iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!AbstractC6405j.m14274b(((Pair) next).second, Boolean.TRUE));
                            Pair pair2 = (Pair) next;
                            if (pair2 != null) {
                                SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(this, 1), "9900", ((ComponentName) pair2.first).getPackageName() + ArcCommonLog.TAG_COMMA + pair2.second);
                            } else {
                                Pair pair3 = (Pair) listM6279D.get(1);
                                SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(this, 1), "9900", ((ComponentName) pair3.first).getPackageName() + ArcCommonLog.TAG_COMMA + pair3.second);
                            }
                        } else {
                            SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(this, 1), "9900", "NONE");
                        }
                    }
                } else if (packageName2.equals("com.samsung.android.incallui")) {
                    Object systemService = getSystemService(EternalContract.DEVICE_TYPE_PHONE);
                    AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                    if (((TelephonyManager) systemService).getCallState() == 2) {
                        if (stringExtra == null) {
                            stringExtra = "OTHERS";
                        }
                        SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(this, 1), "9901", SALoggingHelper.m5961a(stringExtra));
                    }
                }
            }
        } else if (m5597O().f11400e == 1) {
            SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(this, 1), "9015", "lockscreen");
            loggerBase.mo6511c("operating AiSelect is blocked due to lock screen.", new Object[0]);
        } else {
            loggerBase.mo6511c(AbstractC8471a.m17545f(m5597O().f11400e, "operating AiSelect is blocked, reason = "), new Object[0]);
        }
        LaunchValidator launchValidatorM5597O2 = m5597O();
        LaunchValidatorParams launchValidatorParams = launchValidatorM5597O2.f11398c;
        if (launchValidatorParams != null) {
            launchValidatorM5597O2.f11397b.invoke(launchValidatorParams);
        }
        Rune.f13043a.getClass();
        loggerBase.mo6511c(AbstractC2834b.m8492i("AI Version : ", Rune.f13009J), new Object[0]);
        if (Rune.f13088t0) {
            this.f10336I3 = true;
        }
        if (FileUtils.m6399a()) {
            FirstTimeUsageActivityByEdgeHandler firstTimeUsageActivityByEdgeHandlerM5595M = m5595M();
            Intent intent = getIntent();
            AbstractC6405j.m14277e(intent, "getIntent(...)");
            Display externalDisplay = this.f10366X3;
            LoggerBase loggerBase2 = firstTimeUsageActivityByEdgeHandlerM5595M.f11324b;
            AbstractC6405j.m14278f(externalDisplay, "externalDisplay");
            if (Rune.f13028S0) {
                if (DexUtils.m6360i(externalDisplay)) {
                    loggerBase2.mo6509a("Do not show FTU dialog on external dex display.", new Object[0]);
                } else if (!isFinishing()) {
                    HashMap map2 = DeviceUtils.f12964a;
                    if (!Rune.f13075n) {
                        loggerBase2.mo6511c("Skip edge tips because this device doesn't support edge.", new Object[0]);
                    } else if (Rune.f13032U0) {
                        if (firstTimeUsageActivityByEdgeHandlerM5595M.m5821a(this, intent)) {
                            PreferenceUtil.f12448a.getClass();
                            PreferenceUtil.m6103d(-1, this);
                        }
                        PreferenceUtil.f12448a.getClass();
                        if (PreferenceUtil.m6101b(this)) {
                            PreferenceUtil.m6103d(-1, this);
                            firstTimeUsageActivityByEdgeHandlerM5595M.f11327a = true;
                            Intent intent2 = new Intent(this, (Class<?>) FirstTimeUseAiSelectActivity.class);
                            intent2.addFlags(SpenSettingSelectionInfo.FIND_TYPE_LINK);
                            startActivity(intent2);
                        }
                    } else {
                        if (firstTimeUsageActivityByEdgeHandlerM5595M.m5821a(this, intent)) {
                            PreferenceUtil.f12448a.getClass();
                            if (PreferenceUtil.m6100a(this).getBoolean("ftu_displayed", false)) {
                                PreferenceUtil.m6103d(-1, this);
                            }
                        }
                        PreferenceUtil.f12448a.getClass();
                        if (!PreferenceUtil.m6100a(this).getBoolean("ftu_displayed", false)) {
                            firstTimeUsageActivityByEdgeHandlerM5595M.f11327a = true;
                            Intent intent3 = new Intent(this, (Class<?>) FirstTimeUseAiSelectActivity.class);
                            intent3.addFlags(SpenSettingSelectionInfo.FIND_TYPE_LINK);
                            startActivity(intent3);
                            if (!PreferenceUtil.m6100a(this).getBoolean("ftu_displayed", false)) {
                                SharedPreferences.Editor editorEdit = PreferenceUtil.m6100a(this).edit();
                                editorEdit.putBoolean("ftu_displayed", true).apply();
                                editorEdit.apply();
                            }
                        } else if (PreferenceUtil.m6101b(this)) {
                            PreferenceUtil.m6103d(-1, this);
                            Intent intent4 = new Intent(this, (Class<?>) FirstTimeUseAiSelectActivity.class);
                            intent4.addFlags(SpenSettingSelectionInfo.FIND_TYPE_LINK);
                            startActivity(intent4);
                        }
                    }
                }
            }
            FirstToUsageActivityToUsePalmSwipeHandler firstToUsageActivityToUsePalmSwipeHandler = this.f10346N3;
            if (firstToUsageActivityToUsePalmSwipeHandler == null) {
                AbstractC6405j.m14283k("palmSelectionFtuActivityHandler");
                throw null;
            }
            Intent intent5 = getIntent();
            AbstractC6405j.m14277e(intent5, "getIntent(...)");
            Display externalDisplay2 = this.f10366X3;
            AbstractC6405j.m14278f(externalDisplay2, "externalDisplay");
            if (Rune.f13060f1 && Rune.f13022P0) {
                if (DexUtils.m6360i(externalDisplay2)) {
                    firstToUsageActivityToUsePalmSwipeHandler.f11328b.mo6509a("Do not show FTU dialog on external dex display.", new Object[0]);
                } else if (!isFinishing() && AbstractC6405j.m14274b(intent5.getStringExtra(firstToUsageActivityToUsePalmSwipeHandler.f11329c), firstToUsageActivityToUsePalmSwipeHandler.f11330d)) {
                    PreferenceUtil.f12448a.getClass();
                    int i12 = PreferenceUtil.m6100a(this).getInt("ftu_by_palm_swipe_redisplayed", 0);
                    if (i12 == 0) {
                        SharedPreferences.Editor editorEdit2 = PreferenceUtil.m6100a(this).edit();
                        editorEdit2.putInt("ftu_by_palm_swipe_redisplayed", i12 + 1).apply();
                        editorEdit2.apply();
                        firstToUsageActivityToUsePalmSwipeHandler.f11327a = true;
                        Intent intent6 = new Intent(this, (Class<?>) FirstTimeUseAiSelectByPalmSwipeActivity.class);
                        intent6.addFlags(SpenSettingSelectionInfo.FIND_TYPE_LINK);
                        startActivity(intent6);
                    }
                }
            }
            if (DeviceUtils.m6337r0() && DeviceUtils.m6300Y(getBaseContext())) {
                SepWrapper.InputMethodManager.m6652a((InputMethodManager) getBaseContext().getSystemService("input_method"));
                AbstractC0878d0.m2349G(C8703g.f36530a, new AiAssistSmartSelectActivity$initAiSelectHandler$1(2, null));
            }
            C0179d c0179d = this.f10325D2;
            ScreenCaptureViewModel screenCaptureViewModel = (ScreenCaptureViewModel) c0179d.getValue();
            AiSelectWindowManager aiSelectWindowManager = this.f10342L3;
            if (aiSelectWindowManager == null) {
                AbstractC6405j.m14283k("aiSelectWindowManager");
                throw null;
            }
            str = "getIntent(...)";
            AiSelectStateObserver aiSelectStateObserver = new AiSelectStateObserver(this, screenCaptureViewModel, aiSelectWindowManager, this.f10391k3, m5592J(), m5599Q(), m5590H(), new C11450b(5, this), new C2265a(this));
            this.f10403q3 = aiSelectStateObserver;
            aiSelectStateObserver.m5926a();
            setRequestedOrientation(DexUtils.m6360i(this.f10366X3) ? 0 : 14);
            ScreenAiViewModel screenAiViewModelM5600R = m5600R();
            AbstractC0878d0.m2345C(AbstractC0568v0.m1523h(screenAiViewModelM5600R), null, null, new ScreenAiViewModel$onCreated$1(getApplicationContext(), screenAiViewModelM5600R, null), 3);
            ScreenCaptureViewModel screenCaptureViewModel2 = (ScreenCaptureViewModel) c0179d.getValue();
            try {
                Bitmap bitmapM6716a = CaptureUtils.m6716a(getApplicationContext());
                AbstractC6405j.m14275c(bitmapM6716a);
                AbstractC0878d0.m2345C(AbstractC0568v0.m1523h(screenCaptureViewModel2), null, null, new ScreenCaptureViewModel$onSuccess$1(screenCaptureViewModel2, bitmapM6716a, null), 3);
            } catch (Exception e11) {
                screenCaptureViewModel2.f10664c.mo6510b(AbstractC2834b.m8492i("captureScreenWithNavigationBar failed by ", e11.getMessage()), new Object[0]);
                String string = screenCaptureViewModel2.f10663b.getString(Rune.f13062g0 ? R.string.ai_select_blocked_security_policy : R.string.policy_not_allowed);
                AbstractC6405j.m14277e(string, "getString(...)");
                AbstractC0878d0.m2345C(AbstractC0568v0.m1523h(screenCaptureViewModel2), null, null, new ScreenCaptureViewModel$onFailed$1(screenCaptureViewModel2, string, null), 3);
            }
        } else {
            loggerBase.mo6510b("Storage is full", new Object[0]);
            m5596N().f11341b = GestureState.NotEnoughStorageState.f11336a;
            String string2 = getResources().getString(R.string.not_enough_storage);
            AbstractC6405j.m14277e(string2, "getString(...)");
            m5583G(this, true, string2, false, 4);
            str = "getIntent(...)";
        }
        SelectionHandler selectionHandlerM5602T2 = m5602T();
        Context applicationContext = getApplicationContext();
        selectionHandlerM5602T2.f11625m = applicationContext;
        AiCraftLoggingManager.f11962c.getClass();
        selectionHandlerM5602T2.f11624l = AiCraftLoggingManager.Companion.m5959a(applicationContext);
        selectionHandlerM5602T2.f11626n = m5596N();
        selectionHandlerM5602T2.f11627o = m5593K();
        selectionHandlerM5602T2.f11628p = m5592J();
        selectionHandlerM5602T2.f11629q = m5600R();
        int i13 = 6;
        getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, new C5944j(i13, this));
        BixbyResponseServiceManager bixbyResponseServiceManager = this.f10417z3;
        if (bixbyResponseServiceManager == null) {
            AbstractC6405j.m14283k("bixbyResponseServiceManager");
            throw null;
        }
        bixbyResponseServiceManager.m5540a(this);
        AiSelectLaunchSound aiSelectLaunchSound = this.f10326D3;
        if (aiSelectLaunchSound == null) {
            AbstractC6405j.m14283k("aiSelectLaunchSound");
            throw null;
        }
        Intent intent7 = getIntent();
        AbstractC6405j.m14277e(intent7, str);
        boolean booleanExtra = intent7.getBooleanExtra("camera_preview_mode", false);
        Context context3 = aiSelectLaunchSound.f11391a;
        boolean zM6380d = FeatureUtils.m6380d(context3.getApplicationContext());
        LoggerBase loggerBase3 = aiSelectLaunchSound.f11392b;
        loggerBase3.mo6511c("isCameraPreview=" + booleanExtra + ", isForceShutterSound=" + zM6380d, new Object[0]);
        if (booleanExtra) {
            if ((context3 instanceof Activity) && ((Activity) context3).isFinishing()) {
                loggerBase3.mo6511c("Skip shutter sound while activity finishing.", new Object[0]);
            } else {
                Object systemService2 = context3.getSystemService("audio");
                AbstractC6405j.m14276d(systemService2, "null cannot be cast to non-null type android.media.AudioManager");
                SoundStrategyFactory soundStrategyFactory = SoundStrategyFactory.f11394a;
                int ringerMode = ((AudioManager) systemService2).getRingerMode();
                soundStrategyFactory.getClass();
                if (ringerMode == 0) {
                    silentModeStrategy = new SilentModeStrategy();
                } else if (ringerMode == 1) {
                    silentModeStrategy = new VibrateModeStrategy();
                } else if (ringerMode != 2) {
                    SoundStrategyFactory.f11395b.mo6510b(AbstractC8471a.m17545f(ringerMode, "Unsupported ringer mode: "), new Object[0]);
                    silentModeStrategy = null;
                } else {
                    silentModeStrategy = new NormalModeStrategy();
                }
                if (silentModeStrategy != null) {
                    silentModeStrategy.mo5823a(context3, aiSelectLaunchSound.f11393c, zM6380d);
                }
            }
        }
        Rune.f13043a.getClass();
        if (Rune.m6387f()) {
            LiveScrollWindow liveScrollWindow = new LiveScrollWindow(this, new C11449a(9, this));
            liveScrollWindow.m5833a(new C11450b(i13, this), new C11452d(i11, this));
            AiSelectWindowManager aiSelectWindowManager2 = this.f10342L3;
            if (aiSelectWindowManager2 == null) {
                AbstractC6405j.m14283k("aiSelectWindowManager");
                throw null;
            }
            boolean z9 = aiSelectWindowManager2.f11930c.getValue() instanceof WindowState.IsWritingAssistVisible;
            boolean z11 = !z9;
            if (z9) {
                liveScrollWindow.m5839h();
            }
            liveScrollWindow.f11419K = z11;
            liveScrollWindow.m5855z();
            C11450b c11450b = new C11450b(10, this);
            final C11450b c11450b2 = new C11450b(11, this);
            LiveScrollWindow$attach$view$1 liveScrollWindow$attach$view$1 = liveScrollWindow.f11436g;
            if (liveScrollWindow$attach$view$1 != 0) {
                final Context context4 = liveScrollWindow.f11434e;
                ?? r5 = new View(context4) { // from class: com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow$setScrollIndicator$view$1
                    @Override // android.view.View
                    public final void onDraw(Canvas canvas) {
                        AbstractC6405j.m14278f(canvas, "canvas");
                        super.onDraw(canvas);
                        if (canvas.isHardwareAccelerated()) {
                            c11450b2.invoke(canvas);
                            postInvalidateOnAnimation();
                        }
                    }
                };
                r5.setVisibility(8);
                r5.setImportantForAccessibility(2);
                liveScrollWindow$attach$view$1.addView((View) r5, new FrameLayout.LayoutParams(-1, -1));
                liveScrollWindow.f11437h = r5;
                liveScrollWindow.f11438i = c11450b;
            }
            liveScrollWindow.m5844n(liveScrollWindow.m5840i());
            this.f10335I2 = liveScrollWindow;
        }
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.Hilt_AiAssistSmartSelectActivity, androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onDestroy() {
        int i11;
        Handler handler;
        Handler handler2;
        WindowManager windowManager;
        FrameLayout frameLayout;
        this.f10412x2.mo6511c("onDestroy()", new Object[0]);
        CrossDisplayDragDetector crossDisplayDragDetector = this.f10339K2;
        DisplayManager displayManager = crossDisplayDragDetector.f11303c;
        if (displayManager != null) {
            displayManager.unregisterDisplayListener(crossDisplayDragDetector.f11305e);
        }
        crossDisplayDragDetector.f11303c = null;
        crossDisplayDragDetector.f11304d = false;
        crossDisplayDragDetector.f11301a = Float.NaN;
        crossDisplayDragDetector.f11302b = Float.NaN;
        this.f10408v2.m6058a();
        ((LiveGestureRouter) this.f10355S2.getValue()).m5826a();
        this.f10349P2++;
        getWindow().getDecorView().removeCallbacks(this.f10398n4);
        NewTaskOnTopWatcher newTaskOnTopWatcher = this.f10396m4;
        View decorView = newTaskOnTopWatcher.f10512a.getWindow().getDecorView();
        AbstractC6405j.m14277e(decorView, "getDecorView(...)");
        decorView.removeCallbacks(newTaskOnTopWatcher.f10519h);
        LiveScrollWindow liveScrollWindow = this.f10335I2;
        if (liveScrollWindow != null) {
            liveScrollWindow.m5836e();
        }
        this.f10335I2 = null;
        CapsuleController capsuleController = m5591I().f10823d;
        if (capsuleController != null && (frameLayout = capsuleController.f10780k.f10726l.f11083c) != null) {
            AddToMyCollectionFtuTooltip.f11233a.getClass();
            AddToMyCollectionFtuTooltip.m5796b(frameLayout);
        }
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding = this.f10377d3;
        if (aiSelectMainLayoutBinding != null) {
            aiSelectMainLayoutBinding.f11951r2.m6160g();
            AiSelectMainLayoutBinding aiSelectMainLayoutBinding2 = this.f10377d3;
            if (aiSelectMainLayoutBinding2 == null) {
                AbstractC6405j.m14283k("binding");
                throw null;
            }
            aiSelectMainLayoutBinding2.f25716e.removeCallbacks(this.f10363W2);
            AiSelectMainLayoutBinding aiSelectMainLayoutBinding3 = this.f10377d3;
            if (aiSelectMainLayoutBinding3 == null) {
                AbstractC6405j.m14283k("binding");
                throw null;
            }
            aiSelectMainLayoutBinding3.f25716e.removeCallbacks(this.f10361V2);
            AiSelectMainLayoutBinding aiSelectMainLayoutBinding4 = this.f10377d3;
            if (aiSelectMainLayoutBinding4 == null) {
                AbstractC6405j.m14283k("binding");
                throw null;
            }
            aiSelectMainLayoutBinding4.f25716e.removeCallbacks(this.f10365X2);
            AiSelectMainLayoutBinding aiSelectMainLayoutBinding5 = this.f10377d3;
            if (aiSelectMainLayoutBinding5 == null) {
                AbstractC6405j.m14283k("binding");
                throw null;
            }
            aiSelectMainLayoutBinding5.f25716e.removeCallbacks(this.f10371a3);
            ((DeferredActionDownHandler) this.f10357T2.getValue()).m5817a();
        }
        this.f10359U2 = new SurfaceControl[0];
        CancellableJobsUtils.f13147a.getClass();
        CancellableJobsUtils.m6486a();
        ExternalEventDetector externalEventDetector = this.f10338J3;
        AbstractC6405j.m14275c(externalEventDetector);
        externalEventDetector.m6364b(this);
        OverlayViewController overlayViewController = this.f10391k3;
        if (overlayViewController != null) {
            OverlayView overlayView = overlayViewController.f12735a;
            overlayView.f12706H.m6133a(0.0f);
            overlayView.f12710V1.m6124a(0.0f);
            overlayView.f12715e.m6126b();
            ProcessingRenderer processingRenderer = overlayView.f12716f;
            Bitmap bitmap = processingRenderer.f12648g;
            if (bitmap != null) {
                bitmap.recycle();
            }
            processingRenderer.f12648g = null;
            Bitmap bitmap2 = processingRenderer.f12647f;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            processingRenderer.f12647f = null;
            overlayView.f12712b.m6120a();
            BackgroundRenderer backgroundRenderer = overlayView.f12713c;
            backgroundRenderer.f12547p.cancel();
            backgroundRenderer.f12545n.cancel();
            C0915p1 c0915p1 = overlayView.f12723n2;
            if (c0915p1 != null) {
                c0915p1.mo2419e(null);
            }
        }
        this.f10391k3 = null;
        ScrollInjector scrollInjector = this.f10333H2;
        if (scrollInjector != null) {
            Handler handler3 = scrollInjector.f11509l;
            scrollInjector.f11509l = null;
            if (handler3 != null) {
                handler3.post(new RunnableC6343c(6, scrollInjector, handler3));
            }
        }
        this.f10333H2 = null;
        FrameLayout frameLayout2 = this.f10331G2;
        if (frameLayout2 != null && (windowManager = getWindow().getWindowManager()) != null) {
            windowManager.removeViewImmediate(frameLayout2);
        }
        f10318r4 = null;
        m5599Q().m5623f();
        ScreenBoundaryInfo.f11993o.getClass();
        ScreenBoundaryInfo.f11996r = null;
        ToastManager.f10695c.getClass();
        ToastManager.f10696d = null;
        if (this.f10340K3) {
            TentStateManager.m6373a(getBaseContext().getApplicationContext()).m6376d();
            this.f10340K3 = false;
        }
        AiSelectLaunchSound aiSelectLaunchSound = this.f10326D3;
        if (aiSelectLaunchSound == null) {
            AbstractC6405j.m14283k("aiSelectLaunchSound");
            throw null;
        }
        ScreenshotCaptureSound screenshotCaptureSound = aiSelectLaunchSound.f11393c;
        SoundPool soundPool = screenshotCaptureSound.f13406a;
        if (soundPool != null) {
            soundPool.release();
            screenshotCaptureSound.f13406a = null;
        }
        CropBoundaryHolder.f11650c.getClass();
        CropBoundaryHolder cropBoundaryHolder = CropBoundaryHolder.f11651d;
        if (cropBoundaryHolder != null) {
            cropBoundaryHolder.f11653b = new RectF();
        }
        IntelligentAnalyticsManager.f12853c.getClass();
        IntelligentAnalyticsManager.f12854d = null;
        ContextualIAManager.f12843j.getClass();
        ContextualIAManager contextualIAManager = ContextualIAManager.f12844k;
        if (contextualIAManager != null) {
            Handler handler4 = contextualIAManager.f12845e;
            handler4.removeCallbacksAndMessages(null);
            handler4.post(contextualIAManager.f12849i);
        }
        ContextualIAManager.f12844k = null;
        synchronized (ScreenAiEngineIAManager.f12857k) {
            ScreenAiEngineIAManager screenAiEngineIAManager = ScreenAiEngineIAManager.f12858l;
            if (screenAiEngineIAManager != null && screenAiEngineIAManager.f12863i && (handler2 = screenAiEngineIAManager.f12860f) != null) {
                handler2.removeCallbacksAndMessages(null);
                handler2.post(screenAiEngineIAManager.f12864j);
            }
            ScreenAiEngineIAManager.f12858l = null;
        }
        UserInteractionIAManager.f12865g.getClass();
        UserInteractionIAManager userInteractionIAManager = UserInteractionIAManager.f12866h;
        if (userInteractionIAManager != null) {
            IntelligentAnalyticsHelperWrapper intelligentAnalyticsHelperWrapperM6206a = userInteractionIAManager.m6206a();
            IaLog iaLogBuild = new IaLog.Builder("screen_ai_ui_user_touch").putLog("user_selected_first_time_duration", String.valueOf(userInteractionIAManager.f12868f)).putLog("user_selected_count", String.valueOf(userInteractionIAManager.f12867e)).build();
            AbstractC6405j.m14277e(iaLogBuild, "build(...)");
            intelligentAnalyticsHelperWrapperM6206a.mo6205b(iaLogBuild);
        }
        UserInteractionIAManager.f12866h = null;
        DelayedSALoggingHelper.Companion companion = DelayedSALoggingHelper.f11966i;
        boolean z9 = m5597O().f11399d;
        companion.getClass();
        DelayedSALoggingHelper delayedSALoggingHelper = DelayedSALoggingHelper.f11967j;
        if (delayedSALoggingHelper != null && (handler = delayedSALoggingHelper.f11970c) != null) {
            handler.removeCallbacksAndMessages(null);
            handler.post(delayedSALoggingHelper.f11975h);
        }
        if (!z9) {
            DelayedSALoggingHelper delayedSALoggingHelper2 = DelayedSALoggingHelper.f11967j;
            if (delayedSALoggingHelper2 != null) {
                Context context = delayedSALoggingHelper2.f11968a;
                int i12 = delayedSALoggingHelper2.f11974g;
                int i13 = delayedSALoggingHelper2.f11973f;
                HashMap map = SamsungAnalyticsUtils.f12841a;
                HashMap map2 = new HashMap();
                map2.put("total", String.valueOf(i12 + i13));
                map2.put("entity", String.valueOf(i12));
                map2.put("QR", String.valueOf(i13));
                SmartCaptureSamsungAnalyticsUtils.m6197c(SamsungAnalyticsUtils.m6194a(context, 901), "9047", map2);
            }
            DelayedSALoggingHelper delayedSALoggingHelper3 = DelayedSALoggingHelper.f11967j;
            if (delayedSALoggingHelper3 != null && (i11 = delayedSALoggingHelper3.f11973f) > 0) {
                Context context2 = delayedSALoggingHelper3.f11968a;
                HashMap map3 = SamsungAnalyticsUtils.f12841a;
                HashMap map4 = new HashMap();
                map4.put("QR", String.valueOf(i11));
                SmartCaptureSamsungAnalyticsUtils.m6197c(SamsungAnalyticsUtils.m6194a(context2, 901), "9046", map4);
            }
        }
        DelayedSALoggingHelper.f11967j = null;
        Rune.f13043a.getClass();
        if (!(m5596N().f11341b instanceof GestureState.NotEnoughStorageState)) {
            BixbyResponseServiceManager bixbyResponseServiceManager = this.f10417z3;
            if (bixbyResponseServiceManager == null) {
                AbstractC6405j.m14283k("bixbyResponseServiceManager");
                throw null;
            }
            unbindService(bixbyResponseServiceManager.f10217f);
        }
        BroadcastReceiverUtil broadcastReceiverUtil = BroadcastReceiverUtil.f12421a;
        DisplayStateManager$displayListener$1 displayStateManager$displayListener$1 = m5594L().f11294i;
        SmartSelectCloseReceiver smartSelectCloseReceiver = this.f10352Q3;
        LangPackDownloadReceiver langPackDownloadReceiver = (LangPackDownloadReceiver) this.f10376c4.getValue();
        broadcastReceiverUtil.getClass();
        BroadcastReceiverUtil.m6074c(this, displayStateManager$displayListener$1, smartSelectCloseReceiver, langPackDownloadReceiver);
        if (m5603U().f11878Q != null) {
            m5603U().m5945p();
        }
        synchronized (InvisibleWatermarkEmbedder.f12438a) {
            try {
                VexFwkInvisibleWatermark vexFwkInvisibleWatermark = InvisibleWatermarkEmbedder.f12440c;
                if (vexFwkInvisibleWatermark != null) {
                    try {
                        vexFwkInvisibleWatermark.close();
                    } catch (Throwable th2) {
                        AbstractC11267qe.m20541a(th2);
                    }
                }
                InvisibleWatermarkEmbedder.f12440c = null;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        SALoggingHelper sALoggingHelper = SALoggingHelper.f11980a;
        boolean z11 = m5597O().f11399d;
        sALoggingHelper.getClass();
        if (SALoggingHelper.f11981b > 0) {
            Context context3 = SALoggingHelper.f11985f;
            if (context3 == null) {
                AbstractC6405j.m14283k(StateHandler.KEY_APP_STATE);
                throw null;
            }
            SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(context3, 902), "9011", SALoggingHelper.f11982c);
        } else {
            Context context4 = SALoggingHelper.f11985f;
            if (context4 == null) {
                AbstractC6405j.m14283k(StateHandler.KEY_APP_STATE);
                throw null;
            }
            SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(context4, 901), "9011", SALoggingHelper.f11982c);
        }
        if (!z11) {
            Context context5 = SALoggingHelper.f11985f;
            if (context5 == null) {
                AbstractC6405j.m14283k(StateHandler.KEY_APP_STATE);
                throw null;
            }
            SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(context5, 902), "9023", String.valueOf(SALoggingHelper.f11981b));
        }
        SALoggingHelper.f11982c = "Force close";
        SALoggingHelper.f11981b = 0;
        AiSelectAnimator.f12476a.getClass();
        if (!Rune.f12992A0) {
            AiSelectAnimator.f12480e = false;
        }
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i11, KeyEvent keyEvent) {
        Rune.f13043a.getClass();
        if (!((Boolean) Rune.f13036W0.getValue()).booleanValue() || i11 != 111) {
            return super.onKeyDown(i11, keyEvent);
        }
        m5583G(this, false, null, false, 6);
        return true;
    }

    @Override // p039c.AbstractActivityC1250l, android.app.Activity
    public final void onNewIntent(Intent intent) {
        AbstractC6405j.m14278f(intent, "intent");
        super.onNewIntent(intent);
        if (AbstractC6405j.m14274b(intent.getStringExtra("AI_SELECT_CALLER_APP_NAME"), "CAPTURE(PALM_SWIPE)")) {
            this.f10382f4 = this.f10380e4 && SystemClock.uptimeMillis() - this.f10386h4 <= 2000;
            this.f10380e4 = false;
            boolean z9 = this.f10332G3;
            LoggerBase loggerBase = this.f10412x2;
            if (z9) {
                loggerBase.mo6511c("palm swipe while AI Select is open, defer the already open toast until the recapture", new Object[0]);
                this.f10334H3 = true;
                return;
            }
            loggerBase.mo6511c("palm swipe while AI Select is open, show the already open toast", new Object[0]);
            m5605W();
            int i11 = Rune.f13062g0 ? R.string.ai_select_already_open : R.string.smart_select_already_open;
            Toast toast = this.f10330F3;
            if (toast != null) {
                toast.cancel();
            }
            Toast toastMakeText = Toast.makeText(this, i11, 1);
            toastMakeText.show();
            this.f10330F3 = toastMakeText;
        }
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onPause() {
        LiveScrollWindow liveScrollWindow;
        LiveScrollWindow liveScrollWindow2 = this.f10335I2;
        if ((liveScrollWindow2 == null || !liveScrollWindow2.m5843m()) && (liveScrollWindow = this.f10335I2) != null) {
            liveScrollWindow.m5853x(false);
        }
        super.onPause();
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onResume() {
        LiveScrollWindow liveScrollWindow;
        super.onResume();
        LiveScrollWindow liveScrollWindow2 = this.f10335I2;
        if (liveScrollWindow2 != null) {
            boolean z9 = this.f10367Y2;
            liveScrollWindow2.m5845o(z9 ? new C11449a(28, this) : null, z9 ? 100L : 0L);
        }
        LiveScrollWindow liveScrollWindow3 = this.f10335I2;
        if ((liveScrollWindow3 == null || !liveScrollWindow3.f11452w) && (liveScrollWindow = this.f10335I2) != null) {
            liveScrollWindow.m5853x(getWindow().getDecorView().hasWindowFocus());
        }
        getWindow().getDecorView().removeCallbacks(this.f10398n4);
        if (getWindow().getDecorView().getApplicationWindowToken() == null || !(m5600R().f10557X.f21943a.getValue() instanceof WebDataState.Error)) {
            return;
        }
        this.f10412x2.mo6511c("onResume() after FTU", new Object[0]);
        this.f10324C3 = ScreenBoundaryInfo.Companion.m5981a(ScreenBoundaryInfo.f11993o, this);
        m5600R().m5640n(this);
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onStop() {
        LiveScrollWindow liveScrollWindow;
        this.f10412x2.mo6511c("onStop()", new Object[0]);
        super.onStop();
        LiveScrollWindow liveScrollWindow2 = this.f10335I2;
        if (liveScrollWindow2 != null) {
            liveScrollWindow2.f11414F = false;
            if (liveScrollWindow2.m5843m() && liveScrollWindow2.m5842l(liveScrollWindow2.m5831A())) {
                liveScrollWindow2.f11449t = true;
            }
        }
        LiveScrollWindow liveScrollWindow3 = this.f10335I2;
        if ((liveScrollWindow3 == null || !liveScrollWindow3.m5843m()) && ((liveScrollWindow = this.f10335I2) == null || !liveScrollWindow.f11452w)) {
            CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6490b(new C22381(2, null)).m6492d(new C22392(null)), null, null, 15);
        } else {
            getWindow().getDecorView().postDelayed(this.f10398n4, 500L);
        }
    }

    @Override // android.app.Activity
    public final void onTopResumedActivityChanged(boolean z9) {
        super.onTopResumedActivityChanged(z9);
        NewTaskOnTopWatcher newTaskOnTopWatcher = this.f10396m4;
        View decorView = newTaskOnTopWatcher.f10512a.getWindow().getDecorView();
        AbstractC6405j.m14277e(decorView, "getDecorView(...)");
        NewTaskOnTopWatcher$check$1 newTaskOnTopWatcher$check$1 = newTaskOnTopWatcher.f10519h;
        decorView.removeCallbacks(newTaskOnTopWatcher$check$1);
        if (!z9) {
            newTaskOnTopWatcher.f10517f = false;
            newTaskOnTopWatcher.f10518g = false;
            View decorView2 = newTaskOnTopWatcher.f10512a.getWindow().getDecorView();
            AbstractC6405j.m14277e(decorView2, "getDecorView(...)");
            decorView2.postDelayed(newTaskOnTopWatcher$check$1, 500L);
            return;
        }
        ArrayList arrayListM5622a = newTaskOnTopWatcher.m5622a();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(arrayListM5622a, 10));
        Iterator it = arrayListM5622a.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((ActivityManager.RunningTaskInfo) it.next()).taskId));
        }
        newTaskOnTopWatcher.f10516e = AbstractC7332o.m15711A0(arrayList);
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent event) {
        AbstractC6405j.m14278f(event, "event");
        if (!this.f10343M2) {
            if (event.getActionMasked() == 0) {
                this.f10337J2 = false;
            }
            int width = getWindow().getDecorView().getWidth();
            int height = getWindow().getDecorView().getHeight();
            CrossDisplayDragDetector crossDisplayDragDetector = this.f10339K2;
            crossDisplayDragDetector.getClass();
            if (crossDisplayDragDetector.f11304d) {
                int actionMasked = event.getActionMasked();
                if (actionMasked == 0) {
                    float x2 = event.getX();
                    float y6 = event.getY();
                    crossDisplayDragDetector.f11301a = x2;
                    crossDisplayDragDetector.f11302b = y6;
                    crossDisplayDragDetector.f11306f = x2;
                    crossDisplayDragDetector.f11307g = y6;
                } else if (actionMasked == 2 && !Float.isNaN(crossDisplayDragDetector.f11301a) && width > 0 && height > 0 && event.isFromSource(8194)) {
                    int historySize = event.getHistorySize();
                    int i11 = 0;
                    while (true) {
                        if (i11 < historySize) {
                            if (crossDisplayDragDetector.m5815a(event.getHistoricalX(i11), event.getHistoricalY(i11), event.getHistoricalAxisValue(27, i11), event.getHistoricalAxisValue(28, i11), width, height)) {
                                crossDisplayDragDetector.f11301a = Float.NaN;
                                crossDisplayDragDetector.f11302b = Float.NaN;
                            } else {
                                float historicalX = event.getHistoricalX(i11);
                                float historicalY = event.getHistoricalY(i11);
                                crossDisplayDragDetector.f11301a = historicalX;
                                crossDisplayDragDetector.f11302b = historicalY;
                                crossDisplayDragDetector.f11306f = historicalX;
                                crossDisplayDragDetector.f11307g = historicalY;
                                i11++;
                            }
                        } else if (crossDisplayDragDetector.m5815a(event.getX(), event.getY(), event.getAxisValue(27), event.getAxisValue(28), width, height)) {
                            crossDisplayDragDetector.f11301a = Float.NaN;
                            crossDisplayDragDetector.f11302b = Float.NaN;
                        } else {
                            float x5 = event.getX();
                            float y11 = event.getY();
                            crossDisplayDragDetector.f11301a = x5;
                            crossDisplayDragDetector.f11302b = y11;
                            crossDisplayDragDetector.f11306f = x5;
                            crossDisplayDragDetector.f11307g = y11;
                        }
                        float f11 = crossDisplayDragDetector.f11306f;
                        float f12 = crossDisplayDragDetector.f11307g;
                        float x11 = event.getX();
                        float y12 = event.getY();
                        StringBuilder sbM172x = AbstractC0073a.m172x("Drag left this display at (", ArcCommonLog.TAG_COMMA, "), event at (", f11, f12);
                        sbM172x.append(x11);
                        sbM172x.append(ArcCommonLog.TAG_COMMA);
                        sbM172x.append(y12);
                        sbM172x.append("); end selection there");
                        this.f10412x2.m6514d(sbM172x.toString(), new Object[0]);
                        this.f10337J2 = true;
                        m5585B();
                        TouchGestureScrollHandler touchGestureScrollHandler = this.f10413x3;
                        if (touchGestureScrollHandler == null) {
                            AbstractC6405j.m14283k("touchGestureScrollHandler");
                            throw null;
                        }
                        MotionEvent motionEventObtain = MotionEvent.obtain(event.getDownTime(), event.getEventTime(), touchGestureScrollHandler.f11390r ? 1 : 3, f11, f12, event.getMetaState());
                        motionEventObtain.setSource(event.getSource());
                        try {
                            m5604V(motionEventObtain);
                            return true;
                        } finally {
                            motionEventObtain.recycle();
                        }
                    }
                }
            }
            boolean z9 = this.f10337J2;
            Rune.f13043a.getClass();
            boolean z11 = Rune.m6387f() && !m5603U().m5944o() && ((LiveGestureRouter) this.f10355S2.getValue()).m5827b(event);
            C6866o c6866o = this.f10357T2;
            if (z11 && !z9) {
                m5585B();
                ((DeferredActionDownHandler) c6866o.getValue()).m5817a();
                MotionEvent motionEventObtain2 = MotionEvent.obtain(event);
                motionEventObtain2.setAction(3);
                ((GestureDetector) this.f10400o4.getValue()).onTouchEvent(motionEventObtain2);
                this.f10402p4.m5819a(motionEventObtain2, true);
                motionEventObtain2.recycle();
            }
            if (!z11 && !this.f10337J2) {
                DeferredActionDownHandler deferredActionDownHandler = (DeferredActionDownHandler) c6866o.getValue();
                RunnableC4750h runnableC4750h = deferredActionDownHandler.f11314e;
                View view = deferredActionDownHandler.f11310a;
                int action = event.getAction();
                if (action != 0) {
                    if (action != 3) {
                        if (deferredActionDownHandler.f11313d != null) {
                            deferredActionDownHandler.m5818b();
                        }
                    } else if (deferredActionDownHandler.f11313d != null) {
                        if ((event.getFlags() & 32) == 32) {
                            Log.m6504d("DeferredActionDownHandler", "Synthetic CANCEL received, discarding deferred ACTION_DOWN");
                            deferredActionDownHandler.m5817a();
                            return true;
                        }
                        deferredActionDownHandler.m5818b();
                    }
                } else if (((Boolean) deferredActionDownHandler.f11311b.invoke()).booleanValue()) {
                    MotionEvent motionEvent = deferredActionDownHandler.f11313d;
                    if (motionEvent != null) {
                        motionEvent.recycle();
                    }
                    deferredActionDownHandler.f11313d = MotionEvent.obtain(event);
                    view.removeCallbacks(runnableC4750h);
                    view.post(runnableC4750h);
                    Log.m6504d("DeferredActionDownHandler", "ACTION_DOWN deferred to next frame");
                    return true;
                }
                return m5604V(event);
            }
            if (event.getActionMasked() == 1 || event.getActionMasked() == 3) {
                this.f10337J2 = false;
                return true;
            }
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z9) {
        super.onWindowFocusChanged(z9);
        LiveScrollWindow liveScrollWindow = this.f10335I2;
        if (liveScrollWindow != null) {
            if (z9) {
                liveScrollWindow.f11409A = false;
            }
            if (liveScrollWindow.m5843m() || liveScrollWindow.f11452w) {
                return;
            }
            if (z9 || !liveScrollWindow.f11409A) {
                liveScrollWindow.m5853x(z9);
            }
        }
    }

    @Override // p039c.AbstractActivityC1250l, android.app.Activity
    public final void startActivityForResult(Intent intent, int i11, Bundle bundle) {
        AbstractC6405j.m14278f(intent, "intent");
        super.startActivityForResult(intent, i11, bundle);
        if (i11 == 1) {
            this.f10360U3 = true;
        }
    }
}
