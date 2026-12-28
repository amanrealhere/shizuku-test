package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.AbsSavedState;
import com.samsung.android.app.smartcapture.R;
import p088d9.C3977g;
import p276l3.AbstractC6550b;
import p303m5.AbstractC7171f0;
import p303m5.C7172g;
import p303m5.InterfaceC7186q;

/* JADX INFO: loaded from: classes.dex */
public class ListPreference extends DialogPreference {

    /* JADX INFO: renamed from: W2 */
    public CharSequence[] f2533W2;

    /* JADX INFO: renamed from: X2 */
    public CharSequence[] f2534X2;

    /* JADX INFO: renamed from: Y2 */
    public String f2535Y2;

    /* JADX INFO: renamed from: Z2 */
    public String f2536Z2;

    /* JADX INFO: renamed from: a3 */
    public boolean f2537a3;

    public ListPreference(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC7171f0.f30477d, i11, i12);
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(2);
        this.f2533W2 = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(0) : textArray;
        CharSequence[] textArray2 = typedArrayObtainStyledAttributes.getTextArray(3);
        this.f2534X2 = textArray2 == null ? typedArrayObtainStyledAttributes.getTextArray(1) : textArray2;
        if (typedArrayObtainStyledAttributes.getBoolean(4, typedArrayObtainStyledAttributes.getBoolean(4, false))) {
            if (C3977g.f20698c == null) {
                C3977g.f20698c = new C3977g(11);
            }
            this.f2547G2 = C3977g.f20698c;
            mo1624k();
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC7171f0.f30479f, i11, i12);
        String string = typedArrayObtainStyledAttributes2.getString(34);
        this.f2536Z2 = string == null ? typedArrayObtainStyledAttributes2.getString(7) : string;
        typedArrayObtainStyledAttributes2.recycle();
    }

    /* JADX INFO: renamed from: G */
    public final int m1631G(String str) {
        CharSequence[] charSequenceArr;
        if (str == null || (charSequenceArr = this.f2534X2) == null) {
            return -1;
        }
        for (int length = charSequenceArr.length - 1; length >= 0; length--) {
            if (TextUtils.equals(this.f2534X2[length].toString(), str)) {
                return length;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: H */
    public final void m1632H(CharSequence charSequence) {
        if (this.f2547G2 != null) {
            throw new IllegalStateException("Preference already has a SummaryProvider set.");
        }
        if (!TextUtils.equals(this.f2553L, charSequence)) {
            this.f2553L = charSequence;
            mo1624k();
        }
        if (charSequence == null) {
            this.f2536Z2 = null;
        } else {
            this.f2536Z2 = charSequence.toString();
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m1633I(String str) {
        boolean zEquals = TextUtils.equals(this.f2535Y2, str);
        if (zEquals && this.f2537a3) {
            return;
        }
        this.f2535Y2 = str;
        this.f2537a3 = true;
        m1656x(str);
        if (zEquals) {
            return;
        }
        mo1624k();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: h */
    public final CharSequence mo1634h() {
        CharSequence[] charSequenceArr;
        InterfaceC7186q interfaceC7186q = this.f2547G2;
        if (interfaceC7186q != null) {
            return interfaceC7186q.mo11422c(this);
        }
        int iM1631G = m1631G(this.f2535Y2);
        CharSequence charSequence = (iM1631G < 0 || (charSequenceArr = this.f2533W2) == null) ? null : charSequenceArr[iM1631G];
        CharSequence charSequenceMo1634h = super.mo1634h();
        String str = this.f2536Z2;
        if (str != null) {
            if (charSequence == null) {
                charSequence = "";
            }
            String str2 = String.format(str, charSequence);
            if (!TextUtils.equals(str2, charSequenceMo1634h)) {
                Log.w("ListPreference", "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
                return str2;
            }
        }
        return charSequenceMo1634h;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: r */
    public final Object mo1627r(TypedArray typedArray, int i11) {
        return typedArray.getString(i11);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: s */
    public final void mo1628s(Parcelable parcelable) {
        if (!parcelable.getClass().equals(C7172g.class)) {
            super.mo1628s(parcelable);
            return;
        }
        C7172g c7172g = (C7172g) parcelable;
        super.mo1628s(c7172g.getSuperState());
        m1633I(c7172g.f30487a);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: t */
    public final Parcelable mo1629t() {
        super.mo1629t();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.f2575l2) {
            return absSavedState;
        }
        C7172g c7172g = new C7172g();
        c7172g.f30487a = this.f2535Y2;
        return c7172g;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: u */
    public final void mo1630u(Object obj) {
        m1633I(m1648g((String) obj));
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6550b.m14599b(context, R.attr.dialogPreferenceStyle, android.R.attr.dialogPreferenceStyle), 0);
    }
}
