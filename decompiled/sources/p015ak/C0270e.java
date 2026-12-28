package p015ak;

import af.DialogInterfaceOnClickListenerC0246d;
import ai.C0261d;
import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Insets;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.content.FileProvider;
import androidx.work.impl.WorkDatabase;
import aq.C0749s;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.google.android.material.appbar.AppBarLayout;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.imagen.ImagenComponent;
import com.samsung.android.aidrawing.imagen.delegate.ControlNetDelegate;
import com.samsung.android.aidrawing.view.rootview.RootAnimDelegate;
import com.samsung.android.app.sdk.deepsky.objectcapture.controller.DesignStudioLauncher;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ObjectCaptureDrawHelperImpl;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleFactory;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.TableGridView;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.ViewTableResultViewDialog;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.Handle;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.draw.HandleDrawInfo;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.data.p058ui.TranslateLayoutAnimator;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleVisibilityCallback;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.AiFeatureCapsuleCreator;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.command.DrawingAssistCapsuleCommand;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.MoreMenuDrawHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.util.OutGlowCapsuleHelper;
import com.samsung.android.app.smartcapture.aiassist.util.AiDrawingUtil;
import com.samsung.android.app.smartcapture.aiassist.util.PopOverUtils;
import com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.CustomMaxHeightScrollView;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.pkg.PackageUtils;
import com.samsung.android.app.smartcapture.baseutil.process.AiDrawingProcessKiller;
import com.samsung.android.app.smartcapture.baseutil.process.AiSelectProcessKiller;
import com.samsung.android.app.smartcapture.baseutil.process.MainProcessKiller;
import com.samsung.android.app.smartcapture.baseutil.process.PinUiProcessKiller;
import com.samsung.android.app.smartcapture.baseutil.process.ProcessUtil;
import com.samsung.android.app.smartcapture.baseutil.process.ScreenRecorderProcessKiller;
import com.samsung.android.app.smartcapture.baseutil.process.ScreenWriterProcessKiller;
import com.samsung.android.app.smartcapture.baseutil.process.SettingsProcessKiller;
import com.samsung.android.app.smartcapture.baseutil.process.SmartSelectProcessKiller;
import com.samsung.android.app.smartcapture.baseutil.process.TileServiceProcessKiller;
import com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.DeepskyEngineLock;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.routines.p070v3.internal.HandlerFactoryMetadata;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.PresetEffectColor;
import com.samsung.android.spen.pen.setting.SpenPopupLayout;
import com.sec.spac.core.infra.storage.C3410g;
import java.io.File;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;
import je.C6146a;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import mu.AbstractC7313b0;
import mu.AbstractC7315c0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7340w;
import ng.C7551d;
import p005a4.C0099k;
import p008a7.AbstractC0141l;
import p008a7.C0120a0;
import p008a7.RunnableC0129f;
import p013ah.DialogInterfaceOnClickListenerC0256a;
import p021ay.C0915p1;
import p078d.C3624g;
import p083d4.C3896m1;
import p086d7.AbstractC3954l;
import p086d7.C3949g;
import p114e7.AbstractC4199b;
import p114e7.C4198a;
import p141f7.AbstractC4628f;
import p228j.C5936f;
import p241jf.C6148a;
import p257k3.AbstractC6317a;
import p330ny.C7700e;
import p330ny.C7701f;
import p330ny.C7706k;
import p434ry.C9347x;
import p434ry.C9350y;
import p449t.C9606d;
import p463ty.AbstractC9913l;
import p474u9.AbstractC10177l0;
import p545x9.AbstractC11756i6;
import p566xx.AbstractC12165o;
import p566xx.C12163m;
import p606z6.C13066y;
import py.C8350c;
import py.C8357j;
import py.InterfaceC8354g;
import sy.AbstractC9564c;
import sy.C9572j;
import sy.InterfaceC9582t;

