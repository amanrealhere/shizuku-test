package androidx.media3.session.legacy;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import p010a9.C0181f;
import p168g5.AbstractC5070q;

/* JADX INFO: loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new C0181f(29);

    /* JADX INFO: renamed from: H */
    public final Uri f2245H;

    /* JADX INFO: renamed from: L */
    public MediaDescription f2246L;

    /* JADX INFO: renamed from: a */
    public final String f2247a;

    /* JADX INFO: renamed from: b */
    public final CharSequence f2248b;

    /* JADX INFO: renamed from: c */
    public final CharSequence f2249c;

    /* JADX INFO: renamed from: d */
    public final CharSequence f2250d;

    /* JADX INFO: renamed from: e */
    public final Bitmap f2251e;

    /* JADX INFO: renamed from: f */
    public final Uri f2252f;

    /* JADX INFO: renamed from: s */
    public final Bundle f2253s;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f2247a = str;
        this.f2248b = charSequence;
        this.f2249c = charSequence2;
        this.f2250d = charSequence3;
        this.f2251e = bitmap;
        this.f2252f = uri;
        this.f2253s = bundle;
        this.f2245H = uri2;
    }

    /* JADX INFO: renamed from: a */
    public static MediaDescriptionCompat m1538a(Object obj) {
        Bundle bundle;
        Uri mediaUri = null;
        if (obj == null) {
            return null;
        }
        MediaDescription mediaDescription = (MediaDescription) obj;
        String mediaId = mediaDescription.getMediaId();
        CharSequence title = mediaDescription.getTitle();
        CharSequence subtitle = mediaDescription.getSubtitle();
        CharSequence description = mediaDescription.getDescription();
        Bitmap iconBitmap = mediaDescription.getIconBitmap();
        Uri iconUri = mediaDescription.getIconUri();
        Bundle extras = mediaDescription.getExtras();
        if (extras == null) {
            extras = null;
        } else {
            AbstractC5070q.m12531a(extras);
            try {
                extras.isEmpty();
            } catch (BadParcelableException unused) {
                Log.e("MediaSessionCompat", "Could not unparcel the data.");
                extras = null;
            }
        }
        if (extras != null) {
            extras = new Bundle(extras);
        }
        if (extras != null) {
            Uri uri = (Uri) extras.getParcelable("android.support.v4.media.description.MEDIA_URI");
            if (uri == null) {
                bundle = extras;
            } else if (extras.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && extras.size() == 2) {
                bundle = null;
            } else {
                extras.remove("android.support.v4.media.description.MEDIA_URI");
                extras.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                bundle = extras;
            }
            mediaUri = uri;
        } else {
            bundle = extras;
        }
        if (mediaUri == null) {
            mediaUri = mediaDescription.getMediaUri();
        }
        MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, mediaUri);
        mediaDescriptionCompat.f2246L = mediaDescription;
        return mediaDescriptionCompat;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.f2248b) + ArcCommonLog.TAG_COMMA + ((Object) this.f2249c) + ArcCommonLog.TAG_COMMA + ((Object) this.f2250d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        MediaDescription mediaDescriptionBuild = this.f2246L;
        if (mediaDescriptionBuild == null) {
            MediaDescription.Builder builder = new MediaDescription.Builder();
            builder.setMediaId(this.f2247a);
            builder.setTitle(this.f2248b);
            builder.setSubtitle(this.f2249c);
            builder.setDescription(this.f2250d);
            builder.setIconBitmap(this.f2251e);
            builder.setIconUri(this.f2252f);
            builder.setExtras(this.f2253s);
            builder.setMediaUri(this.f2245H);
            mediaDescriptionBuild = builder.build();
            this.f2246L = mediaDescriptionBuild;
        }
        mediaDescriptionBuild.writeToParcel(parcel, i11);
    }
}
