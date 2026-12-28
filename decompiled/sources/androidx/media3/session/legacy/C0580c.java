package androidx.media3.session.legacy;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: androidx.media3.session.legacy.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0580c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return new PlaybackStateCompat.CustomAction(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i11) {
        return new PlaybackStateCompat.CustomAction[i11];
    }
}
