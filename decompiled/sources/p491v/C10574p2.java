package p491v;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import p318n7.C7495a;

/* JADX INFO: renamed from: v.p2 */
/* JADX INFO: loaded from: classes.dex */
public final class C10574p2 extends View.BaseSavedState {
    public static final Parcelable.Creator<C10574p2> CREATOR = new C7495a(21);

    /* JADX INFO: renamed from: a */
    public boolean f42261a;

    public final String toString() {
        return "SeslCheckedTextView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " checked=" + this.f42261a + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeValue(Boolean.valueOf(this.f42261a));
    }
}
