package p278l5;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.picker.widget.SeslDatePickerSpinnerLayout;
import androidx.picker.widget.SeslNumberPicker;
import com.samsung.android.app.smartcapture.R;
import java.util.Calendar;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: renamed from: l5.p */
/* JADX INFO: loaded from: classes.dex */
public final class C6607p implements TextWatcher {

    /* JADX INFO: renamed from: H */
    public final boolean f28904H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ SeslDatePickerSpinnerLayout f28905L;

    /* JADX INFO: renamed from: a */
    public final int f28906a;

    /* JADX INFO: renamed from: b */
    public final int f28907b;

    /* JADX INFO: renamed from: c */
    public final int f28908c;

    /* JADX INFO: renamed from: d */
    public final int f28909d;

    /* JADX INFO: renamed from: e */
    public String f28910e;

    /* JADX INFO: renamed from: f */
    public int f28911f = 0;

    /* JADX INFO: renamed from: s */
    public boolean f28912s;

    public C6607p(SeslDatePickerSpinnerLayout seslDatePickerSpinnerLayout, int i11, int i12, boolean z9) {
        this.f28905L = seslDatePickerSpinnerLayout;
        this.f28906a = i11;
        this.f28907b = i12;
        this.f28904H = z9;
        int i13 = i12 - 1;
        this.f28909d = i13;
        if (i13 < 0) {
            this.f28909d = 2;
        }
        int i14 = i12 + 1;
        this.f28908c = i14 > 2 ? -1 : i14;
    }

