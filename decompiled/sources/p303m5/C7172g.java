package p303m5;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import p168g5.C5069p;

/* JADX INFO: renamed from: m5.g */
/* JADX INFO: loaded from: classes.dex */
public final class C7172g extends C7182m {
    public static final Parcelable.Creator<C7172g> CREATOR = new C5069p(23);

    /* JADX INFO: renamed from: a */
    public String f30487a;

    public C7172g(Parcel parcel) {
        super(parcel);
        this.f30487a = parcel.readString();
    }

    @Override // android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeString(this.f30487a);
    }

    public C7172g() {
        super(AbsSavedState.EMPTY_STATE);
    }
}
