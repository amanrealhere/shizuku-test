package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.provider.Settings;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.Display;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.ScrollFeedbackProvider;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import android.widget.TextView;
import androidx.appcompat.graphics.drawable.SeslRecoilDrawable;
import androidx.collection.LongSparseArray;
import androidx.core.oneui.graphics.drawable.SeslStrokeDrawable;
import androidx.core.widget.InterfaceC0322j0;
import androidx.core.widget.NestedScrollView;
import androidx.preference.PreferenceViewHolder;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import h00.AbstractC5233d0;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p044c4.C1543n;
import p081d2.C3814x1;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3883i0;
import p083d4.AbstractC3886j0;
import p083d4.AbstractC3892l0;
import p083d4.AbstractC3898n0;
import p083d4.AbstractC3906r;
import p083d4.C3864c;
import p083d4.C3882i;
import p083d4.C3896m1;
import p083d4.C3900o;
import p083d4.InterfaceC3879h;
import p083d4.InterfaceC3885j;
import p115e8.C4206c;
import p125eo.AbstractC4283f;
import p143f9.C4679l;
import p144fa.C4708o;
import p144fa.C4716w;
import p184h4.InterpolatorC5311c;
import p20.C8114d;
import p205i.C5543b;
import p257k3.AbstractC6317a;
import p301m3.C7141d;
import p303m5.C7190u;
import p334o2.C7783n;
import p337o5.AbstractC7818a;
import p367p5.AbstractC8124a0;
import p367p5.AbstractC8125b;
import p367p5.AbstractC8126b0;
import p367p5.AbstractC8130d0;
import p367p5.AbstractC8132e0;
import p367p5.AbstractC8146l0;
import p367p5.C8123a;
import p367p5.C8134f0;
import p367p5.C8144k0;
import p367p5.C8145l;
import p367p5.C8150n0;
import p367p5.C8159s;
import p367p5.C8164u0;
import p367p5.C8167w;
import p367p5.C8168w0;
import p367p5.EnumC8136g0;
import p367p5.InterfaceC8138h0;
import p367p5.InterfaceC8142j0;
import p367p5.InterfaceC8152o0;
import p367p5.InterfaceC8171z;
import p367p5.RunnableC8169x;
import p416r6.C8902h;
import p416r6.C8910p;
import p436s.C9361d;
import p468u3.AbstractC10017a;
import p474u9.AbstractC10141h8;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10236q6;
import p545x9.AbstractC11771j9;
import p545x9.AbstractC11804m6;
import p546xa.C12004u;
import p573y3.C12263a;
import p578y9.AbstractC12451ib;
import p578y9.AbstractC12521ma;
import p578y9.AbstractC12522mb;
import p600z.C12938f0;
import za.C13072c;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements InterfaceC3879h, InterfaceC0322j0 {

    /* JADX INFO: renamed from: E5 */
    public static final Class[] f2670E5;

    /* JADX INFO: renamed from: F5 */
    public static final InterpolatorC5311c f2671F5;

    /* JADX INFO: renamed from: G5 */
    public static final C8144k0 f2672G5;

    /* JADX INFO: renamed from: x5 */
    public static boolean f2673x5 = false;

    /* JADX INFO: renamed from: y5 */
    public static boolean f2674y5 = false;

    /* JADX INFO: renamed from: A2 */
    public boolean f2676A2;

    /* JADX INFO: renamed from: A3 */
    public int f2677A3;

    /* JADX INFO: renamed from: A4 */
    public int f2678A4;

    /* JADX INFO: renamed from: B2 */
    public int f2679B2;

    /* JADX INFO: renamed from: B3 */
    public boolean f2680B3;

    /* JADX INFO: renamed from: B4 */
    public boolean f2681B4;

    /* JADX INFO: renamed from: C2 */
    public int f2682C2;

    /* JADX INFO: renamed from: C3 */
    public boolean f2683C3;

    /* JADX INFO: renamed from: C4 */
    public boolean f2684C4;

    /* JADX INFO: renamed from: D2 */
    public AbstractC8124a0 f2685D2;

    /* JADX INFO: renamed from: D3 */
    public int f2686D3;

    /* JADX INFO: renamed from: D4 */
    public boolean f2687D4;

    /* JADX INFO: renamed from: E2 */
    public EdgeEffect f2688E2;

    /* JADX INFO: renamed from: E3 */
    public int f2689E3;

    /* JADX INFO: renamed from: E4 */
    public boolean f2690E4;

    /* JADX INFO: renamed from: F2 */
    public EdgeEffect f2691F2;

    /* JADX INFO: renamed from: F3 */
    public float f2692F3;

    /* JADX INFO: renamed from: F4 */
    public boolean f2693F4;

    /* JADX INFO: renamed from: G2 */
    public EdgeEffect f2694G2;

    /* JADX INFO: renamed from: G3 */
    public final C4716w f2695G3;

    /* JADX INFO: renamed from: G4 */
    public int f2696G4;

    /* JADX INFO: renamed from: H */
    public final C0611o0 f2697H;

    /* JADX INFO: renamed from: H2 */
    public EdgeEffect f2698H2;

    /* JADX INFO: renamed from: H3 */
    public final int[] f2699H3;

    /* JADX INFO: renamed from: H4 */
    public final int[] f2700H4;

    /* JADX INFO: renamed from: I2 */
    public AbstractC0585b0 f2701I2;

    /* JADX INFO: renamed from: I3 */
    public final int f2702I3;

    /* JADX INFO: renamed from: I4 */
    public long f2703I4;

    /* JADX INFO: renamed from: J2 */
    public int f2704J2;

    /* JADX INFO: renamed from: J3 */
    public final int f2705J3;

    /* JADX INFO: renamed from: J4 */
    public long f2706J4;

    /* JADX INFO: renamed from: K2 */
    public int f2707K2;

    /* JADX INFO: renamed from: K3 */
    public int f2708K3;

    /* JADX INFO: renamed from: K4 */
    public final long f2709K4;

    /* JADX INFO: renamed from: L */
    public boolean f2710L;

    /* JADX INFO: renamed from: L2 */
    public VelocityTracker f2711L2;

    /* JADX INFO: renamed from: L3 */
    public final boolean f2712L3;

    /* JADX INFO: renamed from: L4 */
    public final long f2713L4;

    /* JADX INFO: renamed from: M */
    public final RunnableC8169x f2714M;

    /* JADX INFO: renamed from: M2 */
    public int f2715M2;

    /* JADX INFO: renamed from: M3 */
    public boolean f2716M3;

    /* JADX INFO: renamed from: M4 */
    public long f2717M4;

    /* JADX INFO: renamed from: N2 */
    public int f2718N2;

    /* JADX INFO: renamed from: N3 */
    public boolean f2719N3;

    /* JADX INFO: renamed from: N4 */
    public int f2720N4;

    /* JADX INFO: renamed from: O2 */
    public int f2721O2;

    /* JADX INFO: renamed from: O3 */
    public boolean f2722O3;

    /* JADX INFO: renamed from: O4 */
    public boolean f2723O4;

    /* JADX INFO: renamed from: P2 */
    public int f2724P2;

    /* JADX INFO: renamed from: P3 */
    public ArrayList f2725P3;

    /* JADX INFO: renamed from: P4 */
    public boolean f2726P4;

    /* JADX INFO: renamed from: Q */
    public final Rect f2727Q;

    /* JADX INFO: renamed from: Q2 */
    public int f2728Q2;

    /* JADX INFO: renamed from: Q3 */
    public final boolean f2729Q3;

    /* JADX INFO: renamed from: Q4 */
    public int f2730Q4;

    /* JADX INFO: renamed from: R2 */
    public AbstractC8130d0 f2731R2;

    /* JADX INFO: renamed from: R3 */
    public int f2732R3;

    /* JADX INFO: renamed from: R4 */
    public boolean f2733R4;

    /* JADX INFO: renamed from: S2 */
    public final int f2734S2;

    /* JADX INFO: renamed from: S3 */
    public int f2735S3;

    /* JADX INFO: renamed from: S4 */
    public final boolean f2736S4;

    /* JADX INFO: renamed from: T2 */
    public final int f2737T2;

    /* JADX INFO: renamed from: T3 */
    public int f2738T3;

    /* JADX INFO: renamed from: T4 */
    public boolean f2739T4;

    /* JADX INFO: renamed from: U2 */
    public final float f2740U2;

    /* JADX INFO: renamed from: U3 */
    public int f2741U3;

    /* JADX INFO: renamed from: U4 */
    public boolean f2742U4;

    /* JADX INFO: renamed from: V1 */
    public final Rect f2743V1;

    /* JADX INFO: renamed from: V2 */
    public final float f2744V2;

    /* JADX INFO: renamed from: V3 */
    public int f2745V3;

    /* JADX INFO: renamed from: V4 */
    public int f2746V4;

    /* JADX INFO: renamed from: W2 */
    public boolean f2747W2;

    /* JADX INFO: renamed from: W3 */
    public int f2748W3;

    /* JADX INFO: renamed from: W4 */
    public int f2749W4;

    /* JADX INFO: renamed from: X2 */
    public final RunnableC0605l0 f2750X2;

    /* JADX INFO: renamed from: X3 */
    public View f2751X3;

    /* JADX INFO: renamed from: X4 */
    public final int f2752X4;

    /* JADX INFO: renamed from: Y2 */
    public RunnableC0614r f2753Y2;

    /* JADX INFO: renamed from: Y3 */
    public int f2754Y3;

    /* JADX INFO: renamed from: Y4 */
    public final int f2755Y4;

    /* JADX INFO: renamed from: Z2 */
    public final C0613q f2756Z2;

    /* JADX INFO: renamed from: Z3 */
    public int f2757Z3;

    /* JADX INFO: renamed from: Z4 */
    public final Rect f2758Z4;

    /* JADX INFO: renamed from: a */
    public boolean f2759a;

    /* JADX INFO: renamed from: a3 */
    public final C0603k0 f2760a3;

    /* JADX INFO: renamed from: a4 */
    public final Drawable f2761a4;

    /* JADX INFO: renamed from: a5 */
    public final Rect f2762a5;

    /* JADX INFO: renamed from: b */
    public final float f2763b;

    /* JADX INFO: renamed from: b3 */
    public AbstractC8132e0 f2764b3;

    /* JADX INFO: renamed from: b4 */
    public final Rect f2765b4;

    /* JADX INFO: renamed from: b5 */
    public boolean f2766b5;

    /* JADX INFO: renamed from: c */
    public final C0601j0 f2767c;

    /* JADX INFO: renamed from: c3 */
    public ArrayList f2768c3;

    /* JADX INFO: renamed from: c4 */
    public int f2769c4;

    /* JADX INFO: renamed from: c5 */
    public int f2770c5;

    /* JADX INFO: renamed from: d */
    public final C0597h0 f2771d;

    /* JADX INFO: renamed from: d3 */
    public boolean f2772d3;

    /* JADX INFO: renamed from: d4 */
    public int f2773d4;

    /* JADX INFO: renamed from: d5 */
    public final int f2774d5;

    /* JADX INFO: renamed from: e */
    public C8134f0 f2775e;

    /* JADX INFO: renamed from: e3 */
    public boolean f2776e3;

    /* JADX INFO: renamed from: e4 */
    public int f2777e4;

    /* JADX INFO: renamed from: e5 */
    public final int f2778e5;

    /* JADX INFO: renamed from: f */
    public final C0582a f2779f;

    /* JADX INFO: renamed from: f3 */
    public final C0587c0 f2780f3;

    /* JADX INFO: renamed from: f4 */
    public boolean f2781f4;

    /* JADX INFO: renamed from: f5 */
    public boolean f2782f5;

    /* JADX INFO: renamed from: g3 */
    public boolean f2783g3;

    /* JADX INFO: renamed from: g4 */
    public boolean f2784g4;

    /* JADX INFO: renamed from: g5 */
    public final C4206c f2785g5;

    /* JADX INFO: renamed from: h2 */
    public final RectF f2786h2;

    /* JADX INFO: renamed from: h3 */
    public C8150n0 f2787h3;

    /* JADX INFO: renamed from: h4 */
    public boolean f2788h4;

    /* JADX INFO: renamed from: h5 */
    public final C4679l f2789h5;

    /* JADX INFO: renamed from: i2 */
    public Adapter f2790i2;

    /* JADX INFO: renamed from: i3 */
    public final int[] f2791i3;

    /* JADX INFO: renamed from: i4 */
    public boolean f2792i4;

    /* JADX INFO: renamed from: i5 */
    public final boolean f2793i5;

    /* JADX INFO: renamed from: j2 */
    public AbstractC0589d0 f2794j2;

    /* JADX INFO: renamed from: j3 */
    public C3882i f2795j3;

    /* JADX INFO: renamed from: j4 */
    public boolean f2796j4;

    /* JADX INFO: renamed from: j5 */
    public final HandlerC0621y f2797j5;

    /* JADX INFO: renamed from: k2 */
    public final ArrayList f2798k2;

    /* JADX INFO: renamed from: k3 */
    public final int[] f2799k3;

    /* JADX INFO: renamed from: k4 */
    public final int f2800k4;

    /* JADX INFO: renamed from: k5 */
    public final ArrayList f2801k5;

    /* JADX INFO: renamed from: l2 */
    public final ArrayList f2802l2;

    /* JADX INFO: renamed from: l3 */
    public final int[] f2803l3;

    /* JADX INFO: renamed from: l4 */
    public boolean f2804l4;

    /* JADX INFO: renamed from: l5 */
    public final RunnableC8169x f2805l5;

    /* JADX INFO: renamed from: m2 */
    public final ArrayList f2806m2;

    /* JADX INFO: renamed from: m3 */
    public final int[] f2807m3;

    /* JADX INFO: renamed from: m4 */
    public boolean f2808m4;

    /* JADX INFO: renamed from: m5 */
    public boolean f2809m5;

    /* JADX INFO: renamed from: n2 */
    public C8145l f2810n2;

    /* JADX INFO: renamed from: n3 */
    public final Context f2811n3;

    /* JADX INFO: renamed from: n4 */
    public boolean f2812n4;

    /* JADX INFO: renamed from: n5 */
    public int f2813n5;

    /* JADX INFO: renamed from: o2 */
    public boolean f2814o2;

    /* JADX INFO: renamed from: o3 */
    public C7783n f2815o3;

    /* JADX INFO: renamed from: o4 */
    public int f2816o4;

    /* JADX INFO: renamed from: o5 */
    public int f2817o5;

    /* JADX INFO: renamed from: p2 */
    public boolean f2818p2;

    /* JADX INFO: renamed from: p3 */
    public boolean f2819p3;

    /* JADX INFO: renamed from: p4 */
    public int f2820p4;

    /* JADX INFO: renamed from: p5 */
    public final boolean f2821p5;

    /* JADX INFO: renamed from: q2 */
    public boolean f2822q2;

    /* JADX INFO: renamed from: q3 */
    public boolean f2823q3;

    /* JADX INFO: renamed from: q4 */
    public int f2824q4;

    /* JADX INFO: renamed from: q5 */
    public final C0622z f2825q5;

    /* JADX INFO: renamed from: r2 */
    public int f2826r2;

    /* JADX INFO: renamed from: r3 */
    public float f2827r3;

    /* JADX INFO: renamed from: r4 */
    public final Paint f2828r4;

    /* JADX INFO: renamed from: r5 */
    public final C3864c f2829r5;

    /* JADX INFO: renamed from: s */
    public final C0588d f2830s;

    /* JADX INFO: renamed from: s2 */
    public boolean f2831s2;

    /* JADX INFO: renamed from: s3 */
    public boolean f2832s3;

    /* JADX INFO: renamed from: s4 */
    public final C9361d f2833s4;

    /* JADX INFO: renamed from: s5 */
    public C3900o f2834s5;

    /* JADX INFO: renamed from: t2 */
    public boolean f2835t2;

    /* JADX INFO: renamed from: t3 */
    public ValueAnimator f2836t3;

    /* JADX INFO: renamed from: t4 */
    public int f2837t4;

    /* JADX INFO: renamed from: t5 */
    public boolean f2838t5;

    /* JADX INFO: renamed from: u2 */
    public boolean f2839u2;

    /* JADX INFO: renamed from: u3 */
    public boolean f2840u3;

    /* JADX INFO: renamed from: u4 */
    public int f2841u4;

    /* JADX INFO: renamed from: u5 */
    public Rect f2842u5;

    /* JADX INFO: renamed from: v2 */
    public int f2843v2;

    /* JADX INFO: renamed from: v3 */
    public boolean f2844v3;

    /* JADX INFO: renamed from: v4 */
    public boolean f2845v4;

    /* JADX INFO: renamed from: v5 */
    public final boolean f2846v5;

    /* JADX INFO: renamed from: w2 */
    public boolean f2847w2;

    /* JADX INFO: renamed from: w3 */
    public int f2848w3;

    /* JADX INFO: renamed from: w4 */
    public float[][] f2849w4;

    /* JADX INFO: renamed from: w5 */
    public final boolean f2850w5;

    /* JADX INFO: renamed from: x2 */
    public final AccessibilityManager f2851x2;

    /* JADX INFO: renamed from: x3 */
    public boolean f2852x3;

    /* JADX INFO: renamed from: x4 */
    public final C1543n f2853x4;

    /* JADX INFO: renamed from: y2 */
    public ArrayList f2854y2;

    /* JADX INFO: renamed from: y3 */
    public boolean f2855y3;

    /* JADX INFO: renamed from: y4 */
    public final C0620x f2856y4;

    /* JADX INFO: renamed from: z2 */
    public boolean f2857z2;

    /* JADX INFO: renamed from: z3 */
    public boolean f2858z3;

    /* JADX INFO: renamed from: z4 */
    public int f2859z4;

    /* JADX INFO: renamed from: z5 */
    public static final int[] f2675z5 = {R.attr.nestedScrollingEnabled};

    /* JADX INFO: renamed from: A5 */
    public static final float f2666A5 = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: B5 */
    public static final boolean f2667B5 = true;

    /* JADX INFO: renamed from: C5 */
    public static final boolean f2668C5 = true;

    /* JADX INFO: renamed from: D5 */
    public static final float f2669D5 = 10.0f;

    public static class AdapterDataObservable extends Observable {
        /* JADX INFO: renamed from: a */
        public final boolean m1851a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        /* JADX INFO: renamed from: b */
        public final void m1852b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).mo1858a();
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m1853c(int i11, int i12) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).mo1862e(i11, i12);
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m1854d(int i11, int i12, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).mo1860c(i11, i12, obj);
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m1855e(int i11, int i12) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).mo1861d(i11, i12);
            }
        }

        /* JADX INFO: renamed from: f */
        public final void m1856f(int i11, int i12) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).mo1863f(i11, i12);
            }
        }

        /* JADX INFO: renamed from: g */
        public final void m1857g() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).mo1864g();
            }
        }
    }

    public static abstract class AdapterDataObserver {
        /* JADX INFO: renamed from: a */
        public void mo1858a() {
        }

        /* JADX INFO: renamed from: b */
        public void mo1859b() {
        }

        /* JADX INFO: renamed from: c */
        public void mo1860c(int i11, int i12, Object obj) {
            mo1859b();
        }

        /* JADX INFO: renamed from: d */
        public void mo1861d(int i11, int i12) {
        }

        /* JADX INFO: renamed from: e */
        public void mo1862e(int i11, int i12) {
        }

        /* JADX INFO: renamed from: f */
        public void mo1863f(int i11, int i12) {
        }

        /* JADX INFO: renamed from: g */
        public void mo1864g() {
        }
    }

    public static abstract class ViewHolder {

        /* JADX INFO: renamed from: u */
        public static final List f2860u = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: a */
        public final View f2861a;

        /* JADX INFO: renamed from: b */
        public WeakReference f2862b;

        /* JADX INFO: renamed from: j */
        public int f2870j;

        /* JADX INFO: renamed from: r */
        public RecyclerView f2878r;

        /* JADX INFO: renamed from: s */
        public Adapter f2879s;

        /* JADX INFO: renamed from: c */
        public int f2863c = -1;

        /* JADX INFO: renamed from: d */
        public int f2864d = -1;

        /* JADX INFO: renamed from: e */
        public long f2865e = -1;

        /* JADX INFO: renamed from: f */
        public int f2866f = -1;

        /* JADX INFO: renamed from: g */
        public int f2867g = -1;

        /* JADX INFO: renamed from: h */
        public ViewHolder f2868h = null;

        /* JADX INFO: renamed from: i */
        public ViewHolder f2869i = null;

        /* JADX INFO: renamed from: k */
        public ArrayList f2871k = null;

        /* JADX INFO: renamed from: l */
        public List f2872l = null;

        /* JADX INFO: renamed from: m */
        public int f2873m = 0;

        /* JADX INFO: renamed from: n */
        public C0597h0 f2874n = null;

        /* JADX INFO: renamed from: o */
        public boolean f2875o = false;

        /* JADX INFO: renamed from: p */
        public int f2876p = 0;

        /* JADX INFO: renamed from: q */
        public int f2877q = -1;

        /* JADX INFO: renamed from: t */
        public boolean f2880t = true;

        public ViewHolder(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.f2861a = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m1865a(int i11) {
            this.f2870j = i11 | this.f2870j;
        }

        /* JADX INFO: renamed from: b */
        public final int m1866b() {
            int i11 = this.f2867g;
            return i11 == -1 ? this.f2863c : i11;
        }

        /* JADX INFO: renamed from: c */
        public final List m1867c() {
            ArrayList arrayList;
            return ((this.f2870j & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 || (arrayList = this.f2871k) == null || arrayList.size() == 0) ? f2860u : this.f2872l;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m1868d() {
            View view = this.f2861a;
            return (view.getParent() == null || view.getParent() == this.f2878r) ? false : true;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m1869e() {
            return (this.f2870j & 1) != 0;
        }

        /* JADX INFO: renamed from: f */
        public final boolean m1870f() {
            return (this.f2870j & 4) != 0;
        }

        /* JADX INFO: renamed from: g */
        public final boolean m1871g() {
            if ((this.f2870j & 16) != 0) {
                return false;
            }
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            return !this.f2861a.hasTransientState();
        }

        /* JADX INFO: renamed from: h */
        public final boolean m1872h() {
            return (this.f2870j & 8) != 0;
        }

        /* JADX INFO: renamed from: i */
        public final boolean m1873i() {
            return this.f2874n != null;
        }

        /* JADX INFO: renamed from: j */
        public final boolean m1874j() {
            return (this.f2870j & 256) != 0;
        }

        /* JADX INFO: renamed from: k */
        public final boolean m1875k() {
            return (this.f2870j & 2) != 0;
        }

        /* JADX INFO: renamed from: l */
        public final void m1876l(int i11, boolean z9) {
            if (this.f2864d == -1) {
                this.f2864d = this.f2863c;
            }
            if (this.f2867g == -1) {
                this.f2867g = this.f2863c;
            }
            if (z9) {
                this.f2867g += i11;
            }
            this.f2863c += i11;
            View view = this.f2861a;
            if (view.getLayoutParams() != null) {
                ((C0591e0) view.getLayoutParams()).f2948c = true;
            }
        }

        /* JADX INFO: renamed from: m */
        public final void m1877m() {
            if (RecyclerView.f2673x5 && m1874j()) {
                throw new IllegalStateException("Attempting to reset temp-detached ViewHolder: " + this + ". ViewHolders should be fully detached before resetting.");
            }
            this.f2870j = 0;
            this.f2863c = -1;
            this.f2864d = -1;
            this.f2865e = -1L;
            this.f2867g = -1;
            this.f2873m = 0;
            this.f2868h = null;
            this.f2869i = null;
            ArrayList arrayList = this.f2871k;
            if (arrayList != null) {
                arrayList.clear();
            }
            this.f2870j &= -1025;
            this.f2876p = 0;
            this.f2877q = -1;
            RecyclerView.m1766o(this);
        }

        /* JADX INFO: renamed from: n */
        public final void m1878n(boolean z9) {
            int i11 = this.f2873m;
            int i12 = z9 ? i11 - 1 : i11 + 1;
            this.f2873m = i12;
            if (i12 < 0) {
                this.f2873m = 0;
                if (RecyclerView.f2673x5) {
                    throw new RuntimeException("isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                }
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            } else if (!z9 && i12 == 1) {
                this.f2870j |= 16;
            } else if (z9 && i12 == 0) {
                this.f2870j &= -17;
            }
            if (RecyclerView.f2674y5) {
                Log.d("SeslRecyclerView", "setIsRecyclable val:" + z9 + ":" + this);
            }
        }

        /* JADX INFO: renamed from: o */
        public final boolean m1879o() {
            return (this.f2870j & 128) != 0;
        }

        /* JADX INFO: renamed from: p */
        public final boolean m1880p() {
            return (this.f2870j & 32) != 0;
        }

        public final String toString() {
            StringBuilder sbM8500q = AbstractC2834b.m8500q(getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName(), "{");
            sbM8500q.append(Integer.toHexString(hashCode()));
            sbM8500q.append(" position=");
            sbM8500q.append(this.f2863c);
            sbM8500q.append(" id=");
            sbM8500q.append(this.f2865e);
            sbM8500q.append(", oldPos=");
            sbM8500q.append(this.f2864d);
            sbM8500q.append(", pLpos:");
            sbM8500q.append(this.f2867g);
            StringBuilder sb2 = new StringBuilder(sbM8500q.toString());
            if (m1873i()) {
                sb2.append(" scrap ");
                sb2.append(this.f2875o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (m1870f()) {
                sb2.append(" invalid");
            }
            if (!m1869e()) {
                sb2.append(" unbound");
            }
            if ((this.f2870j & 2) != 0) {
                sb2.append(" update");
            }
            if (m1872h()) {
                sb2.append(" removed");
            }
            if (m1879o()) {
                sb2.append(" ignored");
            }
            if (m1874j()) {
                sb2.append(" tmpDetached");
            }
            if (!m1871g()) {
                sb2.append(" not recyclable(" + this.f2873m + ")");
            }
            if ((this.f2870j & 512) != 0 || m1870f()) {
                sb2.append(" undefined adapter position");
            }
            if (this.f2861a.getParent() == null) {
                sb2.append(" no parent");
            }
            sb2.append(ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
            return sb2.toString();
        }
    }

    static {
        Class cls = Integer.TYPE;
        f2670E5 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        new LinearInterpolator();
        f2671F5 = new InterpolatorC5311c(1);
        f2672G5 = new C8144k0();
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: I */
    public static View m1754I(View view) {
        if (view.isAccessibilityFocused()) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
            View viewM1754I = m1754I(viewGroup.getChildAt(i11));
            if (viewM1754I != null) {
                return viewM1754I;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Q */
    public static RecyclerView m1755Q(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            RecyclerView recyclerViewM1755Q = m1755Q(viewGroup.getChildAt(i11));
            if (recyclerViewM1755Q != null) {
                return recyclerViewM1755Q;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: W */
    public static int m1756W(View view) {
        RecyclerView recyclerView;
        ViewHolder viewHolderM1758Z = m1758Z(view);
        if (viewHolderM1758Z == null || (recyclerView = viewHolderM1758Z.f2878r) == null) {
            return -1;
        }
        return recyclerView.m1805U(viewHolderM1758Z);
    }

    /* JADX INFO: renamed from: X */
    public static int m1757X(View view) {
        ViewHolder viewHolderM1758Z = m1758Z(view);
        if (viewHolderM1758Z != null) {
            return viewHolderM1758Z.m1866b();
        }
        return -1;
    }

    /* JADX INFO: renamed from: Z */
    public static ViewHolder m1758Z(View view) {
        if (view == null) {
            return null;
        }
        return ((C0591e0) view.getLayoutParams()).f2946a;
    }

    /* JADX INFO: renamed from: a0 */
    public static void m1760a0(Rect rect, View view) {
        C0591e0 c0591e0 = (C0591e0) view.getLayoutParams();
        Rect rect2 = c0591e0.f2947b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) c0591e0).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) c0591e0).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) c0591e0).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) c0591e0).bottomMargin);
    }

    private Rect getEffectiveAvailableBounds() {
        int i11;
        int i12;
        C1543n c1543n = this.f2853x4;
        int i13 = c1543n.f6259E;
        if (i13 < 0) {
            i13 = c1543n.f6288t ? c1543n.f6266L.f6239b : c1543n.f6265K.f6239b;
        }
        int i14 = c1543n.f6260F;
        if (i14 < 0) {
            i14 = c1543n.f6289u ? c1543n.f6268N.f6239b : c1543n.f6267M.f6239b;
        }
        int height = getHeight();
        int width = getWidth();
        Rect rect = this.f2842u5;
        if (rect != null && (i12 = rect.top) != 0) {
            i13 = i12;
        }
        if (rect == null || (i11 = rect.bottom) == height) {
            i11 = height - i14;
        }
        return new Rect(0, i13, width, i11);
    }

    private int getGoToTopDefaultBottomPaddingResource() {
        return this.f2811n3.getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_go_to_top_scrollable_view_gap);
    }

    private int getPendingAnimFlag() {
        AbstractC0585b0 itemAnimator = getItemAnimator();
        if (itemAnimator instanceof C0610o) {
            return ((C0610o) itemAnimator).f3039p;
        }
        return 0;
    }

    private C3900o getScrollFeedbackProvider() {
        if (this.f2834s5 == null) {
            this.f2834s5 = new C3900o(this);
        }
        return this.f2834s5;
    }

    private C3882i getScrollingChildHelper() {
        if (this.f2795j3 == null) {
            this.f2795j3 = new C3882i(this);
        }
        return this.f2795j3;
    }

    /* JADX INFO: renamed from: o */
    public static void m1766o(ViewHolder viewHolder) {
        WeakReference weakReference = viewHolder.f2862b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == viewHolder.f2861a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            viewHolder.f2862b = null;
        }
    }

    /* JADX INFO: renamed from: r */
    public static int m1767r(int i11, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i12) {
        if (i11 > 0 && edgeEffect != null && AbstractC4283f.m11751b(edgeEffect) != 0.0f) {
            int iRound = Math.round(AbstractC4283f.m11752c(edgeEffect, ((-i11) * 4.0f) / i12, 0.5f) * ((-i12) / 4.0f));
            if (iRound != i11) {
                edgeEffect.finish();
            }
            return i11 - iRound;
        }
        if (i11 >= 0 || edgeEffect2 == null || AbstractC4283f.m11751b(edgeEffect2) == 0.0f) {
            return i11;
        }
        float f11 = i12;
        int iRound2 = Math.round(AbstractC4283f.m11752c(edgeEffect2, (i11 * 4.0f) / f11, 0.5f) * (f11 / 4.0f));
        if (iRound2 != i11) {
            edgeEffect2.finish();
        }
        return i11 - iRound2;
    }

    public static void setDebugAssertionsEnabled(boolean z9) {
        f2673x5 = z9;
    }

    public static void setVerboseLoggingEnabled(boolean z9) {
        f2674y5 = z9;
    }

    /* JADX INFO: renamed from: A */
    public final void m1768A(int i11, int i12) {
        this.f2682C2++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i11, scrollY - i12);
        boolean zM22030a = AbstractC12522mb.m22030a(this);
        if (this.f2858z3 != zM22030a) {
            this.f2858z3 = zM22030a;
            m1849z(zM22030a);
        }
        AbstractC8132e0 abstractC8132e0 = this.f2764b3;
        if (abstractC8132e0 != null) {
            abstractC8132e0.mo17262b(this, i11, i12);
        }
        ArrayList arrayList = this.f2768c3;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((AbstractC8132e0) this.f2768c3.get(size)).mo17262b(this, i11, i12);
            }
        }
        this.f2682C2--;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0129  */
    /* JADX WARN: Code duplicated, block: B:44:0x014f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0153  */
    /* JADX WARN: Code duplicated, block: B:48:0x017b A[DONT_INVERT, PHI: r7
      0x017b: PHI (r7v15 boolean) = (r7v12 boolean), (r7v16 boolean) binds: [B:45:0x0151, B:47:0x017a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x017d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0185  */
    /* JADX WARN: Code duplicated, block: B:56:0x0190  */
    /* JADX INFO: renamed from: A0 */
    public final boolean m1769A0(int i11, int i12, int i13, int i14, MotionEvent motionEvent, int i15) {
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z9;
        float f11;
        boolean z11;
        m1835s();
        Adapter adapter = this.f2790i2;
        int[] iArr = this.f2699H3;
        if (adapter != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            m1773C0(i11, i12, iArr);
            i16 = iArr[0];
            i17 = iArr[1];
            i18 = i11 - i16;
            i19 = i12 - i17;
        } else {
            i16 = 0;
            i17 = 0;
            i18 = 0;
            i19 = 0;
        }
        if (!this.f2802l2.isEmpty()) {
            invalidate();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        boolean zM1777E0 = m1777E0(i16, i17, i18, i19, this.f2799k3, i15, iArr);
        int[] iArr2 = this.f2799k3;
        if (!zM1777E0) {
            iArr2[0] = 0;
            iArr2[1] = 0;
        }
        int i21 = iArr[0];
        int i22 = i18 - i21;
        int i23 = iArr[1];
        int i24 = i19 - i23;
        boolean z12 = (i21 == 0 && i23 == 0) ? false : true;
        int i25 = this.f2721O2;
        int i26 = iArr2[0];
        this.f2721O2 = i25 - i26;
        int i27 = this.f2724P2;
        int i28 = iArr2[1];
        this.f2724P2 = i27 - i28;
        int[] iArr3 = this.f2803l3;
        iArr3[0] = iArr3[0] + i26;
        iArr3[1] = iArr3[1] + i28;
        if (motionEvent != null) {
            if (i16 != 0) {
                ((ScrollFeedbackProvider) getScrollFeedbackProvider().f20467a.f33b).onScrollProgress(motionEvent.getDeviceId(), motionEvent.getSource(), i13, i16);
            }
            if (i17 != 0) {
                ((ScrollFeedbackProvider) getScrollFeedbackProvider().f20467a.f33b).onScrollProgress(motionEvent.getDeviceId(), motionEvent.getSource(), i14, i17);
            }
        }
        if (this.f2855y3 && !this.f2852x3 && getOverScrollMode() != 2) {
            if (motionEvent != null && !AbstractC10236q6.m19496a(motionEvent, 8194)) {
                float x2 = motionEvent.getX();
                float f12 = i22;
                float y6 = motionEvent.getY();
                float f13 = i24;
                if (f12 < 0.0f) {
                    m1774D();
                    f11 = 0.0f;
                    AbstractC4283f.m11752c(this.f2688E2, (-f12) / getWidth(), 1.0f - (y6 / getHeight()));
                    getScrollFeedbackProvider().m11327a(motionEvent.getDeviceId(), motionEvent.getSource(), i13, true);
                } else {
                    f11 = 0.0f;
                    if (f12 > 0.0f) {
                        m1776E();
                        AbstractC4283f.m11752c(this.f2694G2, f12 / getWidth(), y6 / getHeight());
                        getScrollFeedbackProvider().m11327a(motionEvent.getDeviceId(), motionEvent.getSource(), i13, false);
                    } else {
                        z11 = false;
                    }
                    if (f13 < f11) {
                        m1778F();
                        AbstractC4283f.m11752c(this.f2691F2, (-f13) / getHeight(), x2 / getWidth());
                        getScrollFeedbackProvider().m11327a(motionEvent.getDeviceId(), motionEvent.getSource(), i14, true);
                    } else if (f13 > f11) {
                        m1772C();
                        AbstractC4283f.m11752c(this.f2698H2, f13 / getHeight(), 1.0f - (x2 / getWidth()));
                        getScrollFeedbackProvider().m11327a(motionEvent.getDeviceId(), motionEvent.getSource(), i14, false);
                    } else {
                        if (z11 || f12 != f11 || f13 != f11) {
                            postInvalidateOnAnimation();
                        }
                        if (AbstractC10236q6.m19496a(motionEvent, OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE)) {
                            m1844w0();
                        }
                    }
                    z11 = true;
                    if (z11) {
                        postInvalidateOnAnimation();
                    } else {
                        postInvalidateOnAnimation();
                    }
                    if (AbstractC10236q6.m19496a(motionEvent, OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE)) {
                        m1844w0();
                    }
                }
                z11 = true;
                if (f13 < f11) {
                    m1778F();
                    AbstractC4283f.m11752c(this.f2691F2, (-f13) / getHeight(), x2 / getWidth());
                    getScrollFeedbackProvider().m11327a(motionEvent.getDeviceId(), motionEvent.getSource(), i14, true);
                } else if (f13 > f11) {
                    m1772C();
                    AbstractC4283f.m11752c(this.f2698H2, f13 / getHeight(), 1.0f - (x2 / getWidth()));
                    getScrollFeedbackProvider().m11327a(motionEvent.getDeviceId(), motionEvent.getSource(), i14, false);
                } else {
                    if (z11) {
                        postInvalidateOnAnimation();
                    } else {
                        postInvalidateOnAnimation();
                    }
                    if (AbstractC10236q6.m19496a(motionEvent, OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE)) {
                        m1844w0();
                    }
                }
                z11 = true;
                if (z11) {
                    postInvalidateOnAnimation();
                } else {
                    postInvalidateOnAnimation();
                }
                if (AbstractC10236q6.m19496a(motionEvent, OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE)) {
                    m1844w0();
                }
            }
            m1832q(i11, i12);
        }
        if (i16 != 0 || i17 != 0) {
            m1768A(i16, i17);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        if (!(this.f2794j2 instanceof StaggeredGridLayoutManager) || (canScrollVertically(-1) && canScrollVertically(1))) {
            z9 = false;
        } else {
            z9 = false;
            this.f2794j2.mo1911p0(0);
        }
        this.f2852x3 = z9;
        if (!z12 && i16 == 0 && i17 == 0) {
            return z9;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0080  */
    /* JADX WARN: Code duplicated, block: B:37:0x0085  */
    /* JADX WARN: Code duplicated, block: B:47:0x0099  */
    /* JADX WARN: Code duplicated, block: B:56:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:91:0x010b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0111 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:0x011b  */
    /* JADX WARN: Code duplicated, block: B:98:0x011e  */
    /* JADX INFO: renamed from: B */
    public final boolean m1770B(MotionEvent motionEvent) {
        boolean z9;
        int toolType;
        SeslRecoilDrawable seslRecoilDrawable;
        boolean zBooleanValue;
        if (motionEvent.getActionMasked() == 0) {
            m1783H0();
        }
        if (this.f2794j2 == null) {
            Log.d("SeslRecyclerView", "No layout manager attached; skipping gototop & multiselection");
            return super.dispatchTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        int x2 = (int) (motionEvent.getX() + 0.5f);
        int y6 = (int) (motionEvent.getY() + 0.5f);
        boolean z11 = false;
        boolean z12 = motionEvent.getToolType(0) == 2;
        boolean z13 = (motionEvent.getButtonState() & 32) != 0;
        if (!this.f2792i4) {
            this.f2792i4 = z12 && z13;
        }
        if (this.f2725P3 == null) {
            this.f2725P3 = new ArrayList();
        }
        int height = getHeight();
        if (this.f2712L3) {
            Method methodM21105d = AbstractC11804m6.m21105d(TextView.class, "hidden_semIsTextSelectionProgressing", new Class[0]);
            if (methodM21105d != null) {
                Object objM21109h = AbstractC11804m6.m21109h(null, methodM21105d, new Object[0]);
                if (objM21109h instanceof Boolean) {
                    zBooleanValue = ((Boolean) objM21109h).booleanValue();
                } else {
                    zBooleanValue = false;
                }
            } else {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                z9 = false;
            } else {
                z9 = true;
            }
        } else {
            z9 = false;
        }
        this.f2722O3 = z9;
        if (actionMasked == 0) {
            if ((z12 || !z13) && actionMasked != 211) {
                if (this.f2784g4) {
                    toolType = motionEvent.getToolType(0);
                    if (toolType != 3 || (toolType == 1 && motionEvent.isFromSource(8194))) {
                        z11 = true;
                    }
                    if (z11) {
                        this.f2788h4 = true;
                        this.f2722O3 = true;
                        m1820j0(x2, y6, height);
                        return true;
                    }
                }
            } else if (this.f2725P3 == null) {
                this.f2725P3 = new ArrayList();
            }
        } else if (actionMasked == 1) {
            if (this.f2858z3) {
                this.f2858z3 = false;
                m1849z(false);
            }
            if ((z12 || !z13) && this.f2788h4) {
                m1822k0();
                this.f2788h4 = false;
                return true;
            }
            this.f2792i4 = false;
            if (this.f2716M3) {
                m1822k0();
                return true;
            }
            m1822k0();
            if (this.f2793i5 && this.f2850w5) {
                seslRecoilDrawable = (SeslRecoilDrawable) this.f2785g5.f21320b;
                if (seslRecoilDrawable != null) {
                    seslRecoilDrawable.setState(new int[0]);
                }
                this.f2789h5.m12141N();
            }
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.f2858z3) {
                    this.f2858z3 = false;
                    m1849z(false);
                }
                if (z12) {
                    m1822k0();
                    this.f2788h4 = false;
                    return true;
                }
                m1822k0();
                this.f2788h4 = false;
                return true;
            }
            if (actionMasked != 6) {
                switch (actionMasked) {
                    case 211:
                        if (z12) {
                            if (this.f2784g4) {
                                toolType = motionEvent.getToolType(0);
                                if (toolType != 3) {
                                    z11 = true;
                                } else {
                                    z11 = true;
                                }
                                if (z11) {
                                    this.f2788h4 = true;
                                    this.f2722O3 = true;
                                    m1820j0(x2, y6, height);
                                    return true;
                                }
                            }
                        } else if (this.f2784g4) {
                            toolType = motionEvent.getToolType(0);
                            if (toolType != 3) {
                                z11 = true;
                            } else {
                                z11 = true;
                            }
                            if (z11) {
                                this.f2788h4 = true;
                                this.f2722O3 = true;
                                m1820j0(x2, y6, height);
                                return true;
                            }
                        }
                    case 213:
                        if (!z12) {
                            if (this.f2788h4) {
                                m1820j0(x2, y6, height);
                                return true;
                            }
                        } else if (this.f2788h4) {
                            m1820j0(x2, y6, height);
                            return true;
                        }
                }
            }
            this.f2792i4 = false;
            if (this.f2716M3) {
                m1822k0();
                return true;
            }
            m1822k0();
            if (this.f2793i5) {
                seslRecoilDrawable = (SeslRecoilDrawable) this.f2785g5.f21320b;
                if (seslRecoilDrawable != null) {
                    seslRecoilDrawable.setState(new int[0]);
                }
                this.f2789h5.m12141N();
            }
        } else if ((!z12 && z13) || this.f2792i4 || actionMasked == 213) {
            if (z9) {
                m1820j0(x2, y6, height);
                return true;
            }
        } else if (this.f2788h4) {
            m1820j0(x2, y6, height);
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: B0 */
    public final void m1771B0(int i11) {
        int i12;
        int[] iArr = this.f2699H3;
        iArr[0] = 0;
        iArr[1] = 0;
        int[] iArr2 = this.f2799k3;
        iArr2[1] = 0;
        if (m1847y(0, i11, iArr, iArr2, 0)) {
            int i13 = this.f2699H3[1];
            m1821k(i13);
            i12 = i11 - i13;
        } else {
            i12 = i11;
        }
        int i14 = this.f2689E3;
        int[] iArr3 = this.f2799k3;
        this.f2689E3 = i14 + iArr3[1];
        if (i12 != 0) {
            m1769A0(0, i12, -1, -1, null, 0);
            this.f2689E3 += iArr3[1];
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m1772C() {
        if (this.f2698H2 != null) {
            return;
        }
        ((C8144k0) this.f2685D2).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f2698H2 = edgeEffect;
        if (this.f2710L) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* JADX INFO: renamed from: C0 */
    public final void m1773C0(int i11, int i12, int[] iArr) {
        ViewHolder viewHolder;
        m1792M0();
        m1828n0();
        Trace.beginSection("RV Scroll");
        C0603k0 c0603k0 = this.f2760a3;
        m1782H(c0603k0);
        C0597h0 c0597h0 = this.f2771d;
        int iMo1706y0 = i11 != 0 ? this.f2794j2.mo1706y0(i11, c0597h0, c0603k0) : 0;
        int iMo1668A0 = i12 != 0 ? this.f2794j2.mo1668A0(i12, c0597h0, c0603k0) : 0;
        Trace.endSection();
        int iM1940e = this.f2830s.m1940e();
        for (int i13 = 0; i13 < iM1940e; i13++) {
            View viewM1939d = this.f2830s.m1939d(i13);
            ViewHolder viewHolderM1807Y = m1807Y(viewM1939d);
            if (viewHolderM1807Y != null && (viewHolder = viewHolderM1807Y.f2869i) != null) {
                View view = viewHolder.f2861a;
                int left = viewM1939d.getLeft();
                int top = viewM1939d.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        m1829o0(true);
        m1798P0(false);
        if (iArr != null) {
            iArr[0] = iMo1706y0;
            iArr[1] = iMo1668A0;
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m1774D() {
        if (this.f2688E2 != null) {
            return;
        }
        ((C8144k0) this.f2685D2).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f2688E2 = edgeEffect;
        if (this.f2710L) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final void m1775D0(int i11) {
        if (this.f2835t2) {
            return;
        }
        m1801R0();
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 == null) {
            Log.e("SeslRecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            abstractC0589d0.mo1753z0(i11);
            awakenScrollBars();
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m1776E() {
        if (this.f2694G2 != null) {
            return;
        }
        ((C8144k0) this.f2685D2).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f2694G2 = edgeEffect;
        if (this.f2710L) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final boolean m1777E0(int i11, int i12, int i13, int i14, int[] iArr, int i15, int[] iArr2) {
        return getScrollingChildHelper().m11286d(i11, i12, i13, i14, iArr, i15, iArr2);
    }

    /* JADX INFO: renamed from: F */
    public final void m1778F() {
        if (this.f2691F2 != null) {
            return;
        }
        ((C8144k0) this.f2685D2).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f2691F2 = edgeEffect;
        if (this.f2710L) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* JADX INFO: renamed from: F0 */
    public final int m1779F0() {
        Rect effectiveAvailableBounds = getEffectiveAvailableBounds();
        if (effectiveAvailableBounds != null) {
            return Math.abs(effectiveAvailableBounds.top - getTop());
        }
        return 0;
    }

    /* JADX INFO: renamed from: G */
    public final String m1780G() {
        return " " + super.toString() + ", adapter:" + this.f2790i2 + ", layout:" + this.f2794j2 + ", context:" + getContext();
    }

    /* JADX INFO: renamed from: G0 */
    public boolean mo1781G0(int i11) {
        return false;
    }

    /* JADX INFO: renamed from: H */
    public final void m1782H(C0603k0 c0603k0) {
        if (getScrollState() != 2) {
            c0603k0.getClass();
            return;
        }
        OverScroller overScroller = this.f2750X2.f3007c;
        overScroller.getFinalX();
        overScroller.getCurrX();
        c0603k0.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    /* JADX INFO: renamed from: H0 */
    public final void m1783H0() {
        if (this.f2742U4) {
            boolean z9 = this.f2681B4;
            this.f2797j5.removeMessages(0);
            this.f2742U4 = false;
            this.f2681B4 = false;
            this.f2733R4 = false;
            this.f2717M4 = 0L;
            this.f2706J4 = 0L;
            this.f2723O4 = false;
            this.f2726P4 = false;
            if (z9 && this.f2704J2 == 1) {
                setScrollState(0);
            }
        }
    }

    /* JADX INFO: renamed from: I0 */
    public final boolean m1784I0(EdgeEffect edgeEffect, int i11, int i12) {
        if (i11 > 0) {
            return true;
        }
        float fM11751b = AbstractC4283f.m11751b(edgeEffect) * i12;
        float fAbs = Math.abs(-i11) * 0.35f;
        float f11 = this.f2763b * 0.015f;
        double dLog = Math.log(fAbs / f11);
        double d11 = f2666A5;
        return ((float) (Math.exp((d11 / (d11 - 1.0d)) * dLog) * ((double) f11))) < fM11751b;
    }

    /* JADX INFO: renamed from: J */
    public final View m1785J(float f11, float f12) {
        for (int iM1940e = this.f2830s.m1940e() - 1; iM1940e >= 0; iM1940e--) {
            View viewM1939d = this.f2830s.m1939d(iM1940e);
            float translationX = viewM1939d.getTranslationX();
            float translationY = viewM1939d.getTranslationY();
            if (f11 >= viewM1939d.getLeft() + translationX && f11 <= viewM1939d.getRight() + translationX && f12 >= viewM1939d.getTop() + translationY && f12 <= viewM1939d.getBottom() + translationY) {
                return viewM1939d;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: J0 */
    public final void m1786J0(MotionEvent motionEvent, int i11) {
        AbstractC12522mb.m22036g(this, motionEvent.getToolType(0), i11 == AbstractC3906r.f20482a ? null : PointerIcon.getSystemIcon(this.f2811n3, i11));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006b  */
    /* JADX WARN: Code duplicated, block: B:26:0x007d  */
    /* JADX INFO: renamed from: K */
    public final View m1787K(View view, float f11, float f12) {
        View view2;
        int i11;
        if (view.isClickable()) {
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            view.getGlobalVisibleRect(rect);
            getGlobalVisibleRect(rect2);
            C3882i c3882i = this.f2795j3;
            if (c3882i == null || !(c3882i.m11287e(0) instanceof NestedScrollView)) {
                i11 = 0;
            } else {
                NestedScrollView nestedScrollView = (NestedScrollView) this.f2795j3.m11287e(0);
                int scrollY = nestedScrollView.getScrollY();
                int top = 0;
                for (ViewGroup viewGroup = this; !(viewGroup instanceof NestedScrollView); viewGroup = (ViewGroup) viewGroup.getParent()) {
                    top += viewGroup.getTop();
                    if (!(viewGroup.getParent() instanceof ViewGroup)) {
                        break;
                    }
                }
                if (scrollY > top) {
                    int scrollY2 = nestedScrollView.getScrollY();
                    int top2 = 0;
                    for (ViewGroup viewGroup2 = this; !(viewGroup2 instanceof NestedScrollView); viewGroup2 = (ViewGroup) viewGroup2.getParent()) {
                        top2 += viewGroup2.getTop();
                        if (!(viewGroup2.getParent() instanceof ViewGroup)) {
                            break;
                        }
                    }
                    i11 = scrollY2 - top2;
                } else {
                    i11 = 0;
                }
            }
            if (rect.contains(((int) f11) + rect2.left, (((int) f12) + rect2.top) - i11)) {
                view2 = view;
            } else {
                view2 = null;
            }
        } else {
            view2 = null;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup3 = (ViewGroup) view;
            for (int i12 = 0; i12 < viewGroup3.getChildCount(); i12++) {
                View viewM1787K = m1787K(viewGroup3.getChildAt(i12), f11, f12);
                if (viewM1787K != null) {
                    return viewM1787K;
                }
            }
        }
        return view2;
    }

    /* JADX INFO: renamed from: K0 */
    public final void m1788K0(int i11, int i12, boolean z9) {
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 == null) {
            Log.e("SeslRecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f2835t2) {
            return;
        }
        if (!abstractC0589d0.mo1733e()) {
            i11 = 0;
        }
        if (!this.f2794j2.mo1735f()) {
            i12 = 0;
        }
        if (i11 == 0 && i12 == 0) {
            return;
        }
        if (z9) {
            int i13 = i11 != 0 ? 1 : 0;
            if (i12 != 0) {
                i13 |= 2;
            }
            m1794N0(i13, 1);
        }
        this.f2750X2.m2011c(i11, i12, Integer.MIN_VALUE, null);
    }

    /* JADX INFO: renamed from: L */
    public final View m1789L(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    /* JADX INFO: renamed from: L0 */
    public final void m1790L0(int i11) {
        if (this.f2835t2) {
            return;
        }
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 == null) {
            Log.e("SeslRecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            abstractC0589d0.mo1711J0(this, i11);
        }
    }

    /* JADX INFO: renamed from: M */
    public final int m1791M() {
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) abstractC0589d0).m1719T0();
        }
        if (!(abstractC0589d0 instanceof StaggeredGridLayoutManager)) {
            return -1;
        }
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) abstractC0589d0;
        int[] iArr = new int[staggeredGridLayoutManager.f2892p];
        for (int i11 = 0; i11 < staggeredGridLayoutManager.f2892p; i11++) {
            C8164u0 c8164u0 = staggeredGridLayoutManager.f2893q[i11];
            ArrayList arrayList = (ArrayList) c8164u0.f34532f;
            iArr[i11] = ((StaggeredGridLayoutManager) c8164u0.f34533g).f2899w ? c8164u0.m17289g(arrayList.size() - 1, -1, true, false) : c8164u0.m17289g(0, arrayList.size(), true, false);
        }
        return iArr[0];
    }

    /* JADX INFO: renamed from: M0 */
    public final void m1792M0() {
        int i11 = this.f2826r2 + 1;
        this.f2826r2 = i11;
        if (i11 != 1 || this.f2835t2) {
            return;
        }
        this.f2831s2 = false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0061 A[SYNTHETIC] */
    /* JADX INFO: renamed from: N */
    public final boolean m1793N(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.f2806m2;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            C8145l c8145l = (C8145l) arrayList.get(i11);
            int i12 = c8145l.f34448v;
            if (i12 == 1) {
                boolean zM17269e = c8145l.m17269e(motionEvent.getX(), motionEvent.getY());
                boolean zM17268d = c8145l.m17268d(motionEvent.getX(), motionEvent.getY());
                if (motionEvent.getAction() == 0 && (zM17269e || zM17268d)) {
                    if (zM17268d) {
                        c8145l.f34449w = 1;
                        c8145l.f34442p = (int) motionEvent.getX();
                    } else if (zM17269e) {
                        c8145l.f34449w = 2;
                        c8145l.f34439m = (int) motionEvent.getY();
                    }
                    c8145l.m17270g(2);
                    if (action != 3) {
                        this.f2810n2 = c8145l;
                        return true;
                    }
                }
            } else if (i12 != 2) {
                continue;
            } else if (action != 3) {
                this.f2810n2 = c8145l;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: N0 */
    public final boolean m1794N0(int i11, int i12) {
        return getScrollingChildHelper().m11288f(i11, i12);
    }

    /* JADX INFO: renamed from: O */
    public final int m1795O() {
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) abstractC0589d0;
            View viewM1722W0 = linearLayoutManager.m1722W0(linearLayoutManager.m1987w() - 1, -1, false);
            if (viewM1722W0 == null) {
                return -1;
            }
            return AbstractC0589d0.m1953N(viewM1722W0);
        }
        if (!(abstractC0589d0 instanceof StaggeredGridLayoutManager)) {
            return -1;
        }
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) abstractC0589d0;
        int[] iArr = new int[staggeredGridLayoutManager.f2892p];
        for (int i11 = 0; i11 < staggeredGridLayoutManager.f2892p; i11++) {
            C8164u0 c8164u0 = staggeredGridLayoutManager.f2893q[i11];
            ArrayList arrayList = (ArrayList) c8164u0.f34532f;
            iArr[i11] = ((StaggeredGridLayoutManager) c8164u0.f34533g).f2899w ? c8164u0.m17289g(0, arrayList.size(), true, false) : c8164u0.m17289g(arrayList.size() - 1, -1, true, false);
        }
        return iArr[0];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: O0 */
    public final void m1796O0(int i11) {
        boolean zMo1733e = this.f2794j2.mo1733e();
        int i12 = zMo1733e;
        if (this.f2794j2.mo1735f()) {
            i12 = (zMo1733e ? 1 : 0) | 2;
        }
        m1794N0(i12, i11);
    }

    /* JADX INFO: renamed from: P */
    public final void m1797P(int[] iArr) {
        int iM1940e = this.f2830s.m1940e();
        if (iM1940e == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i11 = EnumC1814f0.EDITION_MAX_VALUE;
        int i12 = Integer.MIN_VALUE;
        for (int i13 = 0; i13 < iM1940e; i13++) {
            ViewHolder viewHolderM1758Z = m1758Z(this.f2830s.m1939d(i13));
            if (!viewHolderM1758Z.m1879o()) {
                int iM1866b = viewHolderM1758Z.m1866b();
                if (iM1866b < i11) {
                    i11 = iM1866b;
                }
                if (iM1866b > i12) {
                    i12 = iM1866b;
                }
            }
        }
        iArr[0] = i11;
        iArr[1] = i12;
    }

    /* JADX INFO: renamed from: P0 */
    public final void m1798P0(boolean z9) {
        if (this.f2826r2 < 1) {
            if (f2673x5) {
                throw new IllegalStateException(AbstractC6317a.m14165i(this, new StringBuilder("stopInterceptRequestLayout was called more times than startInterceptRequestLayout.")));
            }
            this.f2826r2 = 1;
        }
        if (!z9 && !this.f2835t2) {
            this.f2831s2 = false;
        }
        if (this.f2826r2 == 1) {
            if (z9 && this.f2831s2 && !this.f2835t2 && this.f2794j2 != null && this.f2790i2 != null) {
                m1841v();
            }
            if (!this.f2835t2) {
                this.f2831s2 = false;
            }
        }
        this.f2826r2--;
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m1799Q0() {
        if (this.f2680B3) {
            this.f2680B3 = false;
            this.f2683C3 = false;
            this.f2689E3 = 0;
            stopNestedScroll(0);
        }
    }

    /* JADX INFO: renamed from: R */
    public final ViewHolder m1800R(int i11) {
        ViewHolder viewHolder = null;
        if (this.f2857z2) {
            return null;
        }
        int iM1943h = this.f2830s.m1943h();
        for (int i12 = 0; i12 < iM1943h; i12++) {
            ViewHolder viewHolderM1758Z = m1758Z(this.f2830s.m1942g(i12));
            if (viewHolderM1758Z != null && !viewHolderM1758Z.m1872h() && m1805U(viewHolderM1758Z) == i11) {
                if (!this.f2830s.f2926c.contains(viewHolderM1758Z.f2861a)) {
                    return viewHolderM1758Z;
                }
                viewHolder = viewHolderM1758Z;
            }
        }
        return viewHolder;
    }

    /* JADX INFO: renamed from: R0 */
    public final void m1801R0() {
        C8159s c8159s;
        setScrollState(0);
        RunnableC0605l0 runnableC0605l0 = this.f2750X2;
        RecyclerView recyclerView = runnableC0605l0.f3011s;
        recyclerView.removeCallbacks(runnableC0605l0);
        runnableC0605l0.f3007c.abortAnimation();
        AbstractC12522mb.m22038i(recyclerView, 0.0f);
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 == null || (c8159s = abstractC0589d0.f2933e) == null) {
            return;
        }
        c8159s.m17282i();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    /* JADX WARN: Code duplicated, block: B:22:0x0038 A[SYNTHETIC] */
    /* JADX INFO: renamed from: S */
    public final ViewHolder m1802S(int i11, boolean z9) {
        int iM1943h = this.f2830s.m1943h();
        ViewHolder viewHolder = null;
        for (int i12 = 0; i12 < iM1943h; i12++) {
            ViewHolder viewHolderM1758Z = m1758Z(this.f2830s.m1942g(i12));
            if (viewHolderM1758Z != null && !viewHolderM1758Z.m1872h()) {
                if (z9) {
                    if (viewHolderM1758Z.f2863c != i11) {
                        continue;
                    } else {
                        if (this.f2830s.f2926c.contains(viewHolderM1758Z.f2861a)) {
                            return viewHolderM1758Z;
                        }
                        viewHolder = viewHolderM1758Z;
                    }
                } else if (viewHolderM1758Z.m1866b() != i11) {
                    continue;
                } else {
                    if (this.f2830s.f2926c.contains(viewHolderM1758Z.f2861a)) {
                        return viewHolderM1758Z;
                    }
                    viewHolder = viewHolderM1758Z;
                }
            }
        }
        return viewHolder;
    }

    /* JADX INFO: renamed from: S0 */
    public final void m1803S0() {
        int i11 = this.f2837t4 + this.f2859z4;
        Class cls = Integer.TYPE;
        Method methodM21105d = AbstractC11804m6.m21105d(View.class, "semSetScrollBarTopPadding", cls);
        if (methodM21105d != null) {
            AbstractC11804m6.m21109h(this, methodM21105d, Integer.valueOf(i11));
        }
        int i12 = this.f2841u4 + this.f2678A4;
        Method methodM21105d2 = AbstractC11804m6.m21105d(View.class, "semSetScrollBarBottomPadding", cls);
        if (methodM21105d2 != null) {
            AbstractC11804m6.m21109h(this, methodM21105d2, Integer.valueOf(i12));
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0153  */
    /* JADX WARN: Code duplicated, block: B:165:0x021f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0087  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: T */
    public final boolean m1804T(int i11, int i12, int i13, int i14) {
        int iMax;
        int i15;
        boolean z9;
        boolean z11;
        boolean z12;
        int minFlingVelocity;
        boolean z13;
        AbstractC5233d0 abstractC5233d0M18184f;
        int iM1953N;
        PointF pointFMo1726a;
        int i16;
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 == null) {
            Log.e("SeslRecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (!this.f2835t2) {
            boolean zMo1733e = abstractC0589d0.mo1733e();
            boolean zMo1735f = this.f2794j2.mo1735f();
            int i17 = (!zMo1733e || Math.abs(i11) < i13) ? 0 : i11;
            int iMax2 = (!zMo1735f || Math.abs(i12) < i13) ? 0 : i12;
            if (i17 != 0 || iMax2 != 0) {
                if (i17 == 0) {
                    iMax = 0;
                } else {
                    EdgeEffect edgeEffect = this.f2688E2;
                    if (edgeEffect == null || AbstractC4283f.m11751b(edgeEffect) == 0.0f) {
                        EdgeEffect edgeEffect2 = this.f2694G2;
                        if (edgeEffect2 == null || AbstractC4283f.m11751b(edgeEffect2) == 0.0f) {
                            iMax = 0;
                        } else if (m1784I0(this.f2694G2, i17, getWidth())) {
                            this.f2694G2.onAbsorb(i17);
                            i17 = 0;
                        }
                    } else {
                        int i18 = -i17;
                        if (m1784I0(this.f2688E2, i18, getWidth())) {
                            this.f2688E2.onAbsorb(i18);
                            i17 = 0;
                        }
                    }
                    iMax = i17;
                    i17 = 0;
                }
                if (iMax2 == 0) {
                    i15 = iMax2;
                    iMax2 = 0;
                } else {
                    EdgeEffect edgeEffect3 = this.f2691F2;
                    if (edgeEffect3 == null || AbstractC4283f.m11751b(edgeEffect3) == 0.0f) {
                        EdgeEffect edgeEffect4 = this.f2698H2;
                        if (edgeEffect4 == null || AbstractC4283f.m11751b(edgeEffect4) == 0.0f) {
                            i15 = iMax2;
                            iMax2 = 0;
                        } else if (m1784I0(this.f2698H2, iMax2, getHeight())) {
                            this.f2698H2.onAbsorb(iMax2);
                            iMax2 = 0;
                        }
                    } else {
                        int i19 = -iMax2;
                        if (m1784I0(this.f2691F2, i19, getHeight())) {
                            this.f2691F2.onAbsorb(i19);
                            iMax2 = 0;
                        }
                    }
                    i15 = 0;
                }
                RunnableC0605l0 runnableC0605l0 = this.f2750X2;
                if (iMax != 0 || iMax2 != 0) {
                    int i21 = -i14;
                    iMax = Math.max(i21, Math.min(iMax, i14));
                    iMax2 = Math.max(i21, Math.min(iMax2, i14));
                    m1796O0(1);
                    runnableC0605l0.m2009a(iMax, iMax2);
                }
                if (i17 != 0 || i15 != 0) {
                    float f11 = i17;
                    float f12 = i15;
                    if (!dispatchNestedPreFling(f11, f12)) {
                        boolean z14 = zMo1733e || zMo1735f;
                        dispatchNestedFling(f11, f12, z14);
                        AbstractC8130d0 abstractC8130d0 = this.f2731R2;
                        if (abstractC8130d0 != null) {
                            AbstractC0609n0 abstractC0609n0 = (AbstractC0609n0) abstractC8130d0;
                            AbstractC0589d0 layoutManager = abstractC0609n0.f3024a.getLayoutManager();
                            if (layoutManager == 0 || abstractC0609n0.f3024a.getAdapter() == null || ((Math.abs(i15) <= (minFlingVelocity = abstractC0609n0.f3024a.getMinFlingVelocity()) && Math.abs(i17) <= minFlingVelocity) || !((z13 = layoutManager instanceof InterfaceC8142j0)))) {
                                z9 = z14;
                                z11 = false;
                                z12 = true;
                            } else {
                                C8910p c8910p = (C8910p) abstractC0609n0;
                                View view = null;
                                C8167w c8167w = !z13 ? null : new C8167w(c8910p, c8910p.f3024a.getContext());
                                if (c8167w == null) {
                                    z9 = z14;
                                    z11 = false;
                                    z12 = true;
                                } else {
                                    int iM1965H = layoutManager.m1965H();
                                    if (iM1965H != 0) {
                                        if (layoutManager.mo1735f()) {
                                            abstractC5233d0M18184f = c8910p.m18185g(layoutManager);
                                        } else {
                                            abstractC5233d0M18184f = layoutManager.mo1733e() ? c8910p.m18184f(layoutManager) : null;
                                        }
                                        if (abstractC5233d0M18184f == null) {
                                            z9 = z14;
                                            z11 = false;
                                            z12 = true;
                                        } else {
                                            z11 = false;
                                            int iM1987w = layoutManager.m1987w();
                                            z12 = true;
                                            int i22 = 0;
                                            int i23 = Integer.MIN_VALUE;
                                            int i24 = Integer.MAX_VALUE;
                                            View view2 = null;
                                            while (i22 < iM1987w) {
                                                boolean z15 = z14;
                                                View viewM1985v = layoutManager.m1985v(i22);
                                                if (viewM1985v == null) {
                                                    i16 = iM1987w;
                                                } else {
                                                    i16 = iM1987w;
                                                    int iM18182d = C8910p.m18182d(viewM1985v, abstractC5233d0M18184f);
                                                    if (iM18182d <= 0 && iM18182d > i23) {
                                                        view2 = viewM1985v;
                                                        i23 = iM18182d;
                                                    }
                                                    if (iM18182d >= 0 && iM18182d < i24) {
                                                        view = viewM1985v;
                                                        i24 = iM18182d;
                                                    }
                                                }
                                                i22++;
                                                z14 = z15;
                                                iM1987w = i16;
                                            }
                                            z9 = z14;
                                            Object[] objArr = !layoutManager.mo1733e() ? i15 <= 0 : i17 <= 0;
                                            if (objArr == true && view != null) {
                                                iM1953N = AbstractC0589d0.m1953N(view);
                                            } else if (objArr == true || view2 == null) {
                                                if (objArr != false) {
                                                    view = view2;
                                                }
                                                if (view != null) {
                                                    iM1953N = ((z13 && (pointFMo1726a = ((InterfaceC8142j0) layoutManager).mo1726a(layoutManager.m1965H() + (-1))) != null && ((pointFMo1726a.x > 0.0f ? 1 : (pointFMo1726a.x == 0.0f ? 0 : -1)) < 0 || (pointFMo1726a.y > 0.0f ? 1 : (pointFMo1726a.y == 0.0f ? 0 : -1)) < 0)) == objArr ? -1 : 1) + AbstractC0589d0.m1953N(view);
                                                    if (iM1953N < 0 || iM1953N >= iM1965H) {
                                                    }
                                                }
                                            } else {
                                                iM1953N = AbstractC0589d0.m1953N(view2);
                                            }
                                        }
                                        iM1953N = -1;
                                    } else {
                                        z9 = z14;
                                        z11 = false;
                                        z12 = true;
                                        iM1953N = -1;
                                    }
                                    if (iM1953N != -1) {
                                        c8167w.f34495a = iM1953N;
                                        layoutManager.m1970K0(c8167w);
                                        return z12;
                                    }
                                }
                            }
                        } else {
                            z9 = z14;
                            z11 = false;
                            z12 = true;
                        }
                        if (!z9) {
                            return z11;
                        }
                        boolean z16 = z12;
                        m1796O0(z16 ? 1 : 0);
                        int i25 = -i14;
                        runnableC0605l0.m2009a(Math.max(i25, Math.min(i17, i14)), Math.max(i25, Math.min(i15, i14)));
                        return z16;
                    }
                } else if (iMax != 0 || iMax2 != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: U */
    public final int m1805U(ViewHolder viewHolder) {
        if ((viewHolder.f2870j & 524) == 0 && viewHolder.m1869e()) {
            int i11 = viewHolder.f2863c;
            ArrayList arrayList = this.f2779f.f2904b;
            int size = arrayList.size();
            for (int i12 = 0; i12 < size; i12++) {
                C8123a c8123a = (C8123a) arrayList.get(i12);
                int i13 = c8123a.f34372a;
                if (i13 != 1) {
                    if (i13 == 2) {
                        int i14 = c8123a.f34373b;
                        if (i14 <= i11) {
                            int i15 = c8123a.f34375d;
                            if (i14 + i15 <= i11) {
                                i11 -= i15;
                            }
                        } else {
                            continue;
                        }
                    } else if (i13 == 8) {
                        int i16 = c8123a.f34373b;
                        if (i16 == i11) {
                            i11 = c8123a.f34375d;
                        } else {
                            if (i16 < i11) {
                                i11--;
                            }
                            if (c8123a.f34375d <= i11) {
                                i11++;
                            }
                        }
                    }
                } else if (c8123a.f34373b <= i11) {
                    i11 += c8123a.f34375d;
                }
            }
            return i11;
        }
        return -1;
    }

    /* JADX INFO: renamed from: V */
    public final long m1806V(ViewHolder viewHolder) {
        return this.f2790i2.hasStableIds() ? viewHolder.f2865e : viewHolder.f2863c;
    }

    /* JADX INFO: renamed from: Y */
    public final ViewHolder m1807Y(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return m1758Z(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i11, int i12) {
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 != null) {
            abstractC0589d0.getClass();
        }
        super.addFocusables(arrayList, i11, i12);
    }

    /* JADX INFO: renamed from: b0 */
    public final Rect m1808b0(View view) {
        C0591e0 c0591e0 = (C0591e0) view.getLayoutParams();
        boolean z9 = c0591e0.f2948c;
        Rect rect = c0591e0.f2947b;
        if (z9) {
            C0603k0 c0603k0 = this.f2760a3;
            if (!c0603k0.f2993g || (!c0591e0.f2946a.m1875k() && !c0591e0.f2946a.m1870f())) {
                rect.set(0, 0, 0, 0);
                ArrayList arrayList = this.f2802l2;
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    Rect rect2 = this.f2727Q;
                    rect2.set(0, 0, 0, 0);
                    ((AbstractC8126b0) arrayList.get(i11)).mo6025a(rect2, view, this, c0603k0);
                    rect.left += rect2.left;
                    rect.top += rect2.top;
                    rect.right += rect2.right;
                    rect.bottom += rect2.bottom;
                }
                c0591e0.f2948c = false;
                return rect;
            }
        }
        return rect;
    }

    /* JADX INFO: renamed from: c0 */
    public final int m1809c0(boolean z9, boolean z11) {
        EnumC8136g0 enumC8136g0;
        if (z9) {
            enumC8136g0 = z11 ? EnumC8136g0.RIGHT : EnumC8136g0.DOWN;
        } else {
            enumC8136g0 = z11 ? EnumC8136g0.LEFT : EnumC8136g0.f34404UP;
        }
        return this.f2700H4[enumC8136g0.ordinal()];
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0591e0) && this.f2794j2.mo1682g((C0591e0) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 != null && abstractC0589d0.mo1733e()) {
            return this.f2794j2.mo1741k(this.f2760a3);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 != null && abstractC0589d0.mo1733e()) {
            return this.f2794j2.mo1689l(this.f2760a3);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 != null && abstractC0589d0.mo1733e()) {
            return this.f2794j2.mo1691m(this.f2760a3);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 != null && abstractC0589d0.mo1735f()) {
            return this.f2794j2.mo1745n(this.f2760a3);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 != null && abstractC0589d0.mo1735f()) {
            return this.f2794j2.mo1693o(this.f2760a3);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 != null && abstractC0589d0.mo1735f()) {
            return this.f2794j2.mo1695p(this.f2760a3);
        }
        return 0;
    }

    /* JADX INFO: renamed from: d0 */
    public final boolean m1810d0() {
        return !this.f2822q2 || this.f2857z2 || this.f2779f.m1918g();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        AbstractC0585b0 abstractC0585b0;
        int childCount;
        int itemDecorationCount;
        AbstractC0585b0 abstractC0585b1;
        int i11;
        int iM17259g;
        int iM17259g2;
        boolean z9 = this.f2845v4;
        ArrayList arrayList = this.f2802l2;
        if (z9 && (childCount = getChildCount()) != 0 && (itemDecorationCount = getItemDecorationCount()) != 0) {
            ArrayList arrayList2 = null;
            for (int i12 = 0; i12 < itemDecorationCount; i12++) {
                int itemDecorationCount2 = getItemDecorationCount();
                if (i12 < 0 || i12 >= itemDecorationCount2) {
                    throw new IndexOutOfBoundsException(i12 + " is an invalid index for size " + itemDecorationCount2);
                }
                Object obj = (AbstractC8126b0) arrayList.get(i12);
                if (obj instanceof InterfaceC8152o0) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add((InterfaceC8152o0) obj);
                }
            }
            if (arrayList2 != null) {
                AbstractC0589d0 layoutManager = getLayoutManager();
                boolean z11 = !(layoutManager instanceof GridLayoutManager) ? !((layoutManager instanceof LinearLayoutManager) && ((LinearLayoutManager) layoutManager).f2655p == 1) : ((GridLayoutManager) layoutManager).f2641F > 1;
                float dimension = getContext().getResources().getDimension(com.samsung.android.app.smartcapture.R.dimen.sesl_rounded_corner_radius);
                float[][] fArr = this.f2849w4;
                char c11 = 2;
                char c12 = 3;
                if (fArr == null || fArr.length < childCount) {
                    fArr = (float[][]) Array.newInstance((Class<?>) Float.TYPE, childCount, 4);
                    this.f2849w4 = fArr;
                } else {
                    for (int i13 = 0; i13 < childCount; i13++) {
                        float[] fArr2 = fArr[i13];
                        fArr2[0] = 0.0f;
                        fArr2[1] = 0.0f;
                        fArr2[2] = 0.0f;
                        fArr2[3] = 0.0f;
                    }
                }
                int i14 = 0;
                while (i14 < childCount) {
                    View childAt = getChildAt(i14);
                    char c13 = c11;
                    int size = arrayList2.size();
                    char c14 = c12;
                    for (int i15 = 0; i15 < size; i15++) {
                        C7190u c7190u = (C7190u) ((InterfaceC8152o0) arrayList2.get(i15));
                        c7190u.getClass();
                        ViewHolder viewHolderM1807Y = m1807Y(childAt);
                        PreferenceViewHolder preferenceViewHolder = viewHolderM1807Y instanceof PreferenceViewHolder ? (PreferenceViewHolder) viewHolderM1807Y : null;
                        if (!c7190u.f30520d.f30526X || preferenceViewHolder == null) {
                            i11 = 0;
                        } else {
                            i11 = preferenceViewHolder.f2602C ? preferenceViewHolder.f2601B : 0;
                            if (!preferenceViewHolder.f2603D && m1756W(childAt) == 0) {
                                i11 |= 3;
                            }
                        }
                        if (i11 != 0) {
                            ViewHolder viewHolderM1807Y2 = m1807Y(childAt);
                            PreferenceViewHolder preferenceViewHolder2 = viewHolderM1807Y2 instanceof PreferenceViewHolder ? (PreferenceViewHolder) viewHolderM1807Y2 : null;
                            if (preferenceViewHolder2 != null && preferenceViewHolder2.f2603D && z11) {
                                int i16 = i11 & 3;
                                if (i16 != 0 && (iM17259g2 = AbstractC8125b.m17259g(this, i14, true)) >= 0) {
                                    AbstractC8125b.m17255a(dimension, i16, fArr[iM17259g2]);
                                }
                                int i17 = i11 & 12;
                                if (i17 != 0 && (iM17259g = AbstractC8125b.m17259g(this, i14, false)) >= 0) {
                                    AbstractC8125b.m17255a(dimension, i17, fArr[iM17259g]);
                                }
                            } else {
                                AbstractC8125b.m17255a(dimension, i11, fArr[i14]);
                            }
                        }
                    }
                    i14++;
                    c11 = c13;
                    c12 = c14;
                }
                char c15 = c11;
                char c16 = c12;
                int i18 = (!this.f2804l4 || !this.f2808m4 || this.f2816o4 == -1 || canScrollVertically(-1) || (canScrollVertically(1) && ((abstractC0585b1 = this.f2701I2) == null || !abstractC0585b1.mo1934f()))) ? -1 : this.f2816o4;
                if (i18 != -1) {
                    int paddingLeft = getPaddingLeft();
                    int width = getWidth() - getPaddingRight();
                    for (int i19 = 0; i19 < childCount; i19++) {
                        View childAt2 = getChildAt(i19);
                        if (childAt2.getBottom() == i18) {
                            if (childAt2.getLeft() <= paddingLeft) {
                                AbstractC8125b.m17255a(dimension, 4, fArr[i19]);
                            }
                            if (childAt2.getRight() >= width) {
                                AbstractC8125b.m17255a(dimension, 8, fArr[i19]);
                            }
                        }
                    }
                }
                for (int i21 = 0; i21 < childCount; i21++) {
                    float[] fArr3 = fArr[i21];
                    View view = getChildAt(i21);
                    float f11 = fArr3[0];
                    float f12 = fArr3[1];
                    float f13 = fArr3[c15];
                    float f14 = fArr3[c16];
                    AbstractC6405j.m14278f(view, "view");
                    SeslStrokeDrawable seslStrokeDrawableM21798d = C12263a.m21798d(view);
                    if (seslStrokeDrawableM21798d != null) {
                        seslStrokeDrawableM21798d.m837o(f11, f12, f13, f14);
                    }
                }
            }
        }
        super.dispatchDraw(canvas);
        if (!this.f2846v5 || this.f2842u5 == null) {
            canvas2 = canvas;
        } else {
            Paint paint = new Paint();
            paint.setColor(-16776961);
            paint.setAlpha(64);
            paint.setStyle(Paint.Style.FILL);
            Rect rect = this.f2842u5;
            canvas.drawRect(rect.left, rect.top, rect.right, rect.bottom, paint);
            paint.setAlpha(ScoverState.TYPE_NFC_SMART_COVER);
            paint.setStrokeWidth(10.0f);
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setStyle(Paint.Style.STROKE);
            Rect rect2 = this.f2842u5;
            float f15 = rect2.left;
            float f16 = rect2.top;
            float f17 = rect2.right;
            float f18 = rect2.bottom;
            canvas2 = canvas;
            canvas2.drawRect(f15, f16, f17, f18, paint);
        }
        int size2 = arrayList.size();
        for (int i22 = 0; i22 < size2; i22++) {
            ((AbstractC8126b0) arrayList.get(i22)).mo15512c(canvas2, this);
        }
        int width2 = getWidth();
        int paddingLeft2 = getPaddingLeft();
        int paddingRight = getPaddingRight();
        boolean z12 = this.f2804l4;
        Paint paint2 = this.f2828r4;
        if (z12 && ((this.f2816o4 != -1 || this.f2820p4 != -1) && !canScrollVertically(-1) && (!canScrollVertically(1) || ((abstractC0585b0 = this.f2701I2) != null && abstractC0585b0.mo1934f())))) {
            ValueAnimator valueAnimator = this.f2836t3;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                this.f2824q4 = this.f2816o4;
            }
            AbstractC0585b0 abstractC0585b2 = this.f2701I2;
            if (abstractC0585b2 != null && abstractC0585b2.mo1934f()) {
                int pendingAnimFlag = getPendingAnimFlag();
                if (pendingAnimFlag == 8) {
                    this.f2840u3 = true;
                } else if (pendingAnimFlag == 1) {
                    this.f2844v3 = true;
                }
                boolean z13 = this.f2812n4;
                C0588d c0588d = this.f2830s;
                View viewM1939d = z13 ? this.f2816o4 != -1 ? c0588d.m1939d(0) : getChildAt(0) : this.f2816o4 != -1 ? c0588d.m1939d(c0588d.m1940e() - 1) : getChildAt(getChildCount() - 1);
                if (viewM1939d != null) {
                    if (!this.f2840u3 && !this.f2844v3) {
                        this.f2824q4 = viewM1939d.getHeight() + Math.round(viewM1939d.getY());
                    } else if (this.f2836t3 == null) {
                        AbstractC0585b0 itemAnimator = getItemAnimator();
                        if ((itemAnimator instanceof C0610o) && this.f2848w3 == -1) {
                            this.f2848w3 = ((C0610o) itemAnimator).f3040q;
                        }
                        if (this.f2840u3) {
                            this.f2836t3 = ValueAnimator.ofInt(this.f2848w3, viewM1939d.getHeight() + ((int) viewM1939d.getY()));
                        } else if (this.f2844v3) {
                            this.f2836t3 = ValueAnimator.ofInt(this.f2848w3, viewM1939d.getBottom());
                        } else {
                            Log.d("SeslRecyclerView", "Not set only add/remove anim");
                        }
                        this.f2836t3.setDuration(330L);
                        this.f2836t3.addListener(this.f2695G3);
                        this.f2836t3.addUpdateListener(new C4708o(5, this));
                        this.f2836t3.start();
                    }
                }
                invalidate();
            }
            int i23 = this.f2816o4;
            if (i23 != -1 || this.f2824q4 != i23 || this.f2840u3) {
                canvas2.drawRect(0.0f, this.f2824q4, width2, getBottom(), paint2);
                if (this.f2808m4) {
                    int bottom = getBottom();
                    C9361d c9361d = this.f2833s4;
                    c9361d.f38404k.set(paddingLeft2, this.f2824q4, width2 - paddingRight, bottom);
                    c9361d.m18528d(canvas2);
                }
            }
        }
        this.f2848w3 = this.f2816o4;
        if (this.f2796j4) {
            int height = getHeight();
            if (paddingLeft2 > 0) {
                canvas2.drawRect(0.0f, 0.0f, paddingLeft2, height, paint2);
            }
            if (paddingRight > 0) {
                canvas2 = canvas;
                canvas2.drawRect(width2 - paddingRight, 0.0f, width2, height, paint2);
            } else {
                canvas2 = canvas;
            }
        }
        C1543n c1543n = this.f2853x4;
        if (c1543n.f6273e) {
            c1543n.m3426j(canvas2, this.f2856y4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:172:0x022d  */
    /* JADX WARN: Code duplicated, block: B:18:0x004f  */
    /* JADX WARN: Code duplicated, block: B:273:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:290:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:292:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:294:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:295:0x03fc  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        boolean zBooleanValue;
        boolean z9;
        int i11;
        int i12;
        int i13;
        int i14;
        long j11;
        AbstractC8132e0 abstractC8132e0;
        int i15;
        if (this.f2790i2 == null) {
            Log.d("SeslRecyclerView", "No adapter attached; skipping hover scroll");
            return super.dispatchHoverEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        int toolType = motionEvent.getToolType(0);
        if ((action == 7 || action == 9) && toolType == 2) {
            this.f2681B4 = true;
        } else if (action == 10) {
            this.f2681B4 = false;
        }
        Method methodM21105d = AbstractC11804m6.m21105d(TextView.class, "hidden_semIsTextViewHovered", new Class[0]);
        if (methodM21105d != null) {
            Object objM21109h = AbstractC11804m6.m21109h(null, methodM21105d, new Object[0]);
            if (objM21109h instanceof Boolean) {
                zBooleanValue = ((Boolean) objM21109h).booleanValue();
            } else {
                zBooleanValue = false;
            }
        } else {
            zBooleanValue = false;
        }
        this.f2693F4 = zBooleanValue;
        boolean z11 = this.f2729Q3;
        if (!zBooleanValue && this.f2690E4 && z11 && (motionEvent.getButtonState() == 32 || motionEvent.getButtonState() == 2)) {
            this.f2687D4 = true;
        } else {
            this.f2687D4 = false;
        }
        this.f2690E4 = this.f2693F4;
        boolean z12 = this.f2712L3;
        Context context = this.f2811n3;
        if (action == 9) {
            this.f2739T4 = true;
            if (this.f2781f4) {
                m1819j();
            }
            if (!this.f2736S4) {
                this.f2739T4 = false;
            }
            if (this.f2739T4 && toolType == 2) {
                boolean z13 = Settings.System.getInt(context.getContentResolver(), AbstractC12521ma.m22029a(), 0) == 1;
                try {
                    z9 = Settings.System.getInt(context.getContentResolver(), "car_mode_on") == 1;
                } catch (Settings.SettingNotFoundException unused) {
                    Log.i("SeslRecyclerView", "dispatchHoverEvent car_mode_on SettingNotFoundException");
                }
                if (!z13 || z9) {
                    this.f2739T4 = false;
                }
                if (z13 && z11 && !this.f2684C4 && z12 && (motionEvent.getButtonState() == 32 || motionEvent.getButtonState() == 2)) {
                    m1786J0(motionEvent, AbstractC12451ib.m21959b());
                    this.f2684C4 = true;
                }
            }
            if (this.f2739T4 && toolType == 3) {
                this.f2739T4 = false;
            }
        } else if (action == 7) {
            if ((z11 && !this.f2684C4 && z12 && motionEvent.getToolType(0) == 2 && (motionEvent.getButtonState() == 32 || motionEvent.getButtonState() == 2)) || this.f2687D4) {
                m1786J0(motionEvent, AbstractC12451ib.m21959b());
                this.f2684C4 = true;
            } else if (z11 && this.f2684C4 && motionEvent.getButtonState() != 32 && motionEvent.getButtonState() != 2) {
                m1786J0(motionEvent, AbstractC12451ib.m21958a());
                this.f2684C4 = false;
            }
        } else if (action == 10 && this.f2684C4) {
            m1786J0(motionEvent, AbstractC12451ib.m21958a());
            this.f2684C4 = false;
        }
        if (!this.f2739T4) {
            return super.dispatchHoverEvent(motionEvent);
        }
        boolean zMo1733e = this.f2794j2.mo1733e();
        int y6 = (int) (zMo1733e ? motionEvent.getY() : motionEvent.getX());
        int x2 = (int) (zMo1733e ? motionEvent.getX() : motionEvent.getY());
        int width = zMo1733e ? getWidth() : getHeight();
        boolean zM1825m = this.f2773d4 > 0 ? true : m1825m();
        boolean zM1827n = m1827n();
        Rect rect = this.f2842u5;
        boolean z14 = rect != null && rect.top > 0;
        boolean z15 = motionEvent.getToolType(0) == 2;
        int i16 = this.f2746V4 + this.f2752X4;
        boolean z16 = z15;
        HandlerC0621y handlerC0621y = this.f2797j5;
        if ((x2 <= i16 || x2 >= ((width - this.f2749W4) - this.f2755Y4) - this.f2773d4) && y6 > 0) {
            if (y6 <= (zMo1733e ? getBottom() : getRight()) && ((zM1827n || zM1825m || z14) && (x2 < 0 || x2 > this.f2746V4 + this.f2752X4 || zM1827n || !this.f2723O4))) {
                int i17 = (width - this.f2749W4) - this.f2755Y4;
                int i18 = this.f2773d4;
                if ((x2 < i17 - i18 || x2 > width - i18 || zM1825m || !this.f2723O4) && ((!z16 || (motionEvent.getButtonState() != 32 && motionEvent.getButtonState() != 2)) && z16 && !((KeyguardManager) context.getSystemService("keyguard")).inKeyguardRestrictedInputMode())) {
                    if (this.f2781f4 && (i14 = this.f2773d4) > 0 && i14 != this.f2777e4) {
                        m1819j();
                    }
                    if (!this.f2733R4) {
                        this.f2717M4 = System.currentTimeMillis();
                    }
                    if (this.f2773d4 != 0) {
                        Rect rect2 = new Rect();
                        getLocalVisibleRect(rect2);
                        if (width <= rect2.bottom) {
                            i11 = 0;
                        } else {
                            i11 = this.f2773d4;
                        }
                    } else {
                        i11 = 0;
                    }
                    if (this.f2742U4) {
                        i12 = 7;
                        if (action == 7) {
                            this.f2720N4 = x2 <= this.f2746V4 + this.f2752X4 ? 2 : 1;
                        }
                    } else {
                        i12 = 7;
                    }
                    if (action != i12) {
                        if (action == 9) {
                            this.f2733R4 = true;
                            if (x2 < 0 || x2 > this.f2746V4 + this.f2752X4) {
                                if (x2 >= ((width - this.f2749W4) - this.f2755Y4) - i11 && x2 <= width - i11 && !handlerC0621y.hasMessages(0)) {
                                    this.f2706J4 = System.currentTimeMillis();
                                    i13 = 1;
                                    m1786J0(motionEvent, m1809c0(true, zMo1733e));
                                    this.f2720N4 = 1;
                                    handlerC0621y.sendEmptyMessage(0);
                                    return i13;
                                }
                            } else if (!handlerC0621y.hasMessages(0)) {
                                this.f2706J4 = System.currentTimeMillis();
                                m1786J0(motionEvent, m1809c0(false, zMo1733e));
                                this.f2720N4 = 2;
                                handlerC0621y.sendEmptyMessage(0);
                            }
                        } else if (action == 10) {
                            if (handlerC0621y.hasMessages(0)) {
                                handlerC0621y.removeMessages(0);
                            }
                            if (this.f2704J2 == 1) {
                                setScrollState(0);
                            }
                            m1786J0(motionEvent, AbstractC12451ib.m21958a());
                            this.f2706J4 = 0L;
                            this.f2717M4 = 0L;
                            this.f2723O4 = false;
                            this.f2733R4 = false;
                            this.f2726P4 = false;
                            if (this.f2730Q4 != 0) {
                                this.f2730Q4 = 0;
                                AbstractC8132e0 abstractC8132e1 = this.f2764b3;
                                if (abstractC8132e1 != null) {
                                    abstractC8132e1.mo17261a(0);
                                }
                            }
                            return super.dispatchHoverEvent(motionEvent);
                        }
                        return true;
                    }
                    if (!this.f2733R4) {
                        this.f2733R4 = true;
                        motionEvent.setAction(10);
                        return super.dispatchHoverEvent(motionEvent);
                    }
                    if (x2 < 0 || x2 > this.f2746V4 + this.f2752X4) {
                        if (x2 < ((width - this.f2749W4) - this.f2755Y4) - i11 || x2 > width - i11) {
                            if (handlerC0621y.hasMessages(0)) {
                                handlerC0621y.removeMessages(0);
                                if (this.f2704J2 == 1) {
                                    setScrollState(0);
                                }
                            }
                            m1786J0(motionEvent, AbstractC12451ib.m21958a());
                            this.f2706J4 = 0L;
                            this.f2717M4 = 0L;
                            this.f2723O4 = false;
                            this.f2733R4 = false;
                            this.f2726P4 = false;
                        } else if (!handlerC0621y.hasMessages(0)) {
                            this.f2706J4 = System.currentTimeMillis();
                            if (!this.f2723O4 || this.f2720N4 == 2) {
                                i13 = 1;
                                m1786J0(motionEvent, m1809c0(true, zMo1733e));
                            } else {
                                i13 = 1;
                            }
                            this.f2720N4 = i13;
                            handlerC0621y.sendEmptyMessage(0);
                            return i13;
                        }
                    } else if (!handlerC0621y.hasMessages(0)) {
                        this.f2706J4 = System.currentTimeMillis();
                        if (!this.f2723O4 || this.f2720N4 == 1) {
                            m1786J0(motionEvent, m1809c0(false, zMo1733e));
                        }
                        this.f2720N4 = 2;
                        handlerC0621y.sendEmptyMessage(0);
                    }
                    return true;
                }
            }
        }
        if (this.f2781f4 && (i15 = this.f2773d4) > 0 && i15 != this.f2777e4) {
            m1819j();
        }
        if (handlerC0621y.hasMessages(0)) {
            handlerC0621y.removeMessages(0);
            m1786J0(motionEvent, AbstractC12451ib.m21958a());
            if (this.f2704J2 == 1) {
                setScrollState(0);
            }
        }
        if ((x2 <= this.f2746V4 + this.f2752X4 || x2 >= ((width - this.f2749W4) - this.f2755Y4) - this.f2773d4) && y6 > 0) {
            if (y6 > (zMo1733e ? getBottom() : getRight())) {
                this.f2723O4 = false;
            }
        } else {
            this.f2723O4 = false;
        }
        if (!this.f2733R4) {
            j11 = 0;
            if (this.f2717M4 != 0) {
            }
            this.f2706J4 = j11;
            this.f2717M4 = j11;
            this.f2733R4 = false;
            this.f2726P4 = false;
            if (action == 10) {
                if (this.f2730Q4 != 0) {
                    this.f2730Q4 = 0;
                    abstractC8132e0 = this.f2764b3;
                    if (abstractC8132e0 != null) {
                        abstractC8132e0.mo17261a(0);
                    }
                } else {
                    this.f2723O4 = false;
                }
                m1786J0(motionEvent, AbstractC12451ib.m21958a());
            }
            return super.dispatchHoverEvent(motionEvent);
        }
        j11 = 0;
        m1786J0(motionEvent, AbstractC12451ib.m21958a());
        this.f2706J4 = j11;
        this.f2717M4 = j11;
        this.f2733R4 = false;
        this.f2726P4 = false;
        if (action == 10) {
            if (this.f2730Q4 != 0) {
                this.f2730Q4 = 0;
                abstractC8132e0 = this.f2764b3;
                if (abstractC8132e0 != null) {
                    abstractC8132e0.mo17261a(0);
                }
            } else {
                this.f2723O4 = false;
            }
            m1786J0(motionEvent, AbstractC12451ib.m21958a());
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 19 || keyCode == 20) {
            if (keyEvent.getAction() == 0) {
                this.f2782f5 = true;
            }
        } else if (keyCode == 66 && this.f2793i5 && this.f2850w5) {
            int action = keyEvent.getAction();
            C4679l c4679l = this.f2789h5;
            if (action == 0) {
                View focusedChild = getFocusedChild();
                if (focusedChild != null) {
                    c4679l.m12140M(focusedChild);
                }
            } else {
                c4679l.m12141N();
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f11, float f12, boolean z9) {
        return getScrollingChildHelper().m11283a(f11, f12, z9);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f11, float f12) {
        return getScrollingChildHelper().m11284b(f11, f12);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i11, int i12, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m11285c(i11, i12, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i11, int i12, int i13, int i14, int[] iArr) {
        return getScrollingChildHelper().m11286d(i11, i12, i13, i14, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int iComputeVerticalScrollExtent;
        AbstractC0589d0 abstractC0589d0;
        if (!AbstractC10017a.m19285a()) {
            return m1770B(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m1799Q0();
            boolean zM1770B = m1770B(motionEvent);
            if (zM1770B && AbstractC10236q6.m19497b(motionEvent) && (abstractC0589d0 = this.f2794j2) != null && abstractC0589d0.mo1735f() && !this.f2794j2.mo1733e() && AbstractC12522mb.m22030a(this)) {
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                if (this.f2677A3 > 0 && m1794N0(2, 0)) {
                    this.f2680B3 = true;
                    this.f2689E3 = 0;
                    this.f2692F3 = motionEvent.getY();
                    if (this.f2781f4) {
                        m1819j();
                    }
                }
            }
            return zM1770B;
        }
        if (!this.f2680B3) {
            return m1770B(motionEvent);
        }
        int i11 = this.f2689E3;
        motionEvent.offsetLocation(0.0f, i11);
        float y6 = motionEvent.getY();
        this.f2686D3 = 0;
        this.f2683C3 = actionMasked == 2;
        try {
            boolean zM1770B2 = m1770B(motionEvent);
            this.f2683C3 = false;
            motionEvent.offsetLocation(0.0f, -i11);
            if (actionMasked == 1 || actionMasked == 3) {
                m1799Q0();
            }
            if (actionMasked == 2 && this.f2680B3) {
                float f11 = y6 - this.f2692F3;
                this.f2692F3 = y6;
                if (((f11 < 0.0f && !m1827n()) || (f11 > 0.0f && !m1825m())) && (iComputeVerticalScrollExtent = computeVerticalScrollExtent()) > 0) {
                    int iComputeVerticalScrollRange = ((int) (((computeVerticalScrollRange() + getHeight()) / iComputeVerticalScrollExtent) * f11)) - this.f2686D3;
                    if (f11 > 0.0f && iComputeVerticalScrollRange > 0) {
                        m1771B0(iComputeVerticalScrollRange);
                        return zM1770B2;
                    }
                    if (f11 < 0.0f && iComputeVerticalScrollRange < 0) {
                        int[] iArr = this.f2699H3;
                        iArr[0] = 0;
                        iArr[1] = 0;
                        if (m1777E0(0, 0, 0, iComputeVerticalScrollRange, this.f2799k3, 0, iArr)) {
                            this.f2689E3 += this.f2799k3[1];
                            m1821k(iArr[1]);
                        }
                    }
                }
            }
            return zM1770B2;
        } catch (Throwable th2) {
            this.f2683C3 = false;
            motionEvent.offsetLocation(0.0f, -i11);
            if (actionMasked == 1 || actionMasked == 3) {
                m1799Q0();
            }
            throw th2;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z9;
        super.draw(canvas);
        ArrayList arrayList = this.f2802l2;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((AbstractC8126b0) arrayList.get(i11)).mo15577b(canvas, this);
        }
        EdgeEffect edgeEffect = this.f2688E2;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z9 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f2710L ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f2688E2;
            z9 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.f2691F2;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f2710L) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f2691F2;
            z9 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.f2694G2;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f2710L ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f2694G2;
            z9 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.f2698H2;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f2710L) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f2698H2;
            z9 |= edgeEffect8 != null && edgeEffect8.draw(canvas);
            canvas.restoreToCount(iSave4);
        }
        if ((z9 || this.f2701I2 == null || arrayList.size() <= 0 || !this.f2701I2.mo1934f()) ? z9 : true) {
            postInvalidateOnAnimation();
        }
        if (!this.f2729Q3 || this.f2794j2 == null) {
            return;
        }
        if (this.f2741U3 == 0 && this.f2745V3 == 0) {
            return;
        }
        int iM1791M = m1791M();
        int iM1795O = m1795O();
        int i12 = this.f2754Y3;
        if (i12 >= iM1791M && i12 <= iM1795O) {
            View viewMo1751r = this.f2794j2.mo1751r(i12);
            this.f2751X3 = viewMo1751r;
            this.f2735S3 = (viewMo1751r != null ? viewMo1751r.getTop() : 0) + this.f2757Z3;
        }
        int i13 = this.f2735S3;
        int i14 = this.f2738T3;
        int i15 = i13 < i14 ? i13 : i14;
        this.f2745V3 = i15;
        if (i14 > i13) {
            i13 = i14;
        }
        int i16 = this.f2741U3;
        int i17 = this.f2748W3;
        Rect rect = this.f2765b4;
        rect.set(i16, i15, i17, i13);
        Drawable drawable = this.f2761a4;
        drawable.setBounds(rect);
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j11) {
        return super.drawChild(canvas, view, j11);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m1811e0() {
        if (this.f2802l2.size() == 0) {
            return;
        }
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 != null) {
            abstractC0589d0.mo1730c("Cannot invalidate item decorations during a scroll or layout");
        }
        m1818i0();
        requestLayout();
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m1812f0() {
        return this.f2679B2 > 0;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0156  */
    /* JADX WARN: Code duplicated, block: B:115:0x0159  */
    /* JADX WARN: Code duplicated, block: B:169:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:188:0x0226  */
    /* JADX WARN: Code duplicated, block: B:198:0x0240  */
    /* JADX WARN: Code duplicated, block: B:200:0x024a  */
    /* JADX WARN: Code duplicated, block: B:202:0x024e  */
    /* JADX WARN: Code duplicated, block: B:203:0x0257  */
    /* JADX WARN: Code duplicated, block: B:206:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x004b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0110 A[EDGE_INSN: B:91:0x0110->B:98:0x0125 BREAK  A[LOOP:0: B:93:0x0116->B:97:0x011e]] */
    /* JADX WARN: Code duplicated, block: B:92:0x0112  */
    /* JADX WARN: Code duplicated, block: B:95:0x011a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x011e A[LOOP:0: B:93:0x0116->B:97:0x011e, LOOP_END] */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i11) {
        View viewMo1678a0;
        boolean z9;
        View focusedChild;
        int i12;
        int top;
        int top2;
        int i13;
        byte b9;
        View viewM1789L;
        Object parent;
        boolean z11;
        boolean z12;
        this.f2794j2.getClass();
        boolean z13 = true;
        boolean z14 = (this.f2790i2 == null || this.f2794j2 == null || m1812f0() || this.f2835t2) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        C0603k0 c0603k0 = this.f2760a3;
        C0597h0 c0597h0 = this.f2771d;
        if (z14 && (i11 == 2 || i11 == 1)) {
            if (this.f2794j2.mo1735f()) {
                if (focusFinder.findNextFocus(this, view, i11 == 2 ? 130 : 33) == null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            } else {
                z12 = false;
            }
            if (!z12 && this.f2794j2.mo1733e()) {
                z12 = focusFinder.findNextFocus(this, view, (this.f2794j2.m1966I() == 1) ^ (i11 == 2) ? 66 : 17) == null;
            }
            if (z12) {
                m1835s();
                if (m1789L(view) != null) {
                    m1792M0();
                    this.f2794j2.mo1678a0(view, i11, c0597h0, c0603k0);
                    m1798P0(false);
                }
                return null;
            }
            viewMo1678a0 = focusFinder.findNextFocus(this, view, i11);
            if (viewMo1678a0 == null) {
            }
            if (viewMo1678a0 != null) {
                viewM1789L = m1789L(viewMo1678a0);
                if (viewM1789L instanceof ViewGroup) {
                    if (view == null) {
                        parent = view.getParent();
                        while (true) {
                            if (parent instanceof View) {
                                z11 = false;
                                break;
                            }
                            if (parent == viewM1789L) {
                                z11 = true;
                                break;
                            }
                            parent = ((View) parent).getParent();
                        }
                    } else {
                        z11 = false;
                        break;
                    }
                    if (z11) {
                        m1850z0(viewM1789L, null);
                        return view;
                    }
                }
            }
            if (viewMo1678a0 == null) {
                z9 = false;
            } else {
                z9 = false;
            }
            if (!z9) {
                if (viewMo1678a0 != null) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                if (!z13) {
                    viewMo1678a0 = super.focusSearch(view, i11);
                }
            }
            focusedChild = getFocusedChild();
            if (focusedChild != null) {
                if (i11 == 130) {
                    top = focusedChild.getBottom();
                    top2 = getBottom();
                } else {
                    if (i11 == 33) {
                        top = focusedChild.getTop();
                        top2 = getTop();
                    } else {
                        i12 = 0;
                    }
                    ((StaggeredGridLayoutManager) this.f2794j2).m1907i1(i12, c0597h0, c0603k0);
                    this.f2782f5 = false;
                }
                i12 = top - top2;
                ((StaggeredGridLayoutManager) this.f2794j2).m1907i1(i12, c0597h0, c0603k0);
                this.f2782f5 = false;
            }
            return viewMo1678a0;
        }
        View viewFindNextFocus = focusFinder.findNextFocus(this, view, i11);
        if (viewFindNextFocus == null && z14) {
            m1835s();
            if (m1789L(view) != null) {
                m1792M0();
                viewMo1678a0 = this.f2794j2.mo1678a0(view, i11, c0597h0, c0603k0);
                m1798P0(false);
            }
            return null;
        }
        viewMo1678a0 = viewFindNextFocus;
        if (viewMo1678a0 == null && !viewMo1678a0.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i11);
            }
            if ((i11 == 33 && view != null && view.getBottom() < viewMo1678a0.getBottom() && !canScrollVertically(-1)) || ((i11 == 130 && !canScrollVertically(1)) || (this.f2759a && m1756W(viewMo1678a0) == 0))) {
                return super.focusSearch(view, i11);
            }
            m1850z0(viewMo1678a0, null);
            return view;
        }
        if (viewMo1678a0 != null && viewMo1678a0.hasFocusable() && i11 == 33) {
            viewM1789L = m1789L(viewMo1678a0);
            if ((viewM1789L instanceof ViewGroup) && m1756W(viewM1789L) == 0) {
                if (view == null) {
                    parent = view.getParent();
                    while (true) {
                        if (parent instanceof View) {
                            z11 = false;
                            break;
                        }
                        if (parent == viewM1789L) {
                            z11 = true;
                            break;
                        }
                        parent = ((View) parent).getParent();
                    }
                } else {
                    z11 = false;
                    break;
                }
                if (z11 && focusFinder.findNextFocus((ViewGroup) viewM1789L, view, i11) == null && ((canScrollVertically(-1) || m1779F0() != 0) && viewM1789L.getTop() < getEffectiveAvailableBounds().top)) {
                    m1850z0(viewM1789L, null);
                    return view;
                }
            }
        }
        if (viewMo1678a0 == null && m1789L(viewMo1678a0) == null) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (!z9) {
            if (viewMo1678a0 != null || viewMo1678a0 == this || viewMo1678a0 == view) {
                z13 = false;
            } else if (m1789L(viewMo1678a0) == null) {
                z13 = false;
            } else if (view != null && m1789L(view) != null) {
                int width = view.getWidth();
                int height = view.getHeight();
                Rect rect = this.f2727Q;
                rect.set(0, 0, width, height);
                int width2 = viewMo1678a0.getWidth();
                int height2 = viewMo1678a0.getHeight();
                Rect rect2 = this.f2743V1;
                rect2.set(0, 0, width2, height2);
                offsetDescendantRectToMyCoords(view, rect);
                offsetDescendantRectToMyCoords(viewMo1678a0, rect2);
                int i14 = this.f2794j2.m1966I() == 1 ? -1 : 1;
                int i15 = rect.left;
                int i16 = rect2.left;
                if ((i15 < i16 || rect.right <= i16) && rect.right < rect2.right) {
                    i13 = 1;
                } else {
                    int i17 = rect.right;
                    int i18 = rect2.right;
                    i13 = ((i17 > i18 || i15 >= i18) && i15 > i16) ? -1 : 0;
                }
                int i19 = rect.top;
                int i21 = rect2.top;
                if ((i19 < i21 || rect.bottom <= i21) && rect.bottom < rect2.bottom) {
                    b9 = 1;
                } else {
                    int i22 = rect.bottom;
                    int i23 = rect2.bottom;
                    b9 = ((i22 > i23 || i19 >= i23) && i19 > i21) ? (byte) -1 : (byte) 0;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 17) {
                            if (i11 != 33) {
                                if (i11 != 66) {
                                    if (i11 != 130) {
                                        StringBuilder sb2 = new StringBuilder("Invalid direction: ");
                                        sb2.append(i11);
                                        throw new IllegalArgumentException(AbstractC6317a.m14165i(this, sb2));
                                    }
                                    if (b9 <= 0) {
                                        z13 = false;
                                    }
                                } else if (i13 <= 0) {
                                    z13 = false;
                                }
                            } else if (b9 >= 0) {
                                z13 = false;
                            }
                        } else if (i13 >= 0) {
                            z13 = false;
                        }
                    } else if (b9 <= 0 && (b9 != 0 || i13 * i14 <= 0)) {
                        z13 = false;
                    }
                } else if (b9 >= 0 && (b9 != 0 || i13 * i14 >= 0)) {
                    z13 = false;
                }
            }
            if (!z13) {
                viewMo1678a0 = super.focusSearch(view, i11);
            }
        }
        focusedChild = getFocusedChild();
        if (focusedChild != null && this.f2782f5 && viewMo1678a0 == null && (this.f2794j2 instanceof StaggeredGridLayoutManager)) {
            if (i11 == 130) {
                top = focusedChild.getBottom();
                top2 = getBottom();
            } else {
                if (i11 == 33) {
                    top = focusedChild.getTop();
                    top2 = getTop();
                } else {
                    i12 = 0;
                }
                ((StaggeredGridLayoutManager) this.f2794j2).m1907i1(i12, c0597h0, c0603k0);
                this.f2782f5 = false;
            }
            i12 = top - top2;
            ((StaggeredGridLayoutManager) this.f2794j2).m1907i1(i12, c0597h0, c0603k0);
            this.f2782f5 = false;
        }
        return viewMo1678a0;
    }

    /* JADX INFO: renamed from: g */
    public final void m1813g(ViewHolder viewHolder) {
        View view = viewHolder.f2861a;
        boolean z9 = view.getParent() == this;
        this.f2771d.m2004m(m1807Y(view));
        if (viewHolder.m1874j()) {
            this.f2830s.m1937b(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z9) {
            this.f2830s.m1936a(view, -1, true);
            return;
        }
        C0588d c0588d = this.f2830s;
        int iIndexOfChild = c0588d.f2924a.f3073a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            c0588d.f2925b.m2960i(iIndexOfChild);
            c0588d.m1944i(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final boolean m1814g0(MotionEvent motionEvent) {
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        C3896m1 c3896m1M11290a = AbstractC3883i0.m11290a(this);
        if (c3896m1M11290a == null) {
            return false;
        }
        C7141d c7141dMo11294f = c3896m1M11290a.f20458a.mo11294f(16);
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        return motionEvent.getY() + ((float) iArr[1]) >= ((float) (getRootView().getHeight() - c7141dMo11294f.f30403d));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 != null) {
            return abstractC0589d0.mo1697s();
        }
        throw new IllegalStateException(AbstractC6317a.m14165i(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 != null) {
            return abstractC0589d0.mo1699t(getContext(), attributeSet);
        }
        throw new IllegalStateException(AbstractC6317a.m14165i(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public Adapter getAdapter() {
        return this.f2790i2;
    }

    @Override // android.view.View
    public int getBaseline() {
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 == null) {
            return super.getBaseline();
        }
        abstractC0589d0.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i11, int i12) {
        return super.getChildDrawingOrder(i11, i12);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f2710L;
    }

    public C8150n0 getCompatAccessibilityDelegate() {
        return this.f2787h3;
    }

    public AbstractC8124a0 getEdgeEffectFactory() {
        return this.f2685D2;
    }

    public AbstractC0585b0 getItemAnimator() {
        return this.f2701I2;
    }

    public int getItemDecorationCount() {
        return this.f2802l2.size();
    }

    public AbstractC0589d0 getLayoutManager() {
        return this.f2794j2;
    }

    public final InterfaceC8138h0 getLongPressMultiSelectionListener() {
        return null;
    }

    public int getMaxFlingVelocity() {
        return this.f2737T2;
    }

    public int getMinFlingVelocity() {
        return this.f2734S2;
    }

    public long getNanoTime() {
        if (f2668C5) {
            return System.nanoTime();
        }
        return 0L;
    }

    public AbstractC8130d0 getOnFlingListener() {
        return this.f2731R2;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f2747W2;
    }

    public C0595g0 getRecycledViewPool() {
        return this.f2771d.m1994c();
    }

    public int getScrollState() {
        return this.f2704J2;
    }

    /* JADX INFO: renamed from: h */
    public final void m1815h(AbstractC8126b0 abstractC8126b0) {
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 != null) {
            abstractC0589d0.mo1730c("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.f2802l2;
        boolean z9 = false;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(abstractC8126b0);
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (arrayList.get(i11) instanceof InterfaceC8152o0) {
                z9 = true;
                break;
            }
        }
        this.f2845v4 = z9;
        m1818i0();
        requestLayout();
    }

    /* JADX INFO: renamed from: h0 */
    public final void m1816h0(int i11) {
        if (this.f2794j2 == null) {
            return;
        }
        setScrollState(2);
        this.f2794j2.mo1753z0(i11);
        awakenScrollBars();
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().m11287e(0) != null;
    }

    /* JADX INFO: renamed from: i */
    public final void m1817i(AbstractC8132e0 abstractC8132e0) {
        if (this.f2768c3 == null) {
            this.f2768c3 = new ArrayList();
        }
        this.f2768c3.add(abstractC8132e0);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m1818i0() {
        int iM1943h = this.f2830s.m1943h();
        for (int i11 = 0; i11 < iM1943h; i11++) {
            ((C0591e0) this.f2830s.m1942g(i11).getLayoutParams()).f2948c = true;
        }
        ArrayList arrayList = this.f2771d.f2969c;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            C0591e0 c0591e0 = (C0591e0) ((ViewHolder) arrayList.get(i12)).f2861a.getLayoutParams();
            if (c0591e0 != null) {
                c0591e0.f2948c = true;
            }
        }
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.f2814o2;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f2835t2;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f20450d;
    }

    /* JADX INFO: renamed from: j */
    public final void m1819j() {
        int[] iArr = this.f2807m3;
        getLocationInWindow(iArr);
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        int i11 = (abstractC0589d0 == null || !abstractC0589d0.mo1733e()) ? iArr[1] : iArr[0];
        int i12 = this.f2777e4;
        int i13 = this.f2769c4;
        int i14 = i12 - (i13 - i11);
        this.f2773d4 = i14;
        if (i13 - i11 < 0) {
            this.f2777e4 = i14;
            this.f2769c4 = i11;
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final void m1820j0(int i11, int i12, int i13) {
        AbstractC8132e0 abstractC8132e0;
        int i14;
        View viewM1939d;
        int i15 = i11;
        if (this.f2722O3) {
            if (this.f2719N3) {
                this.f2732R3 = i15;
                this.f2735S3 = i12;
                this.f2716M3 = true;
                float f11 = i15;
                float f12 = i12;
                View viewM1785J = m1785J(f11, f12);
                this.f2751X3 = viewM1785J;
                if (viewM1785J == null) {
                    int i16 = (int) (f11 + 0.5f);
                    int i17 = (int) (0.5f + f12);
                    int iM1940e = this.f2830s.m1940e() - 1;
                    int i18 = 0;
                    int i19 = i17;
                    int i21 = EnumC1814f0.EDITION_MAX_VALUE;
                    for (int i22 = iM1940e; i22 >= 0; i22--) {
                        View childAt = getChildAt(i22);
                        if (childAt != null) {
                            int bottom = (childAt.getBottom() + childAt.getTop()) / 2;
                            if (i18 != bottom) {
                                int iAbs = Math.abs(i17 - bottom);
                                if (iAbs < i21) {
                                    i19 = bottom;
                                    i21 = iAbs;
                                    i18 = i19;
                                } else if (!(this.f2794j2 instanceof StaggeredGridLayoutManager)) {
                                    break;
                                } else {
                                    i18 = bottom;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    int i23 = -1;
                    int i24 = -1;
                    int i25 = EnumC1814f0.EDITION_MAX_VALUE;
                    int i26 = EnumC1814f0.EDITION_MAX_VALUE;
                    while (true) {
                        if (iM1940e < 0) {
                            Log.e("SeslRecyclerView", "findNearChildViewUnder didn't find valid child view! " + f11 + ArcCommonLog.TAG_COMMA + f12);
                            viewM1939d = null;
                            break;
                        }
                        View childAt2 = getChildAt(iM1940e);
                        if (childAt2 != null) {
                            int top = childAt2.getTop();
                            int bottom2 = childAt2.getBottom();
                            int left = childAt2.getLeft();
                            int right = childAt2.getRight();
                            if (i19 >= top && i19 <= bottom2) {
                                int iAbs2 = Math.abs(i16 - left);
                                int iAbs3 = Math.abs(i16 - right);
                                if (iAbs2 <= i25) {
                                    i25 = iAbs2;
                                    i23 = iM1940e;
                                }
                                if (iAbs3 <= i26) {
                                    i24 = iM1940e;
                                    i26 = iAbs3;
                                }
                            }
                            if (i19 > bottom2 || iM1940e == 0) {
                                if (i25 < i26) {
                                    viewM1939d = this.f2830s.m1939d(i23);
                                    break;
                                } else {
                                    viewM1939d = this.f2830s.m1939d(i24);
                                    break;
                                }
                            }
                        }
                        iM1940e--;
                    }
                    this.f2751X3 = viewM1939d;
                    if (viewM1939d == null) {
                        Log.e("SeslRecyclerView", "multiSelection, mPenTrackedChild is NULL");
                        this.f2716M3 = false;
                        this.f2719N3 = false;
                        return;
                    }
                }
                this.f2754Y3 = m1757X(this.f2751X3);
                this.f2757Z3 = this.f2735S3 - this.f2751X3.getTop();
                this.f2719N3 = false;
            }
            if (this.f2732R3 == 0 && this.f2735S3 == 0) {
                this.f2732R3 = i15;
                this.f2735S3 = i12;
                this.f2716M3 = true;
            }
            this.f2738T3 = i12;
            if (i12 < 0) {
                this.f2738T3 = 0;
            } else if (i12 > i13) {
                this.f2738T3 = i13;
            }
            int i27 = this.f2732R3;
            this.f2741U3 = i27 < i15 ? i27 : i15;
            int i28 = this.f2735S3;
            int i29 = this.f2738T3;
            if (i28 >= i29) {
                i28 = i29;
            }
            this.f2745V3 = i28;
            if (i15 <= i27) {
                i15 = i27;
            }
            this.f2748W3 = i15;
            int i31 = this.f2746V4 + this.f2752X4;
            HandlerC0621y handlerC0621y = this.f2797j5;
            if (i12 <= i31) {
                if (!this.f2733R4) {
                    this.f2733R4 = true;
                    this.f2717M4 = System.currentTimeMillis();
                    AbstractC8132e0 abstractC8132e1 = this.f2764b3;
                    if (abstractC8132e1 != null) {
                        abstractC8132e1.mo17261a(1);
                    }
                }
                if (!handlerC0621y.hasMessages(0)) {
                    this.f2706J4 = System.currentTimeMillis();
                    this.f2720N4 = 2;
                    handlerC0621y.sendEmptyMessage(0);
                }
            } else if (i12 >= ((i13 - this.f2749W4) - this.f2755Y4) - this.f2773d4) {
                if (this.f2733R4) {
                    i14 = 1;
                } else {
                    i14 = 1;
                    this.f2733R4 = true;
                    this.f2717M4 = System.currentTimeMillis();
                    AbstractC8132e0 abstractC8132e2 = this.f2764b3;
                    if (abstractC8132e2 != null) {
                        abstractC8132e2.mo17261a(1);
                    }
                }
                if (!handlerC0621y.hasMessages(0)) {
                    this.f2706J4 = System.currentTimeMillis();
                    this.f2720N4 = i14;
                    handlerC0621y.sendEmptyMessage(0);
                }
            } else {
                if (this.f2733R4 && (abstractC8132e0 = this.f2764b3) != null) {
                    abstractC8132e0.mo17261a(0);
                }
                this.f2717M4 = 0L;
                this.f2706J4 = 0L;
                this.f2733R4 = false;
                if (handlerC0621y.hasMessages(0)) {
                    handlerC0621y.removeMessages(0);
                    if (this.f2704J2 == 1) {
                        setScrollState(0);
                    }
                }
                this.f2723O4 = false;
            }
            if (this.f2729Q3) {
                invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m1821k(int i11) {
        if (this.f2781f4) {
            if (m1827n() && this.f2773d4 == 0) {
                return;
            }
            int i12 = this.f2773d4 - i11;
            this.f2773d4 = i12;
            if (i12 < 0) {
                this.f2773d4 = 0;
                return;
            }
            int i13 = this.f2777e4;
            if (i12 > i13) {
                this.f2773d4 = i13;
            }
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final void m1822k0() {
        this.f2716M3 = false;
        this.f2719N3 = true;
        this.f2725P3.clear();
        this.f2732R3 = 0;
        this.f2735S3 = 0;
        this.f2738T3 = 0;
        this.f2741U3 = 0;
        this.f2745V3 = 0;
        this.f2748W3 = 0;
        this.f2751X3 = null;
        this.f2757Z3 = 0;
        if (this.f2729Q3) {
            invalidate();
        }
        HandlerC0621y handlerC0621y = this.f2797j5;
        if (handlerC0621y.hasMessages(0)) {
            handlerC0621y.removeMessages(0);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m1823l(String str) {
        if (m1812f0()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException(AbstractC6317a.m14165i(this, new StringBuilder("Cannot call this method while RecyclerView is computing a layout or scrolling")));
        }
        if (this.f2682C2 > 0) {
            Log.w("SeslRecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(AbstractC6317a.m14165i(this, new StringBuilder(""))));
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final void m1824l0(int i11, int i12, int i13, int i14, MotionEvent motionEvent) {
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 == null) {
            Log.e("SeslRecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f2835t2) {
            return;
        }
        int[] iArr = this.f2699H3;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean zMo1733e = abstractC0589d0.mo1733e();
        boolean zMo1735f = this.f2794j2.mo1735f();
        int i15 = zMo1735f ? (zMo1733e ? 1 : 0) | 2 : zMo1733e ? 1 : 0;
        float height = motionEvent == null ? getHeight() / 2.0f : motionEvent.getY();
        float width = motionEvent == null ? getWidth() / 2.0f : motionEvent.getX();
        int iM1846x0 = i11 - m1846x0(height, i11);
        int iM1848y0 = i12 - m1848y0(i12, width);
        m1794N0(i15, 1);
        if (m1847y(zMo1733e ? iM1846x0 : 0, zMo1735f ? iM1848y0 : 0, this.f2699H3, this.f2799k3, 1)) {
            iM1846x0 -= iArr[0];
            iM1848y0 -= iArr[1];
        }
        m1769A0(zMo1733e ? iM1846x0 : 0, zMo1735f ? iM1848y0 : 0, i13, i14, motionEvent, 1);
        RunnableC0614r runnableC0614r = this.f2753Y2;
        if (runnableC0614r != null && (iM1846x0 != 0 || iM1848y0 != 0)) {
            runnableC0614r.m2029a(this, iM1846x0, iM1848y0);
        }
        stopNestedScroll(1);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m1825m() {
        boolean zMo1733e;
        boolean z9;
        int childCount = getChildCount();
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 != null) {
            zMo1733e = abstractC0589d0.mo1733e();
            z9 = this.f2794j2.m1966I() == 1;
        } else {
            zMo1733e = false;
            z9 = false;
        }
        AbstractC0589d0 abstractC0589d1 = this.f2794j2;
        boolean z11 = abstractC0589d1 instanceof LinearLayoutManager ? ((LinearLayoutManager) abstractC0589d1).f2659t : false;
        Adapter adapter = this.f2790i2;
        if (adapter == null) {
            Log.e("SeslRecyclerView", "No adapter attached; skipping canScrollDown");
            return false;
        }
        if (childCount == 0) {
            return false;
        }
        boolean z12 = m1802S((z11 || ((abstractC0589d1 instanceof StaggeredGridLayoutManager) && ((StaggeredGridLayoutManager) abstractC0589d1).f2899w)) ? 0 : adapter.getItemCount() - 1, false) == null;
        for (int i11 = 0; !z12 && i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            Rect rect = this.f2762a5;
            m1760a0(rect, childAt);
            Rect rect2 = this.f2758Z4;
            z12 = !zMo1733e ? !(rect.bottom > getBottom() - rect2.bottom || rect.bottom > getHeight() - rect2.bottom) : !(!z9 ? !(rect.right > getRight() - rect2.right || rect.right > getWidth() - rect2.right) : rect.left >= rect2.left);
        }
        return z12;
    }

    /* JADX INFO: renamed from: m0 */
    public final void m1826m0(int i11, int i12, boolean z9) {
        int i13 = i11 + i12;
        int iM1943h = this.f2830s.m1943h();
        for (int i14 = 0; i14 < iM1943h; i14++) {
            ViewHolder viewHolderM1758Z = m1758Z(this.f2830s.m1942g(i14));
            if (viewHolderM1758Z != null && !viewHolderM1758Z.m1879o()) {
                int i15 = viewHolderM1758Z.f2863c;
                C0603k0 c0603k0 = this.f2760a3;
                if (i15 >= i13) {
                    if (f2674y5) {
                        Log.d("SeslRecyclerView", "offsetPositionRecordsForRemove attached child " + i14 + " holder " + viewHolderM1758Z + " now at position " + (viewHolderM1758Z.f2863c - i12));
                    }
                    viewHolderM1758Z.m1876l(-i12, z9);
                    c0603k0.f2992f = true;
                } else if (i15 >= i11) {
                    if (f2674y5) {
                        Log.d("SeslRecyclerView", "offsetPositionRecordsForRemove attached child " + i14 + " holder " + viewHolderM1758Z + " now REMOVED");
                    }
                    viewHolderM1758Z.m1865a(8);
                    viewHolderM1758Z.m1876l(-i12, z9);
                    viewHolderM1758Z.f2863c = i11 - 1;
                    c0603k0.f2992f = true;
                }
            }
        }
        C0597h0 c0597h0 = this.f2771d;
        ArrayList arrayList = c0597h0.f2969c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ViewHolder viewHolder = (ViewHolder) arrayList.get(size);
            if (viewHolder != null) {
                int i16 = viewHolder.f2863c;
                if (i16 >= i13) {
                    if (f2674y5) {
                        Log.d("SeslRecyclerView", "offsetPositionRecordsForRemove cached " + size + " holder " + viewHolder + " now at position " + (viewHolder.f2863c - i12));
                    }
                    viewHolder.m1876l(-i12, z9);
                } else if (i16 >= i11) {
                    viewHolder.m1865a(8);
                    c0597h0.m1999h(size);
                }
            }
        }
        requestLayout();
    }

    /* JADX INFO: renamed from: n */
    public final boolean m1827n() {
        boolean zMo1733e;
        boolean z9;
        int childCount = getChildCount();
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 != null) {
            zMo1733e = abstractC0589d0.mo1733e();
            z9 = this.f2794j2.m1966I() == 1;
        } else {
            zMo1733e = false;
            z9 = false;
        }
        AbstractC0589d0 abstractC0589d1 = this.f2794j2;
        boolean z11 = abstractC0589d1 instanceof LinearLayoutManager ? ((LinearLayoutManager) abstractC0589d1).f2659t : false;
        Adapter adapter = this.f2790i2;
        if (adapter == null || childCount == 0) {
            return false;
        }
        boolean z12 = m1802S((z11 || ((abstractC0589d1 instanceof StaggeredGridLayoutManager) && ((StaggeredGridLayoutManager) abstractC0589d1).f2899w)) ? adapter.getItemCount() - 1 : 0, false) == null;
        for (int i11 = 0; !z12 && i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            Rect rect = this.f2762a5;
            m1760a0(rect, childAt);
            Rect rect2 = this.f2758Z4;
            z12 = !zMo1733e ? rect.top >= rect2.top : !z9 ? rect.left < rect2.left : !(rect.right <= getRight() - rect2.right && rect.right <= getWidth() - rect2.right);
        }
        return z12;
    }

    /* JADX INFO: renamed from: n0 */
    public final void m1828n0() {
        this.f2679B2++;
    }

    /* JADX INFO: renamed from: o0 */
    public final void m1829o0(boolean z9) {
        int i11;
        AccessibilityManager accessibilityManager;
        int i12 = this.f2679B2 - 1;
        this.f2679B2 = i12;
        if (i12 < 1) {
            if (f2673x5 && i12 < 0) {
                throw new IllegalStateException(AbstractC6317a.m14165i(this, new StringBuilder("layout or scroll counter cannot go below zero.Some calls are not matching")));
            }
            this.f2679B2 = 0;
            if (z9) {
                int i13 = this.f2843v2;
                this.f2843v2 = 0;
                if (i13 != 0 && (accessibilityManager = this.f2851x2) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(SpenSettingSelectionInfo.FIND_TYPE_TABLE);
                    accessibilityEventObtain.setContentChangeTypes(i13);
                    sendAccessibilityEventUnchecked(accessibilityEventObtain);
                }
                ArrayList arrayList = this.f2801k5;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ViewHolder viewHolder = (ViewHolder) arrayList.get(size);
                    if (viewHolder.f2861a.getParent() == this && !viewHolder.m1879o() && (i11 = viewHolder.f2877q) != -1) {
                        viewHolder.f2861a.setImportantForAccessibility(i11);
                        viewHolder.f2877q = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f2679B2 = 0;
        this.f2814o2 = true;
        this.f2822q2 = this.f2822q2 && !isLayoutRequested();
        this.f2771d.m1996e();
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 != null) {
            abstractC0589d0.f2935g = true;
            abstractC0589d0.mo1975Y(this);
        }
        this.f2783g3 = false;
        if (f2668C5) {
            ThreadLocal threadLocal = RunnableC0614r.f3054e;
            RunnableC0614r runnableC0614r = (RunnableC0614r) threadLocal.get();
            this.f2753Y2 = runnableC0614r;
            if (runnableC0614r == null) {
                this.f2753Y2 = new RunnableC0614r();
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                Display display = getDisplay();
                float f11 = 60.0f;
                if (!isInEditMode() && display != null) {
                    float refreshRate = display.getRefreshRate();
                    f11 = refreshRate >= 30.0f ? refreshRate : 60.0f;
                    if (this.f2832s3) {
                        this.f2827r3 = 1000.0f / f11;
                        this.f2832s3 = false;
                    }
                }
                RunnableC0614r runnableC0614r2 = this.f2753Y2;
                runnableC0614r2.f3058c = (long) (1.0E9f / f11);
                threadLocal.set(runnableC0614r2);
            }
            ArrayList arrayList = this.f2753Y2.f3056a;
            if (f2673x5 && arrayList.contains(this)) {
                throw new IllegalStateException("RecyclerView already present in worker list!");
            }
            arrayList.add(this);
            AbstractC0589d0 abstractC0589d1 = this.f2794j2;
            if (abstractC0589d1 != null) {
                abstractC0589d1.m1966I();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        RunnableC0614r runnableC0614r;
        m1799Q0();
        super.onDetachedFromWindow();
        m1783H0();
        AbstractC0585b0 abstractC0585b0 = this.f2701I2;
        if (abstractC0585b0 != null) {
            abstractC0585b0.mo1933e();
        }
        m1801R0();
        this.f2814o2 = false;
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 != null) {
            abstractC0589d0.f2935g = false;
            abstractC0589d0.mo1724Z(this);
        }
        this.f2801k5.clear();
        removeCallbacks(this.f2805l5);
        this.f2697H.getClass();
        while (C8168w0.f34536d.mo252a() != null) {
        }
        C0597h0 c0597h0 = this.f2771d;
        ArrayList arrayList = c0597h0.f2969c;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            AbstractC10141h8.m19387a(((ViewHolder) arrayList.get(i11)).f2861a);
        }
        c0597h0.m1997f(c0597h0.f2974h.f2790i2, false);
        int i12 = 0;
        while (i12 < getChildCount()) {
            int i13 = i12 + 1;
            View childAt = getChildAt(i12);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            ArrayList arrayList2 = AbstractC10141h8.m19388b(childAt).f22457a;
            for (int iM15778h = AbstractC7333p.m15778h(arrayList2); -1 < iM15778h; iM15778h--) {
                ((C3814x1) arrayList2.get(iM15778h)).f20296a.m11009c();
            }
            i12 = i13;
        }
        if (f2668C5 && (runnableC0614r = this.f2753Y2) != null) {
            boolean zRemove = runnableC0614r.f3056a.remove(this);
            if (f2673x5 && !zRemove) {
                throw new IllegalStateException("RecyclerView removal failed!");
            }
            this.f2753Y2 = null;
        }
        this.f2832s3 = true;
        if (this.f2793i5) {
            ArrayList<C5543b> arrayList3 = (ArrayList) this.f2789h5.f22897b;
            for (C5543b c5543b : arrayList3) {
                boolean z9 = c5543b.f25421d;
                ValueAnimator valueAnimator = c5543b.f25420c;
                if (z9 || valueAnimator.isRunning()) {
                    valueAnimator.end();
                }
                valueAnimator.removeAllUpdateListeners();
            }
            arrayList3.clear();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        C1543n c1543n = this.f2853x4;
        if (c1543n.f6273e) {
            Rect rect = new Rect(getScrollX(), getScrollY(), (getRight() + getScrollX()) - getLeft(), (getBottom() + getScrollY()) - getTop());
            if (getClipToPadding()) {
                rect.left = getPaddingLeft() + rect.left;
                rect.right -= getPaddingRight();
                rect.top = getPaddingTop() + rect.top;
                rect.bottom -= getPaddingBottom();
            }
            if (isPaddingOffsetRequired()) {
                rect.top += getTopPaddingOffset();
                rect.bottom += getBottomPaddingOffset();
            }
            c1543n.m3424h(canvas, rect.left, rect.top, rect.right, rect.bottom);
        }
        ArrayList arrayList = this.f2802l2;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((AbstractC8126b0) arrayList.get(i11)).getClass();
        }
        if (this.f2832s3) {
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            Display display = getDisplay();
            if (display != null) {
                this.f2827r3 = 1000.0f / display.getRefreshRate();
            } else {
                this.f2827r3 = 16.66f;
            }
            this.f2832s3 = false;
        }
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f11;
        float f12;
        int i11;
        int i12;
        int i13;
        boolean z9;
        float f13;
        float f14;
        int i14;
        int i15;
        int i16;
        float axisValue;
        int i17;
        if (this.f2794j2 != null && !this.f2835t2 && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                if (this.f2794j2.mo1735f()) {
                    i16 = 9;
                    f12 = -motionEvent.getAxisValue(9);
                } else {
                    f12 = 0.0f;
                    i16 = 0;
                }
                if (this.f2794j2.mo1733e()) {
                    i17 = 10;
                    axisValue = motionEvent.getAxisValue(10);
                } else {
                    axisValue = 0.0f;
                    i17 = 0;
                }
                AbstractC10236q6.m19496a(motionEvent, 8194);
                float f15 = axisValue;
                i11 = i16;
                f11 = f15;
                i13 = i17;
                i12 = 0;
                z9 = false;
            } else if ((motionEvent.getSource() & OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.f2794j2.mo1735f()) {
                    f14 = 0.0f;
                    f13 = -axisValue2;
                    i15 = 0;
                    i14 = 26;
                } else if (this.f2794j2.mo1733e()) {
                    i15 = 26;
                    f13 = 0.0f;
                    f14 = axisValue2;
                    i14 = 0;
                } else {
                    f13 = 0.0f;
                    f14 = 0.0f;
                    i14 = 0;
                    i15 = 0;
                }
                float f16 = f14;
                i12 = 26;
                f11 = f16;
                z9 = this.f2821p5;
                i13 = i15;
                i11 = i14;
                f12 = f13;
            } else {
                f11 = 0.0f;
                f12 = 0.0f;
                i11 = 0;
                i12 = 0;
                i13 = 0;
                z9 = false;
            }
            m1794N0(f12 == 0.0f ? 1 : 2, 1);
            int i18 = (int) (f12 * this.f2744V2);
            int i19 = (int) (f11 * this.f2740U2);
            if (z9) {
                OverScroller overScroller = this.f2750X2.f3007c;
                m1788K0((overScroller.getFinalX() - overScroller.getCurrX()) + i19, (overScroller.getFinalY() - overScroller.getCurrY()) + i18, true);
            } else if (!m1847y(i19, i18, null, null, 1)) {
                m1824l0(i19, i18, i13, i11, motionEvent);
            }
            if (i12 != 0 && !z9) {
                this.f2829r5.m11242a(motionEvent, i12);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0220 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:227:0x0435 A[PHI: r5
      0x0435: PHI (r5v34 boolean) = (r5v35 boolean), (r5v40 boolean) binds: [B:226:0x0433, B:119:0x021c] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x017c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0195  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z9;
        char c11;
        View viewM1787K;
        boolean z11;
        char c12;
        boolean z12;
        int i11;
        boolean z13;
        if (this.f2835t2) {
            this.f2721O2 = -1;
            this.f2724P2 = -1;
            return false;
        }
        this.f2810n2 = null;
        if (m1793N(motionEvent)) {
            VelocityTracker velocityTracker = this.f2711L2;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
            stopNestedScroll(0);
            m1844w0();
            setScrollState(0);
            return true;
        }
        if (this.f2794j2 == null) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        boolean zMo1733e = this.f2794j2.mo1733e();
        boolean zMo1735f = this.f2794j2.mo1735f();
        if (this.f2711L2 == null) {
            this.f2711L2 = VelocityTracker.obtain();
        }
        this.f2711L2.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        Object[] objArr = motionEvent.getToolType(0) == 2;
        Object[] objArr2 = (motionEvent.getButtonState() & 32) != 0;
        int[] iArr = this.f2803l3;
        C4679l c4679l = this.f2789h5;
        C4206c c4206c = this.f2785g5;
        boolean z14 = this.f2850w5;
        boolean z15 = this.f2793i5;
        Object[] objArr3 = objArr;
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.f2711L2.clear();
                stopNestedScroll(0);
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    VelocityTracker velocityTracker2 = this.f2711L2;
                    if (velocityTracker2 != null) {
                        velocityTracker2.clear();
                    }
                    stopNestedScroll(0);
                    m1844w0();
                    setScrollState(0);
                    if (z15 && z14) {
                        SeslRecoilDrawable seslRecoilDrawable = (SeslRecoilDrawable) c4206c.f21320b;
                        if (seslRecoilDrawable != null) {
                            seslRecoilDrawable.setState(new int[0]);
                        }
                        c4679l.m12141N();
                    }
                } else if (actionMasked == 5) {
                    this.f2707K2 = motionEvent.getPointerId(actionIndex);
                    int x2 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.f2721O2 = x2;
                    this.f2715M2 = x2;
                    int y6 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.f2724P2 = y6;
                    this.f2718N2 = y6;
                    if (f2674y5) {
                        Log.d("SeslRecyclerView", "onIntercept POINTER_DOWN mLastTouchX[" + this.f2721O2 + "] mLastTouchY[" + this.f2724P2 + "] ");
                    }
                } else if (actionMasked == 6) {
                    m1831p0(motionEvent);
                } else if (actionMasked == 211) {
                }
            } else if (this.f2721O2 >= 0 && this.f2724P2 >= 0 && ((objArr3 == false || objArr2 == false) && !this.f2792i4)) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f2707K2);
                if (iFindPointerIndex < 0) {
                    Log.e("SeslRecyclerView", "Error processing scroll; pointer index for id " + this.f2707K2 + " not found. Did any MotionEvents get skipped?");
                    motionEventObtain.recycle();
                    return false;
                }
                int x5 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y11 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                int i12 = this.f2721O2 - x5;
                int i13 = this.f2724P2 - y11;
                if (f2674y5) {
                    Log.d("SeslRecyclerView", AbstractC6317a.m14167k("onIntercept MOVE dx[", "] dy[", "]", i12, i13));
                }
                if (this.f2704J2 != 1) {
                    if (zMo1733e) {
                        int iAbs = Math.abs(i12);
                        int i14 = this.f2728Q2;
                        if (iAbs > i14) {
                            i12 = i12 > 0 ? i12 - i14 : i12 + i14;
                            this.f2721O2 = x5;
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                    } else {
                        z12 = false;
                    }
                    if (zMo1735f) {
                        int iAbs2 = Math.abs(i13);
                        int i15 = this.f2728Q2;
                        if (iAbs2 > i15) {
                            i13 = i13 > 0 ? i13 - i15 : i13 + i15;
                            i11 = 1;
                            this.f2852x3 = true;
                            this.f2724P2 = y11;
                            z13 = true;
                        } else {
                            i11 = 1;
                            z13 = z12;
                        }
                    } else {
                        i11 = 1;
                        z13 = z12;
                    }
                    if (z13) {
                        setScrollState(i11);
                        if (z15 && z14) {
                            SeslRecoilDrawable seslRecoilDrawable2 = (SeslRecoilDrawable) c4206c.f21320b;
                            if (seslRecoilDrawable2 != null) {
                                seslRecoilDrawable2.setState(new int[0]);
                            }
                            c4679l.m12141N();
                        }
                    }
                }
                int i16 = i12;
                int i17 = i13;
                if (this.f2704J2 == 1) {
                    if (this.f2838t5) {
                        this.f2838t5 = false;
                    } else {
                        boolean zM1847y = m1847y(zMo1733e ? i16 : 0, zMo1735f ? i17 : 0, this.f2699H3, this.f2799k3, 0);
                        int[] iArr2 = this.f2799k3;
                        if (zM1847y) {
                            int[] iArr3 = this.f2699H3;
                            c12 = 0;
                            i16 -= iArr3[0];
                            z11 = true;
                            i17 -= iArr3[1];
                            iArr[0] = iArr[0] + iArr2[0];
                            iArr[1] = iArr[1] + iArr2[1];
                            getParent().requestDisallowInterceptTouchEvent(true);
                        } else {
                            z11 = true;
                            c12 = 0;
                        }
                        int i18 = i17;
                        this.f2721O2 = x5 - iArr2[c12];
                        this.f2724P2 = y11 - iArr2[z11 ? 1 : 0];
                        if ((motionEvent.getFlags() & 33554432) != 0) {
                            this.f2711L2.addMovement(motionEventObtain);
                            this.f2823q3 = z11;
                            motionEventObtain.recycle();
                            if (this.f2704J2 == z11) {
                                return z11;
                            }
                            return false;
                        }
                        if (m1769A0(zMo1733e ? i16 : 0, zMo1735f ? i18 : 0, 0, 1, motionEvent, 0)) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        RunnableC0614r runnableC0614r = this.f2753Y2;
                        if (runnableC0614r != null && (i16 != 0 || i18 != 0)) {
                            runnableC0614r.m2029a(this, i16, i18);
                        }
                        i17 = i18;
                    }
                }
                m1821k(i17);
            }
            motionEventObtain.recycle();
            z11 = true;
            if (this.f2704J2 == 1) {
                return z11;
            }
            return false;
        }
        if ((objArr3 != true || objArr2 != true) && actionMasked != 211) {
            if (this.f2839u2) {
                this.f2839u2 = false;
            }
            this.f2707K2 = motionEvent.getPointerId(0);
            int x11 = (int) (motionEvent.getX() + 0.5f);
            this.f2721O2 = x11;
            this.f2715M2 = x11;
            int y12 = (int) (motionEvent.getY() + 0.5f);
            this.f2724P2 = y12;
            this.f2718N2 = y12;
            if (f2674y5) {
                Log.d("SeslRecyclerView", "onIntercept DOWN mTouchSlop[" + this.f2728Q2 + "] mTouchSlop[" + this.f2702I3 + "] mPagingTouchSlop[" + this.f2705J3 + "] mLastTouchX[" + this.f2721O2 + "] mLastTouchY[" + this.f2724P2 + "] ");
            }
            EdgeEffect edgeEffect = this.f2688E2;
            if (edgeEffect == null || AbstractC4283f.m11751b(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
                z9 = false;
            } else {
                AbstractC4283f.m11752c(this.f2688E2, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
                z9 = true;
            }
            EdgeEffect edgeEffect2 = this.f2694G2;
            if (edgeEffect2 != null && AbstractC4283f.m11751b(edgeEffect2) != 0.0f && !canScrollHorizontally(1)) {
                AbstractC4283f.m11752c(this.f2694G2, 0.0f, motionEvent.getY() / getHeight());
                z9 = true;
            }
            EdgeEffect edgeEffect3 = this.f2691F2;
            if (edgeEffect3 != null && AbstractC4283f.m11751b(edgeEffect3) != 0.0f && !canScrollVertically(-1)) {
                AbstractC4283f.m11752c(this.f2691F2, 0.0f, motionEvent.getX() / getWidth());
                z9 = true;
            }
            EdgeEffect edgeEffect4 = this.f2698H2;
            if (edgeEffect4 != null && AbstractC4283f.m11751b(edgeEffect4) != 0.0f && !canScrollVertically(1)) {
                AbstractC4283f.m11752c(this.f2698H2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
                z9 = true;
            }
            if (z9 || this.f2704J2 == 2) {
                c11 = 1;
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                stopNestedScroll(1);
            } else {
                c11 = 1;
            }
            iArr[c11] = 0;
            iArr[0] = 0;
            if (this.f2781f4) {
                m1819j();
            }
            this.f2852x3 = false;
            m1796O0(0);
            this.f2823q3 = false;
        } else if (this.f2839u2) {
            this.f2839u2 = false;
        }
        if (z15 && z14 && this.f2704J2 == 0) {
            View viewM1785J = m1785J(motionEvent.getX(), motionEvent.getY());
            if (viewM1785J == null || !viewM1785J.isEnabled()) {
                viewM1787K = null;
            } else {
                viewM1787K = m1787K(viewM1785J, motionEvent.getX(), motionEvent.getY());
                if (viewM1787K != null && viewM1787K != viewM1785J) {
                    if (viewM1787K.getHeight() * viewM1787K.getWidth() < ((double) (viewM1785J.getHeight() * viewM1785J.getWidth())) * 0.5d) {
                        viewM1787K = null;
                    }
                }
            }
            if (viewM1787K != null) {
                View viewM1789L = m1789L(viewM1787K);
                ViewHolder viewHolderM1807Y = viewM1789L == null ? null : m1807Y(viewM1789L);
                if (viewHolderM1807Y != null && viewHolderM1807Y.f2880t) {
                    SeslRecoilDrawable seslRecoilDrawable3 = (SeslRecoilDrawable) c4206c.f21320b;
                    if (seslRecoilDrawable3 != null) {
                        seslRecoilDrawable3.setState(new int[0]);
                    }
                    if (viewM1787K.getBackground() instanceof SeslRecoilDrawable) {
                        SeslRecoilDrawable seslRecoilDrawable4 = (SeslRecoilDrawable) viewM1787K.getBackground();
                        c4206c.f21320b = seslRecoilDrawable4;
                        seslRecoilDrawable4.setState(new int[]{R.attr.state_hovered});
                        SeslRecoilDrawable seslRecoilDrawable5 = (SeslRecoilDrawable) c4206c.f21320b;
                        C8114d c8114d = new C8114d(1, c4206c);
                        if (seslRecoilDrawable5.f860M == null) {
                            seslRecoilDrawable5.f860M = c8114d;
                        }
                    }
                    c4679l.m12140M(viewM1787K);
                }
            }
        }
        this.f2838t5 = m1814g0(motionEvent);
        motionEventObtain.recycle();
        z11 = true;
        if (this.f2704J2 == 1) {
            return z11;
        }
        return false;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i11, KeyEvent keyEvent) {
        if (i11 != 92) {
            if (i11 != 93) {
                if (i11 == 113 || i11 == 114) {
                    this.f2784g4 = true;
                } else if (i11 != 122) {
                    if (i11 == 123 && keyEvent.hasNoModifiers()) {
                        m1834r0(3);
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    m1834r0(2);
                }
            } else if (keyEvent.hasNoModifiers()) {
                m1834r0(1);
            }
        } else if (keyEvent.hasNoModifiers()) {
            m1834r0(0);
        }
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i11, KeyEvent keyEvent) {
        if (i11 == 113 || i11 == 114) {
            this.f2784g4 = false;
        }
        return super.onKeyUp(i11, keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        Trace.beginSection("RV OnLayout");
        m1841v();
        Trace.endSection();
        this.f2822q2 = true;
        if (z9) {
            getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_index_tip_hidden_width);
            getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_index_tip_hidden_height);
            getResources().getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.sesl_recyclerview_overlay_feature_hidden_height);
            AbstractC0589d0 abstractC0589d0 = this.f2794j2;
            int[] iArr = this.f2807m3;
            if (abstractC0589d0 == null || abstractC0589d0.mo1733e()) {
                AbstractC0589d0 abstractC0589d1 = this.f2794j2;
                if (abstractC0589d1 == null || !abstractC0589d1.mo1733e()) {
                    return;
                }
                getLocationInWindow(iArr);
                this.f2773d4 = 0;
                this.f2777e4 = 0;
                this.f2769c4 = iArr[0];
                return;
            }
            this.f2781f4 = false;
            loop0: for (ViewParent parent = getParent(); parent != null && (parent instanceof ViewGroup); parent = parent.getParent()) {
                if (parent instanceof InterfaceC3885j) {
                    for (Class<?> superclass = parent.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                        if (superclass.getSimpleName().equals("CoordinatorLayout")) {
                            ViewGroup viewGroup = (ViewGroup) parent;
                            viewGroup.getLocationInWindow(iArr);
                            int height = viewGroup.getHeight() + iArr[1];
                            getLocationInWindow(iArr);
                            this.f2769c4 = iArr[1];
                            int height2 = getHeight() - (height - this.f2769c4);
                            this.f2773d4 = height2;
                            if (height2 < 0) {
                                this.f2773d4 = 0;
                            }
                            this.f2777e4 = this.f2773d4;
                            this.f2781f4 = true;
                            break loop0;
                        }
                    }
                }
            }
            if (this.f2781f4) {
                return;
            }
            this.f2769c4 = 0;
            this.f2773d4 = 0;
            this.f2777e4 = 0;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        if (this.f2794j2 == null) {
            m1837t(i11, i12);
            return;
        }
        this.f2758Z4.set(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        boolean zMo1716R = this.f2794j2.mo1716R();
        boolean z9 = false;
        C0603k0 c0603k0 = this.f2760a3;
        if (zMo1716R) {
            int mode = View.MeasureSpec.getMode(i11);
            int mode2 = View.MeasureSpec.getMode(i12);
            this.f2794j2.f2930b.m1837t(i11, i12);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z9 = true;
            }
            this.f2809m5 = z9;
            if (z9 || this.f2790i2 == null) {
                return;
            }
            if (c0603k0.f2990d == 1) {
                m1843w();
            }
            this.f2794j2.m1961C0(i11, i12);
            c0603k0.f2995i = true;
            m1845x();
            this.f2794j2.m1962E0(i11, i12);
            if (this.f2794j2.mo1710H0()) {
                this.f2794j2.m1961C0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                c0603k0.f2995i = true;
                m1845x();
                this.f2794j2.m1962E0(i11, i12);
            }
            this.f2813n5 = getMeasuredWidth();
            this.f2817o5 = getMeasuredHeight();
            return;
        }
        if (this.f2818p2) {
            this.f2794j2.f2930b.m1837t(i11, i12);
            return;
        }
        if (this.f2847w2) {
            m1792M0();
            m1828n0();
            m1838t0();
            m1829o0(true);
            if (c0603k0.f2997k) {
                c0603k0.f2993g = true;
            } else {
                this.f2779f.m1914c();
                c0603k0.f2993g = false;
            }
            this.f2847w2 = false;
            m1798P0(false);
        } else if (c0603k0.f2997k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        Adapter adapter = this.f2790i2;
        if (adapter != null) {
            c0603k0.f2991e = adapter.getItemCount();
        } else {
            c0603k0.f2991e = 0;
        }
        m1792M0();
        this.f2794j2.f2930b.m1837t(i11, i12);
        m1798P0(false);
        c0603k0.f2993g = false;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i11, Rect rect) {
        if (m1812f0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i11, rect);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003d  */
    @Override // android.view.ViewGroup
    public final boolean onRequestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView;
        View viewM1754I;
        if (this.f2794j2 == null || m1812f0() || accessibilityEvent.getEventType() != 32768 || (viewM1754I = m1754I(view)) == null) {
            recyclerView = this;
        } else {
            Rect rect = new Rect(0, 0, viewM1754I.getWidth(), viewM1754I.getHeight());
            offsetDescendantRectToMyCoords(viewM1754I, rect);
            offsetRectIntoDescendantCoords(view, rect);
            int[] iArrM1990y = this.f2794j2.m1990y(rect, view);
            int i11 = iArrM1990y[0];
            if (i11 == 0 && iArrM1990y[1] == 0) {
                recyclerView = this;
            } else {
                recyclerView = this;
                recyclerView.m1824l0(i11, iArrM1990y[1], -1, -1, null);
            }
        }
        return super.onRequestSendAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C8134f0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C8134f0 c8134f0 = (C8134f0) parcelable;
        this.f2775e = c8134f0;
        super.onRestoreInstanceState(c8134f0.f23778a);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        this.f2832s3 = true;
        C8134f0 c8134f0 = new C8134f0(super.onSaveInstanceState());
        C8134f0 c8134f1 = this.f2775e;
        if (c8134f1 != null) {
            c8134f0.f34399c = c8134f1.f34399c;
            return c8134f0;
        }
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 != null) {
            c8134f0.f34399c = abstractC0589d0.mo1748o0();
            return c8134f0;
        }
        c8134f0.f34399c = null;
        return c8134f0;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        if (i11 == i13 && i12 == i14) {
            return;
        }
        this.f2698H2 = null;
        this.f2691F2 = null;
        this.f2694G2 = null;
        this.f2688E2 = null;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0230 A[PHI: r1
      0x0230: PHI (r1v67 int) = (r1v41 int), (r1v71 int) binds: [B:108:0x0219, B:112:0x022c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zM1793N;
        boolean z9;
        if (!this.f2835t2 && !this.f2839u2) {
            C8145l c8145l = this.f2810n2;
            if (c8145l == null) {
                zM1793N = motionEvent.getAction() == 0 ? false : m1793N(motionEvent);
            } else {
                int i11 = c8145l.f34428b;
                if (c8145l.f34448v != 0) {
                    if (motionEvent.getAction() == 0) {
                        boolean zM17269e = c8145l.m17269e(motionEvent.getX(), motionEvent.getY());
                        boolean zM17268d = c8145l.m17268d(motionEvent.getX(), motionEvent.getY());
                        if (zM17269e || zM17268d) {
                            if (zM17268d) {
                                c8145l.f34449w = 1;
                                c8145l.f34442p = (int) motionEvent.getX();
                            } else if (zM17269e) {
                                c8145l.f34449w = 2;
                                c8145l.f34439m = (int) motionEvent.getY();
                            }
                            c8145l.m17270g(2);
                        }
                    } else if (motionEvent.getAction() == 1 && c8145l.f34448v == 2) {
                        c8145l.f34439m = 0.0f;
                        c8145l.f34442p = 0.0f;
                        c8145l.m17270g(1);
                        c8145l.f34449w = 0;
                    } else if (motionEvent.getAction() == 2 && c8145l.f34448v == 2) {
                        c8145l.m17271h();
                        if (c8145l.f34449w == 1) {
                            float x2 = motionEvent.getX();
                            int[] iArr = c8145l.f34451y;
                            iArr[0] = i11;
                            int i12 = c8145l.f34443q - i11;
                            iArr[1] = i12;
                            float fMax = Math.max(i11, Math.min(i12, x2));
                            if (Math.abs(c8145l.f34441o - fMax) >= 2.0f) {
                                int iM17267f = C8145l.m17267f(c8145l.f34442p, fMax, iArr, c8145l.f34445s.computeHorizontalScrollRange(), c8145l.f34445s.computeHorizontalScrollOffset(), c8145l.f34443q);
                                if (iM17267f != 0) {
                                    c8145l.f34445s.scrollBy(iM17267f, 0);
                                }
                                c8145l.f34442p = fMax;
                            }
                        }
                        if (c8145l.f34449w == 2) {
                            float y6 = motionEvent.getY();
                            int[] iArr2 = c8145l.f34450x;
                            iArr2[0] = i11;
                            int i13 = c8145l.f34444r - i11;
                            iArr2[1] = i13;
                            float fMax2 = Math.max(i11, Math.min(i13, y6));
                            if (Math.abs(c8145l.f34438l - fMax2) >= 2.0f) {
                                int iM17267f2 = C8145l.m17267f(c8145l.f34439m, fMax2, iArr2, c8145l.f34445s.computeVerticalScrollRange(), c8145l.f34445s.computeVerticalScrollOffset(), c8145l.f34444r);
                                if (iM17267f2 != 0) {
                                    c8145l.f34445s.scrollBy(0, iM17267f2);
                                }
                                c8145l.f34439m = fMax2;
                            }
                        }
                    }
                }
                int action = motionEvent.getAction();
                if (action == 3 || action == 1) {
                    this.f2810n2 = null;
                }
                zM1793N = true;
            }
            if (zM1793N) {
                VelocityTracker velocityTracker = this.f2711L2;
                if (velocityTracker != null) {
                    velocityTracker.clear();
                }
                stopNestedScroll(0);
                m1844w0();
                setScrollState(0);
                return true;
            }
            AbstractC0589d0 abstractC0589d0 = this.f2794j2;
            if (abstractC0589d0 != null) {
                boolean zMo1733e = abstractC0589d0.mo1733e();
                boolean zMo1735f = this.f2794j2.mo1735f();
                if (this.f2711L2 == null) {
                    this.f2711L2 = VelocityTracker.obtain();
                }
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                int[] iArr3 = this.f2803l3;
                if (actionMasked == 0) {
                    iArr3[1] = 0;
                    iArr3[0] = 0;
                }
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.offsetLocation(iArr3[0], iArr3[1]);
                boolean z11 = motionEvent.getToolType(0) == 2;
                boolean z12 = (motionEvent.getButtonState() & 32) != 0;
                if (actionMasked != 0) {
                    if (actionMasked == 1) {
                        this.f2711L2.addMovement(motionEventObtain);
                        this.f2711L2.computeCurrentVelocity(1000, this.f2737T2);
                        float f11 = zMo1733e ? -this.f2711L2.getXVelocity(this.f2707K2) : 0.0f;
                        float f12 = zMo1735f ? -this.f2711L2.getYVelocity(this.f2707K2) : 0.0f;
                        if ((f11 == 0.0f && f12 == 0.0f) || !m1804T((int) f11, (int) f12, this.f2734S2, this.f2737T2)) {
                            setScrollState(0);
                        }
                        Log.i("SeslRecyclerView", "onTouchUp() velocity : " + f12 + ", last move skip : " + this.f2823q3 + "(" + this.f2827r3 + "), use scroller : " + this.f2750X2.f3007c.getClass().getName());
                        VelocityTracker velocityTracker2 = this.f2711L2;
                        if (velocityTracker2 != null) {
                            velocityTracker2.clear();
                        }
                        stopNestedScroll(0);
                        m1844w0();
                    } else if (actionMasked != 2) {
                        if (actionMasked == 3) {
                            VelocityTracker velocityTracker3 = this.f2711L2;
                            if (velocityTracker3 != null) {
                                velocityTracker3.clear();
                            }
                            stopNestedScroll(0);
                            m1844w0();
                            setScrollState(0);
                        } else if (actionMasked == 5) {
                            this.f2707K2 = motionEvent.getPointerId(actionIndex);
                            int x5 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                            this.f2721O2 = x5;
                            this.f2715M2 = x5;
                            int y11 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                            this.f2724P2 = y11;
                            this.f2718N2 = y11;
                        } else if (actionMasked == 6) {
                            m1831p0(motionEvent);
                        }
                    } else if ((!z11 || !z12) && !this.f2792i4) {
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.f2707K2);
                        if (iFindPointerIndex < 0) {
                            Log.e("SeslRecyclerView", "Error processing scroll; pointer index for id " + this.f2707K2 + " not found. Did any MotionEvents get skipped?");
                            motionEventObtain.recycle();
                            return false;
                        }
                        int x11 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                        int y12 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                        int iMax = this.f2721O2 - x11;
                        int iMax2 = this.f2724P2 - y12;
                        if (this.f2704J2 != 1) {
                            if (zMo1733e) {
                                iMax = iMax > 0 ? Math.max(0, iMax - this.f2728Q2) : Math.min(0, iMax + this.f2728Q2);
                                if (iMax != 0) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                            } else {
                                z9 = false;
                            }
                            if (zMo1735f) {
                                iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - this.f2728Q2) : Math.min(0, iMax2 + this.f2728Q2);
                                if (iMax2 != 0) {
                                    z9 = true;
                                }
                            }
                            if (z9) {
                                setScrollState(1);
                            }
                        }
                        if (this.f2704J2 == 1) {
                            if (this.f2838t5) {
                                this.f2838t5 = false;
                            } else {
                                int[] iArr4 = this.f2699H3;
                                iArr4[0] = 0;
                                iArr4[1] = 0;
                                int iM1846x0 = iMax - m1846x0(motionEvent.getY(), iMax);
                                int iM1848y0 = iMax2 - m1848y0(iMax2, motionEvent.getX());
                                boolean zM1847y = m1847y(zMo1733e ? iM1846x0 : 0, zMo1735f ? iM1848y0 : 0, this.f2699H3, this.f2799k3, 0);
                                int[] iArr5 = this.f2799k3;
                                if (zM1847y) {
                                    iM1846x0 -= iArr4[0];
                                    iM1848y0 -= iArr4[1];
                                    iArr3[0] = iArr3[0] + iArr5[0];
                                    iArr3[1] = iArr3[1] + iArr5[1];
                                    getParent().requestDisallowInterceptTouchEvent(true);
                                }
                                int i14 = iM1846x0;
                                int i15 = iM1848y0;
                                this.f2721O2 = x11 - iArr5[0];
                                this.f2724P2 = y12 - iArr5[1];
                                if ((motionEvent.getFlags() & 33554432) != 0) {
                                    this.f2711L2.addMovement(motionEventObtain);
                                    this.f2823q3 = true;
                                    motionEventObtain.recycle();
                                    return false;
                                }
                                if (m1769A0(zMo1733e ? i14 : 0, zMo1735f ? i15 : 0, 0, 1, motionEvent, 0)) {
                                    getParent().requestDisallowInterceptTouchEvent(true);
                                }
                                RunnableC0614r runnableC0614r = this.f2753Y2;
                                if (runnableC0614r != null && (i14 != 0 || i15 != 0)) {
                                    runnableC0614r.m2029a(this, i14, i15);
                                }
                            }
                        }
                    }
                    motionEventObtain.recycle();
                    return true;
                }
                this.f2707K2 = motionEvent.getPointerId(0);
                int x12 = (int) (motionEvent.getX() + 0.5f);
                this.f2721O2 = x12;
                this.f2715M2 = x12;
                int y13 = (int) (motionEvent.getY() + 0.5f);
                this.f2724P2 = y13;
                this.f2718N2 = y13;
                if (f2674y5) {
                    Log.d("SeslRecyclerView", "onTouch DOWN mInitialTouchX[" + this.f2715M2 + "] mInitialTouchY[" + this.f2718N2 + "] ");
                }
                if (this.f2781f4) {
                    m1819j();
                }
                m1796O0(0);
                this.f2838t5 = m1814g0(motionEvent);
                this.f2711L2.addMovement(motionEventObtain);
                motionEventObtain.recycle();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final void m1830p() {
        int iM1943h = this.f2830s.m1943h();
        for (int i11 = 0; i11 < iM1943h; i11++) {
            ViewHolder viewHolderM1758Z = m1758Z(this.f2830s.m1942g(i11));
            if (!viewHolderM1758Z.m1879o()) {
                viewHolderM1758Z.f2864d = -1;
                viewHolderM1758Z.f2867g = -1;
            }
        }
        C0597h0 c0597h0 = this.f2771d;
        ArrayList arrayList = c0597h0.f2967a;
        ArrayList arrayList2 = c0597h0.f2969c;
        int size = arrayList2.size();
        for (int i12 = 0; i12 < size; i12++) {
            ViewHolder viewHolder = (ViewHolder) arrayList2.get(i12);
            viewHolder.f2864d = -1;
            viewHolder.f2867g = -1;
        }
        int size2 = arrayList.size();
        for (int i13 = 0; i13 < size2; i13++) {
            ViewHolder viewHolder2 = (ViewHolder) arrayList.get(i13);
            viewHolder2.f2864d = -1;
            viewHolder2.f2867g = -1;
        }
        ArrayList arrayList3 = c0597h0.f2968b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i14 = 0; i14 < size3; i14++) {
                ViewHolder viewHolder3 = (ViewHolder) c0597h0.f2968b.get(i14);
                viewHolder3.f2864d = -1;
                viewHolder3.f2867g = -1;
            }
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final void m1831p0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f2707K2) {
            int i11 = actionIndex == 0 ? 1 : 0;
            this.f2707K2 = motionEvent.getPointerId(i11);
            int x2 = (int) (motionEvent.getX(i11) + 0.5f);
            this.f2721O2 = x2;
            this.f2715M2 = x2;
            int y6 = (int) (motionEvent.getY(i11) + 0.5f);
            this.f2724P2 = y6;
            this.f2718N2 = y6;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m1832q(int i11, int i12) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f2688E2;
        if (edgeEffect == null || edgeEffect.isFinished() || i11 <= 0) {
            zIsFinished = false;
        } else {
            this.f2688E2.onRelease();
            zIsFinished = this.f2688E2.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f2694G2;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i11 < 0) {
            this.f2694G2.onRelease();
            zIsFinished |= this.f2694G2.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f2691F2;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i12 > 0) {
            this.f2691F2.onRelease();
            zIsFinished |= this.f2691F2.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f2698H2;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i12 < 0) {
            this.f2698H2.onRelease();
            zIsFinished |= this.f2698H2.isFinished();
        }
        if (zIsFinished) {
            postInvalidateOnAnimation();
        }
    }

    /* JADX INFO: renamed from: q0 */
    public void mo1833q0(int i11) {
    }

    /* JADX INFO: renamed from: r0 */
    public final void m1834r0(int i11) {
        int iM1791M;
        Adapter adapter = this.f2790i2;
        if (adapter == null) {
            Log.e("SeslRecyclerView", "No adapter attached; skipping pageScroll");
            return;
        }
        int itemCount = adapter.getItemCount();
        if (itemCount <= 0) {
            return;
        }
        int i12 = 0;
        if (i11 == 0) {
            iM1791M = m1791M() - getChildCount();
        } else if (i11 == 1) {
            iM1791M = m1795O() + getChildCount();
        } else if (i11 == 2) {
            iM1791M = 0;
        } else if (i11 != 3) {
            return;
        } else {
            iM1791M = itemCount - 1;
        }
        int i13 = itemCount - 1;
        if (iM1791M > i13) {
            i12 = i13;
        } else if (iM1791M >= 0) {
            i12 = iM1791M;
        }
        this.f2794j2.f2930b.m1775D0(i12);
        this.f2794j2.f2930b.post(new RunnableC8169x(this, 0));
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z9) {
        ViewHolder viewHolderM1758Z = m1758Z(view);
        if (viewHolderM1758Z != null) {
            if (viewHolderM1758Z.m1874j()) {
                viewHolderM1758Z.f2870j &= -257;
            } else if (!viewHolderM1758Z.m1879o()) {
                StringBuilder sb2 = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb2.append(viewHolderM1758Z);
                throw new IllegalArgumentException(AbstractC6317a.m14165i(this, sb2));
            }
        } else if (f2673x5) {
            StringBuilder sb3 = new StringBuilder("No ViewHolder found for child: ");
            sb3.append(view);
            throw new IllegalArgumentException(AbstractC6317a.m14165i(this, sb3));
        }
        view.clearAnimation();
        m1839u(view);
        super.removeDetachedView(view, z9);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        C8159s c8159s = this.f2794j2.f2933e;
        if ((c8159s == null || !c8159s.f34499e) && !m1812f0() && view2 != null) {
            m1850z0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z9, int i11) {
        if (i11 != 3) {
            return this.f2794j2.mo1988w0(this, view, rect, z9, false);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z9) {
        ArrayList arrayList = this.f2806m2;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((C8145l) arrayList.get(i11)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z9);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f2826r2 != 0 || this.f2835t2) {
            this.f2831s2 = true;
        } else {
            super.requestLayout();
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m1835s() {
        if (!this.f2822q2 || this.f2857z2) {
            Trace.beginSection("RV FullInvalidate");
            m1841v();
            Trace.endSection();
            return;
        }
        if (this.f2779f.m1918g()) {
            C0582a c0582a = this.f2779f;
            int i11 = c0582a.f2908f;
            if ((i11 & 4) == 0 || (i11 & 11) != 0) {
                if (c0582a.m1918g()) {
                    Trace.beginSection("RV FullInvalidate");
                    m1841v();
                    Trace.endSection();
                    return;
                }
                return;
            }
            Trace.beginSection("RV PartialInvalidate");
            m1792M0();
            m1828n0();
            this.f2779f.m1921j();
            if (!this.f2831s2) {
                int iM1940e = this.f2830s.m1940e();
                for (int i12 = 0; i12 < iM1940e; i12++) {
                    ViewHolder viewHolderM1758Z = m1758Z(this.f2830s.m1939d(i12));
                    if (viewHolderM1758Z != null && !viewHolderM1758Z.m1879o() && viewHolderM1758Z.m1875k()) {
                        m1841v();
                    }
                }
                this.f2779f.m1913b();
            }
            m1798P0(true);
            m1829o0(true);
            Trace.endSection();
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final void m1836s0() {
        if (this.f2783g3 || !this.f2814o2) {
            return;
        }
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        postOnAnimation(this.f2805l5);
        this.f2783g3 = true;
    }

    @Override // android.view.View
    public final void scrollBy(int i11, int i12) {
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 == null) {
            Log.e("SeslRecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f2835t2) {
            return;
        }
        boolean zMo1733e = abstractC0589d0.mo1733e();
        boolean zMo1735f = this.f2794j2.mo1735f();
        if (!this.f2683C3 || !zMo1735f) {
            if (zMo1733e || zMo1735f) {
                m1769A0(zMo1733e ? i11 : 0, zMo1735f ? i12 : 0, -1, -1, null, 0);
                return;
            }
            return;
        }
        this.f2686D3 += i12;
        this.f2683C3 = false;
        try {
            m1771B0(i12);
        } finally {
            this.f2683C3 = this.f2680B3;
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i11, int i12) {
        Log.w("SeslRecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!m1812f0()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.f2843v2 |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public final void seslForceTopFadingEdgeClamped(int i11) {
        this.f2853x4.mo3412a(i11);
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public final Rect seslGetAvailableBounds() {
        return getEffectiveAvailableBounds();
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public final int seslGetGoToTopBottomPadding() {
        int i11 = this.f2708K3;
        return i11 != -1 ? i11 : getGoToTopDefaultBottomPaddingResource();
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public final int seslGetGoToTopDefaultBottomPadding() {
        return getGoToTopDefaultBottomPaddingResource();
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public final void seslHideGoToTop() {
        this.f2853x4.m3427k(false);
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public final boolean seslIsNestedScrollbarDragging() {
        return this.f2680B3;
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public final void seslSetAvailableBounds(Rect rect, boolean z9) {
        this.f2842u5 = rect;
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public final void seslSetBottomScrollOffset(int i11) {
        C1543n c1543n = this.f2853x4;
        if (c1543n.f6283o != i11) {
            c1543n.f6283o = i11;
            invalidate();
        }
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public final void seslSetGoToTopBottomPadding(int i11) {
        if (i11 < 0) {
            return;
        }
        this.f2708K3 = i11;
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public final void seslSetGoToTopSuppressed(boolean z9) {
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public final void seslSetHoverBottomPadding(int i11) {
        int iMax = Math.max(0, i11);
        if (this.f2749W4 != iMax) {
            this.f2749W4 = iMax;
        }
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public final void seslSetHoverTopPadding(int i11) {
        int iMax = Math.max(0, i11);
        if (this.f2746V4 != iMax) {
            this.f2746V4 = iMax;
        }
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public final void seslSetScrollBarBottomOffset(int i11) {
        int i12 = i11 - this.f2859z4;
        if (this.f2678A4 != i12) {
            this.f2678A4 = Math.max(i12, 0);
            m1803S0();
        }
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public final void seslSetScrollBarTopOffset(int i11) {
        if (this.f2859z4 != i11) {
            this.f2859z4 = Math.max(i11, 0);
            m1803S0();
        }
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public final void seslShowGoToTop() {
        this.f2853x4.m3427k(true);
    }

    public void setAccessibilityDelegateCompat(C8150n0 c8150n0) {
        this.f2787h3 = c8150n0;
        AbstractC3898n0.m11322h(this, c8150n0);
    }

    public void setAdapter(Adapter adapter) {
        setLayoutFrozen(false);
        Adapter adapter2 = this.f2790i2;
        C0601j0 c0601j0 = this.f2767c;
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(c0601j0);
            this.f2790i2.onDetachedFromRecyclerView(this);
        }
        AbstractC0585b0 abstractC0585b0 = this.f2701I2;
        if (abstractC0585b0 != null) {
            abstractC0585b0.mo1933e();
        }
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        C0597h0 c0597h0 = this.f2771d;
        if (abstractC0589d0 != null) {
            abstractC0589d0.m1983t0(c0597h0);
        }
        AbstractC0589d0 abstractC0589d1 = this.f2794j2;
        if (abstractC0589d1 != null) {
            abstractC0589d1.m1984u0(c0597h0);
        }
        c0597h0.f2967a.clear();
        c0597h0.m1998g();
        C0582a c0582a = this.f2779f;
        c0582a.m1922k(c0582a.f2904b);
        c0582a.m1922k(c0582a.f2905c);
        c0582a.f2908f = 0;
        Adapter adapter3 = this.f2790i2;
        this.f2790i2 = adapter;
        if (adapter != null) {
            adapter.registerAdapterDataObserver(c0601j0);
            adapter.onAttachedToRecyclerView(this);
        }
        AbstractC0589d0 abstractC0589d2 = this.f2794j2;
        if (abstractC0589d2 != null) {
            abstractC0589d2.mo1895X();
        }
        Adapter adapter4 = this.f2790i2;
        c0597h0.f2967a.clear();
        c0597h0.m1998g();
        c0597h0.m1997f(adapter3, true);
        C0595g0 c0595g0M1994c = c0597h0.m1994c();
        if (adapter3 != null) {
            c0595g0M1994c.f2961b--;
        }
        if (c0595g0M1994c.f2961b == 0) {
            SparseArray sparseArray = c0595g0M1994c.f2960a;
            for (int i11 = 0; i11 < sparseArray.size(); i11++) {
                C0593f0 c0593f0 = (C0593f0) sparseArray.valueAt(i11);
                if (c0593f0 != null) {
                    ArrayList arrayList = c0593f0.f2952a;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        AbstractC10141h8.m19387a(((ViewHolder) it.next()).f2861a);
                    }
                    arrayList.clear();
                } else {
                    Log.e("SeslRecyclerView", "clear() wasn't executed because RecycledViewPool.mScrap was invalid");
                }
            }
        }
        if (adapter4 != null) {
            c0595g0M1994c.f2961b++;
        }
        c0597h0.m1996e();
        this.f2760a3.f2992f = true;
        m1840u0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(InterfaceC8171z interfaceC8171z) {
        if (interfaceC8171z == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z9) {
        if (z9 != this.f2710L) {
            this.f2698H2 = null;
            this.f2691F2 = null;
            this.f2694G2 = null;
            this.f2688E2 = null;
        }
        this.f2710L = z9;
        super.setClipToPadding(z9);
        if (this.f2822q2) {
            requestLayout();
        }
    }

    public void setEdgeEffectEnabled(boolean z9) {
        if (this.f2855y3 != z9) {
            this.f2855y3 = z9;
        }
    }

    public void setEdgeEffectFactory(AbstractC8124a0 abstractC8124a0) {
        abstractC8124a0.getClass();
        this.f2685D2 = abstractC8124a0;
        this.f2698H2 = null;
        this.f2691F2 = null;
        this.f2694G2 = null;
        this.f2688E2 = null;
    }

    public void setHasFixedSize(boolean z9) {
        this.f2818p2 = z9;
    }

    public void setItemAnimator(AbstractC0585b0 abstractC0585b0) {
        AbstractC0585b0 abstractC0585b1 = this.f2701I2;
        if (abstractC0585b1 != null) {
            abstractC0585b1.mo1933e();
            this.f2701I2.f2912a = null;
        }
        this.f2701I2 = abstractC0585b0;
        if (abstractC0585b0 != null) {
            abstractC0585b0.f2912a = this.f2780f3;
            abstractC0585b0.f2914c = this;
        }
    }

    public void setItemViewCacheSize(int i11) {
        C0597h0 c0597h0 = this.f2771d;
        c0597h0.f2971e = i11;
        c0597h0.m2005n();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z9) {
        suppressLayout(z9);
    }

    public void setLayoutManager(AbstractC0589d0 abstractC0589d0) {
        if (abstractC0589d0 == this.f2794j2) {
            return;
        }
        boolean z9 = abstractC0589d0 instanceof LinearLayoutManager;
        this.f2804l4 = this.f2804l4 && z9;
        this.f2808m4 = this.f2808m4 && z9;
        m1801R0();
        AbstractC0589d0 abstractC0589d1 = this.f2794j2;
        C0597h0 c0597h0 = this.f2771d;
        if (abstractC0589d1 != null) {
            AbstractC0585b0 abstractC0585b0 = this.f2701I2;
            if (abstractC0585b0 != null) {
                abstractC0585b0.mo1933e();
            }
            this.f2794j2.m1983t0(c0597h0);
            this.f2794j2.m1984u0(c0597h0);
            c0597h0.f2967a.clear();
            c0597h0.m1998g();
            if (this.f2814o2) {
                AbstractC0589d0 abstractC0589d2 = this.f2794j2;
                abstractC0589d2.f2935g = false;
                abstractC0589d2.mo1724Z(this);
            }
            this.f2794j2.m1963F0(null);
            this.f2794j2 = null;
        } else {
            c0597h0.f2967a.clear();
            c0597h0.m1998g();
        }
        C0588d c0588d = this.f2830s;
        RecyclerView recyclerView = c0588d.f2924a.f3073a;
        c0588d.f2925b.m2959h();
        ArrayList arrayList = c0588d.f2926c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ViewHolder viewHolderM1758Z = m1758Z((View) arrayList.get(size));
            if (viewHolderM1758Z != null) {
                int i11 = viewHolderM1758Z.f2876p;
                if (recyclerView.m1812f0()) {
                    viewHolderM1758Z.f2877q = i11;
                    recyclerView.f2801k5.add(viewHolderM1758Z);
                } else {
                    viewHolderM1758Z.f2861a.setImportantForAccessibility(i11);
                }
                viewHolderM1758Z.f2876p = 0;
            }
            arrayList.remove(size);
        }
        int childCount = recyclerView.getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = recyclerView.getChildAt(i12);
            recyclerView.m1839u(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.f2794j2 = abstractC0589d0;
        if (abstractC0589d0 != null) {
            if (abstractC0589d0.f2930b != null) {
                StringBuilder sb2 = new StringBuilder("LayoutManager ");
                sb2.append(abstractC0589d0);
                sb2.append(" is already attached to a RecyclerView:");
                throw new IllegalArgumentException(AbstractC6317a.m14165i(abstractC0589d0.f2930b, sb2));
            }
            abstractC0589d0.m1963F0(this);
            if (this.f2814o2) {
                AbstractC0589d0 abstractC0589d3 = this.f2794j2;
                abstractC0589d3.f2935g = true;
                abstractC0589d3.mo1975Y(this);
            }
        }
        c0597h0.m2005n();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z9) {
        C3882i scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f20450d) {
            ViewGroup viewGroup = scrollingChildHelper.f20449c;
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            AbstractC3880h0.m11281k(viewGroup);
        }
        scrollingChildHelper.f20450d = z9;
    }

    public void setOnFlingListener(AbstractC8130d0 abstractC8130d0) {
        this.f2731R2 = abstractC8130d0;
    }

    @Deprecated
    public void setOnScrollListener(AbstractC8132e0 abstractC8132e0) {
        this.f2764b3 = abstractC8132e0;
    }

    public void setPreserveFocusAfterLayout(boolean z9) {
        this.f2747W2 = z9;
    }

    public void setRecycledViewPool(C0595g0 c0595g0) {
        C0597h0 c0597h0 = this.f2771d;
        RecyclerView recyclerView = c0597h0.f2974h;
        c0597h0.m1997f(recyclerView.f2790i2, false);
        C0595g0 c0595g1 = c0597h0.f2973g;
        if (c0595g1 != null) {
            c0595g1.f2961b--;
        }
        c0597h0.f2973g = c0595g0;
        if (c0595g0 != null && recyclerView.getAdapter() != null) {
            c0597h0.f2973g.f2961b++;
        }
        c0597h0.m1996e();
    }

    @Deprecated
    public void setRecyclerListener(InterfaceC0599i0 interfaceC0599i0) {
    }

    @Override // android.view.View
    public void setScrollBarStyle(int i11) {
        super.setScrollBarStyle(i11);
    }

    public void setScrollState(int i11) {
        C8159s c8159s;
        if (i11 == this.f2704J2) {
            return;
        }
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "setting scroll state to ", " from ");
        sbM19444j.append(this.f2704J2);
        Log.d("SeslRecyclerView", sbM19444j.toString());
        if (f2674y5) {
            StringBuilder sbM19444j2 = AbstractC10177l0.m19444j(i11, "setting scroll state to ", " from ");
            sbM19444j2.append(this.f2704J2);
            Log.d("SeslRecyclerView", sbM19444j2.toString(), new Exception());
        }
        this.f2704J2 = i11;
        if (i11 != 2) {
            RunnableC0605l0 runnableC0605l0 = this.f2750X2;
            RecyclerView recyclerView = runnableC0605l0.f3011s;
            recyclerView.removeCallbacks(runnableC0605l0);
            runnableC0605l0.f3007c.abortAnimation();
            AbstractC12522mb.m22038i(recyclerView, 0.0f);
            AbstractC0589d0 abstractC0589d0 = this.f2794j2;
            if (abstractC0589d0 != null && (c8159s = abstractC0589d0.f2933e) != null) {
                c8159s.m17282i();
            }
        }
        AbstractC0589d0 abstractC0589d1 = this.f2794j2;
        if (abstractC0589d1 != null) {
            abstractC0589d1.mo1911p0(i11);
        }
        mo1833q0(i11);
        AbstractC8132e0 abstractC8132e0 = this.f2764b3;
        if (abstractC8132e0 != null) {
            abstractC8132e0.mo17261a(i11);
        }
        ArrayList arrayList = this.f2768c3;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((AbstractC8132e0) this.f2768c3.get(size)).mo17261a(i11);
            }
        }
    }

    public void setScrollingTouchSlop(int i11) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        Log.d("SeslRecyclerView", "setScrollingTouchSlop(): slopConstant[" + i11 + "]");
        if (i11 != 0) {
            if (i11 == 1) {
                this.f2728Q2 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("SeslRecyclerView", "setScrollingTouchSlop(): bad argument constant " + i11 + "; using default value");
        }
        this.f2728Q2 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(AbstractC8146l0 abstractC8146l0) {
        this.f2771d.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i11) {
        return getScrollingChildHelper().m11288f(i11, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().m11289g(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z9) {
        if (z9 != this.f2835t2) {
            m1823l("Do not suppressLayout in layout or scroll");
            if (z9) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.f2835t2 = true;
                this.f2839u2 = true;
                m1801R0();
                return;
            }
            this.f2835t2 = false;
            if (this.f2831s2 && this.f2794j2 != null && this.f2790i2 != null) {
                requestLayout();
            }
            this.f2831s2 = false;
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m1837t(int i11, int i12) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        setMeasuredDimension(AbstractC0589d0.m1957h(i11, paddingRight, getMinimumWidth()), AbstractC0589d0.m1957h(i12, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    /* JADX INFO: renamed from: t0 */
    public final void m1838t0() {
        boolean z9;
        boolean z11 = false;
        if (this.f2857z2) {
            C0582a c0582a = this.f2779f;
            c0582a.m1922k(c0582a.f2904b);
            c0582a.m1922k(c0582a.f2905c);
            c0582a.f2908f = 0;
            if (this.f2676A2) {
                this.f2794j2.mo1683g0();
            }
        }
        if (this.f2701I2 == null || !this.f2794j2.mo1674L0()) {
            this.f2779f.m1914c();
        } else {
            this.f2779f.m1921j();
        }
        boolean z12 = this.f2772d3 || this.f2776e3;
        boolean z13 = this.f2822q2 && this.f2701I2 != null && ((z9 = this.f2857z2) || z12 || this.f2794j2.f2934f) && (!z9 || this.f2790i2.hasStableIds());
        C0603k0 c0603k0 = this.f2760a3;
        c0603k0.f2996j = z13;
        if (z13 && z12 && !this.f2857z2 && this.f2701I2 != null && this.f2794j2.mo1674L0()) {
            z11 = true;
        }
        c0603k0.f2997k = z11;
    }

    /* JADX INFO: renamed from: u */
    public final void m1839u(View view) {
        ViewHolder viewHolderM1758Z = m1758Z(view);
        Adapter adapter = this.f2790i2;
        if (adapter != null && viewHolderM1758Z != null) {
            adapter.onViewDetachedFromWindow(viewHolderM1758Z);
        }
        ArrayList arrayList = this.f2854y2;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((C8902h) this.f2854y2.get(size)).getClass();
            }
        }
    }

    /* JADX INFO: renamed from: u0 */
    public final void m1840u0(boolean z9) {
        this.f2676A2 = z9 | this.f2676A2;
        this.f2857z2 = true;
        int iM1943h = this.f2830s.m1943h();
        for (int i11 = 0; i11 < iM1943h; i11++) {
            ViewHolder viewHolderM1758Z = m1758Z(this.f2830s.m1942g(i11));
            if (viewHolderM1758Z != null && !viewHolderM1758Z.m1879o()) {
                viewHolderM1758Z.m1865a(6);
            }
        }
        m1818i0();
        C0597h0 c0597h0 = this.f2771d;
        ArrayList arrayList = c0597h0.f2969c;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            ViewHolder viewHolder = (ViewHolder) arrayList.get(i12);
            if (viewHolder != null) {
                viewHolder.m1865a(6);
                viewHolder.m1865a(SpenSettingSelectionInfo.FIND_TYPE_FORMULA);
            }
        }
        Adapter adapter = c0597h0.f2974h.f2790i2;
        if (adapter == null || !adapter.hasStableIds()) {
            c0597h0.m1998g();
        }
    }

    /* JADX WARN: Code duplicated, block: B:193:0x038d  */
    /* JADX WARN: Code duplicated, block: B:215:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:217:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:223:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:225:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:227:0x0401  */
    /* JADX WARN: Code duplicated, block: B:230:0x0409  */
    /* JADX WARN: Code duplicated, block: B:233:0x0410  */
    /* JADX WARN: Code duplicated, block: B:236:0x041a A[LOOP:4: B:229:0x0407->B:236:0x041a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:239:0x0427  */
    /* JADX WARN: Code duplicated, block: B:242:0x042e  */
    /* JADX WARN: Code duplicated, block: B:245:0x0437 A[LOOP:5: B:238:0x0425->B:245:0x0437, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:247:0x043c  */
    /* JADX WARN: Code duplicated, block: B:277:0x041d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x041d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x0418 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x043a A[EDGE_INSN: B:280:0x043a->B:246:0x043a BREAK  A[LOOP:5: B:238:0x0425->B:245:0x0437], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x03f3 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [int] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v6 */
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
    /* JADX INFO: renamed from: v */
    public final void m1841v() {
        boolean z9;
        ViewHolder viewHolder;
        int i11;
        int iM2008b;
        int i12;
        int iMin;
        ViewHolder viewHolderM1800R;
        View view;
        ViewHolder viewHolderM1800R2;
        View view2;
        int i13;
        View viewFindViewById;
        View viewM1939d;
        C0583a0 c0583a0;
        ?? r5;
        boolean zMo2012g;
        boolean z11;
        if (this.f2790i2 == null) {
            Log.w("SeslRecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.f2794j2 == null) {
            Log.e("SeslRecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        C0603k0 c0603k0 = this.f2760a3;
        boolean z12 = false;
        c0603k0.f2995i = false;
        boolean z13 = true;
        boolean z14 = this.f2809m5 && !(this.f2813n5 == getWidth() && this.f2817o5 == getHeight());
        this.f2813n5 = 0;
        this.f2817o5 = 0;
        this.f2809m5 = false;
        if (c0603k0.f2990d == 1) {
            m1843w();
            this.f2794j2.m1960B0(this);
            m1845x();
        } else {
            C0582a c0582a = this.f2779f;
            if ((c0582a.f2905c.isEmpty() || c0582a.f2904b.isEmpty()) && !z14 && this.f2794j2.f2942n == getWidth() && this.f2794j2.f2943o == getHeight()) {
                this.f2794j2.m1960B0(this);
            } else {
                this.f2794j2.m1960B0(this);
                m1845x();
            }
        }
        c0603k0.m2007a(4);
        m1792M0();
        m1828n0();
        c0603k0.f2990d = 1;
        boolean z15 = c0603k0.f2996j;
        C0597h0 c0597h0 = this.f2771d;
        C0611o0 c0611o0 = this.f2697H;
        if (z15) {
            int iM1940e = this.f2830s.m1940e() - 1;
            while (iM1940e >= 0) {
                ViewHolder viewHolderM1758Z = m1758Z(this.f2830s.m1939d(iM1940e));
                if (viewHolderM1758Z == null || viewHolderM1758Z.m1879o()) {
                    z11 = z13;
                } else {
                    long jM1806V = m1806V(viewHolderM1758Z);
                    this.f2701I2.getClass();
                    C0583a0 c0583a1 = new C0583a0();
                    c0583a1.m1924a(viewHolderM1758Z);
                    LongSparseArray longSparseArray = c0611o0.f3042b;
                    C12938f0 c12938f0 = c0611o0.f3041a;
                    ViewHolder viewHolder2 = (ViewHolder) longSparseArray.get(jM1806V);
                    if (viewHolder2 == null || viewHolder2.m1879o()) {
                        z11 = z13;
                        c0611o0.m2021a(viewHolderM1758Z, c0583a1);
                    } else {
                        z11 = z13;
                        C8168w0 c8168w0 = (C8168w0) c12938f0.get(viewHolder2);
                        boolean z16 = (c8168w0 == null || (c8168w0.f34537a & 1) == 0) ? false : z11;
                        C8168w0 c8168w1 = (C8168w0) c12938f0.get(viewHolderM1758Z);
                        boolean z17 = (c8168w1 == null || (c8168w1.f34537a & 1) == 0) ? false : z11;
                        if (z16 && viewHolder2 == viewHolderM1758Z) {
                            c0611o0.m2021a(viewHolderM1758Z, c0583a1);
                        } else {
                            C0583a0 c0583a0M2022b = c0611o0.m2022b(viewHolder2, 4);
                            c0611o0.m2021a(viewHolderM1758Z, c0583a1);
                            C0583a0 c0583a0M2022b2 = c0611o0.m2022b(viewHolderM1758Z, 8);
                            if (c0583a0M2022b == null) {
                                int iM1940e2 = this.f2830s.m1940e();
                                for (int i14 = 0; i14 < iM1940e2; i14++) {
                                    ViewHolder viewHolderM1758Z2 = m1758Z(this.f2830s.m1939d(i14));
                                    if (viewHolderM1758Z2 != viewHolderM1758Z && m1806V(viewHolderM1758Z2) == jM1806V) {
                                        Adapter adapter = this.f2790i2;
                                        if (adapter == null || !adapter.hasStableIds()) {
                                            StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                                            sb2.append(viewHolderM1758Z2);
                                            sb2.append(" \n View Holder 2:");
                                            sb2.append(viewHolderM1758Z);
                                            throw new IllegalStateException(AbstractC6317a.m14165i(this, sb2));
                                        }
                                        StringBuilder sb3 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                                        sb3.append(viewHolderM1758Z2);
                                        sb3.append(" \n View Holder 2:");
                                        sb3.append(viewHolderM1758Z);
                                        throw new IllegalStateException(AbstractC6317a.m14165i(this, sb3));
                                    }
                                }
                                Log.e("SeslRecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + viewHolder2 + " cannot be found but it is necessary for " + viewHolderM1758Z + m1780G());
                            } else {
                                viewHolder2.m1878n(false);
                                if (z16) {
                                    m1813g(viewHolder2);
                                }
                                if (viewHolder2 != viewHolderM1758Z) {
                                    if (z17) {
                                        m1813g(viewHolderM1758Z);
                                    }
                                    viewHolder2.f2868h = viewHolderM1758Z;
                                    m1813g(viewHolder2);
                                    c0597h0.m2004m(viewHolder2);
                                    viewHolderM1758Z.m1878n(false);
                                    viewHolderM1758Z.f2869i = viewHolder2;
                                }
                                if (this.f2701I2.mo1930a(viewHolder2, viewHolderM1758Z, c0583a0M2022b, c0583a0M2022b2)) {
                                    m1836s0();
                                }
                            }
                        }
                    }
                }
                iM1940e--;
                z13 = z11;
            }
            z9 = z13;
            C12938f0 c12938f1 = c0611o0.f3041a;
            int i15 = c12938f1.f47858c - 1;
            while (i15 >= 0) {
                ViewHolder viewHolder3 = (ViewHolder) c12938f1.m22432f(i15);
                C8168w0 c8168w2 = (C8168w0) c12938f1.m22433g(i15);
                int i16 = c8168w2.f34537a;
                int i17 = i16 & 3;
                C0622z c0622z = this.f2825q5;
                if (i17 == 3) {
                    RecyclerView recyclerView = c0622z.f3078a;
                    recyclerView.f2794j2.m1986v0(viewHolder3.f2861a, recyclerView.f2771d);
                    r5 = z12;
                } else if ((i16 & 1) != 0) {
                    C0583a0 c0583a2 = c8168w2.f34538b;
                    if (c0583a2 == null) {
                        RecyclerView recyclerView2 = c0622z.f3078a;
                        recyclerView2.f2794j2.m1986v0(viewHolder3.f2861a, recyclerView2.f2771d);
                        r5 = z12;
                    } else {
                        c0622z.m2045b(viewHolder3, c0583a2, c8168w2.f34539c);
                        r5 = z12;
                    }
                } else if ((i16 & 14) == 14) {
                    c0622z.m2044a(viewHolder3, c8168w2.f34538b, c8168w2.f34539c);
                    r5 = z12;
                } else {
                    if ((i16 & 12) == 12) {
                        C0583a0 c0583a3 = c8168w2.f34538b;
                        C0583a0 c0583a4 = c8168w2.f34539c;
                        c0622z.getClass();
                        viewHolder3.m1878n(z12);
                        RecyclerView recyclerView3 = c0622z.f3078a;
                        if (recyclerView3.f2857z2) {
                            AbstractC0585b0 abstractC0585b0 = recyclerView3.f2701I2;
                            if (abstractC0585b0 != null && abstractC0585b0.mo1930a(viewHolder3, viewHolder3, c0583a3, c0583a4)) {
                                recyclerView3.m1836s0();
                            }
                        } else {
                            AbstractC0585b0 abstractC0585b1 = recyclerView3.f2701I2;
                            if (abstractC0585b1 != null) {
                                AbstractC0607m0 abstractC0607m0 = (AbstractC0607m0) abstractC0585b1;
                                int i18 = c0583a3.f2909a;
                                int i19 = c0583a4.f2909a;
                                if (i18 == i19 && c0583a3.f2910b == c0583a4.f2910b) {
                                    abstractC0607m0.m1931c(viewHolder3);
                                    zMo2012g = false;
                                } else {
                                    zMo2012g = abstractC0607m0.mo2012g(viewHolder3, i18, c0583a3.f2910b, i19, c0583a4.f2910b);
                                }
                                if (zMo2012g) {
                                    recyclerView3.m1836s0();
                                }
                            }
                        }
                        r5 = 0;
                    } else {
                        if ((i16 & 4) != 0) {
                            c0583a0 = null;
                            c0622z.m2045b(viewHolder3, c8168w2.f34538b, null);
                        } else {
                            c0583a0 = null;
                            if ((i16 & 8) != 0) {
                                c0622z.m2044a(viewHolder3, c8168w2.f34538b, c8168w2.f34539c);
                            }
                        }
                        r5 = 0;
                    }
                    c8168w2.f34537a = r5;
                    c8168w2.f34538b = c0583a0;
                    c8168w2.f34539c = c0583a0;
                    C8168w0.f34536d.mo254c(c8168w2);
                    i15--;
                    z12 = false;
                }
                c0583a0 = null;
                c8168w2.f34537a = r5;
                c8168w2.f34538b = c0583a0;
                c8168w2.f34539c = c0583a0;
                C8168w0.f34536d.mo254c(c8168w2);
                i15--;
                z12 = false;
            }
        } else {
            z9 = true;
        }
        View view3 = null;
        this.f2820p4 = this.f2816o4;
        this.f2816o4 = -1;
        if (this.f2804l4 && !canScrollVertically(-1)) {
            boolean z18 = z9;
            if (!canScrollVertically(z18 ? 1 : 0)) {
                int itemCount = this.f2790i2.getItemCount() - (z18 ? 1 : 0);
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f2794j2;
                boolean z19 = linearLayoutManager.f2659t;
                if (z19 && linearLayoutManager.f2661v) {
                    this.f2812n4 = z18;
                    itemCount = 0;
                } else if (z19 || linearLayoutManager.f2661v) {
                    this.f2804l4 = false;
                    itemCount = -1;
                }
                if (itemCount >= 0 && itemCount <= m1795O() && (viewM1939d = this.f2830s.m1939d(itemCount)) != null) {
                    this.f2816o4 = viewM1939d.getBottom();
                }
            }
        }
        this.f2794j2.m1984u0(c0597h0);
        c0603k0.f2988b = c0603k0.f2991e;
        this.f2857z2 = false;
        this.f2676A2 = false;
        c0603k0.f2996j = false;
        c0603k0.f2997k = false;
        this.f2794j2.f2934f = false;
        ArrayList arrayList = c0597h0.f2968b;
        if (arrayList != null) {
            arrayList.clear();
        }
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0.f2939k) {
            abstractC0589d0.f2938j = 0;
            abstractC0589d0.f2939k = false;
            c0597h0.m2005n();
        }
        this.f2794j2.mo1692m0(c0603k0);
        m1829o0(true);
        m1798P0(false);
        c0611o0.f3041a.clear();
        c0611o0.f3042b.clear();
        int[] iArr = this.f2791i3;
        int i21 = iArr[0];
        int i22 = iArr[1];
        m1797P(iArr);
        if ((iArr[0] == i21 && iArr[1] == i22) ? false : true) {
            m1768A(0, 0);
        }
        if (this.f2747W2 && this.f2790i2 != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (isFocused()) {
                if (c0603k0.f2999m == -1) {
                    viewHolder = null;
                } else {
                    viewHolder = null;
                }
                if (viewHolder != null) {
                    view = viewHolder.f2861a;
                    if (!this.f2830s.f2926c.contains(view)) {
                        if (this.f2830s.m1940e() > 0) {
                            int i23 = c0603k0.f2998l;
                            if (i23 != -1) {
                            }
                            iM2008b = c0603k0.m2008b();
                            i12 = i11;
                            while (true) {
                                if (i12 < iM2008b) {
                                    viewHolderM1800R2 = m1800R(i12);
                                    if (viewHolderM1800R2 != null) {
                                        view2 = viewHolderM1800R2.f2861a;
                                        if (view2.hasFocusable()) {
                                            view3 = view2;
                                        } else {
                                            i12++;
                                        }
                                    }
                                }
                                for (iMin = Math.min(iM2008b, i11) - 1; iMin >= 0; iMin--) {
                                    viewHolderM1800R = m1800R(iMin);
                                    if (viewHolderM1800R == null) {
                                        break;
                                        break;
                                    }
                                    view = viewHolderM1800R.f2861a;
                                    if (view.hasFocusable()) {
                                        view3 = view;
                                        break;
                                    }
                                }
                            }
                        }
                    } else if (this.f2830s.m1940e() > 0) {
                        int i24 = c0603k0.f2998l;
                        if (i24 != -1) {
                        }
                        iM2008b = c0603k0.m2008b();
                        i12 = i11;
                        while (true) {
                            if (i12 < iM2008b) {
                                viewHolderM1800R2 = m1800R(i12);
                                if (viewHolderM1800R2 != null) {
                                    view2 = viewHolderM1800R2.f2861a;
                                    if (view2.hasFocusable()) {
                                        view3 = view2;
                                    } else {
                                        i12++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                viewHolderM1800R = m1800R(iMin);
                                if (viewHolderM1800R == null) {
                                    break;
                                    break;
                                }
                                view = viewHolderM1800R.f2861a;
                                if (view.hasFocusable()) {
                                    view3 = view;
                                    break;
                                }
                            }
                        }
                    }
                } else if (this.f2830s.m1940e() > 0) {
                    int i25 = c0603k0.f2998l;
                    if (i25 != -1) {
                    }
                    iM2008b = c0603k0.m2008b();
                    i12 = i11;
                    while (true) {
                        if (i12 < iM2008b) {
                            viewHolderM1800R2 = m1800R(i12);
                            if (viewHolderM1800R2 != null) {
                                view2 = viewHolderM1800R2.f2861a;
                                if (view2.hasFocusable()) {
                                    view3 = view2;
                                } else {
                                    i12++;
                                }
                            }
                        }
                        while (iMin >= 0) {
                            viewHolderM1800R = m1800R(iMin);
                            if (viewHolderM1800R == null) {
                                break;
                                break;
                            }
                            view = viewHolderM1800R.f2861a;
                            if (view.hasFocusable()) {
                                view3 = view;
                                break;
                            }
                        }
                    }
                }
                if (view3 != null) {
                    i13 = c0603k0.f3000n;
                    if (i13 != -1) {
                        view3 = viewFindViewById;
                    }
                    view3.requestFocus();
                }
            } else if (this.f2830s.f2926c.contains(getFocusedChild())) {
                if (c0603k0.f2999m == -1 && this.f2790i2.hasStableIds()) {
                    long j11 = c0603k0.f2999m;
                    Adapter adapter2 = this.f2790i2;
                    if (adapter2 == null || !adapter2.hasStableIds()) {
                        viewHolder = null;
                    } else {
                        int iM1943h = this.f2830s.m1943h();
                        viewHolder = null;
                        for (int i26 = 0; i26 < iM1943h; i26++) {
                            ViewHolder viewHolderM1758Z3 = m1758Z(this.f2830s.m1942g(i26));
                            if (viewHolderM1758Z3 != null && !viewHolderM1758Z3.m1872h() && viewHolderM1758Z3.f2865e == j11) {
                                if (!this.f2830s.f2926c.contains(viewHolderM1758Z3.f2861a)) {
                                    viewHolder = viewHolderM1758Z3;
                                    break;
                                }
                                viewHolder = viewHolderM1758Z3;
                            }
                        }
                    }
                } else {
                    viewHolder = null;
                }
                if (viewHolder != null) {
                    view = viewHolder.f2861a;
                    if (!this.f2830s.f2926c.contains(view) && view.hasFocusable()) {
                        view3 = view;
                        break;
                    }
                    if (this.f2830s.m1940e() > 0) {
                        int i27 = c0603k0.f2998l;
                        i11 = i27 != -1 ? i27 : 0;
                        iM2008b = c0603k0.m2008b();
                        i12 = i11;
                        while (true) {
                            if (i12 < iM2008b) {
                                viewHolderM1800R2 = m1800R(i12);
                                if (viewHolderM1800R2 != null) {
                                    view2 = viewHolderM1800R2.f2861a;
                                    if (view2.hasFocusable()) {
                                        view3 = view2;
                                    } else {
                                        i12++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                viewHolderM1800R = m1800R(iMin);
                                if (viewHolderM1800R == null) {
                                    break;
                                }
                                view = viewHolderM1800R.f2861a;
                                if (view.hasFocusable()) {
                                    view3 = view;
                                    break;
                                }
                            }
                        }
                    }
                } else if (this.f2830s.m1940e() > 0) {
                    int i28 = c0603k0.f2998l;
                    if (i28 != -1) {
                    }
                    iM2008b = c0603k0.m2008b();
                    i12 = i11;
                    while (true) {
                        if (i12 < iM2008b) {
                            viewHolderM1800R2 = m1800R(i12);
                            if (viewHolderM1800R2 != null) {
                                view2 = viewHolderM1800R2.f2861a;
                                if (view2.hasFocusable()) {
                                    view3 = view2;
                                } else {
                                    i12++;
                                }
                            }
                        }
                        while (iMin >= 0) {
                            viewHolderM1800R = m1800R(iMin);
                            if (viewHolderM1800R == null) {
                                break;
                                break;
                            }
                            view = viewHolderM1800R.f2861a;
                            if (view.hasFocusable()) {
                                view3 = view;
                                break;
                            }
                        }
                    }
                }
                if (view3 != null) {
                    i13 = c0603k0.f3000n;
                    if (i13 != -1 && (viewFindViewById = view3.findViewById(i13)) != null && viewFindViewById.isFocusable()) {
                        view3 = viewFindViewById;
                    }
                    view3.requestFocus();
                }
            }
        }
        c0603k0.f2999m = -1L;
        c0603k0.f2998l = -1;
        c0603k0.f3000n = -1;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m1842v0(ViewHolder viewHolder, C0583a0 c0583a0) {
        viewHolder.f2870j &= -8193;
        boolean z9 = this.f2760a3.f2994h;
        C0611o0 c0611o0 = this.f2697H;
        if (z9 && viewHolder.m1875k() && !viewHolder.m1872h() && !viewHolder.m1879o()) {
            c0611o0.f3042b.put(m1806V(viewHolder), viewHolder);
        }
        C12938f0 c12938f0 = c0611o0.f3041a;
        C8168w0 c8168w0M17296a = (C8168w0) c12938f0.get(viewHolder);
        if (c8168w0M17296a == null) {
            c8168w0M17296a = C8168w0.m17296a();
            c12938f0.put(viewHolder, c8168w0M17296a);
        }
        c8168w0M17296a.f34538b = c0583a0;
        c8168w0M17296a.f34537a |= 4;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX INFO: renamed from: w */
    public final void m1843w() {
        int iM1805U;
        C8168w0 c8168w0;
        View viewM1789L;
        C0603k0 c0603k0 = this.f2760a3;
        c0603k0.m2007a(1);
        m1782H(c0603k0);
        c0603k0.f2995i = false;
        m1792M0();
        C0611o0 c0611o0 = this.f2697H;
        C12938f0 c12938f0 = c0611o0.f3041a;
        C12938f0 c12938f1 = c0611o0.f3041a;
        c12938f0.clear();
        LongSparseArray longSparseArray = c0611o0.f3042b;
        longSparseArray.clear();
        m1828n0();
        m1838t0();
        ViewHolder viewHolderM1807Y = null;
        View focusedChild = (this.f2747W2 && hasFocus() && this.f2790i2 != null) ? getFocusedChild() : null;
        if (focusedChild != null && (viewM1789L = m1789L(focusedChild)) != null) {
            viewHolderM1807Y = m1807Y(viewM1789L);
        }
        if (viewHolderM1807Y == null) {
            c0603k0.f2999m = -1L;
            c0603k0.f2998l = -1;
            c0603k0.f3000n = -1;
        } else {
            c0603k0.f2999m = this.f2790i2.hasStableIds() ? viewHolderM1807Y.f2865e : -1L;
            if (this.f2857z2) {
                iM1805U = -1;
            } else if (viewHolderM1807Y.m1872h()) {
                iM1805U = viewHolderM1807Y.f2864d;
            } else {
                RecyclerView recyclerView = viewHolderM1807Y.f2878r;
                if (recyclerView == null) {
                    iM1805U = -1;
                } else {
                    iM1805U = recyclerView.m1805U(viewHolderM1807Y);
                }
            }
            c0603k0.f2998l = iM1805U;
            View focusedChild2 = viewHolderM1807Y.f2861a;
            int id2 = focusedChild2.getId();
            while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                if (focusedChild2.getId() != -1) {
                    id2 = focusedChild2.getId();
                }
            }
            c0603k0.f3000n = id2;
        }
        c0603k0.f2994h = c0603k0.f2996j && this.f2776e3;
        this.f2776e3 = false;
        this.f2772d3 = false;
        c0603k0.f2993g = c0603k0.f2997k;
        c0603k0.f2991e = this.f2790i2.getItemCount();
        m1797P(this.f2791i3);
        if (c0603k0.f2996j) {
            int iM1940e = this.f2830s.m1940e();
            for (int i11 = 0; i11 < iM1940e; i11++) {
                ViewHolder viewHolderM1758Z = m1758Z(this.f2830s.m1939d(i11));
                if (viewHolderM1758Z != null && !viewHolderM1758Z.m1879o() && (!viewHolderM1758Z.m1870f() || this.f2790i2.hasStableIds())) {
                    AbstractC0585b0 abstractC0585b0 = this.f2701I2;
                    AbstractC0585b0.m1929b(viewHolderM1758Z);
                    viewHolderM1758Z.m1867c();
                    abstractC0585b0.getClass();
                    C0583a0 c0583a0 = new C0583a0();
                    c0583a0.m1924a(viewHolderM1758Z);
                    C8168w0 c8168w0M17296a = (C8168w0) c12938f1.get(viewHolderM1758Z);
                    if (c8168w0M17296a == null) {
                        c8168w0M17296a = C8168w0.m17296a();
                        c12938f1.put(viewHolderM1758Z, c8168w0M17296a);
                    }
                    c8168w0M17296a.f34538b = c0583a0;
                    c8168w0M17296a.f34537a |= 4;
                    if (c0603k0.f2994h && viewHolderM1758Z.m1875k() && !viewHolderM1758Z.m1872h() && !viewHolderM1758Z.m1879o() && !viewHolderM1758Z.m1870f()) {
                        longSparseArray.put(m1806V(viewHolderM1758Z), viewHolderM1758Z);
                    }
                }
            }
        }
        if (c0603k0.f2997k) {
            int iM1943h = this.f2830s.m1943h();
            for (int i12 = 0; i12 < iM1943h; i12++) {
                ViewHolder viewHolderM1758Z2 = m1758Z(this.f2830s.m1942g(i12));
                if (f2673x5 && viewHolderM1758Z2.f2863c == -1 && !viewHolderM1758Z2.m1872h()) {
                    throw new IllegalStateException(AbstractC6317a.m14165i(this, new StringBuilder("view holder cannot have position -1 unless it is removed")));
                }
                if (!viewHolderM1758Z2.m1879o() && viewHolderM1758Z2.f2864d == -1) {
                    viewHolderM1758Z2.f2864d = viewHolderM1758Z2.f2863c;
                }
            }
            boolean z9 = c0603k0.f2992f;
            c0603k0.f2992f = false;
            this.f2794j2.mo1690l0(this.f2771d, c0603k0);
            c0603k0.f2992f = z9;
            for (int i13 = 0; i13 < this.f2830s.m1940e(); i13++) {
                ViewHolder viewHolderM1758Z3 = m1758Z(this.f2830s.m1939d(i13));
                if (viewHolderM1758Z3 != null && !viewHolderM1758Z3.m1879o() && ((c8168w0 = (C8168w0) c12938f1.get(viewHolderM1758Z3)) == null || (c8168w0.f34537a & 4) == 0)) {
                    AbstractC0585b0.m1929b(viewHolderM1758Z3);
                    boolean z11 = (viewHolderM1758Z3.f2870j & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0;
                    AbstractC0585b0 abstractC0585b1 = this.f2701I2;
                    viewHolderM1758Z3.m1867c();
                    abstractC0585b1.getClass();
                    C0583a0 c0583a1 = new C0583a0();
                    c0583a1.m1924a(viewHolderM1758Z3);
                    if (z11) {
                        m1842v0(viewHolderM1758Z3, c0583a1);
                    } else {
                        C8168w0 c8168w0M17296a2 = (C8168w0) c12938f1.get(viewHolderM1758Z3);
                        if (c8168w0M17296a2 == null) {
                            c8168w0M17296a2 = C8168w0.m17296a();
                            c12938f1.put(viewHolderM1758Z3, c8168w0M17296a2);
                        }
                        c8168w0M17296a2.f34537a |= 2;
                        c8168w0M17296a2.f34538b = c0583a1;
                    }
                }
            }
            m1830p();
        } else {
            m1830p();
        }
        m1829o0(true);
        m1798P0(false);
        c0603k0.f2990d = 2;
    }

    /* JADX INFO: renamed from: w0 */
    public final void m1844w0() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f2688E2;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.f2688E2.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.f2691F2;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.f2691F2.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f2694G2;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.f2694G2.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f2698H2;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.f2698H2.isFinished();
        }
        if (zIsFinished) {
            postInvalidateOnAnimation();
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m1845x() {
        m1792M0();
        m1828n0();
        C0603k0 c0603k0 = this.f2760a3;
        c0603k0.m2007a(6);
        this.f2779f.m1914c();
        c0603k0.f2991e = this.f2790i2.getItemCount();
        c0603k0.f2989c = 0;
        if (this.f2775e != null && this.f2790i2.canRestoreState()) {
            Parcelable parcelable = this.f2775e.f34399c;
            if (parcelable != null) {
                this.f2794j2.mo1746n0(parcelable);
            }
            this.f2775e = null;
        }
        c0603k0.f2993g = false;
        this.f2794j2.mo1690l0(this.f2771d, c0603k0);
        c0603k0.f2992f = false;
        c0603k0.f2996j = c0603k0.f2996j && this.f2701I2 != null;
        c0603k0.f2990d = 4;
        m1829o0(true);
        m1798P0(false);
    }

    /* JADX INFO: renamed from: x0 */
    public final int m1846x0(float f11, int i11) {
        float height = f11 / getHeight();
        float width = i11 / getWidth();
        EdgeEffect edgeEffect = this.f2688E2;
        float f12 = 0.0f;
        if (edgeEffect == null || AbstractC4283f.m11751b(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f2694G2;
            if (edgeEffect2 != null && AbstractC4283f.m11751b(edgeEffect2) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    this.f2694G2.onRelease();
                } else {
                    float fM11752c = AbstractC4283f.m11752c(this.f2694G2, width, height);
                    if (AbstractC4283f.m11751b(this.f2694G2) == 0.0f) {
                        this.f2694G2.onRelease();
                    }
                    f12 = fM11752c;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.f2688E2.onRelease();
            } else {
                float f13 = -AbstractC4283f.m11752c(this.f2688E2, -width, 1.0f - height);
                if (AbstractC4283f.m11751b(this.f2688E2) == 0.0f) {
                    this.f2688E2.onRelease();
                }
                f12 = f13;
            }
            invalidate();
        }
        return Math.round(f12 * getWidth());
    }

    /* JADX INFO: renamed from: y */
    public final boolean m1847y(int i11, int i12, int[] iArr, int[] iArr2, int i13) {
        return getScrollingChildHelper().m11285c(i11, i12, iArr, iArr2, i13);
    }

    /* JADX INFO: renamed from: y0 */
    public final int m1848y0(int i11, float f11) {
        float width = f11 / getWidth();
        float height = i11 / getHeight();
        EdgeEffect edgeEffect = this.f2691F2;
        float f12 = 0.0f;
        if (edgeEffect == null || AbstractC4283f.m11751b(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.f2698H2;
            if (edgeEffect2 != null && AbstractC4283f.m11751b(edgeEffect2) != 0.0f) {
                if (canScrollVertically(1)) {
                    this.f2698H2.onRelease();
                } else {
                    float fM11752c = AbstractC4283f.m11752c(this.f2698H2, height, 1.0f - width);
                    if (AbstractC4283f.m11751b(this.f2698H2) == 0.0f) {
                        this.f2698H2.onRelease();
                    }
                    f12 = fM11752c;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.f2691F2.onRelease();
            } else {
                float f13 = -AbstractC4283f.m11752c(this.f2691F2, -height, width);
                if (AbstractC4283f.m11751b(this.f2691F2) == 0.0f) {
                    this.f2691F2.onRelease();
                }
                f12 = f13;
            }
            invalidate();
        }
        return Math.round(f12 * getHeight());
    }

    /* JADX INFO: renamed from: z */
    public final void m1849z(boolean z9) {
        if (this.f2819p3 == z9) {
            return;
        }
        this.f2819p3 = z9;
        C7783n c7783n = this.f2815o3;
        if (c7783n == null) {
            return;
        }
        C13072c c13072c = (C13072c) c7783n.f32546a;
        if (z9) {
            c13072c.f48246c = true;
            if (((RecyclerView) c13072c.f48244a.get()) != null) {
                Iterator it = c13072c.f48245b.iterator();
                while (it.hasNext()) {
                    C12004u c12004u = (C12004u) ((WeakReference) it.next()).get();
                    if (c12004u == null) {
                        it.remove();
                    } else {
                        c12004u.m21417b();
                    }
                }
                return;
            }
            return;
        }
        c13072c.f48246c = false;
        if (((RecyclerView) c13072c.f48244a.get()) != null) {
            Iterator it2 = c13072c.f48245b.iterator();
            while (it2.hasNext()) {
                C12004u c12004u2 = (C12004u) ((WeakReference) it2.next()).get();
                if (c12004u2 == null) {
                    it2.remove();
                } else {
                    c12004u2.m21416a();
                }
            }
        }
    }

    /* JADX INFO: renamed from: z0 */
    public final void m1850z0(View view, View view2) {
        this.f2759a = m1756W(view) == 0 && !view.hasFocusable();
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f2727Q;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof C0591e0) {
            C0591e0 c0591e0 = (C0591e0) layoutParams;
            if (!c0591e0.f2948c) {
                Rect rect2 = c0591e0.f2947b;
                rect.left -= rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.f2794j2.mo1988w0(this, view, this.f2727Q, !this.f2822q2, view2 == null);
    }

    public static abstract class Adapter {
        private final AdapterDataObservable mObservable = new AdapterDataObservable();
        private boolean mHasStableIds = false;
        private StateRestorationPolicy mStateRestorationPolicy = StateRestorationPolicy.ALLOW;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class StateRestorationPolicy {
            private static final /* synthetic */ StateRestorationPolicy[] $VALUES;
            public static final StateRestorationPolicy ALLOW;
            public static final StateRestorationPolicy PREVENT;
            public static final StateRestorationPolicy PREVENT_WHEN_EMPTY;

            static {
                StateRestorationPolicy stateRestorationPolicy = new StateRestorationPolicy("ALLOW", 0);
                ALLOW = stateRestorationPolicy;
                StateRestorationPolicy stateRestorationPolicy2 = new StateRestorationPolicy("PREVENT_WHEN_EMPTY", 1);
                PREVENT_WHEN_EMPTY = stateRestorationPolicy2;
                StateRestorationPolicy stateRestorationPolicy3 = new StateRestorationPolicy("PREVENT", 2);
                PREVENT = stateRestorationPolicy3;
                $VALUES = new StateRestorationPolicy[]{stateRestorationPolicy, stateRestorationPolicy2, stateRestorationPolicy3};
            }

            public static StateRestorationPolicy valueOf(String str) {
                return (StateRestorationPolicy) Enum.valueOf(StateRestorationPolicy.class, str);
            }

            public static StateRestorationPolicy[] values() {
                return (StateRestorationPolicy[]) $VALUES.clone();
            }
        }

        public final void bindViewHolder(ViewHolder viewHolder, int i11) {
            Adapter adapter = viewHolder.f2879s;
            View view = viewHolder.f2861a;
            boolean z9 = adapter == null;
            if (z9) {
                viewHolder.f2863c = i11;
                if (hasStableIds()) {
                    viewHolder.f2865e = getItemId(i11);
                }
                viewHolder.f2870j = (viewHolder.f2870j & (-520)) | 1;
                if (Trace.isEnabled()) {
                    Trace.beginSection(String.format("RV onBindViewHolder type=0x%X", Integer.valueOf(viewHolder.f2866f)));
                }
            }
            viewHolder.f2879s = this;
            if (RecyclerView.f2673x5) {
                if (view.getParent() == null && view.isAttachedToWindow() != viewHolder.m1874j()) {
                    throw new IllegalStateException("Temp-detached state out of sync with reality. holder.isTmpDetached(): " + viewHolder.m1874j() + ", attached to window: " + view.isAttachedToWindow() + ", holder: " + viewHolder);
                }
                if (view.getParent() == null && view.isAttachedToWindow()) {
                    throw new IllegalStateException("Attempting to bind attached holder with no parent (AKA temp detached): " + viewHolder);
                }
            }
            onBindViewHolder(viewHolder, i11, viewHolder.m1867c());
            if (z9) {
                ArrayList arrayList = viewHolder.f2871k;
                if (arrayList != null) {
                    arrayList.clear();
                }
                viewHolder.f2870j &= -1025;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof C0591e0) {
                    ((C0591e0) layoutParams).f2948c = true;
                }
                Trace.endSection();
            }
        }

        public boolean canRestoreState() {
            int i11 = AbstractC0619w.f3075a[this.mStateRestorationPolicy.ordinal()];
            if (i11 != 1) {
                return i11 != 2 || getItemCount() > 0;
            }
            return false;
        }

        public final ViewHolder createViewHolder(ViewGroup viewGroup, int i11) {
            try {
                if (Trace.isEnabled()) {
                    Trace.beginSection(String.format("RV onCreateViewHolder type=0x%X", Integer.valueOf(i11)));
                }
                ViewHolder viewHolderOnCreateViewHolder = onCreateViewHolder(viewGroup, i11);
                if (viewHolderOnCreateViewHolder.f2861a.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                viewHolderOnCreateViewHolder.f2866f = i11;
                Trace.endSection();
                return viewHolderOnCreateViewHolder;
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }

        public int findRelativeAdapterPositionIn(Adapter adapter, ViewHolder viewHolder, int i11) {
            if (adapter == this) {
                return i11;
            }
            return -1;
        }

        public abstract int getItemCount();

        public long getItemId(int i11) {
            return -1L;
        }

        public int getItemViewType(int i11) {
            return 0;
        }

        public final StateRestorationPolicy getStateRestorationPolicy() {
            return this.mStateRestorationPolicy;
        }

        public final boolean hasObservers() {
            return this.mObservable.m1851a();
        }

        public final boolean hasStableIds() {
            return this.mHasStableIds;
        }

        public final void notifyDataSetChanged() {
            this.mObservable.m1852b();
        }

        public final void notifyItemChanged(int i11) {
            this.mObservable.m1854d(i11, 1, null);
        }

        public final void notifyItemInserted(int i11) {
            this.mObservable.m1855e(i11, 1);
        }

        public final void notifyItemMoved(int i11, int i12) {
            this.mObservable.m1853c(i11, i12);
        }

        public final void notifyItemRangeChanged(int i11, int i12) {
            this.mObservable.m1854d(i11, i12, null);
        }

        public final void notifyItemRangeInserted(int i11, int i12) {
            this.mObservable.m1855e(i11, i12);
        }

        public final void notifyItemRangeRemoved(int i11, int i12) {
            this.mObservable.m1856f(i11, i12);
        }

        public final void notifyItemRemoved(int i11) {
            this.mObservable.m1856f(i11, 1);
        }

        public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        }

        public abstract void onBindViewHolder(ViewHolder viewHolder, int i11);

        public void onBindViewHolder(ViewHolder viewHolder, int i11, List<Object> list) {
            onBindViewHolder(viewHolder, i11);
        }

        public abstract ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11);

        public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        }

        public boolean onFailedToRecycleView(ViewHolder viewHolder) {
            return false;
        }

        public void onViewAttachedToWindow(ViewHolder viewHolder) {
        }

        public void onViewDetachedFromWindow(ViewHolder viewHolder) {
        }

        public void onViewRecycled(ViewHolder viewHolder) {
        }

        public void registerAdapterDataObserver(AdapterDataObserver adapterDataObserver) {
            this.mObservable.registerObserver(adapterDataObserver);
        }

        public int seslGetAccessibilityItemCount() {
            return getItemCount();
        }

        public int seslGetAccessibilityItemPosition(int i11) {
            return i11;
        }

        public boolean seslUseCustomAccessibilityPosition() {
            return false;
        }

        public void setHasStableIds(boolean z9) {
            if (hasObservers()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.mHasStableIds = z9;
        }

        public void setStateRestorationPolicy(StateRestorationPolicy stateRestorationPolicy) {
            this.mStateRestorationPolicy = stateRestorationPolicy;
            this.mObservable.m1857g();
        }

        public void unregisterAdapterDataObserver(AdapterDataObserver adapterDataObserver) {
            this.mObservable.unregisterObserver(adapterDataObserver);
        }

        public final void notifyItemChanged(int i11, Object obj) {
            this.mObservable.m1854d(i11, 1, obj);
        }

        public final void notifyItemRangeChanged(int i11, int i12, Object obj) {
            this.mObservable.m1854d(i11, i12, obj);
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.samsung.android.app.smartcapture.R.attr.recyclerViewStyle);
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i11) {
        int i12;
        ClassLoader classLoader;
        Constructor constructor;
        super(context, attributeSet, i11);
        char c11 = 0;
        this.f2759a = false;
        this.f2767c = new C0601j0(this);
        this.f2771d = new C0597h0(this);
        this.f2697H = new C0611o0();
        this.f2714M = new RunnableC8169x(this, 1);
        this.f2727Q = new Rect();
        this.f2743V1 = new Rect();
        this.f2786h2 = new RectF();
        this.f2798k2 = new ArrayList();
        this.f2802l2 = new ArrayList();
        this.f2806m2 = new ArrayList();
        this.f2826r2 = 0;
        this.f2857z2 = false;
        this.f2676A2 = false;
        this.f2679B2 = 0;
        this.f2682C2 = 0;
        this.f2685D2 = f2672G5;
        this.f2701I2 = new C0610o();
        this.f2704J2 = 0;
        this.f2707K2 = -1;
        this.f2740U2 = Float.MIN_VALUE;
        this.f2744V2 = Float.MIN_VALUE;
        this.f2747W2 = true;
        this.f2750X2 = new RunnableC0605l0(this);
        Object[] objArr = null;
        this.f2756Z2 = f2668C5 ? new C0613q() : null;
        C0603k0 c0603k0 = new C0603k0();
        c0603k0.f2987a = -1;
        c0603k0.f2988b = 0;
        c0603k0.f2989c = 0;
        c0603k0.f2990d = 1;
        c0603k0.f2991e = 0;
        c0603k0.f2992f = false;
        c0603k0.f2993g = false;
        c0603k0.f2994h = false;
        c0603k0.f2995i = false;
        c0603k0.f2996j = false;
        c0603k0.f2997k = false;
        this.f2760a3 = c0603k0;
        this.f2772d3 = false;
        this.f2776e3 = false;
        this.f2780f3 = new C0587c0(this);
        this.f2783g3 = false;
        int i13 = 2;
        this.f2791i3 = new int[2];
        this.f2799k3 = new int[2];
        this.f2803l3 = new int[2];
        this.f2807m3 = new int[2];
        this.f2823q3 = false;
        this.f2827r3 = 16.66f;
        this.f2832s3 = true;
        this.f2836t3 = null;
        this.f2840u3 = false;
        this.f2844v3 = false;
        this.f2848w3 = -1;
        this.f2852x3 = false;
        this.f2855y3 = true;
        this.f2858z3 = false;
        this.f2680B3 = false;
        this.f2689E3 = 0;
        this.f2692F3 = 0.0f;
        this.f2695G3 = new C4716w(i13, this);
        this.f2699H3 = new int[2];
        this.f2702I3 = 0;
        this.f2705J3 = 0;
        this.f2708K3 = -1;
        this.f2712L3 = true;
        this.f2716M3 = false;
        this.f2719N3 = true;
        this.f2722O3 = false;
        this.f2729Q3 = true;
        this.f2732R3 = 0;
        this.f2735S3 = 0;
        this.f2738T3 = 0;
        this.f2741U3 = 0;
        this.f2745V3 = 0;
        this.f2748W3 = 0;
        this.f2751X3 = null;
        this.f2754Y3 = -1;
        this.f2757Z3 = 0;
        this.f2765b4 = new Rect();
        this.f2769c4 = 0;
        this.f2773d4 = 0;
        this.f2777e4 = 0;
        this.f2781f4 = false;
        this.f2784g4 = false;
        this.f2788h4 = false;
        this.f2792i4 = false;
        this.f2796j4 = false;
        this.f2804l4 = false;
        this.f2808m4 = true;
        this.f2812n4 = false;
        this.f2816o4 = -1;
        this.f2820p4 = -1;
        this.f2824q4 = -1;
        this.f2828r4 = new Paint();
        this.f2837t4 = 0;
        this.f2841u4 = 0;
        this.f2845v4 = false;
        this.f2856y4 = new C0620x(this);
        this.f2859z4 = 0;
        this.f2678A4 = 0;
        this.f2681B4 = false;
        this.f2684C4 = false;
        this.f2687D4 = false;
        this.f2690E4 = false;
        this.f2693F4 = false;
        this.f2696G4 = 0;
        this.f2700H4 = new int[]{AbstractC12451ib.m21963f(), AbstractC12451ib.m21962e(), AbstractC12451ib.m21960c(), AbstractC12451ib.m21961d()};
        this.f2703I4 = 0L;
        this.f2706J4 = 0L;
        this.f2709K4 = 300L;
        this.f2713L4 = 500L;
        this.f2717M4 = 0L;
        this.f2720N4 = -1;
        this.f2723O4 = false;
        this.f2726P4 = false;
        this.f2730Q4 = 0;
        this.f2733R4 = false;
        new Rect();
        this.f2736S4 = true;
        this.f2739T4 = false;
        this.f2746V4 = 0;
        this.f2749W4 = 0;
        this.f2752X4 = 0;
        this.f2755Y4 = 0;
        this.f2758Z4 = new Rect();
        this.f2762a5 = new Rect();
        this.f2766b5 = false;
        this.f2770c5 = -1;
        this.f2774d5 = -1;
        this.f2778e5 = -1;
        C4206c c4206c = new C4206c(c11, 26);
        c4206c.f21320b = null;
        this.f2785g5 = c4206c;
        this.f2797j5 = new HandlerC0621y(this, Looper.getMainLooper());
        this.f2801k5 = new ArrayList();
        this.f2805l5 = new RunnableC8169x(this, i13);
        this.f2813n5 = 0;
        this.f2817o5 = 0;
        this.f2825q5 = new C0622z(this);
        this.f2829r5 = new C3864c(getContext(), new C7783n(this));
        this.f2838t5 = false;
        this.f2842u5 = null;
        this.f2846v5 = false;
        this.f2850w5 = true;
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        this.f2811n3 = context;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        Resources resources = context.getResources();
        this.f2728Q2 = viewConfiguration.getScaledTouchSlop();
        this.f2702I3 = viewConfiguration.getScaledTouchSlop();
        this.f2705J3 = viewConfiguration.getScaledPagingTouchSlop();
        this.f2740U2 = viewConfiguration.getScaledHorizontalScrollFactor();
        this.f2744V2 = viewConfiguration.getScaledVerticalScrollFactor();
        this.f2734S2 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f2737T2 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f2752X4 = (int) (TypedValue.applyDimension(1, 25.0f, resources.getDisplayMetrics()) + 0.5f);
        this.f2755Y4 = (int) (TypedValue.applyDimension(1, 25.0f, resources.getDisplayMetrics()) + 0.5f);
        this.f2846v5 = AbstractC11771j9.m21082b("sesl.debug.recyclerview.avail_rect");
        this.f2793i5 = true;
        this.f2789h5 = new C4679l(context);
        this.f2763b = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.f2701I2.f2912a = this.f2780f3;
        this.f2779f = new C0582a(new C0618v(this));
        this.f2830s = new C0588d(new C0617u(this));
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        if (AbstractC3886j0.m11292a(this) == 0) {
            AbstractC3886j0.m11293b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.f2851x2 = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new C8150n0(this));
        int[] iArr = AbstractC7818a.f32637a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i11, 0);
        AbstractC3892l0.m11302b(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i11, 0);
        String string = typedArrayObtainStyledAttributes.getString(8);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN);
        }
        this.f2710L = typedArrayObtainStyledAttributes.getBoolean(1, true);
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(5);
            if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
                Resources resources2 = getContext().getResources();
                i12 = 4;
                new C8145l(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources2.getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.fastscroll_default_thickness), resources2.getDimensionPixelSize(com.samsung.android.app.smartcapture.R.dimen.fastscroll_minimum_range), resources2.getDimensionPixelOffset(com.samsung.android.app.smartcapture.R.dimen.fastscroll_margin));
            } else {
                throw new IllegalArgumentException(AbstractC6317a.m14165i(this, new StringBuilder("Trying to set fast scroller without both required drawables.")));
            }
        } else {
            i12 = 4;
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f2821p5 = context.getPackageManager().hasSystemFeature("android.hardware.rotaryencoder.lowres");
        if (string != null) {
            String strTrim = string.trim();
            if (!strTrim.isEmpty()) {
                if (strTrim.charAt(0) == '.') {
                    strTrim = context.getPackageName() + strTrim;
                } else if (!strTrim.contains(".")) {
                    strTrim = RecyclerView.class.getPackage().getName() + '.' + strTrim;
                }
                String str = strTrim;
                try {
                    if (isInEditMode()) {
                        classLoader = getClass().getClassLoader();
                    } else {
                        classLoader = context.getClassLoader();
                    }
                    Class<? extends U> clsAsSubclass = Class.forName(str, false, classLoader).asSubclass(AbstractC0589d0.class);
                    try {
                        constructor = clsAsSubclass.getConstructor(f2670E5);
                        Object[] objArr2 = new Object[i12];
                        objArr2[0] = context;
                        objArr2[r10] = attributeSet;
                        objArr2[2] = Integer.valueOf(i11);
                        objArr2[3] = 0;
                        objArr = objArr2;
                    } catch (NoSuchMethodException e2) {
                        try {
                            constructor = clsAsSubclass.getConstructor(null);
                        } catch (NoSuchMethodException e11) {
                            e11.initCause(e2);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e11);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((AbstractC0589d0) constructor.newInstance(objArr));
                } catch (ClassCastException e12) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + str, e12);
                } catch (ClassNotFoundException e13) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + str, e13);
                } catch (IllegalAccessException e14) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + str, e14);
                } catch (InstantiationException e15) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e15);
                } catch (InvocationTargetException e16) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e16);
                }
            }
        }
        int[] iArr2 = f2675z5;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i11, 0);
        AbstractC3892l0.m11302b(this, context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i11, 0);
        boolean z9 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        Resources resources3 = context.getResources();
        TypedValue typedValue = new TypedValue();
        this.f2761a4 = resources3.getDrawable(com.samsung.android.app.smartcapture.R.drawable.sesl_pen_block_selection);
        context.getTheme().resolveAttribute(com.samsung.android.app.smartcapture.R.attr.roundedCornerColor, typedValue, true);
        int i14 = typedValue.resourceId;
        if (i14 > 0) {
            this.f2800k4 = resources3.getColor(i14);
        }
        this.f2828r4.setColor(this.f2800k4);
        this.f2828r4.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f2701I2.f2914c = this;
        C9361d c9361d = new C9361d(getContext(), 0);
        this.f2833s4 = c9361d;
        c9361d.m18527c(12);
        setNestedScrollingEnabled(z9);
        setTag(com.samsung.android.app.smartcapture.R.id.is_pooling_container_tag, Boolean.TRUE);
        this.f2853x4 = new C1543n(this.f2811n3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z9) {
        return this.f2794j2.mo1988w0(this, view, rect, z9, false);
    }

    @Override // p083d4.InterfaceC3879h
    public final void stopNestedScroll(int i11) {
        getScrollingChildHelper().m11289g(i11);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        AbstractC0589d0 abstractC0589d0 = this.f2794j2;
        if (abstractC0589d0 != null) {
            return abstractC0589d0.mo1701u(layoutParams);
        }
        throw new IllegalStateException(AbstractC6317a.m14165i(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }
}
