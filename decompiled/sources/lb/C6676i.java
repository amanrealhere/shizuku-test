package lb;

import af.ViewOnClickListenerC0248f;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import androidx.core.widget.C0332s;
import androidx.core.widget.C0333t;
import com.google.android.material.textfield.TextInputLayout;
import com.samsung.android.app.smartcapture.R;
import fj.RunnableC4750h;
import p012ab.ViewOnTouchListenerC0203o;
import p081d2.AccessibilityManagerTouchExplorationStateChangeListenerC3798t;
import p111e4.C4179e;
import p117ea.AbstractC4220a;
import p545x9.AbstractC11902u8;

/* JADX INFO: renamed from: lb.i */
/* JADX INFO: loaded from: classes.dex */
public final class C6676i extends AbstractC6680m {

    /* JADX INFO: renamed from: e */
    public final int f29131e;

    /* JADX INFO: renamed from: f */
    public final int f29132f;

    /* JADX INFO: renamed from: g */
    public final TimeInterpolator f29133g;

    /* JADX INFO: renamed from: h */
    public AutoCompleteTextView f29134h;

    /* JADX INFO: renamed from: i */
    public final ViewOnClickListenerC0248f f29135i;

    /* JADX INFO: renamed from: j */
    public final ViewOnFocusChangeListenerC6668a f29136j;

    /* JADX INFO: renamed from: k */
    public final AccessibilityManagerTouchExplorationStateChangeListenerC3798t f29137k;

    /* JADX INFO: renamed from: l */
    public boolean f29138l;

    /* JADX INFO: renamed from: m */
    public boolean f29139m;

    /* JADX INFO: renamed from: n */
    public boolean f29140n;

    /* JADX INFO: renamed from: o */
    public long f29141o;

    /* JADX INFO: renamed from: p */
    public AccessibilityManager f29142p;

    /* JADX INFO: renamed from: q */
    public ValueAnimator f29143q;

    /* JADX INFO: renamed from: r */
    public ValueAnimator f29144r;

    public C6676i(C6679l c6679l) {
        super(c6679l);
        this.f29135i = new ViewOnClickListenerC0248f(16, this);
        int i11 = 1;
        this.f29136j = new ViewOnFocusChangeListenerC6668a(this, i11);
        this.f29137k = new AccessibilityManagerTouchExplorationStateChangeListenerC3798t(i11, this);
        this.f29141o = Long.MAX_VALUE;
        this.f29132f = AbstractC11902u8.m21296c(c6679l.getContext(), R.attr.motionDurationShort3, 67);
        this.f29131e = AbstractC11902u8.m21296c(c6679l.getContext(), R.attr.motionDurationShort3, 50);
        this.f29133g = AbstractC11902u8.m21297d(c6679l.getContext(), R.attr.motionEasingLinearInterpolator, AbstractC4220a.f21339a);
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: a */
    public final void mo14763a() {
        if (this.f29142p.isTouchExplorationEnabled() && this.f29134h.getInputType() != 0 && !this.f29172d.hasFocus()) {
            this.f29134h.dismissDropDown();
        }
        this.f29134h.post(new RunnableC4750h(20, this));
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: c */
    public final int mo14764c() {
        return R.string.exposed_dropdown_menu_content_description;
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: d */
    public final int mo14765d() {
        return R.drawable.mtrl_dropdown_arrow;
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: e */
    public final View.OnFocusChangeListener mo14766e() {
        return this.f29136j;
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: f */
    public final View.OnClickListener mo14767f() {
        return this.f29135i;
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: h */
    public final AccessibilityManager.TouchExplorationStateChangeListener mo14776h() {
        return this.f29137k;
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: i */
    public final boolean mo14777i(int i11) {
        return i11 != 0;
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: k */
    public final boolean mo14778k() {
        return this.f29140n;
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: l */
    public final void mo14769l(EditText editText) {
        if (!(editText instanceof AutoCompleteTextView)) {
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        this.f29134h = autoCompleteTextView;
        autoCompleteTextView.setOnTouchListener(new ViewOnTouchListenerC0203o(11, this));
        this.f29134h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: lb.h
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                C6676i c6676i = this.f29130a;
                c6676i.f29139m = true;
                c6676i.f29141o = SystemClock.uptimeMillis();
                c6676i.m14781s(false);
            }
        });
        this.f29134h.setThreshold(0);
        TextInputLayout textInputLayout = this.f29169a;
        textInputLayout.setErrorIconDrawable((Drawable) null);
        if (editText.getInputType() == 0 && this.f29142p.isTouchExplorationEnabled()) {
            this.f29172d.setImportantForAccessibility(2);
        }
        textInputLayout.setEndIconVisible(true);
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: m */
    public final void mo14779m(C4179e c4179e) {
        AccessibilityNodeInfo accessibilityNodeInfo = c4179e.f21294a;
        if (this.f29134h.getInputType() == 0) {
            c4179e.m11583f("android.widget.Spinner");
        }
        if (accessibilityNodeInfo.isShowingHintText()) {
            accessibilityNodeInfo.setHintText(null);
        }
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: n */
    public final void mo14780n(AccessibilityEvent accessibilityEvent) {
        if (this.f29142p.isEnabled() && this.f29134h.getInputType() == 0) {
            boolean z9 = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.f29140n && !this.f29134h.isPopupShowing();
            if (accessibilityEvent.getEventType() == 1 || z9) {
                m14782t();
                this.f29139m = true;
                this.f29141o = SystemClock.uptimeMillis();
            }
        }
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: q */
    public final void mo14771q() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f29133g;
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat.setDuration(this.f29132f);
        int i11 = 13;
        valueAnimatorOfFloat.addUpdateListener(new C0332s(i11, this));
        this.f29144r = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(this.f29131e);
        valueAnimatorOfFloat2.addUpdateListener(new C0332s(i11, this));
        this.f29143q = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new C0333t(5, this));
        this.f29142p = (AccessibilityManager) this.f29171c.getSystemService("accessibility");
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: r */
    public final void mo14772r() {
        AutoCompleteTextView autoCompleteTextView = this.f29134h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.f29134h.setOnDismissListener(null);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m14781s(boolean z9) {
        if (this.f29140n != z9) {
            this.f29140n = z9;
            this.f29144r.cancel();
            this.f29143q.start();
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m14782t() {
        if (this.f29134h == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - this.f29141o;
        if (jUptimeMillis < 0 || jUptimeMillis > 300) {
            this.f29139m = false;
        }
        if (this.f29139m) {
            this.f29139m = false;
            return;
        }
        m14781s(!this.f29140n);
        if (!this.f29140n) {
            this.f29134h.dismissDropDown();
        } else {
            this.f29134h.requestFocus();
            this.f29134h.showDropDown();
        }
    }
}
