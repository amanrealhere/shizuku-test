package p232j3;

import android.app.Notification;
import androidx.core.graphics.drawable.IconCompat;
import p004a3.C0076d;
import p031b8.AbstractC1084g;

/* JADX INFO: renamed from: j3.f */
/* JADX INFO: loaded from: classes.dex */
public final class C6029f extends AbstractC1084g {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f26950c;

    /* JADX INFO: renamed from: d */
    public Object f26951d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6029f(int i11) {
        super(3);
        this.f26950c = i11;
    }

    @Override // p031b8.AbstractC1084g
    /* JADX INFO: renamed from: I0 */
    public final void mo2699I0(C0076d c0076d) {
        switch (this.f26950c) {
            case 0:
                Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle((Notification.Builder) c0076d.f178b).setBigContentTitle(null);
                IconCompat iconCompat = (IconCompat) this.f26951d;
                if (iconCompat != null) {
                    AbstractC6028e.m13843a(bigContentTitle, iconCompat.m819c());
                }
                AbstractC6028e.m13845c(bigContentTitle, false);
                AbstractC6028e.m13844b(bigContentTitle, null);
                break;
            default:
                new Notification.BigTextStyle((Notification.Builder) c0076d.f178b).setBigContentTitle(null).bigText((CharSequence) this.f26951d);
                break;
        }
    }

    @Override // p031b8.AbstractC1084g
    /* JADX INFO: renamed from: P0 */
    public final String mo2706P0() {
        switch (this.f26950c) {
            case 0:
                return "androidx.core.app.NotificationCompat$BigPictureStyle";
            default:
                return "androidx.core.app.NotificationCompat$BigTextStyle";
        }
    }
}
