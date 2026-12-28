package com.samsung.android.app.smartcapture.baseutil.reflections;

import android.app.ActivityManager;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.util.Pair;
import com.samsung.android.app.SemMultiWindowManager;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper$Build$VERSION;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p004a3.AbstractC0073a;
import p005a4.C0091c;
import p014aj.C0265c;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
public class MultiWindowManagerReflection extends AbstractBaseReflection {

    /* JADX INFO: renamed from: h */
    public static Object f13338h;

    /* JADX INFO: renamed from: e */
    public HashMap f13339e;

    /* JADX INFO: renamed from: f */
    public ArrayList f13340f;

    /* JADX INFO: renamed from: g */
    public ArrayList f13341g;

    public MultiWindowManagerReflection() {
        Class clsM6565c = AbstractBaseReflection.m6565c("com.samsung.android.multiwindow.MultiWindowManager");
        this.f13328a = clsM6565c;
        if (clsM6565c == null) {
            Log.m6501a("AbstractBaseReflection", "There's no class.");
        }
        try {
            f13338h = Class.forName("com.samsung.android.multiwindow.MultiWindowManager").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception e2) {
            AbstractC6317a.m14175s(e2, "initMultiWindowManager Failed to get multiWindowClass. ", "MultiWindowManagerReflection");
            f13338h = null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static Configuration m6577i(ActivityManager.RunningTaskInfo runningTaskInfo) {
        try {
            return (Configuration) runningTaskInfo.getClass().getField("configuration").get(runningTaskInfo);
        } catch (Exception e2) {
            AbstractC6317a.m14175s(e2, "getVisibleTasks exception occurred while fetching tasks. ", "MultiWindowManagerReflection");
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public static int m6578m(ActivityManager.RunningTaskInfo runningTaskInfo) {
        try {
            return ((Integer) runningTaskInfo.getClass().getField("displayId").get(runningTaskInfo)).intValue();
        } catch (Exception e2) {
            AbstractC6317a.m14175s(e2, "getVisibleTasks exception occurred while fetching tasks. ", "MultiWindowManagerReflection");
            return 0;
        }
    }

    /* JADX INFO: renamed from: p */
    public static int m6579p(Configuration configuration) {
        try {
            Object objInvoke = Class.forName("android.app.WindowConfiguration").getMethod("getWindowingMode", null).invoke(Configuration.class.getField("windowConfiguration").get(configuration), null);
            if (objInvoke != null) {
                return ((Integer) objInvoke).intValue();
            }
            return 0;
        } catch (Exception e2) {
            AbstractC6317a.m14175s(e2, "getWindowMode exception occurred. ", "MultiWindowManagerReflection");
            return 0;
        }
    }

    /* JADX INFO: renamed from: s */
    public static boolean m6580s() {
        int mode = new SemMultiWindowManager().getMode();
        Log.m6501a("MultiWindowManagerReflection", "isInPopupWindow : " + mode);
        return (mode & 1) != 0;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m6581u(int i11) {
        if (SepWrapper$Build$VERSION.m6645a() > 130500) {
            if (i11 != 1 && i11 != 2 && i11 != 4) {
                return false;
            }
        } else if (i11 != 4 && i11 != 3 && i11 != 12) {
            return false;
        }
        return true;
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.reflections.AbstractBaseReflection
    /* JADX INFO: renamed from: b */
    public final String mo6567b() {
        return "com.samsung.android.multiwindow.MultiWindowManager";
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0056 A[Catch: Exception -> 0x0047, TRY_LEAVE, TryCatch #1 {Exception -> 0x0047, blocks: (B:12:0x0034, B:14:0x0040, B:18:0x004a, B:20:0x0056), top: B:35:0x0034 }] */
    /* JADX INFO: renamed from: h */
    public final void m6582h(ActivityManager.RunningTaskInfo runningTaskInfo) {
        int iIntValue;
        Object objInvoke;
        Rect rect = null;
        try {
            Object obj = Configuration.class.getField("windowConfiguration").get(m6577i(runningTaskInfo));
            Class<?> cls = Class.forName("android.app.WindowConfiguration");
            Object objInvoke2 = cls.getMethod("getWindowingMode", null).invoke(obj, null);
            iIntValue = objInvoke2 != null ? ((Integer) objInvoke2).intValue() : 0;
            if (iIntValue == 6) {
                try {
                    Object objInvoke3 = cls.getMethod("getStageType", null).invoke(obj, null);
                    iIntValue = objInvoke3 != null ? ((Integer) objInvoke3).intValue() : 0;
                    objInvoke = cls.getMethod("getAppBounds", null).invoke(obj, null);
                    if (objInvoke != null) {
                        rect = (Rect) objInvoke;
                    }
                } catch (Exception e2) {
                    e = e2;
                    AbstractC6317a.m14175s(e, "windowingMode exception occurred. ", "MultiWindowManagerReflection");
                }
            } else {
                objInvoke = cls.getMethod("getAppBounds", null).invoke(obj, null);
                if (objInvoke != null) {
                    rect = (Rect) objInvoke;
                }
            }
        } catch (Exception e11) {
            e = e11;
            iIntValue = 0;
        }
        String packageName = runningTaskInfo.topActivity.getPackageName();
        StringBuilder sbM171w = AbstractC0073a.m171w("packageName : ", iIntValue, packageName, " windowMode : ", " getAppBounds :  ");
        sbM171w.append(rect);
        Log.m6504d("MultiWindowManagerReflection", sbM171w.toString());
        if (m6581u(iIntValue)) {
            List arrayList = new ArrayList(0);
            if (this.f13339e.containsKey(packageName)) {
                arrayList = (List) this.f13339e.get(packageName);
            }
            if (!arrayList.contains(rect)) {
                arrayList.add(rect);
            }
            this.f13339e.put(packageName, arrayList);
        }
    }

    /* JADX INFO: renamed from: j */
    public final Pair m6583j() {
        HashMap mapM6586n = m6586n();
        if (!mapM6586n.isEmpty()) {
            ArrayList arrayList = new ArrayList(mapM6586n.keySet());
            for (int i11 = 0; i11 < mapM6586n.size(); i11++) {
                if (((Boolean) ((Pair) mapM6586n.get(arrayList.get(i11))).second).booleanValue()) {
                    return new Pair((Integer) arrayList.get(i11), (Rect) ((Pair) mapM6586n.get(arrayList.get(i11))).first);
                }
            }
        }
        return new Pair(-10000, new Rect());
    }

    /* JADX INFO: renamed from: k */
    public final ArrayList m6584k(int i11) {
        ArrayList arrayList = new ArrayList();
        List<ActivityManager.RunningTaskInfo> listM6587o = m6587o();
        if (listM6587o == null || listM6587o.isEmpty()) {
            Log.m6502b("MultiWindowManagerReflection", "getFreeformWindowBounds : runningTaskInfos is null or empty list");
            return arrayList;
        }
        for (ActivityManager.RunningTaskInfo runningTaskInfo : listM6587o) {
            if (m6578m(runningTaskInfo) == i11 && runningTaskInfo.isVisible()) {
                Configuration configurationM6577i = m6577i(runningTaskInfo);
                if (m6579p(configurationM6577i) == 5) {
                    try {
                        Object objInvoke = Class.forName("android.app.WindowConfiguration").getMethod("getAppBounds", null).invoke(Configuration.class.getField("windowConfiguration").get(configurationM6577i), null);
                        Rect rect = objInvoke != null ? (Rect) objInvoke : null;
                        if (rect != null) {
                            arrayList.add(rect);
                        }
                    } catch (Exception e2) {
                        AbstractC6317a.m14175s(e2, "getFreeformWindowBounds : Exception occurred. ", "MultiWindowManagerReflection");
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public final ArrayList m6585l(int i11, Rect rect) {
        ArrayList arrayList = new ArrayList();
        this.f13340f = new ArrayList(0);
        this.f13341g = new ArrayList(0);
        List<ActivityManager.RunningTaskInfo> listM6587o = m6587o();
        if (listM6587o == null || listM6587o.isEmpty()) {
            Log.m6502b("MultiWindowManagerReflection", "getSplitWindowBounds runningTaskInfos is null or zero size");
            return arrayList;
        }
        for (ActivityManager.RunningTaskInfo runningTaskInfo : listM6587o) {
            if (m6578m(runningTaskInfo) == i11 && runningTaskInfo.isVisible()) {
                try {
                    Object obj = Configuration.class.getField("windowConfiguration").get(m6577i(runningTaskInfo));
                    Class<?> cls = Class.forName("android.app.WindowConfiguration");
                    Object objInvoke = cls.getMethod("getAppBounds", null).invoke(obj, null);
                    Rect rect2 = objInvoke != null ? (Rect) objInvoke : null;
                    Object objInvoke2 = cls.getMethod("isSplitScreen", null).invoke(obj, null);
                    boolean z9 = objInvoke2 != null && ((Boolean) objInvoke2).booleanValue();
                    Log.m6504d("MultiWindowManagerReflection", "getSplitWindowBounds() bounds = " + rect2 + " isSplitWindow = " + z9);
                    rect2.intersect(rect);
                    if (z9 && !arrayList.contains(rect2)) {
                        arrayList.add(rect2);
                        if (runningTaskInfo.origActivity != null) {
                            Log.m6504d("MultiWindowManagerReflection", "getSplitWindowBounds() origActivity = " + runningTaskInfo.origActivity);
                            this.f13341g.add(runningTaskInfo.origActivity.flattenToString());
                        }
                        if (runningTaskInfo.topActivity != null) {
                            Log.m6504d("MultiWindowManagerReflection", "getSplitWindowBounds() topActivity = " + runningTaskInfo.topActivity);
                            this.f13341g.add(runningTaskInfo.topActivity.flattenToString());
                            this.f13340f.add(runningTaskInfo.topActivity.getPackageName());
                        }
                        ActivityInfo activityInfo = (ActivityInfo) ActivityManager.RunningTaskInfo.class.getField("topActivityInfo").get(runningTaskInfo);
                        if (activityInfo != null) {
                            Log.m6504d("MultiWindowManagerReflection", "getSplitWindowBounds() targetActivity = " + activityInfo.name);
                            this.f13341g.add(activityInfo.name);
                        }
                    }
                } catch (Exception e2) {
                    AbstractC6317a.m14175s(e2, "windowingMode exception occurred. ", "MultiWindowManagerReflection");
                }
            }
        }
        arrayList.sort(new C0091c(2));
        return arrayList;
    }

    /* JADX INFO: renamed from: n */
    public final HashMap m6586n() {
        int iIntValue;
        HashMap map = new HashMap();
        List<ActivityManager.RunningTaskInfo> listM6587o = m6587o();
        if (listM6587o == null || listM6587o.isEmpty()) {
            Log.m6502b("MultiWindowManagerReflection", "getWindowModeRectLists runningTaskInfos is null or zero size");
            return new HashMap(0);
        }
        for (ActivityManager.RunningTaskInfo runningTaskInfo : listM6587o) {
            try {
                iIntValue = ((Integer) runningTaskInfo.getClass().getField("taskId").get(runningTaskInfo)).intValue();
            } catch (Exception e2) {
                AbstractC6317a.m14175s(e2, "getTaskId: Exception: ", "MultiWindowManagerReflection");
                iIntValue = -1;
            }
            if (iIntValue != -1) {
                Boolean boolValueOf = Boolean.FALSE;
                Rect rect = null;
                try {
                    Object objInvoke = Class.forName("android.app.WindowConfiguration").getMethod("getAppBounds", null).invoke(Configuration.class.getField("windowConfiguration").get(m6577i(runningTaskInfo)), null);
                    rect = objInvoke != null ? (Rect) objInvoke : null;
                    boolValueOf = Boolean.valueOf(runningTaskInfo.getClass().getField("isFocused").getBoolean(runningTaskInfo));
                } catch (Exception e11) {
                    AbstractC6317a.m14175s(e11, "getTaskIdRectLists : Exception occurred. ", "MultiWindowManagerReflection");
                }
                Log.m6504d("MultiWindowManagerReflection", "taskId :" + iIntValue + " getAppBounds :  " + rect + " isFocused : " + boolValueOf);
                map.put(Integer.valueOf(iIntValue), new Pair(rect, boolValueOf));
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: o */
    public final List m6587o() {
        ArrayList arrayList = new ArrayList();
        try {
            return (List) m6570f(f13338h, "getVisibleTasks", null, null);
        } catch (Exception e2) {
            AbstractC6317a.m14175s(e2, "getVisibleTasks exception occurred while fetching tasks. ", "MultiWindowManagerReflection");
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: q */
    public final boolean m6588q() {
        boolean zBooleanValue = false;
        try {
            Object objM6570f = m6570f(f13338h, "isFlexPanelRunning", null, null);
            if (objM6570f != null) {
                zBooleanValue = ((Boolean) objM6570f).booleanValue();
            }
        } catch (Exception e2) {
            AbstractC6317a.m14175s(e2, "isFlexPanelRunning exception occurred. ", "MultiWindowManagerReflection");
        }
        Log.m6504d("MultiWindowManagerReflection", "isFlexPanelRunning : " + zBooleanValue);
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m6589r() {
        List arrayList = new ArrayList();
        try {
            arrayList = (List) m6570f(f13338h, "getMinimizedFreeformTasksForCurrentUser", null, null);
        } catch (Exception e2) {
            AbstractC6317a.m14175s(e2, "minimizedTask exception occurred while fetching tasks. ", "MultiWindowManagerReflection");
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        return arrayList.stream().anyMatch(new C0265c(0));
    }

    /* JADX INFO: renamed from: t */
    public final boolean m6590t() {
        int iIntValue;
        try {
            Object objM6570f = m6570f(f13338h, "getMultiSplitFlags", null, null);
            iIntValue = objM6570f != null ? ((Integer) objM6570f).intValue() : 0;
        } catch (Exception unused) {
            Log.m6502b("MultiWindowManagerReflection", "Exception occurred in  getMultiSplitFlags");
        }
        Log.m6504d("MultiWindowManagerReflection", "isInSplitWindow : " + iIntValue);
        return (iIntValue & 56) != 8;
    }
}
