package com.samsung.android.sdk.routines.p070v3.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.bixby2.Constants;
import com.samsung.android.sdk.routines.p070v3.interfaces.ActionStatusManager;
import com.samsung.android.sdk.routines.p070v3.interfaces.ConditionStatusManager;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandler;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineHandlerRegistry;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineInfoManager;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineSdk;

/* JADX INFO: loaded from: classes2.dex */
public final class RoutineSdkImpl implements RoutineSdk {

    /* JADX INFO: renamed from: d */
    public Context f18077d;

    /* JADX INFO: renamed from: a */
    public ConditionStatusManagerImpl f18074a = null;

    /* JADX INFO: renamed from: b */
    public ActionStatusManagerImpl f18075b = null;

    /* JADX INFO: renamed from: c */
    public RoutineInfoManagerImpl f18076c = null;

    /* JADX INFO: renamed from: e */
    public volatile RoutineHandlerRegistry[] f18078e = new RoutineHandlerRegistry[0];

    /* JADX INFO: renamed from: f */
    public final HandlerProvider f18079f = new HandlerProvider();

    /* JADX INFO: renamed from: g */
    public final HandlerProvider f18080g = new HandlerProvider();

    public static class LazyHolder {

        /* JADX INFO: renamed from: a */
        public static final RoutineSdkImpl f18081a = new RoutineSdkImpl();
    }

    /* JADX INFO: renamed from: a */
    public static RoutineHandlerRegistry m8649a(Context context, String str) {
        try {
            return (RoutineHandlerRegistry) Class.forName(str, false, context.getClassLoader()).asSubclass(RoutineHandlerRegistry.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassCastException | ReflectiveOperationException e2) {
            throw new IllegalStateException(AbstractC2834b.m8492i("Cannot initialize handler registry: ", str), e2);
        }
    }

    public static RoutineSdk getInstance() {
        return LazyHolder.f18081a;
    }

    /* JADX INFO: renamed from: b */
    public final RoutineConditionHandler m8651b(String str) {
        HandlerProvider handlerProvider = this.f18079f;
        Object obj = handlerProvider.f18071b.get(str);
        if (obj == null) {
            obj = handlerProvider.f18070a != null ? handlerProvider.f18070a : null;
        }
        RoutineConditionHandler routineConditionHandler = (RoutineConditionHandler) obj;
        if (routineConditionHandler != null) {
            return routineConditionHandler;
        }
        for (RoutineHandlerRegistry routineHandlerRegistry : this.f18078e) {
            try {
                RoutineConditionHandler conditionHandler = routineHandlerRegistry.getConditionHandler(this.f18077d, str);
                if (conditionHandler != null) {
                    return conditionHandler;
                }
            } catch (Exception | LinkageError e2) {
                StringBuilder sbM8501r = AbstractC2834b.m8501r("getConditionHandler: tag=", str, ", registry=");
                sbM8501r.append(routineHandlerRegistry.getClass().getName());
                sbM8501r.append("; trying remaining registries/manual handlers");
                Log.m8645e("RoutineSdkImpl", sbM8501r.toString(), e2);
            }
        }
        return null;
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineSdk
    public ActionStatusManager getActionStatusManager() {
        if (this.f18075b == null) {
            this.f18075b = new ActionStatusManagerImpl();
        }
        return this.f18075b;
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineSdk
    public ConditionStatusManager getConditionStatusManager() {
        if (this.f18074a == null) {
            this.f18074a = new ConditionStatusManagerImpl();
        }
        return this.f18074a;
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineSdk
    public RoutineInfoManager getRoutineInfoManager() {
        if (this.f18076c == null) {
            this.f18076c = new RoutineInfoManagerImpl();
        }
        return this.f18076c;
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineSdk
    public long getRoutinesVersionCode(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(Constants.ROUTINE_PKG_NAME, 0).getLongVersionCode();
        } catch (PackageManager.NameNotFoundException e2) {
            Log.m8645e("RoutineSdkImpl", "getRoutinesVersionCode - PackageManager.NameNotFoundException", e2);
            return 0L;
        }
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineSdk
    public int getSdkVersionCode(Context context) {
        try {
            Bundle bundle = context.getPackageManager().getProviderInfo(new ComponentName(context.getPackageName(), RoutineSdkContentProvider.class.getName()), 128).metaData;
            if (bundle != null) {
                return bundle.getInt("com.samsung.android.sdk.routines.v3.version_code");
            }
            Log.m8644e("RoutineSdkImpl", "getSdkVersionCode - info.metaData is null ");
            return 0;
        } catch (PackageManager.NameNotFoundException e2) {
            Log.m8645e("RoutineSdkImpl", "getSdkVersionCode - PackageManager.NameNotFoundException", e2);
            return 0;
        }
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineSdk
    @Deprecated
    public void setActionHandler(String tag, RoutineActionHandler actionHandler) {
        Log.m8646i("RoutineSdkImpl", "setActionHandler - tag=" + tag + ", actionHandler=" + actionHandler);
        this.f18080g.set(tag, actionHandler);
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineSdk
    @Deprecated
    public void setConditionHandler(String tag, RoutineConditionHandler conditionHandler) {
        Log.m8646i("RoutineSdkImpl", "setConditionHandler - tag=" + tag + ", conditionHandler=" + conditionHandler);
        this.f18079f.set(tag, conditionHandler);
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineSdk
    @Deprecated
    public void setHandler(RoutineConditionHandler conditionHandler, RoutineActionHandler actionHandler) {
        Log.m8646i("RoutineSdkImpl", "setHandler - conditionHandler=" + conditionHandler + ", actionHandler=" + actionHandler);
        this.f18079f.setDefaultHandler(conditionHandler);
        this.f18080g.setDefaultHandler(actionHandler);
    }

    /* JADX INFO: renamed from: a */
    public final RoutineActionHandler m8650a(String str) {
        HandlerProvider handlerProvider = this.f18080g;
        Object obj = handlerProvider.f18071b.get(str);
        if (obj == null) {
            obj = handlerProvider.f18070a != null ? handlerProvider.f18070a : null;
        }
        RoutineActionHandler routineActionHandler = (RoutineActionHandler) obj;
        if (routineActionHandler != null) {
            return routineActionHandler;
        }
        for (RoutineHandlerRegistry routineHandlerRegistry : this.f18078e) {
            try {
                RoutineActionHandler actionHandler = routineHandlerRegistry.getActionHandler(this.f18077d, str);
                if (actionHandler != null) {
                    return actionHandler;
                }
            } catch (Exception | LinkageError e2) {
                StringBuilder sbM8501r = AbstractC2834b.m8501r("getActionHandler: tag=", str, ", registry=");
                sbM8501r.append(routineHandlerRegistry.getClass().getName());
                sbM8501r.append("; trying remaining registries/manual handlers");
                Log.m8645e("RoutineSdkImpl", sbM8501r.toString(), e2);
            }
        }
        return null;
    }
}
