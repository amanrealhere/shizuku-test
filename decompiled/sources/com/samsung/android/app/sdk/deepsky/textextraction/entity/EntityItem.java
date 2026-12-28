package com.samsung.android.app.sdk.deepsky.textextraction.entity;

import android.app.RemoteAction;
import android.graphics.Point;
import android.graphics.Rect;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.command.CommandContract;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0080\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0017R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010%R#\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b&\u0010%R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010'\u001a\u0004\b(\u0010\u0019R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010'\u001a\u0004\b)\u0010\u0019R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010!\u001a\u0004\b0\u0010\u0017¨\u00061"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityItem;", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityType;", "type", "", "text", "", "Landroid/graphics/Rect;", "rectList", "", "Landroid/graphics/Point;", "polyList", "", TextConst.KEY_START_INDEX, TextConst.KEY_END_INDEX, "", "score", "Landroid/app/RemoteAction;", CommandContract.KEY_ACTION, "actionId", "<init>", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityType;Ljava/lang/String;Ljava/util/List;Ljava/util/List;IIFLandroid/app/RemoteAction;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityType;", "getType", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityType;", "Ljava/lang/String;", "getText", "Ljava/util/List;", "getRectList", "()Ljava/util/List;", "getPolyList", "I", "getStartIndex", "getEndIndex", "F", "getScore", "()F", "Landroid/app/RemoteAction;", "getAction", "()Landroid/app/RemoteAction;", "getActionId", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class EntityItem {
    private final RemoteAction action;
    private final String actionId;
    private final int endIndex;
    private final List<Point[]> polyList;
    private final List<Rect> rectList;
    private final float score;
    private final int startIndex;
    private final String text;
    private final EntityType type;

    public EntityItem(EntityType type, String text, List<Rect> rectList, List<Point[]> polyList, int i11, int i12, float f11, RemoteAction action, String actionId) {
        AbstractC6405j.m14278f(type, "type");
        AbstractC6405j.m14278f(text, "text");
        AbstractC6405j.m14278f(rectList, "rectList");
        AbstractC6405j.m14278f(polyList, "polyList");
        AbstractC6405j.m14278f(action, "action");
        AbstractC6405j.m14278f(actionId, "actionId");
        this.type = type;
        this.text = text;
        this.rectList = rectList;
        this.polyList = polyList;
        this.startIndex = i11;
        this.endIndex = i12;
        this.score = f11;
        this.action = action;
        this.actionId = actionId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntityItem)) {
            return false;
        }
        EntityItem entityItem = (EntityItem) other;
        return this.type == entityItem.type && AbstractC6405j.m14274b(this.text, entityItem.text) && AbstractC6405j.m14274b(this.rectList, entityItem.rectList) && AbstractC6405j.m14274b(this.polyList, entityItem.polyList) && this.startIndex == entityItem.startIndex && this.endIndex == entityItem.endIndex && Float.compare(this.score, entityItem.score) == 0 && AbstractC6405j.m14274b(this.action, entityItem.action) && AbstractC6405j.m14274b(this.actionId, entityItem.actionId);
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

    public final EntityType getType() {
        return this.type;
    }

    public int hashCode() {
        return this.actionId.hashCode() + ((this.action.hashCode() + AbstractC0073a.m149a(this.score, AbstractC2834b.m8485b(this.endIndex, AbstractC2834b.m8485b(this.startIndex, AbstractC8471a.m17541b(AbstractC8471a.m17541b(AbstractC6317a.m14159c(this.type.hashCode() * 31, 31, this.text), 31, this.rectList), 31, this.polyList), 31), 31), 31)) * 31);
    }

    public String toString() {
        EntityType entityType = this.type;
        String str = this.text;
        List<Rect> list = this.rectList;
        List<Point[]> list2 = this.polyList;
        int i11 = this.startIndex;
        int i12 = this.endIndex;
        float f11 = this.score;
        RemoteAction remoteAction = this.action;
        String str2 = this.actionId;
        StringBuilder sb2 = new StringBuilder("EntityItem(type=");
        sb2.append(entityType);
        sb2.append(", text=");
        sb2.append(str);
        sb2.append(", rectList=");
        sb2.append(list);
        sb2.append(", polyList=");
        sb2.append(list2);
        sb2.append(", startIndex=");
        AbstractC6317a.m14178v(sb2, i11, ", endIndex=", i12, ", score=");
        sb2.append(f11);
        sb2.append(", action=");
        sb2.append(remoteAction);
        sb2.append(", actionId=");
        return AbstractC0073a.m167s(sb2, str2, ")");
    }
}
