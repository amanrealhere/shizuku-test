package androidx.media3.session.legacy;

import android.os.Parcel;
import android.os.Parcelable;
import p168g5.C5069p;
import p168g5.InterfaceC5059f;
import p317n6.InterfaceC7494d;

/* JADX INFO: loaded from: classes.dex */
public final class MediaSessionCompat$Token implements Parcelable {
    public static final Parcelable.Creator<MediaSessionCompat$Token> CREATOR = new C5069p(2);

    /* JADX INFO: renamed from: a */
    public final Object f2257a = new Object();

    /* JADX INFO: renamed from: b */
    public final Object f2258b;

    /* JADX INFO: renamed from: c */
    public InterfaceC5059f f2259c;

    /* JADX INFO: renamed from: d */
    public InterfaceC7494d f2260d;

    public MediaSessionCompat$Token(Object obj, InterfaceC5059f interfaceC5059f) {
        this.f2258b = obj;
        this.f2259c = interfaceC5059f;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC5059f m1542a() {
        InterfaceC5059f interfaceC5059f;
        synchronized (this.f2257a) {
            interfaceC5059f = this.f2259c;
        }
        return interfaceC5059f;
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
        Object obj2 = ((MediaSessionCompat$Token) obj).f2258b;
        Object obj3 = this.f2258b;
        if (obj3 == null) {
            return obj2 == null;
        }
        if (obj2 == null) {
            return false;
        }
        return obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f2258b;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable((Parcelable) this.f2258b, i11);
    }
}
