package com.samsung.android.aidrawing.databinding;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.util.SparseIntArray;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.base.p054sa.AiDrawingSamsungAnalyticsUtils;
import com.samsung.android.aidrawing.base.p054sa.Event;
import com.samsung.android.aidrawing.base.p054sa.SaEvent;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate;
import com.samsung.android.aidrawing.common.flow.state.StateFlowDelegate;
import com.samsung.android.aidrawing.common.rune.AiDrawingRune;
import com.samsung.android.aidrawing.common.state.ModeStateManager;
import com.samsung.android.aidrawing.generated.callback.OnClickListener;
import com.samsung.android.aidrawing.generated.callback.OnLongClickListener;
import com.samsung.android.aidrawing.saccount.SAccountTokenManager;
import com.samsung.android.aidrawing.settings.utils.SettingUtils;
import com.samsung.android.aidrawing.view.AnimatedHelpTextView;
import com.samsung.android.aidrawing.view.anim.AiDrawingAnimator;
import com.samsung.android.aidrawing.view.anim.StyleSpinnerAnimator;
import com.samsung.android.aidrawing.view.body.BodyLayout;
import com.samsung.android.aidrawing.view.body.viewmodel.BodyLayoutViewModel;
import com.samsung.android.aidrawing.view.boundingbox.BoundingBoxView;
import com.samsung.android.aidrawing.view.generate.GenerateFlowDelegate;
import com.samsung.android.aidrawing.view.spen.SpenDrawingView;
import com.samsung.android.aidrawing.view.viewmodel.StylePopupViewModel;
import com.samsung.android.app.smartcapture.R;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import p013ah.DialogInterfaceOnClickListenerC0256a;
import p120ef.C4262c;
import p210i4.AbstractC5638l;
import p210i4.C5632f;

/* JADX INFO: loaded from: classes.dex */
public class AiDrawingBodyLayoutBindingImpl extends AiDrawingBodyLayoutBinding implements OnClickListener.Listener, OnLongClickListener.Listener {

    /* JADX INFO: renamed from: i3 */
    public static final SparseIntArray f8786i3;

    /* JADX INFO: renamed from: F2 */
    public final TextView f8787F2;

    /* JADX INFO: renamed from: G2 */
    public final TextView f8788G2;

    /* JADX INFO: renamed from: H2 */
    public final TextView f8789H2;

    /* JADX INFO: renamed from: I2 */
    public final TextView f8790I2;

    /* JADX INFO: renamed from: J2 */
    public final TextView f8791J2;

    /* JADX INFO: renamed from: K2 */
    public final TextView f8792K2;

    /* JADX INFO: renamed from: L2 */
    public final TextView f8793L2;

    /* JADX INFO: renamed from: M2 */
    public final TextView f8794M2;

    /* JADX INFO: renamed from: N2 */
    public final TextView f8795N2;

    /* JADX INFO: renamed from: O2 */
    public final TextView f8796O2;

    /* JADX INFO: renamed from: P2 */
    public final TextView f8797P2;

    /* JADX INFO: renamed from: Q2 */
    public final TextView f8798Q2;

    /* JADX INFO: renamed from: R2 */
    public final OnClickListener f8799R2;

    /* JADX INFO: renamed from: S2 */
    public final OnClickListener f8800S2;

    /* JADX INFO: renamed from: T2 */
    public final OnClickListener f8801T2;

    /* JADX INFO: renamed from: U2 */
    public final OnClickListener f8802U2;

    /* JADX INFO: renamed from: V2 */
    public final OnClickListener f8803V2;

    /* JADX INFO: renamed from: W2 */
    public final OnClickListener f8804W2;

    /* JADX INFO: renamed from: X2 */
    public final OnClickListener f8805X2;

    /* JADX INFO: renamed from: Y2 */
    public final OnLongClickListener f8806Y2;

    /* JADX INFO: renamed from: Z2 */
    public final OnClickListener f8807Z2;

    /* JADX INFO: renamed from: a3 */
    public final OnClickListener f8808a3;

    /* JADX INFO: renamed from: b3 */
    public final OnClickListener f8809b3;

    /* JADX INFO: renamed from: c3 */
    public final OnClickListener f8810c3;

    /* JADX INFO: renamed from: d3 */
    public final OnClickListener f8811d3;

    /* JADX INFO: renamed from: e3 */
    public final OnClickListener f8812e3;

