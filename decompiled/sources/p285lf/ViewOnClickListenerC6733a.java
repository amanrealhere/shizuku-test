package p285lf;

import android.content.Intent;
import android.view.View;
import android.widget.PopupWindow;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.base.p054sa.AiDrawingSamsungAnalyticsUtils;
import com.samsung.android.aidrawing.base.p054sa.Event;
import com.samsung.android.aidrawing.base.p054sa.SaEvent;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsActivity;
import com.samsung.android.aidrawing.view.toolbar.ToolbarViewModel;

/* JADX INFO: renamed from: lf.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC6733a implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29329a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ToolbarViewModel f29330b;

    public /* synthetic */ ViewOnClickListenerC6733a(ToolbarViewModel toolbarViewModel, int i11) {
        this.f29329a = i11;
        this.f29330b = toolbarViewModel;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i11 = this.f29329a;
        ToolbarViewModel toolbarViewModel = this.f29330b;
        switch (i11) {
            case 0:
                int i12 = ToolbarViewModel.f9850V1;
                AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                Event.f8423a.getClass();
                SaEvent saEvent = Event.f8435m;
                AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent.f8449a, saEvent.f8450b));
                toolbarViewModel.m5160m();
                FlowFactory.f8474a.getClass();
                FlowFactory.f8476c.f8552d.m4809a(FlowEvent.CopyResult.f8481a, "");
                break;
            case 1:
                int i13 = ToolbarViewModel.f9850V1;
                AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                Event.f8423a.getClass();
                SaEvent saEvent2 = Event.f8436n;
                AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent2.f8449a, saEvent2.f8450b));
                toolbarViewModel.m5160m();
                DrawingActivity drawingActivity = toolbarViewModel.f9858b;
                drawingActivity.startActivity(new Intent(drawingActivity.getApplicationContext(), (Class<?>) AiDrawingSettingsActivity.class));
                break;
            case 2:
                PopupWindow popupWindow = toolbarViewModel.f9853M;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                }
                FlowFactory.f8474a.getClass();
                SharedFlowDelegate sharedFlowDelegate = FlowFactory.f8476c;
                sharedFlowDelegate.f8552d.m4809a(FlowEvent.ClearStrokes.f8480a, "");
                sharedFlowDelegate.f8552d.m4809a(FlowEvent.UpdateToolbarSaveShareButtons.f8546a, "");
                break;
            case 3:
                int i14 = ToolbarViewModel.f9850V1;
                toolbarViewModel.m5158j();
                break;
            case 4:
                int i15 = ToolbarViewModel.f9850V1;
                toolbarViewModel.m5154f();
                break;
            case 5:
                int i16 = ToolbarViewModel.f9850V1;
                toolbarViewModel.m5155g();
                break;
            case 6:
                int i17 = ToolbarViewModel.f9850V1;
                toolbarViewModel.m5160m();
                FlowFactory.f8474a.getClass();
                FlowFactory.f8476c.f8552d.m4809a(FlowEvent.SaveResult.f8509a, "");
                break;
            case 7:
                int i18 = ToolbarViewModel.f9850V1;
                toolbarViewModel.m5160m();
                FlowFactory.f8474a.getClass();
                FlowFactory.f8476c.f8552d.m4809a(FlowEvent.ShareResult.f8522a, "");
                break;
            default:
                int i19 = ToolbarViewModel.f9850V1;
                toolbarViewModel.m5157i();
                break;
        }
    }
}
