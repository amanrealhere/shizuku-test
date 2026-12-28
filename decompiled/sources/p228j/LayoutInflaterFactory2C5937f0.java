package p228j;

import a10.C0009b;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C0573y;
import androidx.lifecycle.EnumC0555p;
import androidx.lifecycle.LifecycleOwner;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.app.sdk.deepsky.objectcapture.utils.ServiceManagerUtil;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import p004a3.C0076d;
import p081d2.AbstractC3726b;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;
import p083d4.C3909s0;
import p083d4.InterfaceC3873f;
import p115e8.C4206c;
import p115e8.C4208e;
import p179h.AbstractC5200a;
import p232j3.AbstractC6025b;
import p449t.AbstractC9604b;
import p449t.C9606d;
import p449t.C9611i;
import p464u.C9942f;
import p464u.C9943g;
import p464u.InterfaceC9945i;
import p464u.MenuC9947k;
import p491v.AbstractC10503b4;
import p491v.C10493a0;
import p491v.C10517e0;
import p491v.C10526g;
import p491v.C10551l;
import p491v.C10591t;
import p491v.C10596u;
import p491v.C10606w;
import p491v.C10616y;
import p491v.C10622z0;
import p491v.C10625z3;
import p491v.InterfaceC10500b1;
import p522w9.AbstractC11094hb;
import p545x9.AbstractC11804m6;
import p600z.C12938f0;
import p603z3.C12986d;
import tm.C9809a;

