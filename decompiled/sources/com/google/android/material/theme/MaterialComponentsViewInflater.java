package com.google.android.material.theme;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.samsung.android.app.smartcapture.R;
import la.C6666d;
import lb.C6685r;
import na.C7519c;
import p089da.AbstractC3985a;
import p118eb.C4221a;
import p228j.C5945j0;
import p307mb.C7243a;
import p320nb.AbstractC7520a;
import p420ra.AbstractC8939k;
import p474u9.AbstractC10238q8;
import p474u9.AbstractC10248r8;
import p491v.C10511d0;
import p491v.C10571p;
import p491v.C10581r;
import p491v.C10586s;

/* JADX INFO: loaded from: classes.dex */
public class MaterialComponentsViewInflater extends C5945j0 {
    @Override // p228j.C5945j0
    /* JADX INFO: renamed from: a */
    public final C10571p mo3790a(Context context, AttributeSet attributeSet) {
        return new C6685r(context, attributeSet);
    }

    @Override // p228j.C5945j0
    /* JADX INFO: renamed from: b */
    public final C10581r mo3791b(Context context, AttributeSet attributeSet) {
        return new C6666d(context, attributeSet);
    }

    @Override // p228j.C5945j0
    /* JADX INFO: renamed from: c */
    public final C10586s mo3792c(Context context, AttributeSet attributeSet) {
        return new C7519c(context, attributeSet);
    }

    @Override // p228j.C5945j0
    /* JADX INFO: renamed from: d */
    public final C10511d0 mo3793d(Context context, AttributeSet attributeSet) {
        C4221a c4221a = new C4221a(AbstractC7520a.m16047a(context, attributeSet, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet);
        Context context2 = c4221a.getContext();
        TypedArray typedArrayM18235e = AbstractC8939k.m18235e(context2, attributeSet, AbstractC3985a.f20730o, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (typedArrayM18235e.hasValue(0)) {
            c4221a.setButtonTintList(AbstractC10248r8.m19518a(context2, typedArrayM18235e, 0));
        }
        c4221a.f21346f = typedArrayM18235e.getBoolean(1, false);
        typedArrayM18235e.recycle();
        return c4221a;
    }

    @Override // p228j.C5945j0
    /* JADX INFO: renamed from: e */
    public final AppCompatTextView mo3794e(Context context, AttributeSet attributeSet) {
        C7243a c7243a = new C7243a(AbstractC7520a.m16047a(context, attributeSet, android.R.attr.textViewStyle, 0), attributeSet, android.R.attr.textViewStyle);
        Context context2 = c7243a.getContext();
        if (AbstractC10238q8.m19508b(context2, R.attr.textAppearanceLineHeightEnabled, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = AbstractC3985a.f20734s;
            TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
            int iM15578d = C7243a.m15578d(context2, typedArrayObtainStyledAttributes, 1, 2);
            typedArrayObtainStyledAttributes.recycle();
            if (iM15578d == -1) {
                TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
                int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
                typedArrayObtainStyledAttributes2.recycle();
                if (resourceId != -1) {
                    TypedArray typedArrayObtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, AbstractC3985a.f20733r);
                    int iM15578d2 = C7243a.m15578d(c7243a.getContext(), typedArrayObtainStyledAttributes3, 2, 4);
                    typedArrayObtainStyledAttributes3.recycle();
                    if (iM15578d2 >= 0) {
                        c7243a.setLineHeight(iM15578d2);
                    }
                }
            }
        }
        return c7243a;
    }
}
