package p143f9;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: renamed from: f9.r */
/* JADX INFO: loaded from: classes.dex */
public final class C4685r extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public Context f22915a;

    /* JADX INFO: renamed from: b */
    public final C4679l f22916b;

    public C4685r(C4679l c4679l) {
        this.f22916b = c4679l;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            Object obj = this.f22916b.f22898c;
            throw null;
        }
    }
}
