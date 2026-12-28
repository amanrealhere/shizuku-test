package p303m5;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import p168g5.C5069p;

/* JADX INFO: renamed from: m5.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7173g0 extends C7182m {
    public static final Parcelable.Creator<C7173g0> CREATOR = new C5069p(27);

    /* JADX INFO: renamed from: a */
    public int f30488a;

    /* JADX INFO: renamed from: b */
    public int f30489b;

    /* JADX INFO: renamed from: c */
    public int f30490c;

    public C7173g0(Parcel parcel) {
        super(parcel);
        this.f30488a = parcel.readInt();
        this.f30489b = parcel.readInt();
        this.f30490c = parcel.readInt();
    }

    @Override // android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.f30488a);
        parcel.writeInt(this.f30489b);
        parcel.writeInt(this.f30490c);
    }

    public C7173g0() {
        super(AbsSavedState.EMPTY_STATE);
    }
}
