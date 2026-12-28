package com.samsung.android.vexfwk.sdk.objeraser;

import android.graphics.Bitmap;
import android.util.Log;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sdk.scs.p071ai.downloader.ModelDownloader;
import com.samsung.android.vexfwk.bitmap.VexFwkBitmapHardware;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataKey;
import com.samsung.android.vexfwk.sdk.common.VexFwkSdkBase;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionConfigRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequest;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionRequestKt;
import com.samsung.android.vexfwk.sdk.common.runtime.VexFwkSessionTotalResult;
import com.samsung.android.vexfwk.sdk.docscan.C3231b;
import com.samsung.android.vexfwk.session.VexFwkStreamType;
import com.samsung.android.vexfwk.session.VexFwkStreamUsage;
import com.samsung.android.vexfwk.session.VexFwkUsecase;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7315c0;
import mu.AbstractC7333p;
import mu.C7340w;
import p257k3.AbstractC6317a;
import p395qg.C8576e;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \n2\u00020\u0001:\u0003\n\u000b\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0000J\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkObjSegmentor;", "Lcom/samsung/android/vexfwk/sdk/common/VexFwkSdkBase;", "<init>", "()V", "configure", "segmentObject", "Ljava/util/concurrent/CompletableFuture;", "Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkObjSegmentor$InstanceSegmentResult;", "bitmap", "Landroid/graphics/Bitmap;", "Companion", "InstanceSegmentItem", "InstanceSegmentResult", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkObjSegmentor extends VexFwkSdkBase {
    private static final int STREAM_ID_INPUT_IMAGE = 0;
    private static final int STREAM_ID_OUTPUT_MASK = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "VexFwkObjSegmentor";
    private static final boolean isAvailable = VexFwkSdkBase.INSTANCE.isAvailable(VexFwkUsecase.OBJECT_SEGMENTATION);

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000b\u0010\u000e¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkObjSegmentor$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "STREAM_ID_INPUT_IMAGE", "", "STREAM_ID_OUTPUT_MASK", "isAvailable", "", "isAvailable$annotations", "()Z", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void isAvailable$annotations() {
        }

        public final boolean isAvailable() {
            return VexFwkObjSegmentor.isAvailable;
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkObjSegmentor$InstanceSegmentItem;", "", "id", "", "category", "", "score", "", "<init>", "(ILjava/lang/String;F)V", "getId", "()I", "getCategory", "()Ljava/lang/String;", "getScore", "()F", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class InstanceSegmentItem {
        private final String category;
        private final int id;
        private final float score;

        public InstanceSegmentItem(int i11, String category, float f11) {
            AbstractC6405j.m14278f(category, "category");
            this.id = i11;
            this.category = category;
            this.score = f11;
        }

        public static /* synthetic */ InstanceSegmentItem copy$default(InstanceSegmentItem instanceSegmentItem, int i11, String str, float f11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i11 = instanceSegmentItem.id;
            }
            if ((i12 & 2) != 0) {
                str = instanceSegmentItem.category;
            }
            if ((i12 & 4) != 0) {
                f11 = instanceSegmentItem.score;
            }
            return instanceSegmentItem.copy(i11, str, f11);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCategory() {
            return this.category;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getScore() {
            return this.score;
        }

        public final InstanceSegmentItem copy(int id2, String category, float score) {
            AbstractC6405j.m14278f(category, "category");
            return new InstanceSegmentItem(id2, category, score);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InstanceSegmentItem)) {
                return false;
            }
            InstanceSegmentItem instanceSegmentItem = (InstanceSegmentItem) other;
            return this.id == instanceSegmentItem.id && AbstractC6405j.m14274b(this.category, instanceSegmentItem.category) && Float.compare(this.score, instanceSegmentItem.score) == 0;
        }

        public final String getCategory() {
            return this.category;
        }

        public final int getId() {
            return this.id;
        }

        public final float getScore() {
            return this.score;
        }

        public int hashCode() {
            return Float.hashCode(this.score) + AbstractC6317a.m14159c(Integer.hashCode(this.id) * 31, 31, this.category);
        }

        public String toString() {
            int i11 = this.id;
            String str = this.category;
            float f11 = this.score;
            StringBuilder sbM8499p = AbstractC2834b.m8499p("InstanceSegmentItem(id=", i11, ", category=", str, ", score=");
            sbM8499p.append(f11);
            sbM8499p.append(")");
            return sbM8499p.toString();
        }
    }

    @Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkObjSegmentor$InstanceSegmentResult;", "", "segmentationMask", "", "segmentItems", "", "", "Lcom/samsung/android/vexfwk/sdk/objeraser/VexFwkObjSegmentor$InstanceSegmentItem;", "<init>", "([ILjava/util/Map;)V", "getSegmentationMask", "()[I", "getSegmentItems", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class InstanceSegmentResult {
        private final Map<Integer, InstanceSegmentItem> segmentItems;
        private final int[] segmentationMask;

        /* JADX WARN: Multi-variable type inference failed */
        public InstanceSegmentResult() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InstanceSegmentResult copy$default(InstanceSegmentResult instanceSegmentResult, int[] iArr, Map map, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                iArr = instanceSegmentResult.segmentationMask;
            }
            if ((i11 & 2) != 0) {
                map = instanceSegmentResult.segmentItems;
            }
            return instanceSegmentResult.copy(iArr, map);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int[] getSegmentationMask() {
            return this.segmentationMask;
        }

        public final Map<Integer, InstanceSegmentItem> component2() {
            return this.segmentItems;
        }

        public final InstanceSegmentResult copy(int[] segmentationMask, Map<Integer, InstanceSegmentItem> segmentItems) {
            return new InstanceSegmentResult(segmentationMask, segmentItems);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InstanceSegmentResult)) {
                return false;
            }
            InstanceSegmentResult instanceSegmentResult = (InstanceSegmentResult) other;
            return AbstractC6405j.m14274b(this.segmentationMask, instanceSegmentResult.segmentationMask) && AbstractC6405j.m14274b(this.segmentItems, instanceSegmentResult.segmentItems);
        }

        public final Map<Integer, InstanceSegmentItem> getSegmentItems() {
            return this.segmentItems;
        }

        public final int[] getSegmentationMask() {
            return this.segmentationMask;
        }

        public int hashCode() {
            int[] iArr = this.segmentationMask;
            int iHashCode = (iArr == null ? 0 : Arrays.hashCode(iArr)) * 31;
            Map<Integer, InstanceSegmentItem> map = this.segmentItems;
            return iHashCode + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "InstanceSegmentResult(segmentationMask=" + Arrays.toString(this.segmentationMask) + ", segmentItems=" + this.segmentItems + ")";
        }

        public InstanceSegmentResult(int[] iArr, Map<Integer, InstanceSegmentItem> map) {
            this.segmentationMask = iArr;
            this.segmentItems = map;
        }

        public /* synthetic */ InstanceSegmentResult(int[] iArr, Map map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : iArr, (i11 & 2) != 0 ? null : map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$1(VexFwkObjSegmentor configureWith) {
        AbstractC6405j.m14278f(configureWith, "$this$configureWith");
        configureWith.createSession(VexFwkUsecase.OBJECT_SEGMENTATION, new C8576e(29));
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$1$lambda$0(VexFwkSessionConfigRequest.Builder createSession) {
        AbstractC6405j.m14278f(createSession, "$this$createSession");
        VexFwkStreamType vexFwkStreamType = VexFwkStreamType.BUFFER;
        VexFwkSessionConfigRequest.Builder.addInputStream$default(createSession, 0, vexFwkStreamType, VexFwkStreamUsage.IMAGE, 0, 0, 0, null, MOCRLang.KANNADA, null);
        VexFwkSessionConfigRequest.Builder.addOutputStream$default(createSession, 1, vexFwkStreamType, VexFwkStreamUsage.MASK, 0, 0, 0, null, MOCRLang.KANNADA, null);
        return Unit.f28134a;
    }

    public static final boolean isAvailable() {
        return INSTANCE.isAvailable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InstanceSegmentResult segmentObject$lambda$10(Bitmap bitmap, VexFwkObjSegmentor this$0) {
        LinkedHashMap linkedHashMap;
        AbstractC6405j.m14278f(bitmap, "$bitmap");
        AbstractC6405j.m14278f(this$0, "this$0");
        String str = TAG;
        Log.d(str, "segmentObject E");
        try {
            VexFwkBitmapHardware vexFwkBitmapHardware = new VexFwkBitmapHardware(bitmap.getWidth(), bitmap.getHeight(), 1, null);
            try {
                Map map = C7340w.f30922a;
                VexFwkSessionRequest.Sync syncBuild = ((VexFwkSessionRequest.Sync.Builder) VexFwkSessionRequestKt.addOutputBuffer(VexFwkSessionRequestKt.addInputBuffer(new VexFwkSessionRequest.Sync.Builder(), 0, bitmap), 1, vexFwkBitmapHardware.getBitmap())).build();
                try {
                    Object objM22730processRequestIoAF18A = this$0.getSession(VexFwkUsecase.OBJECT_SEGMENTATION).m22730processRequestIoAF18A(syncBuild);
                    Throwable thM14262a = Result.m14262a(objM22730processRequestIoAF18A);
                    if (thM14262a != null) {
                        Log.e(str, "Failed to process request : " + thM14262a.getMessage());
                        InstanceSegmentResult instanceSegmentResult = new InstanceSegmentResult(null, null);
                        AbstractC12489ke.m21999a(syncBuild, null);
                        AbstractC12489ke.m21999a(vexFwkBitmapHardware, null);
                        return instanceSegmentResult;
                    }
                    VexFwkSessionTotalResult vexFwkSessionTotalResult = (VexFwkSessionTotalResult) objM22730processRequestIoAF18A;
                    Map map2 = (Map) vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.SEGMENT_CATEGORY_MAP.INSTANCE);
                    if (map2 != null) {
                        map = map2;
                    }
                    Object obj = vexFwkSessionTotalResult.getResultMetadata().get(VexFwkMetadataKey.SEGMENT_CONFIDENCE_MAP.INSTANCE);
                    vexFwkSessionTotalResult.close();
                    AbstractC12489ke.m21999a(syncBuild, null);
                    int i11 = 16;
                    if (obj != null) {
                        Map map3 = (Map) obj;
                        ArrayList arrayList = new ArrayList(map3.size());
                        for (Map.Entry entry : map3.entrySet()) {
                            int iIntValue = ((Number) entry.getKey()).intValue();
                            float fFloatValue = ((Number) entry.getValue()).floatValue();
                            String str2 = (String) map.get(Integer.valueOf(iIntValue));
                            if (str2 == null) {
                                str2 = ModelDownloader.MODEL_FEATURE_UNKNOWN;
                            }
                            arrayList.add(new InstanceSegmentItem(iIntValue, str2, fFloatValue));
                        }
                        int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList, 10));
                        if (iM15647a >= 16) {
                            i11 = iM15647a;
                        }
                        linkedHashMap = new LinkedHashMap(i11);
                        for (Object obj2 : arrayList) {
                            linkedHashMap.put(Integer.valueOf(((InstanceSegmentItem) obj2).getId()), obj2);
                        }
                    } else {
                        ArrayList arrayList2 = new ArrayList(map.size());
                        for (Map.Entry entry2 : map.entrySet()) {
                            arrayList2.add(new InstanceSegmentItem(((Number) entry2.getKey()).intValue(), (String) entry2.getValue(), 0.0f));
                        }
                        int iM15647a2 = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList2, 10));
                        if (iM15647a2 >= 16) {
                            i11 = iM15647a2;
                        }
                        linkedHashMap = new LinkedHashMap(i11);
                        for (Object obj3 : arrayList2) {
                            linkedHashMap.put(Integer.valueOf(((InstanceSegmentItem) obj3).getId()), obj3);
                        }
                    }
                    String str3 = TAG;
                    Log.d(str3, "Segment result : " + linkedHashMap.values());
                    Log.d(str3, "segmentObject X");
                    InstanceSegmentResult instanceSegmentResult2 = new InstanceSegmentResult(vexFwkBitmapHardware.toIntArray(), linkedHashMap);
                    AbstractC12489ke.m21999a(vexFwkBitmapHardware, null);
                    return instanceSegmentResult2;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12489ke.m21999a(syncBuild, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    AbstractC12489ke.m21999a(vexFwkBitmapHardware, th4);
                    throw th5;
                }
            }
        } catch (Exception e2) {
            Log.e(TAG, "Unexpected error in segmentObject: " + e2.getMessage());
            return new InstanceSegmentResult(null, null);
        }
    }

    public final VexFwkObjSegmentor configure() {
        return (VexFwkObjSegmentor) configureWith(this, new C8576e(28));
    }

    public final CompletableFuture<InstanceSegmentResult> segmentObject(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        CompletableFuture<InstanceSegmentResult> completableFutureSupplyAsync = CompletableFuture.supplyAsync(new C3231b(7, bitmap, this));
        AbstractC6405j.m14277e(completableFutureSupplyAsync, "supplyAsync(...)");
        return completableFutureSupplyAsync;
    }
}
