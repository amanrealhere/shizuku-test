package p213i7;

import a10.C0009b;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import com.airbnb.lottie.LottieAnimationView;
import java.util.concurrent.Callable;
import p187h7.C5335d;
import p498v7.AbstractC10709n;

/* JADX INFO: renamed from: i7.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CallableC5651e implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25751a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f25752b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f25753c;

    public /* synthetic */ CallableC5651e(int i11, int i12, Object obj) {
        this.f25751a = i12;
        this.f25753c = obj;
        this.f25752b = i11;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f25751a) {
            case 0:
                WorkDatabase workDatabase = (WorkDatabase) ((C0009b) this.f25753c).f33b;
                Long lM12815a = workDatabase.mo2138c().m12815a("next_job_scheduler_id");
                int i11 = 0;
                int iLongValue = lM12815a != null ? (int) lM12815a.longValue() : 0;
                workDatabase.mo2138c().m12816b(new C5335d("next_job_scheduler_id", Long.valueOf(iLongValue == Integer.MAX_VALUE ? 0 : iLongValue + 1)));
                if (iLongValue < 0 || iLongValue > this.f25752b) {
                    workDatabase.mo2138c().m12816b(new C5335d("next_job_scheduler_id", Long.valueOf(1)));
                } else {
                    i11 = iLongValue;
                }
                return Integer.valueOf(i11);
            default:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f25753c;
                boolean z9 = lottieAnimationView.f6756M;
                int i12 = this.f25752b;
                if (!z9) {
                    return AbstractC10709n.m20034e(lottieAnimationView.getContext(), i12, null);
                }
                Context context = lottieAnimationView.getContext();
                return AbstractC10709n.m20034e(context, i12, AbstractC10709n.m20039j(context, i12));
        }
    }
}
