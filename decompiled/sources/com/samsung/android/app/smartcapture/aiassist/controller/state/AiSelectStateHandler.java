package com.samsung.android.app.smartcapture.aiassist.controller.state;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectResult;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.LayerType;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.AiSelectUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.ObjectCaptureViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.GestureState;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.GestureStateManager;
import com.samsung.android.app.smartcapture.aiassist.controller.objectcapture.ObjectCaptureDataManager;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.SelectionHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropHandlerViewController;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropHandlerViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectMainLayoutBinding;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import com.samsung.android.app.smartcapture.solution.model.ClippedImageEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.ObjectCaptureDrawHelperWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/AiSelectStateHandler;", "", "Factory", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiSelectStateHandler {

    /* JADX INFO: renamed from: a */
    public final AiAssistSmartSelectActivity f11759a;

    /* JADX INFO: renamed from: b */
    public final AiSelectMainLayoutBinding f11760b;

    /* JADX INFO: renamed from: c */
    public final AiSelectUiViewModel f11761c;

    /* JADX INFO: renamed from: d */
    public final CapsuleUiViewModel f11762d;

    /* JADX INFO: renamed from: e */
    public final CropHandlerViewModel f11763e;

    /* JADX INFO: renamed from: f */
    public final ObjectCaptureViewModel f11764f;

    /* JADX INFO: renamed from: g */
    public final OverlayViewController f11765g;

    /* JADX INFO: renamed from: h */
    public final CropHandlerViewController f11766h;

    /* JADX INFO: renamed from: i */
    public final CropBoundaryHolder f11767i;

    /* JADX INFO: renamed from: j */
    public final GestureStateManager f11768j;

    /* JADX INFO: renamed from: k */
    public final TextExtractionViewModel f11769k;

    /* JADX INFO: renamed from: l */
    public final SelectionHandler f11770l;

    /* JADX INFO: renamed from: m */
    public boolean f11771m;

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bg\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/AiSelectStateHandler$Factory;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public interface Factory {
        AiSelectStateHandler create(AiAssistSmartSelectActivity aiAssistSmartSelectActivity, AiSelectMainLayoutBinding aiSelectMainLayoutBinding, AiSelectUiViewModel aiSelectUiViewModel, CapsuleUiViewModel capsuleUiViewModel, CropHandlerViewModel cropHandlerViewModel, ObjectCaptureViewModel objectCaptureViewModel, OverlayViewController overlayViewController, CropHandlerViewController cropHandlerViewController, CropBoundaryHolder cropBoundaryHolder, GestureStateManager gestureStateManager, TextExtractionViewModel textExtractionViewModel, boolean z9);
    }

    public AiSelectStateHandler(AiAssistSmartSelectActivity activity, AiSelectMainLayoutBinding binding, AiSelectUiViewModel aiSelectUiViewModel, CapsuleUiViewModel capsuleUiViewModel, CropHandlerViewModel cropHandlerViewModel, ObjectCaptureViewModel objectCaptureViewModel, OverlayViewController overlayViewController, CropHandlerViewController cropHandlerViewController, CropBoundaryHolder cropBoundaryHolder, GestureStateManager gestureStateManager, TextExtractionViewModel teViewHelperViewModel, SelectionHandler selectionHandler, boolean z9) {
        AbstractC6405j.m14278f(activity, "activity");
        AbstractC6405j.m14278f(binding, "binding");
        AbstractC6405j.m14278f(aiSelectUiViewModel, "aiSelectUiViewModel");
        AbstractC6405j.m14278f(capsuleUiViewModel, "capsuleUiViewModel");
        AbstractC6405j.m14278f(cropHandlerViewModel, "cropHandlerViewModel");
        AbstractC6405j.m14278f(objectCaptureViewModel, "objectCaptureViewModel");
        AbstractC6405j.m14278f(cropBoundaryHolder, "cropBoundaryHolder");
        AbstractC6405j.m14278f(gestureStateManager, "gestureStateManager");
        AbstractC6405j.m14278f(teViewHelperViewModel, "teViewHelperViewModel");
        AbstractC6405j.m14278f(selectionHandler, "selectionHandler");
        this.f11759a = activity;
        this.f11760b = binding;
        this.f11761c = aiSelectUiViewModel;
        this.f11762d = capsuleUiViewModel;
        this.f11763e = cropHandlerViewModel;
        this.f11764f = objectCaptureViewModel;
        this.f11765g = overlayViewController;
        this.f11766h = cropHandlerViewController;
        this.f11767i = cropBoundaryHolder;
        this.f11768j = gestureStateManager;
        this.f11769k = teViewHelperViewModel;
        this.f11770l = selectionHandler;
        this.f11771m = z9;
    }

    /* JADX INFO: renamed from: a */
    public final void m5924a(ClippedImageEntity clippedImageEntity, PointF pointF, Rect rect) {
        int i11 = clippedImageEntity.f16666c;
        SelectionHandler selectionHandler = this.f11770l;
        if (i11 != -1) {
            selectionHandler.f11632t = 3;
            this.f11769k.m5945p();
        } else {
            selectionHandler.f11632t = 2;
        }
        GestureStateManager gestureStateManager = this.f11768j;
        gestureStateManager.getClass();
        gestureStateManager.f11341b = GestureState.SelectedState.f11339a;
        ObjectCaptureViewModel objectCaptureViewModel = this.f11764f;
        ObjectCaptureDataManager objectCaptureDataManager = objectCaptureViewModel.f10523b;
        ObjectResult objectResult = clippedImageEntity.f16665b;
        objectCaptureViewModel.m5623f();
        if (!objectCaptureViewModel.f10525d) {
            objectCaptureDataManager.m5875b(objectResult, clippedImageEntity.f16666c);
            int i12 = clippedImageEntity.f16666c;
            ObjectCaptureDrawHelperWrapper objectCaptureDrawHelperWrapper = objectCaptureDataManager.f11521c;
            objectCaptureDrawHelperWrapper.f17623a.setLayerView(LayerType.OUT_GLOW_LAYER, LayerType.PARTICLE_LAYER);
            ObjectCaptureDrawHelper objectCaptureDrawHelper = objectCaptureDrawHelperWrapper.f17623a;
            objectCaptureDrawHelper.startObjectCaptureByResult(objectResult, i12, pointF, rect);
            objectCaptureViewModel.f10525d = objectCaptureDrawHelper.isObjectSelected();
        }
        OverlayViewController overlayViewController = this.f11765g;
        if (overlayViewController != null) {
            overlayViewController.f12735a.invalidate();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5925b(RectF rectF) {
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding = this.f11760b;
        View viewFindViewById = aiSelectMainLayoutBinding.f11949p2.findViewById(R.id.objectCaptureResultLayout);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins((int) rectF.left, (int) rectF.top, (int) (aiSelectMainLayoutBinding.f11949p2.getWidth() - rectF.right), (int) (aiSelectMainLayoutBinding.f11949p2.getHeight() - rectF.bottom));
        frameLayout.setLayoutParams(marginLayoutParams);
    }
}
