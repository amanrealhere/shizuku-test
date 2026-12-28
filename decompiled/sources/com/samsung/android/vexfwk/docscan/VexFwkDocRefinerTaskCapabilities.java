package com.samsung.android.vexfwk.docscan;

import android.util.Log;
import com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0003\u0010\u0007B\u0017\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\u0003\u0010\t¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/docscan/VexFwkDocRefinerTaskCapabilities;", "Ljava/util/LinkedList;", "Lcom/samsung/android/vexfwk/docscan/VexFwkDocRefineModes$Companion$TaskType;", "<init>", "()V", "capabilities", "", "([I)V", "", "(Ljava/util/List;)V", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkDocRefinerTaskCapabilities extends LinkedList<VexFwkDocRefineModes.Companion.TaskType> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkDocRefinerTaskCapabilities";

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002H\u0016R\u0018\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/docscan/VexFwkDocRefinerTaskCapabilities$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseBuffer;", "Lcom/samsung/android/vexfwk/docscan/VexFwkDocRefinerTaskCapabilities;", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "fromBuffer", "buffer", "Ljava/nio/ByteBuffer;", "toBuffer", "value", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseBuffer<VexFwkDocRefinerTaskCapabilities> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public VexFwkDocRefinerTaskCapabilities fromBuffer(ByteBuffer buffer) {
            AbstractC6405j.m14278f(buffer, "buffer");
            int i11 = buffer.getInt();
            if (buffer.remaining() != i11 * 4) {
                throw new IllegalStateException("Check failed.");
            }
            VexFwkDocRefinerTaskCapabilities vexFwkDocRefinerTaskCapabilities = new VexFwkDocRefinerTaskCapabilities();
            for (int i12 = 0; i12 < i11; i12++) {
                int i13 = buffer.getInt();
                VexFwkDocRefineModes.Companion.TaskType taskTypeFromIntOrNull = VexFwkDocRefineModes.Companion.TaskType.INSTANCE.fromIntOrNull(i13);
                if (taskTypeFromIntOrNull != null) {
                    vexFwkDocRefinerTaskCapabilities.add(taskTypeFromIntOrNull);
                } else {
                    Log.w(VexFwkDocRefinerTaskCapabilities.TAG, "Unknown TaskType value: " + i13 + ", skipping");
                }
            }
            return vexFwkDocRefinerTaskCapabilities;
        }

        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public ByteBuffer toBuffer(VexFwkDocRefinerTaskCapabilities value) {
            AbstractC6405j.m14278f(value, "value");
            ByteBuffer byteBufferAllocateBuffer = allocateBuffer((value.size() + 1) * 4);
            byteBufferAllocateBuffer.putInt(value.size());
            Iterator<VexFwkDocRefineModes.Companion.TaskType> it = value.iterator();
            while (it.hasNext()) {
                byteBufferAllocateBuffer.putInt(it.next().getValue());
            }
            return byteBufferAllocateBuffer;
        }
    }

    public VexFwkDocRefinerTaskCapabilities() {
    }

    public /* bridge */ boolean contains(VexFwkDocRefineModes.Companion.TaskType taskType) {
        return super.contains((Object) taskType);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(VexFwkDocRefineModes.Companion.TaskType taskType) {
        return super.indexOf((Object) taskType);
    }

    public /* bridge */ int lastIndexOf(VexFwkDocRefineModes.Companion.TaskType taskType) {
        return super.lastIndexOf((Object) taskType);
    }

    @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final /* bridge */ VexFwkDocRefineModes.Companion.TaskType remove(int i11) {
        return removeAt(i11);
    }

    public /* bridge */ VexFwkDocRefineModes.Companion.TaskType removeAt(int i11) {
        return remove(i11);
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ int size() {
        return getSize();
    }

    public VexFwkDocRefinerTaskCapabilities(int[] capabilities) {
        AbstractC6405j.m14278f(capabilities, "capabilities");
        for (int i11 : capabilities) {
            VexFwkDocRefineModes.Companion.TaskType taskTypeFromIntOrNull = VexFwkDocRefineModes.Companion.TaskType.INSTANCE.fromIntOrNull(i11);
            if (taskTypeFromIntOrNull != null) {
                add(taskTypeFromIntOrNull);
            } else {
                Log.w(TAG, "Unknown TaskType value: " + i11 + ", skipping");
            }
        }
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof VexFwkDocRefineModes.Companion.TaskType) {
            return contains((VexFwkDocRefineModes.Companion.TaskType) obj);
        }
        return false;
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof VexFwkDocRefineModes.Companion.TaskType) {
            return indexOf((VexFwkDocRefineModes.Companion.TaskType) obj);
        }
        return -1;
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof VexFwkDocRefineModes.Companion.TaskType) {
            return lastIndexOf((VexFwkDocRefineModes.Companion.TaskType) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(VexFwkDocRefineModes.Companion.TaskType taskType) {
        return super.remove((Object) taskType);
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof VexFwkDocRefineModes.Companion.TaskType) {
            return remove((VexFwkDocRefineModes.Companion.TaskType) obj);
        }
        return false;
    }

    public VexFwkDocRefinerTaskCapabilities(List<? extends VexFwkDocRefineModes.Companion.TaskType> capabilities) {
        AbstractC6405j.m14278f(capabilities, "capabilities");
        addAll(capabilities);
    }
}
