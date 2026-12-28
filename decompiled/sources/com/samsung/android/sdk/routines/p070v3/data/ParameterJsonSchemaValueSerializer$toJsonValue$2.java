package com.samsung.android.sdk.routines.p070v3.data;

import com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6403h;
import kotlin.jvm.internal.AbstractC6405j;
import sy.AbstractC9575m;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
final /* synthetic */ class ParameterJsonSchemaValueSerializer$toJsonValue$2 extends AbstractC6403h implements Function1 {
    public ParameterJsonSchemaValueSerializer$toJsonValue$2(ParameterJsonSchemaValueSerializer parameterJsonSchemaValueSerializer) {
        super(1, 0, ParameterJsonSchemaValueSerializer.class, parameterJsonSchemaValueSerializer, "toJsonValue", "toJsonValue(Lcom/samsung/android/sdk/routines/v3/data/parameter/type/Parameter;)Lkotlinx/serialization/json/JsonElement;");
    }

    @Override // kotlin.jvm.functions.Function1
    public final AbstractC9575m invoke(Parameter p3) {
        AbstractC6405j.m14278f(p3, "p0");
        return ParameterJsonSchemaValueSerializer.m8564a(p3);
    }
}
