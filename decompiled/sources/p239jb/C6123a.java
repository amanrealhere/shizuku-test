package p239jb;

import android.os.Handler;
import android.os.Message;
import i00.C5590e;

/* JADX INFO: renamed from: jb.a */
/* JADX INFO: loaded from: classes.dex */
public final class C6123a implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5590e f27238a;

    public C6123a(C5590e c5590e) {
        this.f27238a = c5590e;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        C5590e c5590e = this.f27238a;
        if (message.obj != null) {
            throw new ClassCastException();
        }
        synchronized (c5590e.f25542a) {
            throw null;
        }
    }
}
