package lb;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p036bq.C1192c;
import p081d2.ViewOnAttachStateChangeListenerC3802u;
import p306m8.C7238b;
import p420ra.AbstractC8939k;
import p474u9.AbstractC10248r8;
import p522w9.AbstractC11227oc;
import p522w9.AbstractC11340ud;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: lb.l */
/* JADX INFO: loaded from: classes.dex */
public final class C6679l extends LinearLayout {

    /* JADX INFO: renamed from: H */
    public final C1192c f29147H;

    /* JADX INFO: renamed from: L */
    public int f29148L;

    /* JADX INFO: renamed from: M */
    public final LinkedHashSet f29149M;

    /* JADX INFO: renamed from: Q */
    public ColorStateList f29150Q;

    /* JADX INFO: renamed from: V1 */
    public PorterDuff.Mode f29151V1;

    /* JADX INFO: renamed from: a */
    public final TextInputLayout f29152a;

    /* JADX INFO: renamed from: b */
    public final FrameLayout f29153b;

    /* JADX INFO: renamed from: c */
    public final CheckableImageButton f29154c;

    /* JADX INFO: renamed from: d */
    public ColorStateList f29155d;

    /* JADX INFO: renamed from: e */
    public PorterDuff.Mode f29156e;

    /* JADX INFO: renamed from: f */
    public View.OnLongClickListener f29157f;

    /* JADX INFO: renamed from: h2 */
    public int f29158h2;

    /* JADX INFO: renamed from: i2 */
    public ImageView.ScaleType f29159i2;

    /* JADX INFO: renamed from: j2 */
    public View.OnLongClickListener f29160j2;

    /* JADX INFO: renamed from: k2 */
    public CharSequence f29161k2;

    /* JADX INFO: renamed from: l2 */
    public final AppCompatTextView f29162l2;

    /* JADX INFO: renamed from: m2 */
    public boolean f29163m2;

    /* JADX INFO: renamed from: n2 */
    public EditText f29164n2;

    /* JADX INFO: renamed from: o2 */
    public final AccessibilityManager f29165o2;

    /* JADX INFO: renamed from: p2 */
    public AccessibilityManager.TouchExplorationStateChangeListener f29166p2;

    /* JADX INFO: renamed from: q2 */
    public final C6677j f29167q2;

    /* JADX INFO: renamed from: s */
    public final CheckableImageButton f29168s;

