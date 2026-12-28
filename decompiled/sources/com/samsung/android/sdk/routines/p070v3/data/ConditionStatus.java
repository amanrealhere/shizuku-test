package com.samsung.android.sdk.routines.p070v3.data;

/* JADX INFO: loaded from: classes2.dex */
public class ConditionStatus {
    public static final String KEY_V2_INTENT_PARAM = "v2IntentParam";
    public static final String KEY_V2_IS_NEGATIVE = "v2IsNegative";

    /* JADX INFO: renamed from: a */
    public final long f17949a;

    /* JADX INFO: renamed from: b */
    public final boolean f17950b;

    /* JADX INFO: renamed from: c */
    public final String f17951c;

    /* JADX INFO: renamed from: d */
    public final ParameterValues f17952d;

    public ConditionStatus(long j11, boolean z9, String str, ParameterValues parameterValues) {
        this.f17949a = j11;
        this.f17950b = z9;
        this.f17951c = str;
        this.f17952d = parameterValues;
    }

    public static ConditionStatus newInstance(long instanceId, boolean isEnabled, String tag, ParameterValues parameterValues) {
        return new ConditionStatus(instanceId, isEnabled, tag, parameterValues);
    }

    public long getInstanceId() {
        return this.f17949a;
    }

    public ParameterValues getParameterValues() {
        return this.f17952d;
    }

    public String getTag() {
        return this.f17951c;
    }

    public boolean isEnabled() {
        return this.f17950b;
    }
}
