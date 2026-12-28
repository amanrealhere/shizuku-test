package p228j;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.samsung.android.ocr.AbstractC2834b;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import pl.droidsonroids.gif.C8236c;

/* JADX INFO: renamed from: j.g */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC5938g extends Handler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26672a = 0;

    /* JADX INFO: renamed from: b */
    public WeakReference f26673b;

    public /* synthetic */ HandlerC5938g() {
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        switch (this.f26672a) {
            case 0:
                int i11 = message.what;
                if (i11 == -3 || i11 == -2 || i11 == -1) {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.f26673b.get(), message.what);
                    return;
                } else {
                    if (i11 != 1) {
                        return;
                    }
                    ((DialogInterface) message.obj).dismiss();
                    return;
                }
            default:
                C8236c c8236c = (C8236c) this.f26673b.get();
                if (c8236c == null) {
                    return;
                }
                if (message.what == -1) {
                    c8236c.invalidateSelf();
                    return;
                }
                Iterator it = c8236c.f34754H.iterator();
                if (it.hasNext()) {
                    throw AbstractC2834b.m8490g(it);
                }
                return;
        }
    }

    public HandlerC5938g(C8236c c8236c) {
        super(Looper.getMainLooper());
        this.f26673b = new WeakReference(c8236c);
    }
}
