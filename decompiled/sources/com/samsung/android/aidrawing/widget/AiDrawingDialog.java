package com.samsung.android.aidrawing.widget;

import af.DialogInterfaceOnClickListenerC0245c;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.base.p054sa.AiDrawingSamsungAnalyticsUtils;
import com.samsung.android.aidrawing.base.p054sa.Event;
import com.samsung.android.aidrawing.base.p054sa.SaEvent;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.widget.AiDrawingDialog;
import com.samsung.android.app.smartcapture.R;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p308mf.DialogInterfaceOnCancelListenerC7265b;
import p308mf.DialogInterfaceOnClickListenerC7266c;
import p436s.C9358a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/widget/AiDrawingDialog;", "", "<init>", "()V", "Companion", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiDrawingDialog {

    /* JADX INFO: renamed from: h */
    public static final Companion f9872h = new Companion(0);

    /* JADX INFO: renamed from: i */
    public static AiDrawingDialog f9873i;

    /* JADX INFO: renamed from: a */
    public final LoggerBase f9874a;

    /* JADX INFO: renamed from: b */
    public AlertDialog f9875b;

    /* JADX INFO: renamed from: c */
    public AlertDialog f9876c;

    /* JADX INFO: renamed from: d */
    public AlertDialog f9877d;

    /* JADX INFO: renamed from: e */
    public AlertDialog f9878e;

    /* JADX INFO: renamed from: f */
    public AlertDialog f9879f;

    /* JADX INFO: renamed from: g */
    public long f9880g;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/aidrawing/widget/AiDrawingDialog$Companion;", "", "<init>", "()V", "Lcom/samsung/android/aidrawing/widget/AiDrawingDialog;", "instance", "Lcom/samsung/android/aidrawing/widget/AiDrawingDialog;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static AiDrawingDialog m5175a() {
            AiDrawingDialog aiDrawingDialog = AiDrawingDialog.f9873i;
            if (aiDrawingDialog != null) {
                return aiDrawingDialog;
            }
            AiDrawingDialog aiDrawingDialog2 = new AiDrawingDialog(0);
            AiDrawingDialog.f9873i = aiDrawingDialog2;
            return aiDrawingDialog2;
        }

        private Companion() {
        }
    }

    public /* synthetic */ AiDrawingDialog(int i11) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public static String m5170a(Context context) {
        AbstractC6405j.m14278f(context, "context");
        C9358a c9358a = new C9358a();
        String string = context.getString(R.string.ai_drawing_back_dialog_title);
        AbstractC6405j.m14277e(string, "getString(...)");
        String strM18524a = c9358a.m18524a(String.format(string, Arrays.copyOf(new Object[]{context.getString(R.string.ai_drawing_app_name_sketch_to_image)}, 1)));
        AbstractC6405j.m14277e(strM18524a, "naturalizeText(...)");
        return strM18524a;
    }

    /* JADX INFO: renamed from: b */
    public static void m5171b(final long j11, final Context context, final AiDrawingDialog aiDrawingDialog) {
        AbstractC6405j.m14278f(context, "context");
        aiDrawingDialog.f9880g = j11;
        AlertDialog alertDialogCreate = new AlertDialog.Builder(context).setTitle(m5170a(context)).setMessage(R.string.ai_drawing_delete_all_dialog_message).setPositiveButton(R.string.ai_drawing_close, new DialogInterface.OnClickListener() { // from class: mf.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                AiDrawingDialog.Companion companion = AiDrawingDialog.f9872h;
                AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                Event.f8423a.getClass();
                SaEvent saEvent = Event.f8405C;
                AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4791a(j11, saEvent.f8449a, saEvent.f8450b));
                Context context2 = context;
                AbstractC6405j.m14276d(context2, "null cannot be cast to non-null type android.app.Activity");
                ((Activity) context2).finish();
                aiDrawingDialog.f9875b = null;
                FlowFactory.f8474a.getClass();
                SharedFlowDelegate sharedFlowDelegate = FlowFactory.f8476c;
                sharedFlowDelegate.f8552d.m4809a(FlowEvent.FinishDrawingPad.f8488a, "");
                sharedFlowDelegate.f8552d.m4809a(FlowEvent.KillProcess.f8498a, "");
            }
        }).setNegativeButton(R.string.ai_drawing_cancel, new DialogInterfaceOnClickListenerC7266c(aiDrawingDialog, 1)).setOnCancelListener(new DialogInterfaceOnCancelListenerC7265b(aiDrawingDialog, 2)).create();
        AbstractC6405j.m14277e(alertDialogCreate, "create(...)");
        aiDrawingDialog.f9875b = alertDialogCreate;
        alertDialogCreate.show();
    }

    /* JADX INFO: renamed from: c */
    public final void m5172c(DrawingActivity drawingActivity) {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(drawingActivity).setTitle(R.string.ai_drawing_change_to_edit_mode_dialog_title).setMessage(R.string.ai_drawing_change_to_edit_mode_dialog_message).setPositiveButton(R.string.ai_drawing_edit, new DialogInterfaceOnClickListenerC7266c(this, 3)).setNegativeButton(R.string.ai_drawing_cancel, new DialogInterfaceOnClickListenerC7266c(this, 4)).setOnCancelListener(new DialogInterfaceOnCancelListenerC7265b(this, 0)).create();
        AbstractC6405j.m14277e(alertDialogCreate, "create(...)");
        this.f9876c = alertDialogCreate;
        alertDialogCreate.show();
    }

    /* JADX INFO: renamed from: d */
    public final void m5173d(DrawingActivity drawingActivity) {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(drawingActivity).setTitle(R.string.ai_drawing_on_device_off_dialog_title).setMessage(R.string.ai_drawing_on_device_off_dialog_message).setPositiveButton(R.string.ai_drawing_menu_settings, new DialogInterfaceOnClickListenerC0245c(2, drawingActivity, this)).setNegativeButton(R.string.ai_drawing_cancel, new DialogInterfaceOnClickListenerC7266c(this, 0)).setOnCancelListener(new DialogInterfaceOnCancelListenerC7265b(this, 1)).create();
        AbstractC6405j.m14277e(alertDialogCreate, "create(...)");
        this.f9878e = alertDialogCreate;
        alertDialogCreate.show();
    }

    /* JADX INFO: renamed from: e */
    public final void m5174e(DrawingActivity context, Function0 function0) {
        AbstractC6405j.m14278f(context, "context");
        AlertDialog alertDialogCreate = new AlertDialog.Builder(context).setTitle(R.string.ai_drawing_start_drawing_again_dialog_title).setMessage(R.string.ai_drawing_delete_all_dialog_message).setPositiveButton(R.string.ok, new DialogInterfaceOnClickListenerC0245c(function0, this)).setNegativeButton(R.string.ai_drawing_cancel, new DialogInterfaceOnClickListenerC7266c(this, 2)).setOnCancelListener(new DialogInterfaceOnCancelListenerC7265b(this, 4)).create();
        AbstractC6405j.m14277e(alertDialogCreate, "create(...)");
        this.f9877d = alertDialogCreate;
        alertDialogCreate.show();
    }

    private AiDrawingDialog() {
        Logger.f8663a.getClass();
        this.f9874a = Logger.Companion.m4849a("AiDrawingDialog");
    }
}
