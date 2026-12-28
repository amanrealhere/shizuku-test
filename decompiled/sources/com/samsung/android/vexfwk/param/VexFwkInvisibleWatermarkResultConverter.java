package com.samsung.android.vexfwk.param;

import com.samsung.android.vexfwk.metadata.IVexFwkMetadataConverter;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkInvisibleWatermarkResultConverter;", "Lcom/samsung/android/vexfwk/metadata/IVexFwkMetadataConverter;", "Lcom/samsung/android/vexfwk/param/VexFwkInvisibleWatermarkResult;", "<init>", "()V", "from", "data", "", "to", "value", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkInvisibleWatermarkResultConverter implements IVexFwkMetadataConverter<VexFwkInvisibleWatermarkResult> {
    public static final VexFwkInvisibleWatermarkResultConverter INSTANCE = new VexFwkInvisibleWatermarkResultConverter();

    private VexFwkInvisibleWatermarkResultConverter() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.samsung.android.vexfwk.metadata.IVexFwkMetadataConverter
    public VexFwkInvisibleWatermarkResult from(byte[] data) {
        AbstractC6405j.m14278f(data, "data");
        return new VexFwkInvisibleWatermarkResult(((data.length == 0) || data[0] == 0) ? false : true);
    }

    @Override // com.samsung.android.vexfwk.metadata.IVexFwkMetadataConverter
    /* JADX INFO: renamed from: to, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public byte[] mo9746to(VexFwkInvisibleWatermarkResult value) {
        AbstractC6405j.m14278f(value, "value");
        return new byte[]{value.isWatermarkDetected()};
    }
}
