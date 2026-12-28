package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.AbsSavedState;
import androidx.appcompat.widget.SeslSeekBar;
import com.samsung.android.app.smartcapture.R;
import p115e8.C4208e;
import p278l5.ViewOnKeyListenerC6582c;
import p303m5.AbstractC7171f0;
import p303m5.C7173g0;

/* JADX INFO: loaded from: classes.dex */
public class SeekBarPreference extends Preference {

    /* JADX INFO: renamed from: Q2 */
    public int f2609Q2;

    /* JADX INFO: renamed from: R2 */
    public int f2610R2;

    /* JADX INFO: renamed from: S2 */
    public int f2611S2;

    /* JADX INFO: renamed from: T2 */
    public int f2612T2;

    /* JADX INFO: renamed from: U2 */
    public boolean f2613U2;

    /* JADX INFO: renamed from: V2 */
    public SeslSeekBar f2614V2;

    /* JADX INFO: renamed from: W2 */
    public final boolean f2615W2;

    /* JADX INFO: renamed from: X2 */
    public final boolean f2616X2;

    /* JADX INFO: renamed from: Y2 */
    public final C4208e f2617Y2;

    /* JADX INFO: renamed from: Z2 */
    public final ViewOnKeyListenerC6582c f2618Z2;

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarPreferenceStyle, 0);
        this.f2617Y2 = new C4208e(26, this);
        this.f2618Z2 = new ViewOnKeyListenerC6582c(3, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC7171f0.f30484k, R.attr.seekBarPreferenceStyle, 0);
        this.f2610R2 = typedArrayObtainStyledAttributes.getInt(3, 0);
        int i11 = typedArrayObtainStyledAttributes.getInt(1, 100);
        int i12 = this.f2610R2;
        i11 = i11 < i12 ? i12 : i11;
        if (i11 != this.f2611S2) {
            this.f2611S2 = i11;
            mo1624k();
        }
        int i13 = typedArrayObtainStyledAttributes.getInt(4, 0);
        if (i13 != this.f2612T2) {
            this.f2612T2 = Math.min(this.f2611S2 - this.f2610R2, Math.abs(i13));
            mo1624k();
        }
        this.f2615W2 = typedArrayObtainStyledAttributes.getBoolean(2, true);
        typedArrayObtainStyledAttributes.getBoolean(5, false);
        this.f2616X2 = typedArrayObtainStyledAttributes.getBoolean(6, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: G */
    public final void m1663G(int i11, boolean z9) {
        int i12 = this.f2610R2;
        if (i11 < i12) {
            i11 = i12;
        }
        int i13 = this.f2611S2;
        if (i11 > i13) {
            i11 = i13;
        }
        if (i11 != this.f2609Q2) {
            this.f2609Q2 = i11;
            if (m1640E()) {
                int i14 = ~i11;
                if (m1640E()) {
                    i14 = this.f2566b.m15504b().getInt(this.f2563Y, i14);
                }
                if (i11 != i14) {
                    SharedPreferences.Editor editorM15503a = this.f2566b.m15503a();
                    editorM15503a.putInt(this.f2563Y, i11);
                    if (!this.f2566b.f30458e) {
                        editorM15503a.apply();
                    }
                }
            }
            if (z9) {
                mo1624k();
            }
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: o */
    public final void mo1620o(PreferenceViewHolder preferenceViewHolder) {
        super.mo1620o(preferenceViewHolder);
        preferenceViewHolder.f2861a.setOnKeyListener(this.f2618Z2);
        SeslSeekBar seslSeekBar = (SeslSeekBar) preferenceViewHolder.m1662q(R.id.seekbar);
        this.f2614V2 = seslSeekBar;
        if (seslSeekBar == null) {
            Log.e("SeekBarPreference", "SeekBar view is null in onBindViewHolder.");
            return;
        }
        seslSeekBar.setOnSeekBarChangeListener(this.f2617Y2);
        this.f2614V2.setMax(this.f2611S2 - this.f2610R2);
        int i11 = this.f2612T2;
        if (i11 != 0) {
            this.f2614V2.setKeyProgressIncrement(i11);
        } else {
            this.f2612T2 = this.f2614V2.getKeyProgressIncrement();
        }
        this.f2614V2.setProgress(this.f2609Q2 - this.f2610R2);
        this.f2614V2.setEnabled(mo1649i());
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: r */
    public final Object mo1627r(TypedArray typedArray, int i11) {
        return Integer.valueOf(typedArray.getInt(i11, 0));
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: s */
    public final void mo1628s(Parcelable parcelable) {
        if (!parcelable.getClass().equals(C7173g0.class)) {
            super.mo1628s(parcelable);
            return;
        }
        C7173g0 c7173g0 = (C7173g0) parcelable;
        super.mo1628s(c7173g0.getSuperState());
        this.f2609Q2 = c7173g0.f30488a;
        this.f2610R2 = c7173g0.f30489b;
        this.f2611S2 = c7173g0.f30490c;
        mo1624k();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: t */
    public final Parcelable mo1629t() {
        super.mo1629t();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.f2575l2) {
            return absSavedState;
        }
        C7173g0 c7173g0 = new C7173g0();
        c7173g0.f30488a = this.f2609Q2;
        c7173g0.f30489b = this.f2610R2;
        c7173g0.f30490c = this.f2611S2;
        return c7173g0;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: u */
    public final void mo1630u(Object obj) {
        if (obj == null) {
            obj = 0;
        }
        int iIntValue = ((Integer) obj).intValue();
        if (m1640E()) {
            iIntValue = this.f2566b.m15504b().getInt(this.f2563Y, iIntValue);
        }
        m1663G(iIntValue, true);
    }
}
