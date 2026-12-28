package androidx.media3.session.legacy;

import ac.AbstractC0220f;
import ac.C0216b;
import ac.C0231q;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.List;
import p004a3.AbstractC0073a;
import p168g5.AbstractC5070q;
import p168g5.C5069p;

/* JADX INFO: loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new C5069p(4);

    /* JADX INFO: renamed from: H */
    public final long f2266H;

    /* JADX INFO: renamed from: L */
    public final AbstractCollection f2267L;

    /* JADX INFO: renamed from: M */
    public final long f2268M;

    /* JADX INFO: renamed from: Q */
    public final Bundle f2269Q;

    /* JADX INFO: renamed from: a */
    public final int f2270a;

    /* JADX INFO: renamed from: b */
    public final long f2271b;

    /* JADX INFO: renamed from: c */
    public final long f2272c;

    /* JADX INFO: renamed from: d */
    public final float f2273d;

    /* JADX INFO: renamed from: e */
    public final long f2274e;

    /* JADX INFO: renamed from: f */
    public final int f2275f;

    /* JADX INFO: renamed from: s */
    public final CharSequence f2276s;

    public PlaybackStateCompat(int i11, long j11, long j12, float f11, long j13, int i12, CharSequence charSequence, long j14, ArrayList arrayList, long j15, Bundle bundle) {
        AbstractCollection arrayList2;
        this.f2270a = i11;
        this.f2271b = j11;
        this.f2272c = j12;
        this.f2273d = f11;
        this.f2274e = j13;
        this.f2275f = i12;
        this.f2276s = charSequence;
        this.f2266H = j14;
        if (arrayList == null) {
            C0216b c0216b = AbstractC0220f.f671b;
            arrayList2 = C0231q.f701e;
        } else {
            arrayList2 = new ArrayList(arrayList);
        }
        this.f2267L = arrayList2;
        this.f2268M = j15;
        this.f2269Q = bundle;
    }

    /* JADX INFO: renamed from: a */
    public static PlaybackStateCompat m1543a(PlaybackState playbackState) {
        ArrayList arrayList = null;
        if (playbackState == null) {
            return null;
        }
        List<PlaybackState.CustomAction> customActions = playbackState.getCustomActions();
        if (customActions != null) {
            arrayList = new ArrayList(customActions.size());
            for (PlaybackState.CustomAction customAction : customActions) {
                if (customAction != null) {
                    PlaybackState.CustomAction customAction2 = customAction;
                    Bundle extras = customAction2.getExtras();
                    AbstractC5070q.m12531a(extras);
                    arrayList.add(new CustomAction(customAction2.getAction(), customAction2.getName(), customAction2.getIcon(), extras));
                }
            }
        }
        Bundle extras2 = playbackState.getExtras();
        AbstractC5070q.m12531a(extras2);
        return new PlaybackStateCompat(playbackState.getState(), playbackState.getPosition(), playbackState.getBufferedPosition(), playbackState.getPlaybackSpeed(), playbackState.getActions(), 0, playbackState.getErrorMessage(), playbackState.getLastPositionUpdateTime(), arrayList, playbackState.getActiveQueueItemId(), extras2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PlaybackState {state=");
        sb2.append(this.f2270a);
        sb2.append(", position=");
        sb2.append(this.f2271b);
        sb2.append(", buffered position=");
        sb2.append(this.f2272c);
        sb2.append(", speed=");
        sb2.append(this.f2273d);
        sb2.append(", updated=");
        sb2.append(this.f2266H);
        sb2.append(", actions=");
        sb2.append(this.f2274e);
        sb2.append(", error code=");
        sb2.append(this.f2275f);
        sb2.append(", error message=");
        sb2.append(this.f2276s);
        sb2.append(", custom actions=");
        sb2.append(this.f2267L);
        sb2.append(", active item id=");
        return AbstractC0073a.m157i(this.f2268M, ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT, sb2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f2270a);
        parcel.writeLong(this.f2271b);
        parcel.writeFloat(this.f2273d);
        parcel.writeLong(this.f2266H);
        parcel.writeLong(this.f2272c);
        parcel.writeLong(this.f2274e);
        TextUtils.writeToParcel(this.f2276s, parcel, i11);
        parcel.writeTypedList(this.f2267L);
        parcel.writeLong(this.f2268M);
        parcel.writeBundle(this.f2269Q);
        parcel.writeInt(this.f2275f);
    }

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new C0580c();

        /* JADX INFO: renamed from: a */
        public final String f2277a;

        /* JADX INFO: renamed from: b */
        public final CharSequence f2278b;

        /* JADX INFO: renamed from: c */
        public final int f2279c;

        /* JADX INFO: renamed from: d */
        public final Bundle f2280d;

        public CustomAction(String str, CharSequence charSequence, int i11, Bundle bundle) {
            this.f2277a = str;
            this.f2278b = charSequence;
            this.f2279c = i11;
            this.f2280d = bundle;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.f2278b) + ", mIcon=" + this.f2279c + ", mExtras=" + this.f2280d;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i11) {
            parcel.writeString(this.f2277a);
            TextUtils.writeToParcel(this.f2278b, parcel, i11);
            parcel.writeInt(this.f2279c);
            parcel.writeBundle(this.f2280d);
        }

        public CustomAction(Parcel parcel) {
            String string = parcel.readString();
            string.getClass();
            this.f2277a = string;
            CharSequence charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            charSequence.getClass();
            this.f2278b = charSequence;
            this.f2279c = parcel.readInt();
            this.f2280d = parcel.readBundle(AbstractC5070q.class.getClassLoader());
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f2270a = parcel.readInt();
        this.f2271b = parcel.readLong();
        this.f2273d = parcel.readFloat();
        this.f2266H = parcel.readLong();
        this.f2272c = parcel.readLong();
        this.f2274e = parcel.readLong();
        this.f2276s = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        AbstractCollection abstractCollectionCreateTypedArrayList = parcel.createTypedArrayList(CustomAction.CREATOR);
        if (abstractCollectionCreateTypedArrayList == null) {
            C0216b c0216b = AbstractC0220f.f671b;
            abstractCollectionCreateTypedArrayList = C0231q.f701e;
        }
        this.f2267L = abstractCollectionCreateTypedArrayList;
        this.f2268M = parcel.readLong();
        this.f2269Q = parcel.readBundle(AbstractC5070q.class.getClassLoader());
        this.f2275f = parcel.readInt();
    }
}