/* JADX INFO: renamed from: j.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutInflaterFactory2C5937f0 extends AbstractC5964u implements InterfaceC9945i, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: Y2 */
    public static final C12938f0 f26615Y2 = new C12938f0(0);

    /* JADX INFO: renamed from: Z2 */
    public static final int[] f26616Z2 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: a3 */
    public static final boolean f26617a3 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: b3 */
    public static final Long f26618b3 = 150L;

    /* JADX INFO: renamed from: c3 */
    public static final Long f26619c3 = 150L;

    /* JADX INFO: renamed from: d3 */
    public static final Long f26620d3 = 100L;

    /* JADX INFO: renamed from: A2 */
    public boolean f26621A2;

    /* JADX INFO: renamed from: B2 */
    public C5935e0[] f26622B2;

    /* JADX INFO: renamed from: C2 */
    public C5935e0 f26623C2;

    /* JADX INFO: renamed from: D2 */
    public boolean f26624D2;

    /* JADX INFO: renamed from: E2 */
    public boolean f26625E2;

    /* JADX INFO: renamed from: F2 */
    public boolean f26626F2;

    /* JADX INFO: renamed from: G2 */
    public boolean f26627G2;

    /* JADX INFO: renamed from: H */
    public final Object f26628H;

    /* JADX INFO: renamed from: H2 */
    public Configuration f26629H2;

    /* JADX INFO: renamed from: I2 */
    public int f26630I2;

    /* JADX INFO: renamed from: J2 */
    public int f26631J2;

    /* JADX INFO: renamed from: K2 */
    public int f26632K2;

    /* JADX INFO: renamed from: L */
    public final Context f26633L;

    /* JADX INFO: renamed from: L2 */
    public boolean f26634L2;

    /* JADX INFO: renamed from: M */
    public Window f26635M;

    /* JADX INFO: renamed from: M2 */
    public C5931c0 f26636M2;

    /* JADX INFO: renamed from: N2 */
    public C5931c0 f26637N2;

    /* JADX INFO: renamed from: O2 */
    public boolean f26638O2;

    /* JADX INFO: renamed from: P2 */
    public int f26639P2;

    /* JADX INFO: renamed from: Q */
    public WindowCallbackC5929b0 f26640Q;

    /* JADX INFO: renamed from: R2 */
    public boolean f26642R2;

    /* JADX INFO: renamed from: S2 */
    public Rect f26643S2;

    /* JADX INFO: renamed from: T2 */
    public Rect f26644T2;

    /* JADX INFO: renamed from: U2 */
    public C5945j0 f26645U2;

    /* JADX INFO: renamed from: V1 */
    public CharSequence f26646V1;

    /* JADX INFO: renamed from: V2 */
    public OnBackInvokedDispatcher f26647V2;

    /* JADX INFO: renamed from: W2 */
    public OnBackInvokedCallback f26648W2;

    /* JADX INFO: renamed from: X */
    public final Object f26649X;

    /* JADX INFO: renamed from: Y */
    public AbstractC11094hb f26651Y;

    /* JADX INFO: renamed from: Z */
    public C9611i f26652Z;

    /* JADX INFO: renamed from: h2 */
    public InterfaceC10500b1 f26653h2;

    /* JADX INFO: renamed from: i2 */
    public C4208e f26654i2;

    /* JADX INFO: renamed from: j2 */
    public C0009b f26655j2;

    /* JADX INFO: renamed from: k2 */
    public AbstractC9604b f26656k2;

    /* JADX INFO: renamed from: l2 */
    public ActionBarContextView f26657l2;

    /* JADX INFO: renamed from: m2 */
    public PopupWindow f26658m2;

    /* JADX INFO: renamed from: n2 */
    public RunnableC5965v f26659n2;

    /* JADX INFO: renamed from: p2 */
    public boolean f26661p2;

    /* JADX INFO: renamed from: q2 */
    public ViewGroup f26662q2;

    /* JADX INFO: renamed from: r2 */
    public TextView f26663r2;

    /* JADX INFO: renamed from: s2 */
    public View f26664s2;

    /* JADX INFO: renamed from: t2 */
    public boolean f26665t2;

    /* JADX INFO: renamed from: u2 */
    public boolean f26666u2;

    /* JADX INFO: renamed from: v2 */
    public boolean f26667v2;

    /* JADX INFO: renamed from: w2 */
    public boolean f26668w2;

    /* JADX INFO: renamed from: x2 */
    public boolean f26669x2;

    /* JADX INFO: renamed from: y2 */
    public boolean f26670y2;

    /* JADX INFO: renamed from: z2 */
    public boolean f26671z2;

    /* JADX INFO: renamed from: o2 */
    public C3909s0 f26660o2 = null;

    /* JADX INFO: renamed from: Q2 */
    public final RunnableC5965v f26641Q2 = new RunnableC5965v(this, 0);

    /* JADX INFO: renamed from: X2 */
    public boolean f26650X2 = false;

    public LayoutInflaterFactory2C5937f0(Context context, Window window, InterfaceC5958q interfaceC5958q, Object obj) {
        AbstractActivityC5956p abstractActivityC5956p = null;
        this.f26630I2 = -100;
        this.f26633L = context;
        this.f26649X = interfaceC5958q;
        this.f26628H = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (!(context instanceof AbstractActivityC5956p)) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    abstractActivityC5956p = (AbstractActivityC5956p) context;
                    break;
                }
            }
            if (abstractActivityC5956p != null) {
                this.f26630I2 = ((LayoutInflaterFactory2C5937f0) abstractActivityC5956p.m13646y()).f26630I2;
            }
        }
        if (this.f26630I2 == -100) {
            String name = this.f26628H.getClass().getName();
            C12938f0 c12938f0 = f26615Y2;
            Integer num = (Integer) c12938f0.get(name);
            if (num != null) {
                this.f26630I2 = num.intValue();
                c12938f0.remove(this.f26628H.getClass().getName());
            }
        }
        if (window != null) {
            m13600p(window);
        }
        C10596u.m19903c();
    }

    /* JADX INFO: renamed from: t */
    public static Configuration m13577t(Context context, int i11, Configuration configuration, boolean z9) {
        int i12;
        if (i11 == 1) {
            i12 = 16;
        } else if (i11 != 2) {
            i12 = z9 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i12 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i12 | (configuration2.uiMode & (-49));
        return configuration2;
    }

    /* JADX INFO: renamed from: A */
    public final void m13578A() {
        m13606w();
        if (this.f26667v2 && this.f26651Y == null) {
            Object obj = this.f26628H;
            if (obj instanceof Activity) {
                this.f26651Y = new C5961r0((Activity) obj, this.f26668w2);
            } else if (obj instanceof Dialog) {
                this.f26651Y = new C5961r0((Dialog) obj);
            }
            AbstractC11094hb abstractC11094hb = this.f26651Y;
            if (abstractC11094hb != null) {
                abstractC11094hb.mo13633l(this.f26642R2);
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m13579B(int i11) {
        this.f26639P2 = (1 << i11) | this.f26639P2;
        if (this.f26638O2) {
            return;
        }
        View decorView = this.f26635M.getDecorView();
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        decorView.postOnAnimation(this.f26641Q2);
        this.f26638O2 = true;
    }

    /* JADX INFO: renamed from: C */
    public final int m13580C(Context context, int i11) {
        if (i11 != -100) {
            if (i11 != -1) {
                if (i11 != 0) {
                    if (i11 != 1 && i11 != 2) {
                        if (i11 != 3) {
                            throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                        }
                        if (this.f26637N2 == null) {
                            this.f26637N2 = new C5931c0(this, context);
                        }
                        return this.f26637N2.mo11020k();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return m13608y(context).mo11020k();
                }
            }
            return i11;
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003c  */
    /* JADX INFO: renamed from: D */
    public final boolean m13581D() {
        boolean zBooleanValue;
        boolean z9 = this.f26624D2;
        this.f26624D2 = false;
        C5935e0 c5935e0M13609z = m13609z(0);
        if (!c5935e0M13609z.f26590m) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f26633L.getSystemService("input_method");
            if (inputMethodManager != null) {
                Method method = null;
                try {
                    method = InputMethodManager.class.getMethod("semIsInputMethodShown", null);
                } catch (NoSuchMethodException unused) {
                }
                if (method != null) {
                    Object objM21109h = AbstractC11804m6.m21109h(inputMethodManager, method, new Object[0]);
                    if (objM21109h instanceof Boolean) {
                        zBooleanValue = ((Boolean) objM21109h).booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                } else {
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    inputMethodManager.hideSoftInputFromWindow(this.f26635M.getDecorView().getWindowToken(), 0);
                    return true;
                }
            }
            AbstractC9604b abstractC9604b = this.f26656k2;
            if (abstractC9604b != null) {
                abstractC9604b.mo13648c();
                return true;
            }
            m13578A();
            AbstractC11094hb abstractC11094hb = this.f26651Y;
            if (abstractC11094hb == null || !abstractC11094hb.mo13623b()) {
                return false;
            }
        } else if (!z9) {
            m13603s(c5935e0M13609z, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0179, code lost:
    
        if (r2.f40722f.getCount() > 0) goto L88;
     */
    /* JADX INFO: renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m13582E(C5935e0 c5935e0, KeyEvent keyEvent) {
        int i11;
        ViewGroup.LayoutParams layoutParams;
        boolean z9 = c5935e0.f26590m;
        int i12 = c5935e0.f26578a;
        if (z9 || this.f26627G2) {
            return;
        }
        Context context = this.f26633L;
        if (i12 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.f26635M.getCallback();
        if (callback != null && !callback.onMenuOpened(i12, c5935e0.f26585h)) {
            m13603s(c5935e0, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null && m13584G(c5935e0, keyEvent)) {
            C5933d0 c5933d0 = c5935e0.f26582e;
            if (c5933d0 != null && !c5935e0.f26591n) {
                View view = c5935e0.f26584g;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i11 = -1;
                }
                c5935e0.f26589l = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i11, -2, 0, 0, ServiceManagerUtil.MSG_INSERT_CLIPPED_IMAGE_TO_DB, 8519680, -3);
                layoutParams2.gravity = c5935e0.f26580c;
                layoutParams2.windowAnimations = c5935e0.f26581d;
                windowManager.addView(c5935e0.f26582e, layoutParams2);
                c5935e0.f26590m = true;
                if (i12 == 0) {
                    m13586I();
                }
            }
            if (c5933d0 == null) {
                m13578A();
                AbstractC11094hb abstractC11094hb = this.f26651Y;
                Context contextMo13626e = abstractC11094hb != null ? abstractC11094hb.mo13626e() : null;
                if (contextMo13626e != null) {
                    context = contextMo13626e;
                }
                TypedValue typedValue = new TypedValue();
                Resources.Theme themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(context.getTheme());
                themeNewTheme.resolveAttribute(com.samsung.android.app.smartcapture.R.attr.actionBarPopupTheme, typedValue, true);
                int i13 = typedValue.resourceId;
                if (i13 != 0) {
                    themeNewTheme.applyStyle(i13, true);
                }
                themeNewTheme.resolveAttribute(com.samsung.android.app.smartcapture.R.attr.panelMenuListTheme, typedValue, true);
                int i14 = typedValue.resourceId;
                if (i14 != 0) {
                    themeNewTheme.applyStyle(i14, true);
                } else {
                    themeNewTheme.applyStyle(com.samsung.android.app.smartcapture.R.style.Theme_AppCompat_CompactMenu, true);
                }
                C9606d c9606d = new C9606d(context, 0);
                c9606d.getTheme().setTo(themeNewTheme);
                c5935e0.f26587j = c9606d;
                TypedArray typedArrayObtainStyledAttributes = c9606d.obtainStyledAttributes(AbstractC5200a.f24266j);
                c5935e0.f26579b = typedArrayObtainStyledAttributes.getResourceId(LlmServiceConst.Error.Code.DEVICE_INIT_ERROR, 0);
                c5935e0.f26581d = typedArrayObtainStyledAttributes.getResourceId(8, 0);
                typedArrayObtainStyledAttributes.recycle();
                c5935e0.f26582e = new C5933d0(this, c5935e0.f26587j);
                c5935e0.f26580c = 81;
            } else if (c5935e0.f26591n && c5933d0.getChildCount() > 0) {
                c5935e0.f26582e.removeAllViews();
            }
            View view2 = c5935e0.f26584g;
            if (view2 == null) {
                if (c5935e0.f26585h != null) {
                    if (this.f26655j2 == null) {
                        this.f26655j2 = new C0009b(19, this);
                    }
                    C0009b c0009b = this.f26655j2;
                    if (c5935e0.f26586i == null) {
                        C9943g c9943g = new C9943g(c5935e0.f26587j);
                        c5935e0.f26586i = c9943g;
                        c9943g.f40721e = c0009b;
                        MenuC9947k menuC9947k = c5935e0.f26585h;
                        menuC9947k.m19225b(c9943g, menuC9947k.f40732a);
                    }
                    C9943g c9943g2 = c5935e0.f26586i;
                    C5933d0 c5933d1 = c5935e0.f26582e;
                    if (c9943g2.f40720d == null) {
                        c9943g2.f40720d = (ExpandedMenuView) c9943g2.f40718b.inflate(com.samsung.android.app.smartcapture.R.layout.abc_expanded_menu_layout, (ViewGroup) c5933d1, false);
                        if (c9943g2.f40722f == null) {
                            c9943g2.f40722f = new C9942f(c9943g2);
                        }
                        c9943g2.f40720d.setAdapter((ListAdapter) c9943g2.f40722f);
                        c9943g2.f40720d.setOnItemClickListener(c9943g2);
                    }
                    ExpandedMenuView expandedMenuView = c9943g2.f40720d;
                    c5935e0.f26583f = expandedMenuView;
                    if (expandedMenuView != null) {
                    }
                }
                c5935e0.f26591n = true;
                return;
            }
            c5935e0.f26583f = view2;
            if (c5935e0.f26583f != null) {
                if (c5935e0.f26584g == null) {
                    C9943g c9943g3 = c5935e0.f26586i;
                    if (c9943g3.f40722f == null) {
                        c9943g3.f40722f = new C9942f(c9943g3);
                    }
                }
                ViewGroup.LayoutParams layoutParams3 = c5935e0.f26583f.getLayoutParams();
                if (layoutParams3 == null) {
                    layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
                }
                c5935e0.f26582e.setBackgroundResource(c5935e0.f26579b);
                ViewParent parent = c5935e0.f26583f.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(c5935e0.f26583f);
                }
                c5935e0.f26582e.addView(c5935e0.f26583f, layoutParams3);
                if (!c5935e0.f26583f.hasFocus()) {
                    c5935e0.f26583f.requestFocus();
                }
            }
            c5935e0.f26591n = true;
            return;
            i11 = -2;
            c5935e0.f26589l = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i11, -2, 0, 0, ServiceManagerUtil.MSG_INSERT_CLIPPED_IMAGE_TO_DB, 8519680, -3);
            layoutParams4.gravity = c5935e0.f26580c;
            layoutParams4.windowAnimations = c5935e0.f26581d;
            windowManager.addView(c5935e0.f26582e, layoutParams4);
            c5935e0.f26590m = true;
            if (i12 == 0) {
                m13586I();
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public final boolean m13583F(C5935e0 c5935e0, int i11, KeyEvent keyEvent) {
        MenuC9947k menuC9947k;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((c5935e0.f26588k || m13584G(c5935e0, keyEvent)) && (menuC9947k = c5935e0.f26585h) != null) {
            return menuC9947k.performShortcut(i11, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:71:0x0101  */
    /* JADX WARN: Code duplicated, block: B:74:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0108  */
    /* JADX WARN: Code duplicated, block: B:82:0x011d  */
    /* JADX INFO: renamed from: G */
    public final boolean m13584G(C5935e0 c5935e0, KeyEvent keyEvent) {
        MenuC9947k menuC9947k;
        InterfaceC10500b1 interfaceC10500b1;
        InterfaceC10500b1 interfaceC10500b2;
        Resources.Theme themeNewTheme;
        InterfaceC10500b1 interfaceC10500b3;
        InterfaceC10500b1 interfaceC10500b4;
        if (!this.f26627G2) {
            boolean z9 = c5935e0.f26588k;
            int i11 = c5935e0.f26578a;
            if (z9) {
                return true;
            }
            C5935e0 c5935e1 = this.f26623C2;
            if (c5935e1 != null && c5935e1 != c5935e0) {
                m13603s(c5935e1, false);
            }
            Window.Callback callback = this.f26635M.getCallback();
            if (callback != null) {
                c5935e0.f26584g = callback.onCreatePanelView(i11);
            }
            boolean z11 = i11 == 0 || i11 == 108;
            if (z11 && (interfaceC10500b4 = this.f26653h2) != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC10500b4;
                actionBarOverlayLayout.m648d();
                ((C10625z3) actionBarOverlayLayout.f956e).f42445l = true;
            }
            if (c5935e0.f26584g == null && (!z11 || !(this.f26651Y instanceof C5951m0))) {
                MenuC9947k menuC9947k2 = c5935e0.f26585h;
                if (menuC9947k2 == null || c5935e0.f26592o) {
                    if (menuC9947k2 == null) {
                        Context context = this.f26633L;
                        if ((i11 == 0 || i11 == 108) && this.f26653h2 != null) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = context.getTheme();
                            theme.resolveAttribute(com.samsung.android.app.smartcapture.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                                themeNewTheme.resolveAttribute(com.samsung.android.app.smartcapture.R.attr.actionBarWidgetTheme, typedValue, true);
                            } else {
                                theme.resolveAttribute(com.samsung.android.app.smartcapture.R.attr.actionBarWidgetTheme, typedValue, true);
                                themeNewTheme = null;
                            }
                            if (typedValue.resourceId != 0) {
                                if (themeNewTheme == null) {
                                    themeNewTheme = context.getResources().newTheme();
                                    themeNewTheme.setTo(theme);
                                }
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                            }
                            if (themeNewTheme != null) {
                                C9606d c9606d = new C9606d(context, 0);
                                c9606d.getTheme().setTo(themeNewTheme);
                                context = c9606d;
                            }
                        }
                        MenuC9947k menuC9947k3 = new MenuC9947k(context);
                        menuC9947k3.f40736e = this;
                        MenuC9947k menuC9947k4 = c5935e0.f26585h;
                        if (menuC9947k3 != menuC9947k4) {
                            if (menuC9947k4 != null) {
                                menuC9947k4.m19233r(c5935e0.f26586i);
                            }
                            c5935e0.f26585h = menuC9947k3;
                            C9943g c9943g = c5935e0.f26586i;
                            if (c9943g != null) {
                                menuC9947k3.m19225b(c9943g, menuC9947k3.f40732a);
                            }
                        }
                        if (c5935e0.f26585h != null) {
                            if (z11 && (interfaceC10500b2 = this.f26653h2) != null) {
                                if (this.f26654i2 == null) {
                                    this.f26654i2 = new C4208e(19, this);
                                }
                                ((ActionBarOverlayLayout) interfaceC10500b2).m649f(c5935e0.f26585h, this.f26654i2);
                            }
                            c5935e0.f26585h.m19238w();
                            if (callback.onCreatePanelMenu(i11, c5935e0.f26585h)) {
                                c5935e0.f26592o = false;
                            } else {
                                menuC9947k = c5935e0.f26585h;
                                if (menuC9947k != null) {
                                    if (menuC9947k != null) {
                                        menuC9947k.m19233r(c5935e0.f26586i);
                                    }
                                    c5935e0.f26585h = null;
                                }
                                if (z11 && (interfaceC10500b1 = this.f26653h2) != null) {
                                    ((ActionBarOverlayLayout) interfaceC10500b1).m649f(null, this.f26654i2);
                                }
                            }
                        }
                    } else {
                        if (z11) {
                            if (this.f26654i2 == null) {
                                this.f26654i2 = new C4208e(19, this);
                            }
                            ((ActionBarOverlayLayout) interfaceC10500b2).m649f(c5935e0.f26585h, this.f26654i2);
                        }
                        c5935e0.f26585h.m19238w();
                        if (callback.onCreatePanelMenu(i11, c5935e0.f26585h)) {
                            menuC9947k = c5935e0.f26585h;
                            if (menuC9947k != null) {
                                if (menuC9947k != null) {
                                    menuC9947k.m19233r(c5935e0.f26586i);
                                }
                                c5935e0.f26585h = null;
                            }
                            if (z11) {
                                ((ActionBarOverlayLayout) interfaceC10500b1).m649f(null, this.f26654i2);
                            }
                        } else {
                            c5935e0.f26592o = false;
                        }
                    }
                }
                c5935e0.f26585h.m19238w();
                Bundle bundle = c5935e0.f26593p;
                if (bundle != null) {
                    c5935e0.f26585h.m19234s(bundle);
                    c5935e0.f26593p = null;
                }
                if (!callback.onPreparePanel(0, c5935e0.f26584g, c5935e0.f26585h)) {
                    if (z11 && (interfaceC10500b3 = this.f26653h2) != null) {
                        ((ActionBarOverlayLayout) interfaceC10500b3).m649f(null, this.f26654i2);
                    }
                    c5935e0.f26585h.m19237v();
                    return false;
                }
                c5935e0.f26585h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                c5935e0.f26585h.m19237v();
            }
            c5935e0.f26588k = true;
            c5935e0.f26589l = false;
            this.f26623C2 = c5935e0;
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: H */
    public final void m13585H() {
        if (this.f26661p2) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m13586I() {
        OnBackInvokedCallback onBackInvokedCallback;
        boolean z9 = false;
        if (this.f26647V2 != null && (m13609z(0).f26590m || this.f26656k2 != null)) {
            z9 = true;
        }
        if (z9 && this.f26648W2 == null) {
            this.f26648W2 = AbstractC5927a0.m13571b(this.f26647V2, this);
        } else {
            if (z9 || (onBackInvokedCallback = this.f26648W2) == null) {
                return;
            }
            AbstractC5927a0.m13572c(this.f26647V2, onBackInvokedCallback);
            this.f26648W2 = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (r6.m19827k() != false) goto L20;
     */
    @Override // p464u.InterfaceC9945i
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo13587a(MenuC9947k menuC9947k) {
        ActionMenuView actionMenuView;
        C10551l c10551l;
        InterfaceC10500b1 interfaceC10500b1 = this.f26653h2;
        if (interfaceC10500b1 != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC10500b1;
            actionBarOverlayLayout.m648d();
            Toolbar toolbar = ((C10625z3) actionBarOverlayLayout.f956e).f42434a;
            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f1197a) != null && actionMenuView.f986n2) {
                if (ViewConfiguration.get(this.f26633L).hasPermanentMenuKey()) {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.f26653h2;
                    actionBarOverlayLayout2.m648d();
                    ActionMenuView actionMenuView2 = ((C10625z3) actionBarOverlayLayout2.f956e).f42434a.f1197a;
                    if (actionMenuView2 != null) {
                        C10551l c10551l2 = actionMenuView2.f987o2;
                        if (c10551l2 != null) {
                            if (c10551l2.f42135m2 == null) {
                            }
                        }
                    }
                }
                Window.Callback callback = this.f26635M.getCallback();
                ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.f26653h2;
                actionBarOverlayLayout3.m648d();
                if (((C10625z3) actionBarOverlayLayout3.f956e).f42434a.m723r()) {
                    ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.f26653h2;
                    actionBarOverlayLayout4.m648d();
                    ActionMenuView actionMenuView3 = ((C10625z3) actionBarOverlayLayout4.f956e).f42434a.f1197a;
                    if (actionMenuView3 != null && (c10551l = actionMenuView3.f987o2) != null) {
                        c10551l.m19826j();
                    }
                    if (this.f26627G2) {
                        return;
                    }
                    callback.onPanelClosed(OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC, m13609z(0).f26585h);
                    return;
                }
                if (callback == null || this.f26627G2) {
                    return;
                }
                if (this.f26638O2 && (1 & this.f26639P2) != 0) {
                    View decorView = this.f26635M.getDecorView();
                    RunnableC5965v runnableC5965v = this.f26641Q2;
                    decorView.removeCallbacks(runnableC5965v);
                    runnableC5965v.run();
                }
                C5935e0 c5935e0M13609z = m13609z(0);
                MenuC9947k menuC9947k2 = c5935e0M13609z.f26585h;
                if (menuC9947k2 == null || c5935e0M13609z.f26592o || !callback.onPreparePanel(0, c5935e0M13609z.f26584g, menuC9947k2)) {
                    return;
                }
                callback.onMenuOpened(OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC, c5935e0M13609z.f26585h);
                ActionBarOverlayLayout actionBarOverlayLayout5 = (ActionBarOverlayLayout) this.f26653h2;
                actionBarOverlayLayout5.m648d();
                ((C10625z3) actionBarOverlayLayout5.f956e).f42434a.m731z();
                return;
            }
        }
        C5935e0 c5935e0M13609z2 = m13609z(0);
        c5935e0M13609z2.f26591n = true;
        m13603s(c5935e0M13609z2, false);
        m13582E(c5935e0M13609z2, null);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // p464u.InterfaceC9945i
    /* JADX INFO: renamed from: b */
    public final boolean mo13588b(MenuC9947k menuC9947k, MenuItem menuItem) {
        C5935e0 c5935e0;
        Window.Callback callback = this.f26635M.getCallback();
        if (callback != null && !this.f26627G2) {
            MenuC9947k menuC9947kMo19213k = menuC9947k.mo19213k();
            C5935e0[] c5935e0Arr = this.f26622B2;
            int length = c5935e0Arr != null ? c5935e0Arr.length : 0;
            for (int i11 = 0; i11 < length; i11++) {
                c5935e0 = c5935e0Arr[i11];
                if (c5935e0 != null && c5935e0.f26585h == menuC9947kMo19213k) {
                    if (c5935e0 != null) {
                        return callback.onMenuItemSelected(c5935e0.f26578a, menuItem);
                    }
                }
            }
            c5935e0 = null;
            if (c5935e0 != null) {
                return callback.onMenuItemSelected(c5935e0.f26578a, menuItem);
            }
        }
        return false;
    }

    @Override // p228j.AbstractC5964u
    /* JADX INFO: renamed from: c */
    public final void mo13589c() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f26633L);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof LayoutInflaterFactory2C5937f0) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // p228j.AbstractC5964u
    /* JADX INFO: renamed from: d */
    public final void mo13590d() {
        if (this.f26651Y != null) {
            m13578A();
            if (this.f26651Y.mo13627f()) {
                return;
            }
            m13579B(0);
        }
    }

    @Override // p228j.AbstractC5964u
    /* JADX INFO: renamed from: f */
    public final void mo13591f() {
        String strM13842c;
        this.f26625E2 = true;
        m13599o(false);
        m13607x();
        Object obj = this.f26628H;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strM13842c = AbstractC6025b.m13842c(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e2) {
                    throw new IllegalArgumentException(e2);
                }
            } catch (IllegalArgumentException unused) {
                strM13842c = null;
            }
            if (strM13842c != null) {
                AbstractC11094hb abstractC11094hb = this.f26651Y;
                if (abstractC11094hb == null) {
                    this.f26642R2 = true;
                } else {
                    abstractC11094hb.mo13633l(true);
                }
            }
            synchronized (AbstractC5964u.f26789f) {
                AbstractC5964u.m13672i(this);
                AbstractC5964u.f26788e.add(new WeakReference(this));
            }
        }
        this.f26629H2 = new Configuration(this.f26633L.getResources().getConfiguration());
        this.f26626F2 = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // p228j.AbstractC5964u
    /* JADX INFO: renamed from: g */
    public final void mo13592g() {
        if (this.f26628H instanceof Activity) {
            synchronized (AbstractC5964u.f26789f) {
                AbstractC5964u.m13672i(this);
            }
        }
        if (this.f26638O2) {
            this.f26635M.getDecorView().removeCallbacks(this.f26641Q2);
        }
        this.f26627G2 = true;
        if (this.f26630I2 != -100) {
            Object obj = this.f26628H;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f26615Y2.put(this.f26628H.getClass().getName(), Integer.valueOf(this.f26630I2));
            } else {
                f26615Y2.remove(this.f26628H.getClass().getName());
            }
        } else {
            f26615Y2.remove(this.f26628H.getClass().getName());
        }
        AbstractC11094hb abstractC11094hb = this.f26651Y;
        if (abstractC11094hb != null) {
            abstractC11094hb.mo13629h();
        }
        C5931c0 c5931c0 = this.f26636M2;
        if (c5931c0 != null) {
            c5931c0.m11014e();
        }
        C5931c0 c5931c1 = this.f26637N2;
        if (c5931c1 != null) {
            c5931c1.m11014e();
        }
    }

    @Override // p228j.AbstractC5964u
    /* JADX INFO: renamed from: h */
    public final void mo13593h() {
        m13578A();
        AbstractC11094hb abstractC11094hb = this.f26651Y;
        if (abstractC11094hb != null) {
            abstractC11094hb.mo13635n(false);
        }
        C5935e0[] c5935e0Arr = this.f26622B2;
        int length = c5935e0Arr != null ? c5935e0Arr.length : 0;
        for (int i11 = 0; i11 < length; i11++) {
            C5935e0 c5935e0 = c5935e0Arr[i11];
            if (c5935e0 != null) {
                m13603s(c5935e0, true);
            }
        }
    }

    @Override // p228j.AbstractC5964u
    /* JADX INFO: renamed from: j */
    public final boolean mo13594j(int i11) {
        if (i11 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i11 = 108;
        } else if (i11 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i11 = 109;
        }
        if (this.f26671z2 && i11 == 108) {
            return false;
        }
        if (this.f26667v2 && i11 == 1) {
            this.f26667v2 = false;
        }
        if (i11 == 1) {
            m13585H();
            this.f26671z2 = true;
            return true;
        }
        if (i11 == 2) {
            m13585H();
            this.f26665t2 = true;
            return true;
        }
        if (i11 == 5) {
            m13585H();
            this.f26666u2 = true;
            return true;
        }
        if (i11 == 10) {
            m13585H();
            this.f26669x2 = true;
            return true;
        }
        if (i11 == 108) {
            m13585H();
            this.f26667v2 = true;
            return true;
        }
        if (i11 != 109) {
            return this.f26635M.requestFeature(i11);
        }
        m13585H();
        this.f26668w2 = true;
        return true;
    }

    @Override // p228j.AbstractC5964u
    /* JADX INFO: renamed from: k */
    public final void mo13595k(int i11) {
        m13606w();
        ViewGroup viewGroup = (ViewGroup) this.f26662q2.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f26633L).inflate(i11, viewGroup);
        this.f26640Q.m13573a(this.f26635M.getCallback());
    }

    @Override // p228j.AbstractC5964u
    /* JADX INFO: renamed from: l */
    public final void mo13596l(View view) {
        m13606w();
        ViewGroup viewGroup = (ViewGroup) this.f26662q2.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f26640Q.m13573a(this.f26635M.getCallback());
    }

    @Override // p228j.AbstractC5964u
    /* JADX INFO: renamed from: m */
    public final void mo13597m(View view, ViewGroup.LayoutParams layoutParams) {
        m13606w();
        ViewGroup viewGroup = (ViewGroup) this.f26662q2.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f26640Q.m13573a(this.f26635M.getCallback());
    }

    @Override // p228j.AbstractC5964u
    /* JADX INFO: renamed from: n */
    public final void mo13598n(CharSequence charSequence) {
        this.f26646V1 = charSequence;
        InterfaceC10500b1 interfaceC10500b1 = this.f26653h2;
        if (interfaceC10500b1 != null) {
            interfaceC10500b1.setWindowTitle(charSequence);
            return;
        }
        AbstractC11094hb abstractC11094hb = this.f26651Y;
        if (abstractC11094hb != null) {
            abstractC11094hb.mo13638q(charSequence);
            return;
        }
        TextView textView = this.f26663r2;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0088  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o */
    public final boolean m13599o(boolean z9) {
        int i11;
        Object obj;
        DisplayMetrics displayMetrics;
        boolean z11;
        boolean z12;
        boolean z13;
        if (this.f26627G2) {
            return false;
        }
        int i12 = this.f26630I2;
        if (i12 == -100) {
            i12 = AbstractC5964u.f26785b;
        }
        int i13 = i12;
        Context context = this.f26633L;
        Configuration configurationM13577t = m13577t(context, m13580C(context, i13), null, false);
        boolean z14 = this.f26634L2;
        Object obj2 = this.f26628H;
        if (z14 || !(obj2 instanceof Activity)) {
            this.f26634L2 = true;
            i11 = this.f26632K2;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i11 = 0;
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj2.getClass()), 269221888);
                    if (activityInfo != null) {
                        this.f26632K2 = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException e2) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e2);
                    this.f26632K2 = 0;
                }
                this.f26634L2 = true;
                i11 = this.f26632K2;
            }
        }
        Configuration configuration = this.f26629H2;
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i14 = configuration.uiMode & 48;
        int i15 = configurationM13577t.uiMode & 48;
        C12986d c12986dM13676b = AbstractC5969z.m13676b(configuration);
        int i16 = i14 != i15 ? 512 : 0;
        if (((~i11) & i16) != 0 && z9 && this.f26625E2 && (((z13 = f26617a3) || this.f26626F2) && (obj2 instanceof Activity))) {
            Activity activity = (Activity) obj2;
            if (activity.isChild()) {
                obj = obj2;
                displayMetrics = null;
                z11 = false;
            } else {
                displayMetrics = null;
                obj = obj2;
                Log.d("AppCompatDelegate", String.format("updateAppConfiguration attempting to recreate Activity [currentNightMode:%s, newNightMode:%s, currentLocales:%s, newLocales:%s, activityHandlingNightModeChanges:%s, activityHandlingLocalesChanges:%s, activityHandlingLayoutDirectionChanges:%s, baseContextAttached:%s, created:%s, canReturnDifferentContext:%s, host:%s], application configuration [%s]", Integer.valueOf(i14), Integer.valueOf(i15), c12986dM13676b, null, Boolean.valueOf((i11 & 512) != 0), Boolean.valueOf((i11 & 4) != 0), Boolean.valueOf((i11 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0), Boolean.valueOf(this.f26625E2), Boolean.valueOf(this.f26626F2), Boolean.valueOf(z13), obj2, context.getApplicationContext().getResources().getConfiguration()));
                activity.recreate();
                z11 = true;
            }
        } else {
            obj = obj2;
            displayMetrics = null;
            z11 = false;
        }
        if (!z11 && i16 != 0) {
            boolean z15 = (i11 & i16) == i16;
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = i15 | (resources.getConfiguration().uiMode & (-49));
            resources.updateConfiguration(configuration2, displayMetrics);
            int i17 = this.f26631J2;
            if (i17 != 0) {
                context.setTheme(i17);
                z12 = true;
                context.getTheme().applyStyle(this.f26631J2, true);
            } else {
                z12 = true;
            }
            if (z15 && (obj instanceof Activity)) {
                Activity activity2 = (Activity) obj;
                if (activity2 instanceof LifecycleOwner) {
                    if (((C0573y) ((LifecycleOwner) activity2).getLifecycle()).f2218d.m1509a(EnumC0555p.CREATED)) {
                        activity2.onConfigurationChanged(configuration2);
                    }
                } else if (this.f26626F2 && !this.f26627G2) {
                    activity2.onConfigurationChanged(configuration2);
                }
            }
            z11 = z12;
        }
        if (i13 == 0) {
            m13608y(context).m11034y();
        } else {
            C5931c0 c5931c0 = this.f26636M2;
            if (c5931c0 != null) {
                c5931c0.m11014e();
            }
        }
        if (i13 == 3) {
            if (this.f26637N2 == null) {
                this.f26637N2 = new C5931c0(this, context);
            }
            this.f26637N2.m11034y();
        } else {
            C5931c0 c5931c1 = this.f26637N2;
            if (c5931c1 != null) {
                c5931c1.m11014e();
            }
        }
        return z11;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View c10517e0;
        View view2 = null;
        if (this.f26645U2 == null) {
            int[] iArr = AbstractC5200a.f24266j;
            Context context2 = this.f26633L;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = typedArrayObtainStyledAttributes.getString(151);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f26645U2 = new C5945j0();
            } else {
                try {
                    this.f26645U2 = (C5945j0) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th2) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th2);
                    this.f26645U2 = new C5945j0();
                }
            }
        }
        C5945j0 c5945j0 = this.f26645U2;
        int i11 = AbstractC10503b4.f42021a;
        c5945j0.getClass();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC5200a.f24254C, 0, 0);
        byte b9 = 8;
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(8, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes2.recycle();
        Context c9606d = (resourceId == 0 || ((context instanceof C9606d) && ((C9606d) context).f39675a == resourceId)) ? context : new C9606d(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                b9 = !str.equals("RatingBar") ? (byte) -1 : (byte) 0;
                break;
            case -1455429095:
                b9 = !str.equals("CheckedTextView") ? (byte) -1 : (byte) 1;
                break;
            case -1346021293:
                b9 = !str.equals("MultiAutoCompleteTextView") ? (byte) -1 : (byte) 2;
                break;
            case -938935918:
                b9 = !str.equals("TextView") ? (byte) -1 : (byte) 3;
                break;
            case -937446323:
                b9 = !str.equals("ImageButton") ? (byte) -1 : (byte) 4;
                break;
            case -339785223:
                b9 = !str.equals("Spinner") ? (byte) -1 : (byte) 5;
                break;
            case 776382189:
                b9 = !str.equals("RadioButton") ? (byte) -1 : (byte) 6;
                break;
            case 799298502:
                b9 = !str.equals("ToggleButton") ? (byte) -1 : (byte) 7;
                break;
            case 1125864064:
                if (!str.equals("ImageView")) {
                    b9 = -1;
                }
                break;
            case 1413872058:
                b9 = !str.equals("AutoCompleteTextView") ? (byte) -1 : (byte) 9;
                break;
            case 1601505219:
                b9 = !str.equals("CheckBox") ? (byte) -1 : (byte) 10;
                break;
            case 1666676343:
                b9 = !str.equals("EditText") ? (byte) -1 : (byte) 11;
                break;
            case 2001146706:
                b9 = !str.equals("Button") ? (byte) -1 : (byte) 12;
                break;
            default:
                b9 = -1;
                break;
        }
        switch (b9) {
            case 0:
                c10517e0 = new C10517e0(c9606d, attributeSet);
                break;
            case 1:
                c10517e0 = new C10591t(c9606d, attributeSet);
                break;
            case 2:
                c10517e0 = new C10493a0(c9606d, attributeSet);
                break;
            case 3:
                c10517e0 = c5945j0.mo3794e(c9606d, attributeSet);
                break;
            case 4:
                c10517e0 = new C10616y(c9606d, attributeSet, com.samsung.android.app.smartcapture.R.attr.imageButtonStyle);
                break;
            case 5:
                c10517e0 = new AppCompatSpinner(c9606d, attributeSet);
                break;
            case 6:
                c10517e0 = c5945j0.mo3793d(c9606d, attributeSet);
                break;
            case 7:
                c10517e0 = new C10622z0(c9606d, attributeSet);
                break;
            case 8:
                c10517e0 = new AppCompatImageView(c9606d, attributeSet);
                break;
            case 9:
                c10517e0 = c5945j0.mo3790a(c9606d, attributeSet);
                break;
            case 10:
                c10517e0 = c5945j0.mo3792c(c9606d, attributeSet);
                break;
            case 11:
                c10517e0 = new C10606w(c9606d, attributeSet);
                break;
            case 12:
                c10517e0 = c5945j0.mo3791b(c9606d, attributeSet);
                break;
            default:
                c10517e0 = null;
                break;
        }
        if (c10517e0 == null && context != c9606d) {
            Object[] objArr = c5945j0.f26721a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = c9606d;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i12 = 0;
                    while (true) {
                        String[] strArr = C5945j0.f26719d;
                        if (i12 < 3) {
                            View viewM13615f = c5945j0.m13615f(c9606d, str, strArr[i12]);
                            if (viewM13615f != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewM13615f;
                            } else {
                                i12++;
                            }
                        } else {
                            objArr[0] = null;
                            objArr[1] = null;
                        }
                    }
                } else {
                    View viewM13615f2 = c5945j0.m13615f(c9606d, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewM13615f2;
                }
            } catch (Exception unused) {
                objArr[0] = null;
                objArr[1] = null;
            } catch (Throwable th3) {
                objArr[0] = null;
                objArr[1] = null;
                throw th3;
            }
            c10517e0 = view2;
        }
        if (c10517e0 != null) {
            Context context3 = c10517e0.getContext();
            if ((context3 instanceof ContextWrapper) && c10517e0.hasOnClickListeners()) {
                TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, C5945j0.f26718c);
                String string2 = typedArrayObtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    c10517e0.setOnClickListener(new ViewOnClickListenerC5943i0(c10517e0, string2));
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
        }
        return c10517e0;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006e  */
    /* JADX INFO: renamed from: p */
    public final void m13600p(Window window) {
        Drawable drawableM19803d;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.f26635M != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof WindowCallbackC5929b0) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        WindowCallbackC5929b0 windowCallbackC5929b0 = new WindowCallbackC5929b0(this, callback);
        this.f26640Q = windowCallbackC5929b0;
        window.setCallback(windowCallbackC5929b0);
        Context context = this.f26633L;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, f26616Z2);
        if (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawableM19803d = null;
        } else {
            C10596u c10596uM19902a = C10596u.m19902a();
            synchronized (c10596uM19902a) {
                drawableM19803d = c10596uM19902a.f42337a.m19803d(context, resourceId, true);
            }
        }
        if (drawableM19803d != null) {
            window.setBackgroundDrawable(drawableM19803d);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f26635M = window;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f26647V2;
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f26628H;
            if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.f26648W2) != null) {
                AbstractC5927a0.m13572c(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f26648W2 = null;
            }
            if (obj instanceof Activity) {
                Activity activity = (Activity) obj;
                if (activity.getWindow() != null) {
                    this.f26647V2 = AbstractC5927a0.m13570a(activity);
                } else {
                    this.f26647V2 = null;
                }
            } else {
                this.f26647V2 = null;
            }
            m13586I();
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m13601q(int i11, C5935e0 c5935e0, MenuC9947k menuC9947k) {
        if (menuC9947k == null) {
            if (c5935e0 == null && i11 >= 0) {
                C5935e0[] c5935e0Arr = this.f26622B2;
                if (i11 < c5935e0Arr.length) {
                    c5935e0 = c5935e0Arr[i11];
                }
            }
            if (c5935e0 != null) {
                menuC9947k = c5935e0.f26585h;
            }
        }
        if ((c5935e0 == null || c5935e0.f26590m) && !this.f26627G2) {
            WindowCallbackC5929b0 windowCallbackC5929b0 = this.f26640Q;
            Window.Callback callback = this.f26635M.getCallback();
            windowCallbackC5929b0.getClass();
            try {
                windowCallbackC5929b0.f26565e = true;
                callback.onPanelClosed(i11, menuC9947k);
            } finally {
                windowCallbackC5929b0.f26565e = false;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m13602r(MenuC9947k menuC9947k) {
        C10551l c10551l;
        if (this.f26621A2) {
            return;
        }
        this.f26621A2 = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f26653h2;
        actionBarOverlayLayout.m648d();
        ActionMenuView actionMenuView = ((C10625z3) actionBarOverlayLayout.f956e).f42434a.f1197a;
        if (actionMenuView != null && (c10551l = actionMenuView.f987o2) != null) {
            c10551l.m19826j();
            C10526g c10526g = c10551l.f42134l2;
            if (c10526g != null && c10526g.m19246b()) {
                c10526g.f40808i.dismiss();
            }
        }
        Window.Callback callback = this.f26635M.getCallback();
        if (callback != null && !this.f26627G2) {
            callback.onPanelClosed(OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC, menuC9947k);
        }
        this.f26621A2 = false;
    }

    /* JADX INFO: renamed from: s */
    public final void m13603s(C5935e0 c5935e0, boolean z9) {
        C5933d0 c5933d0;
        InterfaceC10500b1 interfaceC10500b1;
        if (z9 && c5935e0.f26578a == 0 && (interfaceC10500b1 = this.f26653h2) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC10500b1;
            actionBarOverlayLayout.m648d();
            if (((C10625z3) actionBarOverlayLayout.f956e).f42434a.m723r()) {
                m13602r(c5935e0.f26585h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.f26633L.getSystemService("window");
        if (windowManager != null && c5935e0.f26590m && (c5933d0 = c5935e0.f26582e) != null) {
            if (c5933d0.isAttachedToWindow()) {
                windowManager.removeView(c5935e0.f26582e);
            }
            if (z9) {
                m13601q(c5935e0.f26578a, c5935e0, null);
            }
        }
        c5935e0.f26588k = false;
        c5935e0.f26589l = false;
        c5935e0.f26590m = false;
        c5935e0.f26583f = null;
        c5935e0.f26591n = true;
        if (this.f26623C2 == c5935e0) {
            this.f26623C2 = null;
        }
        if (c5935e0.f26578a == 0) {
            m13586I();
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x0044 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:83:0x0115  */
    /* JADX WARN: Code duplicated, block: B:85:0x0123  */
    /* JADX WARN: Code duplicated, block: B:87:0x0127  */
    /* JADX WARN: Code duplicated, block: B:89:0x012f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0136 A[RETURN] */
    /* JADX INFO: renamed from: u */
    public final boolean m13604u(KeyEvent keyEvent) {
        int keyCode;
        C5935e0 c5935e0M13609z;
        InterfaceC10500b1 interfaceC10500b1;
        Context context;
        boolean z9;
        boolean zM731z;
        boolean zM13584G;
        AudioManager audioManager;
        Toolbar toolbar;
        ActionMenuView actionMenuView;
        C10551l c10551l;
        C5935e0 c5935e0M13609z2;
        Object obj = this.f26628H;
        if (((obj instanceof InterfaceC3873f) || (obj instanceof AbstractDialogC5941h0)) && this.f26635M.getDecorView() != null) {
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        }
        if (keyEvent.getKeyCode() == 82) {
            WindowCallbackC5929b0 windowCallbackC5929b0 = this.f26640Q;
            Window.Callback callback = this.f26635M.getCallback();
            windowCallbackC5929b0.getClass();
            try {
                windowCallbackC5929b0.f26564d = true;
                boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                windowCallbackC5929b0.f26564d = false;
                if (!zDispatchKeyEvent) {
                    keyCode = keyEvent.getKeyCode();
                    if (keyEvent.getAction() == 0) {
                        if (keyCode != 4) {
                            this.f26624D2 = (keyEvent.getFlags() & 128) != 0;
                            return false;
                        }
                        if (keyCode == 82) {
                            if (keyEvent.getRepeatCount() == 0) {
                                c5935e0M13609z2 = m13609z(0);
                                if (!c5935e0M13609z2.f26590m) {
                                    m13584G(c5935e0M13609z2, keyEvent);
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                    if (keyCode != 4) {
                        if (keyCode == 82) {
                            if (this.f26656k2 == null) {
                                c5935e0M13609z = m13609z(0);
                                interfaceC10500b1 = this.f26653h2;
                                context = this.f26633L;
                                if (interfaceC10500b1 != null) {
                                    ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC10500b1;
                                    actionBarOverlayLayout.m648d();
                                    toolbar = ((C10625z3) actionBarOverlayLayout.f956e).f42434a;
                                    if (toolbar.getVisibility() == 0 || (actionMenuView = toolbar.f1197a) == null || !actionMenuView.f986n2 || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                        z9 = c5935e0M13609z.f26590m;
                                        if (!z9 || c5935e0M13609z.f26589l) {
                                            m13603s(c5935e0M13609z, true);
                                            zM731z = z9;
                                        } else {
                                            if (c5935e0M13609z.f26588k) {
                                                if (c5935e0M13609z.f26592o) {
                                                    c5935e0M13609z.f26588k = false;
                                                    zM13584G = m13584G(c5935e0M13609z, keyEvent);
                                                } else {
                                                    zM13584G = true;
                                                }
                                                if (zM13584G) {
                                                    m13582E(c5935e0M13609z, keyEvent);
                                                    zM731z = true;
                                                }
                                            }
                                            zM731z = false;
                                        }
                                    } else {
                                        ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.f26653h2;
                                        actionBarOverlayLayout2.m648d();
                                        if (((C10625z3) actionBarOverlayLayout2.f956e).f42434a.m723r()) {
                                            ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.f26653h2;
                                            actionBarOverlayLayout3.m648d();
                                            ActionMenuView actionMenuView2 = ((C10625z3) actionBarOverlayLayout3.f956e).f42434a.f1197a;
                                            if (actionMenuView2 != null && (c10551l = actionMenuView2.f987o2) != null && c10551l.m19826j()) {
                                                zM731z = true;
                                            }
                                        } else if (!this.f26627G2 && m13584G(c5935e0M13609z, keyEvent)) {
                                            ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.f26653h2;
                                            actionBarOverlayLayout4.m648d();
                                            zM731z = ((C10625z3) actionBarOverlayLayout4.f956e).f42434a.m731z();
                                        }
                                        zM731z = false;
                                    }
                                } else {
                                    z9 = c5935e0M13609z.f26590m;
                                    if (z9) {
                                    }
                                    m13603s(c5935e0M13609z, true);
                                    zM731z = z9;
                                }
                                if (zM731z) {
                                    audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                                    if (audioManager != null) {
                                        audioManager.playSoundEffect(0);
                                        return true;
                                    }
                                    Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                    return true;
                                }
                            }
                        }
                        return false;
                    }
                    if (m13581D()) {
                        return false;
                    }
                }
            } catch (Throwable th2) {
                windowCallbackC5929b0.f26564d = false;
                throw th2;
            }
        } else {
            keyCode = keyEvent.getKeyCode();
            if (keyEvent.getAction() == 0) {
                if (keyCode != 4) {
                    this.f26624D2 = (keyEvent.getFlags() & 128) != 0;
                    return false;
                }
                if (keyCode == 82) {
                    if (keyEvent.getRepeatCount() == 0) {
                        c5935e0M13609z2 = m13609z(0);
                        if (!c5935e0M13609z2.f26590m) {
                            m13584G(c5935e0M13609z2, keyEvent);
                            return true;
                        }
                    }
                }
                return false;
            }
            if (keyCode != 4) {
                if (keyCode == 82) {
                    if (this.f26656k2 == null) {
                        c5935e0M13609z = m13609z(0);
                        interfaceC10500b1 = this.f26653h2;
                        context = this.f26633L;
                        if (interfaceC10500b1 != null) {
                            ActionBarOverlayLayout actionBarOverlayLayout5 = (ActionBarOverlayLayout) interfaceC10500b1;
                            actionBarOverlayLayout5.m648d();
                            toolbar = ((C10625z3) actionBarOverlayLayout5.f956e).f42434a;
                            if (toolbar.getVisibility() == 0) {
                                z9 = c5935e0M13609z.f26590m;
                                if (z9) {
                                }
                                m13603s(c5935e0M13609z, true);
                                zM731z = z9;
                            } else {
                                z9 = c5935e0M13609z.f26590m;
                                if (z9) {
                                }
                                m13603s(c5935e0M13609z, true);
                                zM731z = z9;
                            }
                        } else {
                            z9 = c5935e0M13609z.f26590m;
                            if (z9) {
                            }
                            m13603s(c5935e0M13609z, true);
                            zM731z = z9;
                        }
                        if (zM731z) {
                            audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                            if (audioManager != null) {
                                audioManager.playSoundEffect(0);
                                return true;
                            }
                            Log.w("AppCompatDelegate", "Couldn't get audio manager");
                            return true;
                        }
                    }
                }
                return false;
            }
            if (m13581D()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: v */
    public final void m13605v(int i11) {
        C5935e0 c5935e0M13609z = m13609z(i11);
        if (c5935e0M13609z.f26585h != null) {
            Bundle bundle = new Bundle();
            c5935e0M13609z.f26585h.m19235t(bundle);
            if (bundle.size() > 0) {
                c5935e0M13609z.f26593p = bundle;
            }
            c5935e0M13609z.f26585h.m19238w();
            c5935e0M13609z.f26585h.clear();
        }
        c5935e0M13609z.f26592o = true;
        c5935e0M13609z.f26591n = true;
        if ((i11 == 108 || i11 == 0) && this.f26653h2 != null) {
            C5935e0 c5935e0M13609z2 = m13609z(0);
            c5935e0M13609z2.f26588k = false;
            m13584G(c5935e0M13609z2, null);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m13606w() {
        ViewGroup viewGroup;
        if (this.f26661p2) {
            return;
        }
        Context context = this.f26633L;
        int[] iArr = AbstractC5200a.f24266j;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(152)) {
            typedArrayObtainStyledAttributes.recycle();
            Log.e("AppCompatDelegate", "createSubDecor: mContext = " + context);
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(MOCRLang.PUNJABI, false)) {
            mo13594j(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(152, false)) {
            mo13594j(OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(153, false)) {
            mo13594j(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(154, false)) {
            mo13594j(10);
        }
        this.f26670y2 = typedArrayObtainStyledAttributes.getBoolean(1, false);
        if (typedArrayObtainStyledAttributes.hasValue(86)) {
            this.f26650X2 = typedArrayObtainStyledAttributes.getBoolean(86, false);
        }
        typedArrayObtainStyledAttributes.recycle();
        m13607x();
        this.f26635M.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.f26671z2) {
            viewGroup = this.f26669x2 ? (ViewGroup) layoutInflaterFrom.inflate(com.samsung.android.app.smartcapture.R.layout.sesl_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.samsung.android.app.smartcapture.R.layout.sesl_screen_simple, (ViewGroup) null);
        } else if (this.f26670y2) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.samsung.android.app.smartcapture.R.layout.sesl_dialog_title, (ViewGroup) null);
            this.f26668w2 = false;
            this.f26667v2 = false;
        } else if (this.f26667v2) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.samsung.android.app.smartcapture.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new C9606d(context, typedValue.resourceId) : context).inflate(com.samsung.android.app.smartcapture.R.layout.sesl_screen_toolbar, (ViewGroup) null);
            InterfaceC10500b1 interfaceC10500b1 = (InterfaceC10500b1) viewGroup.findViewById(com.samsung.android.app.smartcapture.R.id.decor_content_parent);
            this.f26653h2 = interfaceC10500b1;
            interfaceC10500b1.setWindowCallback(this.f26635M.getCallback());
            if (this.f26668w2) {
                ((ActionBarOverlayLayout) this.f26653h2).m647c(109);
            }
            if (this.f26665t2) {
                ((ActionBarOverlayLayout) this.f26653h2).m647c(2);
            }
            if (this.f26666u2) {
                ((ActionBarOverlayLayout) this.f26653h2).m647c(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f26667v2 + ", windowActionBarOverlay: " + this.f26668w2 + ", android:windowIsFloating: " + this.f26670y2 + ", windowActionModeOverlay: " + this.f26669x2 + ", windowNoTitle: " + this.f26671z2 + " }");
        }
        C9809a c9809a = new C9809a(18, this);
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3880h0.m11279i(viewGroup, c9809a);
        if (this.f26653h2 == null) {
            this.f26663r2 = (TextView) viewGroup.findViewById(com.samsung.android.app.smartcapture.R.id.title);
        }
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e11) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e11);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.samsung.android.app.smartcapture.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f26635M.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f26635M.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new C4206c(16, this));
        this.f26662q2 = viewGroup;
        Object obj = this.f26628H;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.f26646V1;
        if (!TextUtils.isEmpty(title)) {
            InterfaceC10500b1 interfaceC10500b2 = this.f26653h2;
            if (interfaceC10500b2 != null) {
                interfaceC10500b2.setWindowTitle(title);
            } else {
                AbstractC11094hb abstractC11094hb = this.f26651Y;
                if (abstractC11094hb != null) {
                    abstractC11094hb.mo13638q(title);
                } else {
                    TextView textView = this.f26663r2;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f26662q2.findViewById(R.id.content);
        View decorView = this.f26635M.getDecorView();
        contentFrameLayout2.f1025s.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(159, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(MOCRLang.GURMUKHI, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(157)) {
            typedArrayObtainStyledAttributes2.getValue(157, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(158)) {
            typedArrayObtainStyledAttributes2.getValue(158, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(155)) {
            typedArrayObtainStyledAttributes2.getValue(155, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(156)) {
            typedArrayObtainStyledAttributes2.getValue(156, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f26661p2 = true;
        C5935e0 c5935e0M13609z = m13609z(0);
        if (this.f26627G2 || c5935e0M13609z.f26585h != null) {
            return;
        }
        m13579B(OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC);
    }

    /* JADX INFO: renamed from: x */
    public final void m13607x() {
        if (this.f26635M == null) {
            Object obj = this.f26628H;
            if (obj instanceof Activity) {
                m13600p(((Activity) obj).getWindow());
            }
        }
        if (this.f26635M == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    /* JADX INFO: renamed from: y */
    public final AbstractC3726b m13608y(Context context) {
        if (this.f26636M2 == null) {
            if (C0076d.f176e == null) {
                Context applicationContext = context.getApplicationContext();
                C0076d.f176e = new C0076d(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.f26636M2 = new C5931c0(this, C0076d.f176e);
        }
        return this.f26636M2;
    }

    /* JADX INFO: renamed from: z */
    public final C5935e0 m13609z(int i11) {
        C5935e0[] c5935e0Arr = this.f26622B2;
        if (c5935e0Arr == null || c5935e0Arr.length <= i11) {
            C5935e0[] c5935e0Arr2 = new C5935e0[i11 + 1];
            if (c5935e0Arr != null) {
                System.arraycopy(c5935e0Arr, 0, c5935e0Arr2, 0, c5935e0Arr.length);
            }
            this.f26622B2 = c5935e0Arr2;
            c5935e0Arr = c5935e0Arr2;
        }
        C5935e0 c5935e0 = c5935e0Arr[i11];
        if (c5935e0 != null) {
            return c5935e0;
        }
        C5935e0 c5935e1 = new C5935e0();
        c5935e1.f26578a = i11;
        c5935e1.f26591n = false;
        c5935e0Arr[i11] = c5935e1;
        return c5935e1;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
