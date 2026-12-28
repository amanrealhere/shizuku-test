package p217ib;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import com.google.android.material.sidesheet.SideSheetBehavior;
import p167g4.AbstractC5050c;
import p167g4.C5049b;

/* JADX INFO: renamed from: ib.c */
/* JADX INFO: loaded from: classes.dex */
public final class C5672c extends AbstractC5050c {
    public static final Parcelable.Creator<C5672c> CREATOR = new C5049b(2);

    /* JADX INFO: renamed from: c */
    public final int f25800c;

    public C5672c(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f25800c = parcel.readInt();
    }

    @Override // p167g4.AbstractC5050c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.f25800c);
    }

    public C5672c(SideSheetBehavior sideSheetBehavior) {
        super(AbsSavedState.EMPTY_STATE);
        this.f25800c = sideSheetBehavior.f7145H;
    }
}
