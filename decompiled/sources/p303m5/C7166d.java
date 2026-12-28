package p303m5;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import p168g5.C5069p;

/* JADX INFO: renamed from: m5.d */
/* JADX INFO: loaded from: classes.dex */
public final class C7166d extends C7182m {
    public static final Parcelable.Creator<C7166d> CREATOR = new C5069p(22);

    /* JADX INFO: renamed from: a */
    public String f30464a;

    public C7166d(Parcel parcel) {
        super(parcel);
        this.f30464a = parcel.readString();
    }

    @Override // android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeString(this.f30464a);
    }

    public C7166d() {
        super(AbsSavedState.EMPTY_STATE);
    }
}
