package p309mj;

import android.R;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.view.ContextThemeWrapper;
import android.widget.Toast;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.pkg.PackageUtils;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureConstants;
import com.samsung.android.app.smartcapture.screenrecorder.notification.NotificationActivity;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import p013ah.DialogInterfaceOnClickListenerC0256a;

/* JADX INFO: renamed from: mj.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC7280a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30803a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ NotificationActivity f30804b;

    public /* synthetic */ RunnableC7280a(NotificationActivity notificationActivity, int i11) {
        this.f30803a = i11;
        this.f30804b = notificationActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        int i11 = this.f30803a;
        int i12 = 2;
        int i13 = 5;
        final int i14 = 0;
        final int i15 = 1;
        final NotificationActivity notificationActivity = this.f30804b;
        switch (i11) {
            case 0:
                int i16 = NotificationActivity.f13993f;
                Toast.makeText(new ContextThemeWrapper(notificationActivity.getBaseContext(), R.style.Theme.DeviceDefault.Light), notificationActivity.getResources().getString(com.samsung.android.app.smartcapture.R.string.notification_cannot_find_video), 0).show();
                return;
            case 1:
                int i17 = NotificationActivity.f13993f;
                try {
                    Cursor cursorQuery = notificationActivity.getApplicationContext().getContentResolver().query(notificationActivity.f13995b, new String[]{"_id"}, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.getCount() < 1) {
                                notificationActivity.m7048b();
                                cursorQuery.close();
                                return;
                            }
                        } catch (Throwable th2) {
                            try {
                                cursorQuery.close();
                                throw th2;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    notificationActivity.f13996c.postDelayed(new RunnableC7280a(notificationActivity, i12), DeviceUtils.m6301Z(notificationActivity) ? 500L : 0L);
                    return;
                } catch (Exception unused) {
                    notificationActivity.m7048b();
                    return;
                }
            case 2:
                String str = notificationActivity.f13994a;
                Handler handler = notificationActivity.f13996c;
                str.getClass();
                int i18 = 3;
                switch (str.hashCode()) {
                    case -1335458389:
                        i12 = !str.equals("delete") ? -1 : 0;
                        break;
                    case 3108362:
                        i12 = !str.equals("edit") ? -1 : 1;
                        break;
                    case 3619493:
                        if (!str.equals("view")) {
                            i12 = -1;
                        }
                        break;
                    case 109400031:
                        i12 = !str.equals("share") ? -1 : 3;
                        break;
                    default:
                        i12 = -1;
                        break;
                }
                switch (i12) {
                    case 0:
                        handler.post(new RunnableC7280a(notificationActivity, i18));
                        return;
                    case 1:
                        notificationActivity.m7047a();
                        List list = SmartCaptureConstants.f13409a;
                        if (!PackageUtils.m6556b(notificationActivity, "com.sec.android.app.vepreload")) {
                            if (!PackageUtils.m6556b(notificationActivity, "com.samsung.app.newtrim")) {
                                Log.m7176b("NotificationActivity", "editVideo: Nothing is installed");
                                handler.post(new RunnableC7280a(notificationActivity, 7));
                                return;
                            }
                            if (!PackageUtils.m6555a(notificationActivity, 0, "com.samsung.app.newtrim")) {
                                handler.post(new RunnableC7280a(notificationActivity, 6));
                                return;
                            }
                            try {
                                Intent flags = new Intent("android.intent.action.MAIN").setComponent(ComponentName.unflattenFromString("com.samsung.app.newtrim/com.samsung.app.newtrim.trimactivity.TrimActivity")).setDataAndType(notificationActivity.f13995b, "video/*").setFlags(3);
                                flags.putExtra("uri", notificationActivity.f13995b);
                                flags.putExtra("CALLER_APP", "easyshare");
                                notificationActivity.startActivity(flags);
                                break;
                            } catch (ActivityNotFoundException e2) {
                                Log.m7176b("NotificationActivity", "vt execute failed, e = " + e2.getMessage());
                            }
                            notificationActivity.finish();
                            return;
                        }
                        if (PackageUtils.m6555a(notificationActivity, 0, "com.sec.android.app.vepreload")) {
                            try {
                                Intent type = new Intent("android.intent.action.MAIN").setClassName("com.sec.android.app.vepreload", "com.sec.android.app.vepreload.activity.SimpleVideoEditActivity").setType("*/*");
                                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(1);
                                arrayList.add(notificationActivity.f13995b);
                                type.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                                notificationActivity.startActivity(type);
                                break;
                            } catch (ActivityNotFoundException e11) {
                                Log.m7176b("NotificationActivity", "ve execute failed, e = " + e11.getMessage());
                            }
                            notificationActivity.finish();
                            return;
                        }
                        try {
                            bundle = notificationActivity.getPackageManager().getApplicationInfo("com.sec.android.app.vepreload", 128).metaData;
                        } catch (Exception e12) {
                            com.samsung.android.app.smartcapture.baseutil.log.Log.m6502b("PackageUtils", e12.toString());
                            bundle = new Bundle();
                        }
                        if (bundle.getBoolean("com.sec.android.app.unblockdisabling", false)) {
                            Log.m7178d("NotificationActivity", "editVideo: disabled && isPossibleToDisable : setting");
                            handler.post(new RunnableC7280a(notificationActivity, i13));
                            return;
                        } else {
                            Log.m7178d("NotificationActivity", "editVideo: disabled && !isPossibleToDisable : samsung app store");
                            handler.post(new RunnableC7280a(notificationActivity, 4));
                            return;
                        }
                    case 2:
                        Log.m7178d("NotificationActivity", "playVideo()");
                        Intent dataAndType = new Intent("android.intent.action.VIEW").setDataAndType(notificationActivity.f13995b, "video/*");
                        dataAndType.setFlags(1);
                        try {
                            notificationActivity.startActivity(dataAndType);
                            notificationActivity.finish();
                            return;
                        } catch (ActivityNotFoundException unused2) {
                            if (PackageUtils.m6556b(notificationActivity, "com.android.vending")) {
                                final Intent intent = new Intent();
                                intent.setClassName("com.android.vending", "com.android.vending.AssetBrowserActivity");
                                handler.post(new Runnable() { // from class: mj.c
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i19 = i14;
                                        Intent intent2 = intent;
                                        NotificationActivity notificationActivity2 = notificationActivity;
                                        switch (i19) {
                                            case 0:
                                                int i21 = NotificationActivity.f13993f;
                                                notificationActivity2.m7051e(com.samsung.android.app.smartcapture.R.string.search_the_play_store, com.samsung.android.app.smartcapture.R.string.search_play_store_dialog_content, intent2);
                                                break;
                                            default:
                                                int i22 = NotificationActivity.f13993f;
                                                notificationActivity2.m7051e(com.samsung.android.app.smartcapture.R.string.search_the_galaxy_store, com.samsung.android.app.smartcapture.R.string.search_galaxy_store_dialog_content, intent2);
                                                break;
                                        }
                                    }
                                });
                                return;
                            } else if (PackageUtils.m6556b(notificationActivity, "com.sec.android.app.samsungapps")) {
                                final Intent intent2 = new Intent();
                                intent2.setClassName("com.sec.android.app.samsungapps", "com.sec.android.app.samsungapps.SamsungAppsMainActivity");
                                handler.post(new Runnable() { // from class: mj.c
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i19 = i15;
                                        Intent intent3 = intent2;
                                        NotificationActivity notificationActivity2 = notificationActivity;
                                        switch (i19) {
                                            case 0:
                                                int i21 = NotificationActivity.f13993f;
                                                notificationActivity2.m7051e(com.samsung.android.app.smartcapture.R.string.search_the_play_store, com.samsung.android.app.smartcapture.R.string.search_play_store_dialog_content, intent3);
                                                break;
                                            default:
                                                int i22 = NotificationActivity.f13993f;
                                                notificationActivity2.m7051e(com.samsung.android.app.smartcapture.R.string.search_the_galaxy_store, com.samsung.android.app.smartcapture.R.string.search_galaxy_store_dialog_content, intent3);
                                                break;
                                        }
                                    }
                                });
                                return;
                            } else {
                                if (DeviceUtils.m6343u0()) {
                                    Toast.makeText(notificationActivity, com.samsung.android.app.smartcapture.R.string.no_app_can_open_toast_tab, 0).show();
                                } else {
                                    Toast.makeText(notificationActivity, com.samsung.android.app.smartcapture.R.string.no_app_can_open_toast_phone, 0).show();
                                }
                                notificationActivity.finish();
                                return;
                            }
                        }
                    case 3:
                        Intent intent3 = new Intent("android.intent.action.SEND");
                        intent3.setType("video/*");
                        intent3.putExtra("android.intent.extra.STREAM", notificationActivity.f13995b);
                        intent3.setFlags(1);
                        Intent intentCreateChooser = Intent.createChooser(intent3, notificationActivity.getText(com.samsung.android.app.smartcapture.R.string.share));
                        intentCreateChooser.putExtra("sem_extra_chooser_enable_large_preview", true);
                        intentCreateChooser.putExtra("sem_extra_chooser_content_size", FileUtils.m6411m(notificationActivity, notificationActivity.f13995b));
                        try {
                            notificationActivity.startActivity(intentCreateChooser);
                            break;
                        } catch (ActivityNotFoundException e13) {
                            Log.m7176b("NotificationActivity", "startChooserActivity, Exception occurred : " + e13);
                        }
                        notificationActivity.finish();
                        return;
                    default:
                        return;
                }
            case 3:
                int i19 = NotificationActivity.f13993f;
                AlertDialog alertDialogCreate = new AlertDialog.Builder(notificationActivity, com.samsung.android.app.smartcapture.R.style.DialogAlertTheme).setTitle((CharSequence) null).setMessage(String.format(Locale.getDefault(), notificationActivity.getResources().getQuantityString(com.samsung.android.app.smartcapture.R.plurals.move_to_trash_file, 1), 1)).setPositiveButton(notificationActivity.getText(com.samsung.android.app.smartcapture.R.string.notification_move_to_trash), new DialogInterfaceOnClickListenerC7283d(notificationActivity, 1)).setNegativeButton(notificationActivity.getText(com.samsung.android.app.smartcapture.R.string.noti_cancel), new DialogInterfaceOnClickListenerC0256a(5)).create();
                alertDialogCreate.setOnDismissListener(new DialogInterfaceOnDismissListenerC7281b(notificationActivity, 0));
                alertDialogCreate.show();
                return;
            case 4:
                int i21 = NotificationActivity.f13993f;
                List list2 = SmartCaptureConstants.f13409a;
                notificationActivity.m7050d(notificationActivity.getString(com.samsung.android.app.smartcapture.R.string.video_editor));
                return;
            case 5:
                int i22 = NotificationActivity.f13993f;
                notificationActivity.getClass();
                List list3 = SmartCaptureConstants.f13409a;
                notificationActivity.m7049c("com.sec.android.app.vepreload", notificationActivity.getString(com.samsung.android.app.smartcapture.R.string.video_editor));
                return;
            case 6:
                int i23 = NotificationActivity.f13993f;
                notificationActivity.m7049c("com.samsung.app.newtrim", notificationActivity.getString(com.samsung.android.app.smartcapture.R.string.video_trimmer));
                return;
            default:
                int i24 = NotificationActivity.f13993f;
                List list4 = SmartCaptureConstants.f13409a;
                notificationActivity.m7050d(notificationActivity.getString(com.samsung.android.app.smartcapture.R.string.video_editor));
                return;
        }
    }
}
