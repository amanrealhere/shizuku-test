package p491v;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import p318n7.C7495a;

/* JADX INFO: renamed from: v.j3 */
/* JADX INFO: loaded from: classes.dex */
public final class C10545j3 extends View.BaseSavedState {
    public static final Parcelable.Creator<C10545j3> CREATOR = new C7495a(23);

    /* JADX INFO: renamed from: a */
    public boolean f42090a;

    /* JADX INFO: renamed from: b */
    public boolean f42091b;

    public final String toString() {
        return "SeslSwitchBar.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " checked=" + this.f42090a + " visible=" + this.f42091b + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeValue(Boolean.valueOf(this.f42090a));
        parcel.writeValue(Boolean.valueOf(this.f42091b));
    }
}
