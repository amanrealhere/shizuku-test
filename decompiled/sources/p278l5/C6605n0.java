package p278l5;

import a10.C0009b;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.icu.text.DateFormatSymbols;
import android.icu.util.GregorianCalendar;
import android.text.SpannableStringBuilder;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.picker.widget.C0581a;
import androidx.picker.widget.SeslNumberPicker;
import androidx.picker.widget.SeslTimePicker;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.EditEventDialog;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.EditEventDialog$show$dialog$1;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.EditableEvent;
import com.samsung.android.sesl.token.SeslTokenTypography;
import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.util.Calendar;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC6405j;
import p012ab.RunnableC0209u;
import p115e8.C4208e;
import p211i5.AbstractC5643a;
import p403qr.C8642l;
import p522w9.AbstractC10982bd;
import p545x9.AbstractC11804m6;
import tm.C9809a;
import vg.C10757b;

/* JADX INFO: renamed from: l5.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6605n0 {

    /* JADX INFO: renamed from: H */
    public static final char[] f28868H = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 1632, 1633, 1634, 1635, 1636, 1637, 1638, 1639, 1640, 1641, 1776, 1777, 1778, 1779, 1780, 1781, 1782, 1783, 1784, 1785, 2406, 2407, 2408, 2409, 2410, 2411, 2412, 2413, 2414, 2415, 2534, 2535, 2536, 2537, 2538, 2539, 2540, 2541, 2542, 2543, 3302, 3303, 3304, 3305, 3306, 3307, 3308, 3309, 3310, 3311, 4160, 4161, 4162, 4163, 4164, 4165, 4166, 4167, 4168, 4169};

    /* JADX INFO: renamed from: A */
    public final boolean f28869A;

    /* JADX INFO: renamed from: B */
    public final int f28870B;

    /* JADX INFO: renamed from: C */
    public final int f28871C;

    /* JADX INFO: renamed from: D */
    public int f28872D;

    /* JADX INFO: renamed from: E */
    public final EditText[] f28873E;

    /* JADX INFO: renamed from: F */
    public final C9809a f28874F;

    /* JADX INFO: renamed from: G */
    public final C6606o f28875G;

    /* JADX INFO: renamed from: a */
    public SeslTimePicker f28876a;

    /* JADX INFO: renamed from: b */
    public Context f28877b;

    /* JADX INFO: renamed from: c */
    public Locale f28878c;

    /* JADX INFO: renamed from: d */
    public InterfaceC6599k0 f28879d;

    /* JADX INFO: renamed from: e */
    public boolean f28880e;

    /* JADX INFO: renamed from: f */
    public boolean f28881f;

    /* JADX INFO: renamed from: g */
    public boolean f28882g;

    /* JADX INFO: renamed from: h */
    public boolean f28883h;

    /* JADX INFO: renamed from: i */
    public final SeslNumberPicker f28884i;

    /* JADX INFO: renamed from: j */
    public final SeslNumberPicker f28885j;

    /* JADX INFO: renamed from: k */
    public final SeslNumberPicker f28886k;

    /* JADX INFO: renamed from: l */
    public final EditText f28887l;

    /* JADX INFO: renamed from: m */
    public final EditText f28888m;

    /* JADX INFO: renamed from: n */
    public final TextView f28889n;

    /* JADX INFO: renamed from: o */
    public final View f28890o;

    /* JADX INFO: renamed from: p */
    public final View f28891p;

    /* JADX INFO: renamed from: q */
    public final View f28892q;

    /* JADX INFO: renamed from: r */
    public final View f28893r;

    /* JADX INFO: renamed from: s */
    public final View f28894s;

    /* JADX INFO: renamed from: t */
    public final LinearLayout f28895t;

    /* JADX INFO: renamed from: u */
    public boolean f28896u;

    /* JADX INFO: renamed from: v */
    public Calendar f28897v;

    /* JADX INFO: renamed from: w */
    public boolean f28898w;

    /* JADX INFO: renamed from: x */
    public char f28899x;

    /* JADX INFO: renamed from: y */
    public boolean f28900y;

    /* JADX INFO: renamed from: z */
    public boolean f28901z;

    public C6605n0(SeslTimePicker seslTimePicker, Context context, AttributeSet attributeSet, int i11, int i12) {
        Class<?> cls;
        String string;
        int i13;
        this.f28876a = seslTimePicker;
        this.f28877b = context;
        Locale locale = Locale.getDefault();
        if (!locale.equals(this.f28878c)) {
            this.f28878c = locale;
        }
        this.f28897v = Calendar.getInstance(locale);
        this.f28882g = false;
        this.f28883h = false;
        this.f28896u = true;
        this.f28901z = false;
        this.f28872D = 1;
        this.f28873E = new EditText[3];
        C9809a c9809a = new C9809a(25, this);
        this.f28874F = c9809a;
        C6606o c6606o = new C6606o(1, this);
        this.f28875G = c6606o;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC5643a.f25727c, i11, i12);
        boolean z9 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.f28869A = z9;
        int i14 = typedArrayObtainStyledAttributes.getInt(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (!z9) {
            layoutInflaterFrom.inflate(R.layout.sesl_time_picker_spinner, (ViewGroup) seslTimePicker, true);
        } else if (i14 == 1) {
            layoutInflaterFrom.inflate(R.layout.sesl_spinning_datepicker_time_picker_spinner_phone, (ViewGroup) seslTimePicker, true);
        } else if (i14 == 2) {
            layoutInflaterFrom.inflate(R.layout.sesl_spinning_datepicker_time_picker_spinner_multipane, (ViewGroup) seslTimePicker, true);
        } else {
            layoutInflaterFrom.inflate(R.layout.sesl_spinning_datepicker_time_picker_spinner, (ViewGroup) seslTimePicker, true);
        }
        SeslNumberPicker seslNumberPicker = (SeslNumberPicker) seslTimePicker.findViewById(R.id.sesl_timepicker_hour);
        this.f28884i = seslNumberPicker;
        seslNumberPicker.setPickerContentDescription(context.getResources().getString(R.string.sesl_time_picker_hour));
        seslNumberPicker.setOnEditTextModeChangedListener(c9809a);
        int i15 = 24;
        seslNumberPicker.setOnValueChangedListener(new C4208e(i15, this));
        EditText editText = (EditText) seslNumberPicker.findViewById(R.id.numberpicker_input);
        this.f28887l = editText;
        seslNumberPicker.m1586a();
        editText.setImeOptions(33554437);
        seslNumberPicker.setMaxInputLength(2);
        editText.setOnEditorActionListener(c6606o);
        TextView textView = (TextView) seslTimePicker.findViewById(R.id.sesl_timepicker_divider);
        this.f28889n = textView;
        if (textView != null) {
            String bestDateTimePattern = DateFormat.getBestDateTimePattern(this.f28878c, this.f28880e ? "Hm" : "hm");
            int i16 = 0;
            boolean z11 = false;
            while (true) {
                if (i16 >= bestDateTimePattern.length()) {
                    string = ":";
                    break;
                }
                char cCharAt = bestDateTimePattern.charAt(i16);
                if (cCharAt != ' ') {
                    if (cCharAt == '\'') {
                        if (z11) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bestDateTimePattern.substring(i16));
                            int length = spannableStringBuilder.length();
                            if (1 >= length || spannableStringBuilder.charAt(1) != '\'') {
                                spannableStringBuilder.delete(0, 1);
                                int i17 = length - 1;
                                int i18 = 0;
                                i13 = 0;
                                while (i18 < i17) {
                                    if (spannableStringBuilder.charAt(i18) == '\'') {
                                        int i19 = i18 + 1;
                                        if (i19 >= i17 || spannableStringBuilder.charAt(i19) != '\'') {
                                            spannableStringBuilder.delete(i18, i19);
                                            break;
                                        }
                                        spannableStringBuilder.delete(i18, i19);
                                        i17--;
                                        i13++;
                                        i18 = i19;
                                    } else {
                                        i18++;
                                        i13++;
                                    }
                                }
                            } else {
                                spannableStringBuilder.delete(0, 1);
                                i13 = 1;
                            }
                            string = spannableStringBuilder.subSequence(0, i13).toString();
                            break;
                        }
                    } else if (cCharAt != 'H' && cCharAt != 'K' && cCharAt != 'h' && cCharAt != 'k') {
                        if (z11) {
                            string = Character.toString(bestDateTimePattern.charAt(i16));
                            break;
                        }
                    } else {
                        z11 = true;
                    }
                }
                i16++;
            }
            textView.setText(string);
            Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(0);
            Typeface typefaceCreate = Typeface.create("sec-roboto-condensed-light", 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.create("sec", 0), SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular, false);
            if (!typefaceDefaultFromStyle.equals(typefaceCreate2)) {
                typefaceCreate = typefaceCreate2;
            } else if (typefaceCreate.equals(typefaceCreate2)) {
                typefaceCreate = Typeface.create("sans-serif-thin", 0);
            }
            textView.setTypeface(typefaceCreate);
            Typeface typefaceM20342a = AbstractC10982bd.m20342a(this.f28877b);
            if (typefaceM20342a != null) {
                textView.setTypeface(typefaceM20342a);
            }
        }
        Resources resources = this.f28876a.getResources();
        int i21 = resources.getConfiguration().smallestScreenWidthDp;
        if (i21 >= 600) {
            this.f28870B = resources.getDimensionPixelSize(R.dimen.sesl_time_picker_dialog_min_width);
        } else {
            this.f28870B = (int) (TypedValue.applyDimension(1, i21, resources.getDisplayMetrics()) + 0.5f);
        }
        this.f28871C = resources.getDimensionPixelSize(R.dimen.sesl_time_picker_spinner_height);
        SeslNumberPicker seslNumberPicker2 = (SeslNumberPicker) this.f28876a.findViewById(R.id.sesl_timepicker_minute);
        this.f28885j = seslNumberPicker2;
        seslNumberPicker2.m1586a();
        seslNumberPicker2.setMinValue(0);
        seslNumberPicker2.setMaxValue(59);
        seslNumberPicker2.setOnLongPressUpdateInterval(100L);
        seslNumberPicker2.setSkipValuesOnLongPressEnabled(true);
        seslNumberPicker2.setFormatter(SeslNumberPicker.getTwoDigitFormatter());
        seslNumberPicker2.setPickerContentDescription(context.getResources().getString(R.string.sesl_time_picker_minute));
        seslNumberPicker2.setOnEditTextModeChangedListener(this.f28874F);
        seslNumberPicker2.setOnValueChangedListener(new C0009b(i15, this));
        EditText editText2 = (EditText) seslNumberPicker2.findViewById(R.id.numberpicker_input);
        this.f28888m = editText2;
        editText2.setImeOptions(33554438);
        seslNumberPicker2.setMaxInputLength(2);
        editText2.setOnEditorActionListener(this.f28875G);
        String[] strArr = new String[2];
        DateFormatSymbols dateFormatSymbols = new DateFormatSymbols((Class<? extends android.icu.util.Calendar>) GregorianCalendar.class, context.getResources().getConfiguration().locale);
        String[] amPmStrings = dateFormatSymbols.getAmPmStrings();
        try {
            cls = Class.forName("android.icu.text.DateFormatSymbols");
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        Method methodM21106e = AbstractC11804m6.m21106e("com.samsung.sesl.icu.SemDateFormatSymbols", "getAmpmNarrowStrings", cls);
        Object objM21109h = methodM21106e != null ? AbstractC11804m6.m21109h(null, methodM21106e, dateFormatSymbols) : null;
        String[] amPmStrings2 = objM21109h instanceof String[] ? (String[]) objM21109h : new java.text.DateFormatSymbols().getAmPmStrings();
        String language = Locale.getDefault().getLanguage();
        if ("lo".equals(language) || "ar".equals(language) || "fa".equals(language) || "ur".equals(language)) {
            strArr[0] = amPmStrings[0];
            strArr[1] = amPmStrings[1];
        } else {
            strArr[0] = amPmStrings[0].length() > 4 ? amPmStrings2[0] : amPmStrings[0];
            strArr[1] = amPmStrings[1].length() > 4 ? amPmStrings2[1] : amPmStrings[1];
        }
        View viewFindViewById = this.f28876a.findViewById(R.id.sesl_timepicker_ampm);
        this.f28891p = this.f28876a.findViewById(R.id.sesl_datetimepicker_padding_right);
        View viewFindViewById2 = this.f28876a.findViewById(R.id.sesl_datetimepicker_padding_left);
        this.f28892q = viewFindViewById2;
        this.f28894s = this.f28876a.findViewById(R.id.sesl_timepicker_padding_left);
        this.f28893r = this.f28876a.findViewById(R.id.sesl_timepicker_padding_right);
        this.f28895t = (LinearLayout) this.f28876a.findViewById(R.id.sesl_timepicker_hour_minute_layout);
        View viewFindViewById3 = this.f28876a.findViewById(R.id.sesl_timepicker_ampm_picker_margin);
        this.f28890o = viewFindViewById3;
        SeslNumberPicker seslNumberPicker3 = (SeslNumberPicker) viewFindViewById;
        this.f28886k = seslNumberPicker3;
        C0581a c0581a = seslNumberPicker3.f2405a;
        c0581a.f2487i0 = true;
        EditText editText3 = c0581a.f2477f;
        int dimensionPixelSize = ((Context) c0581a.f19915c).getResources().getDimensionPixelSize(R.dimen.sesl_time_picker_spinner_am_pm_text_size);
        c0581a.f2492l = dimensionPixelSize;
        c0581a.f2520z.setTextSize(dimensionPixelSize);
        editText3.setTextSize(0, c0581a.f2492l);
        if (c0581a.f2489j0) {
            if (c0581a.f2491k0) {
                c0581a.m1609V(false);
            }
            editText3.setAccessibilityDelegate(null);
            c0581a.f2489j0 = false;
        }
        seslNumberPicker3.setMinValue(0);
        seslNumberPicker3.setMaxValue(1);
        seslNumberPicker3.setDisplayedValues(strArr);
        seslNumberPicker3.setOnValueChangedListener(new C8642l(25, this));
        EditText editText4 = (EditText) seslNumberPicker3.findViewById(R.id.numberpicker_input);
        editText4.setInputType(0);
        editText4.setCursorVisible(false);
        editText4.setFocusable(false);
        editText4.setFocusableInTouchMode(false);
        byte directionality = Character.getDirectionality(strArr[0].charAt(0));
        boolean z12 = directionality == 1 || directionality == 2;
        Locale locale2 = this.f28878c;
        byte directionality2 = Character.getDirectionality(locale2.getDisplayName(locale2).charAt(0));
        boolean z13 = directionality2 == 1 || directionality2 == 2;
        boolean zStartsWith = DateFormat.getBestDateTimePattern(this.f28878c, "hm").startsWith("a");
        if ((zStartsWith && z13 == z12) || (!zStartsWith && z13 != z12)) {
            ViewGroup viewGroup = (ViewGroup) this.f28876a.findViewById(R.id.sesl_timepicker_layout);
            viewGroup.removeView(seslNumberPicker3);
            viewGroup.removeView(viewFindViewById3);
            int iIndexOfChild = this.f28869A ? viewGroup.indexOfChild(viewFindViewById2) + 1 : 1;
            viewGroup.addView(viewFindViewById3, iIndexOfChild);
            viewGroup.addView(seslNumberPicker3, iIndexOfChild);
        }
        m14670c();
        m14678k();
        m14677j();
        Calendar calendar = this.f28897v;
        if (calendar != null) {
            m14673f(calendar.get(11), true);
            m14675h(this.f28897v.get(12));
        }
        if (!this.f28896u) {
            this.f28885j.setEnabled(false);
            TextView textView2 = this.f28889n;
            if (textView2 != null) {
                textView2.setEnabled(false);
            }
            this.f28884i.setEnabled(false);
            seslNumberPicker3.setEnabled(false);
            this.f28896u = false;
        }
        if (this.f28876a.getImportantForAccessibility() == 0) {
            this.f28876a.setImportantForAccessibility(1);
        }
        EditText[] editTextArr = this.f28873E;
        editTextArr[0] = this.f28884i.getEditText();
        editTextArr[1] = seslNumberPicker2.getEditText();
        editTextArr[0].addTextChangedListener(new C6603m0(this, 0));
        editTextArr[1].addTextChangedListener(new C6603m0(this, 1));
        int i22 = 2;
        editTextArr[0].setOnKeyListener(new ViewOnKeyListenerC6582c(i22, this));
        editTextArr[1].setOnKeyListener(new ViewOnKeyListenerC6582c(i22, this));
        if (this.f28869A) {
            float dimensionPixelSize2 = (resources.getDimensionPixelSize(R.dimen.sesl_spinning_date_picker_date_spinner_text_size) * 160.0f) / resources.getDisplayMetrics().densityDpi;
            m14676i(dimensionPixelSize2, 0);
            m14676i(dimensionPixelSize2, 1);
            m14676i(dimensionPixelSize2, 3);
            m14676i(dimensionPixelSize2, 2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14668a(C6605n0 c6605n0) {
        EditText editText = c6605n0.f28888m;
        SeslTimePicker seslTimePicker = c6605n0.f28876a;
        EditText editText2 = c6605n0.f28887l;
        InputMethodManager inputMethodManager = (InputMethodManager) c6605n0.f28877b.getSystemService("input_method");
        if (inputMethodManager != null) {
            if (inputMethodManager.isActive(editText2)) {
                inputMethodManager.hideSoftInputFromWindow(seslTimePicker.getWindowToken(), 0);
                if (editText2 != null) {
                    editText2.clearFocus();
                    return;
                }
                return;
            }
            if (inputMethodManager.isActive(editText)) {
                inputMethodManager.hideSoftInputFromWindow(seslTimePicker.getWindowToken(), 0);
                if (editText != null) {
                    editText.clearFocus();
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m14669b() {
        int value = this.f28884i.getValue();
        if (this.f28880e) {
            return value;
        }
        return this.f28881f ? value % 12 : (value % 12) + 12;
    }

    /* JADX INFO: renamed from: c */
    public final void m14670c() {
        String bestDateTimePattern = DateFormat.getBestDateTimePattern(this.f28878c, this.f28880e ? "Hm" : "hm");
        int length = bestDateTimePattern.length();
        this.f28898w = false;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = bestDateTimePattern.charAt(i11);
            if (cCharAt == 'H' || cCharAt == 'h' || cCharAt == 'K' || cCharAt == 'k') {
                this.f28899x = cCharAt;
                int i12 = i11 + 1;
                if (i12 >= length || cCharAt != bestDateTimePattern.charAt(i12)) {
                    return;
                }
                this.f28898w = true;
                return;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m14671d(AccessibilityEvent accessibilityEvent) {
        int i11 = this.f28880e ? 129 : 65;
        this.f28897v.set(11, m14669b());
        this.f28897v.set(12, this.f28885j.getValue());
        accessibilityEvent.getText().add(DateUtils.formatDateTime(this.f28877b, this.f28897v.getTimeInMillis(), i11));
    }

    /* JADX INFO: renamed from: e */
    public final void m14672e() {
        InterfaceC6599k0 interfaceC6599k0 = this.f28879d;
        if (interfaceC6599k0 != null) {
            int iM14669b = m14669b();
            int value = this.f28885j.getValue();
            C10757b c10757b = (C10757b) interfaceC6599k0;
            EditEventDialog editEventDialog = c10757b.f42911a;
            TextView textView = c10757b.f42912b;
            TextView textView2 = c10757b.f42913c;
            TextView textView3 = c10757b.f42914d;
            TextView textView4 = c10757b.f42915e;
            EditEventDialog$show$dialog$1 editEventDialog$show$dialog$1 = c10757b.f42916f;
            EditText editText = c10757b.f42917g;
            EditText editText2 = c10757b.f42918h;
            boolean z9 = editEventDialog.f10282n;
            EditableEvent editableEvent = editEventDialog.f10272d;
            if (z9) {
                return;
            }
            if (editEventDialog.f10281m == 2) {
                editEventDialog.f10274f = true;
                LocalDateTime localDateTimeAtTime = editEventDialog.m5570h(editableEvent.getEndMillis()).toLocalDate().atTime(iM14669b, value);
                AbstractC6405j.m14277e(localDateTimeAtTime, "atTime(...)");
                editEventDialog.m5567b(localDateTimeAtTime);
            } else {
                LocalDateTime localDateTimeAtTime2 = editEventDialog.m5570h(editableEvent.getStartMillis()).toLocalDate().atTime(iM14669b, value);
                AbstractC6405j.m14277e(localDateTimeAtTime2, "atTime(...)");
                editEventDialog.m5568c(localDateTimeAtTime2);
            }
            EditEventDialog.m5565f(editText, editText2, textView, textView2, textView3, textView4, editEventDialog$show$dialog$1, editEventDialog);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m14673f(int i11, boolean z9) {
        if (i11 == m14669b()) {
            return;
        }
        if (!this.f28880e) {
            if (i11 >= 12) {
                this.f28881f = false;
                if (i11 > 12) {
                    i11 -= 12;
                }
            } else {
                this.f28881f = true;
                if (i11 == 0) {
                    i11 = 12;
                }
            }
            m14677j();
        }
        this.f28884i.setValue(i11);
        if (z9) {
            m14672e();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m14674g(boolean z9) {
        SeslTimePicker seslTimePicker = this.f28876a;
        if (this.f28900y == z9) {
            return;
        }
        this.f28900y = z9;
        InputMethodManager inputMethodManager = (InputMethodManager) this.f28877b.getSystemService("input_method");
        this.f28884i.setEditTextMode(z9);
        this.f28885j.setEditTextMode(z9);
        if (inputMethodManager != null) {
            if (!this.f28900y) {
                inputMethodManager.hideSoftInputFromWindow(seslTimePicker.getWindowToken(), 0);
                return;
            }
            EditText editText = this.f28888m;
            if (!editText.hasFocus()) {
                editText = this.f28887l;
            }
            if (inputMethodManager.showSoftInput(editText, 0)) {
                return;
            }
            seslTimePicker.postDelayed(new RunnableC0209u(23, this), 20L);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m14675h(int i11) {
        int i12 = this.f28872D;
        SeslNumberPicker seslNumberPicker = this.f28885j;
        if (i12 != 1) {
            if (this.f28900y) {
                seslNumberPicker.setValue(i11);
            } else {
                if (i11 % i12 == 0) {
                    seslNumberPicker.f2405a.m1590A(true);
                } else {
                    seslNumberPicker.f2405a.m1590A(false);
                }
                seslNumberPicker.setValue(i11);
            }
        } else {
            if (i11 == seslNumberPicker.getValue()) {
                String language = Locale.getDefault().getLanguage();
                if ("lo".equals(language) || "ar".equals(language) || "fa".equals(language) || "ur".equals(language) || "my".equals(language)) {
                    seslNumberPicker.setValue(i11);
                    return;
                }
                return;
            }
            seslNumberPicker.setValue(i11);
        }
        m14672e();
    }

    /* JADX INFO: renamed from: i */
    public final void m14676i(float f11, int i11) {
        if (i11 == 0) {
            this.f28884i.setTextSize(f11);
            return;
        }
        SeslNumberPicker seslNumberPicker = this.f28885j;
        if (i11 == 1) {
            seslNumberPicker.setTextSize(f11);
            return;
        }
        if (i11 == 2) {
            this.f28886k.setTextSize(f11);
        } else if (i11 != 3) {
            seslNumberPicker.setTextSize(f11);
        } else {
            this.f28889n.setTextSize(1, f11);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m14677j() {
        boolean z9 = this.f28880e;
        View view = this.f28891p;
        LinearLayout linearLayout = this.f28895t;
        TextView textView = this.f28889n;
        boolean z11 = this.f28869A;
        View view2 = this.f28890o;
        SeslNumberPicker seslNumberPicker = this.f28886k;
        View view3 = this.f28893r;
        View view4 = this.f28894s;
        if (z9) {
            view2.setVisibility(8);
            seslNumberPicker.setVisibility(8);
            if (z11) {
                view3.setVisibility(0);
                view.setVisibility(8);
                this.f28892q.setVisibility(8);
                return;
            } else {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1, 560.0f);
                view4.setLayoutParams(layoutParams);
                view3.setLayoutParams(layoutParams);
                textView.setLayoutParams(layoutParams);
                linearLayout.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 3080.0f));
                return;
            }
        }
        seslNumberPicker.setValue(!this.f28881f ? 1 : 0);
        seslNumberPicker.setVisibility(0);
        view2.setVisibility(0);
        if (z11) {
            view4.setVisibility(8);
            view3.setVisibility(8);
            view.setVisibility(0);
        } else {
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -1, 270.0f);
            view4.setLayoutParams(layoutParams2);
            view3.setLayoutParams(layoutParams2);
            textView.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 180.0f));
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 2700.0f));
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m14678k() {
        boolean z9 = this.f28880e;
        SeslNumberPicker seslNumberPicker = this.f28884i;
        if (z9) {
            if (this.f28899x == 'k') {
                seslNumberPicker.setMinValue(1);
                seslNumberPicker.setMaxValue(24);
            } else {
                seslNumberPicker.setMinValue(0);
                seslNumberPicker.setMaxValue(23);
            }
        } else if (this.f28899x == 'K') {
            seslNumberPicker.setMinValue(0);
            seslNumberPicker.setMaxValue(11);
        } else {
            seslNumberPicker.setMinValue(1);
            seslNumberPicker.setMaxValue(12);
        }
        seslNumberPicker.setFormatter(this.f28898w ? SeslNumberPicker.getTwoDigitFormatter() : null);
    }
}
