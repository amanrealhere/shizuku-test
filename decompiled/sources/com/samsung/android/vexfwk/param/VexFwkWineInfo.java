package com.samsung.android.vexfwk.param;

import com.samsung.android.ocr.AbstractC2834b;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\tB\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B\u0017\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkWineInfo;", "Ljava/util/LinkedList;", "Lcom/samsung/android/vexfwk/param/VexFwkWineBoxInfo;", "<init>", "()V", "array", "(Ljava/util/LinkedList;)V", "toString", "", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkWineInfo extends LinkedList<VexFwkWineBoxInfo> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int WINE_ARRAY_SIZE = 4;
    private static final int WINE_MEMBERS_SIZE = 36;

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkWineInfo$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseBuffer;", "Lcom/samsung/android/vexfwk/param/VexFwkWineInfo;", "<init>", "()V", "WINE_MEMBERS_SIZE", "", "WINE_ARRAY_SIZE", "fromBuffer", "buffer", "Ljava/nio/ByteBuffer;", "toBuffer", "value", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseBuffer<VexFwkWineInfo> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public VexFwkWineInfo fromBuffer(ByteBuffer buffer) {
            AbstractC6405j.m14278f(buffer, "buffer");
            int i11 = buffer.getInt();
            if (i11 * 36 != buffer.remaining()) {
                throw new IllegalStateException("Check failed.");
            }
            VexFwkWineInfo vexFwkWineInfo = new VexFwkWineInfo();
            for (int i12 = 0; i12 < i11; i12++) {
                vexFwkWineInfo.add(new VexFwkWineBoxInfo(buffer.getInt(), buffer.getInt(), buffer.getInt(), buffer.getInt(), buffer.getFloat(), VexFwkWineBoxInfo.Tag.INSTANCE.toTag(buffer.getInt()), buffer.getInt(), buffer.getInt(), buffer.getInt()));
            }
            return vexFwkWineInfo;
        }

        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public ByteBuffer toBuffer(VexFwkWineInfo value) {
            AbstractC6405j.m14278f(value, "value");
            ByteBuffer byteBufferAllocateBuffer = allocateBuffer((value.size() * 36) + 4);
            byteBufferAllocateBuffer.putInt(value.size());
            for (VexFwkWineBoxInfo vexFwkWineBoxInfo : value) {
                byteBufferAllocateBuffer.putInt(vexFwkWineBoxInfo.getLeft());
                byteBufferAllocateBuffer.putInt(vexFwkWineBoxInfo.getTop());
                byteBufferAllocateBuffer.putInt(vexFwkWineBoxInfo.getRight());
                byteBufferAllocateBuffer.putInt(vexFwkWineBoxInfo.getBottom());
                byteBufferAllocateBuffer.putFloat(vexFwkWineBoxInfo.getScore());
                byteBufferAllocateBuffer.putInt(vexFwkWineBoxInfo.getTag().getValue());
                byteBufferAllocateBuffer.putInt(vexFwkWineBoxInfo.getHeight());
                byteBufferAllocateBuffer.putInt(vexFwkWineBoxInfo.getWidth());
                byteBufferAllocateBuffer.putInt(vexFwkWineBoxInfo.getTrackId());
            }
            return byteBufferAllocateBuffer;
        }
    }

    public VexFwkWineInfo() {
    }

    public /* bridge */ boolean contains(VexFwkWineBoxInfo vexFwkWineBoxInfo) {
        return super.contains((Object) vexFwkWineBoxInfo);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(VexFwkWineBoxInfo vexFwkWineBoxInfo) {
        return super.indexOf((Object) vexFwkWineBoxInfo);
    }

    public /* bridge */ int lastIndexOf(VexFwkWineBoxInfo vexFwkWineBoxInfo) {
        return super.lastIndexOf((Object) vexFwkWineBoxInfo);
    }

    @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final /* bridge */ VexFwkWineBoxInfo remove(int i11) {
        return removeAt(i11);
    }

    public /* bridge */ VexFwkWineBoxInfo removeAt(int i11) {
        return remove(i11);
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<VexFwkWineBoxInfo> it = iterator();
        AbstractC6405j.m14277e(it, "iterator(...)");
        while (it.hasNext()) {
            VexFwkWineBoxInfo next = it.next();
            AbstractC6405j.m14277e(next, "next(...)");
            VexFwkWineBoxInfo vexFwkWineBoxInfo = next;
            int left = vexFwkWineBoxInfo.getLeft();
            int top = vexFwkWineBoxInfo.getTop();
            int right = vexFwkWineBoxInfo.getRight();
            int bottom = vexFwkWineBoxInfo.getBottom();
            float score = vexFwkWineBoxInfo.getScore();
            int value = vexFwkWineBoxInfo.getTag().getValue();
            int height = vexFwkWineBoxInfo.getHeight();
            int width = vexFwkWineBoxInfo.getWidth();
            int trackId = vexFwkWineBoxInfo.getTrackId();
            StringBuilder sbM8502s = AbstractC2834b.m8502s("left: ", ", top: ", ", right: ", left, top);
            AbstractC6317a.m14178v(sbM8502s, right, ", bottom: ", bottom, ", score: ");
            sbM8502s.append(score);
            sbM8502s.append(", tag: ");
            sbM8502s.append(value);
            sbM8502s.append(", height: ");
            AbstractC6317a.m14178v(sbM8502s, height, ", width: ", width, ", trackId: ");
            sbM8502s.append(trackId);
            sbM8502s.append(" \n");
            sb2.append(sbM8502s.toString());
        }
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }

    public VexFwkWineInfo(LinkedList<VexFwkWineBoxInfo> array) {
        AbstractC6405j.m14278f(array, "array");
        addAll(array);
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof VexFwkWineBoxInfo) {
            return contains((VexFwkWineBoxInfo) obj);
        }
        return false;
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof VexFwkWineBoxInfo) {
            return indexOf((VexFwkWineBoxInfo) obj);
        }
        return -1;
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof VexFwkWineBoxInfo) {
            return lastIndexOf((VexFwkWineBoxInfo) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(VexFwkWineBoxInfo vexFwkWineBoxInfo) {
        return super.remove((Object) vexFwkWineBoxInfo);
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof VexFwkWineBoxInfo) {
            return remove((VexFwkWineBoxInfo) obj);
        }
        return false;
    }
}
