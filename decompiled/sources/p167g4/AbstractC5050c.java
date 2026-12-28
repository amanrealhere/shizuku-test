package p167g4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: g4.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5050c implements Parcelable {

    /* JADX INFO: renamed from: a */
    public final Parcelable f23778a;

    /* JADX INFO: renamed from: b */
    public static final C5048a f23777b = new C5048a();
    public static final Parcelable.Creator<AbstractC5050c> CREATOR = new C5049b(0);

    public AbstractC5050c() {
        this.f23778a = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.f23778a, i11);
    }

    public AbstractC5050c(Parcelable parcelable) {
        if (parcelable != null) {
            this.f23778a = parcelable == f23777b ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public AbstractC5050c(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.f23778a = parcelable == null ? f23777b : parcelable;
    }
}
