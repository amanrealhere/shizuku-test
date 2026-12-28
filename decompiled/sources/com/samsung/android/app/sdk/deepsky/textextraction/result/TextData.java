package com.samsung.android.app.sdk.deepsky.textextraction.result;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7332o;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ&\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", "ocrData", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/EntityData;", "entityData", "<init>", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;Lcom/samsung/android/app/sdk/deepsky/textextraction/result/EntityData;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult;", "toOcrResult", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult;", "copy", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;Lcom/samsung/android/app/sdk/deepsky/textextraction/result/EntityData;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", "getOcrData", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/EntityData;", "getEntityData", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/result/EntityData;", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class TextData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final EntityData entityData;
    private final OcrData ocrData;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData$Companion;", "", "<init>", "()V", "fromOcrResult", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;", "ocrResult", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TextData fromOcrResult(OcrResult ocrResult) {
            AbstractC6405j.m14278f(ocrResult, "ocrResult");
            return new TextData(OcrData.INSTANCE.fromOcrResult$deepsky_sdk_textextraction_9_5_40_release(ocrResult), EntityData.INSTANCE.fromOcrResult$deepsky_sdk_textextraction_9_5_40_release(ocrResult));
        }

        private Companion() {
        }
    }

    public TextData(OcrData ocrData, EntityData entityData) {
        AbstractC6405j.m14278f(ocrData, "ocrData");
        this.ocrData = ocrData;
        this.entityData = entityData;
    }

    public static /* synthetic */ TextData copy$default(TextData textData, OcrData ocrData, EntityData entityData, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            ocrData = textData.ocrData;
        }
        if ((i11 & 2) != 0) {
            entityData = textData.entityData;
        }
        return textData.copy(ocrData, entityData);
    }

    public final TextData copy(OcrData ocrData, EntityData entityData) {
        AbstractC6405j.m14278f(ocrData, "ocrData");
        return new TextData(ocrData, entityData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextData)) {
            return false;
        }
        TextData textData = (TextData) other;
        return AbstractC6405j.m14274b(this.ocrData, textData.ocrData) && AbstractC6405j.m14274b(this.entityData, textData.entityData);
    }

    public final EntityData getEntityData() {
        return this.entityData;
    }

    public final OcrData getOcrData() {
        return this.ocrData;
    }

    public int hashCode() {
        int iHashCode = this.ocrData.hashCode() * 31;
        EntityData entityData = this.entityData;
        return iHashCode + (entityData == null ? 0 : entityData.hashCode());
    }

    public final OcrResult toOcrResult() {
        ArrayList arrayList;
        List<EntityData.EntityInfo> entityList;
        List<OcrData.BlockInfo> blockList = this.ocrData.getBlockList();
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(blockList, 10));
        Iterator<T> it = blockList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((OcrData.BlockInfo) it.next()).toOcrResultBlockInfo$deepsky_sdk_textextraction_9_5_40_release());
        }
        EntityData entityData = this.entityData;
        if (entityData == null || (entityList = entityData.getEntityList()) == null) {
            arrayList = new ArrayList();
        } else {
            ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(entityList, 10));
            Iterator<T> it2 = entityList.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((EntityData.EntityInfo) it2.next()).toOcrResultEntityInfo$deepsky_sdk_textextraction_9_5_40_release());
            }
            arrayList = AbstractC7332o.m15766x0(arrayList3);
        }
        return new OcrResult(arrayList2, arrayList, "");
    }

    public String toString() {
        return "TextData(ocrData=" + this.ocrData + ", entityData=" + this.entityData + ")";
    }

    public /* synthetic */ TextData(OcrData ocrData, EntityData entityData, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(ocrData, (i11 & 2) != 0 ? null : entityData);
    }
}