    /* JADX INFO: renamed from: f3 */
    public final OnClickListener f8813f3;

    /* JADX INFO: renamed from: g3 */
    public final OnClickListener f8814g3;

    /* JADX INFO: renamed from: h3 */
    public long f8815h3;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f8786i3 = sparseIntArray;
        sparseIntArray.put(R.id.result_view_pager, 17);
        sparseIntArray.put(R.id.ai_drawing_content_layout, 18);
        sparseIntArray.put(R.id.spen_drawing_view_for_loading, 19);
        sparseIntArray.put(R.id.loading_wrapper, 20);
        sparseIntArray.put(R.id.ai_progress_icon, 21);
        sparseIntArray.put(R.id.loading_help_text, 22);
        sparseIntArray.put(R.id.mask_image, 23);
        sparseIntArray.put(R.id.spen_drawing_view_wrapper, 24);
        sparseIntArray.put(R.id.spen_drawing_view, 25);
        sparseIntArray.put(R.id.bounding_box, 26);
        sparseIntArray.put(R.id.sketch_guided_edit_guide_view, 27);
        sparseIntArray.put(R.id.generate_options_view, 28);
        sparseIntArray.put(R.id.result_view_pager_indicator, 29);
        sparseIntArray.put(R.id.footer_layout, 30);
        sparseIntArray.put(R.id.style_spinner_layout, 31);
        sparseIntArray.put(R.id.style_icon, 32);
        sparseIntArray.put(R.id.generate_view, 33);
        sparseIntArray.put(R.id.generate_four_star_icon, 34);
        sparseIntArray.put(R.id.generate_text, 35);
        sparseIntArray.put(R.id.sketch_to_image_guide_view, 36);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AiDrawingBodyLayoutBindingImpl(View view) {
        Object[] objArrM13162j = AbstractC5638l.m13162j(view, 37, null, f8786i3);
        FrameLayout frameLayout = (FrameLayout) objArrM13162j[18];
        BodyLayout bodyLayout = (BodyLayout) objArrM13162j[0];
        BoundingBoxView boundingBoxView = (BoundingBoxView) objArrM13162j[26];
        LinearLayout linearLayout = (LinearLayout) objArrM13162j[30];
        LinearLayout linearLayout2 = (LinearLayout) objArrM13162j[16];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM13162j[1];
        TextView textView = (TextView) objArrM13162j[35];
        LinearLayout linearLayout3 = (LinearLayout) objArrM13162j[33];
        AnimatedHelpTextView animatedHelpTextView = (AnimatedHelpTextView) objArrM13162j[22];
        LinearLayout linearLayout4 = (LinearLayout) objArrM13162j[20];
        ImageView imageView = (ImageView) objArrM13162j[23];
        ViewPager2 viewPager2 = (ViewPager2) objArrM13162j[17];
        TabLayout tabLayout = (TabLayout) objArrM13162j[29];
        FrameLayout frameLayout2 = (FrameLayout) objArrM13162j[27];
        TextView textView2 = (TextView) objArrM13162j[36];
        SpenDrawingView spenDrawingView = (SpenDrawingView) objArrM13162j[25];
        LinearLayout linearLayout5 = (LinearLayout) objArrM13162j[19];
        FrameLayout frameLayout3 = (FrameLayout) objArrM13162j[24];
        super(null, view, frameLayout, bodyLayout, boundingBoxView, linearLayout, linearLayout2, constraintLayout, textView, linearLayout3, animatedHelpTextView, linearLayout4, imageView, viewPager2, tabLayout, frameLayout2, textView2, spenDrawingView, linearLayout5, frameLayout3, (LinearLayout) objArrM13162j[14], (LinearLayout) objArrM13162j[31], (TextView) objArrM13162j[15]);
        this.f8815h3 = -1L;
        this.f8769j2.setTag(null);
        this.f8772m2.setTag(null);
        this.f8773n2.setTag(null);
        TextView textView3 = (TextView) objArrM13162j[10];
        this.f8787F2 = textView3;
        textView3.setTag(null);
        TextView textView4 = (TextView) objArrM13162j[11];
        this.f8788G2 = textView4;
        textView4.setTag(null);
        TextView textView5 = (TextView) objArrM13162j[12];
        this.f8789H2 = textView5;
        textView5.setTag(null);
        TextView textView6 = (TextView) objArrM13162j[13];
        this.f8790I2 = textView6;
        textView6.setTag(null);
        TextView textView7 = (TextView) objArrM13162j[2];
        this.f8791J2 = textView7;
        textView7.setTag(null);
        TextView textView8 = (TextView) objArrM13162j[3];
        this.f8792K2 = textView8;
        textView8.setTag(null);
        TextView textView9 = (TextView) objArrM13162j[4];
        this.f8793L2 = textView9;
        textView9.setTag(null);
        TextView textView10 = (TextView) objArrM13162j[5];
        this.f8794M2 = textView10;
        textView10.setTag(null);
        TextView textView11 = (TextView) objArrM13162j[6];
        this.f8795N2 = textView11;
        textView11.setTag(null);
        TextView textView12 = (TextView) objArrM13162j[7];
        this.f8796O2 = textView12;
        textView12.setTag(null);
        TextView textView13 = (TextView) objArrM13162j[8];
        this.f8797P2 = textView13;
        textView13.setTag(null);
        TextView textView14 = (TextView) objArrM13162j[9];
        this.f8798Q2 = textView14;
        textView14.setTag(null);
        this.f8763A2.setTag(null);
        this.f8765C2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f8799R2 = new OnClickListener(this, 15);
        this.f8800S2 = new OnClickListener(this, 13);
        this.f8801T2 = new OnClickListener(this, 11);
        this.f8802U2 = new OnClickListener(this, 8);
        this.f8803V2 = new OnClickListener(this, 6);
        this.f8804W2 = new OnClickListener(this, 4);
        this.f8805X2 = new OnClickListener(this, 2);
        this.f8806Y2 = new OnLongClickListener(this, 16);
        this.f8807Z2 = new OnClickListener(this, 14);
        this.f8808a3 = new OnClickListener(this, 12);
        this.f8809b3 = new OnClickListener(this, 10);
        this.f8810c3 = new OnClickListener(this, 9);
        this.f8811d3 = new OnClickListener(this, 7);
        this.f8812e3 = new OnClickListener(this, 5);
        this.f8813f3 = new OnClickListener(this, 3);
        this.f8814g3 = new OnClickListener(this, 1);
        mo4924h();
    }

