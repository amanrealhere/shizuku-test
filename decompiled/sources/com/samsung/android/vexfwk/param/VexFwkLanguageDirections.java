package com.samsung.android.vexfwk.param;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0006B\u0017\b\u0016\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkLanguageDirections;", "Ljava/util/LinkedList;", "Lcom/samsung/android/vexfwk/param/VexFwkLanguageDirection;", "elements", "<init>", "(Ljava/util/LinkedList;)V", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkLanguageDirections extends LinkedList<VexFwkLanguageDirection> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0017J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0017¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkLanguageDirections$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseBuffer;", "Lcom/samsung/android/vexfwk/param/VexFwkLanguageDirections;", "<init>", "()V", "fromBuffer", "buffer", "Ljava/nio/ByteBuffer;", "toBuffer", "value", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseBuffer<VexFwkLanguageDirections> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public VexFwkLanguageDirections fromBuffer(ByteBuffer buffer) {
            AbstractC6405j.m14278f(buffer, "buffer");
            LinkedList linkedList = new LinkedList();
            int i11 = buffer.getInt();
            for (int i12 = 0; i12 < i11; i12++) {
                byte[] bArr = new byte[buffer.getInt()];
                buffer.get(bArr);
                Charset UTF_8 = StandardCharsets.UTF_8;
                AbstractC6405j.m14277e(UTF_8, "UTF_8");
                String str = new String(bArr, UTF_8);
                byte[] bArr2 = new byte[buffer.getInt()];
                buffer.get(bArr2);
                linkedList.add(new VexFwkLanguageDirection(str, new String(bArr2, UTF_8)));
            }
            return new VexFwkLanguageDirections(linkedList);
        }

        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public ByteBuffer toBuffer(VexFwkLanguageDirections value) {
            AbstractC6405j.m14278f(value, "value");
            int length = 0;
            for (VexFwkLanguageDirection vexFwkLanguageDirection : value) {
                String from = vexFwkLanguageDirection.getFrom();
                Charset UTF_8 = StandardCharsets.UTF_8;
                int length2 = AbstractC8471a.m17564y(UTF_8, "UTF_8", from, UTF_8, "getBytes(...)").length + 8;
                String to = vexFwkLanguageDirection.getTo();
                AbstractC6405j.m14277e(UTF_8, "UTF_8");
                byte[] bytes = to.getBytes(UTF_8);
                AbstractC6405j.m14277e(bytes, "getBytes(...)");
                length += length2 + bytes.length;
            }
            ByteBuffer byteBufferPutInt = allocateBuffer(4 + length).order(ByteOrder.nativeOrder()).putInt(value.size());
            for (VexFwkLanguageDirection vexFwkLanguageDirection2 : value) {
                String from2 = vexFwkLanguageDirection2.getFrom();
                Charset UTF_9 = StandardCharsets.UTF_8;
                byte[] bArrM17564y = AbstractC8471a.m17564y(UTF_9, "UTF_8", from2, UTF_9, "getBytes(...)");
                String to2 = vexFwkLanguageDirection2.getTo();
                AbstractC6405j.m14277e(UTF_9, "UTF_8");
                byte[] bytes2 = to2.getBytes(UTF_9);
                AbstractC6405j.m14277e(bytes2, "getBytes(...)");
                byteBufferPutInt.putInt(bArrM17564y.length);
                byteBufferPutInt.put(bArrM17564y);
                byteBufferPutInt.putInt(bytes2.length);
                byteBufferPutInt.put(bytes2);
            }
            AbstractC6405j.m14277e(byteBufferPutInt, "apply(...)");
            return byteBufferPutInt;
        }
    }

    public VexFwkLanguageDirections(LinkedList<VexFwkLanguageDirection> elements) {
        AbstractC6405j.m14278f(elements, "elements");
        addAll(elements);
    }

    public static VexFwkLanguageDirections fromBuffer(ByteBuffer byteBuffer) {
        return INSTANCE.fromBuffer(byteBuffer);
    }

    public static ByteBuffer toBuffer(VexFwkLanguageDirections vexFwkLanguageDirections) {
        return INSTANCE.toBuffer(vexFwkLanguageDirections);
    }

    public /* bridge */ boolean contains(VexFwkLanguageDirection vexFwkLanguageDirection) {
        return super.contains((Object) vexFwkLanguageDirection);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(VexFwkLanguageDirection vexFwkLanguageDirection) {
        return super.indexOf((Object) vexFwkLanguageDirection);
    }

    public /* bridge */ int lastIndexOf(VexFwkLanguageDirection vexFwkLanguageDirection) {
        return super.lastIndexOf((Object) vexFwkLanguageDirection);
    }

    @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final /* bridge */ VexFwkLanguageDirection remove(int i11) {
        return removeAt(i11);
    }

    public /* bridge */ VexFwkLanguageDirection removeAt(int i11) {
        return remove(i11);
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof VexFwkLanguageDirection) {
            return contains((VexFwkLanguageDirection) obj);
        }
        return false;
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof VexFwkLanguageDirection) {
            return indexOf((VexFwkLanguageDirection) obj);
        }
        return -1;
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof VexFwkLanguageDirection) {
            return lastIndexOf((VexFwkLanguageDirection) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(VexFwkLanguageDirection vexFwkLanguageDirection) {
        return super.remove((Object) vexFwkLanguageDirection);
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof VexFwkLanguageDirection) {
            return remove((VexFwkLanguageDirection) obj);
        }
        return false;
    }
}
