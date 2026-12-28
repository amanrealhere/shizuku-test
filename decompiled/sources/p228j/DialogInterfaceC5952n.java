package p228j;

import android.animation.Animator;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import p012ab.C0204p;
import p083d4.AbstractC3883i0;
import p083d4.AbstractC3898n0;
import p083d4.AbstractC3904q;
import p083d4.AbstractC3910t;
import p083d4.C3902p;
import p491v.C10573p1;
import p545x9.AbstractC11782k8;
import p545x9.AbstractC11804m6;
import p545x9.AbstractC11818n8;
import p578y9.AbstractC12614rd;
import p578y9.AbstractC12703wc;

/* JADX INFO: renamed from: j.n */
/* JADX INFO: loaded from: classes.dex */
public class DialogInterfaceC5952n extends AbstractDialogC5941h0 implements DialogInterface {

    /* JADX INFO: renamed from: a */
    public final C5942i f26732a;

    /* JADX INFO: renamed from: b */
    public View f26733b;

    /* JADX INFO: renamed from: c */
    public boolean f26734c;

    /* JADX INFO: renamed from: d */
    public OnBackInvokedCallback f26735d;

    /* JADX INFO: renamed from: e */
    public OnBackInvokedDispatcher f26736e;

    /* JADX INFO: renamed from: f */
    public final float f26737f;

    public DialogInterfaceC5952n(ContextThemeWrapper contextThemeWrapper, int i11) {
        super(contextThemeWrapper, m13640d(contextThemeWrapper, i11));
        this.f26734c = true;
        this.f26732a = new C5942i(getContext(), this, getWindow());
        this.f26737f = getContext().getResources().getDimension(R.dimen.sesl_dialog_predictive_back_translation_y);
    }

