package p084d5;

import android.os.Handler;
import android.os.Message;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import p004a3.C0080h;
import p139f5.C4579f0;
import p139f5.C4614x;

/* JADX INFO: renamed from: d5.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3928b implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20517a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20518b;

    public /* synthetic */ C3928b(int i11, Object obj) {
        this.f20517a = i11;
        this.f20518b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i11 = this.f20517a;
        Object obj = this.f20518b;
        switch (i11) {
            case 0:
                Iterator it = ((CopyOnWriteArraySet) ((C3929c) obj).f20521c).iterator();
                if (it.hasNext()) {
                    throw AbstractC2834b.m8490g(it);
                }
                return true;
            case 1:
                C0080h c0080h = (C0080h) obj;
                c0080h.getClass();
                if (message.what == 1) {
                    c0080h.m289z();
                }
                return true;
            default:
                C4579f0 c4579f0 = (C4579f0) obj;
                c4579f0.getClass();
                if (message.what == 1) {
                    C4614x c4614x = c4579f0.f22556e;
                    c4614x.m12074i(false, c4614x.f22761l);
                }
                return true;
        }
    }
}
