package p491v;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Insets;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.core.oneui.graphics.drawable.SeslStrokeDrawable;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.sdk.deepsky.objectcapture.utils.ServiceManagerUtil;
import com.samsung.android.app.smartcapture.R;
import fk.ViewOnLayoutChangeListenerC4756e;
import java.lang.reflect.Method;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.AbstractC3904q;
import p083d4.C3902p;
import p179h.AbstractC5200a;
import p261kb.C6347g;
import p464u.InterfaceC9935a0;
import p468u3.AbstractC10017a;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11411yc;
import p545x9.AbstractC11782k8;
import p545x9.AbstractC11804m6;
import p578y9.AbstractC12486kb;
import p578y9.AbstractC12504lb;
import p578y9.AbstractC12540nb;
import p578y9.AbstractC12614rd;
import p578y9.AbstractC12673v0;

/* JADX INFO: renamed from: v.y1 */
/* JADX INFO: loaded from: classes.dex */
public class C10618y1 implements InterfaceC9935a0 {

    /* JADX INFO: renamed from: v2 */
    public static final boolean f42381v2;

    /* JADX INFO: renamed from: L */
    public boolean f42383L;

    /* JADX INFO: renamed from: M */
    public boolean f42384M;

    /* JADX INFO: renamed from: Q */
    public boolean f42385Q;

    /* JADX INFO: renamed from: V1 */
    public View f42386V1;

    /* JADX INFO: renamed from: Z */
    public C6347g f42389Z;

    /* JADX INFO: renamed from: a */
    public final Context f42390a;

    /* JADX INFO: renamed from: b */
    public ListAdapter f42391b;

    /* JADX INFO: renamed from: c */
    public C10553l1 f42392c;

    /* JADX INFO: renamed from: f */
    public int f42395f;

    /* JADX INFO: renamed from: h2 */
    public AdapterView.OnItemClickListener f42396h2;

    /* JADX INFO: renamed from: i2 */
    public AdapterView.OnItemSelectedListener f42397i2;

    /* JADX INFO: renamed from: n2 */
    public final Handler f42402n2;

    /* JADX INFO: renamed from: p2 */
    public Rect f42404p2;

    /* JADX INFO: renamed from: q2 */
    public boolean f42405q2;

    /* JADX INFO: renamed from: r2 */
    public final C10499b0 f42406r2;

    /* JADX INFO: renamed from: s */
    public int f42407s;

    /* JADX INFO: renamed from: t2 */
    public boolean f42409t2;

    /* JADX INFO: renamed from: d */
    public int f42393d = -2;

    /* JADX INFO: renamed from: e */
    public int f42394e = -2;

    /* JADX INFO: renamed from: H */
    public final int f42382H = ServiceManagerUtil.MSG_INSERT_CLIPPED_IMAGE_TO_DB;

    /* JADX INFO: renamed from: X */
    public int f42387X = 0;

    /* JADX INFO: renamed from: Y */
    public final int f42388Y = EnumC1814f0.EDITION_MAX_VALUE;

    /* JADX INFO: renamed from: j2 */
    public final RunnableC10603v1 f42398j2 = new RunnableC10603v1(this, 1);

    /* JADX INFO: renamed from: k2 */
    public final ViewOnTouchListenerC10613x1 f42399k2 = new ViewOnTouchListenerC10613x1(this);

    /* JADX INFO: renamed from: l2 */
    public final C10608w1 f42400l2 = new C10608w1(this);

    /* JADX INFO: renamed from: m2 */
    public final RunnableC10603v1 f42401m2 = new RunnableC10603v1(this, 0);

    /* JADX INFO: renamed from: o2 */
    public final Rect f42403o2 = new Rect();

    /* JADX INFO: renamed from: s2 */
    public final ViewOnLayoutChangeListenerC4756e f42408s2 = new ViewOnLayoutChangeListenerC4756e(3, this);

    /* JADX INFO: renamed from: u2 */
    public boolean f42410u2 = false;

    static {
        f42381v2 = AbstractC12673v0.m22196a() >= 140500;
    }

