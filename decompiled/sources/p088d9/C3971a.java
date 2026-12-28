package p088d9;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import java.util.Arrays;
import p010a9.C0181f;
import p143f9.C4679l;
import p172g9.AbstractC5116s;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: d9.a */
/* JADX INFO: loaded from: classes.dex */
public final class C3971a extends AbstractC5365a {

    /* JADX INFO: renamed from: a */
    public final int f20680a;

    /* JADX INFO: renamed from: b */
    public final int f20681b;

    /* JADX INFO: renamed from: c */
    public final PendingIntent f20682c;

    /* JADX INFO: renamed from: d */
    public final String f20683d;

    /* JADX INFO: renamed from: e */
    public static final C3971a f20679e = new C3971a(0);
    public static final Parcelable.Creator<C3971a> CREATOR = new C0181f(22);

    public C3971a(int i11, int i12, PendingIntent pendingIntent, String str) {
        this.f20680a = i11;
        this.f20681b = i12;
        this.f20682c = pendingIntent;
        this.f20683d = str;
    }

    /* JADX INFO: renamed from: a */
    public static String m11404a(int i11) {
        if (i11 == 99) {
            return "UNFINISHED";
        }
        if (i11 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i11) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i11) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        return AbstractC8471a.m17546g(i11, "UNKNOWN_ERROR_CODE(", ")");
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3971a)) {
            return false;
        }
        C3971a c3971a = (C3971a) obj;
        return this.f20681b == c3971a.f20681b && AbstractC5116s.m12598h(this.f20682c, c3971a.f20682c) && AbstractC5116s.m12598h(this.f20683d, c3971a.f20683d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f20681b), this.f20682c, this.f20683d});
    }

    public final String toString() {
        C4679l c4679l = new C4679l(this);
        c4679l.m12160y(m11404a(this.f20681b), "statusCode");
        c4679l.m12160y(this.f20682c, "resolution");
        c4679l.m12160y(this.f20683d, Contract.MESSAGE);
        return c4679l.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20484h(parcel, 1, 4);
        parcel.writeInt(this.f20680a);
        AbstractC11178m1.m20484h(parcel, 2, 4);
        parcel.writeInt(this.f20681b);
        AbstractC11178m1.m20477a(parcel, 3, this.f20682c, i11);
        AbstractC11178m1.m20478b(parcel, this.f20683d, 4);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }

    public C3971a(int i11) {
        this(1, i11, null, null);
    }

    public C3971a(int i11, PendingIntent pendingIntent) {
        this(1, i11, pendingIntent, null);
    }
}
