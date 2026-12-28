package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SeslDropDownItemTextView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.text.NumberFormat;
import java.util.Locale;
import p179h.AbstractC5200a;
import p306m8.C7238b;
import p464u.C9949m;
import p464u.InterfaceC9960x;
import p464u.MenuC9947k;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements InterfaceC9960x, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: H */
    public ImageView f885H;

    /* JADX INFO: renamed from: L */
    public LinearLayout f886L;

    /* JADX INFO: renamed from: M */
    public final Drawable f887M;

    /* JADX INFO: renamed from: Q */
    public final int f888Q;

    /* JADX INFO: renamed from: V1 */
    public final Context f889V1;

    /* JADX INFO: renamed from: a */
    public C9949m f890a;

    /* JADX INFO: renamed from: b */
    public ImageView f891b;

    /* JADX INFO: renamed from: c */
    public RadioButton f892c;

    /* JADX INFO: renamed from: d */
    public TextView f893d;

    /* JADX INFO: renamed from: e */
    public CheckBox f894e;

    /* JADX INFO: renamed from: f */
    public TextView f895f;

    /* JADX INFO: renamed from: h2 */
    public boolean f896h2;

    /* JADX INFO: renamed from: i2 */
    public final Drawable f897i2;

    /* JADX INFO: renamed from: j2 */
    public final boolean f898j2;

    /* JADX INFO: renamed from: k2 */
    public LayoutInflater f899k2;

    /* JADX INFO: renamed from: l2 */
    public boolean f900l2;

    /* JADX INFO: renamed from: m2 */
    public final NumberFormat f901m2;

    /* JADX INFO: renamed from: n2 */
    public TextView f902n2;

    /* JADX INFO: renamed from: o2 */
    public boolean f903o2;

    /* JADX INFO: renamed from: p2 */
    public SeslDropDownItemTextView f904p2;

    /* JADX INFO: renamed from: q2 */
    public LinearLayout f905q2;

    /* JADX INFO: renamed from: r2 */
    public ImageView f906r2;

    /* JADX INFO: renamed from: s */
    public ImageView f907s;

    /* JADX INFO: renamed from: s2 */
    public TextView f908s2;

    /* JADX INFO: renamed from: t2 */
    public boolean f909t2;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listMenuViewStyle);
    }

    private LayoutInflater getInflater() {
        if (this.f899k2 == null) {
            this.f899k2 = LayoutInflater.from(getContext());
        }
        return this.f899k2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00ba  */
    private void setBadgeText(String str) {
        int dimensionPixelSize;
        if (this.f902n2 == null) {
            this.f902n2 = (TextView) findViewById(R.id.menu_badge);
        }
        if (this.f902n2 == null) {
            Log.i("ListMenuItemView", "SUB_MENU_ITEM_LAYOUT case, mBadgeView is null");
            return;
        }
        if (this.f905q2 == null) {
            Log.i("ListMenuItemView", "mTitleParent is null");
            return;
        }
        Resources resources = getResources();
        float dimension = resources.getDimension(R.dimen.sesl_badge_additional_width);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f902n2.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f905q2.getLayoutParams();
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.sesl_menu_item_badge_size);
        this.f902n2.setText((CharSequence) null);
        layoutParams.width = dimensionPixelSize2;
        layoutParams.height = dimensionPixelSize2;
        layoutParams.topMargin = 0;
        layoutParams.removeRule(15);
        layoutParams2.width = -2;
        if (str != null) {
            try {
                Integer.parseInt(str);
                String str2 = this.f901m2.format(Math.min(Integer.parseInt(str), 99));
                int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.sesl_menu_item_badge_text_size);
                TextView textView = this.f902n2;
                float f11 = getResources().getConfiguration().fontScale;
                if (f11 > 1.2f) {
                    textView.setTextSize(0, (dimensionPixelSize3 / f11) * 1.2f);
                }
                this.f902n2.setText(str2);
                int length = (int) ((str2.length() * dimension) + resources.getDimension(R.dimen.sesl_badge_default_width));
                int dimension2 = (int) (resources.getDimension(R.dimen.sesl_badge_default_width) + dimension);
                layoutParams.width = length;
                layoutParams.height = dimension2;
                layoutParams.addRule(15, -1);
                layoutParams2.width = -1;
            } catch (NumberFormatException unused) {
                if (str != null) {
                    layoutParams.topMargin = (int) resources.getDimension(R.dimen.sesl_list_menu_item_dot_badge_top_margin);
                }
            }
        } else if (str != null) {
            layoutParams.topMargin = (int) resources.getDimension(R.dimen.sesl_list_menu_item_dot_badge_top_margin);
        }
        if (str != null) {
            dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.sesl_list_menu_item_dot_badge_end_margin) + layoutParams.width;
        } else {
            dimensionPixelSize = 0;
        }
        this.f905q2.setLayoutParams(layoutParams2);
        LinearLayout linearLayout = this.f905q2;
        linearLayout.setPaddingRelative(linearLayout.getPaddingStart(), this.f905q2.getPaddingTop(), dimensionPixelSize, this.f905q2.getPaddingBottom());
        this.f902n2.setLayoutParams(layoutParams);
        this.f902n2.setVisibility(str == null ? 8 : 0);
    }

    private void setSubMenuArrowVisible(boolean z9) {
        ImageView imageView = this.f907s;
        if (imageView == null || this.f903o2) {
            return;
        }
        if (this.f909t2) {
            imageView.setImageResource(R.drawable.sesl_popup_menu_submenu_arrow);
        }
        this.f907s.setVisibility(z9 && !this.f890a.isCheckable() ? 0 : 8);
    }

    private void setTrailingText(CharSequence charSequence) {
        TextView textView;
        if (this.f908s2 == null) {
            return;
        }
        boolean z9 = (TextUtils.isEmpty(charSequence) || this.f890a.isCheckable() || this.f890a.hasSubMenu()) ? false : true;
        TextView textView2 = this.f908s2;
        if (!z9) {
            charSequence = null;
        }
        textView2.setText(charSequence);
        this.f908s2.setVisibility(z9 ? 0 : 8);
        if (!z9 || (textView = this.f895f) == null) {
            return;
        }
        textView.setVisibility(8);
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f885H;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f885H.getLayoutParams();
        rect.top = this.f885H.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    @Override // p464u.InterfaceC9960x
    /* JADX INFO: renamed from: c */
    public final void mo623c(C9949m c9949m) {
        boolean z9;
        int i11;
        String string;
        boolean z11;
        this.f890a = c9949m;
        boolean zIsVisible = c9949m.isVisible();
        MenuC9947k menuC9947k = c9949m.f40776n;
        setVisibility(zIsVisible ? 0 : 8);
        setTitle(c9949m.f40767e);
        setCheckable(c9949m.isCheckable());
        if (menuC9947k.mo19216o()) {
            if ((menuC9947k.mo19215n() ? c9949m.f40772j : c9949m.f40770h) != 0) {
                z9 = true;
            } else {
                z9 = false;
            }
        } else {
            z9 = false;
        }
        menuC9947k.mo19215n();
        if (!this.f903o2) {
            if (z9) {
                C9949m c9949m2 = this.f890a;
                MenuC9947k menuC9947k2 = c9949m2.f40776n;
                if (menuC9947k2.mo19216o()) {
                    if ((menuC9947k2.mo19215n() ? c9949m2.f40772j : c9949m2.f40770h) != 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                } else {
                    z11 = false;
                }
                i11 = z11 ? 0 : 8;
            }
            if (i11 == 0) {
                TextView textView = this.f895f;
                C9949m c9949m3 = this.f890a;
                MenuC9947k menuC9947k3 = c9949m3.f40776n;
                Context context = menuC9947k3.f40732a;
                char c11 = menuC9947k3.mo19215n() ? c9949m3.f40772j : c9949m3.f40770h;
                if (c11 == 0) {
                    string = "";
                } else {
                    Resources resources = context.getResources();
                    StringBuilder sb2 = new StringBuilder();
                    if (ViewConfiguration.get(context).hasPermanentMenuKey()) {
                        sb2.append(resources.getString(R.string.abc_prepend_shortcut_label));
                    }
                    int i12 = menuC9947k3.mo19215n() ? c9949m3.f40773k : c9949m3.f40771i;
                    C9949m.m19239d(i12, SpenSettingSelectionInfo.FIND_TYPE_LINK, resources.getString(R.string.abc_menu_meta_shortcut_label), sb2);
                    C9949m.m19239d(i12, SpenSettingSelectionInfo.FIND_TYPE_WEB, resources.getString(R.string.abc_menu_ctrl_shortcut_label), sb2);
                    C9949m.m19239d(i12, 2, resources.getString(R.string.abc_menu_alt_shortcut_label), sb2);
                    C9949m.m19239d(i12, 1, resources.getString(R.string.abc_menu_shift_shortcut_label), sb2);
                    C9949m.m19239d(i12, 4, resources.getString(R.string.abc_menu_sym_shortcut_label), sb2);
                    C9949m.m19239d(i12, 8, resources.getString(R.string.abc_menu_function_shortcut_label), sb2);
                    if (c11 == '\b') {
                        sb2.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                    } else if (c11 == '\n') {
                        sb2.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                    } else if (c11 != ' ') {
                        sb2.append(c11);
                    } else {
                        sb2.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                    }
                    string = sb2.toString();
                }
                textView.setText(string);
            }
            if (this.f895f.getVisibility() != i11) {
                this.f895f.setVisibility(i11);
            }
        }
        setIcon(c9949m.getIcon());
        setEnabled(c9949m.isEnabled());
        SeslDropDownItemTextView seslDropDownItemTextView = this.f904p2;
        if (seslDropDownItemTextView != null) {
            seslDropDownItemTextView.setEnabled(c9949m.isEnabled());
        }
        setSubMenuArrowVisible(c9949m.hasSubMenu());
        setTrailingText(c9949m.f40762D);
        setContentDescription(c9949m.f40779q);
        setBadgeText(null);
    }

    @Override // p464u.InterfaceC9960x
    public C9949m getItemData() {
        return this.f890a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f887M);
        SeslDropDownItemTextView seslDropDownItemTextView = (SeslDropDownItemTextView) findViewById(R.id.sub_menu_title);
        this.f904p2 = seslDropDownItemTextView;
        boolean z9 = seslDropDownItemTextView != null;
        this.f903o2 = z9;
        if (z9) {
            this.f906r2 = (ImageView) findViewById(R.id.sesl_icon);
            return;
        }
        TextView textView = (TextView) findViewById(R.id.title);
        this.f893d = textView;
        int i11 = this.f888Q;
        if (i11 != -1) {
            textView.setTextAppearance(this.f889V1, i11);
        }
        TextView textView2 = this.f893d;
        if (textView2 != null) {
            textView2.setSingleLine(false);
            this.f893d.setMaxLines(2);
        }
        this.f895f = (TextView) findViewById(R.id.shortcut);
        this.f908s2 = (TextView) findViewById(R.id.sesl_trailing_text);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f907s = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f897i2);
        }
        this.f885H = (ImageView) findViewById(R.id.group_divider);
        this.f886L = (LinearLayout) findViewById(R.id.content);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.title_parent);
        this.f905q2 = linearLayout;
        if (this.f908s2 != null && linearLayout != null) {
            View view = (View) linearLayout.getParent();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
            view.setLayoutParams(layoutParams);
        }
        this.f906r2 = (ImageView) findViewById(R.id.sesl_icon);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        TextView textView = this.f902n2;
        if (textView == null || textView.getVisibility() != 0 || this.f902n2.getWidth() <= 0) {
            return;
        }
        CharSequence charSequence = this.f890a.f40767e;
        if (!TextUtils.isEmpty(getContentDescription())) {
            accessibilityNodeInfo.setContentDescription(getContentDescription());
            return;
        }
        accessibilityNodeInfo.setContentDescription(((Object) charSequence) + " , " + getResources().getString(R.string.sesl_action_menu_overflow_badge_description));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i11, int i12) {
        if (this.f891b != null && this.f896h2 && !this.f903o2) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f891b.getLayoutParams();
            int i13 = layoutParams.height;
            if (i13 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i13;
            }
        }
        super.onMeasure(i11, i12);
    }

    public void setCheckable(boolean z9) {
        CompoundButton compoundButton;
        View view;
        if (!z9 && this.f892c == null && this.f894e == null) {
            return;
        }
        if (this.f903o2) {
            if (z9) {
                this.f904p2.setChecked(this.f890a.isChecked());
                return;
            }
            return;
        }
        if (this.f890a.m19242g()) {
            if (this.f892c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.sesl_list_menu_item_radio, (ViewGroup) this, false);
                this.f892c = radioButton;
                LinearLayout linearLayout = this.f886L;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f892c;
            view = this.f894e;
        } else {
            if (this.f894e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.sesl_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f894e = checkBox;
                LinearLayout linearLayout2 = this.f886L;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f894e;
            view = this.f892c;
        }
        if (z9) {
            compoundButton.setChecked(this.f890a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f894e;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f892c;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z9) {
        CompoundButton compoundButton;
        if (this.f903o2) {
            this.f904p2.setChecked(z9);
            return;
        }
        if (this.f890a.m19242g()) {
            if (this.f892c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.sesl_list_menu_item_radio, (ViewGroup) this, false);
                this.f892c = radioButton;
                LinearLayout linearLayout = this.f886L;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f892c;
        } else {
            if (this.f894e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.sesl_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f894e = checkBox;
                LinearLayout linearLayout2 = this.f886L;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f894e;
        }
        compoundButton.setChecked(z9);
    }

    public void setForceShowIcon(boolean z9) {
        this.f900l2 = z9;
        this.f896h2 = z9;
    }

    public void setGroupDividerEnabled(boolean z9) {
        ImageView imageView = this.f885H;
        if (imageView != null) {
            imageView.setVisibility((this.f898j2 || !z9) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f903o2) {
            return;
        }
        this.f890a.getClass();
        boolean z9 = this.f900l2;
        if (z9 || this.f896h2) {
            ImageView imageView = this.f891b;
            if (imageView == null && drawable == null && !this.f896h2) {
                return;
            }
            if (imageView == null && !this.f903o2) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f891b = imageView2;
                LinearLayout linearLayout = this.f886L;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            ImageView imageView3 = this.f906r2;
            if (imageView3 != null) {
                imageView3.setImageDrawable(null);
                this.f906r2.setVisibility(8);
            }
            if (drawable == null && !this.f896h2) {
                this.f891b.setVisibility(8);
                return;
            }
            ImageView imageView4 = this.f891b;
            if (!z9) {
                drawable = null;
            }
            imageView4.setImageDrawable(drawable);
            if (this.f891b.getVisibility() != 0) {
                this.f891b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (this.f903o2) {
            if (charSequence == null) {
                if (this.f904p2.getVisibility() != 8) {
                    this.f904p2.setVisibility(8);
                    return;
                }
                return;
            } else {
                this.f904p2.setText(charSequence);
                if (this.f904p2.getVisibility() != 0) {
                    this.f904p2.setVisibility(0);
                    return;
                }
                return;
            }
        }
        if (charSequence == null) {
            if (this.f893d.getVisibility() != 8) {
                this.f893d.setVisibility(8);
            }
        } else {
            this.f893d.setText(charSequence);
            if (this.f893d.getVisibility() != 0) {
                this.f893d.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet);
        this.f903o2 = false;
        C7238b c7238bM15540C = C7238b.m15540C(getContext(), attributeSet, AbstractC5200a.f24274r, i11);
        this.f887M = c7238bM15540C.m15566s(5);
        TypedArray typedArray = (TypedArray) c7238bM15540C.f30698c;
        this.f888Q = typedArray.getResourceId(1, -1);
        this.f896h2 = typedArray.getBoolean(7, false);
        this.f889V1 = context;
        this.f897i2 = c7238bM15540C.m15566s(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f898j2 = typedArrayObtainStyledAttributes.hasValue(0);
        c7238bM15540C.m15545F();
        typedArrayObtainStyledAttributes.recycle();
        this.f901m2 = NumberFormat.getInstance(Locale.getDefault());
    }
}
