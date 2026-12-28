package mr;

import android.os.Looper;
import com.samsung.android.ocr.AbstractC2834b;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import java.util.HashSet;
import java.util.Iterator;
import p522w9.AbstractC11394xd;

/* JADX INFO: renamed from: mr.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C7303h implements ActivityRetainedLifecycle, ViewModelLifecycle {

    /* JADX INFO: renamed from: a */
    public final HashSet f30868a = new HashSet();

    /* JADX INFO: renamed from: a */
    public final void m15619a() {
        if (AbstractC11394xd.f44290a == null) {
            AbstractC11394xd.f44290a = Looper.getMainLooper().getThread();
        }
        if (Thread.currentThread() != AbstractC11394xd.f44290a) {
            throw new IllegalStateException("Must be called on the Main thread.");
        }
        Iterator it = this.f30868a.iterator();
        if (it.hasNext()) {
            throw AbstractC2834b.m8490g(it);
        }
    }
}
