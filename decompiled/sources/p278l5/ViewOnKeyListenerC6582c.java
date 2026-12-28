package p278l5;

import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.widget.SeslSeekBar;
import androidx.picker.widget.SeslDatePicker;
import androidx.picker.widget.SeslDatePickerSpinnerLayout;
import androidx.preference.SeekBarPreference;

/* JADX INFO: renamed from: l5.c */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnKeyListenerC6582c implements View.OnKeyListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28756a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f28757b;

    public /* synthetic */ ViewOnKeyListenerC6582c(int i11, Object obj) {
        this.f28756a = i11;
        this.f28757b = obj;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i11, KeyEvent keyEvent) {
        int i12 = this.f28756a;
        Object obj = this.f28757b;
        switch (i12) {
            case 0:
                SeslDatePicker seslDatePicker = (SeslDatePicker) obj;
                if (seslDatePicker.f2319H) {
                    seslDatePicker.f2351e = false;
                }
                if (keyEvent.getAction() == 1 || keyEvent.getAction() == 3) {
                    seslDatePicker.m1566n();
                }
                return false;
            case 1:
                SeslDatePickerSpinnerLayout seslDatePickerSpinnerLayout = (SeslDatePickerSpinnerLayout) obj;
                keyEvent.toString();
                int i13 = SeslDatePickerSpinnerLayout.f2379t2;
                seslDatePickerSpinnerLayout.getClass();
                if (keyEvent.getAction() == 1) {
                    if (i11 == 23) {
                        int i14 = seslDatePickerSpinnerLayout.getResources().getConfiguration().keyboard;
                    } else {
                        if (i11 == 61) {
                            return true;
                        }
                        if (i11 == 66 || i11 == 160) {
                            if (!seslDatePickerSpinnerLayout.f2385a) {
                                return true;
                            }
                            EditText editText = (EditText) view;
                            if ((editText.getImeOptions() & 5) == 5) {
                                View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(seslDatePickerSpinnerLayout.f2381L, view, 2);
                                if (viewFindNextFocus == null) {
                                    return true;
                                }
                                viewFindNextFocus.requestFocus();
                                return true;
                            }
                            if ((editText.getImeOptions() & 6) != 6) {
                                return true;
                            }
                            seslDatePickerSpinnerLayout.m1582l();
                            seslDatePickerSpinnerLayout.m1576d(false);
                            return true;
                        }
                    }
                }
                return false;
            case 2:
                C6605n0 c6605n0 = (C6605n0) obj;
                if (keyEvent.getAction() == 1) {
                    if (i11 != 23) {
                        if (i11 == 61) {
                            return true;
                        }
                        if (i11 == 66 || i11 == 160) {
                            if (!c6605n0.f28900y) {
                                return true;
                            }
                            EditText editText2 = (EditText) view;
                            if ((editText2.getImeOptions() & 5) == 5) {
                                View viewFindNextFocus2 = FocusFinder.getInstance().findNextFocus(c6605n0.f28876a, view, 2);
                                if (viewFindNextFocus2 == null) {
                                    return true;
                                }
                                viewFindNextFocus2.requestFocus();
                                return true;
                            }
                            if ((editText2.getImeOptions() & 6) != 6) {
                                return true;
                            }
                            C6605n0.m14668a(c6605n0);
                            c6605n0.m14674g(false);
                            return true;
                        }
                    } else if (c6605n0.f28876a.getResources().getConfiguration().keyboard != 3) {
                        return true;
                    }
                }
                return false;
            default:
                if (keyEvent.getAction() != 0) {
                    return false;
                }
                SeekBarPreference seekBarPreference = (SeekBarPreference) obj;
                if ((!seekBarPreference.f2615W2 && (i11 == 21 || i11 == 22)) || i11 == 23 || i11 == 66) {
                    return false;
                }
                SeslSeekBar seslSeekBar = seekBarPreference.f2614V2;
                if (seslSeekBar != null) {
                    return seslSeekBar.onKeyDown(i11, keyEvent);
                }
                Log.e("SeekBarPreference", "SeekBar view is null and hence cannot be adjusted.");
                return false;
        }
    }
}
