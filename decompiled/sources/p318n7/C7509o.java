package p318n7;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.UUID;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7337t;
import p474u9.C10205n6;
import p522w9.AbstractC11121j1;
import p606z6.EnumC13047l0;

/* JADX INFO: renamed from: n7.o */
/* JADX INFO: loaded from: classes.dex */
public final class C7509o implements Parcelable {
    public static final Parcelable.Creator<C7509o> CREATOR = new C7495a(12);

    /* JADX INFO: renamed from: a */
    public final C10205n6 f31371a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    public C7509o(Parcel parcel) {
        ?? ids = Collections.EMPTY_LIST;
        int i11 = parcel.readInt();
        if (i11 > 0) {
            ids = new ArrayList(i11);
            for (int i12 = 0; i12 < i11; i12++) {
                ids.add(UUID.fromString(parcel.readString()));
            }
        }
        ArrayList<String> uniqueWorkNames = parcel.createStringArrayList();
        ArrayList<String> tags = parcel.createStringArrayList();
        ?? states = Collections.EMPTY_LIST;
        int i13 = parcel.readInt();
        if (i13 > 0) {
            states = new ArrayList(i13);
            for (int i14 = 0; i14 < i13; i14++) {
                states.add(AbstractC11121j1.m20421g(parcel.readInt()));
            }
        }
        AbstractC6405j.m14278f(ids, "ids");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        AbstractC7337t.m15788r(arrayList, ids);
        AbstractC6405j.m14278f(uniqueWorkNames, "uniqueWorkNames");
        AbstractC7337t.m15788r(arrayList2, uniqueWorkNames);
        AbstractC6405j.m14278f(tags, "tags");
        AbstractC7337t.m15788r(arrayList3, tags);
        AbstractC6405j.m14278f(states, "states");
        AbstractC7337t.m15788r(arrayList4, states);
        if (arrayList.isEmpty() && arrayList2.isEmpty() && arrayList3.isEmpty() && arrayList4.isEmpty()) {
            throw new IllegalArgumentException("Must specify ids, uniqueNames, tags or states when building a WorkQuery");
        }
        this.f31371a = new C10205n6(arrayList, arrayList2, arrayList3, arrayList4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        C10205n6 c10205n6 = this.f31371a;
        ArrayList arrayList = (ArrayList) c10205n6.f41256a;
        parcel.writeInt(arrayList.size());
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                parcel.writeString(((UUID) it.next()).toString());
            }
        }
        parcel.writeStringList((ArrayList) c10205n6.f41257b);
        parcel.writeStringList((ArrayList) c10205n6.f41258c);
        ArrayList arrayList2 = (ArrayList) c10205n6.f41259d;
        parcel.writeInt(arrayList2.size());
        if (arrayList2.isEmpty()) {
            return;
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            parcel.writeInt(AbstractC11121j1.m20425k((EnumC13047l0) it2.next()));
        }
    }
}
