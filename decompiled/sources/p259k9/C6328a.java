package p259k9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import p116e9.InterfaceC4218j;
import p172g9.AbstractC5116s;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;

/* JADX INFO: renamed from: k9.a */
/* JADX INFO: loaded from: classes.dex */
public final class C6328a extends AbstractC5365a {
    public static final Parcelable.Creator<C6328a> CREATOR = new C6332e();

    /* JADX INFO: renamed from: a */
    public final List f27950a;

    /* JADX INFO: renamed from: b */
    public final boolean f27951b;

    /* JADX INFO: renamed from: c */
    public final String f27952c;

    /* JADX INFO: renamed from: d */
    public final String f27953d;

    public C6328a(ArrayList arrayList, boolean z9, String str, String str2) {
        AbstractC5116s.m12595e(arrayList);
        this.f27950a = arrayList;
        this.f27951b = z9;
        this.f27952c = str;
        this.f27953d = str2;
    }

    /* JADX INFO: renamed from: a */
    public static C6328a m14185a(List list, boolean z9) {
        TreeSet treeSet = new TreeSet(C6331d.f27956a);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((InterfaceC4218j) it.next()).mo11686a());
        }
        return new C6328a(new ArrayList(treeSet), z9, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C6328a)) {
            return false;
        }
        C6328a c6328a = (C6328a) obj;
        return this.f27951b == c6328a.f27951b && AbstractC5116s.m12598h(this.f27950a, c6328a.f27950a) && AbstractC5116s.m12598h(this.f27952c, c6328a.f27952c) && AbstractC5116s.m12598h(this.f27953d, c6328a.f27953d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f27951b), this.f27950a, this.f27952c, this.f27953d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20481e(parcel, this.f27950a, 1);
        AbstractC11178m1.m20484h(parcel, 2, 4);
        parcel.writeInt(this.f27951b ? 1 : 0);
        AbstractC11178m1.m20478b(parcel, this.f27952c, 3);
        AbstractC11178m1.m20478b(parcel, this.f27953d, 4);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
