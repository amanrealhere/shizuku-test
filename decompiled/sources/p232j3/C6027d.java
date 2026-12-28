package p232j3;

import android.app.PendingIntent;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: renamed from: j3.d */
/* JADX INFO: loaded from: classes.dex */
public final class C6027d {

    /* JADX INFO: renamed from: a */
    public final Bundle f26943a;

    /* JADX INFO: renamed from: b */
    public IconCompat f26944b;

    /* JADX INFO: renamed from: c */
    public final boolean f26945c;

    /* JADX INFO: renamed from: d */
    public final boolean f26946d;

    /* JADX INFO: renamed from: e */
    public final int f26947e;

    /* JADX INFO: renamed from: f */
    public final CharSequence f26948f;

    /* JADX INFO: renamed from: g */
    public final PendingIntent f26949g;

    public C6027d(int i11, CharSequence charSequence, PendingIntent pendingIntent) {
        IconCompat iconCompatM817a = i11 == 0 ? null : IconCompat.m817a(i11);
        Bundle bundle = new Bundle();
        this.f26946d = true;
        this.f26944b = iconCompatM817a;
        if (iconCompatM817a != null) {
            int i12 = iconCompatM817a.f1478a;
            if ((i12 == -1 ? ((Icon) iconCompatM817a.f1479b).getType() : i12) == 2) {
                this.f26947e = iconCompatM817a.m818b();
            }
        }
        this.f26948f = C6030g.m13846b(charSequence);
        this.f26949g = pendingIntent;
        this.f26943a = bundle;
        this.f26945c = true;
        this.f26946d = true;
    }
}
