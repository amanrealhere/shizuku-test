package androidx.media3.session.legacy;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p004a3.AbstractC0073a;
import p168g5.C5069p;

/* JADX INFO: loaded from: classes.dex */
public final class MediaSessionCompat$QueueItem implements Parcelable {
    public static final Parcelable.Creator<MediaSessionCompat$QueueItem> CREATOR = new C5069p(1);

    /* JADX INFO: renamed from: a */
    public final MediaDescriptionCompat f2255a;

    /* JADX INFO: renamed from: b */
    public final long f2256b;

    public MediaSessionCompat$QueueItem(MediaDescriptionCompat mediaDescriptionCompat, long j11) {
        if (mediaDescriptionCompat == null) {
            throw new IllegalArgumentException("Description cannot be null");
        }
        if (j11 == -1) {
            throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
        }
        this.f2255a = mediaDescriptionCompat;
        this.f2256b = j11;
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList m1541a(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaSession.QueueItem queueItem = (MediaSession.QueueItem) it.next();
            arrayList.add(new MediaSessionCompat$QueueItem(MediaDescriptionCompat.m1538a(queueItem.getDescription()), queueItem.getQueueId()));
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MediaSession.QueueItem {Description=");
        sb2.append(this.f2255a);
        sb2.append(", Id=");
        return AbstractC0073a.m157i(this.f2256b, " }", sb2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        this.f2255a.writeToParcel(parcel, i11);
        parcel.writeLong(this.f2256b);
    }

    public MediaSessionCompat$QueueItem(Parcel parcel) {
        this.f2255a = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        this.f2256b = parcel.readLong();
    }
}
