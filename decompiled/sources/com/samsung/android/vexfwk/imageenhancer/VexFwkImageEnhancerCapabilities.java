package com.samsung.android.vexfwk.imageenhancer;

import com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\bB\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B\u0017\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\u0003\u0010\u0007¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/vexfwk/imageenhancer/VexFwkImageEnhancerCapabilities;", "Ljava/util/LinkedList;", "Lcom/samsung/android/vexfwk/imageenhancer/EnhanceType;", "<init>", "()V", "capabilities", "", "(Ljava/util/List;)V", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkImageEnhancerCapabilities extends LinkedList<EnhanceType> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/vexfwk/imageenhancer/VexFwkImageEnhancerCapabilities$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseBuffer;", "Lcom/samsung/android/vexfwk/imageenhancer/VexFwkImageEnhancerCapabilities;", "<init>", "()V", "fromBuffer", "buffer", "Ljava/nio/ByteBuffer;", "toBuffer", "value", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseBuffer<VexFwkImageEnhancerCapabilities> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public VexFwkImageEnhancerCapabilities fromBuffer(ByteBuffer buffer) {
            AbstractC6405j.m14278f(buffer, "buffer");
            int i11 = buffer.getInt();
            if (buffer.remaining() != i11 * 4) {
                throw new IllegalStateException("Check failed.");
            }
            VexFwkImageEnhancerCapabilities vexFwkImageEnhancerCapabilities = new VexFwkImageEnhancerCapabilities();
            for (int i12 = 0; i12 < i11; i12++) {
                EnhanceType enhanceTypeFromValue = EnhanceType.INSTANCE.fromValue(buffer.getInt());
                if (enhanceTypeFromValue != null) {
                    vexFwkImageEnhancerCapabilities.add(enhanceTypeFromValue);
                }
            }
            return vexFwkImageEnhancerCapabilities;
        }

        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public ByteBuffer toBuffer(VexFwkImageEnhancerCapabilities value) {
            AbstractC6405j.m14278f(value, "value");
            ByteBuffer byteBufferAllocateBuffer = allocateBuffer((value.size() + 1) * 4);
            byteBufferAllocateBuffer.putInt(value.size());
            Iterator<EnhanceType> it = value.iterator();
            while (it.hasNext()) {
                byteBufferAllocateBuffer.putInt(it.next().getValue());
            }
            return byteBufferAllocateBuffer;
        }
    }

    public VexFwkImageEnhancerCapabilities() {
    }

    public /* bridge */ boolean contains(EnhanceType enhanceType) {
        return super.contains((Object) enhanceType);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(EnhanceType enhanceType) {
        return super.indexOf((Object) enhanceType);
    }

    public /* bridge */ int lastIndexOf(EnhanceType enhanceType) {
        return super.lastIndexOf((Object) enhanceType);
    }

    @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final /* bridge */ EnhanceType remove(int i11) {
        return removeAt(i11);
    }

    public /* bridge */ EnhanceType removeAt(int i11) {
        return remove(i11);
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ int size() {
        return getSize();
    }

    public VexFwkImageEnhancerCapabilities(List<? extends EnhanceType> capabilities) {
        AbstractC6405j.m14278f(capabilities, "capabilities");
        addAll(capabilities);
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof EnhanceType) {
            return contains((EnhanceType) obj);
        }
        return false;
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof EnhanceType) {
            return indexOf((EnhanceType) obj);
        }
        return -1;
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof EnhanceType) {
            return lastIndexOf((EnhanceType) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(EnhanceType enhanceType) {
        return super.remove((Object) enhanceType);
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof EnhanceType) {
            return remove((EnhanceType) obj);
        }
        return false;
    }
}
