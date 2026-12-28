package p232j3;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import p004a3.C0076d;
import p031b8.AbstractC1084g;

/* JADX INFO: renamed from: j3.g */
/* JADX INFO: loaded from: classes.dex */
public final class C6030g {

    /* JADX INFO: renamed from: a */
    public final Context f26952a;

    /* JADX INFO: renamed from: e */
    public CharSequence f26956e;

    /* JADX INFO: renamed from: f */
    public CharSequence f26957f;

    /* JADX INFO: renamed from: g */
    public PendingIntent f26958g;

    /* JADX INFO: renamed from: h */
    public int f26959h;

    /* JADX INFO: renamed from: j */
    public AbstractC1084g f26961j;

    /* JADX INFO: renamed from: k */
    public String f26962k;

    /* JADX INFO: renamed from: m */
    public boolean f26964m;

    /* JADX INFO: renamed from: n */
    public String f26965n;

    /* JADX INFO: renamed from: o */
    public Bundle f26966o;

    /* JADX INFO: renamed from: p */
    public String f26967p;

    /* JADX INFO: renamed from: q */
    public final boolean f26968q;

    /* JADX INFO: renamed from: r */
    public final Notification f26969r;

    /* JADX INFO: renamed from: s */
    public boolean f26970s;

    /* JADX INFO: renamed from: t */
    public final ArrayList f26971t;

    /* JADX INFO: renamed from: b */
    public final ArrayList f26953b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final ArrayList f26954c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final ArrayList f26955d = new ArrayList();

    /* JADX INFO: renamed from: i */
    public boolean f26960i = true;

    /* JADX INFO: renamed from: l */
    public boolean f26963l = false;

    public C6030g(Context context, String str) {
        Notification notification = new Notification();
        this.f26969r = notification;
        this.f26952a = context;
        this.f26967p = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f26959h = 0;
        this.f26971t = new ArrayList();
        this.f26968q = true;
    }

    /* JADX INFO: renamed from: b */
    public static CharSequence m13846b(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    /* JADX INFO: renamed from: a */
    public final Notification m13847a() {
        Bundle bundle;
        C0076d c0076d = new C0076d(this);
        C6030g c6030g = (C6030g) c0076d.f179c;
        AbstractC1084g abstractC1084g = c6030g.f26961j;
        if (abstractC1084g != null) {
            abstractC1084g.mo2699I0(c0076d);
        }
        Notification notificationBuild = ((Notification.Builder) c0076d.f178b).build();
        if (abstractC1084g != null) {
            c6030g.f26961j.getClass();
        }
        if (abstractC1084g != null && (bundle = notificationBuild.extras) != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", abstractC1084g.mo2706P0());
        }
        return notificationBuild;
    }

    /* JADX INFO: renamed from: c */
    public final void m13848c(int i11) {
        Notification notification = this.f26969r;
        notification.flags = i11 | notification.flags;
    }

    /* JADX INFO: renamed from: d */
    public final void m13849d(AbstractC1084g abstractC1084g) {
        if (this.f26961j != abstractC1084g) {
            this.f26961j = abstractC1084g;
            if (((C6030g) abstractC1084g.f4851b) != this) {
                abstractC1084g.f4851b = this;
                m13849d(abstractC1084g);
            }
        }
    }
}
