package na;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import p004a3.AbstractC0073a;
import p318n7.C7495a;

/* JADX INFO: renamed from: na.b */
/* JADX INFO: loaded from: classes.dex */
public final class C7518b extends View.BaseSavedState {
    public static final Parcelable.Creator<C7518b> CREATOR = new C7495a(16);

    /* JADX INFO: renamed from: a */
    public int f31385a;

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("MaterialCheckBox.SavedState{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" CheckedState=");
        int i11 = this.f31385a;
        if (i11 != 1) {
            str = i11 != 2 ? "unchecked" : "indeterminate";
        } else {
            str = "checked";
        }
        return AbstractC0073a.m167s(sb2, str, ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeValue(Integer.valueOf(this.f31385a));
    }
}
