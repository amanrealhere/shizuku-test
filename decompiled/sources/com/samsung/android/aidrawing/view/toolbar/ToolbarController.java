package com.samsung.android.aidrawing.view.toolbar;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.state.StateFlow;
import com.samsung.android.aidrawing.common.flow.state.StateFlowDelegate;
import com.samsung.android.aidrawing.common.state.ModeStateManager;
import com.samsung.android.aidrawing.common.utils.DisplayUtils;
import com.samsung.android.aidrawing.databinding.AiDrawingToolbarLayoutBinding;
import com.samsung.android.aidrawing.view.spen.data.PenInputMode;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p131ey.C4428y0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/toolbar/ToolbarController;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToolbarController {

    /* JADX INFO: renamed from: a */
    public final AiDrawingToolbarLayoutBinding f9843a;

    /* JADX INFO: renamed from: b */
    public final ToolbarView f9844b;

    /* JADX INFO: renamed from: c */
    public final ToolbarViewModel f9845c;

    /* JADX INFO: renamed from: d */
    public final ToolbarAnimDelegate f9846d;

    public ToolbarController(DrawingActivity drawingActivity, AiDrawingToolbarLayoutBinding binding) {
        AbstractC6405j.m14278f(binding, "binding");
        this.f9843a = binding;
        View view = binding.f25716e;
        AbstractC6405j.m14276d(view, "null cannot be cast to non-null type com.samsung.android.aidrawing.view.toolbar.ToolbarView");
        this.f9844b = (ToolbarView) view;
        this.f9845c = new ToolbarViewModel(drawingActivity);
        this.f9846d = new ToolbarAnimDelegate(drawingActivity, binding);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x009b  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ac  */
    /* JADX INFO: renamed from: a */
    public final void m5150a() {
        ImageView imageView;
        ImageView imageView2;
        ToolbarViewModel toolbarViewModel = this.f9845c;
        boolean z9 = false;
        toolbarViewModel.f9859c.m4853d("updatePenIcon", new Object[0]);
        FlowFactory.f8474a.getClass();
        StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
        boolean zBooleanValue = ((Boolean) stateFlowDelegate.f8632Q.f8615z.f21943a.getValue()).booleanValue();
        StateFlow stateFlow = stateFlowDelegate.f8632Q;
        C4428y0 c4428y0 = stateFlow.f8584E;
        C4428y0 c4428y1 = stateFlow.f8608s;
        boolean zBooleanValue2 = ((Boolean) c4428y0.f21943a.getValue()).booleanValue();
        AiDrawingToolbarLayoutBinding aiDrawingToolbarLayoutBinding = toolbarViewModel.f9863s;
        if (aiDrawingToolbarLayoutBinding != null && (imageView2 = aiDrawingToolbarLayoutBinding.f8853v2) != null) {
            ToolbarIconFactory toolbarIconFactory = ToolbarIconFactory.f9847a;
            DisplayUtils.f8715a.getClass();
            boolean zM4896h = DisplayUtils.m4896h();
            DrawingActivity drawingActivity = toolbarViewModel.f9858b;
            ModeStateManager.f8683a.getClass();
            if (!ModeStateManager.m4865e() && (zBooleanValue ? ((Number) c4428y1.f21943a.getValue()).intValue() == drawingActivity.getColor(R.color.pen_color_black) : ((Number) c4428y1.f21943a.getValue()).intValue() == drawingActivity.getColor(R.color.pen_color_white))) {
                z9 = true;
            }
            toolbarIconFactory.getClass();
            int i11 = R.drawable.ai_drawing_ic_pen_indicator_light;
            if (zM4896h) {
                if (!zBooleanValue && z9) {
                    i11 = R.drawable.ai_drawing_ic_pen_whitepen;
                } else if (!zBooleanValue && !z9) {
                    i11 = R.drawable.ai_drawing_ic_pen_black;
                } else if (!zBooleanValue || !z9) {
                    if (!zBooleanValue || z9) {
                        i11 = R.drawable.ai_drawing_ic_pen_black;
                    } else {
                        i11 = R.drawable.ai_drawing_ic_pen_white;
                    }
                }
            } else if (!zBooleanValue && zBooleanValue2 && z9) {
                i11 = R.drawable.ai_drawing_ic_pen_white;
            } else if (zBooleanValue || !zBooleanValue2 || z9) {
                if (!zBooleanValue && !zBooleanValue2 && z9) {
                    i11 = R.drawable.ai_drawing_ic_pen_whitepen;
                } else if (!zBooleanValue && !zBooleanValue2 && !z9) {
                    i11 = R.drawable.ai_drawing_ic_pen_black;
                } else if (!zBooleanValue || !zBooleanValue2 || !z9) {
                    if ((zBooleanValue && zBooleanValue2 && !z9) || (zBooleanValue && !zBooleanValue2 && z9)) {
                        i11 = R.drawable.ai_drawing_ic_pen_white;
                    } else {
                        i11 = R.drawable.ai_drawing_ic_pen_whitepen;
                    }
                }
            }
            imageView2.setImageResource(i11);
        }
        boolean zBooleanValue3 = ((Boolean) stateFlow.f8615z.f21943a.getValue()).booleanValue();
        boolean zBooleanValue4 = ((Boolean) stateFlow.f8584E.f21943a.getValue()).booleanValue();
        AiDrawingToolbarLayoutBinding aiDrawingToolbarLayoutBinding2 = toolbarViewModel.f9863s;
        if (aiDrawingToolbarLayoutBinding2 == null || (imageView = aiDrawingToolbarLayoutBinding2.f8845n2) == null) {
            return;
        }
        ToolbarIconFactory toolbarIconFactory2 = ToolbarIconFactory.f9847a;
        DisplayUtils.f8715a.getClass();
        boolean zM4896h2 = DisplayUtils.m4896h();
        toolbarIconFactory2.getClass();
        int i12 = R.drawable.ai_drawing_ic_eraser_dark;
        if (!zM4896h2 ? !zBooleanValue4 : !zBooleanValue3) {
            i12 = R.drawable.ai_drawing_ic_eraser;
        }
        imageView.setImageResource(i12);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX INFO: renamed from: b */
    public final void m5151b(PenInputMode penMode, Function2 function2) {
        PenInputMode penInputMode;
        boolean z9;
        AbstractC6405j.m14278f(penMode, "penMode");
        ToolbarViewModel toolbarViewModel = this.f9845c;
        toolbarViewModel.getClass();
        AiDrawingToolbarLayoutBinding aiDrawingToolbarLayoutBinding = toolbarViewModel.f9863s;
        FrameLayout frameLayout = aiDrawingToolbarLayoutBinding != null ? aiDrawingToolbarLayoutBinding.f8850s2 : null;
        FrameLayout frameLayout2 = aiDrawingToolbarLayoutBinding != null ? aiDrawingToolbarLayoutBinding.f8846o2 : null;
        PenInputMode penInputMode2 = PenInputMode.NONE;
        if (penMode == penInputMode2 || toolbarViewModel.f9851H != penMode) {
            penInputMode = penMode;
        } else {
            ModeStateManager.f8683a.getClass();
            if (ModeStateManager.f8684b.m4846a() != 0) {
                penInputMode = penInputMode2;
            } else {
                penInputMode = penMode;
            }
        }
        if (toolbarViewModel.f9851H == penInputMode2 && penInputMode == PenInputMode.MODE_WRITE) {
            ModeStateManager.f8683a.getClass();
            if (ModeStateManager.f8684b.m4846a() != 0) {
                z9 = true;
            } else {
                z9 = false;
            }
        } else {
            z9 = false;
        }
        if (!z9) {
            toolbarViewModel.f9851H = penInputMode;
            if (frameLayout != null) {
                frameLayout.setSelected(penMode == PenInputMode.MODE_WRITE);
            }
            if (frameLayout2 != null) {
                frameLayout2.setSelected(penMode == PenInputMode.MODE_ERASER);
            }
            toolbarViewModel.m5163p(frameLayout, frameLayout2);
        }
        PenInputMode penInputMode3 = toolbarViewModel.f9851H;
        Boolean boolValueOf = Boolean.valueOf(z9);
        AbstractC6405j.m14278f(penInputMode3, "penInputMode");
        function2.invoke(penInputMode3, boolValueOf);
    }

    /* JADX INFO: renamed from: c */
    public final void m5152c() {
        boolean zBooleanValue;
        AiDrawingToolbarLayoutBinding aiDrawingToolbarLayoutBinding = this.f9843a;
        this.f9845c.m5163p(aiDrawingToolbarLayoutBinding.f8850s2, aiDrawingToolbarLayoutBinding.f8846o2);
        ToolbarView toolbarView = this.f9844b;
        int i11 = toolbarView.f9849o2;
        int i12 = toolbarView.f9848n2;
        DisplayUtils.f8715a.getClass();
        if (DisplayUtils.m4896h()) {
            FlowFactory.f8474a.getClass();
            zBooleanValue = ((Boolean) FlowFactory.f8475b.f8632Q.f8615z.f21943a.getValue()).booleanValue();
        } else {
            FlowFactory.f8474a.getClass();
            zBooleanValue = ((Boolean) FlowFactory.f8475b.f8632Q.f8584E.f21943a.getValue()).booleanValue();
        }
        if (zBooleanValue) {
            ((ImageView) toolbarView.findViewById(R.id.close_icon)).setColorFilter(i12);
            ((ImageView) toolbarView.findViewById(R.id.undo_icon)).setImageResource(R.drawable.ai_drawing_selector_button_undo);
            ((ImageView) toolbarView.findViewById(R.id.redo_icon)).setImageResource(R.drawable.ai_drawing_selector_button_redo);
            ((ImageView) toolbarView.findViewById(R.id.clear_icon)).setColorFilter(i12);
            ((ImageView) toolbarView.findViewById(R.id.reset_icon)).setColorFilter(i12);
            ((ImageView) toolbarView.findViewById(R.id.save_icon)).setColorFilter(i12);
            ((ImageView) toolbarView.findViewById(R.id.share_icon)).setColorFilter(i12);
            ((ImageView) toolbarView.findViewById(R.id.transparency_icon)).setColorFilter(i12);
            ((ImageView) toolbarView.findViewById(R.id.option_icon)).setColorFilter(i12);
        } else {
            ((ImageView) toolbarView.findViewById(R.id.close_icon)).setColorFilter(i11);
            ((ImageView) toolbarView.findViewById(R.id.undo_icon)).setImageResource(R.drawable.ai_drawing_selector_button_undo_dark);
            ((ImageView) toolbarView.findViewById(R.id.redo_icon)).setImageResource(R.drawable.ai_drawing_selector_button_redo_dark);
            ((ImageView) toolbarView.findViewById(R.id.clear_icon)).setColorFilter(i11);
            ((ImageView) toolbarView.findViewById(R.id.reset_icon)).setColorFilter(i11);
            ((ImageView) toolbarView.findViewById(R.id.save_icon)).setColorFilter(i11);
            ((ImageView) toolbarView.findViewById(R.id.share_icon)).setColorFilter(i11);
            ((ImageView) toolbarView.findViewById(R.id.transparency_icon)).setColorFilter(i11);
            ((ImageView) toolbarView.findViewById(R.id.option_icon)).setColorFilter(i11);
        }
        m5150a();
    }
}
