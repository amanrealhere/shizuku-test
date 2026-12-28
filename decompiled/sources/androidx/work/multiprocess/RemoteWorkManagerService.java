package androidx.work.multiprocess;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import p305m7.BinderC7234w;
import p606z6.C13066y;

/* JADX INFO: loaded from: classes.dex */
public class RemoteWorkManagerService extends Service {

    /* JADX INFO: renamed from: b */
    public static final String f3488b = C13066y.m22548g("RemoteWorkManagerService");

    /* JADX INFO: renamed from: a */
    public BinderC7234w f3489a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        C13066y.m22547e().m22553f(f3488b, "Binding to RemoteWorkManager");
        return this.f3489a;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.f3489a = new BinderC7234w(this);
    }
}
