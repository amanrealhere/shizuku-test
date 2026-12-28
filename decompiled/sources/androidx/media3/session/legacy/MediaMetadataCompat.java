package androidx.media3.session.legacy;

import android.media.MediaMetadata;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import p168g5.AbstractC5070q;
import p168g5.C5069p;
import p600z.C12935e;

/* JADX INFO: loaded from: classes.dex */
public final class MediaMetadataCompat implements Parcelable {
    public static final Parcelable.Creator<MediaMetadataCompat> CREATOR;

    /* JADX INFO: renamed from: a */
    public final Bundle f2254a;

    static {
        C12935e c12935e = new C12935e(0);
        c12935e.put("android.media.metadata.TITLE", 1);
        c12935e.put("android.media.metadata.ARTIST", 1);
        c12935e.put("android.media.metadata.DURATION", 0);
        c12935e.put("android.media.metadata.ALBUM", 1);
        c12935e.put("android.media.metadata.AUTHOR", 1);
        c12935e.put("android.media.metadata.WRITER", 1);
        c12935e.put("android.media.metadata.COMPOSER", 1);
        c12935e.put("android.media.metadata.COMPILATION", 1);
        c12935e.put("android.media.metadata.DATE", 1);
        c12935e.put("android.media.metadata.YEAR", 0);
        c12935e.put("android.media.metadata.GENRE", 1);
        c12935e.put("android.media.metadata.TRACK_NUMBER", 0);
        c12935e.put("android.media.metadata.NUM_TRACKS", 0);
        c12935e.put("android.media.metadata.DISC_NUMBER", 0);
        c12935e.put("android.media.metadata.ALBUM_ARTIST", 1);
        c12935e.put("android.media.metadata.ART", 2);
        c12935e.put("android.media.metadata.ART_URI", 1);
        c12935e.put("android.media.metadata.ALBUM_ART", 2);
        c12935e.put("android.media.metadata.ALBUM_ART_URI", 1);
        c12935e.put("android.media.metadata.USER_RATING", 3);
        c12935e.put("android.media.metadata.RATING", 3);
        c12935e.put("android.media.metadata.DISPLAY_TITLE", 1);
        c12935e.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        c12935e.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        c12935e.put("android.media.metadata.DISPLAY_ICON", 2);
        c12935e.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        c12935e.put("android.media.metadata.MEDIA_ID", 1);
        c12935e.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        c12935e.put("android.media.metadata.MEDIA_URI", 1);
        c12935e.put("android.media.metadata.ADVERTISEMENT", 0);
        c12935e.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        CREATOR = new C5069p(0);
    }

    public MediaMetadataCompat(Parcel parcel) {
        Bundle bundle = parcel.readBundle(AbstractC5070q.class.getClassLoader());
        bundle.getClass();
        this.f2254a = bundle;
    }

    /* JADX INFO: renamed from: a */
    public static MediaMetadataCompat m1539a(MediaMetadata mediaMetadata) {
        if (mediaMetadata == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        mediaMetadata.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        MediaMetadataCompat mediaMetadataCompatCreateFromParcel = CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        mediaMetadataCompatCreateFromParcel.getClass();
        return mediaMetadataCompatCreateFromParcel;
    }

    /* JADX INFO: renamed from: b */
    public final long m1540b(String str) {
        return this.f2254a.getLong(str, 0L);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeBundle(this.f2254a);
    }
}
