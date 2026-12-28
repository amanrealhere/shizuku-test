package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data;

import android.graphics.Point;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.EntityType;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.result.EntityData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.util.PointUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.util.VectorUtil;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0000\u0018\u0000 L2\u00020\u0001:\u0001LB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B!\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0002\u0010\nJ#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0010J-\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J7\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ3\u0010#\u001a\u00020\u00112\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0 2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b#\u0010$J\u001d\u0010&\u001a\u00020%2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b&\u0010'J;\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u000b2\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130\u000bH\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020%H\u0002¢\u0006\u0004\b.\u0010\u0003J\u000f\u0010/\u001a\u00020%H\u0002¢\u0006\u0004\b/\u0010\u0003J\u001f\u00102\u001a\u00020\u001c2\u0006\u00100\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u000eH\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020%H\u0002¢\u0006\u0004\b4\u0010\u0003J\u000f\u00105\u001a\u00020%H\u0002¢\u0006\u0004\b5\u0010\u0003J\u000f\u00106\u001a\u00020%H\u0002¢\u0006\u0004\b6\u0010\u0003J\r\u00108\u001a\u000207¢\u0006\u0004\b8\u00109J\u0015\u0010;\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\u0013¢\u0006\u0004\b;\u0010<J\u0015\u0010=\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\u0013¢\u0006\u0004\b=\u0010>J\u001f\u0010?\u001a\u00020\u001c2\u0006\u00100\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u000eH\u0007¢\u0006\u0004\b?\u00103J\u001d\u0010A\u001a\u00020\u001c2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\b0 H\u0007¢\u0006\u0004\bA\u0010BR\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001d\u0010G\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b8\u0006¢\u0006\f\n\u0004\bG\u0010D\u001a\u0004\b\u000f\u0010FR\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b8\u0006¢\u0006\f\n\u0004\bH\u0010D\u001a\u0004\b\u0012\u0010FR\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b8\u0006¢\u0006\f\n\u0004\bI\u0010D\u001a\u0004\b\u0014\u0010FR\u001d\u0010J\u001a\b\u0012\u0004\u0012\u00020+0\u000b8\u0006¢\u0006\f\n\u0004\bJ\u0010D\u001a\u0004\bK\u0010F¨\u0006M"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableOcrResult;", "", "<init>", "()V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;", "textData", "", "ratio", "Landroid/graphics/Point;", "centerOffset", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;FLandroid/graphics/Point;)V", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableBlock;", "blocks", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableLine;", "getSelectableLines", "(Ljava/util/List;)Ljava/util/List;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableWord;", "getSelectableWords", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;", "getSelectableCharacters", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", "ocrData", "createSelectableBlocks", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;FLandroid/graphics/Point;)Ljava/util/List;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$WordInfo;", "word", "nextWord", "", "isLineVertical", "createEmptySpaceBetweenWords", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$WordInfo;Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$WordInfo;FLandroid/graphics/Point;Z)Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableWord;", "", "wordPoly", "nextWordPoly", "createEmptySpaceWord", "([Landroid/graphics/Point;[Landroid/graphics/Point;Z)Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableWord;", "", "mergeSameRowLines", "(Ljava/util/List;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/EntityData;", "entityData", "selectableChars", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableEntity;", "createSelectableEntities", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/EntityData;FLandroid/graphics/Point;Ljava/util/List;)Ljava/util/List;", "adjustSelectableRegions", "adjustSelectableLines", "line0", "line1", "isLineParallel", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableLine;Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableLine;)Z", "adjustSelectableRegionOfWordsAndChars", "adjustSelectableRegionsOfEntities", "adjustSelectableEntityDrawInfo", "", "getContentDescription", "()Ljava/lang/String;", "char", "getLineContainingCharacter", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;)Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableLine;", "getWordContainingCharacter", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;)Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableWord;", "isSameRow", "poly", "isMalformedQuad", "([Landroid/graphics/Point;)Z", "selectableBlocks", "Ljava/util/List;", "getSelectableBlocks", "()Ljava/util/List;", "selectableLines", "selectableWords", "selectableCharacters", "selectableEntities", "getSelectableEntities", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class SelectableOcrResult {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final SelectableCharacter EMPTY_CHARACTER = new SelectableCharacter("", new Point[]{new Point(0, 0), new Point(0, 0), new Point(0, 0), new Point(0, 0)}, false, null);
    private final List<SelectableBlock> selectableBlocks;
    private final List<SelectableCharacter> selectableCharacters;
    private final List<SelectableEntity> selectableEntities;
    private final List<SelectableLine> selectableLines;
    private final List<SelectableWord> selectableWords;

    @Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableOcrResult$Companion;", "", "<init>", "()V", "TAG", "", "ADJUST_LINE_TILT_THRESHOLD", "", "ADJUST_LINE_ANGLE_THRESHOLD", "", "ADJUST_LINE_HEIGHT_THRESHOLD", "", "SAME_ROW_OVERLAP_THRESHOLD", "SAME_ROW_MAX_GAP_RATIO", "EMPTY_CHARACTER", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;", "getEMPTY_CHARACTER", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableCharacter;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SelectableCharacter getEMPTY_CHARACTER() {
            return SelectableOcrResult.EMPTY_CHARACTER;
        }

        private Companion() {
        }
    }

    public SelectableOcrResult() {
        C7339v c7339v = C7339v.f30921a;
        this.selectableBlocks = c7339v;
        this.selectableLines = c7339v;
        this.selectableWords = c7339v;
        this.selectableCharacters = c7339v;
        this.selectableEntities = c7339v;
    }

    private final void adjustSelectableEntityDrawInfo() {
        for (SelectableEntity selectableEntity : this.selectableEntities) {
            for (Pair pair : AbstractC7332o.m15715C0(selectableEntity.getUnderlineList(), selectableEntity.getOverlappingLines())) {
                Underline underline = (Underline) pair.f28131a;
                SelectableLine selectableLine = (SelectableLine) pair.f28132b;
                Point point = selectableLine.getPoly()[3];
                Point point2 = selectableLine.getPoly()[2];
                if (underline.getTo().x != underline.getFrom().x && point2.x != point.x) {
                    if (underline.getFrom().y >= underline.getTo().y) {
                        underline.getFrom().y = ((-((underline.getTo().x - underline.getFrom().x) * (point2.y - point.y))) / (point2.x - point.x)) + underline.getTo().y;
                    } else {
                        underline.getTo().y = (((underline.getTo().x - underline.getFrom().x) * (point2.y - point.y)) / (point2.x - point.x)) + underline.getFrom().y;
                    }
                }
            }
        }
    }

    private final void adjustSelectableLines() {
        for (SelectableBlock selectableBlock : this.selectableBlocks) {
            int i11 = 0;
            for (SelectableLine selectableLine : selectableBlock.getSelectableLines()) {
                int i12 = i11 + 1;
                if (i11 != selectableBlock.getSelectableLines().size() - 1) {
                    SelectableLine selectableLine2 = selectableBlock.getSelectableLines().get(i12);
                    if (isLineParallel(selectableLine, selectableLine2)) {
                        Point[] pointArr = {selectableLine.getPoly()[1], selectableLine.getPoly()[2]};
                        Point[] pointArr2 = {selectableLine.getPoly()[0], selectableLine.getPoly()[3]};
                        Point[] pointArr3 = {selectableLine2.getPoly()[0], selectableLine2.getPoly()[1]};
                        Point[] poly = selectableLine.getPoly();
                        VectorUtil vectorUtil = VectorUtil.INSTANCE;
                        Point pointCalcIntersectionOfLines = vectorUtil.calcIntersectionOfLines(pointArr, pointArr3);
                        if (pointCalcIntersectionOfLines == null) {
                            pointCalcIntersectionOfLines = selectableLine.getPoly()[2];
                        }
                        poly[2] = pointCalcIntersectionOfLines;
                        Point[] poly2 = selectableLine.getPoly();
                        Point pointCalcIntersectionOfLines2 = vectorUtil.calcIntersectionOfLines(pointArr2, pointArr3);
                        if (pointCalcIntersectionOfLines2 == null) {
                            pointCalcIntersectionOfLines2 = selectableLine.getPoly()[3];
                        }
                        poly2[3] = pointCalcIntersectionOfLines2;
                    }
                }
                i11 = i12;
            }
        }
    }

    private final void adjustSelectableRegionOfWordsAndChars() {
        Iterator<SelectableBlock> it = this.selectableBlocks.iterator();
        while (it.hasNext()) {
            for (SelectableLine selectableLine : it.next().getSelectableLines()) {
                Point point = new Point(-1, -1);
                Point point2 = new Point(-1, -1);
                int i11 = 0;
                for (SelectableWord selectableWord : selectableLine.getSelectableWords()) {
                    int i12 = i11 + 1;
                    Point[] pointArrCalcMinAreaPoly = VectorUtil.INSTANCE.calcMinAreaPoly(selectableWord.getPoly(), selectableLine.getPoly());
                    char c11 = 2;
                    if (i11 != 0) {
                        Point[] poly = selectableLine.getSelectableWords().get(i11 - 1).getPoly();
                        pointArrCalcMinAreaPoly[0] = poly[1];
                        pointArrCalcMinAreaPoly[3] = poly[2];
                    }
                    selectableWord.setPoly(pointArrCalcMinAreaPoly);
                    for (SelectableCharacter selectableCharacter : selectableWord.getSelectableCharacters()) {
                        char c12 = c11;
                        Point[] pointArrCalcMinAreaPoly2 = VectorUtil.INSTANCE.calcMinAreaPoly(selectableCharacter.getPoly(), selectableLine.getPoly());
                        if (AbstractC6405j.m14274b(point, new Point(-1, -1)) && AbstractC6405j.m14274b(point2, new Point(-1, -1))) {
                            point = pointArrCalcMinAreaPoly2[0];
                            point2 = pointArrCalcMinAreaPoly2[3];
                        }
                        Object[] objArrCopyOf = Arrays.copyOf(pointArrCalcMinAreaPoly2, pointArrCalcMinAreaPoly2.length);
                        AbstractC6405j.m14277e(objArrCopyOf, "copyOf(...)");
                        Point[] pointArr = (Point[]) objArrCopyOf;
                        pointArr[0] = point;
                        pointArr[3] = point2;
                        if (!isMalformedQuad(pointArr)) {
                            pointArrCalcMinAreaPoly2 = pointArr;
                        }
                        selectableCharacter.setPoly(pointArrCalcMinAreaPoly2);
                        point = pointArrCalcMinAreaPoly2[1];
                        point2 = pointArrCalcMinAreaPoly2[c12];
                        c11 = c12;
                    }
                    i11 = i12;
                }
            }
        }
    }

    private final void adjustSelectableRegions() {
        adjustSelectableRegionOfWordsAndChars();
        adjustSelectableRegionsOfEntities();
        adjustSelectableEntityDrawInfo();
    }

    private final void adjustSelectableRegionsOfEntities() {
        for (SelectableEntity selectableEntity : this.selectableEntities) {
            ArrayList arrayList = new ArrayList();
            List<Point[]> polyList = selectableEntity.getPolyList();
            List<SelectableLine> overlappingLines = selectableEntity.getOverlappingLines();
            Iterator<T> it = polyList.iterator();
            Iterator<T> it2 = overlappingLines.iterator();
            ArrayList arrayList2 = new ArrayList(Math.min(AbstractC7333p.m15774d(polyList, 10), AbstractC7333p.m15774d(overlappingLines, 10)));
            while (it.hasNext() && it2.hasNext()) {
                Object next = it.next();
                SelectableLine selectableLine = (SelectableLine) it2.next();
                arrayList2.add(Boolean.valueOf(arrayList.add(VectorUtil.INSTANCE.calcMinAreaPoly((Point[]) next, selectableLine.getPoly()))));
            }
            selectableEntity.setPolyList(arrayList);
        }
    }

    private final SelectableWord createEmptySpaceBetweenWords(OcrData.WordInfo word, OcrData.WordInfo nextWord, float ratio, Point centerOffset, boolean isLineVertical) {
        PointUtil pointUtil = PointUtil.INSTANCE;
        return createEmptySpaceWord(pointUtil.getTransformedPoly(word.getPoly(), ratio, centerOffset), pointUtil.getTransformedPoly(nextWord.getPoly(), ratio, centerOffset), isLineVertical);
    }

    private final SelectableWord createEmptySpaceWord(Point[] wordPoly, Point[] nextWordPoly, boolean isLineVertical) {
        Point[] pointArr;
        if (PointUtil.isPolyOverlapsPoly$default(PointUtil.INSTANCE, wordPoly, nextWordPoly, 0.0d, false, 8, null)) {
            Point point = wordPoly[1];
            pointArr = new Point[]{point, point, wordPoly[2], wordPoly[2]};
        } else {
            pointArr = new Point[]{wordPoly[1], nextWordPoly[0], nextWordPoly[3], wordPoly[2]};
        }
        SelectableWord selectableWord = new SelectableWord(" ", pointArr);
        selectableWord.getSelectableCharacters().add(new SelectableCharacter(" ", pointArr, isLineVertical, null));
        return selectableWord;
    }

    private final List<SelectableBlock> createSelectableBlocks(OcrData ocrData, float ratio, Point centerOffset) {
        ArrayList arrayList = new ArrayList();
        for (OcrData.BlockInfo blockInfo : ocrData.getBlockList()) {
            SelectableBlock selectableBlock = new SelectableBlock(blockInfo.toString(), PointUtil.INSTANCE.getTransformedPoly(blockInfo.getPoly(), ratio, centerOffset));
            arrayList.add(selectableBlock);
            for (OcrData.LineInfo lineInfo : blockInfo.getLineList()) {
                PointUtil pointUtil = PointUtil.INSTANCE;
                Point[] transformedPoly = pointUtil.getTransformedPoly(lineInfo.getPoly(), ratio, centerOffset);
                boolean zIsVertical = pointUtil.isVertical(transformedPoly);
                SelectableLine selectableLine = new SelectableLine(lineInfo.toString(), transformedPoly, zIsVertical);
                selectableBlock.getSelectableLines().add(selectableLine);
                int i11 = 0;
                for (OcrData.WordInfo wordInfo : lineInfo.getWordList()) {
                    int i12 = i11 + 1;
                    SelectableWord selectableWord = new SelectableWord(wordInfo.toString(), PointUtil.INSTANCE.getTransformedPoly(wordInfo.getPoly(), ratio, centerOffset));
                    selectableLine.getSelectableWords().add(selectableWord);
                    for (Iterator<OcrData.CharInfo> it = wordInfo.getCharList().iterator(); it.hasNext(); it = it) {
                        OcrData.CharInfo next = it.next();
                        selectableWord.getSelectableCharacters().add(new SelectableCharacter(next.getText(), PointUtil.INSTANCE.getTransformedPoly(next.getPoly(), ratio, centerOffset), zIsVertical, next));
                        wordInfo = wordInfo;
                        ratio = ratio;
                    }
                    OcrData.WordInfo wordInfo2 = wordInfo;
                    if (i11 != lineInfo.getWordList().size() - 1) {
                        selectableLine.getSelectableWords().add(createEmptySpaceBetweenWords(wordInfo2, lineInfo.getWordList().get(i12), ratio, centerOffset, zIsVertical));
                    }
                    ratio = ratio;
                    centerOffset = centerOffset;
                    i11 = i12;
                }
                ratio = ratio;
                centerOffset = centerOffset;
            }
        }
        return arrayList;
    }

    private final List<SelectableEntity> createSelectableEntities(EntityData entityData, float ratio, Point centerOffset, List<SelectableCharacter> selectableChars) {
        ArrayList arrayList = new ArrayList();
        for (EntityData.EntityInfo entityInfo : entityData.getEntityList()) {
            ArrayList<Point[]> arrayList2 = new ArrayList();
            for (Point[] pointArr : entityInfo.getPolyList()) {
                if (pointArr.length == 4) {
                    arrayList2.add(PointUtil.INSTANCE.getTransformedPoly(pointArr, ratio, centerOffset));
                }
            }
            String text = entityInfo.getText();
            EntityType entityType = EntityType.INSTANCE.toEntityType(entityInfo.getType());
            ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
            for (Point[] pointArr2 : arrayList2) {
                arrayList3.add(new Underline(new Point(pointArr2[3]), new Point(pointArr2[2])));
            }
            SelectableEntity selectableEntity = new SelectableEntity(text, entityType, arrayList2, arrayList3);
            for (Point[] pointArr3 : selectableEntity.getPolyList()) {
                for (SelectableCharacter selectableCharacter : selectableChars) {
                    if (PointUtil.isPolyOverlapsPoly$default(PointUtil.INSTANCE, pointArr3, selectableCharacter.getPoly(), 0.0d, false, 12, null)) {
                        SelectableLine lineContainingCharacter = getLineContainingCharacter(selectableCharacter);
                        if (!selectableEntity.getOverlappingLines().contains(lineContainingCharacter)) {
                            selectableEntity.getOverlappingLines().add(lineContainingCharacter);
                        }
                        selectableEntity.getSelectableCharacters().add(selectableCharacter);
                    }
                }
            }
            if (selectableEntity.getSelectableCharacters().isEmpty()) {
                LibLogger.m5344i("SelectableOcrResult", "Selectable characters not detected, entity " + entityInfo.getText() + " is skipped");
            } else if (selectableEntity.getPolyList().size() != selectableEntity.getOverlappingLines().size()) {
                int size = selectableEntity.getPolyList().size();
                int size2 = selectableEntity.getOverlappingLines().size();
                String text2 = entityInfo.getText();
                StringBuilder sbM8502s = AbstractC2834b.m8502s("size of polyList(", ") and overlappingLines(", ") does not match, entity ", size, size2);
                sbM8502s.append(text2);
                sbM8502s.append(" is skipped");
                LibLogger.m5345w("SelectableOcrResult", sbM8502s.toString());
            } else {
                arrayList.add(selectableEntity);
            }
        }
        return arrayList;
    }

    private final List<SelectableLine> getSelectableLines(List<SelectableBlock> blocks) {
        ArrayList arrayList = new ArrayList();
        Iterator<SelectableBlock> it = blocks.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getSelectableLines());
        }
        return arrayList;
    }

    private final boolean isLineParallel(SelectableLine line0, SelectableLine line1) {
        Point[] pointArr = {line0.getPoly()[3], line0.getPoly()[2]};
        Point[] pointArr2 = {line1.getPoly()[0], line1.getPoly()[1]};
        VectorUtil vectorUtil = VectorUtil.INSTANCE;
        return !vectorUtil.isTilted(line0.getPoly(), 5.0f) && vectorUtil.calcAngleBetweenLines(pointArr, pointArr2) < 5 && ((double) Math.abs(pointArr[0].y - pointArr2[0].y)) < ((double) vectorUtil.calcDistanceFromPointToPoint(line0.getPoly()[0], line0.getPoly()[3])) * 0.3d && ((double) Math.abs(pointArr[1].y - pointArr2[1].y)) < ((double) vectorUtil.calcDistanceFromPointToPoint(line0.getPoly()[1], line0.getPoly()[2])) * 0.3d;
    }

    private static final long isMalformedQuad$crossProduct(Point point, Point point2) {
        return (((long) point.x) * ((long) point2.y)) - (((long) point.y) * ((long) point2.x));
    }

    private static final long isMalformedQuad$lengthSq(Point point) {
        int i11 = point.x;
        long j11 = ((long) i11) * ((long) i11);
        int i12 = point.y;
        return (((long) i12) * ((long) i12)) + j11;
    }

    private final void mergeSameRowLines(List<SelectableBlock> blocks) {
        for (SelectableBlock selectableBlock : blocks) {
            int i11 = 0;
            while (i11 < selectableBlock.getSelectableLines().size() - 1) {
                SelectableLine selectableLine = selectableBlock.getSelectableLines().get(i11);
                int i12 = i11 + 1;
                SelectableLine selectableLine2 = selectableBlock.getSelectableLines().get(i12);
                if (isSameRow(selectableLine, selectableLine2)) {
                    LibLogger.m5341d("SelectableOcrResult", AbstractC2834b.m8494k("mergeSameRowLines - merging OCR-split same-row lines: '", selectableLine.getData(), "' + '", selectableLine2.getData(), "'"));
                    boolean z9 = Math.min(selectableLine.getPoly()[0].x, selectableLine.getPoly()[3].x) <= Math.min(selectableLine2.getPoly()[0].x, selectableLine2.getPoly()[3].x);
                    SelectableLine selectableLine3 = z9 ? selectableLine : selectableLine2;
                    if (!z9) {
                        selectableLine2 = selectableLine;
                    }
                    ArrayList arrayList = new ArrayList(selectableLine3.getSelectableWords());
                    SelectableWord selectableWord = (SelectableWord) AbstractC7332o.m15730R(selectableLine3.getSelectableWords());
                    SelectableWord selectableWord2 = (SelectableWord) AbstractC7332o.m15722J(selectableLine2.getSelectableWords());
                    if (selectableWord != null && selectableWord2 != null) {
                        arrayList.add(createEmptySpaceWord(selectableWord.getPoly(), selectableWord2.getPoly(), selectableLine.getIsVertical()));
                    }
                    arrayList.addAll(selectableLine2.getSelectableWords());
                    selectableLine.getSelectableWords().clear();
                    selectableLine.getSelectableWords().addAll(arrayList);
                    selectableLine.setPoly(new Point[]{selectableLine3.getPoly()[0], selectableLine2.getPoly()[1], selectableLine2.getPoly()[2], selectableLine3.getPoly()[3]});
                    selectableLine.setVertical(PointUtil.INSTANCE.isVertical(selectableLine.getPoly()));
                    selectableBlock.getSelectableLines().remove(i12);
                } else {
                    i11 = i12;
                }
            }
        }
    }

    public final String getContentDescription() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<SelectableWord> it = this.selectableWords.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().getData());
        }
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return AbstractC12165o.m21669X(string).toString();
    }

    public final SelectableLine getLineContainingCharacter(SelectableCharacter selectableCharacter) {
        AbstractC6405j.m14278f(selectableCharacter, "char");
        for (SelectableLine selectableLine : this.selectableLines) {
            if (selectableLine.getSelectableCharacters().contains(selectableCharacter)) {
                return selectableLine;
            }
        }
        return (SelectableLine) AbstractC7332o.m15720H(this.selectableLines);
    }

    public final List<SelectableBlock> getSelectableBlocks() {
        return this.selectableBlocks;
    }

    public final List<SelectableCharacter> getSelectableCharacters() {
        return this.selectableCharacters;
    }

    public final List<SelectableEntity> getSelectableEntities() {
        return this.selectableEntities;
    }

    public final List<SelectableWord> getSelectableWords() {
        return this.selectableWords;
    }

    public final SelectableWord getWordContainingCharacter(SelectableCharacter selectableCharacter) {
        AbstractC6405j.m14278f(selectableCharacter, "char");
        for (SelectableWord selectableWord : this.selectableWords) {
            if (selectableWord.getSelectableCharacters().contains(selectableCharacter)) {
                return selectableWord;
            }
        }
        return (SelectableWord) AbstractC7332o.m15720H(this.selectableWords);
    }

    public final boolean isMalformedQuad(Point[] poly) {
        AbstractC6405j.m14278f(poly, "poly");
        if (poly.length != 4) {
            return false;
        }
        Point point = poly[1];
        int i11 = point.x;
        Point point2 = poly[0];
        Point point3 = new Point(i11 - point2.x, point.y - point2.y);
        Point point4 = poly[2];
        int i12 = point4.x;
        Point point5 = poly[3];
        Point point6 = new Point(i12 - point5.x, point4.y - point5.y);
        Point point7 = poly[3];
        int i13 = point7.x;
        Point point8 = poly[0];
        Point point9 = new Point(i13 - point8.x, point7.y - point8.y);
        Point point10 = poly[2];
        int i14 = point10.x;
        Point point11 = poly[1];
        Point point12 = new Point(i14 - point11.x, point10.y - point11.y);
        if (isMalformedQuad$lengthSq(point3) != 0 && isMalformedQuad$lengthSq(point6) != 0 && isMalformedQuad$lengthSq(point9) != 0 && isMalformedQuad$lengthSq(point12) != 0) {
            Point point13 = poly[1];
            int i15 = point13.x;
            Point point14 = poly[0];
            Point point15 = new Point(i15 - point14.x, point13.y - point14.y);
            Point point16 = poly[2];
            int i16 = point16.x;
            Point point17 = poly[1];
            Point point18 = new Point(i16 - point17.x, point16.y - point17.y);
            Point point19 = poly[3];
            int i17 = point19.x;
            Point point20 = poly[2];
            Point point21 = new Point(i17 - point20.x, point19.y - point20.y);
            Point point22 = poly[0];
            int i18 = point22.x;
            Point point23 = poly[3];
            Point point24 = new Point(i18 - point23.x, point22.y - point23.y);
            long jIsMalformedQuad$crossProduct = isMalformedQuad$crossProduct(point15, point18);
            long jIsMalformedQuad$crossProduct2 = isMalformedQuad$crossProduct(point18, point21);
            long jIsMalformedQuad$crossProduct3 = isMalformedQuad$crossProduct(point21, point24);
            long jIsMalformedQuad$crossProduct4 = isMalformedQuad$crossProduct(point24, point15);
            if ((jIsMalformedQuad$crossProduct >= 0 && jIsMalformedQuad$crossProduct2 >= 0 && jIsMalformedQuad$crossProduct3 >= 0 && jIsMalformedQuad$crossProduct4 >= 0) || (jIsMalformedQuad$crossProduct <= 0 && jIsMalformedQuad$crossProduct2 <= 0 && jIsMalformedQuad$crossProduct3 <= 0 && jIsMalformedQuad$crossProduct4 <= 0)) {
                return false;
            }
        }
        return true;
    }

    public final boolean isSameRow(SelectableLine line0, SelectableLine line1) {
        AbstractC6405j.m14278f(line0, "line0");
        AbstractC6405j.m14278f(line1, "line1");
        if (!line0.getIsVertical() && !line1.getIsVertical()) {
            int iMin = Math.min(line0.getPoly()[0].y, line0.getPoly()[1].y);
            int iMax = Math.max(line0.getPoly()[2].y, line0.getPoly()[3].y);
            int iMin2 = Math.min(line1.getPoly()[0].y, line1.getPoly()[1].y);
            int iMax2 = Math.max(line1.getPoly()[2].y, line1.getPoly()[3].y);
            int iMin3 = Math.min(iMax, iMax2) - Math.max(iMin, iMin2);
            if (iMin3 < 0) {
                iMin3 = 0;
            }
            int iMin4 = Math.min(iMax - iMin, iMax2 - iMin2);
            if (iMin4 > 0) {
                float f11 = iMin4;
                if (iMin3 / f11 > 0.5f) {
                    int iMin5 = Math.min(line0.getPoly()[0].x, line0.getPoly()[3].x);
                    int iMax3 = Math.max(line0.getPoly()[1].x, line0.getPoly()[2].x);
                    int iMin6 = Math.min(line1.getPoly()[0].x, line1.getPoly()[3].x);
                    int iMax4 = Math.max(line1.getPoly()[1].x, line1.getPoly()[2].x);
                    if (iMax3 >= iMin6 && iMax4 >= iMin5) {
                        return false;
                    }
                    if ((iMax3 < iMin6 ? iMin6 - iMax3 : iMin5 - iMax4) <= f11 * 1.0f) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private final List<SelectableCharacter> getSelectableCharacters(List<SelectableBlock> blocks) {
        ArrayList arrayList = new ArrayList();
        Iterator<SelectableBlock> it = blocks.iterator();
        while (it.hasNext()) {
            Iterator<SelectableLine> it2 = it.next().getSelectableLines().iterator();
            while (it2.hasNext()) {
                Iterator<SelectableWord> it3 = it2.next().getSelectableWords().iterator();
                while (it3.hasNext()) {
                    arrayList.addAll(it3.next().getSelectableCharacters());
                }
            }
        }
        return arrayList;
    }

    private final List<SelectableWord> getSelectableWords(List<SelectableBlock> blocks) {
        ArrayList arrayList = new ArrayList();
        Iterator<SelectableBlock> it = blocks.iterator();
        while (it.hasNext()) {
            Iterator<SelectableLine> it2 = it.next().getSelectableLines().iterator();
            while (it2.hasNext()) {
                arrayList.addAll(it2.next().getSelectableWords());
            }
        }
        return arrayList;
    }

    public SelectableOcrResult(TextData textData, float f11, Point centerOffset) {
        List<SelectableEntity> listCreateSelectableEntities;
        AbstractC6405j.m14278f(textData, "textData");
        AbstractC6405j.m14278f(centerOffset, "centerOffset");
        List<SelectableBlock> listCreateSelectableBlocks = createSelectableBlocks(textData.getOcrData(), f11, centerOffset);
        this.selectableBlocks = listCreateSelectableBlocks;
        mergeSameRowLines(listCreateSelectableBlocks);
        this.selectableLines = getSelectableLines(listCreateSelectableBlocks);
        List<SelectableWord> selectableWords = getSelectableWords(listCreateSelectableBlocks);
        this.selectableWords = selectableWords;
        List<SelectableCharacter> selectableCharacters = getSelectableCharacters(listCreateSelectableBlocks);
        this.selectableCharacters = selectableCharacters;
        adjustSelectableLines();
        EntityData entityData = textData.getEntityData();
        this.selectableEntities = (entityData == null || (listCreateSelectableEntities = createSelectableEntities(entityData, f11, centerOffset, selectableCharacters)) == null) ? C7339v.f30921a : listCreateSelectableEntities;
        adjustSelectableRegions();
        int i11 = 0;
        int i12 = 0;
        for (Object obj : selectableWords) {
            int i13 = i12 + 1;
            if (i12 >= 0) {
                ((SelectableWord) obj).setIndex(i12);
                i12 = i13;
            } else {
                AbstractC7333p.m15785o();
                throw null;
            }
        }
        for (Object obj2 : this.selectableCharacters) {
            int i14 = i11 + 1;
            if (i11 >= 0) {
                ((SelectableCharacter) obj2).setIndex(i11);
                i11 = i14;
            } else {
                AbstractC7333p.m15785o();
                throw null;
            }
        }
    }
}
