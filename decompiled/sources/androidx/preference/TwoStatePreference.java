package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.View;
import android.widget.TextView;
import p303m5.C7179j0;

/* JADX INFO: loaded from: classes.dex */
public abstract class TwoStatePreference extends Preference {

    /* JADX INFO: renamed from: Q2 */
    public boolean f2632Q2;

    /* JADX INFO: renamed from: R2 */
    public CharSequence f2633R2;

    /* JADX INFO: renamed from: S2 */
    public CharSequence f2634S2;

    /* JADX INFO: renamed from: T2 */
    public boolean f2635T2;

    /* JADX INFO: renamed from: U2 */
    public boolean f2636U2;

    public TwoStatePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: D */
    public final boolean mo1625D() {
        boolean z9;
        if (this.f2636U2) {
            z9 = this.f2632Q2;
        } else {
            z9 = !this.f2632Q2;
        }
        return z9 || super.mo1625D();
    }

    /* JADX INFO: renamed from: G */
    public final void m1666G(boolean z9) {
        boolean z11 = this.f2632Q2 != z9;
        if (z11 || !this.f2635T2) {
            this.f2632Q2 = z9;
            this.f2635T2 = true;
            if (m1640E()) {
                boolean z12 = !z9;
                if (m1640E()) {
                    z12 = this.f2566b.m15504b().getBoolean(this.f2563Y, z12);
                }
                if (z9 != z12) {
                    SharedPreferences.Editor editorM15503a = this.f2566b.m15503a();
                    editorM15503a.putBoolean(this.f2563Y, z9);
                    if (!this.f2566b.f30458e) {
                        editorM15503a.apply();
                    }
                }
            }
            if (z11) {
                mo1651l(mo1625D());
                mo1624k();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: H */
    public final void m1667H(View view) {
        boolean z9;
        int i11;
        CharSequence charSequenceMo1634h;
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (!this.f2632Q2 || TextUtils.isEmpty(this.f2633R2)) {
                if (this.f2632Q2 || TextUtils.isEmpty(this.f2634S2)) {
                    z9 = true;
                } else {
                    textView.setText(this.f2634S2);
                }
                if (z9) {
                    charSequenceMo1634h = mo1634h();
                    if (!TextUtils.isEmpty(charSequenceMo1634h)) {
                        textView.setText(charSequenceMo1634h);
                        z9 = false;
                    }
                }
                i11 = z9 ? 8 : 0;
                if (i11 != textView.getVisibility()) {
                    textView.setVisibility(i11);
                }
            }
            textView.setText(this.f2633R2);
            z9 = false;
            if (z9) {
                charSequenceMo1634h = mo1634h();
                if (!TextUtils.isEmpty(charSequenceMo1634h)) {
                    textView.setText(charSequenceMo1634h);
                    z9 = false;
                }
            }
            if (z9) {
            }
            if (i11 != textView.getVisibility()) {
                textView.setVisibility(i11);
            }
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: p */
    public void mo1622p() {
        boolean z9 = !this.f2632Q2;
        m1642a(Boolean.valueOf(z9));
        m1666G(z9);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: r */
    public final Object mo1627r(TypedArray typedArray, int i11) {
        return Boolean.valueOf(typedArray.getBoolean(i11, false));
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: s */
    public final void mo1628s(Parcelable parcelable) {
        if (!parcelable.getClass().equals(C7179j0.class)) {
            super.mo1628s(parcelable);
            return;
        }
        C7179j0 c7179j0 = (C7179j0) parcelable;
        super.mo1628s(c7179j0.getSuperState());
        m1666G(c7179j0.f30501a);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: t */
    public final Parcelable mo1629t() {
        super.mo1629t();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.f2575l2) {
            return absSavedState;
        }
        C7179j0 c7179j0 = new C7179j0();
        c7179j0.f30501a = this.f2632Q2;
        return c7179j0;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: u */
    public final void mo1630u(Object obj) {
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (m1640E()) {
            zBooleanValue = this.f2566b.m15504b().getBoolean(this.f2563Y, zBooleanValue);
        }
        m1666G(zBooleanValue);
    }
}
