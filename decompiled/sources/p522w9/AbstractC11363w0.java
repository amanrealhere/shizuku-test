package p522w9;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: w9.w0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11363w0 {
    /* JADX INFO: renamed from: a */
    public static Parcelable m20609a(Parcelable parcelable, Parcelable.Creator creator) {
        if (parcelable == null) {
            return null;
        }
        Parcelable parcelable2 = (Parcelable) m20610b(parcelable);
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable2.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            return (Parcelable) m20610b((Parcelable) creator.createFromParcel(parcelObtain));
        } finally {
            parcelObtain.recycle();
        }
    }

    /* JADX INFO: renamed from: b */
    public static Object m20610b(Parcelable parcelable) {
        int i11 = AbstractC3933g.f20530a;
        if (i11 >= 21 && i11 < 23) {
            if (parcelable instanceof MediaBrowserCompat$MediaItem) {
                MediaBrowserCompat$MediaItem mediaBrowserCompat$MediaItem = (MediaBrowserCompat$MediaItem) parcelable;
                MediaDescriptionCompat mediaDescriptionCompat = mediaBrowserCompat$MediaItem.f815b;
                return new MediaBrowserCompat$MediaItem(new MediaDescriptionCompat(mediaDescriptionCompat.f818a, mediaDescriptionCompat.f819b, mediaDescriptionCompat.f820c, mediaDescriptionCompat.f821d, mediaDescriptionCompat.f822e, mediaDescriptionCompat.f823f, mediaDescriptionCompat.f824s, mediaDescriptionCompat.f816H), mediaBrowserCompat$MediaItem.f814a);
            }
            if (parcelable instanceof MediaDescriptionCompat) {
                MediaDescriptionCompat mediaDescriptionCompat2 = (MediaDescriptionCompat) parcelable;
                return new MediaDescriptionCompat(mediaDescriptionCompat2.f818a, mediaDescriptionCompat2.f819b, mediaDescriptionCompat2.f820c, mediaDescriptionCompat2.f821d, mediaDescriptionCompat2.f822e, mediaDescriptionCompat2.f823f, mediaDescriptionCompat2.f824s, mediaDescriptionCompat2.f816H);
            }
        }
        return parcelable;
    }
}
