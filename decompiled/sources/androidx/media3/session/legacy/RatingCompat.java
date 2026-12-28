package androidx.media3.session.legacy;

import android.media.Rating;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import p168g5.C5069p;

/* JADX INFO: loaded from: classes.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new C5069p(5);

    /* JADX INFO: renamed from: a */
    public final int f2281a;

    /* JADX INFO: renamed from: b */
    public final float f2282b;

    /* JADX INFO: renamed from: c */
    public Object f2283c;

    public RatingCompat(int i11, float f11) {
        this.f2281a = i11;
        this.f2282b = f11;
    }

    /* JADX INFO: renamed from: a */
    public static RatingCompat m1544a(Parcelable parcelable) {
        RatingCompat ratingCompat;
        float f11;
        RatingCompat ratingCompat2 = null;
        if (parcelable != null) {
            Rating rating = (Rating) parcelable;
            int ratingStyle = rating.getRatingStyle();
            if (!rating.isRated()) {
                switch (ratingStyle) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        ratingCompat2 = new RatingCompat(ratingStyle, -1.0f);
                        break;
                }
            } else {
                switch (ratingStyle) {
                    case 1:
                        ratingCompat = new RatingCompat(1, rating.hasHeart() ? 1.0f : 0.0f);
                        break;
                    case 2:
                        ratingCompat = new RatingCompat(2, rating.isThumbUp() ? 1.0f : 0.0f);
                        break;
                    case 3:
                    case 4:
                    case 5:
                        float starRating = rating.getStarRating();
                        if (ratingStyle == 3) {
                            f11 = 3.0f;
                        } else if (ratingStyle == 4) {
                            f11 = 4.0f;
                        } else if (ratingStyle != 5) {
                            Log.e("Rating", "Invalid rating style (" + ratingStyle + ") for a star rating");
                        } else {
                            f11 = 5.0f;
                        }
                        if (starRating >= 0.0f && starRating <= f11) {
                            ratingCompat2 = new RatingCompat(ratingStyle, starRating);
                        } else {
                            Log.e("Rating", "Trying to set out of range star-based rating");
                        }
                        break;
                    case 6:
                        float percentRating = rating.getPercentRating();
                        if (percentRating >= 0.0f && percentRating <= 100.0f) {
                            ratingCompat2 = new RatingCompat(6, percentRating);
                        } else {
                            Log.e("Rating", "Invalid percentage-based rating value");
                        }
                        break;
                }
                ratingCompat2 = ratingCompat;
            }
            ratingCompat2.getClass();
            ratingCompat2.f2283c = parcelable;
        }
        return ratingCompat2;
    }

    /* JADX INFO: renamed from: b */
    public final float m1545b() {
        int i11 = this.f2281a;
        if ((i11 == 3 || i11 == 4 || i11 == 5) && m1546c()) {
            return this.f2282b;
        }
        return -1.0f;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m1546c() {
        return this.f2282b >= 0.0f;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.f2281a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Rating:style=");
        sb2.append(this.f2281a);
        sb2.append(" rating=");
        float f11 = this.f2282b;
        sb2.append(f11 < 0.0f ? "unrated" : String.valueOf(f11));
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f2281a);
        parcel.writeFloat(this.f2282b);
    }
}
