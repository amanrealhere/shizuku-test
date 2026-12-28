package com.samsung.android.aidrawing.view.body;

import af.C0254l;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.ExifInterface;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.state.StateFlow;
import com.samsung.android.aidrawing.common.flow.state.StateFlowDelegate;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.state.ModeStateManager;
import com.samsung.android.aidrawing.common.utils.DisplayUtils;
import com.samsung.android.aidrawing.databinding.AiDrawingBodyLayoutBinding;
import com.samsung.android.aidrawing.view.SpenNoteDocSizeInfo;
import com.samsung.android.aidrawing.view.adapter.ResultViewPagerAdapter;
import com.samsung.android.aidrawing.view.anim.ButtonAnimator;
import com.samsung.android.aidrawing.view.indicator.IndicatorDelegate;
import com.samsung.android.aidrawing.view.indicator.IndicatorDelegate$onTabSelectedListener$1;
import com.samsung.android.aidrawing.view.rootview.DrawableAreaController;
import com.samsung.android.aidrawing.view.size.PageImageParams;
import com.samsung.android.aidrawing.view.size.PageImageParamsFactory;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p008a7.C0153r;
import p012ab.C0201m;
import p112e5.C4193a;
import p137f3.C4542h;
import p137f3.C4552r;
import p149ff.ViewOnLayoutChangeListenerC4737a;
import p261kb.C6353m;
import p261kb.C6354n;
import p261kb.C6355o;
import p261kb.C6356p;
import p276l3.AbstractC6559k;
import p416r6.InterfaceC8909o;
import p578y9.AbstractC12417gd;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001f\u0010\u0018R\u001a\u0010%\u001a\u00020 8\u0006X\u0086D¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010\u0010¨\u0006+"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/body/BodyLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/samsung/android/aidrawing/databinding/AiDrawingBodyLayoutBinding;", "binding", "", "setBodyBinding", "(Lcom/samsung/android/aidrawing/databinding/AiDrawingBodyLayoutBinding;)V", "Landroid/net/Uri;", "data", "setImageForActivity", "(Landroid/net/Uri;)V", "Landroid/graphics/Bitmap;", "bitmap", "setImage", "(Landroid/graphics/Bitmap;)V", "getDrawingViewVisibility", "()I", "navigationHeight", "setFooterLayoutMargin", "(I)V", "setIndicatorMargin", "setFistResultImage", "", "n2", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "p2", "Lcom/samsung/android/aidrawing/databinding/AiDrawingBodyLayoutBinding;", "getBinding", "()Lcom/samsung/android/aidrawing/databinding/AiDrawingBodyLayoutBinding;", "setBinding", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BodyLayout extends ConstraintLayout {

    /* JADX INFO: renamed from: y2 */
    public static final /* synthetic */ int f9660y2 = 0;

    /* JADX INFO: renamed from: n2, reason: from kotlin metadata */
    public final String TAG;

    /* JADX INFO: renamed from: o2 */
    public final LoggerBase f9662o2;

    /* JADX INFO: renamed from: p2, reason: from kotlin metadata */
    public AiDrawingBodyLayoutBinding binding;

    /* JADX INFO: renamed from: q2 */
    public final ButtonAnimator f9664q2;

    /* JADX INFO: renamed from: r2 */
    public PageImageParams f9665r2;

    /* JADX INFO: renamed from: s2 */
    public DrawableAreaController f9666s2;

    /* JADX INFO: renamed from: t2 */
    public IndicatorDelegate f9667t2;

    /* JADX INFO: renamed from: u2 */
    public int f9668u2;

    /* JADX INFO: renamed from: v2 */
    public final ViewOnLayoutChangeListenerC4737a f9669v2;

    /* JADX INFO: renamed from: w2 */
    public final BodyLayout$pageTransformer$1 f9670w2;

    /* JADX INFO: renamed from: x2 */
    public final C4193a f9671x2;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BodyLayout(Context context) {
        this(context, null);
        AbstractC6405j.m14278f(context, "context");
    }

    private final void setFistResultImage(Bitmap bitmap) {
        RecyclerView.Adapter adapter = getBinding().f8779t2.getAdapter();
        if (adapter == null) {
            ViewPager2 viewPager2 = getBinding().f8779t2;
            Context context = getContext();
            AbstractC6405j.m14277e(context, "getContext(...)");
            viewPager2.setAdapter(new ResultViewPagerAdapter(context, bitmap != null ? AbstractC7333p.m15782l(bitmap) : new ArrayList()));
            return;
        }
        ResultViewPagerAdapter resultViewPagerAdapter = (ResultViewPagerAdapter) adapter;
        ArrayList arrayList = resultViewPagerAdapter.f9551a;
        arrayList.clear();
        if (bitmap != null) {
            arrayList.add(bitmap);
        }
        resultViewPagerAdapter.notifyDataSetChanged();
    }

    private final void setFooterLayoutMargin(int navigationHeight) {
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.ai_drawing_footer_layout_bottom_margin) + navigationHeight;
        LinearLayout linearLayout = getBinding().f8771l2;
        C4542h c4542h = new C4542h(-2, -2);
        c4542h.setMargins(0, 0, 0, dimensionPixelSize);
        linearLayout.setLayoutParams(c4542h);
        C4552r c4552r = new C4552r();
        c4552r.m11992b(getBinding().f8769j2);
        c4552r.m11993c(getBinding().f8771l2.getId(), 6, 0, 6);
        c4552r.m11993c(getBinding().f8771l2.getId(), 7, 0, 7);
        c4552r.m11993c(getBinding().f8771l2.getId(), 4, 0, 4);
        BodyLayout bodyLayout = getBinding().f8769j2;
        c4552r.m11991a(bodyLayout);
        bodyLayout.setConstraintSet(null);
        bodyLayout.requestLayout();
    }

    private final void setIndicatorMargin(int navigationHeight) {
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.ai_drawing_indicator_bottom_margin) + navigationHeight;
        int dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(R.dimen.ai_drawing_indicator_width);
        int dimensionPixelSize3 = getContext().getResources().getDimensionPixelSize(R.dimen.ai_drawing_indicator_height);
        TabLayout tabLayout = getBinding().f8780u2;
        C4542h c4542h = new C4542h(dimensionPixelSize2, dimensionPixelSize3);
        c4542h.setMargins(0, 0, 0, dimensionPixelSize);
        tabLayout.setLayoutParams(c4542h);
        C4552r c4552r = new C4552r();
        c4552r.m11992b(getBinding().f8769j2);
        c4552r.m11993c(getBinding().f8780u2.getId(), 6, 0, 6);
        c4552r.m11993c(getBinding().f8780u2.getId(), 7, 0, 7);
        c4552r.m11993c(getBinding().f8780u2.getId(), 4, 0, 4);
        BodyLayout bodyLayout = getBinding().f8769j2;
        c4552r.m11991a(bodyLayout);
        bodyLayout.setConstraintSet(null);
        bodyLayout.requestLayout();
    }

    /* JADX INFO: renamed from: f */
    public final void m5064f() {
        C4552r c4552r = new C4552r();
        c4552r.m11992b(getBinding().f8769j2);
        c4552r.m11993c(getBinding().f8779t2.getId(), 6, 0, 6);
        c4552r.m11993c(getBinding().f8779t2.getId(), 7, 0, 7);
        c4552r.m11993c(getBinding().f8779t2.getId(), 3, 0, 3);
        c4552r.m11993c(getBinding().f8779t2.getId(), 4, getBinding().f8780u2.getId(), 3);
        BodyLayout bodyLayout = getBinding().f8769j2;
        c4552r.m11991a(bodyLayout);
        bodyLayout.setConstraintSet(null);
        bodyLayout.requestLayout();
        ModeStateManager.f8683a.getClass();
        if (ModeStateManager.m4865e()) {
            FrameLayout frameLayout = getBinding().f8785z2;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.setMargins(0, this.f9665r2.mo5120i(), 0, 0);
            frameLayout.setLayoutParams(layoutParams);
            return;
        }
        FlowFactory.f8474a.getClass();
        SpenNoteDocSizeInfo spenNoteDocSizeInfo = (SpenNoteDocSizeInfo) FlowFactory.f8475b.f8632Q.f8609t.f21943a.getValue();
        if (spenNoteDocSizeInfo.f9530a <= 0 || spenNoteDocSizeInfo.f9531b <= 0) {
            FrameLayout frameLayout2 = getBinding().f8785z2;
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            layoutParams2.setMargins(0, this.f9665r2.mo5119h(), 0, 0);
            frameLayout2.setLayoutParams(layoutParams2);
            return;
        }
        DrawableAreaController drawableAreaController = this.f9666s2;
        if (drawableAreaController != null) {
            drawableAreaController.m5095a(spenNoteDocSizeInfo);
        } else {
            AbstractC6405j.m14283k("drawableAreaController");
            throw null;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m5065g() {
        getBinding().f8779t2.setOffscreenPageLimit(1);
        DisplayUtils.f8715a.getClass();
        if (DisplayUtils.m4895g()) {
            getBinding().f8779t2.setPageTransformer(this.f9671x2);
        } else {
            getBinding().f8779t2.setPageTransformer(this.f9670w2);
        }
    }

    public final AiDrawingBodyLayoutBinding getBinding() {
        AiDrawingBodyLayoutBinding aiDrawingBodyLayoutBinding = this.binding;
        if (aiDrawingBodyLayoutBinding != null) {
            return aiDrawingBodyLayoutBinding;
        }
        AbstractC6405j.m14283k("binding");
        throw null;
    }

    public final int getDrawingViewVisibility() {
        ModeStateManager.f8683a.getClass();
        if (ModeStateManager.m4861a()) {
            return 0;
        }
        FlowFactory.f8474a.getClass();
        return ((Number) FlowFactory.f8475b.f8632Q.f8598i.f21943a.getValue()).intValue() == 0 ? 0 : 4;
    }

    public final String getTAG() {
        return this.TAG;
    }

    /* JADX INFO: renamed from: h */
    public final void m5066h() {
        this.f9662o2.m4853d("updateAdaptiveColor()", new Object[0]);
        IndicatorDelegate indicatorDelegate = this.f9667t2;
        if (indicatorDelegate == null) {
            AbstractC6405j.m14283k("indicatorDelegate");
            throw null;
        }
        Context context = indicatorDelegate.f9742a;
        FlowFactory.f8474a.getClass();
        if (((Boolean) FlowFactory.f8475b.f8632Q.f8584E.f21943a.getValue()).booleanValue()) {
            Resources resources = context.getResources();
            ThreadLocal threadLocal = AbstractC6559k.f28705a;
            indicatorDelegate.f9744c = resources.getDrawable(R.drawable.ai_drawing_indicator_dot_default, null);
            indicatorDelegate.f9745d = context.getResources().getDrawable(R.drawable.ai_drawing_indicator_dot_selected, null);
            return;
        }
        Resources resources2 = context.getResources();
        ThreadLocal threadLocal2 = AbstractC6559k.f28705a;
        indicatorDelegate.f9744c = resources2.getDrawable(R.drawable.ai_drawing_indicator_dot_default_dark, null);
        indicatorDelegate.f9745d = context.getResources().getDrawable(R.drawable.ai_drawing_indicator_dot_selected_dark, null);
    }

    /* JADX INFO: renamed from: i */
    public final void m5067i() {
        LinearLayout linearLayout = getBinding().f8771l2;
        int[] iArr = new int[2];
        linearLayout.getLocationOnScreen(iArr);
        FlowFactory.f8474a.getClass();
        StateFlowDelegate.Emitter emitter = FlowFactory.f8475b.f8631P;
        int i11 = iArr[0];
        emitter.m4829j(new Rect(i11, iArr[1], linearLayout.getMeasuredWidth() + i11, linearLayout.getMeasuredHeight() + iArr[1]));
    }

    /* JADX INFO: renamed from: j */
    public final void m5068j() {
        FlowFactory.f8474a.getClass();
        StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
        this.f9662o2.m4853d(AbstractC0073a.m158j(stateFlowDelegate.f8632Q.f8597h.f21943a.getValue(), "updateFooterViewVisibility mode="), new Object[0]);
        StateFlow stateFlow = stateFlowDelegate.f8632Q;
        if (((Boolean) stateFlow.f8587H.f21943a.getValue()).booleanValue()) {
            getBinding().f8775p2.setVisibility(0);
            getBinding().f8764B2.setVisibility(0);
            return;
        }
        boolean zBooleanValue = ((Boolean) stateFlow.f8583D.f21943a.getValue()).booleanValue();
        ModeStateManager.f8683a.getClass();
        boolean zM4861a = ModeStateManager.m4861a();
        ButtonAnimator buttonAnimator = this.f9664q2;
        if (zM4861a) {
            if (!getBinding().f8783x2.m5139h()) {
                LinearLayout generateView = getBinding().f8775p2;
                AbstractC6405j.m14277e(generateView, "generateView");
                buttonAnimator.m5056f(generateView);
                LinearLayout styleSpinnerLayout = getBinding().f8764B2;
                AbstractC6405j.m14277e(styleSpinnerLayout, "styleSpinnerLayout");
                buttonAnimator.m5056f(styleSpinnerLayout);
                return;
            }
            LinearLayout generateView2 = getBinding().f8775p2;
            AbstractC6405j.m14277e(generateView2, "generateView");
            buttonAnimator.m5057g(generateView2, zBooleanValue, new C0153r(22, this));
            if (stateFlow.f8594e.f21943a.getValue() != null) {
                LinearLayout styleSpinnerLayout2 = getBinding().f8764B2;
                AbstractC6405j.m14277e(styleSpinnerLayout2, "styleSpinnerLayout");
                buttonAnimator.m5056f(styleSpinnerLayout2);
                return;
            } else {
                LinearLayout styleSpinnerLayout3 = getBinding().f8764B2;
                AbstractC6405j.m14277e(styleSpinnerLayout3, "styleSpinnerLayout");
                buttonAnimator.m5057g(styleSpinnerLayout3, zBooleanValue, null);
                return;
            }
        }
        if (!ModeStateManager.m4866f()) {
            if (ModeStateManager.m4864d()) {
                LinearLayout styleSpinnerLayout4 = getBinding().f8764B2;
                AbstractC6405j.m14277e(styleSpinnerLayout4, "styleSpinnerLayout");
                buttonAnimator.m5056f(styleSpinnerLayout4);
                if (((Number) stateFlow.f8598i.f21943a.getValue()).intValue() == 0) {
                    LinearLayout generateView3 = getBinding().f8775p2;
                    AbstractC6405j.m14277e(generateView3, "generateView");
                    buttonAnimator.m5057g(generateView3, zBooleanValue, null);
                    return;
                } else {
                    LinearLayout generateView4 = getBinding().f8775p2;
                    AbstractC6405j.m14277e(generateView4, "generateView");
                    buttonAnimator.m5056f(generateView4);
                    return;
                }
            }
            return;
        }
        if (((Number) stateFlow.f8598i.f21943a.getValue()).intValue() != 0) {
            LinearLayout generateView5 = getBinding().f8775p2;
            AbstractC6405j.m14277e(generateView5, "generateView");
            buttonAnimator.m5056f(generateView5);
            LinearLayout styleSpinnerLayout5 = getBinding().f8764B2;
            AbstractC6405j.m14277e(styleSpinnerLayout5, "styleSpinnerLayout");
            buttonAnimator.m5056f(styleSpinnerLayout5);
            return;
        }
        LinearLayout generateView6 = getBinding().f8775p2;
        AbstractC6405j.m14277e(generateView6, "generateView");
        int i11 = ButtonAnimator.f9575e;
        buttonAnimator.m5057g(generateView6, zBooleanValue, null);
        LinearLayout styleSpinnerLayout6 = getBinding().f8764B2;
        AbstractC6405j.m14277e(styleSpinnerLayout6, "styleSpinnerLayout");
        buttonAnimator.m5057g(styleSpinnerLayout6, zBooleanValue, null);
    }

    /* JADX INFO: renamed from: k */
    public final void m5069k() {
        FlowFactory.f8474a.getClass();
        List list = (List) FlowFactory.f8475b.f8632Q.f8595f.f21943a.getValue();
        if (list.isEmpty()) {
            CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6491c(new BodyLayout$updateViewPager$1(2, null)).m6492d(new BodyLayout$updateViewPager$2(this, list, null)), null, null, 15);
        } else {
            m5070l(list);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m5070l(List list) {
        FlowFactory.f8474a.getClass();
        int iIntValue = ((Number) FlowFactory.f8475b.f8632Q.f8598i.f21943a.getValue()).intValue();
        ViewPager2 resultViewPager = getBinding().f8779t2;
        Context context = getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        resultViewPager.setAdapter(new ResultViewPagerAdapter(context, AbstractC7332o.m15766x0(list)));
        IndicatorDelegate indicatorDelegate = this.f9667t2;
        if (indicatorDelegate == null) {
            AbstractC6405j.m14283k("indicatorDelegate");
            throw null;
        }
        AbstractC6405j.m14277e(resultViewPager, "resultViewPager");
        TabLayout tabLayout = indicatorDelegate.f9743b;
        C6356p c6356p = new C6356p(tabLayout, resultViewPager, new C0254l(28, indicatorDelegate));
        if (c6356p.f28032e) {
            throw new IllegalStateException("TabLayoutMediator is already attached");
        }
        RecyclerView.Adapter adapter = resultViewPager.getAdapter();
        c6356p.f28031d = adapter;
        if (adapter == null) {
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        c6356p.f28032e = true;
        ((ArrayList) resultViewPager.f3396c.f37088b).add(new C6355o(tabLayout));
        tabLayout.m3747i(new C6353m(resultViewPager, 1));
        c6356p.f28031d.registerAdapterDataObserver(new C6354n(c6356p));
        c6356p.m14211a();
        tabLayout.m3738C(resultViewPager.getCurrentItem(), 0.0f, true, true, true);
        IndicatorDelegate indicatorDelegate2 = this.f9667t2;
        if (indicatorDelegate2 == null) {
            AbstractC6405j.m14283k("indicatorDelegate");
            throw null;
        }
        TabLayout tabLayout2 = indicatorDelegate2.f9743b;
        IndicatorDelegate$onTabSelectedListener$1 indicatorDelegate$onTabSelectedListener$1 = indicatorDelegate2.f9746e;
        tabLayout2.f7180H2.remove(indicatorDelegate$onTabSelectedListener$1);
        tabLayout2.m3747i(indicatorDelegate$onTabSelectedListener$1);
        resultViewPager.m2129f(iIntValue, false);
        IndicatorDelegate indicatorDelegate3 = this.f9667t2;
        if (indicatorDelegate3 != null) {
            indicatorDelegate3.m5092a();
        } else {
            AbstractC6405j.m14283k("indicatorDelegate");
            throw null;
        }
    }

    public final void setBinding(AiDrawingBodyLayoutBinding aiDrawingBodyLayoutBinding) {
        AbstractC6405j.m14278f(aiDrawingBodyLayoutBinding, "<set-?>");
        this.binding = aiDrawingBodyLayoutBinding;
    }

    public final void setBodyBinding(AiDrawingBodyLayoutBinding binding) {
        AbstractC6405j.m14278f(binding, "binding");
        setBinding(binding);
        AiDrawingBodyLayoutBinding binding2 = getBinding();
        Context context = getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        this.f9666s2 = new DrawableAreaController(context, binding2, this.f9665r2);
        Context context2 = getContext();
        AbstractC6405j.m14277e(context2, "getContext(...)");
        TabLayout resultViewPagerIndicator = binding2.f8780u2;
        AbstractC6405j.m14277e(resultViewPagerIndicator, "resultViewPagerIndicator");
        this.f9667t2 = new IndicatorDelegate(context2, resultViewPagerIndicator);
    }

    public final void setImage(Bitmap bitmap) {
        FlowFactory.f8474a.getClass();
        FlowFactory.f8475b.f8631P.m4815E(bitmap);
        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.UpdateFooterViewVisibility.f8540a, "");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    public final void setImageForActivity(Uri data) throws IOException {
        Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContext().getContentResolver(), data);
        int i11 = -1;
        if (data != null) {
            InputStream inputStreamOpenInputStream = getContext().getContentResolver().openInputStream(data);
            try {
                if (inputStreamOpenInputStream != null) {
                    try {
                        ExifInterface exifInterface = new ExifInterface(inputStreamOpenInputStream);
                        inputStreamOpenInputStream.close();
                        int attributeInt = exifInterface.getAttributeInt("Orientation", 1);
                        if (attributeInt == -1) {
                            i11 = 0;
                        } else if (attributeInt == 6) {
                            i11 = 90;
                        } else if (attributeInt == 3) {
                            i11 = 180;
                        } else if (attributeInt == 8) {
                            i11 = 270;
                        } else {
                            i11 = 0;
                        }
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            AbstractC12417gd.m21935a(inputStreamOpenInputStream, th2);
                            throw th3;
                        }
                    }
                }
            } catch (IOException e2) {
                this.f9662o2.m4852c("e : " + e2, new Object[0]);
            }
        }
        float f11 = i11;
        if (bitmap == null) {
            bitmap = null;
        } else if (f11 != 0.0f) {
            Matrix matrix = new Matrix();
            float f12 = 2;
            matrix.setRotate(f11, bitmap.getWidth() / f12, bitmap.getHeight() / f12);
            bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        }
        getBinding().f8779t2.setVisibility(0);
        setFistResultImage(bitmap);
        FlowFactory.f8474a.getClass();
        FlowFactory.f8475b.f8631P.m4815E(bitmap);
        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.UpdateFooterViewVisibility.f8540a, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BodyLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        AbstractC6405j.m14278f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v10, types: [com.samsung.android.aidrawing.view.body.BodyLayout$pageTransformer$1] */
    public BodyLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        this.TAG = "RootDrawingView";
        Logger.f8663a.getClass();
        this.f9662o2 = Logger.Companion.m4849a("RootLayout");
        this.f9664q2 = new ButtonAnimator();
        PageImageParamsFactory pageImageParamsFactory = PageImageParamsFactory.f9791a;
        Context context2 = getContext();
        AbstractC6405j.m14277e(context2, "getContext(...)");
        pageImageParamsFactory.getClass();
        PageImageParams pageImageParamsM5121a = PageImageParamsFactory.m5121a(context2);
        this.f9665r2 = pageImageParamsM5121a;
        this.f9668u2 = pageImageParamsM5121a.mo5112a();
        this.f9669v2 = new ViewOnLayoutChangeListenerC4737a(this, 0);
        this.f9670w2 = new InterfaceC8909o() { // from class: com.samsung.android.aidrawing.view.body.BodyLayout$pageTransformer$1

            /* JADX INFO: renamed from: a */
            public float f9672a;

            @Override // p416r6.InterfaceC8909o
            /* JADX INFO: renamed from: a */
            public final void mo5071a(View view, float f11) {
                BodyLayout bodyLayout = this.f9673b;
                float f12 = (-bodyLayout.f9668u2) * f11;
                if (AbstractC6405j.m14274b(view.getTag(), 1)) {
                    if (f11 >= 1.0f) {
                        float f13 = this.f9672a;
                        if (f13 == 1.0f) {
                            view.setTranslationX(0.0f);
                        } else if (f13 != 0.0f) {
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f12, 0.0f);
                            valueAnimatorOfFloat.setDuration(100L);
                            valueAnimatorOfFloat.addUpdateListener(new C0201m(6, view, valueAnimatorOfFloat));
                            valueAnimatorOfFloat.start();
                        }
                        this.f9672a = f11;
                        return;
                    }
                    this.f9672a = f11;
                }
                view.setTranslationX(f11 * (-bodyLayout.f9668u2));
            }
        };
        this.f9671x2 = new C4193a(9);
    }
}
