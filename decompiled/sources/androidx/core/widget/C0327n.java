package androidx.core.widget;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import p010a9.C0181f;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: androidx.core.widget.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0327n extends View.BaseSavedState {
    public static final Parcelable.Creator<C0327n> CREATOR = new C0181f(6);

    /* JADX INFO: renamed from: a */
    public int f1579a;

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("HorizontalScrollView.SavedState{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" scrollPosition=");
        return AbstractC6317a.m14169m(sb2, this.f1579a, ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.f1579a);
    }
}
