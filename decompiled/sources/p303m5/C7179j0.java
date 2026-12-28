package p303m5;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import p168g5.C5069p;

/* JADX INFO: renamed from: m5.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7179j0 extends C7182m {
    public static final Parcelable.Creator<C7179j0> CREATOR = new C5069p(28);

    /* JADX INFO: renamed from: a */
    public boolean f30501a;

    public C7179j0(Parcel parcel) {
        super(parcel);
        this.f30501a = parcel.readInt() == 1;
    }

    @Override // android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.f30501a ? 1 : 0);
    }

    public C7179j0() {
        super(AbsSavedState.EMPTY_STATE);
    }
}
