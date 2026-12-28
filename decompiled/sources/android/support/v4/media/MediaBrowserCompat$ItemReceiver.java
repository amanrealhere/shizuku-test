package android.support.v4.media;

import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.media.session.AbstractC0280b;
import p022b.C0956c;

/* JADX INFO: loaded from: classes.dex */
class MediaBrowserCompat$ItemReceiver extends C0956c {
    @Override // p022b.C0956c
    /* JADX INFO: renamed from: a */
    public final void mo595a(int i11, Bundle bundle) {
        if (bundle != null) {
            bundle = AbstractC0280b.m616c(bundle);
        }
        if (i11 != 0 || bundle == null || !bundle.containsKey("media_item")) {
            throw null;
        }
        Parcelable parcelable = bundle.getParcelable("media_item");
        if (parcelable != null && !(parcelable instanceof MediaBrowserCompat$MediaItem)) {
            throw null;
        }
        throw null;
    }
}