    public C10618y1(Context context, AttributeSet attributeSet, int i11, int i12) {
        this.f42390a = context;
        this.f42402n2 = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC5200a.f24271o, i11, 0);
        this.f42395f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f42407s = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f42383L = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C10499b0 c10499b0 = new C10499b0(context, attributeSet, i11);
        this.f42406r2 = c10499b0;
        c10499b0.setInputMethodMode(1);
    }

    /* JADX INFO: renamed from: a */
    public final int m19915a() {
        return this.f42395f;
    }

    /* JADX INFO: renamed from: b */
    public final void m19916b(int i11) {
        this.f42395f = i11;
    }

    @Override // p464u.InterfaceC9935a0
    public final void dismiss() {
        C10499b0 c10499b0 = this.f42406r2;
        View contentView = c10499b0.getContentView();
        if (contentView != null) {
            contentView.removeOnLayoutChangeListener(this.f42408s2);
        }
        c10499b0.dismiss();
        c10499b0.setContentView(null);
        this.f42392c = null;
        this.f42402n2.removeCallbacks(this.f42398j2);
    }

    /* JADX INFO: renamed from: e */
    public final Drawable m19917e() {
        return this.f42406r2.getBackground();
    }

    /* JADX INFO: renamed from: g */
    public final void m19918g(Drawable drawable) {
        this.f42406r2.setBackgroundDrawable(drawable);
    }

    /* JADX INFO: renamed from: h */
    public final void m19919h(int i11) {
        this.f42407s = i11;
        this.f42383L = true;
    }

    @Override // p464u.InterfaceC9935a0
    /* JADX INFO: renamed from: i */
    public final C10553l1 mo19191i() {
        return this.f42392c;
    }

    @Override // p464u.InterfaceC9935a0
    public final boolean isShowing() {
        return this.f42406r2.isShowing();
    }

    /* JADX INFO: renamed from: l */
    public final int m19920l() {
        if (this.f42383L) {
            return this.f42407s;
        }
        return 0;
    }

    /* JADX INFO: renamed from: n */
    public void mo19820n(ListAdapter listAdapter) {
        C6347g c6347g = this.f42389Z;
        if (c6347g == null) {
            this.f42389Z = new C6347g(2, this);
        } else {
            ListAdapter listAdapter2 = this.f42391b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(c6347g);
            }
        }
        this.f42391b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f42389Z);
        }
        C10553l1 c10553l1 = this.f42392c;
        if (c10553l1 != null) {
            c10553l1.setAdapter(this.f42391b);
        }
    }

    /* JADX INFO: renamed from: o */
    public C10553l1 mo19796o(Context context, boolean z9) {
        return new C10553l1(context, z9);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a1  */
    /* JADX INFO: renamed from: p */
    public final int m19921p(View view, int i11, boolean z9) {
        Activity activity;
        int i12;
        int iM19891a = AbstractC10588s1.m19891a(this.f42406r2, view, i11, z9);
        if (!f42381v2 && this.f42409t2) {
            Point point = new Point();
            Context context = this.f42390a;
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            int i13 = -2;
            if (displayManager == null) {
                Log.w("ListPopupWindow", "displayManager is null, can not update height");
            } else {
                int dimensionPixelSize = 0;
                Display display = displayManager.getDisplay(0);
                if (display == null) {
                    Log.w("ListPopupWindow", "display is null, can not update height");
                } else if (AbstractC12504lb.m22017a()) {
                    Context baseContext = context;
                    while (true) {
                        if (!(baseContext instanceof ContextWrapper)) {
                            activity = null;
                            break;
                        }
                        if (baseContext instanceof Activity) {
                            activity = (Activity) baseContext;
                            break;
                        }
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    }
                    if (activity == null || !activity.isInMultiWindowMode()) {
                        int[] iArr = new int[2];
                        view.getLocationOnScreen(iArr);
                        display.getRealSize(point);
                        if (AbstractC12540nb.m22061b()) {
                            if (context.getResources().getConfiguration().orientation == 2) {
                                int i14 = point.y;
                                int i15 = point.x;
                                i12 = i14 > i15 ? i15 / 2 : i14 / 2;
                            } else {
                                i12 = 0;
                            }
                        } else if (AbstractC12540nb.m22062c() && context.getResources().getConfiguration().orientation == 1) {
                            int i16 = point.y;
                            int i17 = point.x;
                            i12 = i16 > i17 ? i16 / 2 : i17 / 2;
                        } else {
                            i12 = 0;
                        }
                        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i12, "center = ", " , anchor top = ");
                        sbM19444j.append(iArr[1]);
                        Log.e("ListPopupWindow", sbM19444j.toString());
                        if (i12 != 0) {
                            int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.sesl_menu_popup_top_margin);
                            int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.sesl_menu_popup_bottom_margin);
                            int i18 = iArr[1];
                            if (i12 > i18) {
                                i13 = ((i12 - i18) - dimensionPixelSize2) - dimensionPixelSize3;
                            } else {
                                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                                if (windowManager != null) {
                                    Insets insets = windowManager.getCurrentWindowMetrics().getWindowInsets().getInsets(WindowInsets.Type.systemBars());
                                    dimensionPixelSize = insets.bottom;
                                    Log.d("ListPopupWindow", "systemBar insets = " + insets);
                                } else {
                                    int identifier = context.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
                                    if (identifier > 0) {
                                        dimensionPixelSize = context.getResources().getDimensionPixelSize(identifier);
                                    }
                                }
                                AbstractC10177l0.m19454t(dimensionPixelSize, "navigationBarHeight = ", "ListPopupWindow");
                                int i19 = iArr[1];
                                int i21 = i19 - i12;
                                i13 = i21 > (i12 - dimensionPixelSize) / 2 ? (i21 - dimensionPixelSize2) - dimensionPixelSize3 : (((point.y - i19) - dimensionPixelSize2) - dimensionPixelSize3) - dimensionPixelSize;
                            }
                        }
                    }
                }
            }
            if (i13 > 0 && i13 < iM19891a) {
                return i13;
            }
        }
        return iM19891a;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m19922q(View view, boolean z9) {
        C3902p c3902p;
        Path path;
        boolean z11;
        Object objM21995b;
        Context context = this.f42390a;
        context.getResources().getColor(R.color.sesl_popup_menu_blur_background_dark, context.getTheme());
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.sesl_menu_popup_corner_radius);
        if (AbstractC10017a.m19285a()) {
            c3902p = z9 ? new C3902p(240, 0.4f, 20.0f, 15.0f, 235.0f, 173.1f, 249.6f) : new C3902p(240, 0.4f, -15.0f, 0.0f, 235.0f, 31.2f, 112.8f);
        } else {
            c3902p = z9 ? new C3902p(300, 0.75f, 25.0f, 15.0f, 235.0f, 214.6f, 252.8f) : new C3902p(300, 0.7f, -15.0f, 0.0f, 235.0f, 36.7f, 87.7f);
        }
        if (view.getWidth() <= 0 || view.getHeight() <= 0) {
            path = null;
        } else {
            float f11 = dimensionPixelSize;
            float width = view.getWidth();
            float height = view.getHeight();
            path = new Path();
            if (width <= 0.0f || height <= 0.0f) {
                path = new Path();
            } else {
                float f12 = width / 2.0f;
                float f13 = height / 2.0f;
                float fMin = Math.min(f12, f13);
                float fMin2 = Math.min(Math.max(f11, 0.0f), fMin);
                float f14 = fMin2 / fMin;
                float fMin3 = f14 > 0.5f ? 1.0f - (Math.min(1.0f, (f14 - 0.5f) / 0.4f) * 0.13877845f) : 1.0f;
                float fMin4 = ((double) f14) > 0.6d ? 1.0f + (Math.min(1.0f, (f14 - 0.6f) / 0.3f) * 0.042454004f) : 1.0f;
                path.moveTo(0.0f + f12, 0.0f);
                float f15 = fMin2 / 100.0f;
                float f16 = 128.19f * f15 * fMin3;
                float f17 = width - f16;
                path.lineTo(Math.max(f12, f17) + 0.0f, 0.0f);
                float f18 = 0.0f + width;
                float f19 = 83.62f * f15 * fMin4;
                float f21 = f18 - f19;
                float f22 = f15 * 67.45f;
                float f23 = f18 - f22;
                float f24 = f15 * 4.64f;
                float f25 = 0.0f + f24;
                float f26 = 51.16f * f15;
                float f27 = f18 - f26;
                float f28 = 13.36f * f15;
                float f29 = 0.0f + f28;
                path.cubicTo(f21, 0.0f, f23, f25, f27, f29);
                float f31 = f15 * 34.86f;
                float f32 = f18 - f31;
                float f33 = f15 * 22.07f;
                float f34 = 0.0f + f33;
                float f35 = f18 - f33;
                float f36 = 0.0f + f31;
                float f37 = f18 - f28;
                float f38 = 0.0f + f26;
                path.cubicTo(f32, f34, f35, f36, f37, f38);
                float f39 = f18 - f24;
                float f41 = 0.0f + f22;
                float f42 = 0.0f + f19;
                path.cubicTo(f39, f41, f18, f42, f18, Math.min(f13, f16) + 0.0f);
                float f43 = height - f16;
                path.lineTo(f18, Math.max(f13, f43) + 0.0f);
                float f44 = 0.0f + height;
                float f45 = f44 - f19;
                float f46 = f44 - f22;
                float f47 = f44 - f26;
                path.cubicTo(f18, f45, f39, f46, f37, f47);
                float f48 = f44 - f31;
                float f49 = f44 - f33;
                float f51 = f44 - f28;
                path.cubicTo(f35, f48, f32, f49, f27, f51);
                float f52 = f44 - f24;
                path.cubicTo(f23, f52, f21, f44, Math.max(f12, f17) + 0.0f, f44);
                path.lineTo(Math.min(f12, f16) + 0.0f, f44);
                path.cubicTo(f42, f44, f41, f52, f38, f51);
                path.cubicTo(f36, f49, f34, f48, f29, f47);
                path.cubicTo(f25, f46, 0.0f, f45, 0.0f, Math.max(f13, f43) + 0.0f);
                path.lineTo(0.0f, Math.min(f13, f16) + 0.0f);
                path.cubicTo(0.0f, f42, f25, f41, f29, f38);
                path.cubicTo(f34, f36, f36, f34, f38, f29);
                path.cubicTo(f41, f25, f42, 0.0f, Math.min(f12, f16) + 0.0f, 0.0f);
                path.close();
            }
        }
        if (path != null) {
            boolean z12 = AbstractC3904q.f20478a;
            Context context2 = view.getContext();
            AbstractC6405j.m14275c(context2);
            z11 = false;
            if (!AbstractC3904q.m11328a(context2, 0, 0) && (objM21995b = AbstractC12486kb.m21995b(0)) != null) {
                Method methodM21106e = AbstractC11804m6.m21106e("android.view.SemBlurInfo$Builder", "hidden_setRadius", Integer.TYPE);
                if (methodM21106e != null) {
                    methodM21106e.setAccessible(true);
                    AbstractC11804m6.m21109h(objM21995b, methodM21106e, Integer.valueOf(c3902p.f20469a));
                }
                AbstractC12486kb.m21996c(objM21995b, c3902p.f20470b, c3902p.f20471c, c3902p.f20472d, c3902p.f20473e, c3902p.f20474f, c3902p.f20475g);
                try {
                    Method methodM21106e2 = AbstractC11804m6.m21106e("android.view.SemBlurInfo$Builder", "setBackgroundClipPath", Path.class);
                    if (methodM21106e2 != null) {
                        methodM21106e2.setAccessible(true);
                        methodM21106e2.invoke(objM21995b, path);
                        AbstractC12486kb.m21994a(view, objM21995b);
                        return true;
                    }
                } catch (Exception unused) {
                }
            }
        } else {
            z11 = false;
        }
        if (AbstractC3904q.m11329b(view, 0, c3902p, null, Float.valueOf(dimensionPixelSize), 0)) {
            return true;
        }
        return z11;
    }

    /* JADX INFO: renamed from: r */
    public final void m19923r(int i11) {
        Drawable background = this.f42406r2.getBackground();
        if (background == null) {
            this.f42394e = i11;
            return;
        }
        Rect rect = this.f42403o2;
        background.getPadding(rect);
        this.f42394e = rect.left + rect.right + i11;
    }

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
    @Override // p464u.InterfaceC9935a0
    public final void show() {
        int i11;
        int iM19921p;
        int iMakeMeasureSpec;
        int paddingBottom;
        C10553l1 c10553l1;
        int i12;
        int i13;
        C10553l1 c10553l2 = this.f42392c;
        Context context = this.f42390a;
        C10499b0 c10499b0 = this.f42406r2;
        if (c10553l2 == null) {
            C10553l1 c10553l1Mo19796o = mo19796o(context, !this.f42405q2);
            this.f42392c = c10553l1Mo19796o;
            c10553l1Mo19796o.setAdapter(this.f42391b);
            this.f42392c.setOnItemClickListener(this.f42396h2);
            this.f42392c.setFocusable(true);
            this.f42392c.setFocusableInTouchMode(true);
            this.f42392c.setOnItemSelectedListener(new C10583r1(this));
            this.f42392c.setOnScrollListener(this.f42400l2);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f42397i2;
            if (onItemSelectedListener != null) {
                this.f42392c.setOnItemSelectedListener(onItemSelectedListener);
            }
            C10553l1 c10553l3 = this.f42392c;
            if (!c10553l3.f42144M) {
                c10553l3.f42144M = true;
            }
            c10499b0.setContentView(c10553l3);
        } else {
            C10553l1 c10553l4 = this.f42392c;
            if (!c10553l4.f42144M) {
                c10553l4.f42144M = true;
            }
        }
        Drawable background = c10499b0.getBackground();
        Rect rect = this.f42403o2;
        boolean zM19922q = false;
        zM19922q = false;
        if (background != null) {
            background.getPadding(rect);
            i11 = rect.top + rect.bottom;
        } else {
            rect.setEmpty();
            i11 = 0;
        }
        boolean z9 = c10499b0.getInputMethodMode() == 2;
        if (this.f42410u2) {
            View view = this.f42386V1;
            int i14 = this.f42407s;
            Display display = view.getDisplay();
            if (display == null) {
                iM19921p = m19921p(view, i14, true);
            } else {
                Point point = new Point();
                display.getRealSize(point);
                WindowManager windowManager = (WindowManager) view.getContext().getSystemService("window");
                if (windowManager != null) {
                    Insets insetsM19906a = AbstractC10598u1.m19906a(windowManager);
                    i13 = insetsM19906a.top;
                    i12 = insetsM19906a.bottom;
                } else {
                    i12 = 0;
                    i13 = 0;
                }
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                iM19921p = Math.max(((point.y - i12) - (this.f42384M ? iArr[1] : view.getHeight() + iArr[1])) - i14, (iArr[1] - i13) + i14);
                if (c10499b0.getBackground() != null) {
                    c10499b0.getBackground().getPadding(rect);
                    iM19921p -= rect.top + rect.bottom;
                }
            }
        } else {
            iM19921p = m19921p(this.f42386V1, this.f42407s, z9);
        }
        if (this.f42393d == -1) {
            paddingBottom = iM19921p + i11;
        } else {
            int i15 = this.f42394e;
            if (i15 != -2) {
                iMakeMeasureSpec = i15 != -1 ? View.MeasureSpec.makeMeasureSpec(i15, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int iM19831a = this.f42392c.m19831a(iMakeMeasureSpec, iM19921p);
            paddingBottom = iM19831a + (iM19831a > 0 ? this.f42392c.getPaddingBottom() + this.f42392c.getPaddingTop() + i11 : 0);
        }
        boolean z11 = c10499b0.getInputMethodMode() == 2;
        c10499b0.setWindowLayoutType(this.f42382H);
        boolean z12 = !z11;
        Method methodM21105d = AbstractC11804m6.m21105d(PopupWindow.class, "setAllowScrollingAnchorParent", Boolean.TYPE);
        if (methodM21105d != null) {
            AbstractC11804m6.m21109h(c10499b0, methodM21105d, Boolean.valueOf(z12));
        }
        if (c10499b0.isShowing()) {
            if (this.f42386V1.isAttachedToWindow()) {
                int width = this.f42394e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.f42386V1.getWidth();
                }
                int i16 = this.f42393d;
                if (i16 == -1) {
                    if (!z11) {
                        paddingBottom = -1;
                    }
                    if (z11) {
                        c10499b0.setWidth(this.f42394e == -1 ? -1 : 0);
                        c10499b0.setHeight(0);
                    } else {
                        c10499b0.setWidth(this.f42394e == -1 ? -1 : 0);
                        c10499b0.setHeight(-1);
                    }
                } else if (i16 != -2) {
                    paddingBottom = i16;
                }
                c10499b0.setOutsideTouchable(true);
                this.f42406r2.update(this.f42386V1, this.f42395f, this.f42407s, width < 0 ? -1 : width, paddingBottom < 0 ? -1 : paddingBottom);
                return;
            }
            return;
        }
        int width2 = this.f42394e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.f42386V1.getWidth();
        }
        int i17 = this.f42393d;
        if (i17 == -1) {
            paddingBottom = -1;
        } else if (i17 != -2) {
            paddingBottom = i17;
        }
        Object[] objArr = (AbstractC11411yc.m20681b(context).getDisplayId() == 1 || !AbstractC11782k8.m21090b(context) || c10499b0.f42004e) ? false : true;
        View contentView = c10499b0.getContentView();
        if (objArr == true) {
            Drawable background2 = c10499b0.getBackground();
            if (background2 instanceof LayerDrawable) {
                Drawable drawableMutate = ((LayerDrawable) background2).getDrawable(0).mutate();
                if (drawableMutate instanceof GradientDrawable) {
                    ((GradientDrawable) drawableMutate).setStroke(context.getResources().getDimensionPixelSize(R.dimen.sesl_menu_popup_stroke_width), context.getResources().getColor(R.color.sesl_menu_popup_background_stroke_color, context.getTheme()));
                }
            }
            if (contentView != null && (contentView.getForeground() instanceof SeslStrokeDrawable)) {
                contentView.setForeground(null);
            }
        } else if (contentView != null && !c10499b0.f42004e) {
            AbstractC12614rd.m22143a(contentView, context, context.getResources().getDimension(R.dimen.sesl_menu_popup_corner_radius), AbstractC11782k8.m21089a(context));
        }
        View contentView2 = c10499b0.getContentView();
        if (contentView2 != null && !c10499b0.f42004e) {
            zM19922q = m19922q(contentView2, AbstractC11782k8.m21089a(context));
        }
        if (zM19922q) {
            View contentView3 = c10499b0.getContentView();
            View.OnLayoutChangeListener onLayoutChangeListener = this.f42408s2;
            contentView3.removeOnLayoutChangeListener(onLayoutChangeListener);
            contentView3.addOnLayoutChangeListener(onLayoutChangeListener);
            C10553l1 c10553l5 = this.f42392c;
            if (c10553l5 != null) {
                c10553l5.setOverScrollMode(2);
            }
        }
        c10499b0.setWidth(width2);
        c10499b0.setHeight(paddingBottom);
        AbstractC10593t1.m19897b(c10499b0, !this.f42410u2);
        c10499b0.setOutsideTouchable(true);
        c10499b0.setTouchInterceptor(this.f42399k2);
        if (this.f42385Q) {
            c10499b0.setOverlapAnchor(this.f42384M);
        }
        AbstractC10593t1.m19896a(c10499b0, this.f42404p2);
        c10499b0.showAsDropDown(this.f42386V1, this.f42395f, this.f42407s, this.f42387X);
        this.f42392c.setSelection(-1);
        if ((!this.f42405q2 || this.f42392c.isInTouchMode()) && (c10553l1 = this.f42392c) != null) {
            c10553l1.setListSelectionHidden(true);
            c10553l1.requestLayout();
        }
        if (this.f42405q2) {
            return;
        }
        this.f42402n2.post(this.f42401m2);
    }
}
