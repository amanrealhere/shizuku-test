package pg;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.view.View;
import android.widget.Toast;
import com.samsung.android.app.settings.AboutSamsungCaptureActivity;
import com.samsung.android.app.settings.OpenSourceLicensesActivity;
import com.samsung.android.app.settings.developermenu.DeveloperMenuActivity;
import com.samsung.android.app.settings.updatechecker.CheckForUpdates;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import p005a4.C0099k;
import p228j.C5936f;

/* JADX INFO: renamed from: pg.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC8224a implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34729a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AboutSamsungCaptureActivity f34730b;

    public /* synthetic */ ViewOnClickListenerC8224a(AboutSamsungCaptureActivity aboutSamsungCaptureActivity, int i11) {
        this.f34729a = i11;
        this.f34730b = aboutSamsungCaptureActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i11 = this.f34729a;
        AboutSamsungCaptureActivity aboutSamsungCaptureActivity = this.f34730b;
        switch (i11) {
            case 0:
                aboutSamsungCaptureActivity.f9947C2++;
                Toast toast = aboutSamsungCaptureActivity.f9948D2;
                if (toast != null) {
                    toast.cancel();
                }
                int i12 = aboutSamsungCaptureActivity.f9947C2;
                if (i12 == 10) {
                    aboutSamsungCaptureActivity.startActivity(new Intent(aboutSamsungCaptureActivity, (Class<?>) DeveloperMenuActivity.class));
                    aboutSamsungCaptureActivity.f9947C2 = 0;
                } else if (i12 >= 5) {
                    Toast toastMakeText = Toast.makeText(aboutSamsungCaptureActivity.f9953y2, (10 - aboutSamsungCaptureActivity.f9947C2) + " times left to open developer menu", 0);
                    aboutSamsungCaptureActivity.f9948D2 = toastMakeText;
                    toastMakeText.show();
                }
                break;
            case 1:
                int i13 = AboutSamsungCaptureActivity.f9944G2;
                if (CheckForUpdates.f10097b == null) {
                    CheckForUpdates.f10097b = new CheckForUpdates();
                }
                CheckForUpdates.f10097b.getClass();
                Intent intent = new Intent();
                intent.setClassName("com.sec.android.app.samsungapps", "com.sec.android.app.samsungapps.Main");
                intent.putExtra("directcall", true);
                intent.putExtra("CallerType", 1);
                PackageInfo packageInfoM6308d = DeviceUtils.m6308d(aboutSamsungCaptureActivity);
                intent.putExtra("GUID", packageInfoM6308d != null ? packageInfoM6308d.packageName : null);
                intent.addFlags(335544352);
                try {
                    aboutSamsungCaptureActivity.startActivity(intent);
                } catch (ActivityNotFoundException e2) {
                    Log.m6502b("CheckForUpdates", " updateSinglePackageVersion : e=" + e2);
                    return;
                }
                break;
            case 2:
                int i14 = AboutSamsungCaptureActivity.f9944G2;
                aboutSamsungCaptureActivity.getClass();
                aboutSamsungCaptureActivity.startActivity(new Intent(aboutSamsungCaptureActivity, (Class<?>) OpenSourceLicensesActivity.class));
                break;
            default:
                int i15 = AboutSamsungCaptureActivity.f9944G2;
                C0099k c0099k = new C0099k(aboutSamsungCaptureActivity);
                C5936f c5936f = (C5936f) c0099k.f268c;
                c5936f.f26597d = c5936f.f26594a.getText(R.string.about_page_disclaimer);
                if (Rune.f13062g0) {
                    c5936f.f26599f = c5936f.f26594a.getText(R.string.disclaimer_for_flavor_ai_text);
                } else {
                    c5936f.f26599f = c5936f.f26594a.getText(R.string.disclaimer_text);
                }
                c0099k.m329z(R.string.disclaimer_button_confirm, null);
                c0099k.m322s().show();
                break;
        }
    }
}
