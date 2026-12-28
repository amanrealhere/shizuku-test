package p318n7;

import android.net.Network;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.work.WorkerParameters;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.UUID;
import kotlin.jvm.internal.AbstractC6405j;
import p499v8.C10725d;
import p578y9.AbstractC12365df;
import p606z6.C13038h;

/* JADX INFO: renamed from: n7.r */
/* JADX INFO: loaded from: classes.dex */
public final class C7512r implements Parcelable {
    public static final Parcelable.Creator<C7512r> CREATOR = new C7495a(15);

    /* JADX INFO: renamed from: a */
    public final UUID f31374a;

    /* JADX INFO: renamed from: b */
    public final C13038h f31375b;

    /* JADX INFO: renamed from: c */
    public final HashSet f31376c;

    /* JADX INFO: renamed from: d */
    public final C10725d f31377d;

    /* JADX INFO: renamed from: e */
    public final int f31378e;

    /* JADX INFO: renamed from: f */
    public final int f31379f;

    public C7512r(WorkerParameters workerParameters) {
        this.f31374a = workerParameters.f3443a;
        this.f31375b = workerParameters.f3444b;
        this.f31376c = workerParameters.f3445c;
        this.f31377d = workerParameters.f3446d;
        this.f31378e = workerParameters.f3447e;
        this.f31379f = workerParameters.f3451i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f31374a.toString());
        C13038h data = this.f31375b;
        AbstractC6405j.m14278f(data, "data");
        C13038h c13038h = C13038h.f48185b;
        parcel.writeByteArray(AbstractC12365df.m21892c(data));
        parcel.writeStringList(new ArrayList(this.f31376c));
        C7503i c7503i = new C7503i();
        c7503i.f31359a = this.f31377d;
        c7503i.writeToParcel(parcel, i11);
        parcel.writeInt(this.f31378e);
        parcel.writeInt(this.f31379f);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001b  */
    public C7512r(Parcel parcel) {
        C13038h data;
        ArrayList arrayList;
        this.f31374a = UUID.fromString(parcel.readString());
        byte[] bArrCreateByteArray = parcel.createByteArray();
        if (bArrCreateByteArray != null) {
            C13038h c13038h = C13038h.f48185b;
            data = AbstractC12365df.m21890a(bArrCreateByteArray);
            data = data == null ? C13038h.f48185b : data;
        }
        AbstractC6405j.m14278f(data, "data");
        this.f31375b = data;
        this.f31376c = new HashSet(parcel.createStringArrayList());
        ClassLoader classLoader = C7503i.class.getClassLoader();
        Network network = parcel.readInt() == 1 ? (Network) parcel.readParcelable(classLoader) : null;
        if (parcel.readInt() == 1) {
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            arrayList = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                arrayList.add((Uri) parcelable);
            }
        } else {
            arrayList = null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.readInt() == 1 ? parcel.createStringArrayList() : null;
        C10725d c10725d = new C10725d(14);
        c10725d.f42841d = network;
        if (arrayList != null) {
            c10725d.f42840c = arrayList;
        }
        if (arrayListCreateStringArrayList != null) {
            c10725d.f42839b = arrayListCreateStringArrayList;
        }
        this.f31377d = c10725d;
        this.f31378e = parcel.readInt();
        this.f31379f = parcel.readInt();
    }
}
