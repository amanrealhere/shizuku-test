package p015ak;

import android.animation.Animator;
import android.app.ActivityManager;
import android.app.Dialog;
import android.content.res.Resources;
import android.os.Trace;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import androidx.appcompat.widget.SeslProgressBar;
import androidx.lifecycle.C0546k0;
import androidx.lifecycle.C0573y;
import androidx.lifecycle.EnumC0553o;
import aq.C0745o;
import com.samsung.android.aidrawing.view.body.BodyLayoutAnimDelegate;
import com.samsung.android.app.screenrecorder.view.RecordScreenTile;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelperImpl;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.MultimodalCapsuleMenuDrawHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow;
import com.samsung.android.app.smartcapture.aiassist.sticker.PhotoEditorServiceManager;
import com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationActivity;
import com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationOutlineWindow;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.view.RevealImageView;
import com.samsung.android.app.smartcapture.pinscreen.controller.FloatingMenuController;
import com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity;
import com.samsung.android.lvmmanager.LvmManager;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.connection.ServiceExecutor;
import com.samsung.android.sdk.scs.p071ai.extension.lts.LongTextSummarizer;
import com.samsung.android.sesl.visualeffect.lighteffects.processinglight.ProcessingLightConfig;
import com.samsung.android.sesl.visualeffect.lighteffects.processinglight.ProcessingLightEffect;
import com.samsung.android.sesl.visualeffect.lighteffects.transitionlight.TransitionLightControl;
import com.samsung.android.sesl.widget.TurbulentView;
import com.samsung.android.vexfwk.sdk.common.VexFwkHelperBase;
import cr.C3526c;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.RunnableC0129f;
import p039c.DialogC1251m;
import p039c.ViewTreeObserverOnDrawListenerC1246h;
import p042c2.C1422d1;
import p081d2.C3739e0;
import p081d2.C3790r;
import p112e5.C4193a;
import p139f5.C4604s;
import p139f5.C4610v;
import p139f5.ServiceConnectionC4573c0;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: ak.g */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0272g implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f800a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f801b;

    public /* synthetic */ RunnableC0272g(int i11, Object obj) {
        this.f800a = i11;
        this.f801b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ActivityManager.AppTask appTask;
        ActivityManager.RecentTaskInfo taskInfo;
        int i11 = this.f800a;
        Object obj = null;
        Object obj2 = this.f801b;
        switch (i11) {
            case 0:
                boolean z9 = ScreenWriterActivity.f15264M3;
                ((Window) obj2).getInsetsController().hide(WindowInsets.Type.statusBars());
                return;
            case 1:
                C0546k0 c0546k0 = (C0546k0) obj2;
                C0573y c0573y = c0546k0.f2162f;
                if (c0546k0.f2158b == 0) {
                    c0546k0.f2159c = true;
                    c0573y.m1531e(EnumC0553o.ON_PAUSE);
                }
                if (c0546k0.f2157a == 0 && c0546k0.f2159c) {
                    c0573y.m1531e(EnumC0553o.ON_STOP);
                    c0546k0.f2160d = true;
                    return;
                }
                return;
            case 2:
                ((C0745o) obj2).f3608n.mo11473c(Unit.f28134a);
                return;
            case 3:
                SeslProgressBar seslProgressBar = (SeslProgressBar) obj2;
                int i12 = MultimodalCapsuleMenuDrawHelper.f11050b;
                seslProgressBar.setVisibility(0);
                seslProgressBar.bringToFront();
                return;
            case 4:
                ViewTreeObserverOnDrawListenerC1246h viewTreeObserverOnDrawListenerC1246h = (ViewTreeObserverOnDrawListenerC1246h) obj2;
                Runnable runnable = viewTreeObserverOnDrawListenerC1246h.f5187b;
                if (runnable != null) {
                    runnable.run();
                    viewTreeObserverOnDrawListenerC1246h.f5187b = null;
                    return;
                }
                return;
            case 5:
                DialogC1251m.m2985a((DialogC1251m) obj2);
                return;
            case 6:
                PhotoEditorServiceManager photoEditorServiceManager = (PhotoEditorServiceManager) obj2;
                boolean z11 = photoEditorServiceManager.f12241d;
                LoggerBase loggerBase = photoEditorServiceManager.f12239b;
                if (!z11) {
                    loggerBase.mo6511c("PE service was successfully unbound", new Object[0]);
                    return;
                } else {
                    loggerBase.mo6510b("fail to receive message from PE service.", new Object[0]);
                    photoEditorServiceManager.m6047a();
                    return;
                }
            case 7:
                ((RecordScreenTile) obj2).lambda$onClick$0();
                return;
            case 8:
                ((LvmManager) obj2).lambda$release$0();
                return;
            case 9:
                ((LongTextSummarizer) obj2).lambda$request$3();
                return;
            case 10:
                ((ServiceExecutor) obj2).deInit();
                return;
            case 11:
                ((Animator) obj2).resume();
                return;
            case 12:
                ProcessingLightEffect.stopEffectWithAnimation$lambda$2((ProcessingLightEffect) obj2);
                return;
            case 13:
                ((TransitionLightControl) obj2).stop();
                return;
            case 14:
                TurbulentView._init_$lambda$0((TurbulentView) obj2);
                return;
            case 15:
                VexFwkHelperBase.close$lambda$10((VexFwkHelperBase) obj2);
                return;
            case 16:
                ((C3526c) obj2).close();
                return;
            case 17:
                C3790r c3790r = (C3790r) obj2;
                c3790r.f20212j3 = false;
                MotionEvent motionEvent = c3790r.f20201d3;
                AbstractC6405j.m14275c(motionEvent);
                if (motionEvent.getActionMasked() != 10) {
                    throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.");
                }
                c3790r.m11128A(motionEvent);
                return;
            case 18:
                C3739e0 c3739e0 = (C3739e0) obj2;
                Trace.beginSection("measureAndLayout");
                try {
                    c3739e0.f19977a.m11136n(true);
                    Trace.endSection();
                    Trace.beginSection("checkForSemanticsChanges");
                    try {
                        c3739e0.m11060e();
                        Trace.endSection();
                        c3739e0.f19973G = false;
                        return;
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    Trace.endSection();
                    throw th3;
                }
            case 19:
                Iterator it = ((CopyOnWriteArraySet) obj2).iterator();
                if (it.hasNext()) {
                    throw AbstractC2834b.m8490g(it);
                }
                return;
            case 20:
                ((TextExtractionDrawHelperImpl) obj2).showPopupMenu();
                return;
            case 21:
                TextExtractionDrawHelperImpl.showErrorDialog$lambda$25((Dialog) obj2);
                return;
            case 22:
                ContextualTranslationActivity contextualTranslationActivity = (ContextualTranslationActivity) obj2;
                ContextualTranslationActivity.Companion companion = ContextualTranslationActivity.f12351W2;
                if (contextualTranslationActivity.isFinishing() || contextualTranslationActivity.isDestroyed()) {
                    return;
                }
                LiveScrollWindow liveScrollWindow = contextualTranslationActivity.f12362J2;
                if (liveScrollWindow != null && liveScrollWindow.f11452w) {
                    contextualTranslationActivity.getWindow().getDecorView().postDelayed(contextualTranslationActivity.f12373U2, 500L);
                    return;
                }
                LiveScrollWindow liveScrollWindow2 = contextualTranslationActivity.f12362J2;
                if (liveScrollWindow2 != null && liveScrollWindow2.m5843m()) {
                    LiveScrollWindow liveScrollWindow3 = contextualTranslationActivity.f12362J2;
                    if (liveScrollWindow3 == null || !liveScrollWindow3.m5854y()) {
                        contextualTranslationActivity.getWindow().getDecorView().postDelayed(contextualTranslationActivity.f12373U2, 500L);
                        return;
                    } else {
                        contextualTranslationActivity.finish();
                        return;
                    }
                }
                List<ActivityManager.AppTask> appTasks = ((ActivityManager) contextualTranslationActivity.getSystemService(ActivityManager.class)).getAppTasks();
                AbstractC6405j.m14277e(appTasks, "getAppTasks(...)");
                for (Object obj3 : appTasks) {
                    ActivityManager.RecentTaskInfo taskInfo2 = ((ActivityManager.AppTask) obj3).getTaskInfo();
                    if (taskInfo2 != null && taskInfo2.taskId == contextualTranslationActivity.getTaskId()) {
                        obj = obj3;
                        appTask = (ActivityManager.AppTask) obj;
                        if (appTask == null && (taskInfo = appTask.getTaskInfo()) != null && taskInfo.isVisible()) {
                            contextualTranslationActivity.getWindow().getDecorView().postDelayed(contextualTranslationActivity.f12373U2, 500L);
                            return;
                        } else {
                            contextualTranslationActivity.f12376t2.mo6511c("Finish live translate because foreground app was changed", new Object[0]);
                            contextualTranslationActivity.finish();
                            return;
                        }
                    }
                }
                appTask = (ActivityManager.AppTask) obj;
                if (appTask == null) {
                }
                contextualTranslationActivity.f12376t2.mo6511c("Finish live translate because foreground app was changed", new Object[0]);
                contextualTranslationActivity.finish();
                return;
            case 23:
                int i13 = ContextualTranslationOutlineWindow.f12396h;
                ((ContextualTranslationOutlineWindow) obj2).m6067c();
                return;
            case 24:
                ((RevealImageView) obj2).performLongClick();
                return;
            case 25:
                ((C4604s) obj2).m12056b();
                return;
            case 26:
                C4610v c4610v = (C4610v) obj2;
                ServiceConnectionC4573c0 serviceConnectionC4573c0 = c4610v.f22705l;
                if (serviceConnectionC4573c0 != null) {
                    c4610v.f22697d.unbindService(serviceConnectionC4573c0);
                    c4610v.f22705l = null;
                }
                c4610v.f22696c.f22576g.clear();
                return;
            case 27:
                ((C1422d1) obj2).m3114h();
                return;
            case 28:
                BodyLayoutAnimDelegate bodyLayoutAnimDelegate = (BodyLayoutAnimDelegate) obj2;
                int i14 = BodyLayoutAnimDelegate.f9678k;
                ProcessingLightConfig vi_config_default = ProcessingLightConfig.INSTANCE.getVI_CONFIG_DEFAULT();
                vi_config_default.setBlendMode(ProcessingLightConfig.BlendMode.ADD);
                vi_config_default.setDurationInMillis(2500L);
                vi_config_default.setAngle(84.0f);
                ProcessingLightEffect processingLightEffect = new ProcessingLightEffect(bodyLayoutAnimDelegate.f9679d, bodyLayoutAnimDelegate.f9680e.f8784y2, vi_config_default);
                processingLightEffect.start();
                bodyLayoutAnimDelegate.f9682g = processingLightEffect;
                return;
            default:
                FloatingMenuController floatingMenuController = (FloatingMenuController) obj2;
                View view = floatingMenuController.f13527g;
                Resources resources = floatingMenuController.f13528h;
                AbstractC6405j.m14275c(view);
                if (view.getVisibility() == 0) {
                    floatingMenuController.m6944g(4, false);
                    return;
                }
                String strM19442h = AbstractC10177l0.m19442h(resources.getString(R.string.pin_ui_toolbar), " ", resources.getString(R.string.pin_ui_toolbar_activated));
                View view2 = floatingMenuController.f13527g;
                AbstractC6405j.m14275c(view2);
                view2.post(new RunnableC0129f(18, floatingMenuController, strM19442h));
                floatingMenuController.m6944g(0, false);
                return;
        }
    }

    public /* synthetic */ RunnableC0272g(CopyOnWriteArraySet copyOnWriteArraySet, int i11, C4193a c4193a) {
        this.f800a = 19;
        this.f801b = copyOnWriteArraySet;
    }
}
