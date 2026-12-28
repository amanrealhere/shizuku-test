package com.samsung.android.sdk.routines.p070v3.internal;

import android.content.Context;
import com.samsung.android.sdk.routines.p070v3.data.ParameterValues;
import com.samsung.android.sdk.routines.p070v3.interfaces.RoutineActionHandler;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.samsung.android.sdk.routines.v3.internal.c */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2923c implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18093a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RoutineActionHandler f18094b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f18095c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f18096d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ParameterValues f18097e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long f18098f;

    public /* synthetic */ C2923c(RoutineActionHandler routineActionHandler, Context context, String str, ParameterValues parameterValues, long j11, int i11) {
        this.f18093a = i11;
        this.f18094b = routineActionHandler;
        this.f18095c = context;
        this.f18096d = str;
        this.f18097e = parameterValues;
        this.f18098f = j11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18093a) {
            case 0:
                return ActionDispatcher.m8601a(this.f18094b, this.f18095c, this.f18096d, this.f18097e, this.f18098f, (ResumeCallback) obj);
            case 1:
                return ActionDispatcher.m8612b(this.f18094b, this.f18095c, this.f18096d, this.f18097e, this.f18098f, (ResumeCallback) obj);
            case 2:
                return ActionDispatcher.m8619e(this.f18094b, this.f18095c, this.f18096d, this.f18097e, this.f18098f, (ResumeCallback) obj);
            case 3:
                return ActionDispatcher.m8617d(this.f18094b, this.f18095c, this.f18096d, this.f18097e, this.f18098f, (ResumeCallback) obj);
            default:
                return ActionDispatcher.m8615c(this.f18094b, this.f18095c, this.f18096d, this.f18097e, this.f18098f, (ResumeCallback) obj);
        }
    }
}
