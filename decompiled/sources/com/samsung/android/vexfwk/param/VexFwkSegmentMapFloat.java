package com.samsung.android.vexfwk.param;

import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkSegmentMapFloat;", "", "<init>", "()V", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkSegmentMapFloat {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int FLOAT_SIZE = 4;
    private static final int INT_SIZE = 4;

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u001c\u0010\f\u001a\u00020\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkSegmentMapFloat$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseBuffer;", "", "", "", "<init>", "()V", "INT_SIZE", "FLOAT_SIZE", "fromBuffer", "buffer", "Ljava/nio/ByteBuffer;", "toBuffer", "value", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseBuffer<Map<Integer, ? extends Float>> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public /* bridge */ /* synthetic */ ByteBuffer toBuffer(Map<Integer, ? extends Float> map) {
            return toBuffer2((Map<Integer, Float>) map);
        }

        private Companion() {
        }

        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public Map<Integer, ? extends Float> fromBuffer(ByteBuffer buffer) {
            AbstractC6405j.m14278f(buffer, "buffer");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (buffer.remaining() >= 8) {
                linkedHashMap.put(Integer.valueOf(buffer.getInt()), Float.valueOf(buffer.getFloat()));
            }
            return linkedHashMap;
        }

        /* JADX INFO: renamed from: toBuffer, reason: avoid collision after fix types in other method */
        public ByteBuffer toBuffer2(Map<Integer, Float> value) {
            AbstractC6405j.m14278f(value, "value");
            ByteBuffer byteBufferAllocateBuffer = allocateBuffer(value.size() * 8);
            for (Map.Entry<Integer, Float> entry : value.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                float fFloatValue = entry.getValue().floatValue();
                byteBufferAllocateBuffer.putInt(iIntValue);
                byteBufferAllocateBuffer.putFloat(fFloatValue);
            }
            return byteBufferAllocateBuffer;
        }
    }
}
