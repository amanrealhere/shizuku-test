package p168g5;

import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.Messenger;
import android.os.Process;
import androidx.media3.session.legacy.MediaSessionCompat$Token;
import p081d2.AbstractC3726b;
import p600z.C12935e;
import tm.C9809a;

/* JADX INFO: renamed from: g5.j */
/* JADX INFO: loaded from: classes.dex */
public final class C5063j {

    /* JADX INFO: renamed from: a */
    public final Context f23792a;

    /* JADX INFO: renamed from: b */
    public final MediaBrowser f23793b;

    /* JADX INFO: renamed from: c */
    public final Bundle f23794c;

    /* JADX INFO: renamed from: d */
    public final HandlerC5060g f23795d = new HandlerC5060g(this);

    /* JADX INFO: renamed from: e */
    public final C12935e f23796e = new C12935e(0);

    /* JADX INFO: renamed from: f */
    public C9809a f23797f;

    /* JADX INFO: renamed from: g */
    public Messenger f23798g;

    /* JADX INFO: renamed from: h */
    public MediaSessionCompat$Token f23799h;

    public C5063j(Context context, ComponentName componentName, AbstractC3726b abstractC3726b, Bundle bundle) {
        this.f23792a = context;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        this.f23794c = bundle2;
        bundle2.putInt("extra_client_version", 1);
        bundle2.putInt("extra_calling_pid", Process.myPid());
        abstractC3726b.f19915c = this;
        C5061h c5061h = (C5061h) abstractC3726b.f19914b;
        c5061h.getClass();
        this.f23793b = new MediaBrowser(context, componentName, c5061h, bundle2);
    }
}
