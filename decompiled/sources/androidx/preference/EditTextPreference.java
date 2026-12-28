package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import com.samsung.android.app.smartcapture.R;
import p276l3.AbstractC6550b;
import p303m5.AbstractC7171f0;
import p303m5.C7166d;
import p509vt.C10806c;

/* JADX INFO: loaded from: classes.dex */
public class EditTextPreference extends DialogPreference {

    /* JADX INFO: renamed from: W2 */
    public String f2532W2;

    /* JADX WARN: Illegal instructions before constructor call */
    public EditTextPreference(Context context, AttributeSet attributeSet) {
        int iM14599b = AbstractC6550b.m14599b(context, R.attr.editTextPreferenceStyle, android.R.attr.editTextPreferenceStyle);
        super(context, attributeSet, iM14599b, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC7171f0.f30476c, iM14599b, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(0, typedArrayObtainStyledAttributes.getBoolean(0, false))) {
            if (C10806c.f43110b == null) {
                C10806c.f43110b = new C10806c((byte) 0, 10);
            }
            this.f2547G2 = C10806c.f43110b;
            mo1624k();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: D */
    public final boolean mo1625D() {
        return TextUtils.isEmpty(this.f2532W2) || super.mo1625D();
    }

    /* JADX INFO: renamed from: G */
    public final void m1626G(String str) {
        boolean zMo1625D = mo1625D();
        this.f2532W2 = str;
        m1656x(str);
        boolean zMo1625D2 = mo1625D();
        if (zMo1625D2 != zMo1625D) {
            mo1651l(zMo1625D2);
        }
        mo1624k();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: r */
    public final Object mo1627r(TypedArray typedArray, int i11) {
        return typedArray.getString(i11);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: s */
    public final void mo1628s(Parcelable parcelable) {
        if (!parcelable.getClass().equals(C7166d.class)) {
            super.mo1628s(parcelable);
            return;
        }
        C7166d c7166d = (C7166d) parcelable;
        super.mo1628s(c7166d.getSuperState());
        m1626G(c7166d.f30464a);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: t */
    public final Parcelable mo1629t() {
        super.mo1629t();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.f2575l2) {
            return absSavedState;
        }
        C7166d c7166d = new C7166d();
        c7166d.f30464a = this.f2532W2;
        return c7166d;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: u */
    public final void mo1630u(Object obj) {
        m1626G(m1648g((String) obj));
    }
}
