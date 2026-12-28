package com.samsung.android.sdk.routines.p070v3.data.parameter.type;

import com.samsung.android.sdk.routines.p070v3.data.parameter.ParameterField;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/StructuredParameter;", "", "getExtractableFields", "", "Lcom/samsung/android/sdk/routines/v3/data/parameter/ParameterField;", "extractField", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Parameter;", "parameter", "nameId", "", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public interface StructuredParameter {
    Parameter extractField(Parameter parameter, String nameId);

    List<ParameterField> getExtractableFields();
}
