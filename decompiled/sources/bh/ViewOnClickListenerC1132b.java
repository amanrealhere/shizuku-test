package bh;

import ai.C0260c;
import ai.C0261d;
import ai.ViewOnClickListenerC0262e;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.media.AudioManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.C0584b;
import androidx.recyclerview.widget.C0586c;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.model.AppBarModel;
import com.google.android.material.appbar.model.ButtonModel;
import com.google.android.material.appbar.model.view.SuggestAppBarView;
import com.google.android.material.appbar.model.view.ViewPagerAppBarView;
import com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ObjectCapturePopup;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.ExpandableCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.p057ui.ExpandableCapsuleLayout;
import com.samsung.android.app.sdk.deepsky.textextraction.languagepack.OnDeviceLanguage;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.barcode.BarcodeDialogFragment;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.data.p058ui.LanguageSelectFragment;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleView;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenCaptureViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.AiSelectBarcodeQrDialog;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectLiveTranslateTipBinding;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectMainLayoutBinding;
import com.samsung.android.app.smartcapture.aiassist.logging.SALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.BackgroundRenderer;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindContext;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindContextualCapsuleListener;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindImageAdapter;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindImageAdapterLargeScreen;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindItemDecoration;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindViewController;
import com.samsung.android.app.smartcapture.aiassist.translate.contextual.LiveTranslateFtuTooltip;
import com.samsung.android.app.smartcapture.aiassist.util.FocusStrokeUtil;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.reflections.MultiWindowManagerReflection;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.TaskBarUtils;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController;
import com.samsung.android.app.smartcapture.screenrecorder.permission.PermissionManager;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderUtils;
import com.samsung.android.app.smartcapture.screenshot.toolbar.controller.ScreenshotToolbarContainerController;
import com.samsung.android.app.smartcapture.solution.model.BarcodeAction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.AbstractC6405j;
import p115e8.C4208e;
import p367p5.RunnableC8127c;
import p491v.C10599u2;
import p491v.InterfaceC10584r2;
import p526wg.C11449a;

