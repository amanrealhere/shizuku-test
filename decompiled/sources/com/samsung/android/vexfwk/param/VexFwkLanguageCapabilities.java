package com.samsung.android.vexfwk.param;

import com.samsung.android.vexfwk.imagetranslation.VexFwkAvailableLanguage;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7333p;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0006B\u0017\b\u0016\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkLanguageCapabilities;", "Ljava/util/LinkedList;", "Lcom/samsung/android/vexfwk/imagetranslation/VexFwkAvailableLanguage;", "elements", "<init>", "(Ljava/util/LinkedList;)V", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkLanguageCapabilities extends LinkedList<VexFwkAvailableLanguage> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0017J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0017¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkLanguageCapabilities$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseBuffer;", "Lcom/samsung/android/vexfwk/param/VexFwkLanguageCapabilities;", "<init>", "()V", "fromBuffer", "buffer", "Ljava/nio/ByteBuffer;", "toBuffer", "value", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseBuffer<VexFwkLanguageCapabilities> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public VexFwkLanguageCapabilities fromBuffer(ByteBuffer buffer) {
            AbstractC6405j.m14278f(buffer, "buffer");
            LinkedList linkedList = new LinkedList();
            int i11 = buffer.getInt();
            for (int i12 = 0; i12 < i11; i12++) {
                byte[] bArr = new byte[buffer.getInt()];
                buffer.get(bArr);
                Charset UTF_8 = StandardCharsets.UTF_8;
                AbstractC6405j.m14277e(UTF_8, "UTF_8");
                String str = new String(bArr, UTF_8);
                boolean z9 = true;
                if (buffer.get() != 1) {
                    z9 = false;
                }
                linkedList.add(new VexFwkAvailableLanguage(str, z9));
            }
            return new VexFwkLanguageCapabilities(linkedList);
        }

        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public ByteBuffer toBuffer(VexFwkLanguageCapabilities value) {
            AbstractC6405j.m14278f(value, "value");
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(value, 10));
            Iterator<VexFwkAvailableLanguage> it = value.iterator();
            while (it.hasNext()) {
                String lang = it.next().getLang();
                Charset charset = StandardCharsets.UTF_8;
                arrayList.add(Integer.valueOf(AbstractC8471a.m17564y(charset, "UTF_8", lang, charset, "getBytes(...)").length + 5));
            }
            Iterator it2 = arrayList.iterator();
            int iIntValue = 0;
            while (it2.hasNext()) {
                iIntValue += ((Number) it2.next()).intValue();
            }
            ByteBuffer byteBufferPutInt = allocateBuffer(4 + iIntValue).order(ByteOrder.nativeOrder()).putInt(value.size());
            for (VexFwkAvailableLanguage vexFwkAvailableLanguage : value) {
                String lang2 = vexFwkAvailableLanguage.getLang();
                Charset UTF_8 = StandardCharsets.UTF_8;
                byteBufferPutInt.putInt(AbstractC8471a.m17564y(UTF_8, "UTF_8", lang2, UTF_8, "getBytes(...)").length);
                String lang3 = vexFwkAvailableLanguage.getLang();
                AbstractC6405j.m14277e(UTF_8, "UTF_8");
                byte[] bytes = lang3.getBytes(UTF_8);
                AbstractC6405j.m14277e(bytes, "getBytes(...)");
                byteBufferPutInt.put(bytes);
                byteBufferPutInt.put(vexFwkAvailableLanguage.getDownloadRequired() ? (byte) 1 : (byte) 0);
            }
            AbstractC6405j.m14277e(byteBufferPutInt, "apply(...)");
            return byteBufferPutInt;
        }
    }

    public VexFwkLanguageCapabilities(LinkedList<VexFwkAvailableLanguage> elements) {
        AbstractC6405j.m14278f(elements, "elements");
        addAll(elements);
    }

    public static VexFwkLanguageCapabilities fromBuffer(ByteBuffer byteBuffer) {
        return INSTANCE.fromBuffer(byteBuffer);
    }

    public static ByteBuffer toBuffer(VexFwkLanguageCapabilities vexFwkLanguageCapabilities) {
        return INSTANCE.toBuffer(vexFwkLanguageCapabilities);
    }

    public /* bridge */ boolean contains(VexFwkAvailableLanguage vexFwkAvailableLanguage) {
        return super.contains((Object) vexFwkAvailableLanguage);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(VexFwkAvailableLanguage vexFwkAvailableLanguage) {
        return super.indexOf((Object) vexFwkAvailableLanguage);
    }

    public /* bridge */ int lastIndexOf(VexFwkAvailableLanguage vexFwkAvailableLanguage) {
        return super.lastIndexOf((Object) vexFwkAvailableLanguage);
    }

    @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final /* bridge */ VexFwkAvailableLanguage remove(int i11) {
        return removeAt(i11);
    }

    public /* bridge */ VexFwkAvailableLanguage removeAt(int i11) {
        return remove(i11);
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof VexFwkAvailableLanguage) {
            return contains((VexFwkAvailableLanguage) obj);
        }
        return false;
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof VexFwkAvailableLanguage) {
            return indexOf((VexFwkAvailableLanguage) obj);
        }
        return -1;
    }

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof VexFwkAvailableLanguage) {
            return lastIndexOf((VexFwkAvailableLanguage) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(VexFwkAvailableLanguage vexFwkAvailableLanguage) {
        return super.remove((Object) vexFwkAvailableLanguage);
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof VexFwkAvailableLanguage) {
            return remove((VexFwkAvailableLanguage) obj);
        }
        return false;
    }
}
