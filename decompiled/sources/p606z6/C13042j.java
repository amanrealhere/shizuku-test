package p606z6;

import android.content.Context;
import androidx.work.WorkerParameters;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: z6.j */
/* JADX INFO: loaded from: classes.dex */
public final class C13042j {

    /* JADX INFO: renamed from: a */
    public static final C13042j f48188a = new C13042j();

    /* JADX INFO: renamed from: b */
    public static final C13042j f48189b = new C13042j();

    /* JADX INFO: renamed from: a */
    public AbstractC13065x m22537a(Context appContext, WorkerParameters workerParameters, String workerClassName) {
        AbstractC6405j.m14278f(appContext, "appContext");
        AbstractC6405j.m14278f(workerClassName, "workerClassName");
        AbstractC6405j.m14278f(workerParameters, "workerParameters");
        try {
            Class<? extends U> clsAsSubclass = Class.forName(workerClassName).asSubclass(AbstractC13065x.class);
            AbstractC6405j.m14275c(clsAsSubclass);
            try {
                Object objNewInstance = clsAsSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(appContext, workerParameters);
                AbstractC6405j.m14275c(objNewInstance);
                AbstractC13065x abstractC13065x = (AbstractC13065x) objNewInstance;
                if (!abstractC13065x.f48229d) {
                    return abstractC13065x;
                }
                throw new IllegalStateException("WorkerFactory (" + getClass().getName() + ") returned an instance of a ListenableWorker (" + workerClassName + ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.");
            } catch (Throwable th2) {
                C13066y.m22547e().m22552d(AbstractC13059r0.f48223a, "Could not instantiate ".concat(workerClassName), th2);
                throw th2;
            }
        } catch (Throwable th3) {
            C13066y.m22547e().m22552d(AbstractC13059r0.f48223a, "Invalid class: ".concat(workerClassName), th3);
            throw th3;
        }
    }
}
