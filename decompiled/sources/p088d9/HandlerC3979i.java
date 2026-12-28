package p088d9;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import p419r9.HandlerC8928e;

/* JADX INFO: renamed from: d9.i */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC3979i extends HandlerC8928e {

    /* JADX INFO: renamed from: a */
    public final Context f20705a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3974d f20706b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC3979i(C3974d c3974d, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), 0);
        this.f20706b = c3974d;
        this.f20705a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i11 = message.what;
        if (i11 != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i11);
            return;
        }
        int i12 = C3975e.f20692a;
        C3974d c3974d = this.f20706b;
        Context context = this.f20705a;
        int iM11413c = c3974d.m11413c(context, i12);
        int i13 = AbstractC3976f.f20696c;
        if (iM11413c == 1 || iM11413c == 2 || iM11413c == 3 || iM11413c == 9) {
            Intent intentM11412b = c3974d.m11412b(context, iM11413c, "n");
            c3974d.m11409g(context, iM11413c, intentM11412b == null ? null : PendingIntent.getActivity(context, 0, intentM11412b, 201326592));
        }
    }
}
