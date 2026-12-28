package com.samsung.android.sdk.scs.p071ai.language;

import com.samsung.android.visual.p074ai.sdkcommon.image.ImageEditorConst;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J=\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013¨\u0006%"}, m14256d2 = {"Lcom/samsung/android/sdk/scs/ai/language/ExtractionMultiInputParams;", "", ImageEditorConst.KEY_PARAM_INPUT_TEXT, "", "dataList", "", "", "category", "Lcom/samsung/android/sdk/scs/ai/language/ExtractionCategory;", "dataMimeTypeList", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/samsung/android/sdk/scs/ai/language/ExtractionCategory;Ljava/util/List;)V", "getInputText", "()Ljava/lang/String;", "setInputText", "(Ljava/lang/String;)V", "getDataList", "()Ljava/util/List;", "setDataList", "(Ljava/util/List;)V", "getCategory", "()Lcom/samsung/android/sdk/scs/ai/language/ExtractionCategory;", "setCategory", "(Lcom/samsung/android/sdk/scs/ai/language/ExtractionCategory;)V", "getDataMimeTypeList", "setDataMimeTypeList", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "scs-ai-4.0.76_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class ExtractionMultiInputParams {
    private ExtractionCategory category;
    private List<byte[]> dataList;
    private List<String> dataMimeTypeList;
    private String inputText;

    public ExtractionMultiInputParams(String inputText, List<byte[]> dataList, ExtractionCategory category, List<String> dataMimeTypeList) {
        AbstractC6405j.m14278f(inputText, "inputText");
        AbstractC6405j.m14278f(dataList, "dataList");
        AbstractC6405j.m14278f(category, "category");
        AbstractC6405j.m14278f(dataMimeTypeList, "dataMimeTypeList");
        this.inputText = inputText;
        this.dataList = dataList;
        this.category = category;
        this.dataMimeTypeList = dataMimeTypeList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExtractionMultiInputParams copy$default(ExtractionMultiInputParams extractionMultiInputParams, String str, List list, ExtractionCategory extractionCategory, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = extractionMultiInputParams.inputText;
        }
        if ((i11 & 2) != 0) {
            list = extractionMultiInputParams.dataList;
        }
        if ((i11 & 4) != 0) {
            extractionCategory = extractionMultiInputParams.category;
        }
        if ((i11 & 8) != 0) {
            list2 = extractionMultiInputParams.dataMimeTypeList;
        }
        return extractionMultiInputParams.copy(str, list, extractionCategory, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInputText() {
        return this.inputText;
    }

    public final List<byte[]> component2() {
        return this.dataList;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ExtractionCategory getCategory() {
        return this.category;
    }

    public final List<String> component4() {
        return this.dataMimeTypeList;
    }

    public final ExtractionMultiInputParams copy(String inputText, List<byte[]> dataList, ExtractionCategory category, List<String> dataMimeTypeList) {
        AbstractC6405j.m14278f(inputText, "inputText");
        AbstractC6405j.m14278f(dataList, "dataList");
        AbstractC6405j.m14278f(category, "category");
        AbstractC6405j.m14278f(dataMimeTypeList, "dataMimeTypeList");
        return new ExtractionMultiInputParams(inputText, dataList, category, dataMimeTypeList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtractionMultiInputParams)) {
            return false;
        }
        ExtractionMultiInputParams extractionMultiInputParams = (ExtractionMultiInputParams) other;
        return AbstractC6405j.m14274b(this.inputText, extractionMultiInputParams.inputText) && AbstractC6405j.m14274b(this.dataList, extractionMultiInputParams.dataList) && this.category == extractionMultiInputParams.category && AbstractC6405j.m14274b(this.dataMimeTypeList, extractionMultiInputParams.dataMimeTypeList);
    }

    public final ExtractionCategory getCategory() {
        return this.category;
    }

    public final List<byte[]> getDataList() {
        return this.dataList;
    }

    public final List<String> getDataMimeTypeList() {
        return this.dataMimeTypeList;
    }

    public final String getInputText() {
        return this.inputText;
    }

    public int hashCode() {
        return this.dataMimeTypeList.hashCode() + ((this.category.hashCode() + AbstractC8471a.m17541b(this.inputText.hashCode() * 31, 31, this.dataList)) * 31);
    }

    public final void setCategory(ExtractionCategory extractionCategory) {
        AbstractC6405j.m14278f(extractionCategory, "<set-?>");
        this.category = extractionCategory;
    }

    public final void setDataList(List<byte[]> list) {
        AbstractC6405j.m14278f(list, "<set-?>");
        this.dataList = list;
    }

    public final void setDataMimeTypeList(List<String> list) {
        AbstractC6405j.m14278f(list, "<set-?>");
        this.dataMimeTypeList = list;
    }

    public final void setInputText(String str) {
        AbstractC6405j.m14278f(str, "<set-?>");
        this.inputText = str;
    }

    public String toString() {
        return "ExtractionMultiInputParams(inputText=" + this.inputText + ", dataList=" + this.dataList + ", category=" + this.category + ", dataMimeTypeList=" + this.dataMimeTypeList + ")";
    }

    public /* synthetic */ ExtractionMultiInputParams(String str, List list, ExtractionCategory extractionCategory, List list2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, list, extractionCategory, list2);
    }
}
