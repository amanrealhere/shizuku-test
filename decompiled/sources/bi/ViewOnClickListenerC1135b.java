package bi;

import android.provider.Settings;
import android.view.View;
import com.samsung.android.app.smartcapture.aiassist.setting.FirstTimeUseAiSelectByPalmSwipeActivity;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Result;
import kotlin.Unit;
import p004a3.AbstractC0073a;
import p522w9.AbstractC11267qe;

/* JADX INFO: renamed from: bi.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC1135b implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5004a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FirstTimeUseAiSelectByPalmSwipeActivity f5005b;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object objM20541a;
        int i11 = this.f5004a;
        FirstTimeUseAiSelectByPalmSwipeActivity firstTimeUseAiSelectByPalmSwipeActivity = this.f5005b;
        switch (i11) {
            case 0:
                LoggerBase loggerBase = FirstTimeUseAiSelectByPalmSwipeActivity.f12235w2;
                firstTimeUseAiSelectByPalmSwipeActivity.finish();
                return;
            default:
                LoggerBase loggerBase2 = FirstTimeUseAiSelectByPalmSwipeActivity.f12235w2;
                try {
                    if (!Settings.System.putInt(firstTimeUseAiSelectByPalmSwipeActivity.getContentResolver(), "palm_swipe_action_type", 1)) {
                        throw new IllegalStateException("Check failed.");
                    }
                    objM20541a = Unit.f28134a;
                    Throwable thM14262a = Result.m14262a(objM20541a);
                    if (thM14262a != null) {
                        FirstTimeUseAiSelectByPalmSwipeActivity.f12235w2.mo6510b(AbstractC0073a.m163o("Failed to set palm_swipe_action_type: ", thM14262a), new Object[0]);
                    }
                    firstTimeUseAiSelectByPalmSwipeActivity.finish();
                    return;
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                }
                break;
        }
    }
}
