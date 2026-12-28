package com.samsung.android.sdk.routines.p070v3.data;

/* JADX INFO: loaded from: classes2.dex */
public class ActionStatus {
    public static final String KEY_V2_INTENT_PARAM = "v2IntentParam";
    public static final String KEY_V2_IS_NEGATIVE = "v2IsNegative";

    /* JADX INFO: renamed from: a */
    public final long f17944a;

    /* JADX INFO: renamed from: b */
    public final boolean f17945b;

    /* JADX INFO: renamed from: c */
    public final String f17946c;

    /* JADX INFO: renamed from: d */
    public final ParameterValues f17947d;

    public ActionStatus(long j11, boolean z9, String str, ParameterValues parameterValues) {
        this.f17944a = j11;
        this.f17945b = z9;
        this.f17946c = str;
        this.f17947d = parameterValues;
    }

    public static ActionStatus newInstance(long instanceId, boolean isEnabled, String tag, ParameterValues parameterValues) {
        return new ActionStatus(instanceId, isEnabled, tag, parameterValues);
    }

    public long getInstanceId() {
        return this.f17944a;
    }

    public ParameterValues getParameterValues() {
        return this.f17947d;
    }

    public String getTag() {
        return this.f17946c;
    }

    public boolean isEnabled() {
        return this.f17945b;
    }
}
