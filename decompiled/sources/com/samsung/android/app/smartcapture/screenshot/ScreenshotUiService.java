package com.samsung.android.app.smartcapture.screenshot;

import af.DialogInterfaceOnClickListenerC0246d;
import af.DialogInterfaceOnDismissListenerC0250h;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Environment;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.Html;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import com.samsung.android.app.sdk.deepsky.objectcapture.impl.RunnableC2142b;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Assert;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.setting.GlobalScreenshotParams;
import com.samsung.android.app.smartcapture.baseutil.view.WindowManagerUtils;
import com.samsung.android.app.smartcapture.screenshot.ScreenshotUiService;
import com.samsung.android.app.smartcapture.screenshot.fragment.ServiceFragment;
import com.samsung.android.app.smartcapture.screenshot.fragment.ServiceFragmentManager;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollCaptureManager;
import com.samsung.android.desktopmode.SemDesktopModeManager;
import com.samsung.android.desktopmode.SemDesktopModeState;
import java.util.ArrayList;
import java.util.HashMap;
import p004a3.AbstractC0073a;
import tj.C9805j;

/* JADX INFO: loaded from: classes.dex */
public class ScreenshotUiService extends ScreenshotBaseUiService {

    /* JADX INFO: renamed from: X */
    public static ScreenshotUiService f14762X;

    /* JADX INFO: renamed from: H */
    public BroadcastReceiver f14763H;

    /* JADX INFO: renamed from: L */
    public Messenger f14764L;

    /* JADX INFO: renamed from: M */
    public long f14765M;

    /* JADX INFO: renamed from: b */
    public ContextThemeWrapper f14767b;

    /* JADX INFO: renamed from: c */
    public ServiceFragmentManager f14768c;

    /* JADX INFO: renamed from: f */
    public ScrollCaptureBaseServiceFragment f14771f;

    /* JADX INFO: renamed from: s */
    public AlertDialog f14772s;

    /* JADX INFO: renamed from: d */
    public final ArrayList f14769d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public boolean f14770e = false;

    /* JADX INFO: renamed from: Q */
    public final C9805j f14766Q = new SemDesktopModeManager.DesktopModeListener() { // from class: tj.j
        public final void onDesktopModeStateChanged(SemDesktopModeState semDesktopModeState) {
            ScreenshotUiService.m7326a(this.f40226a, semDesktopModeState);
        }
    };

