package p308mf;

import android.content.DialogInterface;
import com.samsung.android.aidrawing.base.p054sa.AiDrawingSamsungAnalyticsUtils;
import com.samsung.android.aidrawing.base.p054sa.Event;
import com.samsung.android.aidrawing.base.p054sa.SaEvent;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.widget.AiDrawingDialog;

/* JADX INFO: renamed from: mf.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC7266c implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30753a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AiDrawingDialog f30754b;

    public /* synthetic */ DialogInterfaceOnClickListenerC7266c(AiDrawingDialog aiDrawingDialog, int i11) {
        this.f30753a = i11;
        this.f30754b = aiDrawingDialog;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i11) {
        int i12 = this.f30753a;
        AiDrawingDialog aiDrawingDialog = this.f30754b;
        switch (i12) {
            case 0:
                aiDrawingDialog.f9877d = null;
                break;
            case 1:
                AiDrawingDialog.Companion companion = AiDrawingDialog.f9872h;
                AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                Event.f8423a.getClass();
                SaEvent saEvent = Event.f8404B;
                AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent.f8449a, saEvent.f8450b));
                aiDrawingDialog.f9875b = null;
                break;
            case 2:
                AiDrawingDialog.Companion companion2 = AiDrawingDialog.f9872h;
                AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                Event.f8423a.getClass();
                SaEvent saEvent2 = Event.f8406D;
                AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent2.f8449a, saEvent2.f8450b));
                aiDrawingDialog.f9877d = null;
                break;
            case 3:
                AiDrawingDialog.Companion companion3 = AiDrawingDialog.f9872h;
                FlowFactory.f8474a.getClass();
                FlowFactory.f8476c.f8552d.m4809a(FlowEvent.ChangeToEditMode.f8479a, "");
                AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                Event.f8423a.getClass();
                SaEvent saEvent3 = Event.f8409G;
                AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent3.f8449a, saEvent3.f8450b));
                aiDrawingDialog.f9876c = null;
                break;
            default:
                AiDrawingDialog.Companion companion4 = AiDrawingDialog.f9872h;
                AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                Event.f8423a.getClass();
                SaEvent saEvent4 = Event.f8408F;
                AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent4.f8449a, saEvent4.f8450b));
                aiDrawingDialog.f9876c = null;
                break;
        }
    }
}
