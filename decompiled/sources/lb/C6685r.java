package lb;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.Filterable;
import android.widget.ListAdapter;
import com.google.android.material.textfield.TextInputLayout;
import com.samsung.android.app.smartcapture.R;
import java.util.List;
import java.util.Locale;
import p089da.AbstractC3985a;
import p191hb.C5377i;
import p320nb.AbstractC7520a;
import p420ra.AbstractC8939k;
import p474u9.AbstractC10248r8;
import p491v.C10499b0;
import p491v.C10571p;
import p491v.C10618y1;

/* JADX INFO: renamed from: lb.r */
/* JADX INFO: loaded from: classes.dex */
public final class C6685r extends C10571p {

    /* JADX INFO: renamed from: H */
    public final float f29210H;

    /* JADX INFO: renamed from: L */
    public ColorStateList f29211L;

    /* JADX INFO: renamed from: M */
    public int f29212M;

    /* JADX INFO: renamed from: Q */
    public ColorStateList f29213Q;

    /* JADX INFO: renamed from: d */
    public final C10618y1 f29214d;

    /* JADX INFO: renamed from: e */
    public final AccessibilityManager f29215e;

    /* JADX INFO: renamed from: f */
    public final Rect f29216f;

    /* JADX INFO: renamed from: s */
    public final int f29217s;

    public C6685r(Context context, AttributeSet attributeSet) {
        super(AbstractC7520a.m16047a(context, attributeSet, R.attr.autoCompleteTextViewStyle, 0), attributeSet, R.attr.autoCompleteTextViewStyle);
        this.f29216f = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayM18235e = AbstractC8939k.m18235e(context2, attributeSet, AbstractC3985a.f20727l, R.attr.autoCompleteTextViewStyle, R.style.Widget_AppCompat_AutoCompleteTextView, new int[0]);
        if (typedArrayM18235e.hasValue(0) && typedArrayM18235e.getInt(0, 0) == 0) {
            setKeyListener(null);
        }
        this.f29217s = typedArrayM18235e.getResourceId(3, R.layout.mtrl_auto_complete_simple_item);
        this.f29210H = typedArrayM18235e.getDimensionPixelOffset(1, R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
        if (typedArrayM18235e.hasValue(2)) {
            this.f29211L = ColorStateList.valueOf(typedArrayM18235e.getColor(2, 0));
        }
        this.f29212M = typedArrayM18235e.getColor(4, 0);
        this.f29213Q = AbstractC10248r8.m19518a(context2, typedArrayM18235e, 5);
        this.f29215e = (AccessibilityManager) context2.getSystemService("accessibility");
        C10618y1 c10618y1 = new C10618y1(context2, null, R.attr.listPopupWindowStyle, 0);
        this.f29214d = c10618y1;
        c10618y1.f42405q2 = true;
        C10499b0 c10499b0 = c10618y1.f42406r2;
        c10499b0.setFocusable(true);
        c10618y1.f42386V1 = this;
        c10499b0.setInputMethodMode(2);
        c10618y1.mo19820n(getAdapter());
        c10618y1.f42396h2 = new C6683p(this);
        if (typedArrayM18235e.hasValue(6)) {
            setSimpleItems(typedArrayM18235e.getResourceId(6, 0));
        }
        typedArrayM18235e.recycle();
    }

    /* JADX INFO: renamed from: b */
    public final TextInputLayout m14811b() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m14812c() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = this.f29215e;
        if (accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled()) {
            return true;
        }
        if (accessibilityManager == null || !accessibilityManager.isEnabled() || (enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(16)) == null) {
            return false;
        }
        for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
            if (accessibilityServiceInfo.getSettingsActivityName() != null && accessibilityServiceInfo.getSettingsActivityName().contains("SwitchAccess")) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.AutoCompleteTextView
    public final void dismissDropDown() {
        if (m14812c()) {
            this.f29214d.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.f29211L;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayoutM14811b = m14811b();
        return (textInputLayoutM14811b == null || !textInputLayoutM14811b.f7255A2) ? super.getHint() : textInputLayoutM14811b.getHint();
    }

    public float getPopupElevation() {
        return this.f29210H;
    }

    public int getSimpleItemSelectedColor() {
        return this.f29212M;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f29213Q;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutM14811b = m14811b();
        if (textInputLayoutM14811b != null && textInputLayoutM14811b.f7255A2 && super.getHint() == null) {
            String str = Build.MANUFACTURER;
            if ((str != null ? str.toLowerCase(Locale.ENGLISH) : "").equals("meizu")) {
                setHint("");
            }
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f29214d.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE) {
            int measuredWidth = getMeasuredWidth();
            ListAdapter adapter = getAdapter();
            TextInputLayout textInputLayoutM14811b = m14811b();
            int measuredWidth2 = 0;
            if (adapter != null && textInputLayoutM14811b != null) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
                C10618y1 c10618y1 = this.f29214d;
                int iMin = Math.min(adapter.getCount(), Math.max(0, !c10618y1.f42406r2.isShowing() ? -1 : c10618y1.f42392c.getSelectedItemPosition()) + 15);
                View view = null;
                int iMax = 0;
                for (int iMax2 = Math.max(0, iMin - 15); iMax2 < iMin; iMax2++) {
                    int itemViewType = adapter.getItemViewType(iMax2);
                    if (itemViewType != measuredWidth2) {
                        view = null;
                        measuredWidth2 = itemViewType;
                    }
                    view = adapter.getView(iMax2, view, textInputLayoutM14811b);
                    if (view.getLayoutParams() == null) {
                        view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    iMax = Math.max(iMax, view.getMeasuredWidth());
                }
                Drawable background = c10618y1.f42406r2.getBackground();
                if (background != null) {
                    Rect rect = this.f29216f;
                    background.getPadding(rect);
                    iMax += rect.left + rect.right;
                }
                measuredWidth2 = textInputLayoutM14811b.getEndIconView().getMeasuredWidth() + iMax;
            }
            setMeasuredDimension(Math.min(Math.max(measuredWidth, measuredWidth2), View.MeasureSpec.getSize(i11)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z9) {
        if (m14812c()) {
            return;
        }
        super.onWindowFocusChanged(z9);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t5) {
        super.setAdapter(t5);
        this.f29214d.mo19820n(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        C10618y1 c10618y1 = this.f29214d;
        if (c10618y1 != null) {
            c10618y1.m19918g(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i11) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i11));
    }

    public void setDropDownBackgroundTintList(ColorStateList colorStateList) {
        this.f29211L = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof C5377i) {
            ((C5377i) dropDownBackground).m12882j(this.f29211L);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f29214d.f42397i2 = getOnItemSelectedListener();
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i11) {
        super.setRawInputType(i11);
        TextInputLayout textInputLayoutM14811b = m14811b();
        if (textInputLayoutM14811b != null) {
            textInputLayoutM14811b.m3784u();
        }
    }

    public void setSimpleItemSelectedColor(int i11) {
        this.f29212M = i11;
        if (getAdapter() instanceof C6684q) {
            ((C6684q) getAdapter()).m14809a();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f29213Q = colorStateList;
        if (getAdapter() instanceof C6684q) {
            ((C6684q) getAdapter()).m14809a();
        }
    }

    public void setSimpleItems(int i11) {
        setSimpleItems(getResources().getStringArray(i11));
    }

    @Override // android.widget.AutoCompleteTextView
    public final void showDropDown() {
        if (m14812c()) {
            this.f29214d.show();
        } else {
            super.showDropDown();
        }
    }

    public void setSimpleItems(String[] strArr) {
        setAdapter(new C6684q(this, getContext(), this.f29217s, strArr));
    }
}
