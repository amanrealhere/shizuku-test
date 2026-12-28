package androidx.room;

import android.os.IInterface;
import android.os.RemoteCallbackList;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: androidx.room.u */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteCallbackListC0678u extends RemoteCallbackList {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MultiInstanceInvalidationService f3297a;

    public RemoteCallbackListC0678u(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f3297a = multiInstanceInvalidationService;
    }

    @Override // android.os.RemoteCallbackList
    public final void onCallbackDied(IInterface iInterface, Object cookie) {
        InterfaceC0647i callback = (InterfaceC0647i) iInterface;
        AbstractC6405j.m14278f(callback, "callback");
        AbstractC6405j.m14278f(cookie, "cookie");
        this.f3297a.f3112b.remove((Integer) cookie);
    }
}
