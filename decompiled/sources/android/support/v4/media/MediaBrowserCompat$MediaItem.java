package android.support.v4.media;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import p010a9.C0181f;

/* JADX INFO: loaded from: classes.dex */
public class MediaBrowserCompat$MediaItem implements Parcelable {
    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new C0181f(2);

    /* JADX INFO: renamed from: a */
    public final int f814a;

    /* JADX INFO: renamed from: b */
    public final MediaDescriptionCompat f815b;

    public MediaBrowserCompat$MediaItem(MediaDescriptionCompat mediaDescriptionCompat, int i11) {
        if (TextUtils.isEmpty(mediaDescriptionCompat.f818a)) {
            throw new IllegalArgumentException("description must have a non-empty media id");
        }
        this.f814a = i11;
        this.f815b = mediaDescriptionCompat;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "MediaItem{mFlags=" + this.f814a + ", mDescription=" + this.f815b + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f814a);
        this.f815b.writeToParcel(parcel, i11);
    }

    public MediaBrowserCompat$MediaItem(Parcel parcel) {
        this.f814a = parcel.readInt();
        this.f815b = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
    }
}
