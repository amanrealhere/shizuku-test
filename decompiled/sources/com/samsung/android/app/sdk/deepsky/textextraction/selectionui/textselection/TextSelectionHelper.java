package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.textselection;

import android.graphics.Point;
import android.graphics.Rect;
import aq.C0731e;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectableBlock;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectableCharacter;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectableEntity;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectableLine;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectableOcrResult;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectableWord;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectionInfo;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper.VibrationHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.util.PointUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.util.VectorUtil;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7336s;
import mu.C7339v;
import p200hv.C5478g;
import p200hv.C5479h;
import p218ig.C5675a;
import p545x9.AbstractC11726g0;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00ad\u00012\u00020\u0001:\u0002\u00ad\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u00020\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010$\u001a\u00020\f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!¢\u0006\u0004\b$\u0010%J\u0013\u0010&\u001a\b\u0012\u0004\u0012\u00020!0\u0015¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0019¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020!¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020!¢\u0006\u0004\b,\u0010+J\r\u0010.\u001a\u00020-¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\u00020\f2\u0006\u00100\u001a\u00020\u000f¢\u0006\u0004\b1\u00102J\u0019\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n030\u0015¢\u0006\u0004\b4\u0010'J\r\u00105\u001a\u00020\f¢\u0006\u0004\b5\u0010\u0014J\r\u00106\u001a\u00020\f¢\u0006\u0004\b6\u0010\u0014J\r\u00108\u001a\u000207¢\u0006\u0004\b8\u00109J\u001d\u0010<\u001a\u00020\u000f2\u0006\u0010:\u001a\u0002072\u0006\u0010;\u001a\u000207¢\u0006\u0004\b<\u0010=J\u001d\u0010@\u001a\u00020\f2\u0006\u0010>\u001a\u0002072\u0006\u0010?\u001a\u000207¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\f¢\u0006\u0004\bB\u0010\u0014J\r\u0010C\u001a\u00020\f¢\u0006\u0004\bC\u0010\u0014J\r\u0010D\u001a\u00020-¢\u0006\u0004\bD\u0010/J\r\u0010E\u001a\u00020-¢\u0006\u0004\bE\u0010/J\r\u0010F\u001a\u00020-¢\u0006\u0004\bF\u0010/J\r\u0010G\u001a\u00020-¢\u0006\u0004\bG\u0010/J\u001d\u0010H\u001a\u00020\u000f2\u0006\u0010:\u001a\u0002072\u0006\u0010;\u001a\u000207¢\u0006\u0004\bH\u0010=J\u0017\u0010J\u001a\u0004\u0018\u00010!2\u0006\u0010I\u001a\u00020\n¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u0004\u0018\u00010!2\u0006\u0010I\u001a\u00020\n¢\u0006\u0004\bL\u0010KJ\u001f\u0010$\u001a\u00020\f2\u0006\u0010M\u001a\u0002072\u0006\u0010N\u001a\u000207H\u0002¢\u0006\u0004\b$\u0010AJ\u001f\u0010O\u001a\u00020\f2\u0006\u0010M\u001a\u0002072\u0006\u0010N\u001a\u000207H\u0002¢\u0006\u0004\bO\u0010AJ\u0013\u0010$\u001a\u00020\f*\u00020PH\u0002¢\u0006\u0004\b$\u0010QJ\u0013\u0010$\u001a\u00020\f*\u00020RH\u0002¢\u0006\u0004\b$\u0010SJ9\u0010X\u001a\u00020\f2\u0006\u0010T\u001a\u00020-2\u0006\u0010U\u001a\u00020-2\u000e\u0010V\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u0001032\b\b\u0002\u0010W\u001a\u000207H\u0002¢\u0006\u0004\bX\u0010YJ\u001b\u0010Z\u001a\u00020\u000f*\u00020P2\u0006\u0010T\u001a\u00020-H\u0002¢\u0006\u0004\bZ\u0010[J\u001b\u0010Z\u001a\u00020\u000f*\u00020R2\u0006\u0010T\u001a\u00020-H\u0002¢\u0006\u0004\bZ\u0010\\J\u000f\u0010]\u001a\u00020\fH\u0002¢\u0006\u0004\b]\u0010\u0014J!\u0010_\u001a\u0004\u0018\u00010^2\u0006\u0010:\u001a\u0002072\u0006\u0010;\u001a\u000207H\u0002¢\u0006\u0004\b_\u0010`J!\u0010a\u001a\u0004\u0018\u00010^2\u0006\u0010:\u001a\u0002072\u0006\u0010;\u001a\u000207H\u0002¢\u0006\u0004\ba\u0010`J\u001c\u0010c\u001a\u00020\u000f*\u00020^2\u0006\u0010b\u001a\u00020^H\u0082\u0004¢\u0006\u0004\bc\u0010dJ\u0017\u0010f\u001a\u00020\f2\u0006\u0010e\u001a\u00020^H\u0002¢\u0006\u0004\bf\u0010gJ\u0017\u0010i\u001a\u00020\f2\u0006\u0010h\u001a\u000207H\u0002¢\u0006\u0004\bi\u0010jJ\u001f\u0010m\u001a\u0002072\u0006\u0010k\u001a\u00020^2\u0006\u0010l\u001a\u00020^H\u0002¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u00020-H\u0002¢\u0006\u0004\bo\u0010/J\u001f\u0010r\u001a\u00020-2\u0006\u0010p\u001a\u00020-2\u0006\u0010q\u001a\u00020-H\u0002¢\u0006\u0004\br\u0010sJ\u001f\u0010t\u001a\u00020\u000f2\u0006\u0010:\u001a\u0002072\u0006\u0010;\u001a\u000207H\u0002¢\u0006\u0004\bt\u0010=J\u001f\u0010u\u001a\u00020\u000f2\u0006\u0010:\u001a\u0002072\u0006\u0010;\u001a\u000207H\u0002¢\u0006\u0004\bu\u0010=J\u0019\u0010v\u001a\u0004\u0018\u00010P2\u0006\u0010I\u001a\u00020\nH\u0002¢\u0006\u0004\bv\u0010wJ\u0019\u0010x\u001a\u0004\u0018\u00010R2\u0006\u0010I\u001a\u00020\nH\u0002¢\u0006\u0004\bx\u0010yJ\u0019\u0010z\u001a\u0004\u0018\u00010R2\u0006\u0010I\u001a\u00020\nH\u0002¢\u0006\u0004\bz\u0010yJ\u0019\u0010{\u001a\u0004\u0018\u00010R2\u0006\u0010I\u001a\u00020\nH\u0002¢\u0006\u0004\b{\u0010yJ\u0019\u0010}\u001a\u0004\u0018\u00010|2\u0006\u0010I\u001a\u00020\nH\u0002¢\u0006\u0004\b}\u0010~J$\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u007f\u001a\u00020|2\u0006\u0010I\u001a\u00020\nH\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J$\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u007f\u001a\u00020|2\u0006\u0010I\u001a\u00020\nH\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0081\u0001J%\u0010\u0084\u0001\u001a\u0004\u0018\u00010R2\u0007\u0010\u0083\u0001\u001a\u00020\u001e2\u0006\u0010I\u001a\u00020\nH\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J%\u0010\u0087\u0001\u001a\u0004\u0018\u00010!2\u0007\u0010\u0086\u0001\u001a\u00020R2\u0006\u0010I\u001a\u00020\nH\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u0089\u0001R\u001f\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020!0\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R,\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R*\u0010\u0093\u0001\u001a\u0004\u0018\u00010R8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0005\b\u0097\u0001\u0010SR,\u0010\u009a\u0001\u001a\u00030\u0098\u00012\b\u0010\u0099\u0001\u001a\u00030\u0098\u00018\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R*\u0010\u009e\u0001\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0005\b \u0001\u0010+\"\u0006\b¡\u0001\u0010¢\u0001R)\u0010£\u0001\u001a\u00020-2\u0007\u0010\u0099\u0001\u001a\u00020-8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0005\b¥\u0001\u0010/R'\u0010¦\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0005\b¦\u0001\u0010\u0011\"\u0005\b¨\u0001\u00102R\u001e\u0010ª\u0001\u001a\t\u0012\u0004\u0012\u00020^0©\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010\u008b\u0001R\u0019\u0010«\u0001\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001¨\u0006®\u0001"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/textselection/TextSelectionHelper;", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/helper/VibrationHelper;", "vibrationHelper", "<init>", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/helper/VibrationHelper;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;", "textData", "", "ratio", "Landroid/graphics/Point;", "centerOffset", "", "updateSelectableData", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;FLandroid/graphics/Point;)V", "", "isTextSelected", "()Z", "isAllTextSelected", "selectAll", "()V", "", "points", "selectWordsByPoints", "(Ljava/util/List;)V", "Landroid/graphics/Rect;", ImageConst.KEY_RECT, "acceptOverlap", "selectCharactersByRect", "(Landroid/graphics/Rect;Z)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableLine;", "getLastSelectedLine", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableLine;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;", "from", "to", "selectCharacters", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;)V", "getSelectedCharacters", "()Ljava/util/List;", "getBlockBoundingRect", "()Landroid/graphics/Rect;", "findStartCharFromSelection", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;", "findEndCharFromSelection", "", "getContentDescription", "()Ljava/lang/String;", "isStartHandle", "updateLastSelectedChar", "(Z)V", "", "makeHighlightPolyPerBlock", "clearAllSelection", "enterMultiSelectMode", "", "getSelectedRegionCount", "()I", "x", "y", "handleAreaTap", "(II)Z", "newStartIndex", "newEndIndex", "updateFocusedRegionRange", "(II)V", "finalizeFocusedRegionRange", "updateSelectedTextData", "getSelectedTextForTextClassification", "getSelectedTextForActionMode", "getLeftAdjacentStringFromSelection", "getRightAdjacentStringFromSelection", "startNewTextSelection", "point", "findTouchedCharacter", "(Landroid/graphics/Point;)Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;", "findNearestCharacter", "startIndexInclusive", "endIndexExclusive", "selectWords", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableEntity;", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableEntity;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableWord;", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableWord;)V", "caller", "kind", "poly", "index", "logEmptyCharacters", "(Ljava/lang/String;Ljava/lang/String;[Landroid/graphics/Point;I)V", "hasSelectableCharacters", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableEntity;Ljava/lang/String;)Z", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableWord;Ljava/lang/String;)Z", "syncIsSelectedFromRegions", "Lhv/h;", "findTouchedEntityRange", "(II)Lhv/h;", "findTouchedWordRange", "other", "overlapsWith", "(Lhv/h;Lhv/h;)Z", "range", "addNewFocusedRegion", "(Lhv/h;)V", "regionIndex", "removeFocusedRegionAndReassignFocus", "(I)V", "a", "b", "regionDistance", "(Lhv/h;Lhv/h;)I", "getSelectedTextForTextSelection", "lineSeparator", "blockSeparator", "getSelectedTextWithSeparator", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "setNewSelectedEntity", "setNewSelectedWord", "findTouchedEntity", "(Landroid/graphics/Point;)Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableEntity;", "findTouchedWord", "(Landroid/graphics/Point;)Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableWord;", "findTouchedWordStrict", "findNearestWord", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableBlock;", "findNearestBlock", "(Landroid/graphics/Point;)Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableBlock;", "block", "findNearestLineInBlock", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableBlock;Landroid/graphics/Point;)Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableLine;", "findNearestLineInBlockLineByLine", "line", "findNearestWordInLine", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableLine;Landroid/graphics/Point;)Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableWord;", "word", "findNearestCharacterInWord", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableWord;Landroid/graphics/Point;)Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/helper/VibrationHelper;", "selectableChars", "Ljava/util/List;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$OnSelectedTextChangeListener;", "onSelectedTextChangeListener", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$OnSelectedTextChangeListener;", "getOnSelectedTextChangeListener", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$OnSelectedTextChangeListener;", "setOnSelectedTextChangeListener", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$OnSelectedTextChangeListener;)V", "selectedWord", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableWord;", "getSelectedWord", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableWord;", "setSelectedWord", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableOcrResult;", "value", "selectableOcrResult", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableOcrResult;", "getSelectableOcrResult", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableOcrResult;", "lastSelectedChar", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;", "getLastSelectedChar", "setLastSelectedChar", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;)V", "selectedText", "Ljava/lang/String;", "getSelectedText", "isMultiSelectMode", "Z", "setMultiSelectMode", "", "selectedRegions", "focusedRegionIndex", "I", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TextSelectionHelper {
    private int focusedRegionIndex;
    private boolean isMultiSelectMode;
    private SelectableCharacter lastSelectedChar;
    private TextExtractionDrawHelper.OnSelectedTextChangeListener onSelectedTextChangeListener;
    private List<SelectableCharacter> selectableChars;
    private SelectableOcrResult selectableOcrResult;
    private final List<C5479h> selectedRegions;
    private String selectedText;
    private SelectableWord selectedWord;
    private final VibrationHelper vibrationHelper;

    public TextSelectionHelper(VibrationHelper vibrationHelper) {
        AbstractC6405j.m14278f(vibrationHelper, "vibrationHelper");
        this.vibrationHelper = vibrationHelper;
        this.selectableChars = C7339v.f30921a;
        this.selectableOcrResult = new SelectableOcrResult();
        this.selectedText = "";
        this.selectedRegions = new ArrayList();
        this.focusedRegionIndex = -1;
    }

    private final void addNewFocusedRegion(C5479h range) {
        selectCharacters(range.f25222a, range.f25223b + 1);
        this.selectedRegions.add(range);
        List<C5479h> list = this.selectedRegions;
        if (list.size() > 1) {
            AbstractC7336s.m15787q(list, new Comparator() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.selectionui.textselection.TextSelectionHelper$addNewFocusedRegion$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t5, T t8) {
                    return AbstractC11726g0.m21021b(Integer.valueOf(((C5479h) t5).f25222a), Integer.valueOf(((C5479h) t8).f25222a));
                }
            });
        }
        this.focusedRegionIndex = this.selectedRegions.indexOf(range);
    }

    private final SelectableBlock findNearestBlock(Point point) {
        float f11 = Float.MAX_VALUE;
        SelectableBlock selectableBlock = null;
        for (SelectableBlock selectableBlock2 : this.selectableOcrResult.getSelectableBlocks()) {
            float fCalcDistanceFromPointToPoly = VectorUtil.INSTANCE.calcDistanceFromPointToPoly(point, selectableBlock2.getPoly());
            if (fCalcDistanceFromPointToPoly < f11) {
                selectableBlock = selectableBlock2;
                f11 = fCalcDistanceFromPointToPoly;
            }
        }
        return selectableBlock;
    }

    private final SelectableCharacter findNearestCharacterInWord(SelectableWord word, Point point) {
        float f11 = Float.MAX_VALUE;
        SelectableCharacter selectableCharacter = null;
        for (SelectableCharacter selectableCharacter2 : word.getSelectableCharacters()) {
            float fCalcDistanceFromPointToPoly = VectorUtil.INSTANCE.calcDistanceFromPointToPoly(point, selectableCharacter2.getPoly());
            if (fCalcDistanceFromPointToPoly < f11) {
                selectableCharacter = selectableCharacter2;
                f11 = fCalcDistanceFromPointToPoly;
            }
        }
        return selectableCharacter;
    }

    private final SelectableLine findNearestLineInBlock(SelectableBlock block, Point point) {
        float f11 = Float.MAX_VALUE;
        SelectableLine selectableLine = null;
        for (SelectableLine selectableLine2 : block.getSelectableLines()) {
            float fCalcDistanceFromPointToPoly = VectorUtil.INSTANCE.calcDistanceFromPointToPoly(point, selectableLine2.getPoly());
            if (fCalcDistanceFromPointToPoly < f11) {
                selectableLine = selectableLine2;
                f11 = fCalcDistanceFromPointToPoly;
            }
        }
        return selectableLine;
    }

    private final SelectableLine findNearestLineInBlockLineByLine(SelectableBlock block, Point point) {
        return (SelectableLine) AbstractC7332o.m15722J(AbstractC7332o.m15754p0(block.getSelectableLines(), new C5675a(0, new C0731e(2, point))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int findNearestLineInBlockLineByLine$lambda$49(Point point, SelectableLine selectableLine, SelectableLine selectableLine2) {
        VectorUtil vectorUtil = VectorUtil.INSTANCE;
        float fCalcVerticalDistanceFromPointToPoly = vectorUtil.calcVerticalDistanceFromPointToPoly(point, selectableLine.getPoly());
        float fCalcVerticalDistanceFromPointToPoly2 = vectorUtil.calcVerticalDistanceFromPointToPoly(point, selectableLine2.getPoly());
        return fCalcVerticalDistanceFromPointToPoly == fCalcVerticalDistanceFromPointToPoly2 ? Float.compare(vectorUtil.calcHorizontalDistanceFromPointToPoly(point, selectableLine.getPoly()), vectorUtil.calcHorizontalDistanceFromPointToPoly(point, selectableLine2.getPoly())) : Float.compare(fCalcVerticalDistanceFromPointToPoly, fCalcVerticalDistanceFromPointToPoly2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int findNearestLineInBlockLineByLine$lambda$50(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    private final SelectableWord findNearestWord(Point point) {
        SelectableBlock selectableBlockFindNearestBlock = findNearestBlock(point);
        SelectableLine selectableLineFindNearestLineInBlockLineByLine = selectableBlockFindNearestBlock != null ? findNearestLineInBlockLineByLine(selectableBlockFindNearestBlock, point) : null;
        if (selectableLineFindNearestLineInBlockLineByLine != null) {
            return findNearestWordInLine(selectableLineFindNearestLineInBlockLineByLine, point);
        }
        return null;
    }

    private final SelectableWord findNearestWordInLine(SelectableLine line, Point point) {
        float f11 = Float.MAX_VALUE;
        SelectableWord selectableWord = null;
        for (SelectableWord selectableWord2 : line.getSelectableWords()) {
            float fCalcDistanceFromPointToPoly = VectorUtil.INSTANCE.calcDistanceFromPointToPoly(point, selectableWord2.getPoly());
            if (fCalcDistanceFromPointToPoly < f11 && AbstractC12165o.m21669X(selectableWord2.getData()).toString().length() > 0) {
                selectableWord = selectableWord2;
                f11 = fCalcDistanceFromPointToPoly;
            }
        }
        return selectableWord;
    }

    private final SelectableEntity findTouchedEntity(Point point) {
        for (SelectableEntity selectableEntity : this.selectableOcrResult.getSelectableEntities()) {
            Iterator<Point[]> it = selectableEntity.getPolyList().iterator();
            while (it.hasNext()) {
                if (PointUtil.INSTANCE.isPointInsidePoly(point, it.next())) {
                    return selectableEntity;
                }
            }
        }
        return null;
    }

    private final C5479h findTouchedEntityRange(int x2, int y6) {
        SelectableEntity selectableEntityFindTouchedEntity = findTouchedEntity(new Point(x2, y6));
        if (selectableEntityFindTouchedEntity == null) {
            return null;
        }
        SelectableCharacter selectableCharacter = (SelectableCharacter) AbstractC7332o.m15722J(selectableEntityFindTouchedEntity.getSelectableCharacters());
        SelectableCharacter selectableCharacter2 = (SelectableCharacter) AbstractC7332o.m15730R(selectableEntityFindTouchedEntity.getSelectableCharacters());
        if (selectableCharacter != null && selectableCharacter2 != null) {
            return new C5479h(selectableCharacter.getIndex(), selectableCharacter2.getIndex(), 1);
        }
        logEmptyCharacters$default(this, "findTouchedEntityRange", "entity", (Point[]) AbstractC7332o.m15722J(selectableEntityFindTouchedEntity.getPolyList()), 0, 8, null);
        return null;
    }

    private final SelectableWord findTouchedWord(Point point) {
        SelectableBlock selectableBlockFindNearestBlock = findNearestBlock(point);
        SelectableLine selectableLineFindNearestLineInBlock = selectableBlockFindNearestBlock != null ? findNearestLineInBlock(selectableBlockFindNearestBlock, point) : null;
        if (selectableLineFindNearestLineInBlock != null) {
            for (SelectableWord selectableWord : selectableLineFindNearestLineInBlock.getSelectableWords()) {
                if (PointUtil.INSTANCE.isPointInsidePoly(point, selectableWord.getPoly())) {
                    return AbstractC12165o.m21669X(selectableWord.getData()).toString().length() == 0 ? findNearestWord(point) : selectableWord;
                }
            }
        }
        return null;
    }

    private final C5479h findTouchedWordRange(int x2, int y6) {
        SelectableWord selectableWordFindTouchedWord = findTouchedWord(new Point(x2, y6));
        if (selectableWordFindTouchedWord == null) {
            return null;
        }
        SelectableCharacter selectableCharacter = (SelectableCharacter) AbstractC7332o.m15722J(selectableWordFindTouchedWord.getSelectableCharacters());
        SelectableCharacter selectableCharacter2 = (SelectableCharacter) AbstractC7332o.m15730R(selectableWordFindTouchedWord.getSelectableCharacters());
        if (selectableCharacter != null && selectableCharacter2 != null) {
            return new C5479h(selectableCharacter.getIndex(), selectableCharacter2.getIndex(), 1);
        }
        logEmptyCharacters("findTouchedWordRange", "word", selectableWordFindTouchedWord.getPoly(), selectableWordFindTouchedWord.getIndex());
        return null;
    }

    private final SelectableWord findTouchedWordStrict(Point point) {
        Object next;
        Iterator<T> it = this.selectableOcrResult.getSelectableWords().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (PointUtil.INSTANCE.isPointInsidePoly(point, ((SelectableWord) next).getPoly())) {
                return (SelectableWord) next;
            }
        }
        next = null;
        return (SelectableWord) next;
    }

    private final String getSelectedTextForTextSelection() {
        return getSelectedTextWithSeparator("\n", "\n");
    }

    private final String getSelectedTextWithSeparator(String lineSeparator, String blockSeparator) {
        StringBuilder sb2 = new StringBuilder();
        boolean z9 = false;
        for (SelectableBlock selectableBlock : this.selectableOcrResult.getSelectableBlocks()) {
            int i11 = 0;
            for (Object obj : selectableBlock.getSelectableLines()) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    AbstractC7333p.m15785o();
                    throw null;
                }
                Iterator<T> it = ((SelectableLine) obj).getSelectableWords().iterator();
                while (it.hasNext()) {
                    for (SelectableCharacter selectableCharacter : ((SelectableWord) it.next()).getSelectableCharacters()) {
                        if (selectableCharacter.getIsSelected()) {
                            if (!z9) {
                                z9 = true;
                            }
                            sb2.append(selectableCharacter.getData());
                        }
                        if (!selectableCharacter.getIsSelected() && z9) {
                            z9 = false;
                        }
                    }
                }
                if (z9 && i11 < selectableBlock.getSelectableLines().size() - 1) {
                    sb2.append(lineSeparator);
                }
                i11 = i12;
            }
            if (z9) {
                sb2.append(blockSeparator);
            }
        }
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return AbstractC12165o.m21669X(string).toString();
    }

    private final boolean hasSelectableCharacters(SelectableEntity selectableEntity, String str) {
        boolean zIsEmpty = selectableEntity.getSelectableCharacters().isEmpty();
        boolean z9 = !zIsEmpty;
        if (zIsEmpty) {
            logEmptyCharacters$default(this, str, "entity", (Point[]) AbstractC7332o.m15722J(selectableEntity.getPolyList()), 0, 8, null);
        }
        return z9;
    }

    private final void logEmptyCharacters(String caller, String kind, Point[] poly, int index) {
        LibLogger.m5345w("TextSelectionHelper", caller + " - " + kind + " has no selectable characters, skipped: index=" + index + " rect=" + (poly != null ? PointUtil.INSTANCE.polyToRect(poly) : null));
    }

    public static /* synthetic */ void logEmptyCharacters$default(TextSelectionHelper textSelectionHelper, String str, String str2, Point[] pointArr, int i11, int i12, Object obj) {
        if ((i12 & 8) != 0) {
            i11 = -1;
        }
        textSelectionHelper.logEmptyCharacters(str, str2, pointArr, i11);
    }

    private final boolean overlapsWith(C5479h c5479h, C5479h c5479h2) {
        return c5479h.f25222a <= c5479h2.f25223b && c5479h2.f25222a <= c5479h.f25223b;
    }

    private final int regionDistance(C5479h a11, C5479h b9) {
        int i11 = a11.f25223b;
        int i12 = b9.f25222a;
        if (i11 < i12) {
            return i12 - i11;
        }
        int i13 = b9.f25223b;
        int i14 = a11.f25222a;
        if (i13 < i14) {
            return i14 - i13;
        }
        return 0;
    }

    private final void removeFocusedRegionAndReassignFocus(int regionIndex) {
        int i11;
        C5479h c5479hRemove = this.selectedRegions.remove(regionIndex);
        int i12 = c5479hRemove.f25222a;
        int i13 = c5479hRemove.f25223b;
        if (i12 <= i13) {
            while (true) {
                this.selectableChars.get(i12).setSelected(false);
                if (i12 == i13) {
                    break;
                } else {
                    i12++;
                }
            }
        }
        if (this.selectedRegions.isEmpty()) {
            i11 = -1;
        } else {
            Iterator it = AbstractC7333p.m15777g(this.selectedRegions).iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            C5478g c5478g = (C5478g) it;
            int iNextInt = c5478g.nextInt();
            if (it.hasNext()) {
                int iRegionDistance = regionDistance(this.selectedRegions.get(iNextInt), c5479hRemove);
                do {
                    int iNextInt2 = c5478g.nextInt();
                    int iRegionDistance2 = regionDistance(this.selectedRegions.get(iNextInt2), c5479hRemove);
                    if (iRegionDistance > iRegionDistance2) {
                        iNextInt = iNextInt2;
                        iRegionDistance = iRegionDistance2;
                    }
                } while (it.hasNext());
            }
            i11 = iNextInt;
        }
        this.focusedRegionIndex = i11;
    }

    private final void selectCharacters(int startIndexInclusive, int endIndexExclusive) {
        while (startIndexInclusive < endIndexExclusive) {
            this.selectableChars.get(startIndexInclusive).setSelected(true);
            startIndexInclusive++;
        }
    }

    private final void selectWords(int startIndexInclusive, int endIndexExclusive) {
        List<SelectableWord> selectableWords = this.selectableOcrResult.getSelectableWords();
        while (startIndexInclusive < endIndexExclusive) {
            selectCharacters(selectableWords.get(startIndexInclusive));
            startIndexInclusive++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0040  */
    private final boolean setNewSelectedEntity(int x2, int y6) {
        if (this.selectableOcrResult.getSelectableBlocks().isEmpty()) {
            LibLogger.m5345w("TextSelectionHelper", "setNewSelectedEntity - no selectable blocks");
            return false;
        }
        SelectableEntity selectableEntityFindTouchedEntity = findTouchedEntity(new Point(x2, y6));
        if (selectableEntityFindTouchedEntity == null) {
            selectableEntityFindTouchedEntity = null;
        } else {
            if (!hasSelectableCharacters(selectableEntityFindTouchedEntity, "setNewSelectedEntity")) {
                selectableEntityFindTouchedEntity = null;
            }
            if (selectableEntityFindTouchedEntity != null) {
                clearAllSelection();
                selectCharacters(selectableEntityFindTouchedEntity);
                this.lastSelectedChar = (SelectableCharacter) AbstractC7332o.m15720H(selectableEntityFindTouchedEntity.getSelectableCharacters());
            } else {
                selectableEntityFindTouchedEntity = null;
            }
        }
        this.selectedWord = selectableEntityFindTouchedEntity != null ? this.selectableOcrResult.getWordContainingCharacter((SelectableCharacter) AbstractC7332o.m15720H(selectableEntityFindTouchedEntity.getSelectableCharacters())) : null;
        updateSelectedTextData();
        return selectableEntityFindTouchedEntity != null;
    }

    private final boolean setNewSelectedWord(int x2, int y6) {
        if (this.selectableOcrResult.getSelectableBlocks().isEmpty()) {
            LibLogger.m5345w("TextSelectionHelper", "setNewSelectedWord - no selectable blocks");
            return false;
        }
        SelectableWord selectableWordFindTouchedWord = findTouchedWord(new Point(x2, y6));
        SelectableWord selectableWord = null;
        if (selectableWordFindTouchedWord != null) {
            if (!hasSelectableCharacters(selectableWordFindTouchedWord, "setNewSelectedWord")) {
                selectableWordFindTouchedWord = null;
            }
            if (selectableWordFindTouchedWord != null) {
                clearAllSelection();
                selectCharacters(selectableWordFindTouchedWord);
                this.lastSelectedChar = (SelectableCharacter) AbstractC7332o.m15720H(selectableWordFindTouchedWord.getSelectableCharacters());
                selectableWord = selectableWordFindTouchedWord;
            }
        }
        this.selectedWord = selectableWord;
        updateSelectedTextData();
        return selectableWord != null;
    }

    private final void syncIsSelectedFromRegions() {
        Iterator<T> it = this.selectableChars.iterator();
        while (it.hasNext()) {
            ((SelectableCharacter) it.next()).setSelected(false);
        }
        for (C5479h c5479h : this.selectedRegions) {
            int i11 = c5479h.f25222a;
            int i12 = c5479h.f25223b;
            if (i11 <= i12) {
                while (true) {
                    if (i11 >= 0 && i11 < this.selectableChars.size()) {
                        this.selectableChars.get(i11).setSelected(true);
                    }
                    if (i11 != i12) {
                        i11++;
                    }
                }
            }
        }
    }

    public final void clearAllSelection() {
        Iterator<T> it = this.selectableChars.iterator();
        while (it.hasNext()) {
            ((SelectableCharacter) it.next()).setSelected(false);
        }
        this.selectedRegions.clear();
        this.focusedRegionIndex = -1;
        this.isMultiSelectMode = false;
    }

    public final void enterMultiSelectMode() {
        SelectableCharacter selectableCharacterFindStartCharFromSelection = findStartCharFromSelection();
        SelectableCharacter selectableCharacterFindEndCharFromSelection = findEndCharFromSelection();
        this.selectedRegions.clear();
        if (isTextSelected()) {
            this.selectedRegions.add(new C5479h(selectableCharacterFindStartCharFromSelection.getIndex(), selectableCharacterFindEndCharFromSelection.getIndex(), 1));
        }
        this.focusedRegionIndex = this.selectedRegions.isEmpty() ? -1 : 0;
        this.isMultiSelectMode = true;
    }

    public final void finalizeFocusedRegionRange() {
        int i11 = this.focusedRegionIndex;
        if (i11 < 0 || i11 >= this.selectedRegions.size()) {
            return;
        }
        C5479h c5479h = this.selectedRegions.get(this.focusedRegionIndex);
        this.selectedRegions.remove(this.focusedRegionIndex);
        Iterator<C5479h> it = this.selectedRegions.iterator();
        int i12 = 0;
        while (true) {
            if (!it.hasNext()) {
                i12 = -1;
                break;
            }
            if (overlapsWith(c5479h, it.next())) {
                break;
            } else {
                i12++;
            }
        }
        while (i12 != -1) {
            C5479h c5479hRemove = this.selectedRegions.remove(i12);
            C5479h c5479h2 = c5479h;
            C5479h c5479h3 = new C5479h(Math.min(c5479h2.f25222a, c5479hRemove.f25222a), Math.max(c5479h2.f25223b, c5479hRemove.f25223b), 1);
            Iterator<C5479h> it2 = this.selectedRegions.iterator();
            int i13 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i12 = -1;
                    break;
                } else {
                    if (overlapsWith(c5479h3, it2.next())) {
                        i12 = i13;
                        break;
                    }
                    i13++;
                }
            }
            c5479h = c5479h3;
        }
        this.selectedRegions.add(c5479h);
        List<C5479h> list = this.selectedRegions;
        if (list.size() > 1) {
            AbstractC7336s.m15787q(list, new Comparator() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.selectionui.textselection.TextSelectionHelper$finalizeFocusedRegionRange$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t5, T t8) {
                    return AbstractC11726g0.m21021b(Integer.valueOf(((C5479h) t5).f25222a), Integer.valueOf(((C5479h) t8).f25222a));
                }
            });
        }
        this.focusedRegionIndex = this.selectedRegions.indexOf(c5479h);
        syncIsSelectedFromRegions();
        updateSelectedTextData();
    }

    public final SelectableCharacter findEndCharFromSelection() {
        SelectableCharacter selectableCharacterPrevious;
        if (this.isMultiSelectMode) {
            C5479h c5479h = (C5479h) AbstractC7332o.m15723K(this.focusedRegionIndex, this.selectedRegions);
            if (c5479h == null) {
                return SelectableOcrResult.INSTANCE.getEMPTY_CHARACTER();
            }
            List<SelectableCharacter> list = this.selectableChars;
            int i11 = c5479h.f25223b;
            return (i11 < 0 || i11 >= list.size()) ? SelectableOcrResult.INSTANCE.getEMPTY_CHARACTER() : list.get(i11);
        }
        List<SelectableCharacter> list2 = this.selectableChars;
        ListIterator<SelectableCharacter> listIterator = list2.listIterator(list2.size());
        do {
            if (!listIterator.hasPrevious()) {
                selectableCharacterPrevious = null;
                break;
            }
            selectableCharacterPrevious = listIterator.previous();
        } while (!selectableCharacterPrevious.getIsSelected());
        SelectableCharacter selectableCharacter = selectableCharacterPrevious;
        return selectableCharacter == null ? SelectableOcrResult.INSTANCE.getEMPTY_CHARACTER() : selectableCharacter;
    }

    public final SelectableCharacter findNearestCharacter(Point point) {
        AbstractC6405j.m14278f(point, "point");
        SelectableWord selectableWordFindNearestWord = findNearestWord(point);
        if (selectableWordFindNearestWord != null) {
            return findNearestCharacterInWord(selectableWordFindNearestWord, point);
        }
        return null;
    }

    public final SelectableCharacter findStartCharFromSelection() {
        Object next;
        if (this.isMultiSelectMode) {
            C5479h c5479h = (C5479h) AbstractC7332o.m15723K(this.focusedRegionIndex, this.selectedRegions);
            if (c5479h == null) {
                return SelectableOcrResult.INSTANCE.getEMPTY_CHARACTER();
            }
            List<SelectableCharacter> list = this.selectableChars;
            int i11 = c5479h.f25222a;
            return (i11 < 0 || i11 >= list.size()) ? SelectableOcrResult.INSTANCE.getEMPTY_CHARACTER() : list.get(i11);
        }
        Iterator<T> it = this.selectableChars.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((SelectableCharacter) next).getIsSelected());
        SelectableCharacter selectableCharacter = (SelectableCharacter) next;
        return selectableCharacter == null ? SelectableOcrResult.INSTANCE.getEMPTY_CHARACTER() : selectableCharacter;
    }

    public final SelectableCharacter findTouchedCharacter(Point point) {
        AbstractC6405j.m14278f(point, "point");
        SelectableWord selectableWordFindTouchedWord = findTouchedWord(point);
        Object obj = null;
        if (selectableWordFindTouchedWord == null) {
            return null;
        }
        for (Object obj2 : selectableWordFindTouchedWord.getSelectableCharacters()) {
            if (PointUtil.INSTANCE.isPointInsidePoly(point, ((SelectableCharacter) obj2).getPoly())) {
                obj = obj2;
                break;
            }
        }
        return (SelectableCharacter) obj;
    }

    public final Rect getBlockBoundingRect() {
        VectorUtil vectorUtil = VectorUtil.INSTANCE;
        List<SelectableBlock> selectableBlocks = this.selectableOcrResult.getSelectableBlocks();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(selectableBlocks, 10));
        Iterator<T> it = selectableBlocks.iterator();
        while (it.hasNext()) {
            arrayList.add(((SelectableBlock) it.next()).getPoly());
        }
        return vectorUtil.calcBoundingRect(arrayList);
    }

    public final String getContentDescription() {
        return this.selectableOcrResult.getContentDescription();
    }

    public final SelectableCharacter getLastSelectedChar() {
        return this.lastSelectedChar;
    }

    public final SelectableLine getLastSelectedLine() {
        SelectableCharacter selectableCharacter = this.lastSelectedChar;
        if (selectableCharacter != null) {
            return this.selectableOcrResult.getLineContainingCharacter(selectableCharacter);
        }
        return null;
    }

    public final String getLeftAdjacentStringFromSelection() {
        if (!isTextSelected()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        int index = findStartCharFromSelection().getIndex();
        for (int i11 = 0; i11 < index; i11++) {
            sb2.append(this.selectableChars.get(i11).getData());
        }
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return AbstractC12165o.m21669X(string).toString();
    }

    public final String getRightAdjacentStringFromSelection() {
        if (!isTextSelected()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        int size = this.selectableChars.size();
        for (int index = findEndCharFromSelection().getIndex() + 1; index < size; index++) {
            sb2.append(this.selectableChars.get(index).getData());
        }
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return AbstractC12165o.m21669X(string).toString();
    }

    public final SelectableOcrResult getSelectableOcrResult() {
        return this.selectableOcrResult;
    }

    public final List<SelectableCharacter> getSelectedCharacters() {
        List<SelectableCharacter> list = this.selectableChars;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((SelectableCharacter) obj).getIsSelected()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final int getSelectedRegionCount() {
        return this.selectedRegions.size();
    }

    public final String getSelectedText() {
        return this.selectedText;
    }

    public final String getSelectedTextForActionMode() {
        return getSelectedTextWithSeparator(" ", "\n");
    }

    public final String getSelectedTextForTextClassification() {
        return getSelectedTextWithSeparator("\n", "\n\n");
    }

    public final SelectableWord getSelectedWord() {
        return this.selectedWord;
    }

    public final boolean handleAreaTap(int x2, int y6) {
        C5479h c5479hFindTouchedEntityRange = findTouchedEntityRange(x2, y6);
        int i11 = 0;
        if (c5479hFindTouchedEntityRange == null && (c5479hFindTouchedEntityRange = findTouchedWordRange(x2, y6)) == null) {
            return false;
        }
        Iterator<C5479h> it = this.selectedRegions.iterator();
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            }
            if (overlapsWith(it.next(), c5479hFindTouchedEntityRange)) {
                break;
            }
            i11++;
        }
        if (i11 == -1) {
            addNewFocusedRegion(c5479hFindTouchedEntityRange);
        } else if (i11 != this.focusedRegionIndex) {
            this.focusedRegionIndex = i11;
        } else {
            removeFocusedRegionAndReassignFocus(i11);
        }
        updateLastSelectedChar(true);
        updateSelectedTextData();
        return true;
    }

    public final boolean isAllTextSelected() {
        List<SelectableCharacter> list = this.selectableChars;
        if (list != null && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((SelectableCharacter) it.next()).getIsSelected()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: isMultiSelectMode, reason: from getter */
    public final boolean getIsMultiSelectMode() {
        return this.isMultiSelectMode;
    }

    public final boolean isTextSelected() {
        List<SelectableCharacter> list = this.selectableChars;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((SelectableCharacter) it.next()).getIsSelected()) {
                return true;
            }
        }
        return false;
    }

    public final List<Point[]> makeHighlightPolyPerBlock() {
        List<SelectableBlock> selectableBlocks = this.selectableOcrResult.getSelectableBlocks();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(selectableBlocks, 10));
        Iterator<T> it = selectableBlocks.iterator();
        while (it.hasNext()) {
            arrayList.add(((SelectableBlock) it.next()).getPoly());
        }
        return arrayList;
    }

    public final void selectAll() {
        Iterator<T> it = this.selectableChars.iterator();
        while (it.hasNext()) {
            ((SelectableCharacter) it.next()).setSelected(true);
        }
        this.selectedRegions.clear();
        if (!this.selectableChars.isEmpty()) {
            this.selectedRegions.add(new C5479h(0, AbstractC7333p.m15778h(this.selectableChars), 1));
        }
        this.focusedRegionIndex = this.selectedRegions.isEmpty() ? -1 : 0;
        updateLastSelectedChar(true);
    }

    public final void selectCharactersByRect(Rect rect, boolean acceptOverlap) {
        boolean zContains;
        Point[] poly;
        AbstractC6405j.m14278f(rect, "rect");
        clearAllSelection();
        List<SelectableCharacter> selectableCharacters = this.selectableOcrResult.getSelectableCharacters();
        ArrayList arrayList = new ArrayList();
        for (Object obj : selectableCharacters) {
            SelectableCharacter selectableCharacter = (SelectableCharacter) obj;
            if (acceptOverlap) {
                PointUtil pointUtil = PointUtil.INSTANCE;
                Point[] poly2 = pointUtil.toPoly(rect);
                OcrData.CharInfo originalCharInfo = selectableCharacter.getOriginalCharInfo();
                if (originalCharInfo == null || (poly = originalCharInfo.getPoly()) == null) {
                    poly = selectableCharacter.getPoly();
                }
                zContains = PointUtil.isPolyOverlapsPoly$default(pointUtil, poly2, poly, 0.0d, true, 4, null);
            } else {
                zContains = rect.contains(PointUtil.INSTANCE.polyToRect(selectableCharacter.getPoly()));
            }
            if (zContains) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((SelectableCharacter) it.next()).setSelected(true);
        }
    }

    public final void selectWordsByPoints(List<? extends Point> points) {
        AbstractC6405j.m14278f(points, "points");
        clearAllSelection();
        List<SelectableWord> selectableWords = this.selectableOcrResult.getSelectableWords();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(points, 10));
        Iterator<T> it = points.iterator();
        while (it.hasNext()) {
            SelectableWord selectableWordFindTouchedWordStrict = findTouchedWordStrict((Point) it.next());
            arrayList.add(Integer.valueOf(selectableWordFindTouchedWordStrict != null ? selectableWordFindTouchedWordStrict.getIndex() : -1));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue >= 0 && iIntValue < selectableWords.size()) {
                arrayList2.add(obj);
            }
        }
        Integer num = (Integer) AbstractC7332o.m15735W(arrayList2);
        Integer num2 = (Integer) AbstractC7332o.m15731S(arrayList2);
        if (num == null || num2 == null) {
            return;
        }
        selectWords(num.intValue(), num2.intValue() + 1);
        updateLastSelectedChar(true);
    }

    public final void setLastSelectedChar(SelectableCharacter selectableCharacter) {
        this.lastSelectedChar = selectableCharacter;
    }

    public final void setMultiSelectMode(boolean z9) {
        this.isMultiSelectMode = z9;
    }

    public final void setOnSelectedTextChangeListener(TextExtractionDrawHelper.OnSelectedTextChangeListener onSelectedTextChangeListener) {
        this.onSelectedTextChangeListener = onSelectedTextChangeListener;
    }

    public final void setSelectedWord(SelectableWord selectableWord) {
        this.selectedWord = selectableWord;
    }

    public final boolean startNewTextSelection(int x2, int y6) {
        return setNewSelectedEntity(x2, y6) || setNewSelectedWord(x2, y6);
    }

    public final void updateFocusedRegionRange(int newStartIndex, int newEndIndex) {
        int i11 = this.focusedRegionIndex;
        if (i11 < 0 || i11 >= this.selectedRegions.size()) {
            return;
        }
        this.selectedRegions.set(this.focusedRegionIndex, new C5479h(newStartIndex, newEndIndex, 1));
        syncIsSelectedFromRegions();
        updateSelectedTextData();
    }

    public final void updateLastSelectedChar(boolean isStartHandle) {
        this.lastSelectedChar = isStartHandle ? findStartCharFromSelection() : findEndCharFromSelection();
    }

    public final void updateSelectableData(TextData textData, float ratio, Point centerOffset) {
        AbstractC6405j.m14278f(textData, "textData");
        AbstractC6405j.m14278f(centerOffset, "centerOffset");
        SelectableOcrResult selectableOcrResult = new SelectableOcrResult(textData, ratio, centerOffset);
        this.selectableOcrResult = selectableOcrResult;
        this.selectableChars = selectableOcrResult.getSelectableCharacters();
    }

    public final void updateSelectedTextData() {
        String str = this.selectedText;
        String selectedTextForTextSelection = getSelectedTextForTextSelection();
        this.selectedText = selectedTextForTextSelection;
        if (AbstractC6405j.m14274b(str, selectedTextForTextSelection)) {
            return;
        }
        if (str.length() > 0 && this.selectedText.length() > 0) {
            this.vibrationHelper.hapticFeedback();
        }
        TextExtractionDrawHelper.OnSelectedTextChangeListener onSelectedTextChangeListener = this.onSelectedTextChangeListener;
        if (onSelectedTextChangeListener != null) {
            onSelectedTextChangeListener.onChanged(this.selectedText);
            String str2 = this.selectedText;
            List<SelectableCharacter> selectedCharacters = getSelectedCharacters();
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(selectedCharacters, 10));
            Iterator<T> it = selectedCharacters.iterator();
            while (it.hasNext()) {
                arrayList.add(((SelectableCharacter) it.next()).getPoly());
            }
            onSelectedTextChangeListener.onChanged(new SelectionInfo(str2, arrayList));
        }
    }

    public final void selectCharacters(SelectableCharacter from, SelectableCharacter to) {
        AbstractC6405j.m14278f(from, "from");
        AbstractC6405j.m14278f(to, "to");
        selectCharacters(from.getIndex(), to.getIndex() + 1);
    }

    private final boolean hasSelectableCharacters(SelectableWord selectableWord, String str) {
        boolean zIsEmpty = selectableWord.getSelectableCharacters().isEmpty();
        boolean z9 = !zIsEmpty;
        if (zIsEmpty) {
            logEmptyCharacters(str, "word", selectableWord.getPoly(), selectableWord.getIndex());
        }
        return z9;
    }

    private final void selectCharacters(SelectableEntity selectableEntity) {
        SelectableCharacter selectableCharacter = (SelectableCharacter) AbstractC7332o.m15722J(selectableEntity.getSelectableCharacters());
        SelectableCharacter selectableCharacter2 = (SelectableCharacter) AbstractC7332o.m15730R(selectableEntity.getSelectableCharacters());
        if (selectableCharacter != null && selectableCharacter2 != null) {
            selectCharacters(selectableCharacter, selectableCharacter2);
        } else {
            logEmptyCharacters$default(this, "selectCharacters", "entity", (Point[]) AbstractC7332o.m15722J(selectableEntity.getPolyList()), 0, 8, null);
        }
    }

    private final void selectCharacters(SelectableWord selectableWord) {
        SelectableCharacter selectableCharacter = (SelectableCharacter) AbstractC7332o.m15722J(selectableWord.getSelectableCharacters());
        SelectableCharacter selectableCharacter2 = (SelectableCharacter) AbstractC7332o.m15730R(selectableWord.getSelectableCharacters());
        if (selectableCharacter != null && selectableCharacter2 != null) {
            selectCharacters(selectableCharacter, selectableCharacter2);
        } else {
            logEmptyCharacters("selectCharacters", "word", selectableWord.getPoly(), selectableWord.getIndex());
        }
    }
}
