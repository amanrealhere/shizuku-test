package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
public final class MultiInstanceInvalidationService extends Service {

    /* JADX INFO: renamed from: a */
    public int f3111a;

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f3112b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final RemoteCallbackListC0678u f3113c = new RemoteCallbackListC0678u(this);

    /* JADX INFO: renamed from: d */
    public final BinderC0676t f3114d = new BinderC0676t(this);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        AbstractC6405j.m14278f(intent, "intent");
        return this.f3114d;
    }
}
