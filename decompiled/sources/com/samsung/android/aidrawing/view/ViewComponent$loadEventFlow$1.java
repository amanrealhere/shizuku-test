package com.samsung.android.aidrawing.view;

import af.DialogInterfaceOnClickListenerC0245c;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatSpinner;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.base.p054sa.AiDrawingSamsungAnalyticsUtils;
import com.samsung.android.aidrawing.base.p054sa.Event;
import com.samsung.android.aidrawing.base.p054sa.SaEvent;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate;
import com.samsung.android.aidrawing.common.flow.state.StateFlowDelegate;
import com.samsung.android.aidrawing.common.state.ModeStateManager;
import com.samsung.android.aidrawing.common.utils.DisplayUtils;
import com.samsung.android.aidrawing.databinding.AiDrawingSettingsLayoutBinding;
import com.samsung.android.aidrawing.databinding.AiDrawingToolbarLayoutBinding;
import com.samsung.android.aidrawing.databinding.AiDrawingToolbarLayoutBindingImpl;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsDialog;
import com.samsung.android.aidrawing.view.ViewComponent;
import com.samsung.android.aidrawing.view.anim.ToolbarItemAnimator;
import com.samsung.android.aidrawing.view.body.controller.BodyLayoutController;
import com.samsung.android.aidrawing.view.body.controller.BodyLayoutController$historyListener$1;
import com.samsung.android.aidrawing.view.spen.SpenDrawingView;
import com.samsung.android.aidrawing.view.spen.UndoRedoHelper;
import com.samsung.android.aidrawing.view.spen.data.PenInputMode;
import com.samsung.android.aidrawing.view.toolbar.ToolbarController;
import com.samsung.android.aidrawing.view.toolbar.ToolbarViewModel;
import com.samsung.android.aidrawing.widget.AiDrawingDialog;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.spen.pen.document.SpenPageDoc;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p008a7.C0153r;
import p131ey.C4426x0;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p210i4.AbstractC5631e;
import p285lf.ViewOnClickListenerC6733a;
import p522w9.AbstractC11227oc;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", "", "it"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.view.ViewComponent$loadEventFlow$1", m18691f = "ViewComponent.kt", m18692l = {163}, m18693m = "invokeSuspend", m18694v = 1)
final class ViewComponent$loadEventFlow$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f9539e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ViewComponent f9540f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewComponent$loadEventFlow$1(ViewComponent viewComponent, Continuation continuation) {
        super(2, continuation);
        this.f9540f = viewComponent;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ViewComponent$loadEventFlow$1(this.f9540f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ViewComponent$loadEventFlow$1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9539e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            final ViewComponent viewComponent = this.f9540f;
            final C4426x0 c4426x0 = viewComponent.f8398b.f8547a;
            InterfaceC4387j interfaceC4387j = new InterfaceC4387j() { // from class: com.samsung.android.aidrawing.view.ViewComponent$loadEventFlow$1$invokeSuspend$$inlined$filter$1

                /* JADX INFO: renamed from: com.samsung.android.aidrawing.view.ViewComponent$loadEventFlow$1$invokeSuspend$$inlined$filter$1$2 */
                @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
                public final class C20892<T> implements InterfaceC4390k {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ InterfaceC4390k f9543a;

                    /* JADX INFO: renamed from: com.samsung.android.aidrawing.view.ViewComponent$loadEventFlow$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
                    @InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.view.ViewComponent$loadEventFlow$1$invokeSuspend$$inlined$filter$1$2", m18691f = "ViewComponent.kt", m18692l = {MOCRLang.CYRILLIC}, m18693m = "emit", m18694v = 1)
                    public final class AnonymousClass1 extends AbstractC9529c {

                        /* JADX INFO: renamed from: e */
                        public /* synthetic */ Object f9544e;

                        /* JADX INFO: renamed from: f */
                        public int f9545f;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // su.AbstractC9527a
                        public final Object invokeSuspend(Object obj) {
                            this.f9544e = obj;
                            this.f9545f |= Integer.MIN_VALUE;
                            return C20892.this.mo2071h(null, this);
                        }
                    }

                    public C20892(InterfaceC4390k interfaceC4390k) {
                        this.f9543a = interfaceC4390k;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // p131ey.InterfaceC4390k
                    /* JADX INFO: renamed from: h */
                    public final Object mo2071h(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i11 = anonymousClass1.f9545f;
                            if ((i11 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.f9545f = i11 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.f9544e;
                        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                        int i12 = anonymousClass1.f9545f;
                        if (i12 == 0) {
                            AbstractC11267qe.m20542b(obj2);
                            FlowEvent flowEvent = (FlowEvent) obj;
                            if (AbstractC6405j.m14274b(flowEvent, FlowEvent.ClearStrokes.f8480a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.ResetComponents.f8505a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.DestroyComponents.f8482a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.GenerateImage.f8489a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.EndStroke.f8485a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.SaveUndoRedoHistory.f8511a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.LoadUndoRedoHistory.f8499a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.MakeMaskingView.f8501a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.SaveOriginRevealImage.f8508a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.SelectPhoto.f8516a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.SelectEraserMode.f8514a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.SelectPenMode.f8515a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.ReleasePenMode.f8504a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.RedoSketch.f8503a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.UndoSketch.f8536a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.Settings.f8521a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.SetGenerateOptionsVisibility.f8520a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.HideGenerateOptionsView.f8491a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.UpdateFooterViewVisibility.f8540a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.HideFooterView.f8490a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.UpdateGuideTextVisibility.f8541a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.HideGuideText.f8492a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.UpdateResultPage.f8542a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.InitComponents.f8496a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.ShowToolbarAllButtons.f8530a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.ShowToolbarPenButtons.f8531a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.HideToolbarButtons.f8495a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.ShowRootView.f8527a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.UpdateRootView.f8543a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.ShowOptionMenu.f8525a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.ShowEraseAllMenu.f8523a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.HidePopupMenu.f8493a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.UpdateToolbarSaveShareButtons.f8546a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.ShowPrompt.f8526a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.SaveResult.f8509a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.ChangeToEditMode.f8479a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.ShowSeekBar.f8528a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.ShowStylePopup.f8529a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.HideStylePopup.f8494a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.SendMessageWhenDrawingChange.f8517a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.SendMessageWhenGenerate.f8518a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.ShowOnDeviceOffDialog.f8524a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.DismissOnDeviceOffDialog.f8483a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.InitSpenDoc.f8497a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.UpdateDrawableArea.f8538a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.UpdateToolbarItem.f8545a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.UpdateSgeGuideViewPos.f8544a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.UpdateFooterLocationRect.f8539a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.RestoreRootView.f8506a)) {
                                anonymousClass1.f9545f = 1;
                                if (this.f9543a.mo2071h(obj, anonymousClass1) == enumC9174a) {
                                    return enumC9174a;
                                }
                            }
                        } else {
                            if (i12 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC11267qe.m20542b(obj2);
                        }
                        return Unit.f28134a;
                    }
                }

                @Override // p131ey.InterfaceC4387j
                /* JADX INFO: renamed from: c */
                public final Object mo2086c(InterfaceC4390k interfaceC4390k, Continuation continuation) {
                    Object objMo2086c = c4426x0.mo2086c(new C20892(interfaceC4390k), continuation);
                    return objMo2086c == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c : Unit.f28134a;
                }
            };
            InterfaceC4390k interfaceC4390k = new InterfaceC4390k() { // from class: com.samsung.android.aidrawing.view.ViewComponent$loadEventFlow$1.2
                /* JADX WARN: Multi-variable type inference failed */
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
                @Override // p131ey.InterfaceC4390k
                /* JADX INFO: renamed from: h */
                public final Object mo2071h(Object obj2, Continuation continuation) throws Throwable {
                    FlowEvent event = (FlowEvent) obj2;
                    final ViewComponent viewComponent2 = viewComponent;
                    AbstractC6405j.m14278f(event, "event");
                    Object[] objArr = 0;
                    viewComponent2.f9532d.m4853d("handleEvent() ".concat(FlowEvent.m4805a(event)), new Object[0]);
                    ToolbarController toolbarController = viewComponent2.f9536h;
                    ToolbarViewModel toolbarViewModel = toolbarController.f9845c;
                    final int i12 = 1;
                    final int i13 = 2;
                    if (event.equals(FlowEvent.SelectPhoto.f8516a)) {
                        toolbarViewModel.m5161n();
                    } else if (event.equals(FlowEvent.ShowToolbarAllButtons.f8530a)) {
                        ToolbarItemAnimator toolbarItemAnimator = toolbarViewModel.f9861e;
                        AiDrawingToolbarLayoutBinding aiDrawingToolbarLayoutBinding = toolbarViewModel.f9863s;
                        if (aiDrawingToolbarLayoutBinding != null) {
                            FrameLayout eraserBtnLayout = aiDrawingToolbarLayoutBinding.f8847p2;
                            FrameLayout penBtnLayout = aiDrawingToolbarLayoutBinding.f8851t2;
                            if (toolbarViewModel.f9854Q <= 2) {
                                AbstractC6405j.m14277e(penBtnLayout, "penBtnLayout");
                                AbstractC6405j.m14277e(eraserBtnLayout, "eraserBtnLayout");
                                toolbarItemAnimator.m5063g(penBtnLayout, eraserBtnLayout);
                            } else {
                                AbstractC6405j.m14277e(penBtnLayout, "penBtnLayout");
                                AbstractC6405j.m14277e(eraserBtnLayout, "eraserBtnLayout");
                                FrameLayout undoBtnLayout = aiDrawingToolbarLayoutBinding.f8838D2;
                                AbstractC6405j.m14277e(undoBtnLayout, "undoBtnLayout");
                                FrameLayout redoBtnLayout = aiDrawingToolbarLayoutBinding.f8855x2;
                                AbstractC6405j.m14277e(redoBtnLayout, "redoBtnLayout");
                                toolbarItemAnimator.m5063g(penBtnLayout, eraserBtnLayout, undoBtnLayout, redoBtnLayout);
                            }
                        }
                    } else if (event.equals(FlowEvent.ShowToolbarPenButtons.f8531a)) {
                        ToolbarItemAnimator toolbarItemAnimator2 = toolbarViewModel.f9861e;
                        AiDrawingToolbarLayoutBinding aiDrawingToolbarLayoutBinding2 = toolbarViewModel.f9863s;
                        if (aiDrawingToolbarLayoutBinding2 != null) {
                            FrameLayout penBtnLayout2 = aiDrawingToolbarLayoutBinding2.f8851t2;
                            AbstractC6405j.m14277e(penBtnLayout2, "penBtnLayout");
                            toolbarItemAnimator2.m5063g(penBtnLayout2);
                            FrameLayout eraserBtnLayout2 = aiDrawingToolbarLayoutBinding2.f8847p2;
                            AbstractC6405j.m14277e(eraserBtnLayout2, "eraserBtnLayout");
                            FrameLayout undoBtnLayout2 = aiDrawingToolbarLayoutBinding2.f8838D2;
                            AbstractC6405j.m14277e(undoBtnLayout2, "undoBtnLayout");
                            FrameLayout redoBtnLayout2 = aiDrawingToolbarLayoutBinding2.f8855x2;
                            AbstractC6405j.m14277e(redoBtnLayout2, "redoBtnLayout");
                            toolbarItemAnimator2.m5062f(eraserBtnLayout2, undoBtnLayout2, redoBtnLayout2);
                        }
                    } else if (event.equals(FlowEvent.HideToolbarButtons.f8495a)) {
                        AiDrawingToolbarLayoutBinding aiDrawingToolbarLayoutBinding3 = toolbarViewModel.f9863s;
                        if (aiDrawingToolbarLayoutBinding3 != null) {
                            ToolbarItemAnimator toolbarItemAnimator3 = toolbarViewModel.f9861e;
                            FrameLayout penBtnLayout3 = aiDrawingToolbarLayoutBinding3.f8851t2;
                            AbstractC6405j.m14277e(penBtnLayout3, "penBtnLayout");
                            FrameLayout eraserBtnLayout3 = aiDrawingToolbarLayoutBinding3.f8847p2;
                            AbstractC6405j.m14277e(eraserBtnLayout3, "eraserBtnLayout");
                            FrameLayout undoBtnLayout3 = aiDrawingToolbarLayoutBinding3.f8838D2;
                            AbstractC6405j.m14277e(undoBtnLayout3, "undoBtnLayout");
                            FrameLayout redoBtnLayout3 = aiDrawingToolbarLayoutBinding3.f8855x2;
                            AbstractC6405j.m14277e(redoBtnLayout3, "redoBtnLayout");
                            toolbarItemAnimator3.m5062f(penBtnLayout3, eraserBtnLayout3, undoBtnLayout3, redoBtnLayout3);
                        }
                    } else if (event.equals(FlowEvent.UpdateToolbarSaveShareButtons.f8546a)) {
                        toolbarViewModel.m5164q();
                    } else if (event.equals(FlowEvent.ShowOptionMenu.f8525a)) {
                        toolbarViewModel.m5162o();
                    } else if (event.equals(FlowEvent.ShowEraseAllMenu.f8523a)) {
                        DrawingActivity drawingActivity = toolbarViewModel.f9858b;
                        AiDrawingToolbarLayoutBinding aiDrawingToolbarLayoutBinding4 = toolbarViewModel.f9863s;
                        if (aiDrawingToolbarLayoutBinding4 != null) {
                            FrameLayout frameLayout = aiDrawingToolbarLayoutBinding4.f8847p2;
                            drawingActivity.setTheme(R.style.AiDrawingThemeBase);
                            Object systemService = drawingActivity.getSystemService("layout_inflater");
                            AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
                            View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.ai_drawing_erase_all_popup_layout, (ViewGroup) null);
                            TextView textView = (TextView) viewInflate.findViewById(R.id.erase_all);
                            textView.setOnClickListener(new ViewOnClickListenerC6733a(toolbarViewModel, 2));
                            textView.setBackground(ToolbarViewModel.m5153l() == 0 ? AbstractC11227oc.m20516a(drawingActivity, R.drawable.ai_drawing_popup_ripple_default) : AbstractC11227oc.m20516a(drawingActivity, R.drawable.ai_drawing_popup_ripple_all_rounded));
                            toolbarViewModel.f9853M = new PopupWindow(viewInflate, -2, -2);
                            int width = ((frameLayout.getWidth() + frameLayout.getTop()) / 2) - (drawingActivity.getResources().getDimensionPixelSize(R.dimen.ai_drawing_erase_all_popup_width) / 2);
                            int dimensionPixelSize = drawingActivity.getResources().getDimensionPixelSize(R.dimen.ai_drawing_erase_all_popup_top_margin);
                            PopupWindow popupWindow = toolbarViewModel.f9853M;
                            if (popupWindow != null) {
                                popupWindow.setContentView(viewInflate);
                                popupWindow.setOutsideTouchable(true);
                                popupWindow.setFocusable(true);
                                popupWindow.setTouchable(true);
                                popupWindow.showAsDropDown(frameLayout, width, dimensionPixelSize);
                            }
                        }
                    } else if (event.equals(FlowEvent.HidePopupMenu.f8493a)) {
                        PopupWindow popupWindow2 = toolbarViewModel.f9852L;
                        if (popupWindow2 != null) {
                            popupWindow2.dismiss();
                        }
                        PopupWindow popupWindow3 = toolbarViewModel.f9853M;
                        if (popupWindow3 != null) {
                            popupWindow3.dismiss();
                        }
                    } else if (event.equals(FlowEvent.UpdateToolbarItem.f8545a)) {
                        toolbarViewModel.m5165r();
                        toolbarViewModel.m5164q();
                        PopupWindow popupWindow4 = toolbarViewModel.f9852L;
                        if (popupWindow4 != null && popupWindow4.isShowing()) {
                            PopupWindow popupWindow5 = toolbarViewModel.f9852L;
                            if (popupWindow5 != null) {
                                popupWindow5.dismiss();
                            }
                            toolbarViewModel.m5162o();
                        }
                        toolbarController.m5152c();
                    }
                    viewComponent2.f9535g.m5099a(event);
                    if (event.equals(FlowEvent.InitComponents.f8496a)) {
                        ToolbarController toolbarController2 = viewComponent2.f9536h;
                        toolbarController2.getClass();
                        ModeStateManager.f8683a.getClass();
                        if (ModeStateManager.m4861a()) {
                            FlowFactory.f8474a.getClass();
                            StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
                            if (stateFlowDelegate.f8632Q.f8607r.f21943a.getValue() == PenInputMode.MODE_ERASER) {
                                toolbarController2.f9843a.f8847p2.setVisibility(0);
                                toolbarController2.f9843a.f8846o2.setSelected(true);
                                FlowFactory.f8476c.f8552d.m4809a(FlowEvent.SelectEraserMode.f8514a, "");
                            } else {
                                toolbarController2.f9843a.f8851t2.setVisibility(0);
                                toolbarController2.f9843a.f8850s2.setSelected(true);
                                stateFlowDelegate.f8631P.m4821b(PenInputMode.MODE_WRITE);
                            }
                        }
                        AiDrawingToolbarLayoutBindingImpl aiDrawingToolbarLayoutBindingImpl = (AiDrawingToolbarLayoutBindingImpl) toolbarController2.f9843a;
                        aiDrawingToolbarLayoutBindingImpl.f8839E2 = toolbarController2.f9845c;
                        synchronized (aiDrawingToolbarLayoutBindingImpl) {
                            aiDrawingToolbarLayoutBindingImpl.f8873T2 |= 1;
                        }
                        aiDrawingToolbarLayoutBindingImpl.m13147c(5);
                        aiDrawingToolbarLayoutBindingImpl.m13166n();
                        ToolbarViewModel toolbarViewModel2 = toolbarController2.f9845c;
                        AiDrawingToolbarLayoutBinding binding = toolbarController2.f9843a;
                        toolbarViewModel2.getClass();
                        AbstractC6405j.m14278f(binding, "binding");
                        toolbarViewModel2.f9863s = binding;
                        toolbarViewModel2.m5165r();
                        toolbarController2.m5152c();
                        BodyLayoutController bodyLayoutController = viewComponent2.f9535g.f9766j;
                        SpenDrawingView spenDrawingView = bodyLayoutController.f9690b.f8783x2;
                        BodyLayoutController$historyListener$1 listener = bodyLayoutController.f9700l;
                        spenDrawingView.getClass();
                        AbstractC6405j.m14278f(listener, "listener");
                        spenDrawingView.f9820a.m4853d("registerHistoryListener " + listener, new Object[0]);
                        spenDrawingView.f9824e = listener;
                        SpenPageDoc spenPageDoc = spenDrawingView.f9823d;
                        if (spenPageDoc != null) {
                            spenPageDoc.removeHistoryListener(listener);
                        }
                        spenDrawingView.m5145o();
                        bodyLayoutController.m5075b();
                        bodyLayoutController.f9693e.m5066h();
                        FlowFactory.f8474a.getClass();
                        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.UpdateToolbarSaveShareButtons.f8546a, "");
                        viewComponent2.f9535g.m5104f();
                    } else if (event.equals(FlowEvent.ResetComponents.f8505a)) {
                        ViewComponent$toolbarStatusCallback$1 viewComponent$toolbarStatusCallback$1 = viewComponent2.f9537i;
                        ModeStateManager.f8683a.getClass();
                        if (ModeStateManager.m4865e()) {
                            viewComponent2.f9536h.m5150a();
                        }
                        FlowFactory.f8474a.getClass();
                        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.UpdateToolbarSaveShareButtons.f8546a, "");
                        viewComponent$toolbarStatusCallback$1.m5049b(false);
                        viewComponent$toolbarStatusCallback$1.m5048a(false);
                        UndoRedoHelper undoRedoHelper = viewComponent2.f9535g.f9766j.f9699k;
                        if (undoRedoHelper != null) {
                            undoRedoHelper.f9829b.clear();
                            undoRedoHelper.f9830c.clear();
                        }
                    } else if (event.equals(FlowEvent.DestroyComponents.f8482a)) {
                        viewComponent2.mo4789a();
                    } else if (event.equals(FlowEvent.SelectEraserMode.f8514a)) {
                        ToolbarController toolbarController3 = viewComponent2.f9536h;
                        PenInputMode penInputMode = PenInputMode.MODE_ERASER;
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        toolbarController3.m5151b(penInputMode, new Function2() { // from class: cf.b
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj3, Object obj4) {
                                PenInputMode penInputMode2 = (PenInputMode) obj3;
                                Boolean bool = (Boolean) obj4;
                                switch (objArr2) {
                                    case 0:
                                        bool.booleanValue();
                                        AbstractC6405j.m14278f(penInputMode2, "penInputMode");
                                        viewComponent2.m5047c(penInputMode2);
                                        break;
                                    case 1:
                                        boolean zBooleanValue = bool.booleanValue();
                                        AbstractC6405j.m14278f(penInputMode2, "penInputMode");
                                        ViewComponent viewComponent3 = viewComponent2;
                                        if (zBooleanValue) {
                                            ModeStateManager.f8683a.getClass();
                                            if (ModeStateManager.m4864d()) {
                                                AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                                                Event.f8423a.getClass();
                                                SaEvent saEvent = Event.f8447y;
                                                AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent.f8449a, saEvent.f8450b));
                                            } else {
                                                AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                                                Event.f8423a.getClass();
                                                SaEvent saEvent2 = Event.f8443u;
                                                AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent2.f8449a, saEvent2.f8450b));
                                            }
                                            AiDrawingDialog.f9872h.getClass();
                                            AiDrawingDialog.Companion.m5175a().m5172c(viewComponent3.f8397a);
                                        } else {
                                            AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                                            Event.f8423a.getClass();
                                            AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(Event.f8424b.f8449a, AiDrawingSamsungAnalyticsUtils.m4793c()));
                                            viewComponent3.m5047c(penInputMode2);
                                        }
                                        return Unit.f28134a;
                                    case 2:
                                        bool.booleanValue();
                                        AbstractC6405j.m14278f(penInputMode2, "penInputMode");
                                        viewComponent2.m5047c(penInputMode2);
                                        break;
                                    default:
                                        bool.booleanValue();
                                        AbstractC6405j.m14278f(penInputMode2, "penInputMode");
                                        viewComponent2.m5047c(penInputMode2);
                                        break;
                                }
                                return Unit.f28134a;
                            }
                        });
                    } else if (event.equals(FlowEvent.SelectPenMode.f8515a)) {
                        viewComponent2.f9536h.m5151b(PenInputMode.MODE_WRITE, new Function2() { // from class: cf.b
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj3, Object obj4) {
                                PenInputMode penInputMode2 = (PenInputMode) obj3;
                                Boolean bool = (Boolean) obj4;
                                switch (i12) {
                                    case 0:
                                        bool.booleanValue();
                                        AbstractC6405j.m14278f(penInputMode2, "penInputMode");
                                        viewComponent2.m5047c(penInputMode2);
                                        break;
                                    case 1:
                                        boolean zBooleanValue = bool.booleanValue();
                                        AbstractC6405j.m14278f(penInputMode2, "penInputMode");
                                        ViewComponent viewComponent3 = viewComponent2;
                                        if (zBooleanValue) {
                                            ModeStateManager.f8683a.getClass();
                                            if (ModeStateManager.m4864d()) {
                                                AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                                                Event.f8423a.getClass();
                                                SaEvent saEvent = Event.f8447y;
                                                AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent.f8449a, saEvent.f8450b));
                                            } else {
                                                AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                                                Event.f8423a.getClass();
                                                SaEvent saEvent2 = Event.f8443u;
                                                AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent2.f8449a, saEvent2.f8450b));
                                            }
                                            AiDrawingDialog.f9872h.getClass();
                                            AiDrawingDialog.Companion.m5175a().m5172c(viewComponent3.f8397a);
                                        } else {
                                            AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                                            Event.f8423a.getClass();
                                            AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(Event.f8424b.f8449a, AiDrawingSamsungAnalyticsUtils.m4793c()));
                                            viewComponent3.m5047c(penInputMode2);
                                        }
                                        return Unit.f28134a;
                                    case 2:
                                        bool.booleanValue();
                                        AbstractC6405j.m14278f(penInputMode2, "penInputMode");
                                        viewComponent2.m5047c(penInputMode2);
                                        break;
                                    default:
                                        bool.booleanValue();
                                        AbstractC6405j.m14278f(penInputMode2, "penInputMode");
                                        viewComponent2.m5047c(penInputMode2);
                                        break;
                                }
                                return Unit.f28134a;
                            }
                        });
                    } else if (event.equals(FlowEvent.ReleasePenMode.f8504a)) {
                        viewComponent2.f9536h.m5151b(PenInputMode.NONE, new Function2() { // from class: cf.b
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj3, Object obj4) {
                                PenInputMode penInputMode2 = (PenInputMode) obj3;
                                Boolean bool = (Boolean) obj4;
                                switch (i13) {
                                    case 0:
                                        bool.booleanValue();
                                        AbstractC6405j.m14278f(penInputMode2, "penInputMode");
                                        viewComponent2.m5047c(penInputMode2);
                                        break;
                                    case 1:
                                        boolean zBooleanValue = bool.booleanValue();
                                        AbstractC6405j.m14278f(penInputMode2, "penInputMode");
                                        ViewComponent viewComponent3 = viewComponent2;
                                        if (zBooleanValue) {
                                            ModeStateManager.f8683a.getClass();
                                            if (ModeStateManager.m4864d()) {
                                                AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                                                Event.f8423a.getClass();
                                                SaEvent saEvent = Event.f8447y;
                                                AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent.f8449a, saEvent.f8450b));
                                            } else {
                                                AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                                                Event.f8423a.getClass();
                                                SaEvent saEvent2 = Event.f8443u;
                                                AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent2.f8449a, saEvent2.f8450b));
                                            }
                                            AiDrawingDialog.f9872h.getClass();
                                            AiDrawingDialog.Companion.m5175a().m5172c(viewComponent3.f8397a);
                                        } else {
                                            AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                                            Event.f8423a.getClass();
                                            AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(Event.f8424b.f8449a, AiDrawingSamsungAnalyticsUtils.m4793c()));
                                            viewComponent3.m5047c(penInputMode2);
                                        }
                                        return Unit.f28134a;
                                    case 2:
                                        bool.booleanValue();
                                        AbstractC6405j.m14278f(penInputMode2, "penInputMode");
                                        viewComponent2.m5047c(penInputMode2);
                                        break;
                                    default:
                                        bool.booleanValue();
                                        AbstractC6405j.m14278f(penInputMode2, "penInputMode");
                                        viewComponent2.m5047c(penInputMode2);
                                        break;
                                }
                                return Unit.f28134a;
                            }
                        });
                    } else if (event.equals(FlowEvent.ChangeToEditMode.f8479a)) {
                        FlowFactory.f8474a.getClass();
                        StateFlowDelegate stateFlowDelegate2 = FlowFactory.f8475b;
                        Bitmap bitmap = (Bitmap) stateFlowDelegate2.f8632Q.f8593d.f21943a.getValue();
                        if (bitmap != null) {
                            stateFlowDelegate2.f8631P.m4815E(bitmap);
                        }
                        stateFlowDelegate2.f8631P.m4822c(0);
                        SharedFlowDelegate sharedFlowDelegate = FlowFactory.f8476c;
                        sharedFlowDelegate.f8552d.m4809a(FlowEvent.UpdateFooterViewVisibility.f8540a, "");
                        final int i14 = 3;
                        viewComponent2.f9536h.m5151b(PenInputMode.MODE_WRITE, new Function2() { // from class: cf.b
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj3, Object obj4) {
                                PenInputMode penInputMode2 = (PenInputMode) obj3;
                                Boolean bool = (Boolean) obj4;
                                switch (i14) {
                                    case 0:
                                        bool.booleanValue();
                                        AbstractC6405j.m14278f(penInputMode2, "penInputMode");
                                        viewComponent2.m5047c(penInputMode2);
                                        break;
                                    case 1:
                                        boolean zBooleanValue = bool.booleanValue();
                                        AbstractC6405j.m14278f(penInputMode2, "penInputMode");
                                        ViewComponent viewComponent3 = viewComponent2;
                                        if (zBooleanValue) {
                                            ModeStateManager.f8683a.getClass();
                                            if (ModeStateManager.m4864d()) {
                                                AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                                                Event.f8423a.getClass();
                                                SaEvent saEvent = Event.f8447y;
                                                AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent.f8449a, saEvent.f8450b));
                                            } else {
                                                AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                                                Event.f8423a.getClass();
                                                SaEvent saEvent2 = Event.f8443u;
                                                AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent2.f8449a, saEvent2.f8450b));
                                            }
                                            AiDrawingDialog.f9872h.getClass();
                                            AiDrawingDialog.Companion.m5175a().m5172c(viewComponent3.f8397a);
                                        } else {
                                            AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                                            Event.f8423a.getClass();
                                            AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(Event.f8424b.f8449a, AiDrawingSamsungAnalyticsUtils.m4793c()));
                                            viewComponent3.m5047c(penInputMode2);
                                        }
                                        return Unit.f28134a;
                                    case 2:
                                        bool.booleanValue();
                                        AbstractC6405j.m14278f(penInputMode2, "penInputMode");
                                        viewComponent2.m5047c(penInputMode2);
                                        break;
                                    default:
                                        bool.booleanValue();
                                        AbstractC6405j.m14278f(penInputMode2, "penInputMode");
                                        viewComponent2.m5047c(penInputMode2);
                                        break;
                                }
                                return Unit.f28134a;
                            }
                        });
                        stateFlowDelegate2.f8631P.m4813C(C7339v.f30921a);
                        sharedFlowDelegate.f8552d.m4809a(FlowEvent.UpdateResultPage.f8542a, "");
                        sharedFlowDelegate.f8552d.m4809a(FlowEvent.ShowToolbarAllButtons.f8530a, "");
                    } else if (event.equals(FlowEvent.Settings.f8521a)) {
                        DrawingActivity drawingActivity2 = viewComponent2.f8397a;
                        AiDrawingSettingsDialog aiDrawingSettingsDialog = new AiDrawingSettingsDialog(drawingActivity2);
                        AiDrawingSettingsLayoutBinding aiDrawingSettingsLayoutBinding = (AiDrawingSettingsLayoutBinding) AbstractC5631e.m13150c(LayoutInflater.from(drawingActivity2), R.layout.ai_drawing_settings_layout, null, false);
                        SharedPreferences sharedPreferences = aiDrawingSettingsDialog.f9464a;
                        int i15 = sharedPreferences.getInt("IMAGE_STYLE_KEY", aiDrawingSettingsDialog.f9465b.m5036b());
                        AppCompatSpinner appCompatSpinner = aiDrawingSettingsLayoutBinding.f8830k2;
                        appCompatSpinner.setAdapter((SpinnerAdapter) ArrayAdapter.createFromResource(drawingActivity2, R.array.image_style_array, android.R.layout.simple_spinner_item));
                        appCompatSpinner.setSelection(i15);
                        int i16 = sharedPreferences.getInt("GUIDANCE_SCALE_ARRAY", 1);
                        AppCompatSpinner appCompatSpinner2 = aiDrawingSettingsLayoutBinding.f8829j2;
                        appCompatSpinner2.setAdapter((SpinnerAdapter) ArrayAdapter.createFromResource(drawingActivity2, R.array.guidance_scale_array, android.R.layout.simple_spinner_item));
                        appCompatSpinner2.setSelection(i16);
                        int i17 = sharedPreferences.getInt("ORIGINAL_IMAGE_WEIGHT_ARRAY", 0);
                        AppCompatSpinner appCompatSpinner3 = aiDrawingSettingsLayoutBinding.f8832m2;
                        appCompatSpinner3.setAdapter((SpinnerAdapter) ArrayAdapter.createFromResource(drawingActivity2, R.array.original_image_weight_array, android.R.layout.simple_spinner_item));
                        appCompatSpinner3.setSelection(i17);
                        int i18 = sharedPreferences.getInt("IMAGEN_006_EDIT_MODE", 0);
                        AppCompatSpinner appCompatSpinner4 = aiDrawingSettingsLayoutBinding.f8828i2;
                        appCompatSpinner4.setAdapter((SpinnerAdapter) ArrayAdapter.createFromResource(drawingActivity2, R.array.imagen_006_edit_mode_array, android.R.layout.simple_spinner_item));
                        appCompatSpinner4.setSelection(i18);
                        int i19 = sharedPreferences.getInt("ENABLE_IMAGEN2_KEY", 0);
                        AppCompatSpinner appCompatSpinner5 = aiDrawingSettingsLayoutBinding.f8831l2;
                        appCompatSpinner5.setAdapter((SpinnerAdapter) ArrayAdapter.createFromResource(drawingActivity2, R.array.imagen_model_array, android.R.layout.simple_spinner_item));
                        appCompatSpinner5.setSelection(i19);
                        new AlertDialog.Builder(drawingActivity2).setView(aiDrawingSettingsLayoutBinding.f25716e).setTitle("Settings").setNegativeButton(drawingActivity2.getString(R.string.ai_drawing_cancel), (DialogInterface.OnClickListener) null).setPositiveButton("Ok", new DialogInterfaceOnClickListenerC0245c(1, aiDrawingSettingsDialog, aiDrawingSettingsLayoutBinding)).create().show();
                    } else if (!event.equals(FlowEvent.ShowPrompt.f8526a)) {
                        if (event.equals(FlowEvent.UpdateRootView.f8543a)) {
                            AiDrawingDialog.f9872h.getClass();
                            AiDrawingDialog aiDrawingDialogM5175a = AiDrawingDialog.Companion.m5175a();
                            DrawingActivity drawingActivity3 = viewComponent2.f8397a;
                            AlertDialog alertDialog = aiDrawingDialogM5175a.f9875b;
                            if (alertDialog != null) {
                                alertDialog.dismiss();
                                AiDrawingDialog.m5171b(aiDrawingDialogM5175a.f9880g, drawingActivity3, aiDrawingDialogM5175a);
                            }
                            DrawingActivity drawingActivity4 = viewComponent2.f8397a;
                            AlertDialog alertDialog2 = aiDrawingDialogM5175a.f9876c;
                            if (alertDialog2 != null) {
                                alertDialog2.dismiss();
                                aiDrawingDialogM5175a.m5172c(drawingActivity4);
                            }
                            DrawingActivity drawingActivity5 = viewComponent2.f8397a;
                            C0153r c0153r = new C0153r(7, viewComponent2);
                            AlertDialog alertDialog3 = aiDrawingDialogM5175a.f9877d;
                            if (alertDialog3 != null) {
                                alertDialog3.dismiss();
                                aiDrawingDialogM5175a.m5174e(drawingActivity5, c0153r);
                            }
                            DrawingActivity drawingActivity6 = viewComponent2.f8397a;
                            AlertDialog alertDialog4 = aiDrawingDialogM5175a.f9878e;
                            if (alertDialog4 != null) {
                                alertDialog4.dismiss();
                                aiDrawingDialogM5175a.m5173d(drawingActivity6);
                            }
                            DisplayUtils displayUtils = DisplayUtils.f8715a;
                            DrawingActivity drawingActivity7 = viewComponent2.f8397a;
                            displayUtils.getClass();
                            boolean z9 = DisplayUtils.m4889a(drawingActivity7) == 0;
                            FlowFactory.f8474a.getClass();
                            FlowFactory.f8475b.f8631P.m4838s(z9);
                            viewComponent2.f9536h.m5152c();
                        } else if (event.equals(FlowEvent.ShowOnDeviceOffDialog.f8524a)) {
                            AiDrawingDialog.f9872h.getClass();
                            AiDrawingDialog.Companion.m5175a().m5173d(viewComponent2.f8397a);
                        } else if (event.equals(FlowEvent.DismissOnDeviceOffDialog.f8483a)) {
                            AiDrawingDialog.f9872h.getClass();
                            AiDrawingDialog aiDrawingDialogM5175a2 = AiDrawingDialog.Companion.m5175a();
                            aiDrawingDialogM5175a2.f9874a.m4850a("dismissDialog onDeviceOffDialog = " + aiDrawingDialogM5175a2.f9878e, new Object[0]);
                            AlertDialog alertDialog5 = aiDrawingDialogM5175a2.f9878e;
                            if (alertDialog5 != null) {
                                alertDialog5.dismiss();
                            }
                            aiDrawingDialogM5175a2.f9878e = null;
                        }
                    }
                    return Unit.f28134a;
                }
            };
            this.f9539e = 1;
            if (interfaceC4387j.mo2086c(interfaceC4390k, this) == enumC9174a) {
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
