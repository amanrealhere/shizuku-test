package p232j3;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import p228j.AbstractActivityC5956p;

/* JADX INFO: renamed from: j3.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6025b {

    /* JADX INFO: renamed from: a */
    public static final Object f26941a = new Object();

    /* JADX INFO: renamed from: a */
    public static Intent m13840a(AbstractActivityC5956p abstractActivityC5956p) {
        Intent parentActivityIntent = abstractActivityC5956p.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        try {
            String strM13842c = m13842c(abstractActivityC5956p, abstractActivityC5956p.getComponentName());
            if (strM13842c == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(abstractActivityC5956p, strM13842c);
            try {
                return m13842c(abstractActivityC5956p, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("NavUtils", "getParentActivityIntent: bad parentActivityName '" + strM13842c + "' in manifest");
                return null;
            }
        } catch (PackageManager.NameNotFoundException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static Intent m13841b(AbstractActivityC5956p abstractActivityC5956p, ComponentName componentName) {
        String strM13842c = m13842c(abstractActivityC5956p, componentName);
        if (strM13842c == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strM13842c);
        return m13842c(abstractActivityC5956p, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    /* JADX INFO: renamed from: c */
    public static String m13842c(Context context, ComponentName componentName) {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, 269222528);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }
}
