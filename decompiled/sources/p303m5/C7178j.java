package p303m5;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import java.util.Collections;
import java.util.HashSet;
import p168g5.C5069p;

/* JADX INFO: renamed from: m5.j */
/* JADX INFO: loaded from: classes.dex */
public final class C7178j extends C7182m {
    public static final Parcelable.Creator<C7178j> CREATOR = new C5069p(24);

    /* JADX INFO: renamed from: a */
    public HashSet f30500a;

    public C7178j(Parcel parcel) {
        super(parcel);
        int i11 = parcel.readInt();
        this.f30500a = new HashSet();
        String[] strArr = new String[i11];
        parcel.readStringArray(strArr);
        Collections.addAll(this.f30500a, strArr);
    }

    @Override // android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.f30500a.size());
        HashSet hashSet = this.f30500a;
        parcel.writeStringArray((String[]) hashSet.toArray(new String[hashSet.size()]));
    }

    public C7178j() {
        super(AbsSavedState.EMPTY_STATE);
    }
}
