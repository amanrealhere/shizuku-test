package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.draw;

import android.graphics.Point;
import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectableCharacter;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0080\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u0005\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b!\u0010\u0018¨\u0006\""}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/draw/HandleDrawInfo;", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;", "selectedChar", "", "isLeftToRight", "Landroid/graphics/Point;", "touchPoint", "Landroid/graphics/Rect;", "boundingRect", "charForAnimation", "<init>", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;ZLandroid/graphics/Point;Landroid/graphics/Rect;Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;", "getSelectedChar", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;", "Z", "()Z", "Landroid/graphics/Point;", "getTouchPoint", "()Landroid/graphics/Point;", "Landroid/graphics/Rect;", "getBoundingRect", "()Landroid/graphics/Rect;", "getCharForAnimation", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class HandleDrawInfo {
    private final Rect boundingRect;
    private final SelectableCharacter charForAnimation;
    private final boolean isLeftToRight;
    private final SelectableCharacter selectedChar;
    private final Point touchPoint;

    public HandleDrawInfo(SelectableCharacter selectedChar, boolean z9, Point touchPoint, Rect boundingRect, SelectableCharacter selectableCharacter) {
        AbstractC6405j.m14278f(selectedChar, "selectedChar");
        AbstractC6405j.m14278f(touchPoint, "touchPoint");
        AbstractC6405j.m14278f(boundingRect, "boundingRect");
        this.selectedChar = selectedChar;
        this.isLeftToRight = z9;
        this.touchPoint = touchPoint;
        this.boundingRect = boundingRect;
        this.charForAnimation = selectableCharacter;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HandleDrawInfo)) {
            return false;
        }
        HandleDrawInfo handleDrawInfo = (HandleDrawInfo) other;
        return AbstractC6405j.m14274b(this.selectedChar, handleDrawInfo.selectedChar) && this.isLeftToRight == handleDrawInfo.isLeftToRight && AbstractC6405j.m14274b(this.touchPoint, handleDrawInfo.touchPoint) && AbstractC6405j.m14274b(this.boundingRect, handleDrawInfo.boundingRect) && AbstractC6405j.m14274b(this.charForAnimation, handleDrawInfo.charForAnimation);
    }

    public final Rect getBoundingRect() {
        return this.boundingRect;
    }

    public final SelectableCharacter getCharForAnimation() {
        return this.charForAnimation;
    }

    public final SelectableCharacter getSelectedChar() {
        return this.selectedChar;
    }

    public final Point getTouchPoint() {
        return this.touchPoint;
    }

    public int hashCode() {
        int iHashCode = (this.boundingRect.hashCode() + ((this.touchPoint.hashCode() + AbstractC0073a.m151c(this.selectedChar.hashCode() * 31, 31, this.isLeftToRight)) * 31)) * 31;
        SelectableCharacter selectableCharacter = this.charForAnimation;
        return iHashCode + (selectableCharacter == null ? 0 : selectableCharacter.hashCode());
    }

    /* JADX INFO: renamed from: isLeftToRight, reason: from getter */
    public final boolean getIsLeftToRight() {
        return this.isLeftToRight;
    }

    public String toString() {
        return "HandleDrawInfo(selectedChar=" + this.selectedChar + ", isLeftToRight=" + this.isLeftToRight + ", touchPoint=" + this.touchPoint + ", boundingRect=" + this.boundingRect + ", charForAnimation=" + this.charForAnimation + ")";
    }
}
