package androidx.picker.widget;

import a10.C0009b;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sesl.token.SeslTokenTypography;
import java.text.DateFormatSymbols;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;
import p115e8.C4206c;
import p278l5.C6606o;
import p278l5.C6607p;
import p278l5.ViewOnKeyListenerC6582c;
import p403qr.C8642l;
import tm.C9809a;

/* JADX INFO: loaded from: classes.dex */
public class SeslDatePickerSpinnerLayout extends LinearLayout {

    /* JADX INFO: renamed from: t2 */
    public static final /* synthetic */ int f2379t2 = 0;

    /* JADX INFO: renamed from: H */
    public final Locale f2380H;

    /* JADX INFO: renamed from: L */
    public SeslDatePicker f2381L;

    /* JADX INFO: renamed from: M */
    public final SeslNumberPicker f2382M;

    /* JADX INFO: renamed from: Q */
    public final SeslNumberPicker f2383Q;

    /* JADX INFO: renamed from: V1 */
    public final SeslNumberPicker f2384V1;

    /* JADX INFO: renamed from: a */
    public boolean f2385a;

    /* JADX INFO: renamed from: b */
    public final Context f2386b;

    /* JADX INFO: renamed from: c */
    public Calendar f2387c;

    /* JADX INFO: renamed from: d */
    public Calendar f2388d;

    /* JADX INFO: renamed from: e */
    public Calendar f2389e;

    /* JADX INFO: renamed from: f */
    public Calendar f2390f;

    /* JADX INFO: renamed from: h2 */
    public final EditText f2391h2;

    /* JADX INFO: renamed from: i2 */
    public final EditText f2392i2;

    /* JADX INFO: renamed from: j2 */
    public final EditText f2393j2;

    /* JADX INFO: renamed from: k2 */
    public final View f2394k2;

    /* JADX INFO: renamed from: l2 */
    public final View f2395l2;

    /* JADX INFO: renamed from: m2 */
    public String[] f2396m2;

    /* JADX INFO: renamed from: n2 */
    public String[] f2397n2;

    /* JADX INFO: renamed from: o2 */
    public final String f2398o2;

    /* JADX INFO: renamed from: p2 */
    public Toast f2399p2;

    /* JADX INFO: renamed from: q2 */
    public C0009b f2400q2;

    /* JADX INFO: renamed from: r2 */
    public final EditText[] f2401r2;

    /* JADX INFO: renamed from: s */
    public int f2402s;

    /* JADX INFO: renamed from: s2 */
    public final C6606o f2403s2;

    public SeslDatePickerSpinnerLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public static Calendar m1571a(Calendar calendar, Locale locale) {
        if (calendar == null) {
            return Calendar.getInstance(locale);
        }
        long timeInMillis = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance(locale);
        calendar2.setTimeInMillis(timeInMillis);
        return calendar2;
    }

    /* JADX INFO: renamed from: e */
    public static void m1572e(SeslNumberPicker seslNumberPicker, int i11, int i12) {
        ((TextView) seslNumberPicker.findViewById(R.id.numberpicker_input)).setImeOptions(i12 < i11 + (-1) ? 33554437 : 33554438);
    }

