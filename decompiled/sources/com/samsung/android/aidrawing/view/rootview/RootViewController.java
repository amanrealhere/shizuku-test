package com.samsung.android.aidrawing.view.rootview;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Property;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.appcompat.widget.SeslSeekBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.data.PanelState;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate;
import com.samsung.android.aidrawing.common.flow.share.ViewEvent;
import com.samsung.android.aidrawing.common.flow.share.Views;
import com.samsung.android.aidrawing.common.flow.state.StateFlow;
import com.samsung.android.aidrawing.common.flow.state.StateFlowDelegate;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.rune.AiDrawingRune;
import com.samsung.android.aidrawing.common.state.ModeStateManager;
import com.samsung.android.aidrawing.common.utils.BarHeightFactory;
import com.samsung.android.aidrawing.common.utils.BarHeightParams;
import com.samsung.android.aidrawing.common.utils.DeviceUtils;
import com.samsung.android.aidrawing.common.utils.DisplayUtils;
import com.samsung.android.aidrawing.common.utils.RtlUtils;
import com.samsung.android.aidrawing.databinding.ActivityDrawingBinding;
import com.samsung.android.aidrawing.databinding.AiDrawingBodyLayoutBinding;
import com.samsung.android.aidrawing.databinding.AiDrawingToolbarLayoutBinding;
import com.samsung.android.aidrawing.databinding.AiDrawingTransparencyPopupLayoutBinding;
import com.samsung.android.aidrawing.databinding.EmptyWindowViewBinding;
import com.samsung.android.aidrawing.databinding.RootLayoutBinding;
import com.samsung.android.aidrawing.databinding.StylePopupLayoutBinding;
import com.samsung.android.aidrawing.databinding.StylePopupLayoutBindingImpl;
import com.samsung.android.aidrawing.imagen.utils.CoordinateConverter;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsProvider;
import com.samsung.android.aidrawing.view.ImageLocationInfo;
import com.samsung.android.aidrawing.view.MaskView;
import com.samsung.android.aidrawing.view.RootLayout;
import com.samsung.android.aidrawing.view.SpenNoteDocSizeInfo;
import com.samsung.android.aidrawing.view.ViewComponent$toolbarStatusCallback$1;
import com.samsung.android.aidrawing.view.adapter.ResultViewPagerAdapter;
import com.samsung.android.aidrawing.view.aidl.ToolbarStatusCallback;
import com.samsung.android.aidrawing.view.anim.AiDrawingAnimator;
import com.samsung.android.aidrawing.view.anim.ButtonAnimator;
import com.samsung.android.aidrawing.view.anim.PanelAnimator;
import com.samsung.android.aidrawing.view.anim.PenColorHelpAnimator;
import com.samsung.android.aidrawing.view.anim.SeekBarAnimator;
import com.samsung.android.aidrawing.view.body.BodyLayout;
import com.samsung.android.aidrawing.view.body.controller.BodyLayoutController;
import com.samsung.android.aidrawing.view.boundingbox.BoundingBoxController;
import com.samsung.android.aidrawing.view.boundingbox.BoundingBoxController$boundingBoxHandler$1;
import com.samsung.android.aidrawing.view.guidetext.GuideTextController;
import com.samsung.android.aidrawing.view.size.SeekBarParams;
import com.samsung.android.aidrawing.view.spen.SpenDrawingView;
import com.samsung.android.aidrawing.view.spen.UndoRedoHelper;
import com.samsung.android.aidrawing.view.stylepopup.StylePopupDelegate;
import com.samsung.android.aidrawing.view.toolbar.PenColorHelpAnimDelegate;
import com.samsung.android.aidrawing.view.util.BlurViewUtil;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.spen.pen.SpenSettingPenInfo;
import com.samsung.android.spen.pen.document.SpenPageDoc;
import fk.ViewOnLayoutChangeListenerC4756e;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p008a7.C0153r;
import p015ak.C0270e;
import p210i4.AbstractC5631e;
import p233j4.C6078q0;
import p241jf.C6148a;
import p257k3.AbstractC6317a;
import p276l3.AbstractC6559k;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/rootview/RootViewController;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class RootViewController {

    /* JADX INFO: renamed from: a */
    public final DrawingActivity f9757a;

    /* JADX INFO: renamed from: b */
    public final ActivityDrawingBinding f9758b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f9759c;

    /* JADX INFO: renamed from: d */
    public final RootViewHardwareListener f9760d;

    /* JADX INFO: renamed from: e */
    public final RootViewParams f9761e;

    /* JADX INFO: renamed from: f */
    public final RootAnimDelegate f9762f;

    /* JADX INFO: renamed from: g */
    public final SeekBarDelegate f9763g;

    /* JADX INFO: renamed from: h */
    public final PenColorHelpAnimDelegate f9764h;

    /* JADX INFO: renamed from: i */
    public final AiDrawingSettingsProvider f9765i;

    /* JADX INFO: renamed from: j */
    public final BodyLayoutController f9766j;

    /* JADX INFO: renamed from: k */
    public final ViewOnLayoutChangeListenerC4756e f9767k;

    public RootViewController(DrawingActivity drawingActivity, ActivityDrawingBinding activityDrawingBinding) {
        Uri uri;
        this.f9757a = drawingActivity;
        this.f9758b = activityDrawingBinding;
        Logger.f8663a.getClass();
        this.f9759c = Logger.Companion.m4849a("RootViewController");
        this.f9760d = new RootViewHardwareListener(drawingActivity, activityDrawingBinding);
        RootViewParams rootViewParams = new RootViewParams();
        this.f9761e = rootViewParams;
        this.f9762f = new RootAnimDelegate(drawingActivity, activityDrawingBinding);
        this.f9763g = new SeekBarDelegate(drawingActivity, activityDrawingBinding);
        this.f9764h = new PenColorHelpAnimDelegate(drawingActivity, activityDrawingBinding);
        this.f9765i = new AiDrawingSettingsProvider(drawingActivity);
        AiDrawingBodyLayoutBinding bodyLayout = activityDrawingBinding.f8760l2.getBinding().f8889j2;
        AbstractC6405j.m14277e(bodyLayout, "bodyLayout");
        this.f9766j = new BodyLayoutController(drawingActivity, bodyLayout);
        this.f9767k = new ViewOnLayoutChangeListenerC4756e(1, this);
        Intent intent = drawingActivity.getIntent();
        rootViewParams.f9771a = (intent == null || (uri = (Uri) intent.getParcelableExtra("initialImage", Uri.class)) == null) ? null : BitmapFactory.decodeFile(uri.toString());
        Intent intent2 = drawingActivity.getIntent();
        rootViewParams.f9772b = intent2 != null ? (RectF) intent2.getParcelableExtra("imageRect", RectF.class) : null;
    }

    /* JADX WARN: Code duplicated, block: B:145:0x0402  */
    /* JADX INFO: renamed from: a */
    public final void m5099a(FlowEvent event) throws Throwable {
        int i11;
        Drawable drawable;
        int iIntValue;
        boolean z9;
        UndoRedoHelper undoRedoHelper;
        int iIntValue2;
        int iIntValue3;
        SpenDrawingView spenDrawingView;
        SpenPageDoc spenPageDoc;
        Bitmap bitmapCreateBitmap;
        int i12;
        AbstractC6405j.m14278f(event, "event");
        BodyLayoutController bodyLayoutController = this.f9766j;
        bodyLayoutController.getClass();
        int i13 = 1;
        int i14 = 0;
        if (event.equals(FlowEvent.InitComponents.f8496a)) {
            bodyLayoutController.f9693e.m5068j();
        } else if (event.equals(FlowEvent.ClearStrokes.f8480a)) {
            bodyLayoutController.f9693e.getBinding().f8783x2.m5136e();
            FlowFactory.f8474a.getClass();
            FlowFactory.f8475b.f8631P.m4830k(false);
        } else if (event.equals(FlowEvent.ResetComponents.f8505a)) {
            bodyLayoutController.f9693e.getBinding().f8783x2.m5136e();
            RecyclerView.Adapter adapter = bodyLayoutController.f9693e.getBinding().f8779t2.getAdapter();
            if (adapter != null) {
                ResultViewPagerAdapter resultViewPagerAdapter = (ResultViewPagerAdapter) adapter;
                resultViewPagerAdapter.f9551a.clear();
                resultViewPagerAdapter.notifyDataSetChanged();
            }
            bodyLayoutController.f9693e.getBinding().f8778s2.setImageResource(0);
        } else if (event.equals(FlowEvent.MakeMaskingView.f8501a)) {
            BodyLayout bodyLayout = bodyLayoutController.f9693e;
            LoggerBase loggerBase = bodyLayout.f9662o2;
            FlowFactory.f8474a.getClass();
            StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
            RectF rectF = (RectF) stateFlowDelegate.f8632Q.f8591b.f21943a.getValue();
            SpenNoteDocSizeInfo spenNoteDocSizeInfo = (SpenNoteDocSizeInfo) stateFlowDelegate.f8632Q.f8609t.f21943a.getValue();
            int i15 = spenNoteDocSizeInfo.f9530a;
            int i16 = spenNoteDocSizeInfo.f9531b;
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i15, i16, Bitmap.Config.ARGB_8888);
            AbstractC6405j.m14277e(bitmapCreateBitmap2, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap2);
            Context context = bodyLayout.getContext();
            AbstractC6405j.m14277e(context, "getContext(...)");
            int i17 = spenNoteDocSizeInfo.f9530a;
            float f11 = i17;
            float f12 = i16;
            MaskView maskView = new MaskView(context, rectF, f11, f12);
            if (((Boolean) stateFlowDelegate.f8632Q.f8587H.f21943a.getValue()).booleanValue()) {
                ImageView imageView = bodyLayout.getBinding().f8778s2;
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                layoutParams.width = i17;
                layoutParams.height = i16;
                imageView.setImageBitmap(bitmapCreateBitmap2);
                imageView.setAlpha(0.3f);
                imageView.setVisibility(0);
                imageView.setElevation(10.0f);
            }
            maskView.draw(canvas);
            Bitmap bitmap = (Bitmap) stateFlowDelegate.f8632Q.f8594e.f21943a.getValue();
            if (bitmap == null) {
                loggerBase.m4854f("generateMaskingImage resultImage is null", new Object[0]);
            } else {
                StateFlowDelegate.Emitter emitter = stateFlowDelegate.f8631P;
                if (bitmap.getHeight() / bitmap.getWidth() < f12 / f11) {
                    int height = (int) ((bitmap.getHeight() / bitmap.getWidth()) * f11);
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap2, 0, (i16 - height) / 2, bitmapCreateBitmap2.getWidth(), height);
                } else {
                    int width = (int) ((bitmap.getWidth() / bitmap.getHeight()) * f12);
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap2, (i17 - width) / 2, 0, width, bitmapCreateBitmap2.getHeight());
                }
                AbstractC6405j.m14275c(bitmapCreateBitmap);
                loggerBase.m4850a(AbstractC6317a.m14163g(bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), "mask size : ", "/"), new Object[0]);
                try {
                    File file = new File(bodyLayout.getContext().getCacheDir(), "sketch_to_image_maskBitmap.jpg");
                    file.createNewFile();
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                    fileOutputStream.close();
                } catch (FileNotFoundException e2) {
                    loggerBase.m4852c("saveBitmapToCache : " + e2, new Object[0]);
                } catch (IOException e11) {
                    loggerBase.m4852c("saveBitmapToCache : " + e11, new Object[0]);
                }
                emitter.m4837r(bitmapCreateBitmap);
            }
        } else {
            FlowEvent.LoadUndoRedoHistory loadUndoRedoHistory = FlowEvent.LoadUndoRedoHistory.f8499a;
            if (event.equals(loadUndoRedoHistory)) {
                ModeStateManager.f8683a.getClass();
                if (ModeStateManager.m4861a()) {
                    bodyLayoutController.m5077d(true);
                }
            } else if (event.equals(FlowEvent.UpdateGuideTextVisibility.f8541a)) {
                bodyLayoutController.f9696h.m5091c();
            } else if (event.equals(FlowEvent.HideGuideText.f8492a)) {
                GuideTextController guideTextController = bodyLayoutController.f9696h;
                guideTextController.f9740c.m5060f(guideTextController.m5089a());
            } else if (event.equals(FlowEvent.UpdateSgeGuideViewPos.f8544a)) {
                bodyLayoutController.f9696h.m5090b();
            } else if (!event.equals(FlowEvent.SaveOriginRevealImage.f8508a)) {
                if (event.equals(FlowEvent.EndStroke.f8485a)) {
                    SpenDrawingView spenDrawingView2 = bodyLayoutController.f9693e.getBinding().f8783x2;
                    AbstractC6405j.m14276d(spenDrawingView2, "null cannot be cast to non-null type com.samsung.android.aidrawing.view.spen.DrawingView");
                    FlowFactory.f8474a.getClass();
                    FlowFactory.f8475b.f8631P.m4811A(spenDrawingView2.getSpenObjectsList());
                } else if (event.equals(FlowEvent.SetGenerateOptionsVisibility.f8520a)) {
                    BodyLayout bodyLayout2 = bodyLayoutController.f9693e;
                    ConstraintLayout generateOptionsRootLayout = bodyLayout2.getBinding().f8773n2;
                    AbstractC6405j.m14277e(generateOptionsRootLayout, "generateOptionsRootLayout");
                    if (generateOptionsRootLayout.getVisibility() == 0) {
                        bodyLayout2.getBinding().f8773n2.setVisibility(8);
                    } else {
                        bodyLayout2.getBinding().f8773n2.setVisibility(0);
                    }
                } else if (event.equals(FlowEvent.HideGenerateOptionsView.f8491a)) {
                    BodyLayout bodyLayout3 = bodyLayoutController.f9693e;
                    ConstraintLayout generateOptionsRootLayout2 = bodyLayout3.getBinding().f8773n2;
                    AbstractC6405j.m14277e(generateOptionsRootLayout2, "generateOptionsRootLayout");
                    if (generateOptionsRootLayout2.getVisibility() == 0) {
                        bodyLayout3.getBinding().f8773n2.setVisibility(8);
                    }
                } else if (event.equals(FlowEvent.UpdateFooterViewVisibility.f8540a)) {
                    bodyLayoutController.f9693e.m5068j();
                } else if (event.equals(FlowEvent.HideFooterView.f8490a)) {
                    BodyLayout bodyLayout4 = bodyLayoutController.f9693e;
                    ButtonAnimator buttonAnimator = bodyLayout4.f9664q2;
                    LinearLayout styleSpinnerLayout = bodyLayout4.getBinding().f8764B2;
                    AbstractC6405j.m14277e(styleSpinnerLayout, "styleSpinnerLayout");
                    buttonAnimator.m5056f(styleSpinnerLayout);
                    LinearLayout generateView = bodyLayout4.getBinding().f8775p2;
                    AbstractC6405j.m14277e(generateView, "generateView");
                    buttonAnimator.m5056f(generateView);
                } else if (event.equals(FlowEvent.RedoSketch.f8503a)) {
                    UndoRedoHelper undoRedoHelper2 = bodyLayoutController.f9699k;
                    if (undoRedoHelper2 == null) {
                        iIntValue3 = 0;
                    } else if (undoRedoHelper2.f9830c.isEmpty()) {
                        iIntValue3 = -1;
                    } else {
                        Integer num = (Integer) undoRedoHelper2.f9830c.pop();
                        ToolbarStatusCallback toolbarStatusCallback = undoRedoHelper2.f9831d;
                        if (toolbarStatusCallback != null) {
                            ((ViewComponent$toolbarStatusCallback$1) toolbarStatusCallback).m5048a(!undoRedoHelper2.f9830c.isEmpty());
                        }
                        AbstractC6405j.m14275c(num);
                        iIntValue3 = num.intValue();
                    }
                    Integer numValueOf = Integer.valueOf(iIntValue3);
                    bodyLayoutController.f9691c.m4850a("redo: " + numValueOf, new Object[0]);
                    if (iIntValue3 == 4 && (spenPageDoc = (spenDrawingView = bodyLayoutController.f9690b.f8783x2).f9823d) != null && spenPageDoc.isRedoable()) {
                        SpenPageDoc spenPageDoc2 = spenDrawingView.f9823d;
                        if (spenPageDoc2 != null) {
                            if (!spenPageDoc2.isRedoable()) {
                                spenPageDoc2 = null;
                            }
                            if (spenPageDoc2 != null) {
                                spenPageDoc2.redo();
                            }
                        }
                        UndoRedoHelper undoRedoHelper3 = bodyLayoutController.f9699k;
                        if (undoRedoHelper3 != null) {
                            undoRedoHelper3.m5148a(3, 7);
                        }
                    }
                    if (iIntValue3 != -1) {
                        bodyLayoutController.m5078e();
                    }
                } else if (event.equals(FlowEvent.UndoSketch.f8536a)) {
                    AiDrawingBodyLayoutBinding aiDrawingBodyLayoutBinding = bodyLayoutController.f9690b;
                    UndoRedoHelper undoRedoHelper4 = bodyLayoutController.f9699k;
                    if (undoRedoHelper4 == null) {
                        iIntValue = 0;
                    } else if (undoRedoHelper4.f9829b.isEmpty()) {
                        iIntValue = -1;
                    } else {
                        Integer num2 = (Integer) undoRedoHelper4.f9829b.pop();
                        ToolbarStatusCallback toolbarStatusCallback2 = undoRedoHelper4.f9831d;
                        if (toolbarStatusCallback2 != null) {
                            ((ViewComponent$toolbarStatusCallback$1) toolbarStatusCallback2).m5049b(!undoRedoHelper4.f9829b.isEmpty());
                        }
                        AbstractC6405j.m14275c(num2);
                        iIntValue = num2.intValue();
                    }
                    Integer numValueOf2 = Integer.valueOf(iIntValue);
                    bodyLayoutController.f9691c.m4850a("undo: " + numValueOf2, new Object[0]);
                    if (iIntValue == 3) {
                        SpenDrawingView spenDrawingView3 = aiDrawingBodyLayoutBinding.f8783x2;
                        if (spenDrawingView3.m5143m()) {
                            SpenPageDoc spenPageDoc3 = spenDrawingView3.f9823d;
                            if (spenPageDoc3 != null) {
                                if (!spenPageDoc3.isUndoable()) {
                                    spenPageDoc3 = null;
                                }
                                if (spenPageDoc3 != null) {
                                    spenPageDoc3.undo();
                                }
                            }
                            UndoRedoHelper undoRedoHelper5 = bodyLayoutController.f9699k;
                            if (undoRedoHelper5 != null) {
                                undoRedoHelper5.m5148a(4, 6);
                            }
                        }
                    }
                    if (!aiDrawingBodyLayoutBinding.f8783x2.m5143m()) {
                        UndoRedoHelper undoRedoHelper6 = bodyLayoutController.f9699k;
                        if (undoRedoHelper6 == null) {
                            z9 = false;
                        } else {
                            if (undoRedoHelper6.f9829b.isEmpty() || undoRedoHelper6.f9829b.peek() == null) {
                                iIntValue2 = -1;
                            } else {
                                Object objPeek = undoRedoHelper6.f9829b.peek();
                                AbstractC6405j.m14277e(objPeek, "peek(...)");
                                iIntValue2 = ((Number) objPeek).intValue();
                            }
                            if (iIntValue2 == 3) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                        }
                        if (z9 && (undoRedoHelper = bodyLayoutController.f9699k) != null) {
                            undoRedoHelper.f9829b.clear();
                            ToolbarStatusCallback toolbarStatusCallback3 = undoRedoHelper.f9831d;
                            if (toolbarStatusCallback3 != null) {
                                ((ViewComponent$toolbarStatusCallback$1) toolbarStatusCallback3).m5049b(false);
                            }
                        }
                    }
                    if (iIntValue != -1) {
                        bodyLayoutController.m5078e();
                    }
                } else if (event.equals(FlowEvent.SaveUndoRedoHistory.f8511a)) {
                    UndoRedoHelper undoRedoHelper7 = bodyLayoutController.f9699k;
                    if (undoRedoHelper7 != null) {
                        undoRedoHelper7.f9828a.m4853d("saveOperation", new Object[0]);
                        undoRedoHelper7.m5149b();
                        FlowFactory.f8474a.getClass();
                        StateFlowDelegate stateFlowDelegate2 = FlowFactory.f8475b;
                        stateFlowDelegate2.f8631P.m4843x(undoRedoHelper7.f9829b);
                        stateFlowDelegate2.f8631P.m4842w(undoRedoHelper7.f9830c);
                    }
                } else if (event.equals(loadUndoRedoHistory)) {
                    UndoRedoHelper undoRedoHelper8 = bodyLayoutController.f9699k;
                    if (undoRedoHelper8 != null) {
                        undoRedoHelper8.f9828a.m4853d("loadOperation", new Object[0]);
                        FlowFactory.f8474a.getClass();
                        StateFlowDelegate stateFlowDelegate3 = FlowFactory.f8475b;
                        if (stateFlowDelegate3.f8632Q.f8602m.f21943a.getValue() != null && stateFlowDelegate3.f8632Q.f8603n.f21943a.getValue() != null) {
                            Object value = stateFlowDelegate3.f8632Q.f8602m.f21943a.getValue();
                            AbstractC6405j.m14275c(value);
                            undoRedoHelper8.f9829b = (ArrayDeque) value;
                            Object value2 = stateFlowDelegate3.f8632Q.f8603n.f21943a.getValue();
                            AbstractC6405j.m14275c(value2);
                            undoRedoHelper8.f9830c = (ArrayDeque) value2;
                            undoRedoHelper8.m5149b();
                            ToolbarStatusCallback toolbarStatusCallback4 = undoRedoHelper8.f9831d;
                            if (toolbarStatusCallback4 != null) {
                                ((ViewComponent$toolbarStatusCallback$1) toolbarStatusCallback4).m5049b(!undoRedoHelper8.f9829b.isEmpty());
                            }
                            ToolbarStatusCallback toolbarStatusCallback5 = undoRedoHelper8.f9831d;
                            if (toolbarStatusCallback5 != null) {
                                ((ViewComponent$toolbarStatusCallback$1) toolbarStatusCallback5).m5048a(!undoRedoHelper8.f9830c.isEmpty());
                            }
                        }
                    }
                } else if (event.equals(FlowEvent.UpdateResultPage.f8542a)) {
                    bodyLayoutController.f9693e.m5069k();
                } else if (event.equals(FlowEvent.UpdateRootView.f8543a)) {
                    bodyLayoutController.f9690b.f8782w2.setTextColor(bodyLayoutController.f9689a.getResources().getColor(R.color.ai_drawing_sketch_to_image_guide_text_color, null));
                    StylePopupDelegate stylePopupDelegate = bodyLayoutController.f9695g;
                    PopupWindow popupWindow = stylePopupDelegate.f9834c;
                    if (popupWindow != null) {
                        popupWindow.dismiss();
                    }
                    stylePopupDelegate.f9834c = null;
                } else if (event.equals(FlowEvent.InitSpenDoc.f8497a)) {
                    BodyLayout bodyLayout5 = bodyLayoutController.f9693e;
                    bodyLayout5.m5064f();
                    bodyLayout5.getBinding().f8779t2.addOnLayoutChangeListener(bodyLayout5.f9669v2);
                    RecyclerView.Adapter adapter2 = bodyLayout5.getBinding().f8779t2.getAdapter();
                    if (adapter2 != null) {
                        adapter2.notifyDataSetChanged();
                    }
                    SpenDrawingView spenDrawingView4 = bodyLayoutController.f9693e.getBinding().f8783x2;
                    AbstractC6405j.m14277e(spenDrawingView4, "spenDrawingView");
                    int i18 = SpenDrawingView.f9819H;
                    spenDrawingView4.m5140j(false);
                    bodyLayoutController.f9693e.getBinding().f8783x2.m5146p();
                } else if (event.equals(FlowEvent.UpdateDrawableArea.f8538a)) {
                    DrawableAreaController drawableAreaController = bodyLayoutController.f9693e.f9666s2;
                    if (drawableAreaController == null) {
                        AbstractC6405j.m14283k("drawableAreaController");
                        throw null;
                    }
                    LoggerBase loggerBase2 = drawableAreaController.f9751d;
                    AiDrawingBodyLayoutBinding aiDrawingBodyLayoutBinding2 = drawableAreaController.f9749b;
                    FlowFactory.f8474a.getClass();
                    StateFlow stateFlow = FlowFactory.f8475b.f8632Q;
                    SpenNoteDocSizeInfo spenNoteDocSizeInfo2 = (SpenNoteDocSizeInfo) stateFlow.f8609t.f21943a.getValue();
                    ModeStateManager.f8683a.getClass();
                    if (ModeStateManager.m4865e()) {
                        if (ModeStateManager.f8684b.m4846a() != 0) {
                            aiDrawingBodyLayoutBinding2.f8783x2.setBackground(null);
                        } else {
                            SpenDrawingView spenDrawingView5 = aiDrawingBodyLayoutBinding2.f8783x2;
                            FrameLayout frameLayout = aiDrawingBodyLayoutBinding2.f8785z2;
                            if (spenDrawingView5.m5142l()) {
                                loggerBase2.m4853d("updateSketchToImageDrawableAreaSize invalid view", new Object[0]);
                            } else {
                                DisplayUtils.f8715a.getClass();
                                if (DisplayUtils.m4895g()) {
                                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(spenNoteDocSizeInfo2.f9530a, spenNoteDocSizeInfo2.f9531b);
                                    layoutParams2.gravity = 17;
                                    layoutParams2.setMargins(0, 0, 0, 0);
                                    frameLayout.setLayoutParams(layoutParams2);
                                } else {
                                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(spenNoteDocSizeInfo2.f9530a, spenNoteDocSizeInfo2.f9531b);
                                    DeviceUtils.f8709a.getClass();
                                    if (!DeviceUtils.m4882a() || DeviceUtils.m4884c()) {
                                        layoutParams3.gravity = 17;
                                    } else {
                                        layoutParams3.gravity = 1;
                                        layoutParams3.setMargins(0, drawableAreaController.f9750c.mo5120i(), 0, 0);
                                    }
                                    frameLayout.setLayoutParams(layoutParams3);
                                }
                                SpenDrawingView spenDrawingView6 = aiDrawingBodyLayoutBinding2.f8783x2;
                                if (ModeStateManager.m4863c() && ModeStateManager.m4861a()) {
                                    drawable = null;
                                } else {
                                    if (DisplayUtils.m4896h()) {
                                        i11 = R.drawable.spen_drawing_view_rounded_bg_split;
                                    } else {
                                        i11 = ((Boolean) stateFlow.f8584E.f21943a.getValue()).booleanValue() ? R.drawable.spen_drawing_view_rounded_bg_adaptive : R.drawable.spen_drawing_view_rounded_bg;
                                    }
                                    Resources resources = drawableAreaController.f9748a.getResources();
                                    ThreadLocal threadLocal = AbstractC6559k.f28705a;
                                    drawable = resources.getDrawable(i11, null);
                                }
                                spenDrawingView6.setBackground(drawable);
                            }
                        }
                    } else {
                        drawableAreaController.m5095a(spenNoteDocSizeInfo2);
                    }
                    if (ModeStateManager.m4861a() || ((Number) stateFlow.f8598i.f21943a.getValue()).intValue() == 0) {
                        loggerBase2.m4853d("updateDrawableArea visibility VISIBLE", new Object[0]);
                        aiDrawingBodyLayoutBinding2.f8783x2.setVisibility(0);
                    }
                } else if (event.equals(FlowEvent.UpdateFooterLocationRect.f8539a)) {
                    bodyLayoutController.f9693e.m5067i();
                } else if (event.equals(FlowEvent.ShowStylePopup.f8529a)) {
                    StylePopupDelegate stylePopupDelegate2 = bodyLayoutController.f9695g;
                    stylePopupDelegate2.f9832a.setTheme(R.style.AiDrawingThemeBase);
                    LayoutInflater layoutInflaterFrom = LayoutInflater.from(stylePopupDelegate2.f9832a);
                    int i19 = StylePopupLayoutBinding.f8895o2;
                    StylePopupLayoutBinding stylePopupLayoutBinding = (StylePopupLayoutBinding) AbstractC5631e.m13150c(layoutInflaterFrom, R.layout.style_popup_layout, null, false);
                    AbstractC6405j.m14277e(stylePopupLayoutBinding, "inflate(...)");
                    AiDrawingRune.f8676a.getClass();
                    boolean z11 = AiDrawingRune.f8678c;
                    if (z11) {
                        stylePopupLayoutBinding.f8896i2.setText(stylePopupDelegate2.f9832a.getResources().getStringArray(R.array.default_style_string_array_cn)[0]);
                        stylePopupLayoutBinding.f8897j2.setText(stylePopupDelegate2.f9832a.getResources().getStringArray(R.array.default_style_string_array_cn)[1]);
                        stylePopupLayoutBinding.f8898k2.setText(stylePopupDelegate2.f9832a.getResources().getStringArray(R.array.default_style_string_array_cn)[2]);
                        stylePopupLayoutBinding.f8899l2.setText(stylePopupDelegate2.f9832a.getResources().getStringArray(R.array.default_style_string_array_cn)[3]);
                        stylePopupLayoutBinding.f8900m2.setText(stylePopupDelegate2.f9832a.getResources().getStringArray(R.array.default_style_string_array_cn)[4]);
                    }
                    StylePopupLayoutBindingImpl stylePopupLayoutBindingImpl = (StylePopupLayoutBindingImpl) stylePopupLayoutBinding;
                    stylePopupLayoutBindingImpl.f8901n2 = stylePopupDelegate2.f9833b.f8767E2;
                    synchronized (stylePopupLayoutBindingImpl) {
                        stylePopupLayoutBindingImpl.f8908u2 |= 2;
                    }
                    stylePopupLayoutBindingImpl.m13147c(4);
                    stylePopupLayoutBindingImpl.m13166n();
                    DrawingActivity drawingActivity = stylePopupDelegate2.f9832a;
                    int length = z11 ? drawingActivity.getResources().getStringArray(R.array.default_style_string_array_cn).length : drawingActivity.getResources().getStringArray(R.array.default_style_string_array).length;
                    int dimensionPixelSize = drawingActivity.getResources().getDimensionPixelSize(R.dimen.ai_drawing_style_popup_button_height);
                    stylePopupLayoutBinding.f8897j2.measure(-1, -2);
                    stylePopupDelegate2.f9836e = (length * Math.max(dimensionPixelSize, stylePopupLayoutBinding.f8897j2.getMeasuredHeight())) + (drawingActivity.getResources().getDimensionPixelSize(R.dimen.ai_drawing_style_popup_padding_for_elevation) * 2);
                    DrawingActivity drawingActivity2 = stylePopupDelegate2.f9832a;
                    stylePopupDelegate2.f9835d = (drawingActivity2.getResources().getDimensionPixelSize(R.dimen.ai_drawing_style_popup_padding_for_elevation) * 2) + drawingActivity2.getResources().getDimensionPixelSize(R.dimen.ai_drawing_style_popup_width);
                    PopupWindow popupWindow2 = new PopupWindow(stylePopupLayoutBinding.f25716e, stylePopupDelegate2.f9835d, stylePopupDelegate2.f9836e);
                    popupWindow2.setContentView(stylePopupLayoutBinding.f25716e);
                    popupWindow2.setOutsideTouchable(true);
                    popupWindow2.setFocusable(true);
                    popupWindow2.setTouchable(true);
                    stylePopupDelegate2.f9834c = popupWindow2;
                    int width2 = (stylePopupDelegate2.f9835d - stylePopupDelegate2.f9833b.f8764B2.getWidth()) / 2;
                    int i21 = width2 * (-1);
                    RtlUtils rtlUtils = RtlUtils.f8739a;
                    DrawingActivity drawingActivity3 = stylePopupDelegate2.f9832a;
                    rtlUtils.getClass();
                    if (!RtlUtils.m4900a(drawingActivity3)) {
                        width2 = i21;
                    }
                    int dimensionPixelSize2 = (stylePopupDelegate2.f9836e - stylePopupDelegate2.f9832a.getResources().getDimensionPixelSize(R.dimen.ai_drawing_style_popup_padding_for_elevation)) * (-1);
                    PopupWindow popupWindow3 = stylePopupDelegate2.f9834c;
                    if (popupWindow3 != null) {
                        popupWindow3.showAsDropDown(stylePopupDelegate2.f9833b.f8764B2, width2, dimensionPixelSize2);
                    }
                } else if (event.equals(FlowEvent.HideStylePopup.f8494a)) {
                    StylePopupDelegate stylePopupDelegate3 = bodyLayoutController.f9695g;
                    PopupWindow popupWindow4 = stylePopupDelegate3.f9834c;
                    if (popupWindow4 != null) {
                        popupWindow4.dismiss();
                    }
                    stylePopupDelegate3.f9834c = null;
                } else if (event.equals(FlowEvent.SendMessageWhenDrawingChange.f8517a)) {
                    bodyLayoutController.f9697i.m5082d();
                } else if (event.equals(FlowEvent.SendMessageWhenGenerate.f8518a)) {
                    BoundingBoxController boundingBoxController = bodyLayoutController.f9697i;
                    boundingBoxController.f9708c.m4853d("sendMessageWhenGenerate()", new Object[0]);
                    BoundingBoxController$boundingBoxHandler$1 boundingBoxController$boundingBoxHandler$1 = boundingBoxController.f9711f;
                    boundingBoxController$boundingBoxHandler$1.removeMessages(0);
                    boundingBoxController$boundingBoxHandler$1.removeMessages(1);
                    boundingBoxController$boundingBoxHandler$1.removeMessages(2);
                    boundingBoxController$boundingBoxHandler$1.removeMessages(3);
                    boundingBoxController.f9707b.f8770k2.setVisibility(8);
                    BoundingBoxController$boundingBoxHandler$1 boundingBoxController$boundingBoxHandler$2 = boundingBoxController.f9711f;
                    boundingBoxController$boundingBoxHandler$2.sendEmptyMessage(2);
                    boundingBoxController$boundingBoxHandler$2.sendEmptyMessageDelayed(3, 800L);
                }
            }
        }
        if (!event.equals(FlowEvent.ShowRootView.f8527a)) {
            if (event.equals(FlowEvent.SelectPenMode.f8515a)) {
                ModeStateManager.f8683a.getClass();
                if (ModeStateManager.m4863c()) {
                    PenColorHelpAnimator penColorHelpAnimator = this.f9764h.f9839c;
                    penColorHelpAnimator.f9631d.m4853d("cancelAnimation", new Object[0]);
                    if (penColorHelpAnimator.f9635h) {
                        AnimatorSet animatorSet = penColorHelpAnimator.f9633f;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                            return;
                        } else {
                            AbstractC6405j.m14283k("penColorHelpAnimatorSet");
                            throw null;
                        }
                    }
                    return;
                }
                return;
            }
            if (event.equals(FlowEvent.RestoreRootView.f8506a)) {
                m5106h();
                m5100b();
                return;
            } else if (event.equals(FlowEvent.ShowSeekBar.f8528a)) {
                m5103e();
                return;
            } else {
                if (event.equals(FlowEvent.UpdateRootView.f8543a)) {
                    m5105g();
                    m5104f();
                    m5106h();
                    m5101c();
                    return;
                }
                return;
            }
        }
        AiDrawingSettingsProvider aiDrawingSettingsProvider = this.f9765i;
        RootAnimDelegate rootAnimDelegate = this.f9762f;
        RootViewParams rootViewParams = this.f9761e;
        if (rootViewParams.f9773c) {
            return;
        }
        rootViewParams.f9773c = true;
        this.f9759c.m4853d("showRootView()", new Object[0]);
        FlowFactory.f8474a.getClass();
        StateFlowDelegate stateFlowDelegate4 = FlowFactory.f8475b;
        if (stateFlowDelegate4.f8632Q.f8612w.f21943a.getValue() == PanelState.MAXIMIZED) {
            m5100b();
            C6148a c6148a = new C6148a(this, i14);
            rootAnimDelegate.getClass();
            PanelAnimator panelAnimator = rootAnimDelegate.f9756c;
            final View view = rootAnimDelegate.f9755b.f25716e;
            AbstractC6405j.m14277e(view, "getRoot(...)");
            final C0270e c0270e = new C0270e(14, c6148a, rootAnimDelegate);
            panelAnimator.getClass();
            PathInterpolator pathInterpolator = new PathInterpolator(0.17f, 0.17f, 0.4f, 1.0f);
            Property SCALE_X = View.SCALE_X;
            AbstractC6405j.m14277e(SCALE_X, "SCALE_X");
            ObjectAnimator objectAnimatorM5054e = AiDrawingAnimator.m5054e(view, SCALE_X, 0.95f, 1.0f, pathInterpolator, panelAnimator.f9618h);
            Property SCALE_Y = View.SCALE_Y;
            AbstractC6405j.m14277e(SCALE_Y, "SCALE_Y");
            ObjectAnimator objectAnimatorM5054e2 = AiDrawingAnimator.m5054e(view, SCALE_Y, 0.95f, 1.0f, pathInterpolator, panelAnimator.f9618h);
            ObjectAnimator objectAnimatorM5051b = AiDrawingAnimator.m5051b(panelAnimator, view, 0.0f, 1.0f, 0, pathInterpolator, panelAnimator.f9618h);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(objectAnimatorM5054e, objectAnimatorM5054e2, objectAnimatorM5051b);
            animatorSet2.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.PanelAnimator$startMaximizeAnimator$lambda$0$$inlined$doOnStart$1
                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    view.setVisibility(0);
                }
            });
            animatorSet2.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.PanelAnimator$startMaximizeAnimator$lambda$0$$inlined$doOnEnd$1
                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    c0270e.invoke();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }
            });
            animatorSet2.start();
            if (((Boolean) stateFlowDelegate4.f8632Q.f8580A.f21943a.getValue()).booleanValue()) {
                SharedFlowDelegate.Emitter.m4807c(FlowFactory.f8476c.f8552d, new ViewEvent.SetVisibilityEvent(Views.LoadingView.f8574a, 0));
                return;
            }
            return;
        }
        DisplayUtils.f8715a.getClass();
        if (DisplayUtils.m4896h()) {
            m5106h();
        }
        C6148a c6148a2 = new C6148a(this, i13);
        PanelAnimator panelAnimator2 = rootAnimDelegate.f9756c;
        final ActivityDrawingBinding activityDrawingBinding = rootAnimDelegate.f9755b;
        RectF rectF2 = rootViewParams.f9772b;
        if (rectF2 != null) {
            CoordinateConverter coordinateConverter = CoordinateConverter.f9328a;
            ImageLocationInfo locationOnDrawingView = (ImageLocationInfo) stateFlowDelegate4.f8632Q.f8605p.f21943a.getValue();
            SpenDrawingView spenDrawingView7 = activityDrawingBinding.f8760l2.getBinding().f8889j2.f8783x2;
            AbstractC6405j.m14277e(spenDrawingView7, "spenDrawingView");
            coordinateConverter.getClass();
            AbstractC6405j.m14278f(locationOnDrawingView, "locationOnDrawingView");
            int[] iArr = new int[2];
            spenDrawingView7.getLocationOnScreen(iArr);
            int i22 = locationOnDrawingView.f9520a;
            int i23 = locationOnDrawingView.f9521b;
            float f13 = locationOnDrawingView.f9522c + iArr[0];
            float f14 = locationOnDrawingView.f9523d + iArr[1];
            final EmptyWindowViewBinding emptyWindowView = activityDrawingBinding.f8757i2;
            AbstractC6405j.m14277e(emptyWindowView, "emptyWindowView");
            BarHeightFactory.m4868a(BarHeightFactory.f8695a, rootAnimDelegate.f9754a, false, false, null, 30).mo4877i();
            final C6078q0 c6078q0 = new C6078q0(1, c6148a2);
            panelAnimator2.getClass();
            View view2 = activityDrawingBinding.f25716e;
            PathInterpolator pathInterpolator2 = new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f);
            PathInterpolator pathInterpolator3 = new PathInterpolator(0.17f, 0.17f, 0.4f, 1.0f);
            ImageView imageView2 = emptyWindowView.f8880b;
            imageView2.setPivotX(imageView2.getWidth() / 2);
            imageView2.setPivotY(imageView2.getHeight() / 2);
            float f15 = i22;
            float fWidth = f15 / rectF2.width();
            float f16 = i23;
            float fHeight = f16 / rectF2.height();
            float f17 = fWidth > fHeight ? fHeight : fWidth;
            float f18 = 2;
            float fWidth2 = ((f15 - (rectF2.width() * f17)) / f18) + f13;
            float fHeight2 = ((f16 - (rectF2.height() * f17)) / f18) + f14;
            ObjectAnimator objectAnimatorM5053d = AiDrawingAnimator.m5053d(panelAnimator2, imageView2, rectF2.left, fWidth2, "x", pathInterpolator2, panelAnimator2.f9617g);
            ObjectAnimator objectAnimatorM5053d2 = AiDrawingAnimator.m5053d(panelAnimator2, imageView2, rectF2.top, fHeight2, "translationY", pathInterpolator2, panelAnimator2.f9617g);
            Property SCALE_X2 = View.SCALE_X;
            AbstractC6405j.m14277e(SCALE_X2, "SCALE_X");
            ObjectAnimator objectAnimatorM5054e3 = AiDrawingAnimator.m5054e(imageView2, SCALE_X2, 1.0f, f17, pathInterpolator2, panelAnimator2.f9617g);
            Property SCALE_Y2 = View.SCALE_Y;
            AbstractC6405j.m14277e(SCALE_Y2, "SCALE_Y");
            ObjectAnimator objectAnimatorM5054e4 = AiDrawingAnimator.m5054e(imageView2, SCALE_Y2, 1.0f, f17, pathInterpolator2, panelAnimator2.f9617g);
            AbstractC6405j.m14277e(view2, "getRoot(...)");
            ObjectAnimator objectAnimatorM5054e5 = AiDrawingAnimator.m5054e(view2, SCALE_X2, 0.95f, 1.0f, pathInterpolator3, panelAnimator2.f9615e);
            ObjectAnimator objectAnimatorM5054e6 = AiDrawingAnimator.m5054e(view2, SCALE_Y2, 0.95f, 1.0f, pathInterpolator3, panelAnimator2.f9615e);
            ObjectAnimator objectAnimatorM5050a = AiDrawingAnimator.m5050a(view2, 0.0f, 1.0f, 0, pathInterpolator3, panelAnimator2.f9615e - 1, new C0153r(19, activityDrawingBinding));
            DrawingActivity drawingActivity4 = panelAnimator2.f9614d;
            ConstraintLayout mainLayoutBg = activityDrawingBinding.f8758j2;
            AbstractC6405j.m14277e(mainLayoutBg, "mainLayoutBg");
            ValueAnimator valueAnimatorM5052c = AiDrawingAnimator.m5052c(drawingActivity4, mainLayoutBg, 0, 250 - ((Number) stateFlowDelegate4.f8632Q.f8581B.f21943a.getValue()).intValue(), panelAnimator2.f9615e);
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playTogether(objectAnimatorM5053d, objectAnimatorM5053d2, objectAnimatorM5054e3, objectAnimatorM5054e4, objectAnimatorM5054e5, objectAnimatorM5054e6, objectAnimatorM5050a, valueAnimatorM5052c);
            animatorSet3.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.PanelAnimator$startRootAppearWithEmptyViewAnimation$lambda$1$$inlined$doOnStart$1
                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    FrameLayout frameLayout2 = emptyWindowView.f8879a;
                    DisplayUtils.f8715a.getClass();
                    frameLayout2.setVisibility(DisplayUtils.m4895g() ? 8 : 0);
                    ActivityDrawingBinding activityDrawingBinding2 = activityDrawingBinding;
                    activityDrawingBinding2.f25716e.setVisibility(0);
                    AiDrawingBodyLayoutBinding bodyLayout6 = activityDrawingBinding2.f8760l2.getBinding().f8889j2;
                    AbstractC6405j.m14277e(bodyLayout6, "bodyLayout");
                    bodyLayout6.f8785z2.setVisibility(8);
                }
            });
            animatorSet3.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.PanelAnimator$startRootAppearWithEmptyViewAnimation$lambda$1$$inlined$doOnEnd$1
                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) throws PendingIntent.CanceledException {
                    emptyWindowView.f8879a.setVisibility(8);
                    AiDrawingBodyLayoutBinding bodyLayout6 = activityDrawingBinding.f8760l2.getBinding().f8889j2;
                    AbstractC6405j.m14277e(bodyLayout6, "bodyLayout");
                    bodyLayout6.f8785z2.setVisibility(0);
                    c6078q0.invoke();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }
            });
            animatorSet3.start();
        } else {
            final View view3 = activityDrawingBinding.f25716e;
            AbstractC6405j.m14277e(view3, "getRoot(...)");
            ConstraintLayout mainLayoutBg2 = activityDrawingBinding.f8758j2;
            AbstractC6405j.m14277e(mainLayoutBg2, "mainLayoutBg");
            final C0270e c0270e2 = new C0270e(15, rootAnimDelegate, c6148a2);
            panelAnimator2.getClass();
            PathInterpolator pathInterpolator4 = new PathInterpolator(0.17f, 0.17f, 0.4f, 1.0f);
            Property SCALE_X3 = View.SCALE_X;
            AbstractC6405j.m14277e(SCALE_X3, "SCALE_X");
            ObjectAnimator objectAnimatorM5054e7 = AiDrawingAnimator.m5054e(view3, SCALE_X3, 0.95f, 1.0f, pathInterpolator4, panelAnimator2.f9615e);
            Property SCALE_Y3 = View.SCALE_Y;
            AbstractC6405j.m14277e(SCALE_Y3, "SCALE_Y");
            ObjectAnimator objectAnimatorM5054e8 = AiDrawingAnimator.m5054e(view3, SCALE_Y3, 0.95f, 1.0f, pathInterpolator4, panelAnimator2.f9615e);
            ObjectAnimator objectAnimatorM5051b2 = AiDrawingAnimator.m5051b(panelAnimator2, view3, 0.0f, 1.0f, 0, pathInterpolator4, panelAnimator2.f9615e);
            ValueAnimator valueAnimatorM5052c2 = AiDrawingAnimator.m5052c(panelAnimator2.f9614d, mainLayoutBg2, 0, 250 - ((Number) stateFlowDelegate4.f8632Q.f8581B.f21943a.getValue()).intValue(), panelAnimator2.f9616f);
            AnimatorSet animatorSet4 = new AnimatorSet();
            animatorSet4.playTogether(objectAnimatorM5054e7, objectAnimatorM5054e8, objectAnimatorM5051b2, valueAnimatorM5052c2);
            animatorSet4.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.PanelAnimator$startRootAppearAnimation$lambda$0$$inlined$doOnStart$1
                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    View view4 = view3;
                    view4.setVisibility(0);
                    view4.setAlpha(0.0f);
                }
            });
            animatorSet4.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.PanelAnimator$startRootAppearAnimation$lambda$0$$inlined$doOnEnd$1
                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    view3.setAlpha(1.0f);
                    c0270e2.invoke();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }
            });
            animatorSet4.setStartDelay(100L);
            animatorSet4.start();
        }
        ModeStateManager.f8683a.getClass();
        if (!ModeStateManager.m4863c() || aiDrawingSettingsProvider.f9482c.getInt("PREF_KEY_PEN_COLOR_HELP_SHOWN_COUNT", 0) >= 3) {
            return;
        }
        PenColorHelpAnimDelegate penColorHelpAnimDelegate = this.f9764h;
        PenColorHelpAnimator penColorHelpAnimator2 = penColorHelpAnimDelegate.f9839c;
        DrawingActivity drawingActivity5 = penColorHelpAnimDelegate.f9837a;
        RootLayoutBinding binding = penColorHelpAnimDelegate.f9838b.f8760l2.getBinding();
        penColorHelpAnimator2.getClass();
        AbstractC6405j.m14278f(binding, "binding");
        AiDrawingToolbarLayoutBinding aiDrawingToolbarLayoutBinding = binding.f8892m2;
        FrameLayout penBtnLayout = aiDrawingToolbarLayoutBinding.f8851t2;
        AbstractC6405j.m14277e(penBtnLayout, "penBtnLayout");
        FrameLayout penBtn = aiDrawingToolbarLayoutBinding.f8850s2;
        AbstractC6405j.m14277e(penBtn, "penBtn");
        ImageView penIcon = aiDrawingToolbarLayoutBinding.f8853v2;
        AbstractC6405j.m14277e(penIcon, "penIcon");
        LottieAnimationView penColorHelpAnimation = aiDrawingToolbarLayoutBinding.f8852u2;
        AbstractC6405j.m14277e(penColorHelpAnimation, "penColorHelpAnimation");
        penColorHelpAnimator2.f9634g = penColorHelpAnimation;
        penColorHelpAnimator2.f9635h = true;
        penIcon.setVisibility(4);
        LottieAnimationView lottieAnimationView = penColorHelpAnimator2.f9634g;
        if (lottieAnimationView == null) {
            AbstractC6405j.m14283k("penColorHelpAnimation");
            throw null;
        }
        lottieAnimationView.setVisibility(0);
        DeviceUtils.f8709a.getClass();
        if (DeviceUtils.m4886e(drawingActivity5)) {
            LottieAnimationView lottieAnimationView2 = penColorHelpAnimator2.f9634g;
            if (lottieAnimationView2 == null) {
                AbstractC6405j.m14283k("penColorHelpAnimation");
                throw null;
            }
            lottieAnimationView2.setAnimation(R.raw.ic_pen_color_help_dark);
        } else {
            LottieAnimationView lottieAnimationView3 = penColorHelpAnimator2.f9634g;
            if (lottieAnimationView3 == null) {
                AbstractC6405j.m14283k("penColorHelpAnimation");
                throw null;
            }
            lottieAnimationView3.setAnimation(R.raw.ic_pen_color_help_light);
        }
        LottieAnimationView lottieAnimationView4 = penColorHelpAnimator2.f9634g;
        if (lottieAnimationView4 == null) {
            AbstractC6405j.m14283k("penColorHelpAnimation");
            throw null;
        }
        lottieAnimationView4.m3558d();
        penBtnLayout.setVisibility(0);
        SpenDrawingView spenDrawingView8 = binding.f8889j2.f8783x2;
        SpenSettingPenInfo penSettingInfo = spenDrawingView8.getPenSettingInfo();
        if (penSettingInfo == null || penSettingInfo.getColor() != spenDrawingView8.getResources().getColor(R.color.pen_color_black, null)) {
            i12 = 1;
            penBtn.setBackgroundResource(R.drawable.ai_drawing_toolbar_white_pen_button_bg);
            penColorHelpAnimator2.m5061f(1, penBtn, penIcon, true);
        } else {
            penBtn.setBackgroundResource(R.drawable.ai_drawing_toolbar_black_pen_button_bg);
            i12 = 1;
            penColorHelpAnimator2.m5061f(2, penBtn, penIcon, true);
        }
        aiDrawingSettingsProvider.f9482c.edit().putInt("PREF_KEY_PEN_COLOR_HELP_SHOWN_COUNT", aiDrawingSettingsProvider.f9482c.getInt("PREF_KEY_PEN_COLOR_HELP_SHOWN_COUNT", 0) + i12).apply();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0082  */
    /* JADX WARN: Code duplicated, block: B:19:0x008c  */
    /* JADX WARN: Code duplicated, block: B:21:0x009f  */
    /* JADX WARN: Code duplicated, block: B:23:0x00af  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b5  */
    /* JADX INFO: renamed from: b */
    public final void m5100b() {
        Object value;
        this.f9759c.m4853d("restoreView", new Object[0]);
        FlowFactory.f8474a.getClass();
        StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
        StateFlow stateFlow = stateFlowDelegate.f8632Q;
        StateFlow stateFlow2 = stateFlowDelegate.f8632Q;
        if (stateFlow.f8602m.f21943a.getValue() != null && stateFlow2.f8603n.f21943a.getValue() != null) {
            FlowFactory.f8476c.f8552d.m4809a(FlowEvent.LoadUndoRedoHistory.f8499a, "");
        }
        SharedFlowDelegate sharedFlowDelegate = FlowFactory.f8476c;
        SharedFlowDelegate.Emitter emitter = sharedFlowDelegate.f8552d;
        SharedFlowDelegate.Emitter emitter2 = sharedFlowDelegate.f8552d;
        emitter.m4809a(FlowEvent.UpdateRootView.f8543a, "");
        ModeStateManager.f8683a.getClass();
        if (ModeStateManager.m4866f() || ModeStateManager.m4864d()) {
            emitter2.m4809a(FlowEvent.UpdateResultPage.f8542a, "");
            emitter2.m4809a(FlowEvent.ReleasePenMode.f8504a, "");
        } else {
            if (stateFlow2.f8602m.f21943a.getValue() != null) {
                Object value2 = stateFlow2.f8602m.f21943a.getValue();
                AbstractC6405j.m14275c(value2);
                if (!((ArrayDeque) value2).isEmpty()) {
                    emitter2.m4809a(FlowEvent.ShowToolbarAllButtons.f8530a, "");
                } else if (stateFlow2.f8603n.f21943a.getValue() != null) {
                    value = stateFlow2.f8603n.f21943a.getValue();
                    AbstractC6405j.m14275c(value);
                    if (((ArrayDeque) value).isEmpty()) {
                        emitter2.m4809a(FlowEvent.ShowToolbarAllButtons.f8530a, "");
                    } else if (((Boolean) stateFlow2.f8606q.f21943a.getValue()).booleanValue()) {
                        emitter2.m4809a(FlowEvent.ShowToolbarAllButtons.f8530a, "");
                    } else {
                        emitter2.m4809a(FlowEvent.ShowToolbarPenButtons.f8531a, "");
                    }
                } else if (((Boolean) stateFlow2.f8606q.f21943a.getValue()).booleanValue()) {
                    emitter2.m4809a(FlowEvent.ShowToolbarPenButtons.f8531a, "");
                } else {
                    emitter2.m4809a(FlowEvent.ShowToolbarAllButtons.f8530a, "");
                }
            } else if (stateFlow2.f8603n.f21943a.getValue() != null) {
                value = stateFlow2.f8603n.f21943a.getValue();
                AbstractC6405j.m14275c(value);
                if (((ArrayDeque) value).isEmpty()) {
                    emitter2.m4809a(FlowEvent.ShowToolbarAllButtons.f8530a, "");
                } else if (((Boolean) stateFlow2.f8606q.f21943a.getValue()).booleanValue()) {
                    emitter2.m4809a(FlowEvent.ShowToolbarPenButtons.f8531a, "");
                } else {
                    emitter2.m4809a(FlowEvent.ShowToolbarAllButtons.f8530a, "");
                }
            } else if (((Boolean) stateFlow2.f8606q.f21943a.getValue()).booleanValue()) {
                emitter2.m4809a(FlowEvent.ShowToolbarPenButtons.f8531a, "");
            } else {
                emitter2.m4809a(FlowEvent.ShowToolbarAllButtons.f8530a, "");
            }
            emitter2.m4809a(FlowEvent.UpdateFooterViewVisibility.f8540a, "");
            if (!new AiDrawingSettingsProvider(this.f9757a).f9482c.getBoolean("PREF_KEY_NEED_FTU", true)) {
                emitter2.m4809a(FlowEvent.UpdateGuideTextVisibility.f8541a, "");
            }
        }
        emitter2.m4809a(FlowEvent.HidePopupMenu.f8493a, "");
    }

    /* JADX INFO: renamed from: c */
    public final void m5101c() {
        DisplayUtils.f8715a.getClass();
        DrawingActivity drawingActivity = this.f9757a;
        Window window = drawingActivity.getWindow();
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        window.setFlags(512, 512);
        window.setDecorFitsSystemWindows(false);
        m5102d();
        FlowFactory.f8474a.getClass();
        boolean zBooleanValue = ((Boolean) FlowFactory.f8475b.f8632Q.f8584E.f21943a.getValue()).booleanValue();
        View decorView = drawingActivity.getWindow().getDecorView();
        AbstractC6405j.m14277e(decorView, "getDecorView(...)");
        if (!DisplayUtils.m4896h()) {
            if (zBooleanValue) {
                decorView.setSystemUiVisibility(0);
                return;
            } else {
                decorView.setSystemUiVisibility(8208);
                return;
            }
        }
        DeviceUtils.f8709a.getClass();
        if (DeviceUtils.m4886e(drawingActivity)) {
            decorView.setSystemUiVisibility(0);
        } else {
            decorView.setSystemUiVisibility(8208);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final void m5102d() {
        int iM14160d;
        DrawingActivity drawingActivity = this.f9757a;
        Display display = drawingActivity.getDisplay();
        Context applicationContext = drawingActivity.getApplicationContext();
        int[] iArr = new int[2];
        RootLayout rootLayout = this.f9758b.f8760l2;
        rootLayout.getBinding().f8888i2.getLocationOnScreen(iArr);
        boolean z9 = false;
        char c11 = ((display == null || display.getRotation() != 1) && (display == null || display.getRotation() != 3)) ? (char) 0 : (char) 1;
        int i11 = c11 ^ 1;
        DeviceUtils.f8709a.getClass();
        if (DeviceUtils.m4883b()) {
            BarHeightFactory barHeightFactory = BarHeightFactory.f8695a;
            AbstractC6405j.m14275c(applicationContext);
            BarHeightParams barHeightParamsM4868a = BarHeightFactory.m4868a(barHeightFactory, applicationContext, false, false, null, 30);
            iM14160d = AbstractC6317a.m14160d(barHeightParamsM4868a.f8696a, R.dimen.ai_drawing_handler_top_padding, barHeightParamsM4868a.m4871c());
        } else {
            iM14160d = 0;
        }
        boolean z11 = iArr[i11] <= iM14160d;
        FlowFactory.f8474a.getClass();
        StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
        if (z11 != ((Boolean) stateFlowDelegate.f8632Q.f8586G.f21943a.getValue()).booleanValue()) {
            StateFlowDelegate stateFlowDelegate2 = StateFlowDelegate.this;
            stateFlowDelegate2.f8633a.m4853d(AbstractC0073a.m164p("emit emitIsTopOrLeftMode = ", z11), new Object[0]);
            stateFlowDelegate2.f8626K.mo4803e(Boolean.valueOf(z11));
        }
        if ((z11 || c11 != 0) && !DeviceUtils.m4883b()) {
            z9 = true;
        }
        LinearLayout linearLayout = rootLayout.getBinding().f8891l2;
        BarHeightFactory barHeightFactory2 = BarHeightFactory.f8695a;
        AbstractC6405j.m14275c(applicationContext);
        boolean z12 = c11;
        linearLayout.setPadding(BarHeightFactory.m4868a(barHeightFactory2, applicationContext, false, z12, display != null ? Integer.valueOf(display.getRotation()) : null, 2).mo4872d(), BarHeightFactory.m4868a(barHeightFactory2, applicationContext, z9, false, null, 28).mo4877i(), BarHeightFactory.m4868a(barHeightFactory2, applicationContext, false, z12, display != null ? Integer.valueOf(display.getRotation()) : null, 10).mo4875g(), BarHeightFactory.m4868a(barHeightFactory2, applicationContext, false, z12, display != null ? Integer.valueOf(display.getRotation()) : null, 10).mo4873e());
    }

    /* JADX INFO: renamed from: e */
    public final void m5103e() {
        SeekBarDelegate seekBarDelegate = this.f9763g;
        DrawingActivity drawingActivity = seekBarDelegate.f9774a;
        SeekBarDelegate$handler$1 seekBarDelegate$handler$1 = seekBarDelegate.f9781h;
        PopupWindow popupWindow = seekBarDelegate.f9778e;
        if (popupWindow == null || !popupWindow.isShowing()) {
            seekBarDelegate$handler$1.removeMessages(1);
            drawingActivity.setTheme(R.style.AiDrawingThemeBase);
            AiDrawingTransparencyPopupLayoutBinding aiDrawingTransparencyPopupLayoutBinding = null;
            AiDrawingTransparencyPopupLayoutBinding aiDrawingTransparencyPopupLayoutBinding2 = (AiDrawingTransparencyPopupLayoutBinding) AbstractC5631e.m13150c(LayoutInflater.from(drawingActivity), R.layout.ai_drawing_transparency_popup_layout, null, false);
            if (aiDrawingTransparencyPopupLayoutBinding2 != null) {
                SeslSeekBar seslSeekBar = aiDrawingTransparencyPopupLayoutBinding2.f8874i2;
                FlowFactory.f8474a.getClass();
                seslSeekBar.setProgress(((Number) FlowFactory.f8475b.f8632Q.f8581B.f21943a.getValue()).intValue());
                seslSeekBar.setOnSeekBarChangeListener(seekBarDelegate.f9782i);
                PopupWindow popupWindow2 = new PopupWindow(aiDrawingTransparencyPopupLayoutBinding2.f25716e, -2, -2);
                popupWindow2.setOutsideTouchable(true);
                popupWindow2.setFocusable(true);
                popupWindow2.setTouchable(true);
                seekBarDelegate.f9778e = popupWindow2;
                aiDrawingTransparencyPopupLayoutBinding = aiDrawingTransparencyPopupLayoutBinding2;
            }
            seekBarDelegate.f9779f = aiDrawingTransparencyPopupLayoutBinding;
            SeekBarParams seekBarParams = seekBarDelegate.f9780g;
            PopupWindow popupWindow3 = seekBarDelegate.f9778e;
            if (popupWindow3 != null) {
                ViewGroup viewGroup = seekBarParams.f9793b;
                DrawingActivity drawingActivity2 = seekBarParams.f9792a;
                int width = (viewGroup.getWidth() - ((drawingActivity2.getResources().getDimensionPixelSize(R.dimen.transparency_seek_bar_layout_margin) * 2) + drawingActivity2.getResources().getDimensionPixelSize(R.dimen.transparency_seek_bar_layout_width))) / 2;
                RtlUtils.f8739a.getClass();
                if (RtlUtils.m4900a(drawingActivity2)) {
                    width -= viewGroup.getWidth();
                }
                popupWindow3.showAsDropDown(viewGroup, width, drawingActivity2.getResources().getDimensionPixelSize(R.dimen.transparency_seek_bar_layout_offset_y) * (-1));
            }
            AiDrawingTransparencyPopupLayoutBinding aiDrawingTransparencyPopupLayoutBinding3 = seekBarDelegate.f9779f;
            if (aiDrawingTransparencyPopupLayoutBinding3 != null) {
                FrameLayout blurSeekBarWrapper = aiDrawingTransparencyPopupLayoutBinding3.f8875j2;
                AbstractC6405j.m14277e(blurSeekBarWrapper, "blurSeekBarWrapper");
                final SeekBarAnimator seekBarAnimator = new SeekBarAnimator(blurSeekBarWrapper);
                seekBarDelegate.f9776c = seekBarAnimator;
                Property SCALE_X = View.SCALE_X;
                AbstractC6405j.m14277e(SCALE_X, "SCALE_X");
                long j11 = seekBarAnimator.f9646e;
                View view = seekBarAnimator.f9645d;
                PathInterpolator pathInterpolator = seekBarAnimator.f9649h;
                ObjectAnimator objectAnimatorM5054e = AiDrawingAnimator.m5054e(view, SCALE_X, 0.0f, 1.0f, pathInterpolator, j11);
                Property SCALE_Y = View.SCALE_Y;
                AbstractC6405j.m14277e(SCALE_Y, "SCALE_Y");
                ObjectAnimator objectAnimatorM5054e2 = AiDrawingAnimator.m5054e(seekBarAnimator.f9645d, SCALE_Y, 0.0f, 1.0f, pathInterpolator, seekBarAnimator.f9646e);
                ObjectAnimator objectAnimatorM5051b = AiDrawingAnimator.m5051b(seekBarAnimator, seekBarAnimator.f9645d, 0.0f, 1.0f, 0, pathInterpolator, seekBarAnimator.f9646e);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorM5054e, objectAnimatorM5054e2, objectAnimatorM5051b);
                animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.SeekBarAnimator$startSeekBarAppearAnimation$lambda$0$$inlined$doOnStart$1
                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        SeekBarAnimator seekBarAnimator2 = seekBarAnimator;
                        seekBarAnimator2.f9645d.setAlpha(0.0f);
                        seekBarAnimator2.f9645d.setVisibility(0);
                    }
                });
                animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.SeekBarAnimator$startSeekBarAppearAnimation$lambda$0$$inlined$doOnEnd$1
                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        seekBarAnimator.f9645d.setAlpha(1.0f);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                    }
                });
                animatorSet.start();
            }
            seekBarDelegate$handler$1.sendEmptyMessageDelayed(1, 3000L);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m5104f() {
        FrameLayout frameLayout = this.f9758b.f8759k2;
        FlowFactory.f8474a.getClass();
        if (((Boolean) FlowFactory.f8475b.f8632Q.f8584E.f21943a.getValue()).booleanValue()) {
            frameLayout.setVisibility(0);
        } else {
            frameLayout.setVisibility(8);
        }
        this.f9766j.f9693e.m5066h();
    }

    /* JADX INFO: renamed from: g */
    public final void m5105g() {
        DisplayUtils.f8715a.getClass();
        if (DisplayUtils.m4896h()) {
            return;
        }
        BlurViewUtil blurViewUtil = new BlurViewUtil();
        ConstraintLayout mainLayoutBg = this.f9758b.f8758j2;
        AbstractC6405j.m14277e(mainLayoutBg, "mainLayoutBg");
        FlowFactory.f8474a.getClass();
        BlurViewUtil.m5167b(blurViewUtil, this.f9757a, mainLayoutBg, 250 - ((Number) FlowFactory.f8475b.f8632Q.f8581B.f21943a.getValue()).intValue(), 0, 0, 56);
    }

    /* JADX INFO: renamed from: h */
    public final void m5106h() {
        ActivityDrawingBinding activityDrawingBinding = this.f9758b;
        FrameLayout frameLayout = activityDrawingBinding.f8759k2;
        ConstraintLayout mainLayoutBg = activityDrawingBinding.f8758j2;
        DisplayUtils.f8715a.getClass();
        boolean zM4896h = DisplayUtils.m4896h();
        BodyLayoutController bodyLayoutController = this.f9766j;
        if (!zM4896h) {
            mainLayoutBg.setBackground(null);
            frameLayout.setVisibility(0);
            bodyLayoutController.getClass();
            AiDrawingBodyLayoutBinding aiDrawingBodyLayoutBinding = bodyLayoutController.f9690b;
            ModeStateManager.f8683a.getClass();
            if (ModeStateManager.m4863c()) {
                aiDrawingBodyLayoutBinding.f8783x2.setBackground(null);
            }
            SpenDrawingView spenDrawingView = aiDrawingBodyLayoutBinding.f8783x2;
            Resources resources = bodyLayoutController.f9689a.getResources();
            ThreadLocal threadLocal = AbstractC6559k.f28705a;
            spenDrawingView.setBackground(resources.getDrawable(R.drawable.spen_drawing_view_rounded_bg, null));
            m5105g();
            return;
        }
        new BlurViewUtil();
        AbstractC6405j.m14277e(mainLayoutBg, "mainLayoutBg");
        BlurViewUtil.m5166a(mainLayoutBg);
        bodyLayoutController.getClass();
        AiDrawingBodyLayoutBinding aiDrawingBodyLayoutBinding2 = bodyLayoutController.f9690b;
        ModeStateManager.f8683a.getClass();
        if (ModeStateManager.m4863c()) {
            aiDrawingBodyLayoutBinding2.f8783x2.setBackground(null);
        }
        SpenDrawingView spenDrawingView2 = aiDrawingBodyLayoutBinding2.f8783x2;
        Resources resources2 = bodyLayoutController.f9689a.getResources();
        ThreadLocal threadLocal2 = AbstractC6559k.f28705a;
        spenDrawingView2.setBackground(resources2.getDrawable(R.drawable.spen_drawing_view_rounded_bg_split, null));
        mainLayoutBg.setBackgroundColor(this.f9757a.getColor(R.color.ai_drawing_window_background_color_split));
        frameLayout.setVisibility(8);
    }
}
