package p012ab;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.util.Size;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.appcompat.widget.Toolbar;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.fragment.app.C0468m0;
import bb.AbstractC1093b;
import bb.C1092a;
import bb.C1094c;
import bb.C1095d;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.google.android.material.oneui.floatingdock.FloatingPaneLayout;
import com.google.android.material.oneui.floatingdock.widget.FloatingMenuItemView;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.app.smartcapture.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7315c0;
import p005a4.C0099k;
import p050cb.C1616a;
import p083d4.C3903p0;
import p083d4.InterfaceC3888k;
import p090db.C3986a;
import p090db.C3987b;
import p104dv.AbstractC4040a;
import p163g0.C4946c;
import p257k3.AbstractC6317a;
import p315n4.C7476g;
import p315n4.InterfaceC7475f;
import p420ra.C8932d;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10276u6;
import p491v.AbstractC10497a4;
import p495v3.AbstractC10659a;
import p534wx.AbstractC11564l;
import p534wx.C11557e;
import p545x9.AbstractC11782k8;
import p545x9.AbstractC11935x5;
import p578y9.AbstractC12308ac;
import p578y9.AbstractC12614rd;
import p578y9.AbstractC12755zb;
import ua.C10334f;

/* JADX INFO: renamed from: ab.z */
/* JADX INFO: loaded from: classes.dex */
public final class C0214z extends FrameLayout implements InterfaceC3888k, InterfaceC0188a {

    /* JADX INFO: renamed from: T2 */
    public static final C8932d f608T2 = new C8932d(new Rect());

    /* JADX INFO: renamed from: U2 */
    public static final PathInterpolator f609U2 = new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: A2 */
    public final FrameLayout f610A2;

    /* JADX INFO: renamed from: B2 */
    public final FrameLayout f611B2;

    /* JADX INFO: renamed from: C2 */
    public final ImageView f612C2;

    /* JADX INFO: renamed from: D2 */
    public final View f613D2;

    /* JADX INFO: renamed from: E2 */
    public Toolbar f614E2;

    /* JADX INFO: renamed from: F2 */
    public PopupWindow f615F2;

    /* JADX INFO: renamed from: G2 */
    public boolean f616G2;

    /* JADX INFO: renamed from: H */
    public final int f617H;

    /* JADX INFO: renamed from: H2 */
    public boolean f618H2;

    /* JADX INFO: renamed from: I2 */
    public boolean f619I2;

    /* JADX INFO: renamed from: J2 */
    public int f620J2;

    /* JADX INFO: renamed from: K2 */
    public boolean f621K2;

    /* JADX INFO: renamed from: L */
    public int f622L;

    /* JADX INFO: renamed from: L2 */
    public final ViewOnClickListenerC0202n f623L2;

    /* JADX INFO: renamed from: M */
    public final Rect f624M;

    /* JADX INFO: renamed from: M2 */
    public final GestureDetector f625M2;

    /* JADX INFO: renamed from: N2 */
    public final ValueAnimator f626N2;

    /* JADX INFO: renamed from: O2 */
    public final C10334f f627O2;

    /* JADX INFO: renamed from: P2 */
    public final C0468m0 f628P2;

    /* JADX INFO: renamed from: Q */
    public final Rect f629Q;

    /* JADX INFO: renamed from: Q2 */
    public final AnimatorSet f630Q2;

    /* JADX INFO: renamed from: R2 */
    public final AnimatorSet f631R2;

    /* JADX INFO: renamed from: S2 */
    public final RunnableC0209u f632S2;

    /* JADX INFO: renamed from: V1 */
    public ValueAnimator f633V1;

    /* JADX INFO: renamed from: a */
    public final FloatingPaneLayout f634a;

    /* JADX INFO: renamed from: b */
    public final String f635b;

    /* JADX INFO: renamed from: c */
    public final Handler f636c;

    /* JADX INFO: renamed from: d */
    public final int f637d;

    /* JADX INFO: renamed from: e */
    public final float f638e;

    /* JADX INFO: renamed from: f */
    public final float f639f;

    /* JADX INFO: renamed from: h2 */
    public Rect f640h2;

    /* JADX INFO: renamed from: i2 */
    public final Rect f641i2;

    /* JADX INFO: renamed from: j2 */
    public final C3986a f642j2;

    /* JADX INFO: renamed from: k2 */
    public final C0099k f643k2;

    /* JADX INFO: renamed from: l2 */
    public final LinkedHashMap f644l2;

    /* JADX INFO: renamed from: m2 */
    public int f645m2;

    /* JADX INFO: renamed from: n2 */
    public int f646n2;

    /* JADX INFO: renamed from: o2 */
    public AbstractC1093b f647o2;

    /* JADX INFO: renamed from: p2 */
    public float f648p2;

    /* JADX INFO: renamed from: q2 */
    public float f649q2;

    /* JADX INFO: renamed from: r2 */
    public float f650r2;

    /* JADX INFO: renamed from: s */
    public final float f651s;

    /* JADX INFO: renamed from: s2 */
    public float f652s2;

    /* JADX INFO: renamed from: t2 */
    public float f653t2;

    /* JADX INFO: renamed from: u2 */
    public final int f654u2;

    /* JADX INFO: renamed from: v2 */
    public Configuration f655v2;

    /* JADX INFO: renamed from: w2 */
    public boolean f656w2;

    /* JADX INFO: renamed from: x2 */
    public boolean f657x2;

    /* JADX INFO: renamed from: y2 */
    public boolean f658y2;

