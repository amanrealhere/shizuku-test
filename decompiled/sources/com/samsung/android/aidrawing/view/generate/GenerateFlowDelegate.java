package com.samsung.android.aidrawing.view.generate;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.widget.Toast;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.base.p054sa.AiDrawingSamsungAnalyticsUtils;
import com.samsung.android.aidrawing.base.p054sa.Event;
import com.samsung.android.aidrawing.base.p054sa.SaEvent;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.utils.ConnectionUtils;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/generate/GenerateFlowDelegate;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class GenerateFlowDelegate {

    /* JADX INFO: renamed from: a */
    public final Context f9736a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f9737b;

    public GenerateFlowDelegate(DrawingActivity context) {
        AbstractC6405j.m14278f(context, "context");
        this.f9736a = context;
        Logger.f8663a.getClass();
        this.f9737b = Logger.Companion.m4849a("GenerateFlowDelegate");
    }

    /* JADX INFO: renamed from: a */
    public final void m5088a() {
        this.f9737b.m4853d("emitGenerateFlows()", new Object[0]);
        ConnectionUtils.f8707a.getClass();
        Context context = this.f9736a;
        AbstractC6405j.m14278f(context, "context");
        LoggerBase loggerBase = ConnectionUtils.f8708b;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null && networkCapabilities.hasCapability(12)) {
                FlowFactory.f8474a.getClass();
                SharedFlowDelegate sharedFlowDelegate = FlowFactory.f8476c;
                SharedFlowDelegate.Emitter emitter = sharedFlowDelegate.f8552d;
                SharedFlowDelegate.Emitter emitter2 = sharedFlowDelegate.f8552d;
                emitter.m4809a(FlowEvent.MakeDrawingActivityLayoutParams.f8500a, "");
                emitter2.m4809a(FlowEvent.SaveOriginRevealImage.f8508a, "");
                emitter2.m4809a(FlowEvent.EndStroke.f8485a, "");
                emitter2.m4809a(FlowEvent.RecognizeStrokes.f8502a, "");
                emitter2.m4809a(FlowEvent.SaveUndoRedoHistory.f8511a, "");
                emitter2.m4809a(FlowEvent.Execute.f8486a, "");
                return;
            }
            loggerBase.m4852c("isNetworkDisconnected net=" + connectivityManager.getActiveNetwork() + ", getNetworkCapabilities.hasCapability() is false or null", new Object[0]);
        } else {
            loggerBase.m4852c("isNetworkDisconnected connectivityManager is null", new Object[0]);
        }
        AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
        Event.f8423a.getClass();
        SaEvent saEvent = Event.f8410H;
        AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent.f8449a, saEvent.f8450b));
        Toast.makeText(context, R.string.ai_drawing_flight_mode_toast, 0).show();
    }
}