    /* JADX INFO: renamed from: d */
    public static int m13640d(Context context, int i11) {
        if (((i11 >>> 24) & ScoverState.TYPE_NFC_SMART_COVER) >= 1) {
            return i11;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    /* JADX INFO: renamed from: c */
    public final Button m13641c(int i11) {
        C5942i c5942i = this.f26732a;
        if (i11 == -3) {
            return c5942i.f26699o;
        }
        if (i11 == -2) {
            return c5942i.f26696l;
        }
        if (i11 == -1) {
            return c5942i.f26693i;
        }
        c5942i.getClass();
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m13642e() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedDispatcher onBackInvokedDispatcherM13616a = AbstractC5946k.m13616a(this);
        boolean z9 = this.f26734c && onBackInvokedDispatcherM13616a != null;
        if (z9 && this.f26736e == null) {
            if (this.f26735d == null) {
                this.f26735d = AbstractC5950m.m13621a(this);
            }
            AbstractC5946k.m13618c(onBackInvokedDispatcherM13616a, this.f26735d);
            this.f26736e = onBackInvokedDispatcherM13616a;
            return;
        }
        if (z9 || (onBackInvokedDispatcher = this.f26736e) == null) {
            return;
        }
        AbstractC5946k.m13619d(onBackInvokedDispatcher, this.f26735d);
        this.f26736e = null;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m13642e();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:103:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:106:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:107:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:118:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:131:0x031b  */
    /* JADX WARN: Code duplicated, block: B:132:0x0334  */
    /* JADX WARN: Code duplicated, block: B:140:0x039c  */
    /* JADX WARN: Code duplicated, block: B:143:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:144:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:149:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:152:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:153:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:158:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:163:0x03df  */
    /* JADX WARN: Code duplicated, block: B:169:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:185:0x042b  */
    /* JADX WARN: Code duplicated, block: B:186:0x0438  */
    /* JADX WARN: Code duplicated, block: B:189:0x0441  */
    /* JADX WARN: Code duplicated, block: B:192:0x0454  */
    /* JADX WARN: Code duplicated, block: B:195:0x0465 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:197:0x0468  */
    /* JADX WARN: Code duplicated, block: B:201:0x0470  */
    /* JADX WARN: Code duplicated, block: B:203:0x0474  */
    /* JADX WARN: Code duplicated, block: B:204:0x0479  */
    /* JADX WARN: Code duplicated, block: B:206:0x0482  */
    /* JADX WARN: Code duplicated, block: B:207:0x0488  */
    /* JADX WARN: Code duplicated, block: B:209:0x0490  */
    /* JADX WARN: Code duplicated, block: B:210:0x0496  */
    /* JADX WARN: Code duplicated, block: B:212:0x049e  */
    /* JADX WARN: Code duplicated, block: B:213:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:224:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:225:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:228:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:229:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:232:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:235:0x04db  */
    /* JADX WARN: Code duplicated, block: B:237:0x04df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:238:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:239:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:242:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:244:0x0503  */
    /* JADX WARN: Code duplicated, block: B:255:0x0540  */
    /* JADX WARN: Code duplicated, block: B:258:0x0547  */
    /* JADX WARN: Code duplicated, block: B:261:0x0552  */
    /* JADX WARN: Code duplicated, block: B:264:0x055d  */
    /* JADX WARN: Code duplicated, block: B:265:0x0560  */
    /* JADX WARN: Code duplicated, block: B:291:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:55:0x0199  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:60:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:63:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:67:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:68:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:71:0x0206  */
    /* JADX WARN: Code duplicated, block: B:72:0x0212  */
    /* JADX WARN: Code duplicated, block: B:75:0x0235  */
    /* JADX WARN: Code duplicated, block: B:76:0x023b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0248  */
    /* JADX WARN: Code duplicated, block: B:80:0x0250  */
    /* JADX WARN: Code duplicated, block: B:83:0x0273  */
    /* JADX WARN: Code duplicated, block: B:85:0x0277  */
    /* JADX WARN: Code duplicated, block: B:86:0x0286  */
    /* JADX WARN: Code duplicated, block: B:87:0x0288  */
    /* JADX WARN: Code duplicated, block: B:89:0x028b  */
    /* JADX WARN: Code duplicated, block: B:90:0x029b  */
    /* JADX WARN: Code duplicated, block: B:92:0x029e  */
    /* JADX WARN: Code duplicated, block: B:95:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:98:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:99:0x02bf  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v46 */
    /* JADX WARN: Type inference failed for: r10v52 */
    /* JADX WARN: Type inference failed for: r10v53 */
    /* JADX WARN: Type inference failed for: r10v54 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r1v55, types: [int] */
    @Override // p228j.AbstractDialogC5941h0, p039c.DialogC1251m, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        boolean z9;
        boolean z11;
        TypedValue typedValue;
        int color;
        boolean z12;
        ?? r11;
        ?? r12;
        TypedValue typedValue2;
        boolean z13;
        boolean z14;
        boolean z15;
        View viewFindViewById;
        int i11;
        View viewFindViewById2;
        int i12;
        boolean z16;
        int i13;
        boolean z17;
        boolean z18;
        boolean z19;
        View view;
        boolean z21;
        int i14;
        int dimensionPixelSize;
        int i15;
        boolean z22;
        AlertController$RecycleListView alertController$RecycleListView;
        AlertController$RecycleListView alertController$RecycleListView2;
        boolean z23;
        String strM21123a;
        boolean z24;
        View decorView;
        ListAdapter listAdapter;
        View view2;
        ?? r16;
        View viewFindViewById3;
        View viewFindViewById4;
        int paddingTop;
        int paddingBottom;
        NestedScrollView nestedScrollView;
        AlertController$RecycleListView alertController$RecycleListView3;
        ViewGroup viewGroup;
        super.onCreate(bundle);
        C5942i c5942i = this.f26732a;
        int i16 = c5942i.f26710z;
        c5942i.f26686b.setContentView(i16);
        Context context = c5942i.f26685a;
        Window window = c5942i.f26687c;
        View viewFindViewById5 = window.findViewById(R.id.parentPanel);
        View viewFindViewById6 = window.findViewById(R.id.middlePanel);
        viewFindViewById5.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC5928b(c5942i, viewFindViewById5, 0));
        View viewFindViewById7 = viewFindViewById5.findViewById(R.id.topPanel);
        View viewFindViewById8 = viewFindViewById5.findViewById(R.id.contentPanel);
        View viewFindViewById9 = viewFindViewById5.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById5.findViewById(R.id.customPanel);
        View view3 = c5942i.f26691g;
        if (view3 == null) {
            view3 = null;
        }
        boolean z25 = view3 != null;
        if (!z25 || !C5942i.m13611a(view3)) {
            window.setFlags(SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH, SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH);
        }
        if (z25) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.custom);
            frameLayout.addView(view3, new ViewGroup.LayoutParams(-1, -1));
            if (c5942i.f26692h) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (c5942i.f26690f != null) {
                if (viewGroup2.getLayoutParams() instanceof LinearLayout.LayoutParams) {
                    ((LinearLayout.LayoutParams) viewGroup2.getLayoutParams()).weight = 0.0f;
                } else {
                    ((LinearLayout.LayoutParams) ((C10573p1) viewGroup2.getLayoutParams())).weight = 0.0f;
                }
            }
        } else {
            viewGroup2.setVisibility(8);
        }
        View viewFindViewById10 = viewGroup2.findViewById(R.id.topPanel);
        View viewFindViewById11 = viewGroup2.findViewById(R.id.contentPanel);
        View viewFindViewById12 = viewGroup2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroupM13612c = C5942i.m13612c(viewFindViewById10, viewFindViewById7);
        ViewGroup viewGroupM13612c2 = C5942i.m13612c(viewFindViewById11, viewFindViewById8);
        ViewGroup viewGroupM13612c3 = C5942i.m13612c(viewFindViewById12, viewFindViewById9);
        c5942i.f26681G = viewGroupM13612c3 == viewFindViewById9 ? new C0204p(2, c5942i) : null;
        NestedScrollView nestedScrollView2 = (NestedScrollView) window.findViewById(R.id.scrollView);
        c5942i.f26702r = nestedScrollView2;
        nestedScrollView2.setFocusable(false);
        c5942i.f26702r.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupM13612c2.findViewById(android.R.id.message);
        c5942i.f26706v = textView;
        if (textView != null) {
            CharSequence charSequence = c5942i.f26689e;
            if (charSequence != null) {
                textView.setText(charSequence);
                c5942i.m13613b(c5942i.f26706v, context.getResources().getDimensionPixelSize(R.dimen.sesl_dialog_body_text_size));
                if (i16 == R.layout.sesl_alert_dialog) {
                    c5942i.f26706v.setLineHeight(context.getResources().getDimensionPixelSize(R.dimen.sesl_dialog_body_text_line_height));
                }
                CheckBox checkBox = (CheckBox) viewGroupM13612c2.findViewById(R.id.single_choice_option);
                if (checkBox != null) {
                    checkBox.setVisibility(8);
                }
            } else {
                textView.setVisibility(8);
                c5942i.f26702r.removeView(c5942i.f26706v);
                if (c5942i.f26690f != null) {
                    ViewGroup viewGroup3 = (ViewGroup) c5942i.f26702r.getParent();
                    int iIndexOfChild = viewGroup3.indexOfChild(c5942i.f26702r);
                    viewGroup3.removeViewAt(iIndexOfChild);
                    viewGroup3.addView(c5942i.f26690f, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroupM13612c2.setVisibility(8);
                }
            }
        }
        ViewOnClickListenerC5926a viewOnClickListenerC5926a = c5942i.f26684J;
        ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver != null) {
            z9 = true;
            z11 = Settings.System.getInt(contentResolver, "show_button_background", 0) == 1;
            typedValue = new TypedValue();
            context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, z9);
            if (typedValue.resourceId > 0) {
                color = context.getResources().getColor(typedValue.resourceId);
            } else {
                color = -1;
            }
            Button button = (Button) viewGroupM13612c3.findViewById(android.R.id.button1);
            c5942i.f26693i = button;
            button.setOnClickListener(viewOnClickListenerC5926a);
            if (typedValue.resourceId > 0) {
                AbstractC12703wc.m22212b(c5942i.f26693i, z11, color);
            } else {
                AbstractC12703wc.m22211a(c5942i.f26693i, z11);
            }
            if (TextUtils.isEmpty(c5942i.f26694j)) {
                c5942i.f26693i.setVisibility(8);
                z12 = false;
            } else {
                c5942i.f26693i.setText(c5942i.f26694j);
                c5942i.f26693i.setVisibility(0);
                z12 = true;
            }
            Button button2 = (Button) viewGroupM13612c3.findViewById(android.R.id.button2);
            c5942i.f26696l = button2;
            button2.setOnClickListener(viewOnClickListenerC5926a);
            if (typedValue.resourceId > 0) {
                AbstractC12703wc.m22212b(c5942i.f26696l, z11, color);
            } else {
                AbstractC12703wc.m22211a(c5942i.f26696l, z11);
            }
            if (TextUtils.isEmpty(c5942i.f26697m)) {
                c5942i.f26696l.setVisibility(8);
                r11 = z12;
            } else {
                c5942i.f26696l.setText(c5942i.f26697m);
                c5942i.f26696l.setVisibility(0);
                r11 = (z12 ? 1 : 0) | 2;
            }
            Button button3 = (Button) viewGroupM13612c3.findViewById(android.R.id.button3);
            c5942i.f26699o = button3;
            button3.setOnClickListener(viewOnClickListenerC5926a);
            if (typedValue.resourceId > 0) {
                AbstractC12703wc.m22212b(c5942i.f26699o, z11, color);
            } else {
                AbstractC12703wc.m22211a(c5942i.f26699o, z11);
            }
            if (TextUtils.isEmpty(c5942i.f26700p)) {
                c5942i.f26699o.setVisibility(8);
                r12 = r11;
            } else {
                c5942i.f26699o.setText(c5942i.f26700p);
                c5942i.f26699o.setVisibility(0);
                r12 = (r11 == true ? 1 : 0) | 4;
            }
            typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue2, true);
            if (typedValue2.data == 0) {
                if (r12 == 1) {
                    Button button4 = c5942i.f26693i;
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
                    layoutParams.gravity = 1;
                    layoutParams.weight = 0.5f;
                    button4.setLayoutParams(layoutParams);
                } else if (r12 == 2) {
                    Button button5 = c5942i.f26696l;
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button5.getLayoutParams();
                    layoutParams2.gravity = 1;
                    layoutParams2.weight = 0.5f;
                    button5.setLayoutParams(layoutParams2);
                } else if (r12 == 4) {
                    Button button6 = c5942i.f26699o;
                    LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button6.getLayoutParams();
                    layoutParams3.gravity = 1;
                    layoutParams3.weight = 0.5f;
                    button6.setLayoutParams(layoutParams3);
                }
            }
            if (r12 == 0) {
                viewGroupM13612c3.setVisibility(8);
            }
            if (c5942i.f26699o.getVisibility() == 0) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (c5942i.f26693i.getVisibility() == 0) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (c5942i.f26696l.getVisibility() == 0) {
                z15 = true;
            } else {
                z15 = false;
            }
            viewFindViewById = window.findViewById(R.id.sem_divider2);
            if (viewFindViewById == null && ((z13 && z14) || (z13 && z15))) {
                i11 = 0;
                viewFindViewById.setVisibility(0);
            } else {
                i11 = 0;
            }
            viewFindViewById2 = window.findViewById(R.id.sem_divider1);
            if (viewFindViewById2 != null && z14 && z15) {
                viewFindViewById2.setVisibility(i11);
            }
            if (c5942i.f26681G != null && (viewGroup = (ViewGroup) viewGroupM13612c3.findViewById(R.id.buttonBarLayout)) != null) {
                c5942i.f26681G.accept(viewGroup);
            }
            if (c5942i.f26707w != null) {
                viewGroupM13612c.addView(c5942i.f26707w, 0, new ViewGroup.LayoutParams(-1, -2));
                window.findViewById(R.id.title_template).setVisibility(8);
                i12 = 8;
            } else {
                c5942i.f26704t = (ImageView) window.findViewById(android.R.id.icon);
                if (TextUtils.isEmpty(c5942i.f26688d) && c5942i.f26682H) {
                    TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                    c5942i.f26705u = textView2;
                    textView2.setText(c5942i.f26688d);
                    c5942i.m13613b(c5942i.f26705u, context.getResources().getDimensionPixelSize(R.dimen.sesl_dialog_title_text_size));
                    Drawable drawable = c5942i.f26703s;
                    if (drawable != null) {
                        c5942i.f26704t.setImageDrawable(drawable);
                        i12 = 8;
                    } else {
                        c5942i.f26705u.setPadding(c5942i.f26704t.getPaddingLeft(), c5942i.f26704t.getPaddingTop(), c5942i.f26704t.getPaddingRight(), c5942i.f26704t.getPaddingBottom());
                        i12 = 8;
                        c5942i.f26704t.setVisibility(8);
                    }
                } else {
                    i12 = 8;
                    window.findViewById(R.id.title_template).setVisibility(8);
                    c5942i.f26704t.setVisibility(8);
                    viewGroupM13612c.setVisibility(8);
                }
            }
            if (viewGroup2.getVisibility() != i12) {
                z16 = true;
            } else {
                z16 = false;
            }
            if (viewGroupM13612c != null || viewGroupM13612c.getVisibility() == i12) {
                i13 = 0;
            } else {
                i13 = 1;
            }
            if (viewGroupM13612c3.getVisibility() != i12) {
                z17 = true;
            } else {
                z17 = false;
            }
            if (viewFindViewById7 != 0 || viewFindViewById7.getVisibility() == i12) {
                z18 = false;
            } else {
                z18 = true;
            }
            if (viewFindViewById8 != null || viewFindViewById8.getVisibility() == i12) {
                z19 = false;
            } else {
                z19 = true;
            }
            view = c5942i.f26707w;
            if (view != null || view.getVisibility() == i12) {
                z21 = false;
            } else {
                z21 = true;
            }
            if ((!z16 && !z18 && !z19) || z21) {
                i14 = 0;
                viewFindViewById6.setPadding(0, 0, 0, 0);
            }
            if (z16 && z18 && !z19) {
                View viewFindViewById13 = viewFindViewById5.findViewById(R.id.title_template);
                int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.sesl_dialog_padding_horizontal);
                viewFindViewById13.setPadding(dimensionPixelSize2, i14, dimensionPixelSize2, i14);
            }
            dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.sesl_dialog_button_text_size);
            if (c5942i.f26693i.getVisibility() != 8) {
                i15 = 0;
                c5942i.f26693i.setTextSize(0, dimensionPixelSize);
                c5942i.m13613b(c5942i.f26693i, dimensionPixelSize);
            } else {
                i15 = 0;
            }
            if (c5942i.f26696l.getVisibility() != 8) {
                c5942i.f26696l.setTextSize(i15, dimensionPixelSize);
                c5942i.m13613b(c5942i.f26696l, dimensionPixelSize);
            }
            if (c5942i.f26699o.getVisibility() != 8) {
                c5942i.f26699o.setTextSize(i15, dimensionPixelSize);
                c5942i.m13613b(c5942i.f26699o, dimensionPixelSize);
            }
            if (viewFindViewById5.isInTouchMode()) {
                z22 = false;
            } else {
                if (!z16) {
                    viewGroup2 = viewGroupM13612c2;
                }
                if (viewGroup2.requestFocus()) {
                    z22 = false;
                } else {
                    alertController$RecycleListView3 = c5942i.f26690f;
                    if (alertController$RecycleListView3 != null) {
                        z22 = false;
                        alertController$RecycleListView3.setSelection(0);
                    } else {
                        z22 = false;
                        if (c5942i.f26693i.getVisibility() == 0) {
                            c5942i.f26693i.requestFocus();
                        } else if (c5942i.f26696l.getVisibility() == 0) {
                            c5942i.f26696l.requestFocus();
                        } else if (c5942i.f26699o.getVisibility() == 0) {
                            c5942i.f26699o.requestFocus();
                        }
                    }
                }
            }
            if (i13 != 0 && (nestedScrollView = c5942i.f26702r) != null) {
                nestedScrollView.setClipToPadding(true);
            }
            alertController$RecycleListView = c5942i.f26690f;
            if (alertController$RecycleListView != null && (!z17 || i13 == 0)) {
                int paddingLeft = alertController$RecycleListView.getPaddingLeft();
                if (i13 != 0) {
                    paddingTop = alertController$RecycleListView.getPaddingTop();
                } else {
                    paddingTop = alertController$RecycleListView.f854a;
                }
                int paddingRight = alertController$RecycleListView.getPaddingRight();
                if (z17) {
                    paddingBottom = alertController$RecycleListView.getPaddingBottom();
                } else {
                    paddingBottom = alertController$RecycleListView.f855b;
                }
                alertController$RecycleListView.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
            }
            if (!z16) {
                view2 = c5942i.f26690f;
                if (view2 == null) {
                    view2 = c5942i.f26702r;
                }
                if (view2 != null) {
                    if (z17) {
                        r16 = 2;
                    } else {
                        r16 = z22;
                    }
                    viewFindViewById3 = window.findViewById(R.id.scrollIndicatorUp);
                    viewFindViewById4 = window.findViewById(R.id.scrollIndicatorDown);
                    WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                    AbstractC3883i0.m11291b(view2, i13 | r16, 3);
                    if (viewFindViewById3 != null) {
                        viewGroupM13612c2.removeView(viewFindViewById3);
                    }
                    if (viewFindViewById4 != null) {
                        viewGroupM13612c2.removeView(viewFindViewById4);
                    }
                }
            }
            alertController$RecycleListView2 = c5942i.f26690f;
            if (alertController$RecycleListView2 != null || (listAdapter = c5942i.f26708x) == null) {
                z23 = true;
            } else {
                alertController$RecycleListView2.setAdapter(listAdapter);
                Method methodM21105d = AbstractC11804m6.m21105d(AdapterView.class, "hidden_semSetBottomColor", Integer.TYPE);
                if (methodM21105d != null) {
                    AbstractC11804m6.m21109h(alertController$RecycleListView2, methodM21105d, 0);
                }
                int i17 = c5942i.f26709y;
                if (i17 > -1) {
                    z23 = true;
                    alertController$RecycleListView2.setItemChecked(i17, true);
                    alertController$RecycleListView2.setSelectionFromTop(i17, context.getResources().getDimensionPixelSize(R.dimen.sesl_select_dialog_padding_top));
                } else {
                    z23 = true;
                }
            }
            if (Build.VERSION.SDK_INT >= 36) {
                strM21123a = AbstractC11818n8.m21123a("SEC_FLOATING_FEATURE_GRAPHICS_SUPPORT_3D_SURFACE_TRANSITION_FLAG");
                if (strM21123a == null) {
                    strM21123a = "FALSE";
                }
                boolean zM21089a = AbstractC11782k8.m21089a(context);
                boolean zM21090b = AbstractC11782k8.m21090b(context);
                if (z16) {
                    z24 = c5942i.f26679E;
                } else {
                    z24 = z23;
                }
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.sesl_dialog_inset_background, context.getTheme());
                decorView = window.getDecorView();
                if (decorView != null && decorView.getBackground() != null && drawable2.getConstantState() != null && !drawable2.getConstantState().equals(decorView.getBackground().getConstantState())) {
                    z23 = z22;
                }
                if ("FALSE".equalsIgnoreCase(strM21123a) && z24 && !zM21090b && z23) {
                    if (viewFindViewById6 != null && viewFindViewById6.getBackground() == null && !zM21089a) {
                        viewFindViewById6.setBackground(context.getDrawable(R.drawable.sesl_dialog_middle_panel_background));
                    }
                    float dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.sesl_dialog_background_corner_radius);
                    AbstractC3904q.m11329b(viewFindViewById5, 0, zM21089a ? new C3902p(270, 0.35f, 25.0f, 15.0f, 235.0f, 204.9f, 250.8f) : new C3902p(270, 0.35f, -15.0f, 0.0f, 235.0f, 35.8f, 91.9f), Integer.valueOf(context.getColor(R.color.sesl_dialog_blur_background_color)), Float.valueOf(dimensionPixelSize3), 0);
                    AbstractC12614rd.m22143a(viewFindViewById5, context, dimensionPixelSize3, zM21089a);
                    return;
                }
                return;
            }
        }
        z9 = true;
        typedValue = new TypedValue();
        context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, z9);
        if (typedValue.resourceId > 0) {
            color = context.getResources().getColor(typedValue.resourceId);
        } else {
            color = -1;
        }
        Button button7 = (Button) viewGroupM13612c3.findViewById(android.R.id.button1);
        c5942i.f26693i = button7;
        button7.setOnClickListener(viewOnClickListenerC5926a);
        if (typedValue.resourceId > 0) {
            AbstractC12703wc.m22212b(c5942i.f26693i, z11, color);
        } else {
            AbstractC12703wc.m22211a(c5942i.f26693i, z11);
        }
        if (TextUtils.isEmpty(c5942i.f26694j)) {
            c5942i.f26693i.setVisibility(8);
            z12 = false;
        } else {
            c5942i.f26693i.setText(c5942i.f26694j);
            c5942i.f26693i.setVisibility(0);
            z12 = true;
        }
        Button button8 = (Button) viewGroupM13612c3.findViewById(android.R.id.button2);
        c5942i.f26696l = button8;
        button8.setOnClickListener(viewOnClickListenerC5926a);
        if (typedValue.resourceId > 0) {
            AbstractC12703wc.m22212b(c5942i.f26696l, z11, color);
        } else {
            AbstractC12703wc.m22211a(c5942i.f26696l, z11);
        }
        if (TextUtils.isEmpty(c5942i.f26697m)) {
            c5942i.f26696l.setVisibility(8);
            r11 = z12;
        } else {
            c5942i.f26696l.setText(c5942i.f26697m);
            c5942i.f26696l.setVisibility(0);
            r11 = (z12 ? 1 : 0) | 2;
        }
        Button button9 = (Button) viewGroupM13612c3.findViewById(android.R.id.button3);
        c5942i.f26699o = button9;
        button9.setOnClickListener(viewOnClickListenerC5926a);
        if (typedValue.resourceId > 0) {
            AbstractC12703wc.m22212b(c5942i.f26699o, z11, color);
        } else {
            AbstractC12703wc.m22211a(c5942i.f26699o, z11);
        }
        if (TextUtils.isEmpty(c5942i.f26700p)) {
            c5942i.f26699o.setVisibility(8);
            r12 = r11;
        } else {
            c5942i.f26699o.setText(c5942i.f26700p);
            c5942i.f26699o.setVisibility(0);
            r12 = (r11 == true ? 1 : 0) | 4;
        }
        typedValue2 = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue2, true);
        if (typedValue2.data == 0) {
            if (r12 == 1) {
                Button button10 = c5942i.f26693i;
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) button10.getLayoutParams();
                layoutParams4.gravity = 1;
                layoutParams4.weight = 0.5f;
                button10.setLayoutParams(layoutParams4);
            } else if (r12 == 2) {
                Button button11 = c5942i.f26696l;
                LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) button11.getLayoutParams();
                layoutParams5.gravity = 1;
                layoutParams5.weight = 0.5f;
                button11.setLayoutParams(layoutParams5);
            } else if (r12 == 4) {
                Button button12 = c5942i.f26699o;
                LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) button12.getLayoutParams();
                layoutParams6.gravity = 1;
                layoutParams6.weight = 0.5f;
                button12.setLayoutParams(layoutParams6);
            }
        }
        if (r12 == 0) {
            viewGroupM13612c3.setVisibility(8);
        }
        if (c5942i.f26699o.getVisibility() == 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (c5942i.f26693i.getVisibility() == 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (c5942i.f26696l.getVisibility() == 0) {
            z15 = true;
        } else {
            z15 = false;
        }
        viewFindViewById = window.findViewById(R.id.sem_divider2);
        if (viewFindViewById == null) {
            i11 = 0;
        } else {
            i11 = 0;
        }
        viewFindViewById2 = window.findViewById(R.id.sem_divider1);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(i11);
        }
        if (c5942i.f26681G != null) {
            c5942i.f26681G.accept(viewGroup);
        }
        if (c5942i.f26707w != null) {
            viewGroupM13612c.addView(c5942i.f26707w, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
            i12 = 8;
        } else {
            c5942i.f26704t = (ImageView) window.findViewById(android.R.id.icon);
            if (TextUtils.isEmpty(c5942i.f26688d)) {
                i12 = 8;
                window.findViewById(R.id.title_template).setVisibility(8);
                c5942i.f26704t.setVisibility(8);
                viewGroupM13612c.setVisibility(8);
            } else {
                i12 = 8;
                window.findViewById(R.id.title_template).setVisibility(8);
                c5942i.f26704t.setVisibility(8);
                viewGroupM13612c.setVisibility(8);
            }
        }
        if (viewGroup2.getVisibility() != i12) {
            z16 = true;
        } else {
            z16 = false;
        }
        if (viewGroupM13612c != null) {
            i13 = 0;
        } else {
            i13 = 0;
        }
        if (viewGroupM13612c3.getVisibility() != i12) {
            z17 = true;
        } else {
            z17 = false;
        }
        if (viewFindViewById7 != 0) {
            z18 = false;
        } else {
            z18 = false;
        }
        if (viewFindViewById8 != null) {
            z19 = false;
        } else {
            z19 = false;
        }
        view = c5942i.f26707w;
        if (view != null) {
            z21 = false;
        } else {
            z21 = false;
        }
        i14 = !z16 ? 0 : 0;
        if (z16) {
            View viewFindViewById14 = viewFindViewById5.findViewById(R.id.title_template);
            int dimensionPixelSize4 = context.getResources().getDimensionPixelSize(R.dimen.sesl_dialog_padding_horizontal);
            viewFindViewById14.setPadding(dimensionPixelSize4, i14, dimensionPixelSize4, i14);
        }
        dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.sesl_dialog_button_text_size);
        if (c5942i.f26693i.getVisibility() != 8) {
            i15 = 0;
            c5942i.f26693i.setTextSize(0, dimensionPixelSize);
            c5942i.m13613b(c5942i.f26693i, dimensionPixelSize);
        } else {
            i15 = 0;
        }
        if (c5942i.f26696l.getVisibility() != 8) {
            c5942i.f26696l.setTextSize(i15, dimensionPixelSize);
            c5942i.m13613b(c5942i.f26696l, dimensionPixelSize);
        }
        if (c5942i.f26699o.getVisibility() != 8) {
            c5942i.f26699o.setTextSize(i15, dimensionPixelSize);
            c5942i.m13613b(c5942i.f26699o, dimensionPixelSize);
        }
        if (viewFindViewById5.isInTouchMode()) {
            z22 = false;
        } else {
            if (!z16) {
                viewGroup2 = viewGroupM13612c2;
            }
            if (viewGroup2.requestFocus()) {
                z22 = false;
            } else {
                alertController$RecycleListView3 = c5942i.f26690f;
                if (alertController$RecycleListView3 != null) {
                    z22 = false;
                    alertController$RecycleListView3.setSelection(0);
                } else {
                    z22 = false;
                    if (c5942i.f26693i.getVisibility() == 0) {
                        c5942i.f26693i.requestFocus();
                    } else if (c5942i.f26696l.getVisibility() == 0) {
                        c5942i.f26696l.requestFocus();
                    } else if (c5942i.f26699o.getVisibility() == 0) {
                        c5942i.f26699o.requestFocus();
                    }
                }
            }
        }
        if (i13 != 0) {
            nestedScrollView.setClipToPadding(true);
        }
        alertController$RecycleListView = c5942i.f26690f;
        if (alertController$RecycleListView != null) {
            int paddingLeft2 = alertController$RecycleListView.getPaddingLeft();
            if (i13 != 0) {
                paddingTop = alertController$RecycleListView.getPaddingTop();
            } else {
                paddingTop = alertController$RecycleListView.f854a;
            }
            int paddingRight2 = alertController$RecycleListView.getPaddingRight();
            if (z17) {
                paddingBottom = alertController$RecycleListView.getPaddingBottom();
            } else {
                paddingBottom = alertController$RecycleListView.f855b;
            }
            alertController$RecycleListView.setPadding(paddingLeft2, paddingTop, paddingRight2, paddingBottom);
        }
        if (!z16) {
            view2 = c5942i.f26690f;
            if (view2 == null) {
                view2 = c5942i.f26702r;
            }
            if (view2 != null) {
                if (z17) {
                    r16 = 2;
                } else {
                    r16 = z22;
                }
                viewFindViewById3 = window.findViewById(R.id.scrollIndicatorUp);
                viewFindViewById4 = window.findViewById(R.id.scrollIndicatorDown);
                WeakHashMap weakHashMap2 = AbstractC3898n0.f20462a;
                AbstractC3883i0.m11291b(view2, i13 | r16, 3);
                if (viewFindViewById3 != null) {
                    viewGroupM13612c2.removeView(viewFindViewById3);
                }
                if (viewFindViewById4 != null) {
                    viewGroupM13612c2.removeView(viewFindViewById4);
                }
            }
        }
        alertController$RecycleListView2 = c5942i.f26690f;
        if (alertController$RecycleListView2 != null) {
            z23 = true;
        } else {
            z23 = true;
        }
        if (Build.VERSION.SDK_INT >= 36) {
            strM21123a = AbstractC11818n8.m21123a("SEC_FLOATING_FEATURE_GRAPHICS_SUPPORT_3D_SURFACE_TRANSITION_FLAG");
            if (strM21123a == null) {
                strM21123a = "FALSE";
            }
            boolean zM21089a2 = AbstractC11782k8.m21089a(context);
            boolean zM21090b2 = AbstractC11782k8.m21090b(context);
            if (z16) {
                z24 = c5942i.f26679E;
            } else {
                z24 = z23;
            }
            Drawable drawable3 = context.getResources().getDrawable(R.drawable.sesl_dialog_inset_background, context.getTheme());
            decorView = window.getDecorView();
            if (decorView != null) {
                z23 = z22;
            }
            if ("FALSE".equalsIgnoreCase(strM21123a)) {
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m13642e();
        View decorView = getWindow() != null ? getWindow().getDecorView() : null;
        if (decorView != null) {
            Animator animator = (Animator) AbstractC3910t.f20490c.remove(decorView);
            if (animator != null) {
                animator.cancel();
            }
            decorView.setTranslationX(0.0f);
            decorView.setTranslationY(0.0f);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f26732a.f26702r;
        if (nestedScrollView == null || !nestedScrollView.executeKeyEvent(keyEvent)) {
            return super.onKeyDown(i11, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i11, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f26732a.f26702r;
        if (nestedScrollView == null || !nestedScrollView.executeKeyEvent(keyEvent)) {
            return super.onKeyUp(i11, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z9) {
        super.setCancelable(z9);
        this.f26734c = z9;
        m13642e();
    }

    @Override // p228j.AbstractDialogC5941h0, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        C5942i c5942i = this.f26732a;
        c5942i.f26688d = charSequence;
        TextView textView = c5942i.f26705u;
        if (textView != null) {
            textView.setText(charSequence);
        }
        c5942i.f26687c.setTitle(charSequence);
    }
}
