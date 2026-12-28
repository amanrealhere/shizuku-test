package com.samsung.android.app.smartcapture.screenrecorder.profile.permission;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.pkg.PermissionAlertDialog;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderService;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public class CameraPermissionRequestActivity extends Activity {

    /* JADX INFO: renamed from: a */
    public String[] f14099a;

    /* JADX INFO: renamed from: b */
    public boolean f14100b = false;

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add("android.permission.CAMERA");
        this.f14099a = (String[]) arrayList.toArray(new String[arrayList.size()]);
        this.f14100b = shouldShowRequestPermissionRationale("android.permission.CAMERA");
        requestPermissions(this.f14099a, 100);
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
        boolean z9;
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "onRequestPermissionsResult requestCode : ", " /  grantResults.length : ");
        sbM19444j.append(iArr.length);
        Log.m7175a("CameraPermissionRequestActivity", sbM19444j.toString());
        if (i11 == 100 && iArr.length == this.f14099a.length) {
            int length = iArr.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    z9 = true;
                    break;
                } else {
                    if (iArr[i12] != 0) {
                        z9 = false;
                        break;
                    }
                    i12++;
                }
            }
            boolean zM6333p0 = DeviceUtils.m6333p0(getApplicationContext(), ScreenRecorderService.class.getName());
            Log.m7178d("CameraPermissionRequestActivity", "onRequestPermissionsResult, ServiceRunning is " + zM6333p0);
            if (z9 && zM6333p0) {
                Intent intent = new Intent(getApplicationContext(), (Class<?>) ScreenRecorderService.class);
                intent.setAction("com.samsung.android.app.screenrecorder.ACTION_PIP");
                startService(intent);
                finish();
            } else if (this.f14100b) {
                finish();
            } else {
                ArrayList<String> arrayList = new ArrayList();
                arrayList.add("android.permission.CAMERA");
                Log.m7175a("CameraPermissionRequestActivity", "onRequestPermissionsResult showPermissionPopup for CAMERA");
                ScrollView scrollView = (ScrollView) View.inflate(this, R.layout.permission_popup, null);
                ((TextView) scrollView.findViewById(R.id.description)).setText(Html.fromHtml(getString(R.string.permission_popup_body, "<B>" + getString(R.string.floating_menu_pip) + "</B>"), 0));
                LinearLayout contentView = (LinearLayout) scrollView.findViewById(R.id.contents);
                PermissionAlertDialog.Builder builder = new PermissionAlertDialog.Builder(this);
                for (String permission : arrayList) {
                    AbstractC6405j.m14278f(permission, "permission");
                    builder.f13316b.add(permission);
                }
                builder.f13319e = scrollView;
                AbstractC6405j.m14278f(contentView, "contentView");
                builder.f13320f = contentView;
                builder.f13317c = R.style.DialogAlertTheme;
                String title = getString(R.string.permission_popup_title);
                AbstractC6405j.m14278f(title, "title");
                builder.f13318d = title;
                builder.f13321g = new PermissionAlertDialog.ButtonListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.profile.permission.CameraPermissionRequestActivity.1
                    @Override // com.samsung.android.app.smartcapture.baseutil.pkg.PermissionAlertDialog.ButtonListener
                    /* JADX INFO: renamed from: a */
                    public final void mo6559a() {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.addCategory("android.intent.category.DEFAULT");
                        StringBuilder sb2 = new StringBuilder("package:");
                        CameraPermissionRequestActivity cameraPermissionRequestActivity = CameraPermissionRequestActivity.this;
                        sb2.append(cameraPermissionRequestActivity.getApplicationContext().getPackageName());
                        intent2.setData(Uri.parse(sb2.toString()));
                        intent2.setFlags(343932928);
                        intent2.putExtra("hideInfoButton", true);
                        cameraPermissionRequestActivity.startActivity(intent2);
                        cameraPermissionRequestActivity.finish();
                    }

                    @Override // com.samsung.android.app.smartcapture.baseutil.pkg.PermissionAlertDialog.ButtonListener
                    /* JADX INFO: renamed from: b */
                    public final void mo6560b() {
                        CameraPermissionRequestActivity.this.finish();
                    }
                };
                builder.m6558b().f13314a.show();
            }
        }
        super.onRequestPermissionsResult(i11, strArr, iArr);
    }
}
