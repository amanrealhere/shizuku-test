package com.samsung.android.sdk.routines.p070v3.interfaces;

import android.content.Context;
import com.samsung.android.sdk.routines.p070v3.data.ConditionValidity;
import com.samsung.android.sdk.routines.p070v3.data.ErrorContents;
import com.samsung.android.sdk.routines.p070v3.data.ParameterValues;
import com.samsung.android.sdk.routines.p070v3.data.SatisfactionStatus;
import com.samsung.android.sdk.routines.p070v3.data.SupportStatus;
import com.samsung.android.sdk.routines.p070v3.data.parameter.enumeration.AvailableEnumeration;
import com.samsung.android.sdk.routines.p070v3.internal.Log;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J=\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ=\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019H\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ=\u0010!\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020 0\u0019H\u0016¢\u0006\u0004\b!\u0010\u001eJ/\u0010\"\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\"\u0010#J/\u0010$\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b$\u0010#J/\u0010(\u001a\u00020'2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b(\u0010)¨\u0006*"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/interfaces/UnifiedToolConditionAdapter;", "Lcom/samsung/android/sdk/routines/v3/interfaces/RoutineConditionHandler;", "Lcom/samsung/android/sdk/routines/v3/interfaces/EnumerationProvider;", "Lcom/samsung/android/sdk/routines/v3/interfaces/UnifiedToolHandler;", "handler", "", "notifyTag", "Lcom/samsung/android/sdk/routines/v3/interfaces/RoutineSdk;", "routineSdk", "<init>", "(Lcom/samsung/android/sdk/routines/v3/interfaces/UnifiedToolHandler;Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/interfaces/RoutineSdk;)V", "Landroid/content/Context;", "context", "tag", "parameterKey", "Lcom/samsung/android/sdk/routines/v3/data/parameter/enumeration/AvailableEnumeration;", "getAvailableEnumeration", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/samsung/android/sdk/routines/v3/data/parameter/enumeration/AvailableEnumeration;", "Lcom/samsung/android/sdk/routines/v3/data/SupportStatus;", "isSupported", "(Landroid/content/Context;Ljava/lang/String;)Lcom/samsung/android/sdk/routines/v3/data/SupportStatus;", "Lcom/samsung/android/sdk/routines/v3/data/ParameterValues;", "parameterValues", "", "instanceId", "Lcom/samsung/android/sdk/routines/v3/interfaces/ResponseCallback;", "Lcom/samsung/android/sdk/routines/v3/data/ConditionValidity;", "callback", "", "checkValidity", "(Landroid/content/Context;Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/data/ParameterValues;JLcom/samsung/android/sdk/routines/v3/interfaces/ResponseCallback;)V", "getParameterLabel", "Lcom/samsung/android/sdk/routines/v3/data/SatisfactionStatus;", "isSatisfied", "onEnabled", "(Landroid/content/Context;Ljava/lang/String;Lcom/samsung/android/sdk/routines/v3/data/ParameterValues;J)V", "onDisabled", "", "errorCode", "Lcom/samsung/android/sdk/routines/v3/data/ErrorContents;", "onRequestErrorDialogContents", "(Landroid/content/Context;Ljava/lang/String;IJ)Lcom/samsung/android/sdk/routines/v3/data/ErrorContents;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class UnifiedToolConditionAdapter implements RoutineConditionHandler, EnumerationProvider {

    /* JADX INFO: renamed from: a */
    public final UnifiedToolHandler f18025a;

    /* JADX INFO: renamed from: b */
    public final String f18026b;

    /* JADX INFO: renamed from: c */
    public final RoutineSdk f18027c;

    public UnifiedToolConditionAdapter(UnifiedToolHandler handler, String notifyTag, RoutineSdk routineSdk) {
        AbstractC6405j.m14278f(handler, "handler");
        AbstractC6405j.m14278f(notifyTag, "notifyTag");
        AbstractC6405j.m14278f(routineSdk, "routineSdk");
        this.f18025a = handler;
        this.f18026b = notifyTag;
        this.f18027c = routineSdk;
    }

    /* JADX INFO: renamed from: a */
    public static final Unit m8594a(UnifiedToolConditionAdapter unifiedToolConditionAdapter, Context context) {
        unifiedToolConditionAdapter.f18027c.getConditionStatusManager().notifyConditionChanged(context, unifiedToolConditionAdapter.f18026b);
        return Unit.f28134a;
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler
    public void checkValidity(Context context, String tag, ParameterValues parameterValues, long instanceId, ResponseCallback<ConditionValidity> callback) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(parameterValues, "parameterValues");
        AbstractC6405j.m14278f(callback, "callback");
        callback.setResponse(this.f18025a.checkNotifyValidity(context, parameterValues, instanceId));
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.EnumerationProvider
    public AvailableEnumeration getAvailableEnumeration(Context context, String tag, String parameterKey) {
        AvailableEnumeration availableEnumeration;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(parameterKey, "parameterKey");
        StringBuilder sb2 = new StringBuilder("getAvailableEnumeration: tag=");
        AbstractC0073a.m146B(sb2, tag, ", parameterKey=", parameterKey, ", handler=");
        sb2.append(this.f18025a.getClass().getName());
        sb2.append(", provider=");
        sb2.append(this.f18025a instanceof EnumerationProvider);
        Log.m8646i("UnifiedToolConditionAdapter", sb2.toString());
        Object obj = this.f18025a;
        EnumerationProvider enumerationProvider = obj instanceof EnumerationProvider ? (EnumerationProvider) obj : null;
        return (enumerationProvider == null || (availableEnumeration = enumerationProvider.getAvailableEnumeration(context, tag, parameterKey)) == null) ? new AvailableEnumeration((List) null, false, false, false, false, (String) null, 63, (DefaultConstructorMarker) null) : availableEnumeration;
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler
    public void getParameterLabel(Context context, String tag, ParameterValues parameterValues, long instanceId, ResponseCallback<String> callback) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(parameterValues, "parameterValues");
        AbstractC6405j.m14278f(callback, "callback");
        callback.setResponse(this.f18025a.getParameterLabel(context, parameterValues, instanceId));
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler
    public void isSatisfied(Context context, String tag, ParameterValues parameterValues, long instanceId, ResponseCallback<SatisfactionStatus> callback) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(parameterValues, "parameterValues");
        AbstractC6405j.m14278f(callback, "callback");
        callback.setResponse(this.f18025a.isSatisfied(context, parameterValues, instanceId));
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler
    public SupportStatus isSupported(Context context, String tag) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(tag, "tag");
        return this.f18025a.isSupported(context, UnifiedToolOperation.NOTIFY);
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler
    public void onDisabled(Context context, String tag, ParameterValues parameterValues, long instanceId) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(parameterValues, "parameterValues");
        this.f18025a.onConditionDisabled(context, parameterValues, instanceId);
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler
    public void onEnabled(final Context context, String tag, ParameterValues parameterValues, long instanceId) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(parameterValues, "parameterValues");
        this.f18025a.onConditionEnabled(context, parameterValues, instanceId, new Function0() { // from class: com.samsung.android.sdk.routines.v3.interfaces.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UnifiedToolConditionAdapter.m8594a(this.f18037a, context);
            }
        });
    }

    @Override // com.samsung.android.sdk.routines.p070v3.interfaces.RoutineConditionHandler
    public ErrorContents onRequestErrorDialogContents(Context context, String tag, int errorCode, long instanceId) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(tag, "tag");
        return this.f18025a.onRequestErrorDialogContents(context, errorCode, instanceId);
    }
}
