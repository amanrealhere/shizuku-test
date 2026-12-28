package com.samsung.android.app.smartcapture.aiassist.controller;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.view.Display;
import android.view.View;
import androidx.lifecycle.EnumC0555p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7325h0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7341x;
import p522w9.AbstractC11267qe;
import p526wg.C11449a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/NewTaskOnTopWatcher;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class NewTaskOnTopWatcher {

    /* JADX INFO: renamed from: a */
    public final AiAssistSmartSelectActivity f10512a;

    /* JADX INFO: renamed from: b */
    public final C11449a f10513b;

    /* JADX INFO: renamed from: c */
    public final Function0 f10514c;

    /* JADX INFO: renamed from: d */
    public final Function0 f10515d;

    /* JADX INFO: renamed from: f */
    public boolean f10517f;

    /* JADX INFO: renamed from: g */
    public boolean f10518g;

    /* JADX INFO: renamed from: e */
    public Set f10516e = C7341x.f30923a;

    /* JADX INFO: renamed from: h */
    public final NewTaskOnTopWatcher$check$1 f10519h = new Runnable() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.NewTaskOnTopWatcher$check$1
        @Override // java.lang.Runnable
        public final void run() {
            ActivityManager.RunningTaskInfo runningTaskInfo;
            NewTaskOnTopWatcher newTaskOnTopWatcher = this.f10520a;
            AiAssistSmartSelectActivity aiAssistSmartSelectActivity = newTaskOnTopWatcher.f10512a;
            if (aiAssistSmartSelectActivity.isFinishing() || aiAssistSmartSelectActivity.isDestroyed()) {
                return;
            }
            EnumC0555p enumC0555p = aiAssistSmartSelectActivity.f5213a.f2218d;
            if (enumC0555p.m1509a(EnumC0555p.STARTED)) {
                if (enumC0555p.m1509a(EnumC0555p.RESUMED)) {
                    if (!newTaskOnTopWatcher.f10518g) {
                        newTaskOnTopWatcher.f10518g = true;
                        ((AiAssistSmartSelectActivity$newTaskOnTopWatcher$2) newTaskOnTopWatcher.f10514c).invoke();
                    }
                } else if (!newTaskOnTopWatcher.f10517f) {
                    newTaskOnTopWatcher.f10517f = true;
                    Set set = newTaskOnTopWatcher.f10516e;
                    ArrayList arrayListM5622a = newTaskOnTopWatcher.m5622a();
                    ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(arrayListM5622a, 10));
                    Iterator it = arrayListM5622a.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(((ActivityManager.RunningTaskInfo) it.next()).taskId));
                    }
                    newTaskOnTopWatcher.f10516e = AbstractC7325h0.m15657e(set, arrayList);
                }
                if (aiAssistSmartSelectActivity.isFinishing()) {
                    return;
                }
                if (!((Boolean) newTaskOnTopWatcher.f10513b.invoke()).booleanValue() && (runningTaskInfo = (ActivityManager.RunningTaskInfo) AbstractC7332o.m15722J(newTaskOnTopWatcher.m5622a())) != null && runningTaskInfo.taskId != aiAssistSmartSelectActivity.getTaskId() && !newTaskOnTopWatcher.f10516e.contains(Integer.valueOf(runningTaskInfo.taskId))) {
                    ComponentName componentName = runningTaskInfo.topActivity;
                    if (!AbstractC6405j.m14274b(componentName != null ? componentName.getPackageName() : null, aiAssistSmartSelectActivity.getPackageName())) {
                        ((AiAssistSmartSelectActivity$newTaskOnTopWatcher$3) newTaskOnTopWatcher.f10515d).invoke();
                        return;
                    }
                }
                View decorView = aiAssistSmartSelectActivity.getWindow().getDecorView();
                AbstractC6405j.m14277e(decorView, "getDecorView(...)");
                decorView.postDelayed(this, 500L);
            }
        }
    };

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/NewTaskOnTopWatcher$Companion;", "", "<init>", "()V", "CHECK_INTERVAL_MS", "", "MAX_TASKS", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.samsung.android.app.smartcapture.aiassist.controller.NewTaskOnTopWatcher$check$1] */
    public NewTaskOnTopWatcher(AiAssistSmartSelectActivity aiAssistSmartSelectActivity, C11449a c11449a, Function0 function0, Function0 function1) {
        this.f10512a = aiAssistSmartSelectActivity;
        this.f10513b = c11449a;
        this.f10514c = function0;
        this.f10515d = function1;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m5622a() {
        Object objM20541a;
        AiAssistSmartSelectActivity aiAssistSmartSelectActivity = this.f10512a;
        List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) aiAssistSmartSelectActivity.getSystemService(ActivityManager.class)).getRunningTasks(20);
        AbstractC6405j.m14277e(runningTasks, "getRunningTasks(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : runningTasks) {
            ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) obj;
            if (runningTaskInfo.isVisible()) {
                try {
                    Display display = aiAssistSmartSelectActivity.getDisplay();
                    boolean z9 = false;
                    if (display != null && TaskInfo.class.getField("displayId").getInt(runningTaskInfo) == display.getDisplayId()) {
                        z9 = true;
                    }
                    objM20541a = Boolean.valueOf(z9);
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                }
                Object obj2 = Boolean.TRUE;
                if (objM20541a instanceof C6864m) {
                    objM20541a = obj2;
                }
                if (((Boolean) objM20541a).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }
}