    public class ScreenwriteMessageHandler extends Handler {
        public ScreenwriteMessageHandler() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i11 = message.what;
            ScreenshotUiService screenshotUiService = ScreenshotUiService.this;
            if (i11 == 1) {
                ScrollCaptureBaseServiceFragment scrollCaptureBaseServiceFragment = screenshotUiService.f14771f;
                if (scrollCaptureBaseServiceFragment != null) {
                    scrollCaptureBaseServiceFragment.m7368f();
                    return;
                }
                return;
            }
            if (i11 != 2) {
                return;
            }
            IBinder binder = message.getData().getBinder("skipWindowToken");
            Messenger messenger = message.replyTo;
            ContextThemeWrapper contextThemeWrapper = screenshotUiService.f14767b;
            Context context = screenshotUiService;
            if (contextThemeWrapper != null) {
                context = contextThemeWrapper;
            }
            boolean zM7388c = ScrollCaptureManager.m7388c(context, binder);
            try {
                Message messageObtain = Message.obtain(this);
                messageObtain.obj = Boolean.valueOf(zM7388c);
                messenger.send(messageObtain);
            } catch (RemoteException unused) {
                Log.m6504d("ScreenshotUiService", "canScrollCapture RemoteException");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m7326a(ScreenshotUiService screenshotUiService, SemDesktopModeState semDesktopModeState) {
        Log.m6504d("ScreenshotUiService", "onDesktopModeStateChanged : " + semDesktopModeState.enabled);
        screenshotUiService.f14770e = true;
        screenshotUiService.stopSelf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX INFO: renamed from: b */
    public final ServiceFragmentForStandAlone m7327b(Intent intent) {
        for (ServiceFragment serviceFragment : this.f14768c.m7373a(ServiceFragmentForStandAlone.class)) {
            Log.m6504d("ScreenshotUiService", "createServiceFragmentForStandAlone : Finishing hidden fragment. id=" + serviceFragment.f14896d);
            serviceFragment.m7368f();
        }
        ContextThemeWrapper contextThemeWrapper = this.f14767b;
        ?? r5 = this;
        if (contextThemeWrapper != null) {
            r5 = contextThemeWrapper;
        }
        return new ServiceFragmentForStandAlone(r5, intent);
    }

    /* JADX INFO: renamed from: c */
    public final void m7328c() {
        if (this.f14768c.f14909a.size() == 0) {
            Log.m6504d("ScreenshotUiService", "stopServiceWhenNoFragment : There is no remained fragment. Stopping the service..");
            this.f14770e = true;
            stopSelf();
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f14764L.getBinder();
    }

    @Override // android.app.Service
    public final void onCreate() {
        ContextThemeWrapper contextThemeWrapper;
        ApplicationInfo applicationInfo;
        Log.m6504d("ScreenshotUiService", "onCreate : ver = " + DeviceUtils.m6310e(this));
        super.onCreate();
        try {
            PackageManager packageManager = getPackageManager();
            contextThemeWrapper = (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(getPackageName(), 0)) == null) ? null : new ContextThemeWrapper(this, applicationInfo.theme);
        } catch (PackageManager.NameNotFoundException e2) {
            Log.m6502b("ScreenshotUiService", "createThemeContext : e=" + e2);
            Log.m6502b("ScreenshotUiService", e2.toString());
        }
        this.f14767b = contextThemeWrapper;
        ServiceFragmentManager serviceFragmentManager = new ServiceFragmentManager();
        this.f14768c = serviceFragmentManager;
        Assert.m6494b(null, serviceFragmentManager.f14910b == null);
        serviceFragmentManager.f14910b = this;
        f14762X = this;
        Context context = this.f14767b;
        if (context == null) {
            context = this;
        }
        SemDesktopModeManager semDesktopModeManager = (SemDesktopModeManager) context.getSystemService("desktopmode");
        if (semDesktopModeManager != null) {
            Log.m6501a("ScreenshotUiService", "SemDesktopModeManager registerListener");
            semDesktopModeManager.registerListener(this.f14766Q);
        }
        this.f14764L = new Messenger(new ScreenwriteMessageHandler());
        Context context2 = this.f14767b;
        if (context2 == null) {
            context2 = this;
        }
        this.f14763H = new BroadcastReceiver() { // from class: com.samsung.android.app.smartcapture.screenshot.ScreenshotUiService.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context3, Intent intent) {
                ScreenshotUiService screenshotUiService;
                AlertDialog alertDialog;
                String action = intent.getAction();
                Log.m6501a("ScreenshotUiService", "onReceive : Action = " + action);
                if (("com.samsung.android.action.START_DOCK_OR_HOME".equals(action) || ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(action) && "recentapps".equals(intent.getStringExtra("reason")))) && (alertDialog = (screenshotUiService = ScreenshotUiService.this).f14772s) != null && alertDialog.isShowing()) {
                    screenshotUiService.f14772s.dismiss();
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.samsung.android.action.START_DOCK_OR_HOME");
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        context2.registerReceiver(this.f14763H, intentFilter, 4);
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScreenshotBaseUiService, android.app.Service
    public final void onDestroy() {
        Log.m6504d("ScreenshotUiService", "onDestroy()");
        for (Intent intent : this.f14769d) {
            Log.m6504d("ScreenshotUiService", "Starting suspended intent.. tid=" + intent.getLongExtra("transactionId", -1L));
            startService(intent);
        }
        Context context = this.f14767b;
        if (context == null) {
            context = this;
        }
        SemDesktopModeManager semDesktopModeManager = (SemDesktopModeManager) context.getSystemService("desktopmode");
        if (semDesktopModeManager != null) {
            Log.m6501a("ScreenshotUiService", "SemDesktopModeManager unregisterListener");
            semDesktopModeManager.unregisterListener(this.f14766Q);
        }
        BroadcastReceiver broadcastReceiver = this.f14763H;
        if (broadcastReceiver != null) {
            Context context2 = this.f14767b;
            if (context2 == null) {
                context2 = this;
            }
            context2.unregisterReceiver(broadcastReceiver);
        }
        f14762X = null;
        super.onDestroy();
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.ScreenshotBaseUiService, android.app.Service
    public final int onStartCommand(Intent intent, int i11, int i12) {
        ScrollCaptureBaseServiceFragment scrollCaptureBaseServiceFragmentM7327b;
        Log.m6504d("ScreenshotUiService", "onStartCommand : ver = " + DeviceUtils.m6310e(this) + " fragment count=" + this.f14768c.f14909a.size());
        Log.m6505e(getApplicationContext());
        super.onStartCommand(intent, i11, i12);
        this.f14765M = intent.getLongExtra("transactionId", -1L);
        if (this.f14770e) {
            Log.m6502b("ScreenshotUiService", "onStartCommand : Service is destroying.. tid = " + this.f14765M);
            this.f14769d.add(intent);
            return 2;
        }
        GlobalScreenshotParams globalScreenshotParamsM6680a = GlobalScreenshotParams.m6680a(intent.getBundleExtra("globalScreenshotParams"));
        if (globalScreenshotParamsM6680a != null) {
            Log.m6504d("ScreenshotUiService", "onStartCommand : isCapturedOnDesktop is " + globalScreenshotParamsM6680a.m6685f());
        }
        intent.putExtra("extraCurrentFocusedPackage", WindowManagerUtils.m6765a());
        if (Environment.isExternalStorageManager()) {
            String stringExtra = intent.getStringExtra("origin");
            AbstractC0073a.m148D("onStartCommand : Origin = ", stringExtra, "ScreenshotUiService");
            HashMap map = SamsungAnalyticsUtils.f12841a;
            SmartCaptureSamsungAnalyticsUtils.m6196b("900", "9001", stringExtra);
            if ("quickPanel".equals(stringExtra) || "knoxDesktop".equals(stringExtra) || "palmSweep".equals(stringExtra) || "hardKeyCapture".equals(stringExtra) || "bixby".equals(stringExtra)) {
                scrollCaptureBaseServiceFragmentM7327b = m7327b(intent);
            } else if ("screenWrite".equals(stringExtra)) {
                Context context = this.f14767b;
                if (context == null) {
                    context = this;
                }
                scrollCaptureBaseServiceFragmentM7327b = new ServiceFragmentForScreenWrite(context, intent);
            } else {
                Log.m6502b("ScreenshotUiService", "onStartCommand : Unknown origin");
                scrollCaptureBaseServiceFragmentM7327b = m7327b(intent);
            }
            this.f14771f = scrollCaptureBaseServiceFragmentM7327b;
            new Handler().postDelayed(new RunnableC2142b(this, this.f14765M, 1), 3000L);
            ServiceFragmentManager serviceFragmentManager = this.f14768c;
            serviceFragmentManager.getClass();
            serviceFragmentManager.f14909a.add(new ServiceFragmentManager.FragmentItem(scrollCaptureBaseServiceFragmentM7327b));
            scrollCaptureBaseServiceFragmentM7327b.f14895c = serviceFragmentManager;
            scrollCaptureBaseServiceFragmentM7327b.mo7346j();
            if (serviceFragmentManager.f14910b != null) {
                Log.m6504d("ScreenshotUiService", "onFragmentCreated : Fragment created. id=" + scrollCaptureBaseServiceFragmentM7327b.f14896d);
            }
            m7328c();
            return 2;
        }
        Log.m6504d("ScreenshotUiService", "Request all files access permission");
        AlertDialog alertDialog = this.f14772s;
        if (alertDialog != null && alertDialog.isShowing()) {
            return 2;
        }
        Context context2 = this.f14767b;
        if (context2 == null) {
            context2 = this;
        }
        ScrollView scrollView = (ScrollView) View.inflate(context2, R.layout.special_access_permission_popup, null);
        Context context3 = this.f14767b;
        if (context3 == null) {
            context3 = this;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context3, R.style.DialogAlertTheme);
        builder.setView(R.layout.permission_popup);
        TextView textView = (TextView) scrollView.findViewById(R.id.description);
        Context context4 = this.f14767b;
        if (context4 == null) {
            context4 = this;
        }
        StringBuilder sb2 = new StringBuilder("<B>");
        Context context5 = this.f14767b;
        Context context6 = context5 != null ? context5 : this;
        if (context5 == null) {
            context5 = this;
        }
        sb2.append(context6.getString(context5.getApplicationInfo().labelRes));
        sb2.append("</B>");
        textView.setText(Html.fromHtml(context4.getString(R.string.special_access_permission_popup_body, sb2.toString())));
        ((TextView) scrollView.findViewById(R.id.permission_name)).setText(R.string.all_files_access_permission);
        builder.setView(scrollView);
        builder.setPositiveButton(R.string.settings, new DialogInterfaceOnClickListenerC0246d(5, this));
        AlertDialog alertDialogCreate = builder.create();
        this.f14772s = alertDialogCreate;
        alertDialogCreate.getWindow().setType(2008);
        this.f14772s.show();
        this.f14772s.setOnDismissListener(new DialogInterfaceOnDismissListenerC0250h(7, this));
        return 2;
    }
}
