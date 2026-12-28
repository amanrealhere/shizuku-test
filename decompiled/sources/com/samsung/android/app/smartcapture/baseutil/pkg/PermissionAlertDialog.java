package com.samsung.android.app.smartcapture.baseutil.pkg;

import af.DialogInterfaceOnClickListenerC0246d;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.pm.PackageManager;
import android.content.pm.PermissionGroupInfo;
import android.content.pm.PermissionInfo;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import p288lj.DialogInterfaceOnCancelListenerC6745f;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/pkg/PermissionAlertDialog;", "", "ButtonListener", "Builder", "Companion", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PermissionAlertDialog {

    /* JADX INFO: renamed from: b */
    public static final Companion f13312b = new Companion(0);

    /* JADX INFO: renamed from: c */
    public static final Object f13313c = AbstractC7313b0.m15640g(new Pair("android.permission.CAMERA", "android.permission-group.CAMERA"), new Pair("android.permission.RECORD_AUDIO", "android.permission-group.MICROPHONE"), new Pair("android.permission.BLUETOOTH_CONNECT", "android.permission-group.NEARBY_DEVICES"));

    /* JADX INFO: renamed from: a */
    public final AlertDialog f13314a;

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/pkg/PermissionAlertDialog$Builder;", "", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        public final Activity f13315a;

        /* JADX INFO: renamed from: b */
        public final ArrayList f13316b = new ArrayList();

        /* JADX INFO: renamed from: c */
        public int f13317c;

        /* JADX INFO: renamed from: d */
        public String f13318d;

        /* JADX INFO: renamed from: e */
        public ScrollView f13319e;

        /* JADX INFO: renamed from: f */
        public LinearLayout f13320f;

        /* JADX INFO: renamed from: g */
        public ButtonListener f13321g;

        public Builder(Activity activity) {
            this.f13315a = activity;
        }

        /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object, java.util.Map] */
        /* JADX INFO: renamed from: a */
        public static void m6557a(Activity activity, LinearLayout linearLayout, String str) {
            PermissionGroupInfo permissionGroupInfo;
            String string;
            Object systemService = activity.getSystemService("layout_inflater");
            AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
            Drawable drawable = null;
            View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.permission_list_item, (ViewGroup) null);
            AbstractC6405j.m14277e(viewInflate, "inflate(...)");
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.icon);
            TextView textView = (TextView) viewInflate.findViewById(R.id.name);
            try {
                PackageManager packageManager = activity.getPackageManager();
                PermissionInfo permissionInfo = packageManager.getPermissionInfo(str, 0);
                PermissionAlertDialog.f13312b.getClass();
                ?? r11 = PermissionAlertDialog.f13313c;
                AbstractC6405j.m14275c(r11);
                String str2 = (String) r11.get(str);
                if (TextUtils.isEmpty(str2)) {
                    str2 = permissionInfo.group;
                }
                AbstractC6405j.m14275c(str2);
                permissionGroupInfo = packageManager.getPermissionGroupInfo(str2, 0);
                AbstractC6405j.m14277e(permissionGroupInfo, "getPermissionGroupInfo(...)");
                if (permissionGroupInfo.icon == 0) {
                    Log.m6502b("PermissionAlertDialog", "getPermissionGroupInfo - no Permission Group info for ".concat(str));
                    permissionGroupInfo = null;
                }
            } catch (PackageManager.NameNotFoundException e2) {
                Log.m6502b("PermissionAlertDialog", "getPermissionGroupInfo" + e2);
            }
            if (permissionGroupInfo != null) {
                string = activity.getResources().getString(permissionGroupInfo.labelRes);
                AbstractC6405j.m14277e(string, "getString(...)");
                drawable = activity.getResources().getDrawable(permissionGroupInfo.icon, null);
            } else {
                string = "android.permission-group.UNDEFINED";
            }
            imageView.setImageDrawable(drawable);
            textView.setText(string);
            linearLayout.addView(viewInflate, layoutParams);
        }

        /* JADX INFO: renamed from: b */
        public final PermissionAlertDialog m6558b() {
            LinearLayout linearLayout;
            LinearLayout linearLayout2;
            LinearLayout linearLayout3;
            Log.m6501a("PermissionAlertDialog", "build");
            ArrayList arrayList = this.f13316b;
            boolean zContains = arrayList.contains("android.permission.CAMERA");
            Activity activity = this.f13315a;
            if (zContains && (linearLayout3 = this.f13320f) != null) {
                m6557a(activity, linearLayout3, "android.permission.CAMERA");
            }
            if (arrayList.contains("android.permission.RECORD_AUDIO") && (linearLayout2 = this.f13320f) != null) {
                m6557a(activity, linearLayout2, "android.permission.RECORD_AUDIO");
            }
            if (arrayList.contains("android.permission.BLUETOOTH_CONNECT") && (linearLayout = this.f13320f) != null) {
                m6557a(activity, linearLayout, "android.permission.BLUETOOTH_CONNECT");
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(activity, this.f13317c);
            builder.setTitle(this.f13318d);
            builder.setView(this.f13319e);
            ButtonListener buttonListener = this.f13321g;
            if (buttonListener != null) {
                builder.setNegativeButton(android.R.string.cancel, new DialogInterfaceOnClickListenerC0246d(buttonListener, this));
                builder.setOnCancelListener(new DialogInterfaceOnCancelListenerC6745f(buttonListener, this));
                builder.setPositiveButton(R.string.settings, new DialogInterfaceOnClickListenerC0246d(8, this));
            }
            AlertDialog alertDialogCreate = builder.create();
            AbstractC6405j.m14275c(alertDialogCreate);
            return new PermissionAlertDialog(alertDialogCreate);
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/pkg/PermissionAlertDialog$ButtonListener;", "", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public interface ButtonListener {
        /* JADX INFO: renamed from: a */
        void mo6559a();

        /* JADX INFO: renamed from: b */
        void mo6560b();
    }

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/pkg/PermissionAlertDialog$Companion;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    public PermissionAlertDialog(AlertDialog alertDialog) {
        this.f13314a = alertDialog;
    }
}
