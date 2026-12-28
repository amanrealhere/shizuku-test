package af;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Process;
import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.Toast;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.model.view.ViewPagerAppBarView;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.settings.AiDrawingFtuDialog;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsProvider;
import com.samsung.android.aidrawing.view.anim.AiDrawingAnimator;
import com.samsung.android.aidrawing.view.anim.FtuAnimator;
import com.samsung.android.aidrawing.view.ftu.FtuController;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.capsule.GenerateStickersCapsule;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.popup.PopupMenuHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.SimpleCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.ToggleCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.ViewTableCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.ViewTableResultViewDialog;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper.MultiSelectAreaBarHelper;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.CalendarEventWriter;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.MultiAddEventActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.BasicCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.MoreMenuDrawHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.observer.CapsuleStatusObservable;
import com.samsung.android.app.smartcapture.aiassist.logging.SALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleAction;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.PopupCapsuleData;
import com.samsung.android.app.smartcapture.aiassist.p061vi.AiSelectAnimator;
import com.samsung.android.app.smartcapture.aiassist.setting.AiSelectIntelligentSettingsActivity;
import com.samsung.android.app.smartcapture.aiassist.setting.FirstTimeUseAiSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.translate.TranslateLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationActivity;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.CustomMaxHeightScrollView;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.MoreButtonLayout;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.TextButtonLayout;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.app.smartcapture.pinscreen.controller.text.TextExtractionHelper;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController;
import com.samsung.android.app.smartcapture.screenrecorder.view.CountdownView;
import com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonViewListener;
import com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity;
import com.samsung.android.app.smartcapture.screenwriter.spen.SPenPageDocHelper;
import com.samsung.android.app.smartcapture.screenwriter.toolbar.ToolbarController;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.app.smartcapture.smartselect.view.CropView;
import com.samsung.android.app.smartcapture.smartselect.view.CropViewSelectListener;
import com.samsung.android.app.smartcapture.smartselect.view.PinResizableCropView;
import com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.p064ia.support.IaConstants;
import com.samsung.android.spen.pen.document.SpenHistoryUpdateInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import lb.C6671d;
import lb.C6676i;
import lb.C6686s;
import p008a7.C0153r;
import p015ak.C0270e;
import p083d4.C3899n1;
import p115e8.C4208e;
import p191hb.C5374f;
import p491v.C10599u2;
import p491v.InterfaceC10584r2;

