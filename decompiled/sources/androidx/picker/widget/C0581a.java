package androidx.picker.widget;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.icu.text.DecimalFormatSymbols;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.provider.Settings;
import android.text.InputFilter;
import android.text.Selection;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.StateSet;
import android.util.TypedValue;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.OverScroller;
import android.widget.Scroller;
import android.widget.TextView;
import android.widget.Toast;
import android.window.OnBackInvokedDispatcher;
import androidx.core.oneui.graphics.drawable.SeslStrokeDrawable;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sesl.token.SeslTokenTypography;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Formatter;
import java.util.Locale;
import java.util.WeakHashMap;
import p012ab.ViewOnTouchListenerC0203o;
import p081d2.AbstractC3726b;
import p083d4.AbstractC3898n0;
import p083d4.C3917w0;
import p163g0.C4946c;
import p211i5.AbstractC5643a;
import p228j.C5944j;
import p276l3.AbstractC6559k;
import p278l5.C6579a0;
import p278l5.C6581b0;
import p278l5.C6583c0;
import p278l5.C6589f0;
import p278l5.C6613v;
import p278l5.C6614w;
import p278l5.C6615x;
import p278l5.C6617z;
import p278l5.InterfaceC6608q;
import p278l5.InterfaceC6609r;
import p278l5.InterfaceC6610s;
import p278l5.InterfaceC6612u;
import p278l5.RunnableC6591g0;
import p278l5.RunnableC6616y;
import p278l5.ViewOnFocusChangeListenerC6578a;
import p278l5.ViewTreeObserverOnPreDrawListenerC6585d0;
import p315n4.C7476g;
import p470u5.AbstractC10035a;
import p522w9.AbstractC10982bd;
import p540x3.C11607b;
import p545x9.AbstractC11662a8;
import p545x9.AbstractC11782k8;
import p545x9.AbstractC11804m6;
import p578y9.AbstractC12433hb;
import p578y9.AbstractC12522mb;
import p578y9.AbstractC12685vc;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: androidx.picker.widget.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0581a extends AbstractC3726b {

    /* JADX INFO: renamed from: i1 */
    public static final AudioAttributes f2409i1 = new AudioAttributes.Builder().setContentType(4).setUsage(13).build();

    /* JADX INFO: renamed from: j1 */
    public static final VibrationAttributes f2410j1 = new VibrationAttributes.Builder().setUsage(18).build();

    /* JADX INFO: renamed from: k1 */
    public static boolean f2411k1 = false;

    /* JADX INFO: renamed from: l1 */
    public static final char[] f2412l1 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 1632, 1633, 1634, 1635, 1636, 1637, 1638, 1639, 1640, 1641, 1776, 1777, 1778, 1779, 1780, 1781, 1782, 1783, 1784, 1785, 2406, 2407, 2408, 2409, 2410, 2411, 2412, 2413, 2414, 2415, 2534, 2535, 2536, 2537, 2538, 2539, 2540, 2541, 2542, 2543, 3302, 3303, 3304, 3305, 3306, 3307, 3308, 3309, 3310, 3311, 4160, 4161, 4162, 4163, 4164, 4165, 4166, 4167, 4168, 4169};

    /* JADX INFO: renamed from: A */
    public final GradientDrawable f2413A;

    /* JADX INFO: renamed from: A0 */
    public int f2414A0;

    /* JADX INFO: renamed from: B */
    public final SeslStrokeDrawable f2415B;

    /* JADX INFO: renamed from: B0 */
    public boolean f2416B0;

    /* JADX INFO: renamed from: C */
    public final Rect f2417C;

    /* JADX INFO: renamed from: C0 */
    public boolean f2418C0;

    /* JADX INFO: renamed from: D */
    public int f2419D;

    /* JADX INFO: renamed from: D0 */
    public boolean f2420D0;

    /* JADX INFO: renamed from: E */
    public int f2421E;

    /* JADX INFO: renamed from: E0 */
    public boolean f2422E0;

    /* JADX INFO: renamed from: F */
    public int f2423F;

    /* JADX INFO: renamed from: F0 */
    public Typeface f2424F0;

    /* JADX INFO: renamed from: G */
    public Scroller f2425G;

    /* JADX INFO: renamed from: G0 */
    public Typeface f2426G0;

    /* JADX INFO: renamed from: H */
    public final OverScroller f2427H;

    /* JADX INFO: renamed from: H0 */
    public Typeface f2428H0;

    /* JADX INFO: renamed from: I */
    public final Scroller f2429I;

    /* JADX INFO: renamed from: I0 */
    public final Typeface f2430I0;

    /* JADX INFO: renamed from: J */
    public int f2431J;

    /* JADX INFO: renamed from: J0 */
    public final float f2432J0;

    /* JADX INFO: renamed from: K */
    public float f2433K;

    /* JADX INFO: renamed from: K0 */
    public int f2434K0;

    /* JADX INFO: renamed from: L */
    public RunnableC6616y f2435L;

    /* JADX INFO: renamed from: L0 */
    public int f2436L0;

    /* JADX INFO: renamed from: M */
    public RunnableC6616y f2437M;

    /* JADX INFO: renamed from: M0 */
    public boolean f2438M0;

    /* JADX INFO: renamed from: N */
    public float f2439N;

    /* JADX INFO: renamed from: N0 */
    public final PathInterpolator f2440N0;

    /* JADX INFO: renamed from: O */
    public float f2441O;

    /* JADX INFO: renamed from: O0 */
    public final float f2442O0;

    /* JADX INFO: renamed from: P */
    public VelocityTracker f2443P;

    /* JADX INFO: renamed from: P0 */
    public final float f2444P0;

    /* JADX INFO: renamed from: Q */
    public final int f2445Q;

    /* JADX INFO: renamed from: Q0 */
    public final float f2446Q0;

    /* JADX INFO: renamed from: R */
    public final int f2447R;

    /* JADX INFO: renamed from: R0 */
    public float f2448R0;

    /* JADX INFO: renamed from: S */
    public final int f2449S;

    /* JADX INFO: renamed from: S0 */
    public final ValueAnimator f2450S0;

    /* JADX INFO: renamed from: T */
    public boolean f2451T;

    /* JADX INFO: renamed from: T0 */
    public final ValueAnimator f2452T0;

    /* JADX INFO: renamed from: U */
    public boolean f2453U;

    /* JADX INFO: renamed from: U0 */
    public final ValueAnimator f2454U0;

    /* JADX INFO: renamed from: V */
    public final int f2455V;

    /* JADX INFO: renamed from: V0 */
    public final ValueAnimator f2456V0;

    /* JADX INFO: renamed from: W */
    public int f2457W;

    /* JADX INFO: renamed from: W0 */
    public final SpringAnimation f2458W0;

    /* JADX INFO: renamed from: X */
    public boolean f2459X;

    /* JADX INFO: renamed from: X0 */
    public boolean f2460X0;

    /* JADX INFO: renamed from: Y */
    public boolean f2461Y;

    /* JADX INFO: renamed from: Y0 */
    public float f2462Y0;

    /* JADX INFO: renamed from: Z */
    public boolean f2463Z;

    /* JADX INFO: renamed from: Z0 */
    public final int f2464Z0;

    /* JADX INFO: renamed from: a0 */
    public int f2465a0;

    /* JADX INFO: renamed from: a1 */
    public String f2466a1;

    /* JADX INFO: renamed from: b0 */
    public int f2467b0;

    /* JADX INFO: renamed from: b1 */
    public Toast f2468b1;

    /* JADX INFO: renamed from: c0 */
    public int f2469c0;

    /* JADX INFO: renamed from: c1 */
    public final AccessibilityManager f2470c1;

    /* JADX INFO: renamed from: d */
    public String f2471d;

    /* JADX INFO: renamed from: d0 */
    public boolean f2472d0;

    /* JADX INFO: renamed from: d1 */
    public C5944j f2473d1;

    /* JADX INFO: renamed from: e */
    public String f2474e;

    /* JADX INFO: renamed from: e0 */
    public boolean f2475e0;

    /* JADX INFO: renamed from: e1 */
    public boolean f2476e1;

    /* JADX INFO: renamed from: f */
    public final EditText f2477f;

    /* JADX INFO: renamed from: f0 */
    public int f2478f0;

    /* JADX INFO: renamed from: f1 */
    public boolean f2479f1;

    /* JADX INFO: renamed from: g */
    public final int f2480g;

    /* JADX INFO: renamed from: g0 */
    public C6583c0 f2481g0;

    /* JADX INFO: renamed from: g1 */
    public final C6617z f2482g1;

    /* JADX INFO: renamed from: h */
    public final int f2483h;

    /* JADX INFO: renamed from: h0 */
    public final RunnableC6591g0 f2484h0;

    /* JADX INFO: renamed from: h1 */
    public final C6617z f2485h1;

    /* JADX INFO: renamed from: i */
    public final int f2486i;

    /* JADX INFO: renamed from: i0 */
    public boolean f2487i0;

    /* JADX INFO: renamed from: j */
    public int f2488j;

    /* JADX INFO: renamed from: j0 */
    public boolean f2489j0;

    /* JADX INFO: renamed from: k */
    public final boolean f2490k;

    /* JADX INFO: renamed from: k0 */
    public boolean f2491k0;

    /* JADX INFO: renamed from: l */
    public int f2492l;

    /* JADX INFO: renamed from: l0 */
    public final AudioManager f2493l0;

    /* JADX INFO: renamed from: m */
    public String[] f2494m;

    /* JADX INFO: renamed from: m0 */
    public final Vibrator f2495m0;

    /* JADX INFO: renamed from: n */
    public int f2496n;

    /* JADX INFO: renamed from: n0 */
    public final ViewTreeObserverOnPreDrawListenerC6585d0 f2497n0;

    /* JADX INFO: renamed from: o */
    public int f2498o;

    /* JADX INFO: renamed from: o0 */
    public final int f2499o0;

    /* JADX INFO: renamed from: p */
    public int f2500p;

    /* JADX INFO: renamed from: p0 */
    public final int f2501p0;

    /* JADX INFO: renamed from: q */
    public int f2502q;

    /* JADX INFO: renamed from: q0 */
    public final int f2503q0;

    /* JADX INFO: renamed from: r */
    public boolean f2504r;

    /* JADX INFO: renamed from: r0 */
    public boolean f2505r0;

    /* JADX INFO: renamed from: s */
    public boolean f2506s;

    /* JADX INFO: renamed from: s0 */
    public boolean f2507s0;

    /* JADX INFO: renamed from: t */
    public InterfaceC6612u f2508t;

    /* JADX INFO: renamed from: t0 */
    public boolean f2509t0;

    /* JADX INFO: renamed from: u */
    public InterfaceC6610s f2510u;

    /* JADX INFO: renamed from: u0 */
    public final Scroller f2511u0;

    /* JADX INFO: renamed from: v */
    public InterfaceC6609r f2512v;

    /* JADX INFO: renamed from: v0 */
    public final Scroller f2513v0;

    /* JADX INFO: renamed from: w */
    public InterfaceC6608q f2514w;

    /* JADX INFO: renamed from: w0 */
    public int f2515w0;

    /* JADX INFO: renamed from: x */
    public final SparseArray f2516x;

    /* JADX INFO: renamed from: x0 */
    public int f2517x0;

    /* JADX INFO: renamed from: y */
    public final int[] f2518y;

    /* JADX INFO: renamed from: y0 */
    public int f2519y0;

    /* JADX INFO: renamed from: z */
    public final Paint f2520z;

    /* JADX INFO: renamed from: z0 */
    public int f2521z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:64:0x0399  */
    /* JADX WARN: Code duplicated, block: B:70:0x03b4  */
    public C0581a(SeslNumberPicker seslNumberPicker, Context context, AttributeSet attributeSet, int i11, int i12) {
        int iIntValue;
        int iIntValue2;
        Object objNewInstance;
        int i13;
        super(4, false);
        int i14 = 0;
        this.f19914b = seslNumberPicker;
        this.f19915c = context;
        this.f2502q = 1;
        this.f2504r = false;
        this.f2506s = false;
        this.f2516x = new SparseArray();
        this.f2518y = new int[5];
        this.f2417C = new Rect();
        this.f2421E = Integer.MIN_VALUE;
        this.f2453U = true;
        this.f2457W = 0;
        this.f2489j0 = true;
        this.f2505r0 = false;
        this.f2507s0 = false;
        this.f2509t0 = false;
        this.f2416B0 = false;
        this.f2418C0 = false;
        this.f2438M0 = false;
        PathInterpolator pathInterpolator = new PathInterpolator(0.5f, 0.0f, 0.4f, 1.0f);
        this.f2440N0 = new PathInterpolator(0.17f, 0.17f, 0.83f, 0.83f);
        this.f2442O0 = 0.4f;
        this.f2444P0 = 0.2f;
        this.f2446Q0 = 1.0f;
        this.f2448R0 = 0.2f;
        this.f2464Z0 = 1700;
        this.f2476e1 = false;
        this.f2479f1 = false;
        this.f2482g1 = new C6617z(this, i14);
        this.f2485h1 = new C6617z(this, 1);
        C6579a0 c6579a0 = new C6579a0(this);
        C6581b0 c6581b0 = new C6581b0(i14, this);
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.sesl_number_picker_spinner_height);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.sesl_number_picker_spinner_width);
        this.f2432J0 = resources.getDimensionPixelSize(R.dimen.sesl_number_picker_spinner_edit_text_height) / dimensionPixelSize;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC5643a.f25726b, i11, i12);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
        this.f2480g = dimensionPixelSize3;
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, dimensionPixelSize);
        this.f2483h = dimensionPixelSize4;
        int dimensionPixelSize5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize2);
        this.f2486i = dimensionPixelSize5;
        this.f2488j = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        typedArrayObtainStyledAttributes.recycle();
        if (dimensionPixelSize3 != -1 && dimensionPixelSize4 != -1 && dimensionPixelSize3 > dimensionPixelSize4) {
            throw new IllegalArgumentException("minHeight > maxHeight");
        }
        if (dimensionPixelSize5 != -1 && (i13 = this.f2488j) != -1 && dimensionPixelSize5 > i13) {
            throw new IllegalArgumentException("minWidth > maxWidth");
        }
        this.f2455V = (int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics());
        this.f2490k = this.f2488j == -1;
        if (!AbstractC11782k8.m21089a(context)) {
            this.f2444P0 = 0.2f;
            this.f2448R0 = 0.2f;
        }
        this.f2484h0 = new RunnableC6591g0(this);
        seslNumberPicker.setWillNotDraw(false);
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.sesl_number_picker_spinner, (ViewGroup) seslNumberPicker, true);
        EditText editText = (EditText) seslNumberPicker.findViewById(R.id.numberpicker_input);
        this.f2477f = editText;
        editText.setLongClickable(false);
        editText.setIncludeFontPadding(false);
        editText.setAccessibilityDelegate(new C6614w(0, this));
        Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
        this.f2430I0 = typefaceDefaultFromStyle;
        Typeface.create("sec-roboto-condensed-light", 1);
        Typeface typefaceCreate = Typeface.create(Typeface.create("sec", 0), SeslTokenTypography.FontWeight.basic_token_sys_font_weight_600_semibold, false);
        this.f2424F0 = typefaceCreate;
        this.f2426G0 = Typeface.create(typefaceCreate, 0);
        if (AbstractC11662a8.m20949a(resources.getConfiguration())) {
            this.f2444P0 = 0.2f;
            this.f2448R0 = 0.2f;
        } else {
            Typeface typefaceM20342a = AbstractC10982bd.m20342a(context);
            if (typefaceM20342a != null) {
                this.f2424F0 = typefaceM20342a;
                this.f2426G0 = Typeface.create(typefaceM20342a, 0);
            }
        }
        if (m1587M()) {
            editText.setIncludeFontPadding(true);
            this.f2424F0 = typefaceDefaultFromStyle;
            this.f2426G0 = Typeface.create(typefaceDefaultFromStyle, 0);
        }
        this.f2420D0 = AbstractC12522mb.m22031b(editText);
        this.f2428H0 = Typeface.create(this.f2424F0, 1);
        m1610W();
        m1600K(context);
        float dimensionPixelSize6 = resources.getDimensionPixelSize(R.dimen.sesl_number_picker_focus_stroke_corner_radius);
        float dimensionPixelSize7 = resources.getDimensionPixelSize(R.dimen.sesl_number_picker_focus_stroke_width);
        TypedValue typedValue = new TypedValue();
        int color = context.getColor((context.getTheme().resolveAttribute(android.R.attr.isLightTheme, typedValue, true) && typedValue.data == 0) ? R.color.sesl_focus_stroke_inner_color_dark : R.color.sesl_focus_stroke_inner_color_light);
        SeslStrokeDrawable seslStrokeDrawable = new SeslStrokeDrawable(context, (Drawable) null);
        this.f2415B = seslStrokeDrawable;
        seslStrokeDrawable.f1491Z.f44975u = (int[]) SeslStrokeDrawable.f1483o2.clone();
        seslStrokeDrawable.f1498h2 = StateSet.stateSetMatches(seslStrokeDrawable.f1491Z.f44975u, seslStrokeDrawable.getState());
        seslStrokeDrawable.invalidateSelf();
        SeslStrokeDrawable seslStrokeDrawable2 = this.f2415B;
        C11607b c11607b = seslStrokeDrawable2.f1491Z;
        if (c11607b.f44958d != color) {
            c11607b.f44958d = color;
            seslStrokeDrawable2.m840t();
            seslStrokeDrawable2.invalidateSelf();
        }
        this.f2415B.m836n(dimensionPixelSize7);
        this.f2415B.m838p(dimensionPixelSize6);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.f2413A = gradientDrawable;
        gradientDrawable.setShape(0);
        this.f2413A.setColor(this.f2414A0);
        this.f2413A.setCornerRadius(dimensionPixelSize6);
        editText.setOnFocusChangeListener(new ViewOnFocusChangeListenerC6578a(2, this));
        C6615x c6615x = new C6615x(this);
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        seslNumberPicker.setWindowInsetsAnimationCallback(new C3917w0(c6615x));
        editText.setOnTouchListener(new ViewOnTouchListenerC0203o(10, this));
        editText.setFilters(new InputFilter[]{new C6589f0(this)});
        editText.setRawInputType(2);
        editText.setImeOptions(33554438);
        editText.setAutoHandwritingEnabled(false);
        editText.setCursorVisible(false);
        AbstractC12522mb.m22035f(editText, AbstractC12685vc.m22200a());
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f2445Q = viewConfiguration.getScaledTouchSlop();
        this.f2447R = viewConfiguration.getScaledMinimumFlingVelocity() * 2;
        this.f2449S = viewConfiguration.getScaledMaximumFlingVelocity() / 4;
        this.f2492l = (int) editText.getTextSize();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(this.f2492l);
        paint.setTypeface(this.f2424F0);
        paint.setColor(this.f2515w0);
        this.f2520z = paint;
        this.f2446Q0 = paint.getAlpha() / 255.0f;
        boolean z9 = Settings.Global.getInt(context.getContentResolver(), "bold_text", 0) != 0;
        this.f2422E0 = z9;
        if (z9) {
            paint.setFakeBoldText(true);
        }
        this.f2511u0 = new Scroller(context, pathInterpolator, true);
        Scroller scroller = new Scroller(context, null, true);
        this.f2513v0 = scroller;
        this.f2425G = scroller;
        this.f2429I = new Scroller(context, new PathInterpolator(0.4f, 0.0f, 0.3f, 1.0f));
        this.f2427H = new OverScroller(context, new DecelerateInterpolator());
        SpringAnimation springAnimation = new SpringAnimation(new C4946c(4));
        this.f2458W0 = springAnimation;
        springAnimation.f1774u = new C7476g();
        springAnimation.m1238f(1.0f);
        springAnimation.m1235b(c6579a0);
        springAnimation.m1234a(c6581b0);
        springAnimation.f1774u.m16002b(7.0f);
        springAnimation.f1774u.m16001a(0.99f);
        InterfaceC6609r twoDigitFormatter = SeslNumberPicker.getTwoDigitFormatter();
        if (twoDigitFormatter != this.f2512v) {
            this.f2512v = twoDigitFormatter;
            m1601L();
            m1616c0();
        }
        m1616c0();
        seslNumberPicker.setVerticalScrollBarEnabled(false);
        if (seslNumberPicker.getImportantForAccessibility() == 0) {
            seslNumberPicker.setImportantForAccessibility(1);
        }
        this.f2493l0 = (AudioManager) context.getSystemService("audio");
        this.f2495m0 = (Vibrator) context.getSystemService("vibrator");
        ViewTreeObserverOnPreDrawListenerC6585d0 viewTreeObserverOnPreDrawListenerC6585d0 = new ViewTreeObserverOnPreDrawListenerC6585d0();
        viewTreeObserverOnPreDrawListenerC6585d0.f28764a = false;
        this.f2497n0 = viewTreeObserverOnPreDrawListenerC6585d0;
        this.f2499o0 = AbstractC12433hb.m21947a(32);
        Field fieldM21107f = AbstractC11804m6.m21107f("SOUND_TIME_PICKER_SCROLL");
        if (fieldM21107f != null) {
            boolean z11 = AbstractC11804m6.m21102a(null, fieldM21107f) instanceof Integer;
        }
        Field fieldM21107f2 = AbstractC11804m6.m21107f("SOUND_TIME_PICKER_FAST");
        if (fieldM21107f2 != null) {
            Object objM21102a = AbstractC11804m6.m21102a(null, fieldM21107f2);
            if (objM21102a instanceof Integer) {
                iIntValue = ((Integer) objM21102a).intValue();
            } else {
                iIntValue = 0;
            }
        } else {
            iIntValue = 0;
        }
        this.f2501p0 = iIntValue;
        Field fieldM21107f3 = AbstractC11804m6.m21107f("SOUND_TIME_PICKER_SLOW");
        if (fieldM21107f3 != null) {
            Object objM21102a2 = AbstractC11804m6.m21102a(null, fieldM21107f3);
            if (objM21102a2 instanceof Integer) {
                iIntValue2 = ((Integer) objM21102a2).intValue();
            } else {
                iIntValue2 = 0;
            }
        } else {
            iIntValue2 = 0;
        }
        this.f2503q0 = iIntValue2;
        Method methodM21106e = AbstractC11804m6.m21106e("com.samsung.android.media.SemSoundAssistantManager", "setFastAudioOpenMode", Boolean.TYPE);
        Constructor constructorM21103b = AbstractC11804m6.m21103b("com.samsung.android.media.SemSoundAssistantManager", Context.class);
        if (constructorM21103b != null) {
            try {
                objNewInstance = constructorM21103b.newInstance(context);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                objNewInstance = null;
            }
        } else {
            objNewInstance = null;
        }
        if (methodM21106e != null && objNewInstance != null) {
            AbstractC11804m6.m21109h(objNewInstance, methodM21106e, Boolean.TRUE);
        }
        ((SeslNumberPicker) this.f19914b).setFocusableInTouchMode(false);
        ((SeslNumberPicker) this.f19914b).setDescendantFocusability(SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH);
        ((SeslNumberPicker) this.f19914b).setDefaultFocusHighlightEnabled(false);
        this.f2474e = "";
        this.f2466a1 = resources.getString(R.string.sesl_number_picker_invalid_value_entered);
        this.f2471d = "";
        this.f2470c1 = (AccessibilityManager) ((Context) this.f19915c).getSystemService("accessibility");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f2442O0, this.f2444P0);
        this.f2452T0 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(this.f2440N0);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setStartDelay(100L);
        valueAnimatorOfFloat.addUpdateListener(this.f2482g1);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(this.f2444P0, this.f2442O0);
        this.f2450S0 = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setInterpolator(this.f2440N0);
        valueAnimatorOfFloat2.setDuration(200L);
        valueAnimatorOfFloat2.addUpdateListener(this.f2482g1);
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(this.f2517x0), Integer.valueOf(this.f2519y0));
        this.f2454U0 = valueAnimatorOfObject;
        valueAnimatorOfObject.setInterpolator(this.f2440N0);
        valueAnimatorOfObject.setDuration(200L);
        valueAnimatorOfObject.addUpdateListener(this.f2485h1);
        ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(this.f2519y0), Integer.valueOf(this.f2517x0));
        this.f2456V0 = valueAnimatorOfObject2;
        valueAnimatorOfObject2.setInterpolator(this.f2440N0);
        valueAnimatorOfObject2.setDuration(200L);
        valueAnimatorOfObject2.setStartDelay(100L);
        valueAnimatorOfObject2.addUpdateListener(this.f2485h1);
    }

    /* JADX INFO: renamed from: M */
    public static boolean m1587M() {
        String language = Locale.getDefault().getLanguage();
        return "ar".equals(language) || "fa".equals(language) || "my".equals(language);
    }

    /* JADX INFO: renamed from: O */
    public static int m1588O(int i11, int i12) {
        if (i12 != -1) {
            int size = View.MeasureSpec.getSize(i11);
            int mode = View.MeasureSpec.getMode(i11);
            if (mode == Integer.MIN_VALUE) {
                return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), 1073741824);
            }
            if (mode == 0) {
                return View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
            }
            if (mode != 1073741824) {
                throw new IllegalArgumentException(AbstractC8471a.m17545f(mode, "Unknown measure mode: "));
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: z */
    public static void m1589z(C0581a c0581a) {
        Context context = (Context) c0581a.f19915c;
        c0581a.f2468b1 = Toast.makeText(context, c0581a.f2466a1, 0);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.sesl_custom_toast_layout, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.message)).setText(c0581a.f2466a1);
        c0581a.f2468b1.setView(viewInflate);
    }

    /* JADX INFO: renamed from: A */
    public final void m1590A(boolean z9) {
        int i11;
        int i12;
        int i13 = this.f2502q;
        if (i13 == 1) {
            return;
        }
        this.f2504r = z9;
        if (z9 && (i12 = (i11 = this.f2500p) % i13) != 0) {
            int i14 = i11 - i12;
            if (i12 > i13 / 2) {
                i14 += i13;
            }
            m1611X(i14, true);
        }
        m1601L();
        ((SeslNumberPicker) this.f19914b).invalidate();
    }

    /* JADX INFO: renamed from: B */
    public final void m1591B(boolean z9) {
        this.f2477f.setVisibility(4);
        if (!m1603P(this.f2425G)) {
            m1603P(this.f2429I);
        }
        this.f2431J = 0;
        if (z9) {
            this.f2425G.startScroll(0, 0, 0, -this.f2419D, 500);
        } else {
            this.f2425G.startScroll(0, 0, 0, this.f2419D, 500);
        }
        ((SeslNumberPicker) this.f19914b).invalidate();
    }

    /* JADX INFO: renamed from: C */
    public final void m1592C(int i11) {
        String strM1594E;
        SparseArray sparseArray = this.f2516x;
        if (((String) sparseArray.get(i11)) != null) {
            return;
        }
        int i12 = this.f2496n;
        if (i11 < i12 || i11 > this.f2498o) {
            strM1594E = "";
        } else {
            String[] strArr = this.f2494m;
            strM1594E = strArr != null ? strArr[i11 - i12] : m1594E(i11);
        }
        sparseArray.put(i11, strM1594E);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001f A[PHI: r1
      0x001f: PHI (r1v5 int) = (r1v3 int), (r1v7 int) binds: [B:18:0x002d, B:12:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x0023  */
    /* JADX WARN: Code duplicated, block: B:18:0x002d A[DONT_INVERT] */
    /* JADX INFO: renamed from: D */
    public final boolean m1593D(int i11) {
        int iAbs;
        int i12;
        int i13 = this.f2421E;
        if (i13 == Integer.MIN_VALUE) {
            return false;
        }
        int i14 = i13 - this.f2423F;
        if (i14 == 0) {
            this.f2438M0 = false;
            return false;
        }
        this.f2431J = 0;
        if (this.f2438M0 || i11 == 0) {
            iAbs = Math.abs(i14);
            i12 = this.f2419D;
            if (iAbs > i12 / 2) {
                if (i14 > 0) {
                    i12 = -i12;
                }
                i14 += i12;
            }
        } else {
            int iAbs2 = Math.abs(i11);
            i12 = this.f2419D;
            if (iAbs2 < i12) {
                if (i14 > 0) {
                    i12 = -i12;
                }
                i14 += i12;
            } else {
                iAbs = Math.abs(i14);
                i12 = this.f2419D;
                if (iAbs > i12 / 2) {
                    if (i14 > 0) {
                        i12 = -i12;
                    }
                    i14 += i12;
                }
            }
        }
        this.f2429I.startScroll(0, 0, 0, i14, 300);
        ((SeslNumberPicker) this.f19914b).invalidate();
        this.f2438M0 = false;
        return true;
    }

    /* JADX INFO: renamed from: E */
    public final String m1594E(int i11) {
        InterfaceC6609r interfaceC6609r = this.f2512v;
        if (interfaceC6609r == null) {
            return String.format(Locale.getDefault(), "%d", Integer.valueOf(i11));
        }
        C6613v c6613v = (C6613v) interfaceC6609r;
        Locale locale = Locale.getDefault();
        if (c6613v.f28914b != DecimalFormatSymbols.getInstance(locale).getZeroDigit()) {
            c6613v.f28915c = new Formatter(c6613v.f28913a, locale);
            c6613v.f28914b = DecimalFormatSymbols.getInstance(locale).getZeroDigit();
        }
        c6613v.f28916d[0] = Integer.valueOf(i11);
        synchronized (c6613v.f28913a) {
            StringBuilder sb2 = c6613v.f28913a;
            sb2.delete(0, sb2.length());
            c6613v.f28915c.format("%02d", c6613v.f28916d);
        }
        return c6613v.f28915c.toString();
    }

    /* JADX INFO: renamed from: F */
    public final C6583c0 m1595F() {
        if (this.f2481g0 == null) {
            this.f2481g0 = new C6583c0(this);
        }
        return this.f2481g0;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    /* JADX WARN: Code duplicated, block: B:16:0x002a A[RETURN] */
    /* JADX INFO: renamed from: G */
    public final OnBackInvokedDispatcher m1596G() {
        Activity activity;
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = ((SeslNumberPicker) this.f19914b).findOnBackInvokedDispatcher();
        if (onBackInvokedDispatcherFindOnBackInvokedDispatcher != null) {
            return onBackInvokedDispatcherFindOnBackInvokedDispatcher;
        }
        for (Context baseContext = (Context) this.f19915c; baseContext instanceof ContextWrapper; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof Activity) {
                activity = (Activity) baseContext;
                if (activity != null) {
                    return activity.getOnBackInvokedDispatcher();
                }
                return null;
            }
        }
        activity = null;
        if (activity != null) {
            return activity.getOnBackInvokedDispatcher();
        }
        return null;
    }

    /* JADX INFO: renamed from: H */
    public final int m1597H(String str) {
        try {
            if (this.f2494m == null) {
                return Integer.parseInt(str);
            }
            for (int i11 = 0; i11 < this.f2494m.length; i11++) {
                str = str.toLowerCase();
                if (this.f2494m[i11].toLowerCase().startsWith(str)) {
                    return this.f2496n + i11;
                }
            }
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return this.f2496n;
        }
    }

    /* JADX INFO: renamed from: I */
    public final int m1598I(int i11) {
        int i12 = this.f2498o;
        if (i11 > i12) {
            int i13 = this.f2496n;
            return ((i11 - i13) % ((i12 - i13) + 1)) + i13;
        }
        int i14 = this.f2496n;
        return i11 < i14 ? i12 - ((i12 - i11) % ((i12 - i14) + 1)) : i11;
    }

    /* JADX INFO: renamed from: J */
    public final void m1599J() {
        InputMethodManager inputMethodManager = (InputMethodManager) ((Context) this.f19915c).getSystemService("input_method");
        if (inputMethodManager != null) {
            EditText editText = this.f2477f;
            if (inputMethodManager.isActive(editText)) {
                inputMethodManager.hideSoftInputFromWindow(((SeslNumberPicker) this.f19914b).getWindowToken(), 0);
                editText.setVisibility(4);
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m1600K(Context context) {
        boolean z9 = this.f2418C0;
        EditText editText = this.f2477f;
        if (!z9) {
            Resources resources = context.getResources();
            Resources.Theme theme = context.getTheme();
            ThreadLocal threadLocal = AbstractC6559k.f28705a;
            this.f2519y0 = resources.getColor(R.color.sesl_number_picker_text_color_scroll, theme);
            this.f2517x0 = editText.getTextColors().getColorForState(((SeslNumberPicker) this.f19914b).getEnableStateSet(), -1);
            int color = context.getResources().getColor(R.color.sesl_number_picker_text_highlight_color, context.getTheme());
            this.f2414A0 = color;
            this.f2515w0 = this.f2517x0;
            editText.setHighlightColor(color);
            return;
        }
        this.f2519y0 = this.f2521z0;
        Resources resources2 = context.getResources();
        Resources.Theme theme2 = context.getTheme();
        ThreadLocal threadLocal2 = AbstractC6559k.f28705a;
        this.f2517x0 = resources2.getColor(R.color.sesl_number_picker_text_color_appwidget, theme2);
        this.f2414A0 = context.getResources().getColor(R.color.sesl_number_picker_text_highlight_color_appwidget, context.getTheme());
        int i11 = this.f2517x0;
        this.f2515w0 = i11;
        this.f2520z.setColor(i11);
        editText.setHighlightColor(this.f2414A0);
        editText.setTextColor(((Context) this.f19915c).getResources().getColor(R.color.sesl_number_picker_text_color_appwidget));
    }

    /* JADX INFO: renamed from: L */
    public final void m1601L() {
        this.f2516x.clear();
        boolean z9 = this.f2507s0;
        int[] iArr = this.f2518y;
        int i11 = z9 ? iArr[2] : this.f2500p;
        for (int i12 = 0; i12 < iArr.length; i12++) {
            int iM1598I = ((i12 - 2) * (this.f2504r ? this.f2502q : 1)) + i11;
            if (this.f2451T) {
                iM1598I = m1598I(iM1598I);
            }
            iArr[i12] = iM1598I;
            m1592C(iM1598I);
        }
    }

    /* JADX INFO: renamed from: N */
    public final boolean m1602N() {
        return this.f2491k0 && !this.f2487i0;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m1603P(Scroller scroller) {
        scroller.forceFinished(true);
        int finalY = scroller.getFinalY() - scroller.getCurrY();
        int i11 = this.f2419D;
        if (i11 == 0) {
            return false;
        }
        int i12 = this.f2421E - (this.f2423F + finalY);
        if (i12 == 0) {
            return false;
        }
        int i13 = i12 % i11;
        int iAbs = Math.abs(i13);
        int i14 = this.f2419D;
        if (iAbs > i14 / 2) {
            i13 = i13 > 0 ? i13 - i14 : i13 + i14;
        }
        m1608U(finalY + i13);
        return true;
    }

    /* JADX INFO: renamed from: Q */
    public final void m1604Q(int i11) {
        if (this.f2457W == i11) {
            return;
        }
        this.f2457W = i11;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0091  */
    /* JADX INFO: renamed from: R */
    public final void m1605R() {
        Vibrator vibrator;
        this.f2493l0.playSoundEffect(this.f2462Y0 > 1000.0f ? this.f2501p0 : this.f2503q0);
        ViewTreeObserverOnPreDrawListenerC6585d0 viewTreeObserverOnPreDrawListenerC6585d0 = this.f2497n0;
        if (viewTreeObserverOnPreDrawListenerC6585d0.f28764a) {
            return;
        }
        if (Settings.System.getInt(((Context) this.f19915c).getContentResolver(), "haptic_feedback_enabled", 1) != 0) {
            float f11 = this.f2462Y0;
            if (f11 >= 1000.0f) {
                float fMin = 1.0f - (((Math.min(f11, 6000.0f) - 1000.0f) / 5000.0f) * 0.65f);
                Class cls = AbstractC10035a.f41061a;
                Object objM21109h = null;
                if (cls != null) {
                    Class cls2 = Integer.TYPE;
                    Method methodM21105d = AbstractC11804m6.m21105d(cls, "semCreateWaveform", cls2, cls2, Float.TYPE);
                    if (methodM21105d != null) {
                        objM21109h = AbstractC11804m6.m21109h(null, methodM21105d, Integer.valueOf(this.f2499o0), -1, Float.valueOf(fMin));
                    }
                }
                if (!(objM21109h instanceof VibrationEffect) || (vibrator = this.f2495m0) == null) {
                    ((SeslNumberPicker) this.f19914b).performHapticFeedback(50056);
                } else {
                    try {
                        VibrationAttributes vibrationAttributes = f2410j1;
                        if (vibrationAttributes != null) {
                            vibrator.vibrate((VibrationEffect) objM21109h, vibrationAttributes);
                        } else {
                            vibrator.vibrate((VibrationEffect) objM21109h, f2409i1);
                        }
                    } catch (Exception e2) {
                        Log.w("a", "Failed to vibrate using API semCreateWaveform()", e2);
                        ((SeslNumberPicker) this.f19914b).performHapticFeedback(50056);
                    }
                }
            } else {
                ((SeslNumberPicker) this.f19914b).performHapticFeedback(50056);
            }
        } else {
            ((SeslNumberPicker) this.f19914b).performHapticFeedback(50056);
        }
        viewTreeObserverOnPreDrawListenerC6585d0.f28764a = true;
    }

    /* JADX INFO: renamed from: S */
    public final void m1606S() {
        SeslNumberPicker seslNumberPicker = (SeslNumberPicker) this.f19914b;
        RunnableC6616y runnableC6616y = this.f2435L;
        if (runnableC6616y == null) {
            this.f2435L = new RunnableC6616y(this, 3);
        } else {
            seslNumberPicker.removeCallbacks(runnableC6616y);
        }
        seslNumberPicker.postDelayed(this.f2435L, ViewConfiguration.getLongPressTimeout());
    }

    /* JADX INFO: renamed from: T */
    public final void m1607T() {
        SeslNumberPicker seslNumberPicker = (SeslNumberPicker) this.f19914b;
        RunnableC6616y runnableC6616y = this.f2435L;
        if (runnableC6616y != null) {
            seslNumberPicker.removeCallbacks(runnableC6616y);
        }
        RunnableC6616y runnableC6616y2 = this.f2437M;
        if (runnableC6616y2 != null) {
            seslNumberPicker.removeCallbacks(runnableC6616y2);
        }
        this.f2484h0.m14650a();
    }

    /* JADX INFO: renamed from: U */
    public final void m1608U(int i11) {
        SeslNumberPicker seslNumberPicker = (SeslNumberPicker) this.f19914b;
        if (i11 == 0 || this.f2419D <= 0) {
            return;
        }
        boolean z9 = this.f2451T;
        SpringAnimation springAnimation = this.f2458W0;
        OverScroller overScroller = this.f2427H;
        Scroller scroller = this.f2429I;
        int[] iArr = this.f2518y;
        if (!z9) {
            int i12 = this.f2423F;
            int i13 = i12 + i11;
            int i14 = this.f2421E;
            if (i13 > i14 && iArr[2] <= this.f2496n) {
                i11 = i14 - i12;
                this.f2425G.abortAnimation();
                scroller.abortAnimation();
                overScroller.abortAnimation();
                springAnimation.mo1236c();
                this.f2460X0 = false;
                if (this.f2487i0 && this.f2441O > seslNumberPicker.getBottom()) {
                    this.f2459X = true;
                    return;
                }
            }
        }
        if (!this.f2451T) {
            int i15 = this.f2423F;
            int i16 = i15 + i11;
            int i17 = this.f2421E;
            if (i16 < i17 && iArr[2] >= this.f2498o) {
                i11 = i17 - i15;
                this.f2425G.abortAnimation();
                scroller.abortAnimation();
                overScroller.abortAnimation();
                springAnimation.mo1236c();
                this.f2460X0 = false;
                if (this.f2487i0 && this.f2441O < seslNumberPicker.getTop()) {
                    this.f2459X = true;
                    return;
                }
            }
        }
        this.f2423F += i11;
        while (true) {
            int i18 = this.f2423F;
            if (i18 - this.f2421E < this.f2436L0) {
                break;
            }
            this.f2423F = i18 - this.f2419D;
            System.arraycopy(iArr, 0, iArr, 1, iArr.length - 1);
            int i19 = iArr[1] - 1;
            if (this.f2451T && i19 < this.f2496n) {
                i19 = this.f2498o;
            }
            iArr[0] = i19;
            m1592C(i19);
            m1605R();
            if (!this.f2507s0) {
                m1611X(iArr[2], true);
                this.f2438M0 = true;
            } else if (this.f2502q != 1 && this.f2504r) {
                m1601L();
            }
            if (!this.f2451T && iArr[2] <= this.f2496n) {
                this.f2423F = this.f2421E;
            }
        }
        while (true) {
            int i21 = this.f2423F;
            if (i21 - this.f2421E > (-this.f2436L0)) {
                return;
            }
            this.f2423F = i21 + this.f2419D;
            System.arraycopy(iArr, 1, iArr, 0, iArr.length - 1);
            int i22 = iArr[iArr.length - 2] + 1;
            if (this.f2451T && i22 > this.f2498o) {
                i22 = this.f2496n;
            }
            iArr[iArr.length - 1] = i22;
            m1592C(i22);
            m1605R();
            if (!this.f2507s0) {
                m1611X(iArr[2], true);
                this.f2438M0 = true;
            } else if (this.f2502q != 1 && this.f2504r) {
                m1601L();
            }
            if (!this.f2451T && iArr[2] >= this.f2498o) {
                this.f2423F = this.f2421E;
            }
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m1609V(boolean z9) {
        OnBackInvokedDispatcher onBackInvokedDispatcherM1596G;
        C6583c0 c6583c0M1595F;
        SeslNumberPicker seslNumberPicker = (SeslNumberPicker) this.f19914b;
        if (!this.f2489j0 || this.f2491k0 == z9) {
            return;
        }
        this.f2491k0 = z9;
        EditText editText = this.f2477f;
        if (z9) {
            OnBackInvokedDispatcher onBackInvokedDispatcherM1596G2 = m1596G();
            if (onBackInvokedDispatcherM1596G2 != null) {
                if (this.f2473d1 == null) {
                    this.f2473d1 = new C5944j(4, this);
                }
                onBackInvokedDispatcherM1596G2.registerOnBackInvokedCallback(1000000, this.f2473d1);
            }
            m1615b0();
            m1607T();
            if (!this.f2507s0) {
                this.f2423F = this.f2421E;
                this.f2425G.abortAnimation();
                this.f2427H.abortAnimation();
                this.f2460X0 = false;
                this.f2458W0.mo1236c();
                m1604Q(0);
            }
            seslNumberPicker.setDescendantFocusability(SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN);
            m1616c0();
            editText.setVisibility(0);
            if (this.f2470c1.isEnabled() && (c6583c0M1595F = m1595F()) != null) {
                c6583c0M1595F.performAction(2, 128, null);
            }
        } else {
            if (this.f2473d1 != null && (onBackInvokedDispatcherM1596G = m1596G()) != null) {
                onBackInvokedDispatcherM1596G.unregisterOnBackInvokedCallback(this.f2473d1);
            }
            int i11 = this.f2502q;
            if (i11 != 1 && this.f2504r && this.f2500p % i11 != 0) {
                m1590A(false);
            }
            ValueAnimator valueAnimator = this.f2452T0;
            if (valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = this.f2450S0;
            if (valueAnimator2.isRunning()) {
                valueAnimator2.cancel();
            }
            ValueAnimator valueAnimator3 = this.f2454U0;
            if (valueAnimator3.isRunning()) {
                valueAnimator3.cancel();
            }
            ValueAnimator valueAnimator4 = this.f2456V0;
            if (valueAnimator4.isRunning()) {
                valueAnimator4.cancel();
            }
            this.f2515w0 = this.f2517x0;
            this.f2448R0 = this.f2444P0;
            editText.setVisibility(4);
            seslNumberPicker.setDescendantFocusability(SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH);
        }
        seslNumberPicker.invalidate();
        InterfaceC6610s interfaceC6610s = this.f2510u;
        if (interfaceC6610s != null) {
            interfaceC6610s.mo14681d(this.f2491k0);
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m1610W() {
        boolean z9 = this.f2420D0;
        EditText editText = this.f2477f;
        if (z9) {
            editText.setTypeface(this.f2428H0);
        } else {
            editText.setTypeface(this.f2424F0);
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m1611X(int i11, boolean z9) {
        int i12;
        SeslNumberPicker seslNumberPicker = (SeslNumberPicker) this.f19914b;
        if (this.f2500p == i11) {
            if (m1587M()) {
                m1616c0();
                seslNumberPicker.invalidate();
                return;
            }
            return;
        }
        int iM1598I = this.f2451T ? m1598I(i11) : Math.min(Math.max(i11, this.f2496n), this.f2498o);
        int i13 = this.f2500p;
        this.f2500p = iM1598I;
        m1616c0();
        AccessibilityManager accessibilityManager = this.f2470c1;
        if (z9) {
            if (accessibilityManager.isEnabled() && !this.f2507s0) {
                int iM1598I2 = m1598I(this.f2500p);
                if (iM1598I2 <= this.f2498o) {
                    String[] strArr = this.f2494m;
                    if (strArr == null) {
                        m1594E(iM1598I2);
                    } else {
                        String str = strArr[iM1598I2 - this.f2496n];
                    }
                }
                seslNumberPicker.sendAccessibilityEvent(4);
                C6583c0 c6583c0M1595F = m1595F();
                if (c6583c0M1595F != null && (!this.f2489j0 || (!this.f2451T && ((i12 = this.f2500p) == this.f2498o || i12 == this.f2496n)))) {
                    c6583c0M1595F.performAction(2, 64, null);
                }
            }
            InterfaceC6612u interfaceC6612u = this.f2508t;
            if (interfaceC6612u != null) {
                interfaceC6612u.mo50t(seslNumberPicker, i13, this.f2500p);
            }
        }
        m1601L();
        seslNumberPicker.invalidate();
        if (!accessibilityManager.isEnabled() || seslNumberPicker.getParent() == null) {
            return;
        }
        seslNumberPicker.getParent().notifySubtreeAccessibilityStateChanged(seslNumberPicker, seslNumberPicker, 1);
    }

    /* JADX INFO: renamed from: Y */
    public final void m1612Y() {
        this.f2476e1 = false;
        f2411k1 = false;
        InputMethodManager inputMethodManager = (InputMethodManager) ((Context) this.f19915c).getSystemService("input_method");
        if (inputMethodManager != null) {
            EditText editText = this.f2477f;
            editText.setVisibility(0);
            editText.requestFocus();
            inputMethodManager.viewClicked(editText);
            inputMethodManager.showSoftInput(editText, 0);
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m1613Z(boolean z9) {
        ValueAnimator valueAnimator = this.f2456V0;
        ValueAnimator valueAnimator2 = this.f2452T0;
        if (z9) {
            valueAnimator2.setStartDelay((this.f2425G.isFinished() ? 0 : this.f2425G.getDuration()) + 100);
            valueAnimator.setStartDelay((this.f2425G.isFinished() ? 0 : this.f2425G.getDuration()) + 100);
            valueAnimator.start();
            valueAnimator2.start();
            return;
        }
        float[] fArr = {this.f2448R0, this.f2442O0};
        ValueAnimator valueAnimator3 = this.f2450S0;
        valueAnimator3.setFloatValues(fArr);
        int[] iArr = {this.f2515w0, this.f2519y0};
        ValueAnimator valueAnimator4 = this.f2454U0;
        valueAnimator4.setIntValues(iArr);
        valueAnimator.cancel();
        valueAnimator2.cancel();
        valueAnimator4.start();
        valueAnimator3.start();
    }

    /* JADX INFO: renamed from: a0 */
    public final void m1614a0() {
        this.f2425G.abortAnimation();
        Scroller scroller = this.f2429I;
        scroller.abortAnimation();
        this.f2427H.abortAnimation();
        this.f2458W0.mo1236c();
        this.f2460X0 = false;
        this.f2507s0 = false;
        if (!m1603P(this.f2425G)) {
            m1603P(scroller);
        }
        m1593D(0);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m1615b0() {
        int length;
        int i11;
        if (this.f2490k) {
            String[] strArr = this.f2494m;
            float fFloatValue = 0.0f;
            Paint paint = this.f2520z;
            if (strArr == null) {
                float f11 = 0.0f;
                for (int i12 = 0; i12 <= 9; i12++) {
                    float fMeasureText = paint.measureText(String.format(Locale.getDefault(), "%d", Integer.valueOf(i12)));
                    if (fMeasureText > f11) {
                        f11 = fMeasureText;
                    }
                }
                length = 0;
                for (int i13 = this.f2498o; i13 > 0; i13 /= 10) {
                    length++;
                }
                i11 = (int) (length * f11);
            } else {
                int length2 = strArr.length;
                int i14 = 0;
                length = 0;
                for (int i15 = 0; i15 < length2; i15++) {
                    float fMeasureText2 = paint.measureText(this.f2494m[i15]);
                    if (fMeasureText2 > i14) {
                        i14 = (int) fMeasureText2;
                        length = this.f2494m[i15].length();
                    }
                }
                i11 = i14;
            }
            EditText editText = this.f2477f;
            int paddingRight = editText.getPaddingRight() + editText.getPaddingLeft() + i11;
            if (AbstractC12522mb.m22031b(editText)) {
                Method method = null;
                try {
                    method = Paint.class.getMethod("getHCTStrokeWidth", null);
                } catch (NoSuchMethodException unused) {
                }
                if (method != null) {
                    Object objM21109h = AbstractC11804m6.m21109h(paint, method, new Object[0]);
                    if (objM21109h instanceof Float) {
                        fFloatValue = ((Float) objM21109h).floatValue();
                    }
                }
                paddingRight += (length + 2) * ((int) Math.ceil(fFloatValue / 2.0f));
            }
            if (this.f2488j != paddingRight) {
                int i16 = this.f2486i;
                if (paddingRight > i16) {
                    this.f2488j = paddingRight;
                } else {
                    this.f2488j = i16;
                }
                ((SeslNumberPicker) this.f19914b).invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final boolean m1616c0() {
        String[] strArr = this.f2494m;
        String strM1594E = strArr == null ? m1594E(this.f2500p) : strArr[this.f2500p - this.f2496n];
        if (TextUtils.isEmpty(strM1594E)) {
            return false;
        }
        EditText editText = this.f2477f;
        if (strM1594E.equals(editText.getText().toString())) {
            return false;
        }
        editText.setText(strM1594E);
        Selection.setSelection(editText.getText(), editText.getText().length());
        return true;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m1617d0(KeyEvent keyEvent, boolean z9) {
        EditText editText;
        InputDevice device;
        if (keyEvent.getAction() == 0 && this.f2489j0 && this.f2491k0 && (editText = this.f2477f) != null && editText.isFocused() && (device = keyEvent.getDevice()) != null) {
            boolean z11 = device.getId() == -1;
            if (z9 && z11) {
                return;
            }
            boolean z12 = device.getKeyboardType() == 2 && (device.getSources() & 257) == 257;
            boolean z13 = z11 && Character.isLetterOrDigit(keyEvent.getUnicodeChar());
            if (!z12 || (z11 && !z13)) {
                if (z9) {
                    return;
                }
                this.f2476e1 = false;
                return;
            }
            if (!this.f2476e1) {
                StringBuilder sb2 = new StringBuilder("Keyboard input detected: ");
                sb2.append(z9 ? "pre-IME" : "dispatch");
                sb2.append(z11 ? ", virtual" : ", physical");
                Log.d("a", sb2.toString());
            }
            this.f2476e1 = true;
            f2411k1 = true;
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m1618e0() {
        boolean z9 = this.f2498o - this.f2496n >= this.f2518y.length && this.f2453U;
        if (this.f2451T != z9) {
            this.f2451T = z9;
            m1601L();
            ((SeslNumberPicker) this.f19914b).invalidate();
        }
    }
}
