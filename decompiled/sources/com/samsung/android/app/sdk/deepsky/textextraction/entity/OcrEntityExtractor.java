package com.samsung.android.app.sdk.deepsky.textextraction.entity;

import ag.C0255a;
import android.app.RemoteAction;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.textclassifier.TextClassification;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrResult;
import com.samsung.android.app.sdk.deepsky.textextraction.textclassification.TextClassificationHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.util.EntityUtils;
import com.samsung.android.app.sdk.deepsky.textextraction.util.PointUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.util.VectorUtil;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.C6864m;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import nu.C7654d;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12165o;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002FGB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ5\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010!J;\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00062\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010!J\u001f\u0010%\u001a\u00020\t2\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010&J1\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b%\u0010)J9\u0010+\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0*0\u00062\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u001cH\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u001cH\u0002¢\u0006\u0004\b0\u0010/J5\u00103\u001a\u00020\r2\u0006\u00102\u001a\u0002012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b3\u00104J5\u00103\u001a\u00020\r2\u0006\u00106\u001a\u0002052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b3\u00107J\u0013\u00108\u001a\u00020\u0004*\u000205H\u0007¢\u0006\u0004\b8\u00109J\u0011\u00108\u001a\u00020\u0004*\u000201¢\u0006\u0004\b8\u0010:J9\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010<\u001a\u00020\tH\u0007¢\u0006\u0004\b=\u0010>J+\u0010?\u001a\u00020\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0007¢\u0006\u0004\b?\u0010@R\u0014\u0010B\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010CR\u0014\u0010E\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010C¨\u0006H"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/OcrEntityExtractor;", "", "<init>", "()V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/OcrEntityExtractor$CharacterSequence;", "sequence", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityType;", "entityTypes", "Landroid/graphics/Rect;", "validRect", "Lcom/samsung/android/app/sdk/deepsky/textextraction/textclassification/TextClassificationHelper;", "textClassificationHelper", "Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityExtractionResult;", "extractEntityInternal", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/OcrEntityExtractor$CharacterSequence;Ljava/util/List;Landroid/graphics/Rect;Lcom/samsung/android/app/sdk/deepsky/textextraction/textclassification/TextClassificationHelper;)Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityExtractionResult;", "Landroid/view/textclassifier/TextClassification;", "classification", "Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityItem;", "parseActionItems", "(Landroid/view/textclassifier/TextClassification;Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/OcrEntityExtractor$CharacterSequence;Landroid/graphics/Rect;)Ljava/util/List;", "", "Landroid/graphics/Point;", "poly", "", "isUpright", "([Landroid/graphics/Point;)Z", "seq", "", "start", "end", "entityType", "createRectList", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/OcrEntityExtractor$CharacterSequence;IILcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityType;)Ljava/util/List;", "createPolyList", "r1", "r2", "sum", "(Landroid/graphics/Rect;Landroid/graphics/Rect;)Landroid/graphics/Rect;", "p1", "p2", "([Landroid/graphics/Point;[Landroid/graphics/Point;)[Landroid/graphics/Point;", "Lkotlin/Pair;", "getLineIndexList", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/OcrEntityExtractor$CharacterSequence;II)Ljava/util/List;", "index", "adjustEmptyCharacterStartIndex", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/OcrEntityExtractor$CharacterSequence;I)I", "adjustEmptyCharacterEndIndex", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", "ocrData", "extractEntity", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;Ljava/util/List;Landroid/graphics/Rect;Lcom/samsung/android/app/sdk/deepsky/textextraction/textclassification/TextClassificationHelper;)Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityExtractionResult;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult;", "ocrResult", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult;Ljava/util/List;Landroid/graphics/Rect;Lcom/samsung/android/app/sdk/deepsky/textextraction/textclassification/TextClassificationHelper;)Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityExtractionResult;", "toCharacterSequence", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrResult;)Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/OcrEntityExtractor$CharacterSequence;", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;)Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/OcrEntityExtractor$CharacterSequence;", "wordPoly", "wordRect", "sanitizeCharPoly", "([Landroid/graphics/Point;[Landroid/graphics/Point;Landroid/graphics/Rect;)[Landroid/graphics/Point;", "isBrokenRelativeTo", "([Landroid/graphics/Point;[Landroid/graphics/Point;)Z", "Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/OcrEntityExtractor$Character;", "BLOCK_SEPARATOR", "Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/OcrEntityExtractor$Character;", "LINE_SEPARATOR", "WORD_SEPARATOR", "CharacterSequence", "Character", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class OcrEntityExtractor {
    public static final OcrEntityExtractor INSTANCE = new OcrEntityExtractor();
    private static final Character BLOCK_SEPARATOR = new Character("\n", "WHITESPACE_BLOCK", null, 4, null);
    private static final Character LINE_SEPARATOR = new Character("\n", "WHITESPACE_LINE", null, 4, null);
    private static final Character WORD_SEPARATOR = new Character(" ", "WHITESPACE_WORD", null, 4, null);

    @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/OcrEntityExtractor$CharacterSequence;", "", "", "text", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/OcrEntityExtractor$Character;", "data", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "Ljava/util/List;", "getData", "()Ljava/util/List;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class CharacterSequence {
        private final List<Character> data;
        private final String text;

        public CharacterSequence(String text, List<Character> data) {
            AbstractC6405j.m14278f(text, "text");
            AbstractC6405j.m14278f(data, "data");
            this.text = text;
            this.data = data;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CharacterSequence)) {
                return false;
            }
            CharacterSequence characterSequence = (CharacterSequence) other;
            return AbstractC6405j.m14274b(this.text, characterSequence.text) && AbstractC6405j.m14274b(this.data, characterSequence.data);
        }

        public final List<Character> getData() {
            return this.data;
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return this.data.hashCode() + (this.text.hashCode() * 31);
        }

        public String toString() {
            return "CharacterSequence(text=" + this.text + ", data=" + this.data + ")";
        }
    }

    private OcrEntityExtractor() {
    }

    private final int adjustEmptyCharacterEndIndex(CharacterSequence seq, int index) {
        List<Character> data = seq.getData();
        int i11 = 0;
        Iterator it = AbstractC7332o.m15747i0(data.subList(0, index)).iterator();
        while (it.hasNext()) {
            if (!AbstractC6405j.m14274b(((Character) it.next()).getTag(), "WHITESPACE_WORD")) {
                return index - i11;
            }
            i11++;
        }
        i11 = -1;
        return index - i11;
    }

    private final int adjustEmptyCharacterStartIndex(CharacterSequence seq, int index) {
        Iterator<Character> it = seq.getData().subList(index, seq.getData().size()).iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (!AbstractC6405j.m14274b(it.next().getTag(), "WHITESPACE_WORD")) {
                return index + i11;
            }
            i11++;
        }
        i11 = -1;
        return index + i11;
    }

    private final List<Point[]> createPolyList(CharacterSequence seq, int start, int end, EntityType entityType) {
        if (EntityUtils.INSTANCE.isDateTimeEntity(entityType)) {
            return C7339v.f30921a;
        }
        List<Pair> lineIndexList = getLineIndexList(seq, start, end);
        ArrayList arrayList = new ArrayList();
        for (Pair pair : lineIndexList) {
            List<Character> listSubList = seq.getData().subList(adjustEmptyCharacterStartIndex(seq, ((Number) pair.f28131a).intValue()), adjustEmptyCharacterEndIndex(seq, ((Number) pair.f28132b).intValue()));
            if (!listSubList.isEmpty()) {
                Point[] pointArrSum = sum(((Character) AbstractC7332o.m15720H(listSubList)).getPoly(), ((Character) AbstractC7332o.m15729Q(listSubList)).getPoly());
                if (!(pointArrSum.length == 0)) {
                    arrayList.add(pointArrSum);
                }
            }
        }
        return arrayList;
    }

    private final List<Rect> createRectList(CharacterSequence seq, int start, int end, EntityType entityType) {
        if (EntityUtils.INSTANCE.isDateTimeEntity(entityType)) {
            return new ArrayList();
        }
        List<Pair> lineIndexList = getLineIndexList(seq, start, end);
        ArrayList arrayList = new ArrayList();
        for (Pair pair : lineIndexList) {
            List<Character> listSubList = seq.getData().subList(adjustEmptyCharacterStartIndex(seq, ((Number) pair.f28131a).intValue()), adjustEmptyCharacterEndIndex(seq, ((Number) pair.f28132b).intValue()));
            if (!listSubList.isEmpty()) {
                Rect rectSum = sum(((Character) AbstractC7332o.m15720H(listSubList)).getRect(), ((Character) AbstractC7332o.m15729Q(listSubList)).getRect());
                if (!rectSum.isEmpty()) {
                    arrayList.add(rectSum);
                }
            }
        }
        return arrayList;
    }

    private final EntityExtractionResult extractEntityInternal(CharacterSequence sequence, List<? extends EntityType> entityTypes, Rect validRect, TextClassificationHelper textClassificationHelper) {
        TextClassification textClassificationClassifyText$default;
        String str = "SSS|" + sequence.hashCode() + "|" + AbstractC7332o.m15727O(entityTypes, ",", null, null, null, 62);
        EntityExtractionResult entityExtractionResult = new EntityExtractionResult(str, C7339v.f30921a, "");
        if (AbstractC12165o.m21669X(sequence.getText()).toString().length() == 0 || (textClassificationClassifyText$default = TextClassificationHelper.classifyText$default(textClassificationHelper, sequence.getText(), null, null, true, 6, null)) == null) {
            return entityExtractionResult;
        }
        List<EntityItem> actionItems = INSTANCE.parseActionItems(textClassificationClassifyText$default, sequence, validRect);
        String string = textClassificationClassifyText$default.getExtras().getString("language-tags", "");
        LibLogger.m5344i("OcrEntityExtractor", "extractEntity, actionItems.size: " + actionItems.size() + ", languageTag: " + string);
        AbstractC6405j.m14275c(string);
        return new EntityExtractionResult(str, actionItems, string);
    }

    private final List<Pair> getLineIndexList(CharacterSequence seq, int start, int end) {
        String strSubstring = seq.getText().substring(start, end);
        AbstractC6405j.m14277e(strSubstring, "substring(...)");
        List<String> listM21661P = AbstractC12165o.m21661P(strSubstring, new String[]{"\n"}, 6);
        ArrayList arrayList = new ArrayList();
        int length = 0;
        for (String str : listM21661P) {
            int i11 = start + length;
            arrayList.add(new Pair(Integer.valueOf(i11), Integer.valueOf(str.length() + i11)));
            length += str.length() + 1;
        }
        return arrayList;
    }

    private final boolean isUpright(Point[] poly) {
        return poly.length >= 4 && poly[3].y > poly[0].y && poly[2].y > poly[1].y;
    }

    private final List<EntityItem> parseActionItems(TextClassification classification, CharacterSequence sequence, Rect validRect) {
        Object objM20541a;
        Object objM20541a2;
        Object objM20541a3;
        EntityScoreGenerator entityScoreGenerator = new EntityScoreGenerator();
        List<RemoteAction> actions = classification.getActions();
        AbstractC6405j.m14277e(actions, "getActions(...)");
        ArrayList arrayList = new ArrayList();
        for (RemoteAction remoteAction : actions) {
            EntityUtils entityUtils = EntityUtils.INSTANCE;
            AbstractC6405j.m14275c(remoteAction);
            String entityText = entityUtils.getEntityText(classification, remoteAction);
            int entityStartIndex = entityUtils.getEntityStartIndex(classification, remoteAction);
            if (entityStartIndex < 0) {
                entityStartIndex = 0;
            }
            int i11 = entityStartIndex;
            int entityEndIndex = entityUtils.getEntityEndIndex(classification, remoteAction);
            int length = sequence.getText().length();
            int i12 = entityEndIndex > length ? length : entityEndIndex;
            EntityType.Companion companion = EntityType.INSTANCE;
            EntityType entityType = companion.toEntityType(entityUtils.getEntityTypeId(classification, remoteAction));
            String entityActionId = entityUtils.getEntityActionId(classification, remoteAction);
            boolean entityIsPoiEntity = entityUtils.getEntityIsPoiEntity(classification, remoteAction);
            StringBuilder sb2 = new StringBuilder("parsing actionItem with entityType(");
            sb2.append(entityType);
            sb2.append("), actionId(");
            sb2.append(entityActionId);
            sb2.append(") startIndex(");
            AbstractC6317a.m14178v(sb2, i11, ") endIndex(", i12, ") isPoi(");
            sb2.append(entityIsPoiEntity);
            sb2.append(")");
            LibLogger.m5344i("OcrEntityExtractor", sb2.toString());
            boolean zContains = companion.listOfEntityType().contains(entityType);
            Object entityItem = null;
            if (zContains) {
                try {
                    objM20541a = INSTANCE.createRectList(sequence, i11, i12, entityType);
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                }
                if (objM20541a instanceof C6864m) {
                    objM20541a = null;
                }
                List list = (List) objM20541a;
                List list2 = C7339v.f30921a;
                List list3 = list == null ? list2 : list;
                try {
                    objM20541a2 = INSTANCE.createPolyList(sequence, i11, i12, entityType);
                } catch (Throwable th3) {
                    objM20541a2 = AbstractC11267qe.m20541a(th3);
                }
                if (objM20541a2 instanceof C6864m) {
                    objM20541a2 = null;
                }
                List list4 = (List) objM20541a2;
                if (list4 != null) {
                    list2 = list4;
                }
                try {
                    objM20541a3 = (Rect) AbstractC7332o.m15720H(list3);
                } catch (Throwable th4) {
                    objM20541a3 = AbstractC11267qe.m20541a(th4);
                }
                Rect rect = (Rect) (objM20541a3 instanceof C6864m ? null : objM20541a3);
                if (rect == null) {
                    rect = new Rect();
                }
                entityItem = new EntityItem(entityType, entityText, list3, list2, i11, i12, entityScoreGenerator.measureEntityScore(entityText, entityType, rect, validRect), remoteAction, entityActionId);
            }
            if (entityItem != null) {
                arrayList.add(entityItem);
            }
        }
        return arrayList;
    }

    private final Rect sum(Rect r1, Rect r5) {
        return new Rect(Math.min(r1.left, r5.left), Math.min(r1.top, r5.top), Math.max(r1.right, r5.right), Math.max(r1.bottom, r5.bottom));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toCharacterSequence$lambda$10(Character it) {
        AbstractC6405j.m14278f(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toCharacterSequence$lambda$16(Character it) {
        AbstractC6405j.m14278f(it, "it");
        return it.getText();
    }

    public final EntityExtractionResult extractEntity(OcrData ocrData, List<? extends EntityType> entityTypes, Rect validRect, TextClassificationHelper textClassificationHelper) {
        AbstractC6405j.m14278f(ocrData, "ocrData");
        AbstractC6405j.m14278f(entityTypes, "entityTypes");
        AbstractC6405j.m14278f(textClassificationHelper, "textClassificationHelper");
        return extractEntityInternal(toCharacterSequence(ocrData), entityTypes, validRect, textClassificationHelper);
    }

    public final boolean isBrokenRelativeTo(Point[] poly, Point[] wordPoly) {
        AbstractC6405j.m14278f(poly, "poly");
        AbstractC6405j.m14278f(wordPoly, "wordPoly");
        if (poly.length >= 4 && wordPoly.length >= 4) {
            PointUtil pointUtil = PointUtil.INSTANCE;
            ArrayList arrayList = new ArrayList(poly.length);
            for (Point point : poly) {
                arrayList.add(new PointF(point));
            }
            if (pointUtil.calculatePolygonArea((PointF[]) arrayList.toArray(new PointF[0])) == 0.0d || VectorUtil.INSTANCE.calcAngleBetweenLines(new Point[]{poly[0], poly[1]}, new Point[]{wordPoly[0], wordPoly[1]}) >= 45) {
                return true;
            }
        }
        return false;
    }

    public final Point[] sanitizeCharPoly(Point[] poly, Point[] wordPoly, Rect wordRect) {
        AbstractC6405j.m14278f(poly, "poly");
        AbstractC6405j.m14278f(wordPoly, "wordPoly");
        AbstractC6405j.m14278f(wordRect, "wordRect");
        if (poly.length < 4 || wordRect.height() <= 0 || !isUpright(wordPoly) || PointUtil.INSTANCE.isVertical(wordPoly) || !isBrokenRelativeTo(poly, wordPoly)) {
            return poly;
        }
        if (poly.length == 0) {
            throw new NoSuchElementException();
        }
        int i11 = poly[0].x;
        int i12 = 1;
        int length = poly.length - 1;
        if (1 <= length) {
            int i13 = 1;
            while (true) {
                int i14 = poly[i13].x;
                if (i11 > i14) {
                    i11 = i14;
                }
                if (i13 == length) {
                    break;
                }
                i13++;
            }
        }
        if (poly.length == 0) {
            throw new NoSuchElementException();
        }
        int i15 = poly[0].x;
        int length2 = poly.length - 1;
        if (1 <= length2) {
            while (true) {
                int i16 = poly[i12].x;
                if (i15 < i16) {
                    i15 = i16;
                }
                if (i12 == length2) {
                    break;
                }
                i12++;
            }
        }
        return new Point[]{new Point(i11, wordRect.top), new Point(i15, wordRect.top), new Point(i15, wordRect.bottom), new Point(i11, wordRect.bottom)};
    }

    public final CharacterSequence toCharacterSequence(OcrResult ocrResult) {
        AbstractC6405j.m14278f(ocrResult, "<this>");
        C7654d c7654dM15775e = AbstractC7333p.m15775e();
        Iterator it = ocrResult.getBlockInfoList().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            OcrResult.BlockInfo blockInfo = (OcrResult.BlockInfo) next;
            int i13 = 0;
            for (Object obj : blockInfo.getLineInfo()) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    AbstractC7333p.m15785o();
                    throw null;
                }
                OcrResult.LineInfo lineInfo = (OcrResult.LineInfo) obj;
                int i15 = 0;
                for (Object obj2 : lineInfo.getWordInfo()) {
                    int i16 = i15 + 1;
                    if (i15 < 0) {
                        AbstractC7333p.m15785o();
                        throw null;
                    }
                    OcrResult.WordInfo wordInfo = (OcrResult.WordInfo) obj2;
                    List<OcrResult.CharInfo> charInfo = wordInfo.getCharInfo();
                    ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(charInfo, 10));
                    Iterator it2 = charInfo.iterator();
                    while (it2.hasNext()) {
                        OcrResult.CharInfo charInfo2 = (OcrResult.CharInfo) it2.next();
                        String string = charInfo2.getString();
                        if (string == null) {
                            string = "";
                        }
                        arrayList.add(new Character(string, null, INSTANCE.sanitizeCharPoly(charInfo2.getPoly(), wordInfo.getPoly(), wordInfo.getRect()), 2, null));
                        it2 = it2;
                        it = it;
                        blockInfo = blockInfo;
                    }
                    Iterator it3 = it;
                    OcrResult.BlockInfo blockInfo2 = blockInfo;
                    c7654dM15775e.addAll(arrayList);
                    if (i15 != AbstractC7333p.m15778h(lineInfo.getWordInfo())) {
                        c7654dM15775e.add(WORD_SEPARATOR);
                    }
                    i15 = i16;
                    it = it3;
                    blockInfo = blockInfo2;
                }
                Iterator it4 = it;
                OcrResult.BlockInfo blockInfo3 = blockInfo;
                if (i13 != AbstractC7333p.m15778h(blockInfo3.getLineInfo())) {
                    c7654dM15775e.add(LINE_SEPARATOR);
                }
                i13 = i14;
                it = it4;
                blockInfo = blockInfo3;
            }
            Iterator it5 = it;
            if (i11 != AbstractC7333p.m15778h(ocrResult.getBlockInfoList())) {
                Character character = BLOCK_SEPARATOR;
                c7654dM15775e.add(character);
                c7654dM15775e.add(character);
            }
            i11 = i12;
            it = it5;
        }
        C7654d c7654dM15773c = AbstractC7333p.m15773c(c7654dM15775e);
        return new CharacterSequence(AbstractC7332o.m15727O(c7654dM15773c, "", null, null, new C0255a(1), 30), c7654dM15773c);
    }

    public final EntityExtractionResult extractEntity(OcrResult ocrResult, List<? extends EntityType> entityTypes, Rect validRect, TextClassificationHelper textClassificationHelper) {
        AbstractC6405j.m14278f(ocrResult, "ocrResult");
        AbstractC6405j.m14278f(entityTypes, "entityTypes");
        AbstractC6405j.m14278f(textClassificationHelper, "textClassificationHelper");
        return extractEntityInternal(toCharacterSequence(ocrResult), entityTypes, validRect, textClassificationHelper);
    }

    private final Point[] sum(Point[] p3, Point[] p11) {
        Point point = p3[0];
        Point point2 = new Point(point.x, point.y);
        Point point3 = p11[1];
        Point point4 = new Point(point3.x, point3.y);
        Point point5 = p11[2];
        Point point6 = new Point(point5.x, point5.y);
        Point point7 = p3[3];
        return new Point[]{point2, point4, point6, new Point(point7.x, point7.y)};
    }

    @Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\u000bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/OcrEntityExtractor$Character;", "", "", "text", "tag", "", "Landroid/graphics/Point;", "poly", "<init>", "(Ljava/lang/String;Ljava/lang/String;[Landroid/graphics/Point;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "getTag", "[Landroid/graphics/Point;", "getPoly", "()[Landroid/graphics/Point;", "Landroid/graphics/Rect;", ImageConst.KEY_RECT, "Landroid/graphics/Rect;", "getRect", "()Landroid/graphics/Rect;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class Character {
        private final Point[] poly;
        private final Rect rect;
        private final String tag;
        private final String text;

        public Character(String text, String tag, Point[] poly) {
            Rect rect;
            AbstractC6405j.m14278f(text, "text");
            AbstractC6405j.m14278f(tag, "tag");
            AbstractC6405j.m14278f(poly, "poly");
            this.text = text;
            this.tag = tag;
            this.poly = poly;
            if (poly.length < 4) {
                rect = new Rect();
            } else {
                if (poly.length == 0) {
                    throw new NoSuchElementException();
                }
                int i11 = poly[0].x;
                int i12 = 1;
                int length = poly.length - 1;
                if (1 <= length) {
                    int i13 = 1;
                    while (true) {
                        int i14 = poly[i13].x;
                        i11 = i11 > i14 ? i14 : i11;
                        if (i13 == length) {
                            break;
                        } else {
                            i13++;
                        }
                    }
                }
                Point[] pointArr = this.poly;
                if (pointArr.length == 0) {
                    throw new NoSuchElementException();
                }
                int i15 = pointArr[0].y;
                int length2 = pointArr.length - 1;
                if (1 <= length2) {
                    int i16 = 1;
                    while (true) {
                        int i17 = pointArr[i16].y;
                        i15 = i15 > i17 ? i17 : i15;
                        if (i16 == length2) {
                            break;
                        } else {
                            i16++;
                        }
                    }
                }
                Point[] pointArr2 = this.poly;
                if (pointArr2.length == 0) {
                    throw new NoSuchElementException();
                }
                int i18 = pointArr2[0].x;
                int length3 = pointArr2.length - 1;
                if (1 <= length3) {
                    int i19 = 1;
                    while (true) {
                        int i21 = pointArr2[i19].x;
                        i18 = i18 < i21 ? i21 : i18;
                        if (i19 == length3) {
                            break;
                        } else {
                            i19++;
                        }
                    }
                }
                Point[] pointArr3 = this.poly;
                if (pointArr3.length == 0) {
                    throw new NoSuchElementException();
                }
                int i22 = pointArr3[0].y;
                int length4 = pointArr3.length - 1;
                if (1 <= length4) {
                    while (true) {
                        int i23 = pointArr3[i12].y;
                        i22 = i22 < i23 ? i23 : i22;
                        if (i12 == length4) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                }
                rect = new Rect(i11, i15, i18, i22);
            }
            this.rect = rect;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Character)) {
                return false;
            }
            Character character = (Character) other;
            return AbstractC6405j.m14274b(this.text, character.text) && AbstractC6405j.m14274b(this.tag, character.tag) && AbstractC6405j.m14274b(this.poly, character.poly);
        }

        public final Point[] getPoly() {
            return this.poly;
        }

        public final Rect getRect() {
            return this.rect;
        }

        public final String getTag() {
            return this.tag;
        }

        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            return AbstractC6317a.m14159c(this.text.hashCode() * 31, 31, this.tag) + Arrays.hashCode(this.poly);
        }

        public String toString() {
            String str = this.text;
            String str2 = this.tag;
            return AbstractC0073a.m167s(AbstractC8471a.m17555p("Character(text=", str, ", tag=", str2, ", poly="), Arrays.toString(this.poly), ")");
        }

        public /* synthetic */ Character(String str, String str2, Point[] pointArr, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? new Point[0] : pointArr);
        }
    }

    public final CharacterSequence toCharacterSequence(OcrData ocrData) {
        AbstractC6405j.m14278f(ocrData, "<this>");
        C7654d c7654dM15775e = AbstractC7333p.m15775e();
        Iterator it = ocrData.getBlockList().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i12 = i11 + 1;
            if (i11 >= 0) {
                OcrData.BlockInfo blockInfo = (OcrData.BlockInfo) next;
                int i13 = 0;
                for (Object obj : blockInfo.getLineList()) {
                    int i14 = i13 + 1;
                    if (i13 >= 0) {
                        OcrData.LineInfo lineInfo = (OcrData.LineInfo) obj;
                        int i15 = 0;
                        for (Object obj2 : lineInfo.getWordList()) {
                            int i16 = i15 + 1;
                            if (i15 >= 0) {
                                OcrData.WordInfo wordInfo = (OcrData.WordInfo) obj2;
                                List<OcrData.CharInfo> charList = wordInfo.getCharList();
                                ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(charList, 10));
                                Iterator it2 = charList.iterator();
                                while (it2.hasNext()) {
                                    OcrData.CharInfo charInfo = (OcrData.CharInfo) it2.next();
                                    arrayList.add(new Character(charInfo.getText(), null, INSTANCE.sanitizeCharPoly(charInfo.getPoly(), wordInfo.getPoly(), wordInfo.getRect()), 2, null));
                                    it2 = it2;
                                    it = it;
                                    blockInfo = blockInfo;
                                }
                                Iterator it3 = it;
                                OcrData.BlockInfo blockInfo2 = blockInfo;
                                c7654dM15775e.addAll(arrayList);
                                if (i15 != AbstractC7333p.m15778h(lineInfo.getWordList())) {
                                    c7654dM15775e.add(WORD_SEPARATOR);
                                }
                                i15 = i16;
                                it = it3;
                                blockInfo = blockInfo2;
                            } else {
                                AbstractC7333p.m15785o();
                                throw null;
                            }
                        }
                        Iterator it4 = it;
                        OcrData.BlockInfo blockInfo3 = blockInfo;
                        if (i13 != AbstractC7333p.m15778h(blockInfo3.getLineList())) {
                            c7654dM15775e.add(LINE_SEPARATOR);
                        }
                        i13 = i14;
                        it = it4;
                        blockInfo = blockInfo3;
                    } else {
                        AbstractC7333p.m15785o();
                        throw null;
                    }
                }
                Iterator it5 = it;
                if (i11 != AbstractC7333p.m15778h(ocrData.getBlockList())) {
                    Character character = BLOCK_SEPARATOR;
                    c7654dM15775e.add(character);
                    c7654dM15775e.add(character);
                }
                i11 = i12;
                it = it5;
            } else {
                AbstractC7333p.m15785o();
                throw null;
            }
        }
        C7654d c7654dM15773c = AbstractC7333p.m15773c(c7654dM15775e);
        return new CharacterSequence(AbstractC7332o.m15727O(c7654dM15773c, "", null, null, new C0255a(0), 30), c7654dM15773c);
    }
}
