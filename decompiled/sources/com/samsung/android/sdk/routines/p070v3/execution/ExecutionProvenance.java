package com.samsung.android.sdk.routines.p070v3.execution;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/execution/ExecutionProvenance;", "", "Companion", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ExecutionProvenance {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/execution/ExecutionProvenance$Companion;", "", "Lcom/samsung/android/sdk/routines/v3/execution/ExecutionProvenance;", "opaque", "()Lcom/samsung/android/sdk/routines/v3/execution/ExecutionProvenance;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final ExecutionProvenance opaque() {
            return new ExecutionProvenance(null);
        }
    }

    public ExecutionProvenance(DefaultConstructorMarker defaultConstructorMarker) {
    }

    public static final ExecutionProvenance opaque() {
        return INSTANCE.opaque();
    }
}
