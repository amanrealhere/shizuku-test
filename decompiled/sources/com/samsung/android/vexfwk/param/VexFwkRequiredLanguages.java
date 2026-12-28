package com.samsung.android.vexfwk.param;

import com.samsung.android.vexfwk.imagetranslation.VexFwkLanguagePackInfo;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0006B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkRequiredLanguages;", "Ljava/util/LinkedList;", "Lcom/samsung/android/vexfwk/imagetranslation/VexFwkLanguagePackInfo;", "elements", "<init>", "(Ljava/util/LinkedList;)V", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkRequiredLanguages extends LinkedList<VexFwkLanguagePackInfo> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0017J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0017¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkRequiredLanguages$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseBuffer;", "Lcom/samsung/android/vexfwk/param/VexFwkRequiredLanguages;", "<init>", "()V", "fromBuffer", "buffer", "Ljava/nio/ByteBuffer;", "toBuffer", "value", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseBuffer<VexFwkRequiredLanguages> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public VexFwkRequiredLanguages fromBuffer(ByteBuffer buffer) {
            AbstractC6405j.m14278f(buffer, "buffer");
            LinkedList linkedList = new LinkedList();
            int i11 = buffer.getInt();
            for (int i12 = 0; i12 < i11; i12++) {
                byte[] bArr = new byte[buffer.getInt()];
                buffer.get(bArr);
                Charset UTF_8 = StandardCharsets.UTF_8;
                AbstractC6405j.m14277e(UTF_8, "UTF_8");
                linkedList.add(new VexFwkLanguagePackInfo(new String(bArr, UTF_8)));
            }
            return new VexFwkRequiredLanguages(linkedList);
        }

        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public ByteBuffer toBuffer(VexFwkRequiredLanguages value) {
            AbstractC6405j.m14278f(value, "value");
            Iterator<VexFwkLanguagePackInfo> it = value.iterator();
            int length = 0;
            while (it.hasNext()) {
                String languagePackCode = it.next().getLanguagePackCode();
                Charset charset = StandardCharsets.UTF_8;
                length += AbstractC8471a.m17564y(charset, "UTF_8", languagePackCode, charset, "getBytes(...)").length + 4;
            }
            ByteBuffer byteBufferPutInt = allocateBuffer(4 + length).order(ByteOrder.nativeOrder()).putInt(value.size());
            Iterator<VexFwkLanguagePackInfo> it2 = value.iterator();
            while (it2.hasNext()) {
                String languagePackCode2 = it2.next().getLanguagePackCode();
                Charset charset2 = StandardCharsets.UTF_8;
                byte[] bArrM17564y = AbstractC8471a.m17564y(charset2, "UTF_8", languagePackCode2, charset2, "getBytes(...)");
                byteBufferPutInt.putInt(bArrM17564y.length);
                byteBufferPutInt.put(bArrM17564y);
            }
            AbstractC6405j.m14277e(byteBufferPutInt, "apply(...)");
            return byteBufferPutInt;
        }
    }

    public VexFwkRequiredLanguages(LinkedList<VexFwkLanguagePackInfo> elements) {
        AbstractC6405j.m14278f(elements, "elements");
        addAll(elements);
    }

    public static VexFwkRequiredLanguages fromBuffer(ByteBuffer byteBuffer) {
        return INSTANCE.fromBuffer(byteBuffer);
    }

    public static ByteBuffer toBuffer(VexFwkRequiredLanguages vexFwkRequiredLanguages) {
        return INSTANCE.toBuffer(vexFwkRequiredLanguages);
    }

    public /* bridge */ boolean contains(VexFwkLanguagePackInfo vexFwkLanguagePackInfo) {
        return super.contains((Object) vexFwkLanguagePackInfo);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(VexFwkLanguagePackInfo vexFwkLanguagePackInfo) {
        return super.indexOf((Object) vexFwkLanguagePackInfo);
    }

    public /* bridge */ int lastIndexOf(VexFwkLanguagePackInfo vexFwkLanguagePackInfo) {
        return super.lastIndexOf((Object) vexFwkLanguagePackInfo);
    }

    @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final /* bridge */ VexFwkLanguagePackInfo remove(int i11) {
        return removeAt(i11);
    }

    public /* bridge */ VexFwkLanguagePackInfo removeAt(int i11) {
        return remove(i11);
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof VexFwkLanguagePackInfo) {
            return contains((VexFwkLanguagePackInfo) obj);
        }
        return false;
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof VexFwkLanguagePackInfo) {
            return indexOf((VexFwkLanguagePackInfo) obj);
        }
        return -1;
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof VexFwkLanguagePackInfo) {
            return lastIndexOf((VexFwkLanguagePackInfo) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(VexFwkLanguagePackInfo vexFwkLanguagePackInfo) {
        return super.remove((Object) vexFwkLanguagePackInfo);
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof VexFwkLanguagePackInfo) {
            return remove((VexFwkLanguagePackInfo) obj);
        }
        return false;
    }
}
