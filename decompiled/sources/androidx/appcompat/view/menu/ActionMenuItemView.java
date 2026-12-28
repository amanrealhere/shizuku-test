package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.graphics.drawable.SeslRecoilDrawable;
import androidx.appcompat.widget.AppCompatTextView;
import com.samsung.android.app.smartcapture.R;
import java.util.WeakHashMap;
import p083d4.AbstractC3898n0;
import p179h.AbstractC5200a;
import p464u.AbstractC9938c;
import p464u.C9936b;
import p464u.C9949m;
import p464u.InterfaceC9946j;
import p464u.InterfaceC9960x;
import p464u.MenuC9947k;
import p491v.AbstractC10497a4;
import p491v.InterfaceC10556m;
import p545x9.AbstractC11782k8;
import p573y3.C12263a;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends AppCompatTextView implements InterfaceC9960x, View.OnClickListener, InterfaceC10556m, View.OnLongClickListener {

    /* JADX INFO: renamed from: H */
    public boolean f868H;

    /* JADX INFO: renamed from: L */
    public final int f869L;

    /* JADX INFO: renamed from: M */
    public int f870M;

    /* JADX INFO: renamed from: Q */
    public final int f871Q;

    /* JADX INFO: renamed from: V1 */
    public boolean f872V1;

    /* JADX INFO: renamed from: a */
    public C9949m f873a;

    /* JADX INFO: renamed from: b */
    public CharSequence f874b;

    /* JADX INFO: renamed from: c */
    public Drawable f875c;

    /* JADX INFO: renamed from: d */
    public InterfaceC9946j f876d;

    /* JADX INFO: renamed from: e */
    public C9936b f877e;

    /* JADX INFO: renamed from: f */
    public AbstractC9938c f878f;

    /* JADX INFO: renamed from: h2 */
    public final float f879h2;

    /* JADX INFO: renamed from: i2 */
    public final Drawable f880i2;

    /* JADX INFO: renamed from: j2 */
    public boolean f881j2;

    /* JADX INFO: renamed from: s */
    public boolean f882s;

    public ActionMenuItemView(Context context) {
        this(context, null);
    }

    @Override // p491v.InterfaceC10556m
    /* JADX INFO: renamed from: a */
    public final boolean mo621a() {
        return m624d();
    }

    @Override // p491v.InterfaceC10556m
    /* JADX INFO: renamed from: b */
    public final boolean mo622b() {
        return m624d() && this.f873a.getIcon() == null;
    }

    @Override // p464u.InterfaceC9960x
    /* JADX INFO: renamed from: c */
    public final void mo623c(C9949m c9949m) {
        if (this.f873a != c9949m && this.f881j2) {
            this.f881j2 = false;
            refreshDrawableState();
        }
        this.f873a = c9949m;
        setIcon(c9949m.getIcon());
        setTitle(c9949m.getTitleCondensed());
        setId(c9949m.f40763a);
        setVisibility(c9949m.isVisible() ? 0 : 8);
        setEnabled(c9949m.isEnabled());
        if (c9949m.hasSubMenu() && this.f877e == null) {
            this.f877e = new C9936b(this);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m624d() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final void m625e(int i11) {
        C12263a.m21801g(this);
        Drawable background = getBackground();
        if (background instanceof InsetDrawable) {
            background = ((InsetDrawable) background).getDrawable();
        }
        if (background instanceof SeslRecoilDrawable) {
            float dimension = getResources().getDimension(R.dimen.sesl_action_menu_item_text_ripple_radius);
            if (!m626f()) {
                C12263a.m21796b(this, dimension, getWidth(), getHeight(), i11);
            } else {
                int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.sesl_action_item_show_button_background_inset_vertical);
                C12263a.m21797c(this, dimension, i11, dimensionPixelSize, -i11, dimensionPixelSize);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m626f() {
        boolean z9 = true;
        boolean z11 = !TextUtils.isEmpty(this.f874b);
        if (this.f875c != null && ((this.f873a.f40787y & 4) != 4 || (!this.f882s && !this.f868H))) {
            z9 = false;
        }
        return z11 & z9;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m627g() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i11 = configuration.screenWidthDp;
        int i12 = configuration.screenHeightDp;
        if (i11 < 480) {
            return (i11 >= 640 && i12 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // p464u.InterfaceC9960x
    public C9949m getItemData() {
        return this.f873a;
    }

    /* JADX INFO: renamed from: h */
    public final void m628h() {
        boolean zM626f = m626f();
        setText(zM626f ? this.f874b : null);
        if (zM626f) {
            setBackgroundResource(AbstractC11782k8.m21089a(getContext()) ? R.drawable.sesl_action_bar_item_text_background_light : R.drawable.sesl_action_bar_item_text_background_dark);
        } else {
            setBackground(this.f880i2);
        }
        m625e(0);
        CharSequence charSequence = this.f873a.f40779q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(zM626f ? null : this.f873a.f40767e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f873a.f40780r;
        if (TextUtils.isEmpty(charSequence2)) {
            AbstractC10497a4.m19792a(this, zM626f ? null : this.f873a.f40767e);
        } else {
            AbstractC10497a4.m19792a(this, charSequence2);
        }
        float f11 = this.f879h2;
        if (f11 > 0.0f) {
            setTextSize(1, f11 * Math.min(getResources().getConfiguration().fontScale, 1.2f));
        }
        setText(zM626f ? this.f874b : null);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC9946j interfaceC9946j = this.f876d;
        if (interfaceC9946j != null) {
            interfaceC9946j.mo630b(this.f873a);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f882s = m627g();
        m628h();
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i11) {
        return !this.f881j2 ? super.onCreateDrawableState(i11) : View.mergeDrawableStates(super.onCreateDrawableState(i11 + 1), TextView.PRESSED_STATE_SET);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        return false;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i11, int i12) {
        int i13;
        boolean zM624d = m624d();
        if (zM624d && (i13 = this.f870M) >= 0) {
            super.setPadding(i13, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i11, i12);
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int measuredWidth = getMeasuredWidth();
        int i14 = this.f869L;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i14) : i14;
        if (mode != 1073741824 && i14 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i12);
        }
        if (zM624d || this.f875c == null) {
            return;
        }
        int measuredWidth2 = getMeasuredWidth();
        int iWidth = this.f875c.getBounds().width();
        if (this.f872V1) {
            return;
        }
        super.setPadding((measuredWidth2 - iWidth) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence contentDescription = getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            return;
        }
        accessibilityEvent.getText().add(contentDescription);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C9936b c9936b;
        if (this.f873a.hasSubMenu() && (c9936b = this.f877e) != null && c9936b.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean performLongClick() {
        if (this.f875c == null) {
            return true;
        }
        return super.performLongClick();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        super.setBackground(drawable);
    }

    public void setCheckable(boolean z9) {
    }

    public void setChecked(boolean z9) {
    }

    public void setExpandedFormat(boolean z9) {
        if (this.f868H != z9) {
            this.f868H = z9;
            C9949m c9949m = this.f873a;
            if (c9949m != null) {
                MenuC9947k menuC9947k = c9949m.f40776n;
                menuC9947k.f40742k = true;
                menuC9947k.m19231p(true);
            }
        }
    }

    @Override // android.widget.TextView
    public final boolean setFrame(int i11, int i12, int i13, int i14) {
        boolean frame = super.setFrame(i11, i12, i13, i14);
        Drawable background = getBackground();
        int i15 = 0;
        if (this.f872V1) {
            if (this.f875c != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int paddingLeft = (getPaddingLeft() - getPaddingRight()) / 2;
                background.setHotspotBounds(paddingLeft, 0, width + paddingLeft, height);
                i15 = paddingLeft;
            } else if (background != null) {
                background.setHotspotBounds(0, 0, getWidth(), getHeight());
            }
        }
        if (background != null) {
            m625e(i15);
        }
        return frame;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    public void setIcon(Drawable drawable) {
        this.f875c = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i11 = this.f871Q;
            if (intrinsicWidth > i11) {
                intrinsicHeight = (int) (intrinsicHeight * (i11 / intrinsicWidth));
                intrinsicWidth = i11;
            }
            if (intrinsicHeight > i11) {
                intrinsicWidth = (int) (intrinsicWidth * (i11 / intrinsicHeight));
            } else {
                i11 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i11);
        }
        setCompoundDrawables(drawable, null, null, null);
        if (m624d()) {
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            if (getLayoutDirection() == 1) {
                setCompoundDrawables(null, null, drawable, null);
            } else {
                setCompoundDrawables(drawable, null, null, null);
            }
        } else {
            setCompoundDrawables(drawable, null, null, null);
        }
        m628h();
    }

    public void setIsLastItem(boolean z9) {
    }

    public void setItemInvoker(InterfaceC9946j interfaceC9946j) {
        this.f876d = interfaceC9946j;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i11, int i12, int i13, int i14) {
        this.f870M = i11;
        super.setPadding(i11, i12, i13, i14);
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPaddingRelative(int i11, int i12, int i13, int i14) {
        this.f870M = i11;
        this.f872V1 = true;
        super.setPaddingRelative(i11, i12, i13, i14);
    }

    public void setPopupCallback(AbstractC9938c abstractC9938c) {
        this.f878f = abstractC9938c;
    }

    public void setTitle(CharSequence charSequence) {
        this.f874b = charSequence;
        setContentDescription(charSequence);
        m628h();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f872V1 = false;
        this.f879h2 = 0.0f;
        Resources resources = context.getResources();
        this.f882s = m627g();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC5200a.f24259c, i11, 0);
        this.f869L = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f871Q = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        setOnLongClickListener(this);
        this.f870M = -1;
        setSaveEnabled(false);
        Resources.Theme theme = context.getTheme();
        int[] iArr = AbstractC5200a.f24266j;
        TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(null, iArr, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(26, 0);
        typedArrayObtainStyledAttributes2.recycle();
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(resourceId, AbstractC5200a.f24252A);
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes3.peekValue(0);
        typedArrayObtainStyledAttributes3.recycle();
        if (typedValuePeekValue != null) {
            this.f879h2 = TypedValue.complexToFloat(typedValuePeekValue.data);
        }
        seslSetButtonShapeEnabled(true);
        TypedArray typedArrayObtainStyledAttributes4 = context.getTheme().obtainStyledAttributes(null, iArr, 0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes4.getResourceId(24, 0);
        typedArrayObtainStyledAttributes4.recycle();
        TypedArray typedArrayObtainStyledAttributes5 = context.getTheme().obtainStyledAttributes(resourceId2, new int[]{android.R.attr.background});
        this.f880i2 = typedArrayObtainStyledAttributes5.getDrawable(0);
        typedArrayObtainStyledAttributes5.recycle();
    }
}
