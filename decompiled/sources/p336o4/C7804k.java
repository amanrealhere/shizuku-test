package p336o4;

import android.content.Context;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p008a7.RunnableC0127e;
import p545x9.AbstractC11797m;

/* JADX INFO: renamed from: o4.k */
/* JADX INFO: loaded from: classes.dex */
public final class C7804k implements InterfaceC7800g {

    /* JADX INFO: renamed from: a */
    public final Context f32606a;

    public C7804k(Context context, int i11) {
        switch (i11) {
            case 1:
                this.f32606a = context;
                break;
            default:
                this.f32606a = context.getApplicationContext();
                break;
        }
    }

    @Override // p336o4.InterfaceC7800g
    /* JADX INFO: renamed from: a */
    public void mo16532a(AbstractC11797m abstractC11797m) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC7794a("EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new RunnableC0127e(this, abstractC11797m, threadPoolExecutor, 12));
    }
}
