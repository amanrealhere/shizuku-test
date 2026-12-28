package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u;
import androidx.fragment.app.Fragment;
import com.samsung.android.app.smartcapture.R;
import p276l3.AbstractC6550b;
import p303m5.AbstractC7171f0;
import p303m5.AbstractC7191v;
import p303m5.C7168e;
import p303m5.C7176i;
import p303m5.C7181l;

/* JADX INFO: loaded from: classes.dex */
public abstract class DialogPreference extends Preference {

    /* JADX INFO: renamed from: Q2 */
    public final CharSequence f2523Q2;

    /* JADX INFO: renamed from: R2 */
    public final String f2524R2;

    /* JADX INFO: renamed from: S2 */
    public final Drawable f2525S2;

    /* JADX INFO: renamed from: T2 */
    public final String f2526T2;

    /* JADX INFO: renamed from: U2 */
    public final String f2527U2;

    /* JADX INFO: renamed from: V2 */
    public final int f2528V2;

    public DialogPreference(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC7171f0.f30475b, i11, i12);
        String string = typedArrayObtainStyledAttributes.getString(9);
        string = string == null ? typedArrayObtainStyledAttributes.getString(0) : string;
        this.f2523Q2 = string;
        if (string == null) {
            this.f2523Q2 = this.f2548H;
        }
        String string2 = typedArrayObtainStyledAttributes.getString(8);
        this.f2524R2 = string2 == null ? typedArrayObtainStyledAttributes.getString(1) : string2;
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(6);
        this.f2525S2 = drawable == null ? typedArrayObtainStyledAttributes.getDrawable(2) : drawable;
        String string3 = typedArrayObtainStyledAttributes.getString(11);
        this.f2526T2 = string3 == null ? typedArrayObtainStyledAttributes.getString(3) : string3;
        String string4 = typedArrayObtainStyledAttributes.getString(10);
        this.f2527U2 = string4 == null ? typedArrayObtainStyledAttributes.getString(4) : string4;
        this.f2528V2 = typedArrayObtainStyledAttributes.getResourceId(7, typedArrayObtainStyledAttributes.getResourceId(5, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: p */
    public void mo1622p() {
        DialogInterfaceOnCancelListenerC0499u c7181l;
        AbstractC7191v abstractC7191v = this.f2566b.f30462i;
        if (abstractC7191v != null) {
            for (Fragment parentFragment = abstractC7191v; parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
            }
            abstractC7191v.getContext();
            abstractC7191v.getActivity();
            if (abstractC7191v.getParentFragmentManager().m1282C("androidx.preference.PreferenceFragment.DIALOG") != null) {
                return;
            }
            if (this instanceof EditTextPreference) {
                String str = this.f2563Y;
                c7181l = new C7168e();
                Bundle bundle = new Bundle(1);
                bundle.putString("key", str);
                c7181l.setArguments(bundle);
            } else if (this instanceof ListPreference) {
                String str2 = this.f2563Y;
                c7181l = new C7176i();
                Bundle bundle2 = new Bundle(1);
                bundle2.putString("key", str2);
                c7181l.setArguments(bundle2);
            } else {
                if (!(this instanceof MultiSelectListPreference)) {
                    throw new IllegalArgumentException("Cannot display dialog for an unknown Preference type: " + getClass().getSimpleName() + ". Make sure to implement onPreferenceDisplayDialog() to handle displaying a custom dialog for this Preference.");
                }
                String str3 = this.f2563Y;
                c7181l = new C7181l();
                Bundle bundle3 = new Bundle(1);
                bundle3.putString("key", str3);
                c7181l.setArguments(bundle3);
            }
            c7181l.setTargetFragment(abstractC7191v, 0);
            c7181l.show(abstractC7191v.getParentFragmentManager(), "androidx.preference.PreferenceFragment.DIALOG");
        }
    }

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6550b.m14599b(context, R.attr.dialogPreferenceStyle, android.R.attr.dialogPreferenceStyle), 0);
    }
}
