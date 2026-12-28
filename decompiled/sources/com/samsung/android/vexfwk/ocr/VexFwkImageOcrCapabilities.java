package com.samsung.android.vexfwk.ocr;

import com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000bB\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0003\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\bB\u0017\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\t¢\u0006\u0004\b\u0003\u0010\n¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrCapabilities;", "Ljava/util/LinkedList;", "Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrCapabilityType;", "<init>", "()V", "capabilities", "", "([I)V", "(Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrCapabilityType;)V", "", "(Ljava/util/List;)V", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkImageOcrCapabilities extends LinkedList<VexFwkImageOcrCapabilityType> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrCapabilities$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseBuffer;", "Lcom/samsung/android/vexfwk/ocr/VexFwkImageOcrCapabilities;", "<init>", "()V", "fromBuffer", "buffer", "Ljava/nio/ByteBuffer;", "toBuffer", "value", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseBuffer<VexFwkImageOcrCapabilities> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public VexFwkImageOcrCapabilities fromBuffer(ByteBuffer buffer) {
            AbstractC6405j.m14278f(buffer, "buffer");
            int i11 = buffer.getInt();
            if (buffer.remaining() != i11 * 4) {
                throw new IllegalStateException("Check failed.");
            }
            VexFwkImageOcrCapabilities vexFwkImageOcrCapabilities = new VexFwkImageOcrCapabilities();
            for (int i12 = 0; i12 < i11; i12++) {
                vexFwkImageOcrCapabilities.add(VexFwkImageOcrCapabilityType.INSTANCE.fromInt(buffer.getInt()));
            }
            return vexFwkImageOcrCapabilities;
        }

        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public ByteBuffer toBuffer(VexFwkImageOcrCapabilities value) {
            AbstractC6405j.m14278f(value, "value");
            ByteBuffer byteBufferAllocateBuffer = allocateBuffer((value.size() + 1) * 4);
            byteBufferAllocateBuffer.putInt(value.size());
            Iterator<VexFwkImageOcrCapabilityType> it = value.iterator();
            while (it.hasNext()) {
                byteBufferAllocateBuffer.putInt(it.next().getValue());
            }
            return byteBufferAllocateBuffer;
        }
    }

    public VexFwkImageOcrCapabilities() {
    }

    public /* bridge */ boolean contains(VexFwkImageOcrCapabilityType vexFwkImageOcrCapabilityType) {
        return super.contains((Object) vexFwkImageOcrCapabilityType);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(VexFwkImageOcrCapabilityType vexFwkImageOcrCapabilityType) {
        return super.indexOf((Object) vexFwkImageOcrCapabilityType);
    }

    public /* bridge */ int lastIndexOf(VexFwkImageOcrCapabilityType vexFwkImageOcrCapabilityType) {
        return super.lastIndexOf((Object) vexFwkImageOcrCapabilityType);
    }

    @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final /* bridge */ VexFwkImageOcrCapabilityType remove(int i11) {
        return removeAt(i11);
    }

    public /* bridge */ VexFwkImageOcrCapabilityType removeAt(int i11) {
        return remove(i11);
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ int size() {
        return getSize();
    }

    public VexFwkImageOcrCapabilities(int[] capabilities) {
        AbstractC6405j.m14278f(capabilities, "capabilities");
        for (int i11 : capabilities) {
            add(VexFwkImageOcrCapabilityType.INSTANCE.fromInt(i11));
        }
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof VexFwkImageOcrCapabilityType) {
            return contains((VexFwkImageOcrCapabilityType) obj);
        }
        return false;
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof VexFwkImageOcrCapabilityType) {
            return indexOf((VexFwkImageOcrCapabilityType) obj);
        }
        return -1;
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof VexFwkImageOcrCapabilityType) {
            return lastIndexOf((VexFwkImageOcrCapabilityType) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(VexFwkImageOcrCapabilityType vexFwkImageOcrCapabilityType) {
        return super.remove((Object) vexFwkImageOcrCapabilityType);
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof VexFwkImageOcrCapabilityType) {
            return remove((VexFwkImageOcrCapabilityType) obj);
        }
        return false;
    }

    public VexFwkImageOcrCapabilities(VexFwkImageOcrCapabilityType capabilities) {
        AbstractC6405j.m14278f(capabilities, "capabilities");
        add(capabilities);
    }

    public VexFwkImageOcrCapabilities(List<? extends VexFwkImageOcrCapabilityType> capabilities) {
        AbstractC6405j.m14278f(capabilities, "capabilities");
        addAll(capabilities);
    }
}
