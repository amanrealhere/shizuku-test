package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;
import p010a9.C0181f;
import p088d9.C3971a;
import p143f9.C4679l;
import p172g9.AbstractC5116s;
import p189h9.AbstractC5365a;
import p522w9.AbstractC11178m1;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
public final class Status extends AbstractC5365a implements ReflectedParcelable {

    /* JADX INFO: renamed from: a */
    public final int f6823a;

    /* JADX INFO: renamed from: b */
    public final String f6824b;

    /* JADX INFO: renamed from: c */
    public final PendingIntent f6825c;

    /* JADX INFO: renamed from: d */
    public final C3971a f6826d;

    /* JADX INFO: renamed from: e */
    public static final Status f6822e = new Status(8, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new C0181f(25);

    public Status(int i11, String str, PendingIntent pendingIntent, C3971a c3971a) {
        this.f6823a = i11;
        this.f6824b = str;
        this.f6825c = pendingIntent;
        this.f6826d = c3971a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f6823a == status.f6823a && AbstractC5116s.m12598h(this.f6824b, status.f6824b) && AbstractC5116s.m12598h(this.f6825c, status.f6825c) && AbstractC5116s.m12598h(this.f6826d, status.f6826d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f6823a), this.f6824b, this.f6825c, this.f6826d});
    }

    public final String toString() {
        C4679l c4679l = new C4679l(this);
        String strM17545f = this.f6824b;
        if (strM17545f == null) {
            int i11 = this.f6823a;
            switch (i11) {
                case -1:
                    strM17545f = "SUCCESS_CACHE";
                    break;
                case 0:
                    strM17545f = "SUCCESS";
                    break;
                case 1:
                case 9:
                case 11:
                case 12:
                default:
                    strM17545f = AbstractC8471a.m17545f(i11, "unknown status code: ");
                    break;
                case 2:
                    strM17545f = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    strM17545f = "SERVICE_DISABLED";
                    break;
                case 4:
                    strM17545f = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    strM17545f = "INVALID_ACCOUNT";
                    break;
                case 6:
                    strM17545f = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    strM17545f = "NETWORK_ERROR";
                    break;
                case 8:
                    strM17545f = "INTERNAL_ERROR";
                    break;
                case 10:
                    strM17545f = "DEVELOPER_ERROR";
                    break;
                case 13:
                    strM17545f = "ERROR";
                    break;
                case 14:
                    strM17545f = "INTERRUPTED";
                    break;
                case 15:
                    strM17545f = "TIMEOUT";
                    break;
                case 16:
                    strM17545f = "CANCELED";
                    break;
                case 17:
                    strM17545f = "API_NOT_CONNECTED";
                    break;
                case 18:
                    strM17545f = "DEAD_CLIENT";
                    break;
                case 19:
                    strM17545f = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    strM17545f = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    strM17545f = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case 22:
                    strM17545f = "RECONNECTION_TIMED_OUT";
                    break;
            }
        }
        c4679l.m12160y(strM17545f, "statusCode");
        c4679l.m12160y(this.f6825c, "resolution");
        return c4679l.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM20482f = AbstractC11178m1.m20482f(parcel, 20293);
        AbstractC11178m1.m20484h(parcel, 1, 4);
        parcel.writeInt(this.f6823a);
        AbstractC11178m1.m20478b(parcel, this.f6824b, 2);
        AbstractC11178m1.m20477a(parcel, 3, this.f6825c, i11);
        AbstractC11178m1.m20477a(parcel, 4, this.f6826d, i11);
        AbstractC11178m1.m20483g(parcel, iM20482f);
    }
}
