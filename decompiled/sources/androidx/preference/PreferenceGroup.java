package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.AbsSavedState;
import com.google.protobuf.EnumC1814f0;
import java.util.ArrayList;
import java.util.Collections;
import p012ab.RunnableC0209u;
import p303m5.AbstractC7171f0;
import p303m5.C7165c0;
import p303m5.C7193x;
import p303m5.C7195z;
import p600z.C12938f0;

/* JADX INFO: loaded from: classes.dex */
public abstract class PreferenceGroup extends Preference {

    /* JADX INFO: renamed from: Q2 */
    public final C12938f0 f2591Q2;

    /* JADX INFO: renamed from: R2 */
    public final Handler f2592R2;

    /* JADX INFO: renamed from: S2 */
    public final ArrayList f2593S2;

    /* JADX INFO: renamed from: T2 */
    public boolean f2594T2;

    /* JADX INFO: renamed from: U2 */
    public int f2595U2;

    /* JADX INFO: renamed from: V2 */
    public boolean f2596V2;

    /* JADX INFO: renamed from: W2 */
    public int f2597W2;

    /* JADX INFO: renamed from: X2 */
    public final RunnableC0209u f2598X2;

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, 0);
        this.f2591Q2 = new C12938f0(0);
        this.f2592R2 = new Handler(Looper.getMainLooper());
        this.f2594T2 = true;
        this.f2595U2 = 0;
        this.f2596V2 = false;
        this.f2597W2 = EnumC1814f0.EDITION_MAX_VALUE;
        this.f2598X2 = new RunnableC0209u(27, this);
        this.f2593S2 = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC7171f0.f30481h, i11, 0);
        this.f2594T2 = typedArrayObtainStyledAttributes.getBoolean(2, typedArrayObtainStyledAttributes.getBoolean(2, true));
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            int i13 = typedArrayObtainStyledAttributes.getInt(1, typedArrayObtainStyledAttributes.getInt(1, EnumC1814f0.EDITION_MAX_VALUE));
            if (i13 != Integer.MAX_VALUE && TextUtils.isEmpty(this.f2563Y)) {
                Log.e("PreferenceGroup", getClass().getSimpleName().concat(" should have a key defined if it contains an expandable preference"));
            }
            this.f2597W2 = i13;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: G */
    public final void m1658G(Preference preference) {
        long jLongValue;
        if (this.f2593S2.contains(preference)) {
            return;
        }
        if (preference.f2563Y != null) {
            PreferenceGroup preferenceGroup = this;
            while (true) {
                PreferenceGroup preferenceGroup2 = preferenceGroup.f2544D2;
                if (preferenceGroup2 == null) {
                    break;
                } else {
                    preferenceGroup = preferenceGroup2;
                }
            }
            String str = preference.f2563Y;
            if (preferenceGroup.m1659H(str) != null) {
                Log.e("PreferenceGroup", "Found duplicated key: \"" + str + "\". This can cause unintended behaviour, please use unique keys for every preference.");
            }
        }
        int i11 = preference.f2582s;
        if (i11 == Integer.MAX_VALUE) {
            if (this.f2594T2) {
                int i12 = this.f2595U2;
                this.f2595U2 = i12 + 1;
                if (i12 != i11) {
                    preference.f2582s = i12;
                    C7195z c7195z = preference.f2542B2;
                    if (c7195z != null) {
                        c7195z.onPreferenceHierarchyChange(preference);
                    }
                }
            }
            if (preference instanceof PreferenceGroup) {
                ((PreferenceGroup) preference).f2594T2 = this.f2594T2;
            }
        }
        int iBinarySearch = Collections.binarySearch(this.f2593S2, preference);
        if (iBinarySearch < 0) {
            iBinarySearch = (iBinarySearch * (-1)) - 1;
        }
        boolean zMo1625D = mo1625D();
        if (preference.f2579p2 == zMo1625D) {
            preference.f2579p2 = !zMo1625D;
            preference.mo1651l(preference.mo1625D());
            preference.mo1624k();
        }
        synchronized (this) {
            this.f2593S2.add(iBinarySearch, preference);
        }
        C7165c0 c7165c0 = this.f2566b;
        String str2 = preference.f2563Y;
        if (str2 == null || !this.f2591Q2.containsKey(str2)) {
            synchronized (c7165c0) {
                jLongValue = c7165c0.f30455b;
                c7165c0.f30455b = 1 + jLongValue;
            }
        } else {
            jLongValue = ((Long) this.f2591Q2.get(str2)).longValue();
            this.f2591Q2.remove(str2);
        }
        preference.f2567c = jLongValue;
        preference.f2568d = true;
        try {
            preference.m1653n(c7165c0);
            preference.f2568d = false;
            if (preference.f2544D2 != null) {
                throw new IllegalStateException("This preference already has a parent. You must remove the existing parent before assigning a new one.");
            }
            preference.f2544D2 = this;
            if (this.f2596V2) {
                preference.mo1652m();
            }
            C7195z c7195z2 = this.f2542B2;
            if (c7195z2 != null) {
                c7195z2.onPreferenceHierarchyChange(this);
            }
        } catch (Throwable th2) {
            preference.f2568d = false;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: H */
    public final Preference m1659H(CharSequence charSequence) {
        Preference preferenceM1659H;
        if (charSequence == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        if (TextUtils.equals(this.f2563Y, charSequence)) {
            return this;
        }
        int size = this.f2593S2.size();
        for (int i11 = 0; i11 < size; i11++) {
            Preference preferenceM1660I = m1660I(i11);
            if (TextUtils.equals(preferenceM1660I.f2563Y, charSequence)) {
                return preferenceM1660I;
            }
            if ((preferenceM1660I instanceof PreferenceGroup) && (preferenceM1659H = ((PreferenceGroup) preferenceM1660I).m1659H(charSequence)) != null) {
                return preferenceM1659H;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: I */
    public final Preference m1660I(int i11) {
        return (Preference) this.f2593S2.get(i11);
    }

    /* JADX INFO: renamed from: J */
    public final void m1661J(Preference preference) {
        synchronized (this) {
            try {
                preference.m1641F();
                if (preference.f2544D2 == this) {
                    preference.f2544D2 = null;
                }
                if (this.f2593S2.remove(preference)) {
                    String str = preference.f2563Y;
                    if (str != null) {
                        this.f2591Q2.put(str, Long.valueOf(preference.mo1647f()));
                        this.f2592R2.removeCallbacks(this.f2598X2);
                        this.f2592R2.post(this.f2598X2);
                    }
                    if (this.f2596V2) {
                        preference.mo1654q();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C7195z c7195z = this.f2542B2;
        if (c7195z != null) {
            c7195z.onPreferenceHierarchyChange(this);
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: c */
    public final void mo1644c(Bundle bundle) {
        super.mo1644c(bundle);
        int size = this.f2593S2.size();
        for (int i11 = 0; i11 < size; i11++) {
            m1660I(i11).mo1644c(bundle);
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: d */
    public final void mo1645d(Bundle bundle) {
        super.mo1645d(bundle);
        int size = this.f2593S2.size();
        for (int i11 = 0; i11 < size; i11++) {
            m1660I(i11).mo1645d(bundle);
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: l */
    public final void mo1651l(boolean z9) {
        super.mo1651l(z9);
        int size = this.f2593S2.size();
        for (int i11 = 0; i11 < size; i11++) {
            Preference preferenceM1660I = m1660I(i11);
            if (preferenceM1660I.f2579p2 == z9) {
                preferenceM1660I.f2579p2 = !z9;
                preferenceM1660I.mo1651l(preferenceM1660I.mo1625D());
                preferenceM1660I.mo1624k();
            }
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: m */
    public final void mo1652m() {
        super.mo1652m();
        this.f2596V2 = true;
        int size = this.f2593S2.size();
        for (int i11 = 0; i11 < size; i11++) {
            m1660I(i11).mo1652m();
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: q */
    public final void mo1654q() {
        m1641F();
        this.f2596V2 = false;
        int size = this.f2593S2.size();
        for (int i11 = 0; i11 < size; i11++) {
            m1660I(i11).mo1654q();
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: s */
    public final void mo1628s(Parcelable parcelable) {
        if (!parcelable.getClass().equals(C7193x.class)) {
            super.mo1628s(parcelable);
            return;
        }
        C7193x c7193x = (C7193x) parcelable;
        this.f2597W2 = c7193x.f30545a;
        super.mo1628s(c7193x.getSuperState());
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: t */
    public final Parcelable mo1629t() {
        super.mo1629t();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        return new C7193x(this.f2597W2);
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
    }
}
