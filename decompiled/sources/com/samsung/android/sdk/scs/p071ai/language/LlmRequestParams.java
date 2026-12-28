package com.samsung.android.sdk.scs.p071ai.language;

import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public final class LlmRequestParams {
    private final ArrayList<InputData> inputDataList;
    private final ArrayList<String> inputTextList;
    private final Bundle llmTaskTypeInfo;
    private final Bundle options;
    private final Bundle requestTypeParameters;

    public static final class DuplicatedInputData {
        final ArrayList<String> mimeTypeList;
        final ArrayList<ParcelFileDescriptor> pfdList;

        public DuplicatedInputData(ArrayList<ParcelFileDescriptor> arrayList, ArrayList<String> arrayList2) {
            this.pfdList = arrayList;
            this.mimeTypeList = arrayList2;
        }
    }

    public static final class InputData {
        private final String mimeType;
        private final ParcelFileDescriptor parcelFileDescriptor;

        public InputData(ParcelFileDescriptor parcelFileDescriptor, String str) {
            Objects.requireNonNull(parcelFileDescriptor, "parcelFileDescriptor");
            this.parcelFileDescriptor = parcelFileDescriptor;
            Objects.requireNonNull(str, "mimeType");
            this.mimeType = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String getMimeType() {
            return this.mimeType;
        }

        public ParcelFileDescriptor dupParcelFileDescriptor() throws IOException {
            return ParcelFileDescriptor.dup(this.parcelFileDescriptor.getFileDescriptor());
        }
    }

    public LlmRequestParams(LlmRequestBuilderState llmRequestBuilderState) {
        this.inputTextList = new ArrayList<>(llmRequestBuilderState.inputTextList);
        this.inputDataList = new ArrayList<>(llmRequestBuilderState.inputDataList);
        this.options = new Bundle(llmRequestBuilderState.options);
        this.llmTaskTypeInfo = llmRequestBuilderState.llmTaskTypeInfo != null ? new Bundle(llmRequestBuilderState.llmTaskTypeInfo) : null;
        this.requestTypeParameters = llmRequestBuilderState.requestTypeParameters != null ? new Bundle(llmRequestBuilderState.requestTypeParameters) : null;
    }

    private Bundle buildBaseBundle() {
        Bundle bundle = new Bundle(this.options);
        bundle.putString("input_text", getInputText());
        bundle.putStringArrayList("input_text_list", new ArrayList<>(this.inputTextList));
        if (this.llmTaskTypeInfo != null) {
            bundle.putBundle("llm_task_type_info", new Bundle(this.llmTaskTypeInfo));
        }
        if (this.requestTypeParameters != null) {
            bundle.putBundle("request_type_parameters", new Bundle(this.requestTypeParameters));
        }
        return bundle;
    }

    private Bundle buildServiceRequestBundle() {
        Bundle bundleBuildBaseBundle = buildBaseBundle();
        if (this.inputDataList.isEmpty()) {
            return bundleBuildBaseBundle;
        }
        try {
            DuplicatedInputData duplicatedInputDataDuplicateInputData = duplicateInputData();
            bundleBuildBaseBundle.putParcelableArrayList("input_data_list", duplicatedInputDataDuplicateInputData.pfdList);
            bundleBuildBaseBundle.putStringArrayList("data_mime_type_list", duplicatedInputDataDuplicateInputData.mimeTypeList);
            return bundleBuildBaseBundle;
        } catch (IOException e2) {
            throw new IllegalStateException("Failed to duplicate input data file descriptors", e2);
        }
    }

    public static LlmClientRequestBuilder builder() {
        return new LlmClientRequestBuilder();
    }

    private static String bundleToString(Bundle bundle) {
        Set<String> setKeySet = bundle.keySet();
        if (setKeySet == null || setKeySet.isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder("{");
        boolean z9 = true;
        for (String str : setKeySet) {
            if (!z9) {
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
            sb2.append(str);
            sb2.append('=');
            sb2.append(bundle.get(str));
            z9 = false;
        }
        sb2.append('}');
        return sb2.toString();
    }

    private static void closeAll(List<ParcelFileDescriptor> list, IOException iOException) {
        Iterator<ParcelFileDescriptor> it = list.iterator();
        while (it.hasNext()) {
            try {
                it.next().close();
            } catch (IOException e2) {
                iOException.addSuppressed(e2);
            }
        }
    }

    public static void closeDataParcelFileDescriptors(Bundle bundle) {
        ArrayList<ParcelFileDescriptor> dataParcelFileDescriptorList;
        if (bundle == null || (dataParcelFileDescriptorList = getDataParcelFileDescriptorList(bundle)) == null) {
            return;
        }
        Iterator<ParcelFileDescriptor> it = dataParcelFileDescriptorList.iterator();
        while (it.hasNext()) {
            closeParcelFileDescriptor(it.next());
        }
    }

    private static void closeParcelFileDescriptor(ParcelFileDescriptor parcelFileDescriptor) {
        if (parcelFileDescriptor == null) {
            return;
        }
        try {
            parcelFileDescriptor.close();
        } catch (IOException unused) {
        }
    }

    private static ArrayList<ParcelFileDescriptor> getDataParcelFileDescriptorList(Bundle bundle) {
        return bundle.getParcelableArrayList("input_data_list", ParcelFileDescriptor.class);
    }

    private static ArrayList<ParcelFileDescriptor> getDataParcelFileDescriptorListLegacy(Bundle bundle) {
        return bundle.getParcelableArrayList("input_data_list");
    }

    public ServiceRequestBundle createServiceRequest() {
        return new ServiceRequestBundle(buildServiceRequestBundle());
    }

    public DuplicatedInputData duplicateInputData() throws IOException {
        ArrayList arrayList = new ArrayList(this.inputDataList.size());
        ArrayList arrayList2 = new ArrayList(this.inputDataList.size());
        for (InputData inputData : this.inputDataList) {
            try {
                arrayList.add(inputData.dupParcelFileDescriptor());
                arrayList2.add(inputData.getMimeType());
            } catch (IOException e2) {
                closeAll(arrayList, e2);
                throw e2;
            }
        }
        return new DuplicatedInputData(arrayList, arrayList2);
    }

    public List<String> getDataMimeTypeList() {
        ArrayList arrayList = new ArrayList();
        Iterator<InputData> it = this.inputDataList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getMimeType());
        }
        return arrayList;
    }

    public int getInputDataCount() {
        return this.inputDataList.size();
    }

    public String getInputText() {
        return this.inputTextList.isEmpty() ? "" : this.inputTextList.get(0);
    }

    public List<String> getInputTextList() {
        return new ArrayList(this.inputTextList);
    }

    public int getIntOption(String str, int i11) {
        return this.options.containsKey(str) ? this.options.getInt(str) : i11;
    }

    public Bundle getRequestTypeParameters() {
        return this.requestTypeParameters != null ? new Bundle(this.requestTypeParameters) : new Bundle();
    }

    public String getStringOption(String str) {
        String string = this.options.getString(str);
        if (string != null) {
            return string;
        }
        throw new IllegalStateException(AbstractC10177l0.m19441g(str, " is required"));
    }

    public boolean hasOption(String str) {
        return this.options.containsKey(str);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LlmRequestParams{inputTexts=");
        sb2.append(this.inputTextList);
        sb2.append(", inputDataCount=");
        sb2.append(this.inputDataList.size());
        sb2.append(", dataMimeTypes=");
        sb2.append(getDataMimeTypeList());
        sb2.append(", options=");
        sb2.append(bundleToString(this.options));
        sb2.append(", llmTaskTypeInfo=");
        Bundle bundle = this.llmTaskTypeInfo;
        sb2.append(bundle != null ? bundleToString(bundle) : "{}");
        sb2.append(", requestTypeParameters=");
        Bundle bundle2 = this.requestTypeParameters;
        return AbstractC8471a.m17550k(sb2, bundle2 != null ? bundleToString(bundle2) : "{}", '}');
    }

    public String getStringOption(String str, String str2) {
        String string = this.options.getString(str);
        return string != null ? string : str2;
    }
}