    @Override // com.samsung.android.aidrawing.generated.callback.OnClickListener.Listener
    /* JADX INFO: renamed from: a */
    public final void mo4927a(View view, int i11) {
        SharedPreferences sharedPreferences;
        switch (i11) {
            case 1:
                if (this.f8766D2 != null) {
                    FlowFactory.f8474a.getClass();
                    FlowFactory.f8476c.f8552d.m4809a(FlowEvent.HideGenerateOptionsView.f8491a, "");
                }
                break;
            case 2:
                if (this.f8766D2 != null) {
                    FlowFactory.f8474a.getClass();
                    FlowFactory.f8476c.f8552d.m4809a(FlowEvent.SaveMaskBitmap.f8507a, "");
                }
                break;
            case 3:
                if (this.f8766D2 != null) {
                    FlowFactory.f8474a.getClass();
                    FlowFactory.f8476c.f8552d.m4809a(FlowEvent.SaveTargetBitmap.f8510a, "");
                }
                break;
            case 4:
                if (this.f8766D2 != null) {
                    FlowFactory.f8474a.getClass();
                    SharedFlowDelegate.Emitter emitter = FlowFactory.f8476c.f8552d;
                    emitter.m4809a(FlowEvent.HideGenerateOptionsView.f8491a, "");
                    emitter.m4809a(FlowEvent.EndStroke.f8485a, "");
                    emitter.m4809a(FlowEvent.RecognizeStrokes.f8502a, "");
                    emitter.m4809a(FlowEvent.SaveUndoRedoHistory.f8511a, "");
                    emitter.m4809a(FlowEvent.GenerateImage.f8489a, "");
                    emitter.m4809a(FlowEvent.ClearStrokes.f8480a, "");
                }
                break;
            case 5:
                if (this.f8766D2 != null) {
                    FlowFactory.f8474a.getClass();
                    SharedFlowDelegate.Emitter emitter2 = FlowFactory.f8476c.f8552d;
                    emitter2.m4809a(FlowEvent.HideGenerateOptionsView.f8491a, "");
                    emitter2.m4809a(FlowEvent.EndStroke.f8485a, "");
                    emitter2.m4809a(FlowEvent.RecognizeStrokes.f8502a, "");
                    emitter2.m4809a(FlowEvent.SaveUndoRedoHistory.f8511a, "");
                    emitter2.m4809a(FlowEvent.MakeMaskingView.f8501a, "");
                    emitter2.m4809a(FlowEvent.EditImage.f8484a, "");
                    emitter2.m4809a(FlowEvent.ClearStrokes.f8480a, "");
                }
                break;
            case 6:
                if (this.f8766D2 != null) {
                    FlowFactory.f8474a.getClass();
                    SharedFlowDelegate sharedFlowDelegate = FlowFactory.f8476c;
                    sharedFlowDelegate.f8552d.m4809a(FlowEvent.HideGenerateOptionsView.f8491a, "");
                    sharedFlowDelegate.f8552d.m4809a(FlowEvent.SketchToImage.f8533a, "");
                }
                break;
            case 7:
                if (this.f8766D2 != null) {
                    FlowFactory.f8474a.getClass();
                    SharedFlowDelegate.Emitter emitter3 = FlowFactory.f8476c.f8552d;
                    emitter3.m4809a(FlowEvent.HideGenerateOptionsView.f8491a, "");
                    emitter3.m4809a(FlowEvent.SketchToImageStyleBatchTest.f8534a, "");
                    emitter3.m4809a(FlowEvent.ClearStrokes.f8480a, "");
                }
                break;
            case 8:
                if (this.f8766D2 != null) {
                    FlowFactory.f8474a.getClass();
                    SharedFlowDelegate.Emitter emitter4 = FlowFactory.f8476c.f8552d;
                    emitter4.m4809a(FlowEvent.HideGenerateOptionsView.f8491a, "");
                    emitter4.m4809a(FlowEvent.SketchToImageWeightBatchTest.f8535a, "");
                    emitter4.m4809a(FlowEvent.ClearStrokes.f8480a, "");
                }
                break;
            case 9:
                if (this.f8766D2 != null) {
                    FlowFactory.f8474a.getClass();
                    FlowFactory.f8476c.f8552d.m4809a(FlowEvent.ScribbleAutoBatchTest.f8512a, "");
                }
                break;
            case 10:
                if (this.f8766D2 != null) {
                    FlowFactory.f8474a.getClass();
                    SharedFlowDelegate sharedFlowDelegate2 = FlowFactory.f8476c;
                    sharedFlowDelegate2.f8552d.m4809a(FlowEvent.HideGenerateOptionsView.f8491a, "");
                    FlowFactory.f8475b.f8631P.m4828i(true);
                    sharedFlowDelegate2.f8552d.m4809a(FlowEvent.SketchToImage.f8533a, "");
                }
                break;
            case 11:
                if (this.f8766D2 != null) {
                    FlowFactory.f8474a.getClass();
                    SharedFlowDelegate sharedFlowDelegate3 = FlowFactory.f8476c;
                    sharedFlowDelegate3.f8552d.m4809a(FlowEvent.HideGenerateOptionsView.f8491a, "");
                    sharedFlowDelegate3.f8552d.m4809a(FlowEvent.SketchGuidedEdit.f8532a, "");
                }
                break;
            case 12:
                if (this.f8766D2 != null) {
                    FlowFactory.f8474a.getClass();
                    SharedFlowDelegate sharedFlowDelegate4 = FlowFactory.f8476c;
                    sharedFlowDelegate4.f8552d.m4809a(FlowEvent.HideGenerateOptionsView.f8491a, "");
                    sharedFlowDelegate4.f8552d.m4809a(FlowEvent.Settings.f8521a, "");
                }
                break;
            case 13:
                if (this.f8766D2 != null) {
                    FlowFactory.f8474a.getClass();
                    StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
                    stateFlowDelegate.f8631P.m4815E(null);
                    SharedFlowDelegate.Emitter emitter5 = FlowFactory.f8476c.f8552d;
                    emitter5.m4809a(FlowEvent.HideGenerateOptionsView.f8491a, "");
                    stateFlowDelegate.f8631P.m4822c(0);
                    emitter5.m4809a(FlowEvent.ResetComponents.f8505a, "");
                    emitter5.m4809a(FlowEvent.UpdateFooterViewVisibility.f8540a, "");
                    emitter5.m4809a(FlowEvent.UpdateGuideTextVisibility.f8541a, "");
                    emitter5.m4809a(FlowEvent.ShowToolbarPenButtons.f8531a, "");
                    emitter5.m4809a(FlowEvent.ShowPrompt.f8526a, "");
                }
                break;
            case 14:
                if (this.f8766D2 != null) {
                    ModeStateManager.f8683a.getClass();
                    if (ModeStateManager.m4861a()) {
                        AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                        Event.f8423a.getClass();
                        SaEvent saEvent = Event.f8433k;
                        AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent.f8449a, saEvent.f8450b));
                    } else if (ModeStateManager.m4866f()) {
                        AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                        Event.f8423a.getClass();
                        SaEvent saEvent2 = Event.f8444v;
                        AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent2.f8449a, saEvent2.f8450b));
                    }
                    FlowFactory.f8474a.getClass();
                    FlowFactory.f8476c.f8552d.m4809a(FlowEvent.ShowStylePopup.f8529a, "");
                }
                break;
            case 15:
                BodyLayoutViewModel bodyLayoutViewModel = this.f8766D2;
                if (bodyLayoutViewModel != null) {
                    DrawingActivity drawingActivity = bodyLayoutViewModel.f9705b;
                    SAccountTokenManager.f9392a.getClass();
                    if (!SAccountTokenManager.m5005i()) {
                        SettingUtils.f9484a.getClass();
                        if (Settings.System.getInt(drawingActivity != null ? drawingActivity.getContentResolver() : null, "prevent_online_processing", 0) != 1) {
                            ModeStateManager.f8683a.getClass();
                            if (ModeStateManager.m4865e()) {
                                new GenerateFlowDelegate(drawingActivity).m5088a();
                            } else if (ModeStateManager.m4863c()) {
                                new GenerateFlowDelegate(drawingActivity).f9737b.m4853d("emitShowBoundingBox()", new Object[0]);
                                FlowFactory.f8474a.getClass();
                                FlowFactory.f8476c.f8552d.m4809a(FlowEvent.SendMessageWhenGenerate.f8518a, "");
                            }
                        } else {
                            FlowFactory.f8474a.getClass();
                            FlowFactory.f8476c.f8552d.m4809a(FlowEvent.ShowOnDeviceOffDialog.f8524a, "");
                        }
                    } else {
                        Context context = SAccountTokenManager.f9401j;
                        int i12 = (context == null || (sharedPreferences = context.getSharedPreferences("ai_drawing", 0)) == null) ? -1 : sharedPreferences.getInt("sa_child_cc_legal_age", 14);
                        String quantityString = drawingActivity.getResources().getQuantityString(R.plurals.ai_drawing_child_account_notice, i12, Integer.valueOf(i12));
                        AbstractC6405j.m14277e(quantityString, "getQuantityString(...)");
                        AlertDialog alertDialogCreate = new AlertDialog.Builder(new ContextThemeWrapper(drawingActivity, R.style.AiDrawingThemeBase)).setMessage(String.format(quantityString, Arrays.copyOf(new Object[]{Integer.valueOf(i12)}, 1))).setPositiveButton(drawingActivity.getString(R.string.ok), new DialogInterfaceOnClickListenerC0256a(7)).create();
                        if (alertDialogCreate != null) {
                            Window window = alertDialogCreate.getWindow();
                            if (window != null) {
                                window.setType(2012);
                            }
                            alertDialogCreate.show();
                        }
                    }
                }
                break;
        }
    }

    @Override // com.samsung.android.aidrawing.generated.callback.OnLongClickListener.Listener
    /* JADX INFO: renamed from: b */
    public final boolean mo4928b() {
        if (this.f8766D2 == null) {
            return false;
        }
        FlowFactory.f8474a.getClass();
        if (!((Boolean) FlowFactory.f8475b.f8632Q.f8587H.f21943a.getValue()).booleanValue()) {
            return false;
        }
        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.SetGenerateOptionsVisibility.f8520a, "");
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: d */
    public final void mo4922d() {
        long j11;
        int i11;
        boolean z9;
        synchronized (this) {
            j11 = this.f8815h3;
            this.f8815h3 = 0L;
        }
        StylePopupViewModel stylePopupViewModel = this.f8767E2;
        long j12 = 11 & j11;
        if (j12 == 0) {
            i11 = 0;
        } else {
            C5632f c5632f = stylePopupViewModel != null ? stylePopupViewModel.f9870b : null;
            m13168p(c5632f);
            if (c5632f != null) {
                i11 = c5632f.f25692b;
            } else {
                i11 = 0;
            }
        }
        if ((j11 & 8) != 0) {
            this.f8772m2.setOnClickListener(this.f8799R2);
            this.f8772m2.setOnLongClickListener(this.f8806Y2);
            this.f8773n2.setOnClickListener(this.f8814g3);
            this.f8787F2.setOnClickListener(this.f8809b3);
            this.f8788G2.setOnClickListener(this.f8801T2);
            this.f8789H2.setOnClickListener(this.f8808a3);
            this.f8790I2.setOnClickListener(this.f8800S2);
            this.f8791J2.setOnClickListener(this.f8805X2);
            this.f8792K2.setOnClickListener(this.f8813f3);
            this.f8793L2.setOnClickListener(this.f8804W2);
            this.f8794M2.setOnClickListener(this.f8812e3);
            this.f8795N2.setOnClickListener(this.f8803V2);
            this.f8796O2.setOnClickListener(this.f8811d3);
            this.f8797P2.setOnClickListener(this.f8802U2);
            this.f8798Q2.setOnClickListener(this.f8810c3);
            this.f8763A2.setOnClickListener(this.f8807Z2);
        }
        if (j12 != 0) {
            TextView spinnerTextView = this.f8765C2;
            StylePopupViewModel.f9866d.getClass();
            AbstractC6405j.m14278f(spinnerTextView, "spinnerTextView");
            StylePopupViewModel.f9867e.m4853d("spinnerStyleText updated", new Object[0]);
            CharSequence text = spinnerTextView.getText();
            AbstractC6405j.m14277e(text, "getText(...)");
            if (text.length() == 0) {
                StylePopupViewModel.f9868f = 0;
                z9 = true;
            } else {
                z9 = false;
            }
            AiDrawingRune.f8676a.getClass();
            String[] stringArray = AiDrawingRune.f8678c ? spinnerTextView.getContext().getResources().getStringArray(R.array.default_style_string_array_cn) : spinnerTextView.getContext().getResources().getStringArray(R.array.default_style_string_array);
            AbstractC6405j.m14275c(stringArray);
            spinnerTextView.setText(stringArray[i11]);
            spinnerTextView.measure(0, 0);
            int measuredWidth = spinnerTextView.getMeasuredWidth();
            if (!z9) {
                ViewParent parent = spinnerTextView.getParent().getParent();
                AbstractC6405j.m14276d(parent, "null cannot be cast to non-null type android.widget.LinearLayout");
                LinearLayout linearLayout = (LinearLayout) parent;
                StyleSpinnerAnimator styleSpinnerAnimator = new StyleSpinnerAnimator();
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(linearLayout.getWidth(), linearLayout.getWidth() + (measuredWidth - StylePopupViewModel.f9868f));
                valueAnimatorOfInt.setInterpolator(styleSpinnerAnimator.f9658f);
                valueAnimatorOfInt.setDuration(styleSpinnerAnimator.f9656d);
                valueAnimatorOfInt.addUpdateListener(new C4262c(linearLayout, 0));
                ObjectAnimator objectAnimatorM5051b = AiDrawingAnimator.m5051b(styleSpinnerAnimator, spinnerTextView, 0.0f, 1.0f, 0, styleSpinnerAnimator.f9562b, styleSpinnerAnimator.f9657e);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(valueAnimatorOfInt, objectAnimatorM5051b);
                animatorSet.start();
            }
            StylePopupViewModel.f9868f = measuredWidth;
        }
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: g */
    public final boolean mo4923g() {
        synchronized (this) {
            try {
                return this.f8815h3 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: h */
    public final void mo4924h() {
        synchronized (this) {
            this.f8815h3 = 8L;
        }
        m13166n();
    }

    @Override // p210i4.AbstractC5638l
    /* JADX INFO: renamed from: k */
    public final boolean mo4925k(int i11, Object obj) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f8815h3 |= 1;
        }
        return true;
    }

    @Override // com.samsung.android.aidrawing.databinding.AiDrawingBodyLayoutBinding
    /* JADX INFO: renamed from: q */
    public final void mo4926q(BodyLayoutViewModel bodyLayoutViewModel) throws Throwable {
        this.f8766D2 = bodyLayoutViewModel;
        synchronized (this) {
            this.f8815h3 |= 4;
        }
        m13147c(2);
        m13166n();
    }
}
