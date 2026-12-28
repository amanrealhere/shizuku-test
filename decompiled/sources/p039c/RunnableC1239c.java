package p039c;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: c.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1239c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5174a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractActivityC1250l f5175b;

    public /* synthetic */ RunnableC1239c(AbstractActivityC1250l abstractActivityC1250l, int i11) {
        this.f5174a = i11;
        this.f5175b = abstractActivityC1250l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f5174a;
        AbstractActivityC1250l abstractActivityC1250l = this.f5175b;
        switch (i11) {
            case 0:
                abstractActivityC1250l.invalidateOptionsMenu();
                return;
            default:
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e2) {
                    if (!AbstractC6405j.m14274b(e2.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e2;
                    }
                    return;
                } catch (NullPointerException e11) {
                    if (!AbstractC6405j.m14274b(e11.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e11;
                    }
                    return;
                }
        }
    }
}
