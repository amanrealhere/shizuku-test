package com.samsung.android.sdk.scs.p071ai.language;

import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import com.samsung.android.sdk.scs.p071ai.language.BaseLlmRequestBuilder;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseLlmRequestBuilder<T extends BaseLlmRequestBuilder<T>> {
    private final LlmRequestBuilderState state = new LlmRequestBuilderState();

    public LlmRequestParams build() {
        validate();
        return new LlmRequestParams(this.state);
    }

    public final boolean hasNonBlankStringOption(String str) {
        String string = this.state.options.getString(str);
        return (string == null || string.trim().isEmpty()) ? false : true;
    }

    public final boolean hasOption(String str) {
        return this.state.options.containsKey(str);
    }

    public final boolean hasRequestTypeParameter(String str) {
        Bundle bundle = this.state.requestTypeParameters;
        return bundle != null && bundle.containsKey(str);
    }

    public final void putIntOption(String str, int i11) {
        this.state.options.putInt(str, i11);
    }

    public final T putRequestTypeParameter(String str, String str2) {
        Objects.requireNonNull(str, "key");
        Objects.requireNonNull(str2, "value");
        LlmRequestBuilderState llmRequestBuilderState = this.state;
        if (llmRequestBuilderState.requestTypeParameters == null) {
            llmRequestBuilderState.requestTypeParameters = new Bundle();
        }
        this.state.requestTypeParameters.putString(str, str2);
        return (T) self();
    }

    public final void putStringOption(String str, String str2) {
        this.state.options.putString(str, str2);
    }

    public T putTaskTypeInfo(String str, String str2) {
        Objects.requireNonNull(str, "key");
        Objects.requireNonNull(str2, "value");
        LlmRequestBuilderState llmRequestBuilderState = this.state;
        if (llmRequestBuilderState.llmTaskTypeInfo == null) {
            llmRequestBuilderState.llmTaskTypeInfo = new Bundle();
        }
        this.state.llmTaskTypeInfo.putString(str, str2);
        return (T) self();
    }

    public final void requireOption(String str, String str2) {
        if (!this.state.options.containsKey(str)) {
            throw new IllegalStateException(str2);
        }
    }

    public final void requireRequestTypeParameter(String str, String str2) {
        if (!hasRequestTypeParameter(str)) {
            throw new IllegalStateException(str2);
        }
    }

    public abstract T self();

    public T setData(ParcelFileDescriptor parcelFileDescriptor, String str) {
        this.state.inputDataList.clear();
        this.state.inputDataList.add(new LlmRequestParams.InputData(parcelFileDescriptor, str));
        return (T) self();
    }

    public T setInputText(String str) {
        this.state.inputTextList.clear();
        this.state.inputTextList.add(str);
        return (T) self();
    }

    public T setTaskName(String str) {
        putStringOption("llm_task_name", str);
        return (T) self();
    }

    public void validate() {
    }
}
