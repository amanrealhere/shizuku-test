package p318n7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: n7.j */
/* JADX INFO: loaded from: classes.dex */
public final class C7504j implements Parcelable {
    public static final Parcelable.Creator<C7504j> CREATOR = new C7495a(8);

    /* JADX INFO: renamed from: a */
    public final String f31360a;

    /* JADX INFO: renamed from: b */
    public final C7497c f31361b;

    public C7504j(Parcel parcel) {
        this.f31360a = parcel.readString();
        this.f31361b = new C7497c(parcel);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f31360a);
        this.f31361b.writeToParcel(parcel, i11);
    }
}
