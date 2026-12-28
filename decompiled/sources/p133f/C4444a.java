package p133f;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.AbstractC6405j;
import p010a9.C0181f;

/* JADX INFO: renamed from: f.a */
/* JADX INFO: loaded from: classes.dex */
public final class C4444a implements Parcelable {
    public static final Parcelable.Creator<C4444a> CREATOR = new C0181f(26);

    /* JADX INFO: renamed from: a */
    public final int f21964a;

    /* JADX INFO: renamed from: b */
    public final Intent f21965b;

    public C4444a(int i11, Intent intent) {
        this.f21964a = i11;
        this.f21965b = intent;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        String strValueOf;
        StringBuilder sb2 = new StringBuilder("ActivityResult{resultCode=");
        int i11 = this.f21964a;
        if (i11 != -1) {
            strValueOf = i11 != 0 ? String.valueOf(i11) : "RESULT_CANCELED";
        } else {
            strValueOf = "RESULT_OK";
        }
        sb2.append(strValueOf);
        sb2.append(", data=");
        sb2.append(this.f21965b);
        sb2.append('}');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        AbstractC6405j.m14278f(dest, "dest");
        dest.writeInt(this.f21964a);
        Intent intent = this.f21965b;
        dest.writeInt(intent == null ? 0 : 1);
        if (intent != null) {
            intent.writeToParcel(dest, i11);
        }
    }
}
