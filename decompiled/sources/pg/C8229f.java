package pg;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import androidx.preference.Preference;
import com.samsung.android.app.settings.SettingsFragment;
import com.samsung.android.app.settings.SettingsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaSaveUtil;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderService;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderUtils;
import mh.RunnableC7272e;
import p133f.C4444a;
import p133f.InterfaceC4445b;
import p303m5.C7195z;
import p303m5.InterfaceC7184o;

/* JADX INFO: renamed from: pg.f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8229f implements InterfaceC4445b, InterfaceC7184o {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34738a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SettingsFragment f34739b;

    public /* synthetic */ C8229f(SettingsFragment settingsFragment, int i11) {
        this.f34738a = i11;
        this.f34739b = settingsFragment;
    }

    @Override // p303m5.InterfaceC7184o
    /* JADX INFO: renamed from: b */
    public void mo568b(Preference preference) {
        switch (this.f34738a) {
            case 2:
                SettingsFragment settingsFragment = this.f34739b;
                String strM6422e = MediaSaveUtil.m6422e(settingsFragment.f10030q2);
                Log.m6504d("SettingsFragment", "Create screenshot Folder Path " + strM6422e + " , existed = " + FileUtils.m6401c(strM6422e));
                settingsFragment.f10027T2.mo1469a(SettingsUtils.m5499b(settingsFragment.f10030q2, strM6422e));
                break;
            case 3:
                SettingsFragment settingsFragment2 = this.f34739b;
                RunnableC7272e runnableC7272e = settingsFragment2.f10023P2;
                Handler handler = settingsFragment2.f10019L2;
                int iM7198d = ScreenRecorderUtils.m7198d(settingsFragment2.f10030q2);
                if (iM7198d == 4 || iM7198d == 0) {
                    handler.removeCallbacks(runnableC7272e);
                    handler.postDelayed(runnableC7272e, 3000L);
                    int i11 = settingsFragment2.f10021N2 + 1;
                    settingsFragment2.f10021N2 = i11;
                    if (i11 == 10) {
                        Context context = settingsFragment2.getContext();
                        SharedPreferences sharedPreferences = context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
                        boolean z9 = iM7198d == 4;
                        sharedPreferences.edit().putBoolean("key_ai_select", z9).apply();
                        Preference preferenceM15513f = settingsFragment2.m15513f("key_ai_select");
                        if (preferenceM15513f != null && preferenceM15513f.f2580q2 != z9) {
                            preferenceM15513f.f2580q2 = z9;
                            C7195z c7195z = preferenceM15513f.f2542B2;
                            if (c7195z != null) {
                                c7195z.onPreferenceVisibilityChange(preferenceM15513f);
                            }
                            break;
                        }
                    }
                }
                break;
            default:
                SettingsFragment settingsFragment3 = this.f34739b;
                String strM6418a = MediaSaveUtil.m6418a(new MediaSaveUtil.MediaSaveInfo(MediaSaveUtil.m6419b(settingsFragment3.f10030q2)));
                Log.m6504d("SettingsFragment", "Create screen recorder Folder path " + strM6418a + " , existed = " + FileUtils.m6401c(strM6418a));
                settingsFragment3.f10028U2.mo1469a(SettingsUtils.m5499b(settingsFragment3.f10030q2, strM6418a));
                break;
        }
    }

    @Override // p133f.InterfaceC4445b
    /* JADX INFO: renamed from: c */
    public void mo572c(Object obj) {
        int i11 = this.f34738a;
        C4444a c4444a = (C4444a) obj;
        SettingsFragment settingsFragment = this.f34739b;
        settingsFragment.getClass();
        switch (i11) {
            case 0:
                if (c4444a.f21964a == -1) {
                    settingsFragment.f10038y2.mo5480G(c4444a.f21965b.getData(), "external_primary:DCIM/Screenshots");
                }
                break;
            default:
                if (c4444a.f21964a == -1) {
                    Uri data = c4444a.f21965b.getData();
                    if (!DeviceUtils.m6333p0(settingsFragment.f10030q2, ScreenRecorderService.class.getName())) {
                        settingsFragment.f10013F2.mo5480G(data, "external_primary:DCIM/Screen recordings");
                    }
                }
                break;
        }
    }
}