    /* JADX INFO: renamed from: z2 */
    public final View f659z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0214z(Context context, FloatingPaneLayout floatingPaneLayout) {
        super(context, null, 0);
        final int i11 = 0;
        this.f634a = floatingPaneLayout;
        this.f635b = "FloatingPaneView";
        this.f636c = new Handler(Looper.getMainLooper());
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.sesl_resize_touch_area_size);
        this.f637d = dimensionPixelSize;
        this.f638e = getResources().getDimensionPixelSize(R.dimen.sesl_floating_pane_elevation);
        this.f639f = AbstractC11935x5.m21318a(context, R.dimen.sesl_floating_pane_mode_change_bottom_threshold, 0.42f);
        this.f651s = AbstractC11935x5.m21318a(context, R.dimen.sesl_floating_pane_mode_change_side_threshold, 0.32f);
        this.f617H = getResources().getDimensionPixelSize(R.dimen.sesl_floating_pane_mode_change_bottom_to_floating_bottom_margin);
        this.f622L = 15;
        this.f624M = new Rect();
        this.f629Q = new Rect();
        this.f640h2 = new Rect();
        this.f641i2 = new Rect();
        C3986a c3986a = new C3986a(new ArrayList());
        this.f642j2 = c3986a;
        C0099k c0099k = new C0099k(c3986a);
        this.f643k2 = c0099k;
        final int i12 = 1;
        final int i13 = 2;
        final int i14 = 4;
        Pair[] pairArr = {new Pair(new C0190b(1), new C1092a(context, c3986a, c0099k, dimensionPixelSize)), new Pair(new C0190b(2), new C1095d(context, c3986a, c0099k, dimensionPixelSize)), new Pair(new C0190b(4), new C1094c(context, c3986a, c0099k, dimensionPixelSize))};
        final int i15 = 3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC7315c0.m15647a(3));
        AbstractC7313b0.m15642i(linkedHashMap, pairArr);
        this.f644l2 = linkedHashMap;
        Configuration configuration = getResources().getConfiguration();
        AbstractC6405j.m14277e(configuration, "getConfiguration(...)");
        int i16 = configuration.orientation;
        int i17 = (i16 == 1 || i16 != 2) ? 1 : 2;
        this.f645m2 = i17;
        this.f646n2 = 7;
        this.f647o2 = m490e(i17);
        this.f654u2 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f655v2 = new Configuration(getResources().getConfiguration());
        Object systemService = context.getSystemService("layout_inflater");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.sesl_floating_pane_container, (ViewGroup) null);
        AbstractC6405j.m14277e(viewInflate, "inflate(...)");
        this.f659z2 = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.float_content);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        this.f610A2 = frameLayout;
        View viewFindViewById2 = viewInflate.findViewById(R.id.float_minimize_content);
        AbstractC6405j.m14277e(viewFindViewById2, "findViewById(...)");
        this.f611B2 = (FrameLayout) viewFindViewById2;
        ImageView dragHandlerView = (ImageView) viewInflate.findViewById(R.id.float_panel_drag_handler);
        this.f612C2 = dragHandlerView;
        this.f613D2 = viewInflate.findViewById(R.id.floating_pane_divider);
        this.f623L2 = new ViewOnClickListenerC0202n(this, 0);
        this.f625M2 = new GestureDetector(context, new C0210v(this));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.98f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ab.h

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C0214z f572b;

            {
                this.f572b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator animation) {
                switch (i14) {
                    case 0:
                        AbstractC6405j.m14278f(animation, "animation");
                        FrameLayout frameLayout2 = this.f572b.f610A2;
                        Object animatedValue = animation.getAnimatedValue();
                        AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        frameLayout2.setAlpha(((Float) animatedValue).floatValue());
                        break;
                    case 1:
                        AbstractC6405j.m14278f(animation, "animation");
                        FrameLayout frameLayout3 = this.f572b.f611B2;
                        Object animatedValue2 = animation.getAnimatedValue();
                        AbstractC6405j.m14276d(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                        frameLayout3.setAlpha(((Float) animatedValue2).floatValue());
                        break;
                    case 2:
                        AbstractC6405j.m14278f(animation, "animation");
                        FrameLayout frameLayout4 = this.f572b.f610A2;
                        Object animatedValue3 = animation.getAnimatedValue();
                        AbstractC6405j.m14276d(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                        frameLayout4.setAlpha(((Float) animatedValue3).floatValue());
                        break;
                    case 3:
                        AbstractC6405j.m14278f(animation, "animation");
                        FrameLayout frameLayout5 = this.f572b.f611B2;
                        Object animatedValue4 = animation.getAnimatedValue();
                        AbstractC6405j.m14276d(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
                        frameLayout5.setAlpha(((Float) animatedValue4).floatValue());
                        break;
                    default:
                        float fFloatValue = ((Float) AbstractC10177l0.m19437c(animation, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                        C0214z c0214z = this.f572b;
                        c0214z.setScaleX(fFloatValue);
                        Object animatedValue5 = animation.getAnimatedValue();
                        AbstractC6405j.m14276d(animatedValue5, "null cannot be cast to non-null type kotlin.Float");
                        c0214z.setScaleY(((Float) animatedValue5).floatValue());
                        break;
                }
            }
        });
        valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.83f, 0.0f, 0.83f, 0.83f));
        valueAnimatorOfFloat.setDuration(ViewConfiguration.getLongPressTimeout());
        this.f626N2 = valueAnimatorOfFloat;
        C10334f c10334f = new C10334f(this);
        c10334f.m19597d(Float.valueOf(1.0f), Float.valueOf(361.0f));
        this.f627O2 = c10334f;
        AbstractC6405j.m14277e(dragHandlerView, "dragHandlerView");
        this.f628P2 = new C0468m0(dragHandlerView, new ViewOnTouchListenerC0203o(i11, this), new ViewOnClickListenerC0202n(this, 1), new C0204p(0, this));
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ab.h

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C0214z f572b;

            {
                this.f572b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator animation) {
                switch (i11) {
                    case 0:
                        AbstractC6405j.m14278f(animation, "animation");
                        FrameLayout frameLayout2 = this.f572b.f610A2;
                        Object animatedValue = animation.getAnimatedValue();
                        AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        frameLayout2.setAlpha(((Float) animatedValue).floatValue());
                        break;
                    case 1:
                        AbstractC6405j.m14278f(animation, "animation");
                        FrameLayout frameLayout3 = this.f572b.f611B2;
                        Object animatedValue2 = animation.getAnimatedValue();
                        AbstractC6405j.m14276d(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                        frameLayout3.setAlpha(((Float) animatedValue2).floatValue());
                        break;
                    case 2:
                        AbstractC6405j.m14278f(animation, "animation");
                        FrameLayout frameLayout4 = this.f572b.f610A2;
                        Object animatedValue3 = animation.getAnimatedValue();
                        AbstractC6405j.m14276d(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                        frameLayout4.setAlpha(((Float) animatedValue3).floatValue());
                        break;
                    case 3:
                        AbstractC6405j.m14278f(animation, "animation");
                        FrameLayout frameLayout5 = this.f572b.f611B2;
                        Object animatedValue4 = animation.getAnimatedValue();
                        AbstractC6405j.m14276d(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
                        frameLayout5.setAlpha(((Float) animatedValue4).floatValue());
                        break;
                    default:
                        float fFloatValue = ((Float) AbstractC10177l0.m19437c(animation, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                        C0214z c0214z = this.f572b;
                        c0214z.setScaleX(fFloatValue);
                        Object animatedValue5 = animation.getAnimatedValue();
                        AbstractC6405j.m14276d(animatedValue5, "null cannot be cast to non-null type kotlin.Float");
                        c0214z.setScaleY(((Float) animatedValue5).floatValue());
                        break;
                }
            }
        });
        valueAnimatorOfFloat2.addListener(new C0206r(this, 0));
        valueAnimatorOfFloat2.setInterpolator(new PathInterpolator(0.0f, 0.0f, 1.0f, 1.0f));
        valueAnimatorOfFloat2.setDuration(100L);
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ab.h

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C0214z f572b;

            {
                this.f572b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator animation) {
                switch (i12) {
                    case 0:
                        AbstractC6405j.m14278f(animation, "animation");
                        FrameLayout frameLayout2 = this.f572b.f610A2;
                        Object animatedValue = animation.getAnimatedValue();
                        AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        frameLayout2.setAlpha(((Float) animatedValue).floatValue());
                        break;
                    case 1:
                        AbstractC6405j.m14278f(animation, "animation");
                        FrameLayout frameLayout3 = this.f572b.f611B2;
                        Object animatedValue2 = animation.getAnimatedValue();
                        AbstractC6405j.m14276d(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                        frameLayout3.setAlpha(((Float) animatedValue2).floatValue());
                        break;
                    case 2:
                        AbstractC6405j.m14278f(animation, "animation");
                        FrameLayout frameLayout4 = this.f572b.f610A2;
                        Object animatedValue3 = animation.getAnimatedValue();
                        AbstractC6405j.m14276d(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                        frameLayout4.setAlpha(((Float) animatedValue3).floatValue());
                        break;
                    case 3:
                        AbstractC6405j.m14278f(animation, "animation");
                        FrameLayout frameLayout5 = this.f572b.f611B2;
                        Object animatedValue4 = animation.getAnimatedValue();
                        AbstractC6405j.m14276d(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
                        frameLayout5.setAlpha(((Float) animatedValue4).floatValue());
                        break;
                    default:
                        float fFloatValue = ((Float) AbstractC10177l0.m19437c(animation, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                        C0214z c0214z = this.f572b;
                        c0214z.setScaleX(fFloatValue);
                        Object animatedValue5 = animation.getAnimatedValue();
                        AbstractC6405j.m14276d(animatedValue5, "null cannot be cast to non-null type kotlin.Float");
                        c0214z.setScaleY(((Float) animatedValue5).floatValue());
                        break;
                }
            }
        });
        valueAnimatorOfFloat3.addListener(new C0207s());
        valueAnimatorOfFloat3.setInterpolator(new PathInterpolator(0.0f, 0.0f, 1.0f, 1.0f));
        valueAnimatorOfFloat3.setStartDelay(100L);
        valueAnimatorOfFloat3.setDuration(200L);
        animatorSet.playTogether(valueAnimatorOfFloat2, valueAnimatorOfFloat3);
        this.f630Q2 = animatorSet;
        AnimatorSet animatorSet2 = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ab.h

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C0214z f572b;

            {
                this.f572b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator animation) {
                switch (i13) {
                    case 0:
                        AbstractC6405j.m14278f(animation, "animation");
                        FrameLayout frameLayout2 = this.f572b.f610A2;
                        Object animatedValue = animation.getAnimatedValue();
                        AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        frameLayout2.setAlpha(((Float) animatedValue).floatValue());
                        break;
                    case 1:
                        AbstractC6405j.m14278f(animation, "animation");
                        FrameLayout frameLayout3 = this.f572b.f611B2;
                        Object animatedValue2 = animation.getAnimatedValue();
                        AbstractC6405j.m14276d(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                        frameLayout3.setAlpha(((Float) animatedValue2).floatValue());
                        break;
                    case 2:
                        AbstractC6405j.m14278f(animation, "animation");
                        FrameLayout frameLayout4 = this.f572b.f610A2;
                        Object animatedValue3 = animation.getAnimatedValue();
                        AbstractC6405j.m14276d(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                        frameLayout4.setAlpha(((Float) animatedValue3).floatValue());
                        break;
                    case 3:
                        AbstractC6405j.m14278f(animation, "animation");
                        FrameLayout frameLayout5 = this.f572b.f611B2;
                        Object animatedValue4 = animation.getAnimatedValue();
                        AbstractC6405j.m14276d(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
                        frameLayout5.setAlpha(((Float) animatedValue4).floatValue());
                        break;
                    default:
                        float fFloatValue = ((Float) AbstractC10177l0.m19437c(animation, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                        C0214z c0214z = this.f572b;
                        c0214z.setScaleX(fFloatValue);
                        Object animatedValue5 = animation.getAnimatedValue();
                        AbstractC6405j.m14276d(animatedValue5, "null cannot be cast to non-null type kotlin.Float");
                        c0214z.setScaleY(((Float) animatedValue5).floatValue());
                        break;
                }
            }
        });
        valueAnimatorOfFloat4.setInterpolator(new PathInterpolator(0.0f, 0.0f, 1.0f, 1.0f));
        valueAnimatorOfFloat4.setStartDelay(100L);
        valueAnimatorOfFloat4.setDuration(200L);
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ab.h

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C0214z f572b;

            {
                this.f572b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator animation) {
                switch (i15) {
                    case 0:
                        AbstractC6405j.m14278f(animation, "animation");
                        FrameLayout frameLayout2 = this.f572b.f610A2;
                        Object animatedValue = animation.getAnimatedValue();
                        AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        frameLayout2.setAlpha(((Float) animatedValue).floatValue());
                        break;
                    case 1:
                        AbstractC6405j.m14278f(animation, "animation");
                        FrameLayout frameLayout3 = this.f572b.f611B2;
                        Object animatedValue2 = animation.getAnimatedValue();
                        AbstractC6405j.m14276d(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                        frameLayout3.setAlpha(((Float) animatedValue2).floatValue());
                        break;
                    case 2:
                        AbstractC6405j.m14278f(animation, "animation");
                        FrameLayout frameLayout4 = this.f572b.f610A2;
                        Object animatedValue3 = animation.getAnimatedValue();
                        AbstractC6405j.m14276d(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                        frameLayout4.setAlpha(((Float) animatedValue3).floatValue());
                        break;
                    case 3:
                        AbstractC6405j.m14278f(animation, "animation");
                        FrameLayout frameLayout5 = this.f572b.f611B2;
                        Object animatedValue4 = animation.getAnimatedValue();
                        AbstractC6405j.m14276d(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
                        frameLayout5.setAlpha(((Float) animatedValue4).floatValue());
                        break;
                    default:
                        float fFloatValue = ((Float) AbstractC10177l0.m19437c(animation, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                        C0214z c0214z = this.f572b;
                        c0214z.setScaleX(fFloatValue);
                        Object animatedValue5 = animation.getAnimatedValue();
                        AbstractC6405j.m14276d(animatedValue5, "null cannot be cast to non-null type kotlin.Float");
                        c0214z.setScaleY(((Float) animatedValue5).floatValue());
                        break;
                }
            }
        });
        valueAnimatorOfFloat5.addListener(new C0206r(this, 1));
        valueAnimatorOfFloat5.setInterpolator(new PathInterpolator(0.0f, 0.0f, 1.0f, 1.0f));
        valueAnimatorOfFloat5.setDuration(100L);
        animatorSet2.playTogether(valueAnimatorOfFloat4, valueAnimatorOfFloat5);
        this.f631R2 = animatorSet2;
        setClipToOutline(true);
        setVisibility(8);
        addView(viewInflate);
        this.f614E2 = m486f(frameLayout);
        ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(R.id.float_top_handle_area);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            int i18 = marginLayoutParams != null ? marginLayoutParams.leftMargin : 0;
            ViewGroup.LayoutParams layoutParams4 = viewGroup.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
            int i19 = marginLayoutParams2 != null ? marginLayoutParams2.rightMargin : 0;
            ViewGroup.LayoutParams layoutParams5 = viewGroup.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
            layoutParams2.setMargins(i18, -1, i19, marginLayoutParams3 != null ? marginLayoutParams3.bottomMargin : 0);
            viewGroup.setPadding(viewGroup.getPaddingLeft(), 1, viewGroup.getPaddingTop(), viewGroup.getPaddingBottom());
        }
        int i21 = 0;
        floatingPaneLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0205q(i21, this));
        this.f632S2 = new RunnableC0209u(i21, this);
    }

    /* JADX INFO: renamed from: a */
    public static void m484a(C0214z c0214z) {
        Pair pair;
        FloatingPaneLayout floatingPaneLayout = c0214z.f634a;
        floatingPaneLayout.f7131j2 = null;
        floatingPaneLayout.f7122V1.setVisibility(8);
        floatingPaneLayout.invalidate();
        int i11 = 1;
        floatingPaneLayout.setWillNotDraw(true);
        AbstractC1093b abstractC1093b = c0214z.f647o2;
        int i12 = 0;
        if ((abstractC1093b instanceof C1094c) && abstractC1093b.f4897j2) {
            c0214z.m489d(false);
        } else {
            ImageView imageView = c0214z.f612C2;
            Context context = c0214z.getContext();
            AbstractC6405j.m14277e(context, "getContext(...)");
            if (!AbstractC10276u6.m19542a(context)) {
                ArrayList arrayList = new ArrayList();
                View viewInflate = LayoutInflater.from(c0214z.getContext()).inflate(c0214z.getMenuLayoutResId(), (ViewGroup) null);
                viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(R.id.floating_pane_menu_container);
                if (viewGroup != null) {
                    C11557e c11557e = new C11557e(AbstractC11564l.m20811d(new C3903p0(i12, viewGroup), C0212x.f604a));
                    while (c11557e.hasNext()) {
                        FloatingMenuItemView floatingMenuItemView = (FloatingMenuItemView) c11557e.next();
                        int id2 = floatingMenuItemView.getId();
                        if (id2 == R.id.bottom_view) {
                            pair = new Pair(new C0190b(1), viewGroup.getResources().getString(R.string.sesl_floating_pane_menu_item_bottom_view));
                        } else if (id2 == R.id.side_view) {
                            pair = new Pair(new C0190b(2), viewGroup.getResources().getString(R.string.sesl_floating_pane_menu_item_side_view));
                        } else {
                            pair = id2 == R.id.floating_view ? new Pair(new C0190b(4), viewGroup.getResources().getString(R.string.sesl_floating_pane_menu_item_floating_view)) : new Pair(new C0190b(0), "");
                        }
                        int i13 = ((C0190b) pair.f28131a).f560a;
                        Object obj = pair.f28132b;
                        AbstractC6405j.m14277e(obj, "component2(...)");
                        String str = (String) obj;
                        floatingMenuItemView.setEnabled(c0214z.m492h(i13));
                        floatingMenuItemView.setOnClickListener(c0214z.f623L2);
                        AbstractC10497a4.m19792a(floatingMenuItemView, str);
                        floatingMenuItemView.setContentDescription(str);
                        arrayList.add(floatingMenuItemView);
                    }
                }
                PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2);
                popupWindow.setOutsideTouchable(true);
                popupWindow.setElevation(c0214z.getContext().getResources().getDimension(R.dimen.sesl_floating_pane_menu_container_elevation));
                popupWindow.setAnimationStyle(R.style.sesl_floating_popup_menu_window_animation);
                popupWindow.setOnDismissListener(new C0199k(i12, c0214z));
                int[] iArr = new int[2];
                imageView.getLocationInWindow(iArr);
                popupWindow.showAtLocation(imageView, 8388659, iArr[0] - ((new Size(popupWindow.getContentView().getMeasuredWidth(), popupWindow.getContentView().getMeasuredHeight()).getWidth() - imageView.getWidth()) / 2), imageView.getPaddingTop() + iArr[1]);
                if (!arrayList.isEmpty()) {
                    c0214z.postDelayed(new RunnableC0209u(i11, arrayList), 500L);
                }
                c0214z.f615F2 = popupWindow;
                Context context2 = c0214z.getContext();
                AbstractC6405j.m14277e(context2, "getContext(...)");
                if (!AbstractC11935x5.m21321d(context2)) {
                    c0214z.f636c.postDelayed(c0214z.f632S2, 2000L);
                }
            }
        }
        ValueAnimator valueAnimator = c0214z.f626N2;
        if (valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        c0214z.f627O2.m19594a(1.0f, 1.0f);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009f  */
    /* JADX INFO: renamed from: b */
    public static void m485b(C0214z c0214z, int i11, boolean z9, int i12) {
        int i13;
        long j11;
        boolean z11 = (i12 & 2) == 0;
        boolean z12 = (i12 & 4) == 0;
        boolean z13 = (i12 & 8) != 0 ? false : z9;
        boolean z14 = (i12 & 16) == 0;
        FloatingPaneLayout floatingPaneLayout = c0214z.f634a;
        AbstractC10659a.m20002c(c0214z, "Change Pane Mode to " + ((Object) C0190b.m462a(i11)));
        int i14 = c0214z.f645m2;
        if (c0214z.m492h(i11)) {
            i13 = i11;
        } else {
            AbstractC10659a.m20001b(c0214z, "Change mode canceled, Because of the mode " + ((Object) C0190b.m462a(i11)) + " is not allowed");
            Configuration configuration = c0214z.getResources().getConfiguration();
            AbstractC6405j.m14277e(configuration, "getConfiguration(...)");
            int i15 = configuration.orientation;
            i13 = (i15 == 1 || i15 != 2) ? 1 : 2;
        }
        if (!z14 && c0214z.f658y2 && c0214z.f645m2 == 4) {
            AbstractC1093b abstractC1093b = (AbstractC1093b) c0214z.f644l2.get(new C0190b(4));
            if (abstractC1093b != null) {
                Context context = c0214z.getContext();
                AbstractC6405j.m14277e(context, "getContext(...)");
                if (!abstractC1093b.mo2753v(context)) {
                    AbstractC10659a.m20000a(c0214z, "Floating no longer supported. Clear user override to allow automatic mode change.");
                    c0214z.f658y2 = false;
                }
            } else {
                AbstractC10659a.m20000a(c0214z, "Floating no longer supported. Clear user override to allow automatic mode change.");
                c0214z.f658y2 = false;
            }
        }
        if (z11 || c0214z.f645m2 != i13) {
            FloatingPaneLayout floatingPaneLayout2 = c0214z.f634a;
            floatingPaneLayout2.f7131j2 = null;
            floatingPaneLayout2.f7122V1.setVisibility(8);
            floatingPaneLayout2.invalidate();
            floatingPaneLayout2.setWillNotDraw(true);
            if (z14 || !c0214z.f658y2) {
                if (z14) {
                    AbstractC10659a.m20000a(c0214z, "user has changed the mode(" + ((Object) C0190b.m462a(i11)) + ArcCommonLog.TAG_COMMA + ((Object) C0190b.m462a(i13)) + ')');
                    c0214z.f658y2 = true;
                }
                if (i14 != i13) {
                    c0214z.f647o2.mo2751s(floatingPaneLayout);
                    if (c0214z.f647o2.f4897j2) {
                        AbstractC10659a.m20000a(c0214z, "Change Mode ClearMinimizeState invalidate=" + z11 + " (" + ((Object) C0190b.m462a(c0214z.f645m2)) + " -> " + ((Object) C0190b.m462a(i13)) + ')');
                        c0214z.setMinimizeStateAndAlphaAnimation(false);
                    }
                }
                c0214z.f645m2 = i13;
            } else {
                AbstractC10659a.m20000a(c0214z, "user has changed the mode(" + ((Object) C0190b.m462a(c0214z.f645m2)) + ") already. Automatic mode change is ignored");
            }
            AbstractC1093b abstractC1093bM490e = c0214z.m490e(c0214z.f645m2);
            c0214z.f647o2 = abstractC1093bM490e;
            if (i14 != c0214z.f645m2) {
                abstractC1093bM490e.mo2725E(floatingPaneLayout);
            }
            if (c0214z.m493i() && i14 != c0214z.f645m2) {
                if (z12) {
                    AbstractC1093b abstractC1093b2 = c0214z.f647o2;
                    if ((abstractC1093b2 instanceof C1094c ? (C1094c) abstractC1093b2 : null) != null) {
                        C3987b.f20750a.m11434a(c0214z, OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC);
                    }
                } else {
                    AbstractC1093b abstractC1093b3 = c0214z.f647o2;
                    C1094c c1094c = abstractC1093b3 instanceof C1094c ? (C1094c) abstractC1093b3 : null;
                    if (c1094c != null) {
                        c1094c.f4904p2 = c0214z.getLeft() + (((c0214z.getRight() - c0214z.getLeft()) - c1094c.mo2737n()) / 2);
                        c1094c.f4905q2 = c0214z.getTop();
                        int bottom = (c0214z.getBottom() - c1094c.mo2749m()) - c0214z.f617H;
                        if (i14 == 1 && c0214z.getTop() > bottom) {
                            c1094c.f4905q2 = bottom;
                        }
                    }
                }
            }
            c0214z.m503t(c0214z.f647o2);
            if (c0214z.m493i()) {
                c0214z.m502s();
                AbstractC12308ac.m21837a(new Rect(), c0214z);
                int i16 = c0214z.f645m2;
                if (i14 != i16) {
                    c0214z.f642j2.onModeChanged(i16);
                }
            }
            if (z13) {
                j11 = 0;
            } else {
                j11 = z12 ? 300L : 400L;
            }
            Rect rectMo2740r = c0214z.f647o2.mo2740r(floatingPaneLayout, true ^ z12);
            c0214z.f647o2.mo2727G(c0214z);
            m487p(c0214z, rectMo2740r, j11, 4);
        }
    }

    /* JADX INFO: renamed from: f */
    public static Toolbar m486f(ViewGroup viewGroup) {
        Toolbar toolbarM486f;
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if (childAt instanceof Toolbar) {
                return (Toolbar) childAt;
            }
            if ((childAt instanceof ViewGroup) && (toolbarM486f = m486f((ViewGroup) childAt)) != null) {
                return toolbarM486f;
            }
        }
        return null;
    }

    private final Rect getCurrentRect() {
        return new Rect(getLeft(), getTop(), getWidth() + getLeft(), getHeight() + getTop());
    }

    private final Rect getIntersectRect() {
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        AbstractC12308ac.m21837a(rect, this);
        AbstractC12308ac.m21837a(rect2, this.f634a);
        return rect.intersect(rect2) ? rect : new Rect();
    }

    private final int getMenuLayoutResId() {
        return this.f647o2.mo2735i();
    }

    private static /* synthetic */ void getResizePinPoint$annotations() {
    }

    /* JADX INFO: renamed from: p */
    public static void m487p(C0214z c0214z, Rect rect, long j11, int i11) {
        if ((i11 & 2) != 0) {
            j11 = 400;
        }
        int i12 = 0;
        boolean z9 = (i11 & 4) == 0;
        Rect rect2 = c0214z.f624M;
        if (z9) {
            AbstractC12308ac.m21837a(rect2, c0214z);
        } else {
            rect2.set(c0214z.getIntersectRect());
        }
        Rect rect3 = new Rect(rect2);
        if (rect3.equals(rect)) {
            return;
        }
        ValueAnimator valueAnimator = c0214z.f633V1;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
        c0214z.f633V1 = null;
        c0214z.f629Q.set(rect);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new C0201m(i12, rect3, c0214z));
        valueAnimatorOfFloat.addListener(new C0213y(c0214z, rect3, rect));
        valueAnimatorOfFloat.setInterpolator(f609U2);
        valueAnimatorOfFloat.setDuration(j11);
        valueAnimatorOfFloat.start();
        c0214z.f642j2.onResizeAnimate(rect3, rect, valueAnimatorOfFloat.getDuration());
        c0214z.f633V1 = valueAnimatorOfFloat;
    }

    private final void setMinimizeStateAndAlphaAnimation(boolean z9) {
        Toolbar toolbar = this.f614E2;
        if (toolbar != null) {
            toolbar.m729x(!z9);
        }
        this.f647o2.mo2743C(z9, this);
        if (this.f616G2) {
            if (z9) {
                m500q();
            } else {
                m501r();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m488c(final Rect rect, boolean z9) {
        if (this.f647o2.mo2752u() && this.f647o2.f4897j2 != z9) {
            Toolbar toolbar = this.f614E2;
            if (toolbar != null) {
                toolbar.m729x(!z9);
            }
            final Rect rectMo2736k = this.f647o2.mo2736k(rect, z9);
            this.f647o2.mo2743C(z9, this);
            C3986a c3986a = this.f642j2;
            Rect rect2 = this.f629Q;
            if (z9) {
                rect2.set(rectMo2736k);
                SpringAnimation springAnimation = new SpringAnimation(new C4946c(4));
                C7476g c7476g = new C7476g();
                springAnimation.f1774u = c7476g;
                c7476g.m16001a(1.0f);
                springAnimation.f1774u.m16002b(361.0f);
                springAnimation.f1774u.f31288i = 1000.0f;
                springAnimation.m1240h(0.0f);
                springAnimation.f1769h = 0.0f;
                springAnimation.f1768g = 1000.0f;
                final int i11 = 1;
                springAnimation.m1235b(new DynamicAnimation.OnAnimationUpdateListener() { // from class: ab.g
                    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
                    /* JADX INFO: renamed from: e */
                    public final void mo464e(DynamicAnimation dynamicAnimation, float f11, float f12) {
                        switch (i11) {
                            case 0:
                                C0214z c0214z = this;
                                Rect rect3 = c0214z.f629Q;
                                Rect rectEvaluate = C0214z.f608T2.evaluate(rect, rect3, f11 * 0.001f);
                                AbstractC6405j.m14275c(rectEvaluate);
                                AbstractC12308ac.m21839c(rectEvaluate, c0214z);
                                break;
                            default:
                                C0214z c0214z2 = this;
                                Rect rect4 = c0214z2.f629Q;
                                Rect rectEvaluate2 = C0214z.f608T2.evaluate(rect, rect4, f11 * 0.001f);
                                AbstractC6405j.m14275c(rectEvaluate2);
                                AbstractC12308ac.m21839c(rectEvaluate2, c0214z2);
                                break;
                        }
                    }
                });
                final int i12 = 0;
                springAnimation.m1234a(new InterfaceC7475f() { // from class: ab.j
                    @Override // p315n4.InterfaceC7475f
                    /* JADX INFO: renamed from: a */
                    public final void mo471a(float f11, boolean z11) {
                        switch (i12) {
                            case 0:
                                this.f642j2.mo460j(rectMo2736k);
                                break;
                            default:
                                this.f642j2.mo460j(rectMo2736k);
                                break;
                        }
                    }
                });
                c3986a.onPreInsert(rect);
                c3986a.onResizeAnimate(rect, rectMo2736k, 0L);
                springAnimation.m1243k();
                if (this.f616G2) {
                    m500q();
                    return;
                }
                return;
            }
            rect2.set(rectMo2736k);
            SpringAnimation springAnimation2 = new SpringAnimation(new C4946c(4));
            C7476g c7476g2 = new C7476g();
            springAnimation2.f1774u = c7476g2;
            c7476g2.m16001a(1.0f);
            springAnimation2.f1774u.m16002b(361.0f);
            springAnimation2.f1774u.f31288i = 1000.0f;
            springAnimation2.m1240h(0.0f);
            springAnimation2.f1769h = 0.0f;
            springAnimation2.f1768g = 1000.0f;
            final int i13 = 0;
            springAnimation2.m1235b(new DynamicAnimation.OnAnimationUpdateListener() { // from class: ab.g
                @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
                /* JADX INFO: renamed from: e */
                public final void mo464e(DynamicAnimation dynamicAnimation, float f11, float f12) {
                    switch (i13) {
                        case 0:
                            C0214z c0214z = this;
                            Rect rect3 = c0214z.f629Q;
                            Rect rectEvaluate = C0214z.f608T2.evaluate(rect, rect3, f11 * 0.001f);
                            AbstractC6405j.m14275c(rectEvaluate);
                            AbstractC12308ac.m21839c(rectEvaluate, c0214z);
                            break;
                        default:
                            C0214z c0214z2 = this;
                            Rect rect4 = c0214z2.f629Q;
                            Rect rectEvaluate2 = C0214z.f608T2.evaluate(rect, rect4, f11 * 0.001f);
                            AbstractC6405j.m14275c(rectEvaluate2);
                            AbstractC12308ac.m21839c(rectEvaluate2, c0214z2);
                            break;
                    }
                }
            });
            final int i14 = 1;
            springAnimation2.m1234a(new InterfaceC7475f() { // from class: ab.j
                @Override // p315n4.InterfaceC7475f
                /* JADX INFO: renamed from: a */
                public final void mo471a(float f11, boolean z11) {
                    switch (i14) {
                        case 0:
                            this.f642j2.mo460j(rectMo2736k);
                            break;
                        default:
                            this.f642j2.mo460j(rectMo2736k);
                            break;
                    }
                }
            });
            c3986a.onPreInsert(rect);
            c3986a.onResizeAnimate(rect, rectMo2736k, 0L);
            springAnimation2.m1243k();
            if (this.f616G2) {
                m501r();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m489d(boolean z9) {
        if (this.f647o2.mo2752u()) {
            m488c(getCurrentRect(), z9);
        } else {
            AbstractC10659a.m20000a(this, "that mode is not support Minimize");
        }
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC1093b m490e(int i11) {
        AbstractC1093b abstractC1093b = (AbstractC1093b) this.f644l2.get(new C0190b(i11));
        if (abstractC1093b != null) {
            return abstractC1093b;
        }
        Context context = getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        return new C1092a(context, this.f642j2, this.f643k2, this.f637d);
    }

    /* JADX INFO: renamed from: g */
    public final void m491g() {
        if (m493i()) {
            this.f658y2 = false;
            this.f619I2 = false;
            PopupWindow popupWindow = this.f615F2;
            if (popupWindow != null) {
                popupWindow.dismiss();
            }
            AbstractC1093b abstractC1093b = this.f647o2;
            Context context = getContext();
            AbstractC6405j.m14277e(context, "getContext(...)");
            SpringAnimation springAnimationMo2734g = abstractC1093b.mo2734g(context, this);
            if (springAnimationMo2734g != null) {
                springAnimationMo2734g.m1235b(new C0193e(this, 1));
                springAnimationMo2734g.m1234a(new C0197i(this, 0));
                m496l();
                springAnimationMo2734g.m1243k();
            } else {
                springAnimationMo2734g = null;
            }
            if (springAnimationMo2734g == null) {
                AbstractC1093b abstractC1093b2 = this.f647o2;
                Context context2 = getContext();
                AbstractC6405j.m14277e(context2, "getContext(...)");
                AnimatorSet animatorSetMo2745f = abstractC1093b2.mo2745f(context2, this);
                if (animatorSetMo2745f != null) {
                    animatorSetMo2745f.addListener(new C0208t(this, 1));
                    animatorSetMo2745f.addListener(new C0208t(this, 0));
                    animatorSetMo2745f.start();
                }
            }
        }
    }

    /* JADX INFO: renamed from: getAllowedMode-91QzYFA$material_release, reason: not valid java name */
    public final int m22710getAllowedMode91QzYFA$material_release() {
        return this.f646n2;
    }

    @Override // p458ta.InterfaceC9782a
    public String getLogTag() {
        return this.f635b;
    }

    /* JADX INFO: renamed from: getMode-91QzYFA, reason: not valid java name */
    public final int m22711getMode91QzYFA() {
        return this.f645m2;
    }

    @Override // p012ab.InterfaceC0188a, p458ta.InterfaceC9782a
    public /* bridge */ /* synthetic */ String getPrefix() {
        return "ResultView";
    }

    public final boolean getResizeByContentScrollEnabled() {
        return this.f621K2;
    }

    @Override // p458ta.InterfaceC9782a
    public /* bridge */ /* synthetic */ String getVersion() {
        return "[sesl9-material:2.0.33]";
    }

    /* JADX INFO: renamed from: h */
    public final boolean m492h(int i11) {
        if ((this.f646n2 & i11) == 0) {
            return false;
        }
        AbstractC1093b abstractC1093bM490e = m490e(i11);
        Context context = getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        return abstractC1093bM490e.mo2753v(context);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m493i() {
        return getVisibility() == 0;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x010b  */
    /* JADX INFO: renamed from: j */
    public final void m494j(int i11, int i12, int i13, int i14) {
        int i15 = i11;
        StringBuilder sb2 = new StringBuilder("onChangedParentBounds ");
        Rect rect = this.f641i2;
        sb2.append(rect);
        sb2.append(" -> (");
        sb2.append(i15);
        sb2.append(ArcCommonLog.TAG_COMMA);
        AbstractC6317a.m14178v(sb2, i12, ArcCommonLog.TAG_COMMA, i13, ArcCommonLog.TAG_COMMA);
        sb2.append(i14);
        sb2.append(')');
        AbstractC10659a.m20000a(this, sb2.toString());
        boolean z9 = false;
        boolean z11 = this.f655v2.orientation != getResources().getConfiguration().orientation;
        Rect currentRect = getCurrentRect();
        boolean z12 = this.f647o2.mo2737n() == currentRect.width();
        boolean z13 = this.f647o2.mo2749m() == currentRect.height();
        Iterator it = this.f644l2.values().iterator();
        while (it.hasNext()) {
            ((AbstractC1093b) it.next()).mo2725E(this.f634a);
        }
        ValueAnimator valueAnimator = this.f633V1;
        boolean z14 = valueAnimator != null && valueAnimator.isRunning();
        AbstractC10659a.m20000a(this, "onChangedParentBound " + ((Object) C0190b.m462a(this.f645m2)) + ", animating=" + z14);
        if (z14) {
            ValueAnimator valueAnimator2 = this.f633V1;
            if (valueAnimator2 != null) {
                valueAnimator2.end();
            }
            this.f633V1 = null;
            m485b(this, this.f645m2, false, 28);
        } else {
            if (z11) {
                AbstractC10659a.m20000a(this, "skip onChangedParentBounds by orientationChanged");
                rect.set(i15, i12, i13, i14);
                return;
            }
            boolean z15 = (rect.left == i15 && rect.right == i13) ? false : true;
            boolean z16 = (rect.top == i12 && rect.bottom == i14) ? false : true;
            AbstractC1093b abstractC1093b = this.f647o2;
            if (abstractC1093b instanceof C1095d) {
                int iWidth = rect.width();
                boolean z17 = (iWidth == 0 || iWidth == i13 - i15) ? false : true;
                if ((z12 && z15) || (z15 && z17 && !z12)) {
                    z9 = true;
                }
            } else if (!(abstractC1093b instanceof C1092a)) {
                if (abstractC1093b instanceof C1094c) {
                    C1094c c1094c = (C1094c) abstractC1093b;
                    if (z15 || z16) {
                        if (z12 && z13) {
                            z9 = true;
                        } else {
                            Rect rect2 = new Rect(currentRect);
                            m504u(rect2);
                            c1094c.f4904p2 = rect2.left;
                            c1094c.f4905q2 = rect2.top;
                        }
                    }
                }
                z9 = false;
            } else if (z13 && z16) {
                z9 = true;
            }
            if (z9) {
                m485b(this, this.f645m2, true, 20);
            }
            AbstractC10659a.m20000a(this, "onChangedParentBound " + ((Object) C0190b.m462a(this.f645m2)) + ", update=" + z9 + ArcCommonLog.TAG_COMMA + currentRect + " -> " + getCurrentRect() + ", w=" + z15 + ", h=" + z16 + ", dw=" + z12 + ", dh=" + z13);
            i15 = i11;
        }
        rect.set(i15, i12, i13, i14);
    }

    /* JADX INFO: renamed from: k */
    public final void m495k() {
        setVisibility(8);
        this.f642j2.mo460j(getIntersectRect());
        if (this.f647o2.mo2752u() && this.f647o2.f4897j2) {
            setMinimizeStateAndAlphaAnimation(false);
        }
        this.f647o2.getClass();
    }

    /* JADX INFO: renamed from: l */
    public final void m496l() {
        Rect intersectRect = getIntersectRect();
        this.f647o2.getClass();
        this.f642j2.onPreInsert(intersectRect);
    }

    /* JADX INFO: renamed from: m */
    public final void m497m() {
        this.f642j2.mo460j(getIntersectRect());
        this.f647o2.getClass();
        this.f647o2.mo2727G(this);
    }

    /* JADX INFO: renamed from: n */
    public final void m498n() {
        this.f642j2.onPreInsert(getIntersectRect());
        this.f647o2.getClass();
    }

    /* JADX INFO: renamed from: o */
    public final void m499o(int i11, int i12, int i13, Rect rect, Rect rect2) {
        if ((i13 & 1) == 0) {
            int iWidth = rect.width() - i11;
            int i14 = this.f645m2;
            if (i14 == 4 || i14 == 2) {
                if (iWidth > this.f647o2.m2746h()) {
                    rect.left = rect.right - this.f647o2.m2746h();
                } else if (iWidth <= this.f647o2.m2747j()) {
                    float fWidth = (i11 - (rect.width() - this.f647o2.m2747j())) * 0.1f;
                    rect2.set(rect);
                    rect2.left = rect.right - this.f647o2.m2747j();
                    rect.left = (rect.right - this.f647o2.m2747j()) + ((int) fWidth);
                } else {
                    rect.left += i11;
                }
            }
        }
        if ((i13 & 2) == 0) {
            int iHeight = rect.height() - i12;
            int i15 = this.f645m2;
            if (i15 == 4 || i15 == 1) {
                AbstractC1093b abstractC1093b = this.f647o2;
                int i16 = abstractC1093b.f4881H;
                if (iHeight > i16) {
                    rect.top = rect.bottom - i16;
                } else if (iHeight < abstractC1093b.f4893e) {
                    rect2.set(rect);
                    int i17 = rect.bottom;
                    int i18 = this.f647o2.f4893e;
                    rect2.top = i17 - i18;
                    rect.top = i17 - i18;
                } else {
                    rect.top += i12;
                }
            }
        }
        if ((i13 & 4) == 0) {
            int iWidth2 = rect.width() + i11;
            int i19 = this.f645m2;
            if (i19 == 4 || i19 == 2) {
                if (iWidth2 > this.f647o2.m2746h()) {
                    rect.right = this.f647o2.m2746h() + rect.left;
                } else if (iWidth2 <= this.f647o2.m2747j()) {
                    float fM2747j = (i11 - (this.f647o2.m2747j() - rect.width())) * 0.1f;
                    rect2.set(rect);
                    rect2.right = rect.left - this.f647o2.m2747j();
                    rect.right = this.f647o2.m2747j() + rect.left + ((int) fM2747j);
                } else {
                    rect.right += i11;
                }
            }
        }
        if ((i13 & 8) == 0) {
            int iHeight2 = rect.height() + i12;
            int i21 = rect.bottom + i12;
            if (this.f645m2 == 4) {
                FloatingPaneLayout floatingPaneLayout = this.f634a;
                if (i21 > floatingPaneLayout.getHeight()) {
                    rect.bottom = floatingPaneLayout.getHeight();
                    return;
                }
                int i22 = this.f647o2.f4893e;
                if (iHeight2 > i22) {
                    rect.bottom += i12;
                    return;
                }
                float fHeight = (i12 - (i22 - rect.height())) * 0.1f;
                rect2.set(rect);
                int i23 = rect.top;
                int i24 = this.f647o2.f4893e;
                rect2.bottom = i23 - i24;
                rect.bottom = i24 + i23 + ((int) fHeight);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    @Override // android.view.View
    public final void onConfigurationChanged(Configuration newConfig) {
        AbstractC6405j.m14278f(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Configuration configuration = this.f655v2;
        if (configuration.orientation == newConfig.orientation && configuration.screenWidthDp == newConfig.screenWidthDp && configuration.screenHeightDp == newConfig.screenHeightDp) {
            return;
        }
        int i11 = 4;
        C0190b c0190b = new C0190b(4);
        LinkedHashMap linkedHashMap = this.f644l2;
        AbstractC1093b abstractC1093b = (AbstractC1093b) linkedHashMap.get(c0190b);
        boolean z9 = false;
        if (abstractC1093b != null) {
            Context context = getContext();
            AbstractC6405j.m14277e(context, "getContext(...)");
            if (abstractC1093b.mo2753v(context)) {
                z9 = true;
            }
        }
        if (this.f645m2 != 4 || !z9) {
            int i12 = newConfig.orientation;
            if (i12 != 1) {
                i11 = 2;
                if (i12 != 2) {
                    i11 = 1;
                }
            } else {
                i11 = 1;
            }
        }
        Iterator it = linkedHashMap.values().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            FloatingPaneLayout floatingPaneLayout = this.f634a;
            if (!zHasNext) {
                floatingPaneLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0211w(this, i11, newConfig));
                return;
            }
            ((AbstractC1093b) it.next()).mo2755x(floatingPaneLayout);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent event) {
        AbstractC6405j.m14278f(event, "event");
        int action = event.getAction();
        C0468m0 c0468m0 = this.f628P2;
        c0468m0.getClass();
        if (c0468m0.m1376o(event, new C1616a(c0468m0, 0))) {
            AbstractC10659a.m20000a(this, "dragHandlerController onInterceptTouchEvent=" + event.getAction());
            return true;
        }
        if (action == 0) {
            ImageView dragHandlerView = this.f612C2;
            AbstractC6405j.m14277e(dragHandlerView, "dragHandlerView");
            c0468m0.getClass();
            if (C0468m0.m1362n(dragHandlerView, event) || this.f647o2.mo2724D(this, event)) {
                AbstractC10659a.m20000a(this, "shouldIntercept onInterceptTouchEvent " + event.getAction());
                return true;
            }
        }
        return super.onInterceptTouchEvent(event);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        super.onLayout(z9, i11, i12, i13, i14);
        if (z9 && getVisibility() == 0) {
            this.f642j2.mo461k(AbstractC4040a.m11465b(getTranslationX()) + i11, AbstractC4040a.m11465b(getTranslationY()) + i12, AbstractC4040a.m11465b(getTranslationX()) + i13, AbstractC4040a.m11465b(getTranslationY()) + i14);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View target, float f11, float f12, boolean z9) {
        AbstractC6405j.m14278f(target, "target");
        AbstractC10659a.m20000a(this, "onNestedFling velocityX=" + f11 + ", velocityY=" + f12 + ", consumed=" + z9);
        return super.onNestedFling(target, f11, f12, z9);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View target, float f11, float f12) {
        AbstractC6405j.m14278f(target, "target");
        AbstractC10659a.m20000a(this, "onNestedPreFling velocityX=" + f11 + ", velocityY=" + f12);
        return this.f619I2 || super.onNestedPreFling(target, f11, f12);
    }

    @Override // p083d4.InterfaceC3885j
    public final void onNestedPreScroll(View view, int i11, int i12, int[] iArr, int i13) {
        StringBuilder sb2 = new StringBuilder("onNestedPreScroll trackingScroll=");
        sb2.append(this.f619I2);
        sb2.append(" dx=");
        sb2.append(i11);
        sb2.append(" dy=");
        sb2.append(i12);
        sb2.append(" consumed=[");
        sb2.append(iArr[0]);
        sb2.append(ArcCommonLog.TAG_COMMA);
        AbstractC6317a.m14178v(sb2, iArr[1], "] type=", i13, " target=");
        sb2.append(view);
        AbstractC10659a.m20000a(this, sb2.toString());
        if (this.f618H2) {
            if (i12 <= 0 && !((ViewGroup) view).canScrollVertically(-1)) {
                this.f619I2 = true;
                this.f620J2 = 0;
                this.f643k2.m305A(3);
                AbstractC10659a.m20000a(this, "onNestedScroll trackingScroll start");
            }
            this.f618H2 = false;
        }
        if (this.f619I2) {
            iArr[1] = i12;
            int i14 = this.f620J2 + i12;
            this.f620J2 = i14;
            int i15 = -i14;
            AbstractC1093b abstractC1093b = this.f647o2;
            if (!(abstractC1093b instanceof C1092a) || abstractC1093b.f4897j2) {
                return;
            }
            C1092a c1092a = abstractC1093b instanceof C1092a ? (C1092a) abstractC1093b : null;
            if (c1092a != null) {
                Rect currentRect = getCurrentRect();
                m499o(0, i15, 13, currentRect, new Rect());
                AbstractC10659a.m20000a(c1092a, "UpdateDelta delta=" + i15 + "  " + currentRect);
                AbstractC12308ac.m21839c(currentRect, this);
            }
        }
    }

    @Override // p083d4.InterfaceC3885j
    public final void onNestedScroll(View view, int i11, int i12, int i13, int i14, int i15) {
    }

    @Override // p083d4.InterfaceC3885j
    public final void onNestedScrollAccepted(View child, View view, int i11, int i12) {
        AbstractC6405j.m14278f(child, "child");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022  */
    @Override // p083d4.InterfaceC3885j
    public final boolean onStartNestedScroll(View child, View view, int i11, int i12) {
        boolean z9;
        AbstractC6405j.m14278f(child, "child");
        if (this.f621K2) {
            AbstractC1093b abstractC1093b = this.f647o2;
            if (!(abstractC1093b instanceof C1092a) || abstractC1093b.f4897j2 || ((ViewGroup) view).canScrollVertically(-1) || i11 != 2) {
                z9 = false;
            } else {
                z9 = true;
            }
        } else {
            z9 = false;
        }
        this.f618H2 = z9;
        AbstractC10659a.m20000a(this, "onStartNestedScroll startNestedScroll=" + this.f618H2 + " resizeByContentScrollEnabled=" + this.f621K2 + " mode=" + ((Object) C0190b.m462a(this.f645m2)) + " axes=" + i11 + " type=" + i12 + " target=" + view);
        return this.f618H2;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0082  */
    @Override // p083d4.InterfaceC3885j
    public final void onStopNestedScroll(View view, int i11) {
        AbstractC10659a.m20000a(this, "onStopNestedScroll trackingScroll=" + this.f619I2);
        if (this.f619I2) {
            AbstractC1093b abstractC1093b = this.f647o2;
            if (!(abstractC1093b instanceof C1092a) || abstractC1093b.f4897j2) {
                this.f642j2.mo460j(getCurrentRect());
            } else {
                C1092a c1092a = abstractC1093b instanceof C1092a ? (C1092a) abstractC1093b : null;
                if (c1092a != null) {
                    Rect currentRect = getCurrentRect();
                    AbstractC10659a.m20000a(c1092a, "runNestedScrollAnimation " + currentRect);
                    if (c1092a.f4872q2.contains(Integer.valueOf(currentRect.top))) {
                        FloatingPaneLayout floatingPaneLayout = this.f634a;
                        currentRect.top = floatingPaneLayout.getHeight() - c1092a.f4881H;
                        currentRect.bottom = floatingPaneLayout.getHeight();
                        m487p(this, currentRect, 0L, 6);
                        this.f619I2 = false;
                    } else {
                        Integer num = (Integer) c1092a.f4873r2.getLower();
                        if (num == null || num.intValue() > currentRect.top) {
                            this.f642j2.mo460j(getCurrentRect());
                        } else {
                            m488c(currentRect, true);
                            this.f619I2 = false;
                        }
                    }
                } else {
                    this.f642j2.mo460j(getCurrentRect());
                }
            }
            this.f643k2.m305A(1);
        }
        this.f620J2 = 0;
        this.f618H2 = false;
        this.f619I2 = false;
    }

    /* JADX WARN: Code duplicated, block: B:156:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:158:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:159:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:162:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:164:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:167:0x03c7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        int i11;
        int i12;
        Rect rectMo2740r;
        AbstractC6405j.m14278f(event, "event");
        int action = event.getAction();
        if (action == 0) {
            this.f648p2 = event.getRawX();
            this.f649q2 = event.getRawY();
            this.f640h2 = getCurrentRect();
        }
        C0468m0 c0468m0 = this.f628P2;
        c0468m0.getClass();
        boolean zM1376o = c0468m0.m1376o(event, new C1616a(c0468m0, 1));
        C0099k c0099k = this.f643k2;
        if (zM1376o) {
            AbstractC10659a.m20000a(this, "return by dragHandlerController onTouchEvent=" + event.getAction());
            c0099k.m305A(1);
            return true;
        }
        ImageView dragHandlerView = this.f612C2;
        if (action == 0) {
            this.f650r2 = this.f648p2;
            this.f652s2 = this.f649q2;
            this.f653t2 = event.getX();
            event.getY();
            this.f656w2 = this.f647o2.f4897j2;
            AbstractC6405j.m14277e(dragHandlerView, "dragHandlerView");
            c0468m0.getClass();
            if (C0468m0.m1362n(dragHandlerView, event) || this.f647o2.mo2724D(this, event)) {
                this.f647o2.mo2729I(this, event);
                if (c0099k.f267b == 3) {
                    int x2 = (int) event.getX();
                    int y6 = (int) event.getY();
                    this.f622L = 15;
                    int i13 = this.f637d;
                    if (x2 < i13) {
                        this.f622L = 14;
                    }
                    if (x2 > getWidth() - i13) {
                        this.f622L ^= 4;
                    }
                    if (y6 > getHeight() - i13) {
                        this.f622L ^= 8;
                    }
                    if (y6 < i13) {
                        this.f622L ^= 2;
                    }
                    this.f622L |= this.f647o2.mo2738o();
                }
                AbstractC10659a.m20000a(this, "onTouchEvent onInterceptTouchEvent " + event.getAction());
            }
        }
        if (this.f647o2.f4897j2 && this.f625M2.onTouchEvent(event)) {
            this.f647o2.mo2729I(this, event);
            return true;
        }
        if (c0099k.f267b == 1) {
            AbstractC10659a.m20000a(this, "onTouchEvent is consumed in ResultView(STATE_IDLE)");
            return true;
        }
        if (action == 2 && !this.f657x2) {
            float fAbs = Math.abs(event.getRawX() - this.f650r2);
            float f11 = this.f654u2;
            this.f657x2 = fAbs > f11 || Math.abs(event.getRawY() - this.f652s2) > f11;
            AbstractC10659a.m20000a(this, "onTouchEvent Drag Start");
        }
        boolean z9 = this.f657x2;
        C10334f c10334f = this.f627O2;
        ValueAnimator valueAnimator = this.f626N2;
        if (z9) {
            Rect currentRect = getCurrentRect();
            int i14 = c0099k.f267b;
            C3986a c3986a = this.f642j2;
            FloatingPaneLayout floatingPaneLayout = this.f634a;
            if (i14 == 2) {
                AbstractC1093b abstractC1093b = this.f647o2;
                if ((abstractC1093b instanceof C1094c) && !abstractC1093b.f4897j2 && event.getAction() == 2) {
                    if (valueAnimator.isRunning()) {
                        valueAnimator.cancel();
                    }
                    c10334f.m19594a(1.02f, 1.02f);
                }
                int action2 = event.getAction();
                int iM11465b = AbstractC4040a.m11465b(event.getRawX() - this.f650r2);
                int iM11465b2 = AbstractC4040a.m11465b(event.getRawY() - this.f652s2);
                this.f650r2 = event.getRawX();
                this.f652s2 = event.getRawY();
                this.f653t2 = event.getX();
                event.getY();
                AbstractC1093b abstractC1093b2 = this.f647o2;
                if (abstractC1093b2 instanceof C1094c) {
                    ((C1094c) abstractC1093b2).f4904p2 = getLeft();
                    AbstractC1093b abstractC1093b3 = this.f647o2;
                    AbstractC6405j.m14276d(abstractC1093b3, "null cannot be cast to non-null type com.google.android.material.oneui.floatingdock.behavior.FloatingBehavior");
                    ((C1094c) abstractC1093b3).f4905q2 = getTop();
                }
                float x5 = event.getX() + getLeft();
                float y11 = event.getY() + getTop();
                int width = floatingPaneLayout.getWidth();
                int height = floatingPaneLayout.getHeight();
                float width2 = this.f651s * getWidth();
                float height2 = this.f639f * getHeight();
                if (getLayoutDirection() != 1 ? x5 <= width - width2 : x5 >= width2) {
                    i11 = y11 > ((float) height) - height2 ? 1 : 4;
                } else {
                    i11 = 2;
                }
                if (i11 == 4) {
                    rectMo2740r = new Rect();
                    i12 = 1;
                } else {
                    i12 = 1;
                    rectMo2740r = m490e(i11).mo2740r(floatingPaneLayout, true);
                }
                floatingPaneLayout.m3721d(rectMo2740r, (i11 == 4 ? i12 : 0) ^ i12);
                if (i11 != 4 && (action2 == i12 || action2 == 3)) {
                    m485b(this, i11, false, 14);
                    c0099k.m305A(1);
                    floatingPaneLayout.f7131j2 = null;
                    floatingPaneLayout.f7122V1.setVisibility(8);
                    floatingPaneLayout.invalidate();
                    floatingPaneLayout.setWillNotDraw(true);
                } else {
                    currentRect.top += iM11465b2;
                    currentRect.bottom += iM11465b2;
                    currentRect.left += iM11465b;
                    currentRect.right += iM11465b;
                    if (this.f645m2 == 4 && (action2 == 1 || action2 == 3)) {
                        m504u(currentRect);
                    } else {
                        AbstractC12308ac.m21839c(currentRect, this);
                    }
                    c3986a.mo457e(currentRect.left, currentRect.top);
                }
            } else if (i14 == 3) {
                if (this.f645m2 != 4) {
                    currentRect = new Rect(this.f640h2);
                }
                Rect rect = new Rect();
                int action3 = event.getAction();
                Rect rect2 = currentRect;
                m499o((int) (event.getRawX() - this.f648p2), (int) (event.getRawY() - this.f649q2), this.f622L, rect2, rect);
                if (this.f645m2 == 4) {
                    AbstractC1093b abstractC1093b4 = this.f647o2;
                    AbstractC6405j.m14276d(abstractC1093b4, "null cannot be cast to non-null type com.google.android.material.oneui.floatingdock.behavior.FloatingBehavior");
                    C1094c c1094c = (C1094c) abstractC1093b4;
                    rect2.intersect(c1094c.m2757J(floatingPaneLayout));
                    c1094c.f4904p2 = rect2.left;
                    c1094c.f4905q2 = rect2.top;
                    floatingPaneLayout.m3723f(this.f647o2.mo2741t(rect2), false);
                    AbstractC6405j.m14277e(dragHandlerView, "dragHandlerView");
                    if (!C0468m0.m1362n(dragHandlerView, event)) {
                        floatingPaneLayout.m3720c(rect2);
                    }
                } else {
                    AbstractC1093b abstractC1093b5 = this.f647o2;
                    C1092a c1092a = abstractC1093b5 instanceof C1092a ? (C1092a) abstractC1093b5 : null;
                    if (c1092a != null) {
                        if (c1092a.f4897j2) {
                            Object upper = c1092a.f4873r2.getUpper();
                            AbstractC6405j.m14275c(upper);
                            if (((Number) upper).intValue() > rect2.top) {
                                setMinimizeStateAndAlphaAnimation(false);
                            }
                        }
                        Object lower = c1092a.f4873r2.getLower();
                        AbstractC6405j.m14275c(lower);
                        boolean z11 = ((Number) lower).intValue() <= rect2.top;
                        if (z11 != this.f656w2) {
                            this.f656w2 = z11;
                            if (z11) {
                                C3987b.f20750a.m11434a(this, 23);
                            }
                        }
                    }
                    AbstractC12308ac.m21839c(rect2, this);
                }
                if (action3 == 1 || action3 == 3) {
                    floatingPaneLayout.m3720c(null);
                    if (this.f647o2.mo2752u()) {
                        AbstractC1093b abstractC1093b6 = this.f647o2;
                        if (abstractC1093b6 instanceof C1092a) {
                            C1092a c1092a2 = (C1092a) abstractC1093b6;
                            if (c1092a2.f4874s2.contains(Integer.valueOf(rect2.top))) {
                                m491g();
                            } else if (c1092a2.f4873r2.contains(Integer.valueOf(rect2.top))) {
                                m488c(rect2, true);
                            } else if (c1092a2.f4872q2.contains(Integer.valueOf(rect2.top))) {
                                rect2.top = floatingPaneLayout.getHeight() - c1092a2.f4881H;
                                rect2.bottom = floatingPaneLayout.getHeight();
                                m487p(this, rect2, 0L, 6);
                            }
                            if (this.f645m2 == 4) {
                                m487p(this, rect2, 0L, 6);
                            } else if (m493i()) {
                                if ((this.f647o2 instanceof C1095d) || !rect.contains(rect2)) {
                                    c3986a.mo460j(rect2);
                                    this.f647o2.mo2727G(this);
                                } else {
                                    m487p(this, rect, 0L, 6);
                                }
                            }
                        } else if (abstractC1093b6.mo2741t(rect2)) {
                            floatingPaneLayout.m3723f(false, true);
                            m489d(true);
                        } else if (this.f645m2 == 4) {
                            m487p(this, rect2, 0L, 6);
                        } else if (m493i()) {
                            if (this.f647o2 instanceof C1095d) {
                                c3986a.mo460j(rect2);
                                this.f647o2.mo2727G(this);
                            } else {
                                c3986a.mo460j(rect2);
                                this.f647o2.mo2727G(this);
                            }
                        }
                    } else if (this.f645m2 == 4) {
                        m487p(this, rect2, 0L, 6);
                    } else if (m493i()) {
                        if (this.f647o2 instanceof C1095d) {
                            c3986a.mo460j(rect2);
                            this.f647o2.mo2727G(this);
                        } else {
                            c3986a.mo460j(rect2);
                            this.f647o2.mo2727G(this);
                        }
                    }
                }
            }
        }
        this.f647o2.mo2729I(this, event);
        if (action != 1 && action != 3) {
            return true;
        }
        this.f657x2 = false;
        this.f656w2 = false;
        if (valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        c10334f.m19594a(1.0f, 1.0f);
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i11) {
        AbstractC6405j.m14278f(changedView, "changedView");
        super.onVisibilityChanged(changedView, i11);
        this.f642j2.onVisibilityChanged(i11);
    }

    /* JADX INFO: renamed from: q */
    public final void m500q() {
        AnimatorSet animatorSet = this.f631R2;
        if (animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.f630Q2;
        if (animatorSet2.isRunning()) {
            animatorSet2.cancel();
        }
        FrameLayout frameLayout = this.f611B2;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(0);
        animatorSet2.start();
    }

    /* JADX INFO: renamed from: r */
    public final void m501r() {
        AnimatorSet animatorSet = this.f630Q2;
        if (animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.f631R2;
        if (animatorSet2.isRunning()) {
            animatorSet2.cancel();
        }
        FrameLayout frameLayout = this.f610A2;
        frameLayout.setVisibility(0);
        frameLayout.setAlpha(0.0f);
        animatorSet2.start();
    }

    /* JADX INFO: renamed from: s */
    public final void m502s() {
        if (this.f647o2.mo2728H(this)) {
            setMinimizeStateAndAlphaAnimation(this.f647o2.f4897j2);
        }
    }

    /* JADX INFO: renamed from: setAllowedMode-J5JjPLc$material_release, reason: not valid java name */
    public final void m22712setAllowedModeJ5JjPLc$material_release(int i11) {
        this.f646n2 = i11;
    }

    public final void setBottomModeElevationEnabled$material_release(boolean z9) {
        AbstractC1093b abstractC1093bM490e = m490e(1);
        C1092a c1092a = abstractC1093bM490e instanceof C1092a ? (C1092a) abstractC1093bM490e : null;
        if (c1092a != null) {
            c1092a.f4879x2 = z9;
        }
        AbstractC1093b abstractC1093b = this.f647o2;
        if (abstractC1093b instanceof C1092a) {
            setElevation(((C1092a) abstractC1093b).f4879x2 ? this.f638e : 0.0f);
        }
    }

    public final void setBottomModeTopRoundedCornerEnabled$material_release(boolean z9) {
        AbstractC1093b abstractC1093bM490e = m490e(1);
        C1092a c1092a = abstractC1093bM490e instanceof C1092a ? (C1092a) abstractC1093bM490e : null;
        if (c1092a != null) {
            c1092a.f4878w2 = z9;
        }
        AbstractC1093b abstractC1093b = this.f647o2;
        if (abstractC1093b instanceof C1092a) {
            setBackgroundResource(abstractC1093b.mo2730a());
            AbstractC1093b abstractC1093b2 = this.f647o2;
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.sesl_floating_pane_background_divider_size);
            View dividerView = this.f613D2;
            AbstractC6405j.m14277e(dividerView, "dividerView");
            abstractC1093b2.mo2726F(dividerView, dimensionPixelSize);
        }
    }

    public final void setContentView(View view) {
        AbstractC6405j.m14278f(view, "view");
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        FrameLayout frameLayout = this.f610A2;
        if (frameLayout.getChildCount() != 0) {
            frameLayout.removeAllViews();
        }
        frameLayout.addView(view, layoutParams);
    }

    public final void setMinimizeBottomInset(int i11) {
        Object obj = this.f644l2.get(new C0190b(1));
        C1092a c1092a = obj instanceof C1092a ? (C1092a) obj : null;
        if (c1092a == null) {
            return;
        }
        c1092a.f4876u2 = i11;
        FloatingPaneLayout floatingPaneLayout = this.f634a;
        c1092a.mo2725E(floatingPaneLayout);
        if (AbstractC6405j.m14274b(this.f647o2, c1092a) && m493i()) {
            AbstractC12308ac.m21839c(c1092a.mo2740r(floatingPaneLayout, true), this);
        }
    }

    public final void setMinimizeView(View view) {
        AbstractC6405j.m14278f(view, "view");
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        FrameLayout frameLayout = this.f611B2;
        if (frameLayout.getChildCount() != 0) {
            frameLayout.removeAllViews();
        }
        this.f616G2 = true;
        frameLayout.addView(view, layoutParams);
        this.f614E2 = m486f(frameLayout);
    }

    public final void setResizeByContentScrollEnabled(boolean z9) {
        this.f621K2 = z9;
    }

    @Override // android.view.View
    public void setTranslationX(float f11) {
        boolean z9 = getTranslationX() == f11;
        super.setTranslationX(f11);
        if (z9 || getVisibility() != 0 || getCurrentRect().isEmpty()) {
            return;
        }
        this.f642j2.mo461k(AbstractC4040a.m11465b(f11) + getLeft(), AbstractC4040a.m11465b(getTranslationY()) + getTop(), AbstractC4040a.m11465b(f11) + getRight(), AbstractC4040a.m11465b(getTranslationY()) + getBottom());
    }

    @Override // android.view.View
    public void setTranslationY(float f11) {
        boolean z9 = getTranslationY() == f11;
        super.setTranslationY(f11);
        if (z9 || getVisibility() != 0 || getCurrentRect().isEmpty()) {
            return;
        }
        this.f642j2.mo461k(AbstractC4040a.m11465b(getTranslationX()) + getLeft(), AbstractC4040a.m11465b(f11) + getTop(), AbstractC4040a.m11465b(getTranslationX()) + getRight(), AbstractC4040a.m11465b(f11) + getBottom());
    }

    /* JADX INFO: renamed from: t */
    public final void m503t(AbstractC1093b abstractC1093b) {
        boolean z9 = abstractC1093b instanceof C1092a;
        float f11 = 0.0f;
        float f12 = this.f638e;
        if (!z9 ? !(abstractC1093b instanceof C1095d) : ((C1092a) abstractC1093b).f4879x2) {
            f11 = f12;
        }
        setElevation(f11);
        setBackgroundResource(abstractC1093b.mo2730a());
        if (abstractC1093b instanceof C1094c) {
            Context context = getContext();
            AbstractC6405j.m14277e(context, "getContext(...)");
            AbstractC12614rd.m22143a(this, context, abstractC1093b.f4897j2 ? getResources().getDimension(R.dimen.sesl_floating_pane_minimized_background_corner_radius) : getResources().getDimension(R.dimen.sesl_floating_pane_background_corner_radius), AbstractC11782k8.m21089a(getContext()));
        } else {
            setForeground(null);
        }
        Context context2 = getContext();
        AbstractC6405j.m14277e(context2, "getContext(...)");
        this.f612C2.setVisibility((AbstractC10276u6.m19542a(context2) && (abstractC1093b instanceof C1095d)) ? 8 : 0);
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.sesl_floating_pane_background_divider_size);
        View dividerView = this.f613D2;
        AbstractC6405j.m14277e(dividerView, "dividerView");
        abstractC1093b.mo2726F(dividerView, dimensionPixelSize);
    }

    /* JADX INFO: renamed from: u */
    public final void m504u(Rect rect) {
        AbstractC1093b abstractC1093b = this.f647o2;
        C1094c c1094c = abstractC1093b instanceof C1094c ? (C1094c) abstractC1093b : null;
        if (c1094c != null) {
            if (AbstractC12755zb.m22256a(rect, c1094c.m2757J(this.f634a))) {
                m487p(this, rect, 0L, 2);
            } else {
                AbstractC12308ac.m21839c(rect, this);
            }
        }
    }

    @Override // p083d4.InterfaceC3888k
    public final void onNestedScroll(View view, int i11, int i12, int i13, int i14, int i15, int[] iArr) {
    }
}