/* JADX INFO: renamed from: bh.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC1132b implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4996a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4997b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f4998c;

    public /* synthetic */ ViewOnClickListenerC1132b(int i11, Object obj, Object obj2) {
        this.f4996a = i11;
        this.f4997b = obj;
        this.f4998c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i11;
        int i12 = this.f4996a;
        boolean z9 = false;
        z9 = false;
        z9 = false;
        Object obj = this.f4998c;
        Object obj2 = this.f4997b;
        switch (i12) {
            case 0:
                AiSelectBarcodeQrDialog.Companion companion = AiSelectBarcodeQrDialog.f11025H;
                ((AiSelectBarcodeQrDialog) obj2).m5754g((BarcodeAction) obj);
                return;
            case 1:
                ObjectCapturePopup.createOverflowButton$lambda$3$lambda$2((ObjectCapturePopup) obj2, (ImageButton) obj, view);
                return;
            case 2:
                LiveTranslateFtuTooltip liveTranslateFtuTooltip = LiveTranslateFtuTooltip.f12415a;
                FrameLayout frameLayout = ((AiSelectLiveTranslateTipBinding) obj).f11941a;
                AbstractC6405j.m14277e(frameLayout, "getRoot(...)");
                liveTranslateFtuTooltip.getClass();
                frameLayout.animate().cancel();
                ((FrameLayout) obj2).removeView(frameLayout);
                return;
            case 3:
                ((BarcodeDialogFragment) obj2).performAction((Action) obj);
                return;
            case 4:
                SuggestAppBarView.generateButton$lambda$15$lambda$14((ButtonModel) obj2, (SuggestAppBarView) obj, view);
                return;
            case 5:
                SuggestAppBarView.setCloseClickListener$lambda$6$lambda$5((AppBarModel.OnClickListener) obj2, (SuggestAppBarView) obj, view);
                return;
            case 6:
                ScreenRecorderController screenRecorderController = (ScreenRecorderController) obj2;
                MultiWindowManagerReflection multiWindowManagerReflection = (MultiWindowManagerReflection) obj;
                if ("all_sounds_with_mic".equals(screenRecorderController.f13937k2.m7191d(screenRecorderController.f13918a, "record_sound", "media_sound"))) {
                    try {
                        boolean zM6643d = SepWrapper.AudioManager.m6643d((AudioManager) screenRecorderController.f13918a.getSystemService("audio"));
                        Log.m7175a("ScreenRecorderController", "checkMicAvailable : isMic is " + zM6643d);
                        if (zM6643d) {
                            Log.m7176b("ScreenRecorderController", "checkMicAvailable : isRecordActive TRUE");
                            i11 = -21138;
                        } else {
                            Log.m7178d("ScreenRecorderController", "checkMicAvailable : isRecordActive FALSE");
                            i11 = 0;
                        }
                    } catch (Exception unused) {
                    }
                    Log.m7178d("ScreenRecorderController", "checkMicAvailable : done - " + i11);
                    if (i11 == -21138) {
                        Log.m7178d("ScreenRecorderController", "Mic is not available");
                        screenRecorderController.m7030s(i11);
                        return;
                    }
                }
                if (ScreenRecorderUtils.m7202h() && screenRecorderController.f13906S2 && multiWindowManagerReflection.m6588q()) {
                    z9 = true;
                }
                screenRecorderController.f13906S2 = z9;
                if (screenRecorderController.f13918a.checkCallingOrSelfPermission("android.permission.RECORD_AUDIO") == -1) {
                    PermissionManager.m7068d(screenRecorderController.f13918a, screenRecorderController.f13952r3, true);
                } else {
                    screenRecorderController.m7016e();
                }
                screenRecorderController.f13886C2.dismiss();
                SmartCaptureSamsungAnalyticsUtils.m6195a("500", "5015");
                return;
            case 7:
                LanguageSelectFragment.addAddLanguageButton$lambda$8$lambda$7((LinearLayout) obj2, (LanguageSelectFragment) obj, view);
                return;
            case 8:
                LanguageSelectFragment.createLanguageItem$lambda$15$lambda$14((LanguageSelectFragment) obj2, (OnDeviceLanguage) obj, view);
                return;
            case 9:
                int i13 = ContextualCapsuleView.f10247s;
                ((C11449a) obj2).invoke();
                SALoggingHelper.m5968h(SALoggingHelper.f11980a, ((ContextualCapsuleView) obj).getContextualActionName());
                return;
            case 10:
                ContextualCapsuleView contextualCapsuleView = (ContextualCapsuleView) obj2;
                List list = (List) obj;
                int i14 = ContextualCapsuleView.f10247s;
                if (contextualCapsuleView.getContext() instanceof RewindContextualCapsuleListener) {
                    Context context = contextualCapsuleView.getContext();
                    AbstractC6405j.m14276d(context, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.aiassist.rewind.RewindContextualCapsuleListener");
                    AiAssistSmartSelectActivity aiAssistSmartSelectActivity = (AiAssistSmartSelectActivity) ((RewindContextualCapsuleListener) context);
                    RewindViewController rewindViewController = new RewindViewController();
                    AiSelectMainLayoutBinding aiSelectMainLayoutBinding = aiAssistSmartSelectActivity.f10377d3;
                    if (aiSelectMainLayoutBinding == null) {
                        AbstractC6405j.m14283k("binding");
                        throw null;
                    }
                    RecyclerView recyclerView = aiSelectMainLayoutBinding.f11952s2;
                    RewindContext rewindContext = new RewindContext(aiAssistSmartSelectActivity, aiSelectMainLayoutBinding, list, (ScreenCaptureViewModel) aiAssistSmartSelectActivity.f10325D2.getValue(), aiAssistSmartSelectActivity.m5600R());
                    aiSelectMainLayoutBinding.f11951r2.m6160g();
                    if (rewindViewController.f12206a == null) {
                        Point point = new Point();
                        if (DeviceUtils.m6343u0()) {
                            Rect rectM6336r = DeviceUtils.m6336r(aiAssistSmartSelectActivity);
                            point.y = (int) (rectM6336r.height() * 0.1f);
                            point.x = (int) (rectM6336r.width() * 0.1f);
                        } else if (DeviceUtils.m6309d0(aiAssistSmartSelectActivity)) {
                            Rect rectM6336r2 = DeviceUtils.m6336r(aiAssistSmartSelectActivity);
                            point.y = aiAssistSmartSelectActivity.getResources().getDimensionPixelSize(R.dimen.rewind_image_item_height_large_screen);
                            point.x = (rectM6336r2.width() * point.y) / rectM6336r2.height();
                        } else {
                            point.y = aiAssistSmartSelectActivity.getResources().getDimensionPixelSize(R.dimen.rewind_image_item_height);
                            point.x = aiAssistSmartSelectActivity.getResources().getDimensionPixelSize(R.dimen.rewind_image_item_width);
                        }
                        RewindItemDecoration rewindItemDecoration = new RewindItemDecoration(aiAssistSmartSelectActivity, point);
                        RewindImageAdapter rewindImageAdapterLargeScreen = DeviceUtils.m6309d0(aiAssistSmartSelectActivity) ? new RewindImageAdapterLargeScreen(point) : new RewindImageAdapter();
                        rewindViewController.f12206a = rewindImageAdapterLargeScreen;
                        rewindImageAdapterLargeScreen.f12166b = new C0260c(z9 ? 1 : 0, rewindViewController, rewindContext);
                        rewindImageAdapterLargeScreen.f12167c = new C0261d(z9 ? 1 : 0, rewindItemDecoration, rewindContext);
                        recyclerView.setLayoutManager(new LinearLayoutManager(0));
                        Context context2 = recyclerView.getContext();
                        AbstractC6405j.m14277e(context2, "getContext(...)");
                        recyclerView.setPadding(0, 0, 0, context2.getResources().getDimensionPixelSize(R.dimen.rewind_image_recycler_padding_bottom));
                        RewindImageAdapter rewindImageAdapter = rewindViewController.f12206a;
                        if (rewindImageAdapter == null) {
                            AbstractC6405j.m14283k("rewindImageAdapter");
                            throw null;
                        }
                        recyclerView.setAdapter(rewindImageAdapter);
                        recyclerView.m1815h(rewindItemDecoration);
                        BackgroundRenderer backgroundRenderer = aiSelectMainLayoutBinding.f11950q2.f12713c;
                        backgroundRenderer.f12534c = true;
                        backgroundRenderer.f12533b = false;
                    }
                    RewindImageAdapter rewindImageAdapter2 = rewindViewController.f12206a;
                    if (rewindImageAdapter2 == null) {
                        AbstractC6405j.m14283k("rewindImageAdapter");
                        throw null;
                    }
                    C0586c c0586c = rewindImageAdapter2.f3072a;
                    C0584b c0584b = c0586c.f2916a;
                    int i15 = c0586c.f2922g + 1;
                    c0586c.f2922g = i15;
                    List list2 = c0586c.f2920e;
                    if (list != list2) {
                        if (list2 == null) {
                            c0586c.f2920e = list;
                            c0586c.f2921f = Collections.unmodifiableList(list);
                            c0584b.mo1926b(0, list.size());
                            c0586c.m1935a();
                        } else {
                            ((Executor) c0586c.f2917b.f28242b).execute(new RunnableC8127c(c0586c, list2, list, i15));
                        }
                    }
                    aiSelectMainLayoutBinding.f11948o2.setVisibility(8);
                    aiSelectMainLayoutBinding.f11953t2.setVisibility(0);
                    Button button = aiSelectMainLayoutBinding.f11954u2;
                    ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
                    AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    Object systemService = aiAssistSmartSelectActivity.getSystemService("window");
                    AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                    Insets insets = ((WindowManager) systemService).getCurrentWindowMetrics().getWindowInsets().getInsets(WindowInsets.Type.navigationBars() | WindowInsets.Type.systemBars());
                    AbstractC6405j.m14277e(insets, "getInsets(...)");
                    int iMax = Math.max(insets.bottom, TaskBarUtils.m6751b(aiAssistSmartSelectActivity));
                    int dimension = (int) aiAssistSmartSelectActivity.getResources().getDimension(R.dimen.rewind_select_button_margin_bottom);
                    int dimension2 = (int) aiAssistSmartSelectActivity.getResources().getDimension(R.dimen.rewind_select_button_margin_bottom_without_bottom_inset);
                    boolean zM6738d = NavigationBarUtils.m6738d(aiAssistSmartSelectActivity);
                    if (DeviceUtils.m6309d0(aiAssistSmartSelectActivity) && iMax > 0) {
                        dimension += iMax;
                    } else if (aiAssistSmartSelectActivity.getResources().getConfiguration().orientation != 2 && !zM6738d) {
                        dimension = dimension2;
                    }
                    layoutParams2.bottomMargin = dimension;
                    FocusStrokeUtil.f12431a.getClass();
                    FocusStrokeUtil.m6087a(button, false);
                    button.setOnClickListener(new ViewOnClickListenerC0262e(aiSelectMainLayoutBinding, rewindViewController, rewindContext, button, 0));
                    int size = list.size() - 1;
                    rewindViewController.f12207b = size;
                    RewindImageAdapter rewindImageAdapter3 = rewindViewController.f12206a;
                    if (rewindImageAdapter3 == null) {
                        AbstractC6405j.m14283k("rewindImageAdapter");
                        throw null;
                    }
                    rewindImageAdapter3.m6018b(size);
                    recyclerView.m1775D0(size);
                }
                SALoggingHelper.m5968h(SALoggingHelper.f11980a, contextualCapsuleView.getContextualActionName());
                return;
            case 11:
                ArrayList arrayList = ((C10599u2) obj).f42341a;
                AbstractC6405j.m14278f(arrayList, "<this>");
                int iIndexOf = arrayList.indexOf(view);
                ViewPager2 viewpager = ((ViewPagerAppBarView) ((C4208e) ((InterfaceC10584r2) obj2)).f21324b).getViewpager();
                if (viewpager != null) {
                    viewpager.m2129f(iIndexOf, true);
                    return;
                }
                return;
            case 12:
                ExpandableCapsuleLayout.bindIconView$lambda$2((ExpandableCapsuleLayout) obj2, (ExpandableCapsule) obj, view);
                return;
            case 13:
                ((ExpandableCapsule) obj2).clickItem((String) obj);
                return;
            default:
                ((ScreenshotToolbarContainerController) obj2).f15258v.setOnClickListener(null);
                ((Runnable) obj).run();
                return;
        }
    }
}
