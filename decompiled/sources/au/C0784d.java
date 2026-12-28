package au;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.concurrent.atomic.AtomicReference;
import p562xt.InterfaceC12092a;

/* JADX INFO: renamed from: au.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C0784d extends AtomicReference implements InterfaceC12092a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3774a = 0;

    public /* synthetic */ C0784d() {
    }

    /* JADX INFO: renamed from: a */
    public boolean m2315a() {
        return get() == null;
    }

    @Override // p562xt.InterfaceC12092a
    public final void dispose() {
        Object andSet;
        switch (this.f3774a) {
            case 0:
                EnumC0781a.m2309a(this);
                break;
            default:
                if (get() != null && (andSet = getAndSet(null)) != null) {
                    ((Runnable) andSet).run();
                    break;
                }
                break;
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        switch (this.f3774a) {
            case 1:
                return "RunnableDisposable(disposed=" + m2315a() + ArcCommonLog.TAG_COMMA + get() + ")";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C0784d(Object obj) {
        super(obj);
    }
}
