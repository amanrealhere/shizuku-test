package androidx.picker.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.TimePicker;
import com.samsung.android.app.smartcapture.R;
import java.util.Calendar;
import java.util.Locale;
import p278l5.C6601l0;
import p278l5.C6605n0;
import p278l5.InterfaceC6597j0;
import p278l5.InterfaceC6599k0;
import p545x9.AbstractC11660a6;

/* JADX INFO: loaded from: classes.dex */
public class SeslTimePicker extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final C6605n0 f2408a;

    public SeslTimePicker(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        this.f2408a.m14671d(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public int getBaseline() {
        return this.f2408a.f28884i.getBaseline();
    }

    public int getHour() {
        return this.f2408a.m14669b();
    }

    public int getMinute() {
        return this.f2408a.f28885j.getValue();
    }

    @Override // android.view.View
    public final boolean isEnabled() {
        return this.f2408a.f28896u;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C6605n0 c6605n0 = this.f2408a;
        c6605n0.getClass();
        Locale locale = configuration.locale;
        if (!locale.equals(c6605n0.f28878c)) {
            c6605n0.f28878c = locale;
        }
        c6605n0.f28897v = Calendar.getInstance(locale);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        this.f2408a.getClass();
        accessibilityEvent.setClassName(TimePicker.class.getName());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.f2408a.getClass();
        accessibilityNodeInfo.setClassName(TimePicker.class.getName());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        C6605n0 c6605n0 = this.f2408a;
        if (mode == Integer.MIN_VALUE) {
            i11 = View.MeasureSpec.makeMeasureSpec(c6605n0.f28870B, 1073741824);
        }
        if (mode2 == Integer.MIN_VALUE) {
            i12 = View.MeasureSpec.makeMeasureSpec(c6605n0.f28871C, 1073741824);
        }
        super.onMeasure(i11, i12);
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        this.f2408a.m14671d(accessibilityEvent);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        View.BaseSavedState baseSavedState = (View.BaseSavedState) parcelable;
        super.onRestoreInstanceState(baseSavedState.getSuperState());
        C6605n0 c6605n0 = this.f2408a;
        c6605n0.getClass();
        C6601l0 c6601l0 = (C6601l0) baseSavedState;
        c6605n0.m14673f(c6601l0.f28856a, true);
        c6605n0.m14675h(c6601l0.f28857b);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        C6605n0 c6605n0 = this.f2408a;
        c6605n0.getClass();
        return new C6601l0(parcelableOnSaveInstanceState, c6605n0.m14669b(), c6605n0.f28885j.getValue());
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        C6605n0 c6605n0 = this.f2408a;
        if (c6605n0 != null) {
            SeslNumberPicker seslNumberPicker = c6605n0.f28886k;
            if (seslNumberPicker != null) {
                seslNumberPicker.requestLayout();
            }
            SeslNumberPicker seslNumberPicker2 = c6605n0.f28884i;
            if (seslNumberPicker2 != null) {
                seslNumberPicker2.requestLayout();
            }
            SeslNumberPicker seslNumberPicker3 = c6605n0.f28885j;
            if (seslNumberPicker3 != null) {
                seslNumberPicker3.requestLayout();
            }
        }
    }

    public void set5MinuteInterval(boolean z9) {
        C6605n0 c6605n0 = this.f2408a;
        SeslNumberPicker seslNumberPicker = c6605n0.f28885j;
        if (!z9) {
            seslNumberPicker.setCustomIntervalValue(5);
            return;
        }
        if (seslNumberPicker.getValue() >= 58) {
            int iM14669b = c6605n0.m14669b();
            c6605n0.m14673f(iM14669b == 23 ? 0 : iM14669b + 1, false);
        }
        seslNumberPicker.setCustomIntervalValue(5);
        seslNumberPicker.f2405a.m1590A(true);
        c6605n0.f28872D = 5;
    }

    public void setCustomTimePickerIdleColor(int i11) {
        C6605n0 c6605n0 = this.f2408a;
        c6605n0.f28884i.setCustomNumberPickerIdleColor(i11);
        c6605n0.f28885j.setCustomNumberPickerIdleColor(i11);
        c6605n0.f28886k.setCustomNumberPickerIdleColor(i11);
        c6605n0.f28889n.setTextColor(i11);
        c6605n0.f28876a.invalidate();
    }

    public void setCustomTimePickerScrollColor(int i11) {
        C6605n0 c6605n0 = this.f2408a;
        c6605n0.f28884i.setCustomNumberPickerScrollColor(i11);
        c6605n0.f28885j.setCustomNumberPickerScrollColor(i11);
        c6605n0.f28886k.setCustomNumberPickerScrollColor(i11);
        c6605n0.f28889n.setTextColor(c6605n0.f28877b.getResources().getColor(R.color.sesl_number_picker_text_color_appwidget));
        c6605n0.f28876a.invalidate();
    }

    public void setEditTextMode(boolean z9) {
        this.f2408a.m14674g(z9);
    }

    @Override // android.view.View
    public void setEnabled(boolean z9) {
        super.setEnabled(z9);
        C6605n0 c6605n0 = this.f2408a;
        c6605n0.f28885j.setEnabled(z9);
        TextView textView = c6605n0.f28889n;
        if (textView != null) {
            textView.setEnabled(z9);
        }
        c6605n0.f28884i.setEnabled(z9);
        c6605n0.f28886k.setEnabled(z9);
        c6605n0.f28896u = z9;
    }

    public void setHour(int i11) {
        this.f2408a.m14673f(AbstractC11660a6.m20947b(i11, 0, 23), true);
    }

    public void setIs24HourView(Boolean bool) {
        if (bool == null) {
            return;
        }
        boolean zBooleanValue = bool.booleanValue();
        C6605n0 c6605n0 = this.f2408a;
        if (c6605n0.f28880e == zBooleanValue) {
            return;
        }
        int iM14669b = c6605n0.m14669b();
        c6605n0.f28880e = zBooleanValue;
        c6605n0.m14670c();
        c6605n0.m14678k();
        c6605n0.m14673f(iM14669b, false);
        c6605n0.m14677j();
    }

    public void setLocale(Locale locale) {
        C6605n0 c6605n0 = this.f2408a;
        if (!locale.equals(c6605n0.f28878c)) {
            c6605n0.f28878c = locale;
        }
        c6605n0.f28897v = Calendar.getInstance(locale);
    }

    public void setMinute(int i11) {
        this.f2408a.m14675h(AbstractC11660a6.m20947b(i11, 0, 59));
    }

    public void setOnEditTextModeChangedListener(InterfaceC6597j0 interfaceC6597j0) {
        this.f2408a.getClass();
    }

    public void setOnTimeChangedListener(InterfaceC6599k0 interfaceC6599k0) {
        this.f2408a.f28879d = interfaceC6599k0;
    }

    public SeslTimePicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.R.attr.timePickerStyle);
    }

    public SeslTimePicker(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public SeslTimePicker(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f2408a = new C6605n0(this, context, attributeSet, i11, i12);
    }
}
