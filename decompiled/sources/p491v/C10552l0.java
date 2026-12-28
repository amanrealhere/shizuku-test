package p491v;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import p318n7.C7495a;

/* JADX INFO: renamed from: v.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C10552l0 extends View.BaseSavedState {
    public static final Parcelable.Creator<C10552l0> CREATOR = new C7495a(20);

    /* JADX INFO: renamed from: a */
    public boolean f42141a;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeByte(this.f42141a ? (byte) 1 : (byte) 0);
    }
}
