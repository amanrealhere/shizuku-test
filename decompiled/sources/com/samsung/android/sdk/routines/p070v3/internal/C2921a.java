package com.samsung.android.sdk.routines.p070v3.internal;

import android.content.Context;
import com.samsung.android.sdk.routines.p070v3.data.ParameterValues;
import com.samsung.android.sdk.routines.p070v3.execution.ExecutionSnapshot;
import com.samsung.android.sdk.routines.p070v3.interfaces.ActionResultCallback;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandler;
import com.samsung.android.sdk.routines.p070v3.interfaces.TypedRoutineActionHandler;

/* JADX INFO: renamed from: com.samsung.android.sdk.routines.v3.internal.a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2921a implements ActionDispatcher.ActionExecution {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18085a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RoutineActionHandler f18086b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f18087c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f18088d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f18089e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long f18090f;

    public /* synthetic */ C2921a(RoutineActionHandler routineActionHandler, Context context, String str, Object obj, long j11, int i11) {
        this.f18085a = i11;
        this.f18086b = routineActionHandler;
        this.f18087c = context;
        this.f18088d = str;
        this.f18089e = obj;
        this.f18090f = j11;
    }

    @Override // com.samsung.android.sdk.routines.v3.internal.ActionDispatcher.ActionExecution
    public final void execute(ActionResultCallback actionResultCallback) {
        switch (this.f18085a) {
            case 0:
                this.f18086b.onPerformReverseAction(this.f18087c, this.f18088d, (ParameterValues) this.f18089e, this.f18090f, actionResultCallback);
                break;
            case 1:
                this.f18086b.onPerformAction(this.f18087c, this.f18088d, (ParameterValues) this.f18089e, this.f18090f, actionResultCallback);
                break;
            default:
                ((TypedRoutineActionHandler) this.f18086b).onPerformAction(this.f18087c, this.f18088d, (ExecutionSnapshot) this.f18089e, this.f18090f, actionResultCallback);
                break;
        }
    }
}
