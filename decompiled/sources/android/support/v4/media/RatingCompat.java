package android.support.v4.media;

import android.os.Parcel;
import android.os.Parcelable;
import p010a9.C0181f;

/* JADX INFO: loaded from: classes.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new C0181f(5);

    /* JADX INFO: renamed from: a */
    public final int f826a;

    /* JADX INFO: renamed from: b */
    public final float f827b;

    public RatingCompat(int i11, float f11) {
        this.f826a = i11;
        this.f827b = f11;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.f826a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Rating:style=");
        sb2.append(this.f826a);
        sb2.append(" rating=");
        float f11 = this.f827b;
        sb2.append(f11 < 0.0f ? "unrated" : String.valueOf(f11));
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f826a);
        parcel.writeFloat(this.f827b);
    }
}
