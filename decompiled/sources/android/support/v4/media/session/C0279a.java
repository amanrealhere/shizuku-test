package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: android.support.v4.media.session.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0279a implements Parcelable.Creator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f853a;

    public /* synthetic */ C0279a(int i11) {
        this.f853a = i11;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        switch (this.f853a) {
            case 0:
                MediaSessionCompat$ResultReceiverWrapper mediaSessionCompat$ResultReceiverWrapper = new MediaSessionCompat$ResultReceiverWrapper();
                mediaSessionCompat$ResultReceiverWrapper.f830a = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
                return mediaSessionCompat$ResultReceiverWrapper;
            case 1:
                return new Parcelable(parcel) { // from class: android.support.v4.media.session.MediaSessionCompat$QueueItem
                    public static final Parcelable.Creator<MediaSessionCompat$QueueItem> CREATOR = new C0279a(1);

                    /* JADX INFO: renamed from: a */
                    public final MediaDescriptionCompat f828a;

                    /* JADX INFO: renamed from: b */
                    public final long f829b;

                    {
                        this.f828a = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                        this.f829b = parcel.readLong();
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        StringBuilder sb2 = new StringBuilder("MediaSession.QueueItem {Description=");
                        sb2.append(this.f828a);
                        sb2.append(", Id=");
                        return AbstractC0073a.m157i(this.f829b, " }", sb2);
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i11) {
                        this.f828a.writeToParcel(parcel2, i11);
                        parcel2.writeLong(this.f829b);
                    }
                };
            case 2:
                final Parcelable parcelable = parcel.readParcelable(null);
                return new Parcelable(parcelable) { // from class: android.support.v4.media.session.MediaSessionCompat$Token
                    public static final Parcelable.Creator<MediaSessionCompat$Token> CREATOR = new C0279a(2);

                    /* JADX INFO: renamed from: a */
                    public final Object f831a = new Object();

                    /* JADX INFO: renamed from: b */
                    public final Object f832b;

                    {
                        this.f832b = parcelable;
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof MediaSessionCompat$Token)) {
                            return false;
                        }
                        Object obj2 = ((MediaSessionCompat$Token) obj).f832b;
                        Object obj3 = this.f832b;
                        if (obj3 == null) {
                            return obj2 == null;
                        }
                        if (obj2 == null) {
                            return false;
                        }
                        return obj3.equals(obj2);
                    }

                    public final int hashCode() {
                        Object obj = this.f832b;
                        if (obj == null) {
                            return 0;
                        }
                        return obj.hashCode();
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i11) {
                        parcel2.writeParcelable((Parcelable) this.f832b, i11);
                    }
                };
            case 3:
                ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo();
                parcelableVolumeInfo.f833a = parcel.readInt();
                parcelableVolumeInfo.f835c = parcel.readInt();
                parcelableVolumeInfo.f836d = parcel.readInt();
                parcelableVolumeInfo.f837e = parcel.readInt();
                parcelableVolumeInfo.f834b = parcel.readInt();
                return parcelableVolumeInfo;
            default:
                return new PlaybackStateCompat(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i11) {
        switch (this.f853a) {
            case 0:
                return new MediaSessionCompat$ResultReceiverWrapper[i11];
            case 1:
                return new MediaSessionCompat$QueueItem[i11];
            case 2:
                return new MediaSessionCompat$Token[i11];
            case 3:
                return new ParcelableVolumeInfo[i11];
            default:
                return new PlaybackStateCompat[i11];
        }
    }
}
