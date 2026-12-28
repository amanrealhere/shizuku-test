package p318n7;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.work.WorkerParameters;

/* JADX INFO: renamed from: n7.g */
/* JADX INFO: loaded from: classes.dex */
public final class C7501g implements Parcelable {
    public static final Parcelable.Creator<C7501g> CREATOR = new C7495a(5);

    /* JADX INFO: renamed from: a */
    public final String f31356a;

    /* JADX INFO: renamed from: b */
    public final C7512r f31357b;

    public C7501g(String str, WorkerParameters workerParameters) {
        this.f31356a = str;
        this.f31357b = new C7512r(workerParameters);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f31356a);
        this.f31357b.writeToParcel(parcel, i11);
    }

    public C7501g(Parcel parcel) {
        this.f31356a = parcel.readString();
        this.f31357b = new C7512r(parcel);
    }
}
