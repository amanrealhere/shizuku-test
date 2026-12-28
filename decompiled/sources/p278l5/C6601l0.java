package p278l5;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import p168g5.C5069p;

/* JADX INFO: renamed from: l5.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6601l0 extends View.BaseSavedState {
    public static final Parcelable.Creator<C6601l0> CREATOR = new C5069p(21);

    /* JADX INFO: renamed from: a */
    public final int f28856a;

    /* JADX INFO: renamed from: b */
    public final int f28857b;

    public C6601l0(Parcelable parcelable, int i11, int i12) {
        super(parcelable);
        this.f28856a = i11;
        this.f28857b = i12;
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.f28856a);
        parcel.writeInt(this.f28857b);
    }

    public C6601l0(Parcel parcel) {
        super(parcel);
        this.f28856a = parcel.readInt();
        this.f28857b = parcel.readInt();
    }
}
