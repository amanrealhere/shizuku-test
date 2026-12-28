package com.samsung.android.sdk.routines.p070v3.permission;

import android.content.Intent;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014¨\u0006\u0019"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/permission/RoutinePermissionRequest;", "", "", ScpmApiContract.Key.PACKAGE_NAME, "", "permissions", "Landroid/content/Intent;", "createIntent", "(Ljava/lang/String;Ljava/util/Collection;)Landroid/content/Intent;", StateHandler.VALUES, "join", "(Ljava/util/Collection;)Ljava/lang/String;", "joined", "", "split", "(Ljava/lang/String;)Ljava/util/List;", "intent", "permissionsOf", "(Landroid/content/Intent;)Ljava/util/List;", "ACTION", "Ljava/lang/String;", "EXTRA_PERMISSIONS", "EXTRA_GRANTED_PERMISSIONS", "EXTRA_DENIED_PERMISSIONS", "SEPARATOR", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class RoutinePermissionRequest {
    public static final String ACTION = "com.samsung.android.sdk.routines.v3.action.REQUEST_PERMISSIONS";
    public static final String EXTRA_DENIED_PERMISSIONS = "com.samsung.android.sdk.routines.v3.extra.DENIED_PERMISSIONS";
    public static final String EXTRA_GRANTED_PERMISSIONS = "com.samsung.android.sdk.routines.v3.extra.GRANTED_PERMISSIONS";
    public static final String EXTRA_PERMISSIONS = "com.samsung.android.sdk.routines.v3.extra.PERMISSIONS";
    public static final RoutinePermissionRequest INSTANCE = new RoutinePermissionRequest();
    public static final String SEPARATOR = ",";

    public static final Intent createIntent(String packageName, Collection<String> permissions) {
        AbstractC6405j.m14278f(packageName, "packageName");
        AbstractC6405j.m14278f(permissions, "permissions");
        Intent intentPutExtra = new Intent(ACTION).setPackage(packageName).putExtra(EXTRA_PERMISSIONS, join(permissions));
        AbstractC6405j.m14277e(intentPutExtra, "putExtra(...)");
        return intentPutExtra;
    }

    public static final String join(Collection<String> values) {
        AbstractC6405j.m14278f(values, "values");
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(values, 10));
        Iterator<T> it = values.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC12165o.m21669X((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return AbstractC7332o.m15727O(AbstractC7332o.m15712B(arrayList2), ",", null, null, null, 62);
    }

    public static final List<String> permissionsOf(Intent intent) {
        return split(intent != null ? intent.getStringExtra(EXTRA_PERMISSIONS) : null);
    }

    public static final List<String> split(String joined) {
        if (joined == null) {
            joined = "";
        }
        List listM21661P = AbstractC12165o.m21661P(joined, new String[]{","}, 6);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM21661P, 10));
        Iterator it = listM21661P.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC12165o.m21669X((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return AbstractC7332o.m15712B(arrayList2);
    }
}