    /* JADX INFO: renamed from: h */
    public static void m1573h(View view, float f11) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        if (layoutParams == null || layoutParams.weight == f11) {
            return;
        }
        layoutParams.weight = f11;
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: b */
    public final void m1574b(Locale locale) {
        this.f2387c = m1571a(this.f2387c, locale);
        this.f2388d = m1571a(this.f2388d, locale);
        this.f2389e = m1571a(this.f2389e, locale);
        this.f2390f = m1571a(this.f2390f, locale);
        this.f2402s = this.f2387c.getActualMaximum(2) + 1;
        this.f2396m2 = new DateFormatSymbols().getShortMonths();
        this.f2397n2 = new DateFormatSymbols().getMonths();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            String[] strArr = this.f2396m2;
            if (i12 >= strArr.length) {
                break;
            }
            strArr[i12] = strArr[i12].toUpperCase();
            i12++;
        }
        if (m1585o()) {
            this.f2396m2 = new String[this.f2402s];
            while (i11 < this.f2402s) {
                int i13 = i11 + 1;
                this.f2396m2[i11] = String.format("%d", Integer.valueOf(i13));
                i11 = i13;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1575c(int i11, int i12, int i13) {
        this.f2390f.set(i11, i12, i13);
        if (this.f2390f.before(this.f2388d)) {
            this.f2390f.setTimeInMillis(this.f2388d.getTimeInMillis());
        } else if (this.f2390f.after(this.f2389e)) {
            this.f2390f.setTimeInMillis(this.f2389e.getTimeInMillis());
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1576d(boolean z9) {
        if (this.f2385a == z9) {
            return;
        }
        this.f2385a = z9;
        InputMethodManager inputMethodManager = (InputMethodManager) this.f2386b.getSystemService("input_method");
        SeslNumberPicker seslNumberPicker = this.f2382M;
        seslNumberPicker.setEditTextMode(z9);
        this.f2383Q.setEditTextMode(z9);
        this.f2384V1.setEditTextMode(z9);
        if (inputMethodManager != null) {
            if (this.f2385a) {
                inputMethodManager.showSoftInput(seslNumberPicker, 0);
            } else {
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            }
        }
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m1577f(long j11) {
        this.f2389e.setTimeInMillis(j11);
        if (this.f2390f.after(this.f2389e)) {
            this.f2390f.setTimeInMillis(this.f2389e.getTimeInMillis());
        }
        m1584n(true, true, true, true);
    }

    /* JADX INFO: renamed from: g */
    public final void m1578g(long j11) {
        this.f2388d.setTimeInMillis(j11);
        if (this.f2390f.before(this.f2388d)) {
            this.f2390f.setTimeInMillis(this.f2388d.getTimeInMillis());
        }
        m1584n(true, true, true, true);
    }

    /* JADX INFO: renamed from: i */
    public final void m1579i() {
        Resources resources = this.f2386b.getResources();
        int integer = resources.getInteger(R.integer.sesl_date_picker_spinner_number_text_size);
        int integer2 = resources.getInteger(R.integer.sesl_date_picker_spinner_number_text_size_with_unit);
        float f11 = integer;
        SeslNumberPicker seslNumberPicker = this.f2382M;
        seslNumberPicker.setTextSize(f11);
        SeslNumberPicker seslNumberPicker2 = this.f2384V1;
        seslNumberPicker2.setTextSize(f11);
        String language = this.f2380H.getLanguage();
        if ("my".equals(language) || "ml".equals(language) || "ar".equals(language) || "fa".equals(language)) {
            integer = resources.getInteger(R.integer.sesl_date_picker_spinner_long_month_text_size);
        } else if ("ga".equals(language)) {
            integer = resources.getInteger(R.integer.sesl_date_picker_spinner_long_month_text_size) - 1;
        } else if ("hu".equals(language)) {
            integer -= 4;
        }
        boolean zM1585o = m1585o();
        SeslNumberPicker seslNumberPicker3 = this.f2383Q;
        if (zM1585o) {
            seslNumberPicker3.setTextSize(f11);
        } else {
            seslNumberPicker3.setTextSize(integer);
        }
        if ("ko".equals(language) || "zh".equals(language) || "ja".equals(language)) {
            float f12 = integer2;
            seslNumberPicker.setTextSize(f12);
            seslNumberPicker3.setTextSize(f12);
            seslNumberPicker2.setTextSize(f12);
            seslNumberPicker.setDateUnit(997);
            seslNumberPicker3.setDateUnit(EnumC1814f0.EDITION_PROTO2_VALUE);
            seslNumberPicker2.setDateUnit(999);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0057  */
    /* JADX WARN: Code duplicated, block: B:20:0x006d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0073  */
    /* JADX INFO: renamed from: j */
    public final void m1580j(int i11) {
        int i12;
        int i13;
        int i14;
        EditText[] editTextArr;
        m1585o();
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 == 2) {
                    i13 = 0;
                    i14 = 2;
                } else if (i11 != 3) {
                    i13 = -1;
                    i12 = -1;
                    i14 = -1;
                } else {
                    i13 = 0;
                    i12 = 2;
                }
                EditText editText = this.f2384V1.getEditText();
                editTextArr = this.f2401r2;
                editTextArr[i13] = editText;
                editTextArr[i12] = this.f2383Q.getEditText();
                editTextArr[i14] = this.f2382M.getEditText();
                editTextArr[i13].addTextChangedListener(new C6607p(this, 4, i13, false));
                if (m1585o()) {
                    editTextArr[i12].addTextChangedListener(new C6607p(this, 2, i12, true));
                } else {
                    editTextArr[i12].addTextChangedListener(new C6607p(this, 3, i12, true));
                }
                editTextArr[i14].addTextChangedListener(new C6607p(this, 2, i14, false));
                if (i11 == 3 || m1585o()) {
                    editTextArr[editTextArr.length - 1].setOnEditorActionListener(this.f2403s2);
                }
                editTextArr[i13].setOnKeyListener(new ViewOnKeyListenerC6582c(1, this));
                editTextArr[i12].setOnKeyListener(new ViewOnKeyListenerC6582c(1, this));
                editTextArr[i14].setOnKeyListener(new ViewOnKeyListenerC6582c(1, this));
            }
            i14 = 0;
            i13 = 2;
            i12 = 1;
            EditText editText2 = this.f2384V1.getEditText();
            editTextArr = this.f2401r2;
            editTextArr[i13] = editText2;
            editTextArr[i12] = this.f2383Q.getEditText();
            editTextArr[i14] = this.f2382M.getEditText();
            editTextArr[i13].addTextChangedListener(new C6607p(this, 4, i13, false));
            if (m1585o()) {
                editTextArr[i12].addTextChangedListener(new C6607p(this, 2, i12, true));
            } else {
                editTextArr[i12].addTextChangedListener(new C6607p(this, 3, i12, true));
            }
            editTextArr[i14].addTextChangedListener(new C6607p(this, 2, i14, false));
            if (i11 == 3) {
                editTextArr[editTextArr.length - 1].setOnEditorActionListener(this.f2403s2);
            } else {
                editTextArr[editTextArr.length - 1].setOnEditorActionListener(this.f2403s2);
            }
            editTextArr[i13].setOnKeyListener(new ViewOnKeyListenerC6582c(1, this));
            editTextArr[i12].setOnKeyListener(new ViewOnKeyListenerC6582c(1, this));
            editTextArr[i14].setOnKeyListener(new ViewOnKeyListenerC6582c(1, this));
        }
        i12 = 0;
        i13 = 2;
        i14 = 1;
        EditText editText3 = this.f2384V1.getEditText();
        editTextArr = this.f2401r2;
        editTextArr[i13] = editText3;
        editTextArr[i12] = this.f2383Q.getEditText();
        editTextArr[i14] = this.f2382M.getEditText();
        editTextArr[i13].addTextChangedListener(new C6607p(this, 4, i13, false));
        if (m1585o()) {
            editTextArr[i12].addTextChangedListener(new C6607p(this, 2, i12, true));
        } else {
            editTextArr[i12].addTextChangedListener(new C6607p(this, 3, i12, true));
        }
        editTextArr[i14].addTextChangedListener(new C6607p(this, 2, i14, false));
        if (i11 == 3) {
            editTextArr[editTextArr.length - 1].setOnEditorActionListener(this.f2403s2);
        } else {
            editTextArr[editTextArr.length - 1].setOnEditorActionListener(this.f2403s2);
        }
        editTextArr[i13].setOnKeyListener(new ViewOnKeyListenerC6582c(1, this));
        editTextArr[i12].setOnKeyListener(new ViewOnKeyListenerC6582c(1, this));
        editTextArr[i14].setOnKeyListener(new ViewOnKeyListenerC6582c(1, this));
    }

    /* JADX INFO: renamed from: k */
    public final void m1581k(int i11, int i12, int i13) {
        if (this.f2390f.get(1) == i11 && this.f2390f.get(2) == i12 && this.f2390f.get(5) == i13) {
            return;
        }
        m1575c(i11, i12, i13);
        m1584n(true, true, true, true);
    }

    /* JADX INFO: renamed from: l */
    public final void m1582l() {
        InputMethodManager inputMethodManager = (InputMethodManager) this.f2386b.getSystemService("input_method");
        if (inputMethodManager != null) {
            EditText editText = this.f2393j2;
            if (inputMethodManager.isActive(editText)) {
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
                editText.clearFocus();
                return;
            }
            EditText editText2 = this.f2392i2;
            if (inputMethodManager.isActive(editText2)) {
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
                editText2.clearFocus();
                return;
            }
            EditText editText3 = this.f2391h2;
            if (inputMethodManager.isActive(editText3)) {
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
                editText3.clearFocus();
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m1583m() {
        SeslNumberPicker seslNumberPicker;
        SeslNumberPicker seslNumberPicker2;
        SeslNumberPicker seslNumberPicker3;
        View view;
        View view2 = this.f2394k2;
        if (view2 == null || (seslNumberPicker = this.f2382M) == null || (seslNumberPicker2 = this.f2383Q) == null || (seslNumberPicker3 = this.f2384V1) == null || (view = this.f2395l2) == null) {
            return;
        }
        Resources resources = getResources();
        boolean z9 = resources.getConfiguration().screenWidthDp < 320;
        int integer = resources.getInteger(z9 ? R.integer.sesl_date_picker_spinner_day_padding_weight_small : R.integer.sesl_date_picker_spinner_day_padding_weight);
        int integer2 = resources.getInteger(z9 ? R.integer.sesl_date_picker_spinner_day_weight_small : R.integer.sesl_date_picker_spinner_day_weight);
        int integer3 = resources.getInteger(z9 ? R.integer.sesl_date_picker_spinner_month_weight_small : R.integer.sesl_date_picker_spinner_month_weight);
        int integer4 = resources.getInteger(z9 ? R.integer.sesl_date_picker_spinner_year_weight_small : R.integer.sesl_date_picker_spinner_year_weight);
        int integer5 = resources.getInteger(z9 ? R.integer.sesl_date_picker_spinner_year_padding_weight_small : R.integer.sesl_date_picker_spinner_year_padding_weight);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view2.getLayoutParams();
        if (layoutParams == null || layoutParams.weight != integer) {
            m1573h(view2, integer);
            m1573h(seslNumberPicker, integer2);
            m1573h(seslNumberPicker2, integer3);
            m1573h(seslNumberPicker3, integer4);
            m1573h(view, integer5);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m1584n(boolean z9, boolean z11, boolean z12, boolean z13) {
        EditText[] editTextArr;
        int actualMaximum;
        int i11;
        int i12;
        int i13;
        SeslNumberPicker seslNumberPicker = this.f2384V1;
        if (z11) {
            seslNumberPicker.setMinValue(this.f2388d.get(1));
            seslNumberPicker.setMaxValue(this.f2389e.get(1));
            seslNumberPicker.setWrapSelectorWheel(false);
        }
        SeslNumberPicker seslNumberPicker2 = this.f2383Q;
        if (z12) {
            if (this.f2389e.get(1) - this.f2388d.get(1) == 0) {
                i12 = this.f2388d.get(2);
                i13 = this.f2389e.get(2);
            } else {
                int i14 = this.f2390f.get(1);
                if (i14 == this.f2388d.get(1)) {
                    i12 = this.f2388d.get(2);
                } else if (i14 == this.f2389e.get(1)) {
                    i13 = this.f2389e.get(2);
                    i12 = 0;
                } else {
                    i12 = 0;
                }
                i13 = 11;
            }
            if (m1585o()) {
                i12++;
                i13++;
            }
            seslNumberPicker2.setDisplayedValues(null);
            seslNumberPicker2.setMinValue(i12);
            seslNumberPicker2.setMaxValue(i13);
            if (!m1585o()) {
                seslNumberPicker2.setDisplayedValues((String[]) Arrays.copyOfRange(this.f2396m2, seslNumberPicker2.getMinValue(), seslNumberPicker2.getMaxValue() + 1));
            }
        }
        SeslNumberPicker seslNumberPicker3 = this.f2382M;
        if (z13) {
            int i15 = this.f2389e.get(1) - this.f2388d.get(1);
            int i16 = this.f2389e.get(2) - this.f2388d.get(2);
            if (i15 == 0 && i16 == 0) {
                i11 = this.f2388d.get(5);
                actualMaximum = this.f2389e.get(5);
            } else {
                int i17 = this.f2390f.get(1);
                int i18 = this.f2390f.get(2);
                if (i17 == this.f2388d.get(1) && i18 == this.f2388d.get(2)) {
                    i11 = this.f2388d.get(5);
                    actualMaximum = this.f2390f.getActualMaximum(5);
                } else {
                    actualMaximum = (i17 == this.f2389e.get(1) && i18 == this.f2389e.get(2)) ? this.f2389e.get(5) : this.f2390f.getActualMaximum(5);
                    i11 = 1;
                }
            }
            seslNumberPicker3.setMinValue(i11);
            seslNumberPicker3.setMaxValue(actualMaximum);
        }
        if (z9) {
            seslNumberPicker.setValue(this.f2390f.get(1));
            int i19 = this.f2390f.get(2);
            if (m1585o()) {
                seslNumberPicker2.setValue(i19 + 1);
            } else {
                seslNumberPicker2.setValue(i19);
            }
            seslNumberPicker3.setValue(this.f2390f.get(5));
            if (m1585o()) {
                this.f2392i2.setRawInputType(2);
            }
            if (!this.f2385a || (editTextArr = this.f2401r2) == null) {
                return;
            }
            for (EditText editText : editTextArr) {
                if (editText.hasFocus()) {
                    editText.setSelection(0, 0);
                    editText.selectAll();
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m1585o() {
        return Character.isDigit(this.f2396m2[0].charAt(0));
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m1574b(configuration.locale);
        m1579i();
        m1583m();
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.getText().add(DateUtils.formatDateTime(this.f2386b, this.f2390f.getTimeInMillis(), 20));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        SeslNumberPicker seslNumberPicker = this.f2382M;
        if (seslNumberPicker != null) {
            seslNumberPicker.requestLayout();
        }
        SeslNumberPicker seslNumberPicker2 = this.f2384V1;
        if (seslNumberPicker2 != null) {
            seslNumberPicker2.requestLayout();
        }
        SeslNumberPicker seslNumberPicker3 = this.f2383Q;
        if (seslNumberPicker3 != null) {
            seslNumberPicker3.requestLayout();
        }
    }

    @Override // android.view.View
    public final void setEnabled(boolean z9) {
        this.f2382M.setEnabled(z9);
        this.f2383Q.setEnabled(z9);
        this.f2384V1.setEnabled(z9);
    }

    public SeslDatePickerSpinnerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.R.attr.datePickerStyle);
    }

    public SeslDatePickerSpinnerLayout(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public SeslDatePickerSpinnerLayout(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        int i13 = 24;
        C8642l c8642l = new C8642l(i13, this);
        this.f2401r2 = new EditText[3];
        this.f2403s2 = new C6606o(0, this);
        this.f2386b = context;
        int i14 = 1;
        LayoutInflater.from(context).inflate(R.layout.sesl_date_picker_spinner, (ViewGroup) this, true);
        Locale locale = Locale.getDefault();
        this.f2380H = locale;
        m1574b(locale);
        C9809a c9809a = new C9809a(i13, this);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.sesl_date_picker_pickers);
        View viewFindViewById = findViewById(R.id.sesl_date_picker_spinner_day_padding);
        this.f2394k2 = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.sesl_date_picker_spinner_year_padding);
        this.f2395l2 = viewFindViewById2;
        SeslNumberPicker seslNumberPicker = (SeslNumberPicker) findViewById(R.id.sesl_date_picker_spinner_day);
        this.f2382M = seslNumberPicker;
        this.f2391h2 = (EditText) seslNumberPicker.findViewById(R.id.numberpicker_input);
        seslNumberPicker.setFormatter(SeslNumberPicker.getTwoDigitFormatter());
        seslNumberPicker.setOnValueChangedListener(c9809a);
        seslNumberPicker.setOnEditTextModeChangedListener(c8642l);
        seslNumberPicker.setMaxInputLength(2);
        seslNumberPicker.m1586a();
        SeslNumberPicker seslNumberPicker2 = (SeslNumberPicker) findViewById(R.id.sesl_date_picker_spinner_month);
        this.f2383Q = seslNumberPicker2;
        EditText editText = (EditText) seslNumberPicker2.findViewById(R.id.numberpicker_input);
        this.f2392i2 = editText;
        if (m1585o()) {
            seslNumberPicker2.setMinValue(1);
            seslNumberPicker2.setMaxValue(12);
            seslNumberPicker2.m1586a();
            seslNumberPicker2.setMaxInputLength(2);
        } else {
            seslNumberPicker2.setMinValue(0);
            seslNumberPicker2.setMaxValue(this.f2402s - 1);
            seslNumberPicker2.setFormatter(null);
            seslNumberPicker2.setDisplayedValues(this.f2396m2);
            editText.setInputType(1);
            EditText editText2 = seslNumberPicker2.f2405a.f2477f;
            editText2.setImeOptions(33554432);
            editText2.setPrivateImeOptions("inputType=month_edittext");
            editText2.setText("");
            seslNumberPicker2.setCustomTalkbackFormatter(new C4206c(20, this));
        }
        seslNumberPicker2.setOnValueChangedListener(c9809a);
        seslNumberPicker2.setOnEditTextModeChangedListener(c8642l);
        SeslNumberPicker seslNumberPicker3 = (SeslNumberPicker) findViewById(R.id.sesl_date_picker_spinner_year);
        this.f2384V1 = seslNumberPicker3;
        this.f2393j2 = (EditText) seslNumberPicker3.findViewById(R.id.numberpicker_input);
        seslNumberPicker3.setOnValueChangedListener(c9809a);
        seslNumberPicker3.setOnEditTextModeChangedListener(c8642l);
        seslNumberPicker3.setMaxInputLength(4);
        seslNumberPicker3.m1586a();
        Typeface typefaceCreate = Typeface.create(Typeface.create("sec", 0), SeslTokenTypography.FontWeight.basic_token_sys_font_weight_600_semibold, false);
        seslNumberPicker.setTextTypeface(typefaceCreate);
        seslNumberPicker2.setTextTypeface(typefaceCreate);
        seslNumberPicker3.setTextTypeface(typefaceCreate);
        this.f2398o2 = context.getResources().getString(R.string.sesl_number_picker_invalid_value_entered);
        m1579i();
        seslNumberPicker.setPickerContentDescription(context.getResources().getString(R.string.sesl_date_picker_day));
        seslNumberPicker2.setPickerContentDescription(context.getResources().getString(R.string.sesl_date_picker_month));
        seslNumberPicker3.setPickerContentDescription(context.getResources().getString(R.string.sesl_date_picker_year));
        this.f2390f.setTimeInMillis(System.currentTimeMillis());
        m1575c(this.f2390f.get(1), this.f2390f.get(2), this.f2390f.get(5));
        m1584n(true, true, true, true);
        linearLayout.removeAllViews();
        char[] dateFormatOrder = DateFormat.getDateFormatOrder(context);
        int length = dateFormatOrder.length;
        int i15 = 0;
        while (i15 < length) {
            int i16 = i14;
            char c11 = dateFormatOrder[i15];
            if (c11 == 'M') {
                linearLayout.addView(seslNumberPicker2);
                m1572e(seslNumberPicker2, length, i15);
            } else if (c11 == 'd') {
                linearLayout.addView(seslNumberPicker);
                m1572e(seslNumberPicker, length, i15);
            } else if (c11 == 'y') {
                linearLayout.addView(seslNumberPicker3);
                m1572e(seslNumberPicker3, length, i15);
            } else {
                throw new IllegalArgumentException(Arrays.toString(dateFormatOrder));
            }
            i15++;
            i14 = i16;
        }
        int i17 = i14;
        if (dateFormatOrder[0] == 'y') {
            linearLayout.addView(viewFindViewById2, 0);
            linearLayout.addView(viewFindViewById);
        } else {
            linearLayout.addView(viewFindViewById, 0);
            linearLayout.addView(viewFindViewById2);
        }
        char c12 = dateFormatOrder[0];
        char c13 = dateFormatOrder[i17];
        if (c12 == 'M') {
            m1580j(0);
        } else if (c12 == 'd') {
            m1580j(i17);
        } else if (c12 == 'y') {
            if (c13 == 'd') {
                m1580j(3);
            } else {
                m1580j(2);
            }
        }
        m1583m();
    }
}
