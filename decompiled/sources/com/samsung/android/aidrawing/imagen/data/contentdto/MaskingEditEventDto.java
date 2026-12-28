package com.samsung.android.aidrawing.imagen.data.contentdto;

import ad.InterfaceC0241b;
import com.samsung.android.aidrawing.imagen.data.param.EditParams;
import com.samsung.android.aidrawing.imagen.data.param.EditingInstance;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000e\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/data/contentdto/MaskingEditEventDto;", "", "", "Lcom/samsung/android/aidrawing/imagen/data/param/EditingInstance;", "a", "Ljava/util/List;", "getInstances", "()Ljava/util/List;", "instances", "Lcom/samsung/android/aidrawing/imagen/data/param/EditParams;", "b", "Lcom/samsung/android/aidrawing/imagen/data/param/EditParams;", "getParameters", "()Lcom/samsung/android/aidrawing/imagen/data/param/EditParams;", "parameters", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class MaskingEditEventDto {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("instances")
    private final List<EditingInstance> instances;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @InterfaceC0241b("parameters")
    private final EditParams parameters;

    public MaskingEditEventDto(List list, EditParams editParams) {
        this.instances = list;
        this.parameters = editParams;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaskingEditEventDto)) {
            return false;
        }
        MaskingEditEventDto maskingEditEventDto = (MaskingEditEventDto) obj;
        return AbstractC6405j.m14274b(this.instances, maskingEditEventDto.instances) && AbstractC6405j.m14274b(this.parameters, maskingEditEventDto.parameters);
    }

    public final int hashCode() {
        return this.parameters.hashCode() + (this.instances.hashCode() * 31);
    }

    public final String toString() {
        return "MaskingEditEventDto(instances=" + this.instances + ", parameters=" + this.parameters + ")";
    }
}
