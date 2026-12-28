package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectableCharacter;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectableWord;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.draw.HandleDrawInfo;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.textselection.TextSelectionHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.util.DrawUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.util.VectorUtil;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 h2\u00020\u0001:\u0001hB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001d\u0010\u001cJ\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\nJ\u001d\u0010!\u001a\u00020\b2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0019¢\u0006\u0004\b+\u0010,J\u0015\u0010/\u001a\u00020\b2\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J\u0015\u00103\u001a\u00020\u00192\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0019H\u0002¢\u0006\u0004\b5\u0010,J\u000f\u00106\u001a\u00020\bH\u0002¢\u0006\u0004\b6\u0010\nJ\u000f\u00107\u001a\u00020\bH\u0002¢\u0006\u0004\b7\u0010\nJ\u000f\u00108\u001a\u00020\bH\u0002¢\u0006\u0004\b8\u0010\nJ'\u0010=\u001a\u00020\b*\u0002092\u0006\u0010;\u001a\u00020:2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010:H\u0002¢\u0006\u0004\b=\u0010>J\u001f\u0010B\u001a\u00020\u00192\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020?H\u0002¢\u0006\u0004\bB\u0010CJ#\u0010D\u001a\u00020\b*\u0002092\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020?H\u0002¢\u0006\u0004\bD\u0010EJ\u0019\u0010H\u001a\u0004\u0018\u00010:2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\bH\u0002¢\u0006\u0004\bJ\u0010\nJ+\u0010N\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020?0M2\u0006\u0010K\u001a\u00020:2\u0006\u0010L\u001a\u00020:H\u0002¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0019H\u0002¢\u0006\u0004\bP\u0010,J\u001f\u0010Q\u001a\u00020\b2\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020?H\u0002¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020F2\u0006\u0010S\u001a\u00020FH\u0002¢\u0006\u0004\bT\u0010UJ\u001f\u0010V\u001a\u00020\b2\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020?H\u0002¢\u0006\u0004\bV\u0010RR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010WR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010XR\u0014\u0010Y\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010[\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010ZR\u0016\u0010\\\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\"\u0010^\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b^\u0010,\"\u0004\b`\u0010\u001cR$\u0010b\u001a\u0004\u0018\u00010a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010g¨\u0006i"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/HandleController;", "", "Landroid/content/Context;", "context", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/textselection/TextSelectionHelper;", "textSelectionHelper", "<init>", "(Landroid/content/Context;Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/textselection/TextSelectionHelper;)V", "", "updatePosition", "()V", "Landroid/graphics/Rect;", "getStartHandlePosition", "()Landroid/graphics/Rect;", "getEndHandlePosition", "", WiggleAnimationConfig.KEY_SCALE, "setScaleFactor", "(F)V", "", "colors", "", "positions", "setHandleGradientColors", "([I[F)V", "", CaptureRoutineContract.Tool.PARAM_ENABLED, "setMovingHandleEnabled", "(Z)V", "setHandleGradientEnabled", "setEmpty", "Lkotlin/Function0;", "listener", "setOnDrawInvalidatedListener", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/view/View;", "teView", "setImageInfo", "(Landroid/view/View;)V", "Landroid/graphics/Canvas;", "canvas", "drawHandles", "(Landroid/graphics/Canvas;)V", "isHandleMoving", "()Z", "", "reason", "resetMovingState", "(Ljava/lang/String;)V", "Landroid/view/MotionEvent;", "event", "handleTouchEvent", "(Landroid/view/MotionEvent;)Z", "isHandleNotEmpty", "setHandleMovingStateToIdle", "updateHandlePosition", "updateHandlePositionWithAnimation", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/Handle;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;", "selectedChar", "charForAnimation", "updateHandle", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/Handle;Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;)V", "", "x", "y", "isTouchPointMoved", "(II)Z", "onHandleMove", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/Handle;II)V", "Landroid/graphics/Point;", "point", "findClosestCharFromPoint", "(Landroid/graphics/Point;)Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;", "updateTextSelection", "start", "end", "Lkotlin/Pair;", "computeTargetIndices", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;)Lkotlin/Pair;", "isHandleCrossed", "moveWithHandle", "(II)V", "touchPoint", "getEffectiveTouchPoint", "(Landroid/graphics/Point;)Landroid/graphics/Point;", "moveWithLongPress", "Landroid/content/Context;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/textselection/TextSelectionHelper;", "handleStart", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/Handle;", "handleEnd", "touchedPoint", "Landroid/graphics/Point;", "isLongPress", "Z", "setLongPress", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$SelectionHandleListener;", "handleListener", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$SelectionHandleListener;", "getHandleListener", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$SelectionHandleListener;", "setHandleListener", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$SelectionHandleListener;)V", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class HandleController {
    private final Context context;
    private final Handle handleEnd;
    private TextExtractionDrawHelper.SelectionHandleListener handleListener;
    private final Handle handleStart;
    private boolean isLongPress;
    private final TextSelectionHelper textSelectionHelper;
    private Point touchedPoint;

    public HandleController(Context context, TextSelectionHelper textSelectionHelper) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(textSelectionHelper, "textSelectionHelper");
        this.context = context;
        this.textSelectionHelper = textSelectionHelper;
        this.handleStart = new Handle(context, Handle.HandleType.START);
        this.handleEnd = new Handle(context, Handle.HandleType.END);
        this.touchedPoint = new Point(-1, -1);
    }

    private final Pair computeTargetIndices(SelectableCharacter start, SelectableCharacter end) {
        if (isHandleCrossed()) {
            return this.handleStart.isMoving() ? new Pair(Integer.valueOf(end.getIndex() + 1), Integer.valueOf(start.getIndex())) : new Pair(Integer.valueOf(end.getIndex()), Integer.valueOf(start.getIndex() - 1));
        }
        return new Pair(Integer.valueOf(start.getIndex()), Integer.valueOf(end.getIndex()));
    }

    private final SelectableCharacter findClosestCharFromPoint(Point point) {
        SelectableCharacter selectableCharacterFindTouchedCharacter = this.textSelectionHelper.findTouchedCharacter(point);
        return selectableCharacterFindTouchedCharacter == null ? this.textSelectionHelper.findNearestCharacter(point) : selectableCharacterFindTouchedCharacter;
    }

    private final Point getEffectiveTouchPoint(Point touchPoint) {
        if (this.handleStart.isMoving()) {
            return this.handleStart.getEffectiveTouchPoint(touchPoint);
        }
        return this.handleEnd.isMoving() ? this.handleEnd.getEffectiveTouchPoint(touchPoint) : new Point(-1, -1);
    }

    private final boolean isHandleCrossed() {
        return this.handleStart.getSelectedChar().getIndex() > this.handleEnd.getSelectedChar().getIndex();
    }

    private final boolean isHandleNotEmpty() {
        return this.handleStart.isNotEmpty() && this.handleEnd.isNotEmpty();
    }

    private final boolean isTouchPointMoved(int x2, int y6) {
        return Math.abs(x2 - this.touchedPoint.x) > 1 || Math.abs(y6 - this.touchedPoint.y) > 1;
    }

    private final void moveWithHandle(int x2, int y6) {
        updateTextSelection();
        if (this.handleStart.isMoving()) {
            onHandleMove(this.handleStart, x2, y6);
        } else if (this.handleEnd.isMoving()) {
            onHandleMove(this.handleEnd, x2, y6);
        }
    }

    private final void moveWithLongPress(int x2, int y6) {
        SelectableCharacter selectableCharacterFindClosestCharFromPoint;
        SelectableWord selectedWord = this.textSelectionHelper.getSelectedWord();
        List<SelectableCharacter> selectableCharacters = this.textSelectionHelper.getSelectableOcrResult().getSelectableCharacters();
        if (selectedWord == null || (selectableCharacterFindClosestCharFromPoint = findClosestCharFromPoint(new Point(x2, y6))) == null) {
            return;
        }
        int index = selectableCharacterFindClosestCharFromPoint.getIndex();
        int index2 = ((SelectableCharacter) AbstractC7332o.m15720H(selectedWord.getSelectableCharacters())).getIndex();
        if (index <= index2) {
            index2 = index;
        }
        int index3 = ((SelectableCharacter) AbstractC7332o.m15729Q(selectedWord.getSelectableCharacters())).getIndex();
        if (index < index3) {
            index = index3;
        }
        this.textSelectionHelper.clearAllSelection();
        this.textSelectionHelper.selectCharacters(selectableCharacters.get(index2), selectableCharacters.get(index));
        this.textSelectionHelper.setLastSelectedChar(selectableCharacterFindClosestCharFromPoint);
    }

    private final void onHandleMove(Handle handle, int i11, int i12) {
        SelectableCharacter selectableCharacterFindClosestCharFromPoint = findClosestCharFromPoint(handle.getEffectiveTouchPoint(new Point(i11, i12 - DrawUtil.INSTANCE.convertDpToPx(this.context, Float.valueOf(10.0f)))));
        if (selectableCharacterFindClosestCharFromPoint != null) {
            updateHandle(handle, selectableCharacterFindClosestCharFromPoint, null);
            handle.updateMovingState(Handle.MovingState.MOVING);
            this.textSelectionHelper.setLastSelectedChar(selectableCharacterFindClosestCharFromPoint);
        }
    }

    private final void setHandleMovingStateToIdle() {
        Handle handle = this.handleStart;
        Handle.MovingState movingState = Handle.MovingState.IDLE;
        handle.updateMovingState(movingState);
        this.handleEnd.updateMovingState(movingState);
    }

    private final void updateHandle(Handle handle, SelectableCharacter selectableCharacter, SelectableCharacter selectableCharacter2) {
        SelectableWord wordContainingCharacter = this.textSelectionHelper.getSelectableOcrResult().getWordContainingCharacter(selectableCharacter);
        DrawUtil drawUtil = DrawUtil.INSTANCE;
        handle.updateHandle(new HandleDrawInfo(selectableCharacter, drawUtil.isLeftToRightText(wordContainingCharacter.getPoly()), this.touchedPoint, VectorUtil.INSTANCE.calcRectWithMargin(this.textSelectionHelper.getBlockBoundingRect(), drawUtil.convertDpToPx(this.context, Float.valueOf(20.0f))), selectableCharacter2));
    }

    public static /* synthetic */ void updateHandle$default(HandleController handleController, Handle handle, SelectableCharacter selectableCharacter, SelectableCharacter selectableCharacter2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            selectableCharacter2 = null;
        }
        handleController.updateHandle(handle, selectableCharacter, selectableCharacter2);
    }

    private final void updateHandlePosition() {
        if (this.textSelectionHelper.isTextSelected()) {
            updateHandle$default(this, this.handleStart, this.textSelectionHelper.findStartCharFromSelection(), null, 2, null);
            updateHandle$default(this, this.handleEnd, this.textSelectionHelper.findEndCharFromSelection(), null, 2, null);
        }
    }

    private final void updateHandlePositionWithAnimation() {
        if (this.textSelectionHelper.isTextSelected()) {
            SelectableCharacter selectableCharacterFindStartCharFromSelection = this.textSelectionHelper.findStartCharFromSelection();
            SelectableCharacter selectableCharacterFindEndCharFromSelection = this.textSelectionHelper.findEndCharFromSelection();
            List<SelectableCharacter> selectableCharacters = this.textSelectionHelper.getSelectableOcrResult().getSelectableCharacters();
            if (!isHandleCrossed()) {
                updateHandle(this.handleStart, selectableCharacterFindStartCharFromSelection, selectableCharacterFindStartCharFromSelection);
                updateHandle(this.handleEnd, selectableCharacterFindEndCharFromSelection, selectableCharacterFindEndCharFromSelection);
                return;
            }
            int index = selectableCharacterFindEndCharFromSelection.getIndex() + 1;
            int size = selectableCharacters.size() - 1;
            if (index > size) {
                index = size;
            }
            int index2 = selectableCharacterFindStartCharFromSelection.getIndex() - 1;
            if (index2 < 0) {
                index2 = 0;
            }
            updateHandle(this.handleStart, selectableCharacterFindStartCharFromSelection, selectableCharacters.get(index));
            updateHandle(this.handleEnd, selectableCharacterFindEndCharFromSelection, selectableCharacters.get(index2));
        }
    }

    private final void updateTextSelection() {
        List<SelectableCharacter> selectableCharacters = this.textSelectionHelper.getSelectableOcrResult().getSelectableCharacters();
        SelectableCharacter selectedChar = this.handleStart.getSelectedChar();
        SelectableCharacter selectedChar2 = this.handleEnd.getSelectedChar();
        if (this.textSelectionHelper.getIsMultiSelectMode()) {
            Pair pairComputeTargetIndices = computeTargetIndices(selectedChar, selectedChar2);
            this.textSelectionHelper.updateFocusedRegionRange(((Number) pairComputeTargetIndices.f28131a).intValue(), ((Number) pairComputeTargetIndices.f28132b).intValue());
            return;
        }
        this.textSelectionHelper.clearAllSelection();
        if (!isHandleCrossed()) {
            this.textSelectionHelper.selectCharacters(selectableCharacters.get(selectedChar.getIndex()), selectableCharacters.get(selectedChar2.getIndex()));
        } else if (this.handleStart.isMoving()) {
            this.textSelectionHelper.selectCharacters(selectableCharacters.get(selectedChar2.getIndex() + 1), selectableCharacters.get(selectedChar.getIndex()));
        } else {
            this.textSelectionHelper.selectCharacters(selectableCharacters.get(selectedChar2.getIndex()), selectableCharacters.get(selectedChar.getIndex() - 1));
        }
    }

    public final void drawHandles(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        if (!isHandleNotEmpty() || this.isLongPress) {
            return;
        }
        this.handleStart.draw(canvas);
        this.handleEnd.draw(canvas);
    }

    public final Rect getEndHandlePosition() {
        return this.handleEnd.getTouchAreaRect();
    }

    public final Rect getStartHandlePosition() {
        return this.handleStart.getTouchAreaRect();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0084  */
    /* JADX WARN: Code duplicated, block: B:43:0x008f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0098  */
    /* JADX WARN: Code duplicated, block: B:47:0x009c  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3  */
    public final boolean handleTouchEvent(MotionEvent event) {
        TextExtractionDrawHelper.SelectionHandleListener selectionHandleListener;
        AbstractC6405j.m14278f(event, "event");
        int x2 = (int) (event.getX() + 0.5f);
        int y6 = (int) (event.getY() + 0.5f);
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            if (!this.textSelectionHelper.isTextSelected()) {
                return false;
            }
            if (this.handleStart.contains(x2, y6)) {
                this.handleStart.updateMovingState(Handle.MovingState.MOVING);
                this.textSelectionHelper.updateLastSelectedChar(true);
                TextExtractionDrawHelper.SelectionHandleListener selectionHandleListener2 = this.handleListener;
                if (selectionHandleListener2 != null) {
                    selectionHandleListener2.onHandleTouchDown();
                }
                return true;
            }
            if (!this.handleEnd.contains(x2, y6)) {
                return false;
            }
            this.handleEnd.updateMovingState(Handle.MovingState.MOVING);
            this.textSelectionHelper.updateLastSelectedChar(false);
            TextExtractionDrawHelper.SelectionHandleListener selectionHandleListener3 = this.handleListener;
            if (selectionHandleListener3 != null) {
                selectionHandleListener3.onHandleTouchDown();
            }
            return true;
        }
        if (actionMasked == 1) {
            this.touchedPoint = new Point(-1, -1);
            if (!isHandleMoving() || this.isLongPress) {
                if (isHandleMoving()) {
                    setHandleMovingStateToIdle();
                    if (this.textSelectionHelper.getIsMultiSelectMode()) {
                        this.textSelectionHelper.finalizeFocusedRegionRange();
                    }
                    updateHandlePositionWithAnimation();
                } else if (this.isLongPress) {
                    updateHandlePosition();
                }
                selectionHandleListener = this.handleListener;
                if (selectionHandleListener != null) {
                    selectionHandleListener.onHandleStop();
                }
                return true;
            }
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                this.touchedPoint = new Point(-1, -1);
                if (!isHandleMoving()) {
                }
                if (isHandleMoving()) {
                    setHandleMovingStateToIdle();
                    if (this.textSelectionHelper.getIsMultiSelectMode()) {
                        this.textSelectionHelper.finalizeFocusedRegionRange();
                    }
                    updateHandlePositionWithAnimation();
                } else if (this.isLongPress) {
                    updateHandlePosition();
                }
                selectionHandleListener = this.handleListener;
                if (selectionHandleListener != null) {
                    selectionHandleListener.onHandleStop();
                }
                return true;
            }
        } else {
            if (!isTouchPointMoved(x2, y6)) {
                return isHandleMoving() || this.isLongPress;
            }
            this.touchedPoint = getEffectiveTouchPoint(new Point(x2, y6));
            if (isHandleMoving() || this.isLongPress) {
                if (isHandleMoving()) {
                    moveWithHandle(x2, y6);
                    TextExtractionDrawHelper.SelectionHandleListener selectionHandleListener4 = this.handleListener;
                    if (selectionHandleListener4 != null) {
                        selectionHandleListener4.onHandleMove();
                    }
                } else if (this.isLongPress) {
                    moveWithLongPress(x2, y6);
                }
                this.textSelectionHelper.updateSelectedTextData();
                return true;
            }
        }
        return false;
    }

    public final boolean isHandleMoving() {
        return this.handleStart.isMoving() || this.handleEnd.isMoving();
    }

    /* JADX INFO: renamed from: isLongPress, reason: from getter */
    public final boolean getIsLongPress() {
        return this.isLongPress;
    }

    public final void resetMovingState(String reason) {
        AbstractC6405j.m14278f(reason, "reason");
        if (isHandleMoving()) {
            LibLogger.m5345w("HandleController", "resetMovingState(" + reason + ") called while handle is moving");
        }
        setHandleMovingStateToIdle();
    }

    public final void setEmpty() {
        this.handleStart.setEmpty();
        this.handleEnd.setEmpty();
    }

    public final void setHandleGradientColors(int[] colors, float[] positions) {
        AbstractC6405j.m14278f(colors, "colors");
        if (colors.length < 2) {
            LibLogger.m5345w("HandleController", "setHandleGradientColors ignored: needs at least 2 colors, got " + colors.length);
            return;
        }
        float[] fArrCopyOf = null;
        if (positions != null && positions.length != colors.length) {
            LibLogger.m5345w("HandleController", AbstractC6317a.m14167k("setHandleGradientColors: positions size (", ") != colors size (", "), falling back to evenly-spaced stops", positions.length, colors.length));
        } else if (positions != null) {
            fArrCopyOf = Arrays.copyOf(positions, positions.length);
            AbstractC6405j.m14277e(fArrCopyOf, "copyOf(...)");
        }
        int[] iArrCopyOf = Arrays.copyOf(colors, colors.length);
        AbstractC6405j.m14277e(iArrCopyOf, "copyOf(...)");
        this.handleStart.setGradientColors(iArrCopyOf);
        this.handleStart.setGradientPositions(fArrCopyOf);
        this.handleEnd.setGradientColors(iArrCopyOf);
        this.handleEnd.setGradientPositions(fArrCopyOf);
    }

    public final void setHandleGradientEnabled(boolean enabled) {
        this.handleStart.setGradientEnabled(enabled);
        this.handleEnd.setGradientEnabled(enabled);
    }

    public final void setHandleListener(TextExtractionDrawHelper.SelectionHandleListener selectionHandleListener) {
        this.handleListener = selectionHandleListener;
    }

    public final void setImageInfo(View teView) {
        AbstractC6405j.m14278f(teView, "teView");
        this.handleStart.setTeView(teView);
        this.handleEnd.setTeView(teView);
    }

    public final void setLongPress(boolean z9) {
        this.isLongPress = z9;
    }

    public final void setMovingHandleEnabled(boolean enabled) {
        this.handleStart.setMovingEnabled(enabled);
        this.handleEnd.setMovingEnabled(enabled);
    }

    public final void setOnDrawInvalidatedListener(Function0 listener) {
        this.handleStart.setOnDrawInvalidated(listener);
        this.handleEnd.setOnDrawInvalidated(listener);
    }

    public final void setScaleFactor(float scale) {
        float f11 = 1 / ((float) (((double) scale) + 1.0E-5d));
        this.handleStart.setScaleFactor(f11);
        this.handleEnd.setScaleFactor(f11);
        updateHandlePosition();
    }

    public final void updatePosition() {
        updateHandlePosition();
    }
}
