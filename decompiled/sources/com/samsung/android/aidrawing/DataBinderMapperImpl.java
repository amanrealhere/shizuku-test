package com.samsung.android.aidrawing;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.SeslSeekBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.samsung.android.aidrawing.databinding.ActivityDrawingBindingImpl;
import com.samsung.android.aidrawing.databinding.AiDrawingBodyLayoutBinding;
import com.samsung.android.aidrawing.databinding.AiDrawingBodyLayoutBindingImpl;
import com.samsung.android.aidrawing.databinding.AiDrawingDebugCapsuleLayoutBinding;
import com.samsung.android.aidrawing.databinding.AiDrawingDebugCapsuleLayoutBindingImpl;
import com.samsung.android.aidrawing.databinding.AiDrawingFtuDialogBindingImpl;
import com.samsung.android.aidrawing.databinding.AiDrawingSettingsLayoutBindingImpl;
import com.samsung.android.aidrawing.databinding.AiDrawingToolbarLayoutBinding;
import com.samsung.android.aidrawing.databinding.AiDrawingToolbarLayoutBindingImpl;
import com.samsung.android.aidrawing.databinding.AiDrawingTransparencyPopupLayoutBindingImpl;
import com.samsung.android.aidrawing.databinding.EmptyWindowViewBinding;
import com.samsung.android.aidrawing.databinding.PromptDialogLayoutBindingImpl;
import com.samsung.android.aidrawing.databinding.ResultImageLayoutBindingImpl;
import com.samsung.android.aidrawing.databinding.RootLayoutBindingImpl;
import com.samsung.android.aidrawing.databinding.StylePopupLayoutBindingImpl;
import com.samsung.android.aidrawing.databinding.StyleSpinnerTextViewBindingImpl;
import com.samsung.android.aidrawing.debug.DebugCapsuleView;
import com.samsung.android.aidrawing.view.RootLayout;
import com.samsung.android.app.smartcapture.R;
import java.util.ArrayList;
import java.util.List;
import p004a3.AbstractC0073a;
import p210i4.AbstractC5629c;
import p210i4.AbstractC5638l;
import p210i4.InterfaceC5630d;
import p545x9.AbstractC11821o;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends AbstractC5629c {

    /* JADX INFO: renamed from: a */
    public static final SparseIntArray f8367a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(12);
        f8367a = sparseIntArray;
        sparseIntArray.put(R.layout.activity_drawing, 1);
        sparseIntArray.put(R.layout.ai_drawing_body_layout, 2);
        sparseIntArray.put(R.layout.ai_drawing_debug_capsule_layout, 3);
        sparseIntArray.put(R.layout.ai_drawing_ftu_dialog, 4);
        sparseIntArray.put(R.layout.ai_drawing_settings_layout, 5);
        sparseIntArray.put(R.layout.ai_drawing_toolbar_layout, 6);
        sparseIntArray.put(R.layout.ai_drawing_transparency_popup_layout, 7);
        sparseIntArray.put(R.layout.prompt_dialog_layout, 8);
        sparseIntArray.put(R.layout.result_image_layout, 9);
        sparseIntArray.put(R.layout.root_layout, 10);
        sparseIntArray.put(R.layout.style_popup_layout, 11);
        sparseIntArray.put(R.layout.style_spinner_text_view, 12);
    }

    @Override // p210i4.AbstractC5629c
    public final List collectDependencies() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.samsung.android.sdk.scs.p071ai.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // p210i4.AbstractC5629c
    public final AbstractC5638l getDataBinder(InterfaceC5630d interfaceC5630d, View view, int i11) {
        EmptyWindowViewBinding emptyWindowViewBinding;
        int i12 = f8367a.get(i11);
        if (i12 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            switch (i12) {
                case 1:
                    if (!"layout/activity_drawing_0".equals(tag)) {
                        throw new IllegalArgumentException(AbstractC0073a.m158j(tag, "The tag for activity_drawing is invalid. Received: "));
                    }
                    Object[] objArrM13162j = AbstractC5638l.m13162j(view, 6, null, ActivityDrawingBindingImpl.f8761o2);
                    Object obj = objArrM13162j[2];
                    if (obj != null) {
                        View view2 = (View) obj;
                        ImageView imageView = (ImageView) AbstractC11821o.m21127a(view2, R.id.source_image_view);
                        if (imageView == null) {
                            throw new NullPointerException("Missing required view with ID: ".concat(view2.getResources().getResourceName(R.id.source_image_view)));
                        }
                        emptyWindowViewBinding = new EmptyWindowViewBinding((FrameLayout) view2, imageView);
                    } else {
                        emptyWindowViewBinding = null;
                    }
                    ActivityDrawingBindingImpl activityDrawingBindingImpl = new ActivityDrawingBindingImpl(null, view, emptyWindowViewBinding, (ConstraintLayout) objArrM13162j[1], (FrameLayout) objArrM13162j[4], (RootLayout) objArrM13162j[5]);
                    activityDrawingBindingImpl.f8762n2 = -1L;
                    activityDrawingBindingImpl.f8758j2.setTag(null);
                    ((FrameLayout) objArrM13162j[0]).setTag(null);
                    view.setTag(R.id.dataBinding, activityDrawingBindingImpl);
                    activityDrawingBindingImpl.mo4924h();
                    return activityDrawingBindingImpl;
                case 2:
                    if ("layout/ai_drawing_body_layout_0".equals(tag)) {
                        return new AiDrawingBodyLayoutBindingImpl(view);
                    }
                    throw new IllegalArgumentException(AbstractC0073a.m158j(tag, "The tag for ai_drawing_body_layout is invalid. Received: "));
                case 3:
                    if (!"layout/ai_drawing_debug_capsule_layout_0".equals(tag)) {
                        throw new IllegalArgumentException(AbstractC0073a.m158j(tag, "The tag for ai_drawing_debug_capsule_layout is invalid. Received: "));
                    }
                    Object[] objArrM13162j2 = AbstractC5638l.m13162j(view, 4, null, AiDrawingDebugCapsuleLayoutBindingImpl.f8820n2);
                    AiDrawingDebugCapsuleLayoutBindingImpl aiDrawingDebugCapsuleLayoutBindingImpl = new AiDrawingDebugCapsuleLayoutBindingImpl(null, view, (TextView) objArrM13162j2[1], (EditText) objArrM13162j2[3], (EditText) objArrM13162j2[2], (DebugCapsuleView) objArrM13162j2[0]);
                    aiDrawingDebugCapsuleLayoutBindingImpl.f8821m2 = -1L;
                    aiDrawingDebugCapsuleLayoutBindingImpl.f8819l2.setTag(null);
                    view.setTag(R.id.dataBinding, aiDrawingDebugCapsuleLayoutBindingImpl);
                    aiDrawingDebugCapsuleLayoutBindingImpl.mo4924h();
                    return aiDrawingDebugCapsuleLayoutBindingImpl;
                case 4:
                    if (!"layout/ai_drawing_ftu_dialog_0".equals(tag)) {
                        throw new IllegalArgumentException(AbstractC0073a.m158j(tag, "The tag for ai_drawing_ftu_dialog is invalid. Received: "));
                    }
                    Object[] objArrM13162j3 = AbstractC5638l.m13162j(view, 4, null, AiDrawingFtuDialogBindingImpl.f8826n2);
                    AiDrawingFtuDialogBindingImpl aiDrawingFtuDialogBindingImpl = new AiDrawingFtuDialogBindingImpl(null, view, (TextView) objArrM13162j3[1], (TextView) objArrM13162j3[3], (ScrollView) objArrM13162j3[0], (TextView) objArrM13162j3[2]);
                    aiDrawingFtuDialogBindingImpl.f8827m2 = -1L;
                    aiDrawingFtuDialogBindingImpl.f8824k2.setTag(null);
                    view.setTag(R.id.dataBinding, aiDrawingFtuDialogBindingImpl);
                    aiDrawingFtuDialogBindingImpl.mo4924h();
                    return aiDrawingFtuDialogBindingImpl;
                case 5:
                    if (!"layout/ai_drawing_settings_layout_0".equals(tag)) {
                        throw new IllegalArgumentException(AbstractC0073a.m158j(tag, "The tag for ai_drawing_settings_layout is invalid. Received: "));
                    }
                    Object[] objArrM13162j4 = AbstractC5638l.m13162j(view, 11, null, AiDrawingSettingsLayoutBindingImpl.f8833o2);
                    AppCompatSpinner appCompatSpinner = (AppCompatSpinner) objArrM13162j4[8];
                    AppCompatSpinner appCompatSpinner2 = (AppCompatSpinner) objArrM13162j4[4];
                    AppCompatSpinner appCompatSpinner3 = (AppCompatSpinner) objArrM13162j4[2];
                    AppCompatSpinner appCompatSpinner4 = (AppCompatSpinner) objArrM13162j4[10];
                    AiDrawingSettingsLayoutBindingImpl aiDrawingSettingsLayoutBindingImpl = new AiDrawingSettingsLayoutBindingImpl(null, view, appCompatSpinner, appCompatSpinner2, appCompatSpinner3, appCompatSpinner4, (AppCompatSpinner) objArrM13162j4[6]);
                    aiDrawingSettingsLayoutBindingImpl.f8834n2 = -1L;
                    ((LinearLayout) objArrM13162j4[0]).setTag(null);
                    view.setTag(R.id.dataBinding, aiDrawingSettingsLayoutBindingImpl);
                    aiDrawingSettingsLayoutBindingImpl.mo4924h();
                    return aiDrawingSettingsLayoutBindingImpl;
                case 6:
                    if ("layout/ai_drawing_toolbar_layout_0".equals(tag)) {
                        return new AiDrawingToolbarLayoutBindingImpl(view);
                    }
                    throw new IllegalArgumentException(AbstractC0073a.m158j(tag, "The tag for ai_drawing_toolbar_layout is invalid. Received: "));
                case 7:
                    if (!"layout/ai_drawing_transparency_popup_layout_0".equals(tag)) {
                        throw new IllegalArgumentException(AbstractC0073a.m158j(tag, "The tag for ai_drawing_transparency_popup_layout is invalid. Received: "));
                    }
                    Object[] objArrM13162j5 = AbstractC5638l.m13162j(view, 3, null, AiDrawingTransparencyPopupLayoutBindingImpl.f8877m2);
                    AiDrawingTransparencyPopupLayoutBindingImpl aiDrawingTransparencyPopupLayoutBindingImpl = new AiDrawingTransparencyPopupLayoutBindingImpl(null, view, (SeslSeekBar) objArrM13162j5[2], (FrameLayout) objArrM13162j5[1], (FrameLayout) objArrM13162j5[0]);
                    aiDrawingTransparencyPopupLayoutBindingImpl.f8878l2 = -1L;
                    aiDrawingTransparencyPopupLayoutBindingImpl.f8876k2.setTag(null);
                    view.setTag(R.id.dataBinding, aiDrawingTransparencyPopupLayoutBindingImpl);
                    aiDrawingTransparencyPopupLayoutBindingImpl.mo4924h();
                    return aiDrawingTransparencyPopupLayoutBindingImpl;
                case 8:
                    if (!"layout/prompt_dialog_layout_0".equals(tag)) {
                        throw new IllegalArgumentException(AbstractC0073a.m158j(tag, "The tag for prompt_dialog_layout is invalid. Received: "));
                    }
                    Object[] objArrM13162j6 = AbstractC5638l.m13162j(view, 3, null, PromptDialogLayoutBindingImpl.f8881j2);
                    PromptDialogLayoutBindingImpl promptDialogLayoutBindingImpl = new PromptDialogLayoutBindingImpl(null, view, 0);
                    promptDialogLayoutBindingImpl.f8882i2 = -1L;
                    ((LinearLayout) objArrM13162j6[0]).setTag(null);
                    view.setTag(R.id.dataBinding, promptDialogLayoutBindingImpl);
                    promptDialogLayoutBindingImpl.mo4924h();
                    return promptDialogLayoutBindingImpl;
                case 9:
                    if (!"layout/result_image_layout_0".equals(tag)) {
                        throw new IllegalArgumentException(AbstractC0073a.m158j(tag, "The tag for result_image_layout is invalid. Received: "));
                    }
                    Object[] objArrM13162j7 = AbstractC5638l.m13162j(view, 2, null, ResultImageLayoutBindingImpl.f8885l2);
                    ResultImageLayoutBindingImpl resultImageLayoutBindingImpl = new ResultImageLayoutBindingImpl(null, view, (ImageView) objArrM13162j7[1]);
                    resultImageLayoutBindingImpl.f8886k2 = -1L;
                    ((FrameLayout) objArrM13162j7[0]).setTag(null);
                    view.setTag(R.id.dataBinding, resultImageLayoutBindingImpl);
                    resultImageLayoutBindingImpl.mo4924h();
                    return resultImageLayoutBindingImpl;
                case 10:
                    if (!"layout/root_layout_0".equals(tag)) {
                        throw new IllegalArgumentException(AbstractC0073a.m158j(tag, "The tag for root_layout is invalid. Received: "));
                    }
                    Object[] objArrM13162j8 = AbstractC5638l.m13162j(view, 5, RootLayoutBindingImpl.f8893p2, null);
                    RootLayoutBindingImpl rootLayoutBindingImpl = new RootLayoutBindingImpl(null, view, (ConstraintLayout) objArrM13162j8[0], (AiDrawingBodyLayoutBinding) objArrM13162j8[4], (AiDrawingDebugCapsuleLayoutBinding) objArrM13162j8[3], (LinearLayout) objArrM13162j8[1], (AiDrawingToolbarLayoutBinding) objArrM13162j8[2]);
                    rootLayoutBindingImpl.f8894o2 = -1L;
                    rootLayoutBindingImpl.f8888i2.setTag(null);
                    AiDrawingBodyLayoutBinding aiDrawingBodyLayoutBinding = rootLayoutBindingImpl.f8889j2;
                    if (aiDrawingBodyLayoutBinding != null) {
                        aiDrawingBodyLayoutBinding.f25710M = rootLayoutBindingImpl;
                    }
                    AiDrawingDebugCapsuleLayoutBinding aiDrawingDebugCapsuleLayoutBinding = rootLayoutBindingImpl.f8890k2;
                    if (aiDrawingDebugCapsuleLayoutBinding != null) {
                        aiDrawingDebugCapsuleLayoutBinding.f25710M = rootLayoutBindingImpl;
                    }
                    rootLayoutBindingImpl.f8891l2.setTag(null);
                    AiDrawingToolbarLayoutBinding aiDrawingToolbarLayoutBinding = rootLayoutBindingImpl.f8892m2;
                    if (aiDrawingToolbarLayoutBinding != null) {
                        aiDrawingToolbarLayoutBinding.f25710M = rootLayoutBindingImpl;
                    }
                    view.setTag(R.id.dataBinding, rootLayoutBindingImpl);
                    rootLayoutBindingImpl.mo4924h();
                    return rootLayoutBindingImpl;
                case 11:
                    if ("layout/style_popup_layout_0".equals(tag)) {
                        return new StylePopupLayoutBindingImpl(view);
                    }
                    throw new IllegalArgumentException(AbstractC0073a.m158j(tag, "The tag for style_popup_layout is invalid. Received: "));
                case 12:
                    if (!"layout/style_spinner_text_view_0".equals(tag)) {
                        throw new IllegalArgumentException(AbstractC0073a.m158j(tag, "The tag for style_spinner_text_view is invalid. Received: "));
                    }
                    Object[] objArrM13162j9 = AbstractC5638l.m13162j(view, 1, null, null);
                    StyleSpinnerTextViewBindingImpl styleSpinnerTextViewBindingImpl = new StyleSpinnerTextViewBindingImpl(null, view, 0);
                    styleSpinnerTextViewBindingImpl.f8909i2 = -1L;
                    ((TextView) objArrM13162j9[0]).setTag(null);
                    view.setTag(R.id.dataBinding, styleSpinnerTextViewBindingImpl);
                    styleSpinnerTextViewBindingImpl.mo4924h();
                    return styleSpinnerTextViewBindingImpl;
            }
        }
        return null;
    }

    @Override // p210i4.AbstractC5629c
    public final AbstractC5638l getDataBinder(InterfaceC5630d interfaceC5630d, View[] viewArr, int i11) {
        if (viewArr.length != 0 && f8367a.get(i11) > 0 && viewArr[0].getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }
}
