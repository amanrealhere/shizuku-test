package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import p010a9.C0181f;

/* JADX INFO: loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new C0181f(3);

    /* JADX INFO: renamed from: H */
    public final Uri f816H;

    /* JADX INFO: renamed from: L */
    public MediaDescription f817L;

    /* JADX INFO: renamed from: a */
    public final String f818a;

    /* JADX INFO: renamed from: b */
    public final CharSequence f819b;

    /* JADX INFO: renamed from: c */
    public final CharSequence f820c;

    /* JADX INFO: renamed from: d */
    public final CharSequence f821d;

    /* JADX INFO: renamed from: e */
    public final Bitmap f822e;

    /* JADX INFO: renamed from: f */
    public final Uri f823f;

    /* JADX INFO: renamed from: s */
    public final Bundle f824s;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f818a = str;
        this.f819b = charSequence;
        this.f820c = charSequence2;
        this.f821d = charSequence3;
        this.f822e = bitmap;
        this.f823f = uri;
        this.f824s = bundle;
        this.f816H = uri2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.f819b) + ArcCommonLog.TAG_COMMA + ((Object) this.f820c) + ArcCommonLog.TAG_COMMA + ((Object) this.f821d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        MediaDescription mediaDescriptionM596a = this.f817L;
        if (mediaDescriptionM596a == null) {
            MediaDescription.Builder builderM597b = AbstractC0276a.m597b();
            AbstractC0276a.m609n(builderM597b, this.f818a);
            AbstractC0276a.m611p(builderM597b, this.f819b);
            AbstractC0276a.m610o(builderM597b, this.f820c);
            AbstractC0276a.m605j(builderM597b, this.f821d);
            AbstractC0276a.m607l(builderM597b, this.f822e);
            AbstractC0276a.m608m(builderM597b, this.f823f);
            AbstractC0276a.m606k(builderM597b, this.f824s);
            AbstractC0277b.m613b(builderM597b, this.f816H);
            mediaDescriptionM596a = AbstractC0276a.m596a(builderM597b);
            this.f817L = mediaDescriptionM596a;
        }
        mediaDescriptionM596a.writeToParcel(parcel, i11);
    }
}