    public C6679l(TextInputLayout textInputLayout, C7238b c7238b) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.f29148L = 0;
        this.f29149M = new LinkedHashSet();
        this.f29167q2 = new C6677j(this);
        C6678k c6678k = new C6678k(this);
        this.f29165o2 = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f29152a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f29153b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflaterFrom.inflate(R.layout.design_text_input_end_icon, (ViewGroup) this, false);
        checkableImageButton.setId(R.id.text_input_error_icon);
        if (AbstractC10248r8.m19520c(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        this.f29154c = checkableImageButton;
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) layoutInflaterFrom.inflate(R.layout.design_text_input_end_icon, (ViewGroup) frameLayout, false);
        checkableImageButton2.setId(R.id.text_input_end_icon);
        if (AbstractC10248r8.m19520c(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton2.getLayoutParams()).setMarginStart(0);
        }
        this.f29168s = checkableImageButton2;
        this.f29147H = new C1192c(this, c7238b);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f29162l2 = appCompatTextView;
        TypedArray typedArray = (TypedArray) c7238b.f30698c;
        if (typedArray.hasValue(38)) {
            this.f29155d = AbstractC10248r8.m19519b(getContext(), c7238b, 38);
        }
        if (typedArray.hasValue(39)) {
            this.f29156e = AbstractC8939k.m18236f(typedArray.getInt(39, -1), null);
        }
        if (typedArray.hasValue(37)) {
            m14791h(c7238b.m15566s(37));
        }
        checkableImageButton.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        checkableImageButton.setImportantForAccessibility(2);
        checkableImageButton.setClickable(false);
        checkableImageButton.setPressable(false);
        checkableImageButton.setCheckable(false);
        checkableImageButton.setFocusable(false);
        if (!typedArray.hasValue(54)) {
            if (typedArray.hasValue(32)) {
                this.f29150Q = AbstractC10248r8.m19519b(getContext(), c7238b, 32);
            }
            if (typedArray.hasValue(33)) {
                this.f29151V1 = AbstractC8939k.m18236f(typedArray.getInt(33, -1), null);
            }
        }
        if (typedArray.hasValue(30)) {
            m14789f(typedArray.getInt(30, 0));
            if (typedArray.hasValue(27) && checkableImageButton2.getContentDescription() != (text = typedArray.getText(27))) {
                checkableImageButton2.setContentDescription(text);
            }
            checkableImageButton2.setCheckable(typedArray.getBoolean(26, true));
        } else if (typedArray.hasValue(54)) {
            if (typedArray.hasValue(55)) {
                this.f29150Q = AbstractC10248r8.m19519b(getContext(), c7238b, 55);
            }
            if (typedArray.hasValue(56)) {
                this.f29151V1 = AbstractC8939k.m18236f(typedArray.getInt(56, -1), null);
            }
            m14789f(typedArray.getBoolean(54, false) ? 1 : 0);
            CharSequence text2 = typedArray.getText(52);
            if (checkableImageButton2.getContentDescription() != text2) {
                checkableImageButton2.setContentDescription(text2);
            }
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f29158h2) {
            this.f29158h2 = dimensionPixelSize;
            checkableImageButton2.setMinimumWidth(dimensionPixelSize);
            checkableImageButton2.setMinimumHeight(dimensionPixelSize);
            checkableImageButton.setMinimumWidth(dimensionPixelSize);
            checkableImageButton.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(31)) {
            ImageView.ScaleType scaleTypeM20584b = AbstractC11340ud.m20584b(typedArray.getInt(31, -1));
            this.f29159i2 = scaleTypeM20584b;
            checkableImageButton2.setScaleType(scaleTypeM20584b);
            checkableImageButton.setScaleType(scaleTypeM20584b);
        }
        appCompatTextView.setVisibility(8);
        appCompatTextView.setId(R.id.textinput_suffix_text);
        appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        appCompatTextView.setAccessibilityLiveRegion(1);
        appCompatTextView.setTextAppearance(typedArray.getResourceId(73, 0));
        if (typedArray.hasValue(74)) {
            appCompatTextView.setTextColor(c7238b.m15565r(74));
        }
        CharSequence text3 = typedArray.getText(72);
        this.f29161k2 = TextUtils.isEmpty(text3) ? null : text3;
        appCompatTextView.setText(text3);
        m14796m();
        frameLayout.addView(checkableImageButton2);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(checkableImageButton);
        textInputLayout.f7283X2.add(c6678k);
        if (textInputLayout.f7294e != null) {
            c6678k.m14783a(textInputLayout);
        }
        addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC3802u(5, this));
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC6680m m14784a() {
        AbstractC6680m c6672e;
        int i11 = this.f29148L;
        C1192c c1192c = this.f29147H;
        SparseArray sparseArray = (SparseArray) c1192c.f5075d;
        AbstractC6680m abstractC6680m = (AbstractC6680m) sparseArray.get(i11);
        if (abstractC6680m != null) {
            return abstractC6680m;
        }
        C6679l c6679l = (C6679l) c1192c.f5076e;
        if (i11 == -1) {
            c6672e = new C6672e(c6679l, 0);
        } else if (i11 == 0) {
            c6672e = new C6672e(c6679l, 1);
        } else if (i11 == 1) {
            c6672e = new C6686s(c6679l, c1192c.f5074c);
        } else if (i11 == 2) {
            c6672e = new C6671d(c6679l);
        } else {
            if (i11 != 3) {
                throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Invalid end icon mode: "));
            }
            c6672e = new C6676i(c6679l);
        }
        sparseArray.append(i11, c6672e);
        return c6672e;
    }

