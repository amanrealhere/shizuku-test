package androidx.media3.session.legacy;

import android.os.Parcel;
import android.os.Parcelable;
import p010a9.C0181f;

/* JADX INFO: loaded from: classes.dex */
public class MediaBrowserCompat$MediaItem implements Parcelable {
    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new C0181f(28);

    /* JADX INFO: renamed from: a */
    public final int f2241a;

    /* JADX INFO: renamed from: b */
    public final MediaDescriptionCompat f2242b;

    public MediaBrowserCompat$MediaItem(Parcel parcel) {
        this.f2241a = parcel.readInt();
        this.f2242b = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "MediaItem{mFlags=" + this.f2241a + ", mDescription=" + this.f2242b + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f2241a);
        this.f2242b.writeToParcel(parcel, i11);
    }
}
