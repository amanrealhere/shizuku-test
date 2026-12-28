package com.samsung.android.app.sdk.deepsky.textextraction.result;

import android.app.RemoteAction;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.textextraction.util.OcrUtil;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.command.CommandContract;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0003\u001a\u001b\u0019B!\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/result/EntityData;", "", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/EntityData$EntityInfo;", "entityList", "Landroid/graphics/Rect;", "validRect", "<init>", "(Ljava/util/List;Landroid/graphics/Rect;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getEntityList", "()Ljava/util/List;", "Landroid/graphics/Rect;", "getValidRect", "()Landroid/graphics/Rect;", "Companion", "EntityInfo", "UnderlineInfo", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class EntityData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<EntityInfo> entityList;
    private final Rect validRect;

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\bJ\f\u0010\t\u001a\u00020\n*\u00020\u000bH\u0002¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/result/EntityData$Companion;", "", "<init>", "()V", "fromOcrResult", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/EntityData;", "ocrResult", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult;", "fromOcrResult$deepsky_sdk_textextraction_9_5_40_release", "toEntityDataEntityInfo", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/EntityData$EntityInfo;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$EntityInfo;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final EntityInfo toEntityDataEntityInfo(OcrResult.EntityInfo entityInfo) {
            String text = entityInfo.getText();
            String type = entityInfo.getType();
            List listM15681O = AbstractC7329l.m15681O(entityInfo.getRects());
            List listM15681O2 = AbstractC7329l.m15681O(entityInfo.getPolys());
            OcrResult.UnderlineInfo[] underlines = entityInfo.getUnderlines();
            ArrayList arrayList = new ArrayList(underlines.length);
            for (OcrResult.UnderlineInfo underlineInfo : underlines) {
                PointF start = underlineInfo.getStart();
                if (start == null) {
                    start = new PointF();
                }
                PointF stop = underlineInfo.getStop();
                if (stop == null) {
                    stop = new PointF();
                }
                arrayList.add(new UnderlineInfo(start, stop));
            }
            return new EntityInfo(text, type, listM15681O, listM15681O2, arrayList, entityInfo.getScore(), (RemoteAction) AbstractC7332o.m15723K(0, entityInfo.getActions()), null, 0, 0, 896, null);
        }

        public final EntityData fromOcrResult$deepsky_sdk_textextraction_9_5_40_release(OcrResult ocrResult) {
            AbstractC6405j.m14278f(ocrResult, "ocrResult");
            List<OcrResult.EntityInfo> entityInfoList = ocrResult.getEntityInfoList();
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(entityInfoList, 10));
            Iterator<T> it = entityInfoList.iterator();
            while (it.hasNext()) {
                arrayList.add(EntityData.INSTANCE.toEntityDataEntityInfo((OcrResult.EntityInfo) it.next()));
            }
            OcrUtil ocrUtil = OcrUtil.INSTANCE;
            List<OcrResult.BlockInfo> blockInfoList = ocrResult.getBlockInfoList();
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(blockInfoList, 10));
            Iterator<T> it2 = blockInfoList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((OcrResult.BlockInfo) it2.next()).getRect());
            }
            return new EntityData(arrayList, ocrUtil.calculateBoundingRect(arrayList2));
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/result/EntityData$UnderlineInfo;", "", "Landroid/graphics/PointF;", "start", "end", "<init>", "(Landroid/graphics/PointF;Landroid/graphics/PointF;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/graphics/PointF;", "getStart", "()Landroid/graphics/PointF;", "getEnd", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class UnderlineInfo {
        private final PointF end;
        private final PointF start;

        public UnderlineInfo(PointF start, PointF end) {
            AbstractC6405j.m14278f(start, "start");
            AbstractC6405j.m14278f(end, "end");
            this.start = start;
            this.end = end;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UnderlineInfo)) {
                return false;
            }
            UnderlineInfo underlineInfo = (UnderlineInfo) other;
            return AbstractC6405j.m14274b(this.start, underlineInfo.start) && AbstractC6405j.m14274b(this.end, underlineInfo.end);
        }

        public final PointF getEnd() {
            return this.end;
        }

        public final PointF getStart() {
            return this.start;
        }

        public int hashCode() {
            return this.end.hashCode() + (this.start.hashCode() * 31);
        }

        public String toString() {
            return "UnderlineInfo(start=" + this.start + ", end=" + this.end + ")";
        }
    }

    public EntityData(List<EntityInfo> entityList, Rect validRect) {
        AbstractC6405j.m14278f(entityList, "entityList");
        AbstractC6405j.m14278f(validRect, "validRect");
        this.entityList = entityList;
        this.validRect = validRect;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntityData)) {
            return false;
        }
        EntityData entityData = (EntityData) other;
        return AbstractC6405j.m14274b(this.entityList, entityData.entityList) && AbstractC6405j.m14274b(this.validRect, entityData.validRect);
    }

    public final List<EntityInfo> getEntityList() {
        return this.entityList;
    }

    public final Rect getValidRect() {
        return this.validRect;
    }

    public int hashCode() {
        return this.validRect.hashCode() + (this.entityList.hashCode() * 31);
    }

    public String toString() {
        return "EntityData(entityList=" + this.entityList + ", validRect=" + this.validRect + ")";
    }

    public /* synthetic */ EntityData(List list, Rect rect, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i11 & 2) != 0) {
            OcrUtil ocrUtil = OcrUtil.INSTANCE;
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((EntityInfo) it.next()).getRectList());
            }
            rect = ocrUtil.calculateBoundingRect(AbstractC7333p.m15776f(arrayList));
        }
        this(list, rect);
    }

    @Metadata(m14255d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B{\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0005\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u001a\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\u001cR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010(R#\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b)\u0010(R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010&\u001a\u0004\b*\u0010(R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010#\u001a\u0004\b1\u0010\u001cR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u00102\u001a\u0004\b3\u0010\u001eR\u0017\u0010\u0014\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0014\u00102\u001a\u0004\b4\u0010\u001e¨\u00065"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/result/EntityData$EntityInfo;", "", "", "text", "type", "", "Landroid/graphics/Rect;", "rectList", "", "Landroid/graphics/Point;", "polyList", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/EntityData$UnderlineInfo;", "underlineList", "", "score", "Landroid/app/RemoteAction;", CommandContract.KEY_ACTION, "actionId", "", TextConst.KEY_START_INDEX, TextConst.KEY_END_INDEX, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;FLandroid/app/RemoteAction;Ljava/lang/String;II)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$EntityInfo;", "toOcrResultEntityInfo$deepsky_sdk_textextraction_9_5_40_release", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult$EntityInfo;", "toOcrResultEntityInfo", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "getType", "Ljava/util/List;", "getRectList", "()Ljava/util/List;", "getPolyList", "getUnderlineList", "F", "getScore", "()F", "Landroid/app/RemoteAction;", "getAction", "()Landroid/app/RemoteAction;", "getActionId", "I", "getStartIndex", "getEndIndex", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class EntityInfo {
        private final RemoteAction action;
        private final String actionId;
        private final int endIndex;
        private final List<Point[]> polyList;
        private final List<Rect> rectList;
        private final float score;
        private final int startIndex;
        private final String text;
        private final String type;
        private final List<UnderlineInfo> underlineList;

        public EntityInfo(String text, String type, List<Rect> rectList, List<Point[]> polyList, List<UnderlineInfo> underlineList, float f11, RemoteAction remoteAction, String actionId, int i11, int i12) {
            AbstractC6405j.m14278f(text, "text");
            AbstractC6405j.m14278f(type, "type");
            AbstractC6405j.m14278f(rectList, "rectList");
            AbstractC6405j.m14278f(polyList, "polyList");
            AbstractC6405j.m14278f(underlineList, "underlineList");
            AbstractC6405j.m14278f(actionId, "actionId");
            this.text = text;
            this.type = type;
            this.rectList = rectList;
            this.polyList = polyList;
            this.underlineList = underlineList;
            this.score = f11;
            this.action = remoteAction;
            this.actionId = actionId;
            this.startIndex = i11;
            this.endIndex = i12;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EntityInfo)) {
                return false;
            }
            EntityInfo entityInfo = (EntityInfo) other;
            return AbstractC6405j.m14274b(this.text, entityInfo.text) && AbstractC6405j.m14274b(this.type, entityInfo.type) && AbstractC6405j.m14274b(this.rectList, entityInfo.rectList) && AbstractC6405j.m14274b(this.polyList, entityInfo.polyList) && AbstractC6405j.m14274b(this.underlineList, entityInfo.underlineList) && Float.compare(this.score, entityInfo.score) == 0 && AbstractC6405j.m14274b(this.action, entityInfo.action) && AbstractC6405j.m14274b(this.actionId, entityInfo.actionId) && this.startIndex == entityInfo.startIndex && this.endIndex == entityInfo.endIndex;
        }

        public final RemoteAction getAction() {
            return this.action;
        }

        public final String getActionId() {
            return this.actionId;
        }

        public final int getEndIndex() {
            return this.endIndex;
        }

        public final List<Point[]> getPolyList() {
            return this.polyList;
        }

        public final List<Rect> getRectList() {
            return this.rectList;
        }

        public final float getScore() {
            return this.score;
        }

        public final int getStartIndex() {
            return this.startIndex;
        }

        public final String getText() {
            return this.text;
        }

        public final String getType() {
            return this.type;
        }

        public final List<UnderlineInfo> getUnderlineList() {
            return this.underlineList;
        }

        public int hashCode() {
            int iM149a = AbstractC0073a.m149a(this.score, AbstractC8471a.m17541b(AbstractC8471a.m17541b(AbstractC8471a.m17541b(AbstractC6317a.m14159c(this.text.hashCode() * 31, 31, this.type), 31, this.rectList), 31, this.polyList), 31, this.underlineList), 31);
            RemoteAction remoteAction = this.action;
            return Integer.hashCode(this.endIndex) + AbstractC2834b.m8485b(this.startIndex, AbstractC6317a.m14159c((iM149a + (remoteAction == null ? 0 : remoteAction.hashCode())) * 31, 31, this.actionId), 31);
        }

        public final OcrResult.EntityInfo toOcrResultEntityInfo$deepsky_sdk_textextraction_9_5_40_release() {
            String str = this.text;
            String str2 = this.type;
            Rect[] rectArr = (Rect[]) this.rectList.toArray(new Rect[0]);
            Point[][] pointArr = (Point[][]) this.polyList.toArray(new Point[0][]);
            List<UnderlineInfo> list = this.underlineList;
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
            for (UnderlineInfo underlineInfo : list) {
                arrayList.add(new OcrResult.UnderlineInfo(underlineInfo.getStart(), underlineInfo.getEnd()));
            }
            OcrResult.UnderlineInfo[] underlineInfoArr = (OcrResult.UnderlineInfo[]) arrayList.toArray(new OcrResult.UnderlineInfo[0]);
            float f11 = this.score;
            RemoteAction remoteAction = this.action;
            return new OcrResult.EntityInfo(str, str2, rectArr, pointArr, underlineInfoArr, f11, remoteAction != null ? AbstractC7333p.m15779i(remoteAction) : C7339v.f30921a);
        }

        public String toString() {
            String str = this.text;
            String str2 = this.type;
            List<Rect> list = this.rectList;
            List<Point[]> list2 = this.polyList;
            List<UnderlineInfo> list3 = this.underlineList;
            float f11 = this.score;
            RemoteAction remoteAction = this.action;
            String str3 = this.actionId;
            int i11 = this.startIndex;
            int i12 = this.endIndex;
            StringBuilder sbM17555p = AbstractC8471a.m17555p("EntityInfo(text=", str, ", type=", str2, ", rectList=");
            sbM17555p.append(list);
            sbM17555p.append(", polyList=");
            sbM17555p.append(list2);
            sbM17555p.append(", underlineList=");
            sbM17555p.append(list3);
            sbM17555p.append(", score=");
            sbM17555p.append(f11);
            sbM17555p.append(", action=");
            sbM17555p.append(remoteAction);
            sbM17555p.append(", actionId=");
            sbM17555p.append(str3);
            sbM17555p.append(", startIndex=");
            sbM17555p.append(i11);
            sbM17555p.append(", endIndex=");
            sbM17555p.append(i12);
            sbM17555p.append(")");
            return sbM17555p.toString();
        }

        public /* synthetic */ EntityInfo(String str, String str2, List list, List list2, List list3, float f11, RemoteAction remoteAction, String str3, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, list, list2, list3, f11, (i13 & 64) != 0 ? null : remoteAction, (i13 & 128) != 0 ? "" : str3, (i13 & 256) != 0 ? -1 : i11, (i13 & 512) != 0 ? -1 : i12);
        }
    }
}