    /* JADX INFO: renamed from: b */
    public final int m14785b() {
        int marginStart;
        if (m14786c() || m14787d()) {
            CheckableImageButton checkableImageButton = this.f29168s;
            marginStart = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth();
        } else {
            marginStart = 0;
        }
        return this.f29162l2.getPaddingEnd() + getPaddingEnd() + marginStart;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m14786c() {
        return this.f29153b.getVisibility() == 0 && this.f29168s.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m14787d() {
        return this.f29154c.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: e */
    public final void m14788e(boolean z9) {
        boolean z11;
        boolean zIsActivated;
        boolean z12;
        AbstractC6680m abstractC6680mM14784a = m14784a();
        boolean zMo14798j = abstractC6680mM14784a.mo14798j();
        CheckableImageButton checkableImageButton = this.f29168s;
        boolean z13 = true;
        if (!zMo14798j || (z12 = checkableImageButton.f7090e) == abstractC6680mM14784a.mo14778k()) {
            z11 = false;
        } else {
            checkableImageButton.setChecked(!z12);
            z11 = true;
        }
        if (!(abstractC6680mM14784a instanceof C6676i) || (zIsActivated = checkableImageButton.isActivated()) == ((C6676i) abstractC6680mM14784a).f29138l) {
            z13 = z11;
        } else {
            checkableImageButton.setActivated(!zIsActivated);
        }
        if (z9 || z13) {
            AbstractC11340ud.m20585c(this.f29152a, checkableImageButton, this.f29150Q);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m14789f(int i11) {
        if (this.f29148L == i11) {
            return;
        }
        AbstractC6680m abstractC6680mM14784a = m14784a();
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.f29166p2;
        AccessibilityManager accessibilityManager = this.f29165o2;
        if (touchExplorationStateChangeListener != null && accessibilityManager != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
        }
        this.f29166p2 = null;
        abstractC6680mM14784a.mo14772r();
        this.f29148L = i11;
        Iterator it = this.f29149M.iterator();
        if (it.hasNext()) {
            throw AbstractC2834b.m8490g(it);
        }
        m14790g(i11 != 0);
        AbstractC6680m abstractC6680mM14784a2 = m14784a();
        int iMo14765d = this.f29147H.f5073b;
        if (iMo14765d == 0) {
            iMo14765d = abstractC6680mM14784a2.mo14765d();
        }
        Drawable drawableM20516a = iMo14765d != 0 ? AbstractC11227oc.m20516a(getContext(), iMo14765d) : null;
        CheckableImageButton checkableImageButton = this.f29168s;
        checkableImageButton.setImageDrawable(drawableM20516a);
        TextInputLayout textInputLayout = this.f29152a;
        if (drawableM20516a != null) {
            AbstractC11340ud.m20583a(textInputLayout, checkableImageButton, this.f29150Q, this.f29151V1);
            AbstractC11340ud.m20585c(textInputLayout, checkableImageButton, this.f29150Q);
        }
        int iMo14764c = abstractC6680mM14784a2.mo14764c();
        CharSequence text = iMo14764c != 0 ? getResources().getText(iMo14764c) : null;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
        checkableImageButton.setCheckable(abstractC6680mM14784a2.mo14798j());
        if (!abstractC6680mM14784a2.mo14777i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i11);
        }
        abstractC6680mM14784a2.mo14771q();
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListenerMo14776h = abstractC6680mM14784a2.mo14776h();
        this.f29166p2 = touchExplorationStateChangeListenerMo14776h;
        if (touchExplorationStateChangeListenerMo14776h != null && accessibilityManager != null && isAttachedToWindow()) {
            accessibilityManager.addTouchExplorationStateChangeListener(this.f29166p2);
        }
        View.OnClickListener onClickListenerMo14767f = abstractC6680mM14784a2.mo14767f();
        View.OnLongClickListener onLongClickListener = this.f29160j2;
        checkableImageButton.setOnClickListener(onClickListenerMo14767f);
        AbstractC11340ud.m20586d(checkableImageButton, onLongClickListener);
        EditText editText = this.f29164n2;
        if (editText != null) {
            abstractC6680mM14784a2.mo14769l(editText);
            m14792i(abstractC6680mM14784a2);
        }
        AbstractC11340ud.m20583a(textInputLayout, checkableImageButton, this.f29150Q, this.f29151V1);
        m14788e(true);
    }

    /* JADX INFO: renamed from: g */
    public final void m14790g(boolean z9) {
        if (m14786c() != z9) {
            this.f29168s.setVisibility(z9 ? 0 : 8);
            m14793j();
            m14795l();
            this.f29152a.m3782s();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m14791h(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f29154c;
        checkableImageButton.setImageDrawable(drawable);
        m14794k();
        AbstractC11340ud.m20583a(this.f29152a, checkableImageButton, this.f29155d, this.f29156e);
    }

    /* JADX INFO: renamed from: i */
    public final void m14792i(AbstractC6680m abstractC6680m) {
        if (this.f29164n2 == null) {
            return;
        }
        if (abstractC6680m.mo14766e() != null) {
            this.f29164n2.setOnFocusChangeListener(abstractC6680m.mo14766e());
        }
        if (abstractC6680m.mo14768g() != null) {
            this.f29168s.setOnFocusChangeListener(abstractC6680m.mo14768g());
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m14793j() {
        this.f29153b.setVisibility((this.f29168s.getVisibility() != 0 || m14787d()) ? 8 : 0);
        setVisibility((m14786c() || m14787d() || ((this.f29161k2 == null || this.f29163m2) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    /* JADX INFO: renamed from: k */
    public final void m14794k() {
        CheckableImageButton checkableImageButton = this.f29154c;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.f29152a;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.f7274Q.f29196q && textInputLayout.m3778o()) ? 0 : 8);
        m14793j();
        m14795l();
        if (this.f29148L != 0) {
            return;
        }
        textInputLayout.m3782s();
    }

    /* JADX INFO: renamed from: l */
    public final void m14795l() {
        TextInputLayout textInputLayout = this.f29152a;
        if (textInputLayout.f7294e == null) {
            return;
        }
        this.f29162l2.setPaddingRelative(getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding), textInputLayout.f7294e.getPaddingTop(), (m14786c() || m14787d()) ? 0 : textInputLayout.f7294e.getPaddingEnd(), textInputLayout.f7294e.getPaddingBottom());
    }

    /* JADX INFO: renamed from: m */
    public final void m14796m() {
        AppCompatTextView appCompatTextView = this.f29162l2;
        int visibility = appCompatTextView.getVisibility();
        int i11 = (this.f29161k2 == null || this.f29163m2) ? 8 : 0;
        if (visibility != i11) {
            m14784a().mo14770o(i11 == 0);
        }
        m14793j();
        appCompatTextView.setVisibility(i11);
        this.f29152a.m3782s();
    }
}
