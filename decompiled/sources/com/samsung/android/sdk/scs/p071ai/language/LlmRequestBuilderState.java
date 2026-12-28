package com.samsung.android.sdk.scs.p071ai.language;

import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
final class LlmRequestBuilderState {
    Bundle llmTaskTypeInfo;
    Bundle requestTypeParameters;
    final ArrayList<String> inputTextList = new ArrayList<>();
    final ArrayList<LlmRequestParams.InputData> inputDataList = new ArrayList<>();
    final Bundle options = new Bundle();
}
