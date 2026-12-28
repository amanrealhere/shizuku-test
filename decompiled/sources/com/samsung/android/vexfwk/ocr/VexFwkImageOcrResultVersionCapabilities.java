package com.samsung.android.vexfwk.ocr;

import com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7332o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrResultVersionCapabilities;", "", "<init>", "()V", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkImageOcrResultVersionCapabilities {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrResultVersionCapabilities$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseBuffer;", "", "Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrResultVersion;", "<init>", "()V", "fromBuffer", "buffer", "Ljava/nio/ByteBuffer;", "toBuffer", "value", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseBuffer<List<? extends VexFwkImageOcrResultVersion>> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public List<? extends VexFwkImageOcrResultVersion> fromBuffer(ByteBuffer buffer) {
            AbstractC6405j.m14278f(buffer, "buffer");
            int i11 = buffer.getInt();
            if (buffer.remaining() != i11 * 4) {
                throw new IllegalStateException("Check failed.");
            }
            ArrayList arrayList = new ArrayList(i11);
            for (int i12 = 0; i12 < i11; i12++) {
                arrayList.add(Integer.valueOf(buffer.getInt()));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                VexFwkImageOcrResultVersion vexFwkImageOcrResultVersion = (VexFwkImageOcrResultVersion) AbstractC7332o.m15723K(((Number) it.next()).intValue(), VexFwkImageOcrResultVersion.getEntries());
                if (vexFwkImageOcrResultVersion != null) {
                    arrayList2.add(vexFwkImageOcrResultVersion);
                }
            }
            return arrayList2;
        }

        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public ByteBuffer toBuffer(List<? extends VexFwkImageOcrResultVersion> value) {
            AbstractC6405j.m14278f(value, "value");
            ByteBuffer byteBufferAllocateBuffer = allocateBuffer((value.size() + 1) * 4);
            byteBufferAllocateBuffer.putInt(value.size());
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                byteBufferAllocateBuffer.putInt(((VexFwkImageOcrResultVersion) it.next()).ordinal());
            }
            return byteBufferAllocateBuffer;
        }
    }
}
