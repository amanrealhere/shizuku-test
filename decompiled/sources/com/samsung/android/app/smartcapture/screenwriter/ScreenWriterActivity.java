package com.samsung.android.app.smartcapture.screenwriter;

import af.C0254l;
import af.DialogInterfaceOnDismissListenerC0250h;
import af.ViewOnClickListenerC0248f;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Insets;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.StatFs;
import android.provider.Settings;
import android.text.Html;
import android.view.ContextThemeWrapper;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import android.window.OnBackInvokedCallback;
import com.samsung.android.app.sdk.deepsky.objectcapture.ObjectCaptureProvider;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.aliveshot.collector.ExtractResultListener;
import com.samsung.android.app.smartcapture.baseutil.aliveshot.collector.HeroBoxHandler;
import com.samsung.android.app.smartcapture.baseutil.aliveshot.constants.AliveShotConstants;
import com.samsung.android.app.smartcapture.baseutil.aliveshot.helper.AdjustCropHandlerInterface;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.captureplugin.CapturePluginManager;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.image.RectUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.process.ProcessObserverHandler;
import com.samsung.android.app.smartcapture.baseutil.reflections.MultiWindowManagerReflection;
import com.samsung.android.app.smartcapture.baseutil.reflections.ReflectionUtils;
import com.samsung.android.app.smartcapture.baseutil.setting.GlobalScreenshotParams;
import com.samsung.android.app.smartcapture.baseutil.user.UserSwitchObserver;
import com.samsung.android.app.smartcapture.baseutil.user.UserSwitchUtils;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.app.smartcapture.baseutil.view.GifSupportedImageView;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.RevealImageView;
import com.samsung.android.app.smartcapture.baseutil.view.StatusBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.TaskBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity;
import com.samsung.android.app.smartcapture.screenwriter.common.ClipInfo;
import com.samsung.android.app.smartcapture.screenwriter.common.ScreenWriterConstants;
import com.samsung.android.app.smartcapture.screenwriter.common.file.FileLoadInterface;
import com.samsung.android.app.smartcapture.screenwriter.common.file.LoadFileTask;
import com.samsung.android.app.smartcapture.screenwriter.common.file.SaveFileTask;
import com.samsung.android.app.smartcapture.screenwriter.common.file.ShareFileTask;
import com.samsung.android.app.smartcapture.screenwriter.herorect.HeroRectManager;
import com.samsung.android.app.smartcapture.screenwriter.imagecropper.CropLayerView;
import com.samsung.android.app.smartcapture.screenwriter.imagecropper.UndoRedoHelper;
import com.samsung.android.app.smartcapture.screenwriter.imagecropper.UndoRedoListener;
import com.samsung.android.app.smartcapture.screenwriter.spen.SPenPageDocHelper;
import com.samsung.android.app.smartcapture.screenwriter.toolbar.ToolbarController;
import com.samsung.android.app.smartcapture.screenwriter.utils.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.screenwriter.utils.ScreenWriterUtils;
import com.samsung.android.app.smartcapture.screenwriter.widget.DrawSettingView;
import com.samsung.android.app.smartcapture.solution.ScreenAiEngine;
import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysisImpl;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.ObjectCaptureDrawHelperWrapper;
import com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus;
import com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.UnsupportedClipperStatus;
import com.samsung.android.app.smartcapture.toolbar.model.SettingPenInfoData;
import com.samsung.android.app.smartcapture.toolbar.view.objectdetection.ObjectCaptureHandler;
import com.samsung.android.app.smartcapture.toolbar.view.objectdetection.ObjectCaptureMenuProvider;
import com.samsung.android.desktopmode.SemDesktopModeManager;
import com.samsung.android.desktopmode.SemDesktopModeState;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.suggestion.SuggestionConst;
import com.samsung.android.sdk.SsdkUnsupportedException;
import com.samsung.android.sdk.command.CommandContract;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sesl.token.SeslTokenTypography;
import com.samsung.android.spen.pen.Spen;
import com.samsung.android.spen.pen.document.SpenPageDoc;
import com.samsung.android.spen.pen.engine.deltaZoom.SpenZoomListener;
import com.samsung.android.spen.pen.engine.writingview.SpenWritingView;
import com.samsung.android.tsp.SemTspStateManager;
import dk.RunnableC4002a;
import fj.ViewOnHoverListenerC4748f;
import fk.RunnableC4753b;
import fk.RunnableC4755d;
import java.io.File;
import java.lang.reflect.Proxy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.C0080h;
import p005a4.C0091c;
import p006a5.C0112b;
import p006a5.C0113c;
import p008a7.RunnableC0129f;
import p013ah.DialogInterfaceOnClickListenerC0256a;
import p014aj.C0263a;
import p015ak.C0267b;
import p015ak.DialogInterfaceOnClickListenerC0271f;
import p015ak.RunnableC0266a;
import p015ak.RunnableC0268c;
import p015ak.RunnableC0269d;
import p015ak.RunnableC0272g;
import p083d4.C3899n1;
import p191hb.C5374f;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public class ScreenWriterActivity extends Activity implements View.OnGenericMotionListener, ProcessObserverHandler.ProcessObserverCallback, UserSwitchObserver.UserSwitchObserverCallback {

    /* JADX INFO: renamed from: M3 */
    public static boolean f15264M3 = false;

    /* JADX INFO: renamed from: N3 */
    public static ScreenWriterActivity f15265N3 = null;

    /* JADX INFO: renamed from: O3 */
    public static boolean f15266O3 = false;

    /* JADX INFO: renamed from: P3 */
    public static Toast f15267P3;

    /* JADX INFO: renamed from: C2 */
    public RunnableC0269d f15272C2;

    /* JADX INFO: renamed from: H */
    public SpenWritingView f15282H;

    /* JADX INFO: renamed from: L */
    public SPenPageDocHelper f15291L;

    /* JADX INFO: renamed from: M */
    public ServiceConnection f15294M;

    /* JADX INFO: renamed from: M2 */
    public String f15295M2;

    /* JADX INFO: renamed from: O2 */
    public boolean f15297O2;

    /* JADX INFO: renamed from: Q2 */
    public Rect f15300Q2;

    /* JADX INFO: renamed from: W2 */
    public UndoRedoHelper f15307W2;

    /* JADX INFO: renamed from: Y2 */
    public PointF f15311Y2;

    /* JADX INFO: renamed from: Z2 */
    public PointF f15313Z2;

    /* JADX INFO: renamed from: a3 */
    public RevealImageView f15315a3;

    /* JADX INFO: renamed from: b */
    public Context f15316b;

    /* JADX INFO: renamed from: b3 */
    public HeroRectManager f15317b3;

    /* JADX INFO: renamed from: c */
    public boolean f15318c;

    /* JADX INFO: renamed from: c3 */
    public int f15319c3;

    /* JADX INFO: renamed from: d */
    public SaveFileTask f15320d;

    /* JADX INFO: renamed from: d3 */
    public int f15321d3;

    /* JADX INFO: renamed from: e */
    public ShareFileTask f15322e;

    /* JADX INFO: renamed from: e3 */
    public ArrayList f15323e3;

    /* JADX INFO: renamed from: f */
    public ToolbarController f15324f;

    /* JADX INFO: renamed from: f3 */
    public Rect f15325f3;

    /* JADX INFO: renamed from: g3 */
    public int f15326g3;

    /* JADX INFO: renamed from: h2 */
    public int f15327h2;

    /* JADX INFO: renamed from: i2 */
    public int f15329i2;

    /* JADX INFO: renamed from: i3 */
    public ScaleGestureDetector f15330i3;

    /* JADX INFO: renamed from: k2 */
    public View f15333k2;

    /* JADX INFO: renamed from: k3 */
    public DisplayManager f15334k3;

    /* JADX INFO: renamed from: l3 */
    public DisplayManager.DisplayListener f15336l3;

    /* JADX INFO: renamed from: o3 */
    public int f15342o3;

    /* JADX INFO: renamed from: p3 */
    public boolean f15344p3;

    /* JADX INFO: renamed from: q3 */
    public ObjectCaptureHandler f15346q3;

    /* JADX INFO: renamed from: s3 */
    public AlertDialog f15351s3;

    /* JADX INFO: renamed from: u2 */
    public LoadFileTask f15354u2;

    /* JADX INFO: renamed from: v2 */
    public int f15356v2;

    /* JADX INFO: renamed from: w2 */
    public int f15358w2;

    /* JADX INFO: renamed from: x3 */
    public int f15361x3;

    /* JADX INFO: renamed from: a */
    public int f15314a = 0;

    /* JADX INFO: renamed from: s */
    public final ViewOnHoverListenerC4748f f15349s = new ViewOnHoverListenerC4748f(3, this);

    /* JADX INFO: renamed from: Q */
    public String f15299Q = null;

    /* JADX INFO: renamed from: X */
    public ArrayList f15308X = null;

    /* JADX INFO: renamed from: Y */
    public Rect f15310Y = new Rect();

    /* JADX INFO: renamed from: Z */
    public SmartClipDataExtractor.WebData f15312Z = null;

    /* JADX INFO: renamed from: V1 */
    public Bitmap f15305V1 = null;

    /* JADX INFO: renamed from: j2 */
    public GifSupportedImageView f15331j2 = null;

    /* JADX INFO: renamed from: l2 */
    public boolean f15335l2 = false;

    /* JADX INFO: renamed from: m2 */
    public int f15337m2 = 1;

    /* JADX INFO: renamed from: n2 */
    public String f15339n2 = "Screen write 1 page";

    /* JADX INFO: renamed from: o2 */
    public int f15341o2 = 1;

    /* JADX INFO: renamed from: p2 */
    public int f15343p2 = 0;

    /* JADX INFO: renamed from: q2 */
    public boolean f15345q2 = false;

    /* JADX INFO: renamed from: r2 */
    public boolean f15347r2 = false;

    /* JADX INFO: renamed from: s2 */
    public Bitmap f15350s2 = null;

    /* JADX INFO: renamed from: t2 */
    public String f15352t2 = null;

    /* JADX INFO: renamed from: x2 */
    public Rect f15360x2 = new Rect();

    /* JADX INFO: renamed from: y2 */
    public boolean f15362y2 = false;

    /* JADX INFO: renamed from: z2 */
    public boolean f15364z2 = false;

    /* JADX INFO: renamed from: A2 */
    public int f15268A2 = 0;

    /* JADX INFO: renamed from: B2 */
    public int f15270B2 = 0;

    /* JADX INFO: renamed from: D2 */
    public final Rect f15274D2 = new Rect();

    /* JADX INFO: renamed from: E2 */
    public boolean f15276E2 = false;

    /* JADX INFO: renamed from: F2 */
    public boolean f15278F2 = false;

    /* JADX INFO: renamed from: G2 */
    public boolean f15280G2 = false;

    /* JADX INFO: renamed from: H2 */
    public boolean f15283H2 = false;

    /* JADX INFO: renamed from: I2 */
    public boolean f15285I2 = false;

    /* JADX INFO: renamed from: J2 */
    public boolean f15287J2 = false;

    /* JADX INFO: renamed from: K2 */
    public boolean f15289K2 = false;

    /* JADX INFO: renamed from: L2 */
    public boolean f15292L2 = false;

    /* JADX INFO: renamed from: N2 */
    public boolean f15296N2 = false;

    /* JADX INFO: renamed from: P2 */
    public boolean f15298P2 = false;

    /* JADX INFO: renamed from: R2 */
    public final Rect f15301R2 = new Rect();

    /* JADX INFO: renamed from: S2 */
    public GlobalScreenshotParams f15302S2 = null;

    /* JADX INFO: renamed from: T2 */
    public Object f15303T2 = null;

    /* JADX INFO: renamed from: U2 */
    public CropLayerView f15304U2 = null;

    /* JADX INFO: renamed from: V2 */
    public final UndoRedoListener f15306V2 = new C25111();

    /* JADX INFO: renamed from: X2 */
    public boolean f15309X2 = false;

    /* JADX INFO: renamed from: h3 */
    public final SpenZoomListener f15328h3 = new C25172();

    /* JADX INFO: renamed from: j3 */
    public int f15332j3 = -1;

    /* JADX INFO: renamed from: m3 */
    public Object f15338m3 = null;

    /* JADX INFO: renamed from: n3 */
    public boolean f15340n3 = false;

    /* JADX INFO: renamed from: r3 */
    public final View.OnLayoutChangeListener f15348r3 = new View.OnLayoutChangeListener() { // from class: com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity.3
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            if (i11 == i15 && i12 == i16 && i13 == i17 && i14 == i18) {
                return;
            }
            boolean z9 = ScreenWriterActivity.f15264M3;
            ScreenWriterActivity screenWriterActivity = ScreenWriterActivity.this;
            if (screenWriterActivity.m7500v()) {
                return;
            }
            screenWriterActivity.f15309X2 = true;
            ScreenWriterActivity.m7462e(screenWriterActivity);
            if (screenWriterActivity.f15285I2) {
                screenWriterActivity.m7481S();
            }
        }
    };

    /* JADX INFO: renamed from: t3 */
    public final Handler f15353t3 = new Handler();

    /* JADX INFO: renamed from: u3 */
    public boolean f15355u3 = false;

    /* JADX INFO: renamed from: v3 */
    public boolean f15357v3 = false;

    /* JADX INFO: renamed from: w3 */
    public boolean f15359w3 = false;

    /* JADX INFO: renamed from: y3 */
    public boolean f15363y3 = false;

    /* JADX INFO: renamed from: z3 */
    public boolean f15365z3 = false;

    /* JADX INFO: renamed from: A3 */
    public final OnBackInvokedCallback f15269A3 = new C25194();

    /* JADX INFO: renamed from: B3 */
    public final C0267b f15271B3 = new SemDesktopModeManager.DesktopModeListener() { // from class: ak.b
        public final void onDesktopModeStateChanged(SemDesktopModeState semDesktopModeState) {
            ScreenWriterActivity.m7460c(this.f789a, semDesktopModeState);
        }
    };

    /* JADX INFO: renamed from: C3 */
    public boolean f15273C3 = false;

    /* JADX INFO: renamed from: D3 */
    public boolean f15275D3 = false;

    /* JADX INFO: renamed from: E3 */
    public boolean f15277E3 = false;

    /* JADX INFO: renamed from: F3 */
    public final View.OnTouchListener f15279F3 = new ViewOnTouchListenerC25205();

    /* JADX INFO: renamed from: G3 */
    public boolean f15281G3 = false;

    /* JADX INFO: renamed from: H3 */
    public final ContentObserver f15284H3 = new ContentObserver(new Handler()) { // from class: com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity.6
        @Override // android.database.ContentObserver
        public final void onChange(boolean z9, Uri uri) {
            super.onChange(z9, uri);
            boolean zEquals = uri.equals(Settings.System.getUriFor("show_button_background"));
            ScreenWriterActivity screenWriterActivity = ScreenWriterActivity.this;
            if (zEquals) {
                Log.m6501a("ScreenWriterActivity", "show button property is changed, and activity is recreated.");
                screenWriterActivity.f15283H2 = true;
            } else if (uri.equals(Settings.System.getUriFor("any_screen_running"))) {
                Log.m6501a("ScreenWriterActivity", "one hand operation mode is changed.");
                boolean z11 = ScreenWriterActivity.f15264M3;
                screenWriterActivity.m7474L();
            }
        }
    };

    /* JADX INFO: renamed from: I3 */
    public final SpenPageDoc.HistoryListener f15286I3 = new SpenPageDoc.HistoryListener() { // from class: com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity.7
        @Override // com.samsung.android.spen.pen.document.SpenPageDoc.HistoryListener
        public final void onCommit(SpenPageDoc spenPageDoc) {
            ScreenWriterActivity screenWriterActivity = ScreenWriterActivity.this;
            if (!screenWriterActivity.f15291L.f15575d.isUndoable() || screenWriterActivity.f15346q3.f17734N.mo8279i()) {
                return;
            }
            screenWriterActivity.f15307W2.m7541a(3, 5);
        }

        @Override // com.samsung.android.spen.pen.document.SpenPageDoc.HistoryListener
        public final void onRedoable(SpenPageDoc spenPageDoc, boolean z9) {
        }

        @Override // com.samsung.android.spen.pen.document.SpenPageDoc.HistoryListener
        public final void onUndoable(SpenPageDoc spenPageDoc, boolean z9) {
            ToolbarController toolbarController;
            if (!z9 || (toolbarController = ScreenWriterActivity.this.f15324f) == null) {
                return;
            }
            toolbarController.m7582y(false);
        }
    };

    /* JADX INFO: renamed from: J3 */
    public final Point f15288J3 = new Point();

    /* JADX INFO: renamed from: K3 */
    public final AdjustCropHandlerInterface f15290K3 = new AdjustCropHandlerInterface() { // from class: com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity.8
        @Override // com.samsung.android.app.smartcapture.baseutil.aliveshot.helper.AdjustCropHandlerInterface
        /* JADX INFO: renamed from: a */
        public final void mo6187a(RectF rectF) {
            HeroRectManager heroRectManager = ScreenWriterActivity.this.f15317b3;
            if (heroRectManager != null) {
                heroRectManager.m7523f(rectF);
            }
        }

        @Override // com.samsung.android.app.smartcapture.baseutil.aliveshot.helper.AdjustCropHandlerInterface
        /* JADX INFO: renamed from: b */
        public final void mo6188b() {
            ScreenWriterActivity screenWriterActivity = ScreenWriterActivity.this;
            HeroRectManager heroRectManager = screenWriterActivity.f15317b3;
            if (heroRectManager != null) {
                Handler handler = heroRectManager.f15496e;
                if (handler != null) {
                    handler.removeCallbacks(heroRectManager.f15494c);
                    heroRectManager.f15496e.removeCallbacks(heroRectManager.f15495d);
                }
                heroRectManager.m7521d();
                heroRectManager.m7522e();
                screenWriterActivity.f15317b3.f15510s.removeAllViews();
            }
        }
    };

    /* JADX INFO: renamed from: L3 */
    public final BroadcastReceiver f15293L3 = new C25249();

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity$1 */
    public class C25111 implements UndoRedoListener {
        public C25111() {
        }

        @Override // com.samsung.android.app.smartcapture.screenwriter.imagecropper.UndoRedoListener
        /* JADX INFO: renamed from: a */
        public final void mo7505a(boolean z9) {
            ScreenWriterActivity.this.f15324f.m7563d(z9);
        }

        @Override // com.samsung.android.app.smartcapture.screenwriter.imagecropper.UndoRedoListener
        /* JADX INFO: renamed from: b */
        public final void mo7506b(boolean z9) {
            ScreenWriterActivity.this.f15324f.m7564e(z9);
        }

        @Override // com.samsung.android.app.smartcapture.screenwriter.imagecropper.UndoRedoListener
        /* JADX INFO: renamed from: c */
        public final void mo7507c() {
            ArrayDeque arrayDeque;
            ScreenWriterActivity screenWriterActivity = ScreenWriterActivity.this;
            screenWriterActivity.f15291L.f15575d.clearRedoHistory();
            CropLayerView cropLayerView = screenWriterActivity.f15304U2;
            if (cropLayerView == null || (arrayDeque = cropLayerView.f15554p2) == null) {
                return;
            }
            arrayDeque.clear();
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity$12 */
    class C251412 implements FileLoadInterface {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f15369a;

        public C251412(boolean z9) {
            this.f15369a = z9;
        }

        @Override // com.samsung.android.app.smartcapture.screenwriter.common.file.FileLoadInterface
        /* JADX INFO: renamed from: a */
        public final void mo7508a() {
            Log.m6504d("ScreenWriterActivity", "LoadFileTask:onCancelled()");
            boolean z9 = ScreenWriterActivity.f15264M3;
            ScreenWriterActivity screenWriterActivity = ScreenWriterActivity.this;
            screenWriterActivity.m7489k();
            screenWriterActivity.f15324f.m7578u();
        }

        @Override // com.samsung.android.app.smartcapture.screenwriter.common.file.FileLoadInterface
        /* JADX INFO: renamed from: b */
        public final void mo7509b(Bitmap bitmap, boolean z9, ColorSpace colorSpace) {
            SettingPenInfoData settingPenInfoData;
            CropLayerView cropLayerView;
            final ScreenWriterActivity screenWriterActivity = ScreenWriterActivity.this;
            if (screenWriterActivity.f15314a == 5 || screenWriterActivity.isFinishing() || screenWriterActivity.isDestroyed()) {
                Log.m6504d("ScreenWriterActivity", "onLoadComplete() skip - activity is being destroyed");
                return;
            }
            screenWriterActivity.f15350s2 = bitmap;
            screenWriterActivity.f15280G2 = z9;
            StringBuilder sb2 = new StringBuilder("source colorSpace: ");
            sb2.append(colorSpace == null ? null : colorSpace.getName());
            Log.m6504d("ScreenWriterActivity", sb2.toString());
            SPenPageDocHelper sPenPageDocHelper = screenWriterActivity.f15291L;
            sPenPageDocHelper.f15590s = colorSpace;
            String str = screenWriterActivity.f15299Q;
            int i11 = screenWriterActivity.f15327h2;
            int i12 = screenWriterActivity.f15329i2;
            int i13 = screenWriterActivity.f15337m2;
            ScreenWriterUtils screenWriterUtils = ScreenWriterUtils.f15653a;
            final int i14 = 0;
            final int i15 = 1;
            boolean z11 = i13 == 2;
            boolean z12 = screenWriterActivity.f15280G2;
            if (sPenPageDocHelper.f15573b == null) {
                Log.m6502b("SPenPageDocHelper", "initPage() error : mSpenView is null");
            } else {
                sPenPageDocHelper.m7543a();
                sPenPageDocHelper.f15577f = bitmap;
                sPenPageDocHelper.f15580i = z12;
                sPenPageDocHelper.f15579h = str;
                sPenPageDocHelper.m7547e(i11, i12, z11);
                SpenPageDoc spenPageDoc = sPenPageDocHelper.f15575d;
                if (spenPageDoc != null) {
                    sPenPageDocHelper.f15582k = spenPageDoc.getWidth();
                    sPenPageDocHelper.f15581j = sPenPageDocHelper.f15575d.getHeight();
                }
            }
            Context context = screenWriterActivity.f15316b;
            GlobalScreenshotParams globalScreenshotParams = screenWriterActivity.f15302S2;
            if (DexUtils.m6362k(context, globalScreenshotParams != null && globalScreenshotParams.m6685f())) {
                ((WindowManager) screenWriterActivity.getSystemService("window")).getDefaultDisplay().getRectSize(screenWriterActivity.f15310Y);
                screenWriterActivity.f15327h2 = screenWriterActivity.f15310Y.width();
                screenWriterActivity.f15329i2 = screenWriterActivity.f15310Y.height();
            }
            if (this.f15369a || (cropLayerView = screenWriterActivity.f15304U2) == null) {
                screenWriterActivity.m7498t();
            } else if (cropLayerView.f15540a == null) {
                screenWriterActivity.m7495q();
            }
            screenWriterActivity.m7475M();
            if (screenWriterActivity.f15282H == null) {
                Log.m6502b("ScreenWriterActivity", "onPostExecute() finish - mSpenView is null.");
                screenWriterActivity.m7491m(true, null);
                return;
            }
            ScreenWriterActivity.m7462e(screenWriterActivity);
            screenWriterActivity.m7489k();
            if (screenWriterActivity.f15299Q == null || ScreenWriterActivity.f15264M3) {
                Log.m6504d("ScreenWriterActivity", "onPostExecute() finish - mFilePath : " + screenWriterActivity.f15299Q + " mIsHomeResume : " + ScreenWriterActivity.f15264M3);
                screenWriterActivity.m7491m(true, null);
                return;
            }
            DrawSettingView drawSettingView = screenWriterActivity.f15324f.f15636x2;
            if (drawSettingView != null && drawSettingView.f15672k != null && (settingPenInfoData = drawSettingView.f15667f) != null) {
                drawSettingView.f15672k.setInfo(settingPenInfoData.m8318a());
            }
            screenWriterActivity.f15364z2 = true;
            if (screenWriterActivity.f15337m2 == 4 && screenWriterActivity.f15362y2 && screenWriterActivity.m7499u()) {
                final View decorView = screenWriterActivity.getWindow().getDecorView();
                decorView.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity.13
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        decorView.getViewTreeObserver().removeOnPreDrawListener(this);
                        ScreenWriterActivity screenWriterActivity2 = ScreenWriterActivity.this;
                        if (screenWriterActivity2.f15337m2 == 4 && screenWriterActivity2.f15362y2 && screenWriterActivity2.m7499u()) {
                            ScreenWriterActivity.m7462e(screenWriterActivity2);
                            Rect rectM7487i = screenWriterActivity2.m7487i();
                            screenWriterActivity2.f15315a3.m6744d(rectM7487i.left, rectM7487i.top, rectM7487i.right, rectM7487i.bottom, 0);
                            screenWriterActivity2.f15274D2.set(rectM7487i);
                            RevealImageView revealImageView = screenWriterActivity2.f15315a3;
                            if (revealImageView != null && revealImageView.getImageBitmap() != null) {
                                int i16 = screenWriterActivity2.f15270B2 + 1;
                                screenWriterActivity2.f15270B2 = i16;
                                screenWriterActivity2.f15268A2 = 1;
                                RunnableC0269d runnableC0269d = new RunnableC0269d(screenWriterActivity2, i16, 1);
                                screenWriterActivity2.f15272C2 = runnableC0269d;
                                screenWriterActivity2.f15315a3.post(runnableC0269d);
                            }
                            screenWriterActivity2.f15362y2 = false;
                        }
                        return true;
                    }
                });
                decorView.invalidate();
            }
            new Handler().postDelayed(new Runnable(this) { // from class: com.samsung.android.app.smartcapture.screenwriter.b

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ ScreenWriterActivity.C251412 f15389b;

                {
                    this.f15389b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String[] list;
                    String[] list2;
                    int i16 = i14;
                    ScreenWriterActivity.C251412 c251412 = this.f15389b;
                    switch (i16) {
                        case 0:
                            ScreenWriterActivity screenWriterActivity2 = ScreenWriterActivity.this;
                            Context context2 = screenWriterActivity2.f15316b;
                            String str2 = screenWriterActivity2.f15352t2;
                            String str3 = ScreenWriterUtils.f15654b;
                            File cacheDir = context2 != null ? context2.getCacheDir() : null;
                            if (cacheDir == null) {
                                Log.m6502b(str3, "failed to create cache directory");
                                break;
                            } else {
                                File file = new File(cacheDir.getPath(), "Screenshots");
                                if (!file.exists() && !file.mkdirs()) {
                                    Log.m6502b(str3, "Cache Folder Creation Error");
                                    break;
                                } else if (file.isDirectory() && (list = file.list()) != null) {
                                    for (String str4 : list) {
                                        File file2 = new File(file, str4);
                                        if (str2 == null || !str2.equals(file2.getPath())) {
                                            if (file2.isDirectory() && (list2 = file2.list()) != null) {
                                                for (String str5 : list2) {
                                                    File file3 = new File(file2, str5);
                                                    if (!file3.delete()) {
                                                        Log.m6502b(str3, "cleanCacheFolder : " + file3.getAbsolutePath() + " failed to delete file");
                                                    }
                                                }
                                            }
                                            if (!file2.delete()) {
                                                Log.m6502b(str3, "cleanCacheFolder : " + file2.getAbsolutePath() + " failed to delete");
                                            }
                                        }
                                    }
                                    break;
                                }
                            }
                            break;
                        default:
                            ScreenWriterActivity screenWriterActivity3 = ScreenWriterActivity.this;
                            ToolbarController toolbarController = screenWriterActivity3.f15324f;
                            Context context3 = screenWriterActivity3.f15316b;
                            GlobalScreenshotParams globalScreenshotParams2 = screenWriterActivity3.f15302S2;
                            ScreenWriterUtils screenWriterUtils2 = ScreenWriterUtils.f15653a;
                            boolean z13 = true;
                            if (DexUtils.m6362k(context3, globalScreenshotParams2 != null && globalScreenshotParams2.m6685f())) {
                                Log.m6501a("ScreenWriterActivity", "Zoom button is not visible because desktopMode is disabled.");
                            } else {
                                z13 = false;
                            }
                            View view = toolbarController.f15623l2;
                            if (z13 && view != null) {
                                int dimensionPixelSize = toolbarController.f15620i2.getResources().getDimensionPixelSize(R.dimen.zoom_btn_container_bottom_margin);
                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                                layoutParams.setMargins(layoutParams.leftMargin, layoutParams.topMargin, layoutParams.rightMargin, dimensionPixelSize);
                                view.setLayoutParams(layoutParams);
                                view.setVisibility(0);
                                view.findViewById(R.id.zoom_in).setOnClickListener(toolbarController);
                                view.findViewById(R.id.zoom_out).setOnClickListener(toolbarController);
                                toolbarController.m7565f(false);
                            }
                            break;
                    }
                }
            }, 400L);
            new Handler().postDelayed(new Runnable(this) { // from class: com.samsung.android.app.smartcapture.screenwriter.b

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ ScreenWriterActivity.C251412 f15389b;

                {
                    this.f15389b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String[] list;
                    String[] list2;
                    int i16 = i15;
                    ScreenWriterActivity.C251412 c251412 = this.f15389b;
                    switch (i16) {
                        case 0:
                            ScreenWriterActivity screenWriterActivity2 = ScreenWriterActivity.this;
                            Context context2 = screenWriterActivity2.f15316b;
                            String str2 = screenWriterActivity2.f15352t2;
                            String str3 = ScreenWriterUtils.f15654b;
                            File cacheDir = context2 != null ? context2.getCacheDir() : null;
                            if (cacheDir == null) {
                                Log.m6502b(str3, "failed to create cache directory");
                                break;
                            } else {
                                File file = new File(cacheDir.getPath(), "Screenshots");
                                if (!file.exists() && !file.mkdirs()) {
                                    Log.m6502b(str3, "Cache Folder Creation Error");
                                    break;
                                } else if (file.isDirectory() && (list = file.list()) != null) {
                                    for (String str4 : list) {
                                        File file2 = new File(file, str4);
                                        if (str2 == null || !str2.equals(file2.getPath())) {
                                            if (file2.isDirectory() && (list2 = file2.list()) != null) {
                                                for (String str5 : list2) {
                                                    File file3 = new File(file2, str5);
                                                    if (!file3.delete()) {
                                                        Log.m6502b(str3, "cleanCacheFolder : " + file3.getAbsolutePath() + " failed to delete file");
                                                    }
                                                }
                                            }
                                            if (!file2.delete()) {
                                                Log.m6502b(str3, "cleanCacheFolder : " + file2.getAbsolutePath() + " failed to delete");
                                            }
                                        }
                                    }
                                    break;
                                }
                            }
                            break;
                        default:
                            ScreenWriterActivity screenWriterActivity3 = ScreenWriterActivity.this;
                            ToolbarController toolbarController = screenWriterActivity3.f15324f;
                            Context context3 = screenWriterActivity3.f15316b;
                            GlobalScreenshotParams globalScreenshotParams2 = screenWriterActivity3.f15302S2;
                            ScreenWriterUtils screenWriterUtils2 = ScreenWriterUtils.f15653a;
                            boolean z13 = true;
                            if (DexUtils.m6362k(context3, globalScreenshotParams2 != null && globalScreenshotParams2.m6685f())) {
                                Log.m6501a("ScreenWriterActivity", "Zoom button is not visible because desktopMode is disabled.");
                            } else {
                                z13 = false;
                            }
                            View view = toolbarController.f15623l2;
                            if (z13 && view != null) {
                                int dimensionPixelSize = toolbarController.f15620i2.getResources().getDimensionPixelSize(R.dimen.zoom_btn_container_bottom_margin);
                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                                layoutParams.setMargins(layoutParams.leftMargin, layoutParams.topMargin, layoutParams.rightMargin, dimensionPixelSize);
                                view.setLayoutParams(layoutParams);
                                view.setVisibility(0);
                                view.findViewById(R.id.zoom_in).setOnClickListener(toolbarController);
                                view.findViewById(R.id.zoom_out).setOnClickListener(toolbarController);
                                toolbarController.m7565f(false);
                            }
                            break;
                    }
                }
            }, 800L);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity$14 */
    class ViewOnApplyWindowInsetsListenerC251614 implements View.OnApplyWindowInsetsListener {
        public ViewOnApplyWindowInsetsListenerC251614() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            Insets insets = windowInsets.getInsets(WindowInsets.Type.navigationBars() | WindowInsets.Type.systemBars() | WindowInsets.Type.captionBar() | WindowInsets.Type.displayCutout());
            Rect rect = new Rect(insets.left, insets.top, insets.right, insets.bottom);
            ScreenWriterActivity screenWriterActivity = ScreenWriterActivity.this;
            Rect rect2 = screenWriterActivity.f15301R2;
            boolean z9 = ScreenWriterActivity.f15264M3;
            screenWriterActivity.f15360x2 = new Rect(rect);
            Log.m6504d("ScreenWriterActivity", "mScreenInsetRect = " + screenWriterActivity.f15360x2);
            View viewFindViewById = screenWriterActivity.findViewById(R.id.flash_annotate_toolbar_container);
            Resources resources = screenWriterActivity.f15316b.getResources();
            int iM6735a = NavigationBarUtils.m6735a(screenWriterActivity.f15316b);
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.toolbar_layout_margin_top);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.toolbar_layout_margin_bottom);
            Rect rect3 = screenWriterActivity.f15360x2;
            int i11 = rect3.left;
            int i12 = rect3.right;
            int i13 = 0;
            if (rect3.bottom == 0 || !NavigationBarUtils.m6738d(screenWriterActivity.f15316b)) {
                viewFindViewById.setPadding(0, dimensionPixelSize, 0, dimensionPixelSize2);
            } else {
                if (!TaskBarUtils.m6753d(screenWriterActivity.f15316b) && (DeviceUtils.m6309d0(screenWriterActivity.f15316b) || resources.getConfiguration().orientation == 1)) {
                    iM6735a = resources.getDimensionPixelSize(R.dimen.gesture_navigation_bar_bottom_margin);
                }
                viewFindViewById.setPadding(0, dimensionPixelSize, 0, dimensionPixelSize2 + iM6735a);
                screenWriterActivity.f15360x2.bottom = iM6735a;
            }
            if (DeviceUtils.m6287L(screenWriterActivity.f15316b) && !screenWriterActivity.isInMultiWindowMode()) {
                int iM6340t = DeviceUtils.m6340t(screenWriterActivity.f15316b);
                if (DeviceUtils.m6294S(screenWriterActivity.f15316b)) {
                    screenWriterActivity.f15360x2.right = iM6340t;
                    viewFindViewById.setPadding(0, dimensionPixelSize, 0, viewFindViewById.getPaddingBottom());
                    i12 = iM6340t;
                } else {
                    screenWriterActivity.f15360x2.left = iM6340t;
                    viewFindViewById.setPadding(0, dimensionPixelSize, 0, viewFindViewById.getPaddingBottom());
                    i11 = iM6340t;
                }
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewFindViewById.getLayoutParams();
            layoutParams.leftMargin = i11;
            layoutParams.rightMargin = i12;
            viewFindViewById.setLayoutParams(layoutParams);
            SPenPageDocHelper sPenPageDocHelper = screenWriterActivity.f15291L;
            if (sPenPageDocHelper != null) {
                sPenPageDocHelper.f15588q = screenWriterActivity.f15360x2;
            }
            if (!rect2.equals(rect)) {
                Log.m6504d("ScreenWriterActivity", "previous inset (" + rect2 + ") is not equals current inset (" + rect + ")");
                rect2.set(rect);
                if (!screenWriterActivity.m7500v()) {
                    screenWriterActivity.f15309X2 = true;
                    ScreenWriterActivity.m7462e(screenWriterActivity);
                    if (screenWriterActivity.f15362y2 && screenWriterActivity.f15337m2 == 3) {
                        RevealImageView revealImageView = screenWriterActivity.f15315a3;
                        if (revealImageView != null && revealImageView.getImageBitmap() != null) {
                            int iM6684e = screenWriterActivity.f15302S2.m6687h() ? screenWriterActivity.f15302S2.m6684e() : 0;
                            int iM6682c = screenWriterActivity.f15302S2.m6686g() ? screenWriterActivity.f15302S2.m6682c() : 0;
                            screenWriterActivity.f15315a3.setAnimationInterpolator(ScreenWriterConstants.f15448a);
                            RevealImageView revealImageView2 = screenWriterActivity.f15315a3;
                            int i14 = screenWriterActivity.f15319c3;
                            revealImageView2.f13471G2 = !DeviceUtils.m6299X(revealImageView2.getContext());
                            revealImageView2.f13476K2 = iM6684e;
                            revealImageView2.f13478L2 = iM6682c;
                            revealImageView2.f13480M2 = i14;
                            revealImageView2.f13481N2 = 1.0f;
                            Paint paint = revealImageView2.f13475J2;
                            paint.setAntiAlias(true);
                            paint.setColor(0);
                            paint.setAlpha(106);
                            paint.setStyle(Paint.Style.FILL);
                            screenWriterActivity.f15315a3.post(new RunnableC0268c(screenWriterActivity, 6));
                            if (screenWriterActivity.f15319c3 != 0) {
                                iM6682c = 0;
                            }
                            int iM7493o = (int) (screenWriterActivity.m7493o() * iM6682c);
                            ToolbarController toolbarController = screenWriterActivity.f15324f;
                            toolbarController.m7569j();
                            int dimensionPixelSize3 = toolbarController.f15620i2.getResources().getDimensionPixelSize(R.dimen.toolbar_edit_layout_height);
                            Log.m6504d("ToolbarController", "mPositionTop = " + toolbarController.f15630s + " mPositionBottom = " + toolbarController.f15605H);
                            View view2 = toolbarController.f15622k2;
                            view2.setY((float) (-toolbarController.f15605H));
                            toolbarController.f15625n2.setVisibility(0);
                            toolbarController.f15625n2.setAlpha(1.0f);
                            view2.postDelayed(new RunnableC4753b(toolbarController, dimensionPixelSize3, iM7493o, i13), 0L);
                        }
                        screenWriterActivity.f15362y2 = false;
                    }
                }
            }
            return windowInsets;
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity$2 */
    public class C25172 implements SpenZoomListener {
        public C25172() {
        }

        @Override // com.samsung.android.spen.pen.engine.deltaZoom.SpenZoomListener
        public final void onZoom(float f11, float f12, float f13, float f14, float f15) {
            ScreenWriterActivity screenWriterActivity = ScreenWriterActivity.this;
            float zoomScale = screenWriterActivity.f15282H.getZoomScale();
            ToolbarController toolbarController = screenWriterActivity.f15324f;
            float f16 = screenWriterActivity.f15291L.f15587p;
            View view = toolbarController.f15623l2;
            View view2 = toolbarController.f15623l2;
            if (view.getVisibility() == 0) {
                if (zoomScale <= f16) {
                    if (view2 != null) {
                        toolbarController.m7579v((ImageView) view2.findViewById(R.id.zoom_in), true);
                    }
                    toolbarController.m7565f(false);
                } else if (zoomScale >= 3.0f) {
                    if (view2 != null) {
                        toolbarController.m7579v((ImageView) view2.findViewById(R.id.zoom_in), false);
                    }
                    toolbarController.m7565f(true);
                } else {
                    if (view2 != null) {
                        toolbarController.m7579v((ImageView) view2.findViewById(R.id.zoom_in), true);
                    }
                    toolbarController.m7565f(true);
                }
            }
            CropLayerView cropLayerView = screenWriterActivity.f15304U2;
            if (cropLayerView == null || cropLayerView.f15540a == null) {
                return;
            }
            final RectF rectFM7472J = screenWriterActivity.m7472J(zoomScale);
            screenWriterActivity.f15304U2.setCropBoundary(rectFM7472J);
            screenWriterActivity.f15304U2.post(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenwriter.c
                @Override // java.lang.Runnable
                public final void run() {
                    int i11;
                    GlobalScreenshotParams globalScreenshotParams;
                    PointF delta;
                    ScreenWriterActivity screenWriterActivity2 = ScreenWriterActivity.this;
                    if (screenWriterActivity2.f15309X2) {
                        boolean z9 = true;
                        if (screenWriterActivity2.f15323e3 == null || screenWriterActivity2.f15325f3 == null) {
                            CropLayerView cropLayerView2 = screenWriterActivity2.f15304U2;
                            RectF rectF = rectFM7472J;
                            cropLayerView2.m7539p(rectF.left, rectF.top, rectF.right, rectF.bottom, -1);
                            CropLayerView cropLayerView3 = screenWriterActivity2.f15304U2;
                            boolean zIsInMultiWindowMode = screenWriterActivity2.isInMultiWindowMode();
                            if (!screenWriterActivity2.f15304U2.f15530F2 || !screenWriterActivity2.f15309X2 || screenWriterActivity2.m7501w() || ((i11 = screenWriterActivity2.f15337m2) != 3 && i11 != 4 && ((globalScreenshotParams = screenWriterActivity2.f15302S2) == null || DexUtils.m6362k(screenWriterActivity2.f15316b, globalScreenshotParams.m6685f())))) {
                                z9 = false;
                            }
                            cropLayerView3.m7525b(zIsInMultiWindowMode, z9);
                            return;
                        }
                        screenWriterActivity2.f15304U2.m7525b(true, false);
                        Rect rect = screenWriterActivity2.f15325f3;
                        if (!Rune.f13053d0 && DeviceUtils.m6299X(screenWriterActivity2.f15316b)) {
                            Rect rect2 = new Rect(rect);
                            rect2.offset(0, -screenWriterActivity2.f15326g3);
                            rect = rect2;
                        }
                        RectF rectF2 = new RectF(rect);
                        SpenWritingView spenWritingView = screenWriterActivity2.f15282H;
                        if (spenWritingView == null) {
                            Log.m6501a("ScreenWriterActivity", "getImageDelta, SpenView is null or not created");
                            delta = new PointF();
                        } else {
                            delta = spenWritingView.getDelta();
                        }
                        RectF rectFM7590e = ScreenWriterUtils.m7590e(rectF2, delta, screenWriterActivity2.m7493o());
                        screenWriterActivity2.f15304U2.m7539p(rectFM7590e.left, rectFM7590e.top, rectFM7590e.right, rectFM7590e.bottom, -1);
                        CropLayerView cropLayerView4 = screenWriterActivity2.f15304U2;
                        cropLayerView4.m7540q(cropLayerView4.f15556r2.m7493o());
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity$4 */
    public class C25194 implements OnBackInvokedCallback {
        public C25194() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:37:0x0079, code lost:
        
            if (com.samsung.android.app.smartcapture.screenwriter.utils.ScreenWriterUtils.m7588c(r0, r4) == false) goto L44;
         */
        @Override // android.window.OnBackInvokedCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onBackInvoked() {
            ScreenWriterActivity screenWriterActivity = ScreenWriterActivity.this;
            if (!screenWriterActivity.f15285I2) {
                SamsungAnalyticsUtils samsungAnalyticsUtils = SamsungAnalyticsUtils.f15652a;
                SmartCaptureSamsungAnalyticsUtils.m6195a("360", "3614");
                if (screenWriterActivity.f15287J2) {
                    SmartCaptureSamsungAnalyticsUtils.m6195a("309", "3094");
                }
            }
            View viewFindViewById = screenWriterActivity.findViewById(R.id.progress_dialog);
            if (viewFindViewById == null || viewFindViewById.getVisibility() != 0) {
                if (screenWriterActivity.f15285I2) {
                    screenWriterActivity.m7482T();
                    return;
                }
                if (screenWriterActivity.f15346q3.f17734N.mo8279i()) {
                    screenWriterActivity.f15346q3.m8332j(Boolean.TRUE);
                    return;
                }
                ToolbarController toolbarController = screenWriterActivity.f15324f;
                if (toolbarController == null || !toolbarController.m7560a()) {
                    int i11 = 2;
                    int i12 = 1;
                    if (!screenWriterActivity.m7501w() && !screenWriterActivity.m7500v()) {
                        int i13 = screenWriterActivity.f15337m2;
                        String str = screenWriterActivity.f15352t2;
                        ScreenWriterUtils screenWriterUtils = ScreenWriterUtils.f15653a;
                        if (i13 != 2 && i13 != 3 && i13 != 4) {
                            if (i13 == 1) {
                                ScreenWriterUtils.f15653a.getClass();
                            }
                            if (screenWriterActivity.f15337m2 == 1) {
                                screenWriterActivity.f15308X.remove(screenWriterActivity.f15352t2);
                            }
                            screenWriterActivity.m7469G(screenWriterActivity.f15352t2);
                            screenWriterActivity.m7491m(true, null);
                            return;
                        }
                    }
                    AlertDialog.Builder message = new AlertDialog.Builder(screenWriterActivity, R.style.DialogAlertTheme).setTitle((CharSequence) null).setPositiveButton(R.string.save, new DialogInterfaceOnClickListenerC0271f(screenWriterActivity, 0)).setNeutralButton(R.string.cancel, new DialogInterfaceOnClickListenerC0256a(i12)).setNegativeButton(R.string.discard, new DialogInterfaceOnClickListenerC0271f(screenWriterActivity, i11)).setMessage(R.string.cancel_popup);
                    if (screenWriterActivity.isFinishing()) {
                        return;
                    }
                    message.show();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity$5 */
    public class ViewOnTouchListenerC25205 implements View.OnTouchListener {
        public ViewOnTouchListenerC25205() {
        }

        /* JADX WARN: Code duplicated, block: B:29:0x007f  */
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            int toolTypeAction;
            ScreenWriterActivity screenWriterActivity = ScreenWriterActivity.this;
            if (screenWriterActivity.f15324f.f15636x2.f15670i == 1 && screenWriterActivity.f15346q3.m8328f(motionEvent)) {
                int action = motionEvent.getAction() & ScoverState.TYPE_NFC_SMART_COVER;
                if (action == 3 || action == 1) {
                    screenWriterActivity.f15282H.onTouchEvent(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), 3, motionEvent.getX(), motionEvent.getY(), 0));
                }
                ObjectCaptureDrawHelperWrapper objectCaptureDrawHelperWrapper = screenWriterActivity.f15346q3.f17749l;
                if (objectCaptureDrawHelperWrapper != null ? objectCaptureDrawHelperWrapper.f17623a.isObjectSelected() : false) {
                    screenWriterActivity.f15273C3 = true;
                }
                return true;
            }
            if (motionEvent.getToolType(0) != 2) {
                screenWriterActivity.f15330i3.onTouchEvent(motionEvent);
            }
            int action2 = motionEvent.getAction();
            if (action2 == 0) {
                if (screenWriterActivity.f15275D3 && screenWriterActivity.f15273C3) {
                    screenWriterActivity.f15275D3 = false;
                    screenWriterActivity.f15273C3 = false;
                    return true;
                }
                screenWriterActivity.f15324f.m7556A(motionEvent);
                screenWriterActivity.f15297O2 = false;
                if ((motionEvent.getPointerCount() == 1 && motionEvent.getToolType(0) == 2) || (toolTypeAction = screenWriterActivity.f15291L.f15573b.getToolTypeAction(1)) == 2 || toolTypeAction == 9 || toolTypeAction == 8 || toolTypeAction == 5) {
                    screenWriterActivity.f15297O2 = true;
                    screenWriterActivity.f15300Q2 = screenWriterActivity.f15324f.m7567h();
                } else {
                    screenWriterActivity.f15324f.m7568i(true);
                }
                screenWriterActivity.f15324f.m7572m();
                screenWriterActivity.f15309X2 = false;
                return false;
            }
            if (action2 != 1) {
                if (action2 == 2) {
                    if (screenWriterActivity.f15297O2 && screenWriterActivity.f15300Q2.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                        screenWriterActivity.f15324f.m7568i(true);
                    }
                } else if (action2 != 3) {
                    switch (action2) {
                        case 211:
                            screenWriterActivity.f15309X2 = false;
                            screenWriterActivity.f15324f.m7572m();
                            screenWriterActivity.f15324f.m7556A(motionEvent);
                            screenWriterActivity.f15297O2 = true;
                            screenWriterActivity.f15300Q2 = screenWriterActivity.f15324f.m7567h();
                            return false;
                        case 212:
                        case 214:
                            break;
                        case 213:
                            if (screenWriterActivity.f15297O2) {
                                screenWriterActivity.f15324f.m7568i(true);
                                break;
                            }
                        default:
                            return false;
                    }
                }
                return false;
            }
            new Handler().postDelayed(new RunnableC2525a(1, this), 150L);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity$9 */
    public class C25249 extends BroadcastReceiver {
        public C25249() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (intent != null) {
                String action = intent.getAction();
                String str = (String) Optional.ofNullable(intent.getStringExtra("reason")).orElse("");
                Log.m6504d("ScreenWriterActivity", "onReceive() : action : " + action + ", reason : " + str);
                boolean zEquals = "com.samsung.android.action.START_DOCK_OR_HOME".equals(action);
                ScreenWriterActivity screenWriterActivity = ScreenWriterActivity.this;
                if (zEquals) {
                    boolean z9 = ScreenWriterActivity.f15264M3;
                    screenWriterActivity.m7463A();
                    return;
                }
                if ("android.intent.action.SCREEN_OFF".equals(action)) {
                    Log.m6504d("ScreenWriterActivity", "onReceive(): Screen is off");
                    screenWriterActivity.f15346q3.m8332j(Boolean.TRUE);
                    screenWriterActivity.f15296N2 = true;
                    return;
                }
                if ("android.intent.action.SCREEN_ON".equals(action)) {
                    Log.m6504d("ScreenWriterActivity", "onReceive(): Screen is on");
                    screenWriterActivity.f15296N2 = false;
                    return;
                }
                if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(action)) {
                    if ("recentapps".equals(str)) {
                        Log.m6504d("ScreenWriterActivity", "onReceive(): recent key pressed");
                        screenWriterActivity.f15292L2 = true;
                        return;
                    } else {
                        if ("homekey".equals(str)) {
                            if (DeviceUtils.m6341t0()) {
                                new Handler().postDelayed(new RunnableC2525a(2, this), 150L);
                                return;
                            } else {
                                boolean z11 = ScreenWriterActivity.f15264M3;
                                screenWriterActivity.m7463A();
                                return;
                            }
                        }
                        return;
                    }
                }
                if ("android.intent.action.USER_PRESENT".equals(action)) {
                    if (screenWriterActivity.f15340n3 && screenWriterActivity.f15332j3 == 1) {
                        Log.m6504d("ScreenWriterActivity", "onReceive(): action user present (keyguard is gone)");
                        screenWriterActivity.m7488j(false);
                        return;
                    }
                    return;
                }
                if ("com.samsung.systemui.statusbar.COLLAPSED".equals(action)) {
                    boolean z12 = ScreenWriterActivity.f15264M3;
                    screenWriterActivity.m7494p(0);
                } else if ("com.android.systemui.screenshot.scroll.action.LONG_SCREENSHOT_IMAGE_FILE_READY".equals(action) && screenWriterActivity.f15345q2) {
                    screenWriterActivity.f15347r2 = true;
                    screenWriterActivity.m7489k();
                    screenWriterActivity.m7496r(screenWriterActivity.getIntent(), true);
                }
            }
        }
    }

    public class SpenViewScaleGesture implements ScaleGestureDetector.OnScaleGestureListener {

        /* JADX INFO: renamed from: a */
        public RectF f15382a;

        public SpenViewScaleGesture() {
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            return false;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            ScreenWriterActivity screenWriterActivity = ScreenWriterActivity.this;
            screenWriterActivity.f15297O2 = false;
            this.f15382a = new RectF(screenWriterActivity.f15304U2.getRect());
            screenWriterActivity.f15324f.m7568i(true);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            ScreenWriterActivity screenWriterActivity = ScreenWriterActivity.this;
            RectF rect = screenWriterActivity.f15304U2.getRect();
            if (!rect.equals(this.f15382a)) {
                screenWriterActivity.m7504z(rect);
            }
            screenWriterActivity.f15324f.m7568i(false);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m7460c(ScreenWriterActivity screenWriterActivity, SemDesktopModeState semDesktopModeState) {
        ArrayList arrayList;
        Log.m6504d("ScreenWriterActivity", "onDesktopModeChanged : " + semDesktopModeState.enabled);
        int i11 = screenWriterActivity.f15337m2;
        if (i11 == 3 || i11 == 4) {
            screenWriterActivity.m7490l(true);
            return;
        }
        ScreenWriterUtils screenWriterUtils = ScreenWriterUtils.f15653a;
        if (i11 == 1 && (arrayList = screenWriterActivity.f15308X) != null) {
            arrayList.remove(screenWriterActivity.f15352t2);
        }
        new Thread(new RunnableC0268c(screenWriterActivity, 5)).start();
        screenWriterActivity.finish();
        screenWriterActivity.overridePendingTransition(0, 0);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m7461d(ScreenWriterActivity screenWriterActivity, KeyguardManager keyguardManager) {
        if (keyguardManager.semIsKeyguardShowingAndNotOccluded()) {
            return;
        }
        screenWriterActivity.m7484f("Keyguard is enabled but occuluded.");
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0136  */
    /* JADX WARN: Code duplicated, block: B:42:0x013b  */
    /* JADX WARN: Code duplicated, block: B:44:0x013f  */
    /* JADX WARN: Code duplicated, block: B:45:0x014f  */
    /* JADX INFO: renamed from: e */
    public static void m7462e(ScreenWriterActivity screenWriterActivity) {
        float fMin;
        SPenPageDocHelper sPenPageDocHelper = screenWriterActivity.f15291L;
        if (sPenPageDocHelper == null) {
            Log.m6501a("ScreenWriterActivity", "setCanvasZoomToFit() mSpenHelper is null ");
            return;
        }
        int height = sPenPageDocHelper.f15573b.getHeight() - (sPenPageDocHelper.f15585n * 2);
        Rect rect = sPenPageDocHelper.f15588q;
        sPenPageDocHelper.f15583l = (height - rect.top) - rect.bottom;
        int width = sPenPageDocHelper.f15573b.getWidth() - (sPenPageDocHelper.f15586o * 2);
        Rect rect2 = sPenPageDocHelper.f15588q;
        int i11 = (width - rect2.left) - rect2.right;
        sPenPageDocHelper.f15584m = i11;
        int i12 = sPenPageDocHelper.f15583l;
        if (i12 <= 0) {
            fMin = 1.0f;
        } else {
            fMin = Math.min(i11 / sPenPageDocHelper.f15582k, i12 / sPenPageDocHelper.f15581j);
            Log.m6501a("SPenPageDocHelper", "calculateMinRatio() ratio : " + fMin);
        }
        if (fMin < 0.1f) {
            while (sPenPageDocHelper.f15585n > 0 && Float.compare(0.1f, fMin) > 0) {
                sPenPageDocHelper.f15585n /= 2;
                int height2 = sPenPageDocHelper.f15573b.getHeight() - (sPenPageDocHelper.f15585n * 2);
                Rect rect3 = sPenPageDocHelper.f15588q;
                sPenPageDocHelper.f15583l = (height2 - rect3.top) - rect3.bottom;
                int width2 = sPenPageDocHelper.f15573b.getWidth() - (sPenPageDocHelper.f15585n * 2);
                sPenPageDocHelper.f15584m = width2;
                fMin = Math.min(width2 / sPenPageDocHelper.f15582k, sPenPageDocHelper.f15583l / sPenPageDocHelper.f15581j);
            }
        } else if (fMin > 3.0f) {
            fMin = 3.0f;
        }
        Log.m6501a("SPenPageDocHelper", "calculateMinRatio() ratio : " + fMin);
        sPenPageDocHelper.f15587p = fMin;
        screenWriterActivity.f15282H.setMinZoomScale(Math.max(fMin, 0.1f));
        screenWriterActivity.m7477O(0.0f, 0.0f, 0.0f, 0.0f);
        screenWriterActivity.f15311Y2 = new PointF();
        SpenWritingView spenWritingView = screenWriterActivity.f15282H;
        SPenPageDocHelper sPenPageDocHelper2 = screenWriterActivity.f15291L;
        spenWritingView.setZoomScale(fMin, sPenPageDocHelper2.f15582k / 2.0f, sPenPageDocHelper2.f15581j / 2.0f);
        int iM6318i = DeviceUtils.m6318i(screenWriterActivity.f15316b);
        if (NavigationBarUtils.m6740f(screenWriterActivity.f15316b) && iM6318i == 3) {
            Context context = screenWriterActivity.f15316b;
            int i13 = screenWriterActivity.f15337m2;
            int i14 = screenWriterActivity.f15356v2;
            int i15 = screenWriterActivity.f15358w2;
            ScreenWriterUtils screenWriterUtils = ScreenWriterUtils.f15653a;
            AbstractC6405j.m14278f(context, "context");
            if (i13 == 1 || i13 == 3 || i13 == 4) {
                Rect rectM6336r = DeviceUtils.m6336r(context);
                if (rectM6336r.width() == i14 && rectM6336r.height() == i15) {
                    Log.m6504d(ScreenWriterUtils.f15654b, AbstractC6317a.m14167k("isFullScreenshotImage() true. imageSize = [", ",", "]", i14, i15));
                    int i16 = screenWriterActivity.f15343p2;
                    if (i16 == 0) {
                        if (iM6318i != 0 || iM6318i == 2) {
                            screenWriterActivity.m7476N(NavigationBarUtils.m6735a(screenWriterActivity.f15316b), screenWriterActivity.f15360x2.top);
                        } else {
                            Rect rect4 = screenWriterActivity.f15360x2;
                            screenWriterActivity.m7476N(rect4.left, rect4.top);
                        }
                    } else if (i16 != 1) {
                        if (i16 == 2) {
                            if (iM6318i != 0) {
                            }
                            screenWriterActivity.m7476N(NavigationBarUtils.m6735a(screenWriterActivity.f15316b), screenWriterActivity.f15360x2.top);
                        } else if (i16 == 3) {
                            if (iM6318i != 1) {
                            }
                            screenWriterActivity.m7476N(NavigationBarUtils.m6735a(screenWriterActivity.f15316b), screenWriterActivity.f15360x2.top);
                        }
                        Rect rect5 = screenWriterActivity.f15360x2;
                        screenWriterActivity.m7476N(rect5.left, rect5.top);
                    } else if (iM6318i != 1 || iM6318i == 3) {
                        screenWriterActivity.m7476N(NavigationBarUtils.m6735a(screenWriterActivity.f15316b), screenWriterActivity.f15360x2.top);
                    } else {
                        Rect rect6 = screenWriterActivity.f15360x2;
                        screenWriterActivity.m7476N(rect6.left, rect6.top);
                    }
                } else {
                    Rect rect7 = screenWriterActivity.f15360x2;
                    screenWriterActivity.m7476N(rect7.left, rect7.top);
                }
            } else {
                Rect rect8 = screenWriterActivity.f15360x2;
                screenWriterActivity.m7476N(rect8.left, rect8.top);
            }
        } else {
            Rect rect9 = screenWriterActivity.f15360x2;
            screenWriterActivity.m7476N(rect9.left, rect9.top);
        }
        screenWriterActivity.f15346q3.m8336n(screenWriterActivity.f15282H.getDelta(), screenWriterActivity.f15282H.getZoomScale());
        Log.m6504d("ScreenWriterActivity", "setCanvasZoomToFit(), initial spen ratio set : " + screenWriterActivity.f15282H.getZoomScale() + " initial delta set : " + screenWriterActivity.f15282H.getDelta());
        Rect rect10 = screenWriterActivity.f15274D2;
        if (screenWriterActivity.f15268A2 == 0 || screenWriterActivity.f15337m2 != 4 || screenWriterActivity.f15282H == null || screenWriterActivity.f15291L == null || screenWriterActivity.f15315a3 == null) {
            return;
        }
        Rect rectM7487i = screenWriterActivity.m7487i();
        if (rectM7487i.equals(rect10)) {
            return;
        }
        rect10.set(rectM7487i);
        int i17 = screenWriterActivity.f15268A2;
        if (i17 == 1) {
            screenWriterActivity.f15315a3.m6744d(rectM7487i.left, rectM7487i.top, rectM7487i.right, rectM7487i.bottom, 0);
            return;
        }
        if (i17 != 2) {
            screenWriterActivity.m7485g();
            RevealImageView revealImageView = screenWriterActivity.f15315a3;
            if (revealImageView != null) {
                revealImageView.setVisibility(8);
            }
            screenWriterActivity.m7473K();
            screenWriterActivity.f15282H.post(new RunnableC0268c(screenWriterActivity, 16));
            screenWriterActivity.m7494p(0);
            return;
        }
        int i18 = screenWriterActivity.f15270B2;
        RevealImageView revealImageView2 = screenWriterActivity.f15315a3;
        int i19 = rectM7487i.left;
        int i21 = rectM7487i.top;
        int i22 = rectM7487i.right;
        int i23 = rectM7487i.bottom;
        RunnableC0269d runnableC0269d = new RunnableC0269d(screenWriterActivity, i18, 0);
        ValueAnimator valueAnimator = revealImageView2.f13488d;
        if (valueAnimator != null) {
            revealImageView2.f13489e = true;
            valueAnimator.cancel();
            revealImageView2.f13488d = null;
        }
        Rect rect11 = revealImageView2.f13486b;
        RectF rectF = revealImageView2.f13485a;
        rect11.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        revealImageView2.f13504t2 = revealImageView2.f13506v2;
        revealImageView2.m6744d(i19, i21, i22, i23, 0);
        revealImageView2.m6743c(0, 500, runnableC0269d, false, false, true);
    }

    /* JADX INFO: renamed from: A */
    public final void m7463A() {
        Log.m6504d("ScreenWriterActivity", "onReceive(): Home key pressed");
        AlertDialog alertDialog = this.f15351s3;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.f15351s3.dismiss();
        }
        LoadFileTask loadFileTask = this.f15354u2;
        if (loadFileTask != null && loadFileTask.m7516a()) {
            f15264M3 = true;
        } else {
            this.f15346q3.m8332j(Boolean.FALSE);
            m7488j(true);
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m7464B() {
        int i11;
        UndoRedoHelper undoRedoHelper = this.f15307W2;
        ArrayDeque arrayDeque = undoRedoHelper.f15567b;
        if (arrayDeque.isEmpty()) {
            i11 = -1;
        } else {
            int iIntValue = ((Integer) arrayDeque.pop()).intValue();
            ((C25111) undoRedoHelper.f15568c).mo7505a(!arrayDeque.isEmpty());
            i11 = iIntValue;
        }
        if (i11 != 4) {
            if (this.f15287J2) {
                return;
            }
            this.f15304U2.getRedoState();
        } else if (this.f15291L.f15575d.isRedoable()) {
            SPenPageDocHelper sPenPageDocHelper = this.f15291L;
            if (sPenPageDocHelper.f15575d.isRedoable()) {
                sPenPageDocHelper.f15575d.redo();
            }
            this.f15307W2.m7541a(3, 7);
            SamsungAnalyticsUtils samsungAnalyticsUtils = SamsungAnalyticsUtils.f15652a;
            SmartCaptureSamsungAnalyticsUtils.m6195a("360", "3604");
            DeviceUtils.m6349x0(this.f15316b, getString(R.string.ps_applied, getString(R.string.redo_btn)));
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m7465C(boolean z9) {
        this.f15363y3 = z9;
        if (m7486h()) {
            return;
        }
        if (!this.f15281G3) {
            if (this.f15287J2) {
                SamsungAnalyticsUtils samsungAnalyticsUtils = SamsungAnalyticsUtils.f15652a;
                SmartCaptureSamsungAnalyticsUtils.m6195a("309", "3093");
            } else {
                boolean zM7501w = m7501w();
                String strM7480R = m7480R();
                boolean z11 = this.f15289K2;
                String strM7479Q = m7479Q();
                SamsungAnalyticsUtils samsungAnalyticsUtils2 = SamsungAnalyticsUtils.f15652a;
                HashMap map = new HashMap();
                map.put("Draw", zM7501w ? "1" : "0");
                map.put("Crop", strM7480R);
                map.put("Scroll capture", z11 ? "1" : "0");
                map.put("Smart crop", strM7479Q);
                SmartCaptureSamsungAnalyticsUtils.m6197c("360", "3625", map);
            }
        }
        Log.m6504d("ScreenWriterActivity", "onSavedPressed()");
        m7490l(false);
    }

    /* JADX INFO: renamed from: D */
    public final void m7466D(Bitmap bitmap, boolean z9) {
        if (m7486h()) {
            return;
        }
        List listM6346w = DeviceUtils.m6346w(getApplicationContext(), 1);
        String className = null;
        if (listM6346w == null) {
            Log.m6501a("DeviceUtils", "getClassNameOfTopActivity(): runningTaskInfo is null");
        } else {
            ComponentName componentName = ((ActivityManager.RunningTaskInfo) listM6346w.get(0)).topActivity;
            if (componentName != null) {
                className = componentName.getClassName();
            }
        }
        if ("com.android.internal.app.ChooserActivity".equals(className)) {
            return;
        }
        Log.m6501a("ScreenWriterActivity", "ChooserActivity is already started");
        Log.m6504d("ScreenWriterActivity", "enter to doShare()");
        this.f15357v3 = true;
        ShareFileTask shareFileTask = this.f15322e;
        if (shareFileTask != null) {
            Log.m6501a("ShareFileTask", "isRunningShareTask() mShareTask.getStatus() : " + shareFileTask.getStatus());
            if (shareFileTask.getStatus() == AsyncTask.Status.RUNNING) {
                Log.m6501a("ScreenWriterActivity", "doShare() mShareTask is not null");
                return;
            }
        }
        if (bitmap == null) {
            if (this.f15287J2) {
                this.f15305V1 = this.f15291L.m7545c(true);
            } else {
                CropLayerView cropLayerView = this.f15304U2;
                if (cropLayerView != null && cropLayerView.getRect() != null) {
                    this.f15305V1 = this.f15291L.m7544b(this.f15304U2.getRect(), this.f15304U2.getCropBoundary());
                }
            }
            bitmap = this.f15305V1;
        }
        ShareFileTask shareFileTask2 = new ShareFileTask(this, findViewById(R.id.progress_dialog), this.f15287J2, this.f15280G2, this.f15352t2, bitmap);
        this.f15322e = shareFileTask2;
        shareFileTask2.f15489j = this.f15337m2;
        shareFileTask2.f15485f = z9;
        shareFileTask2.execute(new Object[0]);
    }

    /* JADX INFO: renamed from: E */
    public final void m7467E() {
        int iIntValue;
        UndoRedoHelper undoRedoHelper = this.f15307W2;
        ArrayDeque arrayDeque = undoRedoHelper.f15566a;
        int iIntValue2 = -1;
        if (arrayDeque.isEmpty()) {
            iIntValue = -1;
        } else {
            iIntValue = ((Integer) arrayDeque.pop()).intValue();
            ((C25111) undoRedoHelper.f15568c).mo7506b(!arrayDeque.isEmpty());
        }
        if (iIntValue == 3) {
            if (this.f15291L.f15575d.isUndoable()) {
                SPenPageDocHelper sPenPageDocHelper = this.f15291L;
                if (sPenPageDocHelper.f15575d.isUndoable()) {
                    sPenPageDocHelper.f15575d.undo();
                }
                this.f15307W2.m7541a(4, 6);
                SamsungAnalyticsUtils samsungAnalyticsUtils = SamsungAnalyticsUtils.f15652a;
                SmartCaptureSamsungAnalyticsUtils.m6195a("360", "3603");
                DeviceUtils.m6349x0(this.f15316b, getString(R.string.ps_applied, getString(R.string.undo)));
            }
        } else if (!this.f15287J2) {
            this.f15304U2.getUndoState();
        }
        if (this.f15291L.f15575d.isUndoable()) {
            return;
        }
        ArrayDeque arrayDeque2 = this.f15307W2.f15566a;
        if (!arrayDeque2.isEmpty() && arrayDeque2.peek() != null) {
            iIntValue2 = ((Integer) arrayDeque2.peek()).intValue();
        }
        if (iIntValue2 == 3) {
            ArrayDeque arrayDeque3 = this.f15304U2.f15553o2;
            if (arrayDeque3 != null) {
                arrayDeque3.clear();
            }
            this.f15307W2.f15566a.clear();
            ((C25111) this.f15306V2).mo7506b(false);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m7468F() {
        CropLayerView cropLayerView;
        SpenWritingView spenWritingView = this.f15282H;
        if (spenWritingView != null) {
            spenWritingView.setOnGenericMotionListener(null);
            this.f15282H.setZoomListener(null);
            this.f15282H.setOnTouchListener(null);
        }
        if (!this.f15287J2 && (cropLayerView = this.f15304U2) != null) {
            cropLayerView.setOnHoverListener(null);
            return;
        }
        SpenWritingView spenWritingView2 = this.f15282H;
        if (spenWritingView2 != null) {
            spenWritingView2.setOnHoverListener(null);
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m7469G(String str) {
        if (str == null) {
            Log.m6504d("ScreenWriterActivity", "saveImageClipboard() savePath is null.");
            return;
        }
        CapturePluginManager capturePluginManager = CapturePluginManager.f12885a;
        Context context = this.f15316b;
        capturePluginManager.getClass();
        if (CapturePluginManager.m6222b(context, "doNotCopyImageToClipboard")) {
            Log.m6504d("ScreenWriterActivity", "Do not copy to clipboard is enabled");
        } else if (this.f15365z3) {
            Log.m6504d("ScreenWriterActivity", "No need to copy as object capture image is copied");
        } else {
            CaptureUtils.m6722g(this.f15316b, str, true);
            Log.m6504d("ScreenWriterActivity", "saveImageClipboard() savePath = ".concat(str));
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0173 A[Catch: all -> 0x0073, DONT_GENERATE, TryCatch #0 {all -> 0x0073, blocks: (B:12:0x0028, B:17:0x0051, B:20:0x0076, B:23:0x0086, B:25:0x0099, B:27:0x009f, B:29:0x00a7, B:30:0x00bf, B:33:0x00c5, B:59:0x013f, B:35:0x00d0, B:38:0x00de, B:41:0x00ff, B:42:0x0104, B:58:0x0129, B:62:0x0146, B:64:0x014c, B:65:0x0158, B:67:0x016c, B:68:0x0171, B:70:0x0173), top: B:76:0x0028 }] */
    /* JADX INFO: renamed from: H */
    public final void m7470H(boolean z9) {
        int i11;
        String str;
        if (this.f15337m2 == 2) {
            Intent intent = new Intent("com.sec.android.app.smartclipservice.EXECUTION_RESULT");
            intent.putExtra("isPreventDisplayToast", this.f15355u3 || z9);
            C0113c c0113cM332a = C0113c.m332a(this);
            synchronized (c0113cM332a.f299b) {
                try {
                    String action = intent.getAction();
                    String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(c0113cM332a.f298a.getContentResolver());
                    Uri data = intent.getData();
                    String scheme = intent.getScheme();
                    Set<String> categories = intent.getCategories();
                    boolean z11 = (intent.getFlags() & 8) != 0;
                    if (z11) {
                        android.util.Log.v("LocalBroadcastManager", "Resolving type " + strResolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
                    }
                    ArrayList arrayList = (ArrayList) c0113cM332a.f300c.get(intent.getAction());
                    if (arrayList != null) {
                        if (z11) {
                            android.util.Log.v("LocalBroadcastManager", "Action list: " + arrayList);
                        }
                        ArrayList arrayList2 = null;
                        int i12 = 0;
                        while (i12 < arrayList.size()) {
                            C0112b c0112b = (C0112b) arrayList.get(i12);
                            if (z11) {
                                android.util.Log.v("LocalBroadcastManager", "Matching against filter " + c0112b.f292a);
                            }
                            if (c0112b.f294c) {
                                if (z11) {
                                    android.util.Log.v("LocalBroadcastManager", "  Filter's target already added");
                                }
                                i11 = i12;
                            } else {
                                i11 = i12;
                                int iMatch = c0112b.f292a.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager");
                                if (iMatch >= 0) {
                                    if (z11) {
                                        android.util.Log.v("LocalBroadcastManager", "  Filter matched!  match=0x" + Integer.toHexString(iMatch));
                                    }
                                    if (arrayList2 == null) {
                                        arrayList2 = new ArrayList();
                                    }
                                    arrayList2.add(c0112b);
                                    c0112b.f294c = true;
                                } else {
                                    i11 = i11;
                                    if (z11) {
                                        if (iMatch == -4) {
                                            str = "category";
                                        } else if (iMatch == -3) {
                                            str = CommandContract.KEY_ACTION;
                                        } else if (iMatch != -2) {
                                            str = iMatch != -1 ? "unknown reason" : "type";
                                        } else {
                                            str = "data";
                                        }
                                        android.util.Log.v("LocalBroadcastManager", "  Filter did not match: " + str);
                                    }
                                }
                            }
                            i12 = i11 + 1;
                        }
                        if (arrayList2 != null) {
                            for (int i13 = 0; i13 < arrayList2.size(); i13++) {
                                ((C0112b) arrayList2.get(i13)).f294c = false;
                            }
                            c0113cM332a.f301d.add(new C0080h(2, intent, arrayList2));
                            if (!c0113cM332a.f302e.hasMessages(1)) {
                                c0113cM332a.f302e.sendEmptyMessage(1);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        setResult(-1);
    }

    /* JADX INFO: renamed from: I */
    public final void m7471I() {
        View viewFindViewById = findViewById(R.id.flash_annotate_blur_background);
        viewFindViewById.setVisibility(0);
        ViewHelper.m6759f(viewFindViewById, this.f15316b.getResources().getDimensionPixelSize(R.dimen.activity_corner_blur_radius), getColor(R.color.crop_view_handler_press_background_color), isInMultiWindowMode());
        if (this.f15276E2) {
            return;
        }
        this.f15276E2 = true;
        getWindow().setBackgroundDrawable(new ColorDrawable(getColor(R.color.screenwriter_window_opaque_background)));
        try {
            Activity.class.getMethod("convertFromTranslucent", null).invoke(this, null);
        } catch (Exception e2) {
            AbstractC6317a.m14175s(e2, "convertWindowToOpaqueForRecents: convertFromTranslucent failed: ", "ScreenWriterActivity");
        }
    }

    /* JADX INFO: renamed from: J */
    public final RectF m7472J(float f11) {
        if (this.f15282H == null || this.f15291L == null) {
            Log.m6501a("ScreenWriterActivity", "setCropViewRect, spen view or page doc is null " + this.f15282H + " " + this.f15291L);
            return new RectF();
        }
        RectF rectF = new RectF();
        PointF delta = this.f15282H.getDelta();
        if (delta != null) {
            rectF.left = delta.x;
            rectF.top = delta.y;
        }
        float f12 = rectF.left;
        SPenPageDocHelper sPenPageDocHelper = this.f15291L;
        rectF.right = (sPenPageDocHelper.f15582k * f11) + f12;
        rectF.bottom = (sPenPageDocHelper.f15581j * f11) + rectF.top;
        return rectF;
    }

    /* JADX INFO: renamed from: K */
    public final void m7473K() {
        findViewById(R.id.image_cropper_crop_view).setAlpha(1.0f);
        this.f15282H.setAlpha(1.0f);
        findViewById(R.id.spenLayout).setVisibility(0);
        this.f15282H.setVisibility(0);
        this.f15324f.m7578u();
    }

    /* JADX INFO: renamed from: L */
    public final void m7474L() {
        ToolbarController toolbarController = this.f15324f;
        if (toolbarController == null) {
            return;
        }
        toolbarController.m7582y(m7502x(this.f15337m2));
        this.f15324f.m7574q(this.f15287J2);
    }

    /* JADX INFO: renamed from: M */
    public final void m7475M() {
        BaseClipperStatus baseClipperStatus = this.f15346q3.f17734N;
        baseClipperStatus.getClass();
        if (baseClipperStatus instanceof UnsupportedClipperStatus) {
            return;
        }
        SpenWritingView spenWritingView = this.f15282H;
        if (spenWritingView != null) {
            this.f15346q3.f17763z = spenWritingView;
        }
        ObjectCaptureHandler objectCaptureHandler = this.f15346q3;
        RectF cropBoundary = this.f15304U2.getCropBoundary();
        RectF rect = this.f15304U2.getRect();
        CropLayerView cropLayerView = this.f15304U2;
        int dimensionPixelSize = (cropLayerView.getResources().getDimensionPixelSize(R.dimen.crop_handler_line_width) + cropLayerView.getResources().getDimensionPixelSize(R.dimen.crop_paint_line_width) + cropLayerView.getResources().getDimensionPixelSize(R.dimen.crop_paint_line_inner_width)) * 2;
        objectCaptureHandler.f17721A = cropBoundary;
        objectCaptureHandler.f17722B = rect;
        objectCaptureHandler.f17723C = dimensionPixelSize;
        if (!this.f15287J2) {
            this.f15346q3.m8335m(BitmapFactory.decodeFile(this.f15299Q), this.f15356v2, this.f15358w2);
            return;
        }
        if (!this.f15359w3 || this.f15350s2 == null) {
            if (this.f15350s2 == null) {
                Log.m6507g("ScreenWriterActivity", "mBitmap is null, L.Q.Gif=" + this.f15359w3);
            }
            this.f15346q3.m8335m(this.f15350s2, this.f15356v2, this.f15358w2);
            return;
        }
        Log.m6501a("ScreenWriterActivity", "gif image was scale up because it was low-quality image : width : " + this.f15356v2 + " height : " + this.f15358w2);
        this.f15346q3.m8335m(Bitmap.createScaledBitmap(this.f15350s2, this.f15356v2, this.f15358w2, true), this.f15356v2, this.f15358w2);
    }

    /* JADX INFO: renamed from: N */
    public final void m7476N(float f11, float f12) {
        this.f15282H.setDelta(new PointF(f11, f12));
    }

    /* JADX INFO: renamed from: O */
    public final void m7477O(float f11, float f12, float f13, float f14) {
        SpenWritingView spenWritingView = this.f15282H;
        Rect rect = this.f15360x2;
        spenWritingView.setMargin(f11 + rect.left, f12 + rect.top, f13 + rect.right, f14 + rect.bottom);
    }

    /* JADX INFO: renamed from: P */
    public final void m7478P(String str) {
        Toast toast = f15267P3;
        if (toast == null) {
            f15267P3 = Toast.makeText(new ContextThemeWrapper(getBaseContext(), android.R.style.Theme.DeviceDefault.DayNight), str, 0);
        } else {
            toast.setText(str);
        }
        f15267P3.show();
    }

    /* JADX INFO: renamed from: Q */
    public final String m7479Q() {
        HeroRectManager heroRectManager;
        if (this.f15304U2 == null || (heroRectManager = this.f15317b3) == null) {
            return "Do not select";
        }
        boolean zM7500v = m7500v();
        RectF rect = this.f15304U2.getRect();
        if (zM7500v && heroRectManager.f15499h) {
            return ((double) Math.abs((rect.width() / ((float) heroRectManager.f15503l.width())) - (rect.height() / ((float) heroRectManager.f15503l.height())))) <= 0.001d ? "Select" : "Select and Adjust";
        }
        return "Do not select";
    }

    /* JADX INFO: renamed from: R */
    public final String m7480R() {
        HeroRectManager heroRectManager;
        if (this.f15304U2 != null && (heroRectManager = this.f15317b3) != null) {
            boolean zM7500v = m7500v();
            RectF rect = this.f15304U2.getRect();
            if (!zM7500v) {
                heroRectManager.getClass();
            } else if (heroRectManager.f15501j != null) {
                return ((double) Math.abs((rect.width() / heroRectManager.f15501j.width()) - (rect.height() / heroRectManager.f15501j.height()))) <= 0.001d ? "Snap crop" : "Manual crop";
            }
        }
        return "None";
    }

    /* JADX INFO: renamed from: S */
    public final void m7481S() {
        int i11;
        Log.m6504d("ScreenWriterActivity", "startPreviewMode()");
        SamsungAnalyticsUtils samsungAnalyticsUtils = SamsungAnalyticsUtils.f15652a;
        SmartCaptureSamsungAnalyticsUtils.m6195a("309", "3095");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.height = (int) (this.f15282H.getZoomScale() * this.f15291L.f15581j);
        layoutParams.width = (int) (this.f15282H.getZoomScale() * this.f15291L.f15582k);
        if (this.f15282H.getDelta() != null) {
            layoutParams.setMarginStart((int) this.f15282H.getDelta().x);
            layoutParams.topMargin = (int) this.f15282H.getDelta().y;
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.gif_viewer_container);
        viewGroup.setVisibility(8);
        int i12 = 1;
        if (this.f15333k2 == null && this.f15331j2 == null) {
            viewGroup.setOnClickListener(new ViewOnClickListenerC0248f(i12, this));
            this.f15333k2 = new View(this);
            GifSupportedImageView gifSupportedImageView = new GifSupportedImageView(this, this.f15352t2);
            this.f15331j2 = gifSupportedImageView;
            viewGroup.addView(gifSupportedImageView);
            viewGroup.addView(this.f15333k2);
            i11 = 50;
        } else {
            i11 = 0;
        }
        try {
            SPenPageDocHelper sPenPageDocHelper = this.f15291L;
            Rect rect = new Rect(0, 0, sPenPageDocHelper.f15582k, sPenPageDocHelper.f15581j);
            SpenWritingView spenWritingView = this.f15282H;
            SPenPageDocHelper sPenPageDocHelper2 = this.f15291L;
            this.f15333k2.setBackground(new BitmapDrawable(getResources(), spenWritingView.captureContent(rect, sPenPageDocHelper2.f15582k, sPenPageDocHelper2.f15581j, 17)));
        } catch (OutOfMemoryError e2) {
            Log.m6502b("ScreenWriterActivity", "startPreviewMode() OutOfMemoryError occurred : " + e2);
            this.f15333k2.setVisibility(8);
        }
        this.f15333k2.setLayoutParams(layoutParams);
        this.f15331j2.setLayoutParams(layoutParams);
        this.f15331j2.postDelayed(new RunnableC0129f(i12, this, viewGroup), i11);
        this.f15331j2.setContentDescription(this.f15316b.getResources().getString(R.string.gif_preview));
        if (this.f15346q3.f17734N.mo8279i()) {
            this.f15346q3.m8332j(Boolean.TRUE);
        }
        this.f15285I2 = true;
    }

    /* JADX INFO: renamed from: T */
    public final void m7482T() {
        Log.m6504d("ScreenWriterActivity", "startWriteMode()");
        SamsungAnalyticsUtils samsungAnalyticsUtils = SamsungAnalyticsUtils.f15652a;
        SmartCaptureSamsungAnalyticsUtils.m6195a("309", "3091");
        findViewById(R.id.flash_annotate_toolbar_container).setVisibility(0);
        findViewById(R.id.gif_viewer_container).setVisibility(8);
        findViewById(R.id.toolbar_action_preview).setVisibility(0);
        this.f15285I2 = false;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0009 A[PHI: r0
      0x0009: PHI (r0v23 float) = (r0v2 float), (r0v3 float) binds: [B:3:0x0007, B:6:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x0120  */
    /* JADX WARN: Code duplicated, block: B:68:0x0125  */
    /* JADX WARN: Code duplicated, block: B:69:0x012a  */
    /* JADX WARN: Code duplicated, block: B:72:0x015f  */
    /* JADX WARN: Code duplicated, block: B:74:0x016d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0176  */
    /* JADX WARN: Code duplicated, block: B:78:0x0184  */
    /* JADX WARN: Code duplicated, block: B:81:0x0194  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: U */
    public final boolean m7483U(float f11, int i11) {
        float f12;
        float f13;
        float f14;
        float f15;
        PointF delta;
        HeroRectManager heroRectManager;
        float fHeight;
        float f16;
        float fWidth;
        float f17;
        float f18 = this.f15291L.f15586o;
        if (f11 > f18) {
            f11 = f18;
        } else {
            f18 = -f18;
            if (f11 < f18) {
                f11 = f18;
            }
        }
        float zoomScale = this.f15282H.getZoomScale();
        float f19 = this.f15291L.f15587p;
        if (Float.compare(zoomScale, f19) != 0) {
            RectF rectF = new RectF(this.f15304U2.getTempCropRect());
            RectF cropBoundary = this.f15304U2.getCropBoundary();
            SPenPageDocHelper sPenPageDocHelper = this.f15291L;
            int i12 = sPenPageDocHelper.f15584m;
            int i13 = sPenPageDocHelper.f15583l;
            PointF delta2 = this.f15282H.getDelta();
            float f21 = 0.0f;
            switch (i11) {
                case 22:
                    if (f11 >= 0.0f && cropBoundary.left < rectF.left) {
                        f12 = i12;
                        f13 = f12 - f11;
                        f14 = (f13 / f12) * zoomScale;
                        if (f14 >= f19) {
                            f19 = f14;
                        }
                        float f22 = f19 / zoomScale;
                        if (delta2 != null) {
                            f21 = delta2.x;
                            f15 = delta2.y;
                        } else {
                            f15 = 0.0f;
                        }
                        float f23 = 1.0f - f22;
                        this.f15282H.setZoomScale(f19, (((this.f15282H.getWidth() * 0.5f) - (rectF.centerX() * f23)) - (f21 * f22)) / f19, (((this.f15282H.getHeight() * 0.5f) - (rectF.centerY() * f23)) - (f15 * f22)) / f19);
                        delta = this.f15282H.getDelta();
                        if (delta != null) {
                            fWidth = rectF.width();
                            f17 = this.f15291L.f15582k * f19;
                            if (fWidth > f17) {
                                float f24 = delta.x;
                                rectF.left = f24;
                                rectF.right = f24 + f17;
                            }
                        }
                        if (delta != null) {
                            fHeight = rectF.height();
                            f16 = this.f15291L.f15581j * f19;
                            if (fHeight > f16) {
                                float f25 = delta.y;
                                rectF.top = f25;
                                rectF.bottom = f25 + f16;
                            }
                        }
                        this.f15304U2.setTempCropRect(rectF);
                        heroRectManager = this.f15317b3;
                        if (heroRectManager != null) {
                            return true;
                        }
                        heroRectManager.m7523f(rectF);
                        return true;
                    }
                    break;
                case 23:
                    if (f11 >= 0.0f && cropBoundary.top < rectF.top) {
                        f12 = i13;
                        f13 = f12 - f11;
                        f14 = (f13 / f12) * zoomScale;
                        if (f14 >= f19) {
                            f19 = f14;
                        }
                        float f26 = f19 / zoomScale;
                        if (delta2 != null) {
                            f21 = delta2.x;
                            f15 = delta2.y;
                        } else {
                            f15 = 0.0f;
                        }
                        float f27 = 1.0f - f26;
                        this.f15282H.setZoomScale(f19, (((this.f15282H.getWidth() * 0.5f) - (rectF.centerX() * f27)) - (f21 * f26)) / f19, (((this.f15282H.getHeight() * 0.5f) - (rectF.centerY() * f27)) - (f15 * f26)) / f19);
                        delta = this.f15282H.getDelta();
                        if (delta != null) {
                            fWidth = rectF.width();
                            f17 = this.f15291L.f15582k * f19;
                            if (fWidth > f17) {
                                float f28 = delta.x;
                                rectF.left = f28;
                                rectF.right = f28 + f17;
                            }
                        }
                        if (delta != null) {
                            fHeight = rectF.height();
                            f16 = this.f15291L.f15581j * f19;
                            if (fHeight > f16) {
                                float f29 = delta.y;
                                rectF.top = f29;
                                rectF.bottom = f29 + f16;
                            }
                        }
                        this.f15304U2.setTempCropRect(rectF);
                        heroRectManager = this.f15317b3;
                        if (heroRectManager != null) {
                            return true;
                        }
                        heroRectManager.m7523f(rectF);
                        return true;
                    }
                    break;
                case 24:
                    if (f11 <= 0.0f && cropBoundary.right > rectF.right) {
                        f12 = i12;
                        f13 = f11 + f12;
                        f14 = (f13 / f12) * zoomScale;
                        if (f14 >= f19) {
                            f19 = f14;
                        }
                        float f210 = f19 / zoomScale;
                        if (delta2 != null) {
                            f21 = delta2.x;
                            f15 = delta2.y;
                        } else {
                            f15 = 0.0f;
                        }
                        float f211 = 1.0f - f210;
                        this.f15282H.setZoomScale(f19, (((this.f15282H.getWidth() * 0.5f) - (rectF.centerX() * f211)) - (f21 * f210)) / f19, (((this.f15282H.getHeight() * 0.5f) - (rectF.centerY() * f211)) - (f15 * f210)) / f19);
                        delta = this.f15282H.getDelta();
                        if (delta != null) {
                            fWidth = rectF.width();
                            f17 = this.f15291L.f15582k * f19;
                            if (fWidth > f17) {
                                float f212 = delta.x;
                                rectF.left = f212;
                                rectF.right = f212 + f17;
                            }
                        }
                        if (delta != null) {
                            fHeight = rectF.height();
                            f16 = this.f15291L.f15581j * f19;
                            if (fHeight > f16) {
                                float f213 = delta.y;
                                rectF.top = f213;
                                rectF.bottom = f213 + f16;
                            }
                        }
                        this.f15304U2.setTempCropRect(rectF);
                        heroRectManager = this.f15317b3;
                        if (heroRectManager != null) {
                            return true;
                        }
                        heroRectManager.m7523f(rectF);
                        return true;
                    }
                    break;
                default:
                    if (f11 <= 0.0f && cropBoundary.bottom > rectF.bottom) {
                        f12 = i13;
                        f13 = f11 + f12;
                        f14 = (f13 / f12) * zoomScale;
                        if (f14 >= f19) {
                            f19 = f14;
                        }
                        float f214 = f19 / zoomScale;
                        if (delta2 != null) {
                            f21 = delta2.x;
                            f15 = delta2.y;
                        } else {
                            f15 = 0.0f;
                        }
                        float f215 = 1.0f - f214;
                        this.f15282H.setZoomScale(f19, (((this.f15282H.getWidth() * 0.5f) - (rectF.centerX() * f215)) - (f21 * f214)) / f19, (((this.f15282H.getHeight() * 0.5f) - (rectF.centerY() * f215)) - (f15 * f214)) / f19);
                        delta = this.f15282H.getDelta();
                        if (delta != null) {
                            fWidth = rectF.width();
                            f17 = this.f15291L.f15582k * f19;
                            if (fWidth > f17) {
                                float f216 = delta.x;
                                rectF.left = f216;
                                rectF.right = f216 + f17;
                            }
                        }
                        if (delta != null) {
                            fHeight = rectF.height();
                            f16 = this.f15291L.f15581j * f19;
                            if (fHeight > f16) {
                                float f217 = delta.y;
                                rectF.top = f217;
                                rectF.bottom = f217 + f16;
                            }
                        }
                        this.f15304U2.setTempCropRect(rectF);
                        heroRectManager = this.f15317b3;
                        if (heroRectManager != null) {
                            return true;
                        }
                        heroRectManager.m7523f(rectF);
                        return true;
                    }
                    break;
            }
        } else {
            RectF tempCropRect = this.f15304U2.getTempCropRect();
            RectF cropBoundary2 = this.f15304U2.getCropBoundary();
            PointF delta3 = this.f15282H.getDelta();
            if (delta3 != null) {
                float f31 = f11 / 2.0f;
                switch (i11) {
                    case 22:
                        if (tempCropRect.left > cropBoundary2.left) {
                            tempCropRect.right += f31;
                            cropBoundary2.right += f31;
                            m7476N(delta3.x + f31, delta3.y);
                        }
                        break;
                    case 23:
                        if (tempCropRect.top > cropBoundary2.top) {
                            tempCropRect.bottom += f31;
                            cropBoundary2.bottom += f31;
                            m7476N(delta3.x, delta3.y + f31);
                        }
                        break;
                    case 24:
                        if (tempCropRect.right < cropBoundary2.right) {
                            tempCropRect.left += f31;
                            cropBoundary2.left += f31;
                            m7476N(delta3.x + f31, delta3.y);
                        }
                        break;
                    default:
                        if (tempCropRect.bottom < cropBoundary2.bottom) {
                            tempCropRect.top += f31;
                            cropBoundary2.top += f31;
                            float f32 = delta3.x;
                            float f33 = delta3.y + f31;
                            delta3.y = f33;
                            m7476N(f32, f33);
                        }
                        break;
                }
                this.f15304U2.setTempCropRect(tempCropRect);
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003d  */
    /* JADX WARN: Code duplicated, block: B:14:0x0051  */
    /* JADX WARN: Code duplicated, block: B:16:0x0060  */
    /* JADX WARN: Code duplicated, block: B:18:0x0068  */
    /* JADX WARN: Code duplicated, block: B:26:0x0084  */
    /* JADX WARN: Code duplicated, block: B:28:0x008c  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:28:0x008c, please report this as an issue */
    @Override // com.samsung.android.app.smartcapture.baseutil.process.ProcessObserverHandler.ProcessObserverCallback
    /* JADX INFO: renamed from: a */
    public final void mo6564a(int i11, int i12) {
        boolean z9;
        KeyguardManager keyguardManager;
        boolean zIsKeyguardLocked;
        Handler handler;
        Log.m6504d("ScreenWriterActivity", "onForegroundActivitiesChanged : pid=" + i11 + " uid=" + i12);
        String strM6312f = DeviceUtils.m6312f(this.f15316b, i11);
        this.f15295M2 = strM6312f;
        boolean z11 = true;
        if (strM6312f != null) {
            if (this.f15296N2) {
                Log.m6501a("ScreenWriterActivity", "onForegroundActivitiesChanged : Screen is off now, ignore to check for finishing");
            } else {
                z9 = this.f15357v3;
            }
            if (z9) {
                return;
            }
            keyguardManager = (KeyguardManager) this.f15316b.getSystemService("keyguard");
            zIsKeyguardLocked = keyguardManager.isKeyguardLocked();
            handler = this.f15353t3;
            if (zIsKeyguardLocked) {
                Log.m6501a("ScreenWriterActivity", "Keyguard is enabled, but needs to check keyguard is occluded.");
                handler.postDelayed(new RunnableC0129f(2, this, keyguardManager), 500L);
                return;
            }
            if (this.f15314a != 2 || strM6312f.equals("com.sec.android.app.launcher") || strM6312f.equals("com.samsung.android.app.smartcapture:smartselect")) {
                z11 = false;
            } else if (new MultiWindowManagerReflection().m6589r()) {
                Log.m6501a("ScreenWriterActivity", "onForegroundActivitiesChanged: SmartSelect is in minimized freeform mode");
                z11 = false;
            }
            if (!z11) {
                Log.m6501a("ScreenWriterActivity", "Needs to check app jumping case, from = " + this.f15337m2);
                handler.postDelayed(new RunnableC0268c(this, 2), 500L);
            }
            if (strM6312f.equals("com.sec.android.app.launcher") || this.f15314a != 4) {
            }
            handler.postDelayed(new RunnableC0268c(this, 3), 500L);
            return;
        }
        Log.m6501a("ScreenWriterActivity", "onForegroundActivitiesChanged : package name is null, ignore");
        z9 = true;
        if (z9) {
            return;
        }
        keyguardManager = (KeyguardManager) this.f15316b.getSystemService("keyguard");
        zIsKeyguardLocked = keyguardManager.isKeyguardLocked();
        handler = this.f15353t3;
        if (zIsKeyguardLocked) {
            Log.m6501a("ScreenWriterActivity", "Keyguard is enabled, but needs to check keyguard is occluded.");
            handler.postDelayed(new RunnableC0129f(2, this, keyguardManager), 500L);
            return;
        }
        if (this.f15314a != 2) {
            z11 = false;
        } else if (new MultiWindowManagerReflection().m6589r()) {
            Log.m6501a("ScreenWriterActivity", "onForegroundActivitiesChanged: SmartSelect is in minimized freeform mode");
            z11 = false;
        }
        if (!z11) {
            if (strM6312f.equals("com.sec.android.app.launcher")) {
            }
        } else {
            Log.m6501a("ScreenWriterActivity", "Needs to check app jumping case, from = " + this.f15337m2);
            handler.postDelayed(new RunnableC0268c(this, 2), 500L);
        }
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.user.UserSwitchObserver.UserSwitchObserverCallback
    /* JADX INFO: renamed from: b */
    public final void mo6713b(int i11) {
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "onForegroundProfileSwitch : newProfileId= ", " mFocusedUserId= ");
        sbM19444j.append(this.f15361x3);
        Log.m6504d("ScreenWriterActivity", sbM19444j.toString());
        int i12 = this.f15361x3;
        HashMap map = DeviceUtils.f12964a;
        if (i12 < 150 || i12 > 160 || i11 == i12) {
            return;
        }
        Log.m6504d("ScreenWriterActivity", "ScreenWrite is finished because of exit from secure folder");
        m7488j(false);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 6) {
            int rawX = (int) motionEvent.getRawX();
            Point point = this.f15288J3;
            point.x = rawX;
            point.y = (int) motionEvent.getRawY();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: f */
    public final void m7484f(String str) {
        if (DeviceUtils.m6304b(this.f15316b)) {
            if (!str.isEmpty()) {
                Log.m6501a("ScreenWriterActivity", str);
            }
            m7488j(false);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m7485g() {
        this.f15270B2++;
        this.f15268A2 = 0;
        RevealImageView revealImageView = this.f15315a3;
        if (revealImageView != null) {
            RunnableC0269d runnableC0269d = this.f15272C2;
            if (runnableC0269d != null) {
                revealImageView.removeCallbacks(runnableC0269d);
            }
            RevealImageView revealImageView2 = this.f15315a3;
            ValueAnimator valueAnimator = revealImageView2.f13488d;
            if (valueAnimator != null) {
                revealImageView2.f13489e = true;
                valueAnimator.cancel();
                revealImageView2.f13488d = null;
            }
            this.f15315a3.animate().cancel();
        }
        this.f15272C2 = null;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m7486h() {
        SpenWritingView spenWritingView = this.f15282H;
        if (spenWritingView != null && spenWritingView.getToolTypeAction(2) == 9) {
            this.f15324f.m7582y(m7502x(this.f15337m2));
        }
        View viewFindViewById = findViewById(R.id.progress_dialog);
        if (viewFindViewById == null || viewFindViewById.getVisibility() != 0) {
            return false;
        }
        Log.m6501a("ScreenWriterActivity", "progressBar is visible, so do not execute btn event");
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final Rect m7487i() {
        PointF delta = this.f15282H.getDelta();
        float zoomScale = this.f15282H.getZoomScale();
        return new Rect(Math.round(delta.x), Math.round(delta.y), Math.round((this.f15291L.f15582k * zoomScale) + delta.x), Math.round((this.f15291L.f15581j * zoomScale) + delta.y));
    }

    /* JADX INFO: renamed from: j */
    public final void m7488j(boolean z9) {
        ArrayList arrayList;
        SaveFileTask saveFileTask = this.f15320d;
        if ((saveFileTask == null || !saveFileTask.m7517a()) && !this.f15277E3) {
            if (!this.f15298P2) {
                boolean z11 = this.f15292L2 && "com.samsung.android.app.smartcapture:aiselect".equals(this.f15295M2);
                Context context = getBaseContext();
                int i11 = this.f15337m2;
                String str = this.f15352t2;
                boolean zM7501w = m7501w();
                boolean z12 = z9 || z11;
                ScreenWriterUtils screenWriterUtils = ScreenWriterUtils.f15653a;
                AbstractC6405j.m14278f(context, "context");
                ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, android.R.style.Theme.DeviceDefault.DayNight);
                if (i11 == 1) {
                    ScreenWriterUtils.f15653a.getClass();
                    if (!ScreenWriterUtils.m7588c(i11, str)) {
                        Toast.makeText(contextThemeWrapper, context.getResources().getString(R.string.discard_screenshot_screen_write), 0).show();
                    } else if (zM7501w) {
                        Toast.makeText(contextThemeWrapper, context.getResources().getString(R.string.discard_screenshot), 0).show();
                    }
                } else if (i11 == 3) {
                    Toast.makeText(contextThemeWrapper, context.getResources().getString(R.string.discard_screenshot_screen_write), 0).show();
                } else if (i11 == 4 && !z12) {
                    Toast.makeText(contextThemeWrapper, context.getResources().getString(Rune.f13062g0 ? R.string.ai_select_closed : R.string.smart_select_closed), 0).show();
                }
                if (this.f15337m2 == 1) {
                    m7469G(this.f15352t2);
                }
                this.f15298P2 = true;
            }
            int i12 = this.f15337m2;
            ScreenWriterUtils screenWriterUtils2 = ScreenWriterUtils.f15653a;
            if (i12 == 1 && (arrayList = this.f15308X) != null) {
                arrayList.remove(this.f15352t2);
            }
            if (this.f15282H != null) {
                CropLayerView cropLayerView = this.f15304U2;
                if (cropLayerView != null) {
                    ArrayDeque arrayDeque = cropLayerView.f15553o2;
                    if (arrayDeque != null) {
                        arrayDeque.clear();
                    }
                    ArrayDeque arrayDeque2 = cropLayerView.f15554p2;
                    if (arrayDeque2 != null) {
                        arrayDeque2.clear();
                    }
                }
                this.f15307W2.m7542b();
            }
            Log.m6501a("ScreenWriterActivity", "finish activity");
            m7470H(false);
            m7491m(true, null);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m7489k() {
        View viewFindViewById = findViewById(R.id.progress_dialog);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m7490l(boolean z9) {
        boolean z11;
        ClipInfo clipInfo;
        Bitmap bitmapM7545c;
        CropLayerView cropLayerView;
        Log.m6504d("ScreenWriterActivity", "enter to doSave()");
        SaveFileTask saveFileTask = this.f15320d;
        if (saveFileTask != null && saveFileTask.m7517a()) {
            Log.m6504d("ScreenWriterActivity", "doSave() mStrokeMgrATask is not null");
            return;
        }
        Resources resources = this.f15316b.getResources();
        String str = this.f15299Q;
        ScreenWriterUtils screenWriterUtils = ScreenWriterUtils.f15653a;
        long length = str != null ? new File(str).length() : 1048576L;
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().toString());
        if (statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong() <= length) {
            m7478P(resources.getString(R.string.device_storage_is_full));
            return;
        }
        SPenPageDocHelper sPenPageDocHelper = this.f15291L;
        sPenPageDocHelper.getClass();
        Log.m6501a("SPenPageDocHelper", "blockTouchInput()");
        sPenPageDocHelper.f15573b.setToolTypeAction(2, 0);
        int i11 = 1;
        sPenPageDocHelper.f15573b.setToolTypeAction(1, 0);
        sPenPageDocHelper.f15573b.setToolTypeAction(3, 0);
        View viewFindViewById = findViewById(R.id.progress_dialog);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        boolean z12 = m7501w() || m7500v();
        if (z9) {
            bitmapM7545c = BitmapFactory.decodeFile(this.f15352t2);
            clipInfo = null;
            z11 = false;
        } else if (this.f15287J2 || (cropLayerView = this.f15304U2) == null) {
            z11 = z12;
            clipInfo = null;
            bitmapM7545c = this.f15291L.m7545c(true);
        } else {
            ValueAnimator valueAnimator = cropLayerView.f15535J2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            Bitmap bitmapM7544b = this.f15291L.m7544b(this.f15304U2.getRect(), this.f15304U2.getCropBoundary());
            z11 = z12;
            bitmapM7545c = bitmapM7544b;
            clipInfo = new ClipInfo(this.f15356v2, this.f15358w2, bitmapM7544b.getWidth(), bitmapM7544b.getHeight(), this.f15291L.m7549g(this.f15304U2.getRect(), this.f15304U2.getCropBoundary()));
        }
        if (bitmapM7545c != null) {
            Log.m6504d("ScreenWriterActivity", "doSave colorSpace:: " + bitmapM7545c.getColorSpace().getName());
        }
        Context context = this.f15316b;
        int i12 = this.f15337m2;
        String str2 = this.f15352t2;
        String str3 = Environment.DIRECTORY_DCIM;
        SaveFileTask saveFileTask2 = new SaveFileTask(context, bitmapM7545c, i12, str2, this.f15312Z, this.f15280G2, clipInfo, z11);
        this.f15320d = saveFileTask2;
        saveFileTask2.f15471k = new C0254l(i11, this);
        saveFileTask2.execute(new Void[0]);
        if (this.f15363y3) {
            m7478P(this.f15287J2 ? resources.getString(R.string.gif_saved) : resources.getString(R.string.save_in_gallery_noti_ticker));
        }
        Context context2 = this.f15316b;
        DeviceUtils.m6349x0(context2, context2.getString(R.string.screenshot_saved_announcement));
    }

    /* JADX INFO: renamed from: m */
    public final void m7491m(boolean z9, RunnableC0268c runnableC0268c) {
        if (this.f15277E3) {
            return;
        }
        this.f15277E3 = true;
        View viewFindViewById = findViewById(R.id.container);
        if (viewFindViewById == null) {
            z9 = false;
        }
        new Handler().postDelayed(new RunnableC0266a(this, z9, viewFindViewById, runnableC0268c, 0), 100L);
    }

    /* JADX INFO: renamed from: n */
    public final void m7492n(int i11) {
        if (i11 != this.f15270B2) {
            return;
        }
        this.f15268A2 = 3;
        CropLayerView cropLayerView = this.f15304U2;
        if (cropLayerView != null) {
            cropLayerView.animate().alpha(1.0f).setDuration(400L).start();
        }
        SpenWritingView spenWritingView = this.f15282H;
        if (spenWritingView != null) {
            spenWritingView.setAlpha(0.0f);
            this.f15282H.setVisibility(0);
            this.f15282H.animate().alpha(1.0f).setDuration(10L).withEndAction(new RunnableC0268c(this, 16)).start();
            this.f15324f.m7578u();
            this.f15324f.f15625n2.animate().alpha(1.0f).setDuration(SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular).start();
        }
        findViewById(R.id.spenLayout).setVisibility(0);
        this.f15315a3.animate().alpha(0.0f).setDuration(400L).withEndAction(new RunnableC0269d(this, i11, 2)).start();
        m7494p(0);
    }

    /* JADX INFO: renamed from: o */
    public final float m7493o() {
        SpenWritingView spenWritingView = this.f15282H;
        if (spenWritingView != null) {
            return spenWritingView.getZoomScale();
        }
        Log.m6501a("ScreenWriterActivity", "getImageZoomRatio, SpenView is null or not created");
        return 0.0f;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onAttachedToWindow() {
        int i11;
        super.onAttachedToWindow();
        if (this.f15362y2 && (i11 = this.f15337m2) != 3 && i11 != 4) {
            RevealImageView revealImageView = this.f15315a3;
            if (revealImageView != null && revealImageView.getImageBitmap() != null) {
                this.f15315a3.post(new RunnableC0268c(this, 14));
            }
            this.f15362y2 = false;
        }
        try {
            SemTspStateManager.setSensitivePalmRecognitionEnabled(getWindow().getDecorView(), true);
        } catch (SecurityException e2) {
            Log.m6502b("ScreenWriterActivity", e2.toString());
        }
        getWindow().setColorMode(1);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        HeroRectManager heroRectManager;
        int i11;
        super.onConfigurationChanged(configuration);
        this.f15318c = DeviceUtils.m6321j0(this.f15316b);
        if (isFinishing()) {
            return;
        }
        SaveFileTask saveFileTask = this.f15320d;
        if (saveFileTask == null || !saveFileTask.m7517a()) {
            Rect rectM6320j = DeviceUtils.m6320j(this.f15316b);
            this.f15310Y = rectM6320j;
            this.f15327h2 = rectM6320j.width();
            this.f15329i2 = this.f15310Y.height();
            int i12 = this.f15356v2;
            if (i12 > 0 && (i11 = this.f15358w2) > 0) {
                this.f15329i2 = i11;
                this.f15327h2 = i12;
            }
            if (this.f15342o3 != configuration.screenWidthDp) {
                getWindow().getDecorView().setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC251614());
                this.f15342o3 = configuration.screenWidthDp;
            }
            SPenPageDocHelper sPenPageDocHelper = this.f15291L;
            if (sPenPageDocHelper != null) {
                Resources resources = sPenPageDocHelper.f15572a.getResources();
                sPenPageDocHelper.f15585n = resources.getDimensionPixelSize(R.dimen.flash_annotate_edit_toolbar_margin_vertical);
                sPenPageDocHelper.f15586o = resources.getDimensionPixelSize(R.dimen.flash_annotate_edit_toolbar_margin_horizontal);
            }
            CropLayerView cropLayerView = this.f15304U2;
            if (cropLayerView != null) {
                ScreenWriterActivity screenWriterActivity = cropLayerView.f15556r2;
                screenWriterActivity.getClass();
                SPenPageDocHelper sPenPageDocHelper2 = screenWriterActivity.f15291L;
                cropLayerView.f15558s2 = new Point(sPenPageDocHelper2.f15586o, sPenPageDocHelper2.f15585n);
            }
            m7474L();
            m7468F();
            m7498t();
            m7475M();
            ToolbarController toolbarController = this.f15324f;
            SpenWritingView spenWritingView = this.f15282H;
            if (toolbarController.f15637y2 != null && toolbarController.f15619h2) {
                toolbarController.m7562c();
                toolbarController.m7581x();
            }
            if (toolbarController.f15636x2 == null) {
                Log.m6507g("ToolbarController", "mDrawSettingView is null");
            } else if (toolbarController.f15603B2 != configuration.isNightModeActive()) {
                toolbarController.f15603B2 = configuration.isNightModeActive();
                toolbarController.m7559D(spenWritingView);
            } else {
                toolbarController.f15636x2.m7602l(configuration.orientation);
            }
            ToolbarController toolbarController2 = this.f15324f;
            int i13 = 0;
            toolbarController2.f15622k2.post(new RunnableC4755d(toolbarController2, 0));
            if (this.f15282H != null) {
                CropLayerView cropLayerView2 = this.f15304U2;
                ArrayDeque arrayDeque = cropLayerView2.f15553o2;
                if (arrayDeque != null) {
                    arrayDeque.clear();
                }
                ArrayDeque arrayDeque2 = cropLayerView2.f15554p2;
                if (arrayDeque2 != null) {
                    arrayDeque2.clear();
                }
                this.f15307W2.m7542b();
                this.f15346q3.m8332j(Boolean.FALSE);
            } else {
                Log.m6502b("ScreenWriterActivity", "onConfigurationChanged : SpenView is null");
            }
            if (this.f15325f3 != null || (heroRectManager = this.f15317b3) == null) {
                return;
            }
            heroRectManager.f15510s.setVisibility(8);
            new Handler().postDelayed(new RunnableC4002a(heroRectManager, i13), 100L);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.m6504d("ScreenWriterActivity", "onCreate");
        setRequestedOrientation(DeviceUtils.m6316h(this));
        if (bundle != null) {
            this.f15323e3 = bundle.getParcelableArrayList("keyMultiWindowBound", Rect.class);
        } else {
            this.f15323e3 = new ArrayList();
        }
        this.f15314a = 0;
        this.f15355u3 = false;
        m7497s(getIntent());
        this.f15318c = DeviceUtils.m6321j0(this.f15316b);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        intentFilter.addAction("com.samsung.android.action.START_DOCK_OR_HOME");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        if (DeviceUtils.m6341t0()) {
            intentFilter.addAction("android.intent.action.USER_PRESENT");
        }
        BroadcastReceiver broadcastReceiver = this.f15293L3;
        int i11 = 4;
        registerReceiver(broadcastReceiver, intentFilter, 4);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("com.samsung.systemui.statusbar.COLLAPSED");
        intentFilter2.addAction("com.android.systemui.screenshot.scroll.action.LONG_SCREENSHOT_IMAGE_FILE_READY");
        registerReceiver(broadcastReceiver, intentFilter2, 2);
        Log.m6501a("ProcessUtils", "registerProcessMonitor");
        Object objM6563m = ProcessObserverHandler.m6563m(this);
        try {
            ReflectionUtils.m6593b(ReflectionUtils.m6593b(null, "android.app.ActivityManagerNative", "getDefault", new Object[0]), null, "registerProcessObserver", objM6563m);
        } catch (Exception e2) {
            AbstractC6317a.m14175s(e2, "registerProcessMonitor : failed to invoke registerProcessObserver() method : ", "ProcessUtils");
        }
        this.f15303T2 = objM6563m;
        ContentResolver contentResolver = getContentResolver();
        Uri uriFor = Settings.System.getUriFor("show_button_background");
        ContentObserver contentObserver = this.f15284H3;
        contentResolver.registerContentObserver(uriFor, false, contentObserver);
        getContentResolver().registerContentObserver(Settings.System.getUriFor("any_screen_running"), false, contentObserver);
        SemDesktopModeManager semDesktopModeManager = (SemDesktopModeManager) getSystemService("desktopmode");
        if (semDesktopModeManager != null) {
            semDesktopModeManager.registerListener(this.f15271B3);
        }
        Object objM6712m = UserSwitchObserver.m6712m(this);
        this.f15338m3 = objM6712m;
        UserSwitchUtils.m6714a(objM6712m);
        int i12 = 1;
        if (!Environment.isExternalStorageManager()) {
            getWindow().getDecorView().setVisibility(4);
            AlertDialog alertDialog = this.f15351s3;
            if (alertDialog == null || !alertDialog.isShowing()) {
                ScrollView scrollView = (ScrollView) View.inflate(getApplicationContext(), R.layout.special_access_permission_popup, null);
                AlertDialog.Builder builder = new AlertDialog.Builder(getApplicationContext(), R.style.DialogAlertTheme);
                builder.setView(R.layout.permission_popup);
                ((TextView) scrollView.findViewById(R.id.description)).setText(Html.fromHtml(getApplicationContext().getString(R.string.special_access_permission_popup_body, "<B>" + getApplicationContext().getString(getApplicationContext().getApplicationInfo().labelRes) + "</B>")));
                ((TextView) scrollView.findViewById(R.id.permission_name)).setText(R.string.all_files_access_permission);
                builder.setView(scrollView);
                builder.setPositiveButton(R.string.settings, new DialogInterfaceOnClickListenerC0271f(this, i12));
                AlertDialog alertDialogCreate = builder.create();
                this.f15351s3 = alertDialogCreate;
                alertDialogCreate.getWindow().setType(2008);
                this.f15351s3.show();
                this.f15351s3.setOnDismissListener(new DialogInterfaceOnDismissListenerC0250h(i12, this));
            }
        }
        if (!DexUtils.m6355d(this.f15316b) && !DexUtils.m6356e(this.f15316b)) {
            Log.m6501a("ScreenWriterActivity", "setWindowAttribute, desktop mode disabled");
            Window window = getWindow();
            window.addFlags(67108864);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (this.f15337m2 == 2) {
                new C3899n1(getWindow(), new C5374f(getWindow().getDecorView())).f20465a.hide(1 & (-9));
            } else if (!this.f15362y2) {
                m7494p(getResources().getInteger(R.integer.reveal_anim_duration));
            }
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
        }
        Log.m6501a("ScreenWriterActivity", "doCreate()");
        if (this.f15345q2) {
            setContentView(R.layout.flash_annotate_main);
            View viewFindViewById = findViewById(R.id.progress_dialog);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
            new Handler().postDelayed(new RunnableC0268c(this, i11), 3000L);
        } else {
            m7496r(getIntent(), true);
        }
        this.f15342o3 = this.f15316b.getResources().getConfiguration().screenWidthDp;
        this.f15361x3 = DeviceUtils.m6330o(this.f15316b);
        getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.f15269A3);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        DisplayManager displayManager;
        Log.m6504d("ScreenWriterActivity", "onDestroy()");
        this.f15314a = 5;
        f15265N3 = null;
        DexUtils.f12965a = null;
        m7485g();
        try {
            unregisterReceiver(this.f15293L3);
        } catch (IllegalArgumentException e2) {
            Log.m6502b("ScreenWriterActivity", e2.toString());
        }
        if ((DeviceUtils.m6341t0() || DeviceUtils.m6343u0()) && (displayManager = this.f15334k3) != null) {
            try {
                displayManager.unregisterDisplayListener(this.f15336l3);
            } catch (IllegalArgumentException e11) {
                Log.m6502b("ScreenWriterActivity", e11.toString());
            }
        }
        Object obj = this.f15303T2;
        Log.m6501a("ProcessUtils", "unregisterProcessMonitor");
        if (obj != null) {
            int i11 = ProcessObserverHandler.f13323i;
            Object invocationHandler = Proxy.isProxyClass(obj.getClass()) ? Proxy.getInvocationHandler(obj) : obj;
            if (invocationHandler instanceof ProcessObserverHandler) {
                ProcessObserverHandler processObserverHandler = (ProcessObserverHandler) invocationHandler;
                synchronized (processObserverHandler) {
                    processObserverHandler.f13324g = null;
                    processObserverHandler.f13325h.removeCallbacksAndMessages(null);
                }
            }
            try {
                ReflectionUtils.m6593b(ReflectionUtils.m6593b(null, "android.app.ActivityManagerNative", "getDefault", new Object[0]), null, "unregisterProcessObserver", obj);
            } catch (Exception e12) {
                AbstractC6317a.m14175s(e12, "unregisterProcessMonitor : failed to invoke unregisterProcessObserver() method : ", "ProcessUtils");
            }
        }
        getContentResolver().unregisterContentObserver(this.f15284H3);
        SemDesktopModeManager semDesktopModeManager = (SemDesktopModeManager) getSystemService("desktopmode");
        if (semDesktopModeManager != null) {
            semDesktopModeManager.unregisterListener(this.f15271B3);
        }
        UserSwitchUtils.m6715b(this.f15338m3);
        LoadFileTask loadFileTask = this.f15354u2;
        if (loadFileTask != null && loadFileTask.m7516a()) {
            this.f15354u2.cancel(true);
        }
        if (this.f15282H != null) {
            m7468F();
            SPenPageDocHelper sPenPageDocHelper = this.f15291L;
            sPenPageDocHelper.m7543a();
            sPenPageDocHelper.f15573b = null;
            this.f15282H.close();
            this.f15282H = null;
        }
        this.f15283H2 = false;
        Bitmap bitmap = this.f15350s2;
        if (bitmap != null) {
            bitmap.recycle();
            this.f15350s2 = null;
        }
        Bitmap bitmap2 = this.f15305V1;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.f15305V1 = null;
        }
        m7489k();
        ObjectCaptureHandler objectCaptureHandler = this.f15346q3;
        if (objectCaptureHandler != null) {
            objectCaptureHandler.m8331i();
            ExecutorService executorService = objectCaptureHandler.f17761x;
            if (executorService != null) {
                executorService.shutdown();
            }
            ObjectCaptureDrawHelperWrapper objectCaptureDrawHelperWrapper = objectCaptureHandler.f17749l;
            if (objectCaptureDrawHelperWrapper != null) {
                objectCaptureDrawHelperWrapper.f17623a.clearObjectCapture();
            }
            Bitmap bitmap3 = objectCaptureHandler.f17753p;
            if (bitmap3 != null) {
                bitmap3.recycle();
                objectCaptureHandler.f17753p = null;
            }
            Bitmap bitmap4 = objectCaptureHandler.f17754q;
            if (bitmap4 != null) {
                bitmap4.recycle();
                objectCaptureHandler.f17754q = null;
            }
            objectCaptureHandler.f17755r = null;
        }
        f15267P3 = null;
        super.onDestroy();
    }

    @Override // android.view.View.OnGenericMotionListener
    public final boolean onGenericMotion(View view, MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8 && this.f15282H != null) {
            this.f15309X2 = false;
            float axisValue = motionEvent.getAxisValue(9) * 0.01f;
            float zoomScale = this.f15282H.getZoomScale();
            this.f15282H.setZoomScale(zoomScale + axisValue, motionEvent.getX(), motionEvent.getY());
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i11, KeyEvent keyEvent) {
        if (i11 != 111) {
            return super.onKeyUp(i11, keyEvent);
        }
        ((C25194) this.f15269A3).onBackInvoked();
        return true;
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        String str;
        this.f15314a = 7;
        super.onNewIntent(intent);
        setIntent(intent);
        Intent intent2 = new Intent(intent);
        String stringExtra = intent2.getStringExtra("savepath");
        Log.m6501a("ScreenWriterActivity", "doNewIntent(): mOriginFIlePath = " + this.f15352t2 + ", newFilePath = " + stringExtra);
        if (stringExtra == null || (str = this.f15352t2) == null || str.equals(stringExtra)) {
            return;
        }
        m7497s(intent2);
        if (this.f15285I2) {
            m7482T();
        }
        LoadFileTask loadFileTask = this.f15354u2;
        if (loadFileTask != null && loadFileTask.m7516a()) {
            this.f15354u2.cancel(true);
        }
        m7496r(intent2, false);
    }

    @Override // android.app.Activity
    public final void onPause() {
        Log.m6501a("ScreenWriterActivity", "onPause()");
        this.f15314a = 3;
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        this.f15314a = 6;
    }

    @Override // android.app.Activity
    public final void onResume() {
        SpenWritingView spenWritingView;
        Log.m6504d("ScreenWriterActivity", "onResume()");
        super.onResume();
        if (this.f15362y2 && (spenWritingView = this.f15282H) != null) {
            spenWritingView.post(new RunnableC2525a(0, this));
        }
        SPenPageDocHelper sPenPageDocHelper = this.f15291L;
        if (sPenPageDocHelper != null && this.f15278F2) {
            sPenPageDocHelper.m7548f();
        }
        this.f15278F2 = false;
        this.f15314a = 2;
        this.f15292L2 = false;
        this.f15296N2 = false;
        this.f15357v3 = false;
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putParcelableArrayList("keyMultiWindowBound", this.f15323e3);
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        this.f15314a = 1;
    }

    @Override // android.app.Activity
    public final void onStop() {
        Log.m6501a("ScreenWriterActivity", "onStop()");
        this.f15314a = 4;
        super.onStop();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i11) {
        SpenWritingView spenWritingView;
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "onTrimMemory:mActivityState = ", ":");
        sbM19444j.append(this.f15314a);
        Log.m6504d("ScreenWriterActivity", sbM19444j.toString());
        if (this.f15314a == 2 || (spenWritingView = this.f15282H) == null || i11 == 20) {
            return;
        }
        spenWritingView.onTrimMemory(i11);
        this.f15278F2 = true;
    }

    /* JADX INFO: renamed from: p */
    public final void m7494p(int i11) {
        Window window = getWindow();
        if (isInMultiWindowMode()) {
            return;
        }
        window.getDecorView().postDelayed(new RunnableC0272g(0, window), i11);
    }

    /* JADX INFO: renamed from: q */
    public final void m7495q() {
        this.f15304U2 = (CropLayerView) findViewById(R.id.image_cropper_crop_view);
        ToolbarController toolbarController = this.f15324f;
        int iM6681b = 0;
        toolbarController.f15622k2.post(new RunnableC4755d(toolbarController, 0));
        CropLayerView cropLayerView = this.f15304U2;
        UndoRedoHelper undoRedoHelper = this.f15307W2;
        this.f15291L.getClass();
        boolean z9 = this.f15287J2;
        cropLayerView.f15556r2 = this;
        cropLayerView.f15549k2 = 3.0f;
        cropLayerView.f15555q2 = undoRedoHelper;
        cropLayerView.f15563x2 = this.f15290K3;
        Resources resources = cropLayerView.getContext().getResources();
        Drawable[] drawableArr = new Drawable[4];
        cropLayerView.f15541b = drawableArr;
        drawableArr[0] = resources.getDrawable(R.drawable.top_left, null);
        cropLayerView.f15541b[1] = resources.getDrawable(R.drawable.top_right, null);
        cropLayerView.f15541b[2] = resources.getDrawable(R.drawable.bottom_left, null);
        cropLayerView.f15541b[3] = resources.getDrawable(R.drawable.bottom_right, null);
        cropLayerView.f15545f = cropLayerView.f15541b[0].getIntrinsicWidth();
        int intrinsicHeight = cropLayerView.f15541b[0].getIntrinsicHeight();
        cropLayerView.f15557s = intrinsicHeight;
        cropLayerView.f15543d = cropLayerView.f15545f;
        cropLayerView.f15544e = intrinsicHeight;
        Drawable[] drawableArr2 = new Drawable[4];
        cropLayerView.f15542c = drawableArr2;
        drawableArr2[0] = resources.getDrawable(R.drawable.top_left_pressed, null);
        cropLayerView.f15542c[1] = resources.getDrawable(R.drawable.top_right_pressed, null);
        cropLayerView.f15542c[2] = resources.getDrawable(R.drawable.bottom_left_pressed, null);
        cropLayerView.f15542c[3] = resources.getDrawable(R.drawable.bottom_right_pressed, null);
        cropLayerView.f15548j2 = cropLayerView.getResources().getDimensionPixelSize(R.dimen.crop_paint_line_width);
        cropLayerView.f15547i2 = cropLayerView.getResources().getColor(R.color.crop_corner_line_color, null);
        cropLayerView.f15546h2 = cropLayerView.getResources().getColor(R.color.crop_corner_line_color_selected, null);
        Paint paint = new Paint();
        cropLayerView.f15532H = paint;
        paint.setColor(cropLayerView.f15547i2);
        cropLayerView.f15532H.setStrokeWidth(cropLayerView.f15548j2);
        cropLayerView.f15532H.setAntiAlias(true);
        Paint paint2 = cropLayerView.f15532H;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        cropLayerView.f15536L = paint3;
        paint3.setColor(cropLayerView.getResources().getColor(R.color.crop_corner_inner_stroke_color, null));
        cropLayerView.f15536L.setStrokeWidth(cropLayerView.getResources().getDimensionPixelSize(R.dimen.crop_paint_line_inner_width));
        cropLayerView.f15536L.setAntiAlias(true);
        cropLayerView.f15536L.setStyle(style);
        cropLayerView.f15540a = new RectF();
        cropLayerView.f15551m2 = cropLayerView.getResources().getDimension(R.dimen.crop_minimum_size);
        cropLayerView.f15552n2 = new RectF();
        cropLayerView.f15559t2 = new RectF();
        cropLayerView.f15553o2 = new ArrayDeque();
        cropLayerView.f15554p2 = new ArrayDeque();
        cropLayerView.f15553o2.clear();
        cropLayerView.f15554p2.clear();
        ScreenWriterActivity screenWriterActivity = cropLayerView.f15556r2;
        screenWriterActivity.getClass();
        SPenPageDocHelper sPenPageDocHelper = screenWriterActivity.f15291L;
        cropLayerView.f15558s2 = new Point(sPenPageDocHelper.f15586o, sPenPageDocHelper.f15585n);
        cropLayerView.f15564y2 = new RectF();
        cropLayerView.f15531G2 = z9;
        this.f15304U2.setNavigationBarLocation(this.f15319c3);
        CropLayerView cropLayerView2 = this.f15304U2;
        GlobalScreenshotParams globalScreenshotParams = this.f15302S2;
        cropLayerView2.setScreenshotRotation(globalScreenshotParams != null ? globalScreenshotParams.m6683d() : this.f15321d3);
        CropLayerView cropLayerView3 = this.f15304U2;
        GlobalScreenshotParams globalScreenshotParams2 = this.f15302S2;
        cropLayerView3.setStatusBarHeight((globalScreenshotParams2 == null || !globalScreenshotParams2.m6687h() || this.f15289K2) ? 0 : this.f15302S2.m6684e());
        CropLayerView cropLayerView4 = this.f15304U2;
        GlobalScreenshotParams globalScreenshotParams3 = this.f15302S2;
        cropLayerView4.setNavigationBarHeight((globalScreenshotParams3 == null || !globalScreenshotParams3.m6686g() || this.f15289K2) ? 0 : this.f15302S2.m6682c());
        CropLayerView cropLayerView5 = this.f15304U2;
        GlobalScreenshotParams globalScreenshotParams4 = this.f15302S2;
        if (globalScreenshotParams4 != null && !this.f15289K2) {
            iM6681b = globalScreenshotParams4.m6681b();
        }
        cropLayerView5.setLetterBoxWidth(iM6681b);
        this.f15304U2.post(new RunnableC0268c(this, 13));
    }

    /* JADX WARN: Code duplicated, block: B:155:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:157:0x0507  */
    /* JADX WARN: Code duplicated, block: B:158:0x050c  */
    /* JADX WARN: Code duplicated, block: B:161:0x051f  */
    /* JADX WARN: Code duplicated, block: B:163:0x0522 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x0524  */
    /* JADX WARN: Code duplicated, block: B:167:0x052b  */
    /* JADX WARN: Code duplicated, block: B:168:0x052e  */
    /* JADX WARN: Code duplicated, block: B:169:0x0533  */
    /* JADX WARN: Code duplicated, block: B:176:0x054e  */
    /* JADX WARN: Code duplicated, block: B:179:0x056a  */
    /* JADX WARN: Code duplicated, block: B:180:0x056c  */
    /* JADX WARN: Code duplicated, block: B:183:0x0576  */
    /* JADX WARN: Code duplicated, block: B:184:0x0578  */
    /* JADX WARN: Code duplicated, block: B:187:0x0590  */
    /* JADX WARN: Code duplicated, block: B:189:0x0596  */
    /* JADX WARN: Code duplicated, block: B:195:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:200:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:202:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:204:0x05ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:205:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:209:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:211:0x0603  */
    /* JADX WARN: Code duplicated, block: B:213:0x0612  */
    /* JADX WARN: Code duplicated, block: B:214:0x0614  */
    /* JADX WARN: Code duplicated, block: B:217:0x061c  */
    /* JADX WARN: Code duplicated, block: B:219:0x0629  */
    /* JADX WARN: Code duplicated, block: B:221:0x062e  */
    /* JADX WARN: Code duplicated, block: B:223:0x0632  */
    /* JADX WARN: Code duplicated, block: B:249:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:250:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:252:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:253:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:256:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:257:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:260:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:262:0x06be  */
    /* JADX WARN: Code duplicated, block: B:268:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:286:0x075d  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: r */
    public final void m7496r(Intent intent, boolean z9) {
        boolean z11;
        boolean z12;
        boolean z13;
        List<ActivityManager.RunningTaskInfo> listM6587o;
        boolean z14;
        Bitmap bitmapDecodeFile;
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int iM6748a;
        boolean zM6343u0;
        int iM6735a;
        int iM6736b;
        int i11;
        int i12;
        int i13;
        int i14;
        Rect rect;
        int i15;
        int i16;
        float width;
        float height;
        float fMin;
        int i17;
        int i18;
        int i19;
        Insets insetsM6284I;
        int i21;
        int i22;
        int i23;
        int i24;
        boolean z15;
        int height2;
        int i25;
        int width2;
        int height3;
        int i26;
        Log.m6504d("ScreenWriterActivity", "initialize()");
        f15264M3 = false;
        this.f15277E3 = false;
        this.f15280G2 = false;
        this.f15364z2 = false;
        m7485g();
        this.f15309X2 = true;
        if (z9) {
            this.f15307W2 = new UndoRedoHelper(this.f15306V2);
        } else {
            this.f15307W2.m7542b();
            ToolbarController toolbarController = this.f15324f;
            toolbarController.f15625n2.post(new RunnableC4755d(toolbarController, 1));
        }
        Display defaultDisplay = ((WindowManager) getSystemService("window")).getDefaultDisplay();
        Rect rectM6320j = DeviceUtils.m6320j(this.f15316b);
        this.f15310Y = rectM6320j;
        this.f15327h2 = rectM6320j.width();
        this.f15329i2 = this.f15310Y.height();
        this.f15321d3 = defaultDisplay.getRotation();
        this.f15352t2 = intent.getStringExtra("savepath");
        this.f15299Q = intent.getStringExtra("savepath");
        Log.m6504d("ScreenWriterActivity", "mOriginFIlePath is " + this.f15352t2);
        this.f15325f3 = (Rect) intent.getParcelableExtra("windowCueRect", Rect.class);
        this.f15326g3 = StatusBarUtils.m6748a(this);
        Log.m6501a("ScreenWriterActivity", "mWindowBoundIndex is " + this.f15325f3);
        if (this.f15308X == null) {
            this.f15308X = new ArrayList();
        }
        String str = this.f15352t2;
        if (str != null) {
            int i27 = this.f15337m2;
            ScreenWriterUtils screenWriterUtils = ScreenWriterUtils.f15653a;
            if (i27 == 1 || i27 == 3 || i27 == 4) {
                this.f15308X.add(str);
            }
        }
        if (intent.hasExtra("removeImage")) {
            this.f15308X.add(intent.getStringExtra("removeImage"));
        }
        if (this.f15350s2 != null) {
            this.f15350s2 = null;
        }
        String str2 = this.f15299Q;
        ImageUtils imageUtils = ImageUtils.f13144a;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str2, options);
        this.f15356v2 = options.outWidth;
        this.f15358w2 = options.outHeight;
        boolean z16 = this.f15337m2 == 2;
        this.f15287J2 = false;
        this.f15359w3 = false;
        if (z16) {
            HeroRectManager heroRectManager = this.f15317b3;
            if (heroRectManager != null) {
                heroRectManager.f15510s.removeAllViews();
            }
            boolean zM7589d = ScreenWriterUtils.m7589d(this.f15352t2);
            this.f15287J2 = zM7589d;
            if (zM7589d) {
                CropLayerView cropLayerView = this.f15304U2;
                if (cropLayerView != null) {
                    cropLayerView.setVisibility(8);
                }
                SamsungAnalyticsUtils samsungAnalyticsUtils = SamsungAnalyticsUtils.f15652a;
                SmartCaptureSamsungAnalyticsUtils.m6200f("309");
                SmartCaptureSamsungAnalyticsUtils.m6195a("309", "3091");
                if (this.f15356v2 <= 320 || this.f15358w2 <= 320) {
                    Log.m6501a("ScreenWriterActivity", "low quality gif width : " + this.f15356v2 + " height : " + this.f15358w2);
                    this.f15359w3 = true;
                    this.f15356v2 = this.f15356v2 * 2;
                    this.f15358w2 = this.f15358w2 * 2;
                }
            }
        }
        int i28 = this.f15356v2;
        if (i28 > 0 && (i26 = this.f15358w2) > 0) {
            this.f15329i2 = i26;
            this.f15327h2 = i28;
        }
        this.f15302S2 = GlobalScreenshotParams.m6680a(intent.getBundleExtra("globalScreenshotParams"));
        if (this.f15356v2 <= 0 || this.f15358w2 <= 0 || this.f15327h2 < 32 || this.f15329i2 < 32) {
            Log.m6504d("ScreenWriterActivity", "Image size is invalid. mImageWidth : " + this.f15356v2 + ", mImageHeight : " + this.f15358w2 + ", mDisplayWidth : " + this.f15327h2 + " , mDisplayHeight : " + this.f15329i2);
            m7478P(getResources().getString(R.string.not_support_msg));
            m7491m(true, null);
            return;
        }
        this.f15319c3 = NavigationBarUtils.m6736b(this.f15316b);
        int i29 = this.f15337m2;
        String str3 = this.f15352t2;
        ScreenWriterUtils screenWriterUtils2 = ScreenWriterUtils.f15653a;
        String str4 = "Screen write 1 page";
        if (i29 == 1) {
            screenWriterUtils2.getClass();
            if (!ScreenWriterUtils.m7588c(i29, str3)) {
                str4 = "Screen write more page";
            } else if (intent.hasExtra("capturedLength")) {
                str4 = intent.getIntExtra("capturedLength", 1) == 0 ? "Screen capture 1 page" : "Screen capture more page";
            }
        } else if (i29 == 2 && intent.hasExtra("smartselect_type")) {
            screenWriterUtils2.getClass();
            String stringExtra = intent.getStringExtra("smartselect_type");
            boolean booleanExtra = intent.getBooleanExtra("startFromEdge", false);
            if (stringExtra != null) {
                switch (stringExtra.hashCode()) {
                    case 102340:
                        if (stringExtra.equals("gif")) {
                            str4 = "Smart select(Edge) gif";
                        }
                        break;
                    case 3423314:
                        if (stringExtra.equals("oval")) {
                            str4 = booleanExtra ? "Smart select(Edge) oval" : "Smart select(Air command) oval";
                        }
                        break;
                    case 102744186:
                        if (stringExtra.equals("lasso")) {
                            str4 = "Smart select(Air command) lasso";
                        }
                        break;
                    case 1121299823:
                        if (stringExtra.equals("rectangle")) {
                            str4 = booleanExtra ? "Smart select(Edge) rectangle" : "Smart select(Air command) rectangle";
                        }
                        break;
                }
            }
        }
        this.f15339n2 = str4;
        this.f15289K2 = str4.equals("Screen capture more page") || this.f15339n2.equals("Screen write more page");
        String str5 = this.f15339n2;
        SamsungAnalyticsUtils samsungAnalyticsUtils2 = SamsungAnalyticsUtils.f15652a;
        SmartCaptureSamsungAnalyticsUtils.m6200f("360");
        SamsungAnalyticsUtils.f15652a.getClass();
        SmartCaptureSamsungAnalyticsUtils.m6196b("360", "3620", str5);
        if (intent.hasExtra("backgroundPackage")) {
            SmartCaptureSamsungAnalyticsUtils.m6196b("360", "3600", intent.getStringExtra("backgroundPackage"));
        }
        if (z9 || this.f15282H == null) {
            Log.m6504d("ScreenWriterActivity", "onCreate(): mOrigin = " + this.f15337m2 + ", mFilePath = " + this.f15299Q);
            synchronized (ScreenWriterActivity.class) {
                try {
                    if (f15266O3) {
                        z11 = true;
                    } else {
                        try {
                            new Spen().initialize(getApplicationContext());
                            f15266O3 = true;
                        } catch (SsdkUnsupportedException | IllegalStateException e2) {
                            Log.m6502b("ScreenWriterActivity", e2.toString());
                        }
                        z11 = f15266O3;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (z11) {
                if (this.f15282H != null) {
                    SPenPageDocHelper sPenPageDocHelper = this.f15291L;
                    sPenPageDocHelper.m7543a();
                    sPenPageDocHelper.f15573b = null;
                    this.f15291L = null;
                    this.f15282H.close();
                    this.f15282H = null;
                }
                SpenWritingView spenWritingView = new SpenWritingView((Context) this, 3, false);
                this.f15282H = spenWritingView;
                spenWritingView.setHoldLongPressEnabled(false);
                this.f15282H.setAlpha(0.0f);
                this.f15291L = new SPenPageDocHelper(this.f15282H, this, this.f15286I3);
                setContentView(R.layout.flash_annotate_main);
                m7489k();
                this.f15282H.setVisibility(4);
                Log.m6501a("ScreenWriterActivity", "initGUI");
                getWindow().getDecorView().setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC251614());
                RevealImageView revealImageView = (RevealImageView) findViewById(R.id.reveal_animation_view);
                this.f15315a3 = revealImageView;
                revealImageView.setVisibility(4);
                ToolbarController toolbarController2 = new ToolbarController(this, findViewById(R.id.flash_annotate_toolbar_container), findViewById(R.id.flash_annotate_main_zoom_toolbar), this);
                this.f15324f = toolbarController2;
                toolbarController2.m7580w(this.f15282H);
                this.f15324f.f15636x2.f15681t = ScreenWriterUtils.m7587b(this.f15316b, this.f15337m2, this.f15341o2, this.f15352t2);
                this.f15324f.f15636x2.m7601k(1);
                m7474L();
                m7503y(true);
                ViewGroup viewGroup = (ViewGroup) findViewById(R.id.spenLayout);
                if (viewGroup != null) {
                    viewGroup.addView(this.f15282H);
                }
                z12 = true;
            } else {
                z12 = false;
            }
            if (!z12) {
                m7491m(true, null);
                return;
            }
        } else {
            m7474L();
            this.f15324f.f15636x2.m7601k(1);
            this.f15324f.f15636x2.f15681t = ScreenWriterUtils.m7587b(this.f15316b, this.f15337m2, this.f15341o2, this.f15352t2);
            ToolbarController toolbarController3 = this.f15324f;
            if (toolbarController3.f15628q2.isSelected()) {
                ToolbarController.m7554o(toolbarController3.f15628q2, false);
                ToolbarController.m7554o(toolbarController3.f15627p2, true);
            }
            m7503y(false);
        }
        RevealImageView revealImageView2 = this.f15315a3;
        revealImageView2.setAlpha(1.0f);
        Intent intent2 = getIntent();
        int intExtra = intent2.getIntExtra("thumbnailRadius", 0);
        Rect rect2 = (Rect) intent2.getParcelableExtra("thumbnailBounds", Rect.class);
        boolean booleanExtra2 = intent2.getBooleanExtra("isInMultiWindow", false);
        Point pointM6350y = DeviceUtils.m6350y(this.f15316b);
        Rect rect3 = (Rect) intent2.getParcelableExtra("windowSize", Rect.class);
        if (rect3 != null) {
            pointM6350y.x = rect3.width();
            pointM6350y.y = rect3.height();
        }
        if (!this.f15362y2) {
            m7473K();
            this.f15282H.post(new RunnableC0268c(this, 16));
        } else if (rect2 != null) {
            String str6 = this.f15299Q;
            int i31 = this.f15337m2;
            ScreenWriterUtils screenWriterUtils3 = ScreenWriterUtils.f15653a;
            Object systemService = getSystemService("window");
            AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            Rect bounds = ((WindowManager) systemService).getCurrentWindowMetrics().getBounds();
            AbstractC6405j.m14277e(bounds, "getBounds(...)");
            Point point = new Point(bounds.width(), bounds.height());
            if (booleanExtra2) {
                float f11 = pointM6350y.y;
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(str6, options2);
                options2.inSampleSize = (int) Math.ceil(options2.outHeight / f11);
                options2.inJustDecodeBounds = false;
                bitmapDecodeFile = BitmapFactory.decodeFile(str6, options2);
                AbstractC6405j.m14277e(bitmapDecodeFile, "decodeFile(...)");
                Resources resources = getResources();
                dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.flash_annotate_edit_toolbar_margin_horizontal);
                dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.flash_annotate_edit_toolbar_margin_vertical);
                if (StatusBarUtils.m6749b()) {
                    iM6748a = StatusBarUtils.m6748a(this);
                } else {
                    iM6748a = 0;
                }
                boolean zM6738d = NavigationBarUtils.m6738d(this);
                zM6343u0 = DeviceUtils.m6343u0();
                iM6735a = NavigationBarUtils.m6735a(this);
                iM6736b = NavigationBarUtils.m6736b(this);
                if (iM6736b != 0) {
                    i11 = 1;
                    if (iM6736b != 1) {
                        if (iM6736b != 2) {
                            i13 = 0;
                        } else {
                            i13 = iM6735a;
                        }
                        i14 = 0;
                    } else {
                        i14 = iM6735a;
                        i13 = 0;
                    }
                    i12 = 0;
                } else {
                    i11 = 1;
                    i12 = iM6735a;
                    i13 = 0;
                    i14 = 0;
                }
                if (zM6343u0) {
                    rect = rect2;
                } else {
                    rect = rect2;
                }
                revealImageView2.m6745e(rect.left, rect.top, rect.right, rect.bottom, intExtra);
                int i32 = pointM6350y.x - (dimensionPixelSize * 2);
                if (booleanExtra2) {
                    i15 = 0;
                } else {
                    i15 = i14 + i13;
                }
                int i33 = i32 - i15;
                int i34 = pointM6350y.y - (dimensionPixelSize2 * 2);
                if (booleanExtra2) {
                    i16 = 0;
                } else {
                    i16 = iM6748a + i12;
                }
                width = i33 / bitmapDecodeFile.getWidth();
                height = (i34 - i16) / bitmapDecodeFile.getHeight();
                fMin = Math.min(width, height);
                if (i31 == 4) {
                    if (fMin > 3.0f) {
                        fMin = 3.0f;
                    }
                    i23 = i12 - iM6748a;
                    i24 = i12 + iM6748a;
                    if (NavigationBarUtils.m6738d(this)) {
                        i12 = i23;
                        z15 = false;
                    } else {
                        i12 = i23;
                        z15 = false;
                    }
                    int width3 = (pointM6350y.x - ((int) (bitmapDecodeFile.getWidth() * fMin))) / 2;
                    int width4 = (pointM6350y.x + ((int) (bitmapDecodeFile.getWidth() * fMin))) / 2;
                    height2 = ((pointM6350y.y - i12) - ((int) (bitmapDecodeFile.getHeight() * fMin))) / 2;
                    if (height2 < i24) {
                        i25 = height2;
                    } else {
                        i25 = height2;
                    }
                    revealImageView2.m6744d(width3, i25, width4, i25 + ((int) (bitmapDecodeFile.getHeight() * fMin)), 0);
                } else {
                    if (width < height) {
                        if (booleanExtra2) {
                            i14 = 0;
                        }
                        i18 = dimensionPixelSize + i14;
                        float height4 = pointM6350y.y - (bitmapDecodeFile.getHeight() * fMin);
                        if (!booleanExtra2) {
                            iM6748a = 0;
                        }
                        i19 = ((int) (height4 - iM6748a)) / 2;
                    } else {
                        int width5 = (int) ((pointM6350y.x - (bitmapDecodeFile.getWidth() * fMin)) / 2);
                        if (booleanExtra2) {
                            i17 = 0;
                        } else {
                            i17 = i14 / 2;
                        }
                        i18 = i17 + width5;
                        i19 = (iM6748a / 2) + dimensionPixelSize2;
                    }
                    if (!booleanExtra2) {
                        insetsM6284I = DeviceUtils.m6284I(this, WindowInsets.Type.displayCutout(), false);
                        i21 = insetsM6284I.top;
                        if (i21 != 0) {
                            i19 += i21 / 2;
                        } else {
                            i22 = insetsM6284I.left;
                            if (i22 != 0) {
                                i18 += i22;
                            }
                        }
                    }
                    int i35 = i19;
                    int i36 = i18;
                    revealImageView2.m6744d(i36, i35, (int) ((bitmapDecodeFile.getWidth() * fMin) + i36), (int) ((bitmapDecodeFile.getHeight() * fMin) + i35), 0);
                }
                revealImageView2.setImageBitmap(bitmapDecodeFile);
                revealImageView2.setVisibility(0);
            } else {
                ScreenWriterUtils.f15653a.getClass();
                if (point.x < pointM6350y.x || point.y < pointM6350y.y) {
                    Log.m6504d(ScreenWriterUtils.f15654b, "animate reveal image view for freeform");
                    float f12 = point.y;
                    BitmapFactory.Options options3 = new BitmapFactory.Options();
                    options3.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(str6, options3);
                    options3.inSampleSize = (int) Math.ceil(options3.outHeight / f12);
                    options3.inJustDecodeBounds = false;
                    Bitmap bitmapDecodeFile2 = BitmapFactory.decodeFile(str6, options3);
                    AbstractC6405j.m14277e(bitmapDecodeFile2, "decodeFile(...)");
                    Resources resources2 = getResources();
                    int iM6748a2 = StatusBarUtils.m6748a(this);
                    int dimensionPixelSize3 = resources2.getDimensionPixelSize(R.dimen.flash_annotate_edit_toolbar_margin_horizontal);
                    int dimensionPixelSize4 = resources2.getDimensionPixelSize(R.dimen.flash_annotate_edit_toolbar_margin_vertical);
                    revealImageView2.m6745e(rect2.left, rect2.top, rect2.right, rect2.bottom, intExtra);
                    int i37 = point.x - (dimensionPixelSize3 * 2);
                    int i38 = (point.y - (dimensionPixelSize4 * 2)) - iM6748a2;
                    float width6 = i37 / bitmapDecodeFile2.getWidth();
                    float height5 = i38 / bitmapDecodeFile2.getHeight();
                    float fMin2 = Math.min(width6, height5);
                    if (width6 < height5) {
                        height3 = ((int) ((point.y - (bitmapDecodeFile2.getHeight() * fMin2)) + iM6748a2)) / 2;
                        width2 = dimensionPixelSize3;
                    } else {
                        width2 = (int) ((point.x - (bitmapDecodeFile2.getWidth() * fMin2)) / 2);
                        height3 = dimensionPixelSize4 + iM6748a2;
                    }
                    revealImageView2.m6744d(width2, height3, (int) ((bitmapDecodeFile2.getWidth() * fMin2) + width2), (int) ((bitmapDecodeFile2.getHeight() * fMin2) + height3), 0);
                    revealImageView2.setImageBitmap(bitmapDecodeFile2);
                    revealImageView2.setVisibility(0);
                } else {
                    float f13 = pointM6350y.y;
                    BitmapFactory.Options options4 = new BitmapFactory.Options();
                    options4.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(str6, options4);
                    options4.inSampleSize = (int) Math.ceil(options4.outHeight / f13);
                    options4.inJustDecodeBounds = false;
                    bitmapDecodeFile = BitmapFactory.decodeFile(str6, options4);
                    AbstractC6405j.m14277e(bitmapDecodeFile, "decodeFile(...)");
                    Resources resources3 = getResources();
                    dimensionPixelSize = resources3.getDimensionPixelSize(R.dimen.flash_annotate_edit_toolbar_margin_horizontal);
                    dimensionPixelSize2 = resources3.getDimensionPixelSize(R.dimen.flash_annotate_edit_toolbar_margin_vertical);
                    if (StatusBarUtils.m6749b()) {
                        iM6748a = StatusBarUtils.m6748a(this);
                    } else {
                        iM6748a = 0;
                    }
                    boolean zM6738d2 = NavigationBarUtils.m6738d(this);
                    zM6343u0 = DeviceUtils.m6343u0();
                    iM6735a = NavigationBarUtils.m6735a(this);
                    iM6736b = NavigationBarUtils.m6736b(this);
                    if (iM6736b != 0) {
                        i11 = 1;
                        if (iM6736b != 1) {
                            if (iM6736b != 2) {
                                i13 = 0;
                            } else {
                                i13 = iM6735a;
                            }
                            i14 = 0;
                        } else {
                            i14 = iM6735a;
                            i13 = 0;
                        }
                        i12 = 0;
                    } else {
                        i11 = 1;
                        i12 = iM6735a;
                        i13 = 0;
                        i14 = 0;
                    }
                    if (zM6343u0 || zM6738d2 || NavigationBarUtils.m6736b(this) != i11) {
                        rect = rect2;
                    } else {
                        rect = rect2;
                        rect.offset(iM6735a, 0);
                        i14 = iM6735a;
                    }
                    revealImageView2.m6745e(rect.left, rect.top, rect.right, rect.bottom, intExtra);
                    int i39 = pointM6350y.x - (dimensionPixelSize * 2);
                    if (booleanExtra2) {
                        i15 = 0;
                    } else {
                        i15 = i14 + i13;
                    }
                    int i310 = i39 - i15;
                    int i311 = pointM6350y.y - (dimensionPixelSize2 * 2);
                    if (booleanExtra2) {
                        i16 = 0;
                    } else {
                        i16 = iM6748a + i12;
                    }
                    width = i310 / bitmapDecodeFile.getWidth();
                    height = (i311 - i16) / bitmapDecodeFile.getHeight();
                    fMin = Math.min(width, height);
                    if (i31 == 4) {
                        if (fMin > 3.0f) {
                            fMin = 3.0f;
                        }
                        i23 = i12 - iM6748a;
                        i24 = i12 + iM6748a;
                        if (NavigationBarUtils.m6738d(this) || DeviceUtils.m6298W(this)) {
                            i12 = i23;
                            z15 = false;
                        } else {
                            z15 = true;
                        }
                        int width7 = (pointM6350y.x - ((int) (bitmapDecodeFile.getWidth() * fMin))) / 2;
                        int width8 = (pointM6350y.x + ((int) (bitmapDecodeFile.getWidth() * fMin))) / 2;
                        height2 = ((pointM6350y.y - i12) - ((int) (bitmapDecodeFile.getHeight() * fMin))) / 2;
                        if (height2 < i24 || !z15) {
                            i25 = height2;
                        } else {
                            i25 = i24;
                        }
                        revealImageView2.m6744d(width7, i25, width8, i25 + ((int) (bitmapDecodeFile.getHeight() * fMin)), 0);
                    } else {
                        if (width < height) {
                            if (booleanExtra2) {
                                i14 = 0;
                            }
                            i18 = dimensionPixelSize + i14;
                            float height6 = pointM6350y.y - (bitmapDecodeFile.getHeight() * fMin);
                            if (!booleanExtra2) {
                                iM6748a = 0;
                            }
                            i19 = ((int) (height6 - iM6748a)) / 2;
                        } else {
                            int width9 = (int) ((pointM6350y.x - (bitmapDecodeFile.getWidth() * fMin)) / 2);
                            if (booleanExtra2) {
                                i17 = 0;
                            } else {
                                i17 = i14 / 2;
                            }
                            i18 = i17 + width9;
                            i19 = (iM6748a / 2) + dimensionPixelSize2;
                        }
                        if (!booleanExtra2) {
                            insetsM6284I = DeviceUtils.m6284I(this, WindowInsets.Type.displayCutout(), false);
                            i21 = insetsM6284I.top;
                            if (i21 != 0) {
                                i19 += i21 / 2;
                            } else {
                                i22 = insetsM6284I.left;
                                if (i22 != 0) {
                                    i18 += i22;
                                }
                            }
                        }
                        int i312 = i19;
                        int i313 = i18;
                        revealImageView2.m6744d(i313, i312, (int) ((bitmapDecodeFile.getWidth() * fMin) + i313), (int) ((bitmapDecodeFile.getHeight() * fMin) + i312), 0);
                    }
                    revealImageView2.setImageBitmap(bitmapDecodeFile);
                    revealImageView2.setVisibility(0);
                }
            }
        }
        boolean z17 = (!intent.hasExtra("smartselect_type") && (!intent.hasExtra("capturedLength") || intent.getIntExtra("capturedLength", 1) <= 1)) ? !intent.getBooleanExtra("isEditingLongScreenshot", false) : false;
        final String stringExtra2 = intent.getStringExtra("savepath");
        if (z17) {
            GlobalScreenshotParams globalScreenshotParams = this.f15302S2;
            ScreenWriterUtils screenWriterUtils4 = ScreenWriterUtils.f15653a;
            if (globalScreenshotParams != null) {
                int i41 = globalScreenshotParams.f13388b;
                if (!(i41 == 2 || i41 == 100)) {
                    if (globalScreenshotParams == null) {
                        if (globalScreenshotParams == null) {
                            z13 = false;
                        } else {
                            z13 = false;
                        }
                        if (!z13) {
                            MultiWindowManagerReflection multiWindowManagerReflection = new MultiWindowManagerReflection();
                            int i42 = this.f15302S2.f13389c;
                            Rect rectM6336r = DeviceUtils.m6336r(this.f15316b);
                            ArrayList arrayList = new ArrayList();
                            multiWindowManagerReflection.f13339e = new HashMap();
                            multiWindowManagerReflection.f13340f = new ArrayList();
                            listM6587o = multiWindowManagerReflection.m6587o();
                            if (listM6587o != null) {
                                Log.m6502b("MultiWindowManagerReflection", "getWindowBounds visibleTaskInfos is null or zero size");
                            } else {
                                Log.m6502b("MultiWindowManagerReflection", "getWindowBounds visibleTaskInfos is null or zero size");
                            }
                            this.f15323e3 = arrayList;
                        }
                    } else {
                        if (globalScreenshotParams.f13388b == 101) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (!z14) {
                            if (globalScreenshotParams == null) {
                                z13 = false;
                            } else {
                                z13 = false;
                            }
                            if (!z13) {
                                MultiWindowManagerReflection multiWindowManagerReflection2 = new MultiWindowManagerReflection();
                                int i43 = this.f15302S2.f13389c;
                                Rect rectM6336r2 = DeviceUtils.m6336r(this.f15316b);
                                ArrayList arrayList2 = new ArrayList();
                                multiWindowManagerReflection2.f13339e = new HashMap();
                                multiWindowManagerReflection2.f13340f = new ArrayList();
                                listM6587o = multiWindowManagerReflection2.m6587o();
                                if (listM6587o != null) {
                                    Log.m6502b("MultiWindowManagerReflection", "getWindowBounds visibleTaskInfos is null or zero size");
                                } else {
                                    Log.m6502b("MultiWindowManagerReflection", "getWindowBounds visibleTaskInfos is null or zero size");
                                }
                                this.f15323e3 = arrayList2;
                            }
                        }
                    }
                }
            } else if (globalScreenshotParams == null) {
                if (globalScreenshotParams == null && globalScreenshotParams.m6685f()) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (!z13 && this.f15323e3.isEmpty() && this.f15302S2 != null) {
                    MultiWindowManagerReflection multiWindowManagerReflection3 = new MultiWindowManagerReflection();
                    int i44 = this.f15302S2.f13389c;
                    Rect rectM6336r3 = DeviceUtils.m6336r(this.f15316b);
                    ArrayList arrayList3 = new ArrayList();
                    multiWindowManagerReflection3.f13339e = new HashMap();
                    multiWindowManagerReflection3.f13340f = new ArrayList();
                    listM6587o = multiWindowManagerReflection3.m6587o();
                    if (listM6587o != null || listM6587o.isEmpty()) {
                        Log.m6502b("MultiWindowManagerReflection", "getWindowBounds visibleTaskInfos is null or zero size");
                    } else {
                        if (multiWindowManagerReflection3.m6590t() || MultiWindowManagerReflection.m6580s()) {
                            for (ActivityManager.RunningTaskInfo runningTaskInfo : listM6587o) {
                                if (MultiWindowManagerReflection.m6578m(runningTaskInfo) == i44) {
                                    multiWindowManagerReflection3.m6582h(runningTaskInfo);
                                }
                            }
                        } else {
                            ActivityManager.RunningTaskInfo runningTaskInfo2 = (ActivityManager.RunningTaskInfo) listM6587o.get(0);
                            if (MultiWindowManagerReflection.m6578m(runningTaskInfo2) == i44) {
                                multiWindowManagerReflection3.m6582h(runningTaskInfo2);
                            }
                        }
                        multiWindowManagerReflection3.f13339e.forEach(new C0263a(multiWindowManagerReflection3, rectM6336r3, arrayList3, 0));
                        arrayList3.sort(new C0091c(1));
                        Log.m6504d("MultiWindowManagerReflection", "windowBoundRectList size is : " + arrayList3.size());
                    }
                    this.f15323e3 = arrayList3;
                }
            } else {
                if (globalScreenshotParams.f13388b == 101) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (!z14) {
                    if (globalScreenshotParams == null) {
                        z13 = false;
                    } else {
                        z13 = false;
                    }
                    if (!z13) {
                        MultiWindowManagerReflection multiWindowManagerReflection4 = new MultiWindowManagerReflection();
                        int i45 = this.f15302S2.f13389c;
                        Rect rectM6336r4 = DeviceUtils.m6336r(this.f15316b);
                        ArrayList arrayList4 = new ArrayList();
                        multiWindowManagerReflection4.f13339e = new HashMap();
                        multiWindowManagerReflection4.f13340f = new ArrayList();
                        listM6587o = multiWindowManagerReflection4.m6587o();
                        if (listM6587o != null) {
                            Log.m6502b("MultiWindowManagerReflection", "getWindowBounds visibleTaskInfos is null or zero size");
                        } else {
                            Log.m6502b("MultiWindowManagerReflection", "getWindowBounds visibleTaskInfos is null or zero size");
                        }
                        this.f15323e3 = arrayList4;
                    }
                }
            }
        }
        final HeroRectManager heroRectManager2 = new HeroRectManager(this, (ViewGroup) findViewById(R.id.hero_layout_container), this.f15323e3, this);
        this.f15317b3 = heroRectManager2;
        if (z17 && this.f15325f3 == null) {
            int i46 = this.f15356v2;
            int i47 = this.f15358w2;
            heroRectManager2.f15506o = i46;
            heroRectManager2.f15507p = i47;
            heroRectManager2.f15499h = false;
            heroRectManager2.f15503l = null;
            new Thread(new Runnable() { // from class: com.samsung.android.app.smartcapture.screenwriter.herorect.a
                @Override // java.lang.Runnable
                public final void run() {
                    HeroRectManager heroRectManager3 = heroRectManager2;
                    ExtractResultListener extractResultListener = heroRectManager3.f15516y;
                    ArrayList<Rect> arrayList5 = heroRectManager3.f15511t;
                    Rune.f13043a.getClass();
                    if (!Rune.m6389h()) {
                        Log.m6504d("HeroRectManager", "Boundary detection not supported");
                        heroRectManager3.m7519b(null);
                        return;
                    }
                    BitmapFactory.Options options5 = new BitmapFactory.Options();
                    options5.inPreferredConfig = Bitmap.Config.ARGB_8888;
                    options5.inMutable = true;
                    Bitmap bitmapDecodeFile3 = BitmapFactory.decodeFile(stringExtra2, options5);
                    if (bitmapDecodeFile3 == null) {
                        Log.m6502b("HeroRectManager", "Extract boundary : bitmap is null");
                        HeroRectManager.C25363 c25363 = (HeroRectManager.C25363) extractResultListener;
                        c25363.getClass();
                        Log.m6504d("HeroRectManager", "onError: Let continue without hero rect");
                        HeroRectManager.this.m7519b(null);
                        return;
                    }
                    ScreenAiEngine screenAiEngine = ScreenAiEngine.f16395a;
                    ScreenWriterActivity screenWriterActivity = heroRectManager3.f15492a;
                    screenAiEngine.getClass();
                    ScreenAnalysisImpl screenAnalysisImplM7818c = ScreenAiEngine.m7818c(screenWriterActivity);
                    ScreenAiOption screenAiOption = new ScreenAiOption(ScreenAiFeature.BOUNDARY_DETECTION);
                    List<OnScreenEntity> list = (List) screenAnalysisImplM7818c.m7826c(bitmapDecodeFile3, Set.of(screenAiOption), new ScreenAiContext()).get(screenAiOption);
                    if (list != null) {
                        for (OnScreenEntity onScreenEntity : list) {
                            Rect rect4 = new Rect();
                            RectUtils rectUtils = RectUtils.f13146a;
                            Rect f16738a = onScreenEntity.getF16738a();
                            rectUtils.getClass();
                            RectUtils.m6483c(bitmapDecodeFile3, f16738a).round(rect4);
                            arrayList5.add(rect4);
                        }
                    }
                    HeroBoxHandler heroBoxHandler = new HeroBoxHandler(bitmapDecodeFile3, arrayList5);
                    Rect rectM6185b = heroBoxHandler.m6185b();
                    String str7 = AliveShotConstants.f12833b;
                    File file = new File(str7);
                    if (file.exists() && !file.isDirectory()) {
                        heroBoxHandler.m6184a();
                    }
                    HeroRectManager heroRectManager4 = HeroRectManager.this;
                    ScreenWriterActivity screenWriterActivity2 = heroRectManager4.f15505n;
                    SPenPageDocHelper sPenPageDocHelper2 = screenWriterActivity2.f15291L;
                    int i48 = screenWriterActivity2.f15327h2;
                    int i49 = screenWriterActivity2.f15329i2;
                    sPenPageDocHelper2.getClass();
                    File file2 = new File(str7);
                    if (file2.exists() && !file2.isDirectory()) {
                        sPenPageDocHelper2.m7543a();
                        sPenPageDocHelper2.f15579h = AliveShotConstants.f12834c;
                        sPenPageDocHelper2.m7547e(i48, i49, false);
                        if (rectM6185b == null) {
                            Toast.makeText(sPenPageDocHelper2.f15572a, "No Hero case", 0).show();
                        }
                    }
                    CapturePluginManager capturePluginManager = CapturePluginManager.f12885a;
                    ScreenWriterActivity screenWriterActivity3 = heroRectManager4.f15492a;
                    capturePluginManager.getClass();
                    if (CapturePluginManager.m6222b(screenWriterActivity3, "disableSmartCropSnap")) {
                        Log.m6504d("HeroRectManager", "Disable smart crop snap menu is enabled.");
                    } else {
                        int iM6735a2 = NavigationBarUtils.m6735a(screenWriterActivity3);
                        float fM6748a = StatusBarUtils.m6748a(screenWriterActivity3);
                        RectF rectF = new RectF(0.0f, fM6748a, heroRectManager4.f15506o, fM6748a);
                        float f14 = heroRectManager4.f15507p - iM6735a2;
                        RectF rectF2 = new RectF(0.0f, f14, heroRectManager4.f15506o, f14);
                        ArrayList arrayList6 = new ArrayList(arrayList5.size() + 3);
                        heroRectManager4.f15497f = arrayList6;
                        arrayList6.add(new RectF(0.0f, 0.0f, heroRectManager4.f15506o, heroRectManager4.f15507p));
                        heroRectManager4.f15497f.add(rectF);
                        heroRectManager4.f15497f.add(rectF2);
                        int iMin = Math.min(heroRectManager4.f15506o, heroRectManager4.f15507p) / 3;
                        for (Rect rect5 : arrayList5) {
                            int iWidth = rect5.width();
                            int iHeight = rect5.height();
                            if (iWidth > iMin && iHeight > iMin && iWidth <= heroRectManager4.f15506o && iHeight <= heroRectManager4.f15507p) {
                                heroRectManager4.f15497f.add(new RectF(rect5));
                            }
                        }
                        heroRectManager4.f15500i = true;
                    }
                    if (rectM6185b == null) {
                        Log.m6504d("HeroRectManager", "AliveShot_Time: onResult, heroRect is null");
                        heroRectManager4.m7519b(null);
                        SamsungAnalyticsUtils samsungAnalyticsUtils3 = SamsungAnalyticsUtils.f15652a;
                        SmartCaptureSamsungAnalyticsUtils.m6196b("360", "3618", "0");
                        return;
                    }
                    SamsungAnalyticsUtils samsungAnalyticsUtils4 = SamsungAnalyticsUtils.f15652a;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("360", "3618", "1");
                    heroRectManager4.m7519b(rectM6185b);
                    Log.m6504d("HeroRectManager", "AliveShot_Time: After  initHeroBlock");
                }
            }).start();
        }
        if (DeviceUtils.m6341t0() || DeviceUtils.m6343u0()) {
            this.f15332j3 = DeviceUtils.m6334q(this.f15316b);
            this.f15344p3 = DeviceUtils.m6287L(this.f15316b);
            DisplayManager displayManager = (DisplayManager) this.f15316b.getSystemService("display");
            this.f15334k3 = displayManager;
            if (this.f15336l3 == null) {
                DisplayManager.DisplayListener displayListener = new DisplayManager.DisplayListener() { // from class: com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity.11
                    @Override // android.hardware.display.DisplayManager.DisplayListener
                    public final void onDisplayAdded(int i48) {
                    }

                    @Override // android.hardware.display.DisplayManager.DisplayListener
                    public final void onDisplayChanged(int i48) {
                        ScreenWriterActivity screenWriterActivity = ScreenWriterActivity.this;
                        boolean zM6321j0 = DeviceUtils.m6321j0(screenWriterActivity.f15316b);
                        if (DexUtils.m6359h(screenWriterActivity.f15316b, i48) && screenWriterActivity.f15318c != zM6321j0) {
                            screenWriterActivity.f15318c = zM6321j0;
                            screenWriterActivity.f15324f.m7559D(screenWriterActivity.f15282H);
                        }
                        if (DeviceUtils.m6341t0()) {
                            int iM6334q = DeviceUtils.m6334q(screenWriterActivity.f15316b);
                            Log.m6504d("ScreenWriterActivity", AbstractC6317a.m14167k("onDisplayChanged: displayId = ", ", lidState = ", " (1:Close, 0:Open)", i48, iM6334q));
                            int i49 = screenWriterActivity.f15332j3;
                            if (i49 != -1 && i49 != iM6334q) {
                                screenWriterActivity.f15332j3 = iM6334q;
                                screenWriterActivity.f15340n3 = true;
                            }
                        }
                        if (screenWriterActivity.f15344p3 != DeviceUtils.m6287L(screenWriterActivity.f15316b)) {
                            screenWriterActivity.f15344p3 = DeviceUtils.m6287L(screenWriterActivity.f15316b);
                            if (screenWriterActivity.f15316b.getResources().getConfiguration().orientation == 2) {
                                screenWriterActivity.getWindow().getDecorView().setOnApplyWindowInsetsListener(screenWriterActivity.new ViewOnApplyWindowInsetsListenerC251614());
                            }
                        }
                    }

                    @Override // android.hardware.display.DisplayManager.DisplayListener
                    public final void onDisplayRemoved(int i48) {
                    }
                };
                this.f15336l3 = displayListener;
                if (displayManager != null) {
                    displayManager.registerDisplayListener(displayListener, null);
                }
            }
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.objectCaptureLayout);
        FrameLayout frameLayout2 = (FrameLayout) findViewById(R.id.objectCaptureResultLayout);
        this.f15346q3 = new ObjectCaptureHandler(this, frameLayout, frameLayout2, (ImageView) findViewById(R.id.loading_icon));
        int i48 = 0;
        this.f15365z3 = false;
        if (!ObjectCaptureProvider.getInstance(this.f15316b).isObjectCaptureSupported()) {
            Log.m6501a("ScreenWriterActivity", "ObjectCapture is not supported");
            frameLayout.setVisibility(8);
            return;
        }
        frameLayout.setVisibility(0);
        this.f15346q3.m8330h(this, frameLayout2);
        this.f15346q3.m8325a(this);
        ObjectCaptureHandler objectCaptureHandler = this.f15346q3;
        RunnableC0268c runnableC0268c = new RunnableC0268c(this, i48);
        ObjectCaptureMenuProvider objectCaptureMenuProvider = objectCaptureHandler.f17751n;
        objectCaptureMenuProvider.f17771a = runnableC0268c;
        objectCaptureMenuProvider.f17773c = new RunnableC0268c(this, 1);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0025  */
    /* JADX INFO: renamed from: s */
    public final void m7497s(Intent intent) {
        int i11;
        this.f15316b = getApplicationContext();
        f15265N3 = this;
        String stringExtra = intent.hasExtra("from") ? intent.getStringExtra("from") : SuggestionConst.CLIENT_GALLERY;
        ScreenWriterUtils screenWriterUtils = ScreenWriterUtils.f15653a;
        boolean z9 = true;
        if ("scroll_capture".equalsIgnoreCase(stringExtra)) {
            i11 = 1;
        } else if ("smartclipsvc".equalsIgnoreCase(stringExtra)) {
            i11 = 2;
        } else if ("flashannotatesvc".equalsIgnoreCase(stringExtra)) {
            i11 = 3;
        } else if ("aiselect".equalsIgnoreCase(stringExtra)) {
            i11 = 4;
        } else {
            i11 = 1;
        }
        this.f15337m2 = i11;
        if (i11 == 2 && intent.hasExtra("tooltype")) {
            String stringExtra2 = intent.getStringExtra("tooltype");
            if ("spen".equals(stringExtra2)) {
                this.f15341o2 = 1;
            } else if ("edge".equals(stringExtra2)) {
                this.f15341o2 = 2;
            }
        }
        if (this.f15337m2 == 4 && intent.hasExtra("tooltype") && "edge".equals(intent.getStringExtra("tooltype"))) {
            this.f15341o2 = 2;
        }
        this.f15343p2 = DeviceUtils.m6318i(this.f15316b);
        StringBuilder sbM8501r = AbstractC2834b.m8501r("initializeBeforeShowWindow : From = ", stringExtra, "(");
        sbM8501r.append(this.f15337m2);
        sbM8501r.append("), mInitialOrientation = ");
        sbM8501r.append(this.f15343p2);
        Log.m6501a("ScreenWriterActivity", sbM8501r.toString());
        boolean z11 = Rune.f13000E0 && intent.getBooleanExtra("isEditingLongScreenshot", false);
        this.f15345q2 = z11;
        int i12 = this.f15337m2;
        if ((i12 != 1 || z11) && i12 != 4 && i12 != 3) {
            z9 = false;
        }
        this.f15362y2 = z9;
        if (i12 == 3 || i12 == 4 || z9) {
            String stringExtra3 = intent.getStringExtra("origin");
            if (stringExtra3 != null) {
                stringExtra3.equals("screenWrite");
            }
            overridePendingTransition(R.anim.fadein_ani, 0);
        }
        this.f15335l2 = intent.getBooleanExtra("canScrollCapture", false);
        this.f15316b.sendBroadcast(new Intent("com.android.server.smartclip.GAC_SELECTED"));
        this.f15316b.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
        this.f15316b.sendBroadcast(new Intent("com.samsung.android.bixby.intent.action.CLOSE_BIXBY_VOICE"));
        Bundle bundleExtra = intent.getBundleExtra("webData");
        if (bundleExtra != null) {
            this.f15312Z = (SmartClipDataExtractor.WebData) bundleExtra.getParcelable("webData");
        }
        Log.m6505e(getApplicationContext());
    }

    /* JADX INFO: renamed from: t */
    public final void m7498t() {
        CropLayerView cropLayerView;
        Log.m6501a("ScreenWriterActivity", "initializeSettingView");
        m7495q();
        SpenWritingView spenWritingView = this.f15282H;
        if (spenWritingView != null) {
            spenWritingView.setOnGenericMotionListener(this);
            this.f15282H.setZoomListener(this.f15328h3);
            this.f15282H.setOnTouchListener(this.f15279F3);
            this.f15282H.addOnLayoutChangeListener(this.f15348r3);
            ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(this, new SpenViewScaleGesture());
            this.f15330i3 = scaleGestureDetector;
            scaleGestureDetector.setQuickScaleEnabled(false);
        }
        boolean z9 = this.f15287J2;
        ViewOnHoverListenerC4748f viewOnHoverListenerC4748f = this.f15349s;
        if (!z9 && (cropLayerView = this.f15304U2) != null) {
            cropLayerView.setOnHoverListener(viewOnHoverListenerC4748f);
            return;
        }
        SpenWritingView spenWritingView2 = this.f15282H;
        if (spenWritingView2 != null) {
            spenWritingView2.setOnHoverListener(viewOnHoverListenerC4748f);
        }
    }

    /* JADX INFO: renamed from: u */
    public final boolean m7499u() {
        SPenPageDocHelper sPenPageDocHelper;
        RevealImageView revealImageView;
        return (!this.f15364z2 || this.f15282H == null || (sPenPageDocHelper = this.f15291L) == null || sPenPageDocHelper.f15582k <= 0 || sPenPageDocHelper.f15581j <= 0 || (revealImageView = this.f15315a3) == null || revealImageView.getImageBitmap() == null) ? false : true;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m7500v() {
        CropLayerView cropLayerView = this.f15304U2;
        if (cropLayerView == null) {
            return false;
        }
        if (cropLayerView.f15554p2 != null && !cropLayerView.f15553o2.isEmpty()) {
            return true;
        }
        ArrayDeque arrayDeque = this.f15304U2.f15554p2;
        return (arrayDeque == null || arrayDeque.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m7501w() {
        SpenPageDoc spenPageDoc;
        SPenPageDocHelper sPenPageDocHelper = this.f15291L;
        if (sPenPageDocHelper == null || (spenPageDoc = sPenPageDocHelper.f15575d) == null) {
            return false;
        }
        return spenPageDoc.isUndoable() || sPenPageDocHelper.f15575d.isRedoable();
    }

    /* JADX INFO: renamed from: x */
    public final boolean m7502x(int i11) {
        return (i11 != 3 || !this.f15335l2 || isInMultiWindowMode() || m7501w() || DeviceUtils.m6323k0(this.f15316b)) ? false : true;
    }

    /* JADX INFO: renamed from: y */
    public final void m7503y(boolean z9) {
        File file = new File(this.f15316b.getFilesDir().getAbsolutePath() + File.separator + Environment.DIRECTORY_DCIM);
        if (!file.exists() && !file.mkdir()) {
            Log.m6502b("ScreenWriterActivity", "loadFile : make directory failed : " + file.getAbsolutePath());
            return;
        }
        this.f15354u2 = null;
        String str = this.f15299Q;
        boolean z11 = this.f15287J2;
        int i11 = this.f15337m2;
        ScreenWriterUtils screenWriterUtils = ScreenWriterUtils.f15653a;
        LoadFileTask loadFileTask = new LoadFileTask(str, file, z11, i11 == 2);
        this.f15354u2 = loadFileTask;
        loadFileTask.f15455g = new C251412(z9);
        loadFileTask.execute(new Object[0]);
    }

    /* JADX INFO: renamed from: z */
    public final void m7504z(RectF rectF) {
        ToolbarController toolbarController = this.f15324f;
        toolbarController.getClass();
        toolbarController.f15608Q = (int) rectF.top;
        toolbarController.f15607M = (int) rectF.bottom;
        toolbarController.m7577t(true);
    }
}
