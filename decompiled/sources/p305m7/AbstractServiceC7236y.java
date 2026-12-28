package p305m7;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import p606z6.C13066y;

/* JADX INFO: renamed from: m7.y */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractServiceC7236y extends Service {

    /* JADX INFO: renamed from: b */
    public static final String f30693b = C13066y.m22548g("RemoteWorkerService");

    /* JADX INFO: renamed from: a */
    public BinderC7221j f30694a;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        C13066y.m22547e().m22553f(f30693b, "Binding to RemoteWorkerService");
        return this.f30694a;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f30694a = new BinderC7221j(this);
    }
}
