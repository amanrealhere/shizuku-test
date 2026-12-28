package p303m5;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import p168g5.C5069p;

/* JADX INFO: renamed from: m5.x */
/* JADX INFO: loaded from: classes.dex */
public final class C7193x extends C7182m {
    public static final Parcelable.Creator<C7193x> CREATOR = new C5069p(26);

    /* JADX INFO: renamed from: a */
    public final int f30545a;

    public C7193x(Parcel parcel) {
        super(parcel);
        this.f30545a = parcel.readInt();
    }

    @Override // android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.f30545a);
    }

    public C7193x(int i11) {
        super(AbsSavedState.EMPTY_STATE);
        this.f30545a = i11;
    }
}
