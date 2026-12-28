package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.DragEvent;
import android.view.View;
import android.widget.Toast;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper.DragAndDropHelper;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinWindowTouchHandler;
import com.samsung.android.app.smartcapture.pinscreen.model.FloatingWindowData;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLoggerImpl;
import com.samsung.android.app.smartcapture.pinscreen.util.ToastHelper;
import com.samsung.android.app.smartcapture.pinscreen.util.ToastReason;
import com.samsung.android.app.smartcapture.screenshot.DragCancelForMainUiService;
import com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity;
import com.samsung.android.app.smartcapture.toolbar.view.objectdetection.ObjectCaptureHandler;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.objectcapture.ui.f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnDragListenerC2158f implements View.OnDragListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9916a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9917b;

    public /* synthetic */ ViewOnDragListenerC2158f(int i11, Object obj) {
        this.f9916a = i11;
        this.f9917b = obj;
    }

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        int i11 = this.f9916a;
        Object obj = this.f9917b;
        switch (i11) {
            case 0:
                return ObjectCaptureView.setDragListener$lambda$1((ObjectCaptureView) obj, view, dragEvent);
            case 1:
                Context context = (Context) obj;
                if (dragEvent.getAction() == 4 && !dragEvent.getResult()) {
                    String string = context.getResources().getString(R.string.drop_not_possible);
                    AbstractC6405j.m14277e(string, "getString(...)");
                    Toast.makeText(context, string, 0).show();
                }
                return true;
            case 2:
                PinWindowTouchHandler pinWindowTouchHandler = (PinWindowTouchHandler) obj;
                int i12 = PinWindowTouchHandler.f13634l;
                AbstractC6405j.m14275c(dragEvent);
                int action = dragEvent.getAction();
                PinLoggerImpl pinLoggerImpl = pinWindowTouchHandler.f13641g;
                FloatingWindowData floatingWindowData = pinWindowTouchHandler.f13638d;
                pinLoggerImpl.m6514d(AbstractC8471a.m17545f(action, "onDrag, action : "), new Object[0]);
                switch (action) {
                    case 1:
                        floatingWindowData.f13766r = false;
                        pinLoggerImpl.m6514d("drag start, dragEvent.getClipDescription: " + dragEvent.getClipDescription(), new Object[0]);
                        return dragEvent.getClipDescription().hasMimeType("image/jpeg");
                    case 2:
                    case 3:
                    case 5:
                    case 6:
                        break;
                    case 4:
                        pinLoggerImpl.m6514d(AbstractC0073a.m164p("drag end, dragEvent.getResult: ", dragEvent.getResult()), new Object[0]);
                        if (!dragEvent.getResult() && !floatingWindowData.f13766r) {
                            ToastHelper toastHelper = ToastHelper.f13831a;
                            Context context2 = pinWindowTouchHandler.f13635a;
                            ToastReason toastReason = ToastReason.DROP_NOT_POSSIBLE;
                            toastHelper.getClass();
                            ToastHelper.m7000a(context2, toastReason);
                        }
                        pinWindowTouchHandler.f13637c.f13545g.setOnDragListener(null);
                        break;
                    default:
                        return false;
                }
                return true;
            case 3:
                return DragAndDropHelper.startDragAndDrop$lambda$0((DragAndDropHelper) obj, view, dragEvent);
            case 4:
                PreviewActivity previewActivity = (PreviewActivity) obj;
                PreviewActivity previewActivity2 = PreviewActivity.f15897b3;
                previewActivity.getClass();
                switch (dragEvent.getAction()) {
                    case 1:
                        Log.m6504d("PreviewActivity", "drag start, dragEvent.getClipDescription() : " + dragEvent.getClipDescription());
                        return dragEvent.getClipDescription().hasMimeType("image/jpeg");
                    case 2:
                    case 3:
                    case 5:
                    case 6:
                        break;
                    case 4:
                        Log.m6504d("PreviewActivity", "drag end, dragEvent.getResult() : " + dragEvent.getResult());
                        if (!dragEvent.getResult()) {
                            Toast.makeText(new ContextThemeWrapper(previewActivity.f15934a, android.R.style.Theme.DeviceDefault.Light), previewActivity.f15934a.getResources().getString(R.string.drop_not_possible), 0).show();
                        }
                        view.setOnDragListener(null);
                        break;
                    default:
                        return false;
                }
                return true;
            case 5:
                ObjectCaptureHandler objectCaptureHandler = (ObjectCaptureHandler) obj;
                switch (dragEvent.getAction()) {
                    case 1:
                        android.util.Log.i("ObjectCaptureHandler", "drag start, dragEvent.getClipDescription() : " + dragEvent.getClipDescription());
                        return dragEvent.getClipDescription().hasMimeType("image/jpeg");
                    case 2:
                    case 3:
                    case 5:
                    case 6:
                        break;
                    case 4:
                        android.util.Log.i("ObjectCaptureHandler", "drag end, dragEvent.getResult() : " + dragEvent.getResult());
                        if (!dragEvent.getResult()) {
                            Toast.makeText(new ContextThemeWrapper(objectCaptureHandler.f17745h, android.R.style.Theme.DeviceDefault.Light), objectCaptureHandler.f17745h.getResources().getString(R.string.drop_not_possible), 0).show();
                        }
                        view.setOnDragListener(null);
                        break;
                    default:
                        return false;
                }
                return true;
            default:
                return DragCancelForMainUiService.m7277b((DragCancelForMainUiService) obj, dragEvent);
        }
    }
}
