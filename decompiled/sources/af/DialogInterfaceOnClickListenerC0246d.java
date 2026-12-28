package af;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.samsung.android.aidrawing.settings.AiDrawingFtuDialog;
import com.samsung.android.app.sdk.deepsky.objectcapture.controller.DesignStudioLauncher;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.command.DrawingAssistCapsuleCommand;
import com.samsung.android.app.smartcapture.aiassist.setting.AiSelectSALoginActivity;
import com.samsung.android.app.smartcapture.baseutil.notification.RunnableC2349b;
import com.samsung.android.app.smartcapture.baseutil.notification.ScreenshotDeleteActivity;
import com.samsung.android.app.smartcapture.baseutil.pkg.PermissionAlertDialog;
import com.samsung.android.app.smartcapture.screenshot.ScreenshotUiService;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: af.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC0246d implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f736a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f737b;

    public /* synthetic */ DialogInterfaceOnClickListenerC0246d(int i11, Object obj) {
        this.f736a = i11;
        this.f737b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i11) {
        int i12 = this.f736a;
        Object obj = this.f737b;
        switch (i12) {
            case 0:
                ((AiDrawingFtuDialog) obj).m5027b();
                break;
            case 1:
                dialogInterface.dismiss();
                Context contextM5750c = ((DrawingAssistCapsuleCommand) obj).m5750c();
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.parse("package:com.samsung.android.app.sketchbook"));
                intent.addFlags(268435456);
                contextM5750c.startActivity(intent);
                break;
            case 2:
                AiSelectSALoginActivity aiSelectSALoginActivity = (AiSelectSALoginActivity) obj;
                aiSelectSALoginActivity.f12212s2.mo6510b("Cannot use Ai Select.", new Object[0]);
                aiSelectSALoginActivity.finish();
                break;
            case 3:
                DesignStudioLauncher.showEnableAppDialog$lambda$1((Context) obj, dialogInterface, i11);
                break;
            case 4:
                SmartClipMainService.m7611d((SmartClipMainService) obj);
                break;
            case 5:
                ScreenshotUiService screenshotUiService = (ScreenshotUiService) obj;
                ScreenshotUiService screenshotUiService2 = ScreenshotUiService.f14762X;
                StringBuilder sb2 = new StringBuilder("package:");
                Context context = screenshotUiService.f14767b;
                if (context == null) {
                    context = screenshotUiService;
                }
                sb2.append(context.getPackageName());
                Intent intent2 = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION", Uri.parse(sb2.toString()));
                intent2.setFlags(268468224);
                Context context2 = screenshotUiService.f14767b;
                if (context2 == null) {
                    context2 = screenshotUiService;
                }
                context2.startActivity(intent2);
                screenshotUiService.m7328c();
                break;
            case 6:
                int i13 = ScreenshotDeleteActivity.f13296H;
                Executors.newSingleThreadExecutor().submit(new RunnableC2349b(1, (ScreenshotDeleteActivity) obj, dialogInterface));
                break;
            case 7:
                ((PermissionAlertDialog.ButtonListener) obj).mo6560b();
                break;
            default:
                PermissionAlertDialog.ButtonListener buttonListener = ((PermissionAlertDialog.Builder) obj).f13321g;
                if (buttonListener != null) {
                    buttonListener.mo6559a();
                }
                break;
        }
    }

    public /* synthetic */ DialogInterfaceOnClickListenerC0246d(PermissionAlertDialog.ButtonListener buttonListener, PermissionAlertDialog.Builder builder) {
        this.f736a = 7;
        this.f737b = buttonListener;
    }
}
