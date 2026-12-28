package p522w9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p172g9.AbstractC5116s;
import p189h9.AbstractC5365a;

/* JADX INFO: renamed from: w9.b */
/* JADX INFO: loaded from: classes.dex */
public final class C10968b extends AbstractC5365a {
    public static final Parcelable.Creator<C10968b> CREATOR = new C10949a(7);

    /* JADX INFO: renamed from: a */
    public int f43617a;

    /* JADX INFO: renamed from: b */
    public boolean f43618b;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C10968b)) {
            return false;
        }
        C10968b c10968b = (C10968b) obj;
        return this.f43617a == c10968b.f43617a && AbstractC5116s.m12598h(Boolean.valueOf(this.f43618b), Boolean.valueOf(c10968b.f43618b));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f43617a), Boolean.valueOf(this.f43618b)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        int i12 = this.f43617a;
        AbstractC11178m1.m20484h(parcel, 2, 4);
        parcel.writeInt(i12);
        boolean z9 = this.f43618b;
        AbstractC11178m1.m20484h(parcel, 3, 4);
        parcel.writeInt(z9 ? 1 : 0);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
