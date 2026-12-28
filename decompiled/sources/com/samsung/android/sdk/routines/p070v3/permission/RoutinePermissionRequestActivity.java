package com.samsung.android.sdk.routines.p070v3.permission;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.sdk.routines.p070v3.internal.Log;
import com.samsung.android.sdk.routines.p070v3.util.RoutinePermissionChecker;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7315c0;
import mu.AbstractC7325h0;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.C7328k;
import mu.C7339v;
import mu.C7341x;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/permission/RoutinePermissionRequestActivity;", "Landroid/app/Activity;", "<init>", "()V", "", "requestCode", "", "", "permissions", "", "grantResults", "", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Companion", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class RoutinePermissionRequestActivity extends Activity {
    public static final String KEY_ASKED = "asked";
    public static final String PREFS = "routine_permission_request";
    public static final int REQUEST_CODE_APP_DETAILS = 21073;
    public static final int REQUEST_CODE_RUNTIME = 21072;
    public static final int REQUEST_CODE_SPECIAL = 21074;
    public static final String STATE_PENDING_SPECIAL = "pendingSpecial";
    public static final String TAG = "RoutinePermissionRequestActivity";

    /* JADX INFO: renamed from: a */
    public List f18122a;

    /* JADX INFO: renamed from: b */
    public List f18123b;

    /* JADX INFO: renamed from: c */
    public C7328k f18124c;

    public RoutinePermissionRequestActivity() {
        C7339v c7339v = C7339v.f30921a;
        this.f18122a = c7339v;
        this.f18123b = c7339v;
        this.f18124c = new C7328k();
    }

    /* JADX INFO: renamed from: a */
    public final void m8662a() {
        while (!this.f18124c.isEmpty()) {
            String str = (String) this.f18124c.removeFirst();
            if (!RoutinePermissionChecker.isGranted(this, str)) {
                Intent intentSpecialAccessSettingsIntent = RoutinePermissionChecker.specialAccessSettingsIntent(this, str);
                if (intentSpecialAccessSettingsIntent == null) {
                    Log.m8647w(TAG, "continueWithSpecial: no settings page for " + str);
                } else {
                    Log.m8646i(TAG, "continueWithSpecial: open settings for " + str);
                    try {
                        startActivityForResult(intentSpecialAccessSettingsIntent, REQUEST_CODE_SPECIAL);
                        return;
                    } catch (ActivityNotFoundException e2) {
                        Log.m8645e(TAG, "openSettings: " + intentSpecialAccessSettingsIntent, e2);
                    }
                }
            }
        }
        m8663b();
    }

    /* JADX INFO: renamed from: b */
    public final void m8663b() {
        List list = this.f18122a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (RoutinePermissionChecker.isGranted(this, (String) obj)) {
                arrayList.add(obj);
            }
        }
        List list2 = this.f18122a;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (!RoutinePermissionChecker.isGranted(this, (String) obj2)) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayListM15744f0 = AbstractC7332o.m15744f0(arrayList2, this.f18123b);
        Log.m8646i(TAG, "finishWithResult: granted=" + arrayList + ", denied=" + arrayListM15744f0);
        setResult(-1, new Intent().putExtra(RoutinePermissionRequest.EXTRA_GRANTED_PERMISSIONS, RoutinePermissionRequest.join(arrayList)).putExtra(RoutinePermissionRequest.EXTRA_DENIED_PERMISSIONS, RoutinePermissionRequest.join(arrayListM15744f0)));
        finish();
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 21073 || i11 == 21074) {
            Log.m8646i(TAG, "onActivityResult: back from settings (" + i11 + ')');
            m8662a();
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        Set set;
        Set<String> set2 = C7341x.f30923a;
        super.onCreate(bundle);
        List<String> listPermissionsOf = RoutinePermissionRequest.permissionsOf(getIntent());
        try {
            String[] strArr = getPackageManager().getPackageInfo(getPackageName(), SpenSettingSelectionInfo.FIND_TYPE_WEB).requestedPermissions;
            if (strArr == null) {
                strArr = new String[0];
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC7315c0.m15647a(strArr.length));
            AbstractC7329l.m15679M(strArr, linkedHashSet);
            set = linkedHashSet;
            if (RoutinePermissionChecker.hasNotificationListener(this)) {
                linkedHashSet.add("android.permission.BIND_NOTIFICATION_LISTENER_SERVICE");
                set = linkedHashSet;
            }
        } catch (PackageManager.NameNotFoundException e2) {
            Log.m8645e(TAG, "declaredPermissions", e2);
            set = set2;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listPermissionsOf) {
            if (set.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        this.f18122a = arrayList;
        this.f18123b = AbstractC7332o.m15741c0(AbstractC7332o.m15711A0(arrayList), listPermissionsOf);
        Log.m8646i(TAG, "onCreate: asked=" + listPermissionsOf + ", undeclared=" + this.f18123b);
        if (!this.f18123b.isEmpty()) {
            Log.m8647w(TAG, "onCreate: not declared in the manifest, reported as denied: " + this.f18123b);
        }
        if (this.f18122a.isEmpty()) {
            m8663b();
            return;
        }
        if (bundle != null) {
            Collection stringArrayList = bundle.getStringArrayList(STATE_PENDING_SPECIAL);
            if (stringArrayList == null) {
                stringArrayList = C7339v.f30921a;
            }
            this.f18124c = new C7328k(stringArrayList);
            return;
        }
        List list = this.f18122a;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            String str = (String) obj2;
            if (RoutinePermissionChecker.isSpecialAccess(str) && !RoutinePermissionChecker.isGranted(this, str)) {
                arrayList2.add(obj2);
            }
        }
        this.f18124c = new C7328k(arrayList2);
        List list2 = this.f18122a;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list2) {
            String str2 = (String) obj3;
            if (!RoutinePermissionChecker.isSpecialAccess(str2) && !RoutinePermissionChecker.isGranted(this, str2)) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList3.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj4 = arrayList3.get(i11);
            i11++;
            String str3 = (String) obj4;
            if (!shouldShowRequestPermissionRationale(str3)) {
                Set<String> stringSet = getSharedPreferences(PREFS, 0).getStringSet(KEY_ASKED, null);
                if (stringSet == null) {
                    stringSet = set2;
                }
                if (stringSet.contains(str3)) {
                    arrayList4.add(obj4);
                }
            }
        }
        if (arrayList4.isEmpty()) {
            if (arrayList3.isEmpty()) {
                m8662a();
                return;
            }
            Log.m8646i(TAG, "onCreate: request runtime permissions " + arrayList3);
            SharedPreferences.Editor editorEdit = getSharedPreferences(PREFS, 0).edit();
            Set<String> stringSet2 = getSharedPreferences(PREFS, 0).getStringSet(KEY_ASKED, null);
            if (stringSet2 != null) {
                set2 = stringSet2;
            }
            editorEdit.putStringSet(KEY_ASKED, AbstractC7325h0.m15657e(set2, arrayList3)).apply();
            requestPermissions((String[]) arrayList3.toArray(new String[0]), REQUEST_CODE_RUNTIME);
            return;
        }
        Log.m8646i(TAG, "onCreate: fixed to deny " + arrayList4 + ", open app details");
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", getPackageName(), null));
        try {
            startActivityForResult(intent, REQUEST_CODE_APP_DETAILS);
        } catch (ActivityNotFoundException e11) {
            Log.m8645e(TAG, "openSettings: " + intent, e11);
            m8662a();
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        AbstractC6405j.m14278f(permissions, "permissions");
        AbstractC6405j.m14278f(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode != 21072) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int length = permissions.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            String str = permissions[i11];
            int i13 = i12 + 1;
            if (grantResults[i12] != 0) {
                arrayList.add(str);
            }
            i11++;
            i12 = i13;
        }
        Log.m8646i(TAG, "onRequestPermissionsResult: denied=" + arrayList);
        m8662a();
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        AbstractC6405j.m14278f(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putStringArrayList(STATE_PENDING_SPECIAL, new ArrayList<>(this.f18124c));
    }
}
