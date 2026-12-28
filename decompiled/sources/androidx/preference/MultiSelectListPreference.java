package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import com.samsung.android.app.smartcapture.R;
import java.util.HashSet;
import java.util.Set;
import p276l3.AbstractC6550b;
import p303m5.AbstractC7171f0;
import p303m5.C7178j;

/* JADX INFO: loaded from: classes.dex */
public class MultiSelectListPreference extends DialogPreference {

    /* JADX INFO: renamed from: W2 */
    public final CharSequence[] f2538W2;

    /* JADX INFO: renamed from: X2 */
    public final CharSequence[] f2539X2;

    /* JADX INFO: renamed from: Y2 */
    public final HashSet f2540Y2;

    /* JADX WARN: Illegal instructions before constructor call */
    public MultiSelectListPreference(Context context, AttributeSet attributeSet) {
        int iM14599b = AbstractC6550b.m14599b(context, R.attr.dialogPreferenceStyle, android.R.attr.dialogPreferenceStyle);
        super(context, attributeSet, iM14599b, 0);
        this.f2540Y2 = new HashSet();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC7171f0.f30478e, iM14599b, 0);
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(2);
        this.f2538W2 = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(0) : textArray;
        CharSequence[] textArray2 = typedArrayObtainStyledAttributes.getTextArray(3);
        this.f2539X2 = textArray2 == null ? typedArrayObtainStyledAttributes.getTextArray(1) : textArray2;
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: G */
    public final void m1635G(Set set) {
        HashSet hashSet = this.f2540Y2;
        hashSet.clear();
        hashSet.addAll(set);
        if (m1640E()) {
            if (!set.equals(m1640E() ? this.f2566b.m15504b().getStringSet(this.f2563Y, null) : null)) {
                SharedPreferences.Editor editorM15503a = this.f2566b.m15503a();
                editorM15503a.putStringSet(this.f2563Y, set);
                if (!this.f2566b.f30458e) {
                    editorM15503a.apply();
                }
            }
        }
        mo1624k();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: r */
    public final Object mo1627r(TypedArray typedArray, int i11) {
        CharSequence[] textArray = typedArray.getTextArray(i11);
        HashSet hashSet = new HashSet();
        for (CharSequence charSequence : textArray) {
            hashSet.add(charSequence.toString());
        }
        return hashSet;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: s */
    public final void mo1628s(Parcelable parcelable) {
        if (!parcelable.getClass().equals(C7178j.class)) {
            super.mo1628s(parcelable);
            return;
        }
        C7178j c7178j = (C7178j) parcelable;
        super.mo1628s(c7178j.getSuperState());
        m1635G(c7178j.f30500a);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: t */
    public final Parcelable mo1629t() {
        super.mo1629t();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.f2575l2) {
            return absSavedState;
        }
        C7178j c7178j = new C7178j();
        c7178j.f30500a = this.f2540Y2;
        return c7178j;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: u */
    public final void mo1630u(Object obj) {
        Set<String> stringSet = (Set) obj;
        if (m1640E()) {
            stringSet = this.f2566b.m15504b().getStringSet(this.f2563Y, stringSet);
        }
        m1635G(stringSet);
    }
}
