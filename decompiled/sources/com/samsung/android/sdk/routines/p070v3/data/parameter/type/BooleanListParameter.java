package com.samsung.android.sdk.routines.p070v3.data.parameter.type;

import androidx.annotation.Keep;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.sdk.routines.p070v3.data.parameter.ParameterExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7333p;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(m14255d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0011\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\u0002\u0010\u000fJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u001a"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/BooleanListParameter;", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/ListParameter;", "parameters", "", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/BooleanParameter;", "<init>", "(Ljava/util/List;)V", "getParameters", "()Ljava/util/List;", "getType", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/ParameterType;", "isValid", "", "toBooleanArray", "", "()[Ljava/lang/Boolean;", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "Companion", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class BooleanListParameter implements ListParameter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<BooleanParameter> parameters;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/BooleanListParameter$Companion;", "", "", "", StateHandler.VALUES, "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/BooleanListParameter;", "from", "([Ljava/lang/Boolean;)Lcom/samsung/android/sdk/routines/v3/data/parameter/type/BooleanListParameter;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final BooleanListParameter from(Boolean[] values) {
            AbstractC6405j.m14278f(values, "values");
            ArrayList arrayList = new ArrayList(values.length);
            for (Boolean bool : values) {
                arrayList.add(new BooleanParameter(bool.booleanValue()));
            }
            return new BooleanListParameter(arrayList);
        }
    }

    public BooleanListParameter(List<BooleanParameter> parameters) {
        AbstractC6405j.m14278f(parameters, "parameters");
        this.parameters = parameters;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BooleanListParameter copy$default(BooleanListParameter booleanListParameter, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = booleanListParameter.parameters;
        }
        return booleanListParameter.copy(list);
    }

    public static final BooleanListParameter from(Boolean[] boolArr) {
        return INSTANCE.from(boolArr);
    }

    public final List<BooleanParameter> component1() {
        return this.parameters;
    }

    public final BooleanListParameter copy(List<BooleanParameter> parameters) {
        AbstractC6405j.m14278f(parameters, "parameters");
        return new BooleanListParameter(parameters);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BooleanListParameter) && AbstractC6405j.m14274b(this.parameters, ((BooleanListParameter) other).parameters);
    }

    @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.ListParameter
    public List<BooleanParameter> getParameters() {
        return this.parameters;
    }

    @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter
    public ParameterType getType() {
        return ParameterType.LIST_BOOLEAN;
    }

    public int hashCode() {
        return this.parameters.hashCode();
    }

    @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter
    public boolean isValid() {
        return ParameterExtKt.isValid(getParameters());
    }

    public final Boolean[] toBooleanArray() {
        List<BooleanParameter> parameters = getParameters();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(parameters, 10));
        Iterator<T> it = parameters.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(((BooleanParameter) it.next()).getValue()));
        }
        return (Boolean[]) arrayList.toArray(new Boolean[0]);
    }

    @Override // com.samsung.android.sdk.routines.p070v3.data.parameter.type.Parameter
    public String toJsonString() {
        return ListParameter.DefaultImpls.toJsonString(this);
    }

    public String toString() {
        return AbstractC8471a.m17551l(new StringBuilder("BooleanListParameter(parameters="), this.parameters, ')');
    }
}