    /* JADX INFO: renamed from: a */
    public final void m14679a() {
        SeslDatePickerSpinnerLayout seslDatePickerSpinnerLayout = this.f28905L;
        AccessibilityManager accessibilityManager = (AccessibilityManager) seslDatePickerSpinnerLayout.f2386b.getSystemService("accessibility");
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            seslDatePickerSpinnerLayout.getClass();
            int i11 = this.f28908c;
            if (i11 >= 0) {
                if (!seslDatePickerSpinnerLayout.f2401r2[this.f28909d].isFocused()) {
                    seslDatePickerSpinnerLayout.f2401r2[i11].requestFocus();
                }
                EditText[] editTextArr = seslDatePickerSpinnerLayout.f2401r2;
                int i12 = this.f28907b;
                if (editTextArr[i12].isFocused()) {
                    seslDatePickerSpinnerLayout.f2401r2[i12].clearFocus();
                }
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        editable.toString();
        int i11 = SeslDatePickerSpinnerLayout.f2379t2;
        this.f28905L.getClass();
    }

    /* JADX INFO: renamed from: b */
    public final void m14680b(int i11, String str) {
        SeslDatePickerSpinnerLayout seslDatePickerSpinnerLayout = this.f28905L;
        String str2 = seslDatePickerSpinnerLayout.f2398o2;
        Context context = seslDatePickerSpinnerLayout.f2386b;
        EditText[] editTextArr = seslDatePickerSpinnerLayout.f2401r2;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        int i12 = this.f28907b;
        if (zIsEmpty) {
            String str3 = this.f28910e;
            Editable text = seslDatePickerSpinnerLayout.f2401r2[i12].getText();
            this.f28912s = true;
            text.replace(0, text.length(), str3);
            this.f28912s = false;
            if (str3.length() >= this.f28906a) {
                editTextArr[i12].selectAll();
            } else {
                editTextArr[i12].setSelection(str3.length());
            }
        } else {
            Editable text2 = seslDatePickerSpinnerLayout.f2401r2[i12].getText();
            this.f28912s = true;
            text2.replace(0, text2.length(), str);
            this.f28912s = false;
        }
        if (i11 != 0) {
            editTextArr[i12].setSelection(i11);
        }
        if (seslDatePickerSpinnerLayout.f2399p2 == null) {
            seslDatePickerSpinnerLayout.f2399p2 = Toast.makeText(context, str2, 0);
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.sesl_custom_toast_layout, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(R.id.message)).setText(str2);
            seslDatePickerSpinnerLayout.f2399p2.setView(viewInflate);
        }
        seslDatePickerSpinnerLayout.f2399p2.show();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        Objects.toString(charSequence);
        int i14 = SeslDatePickerSpinnerLayout.f2379t2;
        this.f28905L.getClass();
        this.f28910e = charSequence.toString();
        this.f28911f = i13;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        SeslDatePickerSpinnerLayout seslDatePickerSpinnerLayout = this.f28905L;
        SeslNumberPicker seslNumberPicker = seslDatePickerSpinnerLayout.f2384V1;
        SeslNumberPicker seslNumberPicker2 = seslDatePickerSpinnerLayout.f2382M;
        EditText[] editTextArr = seslDatePickerSpinnerLayout.f2401r2;
        Locale locale = seslDatePickerSpinnerLayout.f2380H;
        SeslNumberPicker seslNumberPicker3 = seslDatePickerSpinnerLayout.f2383Q;
        Objects.toString(charSequence);
        int i14 = SeslDatePickerSpinnerLayout.f2379t2;
        if (this.f28912s || charSequence.toString().equals(this.f28910e)) {
            return;
        }
        int length = charSequence.length();
        String string = charSequence.toString();
        int i15 = this.f28907b;
        String str = (String) editTextArr[i15].getTag();
        if ((str == null || !("onClick".equals(str) || "onLongClick".equals(str))) && editTextArr[i15].isFocused()) {
            boolean z9 = this.f28904H;
            int i16 = this.f28906a;
            if (z9) {
                if (seslDatePickerSpinnerLayout.m1585o() && this.f28911f == 1) {
                    int minValue = seslNumberPicker3.getMinValue();
                    int i17 = Integer.parseInt(string);
                    if (length == i16) {
                        if (i17 >= minValue) {
                            m14679a();
                            return;
                        } else if (Character.getNumericValue(string.charAt(0)) < 2) {
                            m14680b(1, Character.toString(string.charAt(0)));
                            return;
                        } else {
                            m14680b(0, "");
                            return;
                        }
                    }
                    if (length > 0) {
                        if (minValue >= 10 && "0".equals(string)) {
                            m14680b(0, "");
                            return;
                        }
                        if ("1".equals(string) || "0".equals(string)) {
                            return;
                        }
                        if (i17 < minValue) {
                            m14680b(0, "");
                            return;
                        } else {
                            m14679a();
                            return;
                        }
                    }
                    return;
                }
                String str2 = this.f28910e;
                if (TextUtils.isEmpty(str2) || !Character.isDigit(str2.charAt(0))) {
                    if (length >= i16) {
                        String language = locale.getLanguage();
                        if (!"ar".equals(language) && !"fa".equals(language) && !"ur".equals(language)) {
                            m14679a();
                            return;
                        }
                        if (TextUtils.isEmpty(this.f28910e)) {
                            for (int i18 = 0; i18 < seslDatePickerSpinnerLayout.f2402s; i18++) {
                                if (string.equals(seslDatePickerSpinnerLayout.f2396m2[i18])) {
                                    m14679a();
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    String language2 = locale.getLanguage();
                    if (("hi".equals(language2) || "ta".equals(language2) || "ml".equals(language2) || "te".equals(language2) || "or".equals(language2) || "ne".equals(language2) || "as".equals(language2) || "bn".equals(language2) || "gu".equals(language2) || "si".equals(language2) || "pa".equals(language2) || "kn".equals(language2) || "mr".equals(language2) || "fa".equals(locale.getLanguage())) && length > 0) {
                        if (TextUtils.isEmpty(string) || !Character.isDigit(string.charAt(0))) {
                            m14679a();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.f28911f == 1) {
                if (i16 >= 3) {
                    int minValue2 = seslNumberPicker.getMinValue();
                    int maxValue = seslNumberPicker.getMaxValue();
                    int i19 = Integer.parseInt(string);
                    if (this.f28910e.length() >= length || length != i16) {
                        int i21 = length - 1;
                        int iPow = (int) (1000.0d / Math.pow(10.0d, i21));
                        String strSubstring = length != 1 ? string.substring(0, i21) : "";
                        if (i19 < minValue2 / iPow || i19 > maxValue / iPow) {
                            m14680b(i21, strSubstring);
                            return;
                        }
                        return;
                    }
                    if (i19 < minValue2 || i19 > maxValue) {
                        m14680b(3, string.substring(0, 3));
                        return;
                    }
                    int value = seslDatePickerSpinnerLayout.m1585o() ? seslNumberPicker3.getValue() - 1 : seslNumberPicker3.getValue();
                    seslDatePickerSpinnerLayout.f2387c.clear();
                    seslDatePickerSpinnerLayout.f2387c.set(i19, value, seslNumberPicker2.getValue());
                    Calendar calendar = Calendar.getInstance();
                    calendar.clear();
                    calendar.set(seslDatePickerSpinnerLayout.f2388d.get(1), seslDatePickerSpinnerLayout.f2388d.get(2), seslDatePickerSpinnerLayout.f2388d.get(5));
                    if (seslDatePickerSpinnerLayout.f2387c.before(calendar) || seslDatePickerSpinnerLayout.f2387c.after(seslDatePickerSpinnerLayout.f2389e)) {
                        m14680b(3, string.substring(0, 3));
                        return;
                    } else {
                        m14679a();
                        return;
                    }
                }
                int minValue3 = seslNumberPicker2.getMinValue();
                int i22 = Integer.parseInt(string);
                if (this.f28910e.length() < length && length == i16) {
                    if (i22 >= minValue3) {
                        m14679a();
                        return;
                    } else if (Character.getNumericValue(string.charAt(0)) < 4) {
                        m14680b(1, Character.toString(string.charAt(0)));
                        return;
                    } else {
                        m14680b(0, "");
                        return;
                    }
                }
                if ((minValue3 >= 10 && i22 == 0) || ((minValue3 >= 20 && (i22 == 0 || i22 == 1)) || (minValue3 >= 30 && (i22 == 0 || i22 == 1 || i22 == 2)))) {
                    m14680b(0, "");
                    return;
                }
                if (i22 > 3) {
                    if (i22 < minValue3) {
                        m14680b(0, "");
                        return;
                    }
                    m14679a();
                }
                if ((seslDatePickerSpinnerLayout.m1585o() ? seslNumberPicker3.getValue() - 1 : seslNumberPicker3.getValue()) == 1 && i22 == 3) {
                    if (i22 < minValue3) {
                        m14680b(0, "");
                    } else {
                        m14679a();
                    }
                }
            }
        }
    }
}
