package com.samsung.android.sdk.routines.p070v3.execution;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u0000 \u001e*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\u001eB\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001f"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/execution/ExecutionParameterSpec;", "", "T", "Lcom/samsung/android/sdk/routines/v3/execution/ExecutionParameterKey;", "key", "", "required", "<init>", "(Lcom/samsung/android/sdk/routines/v3/execution/ExecutionParameterKey;Z)V", "component1", "()Lcom/samsung/android/sdk/routines/v3/execution/ExecutionParameterKey;", "component2", "()Z", "copy", "(Lcom/samsung/android/sdk/routines/v3/execution/ExecutionParameterKey;Z)Lcom/samsung/android/sdk/routines/v3/execution/ExecutionParameterSpec;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/samsung/android/sdk/routines/v3/execution/ExecutionParameterKey;", "getKey", "b", "Z", "getRequired", "Companion", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class ExecutionParameterSpec<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ExecutionParameterKey key;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean required;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001J-\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\b\b\u0001\u0010\u0002*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\b\b\u0001\u0010\u0002*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0007¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/execution/ExecutionParameterSpec$Companion;", "", "T", "Lcom/samsung/android/sdk/routines/v3/execution/ExecutionParameterKey;", "key", "Lcom/samsung/android/sdk/routines/v3/execution/ExecutionParameterSpec;", "required", "(Lcom/samsung/android/sdk/routines/v3/execution/ExecutionParameterKey;)Lcom/samsung/android/sdk/routines/v3/execution/ExecutionParameterSpec;", "optional", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final <T> ExecutionParameterSpec<T> optional(ExecutionParameterKey<T> key) {
            AbstractC6405j.m14278f(key, "key");
            return new ExecutionParameterSpec<>(key, false);
        }

        public final <T> ExecutionParameterSpec<T> required(ExecutionParameterKey<T> key) {
            AbstractC6405j.m14278f(key, "key");
            return new ExecutionParameterSpec<>(key, true);
        }
    }

    public ExecutionParameterSpec(ExecutionParameterKey<T> key, boolean z9) {
        AbstractC6405j.m14278f(key, "key");
        this.key = key;
        this.required = z9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExecutionParameterSpec copy$default(ExecutionParameterSpec executionParameterSpec, ExecutionParameterKey executionParameterKey, boolean z9, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            executionParameterKey = executionParameterSpec.key;
        }
        if ((i11 & 2) != 0) {
            z9 = executionParameterSpec.required;
        }
        return executionParameterSpec.copy(executionParameterKey, z9);
    }

    public static final <T> ExecutionParameterSpec<T> optional(ExecutionParameterKey<T> executionParameterKey) {
        return INSTANCE.optional(executionParameterKey);
    }

    public static final <T> ExecutionParameterSpec<T> required(ExecutionParameterKey<T> executionParameterKey) {
        return INSTANCE.required(executionParameterKey);
    }

    public final ExecutionParameterKey<T> component1() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getRequired() {
        return this.required;
    }

    public final ExecutionParameterSpec<T> copy(ExecutionParameterKey<T> key, boolean required) {
        AbstractC6405j.m14278f(key, "key");
        return new ExecutionParameterSpec<>(key, required);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExecutionParameterSpec)) {
            return false;
        }
        ExecutionParameterSpec executionParameterSpec = (ExecutionParameterSpec) other;
        return AbstractC6405j.m14274b(this.key, executionParameterSpec.key) && this.required == executionParameterSpec.required;
    }

    public final ExecutionParameterKey<T> getKey() {
        return this.key;
    }

    public final boolean getRequired() {
        return this.required;
    }

    public int hashCode() {
        return Boolean.hashCode(this.required) + (this.key.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ExecutionParameterSpec(key=");
        sb2.append(this.key);
        sb2.append(", required=");
        return AbstractC2834b.m8497n(sb2, this.required, ')');
    }
}
