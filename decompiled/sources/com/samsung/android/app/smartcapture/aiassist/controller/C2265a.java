package com.samsung.android.app.smartcapture.aiassist.controller;

import af.ViewOnClickListenerC0248f;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.C0436e0;
import androidx.lifecycle.AbstractC0568v0;
import androidx.lifecycle.C0561s;
import androidx.room.C0624a0;
import aq.C0731e;
import com.samsung.android.aicraft.support.IaStatus;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.bixby.BixbyResponseServiceManager;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualActionController;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleType;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleView;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.button.TranslateButtonClickListener;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.CapsuleCreationManager;
import com.samsung.android.app.smartcapture.aiassist.controller.display.DisplayStateManager$displayListener$1;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.GestureState;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.LongPressGestureHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.SelectGestureHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.TouchGestureScrollHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow;
import com.samsung.android.app.smartcapture.aiassist.controller.screenentity.BarcodeEntityHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.screenentity.HeroEntityHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.screenentity.MultimodalEntityHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.screenentity.NamedTextEntityHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.screenentity.ScreenEntityHandlerFactory;
import com.samsung.android.app.smartcapture.aiassist.controller.screenentity.ScreenEntityProcessor;
import com.samsung.android.app.smartcapture.aiassist.controller.screenentity.TextEntityHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.LongPressStrategyFactory;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.ObjectLongPressProcessor;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.ObjectLongPressProcessorCallback;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.ObjectLongPressProcessorDependencies;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.SelectionHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.TextLongPressProcessor;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryRectController;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropHandlerViewController;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropHandlerViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.TextDragAndDropListener;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.TextHandlerState;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.TextHandlerTouchListener;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.TextHandlerTouchListenerContext;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.TextSelectionChangeListener;
import com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateObserver;
import com.samsung.android.app.smartcapture.aiassist.controller.state.ScreenCaptureState;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.util.InitializeUtils;
import com.samsung.android.app.smartcapture.aiassist.controller.window.AiSelectWindowImageManager;
import com.samsung.android.app.smartcapture.aiassist.controller.window.AiSelectWindowManager;
import com.samsung.android.app.smartcapture.aiassist.controller.window.AiSelectWindowStateManager;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectMainLayoutBinding;
import com.samsung.android.app.smartcapture.aiassist.logging.AiCraftLoggingManager;
import com.samsung.android.app.smartcapture.aiassist.logging.DelayedSALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.logging.SALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.logging.aicraft.AiCraftLogger;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.aiassist.p061vi.AiSelectAnimator;
import com.samsung.android.app.smartcapture.aiassist.p061vi.OverlayConfigs;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.CircleRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.shader.CircleShader;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.DimensionUtilsKt;
import com.samsung.android.app.smartcapture.aiassist.receiver.LangPackDownloadReceiver;
import com.samsung.android.app.smartcapture.aiassist.receiver.SmartSelectCloseReceiver;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindImageProvider;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindPolicyManager;
import com.samsung.android.app.smartcapture.aiassist.util.BroadcastReceiverUtil;
import com.samsung.android.app.smartcapture.aiassist.util.FocusStrokeUtil;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayView;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.ScreenAiEngineIAManager;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.reflections.MultiWindowManagerReflection;
import com.samsung.android.app.smartcapture.baseutil.textextraction.TextExtractionDrawHelperWrapper;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.StatusBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.livetranslation.text.RunnableC2794a;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.p071ai.translation.C3058g;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.sec.spac.core.data.local.p075db.dao.C3341b0;
import dj.C4001e;
import fj.RunnableC4750h;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;
import p083d4.C3899n1;
import p127eq.C4291c;
import p131ey.C4410q1;
import p191hb.C5374f;
import p210i4.AbstractC5631e;
import p210i4.AbstractC5638l;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p261kb.RunnableC6343c;
import p426rm.C8956d;
import p434ry.C9275a1;
import p522w9.AbstractC11267qe;
import p526wg.C11449a;
import p526wg.C11450b;
import p526wg.C11452d;
import p526wg.RunnableC11451c;
import p574y4.C12266a;
import q00.AbstractC8471a;
import th.RunnableC9794b;

/* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.controller.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2265a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AiAssistSmartSelectActivity f10699a;

    public /* synthetic */ C2265a(AiAssistSmartSelectActivity aiAssistSmartSelectActivity) {
        this.f10699a = aiAssistSmartSelectActivity;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x039d  */
    /* JADX WARN: Code duplicated, block: B:109:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:111:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:113:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:114:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:117:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:124:0x040f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0437  */
    /* JADX WARN: Code duplicated, block: B:129:0x0447  */
    /* JADX WARN: Code duplicated, block: B:131:0x0457  */
    /* JADX WARN: Code duplicated, block: B:133:0x0465  */
    /* JADX WARN: Code duplicated, block: B:135:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:137:0x0520  */
    /* JADX WARN: Code duplicated, block: B:147:0x056e  */
    /* JADX WARN: Code duplicated, block: B:150:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:152:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:154:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:157:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:159:0x0622  */
    /* JADX WARN: Code duplicated, block: B:161:0x0639  */
    /* JADX WARN: Code duplicated, block: B:163:0x0647  */
    /* JADX WARN: Code duplicated, block: B:165:0x065d  */
    /* JADX WARN: Code duplicated, block: B:167:0x066b  */
    /* JADX WARN: Code duplicated, block: B:169:0x0678  */
    /* JADX WARN: Code duplicated, block: B:171:0x0684  */
    /* JADX WARN: Code duplicated, block: B:173:0x0688  */
    /* JADX WARN: Code duplicated, block: B:175:0x068e  */
    /* JADX WARN: Code duplicated, block: B:176:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:179:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:181:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:183:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:186:0x0717  */
    /* JADX WARN: Code duplicated, block: B:188:0x071b  */
    /* JADX WARN: Code duplicated, block: B:190:0x072a  */
    /* JADX WARN: Code duplicated, block: B:192:0x0730  */
    /* JADX WARN: Code duplicated, block: B:194:0x0776  */
    /* JADX WARN: Code duplicated, block: B:196:0x077a  */
    /* JADX WARN: Code duplicated, block: B:198:0x0797  */
    /* JADX WARN: Code duplicated, block: B:200:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:202:0x0832  */
    /* JADX WARN: Code duplicated, block: B:204:0x0836  */
    /* JADX WARN: Code duplicated, block: B:206:0x083c  */
    /* JADX WARN: Code duplicated, block: B:208:0x0853  */
    /* JADX WARN: Code duplicated, block: B:210:0x0857  */
    /* JADX WARN: Code duplicated, block: B:212:0x0861  */
    /* JADX WARN: Code duplicated, block: B:214:0x0869  */
    /* JADX WARN: Code duplicated, block: B:216:0x08d5  */
    /* JADX WARN: Code duplicated, block: B:218:0x08ea  */
    /* JADX WARN: Code duplicated, block: B:220:0x0926  */
    /* JADX WARN: Code duplicated, block: B:222:0x097a  */
    /* JADX WARN: Code duplicated, block: B:225:0x098a  */
    /* JADX WARN: Code duplicated, block: B:231:0x09a1  */
    /* JADX WARN: Code duplicated, block: B:234:0x09ab  */
    /* JADX WARN: Code duplicated, block: B:236:0x09af  */
    /* JADX WARN: Code duplicated, block: B:243:0x09f6  */
    /* JADX WARN: Code duplicated, block: B:244:0x09fc  */
    /* JADX WARN: Code duplicated, block: B:248:0x0a0e  */
    /* JADX WARN: Code duplicated, block: B:250:0x0a18  */
    /* JADX WARN: Code duplicated, block: B:252:0x0a26  */
    /* JADX WARN: Code duplicated, block: B:253:0x0a32  */
    /* JADX WARN: Code duplicated, block: B:256:0x0a4d  */
    /* JADX WARN: Code duplicated, block: B:264:0x0a6a  */
    /* JADX WARN: Code duplicated, block: B:266:0x0ab3  */
    /* JADX WARN: Code duplicated, block: B:268:0x0ab7  */
    /* JADX WARN: Code duplicated, block: B:270:0x0ae1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:271:0x0ae3  */
    /* JADX WARN: Code duplicated, block: B:277:0x0bbe  */
    /* JADX WARN: Code duplicated, block: B:278:0x0bc3  */
    /* JADX WARN: Code duplicated, block: B:285:0x0bdd  */
    /* JADX WARN: Code duplicated, block: B:287:0x0be1  */
    /* JADX WARN: Code duplicated, block: B:289:0x0c18  */
    /* JADX WARN: Code duplicated, block: B:291:0x0c20  */
    /* JADX WARN: Code duplicated, block: B:293:0x0c26  */
    /* JADX WARN: Code duplicated, block: B:295:0x0c2c  */
    /* JADX WARN: Code duplicated, block: B:298:0x0c37  */
    /* JADX WARN: Code duplicated, block: B:300:0x0c3f  */
    /* JADX WARN: Code duplicated, block: B:302:0x0c47  */
    /* JADX WARN: Code duplicated, block: B:304:0x0c4d  */
    /* JADX WARN: Code duplicated, block: B:306:0x0c55  */
    /* JADX WARN: Code duplicated, block: B:308:0x0c5b  */
    /* JADX WARN: Code duplicated, block: B:310:0x0c63  */
    /* JADX WARN: Code duplicated, block: B:312:0x0c69  */
    /* JADX WARN: Code duplicated, block: B:314:0x0c71  */
    /* JADX WARN: Code duplicated, block: B:316:0x0c77  */
    /* JADX WARN: Code duplicated, block: B:318:0x0c7f  */
    /* JADX WARN: Code duplicated, block: B:320:0x0c85  */
    /* JADX WARN: Code duplicated, block: B:322:0x0c8b  */
    /* JADX WARN: Code duplicated, block: B:324:0x0c91  */
    /* JADX WARN: Code duplicated, block: B:326:0x0c97  */
    /* JADX WARN: Code duplicated, block: B:328:0x0c9d  */
    /* JADX WARN: Code duplicated, block: B:330:0x0ca3  */
    /* JADX WARN: Code duplicated, block: B:332:0x0ca9  */
    /* JADX WARN: Code duplicated, block: B:334:0x0cb1  */
    /* JADX WARN: Code duplicated, block: B:336:0x0cb9  */
    /* JADX WARN: Code duplicated, block: B:338:0x0cc1  */
    /* JADX WARN: Code duplicated, block: B:340:0x0cc9  */
    /* JADX WARN: Code duplicated, block: B:342:0x0cd1  */
    /* JADX WARN: Code duplicated, block: B:344:0x0cd7  */
    /* JADX WARN: Code duplicated, block: B:346:0x0cdf  */
    /* JADX WARN: Code duplicated, block: B:348:0x0ce5  */
    /* JADX WARN: Code duplicated, block: B:350:0x0ceb  */
    /* JADX WARN: Code duplicated, block: B:352:0x0cf1  */
    /* JADX WARN: Code duplicated, block: B:354:0x0cf7  */
    /* JADX WARN: Code duplicated, block: B:356:0x0cfd  */
    /* JADX WARN: Code duplicated, block: B:358:0x0d05  */
    /* JADX WARN: Code duplicated, block: B:360:0x0d0d  */
    /* JADX WARN: Code duplicated, block: B:362:0x0d13  */
    /* JADX WARN: Code duplicated, block: B:364:0x0d19  */
    /* JADX WARN: Code duplicated, block: B:366:0x0d1f  */
    /* JADX WARN: Code duplicated, block: B:368:0x0d27  */
    /* JADX WARN: Code duplicated, block: B:370:0x0d2d  */
    /* JADX WARN: Code duplicated, block: B:372:0x0d33  */
    /* JADX WARN: Code duplicated, block: B:374:0x0d39  */
    /* JADX WARN: Code duplicated, block: B:376:0x0d3f  */
    /* JADX WARN: Code duplicated, block: B:378:0x0d45  */
    /* JADX WARN: Code duplicated, block: B:380:0x0d4b  */
    /* JADX WARN: Code duplicated, block: B:382:0x0d51  */
    /* JADX WARN: Code duplicated, block: B:384:0x0d57  */
    /* JADX WARN: Code duplicated, block: B:386:0x0d5d  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2;
        LiveScrollWindow liveScrollWindow;
        LiveScrollWindow liveScrollWindow2;
        OverlayViewController overlayViewController;
        Object objM20541a;
        String str;
        Integer num;
        int i11;
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding;
        ScreenBoundaryInfo screenBoundaryInfo;
        ScreenBoundaryInfo screenBoundaryInfo2;
        Configuration.AiSelectConfiguration aiSelectConfiguration;
        float fM6805k0;
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding2;
        OverlayViewController overlayViewController2;
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding3;
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding4;
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding5;
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding6;
        ShapeDrawable shapeDrawable;
        ShapeDrawable shapeDrawable2;
        ShapeDrawable shapeDrawable3;
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding7;
        final FrameLayout frameLayout;
        Context applicationContext;
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding8;
        SelectionHandler selectionHandlerM5602T;
        CropBoundaryRectController cropBoundaryRectController;
        OverlayViewController overlayViewController3;
        TranslateButtonClickListener translateButtonClickListener;
        HeroHighlighter heroHighlighter;
        CropBoundaryHolder cropBoundaryHolder;
        TextExtractionViewModel textExtractionViewModelM5603U;
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding9;
        FrameLayout mainRootView;
        OverlayViewController overlayViewController4;
        CropBoundaryRectController cropBoundaryRectController2;
        TextExtractionViewModel textExtractionViewModelM5603U2;
        Bitmap bitmapM5601S;
        TextExtractionViewHelper textExtractionViewHelper;
        TextExtractionViewHelper textExtractionViewHelper2;
        TextExtractionDrawHelperWrapper textExtractionDrawHelperWrapper;
        TextSelectionChangeListener textSelectionChangeListener;
        TextHandlerTouchListener textHandlerTouchListener;
        TextExtractionViewHelper textExtractionViewHelper3;
        TextExtractionDrawHelperWrapper textExtractionDrawHelperWrapper2;
        CropBoundaryRectController cropBoundaryRectController3;
        LongPressStrategyFactory longPressStrategyFactory;
        CropBoundaryRectController cropBoundaryRectController4;
        LongPressGestureHandler longPressGestureHandlerM5598P;
        CropHandlerViewModel cropHandlerViewModelM5592J;
        CapsuleUiViewModel capsuleUiViewModelM5591I;
        TextLongPressProcessor textLongPressProcessor;
        ObjectLongPressProcessor objectLongPressProcessor;
        TextButtonToggleController textButtonToggleController;
        Context applicationContext2;
        TextExtractionViewModel textExtractionViewModelM5603U3;
        CropHandlerViewModel cropHandlerViewModelM5592J2;
        CapsuleUiViewModel capsuleUiViewModelM5591I2;
        CropBoundaryRectController cropBoundaryRectController5;
        CapsuleUiViewModel capsuleUiViewModelM5591I3;
        Bitmap bitmapM5601S2;
        ScreenAiViewModel screenAiViewModelM5600R;
        TextExtractionViewModel textExtractionViewModelM5603U4;
        ObjectCaptureViewModel objectCaptureViewModelM5599Q;
        CropBoundaryHolder cropBoundaryHolder2;
        boolean z9;
        TextButtonToggleController textButtonToggleController2;
        TranslateButtonClickListener translateButtonClickListener2;
        OverlayViewController overlayViewController5;
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding10;
        ScreenEntityProcessor screenEntityProcessor;
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding11;
        TextExtractionViewModel textExtractionViewModelM5603U5;
        ContextualActionController contextualActionController;
        CapsuleUiViewModel capsuleUiViewModelM5591I4;
        HeroHighlighter heroHighlighter2;
        TouchGestureScrollHandler touchGestureScrollHandler;
        Context baseContext;
        CapsuleUiViewModel capsuleUiViewModelM5591I5;
        CropHandlerViewModel cropHandlerViewModelM5592J3;
        CropBoundaryRectController cropBoundaryRectController6;
        SelectGestureHandler selectGestureHandler;
        long jCurrentTimeMillis;
        OverlayViewController overlayViewController6;
        boolean z11;
        OverlayViewController overlayViewController7;
        final int i12;
        AiCraftLoggingManager aiCraftLoggingManager;
        Bitmap bitmapM5601S3;
        ScreenEntityProcessor screenEntityProcessor2;
        AiSelectStateHandler.Factory factory;
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding12;
        AiSelectStateHandler aiSelectStateHandlerCreate;
        AiSelectStateObserver aiSelectStateObserver;
        List listM6023a;
        int size;
        ContextualActionController contextualActionController2;
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding13;
        ContextualCapsuleAdaptor contextualCapsuleAdaptor;
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding14;
        OverlayViewController overlayViewController8;
        AiCraftLogger aiCraftLogger;
        LoggerBase loggerBase;
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding15;
        int i13;
        SelectionHandler selectionHandlerM5602T2;
        RunnableC6343c runnableC6343c;
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding16;
        OverlayViewController overlayViewController9;
        int iIntValue;
        String str2;
        final AiAssistSmartSelectActivity aiAssistSmartSelectActivity = this.f10699a;
        ScreenCaptureState state = (ScreenCaptureState) obj;
        AiAssistSmartSelectActivity.Companion companion = AiAssistSmartSelectActivity.f10317q4;
        AbstractC6405j.m14278f(state, "state");
        if (state instanceof ScreenCaptureState.Initialized) {
            obj2 = null;
        } else {
            int i14 = 2;
            if (state instanceof ScreenCaptureState.OnSuccess) {
                ScreenCaptureState.OnSuccess onSuccess = (ScreenCaptureState.OnSuccess) state;
                Bitmap bitmap = onSuccess.f11829a;
                AbstractC6405j.m14278f(bitmap, "<set-?>");
                aiAssistSmartSelectActivity.f10383g3 = bitmap;
                aiAssistSmartSelectActivity.m5602T().f11635w = onSuccess.f11829a;
                aiAssistSmartSelectActivity.m5603U().f11876L = true;
                BixbyResponseServiceManager bixbyResponseServiceManager = aiAssistSmartSelectActivity.f10417z3;
                if (bixbyResponseServiceManager == null) {
                    AbstractC6405j.m14283k("bixbyResponseServiceManager");
                    throw null;
                }
                Bitmap bitmap2 = onSuccess.f11829a;
                AbstractC6405j.m14278f(bitmap2, "bitmap");
                bixbyResponseServiceManager.f10216e = bitmap2;
                LoggerBase loggerBase2 = aiAssistSmartSelectActivity.f10412x2;
                C11450b c11450b = aiAssistSmartSelectActivity.f10350P3;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                AiAssistSmartSelectActivity.f10318r4 = aiAssistSmartSelectActivity;
                ScreenBoundaryInfo.f11993o.getClass();
                ScreenBoundaryInfo.f11996r = null;
                Context applicationContext3 = aiAssistSmartSelectActivity.getApplicationContext();
                Display display = aiAssistSmartSelectActivity.f10366X3;
                if (display == null) {
                    display = null;
                }
                ScreenBoundaryInfo screenBoundaryInfo3 = ScreenBoundaryInfo.f11996r;
                if (screenBoundaryInfo3 == null) {
                    screenBoundaryInfo3 = new ScreenBoundaryInfo(applicationContext3, display);
                    ScreenBoundaryInfo.f11996r = screenBoundaryInfo3;
                }
                aiAssistSmartSelectActivity.f10324C3 = screenBoundaryInfo3;
                AiCraftLoggingManager.Companion companion2 = AiCraftLoggingManager.f11962c;
                Context applicationContext4 = aiAssistSmartSelectActivity.getApplicationContext();
                companion2.getClass();
                aiAssistSmartSelectActivity.f10381f3 = AiCraftLoggingManager.Companion.m5959a(applicationContext4);
                SelectionHandler selectionHandlerM5602T3 = aiAssistSmartSelectActivity.m5602T();
                ScreenBoundaryInfo screenBoundaryInfo4 = aiAssistSmartSelectActivity.f10324C3;
                if (screenBoundaryInfo4 == null) {
                    AbstractC6405j.m14283k("screenBoundaryInfo");
                    throw null;
                }
                selectionHandlerM5602T3.f11622j = screenBoundaryInfo4;
                ScreenAiEngineIAManager screenAiEngineIAManagerM6207a = ScreenAiEngineIAManager.f12857k.m6207a(aiAssistSmartSelectActivity.getApplicationContext());
                screenAiEngineIAManagerM6207a.f12859e = aiAssistSmartSelectActivity.f10410w2;
                screenAiEngineIAManagerM6207a.f12863i = true;
                OverlayConfigs.f12500a.getClass();
                OverlayConfigs.f12504e = DimensionUtilsKt.m6136a(22.0f);
                OverlayConfigs.f12505f = DimensionUtilsKt.m6136a(1.0f);
                OverlayConfigs.f12506g = DimensionUtilsKt.m6136a(22.0f);
                OverlayConfigs.f12507h = DimensionUtilsKt.m6136a(22.0f);
                OverlayConfigs.f12508i = DimensionUtilsKt.m6136a(2.0f);
                OverlayConfigs.f12509j = DimensionUtilsKt.m6136a(5.0f);
                OverlayConfigs.f12510k = DimensionUtilsKt.m6136a(6.0f);
                OverlayConfigs.f12511l = DimensionUtilsKt.m6136a(10.0f);
                OverlayConfigs.f12512m = DimensionUtilsKt.m6136a(8.0f);
                OverlayConfigs.f12513n = DimensionUtilsKt.m6136a(10.0f);
                OverlayConfigs.f12514o = DimensionUtilsKt.m6136a(5.0f);
                OverlayConfigs.f12515p = DimensionUtilsKt.m6136a(4.0f);
                OverlayConfigs.f12516q = DimensionUtilsKt.m6136a(15.0f);
                OverlayConfigs.f12517r = DimensionUtilsKt.m6136a(7.0f);
                Intent intent = new Intent("com.sec.android.launcher.action.EDGE_HANDLE_STATE");
                intent.putExtra("isShow", true);
                aiAssistSmartSelectActivity.getApplicationContext().sendBroadcast(intent);
                try {
                    new MultiWindowManagerReflection();
                    objM20541a = Boolean.valueOf(MultiWindowManagerReflection.m6580s());
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                }
                Boolean bool = Boolean.FALSE;
                boolean z12 = objM20541a instanceof C6864m;
                Object obj3 = objM20541a;
                if (z12) {
                    obj3 = bool;
                }
                aiAssistSmartSelectActivity.f10367Y2 = ((Boolean) obj3).booleanValue();
                AiSelectWindowManager aiSelectWindowManager = aiAssistSmartSelectActivity.f10342L3;
                if (aiSelectWindowManager == null) {
                    AbstractC6405j.m14283k("aiSelectWindowManager");
                    throw null;
                }
                aiSelectWindowManager.m5955a();
                AiSelectWindowManager aiSelectWindowManager2 = aiAssistSmartSelectActivity.f10342L3;
                if (aiSelectWindowManager2 == null) {
                    AbstractC6405j.m14283k("aiSelectWindowManager");
                    throw null;
                }
                Window window = aiAssistSmartSelectActivity.getWindow();
                AbstractC6405j.m14277e(window, "getWindow(...)");
                AiSelectWindowStateManager aiSelectWindowStateManager = aiSelectWindowManager2.f11931d;
                C4410q1 windowState = aiSelectWindowManager2.f11929b;
                aiSelectWindowStateManager.getClass();
                AbstractC6405j.m14278f(windowState, "windowState");
                InitializeUtils.f11908a.getClass();
                InitializeUtils.m5950a(window);
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity2 = aiSelectWindowStateManager.f11934a;
                List listM6346w = DeviceUtils.m6346w(aiAssistSmartSelectActivity2, 20);
                if (listM6346w != null && !listM6346w.isEmpty()) {
                    Display display2 = aiAssistSmartSelectActivity2.getDisplay();
                    Iterator it = listM6346w.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = "screenBoundaryInfo";
                            num = null;
                            break;
                        }
                        ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) it.next();
                        if (runningTaskInfo.taskId != aiAssistSmartSelectActivity2.getTaskId() && runningTaskInfo.isVisible() && display2 != null) {
                            try {
                                iIntValue = ((Integer) ActivityManager.RunningTaskInfo.class.getField("displayId").get(runningTaskInfo)).intValue();
                            } catch (Exception e2) {
                                Log.m6502b("DeviceUtils", "getTaskDisplayId: " + e2.getMessage());
                                iIntValue = -1;
                            }
                            if (iIntValue == display2.getDisplayId()) {
                                ActivityManager.TaskDescription taskDescription = runningTaskInfo.taskDescription;
                                if (taskDescription != null) {
                                    String[] strArr = {"getTopOpaqueSystemBarsAppearance", "getSystemBarsAppearance"};
                                    str = "screenBoundaryInfo";
                                    int i15 = 0;
                                    while (true) {
                                        if (i15 < i14) {
                                            str2 = strArr[i15];
                                            try {
                                                try {
                                                    num = (Integer) taskDescription.getClass().getMethod(str2, null).invoke(taskDescription, null);
                                                    break;
                                                } catch (Exception e11) {
                                                    e = e11;
                                                    Exception exc = e;
                                                    StringBuilder sbM8501r = AbstractC2834b.m8501r("getSystemBarsAppearance: ", str2, " failed by ");
                                                    sbM8501r.append(exc.getMessage());
                                                    Log.m6502b("DeviceUtils", sbM8501r.toString());
                                                    i15++;
                                                    i14 = 2;
                                                }
                                            } catch (Exception e12) {
                                                e = e12;
                                            }
                                        }
                                        Exception exc2 = e;
                                        StringBuilder sbM8501r2 = AbstractC2834b.m8501r("getSystemBarsAppearance: ", str2, " failed by ");
                                        sbM8501r2.append(exc2.getMessage());
                                        Log.m6502b("DeviceUtils", sbM8501r2.toString());
                                        i15++;
                                        i14 = 2;
                                    }
                                    Log.m6501a("DeviceUtils", "getTopMostSystemBarsAppearance() : " + runningTaskInfo.topActivity + ", appearance = " + num);
                                    break;
                                }
                                str = "screenBoundaryInfo";
                                num = null;
                                Log.m6501a("DeviceUtils", "getTopMostSystemBarsAppearance() : " + runningTaskInfo.topActivity + ", appearance = " + num);
                                break;
                            }
                        }
                    }
                } else {
                    str = "screenBoundaryInfo";
                    num = null;
                    break;
                }
                if (num != null) {
                    int iIntValue2 = num.intValue();
                    WindowInsetsController insetsController = aiAssistSmartSelectActivity2.getWindow().getInsetsController();
                    if (insetsController != null) {
                        insetsController.setSystemBarsAppearance(iIntValue2 & 16, 16);
                    }
                }
                aiAssistSmartSelectActivity2.requestWindowFeature(1);
                View rootView = window.getDecorView().getRootView();
                C3058g c3058g = new C3058g(window, aiSelectWindowStateManager, windowState, 9);
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                AbstractC3880h0.m11279i(rootView, c3058g);
                AiSelectWindowManager aiSelectWindowManager3 = aiAssistSmartSelectActivity.f10342L3;
                if (aiSelectWindowManager3 == null) {
                    AbstractC6405j.m14283k("aiSelectWindowManager");
                    throw null;
                }
                Bitmap bitmapM5601S4 = aiAssistSmartSelectActivity.m5601S();
                boolean z13 = DeviceUtils.m6307c0(aiSelectWindowManager3.f11928a.getWindow().getContext()) && !StatusBarUtils.m6749b();
                AiSelectWindowImageManager aiSelectWindowImageManager = aiSelectWindowManager3.f11932e;
                aiSelectWindowImageManager.getClass();
                LoggerBase loggerBase3 = aiSelectWindowImageManager.f11927b;
                loggerBase3.m6514d("Add background window : Start", new Object[0]);
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity3 = aiSelectWindowImageManager.f11926a;
                View viewInflate = LayoutInflater.from(aiAssistSmartSelectActivity3.getBaseContext()).inflate(R.layout.ai_select_main_background_layout, (ViewGroup) null);
                AbstractC6405j.m14276d(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
                FrameLayout frameLayout2 = (FrameLayout) viewInflate;
                ((ImageView) frameLayout2.findViewById(R.id.background_view)).setImageDrawable(new BitmapDrawable(bitmapM5601S4));
                if (z13) {
                    i11 = 1;
                    new C3899n1(aiAssistSmartSelectActivity3.getWindow(), new C5374f(aiAssistSmartSelectActivity3.getWindow().getDecorView())).f20465a.hide(1 & (-9));
                } else {
                    i11 = 1;
                }
                WindowManager.LayoutParams attributes = aiAssistSmartSelectActivity3.getWindow().getAttributes();
                attributes.type = i11;
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(attributes.type, attributes.flags | 16);
                if (!StatusBarUtils.m6749b()) {
                    layoutParams.flags |= SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
                }
                layoutParams.layoutInDisplayCutoutMode = attributes.layoutInDisplayCutoutMode;
                layoutParams.format = -3;
                InitializeUtils.f11908a.getClass();
                InitializeUtils.m5952c(layoutParams);
                if (aiAssistSmartSelectActivity3.isFinishing() || aiAssistSmartSelectActivity3.isDestroyed()) {
                    loggerBase3.mo6510b("BackgroundWindowValidation: Activity is not running, so not adding the background window.", new Object[0]);
                } else {
                    Window window2 = aiAssistSmartSelectActivity3.getWindow();
                    if (window2 == null) {
                        loggerBase3.mo6510b("BackgroundWindowValidation: Activity window is null", new Object[0]);
                    } else {
                        View viewPeekDecorView = window2.peekDecorView();
                        if (viewPeekDecorView == null) {
                            loggerBase3.mo6510b("BackgroundWindowValidation: Decor view is null - window may not be attached", new Object[0]);
                        } else {
                            if (viewPeekDecorView.getWindowToken() != null) {
                                loggerBase3.mo6509a("BackgroundWindowValidation: We expected that Window Token is null, but window token is exist whatever we don't initialize decor view.", new Object[0]);
                            }
                            aiAssistSmartSelectActivity3.getWindow().getWindowManager().addView(frameLayout2, layoutParams);
                            loggerBase3.m6514d("Add background window : Done", new Object[0]);
                        }
                        aiAssistSmartSelectActivity.f10331G2 = frameLayout2;
                        DataBinderMapperImpl dataBinderMapperImpl = AbstractC5631e.f25691a;
                        aiAssistSmartSelectActivity.setContentView(R.layout.ai_select_main_layout);
                        AbstractC5638l abstractC5638lM13149b = AbstractC5631e.m13149b((ViewGroup) aiAssistSmartSelectActivity.getWindow().getDecorView().findViewById(android.R.id.content), 0, R.layout.ai_select_main_layout);
                        AbstractC6405j.m14277e(abstractC5638lM13149b, "setContentView(...)");
                        aiAssistSmartSelectActivity.f10377d3 = (AiSelectMainLayoutBinding) abstractC5638lM13149b;
                        aiAssistSmartSelectActivity.m5590H();
                        aiSelectMainLayoutBinding = aiAssistSmartSelectActivity.f10377d3;
                        if (aiSelectMainLayoutBinding != null) {
                            AbstractC6405j.m14283k("binding");
                            throw null;
                        }
                        aiSelectMainLayoutBinding.m13167o(aiAssistSmartSelectActivity);
                        screenBoundaryInfo = aiAssistSmartSelectActivity.f10324C3;
                        if (screenBoundaryInfo != null) {
                            AbstractC6405j.m14283k(str);
                            throw null;
                        }
                        int i16 = screenBoundaryInfo.m5973c().bottom;
                        screenBoundaryInfo2 = aiAssistSmartSelectActivity.f10324C3;
                        if (screenBoundaryInfo2 != null) {
                            AbstractC6405j.m14283k(str);
                            throw null;
                        }
                        screenBoundaryInfo2.m5978h();
                        aiAssistSmartSelectActivity.m5594L().m5814b(aiAssistSmartSelectActivity);
                        aiAssistSmartSelectActivity.m5594L().f11293h = new C11450b(7, aiAssistSmartSelectActivity);
                        aiSelectConfiguration = aiAssistSmartSelectActivity.m5600R().f10562d;
                        if (aiSelectConfiguration != null) {
                            fM6805k0 = aiSelectConfiguration.m6805k0();
                        } else {
                            fM6805k0 = 0.0f;
                        }
                        aiAssistSmartSelectActivity.f10415y3 = DimensionUtilsKt.m6136a(fM6805k0);
                        aiAssistSmartSelectActivity.m5602T().f11633u = aiAssistSmartSelectActivity.f10415y3;
                        aiSelectMainLayoutBinding2 = aiAssistSmartSelectActivity.f10377d3;
                        if (aiSelectMainLayoutBinding2 != null) {
                            AbstractC6405j.m14283k("binding");
                            throw null;
                        }
                        OverlayView overlayView = aiSelectMainLayoutBinding2.f11950q2;
                        AbstractC6405j.m14275c(overlayView);
                        aiAssistSmartSelectActivity.f10391k3 = new OverlayViewController(overlayView);
                        if (aiAssistSmartSelectActivity.m5595M().f11325c && (overlayViewController9 = aiAssistSmartSelectActivity.f10391k3) != null) {
                            Point point = aiAssistSmartSelectActivity.m5595M().f11326d;
                            AbstractC6405j.m14278f(point, "point");
                            overlayViewController9.f12740f = point;
                        }
                        overlayViewController2 = aiAssistSmartSelectActivity.f10391k3;
                        if (overlayViewController2 != null) {
                            overlayViewController2.f12735a.post(new RunnableC4750h(6, overlayViewController2));
                        }
                        AiSelectUiViewModel aiSelectUiViewModelM5590H = aiAssistSmartSelectActivity.m5590H();
                        AbstractC0878d0.m2345C(AbstractC0568v0.m1523h(aiSelectUiViewModelM5590H), null, null, new AiSelectUiViewModel$showGuideIcon$1(aiAssistSmartSelectActivity, aiSelectUiViewModelM5590H, null), 3);
                        aiAssistSmartSelectActivity.m5602T().f11621i = aiAssistSmartSelectActivity.f10391k3;
                        aiSelectMainLayoutBinding3 = aiAssistSmartSelectActivity.f10377d3;
                        if (aiSelectMainLayoutBinding3 != null) {
                            AbstractC6405j.m14283k("binding");
                            throw null;
                        }
                        aiSelectMainLayoutBinding3.f11951r2.setOnContextualCapsuleShown(new C11449a(22, aiAssistSmartSelectActivity));
                        aiSelectMainLayoutBinding4 = aiAssistSmartSelectActivity.f10377d3;
                        if (aiSelectMainLayoutBinding4 != null) {
                            AbstractC6405j.m14283k("binding");
                            throw null;
                        }
                        aiSelectMainLayoutBinding4.f11951r2.setOnCloseRequested(new C11449a(23, aiAssistSmartSelectActivity));
                        aiSelectMainLayoutBinding5 = aiAssistSmartSelectActivity.f10377d3;
                        if (aiSelectMainLayoutBinding5 != null) {
                            AbstractC6405j.m14283k("binding");
                            throw null;
                        }
                        aiSelectMainLayoutBinding5.f11951r2.setOnEntityDrawn(new Function0() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                AiAssistSmartSelectActivity.Companion companion3 = AiAssistSmartSelectActivity.f10317q4;
                                AiSelectUiViewModel aiSelectUiViewModelM5590H2 = aiAssistSmartSelectActivity.m5590H();
                                aiSelectUiViewModelM5590H2.f10452f = true;
                                AbstractC0878d0.m2345C(AbstractC0568v0.m1523h(aiSelectUiViewModelM5590H2), null, null, new AiSelectUiViewModel$hideGuideIcon$1(aiSelectUiViewModelM5590H2, null), 3);
                                return Unit.f28134a;
                            }
                        });
                        aiSelectMainLayoutBinding6 = aiAssistSmartSelectActivity.f10377d3;
                        if (aiSelectMainLayoutBinding6 != null) {
                            AbstractC6405j.m14283k("binding");
                            throw null;
                        }
                        aiSelectMainLayoutBinding6.f11950q2.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity$initMainView$5
                            @Override // android.view.View.AccessibilityDelegate
                            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                                AbstractC6405j.m14278f(host, "host");
                                AbstractC6405j.m14278f(info, "info");
                                super.onInitializeAccessibilityNodeInfo(host, info);
                                info.setClickable(true);
                                info.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, aiAssistSmartSelectActivity.getString(R.string.acc_select_area)));
                            }
                        });
                        shapeDrawable = new ShapeDrawable(new OvalShape());
                        shapeDrawable.getPaint().setColor(aiAssistSmartSelectActivity.getResources().getColor(R.color.ai_select_close_button_bg, null));
                        shapeDrawable.getPaint().setShadowLayer(2.0f, 1.0f, 1.0f, aiAssistSmartSelectActivity.getResources().getColor(R.color.ai_select_close_button_first_drop_shadow_bg, null));
                        shapeDrawable2 = new ShapeDrawable(new OvalShape());
                        shapeDrawable2.getPaint().setColor(aiAssistSmartSelectActivity.getResources().getColor(R.color.ai_select_close_button_bg, null));
                        shapeDrawable2.getPaint().setShadowLayer(4.0f, 2.0f, 2.0f, aiAssistSmartSelectActivity.getResources().getColor(R.color.ai_select_close_button_second_drop_shadow_bg, null));
                        shapeDrawable3 = new ShapeDrawable(new OvalShape());
                        shapeDrawable3.getPaint().setColor(aiAssistSmartSelectActivity.getResources().getColor(R.color.ai_select_close_button_bg, null));
                        aiSelectMainLayoutBinding7 = aiAssistSmartSelectActivity.f10377d3;
                        if (aiSelectMainLayoutBinding7 != null) {
                            AbstractC6405j.m14283k("binding");
                            throw null;
                        }
                        frameLayout = aiSelectMainLayoutBinding7.f11947n2;
                        ViewHelper.m6754a(frameLayout);
                        frameLayout.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
                        frameLayout.setClipToOutline(true);
                        frameLayout.setLayerType(1, null);
                        frameLayout.setBackground(new LayerDrawable(new ShapeDrawable[]{shapeDrawable, shapeDrawable2, shapeDrawable3}));
                        frameLayout.setOnClickListener(new ViewOnClickListenerC0248f(24, aiAssistSmartSelectActivity));
                        if (NavigationBarUtils.m6736b(frameLayout.getContext()) == 2) {
                            ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
                            AbstractC6405j.m14276d(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
                            layoutParams3.setMarginEnd((int) frameLayout.getResources().getDimension(R.dimen.ai_select_close_button_phone_landscape_margin_right));
                            frameLayout.setLayoutParams(layoutParams3);
                        }
                        if (frameLayout.isLaidOut() || frameLayout.isLayoutRequested()) {
                            frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity$initCloseButton$lambda$3$$inlined$doOnLayout$1
                                @Override // android.view.View.OnLayoutChangeListener
                                public final void onLayoutChange(View view, int i17, int i18, int i19, int i21, int i22, int i23, int i24, int i25) {
                                    view.removeOnLayoutChangeListener(this);
                                    AiSelectMainLayoutBinding aiSelectMainLayoutBinding17 = aiAssistSmartSelectActivity.f10377d3;
                                    if (aiSelectMainLayoutBinding17 == null) {
                                        AbstractC6405j.m14283k("binding");
                                        throw null;
                                    }
                                    PreInteractionView preInteractionView = aiSelectMainLayoutBinding17.f11951r2;
                                    FrameLayout frameLayout3 = frameLayout;
                                    preInteractionView.setCloseButtonPosition(new Rect(frameLayout3.getLeft(), frameLayout3.getTop(), frameLayout3.getRight(), frameLayout3.getBottom()));
                                }
                            });
                        } else {
                            AiSelectMainLayoutBinding aiSelectMainLayoutBinding17 = aiAssistSmartSelectActivity.f10377d3;
                            if (aiSelectMainLayoutBinding17 == null) {
                                AbstractC6405j.m14283k("binding");
                                throw null;
                            }
                            aiSelectMainLayoutBinding17.f11951r2.setCloseButtonPosition(new Rect(frameLayout.getLeft(), frameLayout.getTop(), frameLayout.getRight(), frameLayout.getBottom()));
                        }
                        FocusStrokeUtil.m6088b(FocusStrokeUtil.f12431a, frameLayout);
                        AiSelectAnimator.f12476a.getClass();
                        Animation animationLoadAnimation = AnimationUtils.loadAnimation(frameLayout.getContext(), R.anim.scale);
                        animationLoadAnimation.setInterpolator(new PathInterpolator(0.2f, 0.2f, 0.0f, 1.2f));
                        frameLayout.startAnimation(animationLoadAnimation);
                        ContextualActionController contextualActionController3 = new ContextualActionController(aiAssistSmartSelectActivity, aiAssistSmartSelectActivity.m5600R(), c11450b);
                        aiAssistSmartSelectActivity.f10368Y3 = contextualActionController3;
                        contextualActionController3.f10229g = aiAssistSmartSelectActivity.m5601S();
                        applicationContext = aiAssistSmartSelectActivity.getApplicationContext();
                        aiSelectMainLayoutBinding8 = aiAssistSmartSelectActivity.f10377d3;
                        if (aiSelectMainLayoutBinding8 != null) {
                            AbstractC6405j.m14283k("binding");
                            throw null;
                        }
                        FrameLayout mainRootView2 = aiSelectMainLayoutBinding8.f11949p2;
                        AbstractC6405j.m14277e(mainRootView2, "mainRootView");
                        OverlayViewController overlayViewController10 = aiAssistSmartSelectActivity.f10391k3;
                        Window window3 = aiAssistSmartSelectActivity.getWindow();
                        AbstractC6405j.m14277e(window3, "getWindow(...)");
                        CropHandlerViewController cropHandlerViewController = new CropHandlerViewController(applicationContext, mainRootView2, overlayViewController10, window3);
                        cropHandlerViewController.f11692q = aiAssistSmartSelectActivity.f10358T3;
                        aiAssistSmartSelectActivity.f10393l3 = cropHandlerViewController;
                        aiAssistSmartSelectActivity.f10379e3 = new CropBoundaryRectController(aiAssistSmartSelectActivity.f10391k3, cropHandlerViewController, aiAssistSmartSelectActivity.m5592J());
                        selectionHandlerM5602T = aiAssistSmartSelectActivity.m5602T();
                        cropBoundaryRectController = aiAssistSmartSelectActivity.f10379e3;
                        if (cropBoundaryRectController != null) {
                            AbstractC6405j.m14283k("cropBoundaryRectController");
                            throw null;
                        }
                        selectionHandlerM5602T.f11623k = cropBoundaryRectController;
                        overlayViewController3 = aiAssistSmartSelectActivity.f10391k3;
                        if (overlayViewController3 != null) {
                            overlayViewController3.f12735a.setPointerIconResolver(new C11452d(0, aiAssistSmartSelectActivity));
                        }
                        translateButtonClickListener = aiAssistSmartSelectActivity.f10320A3;
                        if (translateButtonClickListener != null) {
                            AbstractC6405j.m14283k("translateButtonClickListener");
                            throw null;
                        }
                        TextExtractionViewModel textExtractionViewModelM5603U6 = aiAssistSmartSelectActivity.m5603U();
                        CropHandlerViewModel cropHandlerViewModelM5592J4 = aiAssistSmartSelectActivity.m5592J();
                        translateButtonClickListener.f10704d = textExtractionViewModelM5603U6;
                        translateButtonClickListener.f10705e = cropHandlerViewModelM5592J4;
                        loggerBase2.mo6511c(AbstractC8471a.m17547h(System.currentTimeMillis() - jCurrentTimeMillis2, "Handler initHandler done = "), new Object[0]);
                        heroHighlighter = aiAssistSmartSelectActivity.f10370Z3;
                        if (heroHighlighter != null) {
                            AbstractC6405j.m14283k("heroHighlighter");
                            throw null;
                        }
                        OverlayViewController overlayViewController11 = aiAssistSmartSelectActivity.f10391k3;
                        RunnableC11451c runnableC11451c = new RunnableC11451c(5, aiAssistSmartSelectActivity);
                        heroHighlighter.f10471b = overlayViewController11;
                        heroHighlighter.f10472c = runnableC11451c;
                        cropBoundaryHolder = aiAssistSmartSelectActivity.f10329F2;
                        textExtractionViewModelM5603U = aiAssistSmartSelectActivity.m5603U();
                        aiSelectMainLayoutBinding9 = aiAssistSmartSelectActivity.f10377d3;
                        if (aiSelectMainLayoutBinding9 != null) {
                            AbstractC6405j.m14283k("binding");
                            throw null;
                        }
                        mainRootView = aiSelectMainLayoutBinding9.f11949p2;
                        AbstractC6405j.m14277e(mainRootView, "mainRootView");
                        overlayViewController4 = aiAssistSmartSelectActivity.f10391k3;
                        cropBoundaryRectController2 = aiAssistSmartSelectActivity.f10379e3;
                        if (cropBoundaryRectController2 != null) {
                            AbstractC6405j.m14283k("cropBoundaryRectController");
                            throw null;
                        }
                        textExtractionViewModelM5603U.m5941l(aiAssistSmartSelectActivity, mainRootView, overlayViewController4, cropBoundaryRectController2, aiAssistSmartSelectActivity.f10329F2, AbstractC0568v0.m1521f(aiAssistSmartSelectActivity));
                        if (aiAssistSmartSelectActivity.m5603U().f11881Y != null) {
                            AbstractC6405j.m14283k("textExtraction");
                            throw null;
                        }
                        textExtractionViewModelM5603U2 = aiAssistSmartSelectActivity.m5603U();
                        bitmapM5601S = aiAssistSmartSelectActivity.m5601S();
                        textExtractionViewHelper = textExtractionViewModelM5603U2.f11878Q;
                        if (textExtractionViewHelper != null) {
                            AbstractC6405j.m14283k("textExtractionViewHelper");
                            throw null;
                        }
                        textExtractionViewHelper.f11848j.f12469g = new TextDragAndDropListener(c11450b);
                        textExtractionViewHelper2 = textExtractionViewModelM5603U2.f11878Q;
                        if (textExtractionViewHelper2 != null) {
                            AbstractC6405j.m14283k("textExtractionViewHelper");
                            throw null;
                        }
                        textExtractionViewHelper2.f11855q = new RunnableC9794b(0, c11450b);
                        textExtractionViewModelM5603U2.f11879V1 = bitmapM5601S;
                        if (textExtractionViewHelper2 != null) {
                            textExtractionViewHelper2.f11853o = bitmapM5601S;
                        }
                        if (textExtractionViewHelper2 != null) {
                            AbstractC6405j.m14283k("textExtractionViewHelper");
                            throw null;
                        }
                        textExtractionDrawHelperWrapper = textExtractionViewHelper2.f11851m;
                        if (textExtractionDrawHelperWrapper != null) {
                            textExtractionDrawHelperWrapper.f13442a.ifPresent(new C4001e(2, new C3341b0(14)));
                        }
                        TextHandlerState textHandlerState = new TextHandlerState();
                        TextExtractionViewModel textExtractionViewModelM5603U7 = aiAssistSmartSelectActivity.m5603U();
                        textSelectionChangeListener = new TextSelectionChangeListener(aiAssistSmartSelectActivity, aiAssistSmartSelectActivity.m5592J(), aiAssistSmartSelectActivity.f10329F2, aiAssistSmartSelectActivity.f10391k3, aiAssistSmartSelectActivity.m5603U(), textHandlerState);
                        textHandlerTouchListener = new TextHandlerTouchListener(new TextHandlerTouchListenerContext(cropBoundaryHolder, textHandlerState, new C11450b(9, aiAssistSmartSelectActivity)), new RunnableC11451c(7, aiAssistSmartSelectActivity));
                        textExtractionViewHelper3 = textExtractionViewModelM5603U7.f11878Q;
                        if (textExtractionViewHelper3 != null) {
                            AbstractC6405j.m14283k("textExtractionViewHelper");
                            throw null;
                        }
                        textExtractionDrawHelperWrapper2 = textExtractionViewHelper3.f11851m;
                        if (textExtractionDrawHelperWrapper2 != null) {
                            textExtractionDrawHelperWrapper2.f13442a.ifPresent(new C4001e(3, new C0624a0(24, textSelectionChangeListener)));
                            Rune.f13043a.getClass();
                            if (Rune.f12998D0) {
                                textExtractionDrawHelperWrapper2.f13442a.ifPresent(new C4001e(1, new C0624a0(23, textHandlerTouchListener)));
                            }
                        }
                        if (aiAssistSmartSelectActivity.f10407u3 != null) {
                            AbstractC6405j.m14283k("longPressStrategyFactory");
                            throw null;
                        }
                        cropBoundaryRectController3 = aiAssistSmartSelectActivity.f10379e3;
                        if (cropBoundaryRectController3 != null) {
                            AbstractC6405j.m14283k("cropBoundaryRectController");
                            throw null;
                        }
                        aiAssistSmartSelectActivity.f10399o3 = new TextLongPressProcessor(cropBoundaryRectController3, aiAssistSmartSelectActivity.m5603U());
                        longPressStrategyFactory = aiAssistSmartSelectActivity.f10407u3;
                        if (longPressStrategyFactory != null) {
                            AbstractC6405j.m14283k("longPressStrategyFactory");
                            throw null;
                        }
                        cropBoundaryRectController4 = aiAssistSmartSelectActivity.f10379e3;
                        if (cropBoundaryRectController4 != null) {
                            AbstractC6405j.m14283k("cropBoundaryRectController");
                            throw null;
                        }
                        aiAssistSmartSelectActivity.f10401p3 = new ObjectLongPressProcessor(new ObjectLongPressProcessorDependencies(aiAssistSmartSelectActivity, cropBoundaryRectController4, aiAssistSmartSelectActivity.m5593K(), aiAssistSmartSelectActivity.m5599Q(), aiAssistSmartSelectActivity.m5600R(), AbstractC0568v0.m1521f(aiAssistSmartSelectActivity)), new ObjectLongPressProcessorCallback(new C11449a(19, aiAssistSmartSelectActivity), new C11449a(20, aiAssistSmartSelectActivity), new C11449a(21, aiAssistSmartSelectActivity)), longPressStrategyFactory.f11592a);
                        longPressGestureHandlerM5598P = aiAssistSmartSelectActivity.m5598P();
                        cropHandlerViewModelM5592J = aiAssistSmartSelectActivity.m5592J();
                        capsuleUiViewModelM5591I = aiAssistSmartSelectActivity.m5591I();
                        textLongPressProcessor = aiAssistSmartSelectActivity.f10399o3;
                        if (textLongPressProcessor != null) {
                            AbstractC6405j.m14283k("textLongPressProcessor");
                            throw null;
                        }
                        objectLongPressProcessor = aiAssistSmartSelectActivity.f10401p3;
                        if (objectLongPressProcessor != null) {
                            AbstractC6405j.m14283k("objectLongPressProcessor");
                            throw null;
                        }
                        ObjectCaptureViewModel objectCaptureViewModelM5599Q2 = aiAssistSmartSelectActivity.m5599Q();
                        ScreenAiViewModel screenAiViewModelM5600R2 = aiAssistSmartSelectActivity.m5600R();
                        longPressGestureHandlerM5598P.f11348f = cropHandlerViewModelM5592J;
                        longPressGestureHandlerM5598P.f11349g = capsuleUiViewModelM5591I;
                        longPressGestureHandlerM5598P.f11350h = textLongPressProcessor;
                        longPressGestureHandlerM5598P.f11351i = objectLongPressProcessor;
                        longPressGestureHandlerM5598P.f11352j = objectCaptureViewModelM5599Q2;
                        longPressGestureHandlerM5598P.f11353k = screenAiViewModelM5600R2;
                        longPressGestureHandlerM5598P.f11357o = true;
                        textButtonToggleController = aiAssistSmartSelectActivity.f10411w3;
                        if (textButtonToggleController != null) {
                            AbstractC6405j.m14283k("textButtonToggleController");
                            throw null;
                        }
                        applicationContext2 = aiAssistSmartSelectActivity.getApplicationContext();
                        textExtractionViewModelM5603U3 = aiAssistSmartSelectActivity.m5603U();
                        cropHandlerViewModelM5592J2 = aiAssistSmartSelectActivity.m5592J();
                        capsuleUiViewModelM5591I2 = aiAssistSmartSelectActivity.m5591I();
                        cropBoundaryRectController5 = aiAssistSmartSelectActivity.f10379e3;
                        if (cropBoundaryRectController5 != null) {
                            AbstractC6405j.m14283k("cropBoundaryRectController");
                            throw null;
                        }
                        ScreenAiViewModel screenAiViewModelM5600R3 = aiAssistSmartSelectActivity.m5600R();
                        C0561s c0561sM1521f = AbstractC0568v0.m1521f(aiAssistSmartSelectActivity);
                        C11449a c11449a = new C11449a(24, aiAssistSmartSelectActivity);
                        C11449a c11449a2 = new C11449a(25, aiAssistSmartSelectActivity);
                        C11449a c11449a3 = new C11449a(26, aiAssistSmartSelectActivity);
                        C11450b c11450b2 = new C11450b(8, aiAssistSmartSelectActivity);
                        textButtonToggleController.f10686g = cropBoundaryHolder;
                        textButtonToggleController.f10687h = textExtractionViewModelM5603U3;
                        textButtonToggleController.f10688i = cropHandlerViewModelM5592J2;
                        textButtonToggleController.f10689j = capsuleUiViewModelM5591I2;
                        textButtonToggleController.f10690k = cropBoundaryRectController5;
                        AiCraftLoggingManager.f11962c.getClass();
                        textButtonToggleController.f10691l = AiCraftLoggingManager.Companion.m5959a(applicationContext2);
                        textButtonToggleController.f10692m = c11449a2;
                        textButtonToggleController.f10693n = c11449a3;
                        textButtonToggleController.f10694o = c11450b2;
                        LazyTextExtractionController lazyTextExtractionController = textButtonToggleController.f10684e;
                        C9275a1 c9275a1 = new C9275a1(6, textButtonToggleController);
                        C0731e c0731e = new C0731e(14, textButtonToggleController);
                        lazyTextExtractionController.getClass();
                        lazyTextExtractionController.f10494g = cropBoundaryHolder;
                        lazyTextExtractionController.f10495h = textExtractionViewModelM5603U3;
                        lazyTextExtractionController.f10496i = capsuleUiViewModelM5591I2;
                        lazyTextExtractionController.f10497j = screenAiViewModelM5600R3;
                        lazyTextExtractionController.f10498k = cropHandlerViewModelM5592J2;
                        lazyTextExtractionController.f10499l = c0561sM1521f;
                        lazyTextExtractionController.f10500m = c11449a;
                        lazyTextExtractionController.f10501n = c9275a1;
                        lazyTextExtractionController.f10502o = c0731e;
                        capsuleUiViewModelM5591I3 = aiAssistSmartSelectActivity.m5591I();
                        bitmapM5601S2 = aiAssistSmartSelectActivity.m5601S();
                        screenAiViewModelM5600R = aiAssistSmartSelectActivity.m5600R();
                        textExtractionViewModelM5603U4 = aiAssistSmartSelectActivity.m5603U();
                        objectCaptureViewModelM5599Q = aiAssistSmartSelectActivity.m5599Q();
                        cropBoundaryHolder2 = aiAssistSmartSelectActivity.f10329F2;
                        z9 = aiAssistSmartSelectActivity.f10328E3;
                        textButtonToggleController2 = aiAssistSmartSelectActivity.f10411w3;
                        if (textButtonToggleController2 != null) {
                            AbstractC6405j.m14283k("textButtonToggleController");
                            throw null;
                        }
                        translateButtonClickListener2 = aiAssistSmartSelectActivity.f10320A3;
                        if (translateButtonClickListener2 != null) {
                            AbstractC6405j.m14283k("translateButtonClickListener");
                            throw null;
                        }
                        overlayViewController5 = aiAssistSmartSelectActivity.f10391k3;
                        aiSelectMainLayoutBinding10 = aiAssistSmartSelectActivity.f10377d3;
                        if (aiSelectMainLayoutBinding10 != null) {
                            AbstractC6405j.m14283k("binding");
                            throw null;
                        }
                        FrameLayout mainRootView3 = aiSelectMainLayoutBinding10.f11949p2;
                        AbstractC6405j.m14277e(mainRootView3, "mainRootView");
                        capsuleUiViewModelM5591I3.m5694l(aiAssistSmartSelectActivity, bitmapM5601S2, screenAiViewModelM5600R, textExtractionViewModelM5603U4, objectCaptureViewModelM5599Q, cropBoundaryHolder2, z9, c11450b, textButtonToggleController2, translateButtonClickListener2, overlayViewController5, mainRootView3, aiAssistSmartSelectActivity.f10362V3);
                        screenEntityProcessor = aiAssistSmartSelectActivity.f10409v3;
                        if (screenEntityProcessor != null) {
                            AbstractC6405j.m14283k("screenEntityProcessor");
                            throw null;
                        }
                        aiSelectMainLayoutBinding11 = aiAssistSmartSelectActivity.f10377d3;
                        if (aiSelectMainLayoutBinding11 != null) {
                            AbstractC6405j.m14283k("binding");
                            throw null;
                        }
                        textExtractionViewModelM5603U5 = aiAssistSmartSelectActivity.m5603U();
                        contextualActionController = aiAssistSmartSelectActivity.f10368Y3;
                        if (contextualActionController != null) {
                            AbstractC6405j.m14283k("contextualActionController");
                            throw null;
                        }
                        capsuleUiViewModelM5591I4 = aiAssistSmartSelectActivity.m5591I();
                        heroHighlighter2 = aiAssistSmartSelectActivity.f10370Z3;
                        if (heroHighlighter2 != null) {
                            AbstractC6405j.m14283k("heroHighlighter");
                            throw null;
                        }
                        AiSelectUiViewModel aiSelectUiViewModelM5590H2 = aiAssistSmartSelectActivity.m5590H();
                        C11449a c11449a4 = new C11449a(11, aiAssistSmartSelectActivity);
                        C11449a c11449a5 = new C11449a(12, aiAssistSmartSelectActivity);
                        Context context = aiSelectMainLayoutBinding11.f25716e.getContext();
                        AbstractC6405j.m14277e(context, "getContext(...)");
                        screenEntityProcessor.f11564b = AiCraftLoggingManager.Companion.m5959a(context);
                        ScreenEntityHandlerFactory screenEntityHandlerFactory = screenEntityProcessor.f11563a;
                        screenEntityHandlerFactory.getClass();
                        BarcodeEntityHandler barcodeEntityHandler = screenEntityHandlerFactory.f11556a;
                        barcodeEntityHandler.getClass();
                        barcodeEntityHandler.f11526d = aiSelectMainLayoutBinding11;
                        barcodeEntityHandler.f11527e = textExtractionViewModelM5603U5;
                        barcodeEntityHandler.f11528f = c11449a4;
                        TextEntityHandler textEntityHandler = screenEntityHandlerFactory.f11557b;
                        textEntityHandler.getClass();
                        textEntityHandler.f11581f = aiSelectMainLayoutBinding11;
                        textEntityHandler.f11582g = textExtractionViewModelM5603U5;
                        textEntityHandler.f11583h = contextualActionController;
                        textEntityHandler.f11584i = capsuleUiViewModelM5591I4;
                        textEntityHandler.f11585j = aiSelectUiViewModelM5590H2;
                        textEntityHandler.f11586k = c11450b;
                        NamedTextEntityHandler namedTextEntityHandler = screenEntityHandlerFactory.f11558c;
                        namedTextEntityHandler.getClass();
                        namedTextEntityHandler.f11552d = aiSelectMainLayoutBinding11;
                        namedTextEntityHandler.f11553e = c11449a4;
                        screenEntityHandlerFactory.f11559d.getClass();
                        MultimodalEntityHandler multimodalEntityHandler = screenEntityHandlerFactory.f11560e;
                        multimodalEntityHandler.getClass();
                        multimodalEntityHandler.f11547e = aiSelectMainLayoutBinding11;
                        multimodalEntityHandler.f11548f = contextualActionController;
                        HeroEntityHandler heroEntityHandler = screenEntityHandlerFactory.f11561f;
                        heroEntityHandler.getClass();
                        heroEntityHandler.f11537e = aiSelectMainLayoutBinding11;
                        heroEntityHandler.f11538f = heroHighlighter2;
                        heroEntityHandler.f11539g = aiSelectUiViewModelM5590H2;
                        heroEntityHandler.f11540h = c11449a5;
                        touchGestureScrollHandler = aiAssistSmartSelectActivity.f10413x3;
                        if (touchGestureScrollHandler != null) {
                            AbstractC6405j.m14283k("touchGestureScrollHandler");
                            throw null;
                        }
                        baseContext = aiAssistSmartSelectActivity.getBaseContext();
                        AbstractC6405j.m14277e(baseContext, "getBaseContext(...)");
                        capsuleUiViewModelM5591I5 = aiAssistSmartSelectActivity.m5591I();
                        cropHandlerViewModelM5592J3 = aiAssistSmartSelectActivity.m5592J();
                        cropBoundaryRectController6 = aiAssistSmartSelectActivity.f10379e3;
                        if (cropBoundaryRectController6 != null) {
                            AbstractC6405j.m14283k("cropBoundaryRectController");
                            throw null;
                        }
                        TextExtractionViewModel textExtractionViewModelM5603U8 = aiAssistSmartSelectActivity.m5603U();
                        ObjectCaptureViewModel objectCaptureViewModelM5599Q3 = aiAssistSmartSelectActivity.m5599Q();
                        C11449a c11449a6 = new C11449a(15, aiAssistSmartSelectActivity);
                        C11449a c11449a7 = new C11449a(16, aiAssistSmartSelectActivity);
                        C11449a c11449a8 = new C11449a(17, aiAssistSmartSelectActivity);
                        C11449a c11449a9 = new C11449a(18, aiAssistSmartSelectActivity);
                        touchGestureScrollHandler.f11379g = baseContext;
                        touchGestureScrollHandler.f11380h = capsuleUiViewModelM5591I5;
                        touchGestureScrollHandler.f11381i = cropHandlerViewModelM5592J3;
                        touchGestureScrollHandler.f11382j = cropBoundaryRectController6;
                        touchGestureScrollHandler.f11383k = textExtractionViewModelM5603U8;
                        touchGestureScrollHandler.f11384l = objectCaptureViewModelM5599Q3;
                        touchGestureScrollHandler.f11385m = c11449a6;
                        touchGestureScrollHandler.f11386n = c11449a7;
                        touchGestureScrollHandler.f11387o = c11449a8;
                        touchGestureScrollHandler.f11388p = c11449a9;
                        selectGestureHandler = aiAssistSmartSelectActivity.f10374b4;
                        if (selectGestureHandler != null) {
                            AbstractC6405j.m14283k("selectGestureHandler");
                            throw null;
                        }
                        CapsuleUiViewModel capsuleUiViewModelM5591I6 = aiAssistSmartSelectActivity.m5591I();
                        AiSelectUiViewModel aiSelectUiViewModelM5590H3 = aiAssistSmartSelectActivity.m5590H();
                        ObjectCaptureViewModel objectCaptureViewModelM5599Q4 = aiAssistSmartSelectActivity.m5599Q();
                        CropHandlerViewModel cropHandlerViewModelM5592J5 = aiAssistSmartSelectActivity.m5592J();
                        TextExtractionViewModel textExtractionViewModelM5603U9 = aiAssistSmartSelectActivity.m5603U();
                        C11449a c11449a10 = new C11449a(13, aiAssistSmartSelectActivity);
                        C11449a c11449a11 = new C11449a(14, aiAssistSmartSelectActivity);
                        selectGestureHandler.f11365h = aiAssistSmartSelectActivity;
                        selectGestureHandler.f11366i = capsuleUiViewModelM5591I6;
                        selectGestureHandler.f11367j = aiSelectUiViewModelM5590H3;
                        selectGestureHandler.f11368k = objectCaptureViewModelM5599Q4;
                        selectGestureHandler.f11369l = cropHandlerViewModelM5592J5;
                        selectGestureHandler.f11370m = textExtractionViewModelM5603U9;
                        selectGestureHandler.f11371n = c11449a10;
                        selectGestureHandler.f11372o = c11449a11;
                        CropHandlerViewModel cropHandlerViewModelM5592J6 = aiAssistSmartSelectActivity.m5592J();
                        cropHandlerViewModelM5592J6.f11699H = -1.0f;
                        cropHandlerViewModelM5592J6.f11700L = -1.0f;
                        jCurrentTimeMillis = System.currentTimeMillis();
                        loggerBase2.mo6511c("collect Screen entity start", new Object[0]);
                        aiAssistSmartSelectActivity.m5596N().f11341b = GestureState.InitializeState.f11333a;
                        overlayViewController6 = aiAssistSmartSelectActivity.f10391k3;
                        if (overlayViewController6 != null) {
                            overlayViewController6.m6149f(aiAssistSmartSelectActivity.m5601S());
                        }
                        Rune.f13043a.getClass();
                        z11 = Rune.f13086s0;
                        if (z11 || (overlayViewController7 = aiAssistSmartSelectActivity.f10391k3) == null) {
                            i12 = 1;
                        } else {
                            i12 = 1;
                            overlayViewController7.f12735a.setOnTouchListener(new View.OnTouchListener() { // from class: wg.f
                                @Override // android.view.View.OnTouchListener
                                public final boolean onTouch(View view, MotionEvent motionEvent) {
                                    int i17 = i12;
                                    AiAssistSmartSelectActivity aiAssistSmartSelectActivity4 = aiAssistSmartSelectActivity;
                                    switch (i17) {
                                        case 0:
                                            AiAssistSmartSelectActivity.Companion companion3 = AiAssistSmartSelectActivity.f10317q4;
                                            AbstractC6405j.m14275c(motionEvent);
                                            break;
                                        default:
                                            AiAssistSmartSelectActivity.Companion companion4 = AiAssistSmartSelectActivity.f10317q4;
                                            AbstractC6405j.m14275c(motionEvent);
                                            break;
                                    }
                                    return aiAssistSmartSelectActivity4.onTouchEvent(motionEvent);
                                }
                            });
                        }
                        if (!Rune.m6393l()) {
                            aiAssistSmartSelectActivity.m5603U().m5947r();
                        }
                        if (z11) {
                            aiSelectMainLayoutBinding15 = aiAssistSmartSelectActivity.f10377d3;
                            if (aiSelectMainLayoutBinding15 != null) {
                                AbstractC6405j.m14283k("binding");
                                throw null;
                            }
                            i13 = 10;
                            aiSelectMainLayoutBinding15.f11949p2.post(new RunnableC11451c(10, aiAssistSmartSelectActivity));
                            selectionHandlerM5602T2 = aiAssistSmartSelectActivity.m5602T();
                            if (Rune.f13088t0 && !selectionHandlerM5602T2.f11614b.f11653b.isEmpty()) {
                                long j11 = selectionHandlerM5602T2.f11634v;
                                long jCurrentTimeMillis3 = System.currentTimeMillis();
                                PointF pointF = selectionHandlerM5602T2.f11631s;
                                MotionEvent motionEventObtain = MotionEvent.obtain(j11, jCurrentTimeMillis3, 1, pointF.x, pointF.y, 0);
                                AbstractC6405j.m14277e(motionEventObtain, "obtain(...)");
                                runnableC6343c = new RunnableC6343c(i13, selectionHandlerM5602T2, motionEventObtain);
                                aiSelectMainLayoutBinding16 = aiAssistSmartSelectActivity.f10377d3;
                                if (aiSelectMainLayoutBinding16 != null) {
                                    AbstractC6405j.m14283k("binding");
                                    throw null;
                                }
                                aiSelectMainLayoutBinding16.f11949p2.post(runnableC6343c);
                            }
                        }
                        aiAssistSmartSelectActivity.m5596N().f11341b = GestureState.IdleState.f11331a;
                        aiCraftLoggingManager = aiAssistSmartSelectActivity.f10381f3;
                        if (aiCraftLoggingManager != null) {
                            AbstractC6405j.m14283k("aiCraftLoggingManager");
                            throw null;
                        }
                        bitmapM5601S3 = aiAssistSmartSelectActivity.m5601S();
                        if (aiCraftLoggingManager.m5957a()) {
                            aiCraftLogger = aiCraftLoggingManager.f11965b;
                            loggerBase = aiCraftLogger.f11986a;
                            if (aiCraftLogger.f11987b.getStatus() == IaStatus.UNAVAILABLE) {
                                loggerBase.mo6511c("AiCraftLogger", "putInitialImage - Unavailable");
                            } else {
                                aiCraftLogger.f11988c.putBitmap("initial_image", bitmapM5601S3);
                            }
                        }
                        DataCollector dataCollectorM5593K = aiAssistSmartSelectActivity.m5593K();
                        dataCollectorM5593K.f12079a.clear();
                        dataCollectorM5593K.f12080b.clear();
                        if (!Rune.m6393l()) {
                            aiAssistSmartSelectActivity.m5603U().m5946q();
                        }
                        if (!z11 && (overlayViewController8 = aiAssistSmartSelectActivity.f10391k3) != null) {
                            final int i17 = 0;
                            overlayViewController8.f12735a.setOnTouchListener(new View.OnTouchListener() { // from class: wg.f
                                @Override // android.view.View.OnTouchListener
                                public final boolean onTouch(View view, MotionEvent motionEvent) {
                                    int i18 = i17;
                                    AiAssistSmartSelectActivity aiAssistSmartSelectActivity4 = aiAssistSmartSelectActivity;
                                    switch (i18) {
                                        case 0:
                                            AiAssistSmartSelectActivity.Companion companion3 = AiAssistSmartSelectActivity.f10317q4;
                                            AbstractC6405j.m14275c(motionEvent);
                                            break;
                                        default:
                                            AiAssistSmartSelectActivity.Companion companion4 = AiAssistSmartSelectActivity.f10317q4;
                                            AbstractC6405j.m14275c(motionEvent);
                                            break;
                                    }
                                    return aiAssistSmartSelectActivity4.onTouchEvent(motionEvent);
                                }
                            });
                        }
                        screenEntityProcessor2 = aiAssistSmartSelectActivity.f10409v3;
                        if (screenEntityProcessor2 != null) {
                            AbstractC6405j.m14283k("screenEntityProcessor");
                            throw null;
                        }
                        screenEntityProcessor2.m5878a(AbstractC0568v0.m1521f(aiAssistSmartSelectActivity), aiAssistSmartSelectActivity.m5600R(), aiAssistSmartSelectActivity.m5593K(), new C11449a(27, aiAssistSmartSelectActivity));
                        ScreenAiViewModel screenAiViewModelM5600R4 = aiAssistSmartSelectActivity.m5600R();
                        Context applicationContext5 = aiAssistSmartSelectActivity.getApplicationContext();
                        Bitmap bitmapM5601S5 = aiAssistSmartSelectActivity.m5601S();
                        C12266a c12266aM1523h = AbstractC0568v0.m1523h(screenAiViewModelM5600R4);
                        C6237f c6237f = AbstractC0899k0.f3948a;
                        AbstractC0878d0.m2345C(c12266aM1523h, ExecutorC6236e.f27668c, null, new ScreenAiViewModel$onEntered$1(screenAiViewModelM5600R4, applicationContext5, bitmapM5601S5, null), 2);
                        loggerBase2.mo6511c(AbstractC8471a.m17547h(System.currentTimeMillis() - jCurrentTimeMillis, "collect Screen entity done, time = "), new Object[0]);
                        factory = aiAssistSmartSelectActivity.f10405s3;
                        if (factory != null) {
                            AbstractC6405j.m14283k("aiSelectStateHandlerFactory");
                            throw null;
                        }
                        aiSelectMainLayoutBinding12 = aiAssistSmartSelectActivity.f10377d3;
                        if (aiSelectMainLayoutBinding12 != null) {
                            AbstractC6405j.m14283k("binding");
                            throw null;
                        }
                        aiSelectStateHandlerCreate = factory.create(aiAssistSmartSelectActivity, aiSelectMainLayoutBinding12, aiAssistSmartSelectActivity.m5590H(), aiAssistSmartSelectActivity.m5591I(), aiAssistSmartSelectActivity.m5592J(), aiAssistSmartSelectActivity.m5599Q(), aiAssistSmartSelectActivity.f10391k3, aiAssistSmartSelectActivity.f10393l3, aiAssistSmartSelectActivity.f10329F2, aiAssistSmartSelectActivity.m5596N(), aiAssistSmartSelectActivity.m5603U(), aiAssistSmartSelectActivity.f10336I3);
                        aiAssistSmartSelectActivity.f10404r3 = aiSelectStateHandlerCreate;
                        aiSelectStateObserver = aiAssistSmartSelectActivity.f10403q3;
                        if (aiSelectStateObserver != null) {
                            AbstractC6405j.m14283k("aiSelectStateObserver");
                            throw null;
                        }
                        if (aiSelectStateHandlerCreate != null) {
                            AbstractC6405j.m14283k("aiSelectStateHandler");
                            throw null;
                        }
                        aiSelectStateObserver.f11783j = aiSelectStateHandlerCreate;
                        aiSelectStateObserver.m5927b();
                        SALoggingHelper.f11980a.getClass();
                        SALoggingHelper.f11985f = aiAssistSmartSelectActivity.getApplicationContext();
                        SALoggingHelper.f11982c = "Force close";
                        SALoggingHelper.f11981b = 0;
                        DelayedSALoggingHelper.f11966i.getClass();
                        DelayedSALoggingHelper.Companion.m5960a(aiAssistSmartSelectActivity);
                        BroadcastReceiverUtil broadcastReceiverUtil = BroadcastReceiverUtil.f12421a;
                        DisplayStateManager$displayListener$1 displayListener = aiAssistSmartSelectActivity.m5594L().f11294i;
                        SmartSelectCloseReceiver smartSelectCloseReceiver = aiAssistSmartSelectActivity.f10352Q3;
                        LangPackDownloadReceiver langPackDownloadReceiver = (LangPackDownloadReceiver) aiAssistSmartSelectActivity.f10376c4.getValue();
                        broadcastReceiverUtil.getClass();
                        AbstractC6405j.m14278f(displayListener, "displayListener");
                        AbstractC6405j.m14278f(smartSelectCloseReceiver, "smartSelectCloseReceiver");
                        AbstractC6405j.m14278f(langPackDownloadReceiver, "langPackDownloadReceiver");
                        BroadcastReceiverUtil.m6072a(aiAssistSmartSelectActivity, displayListener);
                        IntentFilter intentFilter = new IntentFilter();
                        intentFilter.addAction("android.intent.action.SCREEN_OFF");
                        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
                        intentFilter.addAction("com.samsung.android.action.START_DOCK_OR_HOME");
                        intentFilter.addAction("com.samsung.pen.INSERT");
                        intentFilter.addAction("com.samsung.keyguard.KEYGUARD_STATE_UPDATE");
                        intentFilter.addAction("com.samsung.android.launcher.TASKBAR_PERFORMED");
                        intentFilter.addAction("com.samsung.android.intent.action.WRITING_TOOLKIT_ACTION");
                        IntentFilter intentFilter2 = new IntentFilter();
                        intentFilter2.addAction("com.samsung.android.app.smartcapture.GIF_VIEW_READY");
                        intentFilter2.addAction("com.samsung.sec.android.clockpackage.alarm.ALARM_ALERT");
                        intentFilter2.addAction("com.samsung.settings.action.talkback_toggled");
                        intentFilter2.addAction("com.samsung.android.bixby.intent.action.CLIENT_VIEW_STATE_UPDATED");
                        intentFilter2.addAction("com.samsung.android.spage.action.NOTICE_START_ACTIVITY");
                        intentFilter2.addAction("com.sec.android.intent.action.AIR_BUTTON");
                        aiAssistSmartSelectActivity.registerReceiver(smartSelectCloseReceiver, intentFilter, 4);
                        aiAssistSmartSelectActivity.registerReceiver(smartSelectCloseReceiver, new IntentFilter("com.samsung.android.app.smartcapture.SMART_SELECT_CROP_MODE_FINISHED"), "com.samsung.android.app.smartcapture.SMART_SELECT_CROP_MODE_FINISHED_PERMISSION", null, 4);
                        aiAssistSmartSelectActivity.registerReceiver(smartSelectCloseReceiver, intentFilter2, 2);
                        IntentFilter intentFilter3 = new IntentFilter();
                        intentFilter3.addAction("com.samsung.android.settings.action.LANGUAGE_PACK_ADDED");
                        intentFilter3.addAction("com.samsung.android.settings.action.LANGUAGE_PACK_REMOVED");
                        aiAssistSmartSelectActivity.registerReceiver(langPackDownloadReceiver, intentFilter3, 2);
                        if (aiAssistSmartSelectActivity.m5595M().f11325c && new RewindPolicyManager(aiAssistSmartSelectActivity).m6028a()) {
                            listM6023a = new RewindImageProvider().m6023a(aiAssistSmartSelectActivity);
                            LoggerBase loggerBase4 = aiAssistSmartSelectActivity.f10412x2;
                            if (listM6023a != null) {
                                size = listM6023a.size();
                            } else {
                                size = 0;
                            }
                            loggerBase4.mo6511c(AbstractC8471a.m17545f(size, "rewind list size = "), new Object[0]);
                            if (listM6023a != null && ((listM6023a.isEmpty() ? 1 : 0) ^ i12) == i12) {
                                contextualActionController2 = aiAssistSmartSelectActivity.f10368Y3;
                                if (contextualActionController2 != null) {
                                    AbstractC6405j.m14283k("contextualActionController");
                                    throw null;
                                }
                                aiSelectMainLayoutBinding13 = aiAssistSmartSelectActivity.f10377d3;
                                if (aiSelectMainLayoutBinding13 != null) {
                                    AbstractC6405j.m14283k("binding");
                                    throw null;
                                }
                                PreInteractionView preInteractionView = aiSelectMainLayoutBinding13.f11951r2;
                                AbstractC6405j.m14277e(preInteractionView, "preInteractionView");
                                View viewInflate2 = contextualActionController2.f10227e.inflate(R.layout.ai_select_capsule_contextual_capsule_view, (ViewGroup) preInteractionView, false);
                                AbstractC6405j.m14276d(viewInflate2, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleView");
                                ContextualCapsuleView contextualCapsuleView = (ContextualCapsuleView) viewInflate2;
                                contextualCapsuleView.m5559d(listM6023a);
                                contextualCapsuleAdaptor = new ContextualCapsuleAdaptor(contextualActionController2.f10223a, new RunnableC2794a(12), new C8956d(22), contextualCapsuleView, ContextualCapsuleType.CONTEXTUAL_REWIND);
                                aiSelectMainLayoutBinding14 = aiAssistSmartSelectActivity.f10377d3;
                                if (aiSelectMainLayoutBinding14 != null) {
                                    AbstractC6405j.m14283k("binding");
                                    throw null;
                                }
                                aiSelectMainLayoutBinding14.f11951r2.m6161h(contextualCapsuleAdaptor);
                            }
                        }
                        obj2 = null;
                        aiAssistSmartSelectActivity.m5587D();
                    }
                }
                frameLayout2 = null;
                aiAssistSmartSelectActivity.f10331G2 = frameLayout2;
                DataBinderMapperImpl dataBinderMapperImpl2 = AbstractC5631e.f25691a;
                aiAssistSmartSelectActivity.setContentView(R.layout.ai_select_main_layout);
                AbstractC5638l abstractC5638lM13149b2 = AbstractC5631e.m13149b((ViewGroup) aiAssistSmartSelectActivity.getWindow().getDecorView().findViewById(android.R.id.content), 0, R.layout.ai_select_main_layout);
                AbstractC6405j.m14277e(abstractC5638lM13149b2, "setContentView(...)");
                aiAssistSmartSelectActivity.f10377d3 = (AiSelectMainLayoutBinding) abstractC5638lM13149b2;
                aiAssistSmartSelectActivity.m5590H();
                aiSelectMainLayoutBinding = aiAssistSmartSelectActivity.f10377d3;
                if (aiSelectMainLayoutBinding != null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                aiSelectMainLayoutBinding.m13167o(aiAssistSmartSelectActivity);
                screenBoundaryInfo = aiAssistSmartSelectActivity.f10324C3;
                if (screenBoundaryInfo != null) {
                    AbstractC6405j.m14283k(str);
                    throw null;
                }
                int i18 = screenBoundaryInfo.m5973c().bottom;
                screenBoundaryInfo2 = aiAssistSmartSelectActivity.f10324C3;
                if (screenBoundaryInfo2 != null) {
                    AbstractC6405j.m14283k(str);
                    throw null;
                }
                screenBoundaryInfo2.m5978h();
                aiAssistSmartSelectActivity.m5594L().m5814b(aiAssistSmartSelectActivity);
                aiAssistSmartSelectActivity.m5594L().f11293h = new C11450b(7, aiAssistSmartSelectActivity);
                aiSelectConfiguration = aiAssistSmartSelectActivity.m5600R().f10562d;
                if (aiSelectConfiguration != null) {
                    fM6805k0 = aiSelectConfiguration.m6805k0();
                } else {
                    fM6805k0 = 0.0f;
                }
                aiAssistSmartSelectActivity.f10415y3 = DimensionUtilsKt.m6136a(fM6805k0);
                aiAssistSmartSelectActivity.m5602T().f11633u = aiAssistSmartSelectActivity.f10415y3;
                aiSelectMainLayoutBinding2 = aiAssistSmartSelectActivity.f10377d3;
                if (aiSelectMainLayoutBinding2 != null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                OverlayView overlayView2 = aiSelectMainLayoutBinding2.f11950q2;
                AbstractC6405j.m14275c(overlayView2);
                aiAssistSmartSelectActivity.f10391k3 = new OverlayViewController(overlayView2);
                if (aiAssistSmartSelectActivity.m5595M().f11325c) {
                    Point point2 = aiAssistSmartSelectActivity.m5595M().f11326d;
                    AbstractC6405j.m14278f(point2, "point");
                    overlayViewController9.f12740f = point2;
                }
                overlayViewController2 = aiAssistSmartSelectActivity.f10391k3;
                if (overlayViewController2 != null) {
                    overlayViewController2.f12735a.post(new RunnableC4750h(6, overlayViewController2));
                }
                AiSelectUiViewModel aiSelectUiViewModelM5590H4 = aiAssistSmartSelectActivity.m5590H();
                AbstractC0878d0.m2345C(AbstractC0568v0.m1523h(aiSelectUiViewModelM5590H4), null, null, new AiSelectUiViewModel$showGuideIcon$1(aiAssistSmartSelectActivity, aiSelectUiViewModelM5590H4, null), 3);
                aiAssistSmartSelectActivity.m5602T().f11621i = aiAssistSmartSelectActivity.f10391k3;
                aiSelectMainLayoutBinding3 = aiAssistSmartSelectActivity.f10377d3;
                if (aiSelectMainLayoutBinding3 != null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                aiSelectMainLayoutBinding3.f11951r2.setOnContextualCapsuleShown(new C11449a(22, aiAssistSmartSelectActivity));
                aiSelectMainLayoutBinding4 = aiAssistSmartSelectActivity.f10377d3;
                if (aiSelectMainLayoutBinding4 != null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                aiSelectMainLayoutBinding4.f11951r2.setOnCloseRequested(new C11449a(23, aiAssistSmartSelectActivity));
                aiSelectMainLayoutBinding5 = aiAssistSmartSelectActivity.f10377d3;
                if (aiSelectMainLayoutBinding5 != null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                aiSelectMainLayoutBinding5.f11951r2.setOnEntityDrawn(new Function0() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        AiAssistSmartSelectActivity.Companion companion3 = AiAssistSmartSelectActivity.f10317q4;
                        AiSelectUiViewModel aiSelectUiViewModelM5590H5 = aiAssistSmartSelectActivity.m5590H();
                        aiSelectUiViewModelM5590H5.f10452f = true;
                        AbstractC0878d0.m2345C(AbstractC0568v0.m1523h(aiSelectUiViewModelM5590H5), null, null, new AiSelectUiViewModel$hideGuideIcon$1(aiSelectUiViewModelM5590H5, null), 3);
                        return Unit.f28134a;
                    }
                });
                aiSelectMainLayoutBinding6 = aiAssistSmartSelectActivity.f10377d3;
                if (aiSelectMainLayoutBinding6 != null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                aiSelectMainLayoutBinding6.f11950q2.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity$initMainView$5
                    @Override // android.view.View.AccessibilityDelegate
                    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                        AbstractC6405j.m14278f(host, "host");
                        AbstractC6405j.m14278f(info, "info");
                        super.onInitializeAccessibilityNodeInfo(host, info);
                        info.setClickable(true);
                        info.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, aiAssistSmartSelectActivity.getString(R.string.acc_select_area)));
                    }
                });
                shapeDrawable = new ShapeDrawable(new OvalShape());
                shapeDrawable.getPaint().setColor(aiAssistSmartSelectActivity.getResources().getColor(R.color.ai_select_close_button_bg, null));
                shapeDrawable.getPaint().setShadowLayer(2.0f, 1.0f, 1.0f, aiAssistSmartSelectActivity.getResources().getColor(R.color.ai_select_close_button_first_drop_shadow_bg, null));
                shapeDrawable2 = new ShapeDrawable(new OvalShape());
                shapeDrawable2.getPaint().setColor(aiAssistSmartSelectActivity.getResources().getColor(R.color.ai_select_close_button_bg, null));
                shapeDrawable2.getPaint().setShadowLayer(4.0f, 2.0f, 2.0f, aiAssistSmartSelectActivity.getResources().getColor(R.color.ai_select_close_button_second_drop_shadow_bg, null));
                shapeDrawable3 = new ShapeDrawable(new OvalShape());
                shapeDrawable3.getPaint().setColor(aiAssistSmartSelectActivity.getResources().getColor(R.color.ai_select_close_button_bg, null));
                aiSelectMainLayoutBinding7 = aiAssistSmartSelectActivity.f10377d3;
                if (aiSelectMainLayoutBinding7 != null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                frameLayout = aiSelectMainLayoutBinding7.f11947n2;
                ViewHelper.m6754a(frameLayout);
                frameLayout.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
                frameLayout.setClipToOutline(true);
                frameLayout.setLayerType(1, null);
                frameLayout.setBackground(new LayerDrawable(new ShapeDrawable[]{shapeDrawable, shapeDrawable2, shapeDrawable3}));
                frameLayout.setOnClickListener(new ViewOnClickListenerC0248f(24, aiAssistSmartSelectActivity));
                if (NavigationBarUtils.m6736b(frameLayout.getContext()) == 2) {
                    ViewGroup.LayoutParams layoutParams4 = frameLayout.getLayoutParams();
                    AbstractC6405j.m14276d(layoutParams4, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) layoutParams4;
                    layoutParams5.setMarginEnd((int) frameLayout.getResources().getDimension(R.dimen.ai_select_close_button_phone_landscape_margin_right));
                    frameLayout.setLayoutParams(layoutParams5);
                }
                if (frameLayout.isLaidOut()) {
                    frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity$initCloseButton$lambda$3$$inlined$doOnLayout$1
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view, int i19, int i110, int i111, int i21, int i22, int i23, int i24, int i25) {
                            view.removeOnLayoutChangeListener(this);
                            AiSelectMainLayoutBinding aiSelectMainLayoutBinding18 = aiAssistSmartSelectActivity.f10377d3;
                            if (aiSelectMainLayoutBinding18 == null) {
                                AbstractC6405j.m14283k("binding");
                                throw null;
                            }
                            PreInteractionView preInteractionView2 = aiSelectMainLayoutBinding18.f11951r2;
                            FrameLayout frameLayout3 = frameLayout;
                            preInteractionView2.setCloseButtonPosition(new Rect(frameLayout3.getLeft(), frameLayout3.getTop(), frameLayout3.getRight(), frameLayout3.getBottom()));
                        }
                    });
                } else {
                    frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity$initCloseButton$lambda$3$$inlined$doOnLayout$1
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view, int i19, int i110, int i111, int i21, int i22, int i23, int i24, int i25) {
                            view.removeOnLayoutChangeListener(this);
                            AiSelectMainLayoutBinding aiSelectMainLayoutBinding18 = aiAssistSmartSelectActivity.f10377d3;
                            if (aiSelectMainLayoutBinding18 == null) {
                                AbstractC6405j.m14283k("binding");
                                throw null;
                            }
                            PreInteractionView preInteractionView2 = aiSelectMainLayoutBinding18.f11951r2;
                            FrameLayout frameLayout3 = frameLayout;
                            preInteractionView2.setCloseButtonPosition(new Rect(frameLayout3.getLeft(), frameLayout3.getTop(), frameLayout3.getRight(), frameLayout3.getBottom()));
                        }
                    });
                }
                FocusStrokeUtil.m6088b(FocusStrokeUtil.f12431a, frameLayout);
                AiSelectAnimator.f12476a.getClass();
                Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(frameLayout.getContext(), R.anim.scale);
                animationLoadAnimation2.setInterpolator(new PathInterpolator(0.2f, 0.2f, 0.0f, 1.2f));
                frameLayout.startAnimation(animationLoadAnimation2);
                ContextualActionController contextualActionController4 = new ContextualActionController(aiAssistSmartSelectActivity, aiAssistSmartSelectActivity.m5600R(), c11450b);
                aiAssistSmartSelectActivity.f10368Y3 = contextualActionController4;
                contextualActionController4.f10229g = aiAssistSmartSelectActivity.m5601S();
                applicationContext = aiAssistSmartSelectActivity.getApplicationContext();
                aiSelectMainLayoutBinding8 = aiAssistSmartSelectActivity.f10377d3;
                if (aiSelectMainLayoutBinding8 != null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                FrameLayout mainRootView4 = aiSelectMainLayoutBinding8.f11949p2;
                AbstractC6405j.m14277e(mainRootView4, "mainRootView");
                OverlayViewController overlayViewController12 = aiAssistSmartSelectActivity.f10391k3;
                Window window4 = aiAssistSmartSelectActivity.getWindow();
                AbstractC6405j.m14277e(window4, "getWindow(...)");
                CropHandlerViewController cropHandlerViewController2 = new CropHandlerViewController(applicationContext, mainRootView4, overlayViewController12, window4);
                cropHandlerViewController2.f11692q = aiAssistSmartSelectActivity.f10358T3;
                aiAssistSmartSelectActivity.f10393l3 = cropHandlerViewController2;
                aiAssistSmartSelectActivity.f10379e3 = new CropBoundaryRectController(aiAssistSmartSelectActivity.f10391k3, cropHandlerViewController2, aiAssistSmartSelectActivity.m5592J());
                selectionHandlerM5602T = aiAssistSmartSelectActivity.m5602T();
                cropBoundaryRectController = aiAssistSmartSelectActivity.f10379e3;
                if (cropBoundaryRectController != null) {
                    AbstractC6405j.m14283k("cropBoundaryRectController");
                    throw null;
                }
                selectionHandlerM5602T.f11623k = cropBoundaryRectController;
                overlayViewController3 = aiAssistSmartSelectActivity.f10391k3;
                if (overlayViewController3 != null) {
                    overlayViewController3.f12735a.setPointerIconResolver(new C11452d(0, aiAssistSmartSelectActivity));
                }
                translateButtonClickListener = aiAssistSmartSelectActivity.f10320A3;
                if (translateButtonClickListener != null) {
                    AbstractC6405j.m14283k("translateButtonClickListener");
                    throw null;
                }
                TextExtractionViewModel textExtractionViewModelM5603U10 = aiAssistSmartSelectActivity.m5603U();
                CropHandlerViewModel cropHandlerViewModelM5592J7 = aiAssistSmartSelectActivity.m5592J();
                translateButtonClickListener.f10704d = textExtractionViewModelM5603U10;
                translateButtonClickListener.f10705e = cropHandlerViewModelM5592J7;
                loggerBase2.mo6511c(AbstractC8471a.m17547h(System.currentTimeMillis() - jCurrentTimeMillis2, "Handler initHandler done = "), new Object[0]);
                heroHighlighter = aiAssistSmartSelectActivity.f10370Z3;
                if (heroHighlighter != null) {
                    AbstractC6405j.m14283k("heroHighlighter");
                    throw null;
                }
                OverlayViewController overlayViewController13 = aiAssistSmartSelectActivity.f10391k3;
                RunnableC11451c runnableC11451c2 = new RunnableC11451c(5, aiAssistSmartSelectActivity);
                heroHighlighter.f10471b = overlayViewController13;
                heroHighlighter.f10472c = runnableC11451c2;
                cropBoundaryHolder = aiAssistSmartSelectActivity.f10329F2;
                textExtractionViewModelM5603U = aiAssistSmartSelectActivity.m5603U();
                aiSelectMainLayoutBinding9 = aiAssistSmartSelectActivity.f10377d3;
                if (aiSelectMainLayoutBinding9 != null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                mainRootView = aiSelectMainLayoutBinding9.f11949p2;
                AbstractC6405j.m14277e(mainRootView, "mainRootView");
                overlayViewController4 = aiAssistSmartSelectActivity.f10391k3;
                cropBoundaryRectController2 = aiAssistSmartSelectActivity.f10379e3;
                if (cropBoundaryRectController2 != null) {
                    AbstractC6405j.m14283k("cropBoundaryRectController");
                    throw null;
                }
                textExtractionViewModelM5603U.m5941l(aiAssistSmartSelectActivity, mainRootView, overlayViewController4, cropBoundaryRectController2, aiAssistSmartSelectActivity.f10329F2, AbstractC0568v0.m1521f(aiAssistSmartSelectActivity));
                if (aiAssistSmartSelectActivity.m5603U().f11881Y != null) {
                    AbstractC6405j.m14283k("textExtraction");
                    throw null;
                }
                textExtractionViewModelM5603U2 = aiAssistSmartSelectActivity.m5603U();
                bitmapM5601S = aiAssistSmartSelectActivity.m5601S();
                textExtractionViewHelper = textExtractionViewModelM5603U2.f11878Q;
                if (textExtractionViewHelper != null) {
                    AbstractC6405j.m14283k("textExtractionViewHelper");
                    throw null;
                }
                textExtractionViewHelper.f11848j.f12469g = new TextDragAndDropListener(c11450b);
                textExtractionViewHelper2 = textExtractionViewModelM5603U2.f11878Q;
                if (textExtractionViewHelper2 != null) {
                    AbstractC6405j.m14283k("textExtractionViewHelper");
                    throw null;
                }
                textExtractionViewHelper2.f11855q = new RunnableC9794b(0, c11450b);
                textExtractionViewModelM5603U2.f11879V1 = bitmapM5601S;
                if (textExtractionViewHelper2 != null) {
                    textExtractionViewHelper2.f11853o = bitmapM5601S;
                }
                if (textExtractionViewHelper2 != null) {
                    AbstractC6405j.m14283k("textExtractionViewHelper");
                    throw null;
                }
                textExtractionDrawHelperWrapper = textExtractionViewHelper2.f11851m;
                if (textExtractionDrawHelperWrapper != null) {
                    textExtractionDrawHelperWrapper.f13442a.ifPresent(new C4001e(2, new C3341b0(14)));
                }
                TextHandlerState textHandlerState2 = new TextHandlerState();
                TextExtractionViewModel textExtractionViewModelM5603U11 = aiAssistSmartSelectActivity.m5603U();
                textSelectionChangeListener = new TextSelectionChangeListener(aiAssistSmartSelectActivity, aiAssistSmartSelectActivity.m5592J(), aiAssistSmartSelectActivity.f10329F2, aiAssistSmartSelectActivity.f10391k3, aiAssistSmartSelectActivity.m5603U(), textHandlerState2);
                textHandlerTouchListener = new TextHandlerTouchListener(new TextHandlerTouchListenerContext(cropBoundaryHolder, textHandlerState2, new C11450b(9, aiAssistSmartSelectActivity)), new RunnableC11451c(7, aiAssistSmartSelectActivity));
                textExtractionViewHelper3 = textExtractionViewModelM5603U11.f11878Q;
                if (textExtractionViewHelper3 != null) {
                    AbstractC6405j.m14283k("textExtractionViewHelper");
                    throw null;
                }
                textExtractionDrawHelperWrapper2 = textExtractionViewHelper3.f11851m;
                if (textExtractionDrawHelperWrapper2 != null) {
                    textExtractionDrawHelperWrapper2.f13442a.ifPresent(new C4001e(3, new C0624a0(24, textSelectionChangeListener)));
                    Rune.f13043a.getClass();
                    if (Rune.f12998D0) {
                        textExtractionDrawHelperWrapper2.f13442a.ifPresent(new C4001e(1, new C0624a0(23, textHandlerTouchListener)));
                    }
                }
                if (aiAssistSmartSelectActivity.f10407u3 != null) {
                    AbstractC6405j.m14283k("longPressStrategyFactory");
                    throw null;
                }
                cropBoundaryRectController3 = aiAssistSmartSelectActivity.f10379e3;
                if (cropBoundaryRectController3 != null) {
                    AbstractC6405j.m14283k("cropBoundaryRectController");
                    throw null;
                }
                aiAssistSmartSelectActivity.f10399o3 = new TextLongPressProcessor(cropBoundaryRectController3, aiAssistSmartSelectActivity.m5603U());
                longPressStrategyFactory = aiAssistSmartSelectActivity.f10407u3;
                if (longPressStrategyFactory != null) {
                    AbstractC6405j.m14283k("longPressStrategyFactory");
                    throw null;
                }
                cropBoundaryRectController4 = aiAssistSmartSelectActivity.f10379e3;
                if (cropBoundaryRectController4 != null) {
                    AbstractC6405j.m14283k("cropBoundaryRectController");
                    throw null;
                }
                aiAssistSmartSelectActivity.f10401p3 = new ObjectLongPressProcessor(new ObjectLongPressProcessorDependencies(aiAssistSmartSelectActivity, cropBoundaryRectController4, aiAssistSmartSelectActivity.m5593K(), aiAssistSmartSelectActivity.m5599Q(), aiAssistSmartSelectActivity.m5600R(), AbstractC0568v0.m1521f(aiAssistSmartSelectActivity)), new ObjectLongPressProcessorCallback(new C11449a(19, aiAssistSmartSelectActivity), new C11449a(20, aiAssistSmartSelectActivity), new C11449a(21, aiAssistSmartSelectActivity)), longPressStrategyFactory.f11592a);
                longPressGestureHandlerM5598P = aiAssistSmartSelectActivity.m5598P();
                cropHandlerViewModelM5592J = aiAssistSmartSelectActivity.m5592J();
                capsuleUiViewModelM5591I = aiAssistSmartSelectActivity.m5591I();
                textLongPressProcessor = aiAssistSmartSelectActivity.f10399o3;
                if (textLongPressProcessor != null) {
                    AbstractC6405j.m14283k("textLongPressProcessor");
                    throw null;
                }
                objectLongPressProcessor = aiAssistSmartSelectActivity.f10401p3;
                if (objectLongPressProcessor != null) {
                    AbstractC6405j.m14283k("objectLongPressProcessor");
                    throw null;
                }
                ObjectCaptureViewModel objectCaptureViewModelM5599Q5 = aiAssistSmartSelectActivity.m5599Q();
                ScreenAiViewModel screenAiViewModelM5600R5 = aiAssistSmartSelectActivity.m5600R();
                longPressGestureHandlerM5598P.f11348f = cropHandlerViewModelM5592J;
                longPressGestureHandlerM5598P.f11349g = capsuleUiViewModelM5591I;
                longPressGestureHandlerM5598P.f11350h = textLongPressProcessor;
                longPressGestureHandlerM5598P.f11351i = objectLongPressProcessor;
                longPressGestureHandlerM5598P.f11352j = objectCaptureViewModelM5599Q5;
                longPressGestureHandlerM5598P.f11353k = screenAiViewModelM5600R5;
                longPressGestureHandlerM5598P.f11357o = true;
                textButtonToggleController = aiAssistSmartSelectActivity.f10411w3;
                if (textButtonToggleController != null) {
                    AbstractC6405j.m14283k("textButtonToggleController");
                    throw null;
                }
                applicationContext2 = aiAssistSmartSelectActivity.getApplicationContext();
                textExtractionViewModelM5603U3 = aiAssistSmartSelectActivity.m5603U();
                cropHandlerViewModelM5592J2 = aiAssistSmartSelectActivity.m5592J();
                capsuleUiViewModelM5591I2 = aiAssistSmartSelectActivity.m5591I();
                cropBoundaryRectController5 = aiAssistSmartSelectActivity.f10379e3;
                if (cropBoundaryRectController5 != null) {
                    AbstractC6405j.m14283k("cropBoundaryRectController");
                    throw null;
                }
                ScreenAiViewModel screenAiViewModelM5600R6 = aiAssistSmartSelectActivity.m5600R();
                C0561s c0561sM1521f2 = AbstractC0568v0.m1521f(aiAssistSmartSelectActivity);
                C11449a c11449a12 = new C11449a(24, aiAssistSmartSelectActivity);
                C11449a c11449a13 = new C11449a(25, aiAssistSmartSelectActivity);
                C11449a c11449a14 = new C11449a(26, aiAssistSmartSelectActivity);
                C11450b c11450b3 = new C11450b(8, aiAssistSmartSelectActivity);
                textButtonToggleController.f10686g = cropBoundaryHolder;
                textButtonToggleController.f10687h = textExtractionViewModelM5603U3;
                textButtonToggleController.f10688i = cropHandlerViewModelM5592J2;
                textButtonToggleController.f10689j = capsuleUiViewModelM5591I2;
                textButtonToggleController.f10690k = cropBoundaryRectController5;
                AiCraftLoggingManager.f11962c.getClass();
                textButtonToggleController.f10691l = AiCraftLoggingManager.Companion.m5959a(applicationContext2);
                textButtonToggleController.f10692m = c11449a13;
                textButtonToggleController.f10693n = c11449a14;
                textButtonToggleController.f10694o = c11450b3;
                LazyTextExtractionController lazyTextExtractionController2 = textButtonToggleController.f10684e;
                C9275a1 c9275a2 = new C9275a1(6, textButtonToggleController);
                C0731e c0731e2 = new C0731e(14, textButtonToggleController);
                lazyTextExtractionController2.getClass();
                lazyTextExtractionController2.f10494g = cropBoundaryHolder;
                lazyTextExtractionController2.f10495h = textExtractionViewModelM5603U3;
                lazyTextExtractionController2.f10496i = capsuleUiViewModelM5591I2;
                lazyTextExtractionController2.f10497j = screenAiViewModelM5600R6;
                lazyTextExtractionController2.f10498k = cropHandlerViewModelM5592J2;
                lazyTextExtractionController2.f10499l = c0561sM1521f2;
                lazyTextExtractionController2.f10500m = c11449a12;
                lazyTextExtractionController2.f10501n = c9275a2;
                lazyTextExtractionController2.f10502o = c0731e2;
                capsuleUiViewModelM5591I3 = aiAssistSmartSelectActivity.m5591I();
                bitmapM5601S2 = aiAssistSmartSelectActivity.m5601S();
                screenAiViewModelM5600R = aiAssistSmartSelectActivity.m5600R();
                textExtractionViewModelM5603U4 = aiAssistSmartSelectActivity.m5603U();
                objectCaptureViewModelM5599Q = aiAssistSmartSelectActivity.m5599Q();
                cropBoundaryHolder2 = aiAssistSmartSelectActivity.f10329F2;
                z9 = aiAssistSmartSelectActivity.f10328E3;
                textButtonToggleController2 = aiAssistSmartSelectActivity.f10411w3;
                if (textButtonToggleController2 != null) {
                    AbstractC6405j.m14283k("textButtonToggleController");
                    throw null;
                }
                translateButtonClickListener2 = aiAssistSmartSelectActivity.f10320A3;
                if (translateButtonClickListener2 != null) {
                    AbstractC6405j.m14283k("translateButtonClickListener");
                    throw null;
                }
                overlayViewController5 = aiAssistSmartSelectActivity.f10391k3;
                aiSelectMainLayoutBinding10 = aiAssistSmartSelectActivity.f10377d3;
                if (aiSelectMainLayoutBinding10 != null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                FrameLayout mainRootView5 = aiSelectMainLayoutBinding10.f11949p2;
                AbstractC6405j.m14277e(mainRootView5, "mainRootView");
                capsuleUiViewModelM5591I3.m5694l(aiAssistSmartSelectActivity, bitmapM5601S2, screenAiViewModelM5600R, textExtractionViewModelM5603U4, objectCaptureViewModelM5599Q, cropBoundaryHolder2, z9, c11450b, textButtonToggleController2, translateButtonClickListener2, overlayViewController5, mainRootView5, aiAssistSmartSelectActivity.f10362V3);
                screenEntityProcessor = aiAssistSmartSelectActivity.f10409v3;
                if (screenEntityProcessor != null) {
                    AbstractC6405j.m14283k("screenEntityProcessor");
                    throw null;
                }
                aiSelectMainLayoutBinding11 = aiAssistSmartSelectActivity.f10377d3;
                if (aiSelectMainLayoutBinding11 != null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                textExtractionViewModelM5603U5 = aiAssistSmartSelectActivity.m5603U();
                contextualActionController = aiAssistSmartSelectActivity.f10368Y3;
                if (contextualActionController != null) {
                    AbstractC6405j.m14283k("contextualActionController");
                    throw null;
                }
                capsuleUiViewModelM5591I4 = aiAssistSmartSelectActivity.m5591I();
                heroHighlighter2 = aiAssistSmartSelectActivity.f10370Z3;
                if (heroHighlighter2 != null) {
                    AbstractC6405j.m14283k("heroHighlighter");
                    throw null;
                }
                AiSelectUiViewModel aiSelectUiViewModelM5590H5 = aiAssistSmartSelectActivity.m5590H();
                C11449a c11449a15 = new C11449a(11, aiAssistSmartSelectActivity);
                C11449a c11449a16 = new C11449a(12, aiAssistSmartSelectActivity);
                Context context2 = aiSelectMainLayoutBinding11.f25716e.getContext();
                AbstractC6405j.m14277e(context2, "getContext(...)");
                screenEntityProcessor.f11564b = AiCraftLoggingManager.Companion.m5959a(context2);
                ScreenEntityHandlerFactory screenEntityHandlerFactory2 = screenEntityProcessor.f11563a;
                screenEntityHandlerFactory2.getClass();
                BarcodeEntityHandler barcodeEntityHandler2 = screenEntityHandlerFactory2.f11556a;
                barcodeEntityHandler2.getClass();
                barcodeEntityHandler2.f11526d = aiSelectMainLayoutBinding11;
                barcodeEntityHandler2.f11527e = textExtractionViewModelM5603U5;
                barcodeEntityHandler2.f11528f = c11449a15;
                TextEntityHandler textEntityHandler2 = screenEntityHandlerFactory2.f11557b;
                textEntityHandler2.getClass();
                textEntityHandler2.f11581f = aiSelectMainLayoutBinding11;
                textEntityHandler2.f11582g = textExtractionViewModelM5603U5;
                textEntityHandler2.f11583h = contextualActionController;
                textEntityHandler2.f11584i = capsuleUiViewModelM5591I4;
                textEntityHandler2.f11585j = aiSelectUiViewModelM5590H5;
                textEntityHandler2.f11586k = c11450b;
                NamedTextEntityHandler namedTextEntityHandler2 = screenEntityHandlerFactory2.f11558c;
                namedTextEntityHandler2.getClass();
                namedTextEntityHandler2.f11552d = aiSelectMainLayoutBinding11;
                namedTextEntityHandler2.f11553e = c11449a15;
                screenEntityHandlerFactory2.f11559d.getClass();
                MultimodalEntityHandler multimodalEntityHandler2 = screenEntityHandlerFactory2.f11560e;
                multimodalEntityHandler2.getClass();
                multimodalEntityHandler2.f11547e = aiSelectMainLayoutBinding11;
                multimodalEntityHandler2.f11548f = contextualActionController;
                HeroEntityHandler heroEntityHandler2 = screenEntityHandlerFactory2.f11561f;
                heroEntityHandler2.getClass();
                heroEntityHandler2.f11537e = aiSelectMainLayoutBinding11;
                heroEntityHandler2.f11538f = heroHighlighter2;
                heroEntityHandler2.f11539g = aiSelectUiViewModelM5590H5;
                heroEntityHandler2.f11540h = c11449a16;
                touchGestureScrollHandler = aiAssistSmartSelectActivity.f10413x3;
                if (touchGestureScrollHandler != null) {
                    AbstractC6405j.m14283k("touchGestureScrollHandler");
                    throw null;
                }
                baseContext = aiAssistSmartSelectActivity.getBaseContext();
                AbstractC6405j.m14277e(baseContext, "getBaseContext(...)");
                capsuleUiViewModelM5591I5 = aiAssistSmartSelectActivity.m5591I();
                cropHandlerViewModelM5592J3 = aiAssistSmartSelectActivity.m5592J();
                cropBoundaryRectController6 = aiAssistSmartSelectActivity.f10379e3;
                if (cropBoundaryRectController6 != null) {
                    AbstractC6405j.m14283k("cropBoundaryRectController");
                    throw null;
                }
                TextExtractionViewModel textExtractionViewModelM5603U12 = aiAssistSmartSelectActivity.m5603U();
                ObjectCaptureViewModel objectCaptureViewModelM5599Q6 = aiAssistSmartSelectActivity.m5599Q();
                C11449a c11449a17 = new C11449a(15, aiAssistSmartSelectActivity);
                C11449a c11449a18 = new C11449a(16, aiAssistSmartSelectActivity);
                C11449a c11449a19 = new C11449a(17, aiAssistSmartSelectActivity);
                C11449a c11449a20 = new C11449a(18, aiAssistSmartSelectActivity);
                touchGestureScrollHandler.f11379g = baseContext;
                touchGestureScrollHandler.f11380h = capsuleUiViewModelM5591I5;
                touchGestureScrollHandler.f11381i = cropHandlerViewModelM5592J3;
                touchGestureScrollHandler.f11382j = cropBoundaryRectController6;
                touchGestureScrollHandler.f11383k = textExtractionViewModelM5603U12;
                touchGestureScrollHandler.f11384l = objectCaptureViewModelM5599Q6;
                touchGestureScrollHandler.f11385m = c11449a17;
                touchGestureScrollHandler.f11386n = c11449a18;
                touchGestureScrollHandler.f11387o = c11449a19;
                touchGestureScrollHandler.f11388p = c11449a20;
                selectGestureHandler = aiAssistSmartSelectActivity.f10374b4;
                if (selectGestureHandler != null) {
                    AbstractC6405j.m14283k("selectGestureHandler");
                    throw null;
                }
                CapsuleUiViewModel capsuleUiViewModelM5591I7 = aiAssistSmartSelectActivity.m5591I();
                AiSelectUiViewModel aiSelectUiViewModelM5590H6 = aiAssistSmartSelectActivity.m5590H();
                ObjectCaptureViewModel objectCaptureViewModelM5599Q7 = aiAssistSmartSelectActivity.m5599Q();
                CropHandlerViewModel cropHandlerViewModelM5592J8 = aiAssistSmartSelectActivity.m5592J();
                TextExtractionViewModel textExtractionViewModelM5603U13 = aiAssistSmartSelectActivity.m5603U();
                C11449a c11449a110 = new C11449a(13, aiAssistSmartSelectActivity);
                C11449a c11449a111 = new C11449a(14, aiAssistSmartSelectActivity);
                selectGestureHandler.f11365h = aiAssistSmartSelectActivity;
                selectGestureHandler.f11366i = capsuleUiViewModelM5591I7;
                selectGestureHandler.f11367j = aiSelectUiViewModelM5590H6;
                selectGestureHandler.f11368k = objectCaptureViewModelM5599Q7;
                selectGestureHandler.f11369l = cropHandlerViewModelM5592J8;
                selectGestureHandler.f11370m = textExtractionViewModelM5603U13;
                selectGestureHandler.f11371n = c11449a110;
                selectGestureHandler.f11372o = c11449a111;
                CropHandlerViewModel cropHandlerViewModelM5592J9 = aiAssistSmartSelectActivity.m5592J();
                cropHandlerViewModelM5592J9.f11699H = -1.0f;
                cropHandlerViewModelM5592J9.f11700L = -1.0f;
                jCurrentTimeMillis = System.currentTimeMillis();
                loggerBase2.mo6511c("collect Screen entity start", new Object[0]);
                aiAssistSmartSelectActivity.m5596N().f11341b = GestureState.InitializeState.f11333a;
                overlayViewController6 = aiAssistSmartSelectActivity.f10391k3;
                if (overlayViewController6 != null) {
                    overlayViewController6.m6149f(aiAssistSmartSelectActivity.m5601S());
                }
                Rune.f13043a.getClass();
                z11 = Rune.f13086s0;
                if (z11) {
                    i12 = 1;
                } else {
                    i12 = 1;
                    overlayViewController7.f12735a.setOnTouchListener(new View.OnTouchListener() { // from class: wg.f
                        @Override // android.view.View.OnTouchListener
                        public final boolean onTouch(View view, MotionEvent motionEvent) {
                            int i19 = i12;
                            AiAssistSmartSelectActivity aiAssistSmartSelectActivity4 = aiAssistSmartSelectActivity;
                            switch (i19) {
                                case 0:
                                    AiAssistSmartSelectActivity.Companion companion3 = AiAssistSmartSelectActivity.f10317q4;
                                    AbstractC6405j.m14275c(motionEvent);
                                    break;
                                default:
                                    AiAssistSmartSelectActivity.Companion companion4 = AiAssistSmartSelectActivity.f10317q4;
                                    AbstractC6405j.m14275c(motionEvent);
                                    break;
                            }
                            return aiAssistSmartSelectActivity4.onTouchEvent(motionEvent);
                        }
                    });
                }
                if (!Rune.m6393l()) {
                    aiAssistSmartSelectActivity.m5603U().m5947r();
                }
                if (z11) {
                    aiSelectMainLayoutBinding15 = aiAssistSmartSelectActivity.f10377d3;
                    if (aiSelectMainLayoutBinding15 != null) {
                        AbstractC6405j.m14283k("binding");
                        throw null;
                    }
                    i13 = 10;
                    aiSelectMainLayoutBinding15.f11949p2.post(new RunnableC11451c(10, aiAssistSmartSelectActivity));
                    selectionHandlerM5602T2 = aiAssistSmartSelectActivity.m5602T();
                    if (Rune.f13088t0) {
                        long j12 = selectionHandlerM5602T2.f11634v;
                        long jCurrentTimeMillis4 = System.currentTimeMillis();
                        PointF pointF2 = selectionHandlerM5602T2.f11631s;
                        MotionEvent motionEventObtain2 = MotionEvent.obtain(j12, jCurrentTimeMillis4, 1, pointF2.x, pointF2.y, 0);
                        AbstractC6405j.m14277e(motionEventObtain2, "obtain(...)");
                        runnableC6343c = new RunnableC6343c(i13, selectionHandlerM5602T2, motionEventObtain2);
                        aiSelectMainLayoutBinding16 = aiAssistSmartSelectActivity.f10377d3;
                        if (aiSelectMainLayoutBinding16 != null) {
                            AbstractC6405j.m14283k("binding");
                            throw null;
                        }
                        aiSelectMainLayoutBinding16.f11949p2.post(runnableC6343c);
                    }
                }
                aiAssistSmartSelectActivity.m5596N().f11341b = GestureState.IdleState.f11331a;
                aiCraftLoggingManager = aiAssistSmartSelectActivity.f10381f3;
                if (aiCraftLoggingManager != null) {
                    AbstractC6405j.m14283k("aiCraftLoggingManager");
                    throw null;
                }
                bitmapM5601S3 = aiAssistSmartSelectActivity.m5601S();
                if (aiCraftLoggingManager.m5957a()) {
                    aiCraftLogger = aiCraftLoggingManager.f11965b;
                    loggerBase = aiCraftLogger.f11986a;
                    if (aiCraftLogger.f11987b.getStatus() == IaStatus.UNAVAILABLE) {
                        loggerBase.mo6511c("AiCraftLogger", "putInitialImage - Unavailable");
                    } else {
                        aiCraftLogger.f11988c.putBitmap("initial_image", bitmapM5601S3);
                    }
                }
                DataCollector dataCollectorM5593K2 = aiAssistSmartSelectActivity.m5593K();
                dataCollectorM5593K2.f12079a.clear();
                dataCollectorM5593K2.f12080b.clear();
                if (!Rune.m6393l()) {
                    aiAssistSmartSelectActivity.m5603U().m5946q();
                }
                if (!z11) {
                    final int i19 = 0;
                    overlayViewController8.f12735a.setOnTouchListener(new View.OnTouchListener() { // from class: wg.f
                        @Override // android.view.View.OnTouchListener
                        public final boolean onTouch(View view, MotionEvent motionEvent) {
                            int i110 = i19;
                            AiAssistSmartSelectActivity aiAssistSmartSelectActivity4 = aiAssistSmartSelectActivity;
                            switch (i110) {
                                case 0:
                                    AiAssistSmartSelectActivity.Companion companion3 = AiAssistSmartSelectActivity.f10317q4;
                                    AbstractC6405j.m14275c(motionEvent);
                                    break;
                                default:
                                    AiAssistSmartSelectActivity.Companion companion4 = AiAssistSmartSelectActivity.f10317q4;
                                    AbstractC6405j.m14275c(motionEvent);
                                    break;
                            }
                            return aiAssistSmartSelectActivity4.onTouchEvent(motionEvent);
                        }
                    });
                }
                screenEntityProcessor2 = aiAssistSmartSelectActivity.f10409v3;
                if (screenEntityProcessor2 != null) {
                    AbstractC6405j.m14283k("screenEntityProcessor");
                    throw null;
                }
                screenEntityProcessor2.m5878a(AbstractC0568v0.m1521f(aiAssistSmartSelectActivity), aiAssistSmartSelectActivity.m5600R(), aiAssistSmartSelectActivity.m5593K(), new C11449a(27, aiAssistSmartSelectActivity));
                ScreenAiViewModel screenAiViewModelM5600R7 = aiAssistSmartSelectActivity.m5600R();
                Context applicationContext6 = aiAssistSmartSelectActivity.getApplicationContext();
                Bitmap bitmapM5601S6 = aiAssistSmartSelectActivity.m5601S();
                C12266a c12266aM1523h2 = AbstractC0568v0.m1523h(screenAiViewModelM5600R7);
                C6237f c6237f2 = AbstractC0899k0.f3948a;
                AbstractC0878d0.m2345C(c12266aM1523h2, ExecutorC6236e.f27668c, null, new ScreenAiViewModel$onEntered$1(screenAiViewModelM5600R7, applicationContext6, bitmapM5601S6, null), 2);
                loggerBase2.mo6511c(AbstractC8471a.m17547h(System.currentTimeMillis() - jCurrentTimeMillis, "collect Screen entity done, time = "), new Object[0]);
                factory = aiAssistSmartSelectActivity.f10405s3;
                if (factory != null) {
                    AbstractC6405j.m14283k("aiSelectStateHandlerFactory");
                    throw null;
                }
                aiSelectMainLayoutBinding12 = aiAssistSmartSelectActivity.f10377d3;
                if (aiSelectMainLayoutBinding12 != null) {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
                aiSelectStateHandlerCreate = factory.create(aiAssistSmartSelectActivity, aiSelectMainLayoutBinding12, aiAssistSmartSelectActivity.m5590H(), aiAssistSmartSelectActivity.m5591I(), aiAssistSmartSelectActivity.m5592J(), aiAssistSmartSelectActivity.m5599Q(), aiAssistSmartSelectActivity.f10391k3, aiAssistSmartSelectActivity.f10393l3, aiAssistSmartSelectActivity.f10329F2, aiAssistSmartSelectActivity.m5596N(), aiAssistSmartSelectActivity.m5603U(), aiAssistSmartSelectActivity.f10336I3);
                aiAssistSmartSelectActivity.f10404r3 = aiSelectStateHandlerCreate;
                aiSelectStateObserver = aiAssistSmartSelectActivity.f10403q3;
                if (aiSelectStateObserver != null) {
                    AbstractC6405j.m14283k("aiSelectStateObserver");
                    throw null;
                }
                if (aiSelectStateHandlerCreate != null) {
                    AbstractC6405j.m14283k("aiSelectStateHandler");
                    throw null;
                }
                aiSelectStateObserver.f11783j = aiSelectStateHandlerCreate;
                aiSelectStateObserver.m5927b();
                SALoggingHelper.f11980a.getClass();
                SALoggingHelper.f11985f = aiAssistSmartSelectActivity.getApplicationContext();
                SALoggingHelper.f11982c = "Force close";
                SALoggingHelper.f11981b = 0;
                DelayedSALoggingHelper.f11966i.getClass();
                DelayedSALoggingHelper.Companion.m5960a(aiAssistSmartSelectActivity);
                BroadcastReceiverUtil broadcastReceiverUtil2 = BroadcastReceiverUtil.f12421a;
                DisplayStateManager$displayListener$1 displayListener2 = aiAssistSmartSelectActivity.m5594L().f11294i;
                SmartSelectCloseReceiver smartSelectCloseReceiver2 = aiAssistSmartSelectActivity.f10352Q3;
                LangPackDownloadReceiver langPackDownloadReceiver2 = (LangPackDownloadReceiver) aiAssistSmartSelectActivity.f10376c4.getValue();
                broadcastReceiverUtil2.getClass();
                AbstractC6405j.m14278f(displayListener2, "displayListener");
                AbstractC6405j.m14278f(smartSelectCloseReceiver2, "smartSelectCloseReceiver");
                AbstractC6405j.m14278f(langPackDownloadReceiver2, "langPackDownloadReceiver");
                BroadcastReceiverUtil.m6072a(aiAssistSmartSelectActivity, displayListener2);
                IntentFilter intentFilter4 = new IntentFilter();
                intentFilter4.addAction("android.intent.action.SCREEN_OFF");
                intentFilter4.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
                intentFilter4.addAction("com.samsung.android.action.START_DOCK_OR_HOME");
                intentFilter4.addAction("com.samsung.pen.INSERT");
                intentFilter4.addAction("com.samsung.keyguard.KEYGUARD_STATE_UPDATE");
                intentFilter4.addAction("com.samsung.android.launcher.TASKBAR_PERFORMED");
                intentFilter4.addAction("com.samsung.android.intent.action.WRITING_TOOLKIT_ACTION");
                IntentFilter intentFilter5 = new IntentFilter();
                intentFilter5.addAction("com.samsung.android.app.smartcapture.GIF_VIEW_READY");
                intentFilter5.addAction("com.samsung.sec.android.clockpackage.alarm.ALARM_ALERT");
                intentFilter5.addAction("com.samsung.settings.action.talkback_toggled");
                intentFilter5.addAction("com.samsung.android.bixby.intent.action.CLIENT_VIEW_STATE_UPDATED");
                intentFilter5.addAction("com.samsung.android.spage.action.NOTICE_START_ACTIVITY");
                intentFilter5.addAction("com.sec.android.intent.action.AIR_BUTTON");
                aiAssistSmartSelectActivity.registerReceiver(smartSelectCloseReceiver2, intentFilter4, 4);
                aiAssistSmartSelectActivity.registerReceiver(smartSelectCloseReceiver2, new IntentFilter("com.samsung.android.app.smartcapture.SMART_SELECT_CROP_MODE_FINISHED"), "com.samsung.android.app.smartcapture.SMART_SELECT_CROP_MODE_FINISHED_PERMISSION", null, 4);
                aiAssistSmartSelectActivity.registerReceiver(smartSelectCloseReceiver2, intentFilter5, 2);
                IntentFilter intentFilter6 = new IntentFilter();
                intentFilter6.addAction("com.samsung.android.settings.action.LANGUAGE_PACK_ADDED");
                intentFilter6.addAction("com.samsung.android.settings.action.LANGUAGE_PACK_REMOVED");
                aiAssistSmartSelectActivity.registerReceiver(langPackDownloadReceiver2, intentFilter6, 2);
                if (aiAssistSmartSelectActivity.m5595M().f11325c) {
                    listM6023a = new RewindImageProvider().m6023a(aiAssistSmartSelectActivity);
                    LoggerBase loggerBase5 = aiAssistSmartSelectActivity.f10412x2;
                    if (listM6023a != null) {
                        size = listM6023a.size();
                    } else {
                        size = 0;
                    }
                    loggerBase5.mo6511c(AbstractC8471a.m17545f(size, "rewind list size = "), new Object[0]);
                    if (listM6023a != null) {
                        contextualActionController2 = aiAssistSmartSelectActivity.f10368Y3;
                        if (contextualActionController2 != null) {
                            AbstractC6405j.m14283k("contextualActionController");
                            throw null;
                        }
                        aiSelectMainLayoutBinding13 = aiAssistSmartSelectActivity.f10377d3;
                        if (aiSelectMainLayoutBinding13 != null) {
                            AbstractC6405j.m14283k("binding");
                            throw null;
                        }
                        PreInteractionView preInteractionView2 = aiSelectMainLayoutBinding13.f11951r2;
                        AbstractC6405j.m14277e(preInteractionView2, "preInteractionView");
                        View viewInflate3 = contextualActionController2.f10227e.inflate(R.layout.ai_select_capsule_contextual_capsule_view, (ViewGroup) preInteractionView2, false);
                        AbstractC6405j.m14276d(viewInflate3, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleView");
                        ContextualCapsuleView contextualCapsuleView2 = (ContextualCapsuleView) viewInflate3;
                        contextualCapsuleView2.m5559d(listM6023a);
                        contextualCapsuleAdaptor = new ContextualCapsuleAdaptor(contextualActionController2.f10223a, new RunnableC2794a(12), new C8956d(22), contextualCapsuleView2, ContextualCapsuleType.CONTEXTUAL_REWIND);
                        aiSelectMainLayoutBinding14 = aiAssistSmartSelectActivity.f10377d3;
                        if (aiSelectMainLayoutBinding14 != null) {
                            AbstractC6405j.m14283k("binding");
                            throw null;
                        }
                        aiSelectMainLayoutBinding14.f11951r2.m6161h(contextualCapsuleAdaptor);
                    }
                }
                obj2 = null;
                aiAssistSmartSelectActivity.m5587D();
            } else {
                if (state instanceof ScreenCaptureState.OnFailed) {
                    Toast.makeText(aiAssistSmartSelectActivity, ((ScreenCaptureState.OnFailed) state).f11828a, 0).show();
                    aiAssistSmartSelectActivity.f10350P3.invoke(Boolean.FALSE);
                } else if (state instanceof ScreenCaptureState.OnUpdate) {
                    aiAssistSmartSelectActivity.f10351Q2 = false;
                    ScreenCaptureState.OnUpdate onUpdate = (ScreenCaptureState.OnUpdate) state;
                    Bitmap bitmap3 = onUpdate.f11830a;
                    AbstractC6405j.m14278f(bitmap3, "<set-?>");
                    aiAssistSmartSelectActivity.f10383g3 = bitmap3;
                    SelectionHandler selectionHandlerM5602T4 = aiAssistSmartSelectActivity.m5602T();
                    Bitmap bitmap4 = onUpdate.f11830a;
                    selectionHandlerM5602T4.f11635w = bitmap4;
                    BixbyResponseServiceManager bixbyResponseServiceManager2 = aiAssistSmartSelectActivity.f10417z3;
                    if (bixbyResponseServiceManager2 == null) {
                        AbstractC6405j.m14283k("bixbyResponseServiceManager");
                        throw null;
                    }
                    AbstractC6405j.m14278f(bitmap4, "bitmap");
                    bixbyResponseServiceManager2.f10216e = bitmap4;
                    AiSelectWindowManager aiSelectWindowManager4 = aiAssistSmartSelectActivity.f10342L3;
                    if (aiSelectWindowManager4 == null) {
                        AbstractC6405j.m14283k("aiSelectWindowManager");
                        throw null;
                    }
                    FrameLayout frameLayout3 = aiAssistSmartSelectActivity.f10331G2;
                    Bitmap screenshot = onUpdate.f11830a;
                    AbstractC6405j.m14278f(screenshot, "screenshot");
                    aiSelectWindowManager4.f11932e.getClass();
                    if (frameLayout3 != null) {
                        ((ImageView) frameLayout3.findViewById(R.id.background_view)).setImageDrawable(new BitmapDrawable(screenshot));
                    }
                    OverlayViewController overlayViewController14 = aiAssistSmartSelectActivity.f10391k3;
                    if (overlayViewController14 != null) {
                        overlayViewController14.m6149f(onUpdate.f11830a);
                    }
                    CapsuleUiViewModel capsuleUiViewModelM5591I8 = aiAssistSmartSelectActivity.m5591I();
                    Bitmap screenshot2 = onUpdate.f11830a;
                    AbstractC6405j.m14278f(screenshot2, "screenshot");
                    capsuleUiViewModelM5591I8.f10814H = screenshot2;
                    CapsuleCreationManager capsuleCreationManager = capsuleUiViewModelM5591I8.f10824e;
                    if (capsuleCreationManager == null) {
                        AbstractC6405j.m14283k("capsuleCreator");
                        throw null;
                    }
                    capsuleCreationManager.f10938b = screenshot2;
                    LiveScrollWindow liveScrollWindow3 = aiAssistSmartSelectActivity.f10335I2;
                    if (liveScrollWindow3 != null) {
                        liveScrollWindow3.m5849s();
                    }
                } else {
                    obj2 = null;
                    if (!(state instanceof ScreenCaptureState.OnEntered)) {
                        throw new C0436e0(7);
                    }
                    if (!aiAssistSmartSelectActivity.f10332G3 && (((liveScrollWindow = aiAssistSmartSelectActivity.f10335I2) == null || !liveScrollWindow.f11452w) && (((liveScrollWindow2 = aiAssistSmartSelectActivity.f10335I2) == null || !liveScrollWindow2.m5843m()) && (overlayViewController = aiAssistSmartSelectActivity.f10391k3) != null))) {
                        OverlayView overlayView3 = overlayViewController.f12735a;
                        Point point3 = new Point(overlayView3.getWidth() / 2, overlayView3.getHeight() / 2);
                        CircleRenderer circleRenderer = overlayView3.f12712b;
                        CircleShader circleShader = circleRenderer.f12551b;
                        circleShader.setFloatUniform("uOpacity", 1.0f);
                        circleShader.setFloatUniform("uScale", 0.1f);
                        circleRenderer.f12560k = true;
                        circleRenderer.m6122c(point3, overlayView3.f12713c, new C4291c(13));
                    }
                }
                obj2 = null;
            }
        }
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding18 = aiAssistSmartSelectActivity.f10377d3;
        return aiSelectMainLayoutBinding18 != null ? aiSelectMainLayoutBinding18.f11951r2 : obj2;
    }
}
