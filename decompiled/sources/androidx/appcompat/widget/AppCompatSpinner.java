package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.ThemedSpinnerAdapter;
import androidx.appcompat.graphics.drawable.SeslRecoilDrawable;
import com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.ViewTreeObserverOnGlobalLayoutListenerC3093a;
import p179h.AbstractC5200a;
import p306m8.C7238b;
import p449t.C9606d;
import p491v.AbstractC10527g0;
import p491v.AbstractC10570o3;
import p491v.C10522f0;
import p491v.C10537i0;
import p491v.C10547k0;
import p491v.C10552l0;
import p491v.C10576q;
import p491v.DialogInterfaceOnClickListenerC10532h0;
import p491v.InterfaceC10557m0;
import p522w9.AbstractC11227oc;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatSpinner extends Spinner {

    /* JADX INFO: renamed from: h2 */
    public static final int[] f1000h2 = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: H */
    public final Rect f1001H;

    /* JADX INFO: renamed from: L */
    public final int f1002L;

    /* JADX INFO: renamed from: M */
    public ViewTreeObserverOnGlobalLayoutListenerC3093a f1003M;

    /* JADX INFO: renamed from: Q */
    public ViewTreeObserverOnGlobalLayoutListenerC3093a f1004Q;

    /* JADX INFO: renamed from: V1 */
    public boolean f1005V1;

    /* JADX INFO: renamed from: a */
    public final C10576q f1006a;

    /* JADX INFO: renamed from: b */
    public final Context f1007b;

    /* JADX INFO: renamed from: c */
    public final C10522f0 f1008c;

    /* JADX INFO: renamed from: d */
    public SpinnerAdapter f1009d;

    /* JADX INFO: renamed from: e */
    public final boolean f1010e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC10557m0 f1011f;

    /* JADX INFO: renamed from: s */
    public int f1012s;

    public AppCompatSpinner(Context context) {
        this(context, (AttributeSet) null);
    }

    /* JADX INFO: renamed from: a */
    public final int m664a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i11 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i11) {
                view = null;
                i11 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        Rect rect = this.f1001H;
        drawable.getPadding(rect);
        return rect.left + rect.right + iMax2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C10576q c10576q = this.f1006a;
        if (c10576q != null) {
            c10576q.m19859a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        InterfaceC10557m0 interfaceC10557m0 = this.f1011f;
        return interfaceC10557m0 != null ? interfaceC10557m0.mo19810a() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        InterfaceC10557m0 interfaceC10557m0 = this.f1011f;
        return interfaceC10557m0 != null ? interfaceC10557m0.mo19819l() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f1011f != null ? this.f1012s : super.getDropDownWidth();
    }

    public final InterfaceC10557m0 getInternalPopup() {
        return this.f1011f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        InterfaceC10557m0 interfaceC10557m0 = this.f1011f;
        return interfaceC10557m0 != null ? interfaceC10557m0.mo19813e() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f1007b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        InterfaceC10557m0 interfaceC10557m0 = this.f1011f;
        return interfaceC10557m0 != null ? interfaceC10557m0.mo19812c() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C10576q c10576q = this.f1006a;
        if (c10576q != null) {
            return c10576q.m19860b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C10576q c10576q = this.f1006a;
        if (c10576q != null) {
            return c10576q.m19861c();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getBackground() instanceof SeslRecoilDrawable) {
            this.f1005V1 = true;
        }
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        super.onDetachedFromWindow();
        InterfaceC10557m0 interfaceC10557m0 = this.f1011f;
        if (interfaceC10557m0 != null && interfaceC10557m0.isShowing()) {
            interfaceC10557m0.dismiss();
        }
        if (this.f1003M != null && (viewTreeObserver2 = getViewTreeObserver()) != null && viewTreeObserver2.isAlive()) {
            viewTreeObserver2.removeOnGlobalLayoutListener(this.f1003M);
            this.f1003M = null;
        }
        if (this.f1004Q == null || (viewTreeObserver = getViewTreeObserver()) == null || !viewTreeObserver.isAlive()) {
            return;
        }
        viewTreeObserver.removeOnGlobalLayoutListener(this.f1004Q);
        this.f1004Q = null;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        View selectedView = getSelectedView();
        StringBuilder sb2 = new StringBuilder();
        if (selectedView instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) selectedView;
            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                View childAt = viewGroup.getChildAt(i11);
                if (childAt instanceof TextView) {
                    TextView textView = (TextView) childAt;
                    if (sb2.length() == 0) {
                        sb2 = new StringBuilder(textView.getText());
                    } else {
                        sb2.append(" ");
                        sb2.append(textView.getText());
                    }
                }
            }
        } else if (selectedView instanceof TextView) {
            sb2 = new StringBuilder(((TextView) selectedView).getText());
        }
        accessibilityNodeInfo.setContentDescription(sb2.toString());
        accessibilityNodeInfo.setClassName(Spinner.class.getName());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i11, int i12) {
        int iM664a;
        super.onMeasure(i11, i12);
        if (this.f1011f == null || View.MeasureSpec.getMode(i11) != Integer.MIN_VALUE) {
            return;
        }
        if (getSelectedItemPosition() <= -1 || getSelectedItemPosition() >= getAdapter().getCount()) {
            iM664a = m664a(getAdapter(), getBackground());
        } else {
            SpinnerAdapter adapter = getAdapter();
            Drawable background = getBackground();
            iM664a = 0;
            if (adapter != null) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                View view = adapter.getView(getSelectedItemPosition(), null, this);
                if (view.getLayoutParams() == null) {
                    view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                }
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                iM664a = view.getMeasuredWidth();
                if (background != null) {
                    Rect rect = this.f1001H;
                    background.getPadding(rect);
                    iM664a += rect.left + rect.right;
                }
            }
        }
        setMeasuredDimension(Math.min(iM664a, View.MeasureSpec.getSize(i11)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        C10552l0 c10552l0 = (C10552l0) parcelable;
        super.onRestoreInstanceState(c10552l0.getSuperState());
        if (c10552l0.f42141a && (viewTreeObserver = getViewTreeObserver()) != null && this.f1003M == null) {
            ViewTreeObserverOnGlobalLayoutListenerC3093a viewTreeObserverOnGlobalLayoutListenerC3093a = new ViewTreeObserverOnGlobalLayoutListenerC3093a(5, this);
            this.f1003M = viewTreeObserverOnGlobalLayoutListenerC3093a;
            viewTreeObserver.addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC3093a);
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        C10552l0 c10552l0 = new C10552l0(super.onSaveInstanceState());
        InterfaceC10557m0 interfaceC10557m0 = this.f1011f;
        c10552l0.f42141a = interfaceC10557m0 != null && interfaceC10557m0.isShowing();
        return c10552l0;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C10522f0 c10522f0 = this.f1008c;
        if (c10522f0 == null || !c10522f0.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        InterfaceC10557m0 interfaceC10557m0 = this.f1011f;
        if (interfaceC10557m0 == null) {
            return super.performClick();
        }
        playSoundEffect(0);
        if (interfaceC10557m0.isShowing()) {
            return true;
        }
        interfaceC10557m0.mo19818k(getTextDirection(), getTextAlignment());
        return true;
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (!this.f1005V1 || getStateListAnimator() == null) {
            return;
        }
        getStateListAnimator().jumpToCurrentState();
        this.f1005V1 = false;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C10576q c10576q = this.f1006a;
        if (c10576q != null) {
            c10576q.m19863e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i11) {
        super.setBackgroundResource(i11);
        C10576q c10576q = this.f1006a;
        if (c10576q != null) {
            c10576q.m19864f(i11);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i11) {
        InterfaceC10557m0 interfaceC10557m0 = this.f1011f;
        if (interfaceC10557m0 == null) {
            super.setDropDownHorizontalOffset(i11);
        } else {
            interfaceC10557m0.mo19817j(i11);
            interfaceC10557m0.mo19811b(i11);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i11) {
        InterfaceC10557m0 interfaceC10557m0 = this.f1011f;
        if (interfaceC10557m0 != null) {
            interfaceC10557m0.mo19816h(i11);
        } else {
            super.setDropDownVerticalOffset(i11);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i11) {
        if (this.f1011f != null) {
            this.f1012s = i11;
        } else {
            super.setDropDownWidth(i11);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        InterfaceC10557m0 interfaceC10557m0 = this.f1011f;
        if (interfaceC10557m0 != null) {
            interfaceC10557m0.mo19815g(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i11) {
        setPopupBackgroundDrawable(AbstractC11227oc.m20516a(getPopupContext(), i11));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        InterfaceC10557m0 interfaceC10557m0 = this.f1011f;
        if (interfaceC10557m0 != null) {
            interfaceC10557m0.mo19814f(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C10576q c10576q = this.f1006a;
        if (c10576q != null) {
            c10576q.m19866h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C10576q c10576q = this.f1006a;
        if (c10576q != null) {
            c10576q.m19867i(mode);
        }
    }

    public AppCompatSpinner(Context context, int i11) {
        this(context, null, com.samsung.android.app.smartcapture.R.attr.spinnerStyle, i11);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f1010e) {
            this.f1009d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        InterfaceC10557m0 interfaceC10557m0 = this.f1011f;
        if (interfaceC10557m0 != null) {
            Context context = this.f1007b;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            C10537i0 c10537i0 = new C10537i0();
            c10537i0.f42075a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                c10537i0.f42076b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                AbstractC10527g0.m19808a((ThemedSpinnerAdapter) spinnerAdapter, theme);
            }
            interfaceC10557m0.mo19820n(c10537i0);
        }
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.samsung.android.app.smartcapture.R.attr.spinnerStyle);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, -1);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i11, int i12) {
        this(context, attributeSet, i11, i12, null);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0078  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v7, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.view.View, androidx.appcompat.widget.AppCompatSpinner] */
    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i11, int i12, Resources.Theme theme) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] textArray;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, i11);
        this.f1001H = new Rect();
        AbstractC10570o3.m19855a(getContext(), this);
        int[] iArr = AbstractC5200a.f24281y;
        C7238b c7238bM15540C = C7238b.m15540C(context, attributeSet, iArr, i11);
        TypedArray typedArray = (TypedArray) c7238bM15540C.f30698c;
        this.f1006a = new C10576q(this);
        if (theme != null) {
            C9606d c9606d = new C9606d(context);
            c9606d.f39676b = theme;
            this.f1007b = c9606d;
        } else {
            int resourceId = typedArray.getResourceId(4, 0);
            if (resourceId != 0) {
                this.f1007b = new C9606d(context, resourceId);
            } else {
                this.f1007b = context;
            }
        }
        ?? r14 = -1;
        ?? r5 = 0;
        try {
            if (i12 == -1) {
                try {
                    typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f1000h2, i11, 0);
                    try {
                        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(0);
                        r14 = typedArrayObtainStyledAttributes;
                        if (zHasValue) {
                            i12 = typedArrayObtainStyledAttributes.getInt(0, 0);
                            r14 = typedArrayObtainStyledAttributes;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                        r14 = typedArrayObtainStyledAttributes;
                        if (typedArrayObtainStyledAttributes != null) {
                        }
                        if (i12 != 0) {
                            DialogInterfaceOnClickListenerC10532h0 dialogInterfaceOnClickListenerC10532h0 = new DialogInterfaceOnClickListenerC10532h0(this);
                            this.f1011f = dialogInterfaceOnClickListenerC10532h0;
                            dialogInterfaceOnClickListenerC10532h0.f42065c = typedArray.getString(2);
                        } else if (i12 == 1) {
                            C10547k0 c10547k0 = new C10547k0(this, this.f1007b, attributeSet, i11);
                            C7238b c7238bM15540C2 = C7238b.m15540C(this.f1007b, attributeSet, iArr, i11);
                            this.f1012s = ((TypedArray) c7238bM15540C2.f30698c).getLayoutDimension(3, -2);
                            this.f1002L = c10547k0.f42395f;
                            c10547k0.f42094w2 = typedArray.getString(2);
                            c7238bM15540C2.m15545F();
                            this.f1011f = c10547k0;
                            this.f1008c = new C10522f0(this, this, c10547k0);
                        }
                        textArray = typedArray.getTextArray(0);
                        if (textArray != null) {
                            ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
                            arrayAdapter.setDropDownViewResource(com.samsung.android.app.smartcapture.R.layout.support_simple_spinner_dropdown_item);
                            setAdapter(arrayAdapter);
                        }
                        c7238bM15540C.m15545F();
                        this.f1010e = true;
                        spinnerAdapter = this.f1009d;
                        if (spinnerAdapter != null) {
                            setAdapter(spinnerAdapter);
                            this.f1009d = null;
                        }
                        this.f1006a.m19862d(attributeSet, i11);
                    }
                } catch (Exception e11) {
                    e = e11;
                    typedArrayObtainStyledAttributes = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (r5 != 0) {
                        r5.recycle();
                    }
                    throw th;
                }
                r14.recycle();
            }
            if (i12 != 0) {
                DialogInterfaceOnClickListenerC10532h0 dialogInterfaceOnClickListenerC10532h1 = new DialogInterfaceOnClickListenerC10532h0(this);
                this.f1011f = dialogInterfaceOnClickListenerC10532h1;
                dialogInterfaceOnClickListenerC10532h1.f42065c = typedArray.getString(2);
            } else if (i12 == 1) {
                C10547k0 c10547k1 = new C10547k0(this, this.f1007b, attributeSet, i11);
                C7238b c7238bM15540C3 = C7238b.m15540C(this.f1007b, attributeSet, iArr, i11);
                this.f1012s = ((TypedArray) c7238bM15540C3.f30698c).getLayoutDimension(3, -2);
                this.f1002L = c10547k1.f42395f;
                c10547k1.f42094w2 = typedArray.getString(2);
                c7238bM15540C3.m15545F();
                this.f1011f = c10547k1;
                this.f1008c = new C10522f0(this, this, c10547k1);
            }
            textArray = typedArray.getTextArray(0);
            if (textArray != null) {
                ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
                arrayAdapter2.setDropDownViewResource(com.samsung.android.app.smartcapture.R.layout.support_simple_spinner_dropdown_item);
                setAdapter(arrayAdapter2);
            }
            c7238bM15540C.m15545F();
            this.f1010e = true;
            spinnerAdapter = this.f1009d;
            if (spinnerAdapter != null) {
                setAdapter(spinnerAdapter);
                this.f1009d = null;
            }
            this.f1006a.m19862d(attributeSet, i11);
        } catch (Throwable th3) {
            th = th3;
            r5 = r14;
        }
    }
}
