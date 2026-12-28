package android.support.v4.media.session;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.ArrayList;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new C0279a(4);

    /* JADX INFO: renamed from: H */
    public final long f838H;

    /* JADX INFO: renamed from: L */
    public final ArrayList f839L;

    /* JADX INFO: renamed from: M */
    public final long f840M;

    /* JADX INFO: renamed from: Q */
    public final Bundle f841Q;

    /* JADX INFO: renamed from: a */
    public final int f842a;

    /* JADX INFO: renamed from: b */
    public final long f843b;

    /* JADX INFO: renamed from: c */
    public final long f844c;

    /* JADX INFO: renamed from: d */
    public final float f845d;

    /* JADX INFO: renamed from: e */
    public final long f846e;

    /* JADX INFO: renamed from: f */
    public final int f847f;

    /* JADX INFO: renamed from: s */
    public final CharSequence f848s;

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new C0281c();

        /* JADX INFO: renamed from: a */
        public final String f849a;

        /* JADX INFO: renamed from: b */
        public final CharSequence f850b;

        /* JADX INFO: renamed from: c */
        public final int f851c;

        /* JADX INFO: renamed from: d */
        public final Bundle f852d;

        public CustomAction(Parcel parcel) {
            this.f849a = parcel.readString();
            this.f850b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f851c = parcel.readInt();
            this.f852d = parcel.readBundle(AbstractC0280b.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.f850b) + ", mIcon=" + this.f851c + ", mExtras=" + this.f852d;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i11) {
            parcel.writeString(this.f849a);
            TextUtils.writeToParcel(this.f850b, parcel, i11);
            parcel.writeInt(this.f851c);
            parcel.writeBundle(this.f852d);
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f842a = parcel.readInt();
        this.f843b = parcel.readLong();
        this.f845d = parcel.readFloat();
        this.f838H = parcel.readLong();
        this.f844c = parcel.readLong();
        this.f846e = parcel.readLong();
        this.f848s = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f839L = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f840M = parcel.readLong();
        this.f841Q = parcel.readBundle(AbstractC0280b.class.getClassLoader());
        this.f847f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PlaybackState {state=");
        sb2.append(this.f842a);
        sb2.append(", position=");
        sb2.append(this.f843b);
        sb2.append(", buffered position=");
        sb2.append(this.f844c);
        sb2.append(", speed=");
        sb2.append(this.f845d);
        sb2.append(", updated=");
        sb2.append(this.f838H);
        sb2.append(", actions=");
        sb2.append(this.f846e);
        sb2.append(", error code=");
        sb2.append(this.f847f);
        sb2.append(", error message=");
        sb2.append(this.f848s);
        sb2.append(", custom actions=");
        sb2.append(this.f839L);
        sb2.append(", active item id=");
        return AbstractC0073a.m157i(this.f840M, ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT, sb2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f842a);
        parcel.writeLong(this.f843b);
        parcel.writeFloat(this.f845d);
        parcel.writeLong(this.f838H);
        parcel.writeLong(this.f844c);
        parcel.writeLong(this.f846e);
        TextUtils.writeToParcel(this.f848s, parcel, i11);
        parcel.writeTypedList(this.f839L);
        parcel.writeLong(this.f840M);
        parcel.writeBundle(this.f841Q);
        parcel.writeInt(this.f847f);
    }
}
