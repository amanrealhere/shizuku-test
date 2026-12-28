package p028b5;

import android.os.Bundle;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1034m0 {

    /* JADX INFO: renamed from: b */
    public static final C1034m0 f4608b;

    /* JADX INFO: renamed from: c */
    public static final String f4609c;

    /* JADX INFO: renamed from: a */
    public final C1027j f4610a;

    static {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        AbstractC3927a.m11354e(!false);
        f4608b = new C1034m0(new C1027j(sparseBooleanArray));
        int i11 = AbstractC3933g.f20530a;
        f4609c = Integer.toString(0, 36);
    }

    public C1034m0(C1027j c1027j) {
        this.f4610a = c1027j;
    }

    /* JADX INFO: renamed from: a */
    public static C1034m0 m2585a(Bundle bundle) {
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(f4609c);
        if (integerArrayList == null) {
            return f4608b;
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i11 = 0; i11 < integerArrayList.size(); i11++) {
            int iIntValue = integerArrayList.get(i11).intValue();
            AbstractC3927a.m11354e(!false);
            sparseBooleanArray.append(iIntValue, true);
        }
        AbstractC3927a.m11354e(!false);
        return new C1034m0(new C1027j(sparseBooleanArray));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1034m0) {
            return this.f4610a.equals(((C1034m0) obj).f4610a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4610a.hashCode();
    }
}
