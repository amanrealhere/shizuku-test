package p139f5;

import ac.AbstractC0223i;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: f5.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4609u0 {

    /* JADX INFO: renamed from: b */
    public static final C4609u0 f22691b = new C4609u0(new HashSet());

    /* JADX INFO: renamed from: c */
    public static final String f22692c;

    /* JADX INFO: renamed from: a */
    public final AbstractC0223i f22693a;

    static {
        int i11 = AbstractC3933g.f20530a;
        f22692c = Integer.toString(0, 36);
    }

    public C4609u0(HashSet hashSet) {
        this.f22693a = AbstractC0223i.m551s(hashSet);
    }

    /* JADX INFO: renamed from: b */
    public static C4609u0 m12060b(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f22692c);
        if (parcelableArrayList == null) {
            AbstractC3927a.m11358i("SessionCommands", "Missing commands. Creating an empty SessionCommands");
            return f22691b;
        }
        HashSet hashSet = new HashSet();
        for (int i11 = 0; i11 < parcelableArrayList.size(); i11++) {
            hashSet.add(C4607t0.m12059a((Bundle) parcelableArrayList.get(i11)));
        }
        return new C4609u0(hashSet);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12061a(int i11) {
        Iterator<E> it = this.f22693a.iterator();
        while (it.hasNext()) {
            if (((C4607t0) it.next()).f22689a == i11) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4609u0) {
            return this.f22693a.equals(((C4609u0) obj).f22693a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f22693a);
    }
}
