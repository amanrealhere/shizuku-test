package p416r6;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import p167g4.C5049b;

/* JADX INFO: renamed from: r6.r */
/* JADX INFO: loaded from: classes.dex */
public final class C8912r extends View.BaseSavedState {
    public static final Parcelable.Creator<C8912r> CREATOR = new C5049b(8);

    /* JADX INFO: renamed from: a */
    public int f37103a;

    /* JADX INFO: renamed from: b */
    public int f37104b;

    /* JADX INFO: renamed from: c */
    public Parcelable f37105c;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.f37103a);
        parcel.writeInt(this.f37104b);
        parcel.writeParcelable(this.f37105c, i11);
    }
}
