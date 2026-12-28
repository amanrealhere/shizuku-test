package com.samsung.android.vexfwk.param;

import android.graphics.PointF;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7332o;
import mu.AbstractC7337t;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u000fB\t\b\u0012¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB\u0017\b\u0016\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\f\u001a\u00020\u0000H\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkDocumentCorners;", "Ljava/util/LinkedList;", "Landroid/graphics/PointF;", "", "<init>", "()V", "array", "", "([F)V", "points", "", "([Landroid/graphics/PointF;)V", "clone", "toString", "", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkDocumentCorners extends LinkedList<PointF> implements Cloneable {
    private static final int BUFFER_SIZE = 32;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int FLOAT_COUNT = 8;
    private static final int POINTF_COUNT = 4;

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkDocumentCorners$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseBuffer;", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentCorners;", "<init>", "()V", "FLOAT_COUNT", "", "POINTF_COUNT", "BUFFER_SIZE", "fromBuffer", "buffer", "Ljava/nio/ByteBuffer;", "toBuffer", "value", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseBuffer<VexFwkDocumentCorners> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public VexFwkDocumentCorners fromBuffer(ByteBuffer buffer) {
            AbstractC6405j.m14278f(buffer, "buffer");
            if (buffer.capacity() != 32) {
                throw new IllegalStateException(AbstractC8471a.m17545f(buffer.capacity(), "buffer capacity must be 32. buffer capacity is ").toString());
            }
            VexFwkDocumentCorners vexFwkDocumentCorners = new VexFwkDocumentCorners((DefaultConstructorMarker) null);
            for (int i11 = 0; i11 < 4; i11++) {
                vexFwkDocumentCorners.add(new PointF(buffer.getFloat(), buffer.getFloat()));
            }
            return vexFwkDocumentCorners;
        }

        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public ByteBuffer toBuffer(VexFwkDocumentCorners value) {
            AbstractC6405j.m14278f(value, "value");
            ByteBuffer byteBufferAllocateBuffer = allocateBuffer(32);
            for (PointF pointF : value) {
                byteBufferAllocateBuffer.putFloat(pointF.x);
                byteBufferAllocateBuffer.putFloat(pointF.y);
            }
            return byteBufferAllocateBuffer;
        }
    }

    public /* synthetic */ VexFwkDocumentCorners(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public /* bridge */ boolean contains(PointF pointF) {
        return super.contains((Object) pointF);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(PointF pointF) {
        return super.indexOf((Object) pointF);
    }

    public /* bridge */ int lastIndexOf(PointF pointF) {
        return super.lastIndexOf((Object) pointF);
    }

    @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final /* bridge */ PointF remove(int i11) {
        return removeAt(i11);
    }

    public /* bridge */ PointF removeAt(int i11) {
        return remove(i11);
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return AbstractC7332o.m15727O(this, null, null, null, null, 63);
    }

    private VexFwkDocumentCorners() {
    }

    @Override // java.util.LinkedList
    public VexFwkDocumentCorners clone() {
        return new VexFwkDocumentCorners((PointF[]) toArray(new PointF[0]));
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof PointF) {
            return contains((PointF) obj);
        }
        return false;
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof PointF) {
            return indexOf((PointF) obj);
        }
        return -1;
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof PointF) {
            return lastIndexOf((PointF) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(PointF pointF) {
        return super.remove((Object) pointF);
    }

    public VexFwkDocumentCorners(float[] array) {
        AbstractC6405j.m14278f(array, "array");
        if (array.length != 8) {
            throw new IllegalStateException("Check failed.");
        }
        for (int i11 = 0; i11 < 4; i11++) {
            int i12 = i11 * 2;
            add(new PointF(array[i12], array[i12 + 1]));
        }
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof PointF) {
            return remove((PointF) obj);
        }
        return false;
    }

    public VexFwkDocumentCorners(PointF[] points) {
        AbstractC6405j.m14278f(points, "points");
        if (points.length == 4) {
            AbstractC7337t.m15789s(this, points);
            return;
        }
        throw new IllegalStateException("Check failed.");
    }
}
