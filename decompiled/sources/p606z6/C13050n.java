package p606z6;

import android.app.Notification;

/* JADX INFO: renamed from: z6.n */
/* JADX INFO: loaded from: classes.dex */
public final class C13050n {

    /* JADX INFO: renamed from: a */
    public final int f48204a;

    /* JADX INFO: renamed from: b */
    public final int f48205b;

    /* JADX INFO: renamed from: c */
    public final Notification f48206c;

    public C13050n(int i11, Notification notification, int i12) {
        this.f48204a = i11;
        this.f48206c = notification;
        this.f48205b = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C13050n.class != obj.getClass()) {
            return false;
        }
        C13050n c13050n = (C13050n) obj;
        if (this.f48204a == c13050n.f48204a && this.f48205b == c13050n.f48205b) {
            return this.f48206c.equals(c13050n.f48206c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f48206c.hashCode() + (((this.f48204a * 31) + this.f48205b) * 31);
    }

    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f48204a + ", mForegroundServiceType=" + this.f48205b + ", mNotification=" + this.f48206c + '}';
    }
}
