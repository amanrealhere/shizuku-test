package androidx.work.multiprocess;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.ListenableFuture;
import p112e5.C4193a;
import p236j7.C6115i;
import p578y9.AbstractC12723xe;
import p606z6.AbstractC13065x;
import p606z6.C13066y;

/* JADX INFO: loaded from: classes.dex */
public abstract class RemoteListenableWorker extends AbstractC13065x {

    /* JADX INFO: renamed from: e */
    public static final String f3476e = C13066y.m22548g("RemoteListenableWorker");

    public RemoteListenableWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // p606z6.AbstractC13065x
    /* JADX INFO: renamed from: c */
    public final ListenableFuture mo2134c() {
        return AbstractC12723xe.m22240a(new C4193a(27));
    }

    /* JADX INFO: renamed from: e */
    public abstract C6115i mo2148e();
}
