package com.samsung.android.app.smartcapture.aiassist.controller.capsule;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.widget.C0332s;
import ch.ViewOnLayoutChangeListenerC1703b;
import com.samsung.android.aicraft.support.IaConstants;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout.AbstractLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout.CapsuleLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout.ToolbarLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.controller.feedback.FeedbackController;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType;
import com.samsung.android.app.smartcapture.aiassist.p061vi.AiSelectAnimator;
import com.samsung.android.app.smartcapture.aiassist.util.CapsuleAnimator;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import com.samsung.android.app.smartcapture.aiassist.util.ToolbarAnimator;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.ExternalSearchButtonLayout;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.TextButtonLayout;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11227oc;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", "", "it"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController$showCapsuleLayoutInternal$1", m18691f = "CapsuleController.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class CapsuleController$showCapsuleLayoutInternal$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ CapsuleController f10803e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f10804f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CapsuleController$showCapsuleLayoutInternal$1(CapsuleController capsuleController, boolean z9, Continuation continuation) {
        super(2, continuation);
        this.f10803e = capsuleController;
        this.f10804f = z9;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new CapsuleController$showCapsuleLayoutInternal$1(this.f10803e, this.f10804f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CapsuleController$showCapsuleLayoutInternal$1 capsuleController$showCapsuleLayoutInternal$1 = (CapsuleController$showCapsuleLayoutInternal$1) create((Unit) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        capsuleController$showCapsuleLayoutInternal$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        CapsuleController capsuleController = this.f10803e;
        capsuleController.f10785p.mo6511c("Show capsule layout", new Object[0]);
        ActionLayoutManager actionLayoutManager = capsuleController.f10780k;
        ArrayList capsuleAdaptorList = capsuleController.f10790u;
        SelectedDataType currentSelectedDataType = capsuleController.f10787r;
        RectF boundaryRect = capsuleController.f10769A;
        WeakReference weakReference = actionLayoutManager.f10718d;
        ToolbarLayoutManager toolbarLayoutManager = actionLayoutManager.f10726l;
        AbstractC6405j.m14278f(capsuleAdaptorList, "capsuleAdaptorList");
        AbstractC6405j.m14278f(currentSelectedDataType, "currentSelectedDataType");
        AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
        AnimatorSet animatorSet = actionLayoutManager.f10725k;
        if (animatorSet != null) {
            animatorSet.end();
        }
        CapsuleLayoutManager capsuleLayoutManager = actionLayoutManager.f10727m;
        FrameLayout frameLayout = capsuleLayoutManager.f11067c;
        frameLayout.setVisibility(0);
        ViewOnLayoutChangeListenerC1703b viewOnLayoutChangeListenerC1703b = capsuleLayoutManager.f11076l;
        frameLayout.removeOnLayoutChangeListener(viewOnLayoutChangeListenerC1703b);
        frameLayout.addOnLayoutChangeListener(viewOnLayoutChangeListenerC1703b);
        TextButtonLayout textButtonLayout = capsuleLayoutManager.f11074j;
        if (textButtonLayout.isDisplayed) {
            textButtonLayout.m6182b();
            CapsuleAnimator.m6075a(CapsuleAnimator.f12423a, textButtonLayout);
        } else {
            textButtonLayout.setVisibility(8);
        }
        ExternalSearchButtonLayout externalSearchButtonLayout = capsuleLayoutManager.f11075k;
        if (externalSearchButtonLayout.isDisplayed) {
            externalSearchButtonLayout.f12808a.setBackgroundDrawable(AbstractC11227oc.m20516a(externalSearchButtonLayout.getContext(), R.drawable.nudge_capsule_background));
            ImageView imageView = externalSearchButtonLayout.f12809b;
            imageView.setImageTintList(ColorStateList.valueOf(imageView.getContext().getColor(R.color.ai_select_text_tint_unchecked)));
            CapsuleAnimator.m6075a(CapsuleAnimator.f12423a, externalSearchButtonLayout);
        } else {
            externalSearchButtonLayout.setVisibility(8);
        }
        toolbarLayoutManager.getClass();
        toolbarLayoutManager.f11084d = toolbarLayoutManager.m5779b();
        int iM5779b = toolbarLayoutManager.m5779b();
        Context context = toolbarLayoutManager.m5780c().getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        toolbarLayoutManager.f11085e = AbstractLayoutManager.m5772a(iM5779b, boundaryRect, context, toolbarLayoutManager.m5780c().getContext().getResources().getDimensionPixelSize(R.dimen.ai_select_toolbar_capsule_start_end_margin));
        if (!this.f10804f || DeviceUtils.m6325l0((Context) weakReference.get())) {
            ViewGroup.LayoutParams layoutParams = toolbarLayoutManager.m5780c().getLayoutParams();
            AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = toolbarLayoutManager.m5779b();
            toolbarLayoutManager.m5780c().setLayoutParams(layoutParams2);
        } else {
            Context context2 = (Context) weakReference.get();
            if (context2 != null) {
                ToolbarAnimator.f12471a.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                View viewFindViewById = toolbarLayoutManager.m5780c().findViewById(R.id.capture_ai_bottom_action);
                AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
                LinearLayout linearLayout = (LinearLayout) viewFindViewById;
                int childCount = linearLayout.getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = linearLayout.getChildAt(i11);
                    if (childAt != null && (childAt instanceof LinearLayout)) {
                        arrayList2.add(childAt);
                    }
                }
                CommonUtil.f12429a.getClass();
                List listM15747i0 = arrayList2;
                if (context2.getResources().getConfiguration().getLayoutDirection() == 1) {
                    listM15747i0 = AbstractC7332o.m15747i0(arrayList2);
                }
                AiSelectAnimator.f12476a.getClass();
                if (AiSelectAnimator.f12480e) {
                    int i12 = toolbarLayoutManager.f11084d;
                    LinearLayout linearLayoutM5780c = toolbarLayoutManager.m5780c();
                    linearLayoutM5780c.getLayoutParams().width = i12;
                    linearLayoutM5780c.invalidate();
                    arrayList.add(AiSelectAnimator.m6108a(linearLayoutM5780c, new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f)));
                } else {
                    Resources resources = context2.getResources();
                    final int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.ai_select_toolbar_layout_button_height_width);
                    int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.ai_select_toolbar_layout_button_height_width);
                    int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.ai_select_toolbar_layout_icon_margin_end_capsule);
                    int i13 = toolbarLayoutManager.f11084d;
                    final LinearLayout linearLayoutM5780c2 = toolbarLayoutManager.m5780c();
                    final float f11 = (i13 / 2.0f) + toolbarLayoutManager.f11085e;
                    final ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(listM15747i0, 10));
                    int i14 = 0;
                    for (Object obj2 : listM15747i0) {
                        int i15 = i14 + 1;
                        if (i14 < 0) {
                            AbstractC7333p.m15785o();
                            throw null;
                        }
                        ToolbarAnimator.f12471a.getClass();
                        arrayList3.add(new Pair((LinearLayout) obj2, Integer.valueOf((i14 * dimensionPixelSize2) + (((i14 * 2) + 1) * dimensionPixelSize3))));
                        i14 = i15;
                    }
                    final int i16 = i13 - dimensionPixelSize;
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(400L);
                    valueAnimatorOfFloat.setInterpolator(ToolbarAnimator.f12472b);
                    valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: fi.c
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            ToolbarAnimator toolbarAnimator = ToolbarAnimator.f12471a;
                            float fFloatValue = ((Float) AbstractC10177l0.m19437c(valueAnimator, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                            LinearLayout linearLayout2 = linearLayoutM5780c2;
                            ViewGroup.LayoutParams layoutParams3 = linearLayout2.getLayoutParams();
                            AbstractC6405j.m14276d(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                            int i17 = dimensionPixelSize + ((int) (i16 * fFloatValue));
                            layoutParams4.width = i17;
                            layoutParams4.setMarginStart((int) (f11 - (i17 / 2)));
                            linearLayout2.setLayoutParams(layoutParams4);
                            int i18 = 0;
                            for (Object obj3 : arrayList3) {
                                int i19 = i18 + 1;
                                if (i18 < 0) {
                                    AbstractC7333p.m15785o();
                                    throw null;
                                }
                                Pair pair = (Pair) obj3;
                                ((LinearLayout) pair.f28131a).setTranslationX(((Number) pair.f28132b).floatValue() * (fFloatValue - 1.0f));
                                i18 = i19;
                            }
                        }
                    });
                    valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.aiassist.util.ToolbarAnimator$getToolbarAnimator$lambda$1$$inlined$doOnEnd$1
                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            AiSelectAnimator.f12476a.getClass();
                            if (Rune.f12992A0) {
                                return;
                            }
                            AiSelectAnimator.f12480e = true;
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                        }
                    });
                    arrayList.add(valueAnimatorOfFloat);
                }
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat2.setDuration(200L);
                valueAnimatorOfFloat2.addUpdateListener(new C0332s(6, listM15747i0));
                valueAnimatorOfFloat2.setInterpolator(ToolbarAnimator.f12473c);
                arrayList.add(valueAnimatorOfFloat2);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(arrayList);
                animatorSet2.start();
                actionLayoutManager.f10725k = animatorSet2;
            }
        }
        actionLayoutManager.m5662c(capsuleAdaptorList, boundaryRect);
        actionLayoutManager.m5663d(capsuleAdaptorList);
        FeedbackController feedbackController = capsuleController.f10793x;
        LinearLayout linearLayout2 = feedbackController.f11319a;
        if (feedbackController.f11322d.f11965b.f11987b.isEnabled(IaConstants.FEATURE_AI_SELECT_LOGGING)) {
            linearLayout2.setVisibility(0);
        } else {
            linearLayout2.setVisibility(8);
        }
        return Unit.f28134a;
    }
}