/* JADX INFO: renamed from: ak.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0270e implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f795a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f796b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f797c;

    public /* synthetic */ C0270e(int i11, Object obj, Object obj2) {
        this.f795a = i11;
        this.f796b = obj;
        this.f797c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0290  */
    /* JADX WARN: Code duplicated, block: B:61:0x0299  */
    /* JADX WARN: Code duplicated, block: B:68:0x02d5  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String[] strArrNames;
        Bitmap bitmap;
        int i11 = 1;
        int i12 = 0;
        switch (this.f795a) {
            case 0:
                ScreenWriterActivity screenWriterActivity = (ScreenWriterActivity) this.f796b;
                Runnable runnable = (Runnable) this.f797c;
                boolean z9 = ScreenWriterActivity.f15264M3;
                screenWriterActivity.finish();
                if (runnable == null) {
                    return null;
                }
                runnable.run();
                return null;
            case 1:
                CustomMaxHeightScrollView customMaxHeightScrollView = (CustomMaxHeightScrollView) this.f796b;
                MoreMenuDrawHelper moreMenuDrawHelper = (MoreMenuDrawHelper) this.f797c;
                int i13 = MoreMenuDrawHelper.f11037m;
                OutGlowCapsuleHelper.f11277a.m5810b(customMaxHeightScrollView);
                moreMenuDrawHelper.getF11041d().removeView(moreMenuDrawHelper.m5764d());
                return Unit.f28134a;
            case 2:
                return ObjectCaptureDrawHelperImpl.prepareGenerateStickersCapsule$lambda$7((Activity) this.f796b, (ObjectCaptureDrawHelperImpl) this.f797c);
            case 3:
                return HandlerFactoryMetadata.m8635a((Constructor) this.f796b, (String) this.f797c);
            case 4:
                return PresetEffectColor.startAnimationByState$lambda$10$lambda$8((PresetEffectColor) this.f796b, (PresetEffectColor.State) this.f797c);
            case 5:
                return SpenPopupLayout.titleView_delegate$lambda$1((Context) this.f796b, (SpenPopupLayout) this.f797c);
            case 6:
                return new File(((Context) this.f796b).getNoBackupFilesDir(), AbstractC10177l0.m19441g(((C3410g) this.f797c).f19086a, ".pb"));
            case 7:
                C0261d c0261d = (C0261d) this.f796b;
                ConnectivityManager connectivityManager = (ConnectivityManager) this.f797c;
                synchronized (C3949g.f20561b) {
                    LinkedHashMap linkedHashMap = C3949g.f20562c;
                    linkedHashMap.remove(c0261d);
                    if (linkedHashMap.isEmpty()) {
                        C13066y.m22547e().m22549a(AbstractC3954l.f20574a, "NetworkRequestConstraintController unregister shared callback");
                        connectivityManager.unregisterNetworkCallback(C3949g.f20560a);
                        C3949g.f20563d = null;
                        C3949g.f20564e = false;
                    }
                    break;
                }
                return Unit.f28134a;
            case 8:
                AbstractC4199b abstractC4199b = (AbstractC4199b) this.f796b;
                C4198a c4198a = (C4198a) this.f797c;
                AbstractC4628f abstractC4628f = abstractC4199b.f21312a;
                abstractC4628f.getClass();
                synchronized (abstractC4628f.f22785c) {
                    if (((LinkedHashSet) abstractC4628f.f22787e).remove(c4198a) && ((LinkedHashSet) abstractC4628f.f22787e).isEmpty()) {
                        abstractC4628f.mo12081j();
                    }
                    break;
                }
                return Unit.f28134a;
            case 9:
                AppBarLayout appBarLayout = (AppBarLayout) this.f796b;
                C3896m1 c3896m1 = (C3896m1) this.f797c;
                int i14 = AppBarLayout.f6851U2;
                return "onWindowInsetChanged fitsSystemWindows=" + appBarLayout.getFitsSystemWindows() + " " + appBarLayout.f6894s + " -> " + c3896m1;
            case 10:
                return Handle.updateHandle$lambda$2$lambda$1((Handle) this.f796b, (HandleDrawInfo) this.f797c);
            case 11:
                C0120a0 c0120a0 = (C0120a0) this.f796b;
                UUID uuid = (UUID) this.f797c;
                WorkDatabase workDatabase = c0120a0.f315c;
                AbstractC6405j.m14277e(workDatabase, "getWorkDatabase(...)");
                workDatabase.runInTransaction(new RunnableC0129f(23, c0120a0, uuid));
                AbstractC0141l.m372b(c0120a0.f314b, workDatabase, c0120a0.f317e);
                return Unit.f28134a;
            case 12:
                return ((Function1) this.f796b).invoke((WorkDatabase) this.f797c);
            case 13:
                PreInteractionView preInteractionView = (PreInteractionView) this.f796b;
                RemoteAction remoteAction = (RemoteAction) this.f797c;
                int i15 = PreInteractionView.f12752v2;
                try {
                    ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
                    activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
                    remoteAction.getActionIntent().send(activityOptionsMakeBasic.toBundle());
                    break;
                } catch (PendingIntent.CanceledException e2) {
                    preInteractionView.f12758a.mo6510b(AbstractC2834b.m8492i("sendActionIntent, failed to send: ", e2.getMessage()), new Object[0]);
                }
                return Unit.f28134a;
            case 14:
                C6148a c6148a = (C6148a) this.f796b;
                RootAnimDelegate rootAnimDelegate = (RootAnimDelegate) this.f797c;
                c6148a.invoke();
                rootAnimDelegate.m5098a();
                return Unit.f28134a;
            case 15:
                RootAnimDelegate rootAnimDelegate2 = (RootAnimDelegate) this.f796b;
                C6148a c6148a2 = (C6148a) this.f797c;
                rootAnimDelegate2.m5098a();
                c6148a2.invoke();
                return Unit.f28134a;
            case 16:
                return TranslateLayoutAnimator.playCollapseLayoutAnimation$lambda$3((FrameLayout) this.f796b, (LinearLayout) this.f797c);
            case 17:
                return AbstractC11756i6.m21068b((String) this.f796b, C8350c.f35383c, new InterfaceC8354g[0], new C7700e((C7701f) this.f797c, i12));
            case 18:
                C6146a c6146a = (C6146a) this.f796b;
                C0915p1 c0915p1 = (C0915p1) this.f797c;
                synchronized (c6146a.f27439b) {
                    if (!c6146a.f27438a) {
                        c6146a.f27438a = true;
                        C0749s c0749s = (C0749s) c6146a.f27440c;
                        if (c0749s != null) {
                            try {
                                c0749s.invoke("Request cancelled by caller");
                            } catch (Exception e11) {
                                AbstractC6317a.m14176t("Cancellation listener failed: ", e11.getMessage(), "SpacCancellationSignal", e11);
                            }
                        }
                        break;
                    }
                }
                c0915p1.mo2419e(null);
                return Unit.f28134a;
            case 19:
                ((C3624g) this.f796b).mo1469a((Intent) this.f797c);
                return Unit.f28134a;
            case 20:
                Function0 function0 = (Function0) this.f796b;
                Context context = (Context) this.f797c;
                function0.invoke();
                ProcessUtil.f13327a.getClass();
                AbstractC6405j.m14278f(context, "context");
                context.sendBroadcast(new Intent(context, (Class<?>) AiSelectProcessKiller.class));
                context.sendBroadcast(new Intent(context, (Class<?>) ScreenWriterProcessKiller.class));
                context.sendBroadcast(new Intent(context, (Class<?>) AiDrawingProcessKiller.class));
                context.sendBroadcast(new Intent(context, (Class<?>) SettingsProcessKiller.class));
                context.sendBroadcast(new Intent(context, (Class<?>) TileServiceProcessKiller.class));
                context.sendBroadcast(new Intent(context, (Class<?>) ScreenRecorderProcessKiller.class));
                context.sendBroadcast(new Intent(context, (Class<?>) PinUiProcessKiller.class));
                context.sendBroadcast(new Intent(context, (Class<?>) SmartSelectProcessKiller.class));
                context.sendBroadcast(new Intent(context, (Class<?>) MainProcessKiller.class));
                return Unit.f28134a;
            case 21:
                return new ControlNetDelegate((DrawingActivity) this.f796b, ((ImagenComponent) this.f797c).m4939d());
            case 22:
                C9350y c9350y = (C9350y) this.f796b;
                String str = (String) this.f797c;
                c9350y.getClass();
                Enum[] enumArr = c9350y.f38370a;
                C9347x c9347x = new C9347x(str, enumArr.length);
                for (Enum r1 : enumArr) {
                    c9347x.m18511b(r1.name(), false);
                }
                return c9347x;
            case 23:
                InterfaceC8354g interfaceC8354g = (InterfaceC8354g) this.f796b;
                AbstractC9564c abstractC9564c = (AbstractC9564c) this.f797c;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                C9572j c9572j = abstractC9564c.f39264a;
                AbstractC9913l.m19171m(interfaceC8354g, abstractC9564c);
                int iMo17476j = interfaceC8354g.mo17476j();
                for (int i16 = 0; i16 < iMo17476j; i16++) {
                    List listMo17478l = interfaceC8354g.mo17478l(i16);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listMo17478l) {
                        if (obj instanceof InterfaceC9582t) {
                            arrayList.add(obj);
                        }
                    }
                    InterfaceC9582t interfaceC9582t = (InterfaceC9582t) AbstractC7332o.m15751m0(arrayList);
                    if (interfaceC9582t != null && (strArrNames = interfaceC9582t.names()) != null) {
                        for (String str2 : strArrNames) {
                            String str3 = AbstractC6405j.m14274b(interfaceC8354g.mo17472f(), C8357j.f35406b) ? "enum value" : "property";
                            if (linkedHashMap2.containsKey(str2)) {
                                String message = "The suggested name '" + str2 + "' for " + str3 + ' ' + interfaceC8354g.mo17477k(i16) + " is already one of the names for " + str3 + ' ' + interfaceC8354g.mo17477k(((Number) AbstractC7313b0.m15637d(str2, linkedHashMap2)).intValue()) + " in " + interfaceC8354g;
                                AbstractC6405j.m14278f(message, "message");
                                throw new C7706k(message);
                            }
                            linkedHashMap2.put(str2, Integer.valueOf(i16));
                        }
                    }
                }
                return linkedHashMap2.isEmpty() ? C7340w.f30922a : linkedHashMap2;
            case 24:
                List list = (List) this.f796b;
                C7551d c7551d = (C7551d) this.f797c;
                DeepskyEngineLock deepskyEngineLock = DeepskyEngineLock.f16967a;
                List listM15714C = AbstractC7332o.m15714C(list, 1);
                if (listM15714C.isEmpty()) {
                    c7551d.invoke();
                    return Unit.f28134a;
                }
                DeepskyEngineLock deepskyEngineLock2 = DeepskyEngineLock.f16967a;
                DeepskyEngineLock.Engine engine = (DeepskyEngineLock.Engine) AbstractC7332o.m15720H(listM15714C);
                C0270e c0270e = new C0270e(24, listM15714C, c7551d);
                deepskyEngineLock2.getClass();
                return DeepskyEngineLock.m8044a(engine, "DeepskyTextExtractor", c0270e);
            case 25:
                return CapsuleFactory.createViewTableCapsule$lambda$3((CapsuleFactory) this.f796b, (List) this.f797c);
            case 26:
                return ((C12163m) this.f796b).m21641b((CharSequence) this.f797c);
            case 27:
                return ViewTableResultViewDialog.createTableView$lambda$25((ViewTableResultViewDialog) this.f796b, (C6415t) this.f797c);
            case 28:
                return ViewTableResultViewDialog.startTableActionMode$lambda$35$lambda$34((ViewTableResultViewDialog) this.f796b, (TableGridView) this.f797c);
            default:
                AiFeatureCapsuleCreator aiFeatureCapsuleCreator = (AiFeatureCapsuleCreator) this.f796b;
                Pair pair = (Pair) this.f797c;
                aiFeatureCapsuleCreator.f10915j.invoke();
                DrawingAssistCapsuleCommand drawingAssistCapsuleCommand = new DrawingAssistCapsuleCommand(aiFeatureCapsuleCreator.f10917l, (String) pair.f28131a);
                LoggerBase loggerBase = drawingAssistCapsuleCommand.f11009j;
                if (PackageUtils.m6555a(drawingAssistCapsuleCommand.m5750c(), 128, DesignStudioLauncher.SKETCHBOOK_PACKAGE_NAME)) {
                    RectF rectFM5749b = drawingAssistCapsuleCommand.m5749b();
                    Bitmap bitmap2 = drawingAssistCapsuleCommand.f10995g;
                    if (bitmap2 == null) {
                        AbstractC6405j.m14283k("screenshot");
                        throw null;
                    }
                    if (drawingAssistCapsuleCommand.m5751d().f11889i2 && (bitmap = drawingAssistCapsuleCommand.m5751d().f11891k2) != null) {
                        if (bitmap.isRecycled()) {
                            loggerBase.mo6510b("isTranslationMode. the bitmap already is recycled. send original bitmap.", new Object[0]);
                        } else {
                            loggerBase.mo6511c("isTranslationMode. send translatedBitmap to AiDrawing.", new Object[0]);
                            new Canvas(bitmap2).drawBitmap(bitmap, rectFM5749b.left, rectFM5749b.top, (Paint) null);
                        }
                    }
                    AiDrawingUtil aiDrawingUtil = AiDrawingUtil.f12420a;
                    Context contextM5750c = drawingAssistCapsuleCommand.m5750c();
                    aiDrawingUtil.getClass();
                    float f11 = rectFM5749b.left;
                    if (f11 < 0.0f || rectFM5749b.top < 0.0f) {
                        Log.m6502b("AiDrawing", "callAiDrawing : Invalid rect size : " + f11 + ArcCommonLog.TAG_COMMA + rectFM5749b.top);
                    } else if (rectFM5749b.width() + f11 > bitmap2.getWidth()) {
                        StringBuilder sbM8502s = AbstractC2834b.m8502s("callAiDrawing : rect size is over than screenshot, screenshot's w, h = ", " x ", ", rect = ", bitmap2.getWidth(), bitmap2.getHeight());
                        sbM8502s.append(rectFM5749b);
                        Log.m6502b("AiDrawing", sbM8502s.toString());
                    } else if (rectFM5749b.height() + rectFM5749b.top > bitmap2.getHeight()) {
                        StringBuilder sbM8502s2 = AbstractC2834b.m8502s("callAiDrawing : rect size is over than screenshot, screenshot's w, h = ", " x ", ", rect = ", bitmap2.getWidth(), bitmap2.getHeight());
                        sbM8502s2.append(rectFM5749b);
                        Log.m6502b("AiDrawing", sbM8502s2.toString());
                    } else {
                        Intent intent = new Intent("com.samsung.android.app.sketchbook.action.GET_CONTENT");
                        intent.setPackage(DesignStudioLauncher.SKETCHBOOK_PACKAGE_NAME);
                        intent.addCategory("android.intent.category.DEFAULT");
                        intent.putExtra("type", "image");
                        intent.putExtra("packageInfo", "com.samsung.android.app.smartcapture");
                        intent.putExtra("returnType", "done");
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap2, (int) rectFM5749b.left, (int) rectFM5749b.top, (int) rectFM5749b.width(), (int) rectFM5749b.height(), (Matrix) null, false);
                        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
                        Uri uriM814d = FileProvider.m814d(contextM5750c, new File(AiDrawingUtil.m6069a(contextM5750c, bitmapCreateBitmap)), AbstractC10177l0.m19441g(contextM5750c.getPackageName(), ".fileprovider"));
                        if (uriM814d != null) {
                            intent.putExtra("sourceImage", uriM814d);
                            intent.addFlags(67);
                            contextM5750c.grantUriPermission(DesignStudioLauncher.SKETCHBOOK_PACKAGE_NAME, uriM814d, 67);
                        }
                        if (contextM5750c instanceof Activity) {
                            PopOverUtils.f12447a.getClass();
                            if (DexUtils.m6360i(contextM5750c.getDisplay())) {
                                Rune.f13043a.getClass();
                                if (Rune.f13100z0) {
                                    Log.m6501a("AiDrawing", "try to start activity using popover.");
                                    Activity activity = (Activity) contextM5750c;
                                    activity.startActivityForResult(intent, 1, PopOverUtils.m6099a(PopOverUtils.f12447a, activity, (int) rectFM5749b.centerX(), (int) rectFM5749b.centerY()));
                                } else {
                                    Log.m6501a("AiDrawing", "start activity using bottom sheet.");
                                    ((Activity) contextM5750c).startActivityForResult(intent, 1);
                                }
                            } else {
                                Object systemService = contextM5750c.getSystemService("window");
                                AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                                WindowManager windowManager = (WindowManager) systemService;
                                Insets insetsIgnoringVisibility = windowManager.getCurrentWindowMetrics().getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout());
                                AbstractC6405j.m14277e(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
                                int i17 = insetsIgnoringVisibility.left + insetsIgnoringVisibility.right;
                                int i18 = insetsIgnoringVisibility.top + insetsIgnoringVisibility.bottom;
                                Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
                                AbstractC6405j.m14277e(bounds, "getBounds(...)");
                                int iWidth = bounds.width() - i17;
                                int rotation = windowManager.getDefaultDisplay().getRotation();
                                if (rotation == 0 || rotation == 2) {
                                    iWidth += i17;
                                }
                                Point point = new Point(iWidth, bounds.height() - i18);
                                if (((int) (Math.min(point.x, point.y) / contextM5750c.getResources().getDisplayMetrics().density)) >= 600) {
                                    String string = contextM5750c.getResources().getConfiguration().toString();
                                    AbstractC6405j.m14277e(string, "toString(...)");
                                    List listM21661P = AbstractC12165o.m21661P(string, new String[]{" "}, 6);
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Object obj2 : listM21661P) {
                                        if (AbstractC12165o.m21672s((String) obj2, "mWindowingMode", false)) {
                                            arrayList2.add(obj2);
                                        }
                                    }
                                    int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList2, 10));
                                    if (iM15647a < 16) {
                                        iM15647a = 16;
                                    }
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap(iM15647a);
                                    Iterator it = arrayList2.iterator();
                                    while (it.hasNext()) {
                                        List listM21661P2 = AbstractC12165o.m21661P((String) it.next(), new String[]{"="}, 6);
                                        linkedHashMap3.put((String) listM21661P2.get(0), (String) listM21661P2.get(1));
                                    }
                                    if (!AbstractC6405j.m14274b(linkedHashMap3.get("mWindowingMode"), "multi-window") && !AbstractC6405j.m14274b(linkedHashMap3.get("mWindowingMode"), "freeform")) {
                                        Rune.f13043a.getClass();
                                        if (Rune.f13100z0) {
                                            Log.m6501a("AiDrawing", "try to start activity using popover.");
                                            Activity activity2 = (Activity) contextM5750c;
                                            activity2.startActivityForResult(intent, 1, PopOverUtils.m6099a(PopOverUtils.f12447a, activity2, (int) rectFM5749b.centerX(), (int) rectFM5749b.centerY()));
                                        }
                                    }
                                }
                                Log.m6501a("AiDrawing", "start activity using bottom sheet.");
                                ((Activity) contextM5750c).startActivityForResult(intent, 1);
                            }
                            loggerBase.mo6511c("Drawing Assist is started. Hide capsules.", new Object[0]);
                            CapsuleVisibilityCallback capsuleVisibilityCallback = drawingAssistCapsuleCommand.f10994f;
                            if (capsuleVisibilityCallback == null) {
                                AbstractC6405j.m14283k("capsuleVisibilityCallback");
                                throw null;
                            }
                            ((CapsuleUiViewModel) capsuleVisibilityCallback).m5693k();
                        }
                    }
                } else {
                    String string2 = drawingAssistCapsuleCommand.m5750c().getResources().getString(R.string.request_to_open_settings);
                    AbstractC6405j.m14277e(string2, "getString(...)");
                    String str4 = String.format(string2, Arrays.copyOf(new Object[]{drawingAssistCapsuleCommand.f11008i}, 1));
                    C0099k c0099k = new C0099k(new C9606d(drawingAssistCapsuleCommand.m5750c(), R.style.SeslDialogTheme));
                    C5936f c5936f = (C5936f) c0099k.f268c;
                    c5936f.f26599f = str4;
                    DialogInterfaceOnClickListenerC0256a dialogInterfaceOnClickListenerC0256a = new DialogInterfaceOnClickListenerC0256a(i12);
                    c5936f.f26602i = c5936f.f26594a.getText(R.string.cancel);
                    c5936f.f26603j = dialogInterfaceOnClickListenerC0256a;
                    c0099k.m329z(R.string.settings, new DialogInterfaceOnClickListenerC0246d(i11, drawingAssistCapsuleCommand));
                    c0099k.m322s().show();
                }
                return Unit.f28134a;
        }
    }
}
