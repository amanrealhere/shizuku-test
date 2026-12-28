package com.samsung.android.sdk.routines.p070v3.internal;

import android.content.Context;
import com.samsung.android.sdk.routines.p070v3.data.ParameterValues;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.samsung.android.sdk.routines.v3.internal.f */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2926f implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18105a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RoutineConditionHandler f18106b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f18107c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f18108d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ParameterValues f18109e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long f18110f;

    public /* synthetic */ C2926f(RoutineConditionHandler routineConditionHandler, Context context, String str, ParameterValues parameterValues, long j11, int i11) {
        this.f18105a = i11;
        this.f18106b = routineConditionHandler;
        this.f18107c = context;
        this.f18108d = str;
        this.f18109e = parameterValues;
        this.f18110f = j11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18105a) {
            case 0:
                return ConditionDispatcher.m8631c(this.f18106b, this.f18107c, this.f18108d, this.f18109e, this.f18110f, (ResumeCallback) obj);
            case 1:
                return ConditionDispatcher.m8624a(this.f18106b, this.f18107c, this.f18108d, this.f18109e, this.f18110f, (ResumeCallback) obj);
            default:
                return ConditionDispatcher.m8629b(this.f18106b, this.f18107c, this.f18108d, this.f18109e, this.f18110f, (ResumeCallback) obj);
        }
    }
}
