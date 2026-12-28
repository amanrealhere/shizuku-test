package p088d9;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import androidx.fragment.app.AbstractActivityC0464l0;
import androidx.fragment.app.C0445g1;
import com.google.android.gms.common.api.GoogleApiActivity;
import p143f9.InterfaceC4673f;
import p172g9.AbstractC5109l;
import p172g9.AbstractC5116s;
import p172g9.DialogInterfaceOnClickListenerC5110m;
import p232j3.C6027d;
import p232j3.C6029f;
import p232j3.C6030g;
import p522w9.AbstractC11192mf;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: d9.d */
/* JADX INFO: loaded from: classes.dex */
public final class C3974d extends C3975e {

    /* JADX INFO: renamed from: c */
    public static final Object f20690c = new Object();

    /* JADX INFO: renamed from: d */
    public static final C3974d f20691d = new C3974d();

    /* JADX INFO: renamed from: e */
    public static AlertDialog m11406e(Activity activity, int i11, DialogInterfaceOnClickListenerC5110m dialogInterfaceOnClickListenerC5110m, DialogInterface.OnCancelListener onCancelListener) {
        String string;
        if (i11 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(AbstractC5109l.m12582b(activity, i11));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = activity.getResources();
        if (i11 == 1) {
            string = resources.getString(com.samsung.android.app.smartcapture.R.string.common_google_play_services_install_button);
        } else if (i11 != 2) {
            string = i11 != 3 ? resources.getString(R.string.ok) : resources.getString(com.samsung.android.app.smartcapture.R.string.common_google_play_services_enable_button);
        } else {
            string = resources.getString(com.samsung.android.app.smartcapture.R.string.common_google_play_services_update_button);
        }
        if (string != null) {
            builder.setPositiveButton(string, dialogInterfaceOnClickListenerC5110m);
        }
        String strM12583c = AbstractC5109l.m12583c(activity, i11);
        if (strM12583c != null) {
            builder.setTitle(strM12583c);
        }
        Log.w("GoogleApiAvailability", AbstractC8471a.m17545f(i11, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    /* JADX INFO: renamed from: f */
    public static void m11407f(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof AbstractActivityC0464l0) {
                C0445g1 c0445g1M1360w = ((AbstractActivityC0464l0) activity).m1360w();
                C3978h c3978h = new C3978h();
                AbstractC5116s.m12596f(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                c3978h.f20702a = alertDialog;
                if (onCancelListener != null) {
                    c3978h.f20703b = onCancelListener;
                }
                c3978h.show(c0445g1M1360w, str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        DialogFragmentC3972b dialogFragmentC3972b = new DialogFragmentC3972b();
        AbstractC5116s.m12596f(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        dialogFragmentC3972b.f20684a = alertDialog;
        if (onCancelListener != null) {
            dialogFragmentC3972b.f20685b = onCancelListener;
        }
        dialogFragmentC3972b.show(fragmentManager, str);
    }

    /* JADX INFO: renamed from: d */
    public final void m11408d(GoogleApiActivity googleApiActivity, int i11, GoogleApiActivity googleApiActivity2) {
        AlertDialog alertDialogM11406e = m11406e(googleApiActivity, i11, new DialogInterfaceOnClickListenerC5110m(super.m11412b(googleApiActivity, i11, "d"), googleApiActivity, 0), googleApiActivity2);
        if (alertDialogM11406e == null) {
            return;
        }
        m11407f(googleApiActivity, alertDialogM11406e, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    /* JADX INFO: renamed from: g */
    public final void m11409g(Context context, int i11, PendingIntent pendingIntent) {
        int i12;
        Log.w("GoogleApiAvailability", AbstractC8471a.m17546g(i11, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        int i13 = 1;
        if (i11 == 18) {
            new HandlerC3979i(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i11 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strM12585e = i11 == 6 ? AbstractC5109l.m12585e(context, "common_google_play_services_resolution_required_title") : AbstractC5109l.m12583c(context, i11);
        if (strM12585e == null) {
            strM12585e = context.getResources().getString(com.samsung.android.app.smartcapture.R.string.common_google_play_services_notification_ticker);
        }
        String strM12584d = (i11 == 6 || i11 == 19) ? AbstractC5109l.m12584d(context, "common_google_play_services_resolution_required_text", AbstractC5109l.m12581a(context)) : AbstractC5109l.m12582b(context, i11);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        AbstractC5116s.m12595e(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        C6030g c6030g = new C6030g(context, null);
        c6030g.f26963l = true;
        c6030g.m13848c(16);
        c6030g.f26956e = C6030g.m13846b(strM12585e);
        C6029f c6029f = new C6029f(i13);
        c6029f.f26951d = C6030g.m13846b(strM12584d);
        c6030g.m13849d(c6029f);
        PackageManager packageManager = context.getPackageManager();
        if (AbstractC11192mf.f44022a == null) {
            AbstractC11192mf.f44022a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        if (AbstractC11192mf.f44022a.booleanValue()) {
            c6030g.f26969r.icon = context.getApplicationInfo().icon;
            c6030g.f26959h = 2;
            if (AbstractC11192mf.m20491a(context)) {
                c6030g.f26953b.add(new C6027d(com.samsung.android.app.smartcapture.R.drawable.common_full_open_on_phone, resources.getString(com.samsung.android.app.smartcapture.R.string.common_open_on_phone), pendingIntent));
            } else {
                c6030g.f26958g = pendingIntent;
            }
        } else {
            c6030g.f26969r.icon = R.drawable.stat_sys_warning;
            c6030g.f26969r.tickerText = C6030g.m13846b(resources.getString(com.samsung.android.app.smartcapture.R.string.common_google_play_services_notification_ticker));
            c6030g.f26969r.when = System.currentTimeMillis();
            c6030g.f26958g = pendingIntent;
            c6030g.f26957f = C6030g.m13846b(strM12584d);
        }
        synchronized (f20690c) {
        }
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
        String string = context.getResources().getString(com.samsung.android.app.smartcapture.R.string.common_google_play_services_notification_channel_name);
        if (notificationChannel == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
        } else if (!string.contentEquals(notificationChannel.getName())) {
            notificationChannel.setName(string);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        c6030g.f26967p = "com.google.android.gms.availability";
        Notification notificationM13847a = c6030g.m13847a();
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            AbstractC3976f.f20694a.set(false);
            i12 = 10436;
        } else {
            i12 = 39789;
        }
        notificationManager.notify(i12, notificationM13847a);
    }

    /* JADX INFO: renamed from: h */
    public final void m11410h(Activity activity, InterfaceC4673f interfaceC4673f, int i11, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogM11406e = m11406e(activity, i11, new DialogInterfaceOnClickListenerC5110m(super.m11412b(activity, i11, "d"), interfaceC4673f, 1), onCancelListener);
        if (alertDialogM11406e == null) {
            return;
        }
        m11407f(activity, alertDialogM11406e, "GooglePlayServicesErrorDialog", onCancelListener);
    }
}
