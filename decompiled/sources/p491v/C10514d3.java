package p491v;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import p318n7.C7495a;

/* JADX INFO: renamed from: v.d3 */
/* JADX INFO: loaded from: classes.dex */
public final class C10514d3 extends View.BaseSavedState {
    public static final Parcelable.Creator<C10514d3> CREATOR = new C7495a(22);

    /* JADX INFO: renamed from: a */
    public int f42041a;

    /* JADX INFO: renamed from: b */
    public int f42042b;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.f42041a);
        parcel.writeInt(this.f42042b);
    }
}