/* JADX INFO: renamed from: af.f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC0248f implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f740a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f741b;

    public /* synthetic */ ViewOnClickListenerC0248f(int i11, Object obj) {
        this.f740a = i11;
        this.f741b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i11 = this.f740a;
        int i12 = 1;
        Object obj = this.f741b;
        switch (i11) {
            case 0:
                AiDrawingFtuDialog aiDrawingFtuDialog = (AiDrawingFtuDialog) obj;
                aiDrawingFtuDialog.m5027b();
                AlertDialog alertDialog = aiDrawingFtuDialog.f9457c;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                    return;
                }
                return;
            case 1:
                ScreenWriterActivity screenWriterActivity = (ScreenWriterActivity) obj;
                boolean z9 = ScreenWriterActivity.f15264M3;
                if (screenWriterActivity.m7486h()) {
                    return;
                }
                if (screenWriterActivity.f15285I2) {
                    screenWriterActivity.m7482T();
                    return;
                } else {
                    screenWriterActivity.m7481S();
                    return;
                }
            case 2:
                AiSelectIntelligentSettingsActivity aiSelectIntelligentSettingsActivity = (AiSelectIntelligentSettingsActivity) obj;
                int i13 = AiSelectIntelligentSettingsActivity.f12208s2;
                Intent intent = new Intent("com.samsung.android.settings.action.INTELLIGENT_FEATURES_GLOBAL_SETTINGS");
                intent.putExtra(IaConstants.KEY_CALLING_PACKAGE, aiSelectIntelligentSettingsActivity.getPackageName());
                aiSelectIntelligentSettingsActivity.startActivity(intent);
                return;
            case 3:
                int i14 = FirstTimeUseAiSelectActivity.f12232u2;
                ((FirstTimeUseAiSelectActivity) obj).finish();
                return;
            case 4:
                GenerateStickersCapsule.lambda$2$lambda$1((GenerateStickersCapsule) obj, view);
                return;
            case 5:
                PopupMenuHelper.menuItemButtonOnClickListener$lambda$0((PopupMenuHelper) obj, view);
                return;
            case 6:
                ((PopupCapsuleData) obj).f12060c.run();
                return;
            case 7:
                ((TranslateLayoutManager) obj).m6053e();
                return;
            case 8:
                ContextualTranslationActivity.Companion companion = ContextualTranslationActivity.f12351W2;
                ((ContextualTranslationActivity) obj).finish();
                return;
            case 9:
                ToolbarController toolbarController = (ToolbarController) obj;
                SPenPageDocHelper sPenPageDocHelper = toolbarController.f15638z2.f15291L;
                sPenPageDocHelper.f15575d.removeAllObject();
                sPenPageDocHelper.f15575d.commitHistory(new SpenHistoryUpdateInfo());
                toolbarController.m7562c();
                return;
            case 10:
                FtuController ftuController = (FtuController) obj;
                new AiDrawingSettingsProvider(ftuController.f9725a).f9482c.edit().putBoolean("PREF_KEY_NEED_FTU", false).apply();
                FlowFactory.f8474a.getClass();
                FlowFactory.f8476c.f8552d.m4809a(FlowEvent.UpdateGuideTextVisibility.f8541a, "");
                FtuAnimator ftuAnimator = ftuController.f9728d;
                if (ftuAnimator == null) {
                    AbstractC6405j.m14283k("ftuAnimator");
                    throw null;
                }
                final C0153r c0153r = new C0153r(25, ftuController);
                View view2 = (View) ftuAnimator.f9585g.get(2);
                LinearInterpolator linearInterpolator = ftuAnimator.f9599u;
                ObjectAnimator objectAnimatorM5051b = AiDrawingAnimator.m5051b(ftuAnimator, view2, 1.0f, 0.0f, 0, linearInterpolator, ftuAnimator.f9597s);
                ObjectAnimator objectAnimatorM5051b2 = AiDrawingAnimator.m5051b(ftuAnimator, ftuAnimator.f9583e, 1.0f, 0.0f, 0, linearInterpolator, ftuAnimator.f9597s);
                ObjectAnimator objectAnimatorM5051b3 = AiDrawingAnimator.m5051b(ftuAnimator, ftuAnimator.f9584f, 1.0f, 0.0f, 0, linearInterpolator, ftuAnimator.f9597s);
                ObjectAnimator objectAnimatorM5051b4 = AiDrawingAnimator.m5051b(ftuAnimator, ftuAnimator.f9586h, 1.0f, 0.0f, 0, linearInterpolator, ftuAnimator.f9597s);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorM5051b, objectAnimatorM5051b2, objectAnimatorM5051b3, objectAnimatorM5051b4);
                animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.FtuAnimator$playFtuFinishAnimation$lambda$0$$inlined$doOnEnd$1
                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        c0153r.invoke();
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                    }
                });
                animatorSet.start();
                return;
            case 11:
                TextExtractionHelper textExtractionHelper = (TextExtractionHelper) obj;
                if (textExtractionHelper.f13736t != null) {
                    textExtractionHelper.m6984d();
                    return;
                } else {
                    if (textExtractionHelper.f13732p) {
                        return;
                    }
                    textExtractionHelper.f13732p = true;
                    textExtractionHelper.f13719c.findViewById(R.id.progress_dialog_pin).setVisibility(0);
                    textExtractionHelper.f13722f.mo6511c("TextExtraction deferred until extraction completes", new Object[0]);
                    return;
                }
            case 12:
                MultiSelectAreaBarHelper.createOverlayView$lambda$10((MultiSelectAreaBarHelper) obj, view);
                return;
            case 13:
                MoreButtonLayout moreButtonLayout = (MoreButtonLayout) obj;
                List list = (List) moreButtonLayout.capsuleListSupplier.get();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    moreButtonLayout.f12817f.m6514d(AbstractC2834b.m8492i("More button : ", ((Capsule) it.next()).getF12014e()), new Object[0]);
                }
                MoreMenuDrawHelper moreMenuDrawHelper = moreButtonLayout.f12816e;
                if (moreMenuDrawHelper == null) {
                    SALoggingHelper sALoggingHelper = SALoggingHelper.f11980a;
                    CapsuleAction capsuleAction = CapsuleAction.MORE;
                    sALoggingHelper.getClass();
                    SALoggingHelper.m5962b(capsuleAction);
                    Runnable runnable = moreButtonLayout.onServiceCloseCallback;
                    moreButtonLayout.getLocationInWindow(new int[2]);
                    View rootView = moreButtonLayout.getRootView();
                    AbstractC6405j.m14276d(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
                    MoreMenuDrawHelper moreMenuDrawHelper2 = new MoreMenuDrawHelper(moreButtonLayout, list, runnable, (ViewGroup) rootView);
                    moreMenuDrawHelper2.m5770j();
                    moreButtonLayout.f12816e = moreMenuDrawHelper2;
                    moreButtonLayout.dismissCapsuleDialogCallback.run();
                    return;
                }
                if (moreMenuDrawHelper != null) {
                    ArrayList arrayList = moreMenuDrawHelper.f11045h;
                    if (moreMenuDrawHelper.f11044g != null) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            ((CapsuleStatusObservable) it2.next()).mo5730b();
                        }
                        arrayList.clear();
                        CustomMaxHeightScrollView customMaxHeightScrollView = (CustomMaxHeightScrollView) moreMenuDrawHelper.m5764d().findViewById(R.id.entity_scroll_view);
                        AiSelectAnimator aiSelectAnimator = AiSelectAnimator.f12476a;
                        AbstractC6405j.m14275c(customMaxHeightScrollView);
                        boolean z11 = moreMenuDrawHelper.f11048k;
                        C0270e c0270e = new C0270e(i12, customMaxHeightScrollView, moreMenuDrawHelper);
                        aiSelectAnimator.getClass();
                        AiSelectAnimator.m6111d(customMaxHeightScrollView, z11, c0270e);
                    }
                }
                moreButtonLayout.f12816e = null;
                return;
            case 14:
                TextButtonLayout textButtonLayout = (TextButtonLayout) obj;
                if (textButtonLayout.isChecked) {
                    textButtonLayout.isChecked = false;
                    View.OnClickListener onClickListener = textButtonLayout.offListener;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                        return;
                    }
                    return;
                }
                textButtonLayout.isChecked = true;
                View.OnClickListener onClickListener2 = textButtonLayout.onListener;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(view);
                    return;
                }
                return;
            case 15:
                C6671d c6671d = (C6671d) obj;
                EditText editText = c6671d.f29121i;
                if (editText == null) {
                    return;
                }
                Editable text = editText.getText();
                if (text != null) {
                    text.clear();
                }
                c6671d.m14799p();
                return;
            case 16:
                ((C6676i) obj).m14782t();
                return;
            case 17:
                C6686s c6686s = (C6686s) obj;
                EditText editText2 = c6686s.f29219f;
                if (editText2 == null) {
                    return;
                }
                int selectionEnd = editText2.getSelectionEnd();
                EditText editText3 = c6686s.f29219f;
                if (editText3 == null || !(editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                    c6686s.f29219f.setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    c6686s.f29219f.setTransformationMethod(null);
                }
                if (selectionEnd >= 0) {
                    c6686s.f29219f.setSelection(selectionEnd);
                }
                c6686s.m14799p();
                return;
            case 18:
                ScreenRecorderController screenRecorderController = (ScreenRecorderController) obj;
                screenRecorderController.getClass();
                SmartCaptureSamsungAnalyticsUtils.m6195a("500", "5014");
                screenRecorderController.f13886C2.cancel();
                return;
            case 19:
                PinResizableCropView pinResizableCropView = (PinResizableCropView) obj;
                int i15 = PinResizableCropView.f16252I2;
                if (pinResizableCropView.f16259C2) {
                    return;
                }
                pinResizableCropView.f16259C2 = true;
                pinResizableCropView.f16261E2.sendEmptyMessageDelayed(0, 1000L);
                Context context = pinResizableCropView.getContext();
                Rect rect = pinResizableCropView.f16267d;
                if (context == null) {
                    Log.m6502b("CaptureUtils", "isPossibleScreenCapture() : context is NULL!!!");
                } else if (CaptureUtils.m6719d(context, rect) != null) {
                    Log.m6504d("PinResizableCropView", "inPossibleScreenCapture : bitmap is not null, return true");
                    pinResizableCropView.f16264M.m6693e();
                    CropViewSelectListener cropViewSelectListener = pinResizableCropView.f16254H2;
                    Rect rect2 = pinResizableCropView.f16267d;
                    cropViewSelectListener.mo7636a(rect2, CropView.m7754a(rect2), pinResizableCropView.getResources().getInteger(R.integer.gif_down_scale_high_rate));
                    SmartCaptureSamsungAnalyticsUtils.m6195a("304", "3041");
                    SmartCaptureSamsungAnalyticsUtils.m6196b("304", "3042", DeviceUtils.m6277B(pinResizableCropView.getContext()).getPackageName());
                    return;
                }
                Toast.makeText(new ContextThemeWrapper(pinResizableCropView.getContext(), android.R.style.Theme.DeviceDefault.Light), pinResizableCropView.getResources().getString(R.string.unable_to_capture_screen), 0).show();
                ((SmartClipMainService) pinResizableCropView.getSmartSelectEnv()).m7628u();
                return;
            case 20:
                ResizableCropView resizableCropView = (ResizableCropView) obj;
                int i16 = ResizableCropView.f16256F2;
                if (resizableCropView.f16259C2) {
                    return;
                }
                resizableCropView.f16259C2 = true;
                resizableCropView.f16261E2.sendEmptyMessageDelayed(0, 1000L);
                resizableCropView.f16265Q = true;
                resizableCropView.f16260D2.mo6218h();
                CropViewSelectListener cropViewSelectListener2 = resizableCropView.f16288y2;
                Rect rect3 = resizableCropView.f16267d;
                cropViewSelectListener2.mo7636a(rect3, CropView.m7754a(rect3), resizableCropView.getResources().getInteger(R.integer.gif_down_scale_high_rate));
                resizableCropView.f16264M.m6693e();
                resizableCropView.mo7781p();
                return;
            case 21:
                FloatingButtonViewListener floatingButtonViewListener = ((CountdownView) obj).f14477k;
                if (floatingButtonViewListener != null) {
                    ScreenRecorderController screenRecorderController2 = (ScreenRecorderController) floatingButtonViewListener;
                    if (screenRecorderController2.f13958u2 != null) {
                        com.samsung.android.app.smartcapture.screenrecorder.util.Log.m7175a("ScreenRecorderController", "cancel count down timer");
                        screenRecorderController2.f13958u2.cancel();
                        screenRecorderController2.f13958u2.onFinish();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                C10599u2 c10599u2 = (C10599u2) obj;
                InterfaceC10584r2 interfaceC10584r2 = c10599u2.f42342b;
                if (interfaceC10584r2 != null) {
                    ArrayList arrayList2 = c10599u2.f42341a;
                    AbstractC6405j.m14278f(arrayList2, "<this>");
                    int iIndexOf = arrayList2.indexOf(view);
                    ViewPager2 viewpager = ((ViewPagerAppBarView) ((C4208e) interfaceC10584r2).f21324b).getViewpager();
                    if (viewpager != null) {
                        viewpager.m2129f(iIndexOf, true);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                MultiAddEventActivity multiAddEventActivity = (MultiAddEventActivity) obj;
                if (multiAddEventActivity.f10300x2) {
                    return;
                }
                CalendarEventWriter.f10266a.getClass();
                if (multiAddEventActivity.checkPermission("android.permission.WRITE_CALENDAR", Process.myPid(), Process.myUid()) == 0) {
                    multiAddEventActivity.m5577E();
                    return;
                } else {
                    multiAddEventActivity.requestPermissions(new String[]{"android.permission.WRITE_CALENDAR"}, 1001);
                    return;
                }
            case 24:
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity = (AiAssistSmartSelectActivity) obj;
                AiAssistSmartSelectActivity.Companion companion2 = AiAssistSmartSelectActivity.f10317q4;
                if (DeviceUtils.m6307c0(aiAssistSmartSelectActivity.getApplicationContext()) && !DeviceUtils.m6309d0(aiAssistSmartSelectActivity.getApplicationContext())) {
                    new C3899n1(aiAssistSmartSelectActivity.getWindow(), new C5374f(aiAssistSmartSelectActivity.getWindow().getDecorView())).f20465a.hide(1 & (-9));
                }
                SALoggingHelper.f11980a.getClass();
                SALoggingHelper.f11982c = "Close button";
                AiAssistSmartSelectActivity.m5583G(aiAssistSmartSelectActivity, false, null, false, 6);
                return;
            case 25:
                ((SimpleCapsule) obj).click();
                return;
            case 26:
                ((ToggleCapsule) obj).toggle();
                return;
            case 27:
                ((ViewTableCapsule) obj).click();
                return;
            case 28:
                int i17 = BasicCapsuleAdaptor.f10871p;
                ((BasicCapsuleAdaptor) obj).mo5718u();
                return;
            default:
                ViewTableResultViewDialog.createTableView$lambda$29$lambda$28((C6415t) obj, view);
                return;
        }
    }
}
