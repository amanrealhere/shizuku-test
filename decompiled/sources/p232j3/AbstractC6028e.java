package p232j3;

import android.app.Notification;
import android.graphics.drawable.Icon;

/* JADX INFO: renamed from: j3.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6028e {
    /* JADX INFO: renamed from: a */
    public static void m13843a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
        bigPictureStyle.bigPicture(icon);
    }

    /* JADX INFO: renamed from: b */
    public static void m13844b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
        bigPictureStyle.setContentDescription(charSequence);
    }

    /* JADX INFO: renamed from: c */
    public static void m13845c(Notification.BigPictureStyle bigPictureStyle, boolean z9) {
        bigPictureStyle.showBigPictureWhenCollapsed(z9);
    }
}
