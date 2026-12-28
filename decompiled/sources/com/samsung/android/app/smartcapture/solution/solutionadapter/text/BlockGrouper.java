package com.samsung.android.app.smartcapture.solution.solutionadapter.text;

import android.graphics.Point;
import android.graphics.Rect;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;
import p545x9.AbstractC11726g0;
import p566xx.AbstractC12165o;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/text/BlockGrouper;", "", "<init>", "()V", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BlockGrouper {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f17571a;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/text/BlockGrouper$Companion;", "", "<init>", "()V", "TAG", "", "MAX_FONT_SIZE_DIFF_RATIO", "", "MIN_HORIZONTAL_OVERLAP", "MIN_LINE_BREAK_GAP_RATIO", "MAX_LINE_BREAK_GAP_RATIO", "CENTER_ALIGNED_MAX_LINE_BREAK_GAP_RATIO", "CENTER_ALIGNMENT_THRESHOLD", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public BlockGrouper() {
        Logger.f13199a.getClass();
        this.f17571a = Logger.Companion.m6513b("BlockGrouper");
    }

    /* JADX INFO: renamed from: a */
    public static Float m8254a(OcrData.CharInfo charInfo) {
        if (charInfo != null) {
            return Float.valueOf(charInfo.getPoly()[3].y - charInfo.getPoly()[0].y);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m8255c(OcrData.BlockInfo blockInfo) {
        return !blockInfo.getLineList().isEmpty() && blockInfo.getRect().width() > 0 && blockInfo.getRect().height() > 0 && !AbstractC12165o.m21648C(blockInfo.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX INFO: renamed from: b */
    public final List m8256b(List blocks) {
        OcrData.BlockInfo blockInfo;
        long j11;
        boolean z9;
        boolean[] zArr;
        int i11;
        int i12;
        float fFloatValue;
        List<OcrData.WordInfo> wordList;
        OcrData.WordInfo wordInfo;
        List<OcrData.CharInfo> charList;
        int i13;
        List<OcrData.WordInfo> wordList2;
        OcrData.WordInfo wordInfo2;
        List<OcrData.CharInfo> charList2;
        List<OcrData.WordInfo> wordList3;
        OcrData.WordInfo wordInfo3;
        List<OcrData.CharInfo> charList3;
        List<OcrData.WordInfo> wordList4;
        OcrData.WordInfo wordInfo4;
        List<OcrData.CharInfo> charList4;
        int i14;
        int i15;
        boolean[] zArr2;
        int i16;
        AbstractC6405j.m14278f(blocks, "blocks");
        long jCurrentTimeMillis = System.currentTimeMillis();
        int size = blocks.size();
        LoggerBase loggerBase = this.f17571a;
        boolean z11 = true;
        if (size <= 1) {
            loggerBase.mo6511c(AbstractC10177l0.m19438d(System.currentTimeMillis() - jCurrentTimeMillis, "BlockGrouper performance: ", "ms"), new Object[0]);
            return blocks;
        }
        loggerBase.mo6511c(AbstractC8471a.m17546g(blocks.size(), "Starting block grouping with ", " blocks"), new Object[0]);
        List listM15754p0 = AbstractC7332o.m15754p0(blocks, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.text.BlockGrouper$groupTextBlocks$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC11726g0.m21021b(Integer.valueOf(((OcrData.BlockInfo) obj).getRect().top), Integer.valueOf(((OcrData.BlockInfo) obj2).getRect().top));
            }
        });
        ArrayList arrayList = new ArrayList();
        boolean[] zArr3 = new boolean[listM15754p0.size()];
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size2 = listM15754p0.size();
        int i17 = 0;
        while (i17 < size2) {
            if (zArr3[i17]) {
                j11 = jCurrentTimeMillis;
                z9 = z11;
                zArr = zArr3;
            } else {
                ArrayList arrayList2 = new ArrayList();
                z9 = z11;
                arrayList2.add(Integer.valueOf(i17));
                zArr3[i17] = z9;
                boolean z12 = z9;
                while (z12) {
                    int iIntValue = ((Number) AbstractC7332o.m15729Q(arrayList2)).intValue();
                    OcrData.BlockInfo blockInfo2 = (OcrData.BlockInfo) listM15754p0.get(iIntValue);
                    int size3 = listM15754p0.size();
                    jCurrentTimeMillis = jCurrentTimeMillis;
                    int i18 = EnumC1814f0.EDITION_MAX_VALUE;
                    boolean z13 = z12;
                    int i19 = i17 + 1;
                    int i21 = -1;
                    while (i19 < size3) {
                        if (zArr3[i19]) {
                            i14 = size3;
                            i15 = i19;
                        } else {
                            OcrData.BlockInfo blockInfo3 = (OcrData.BlockInfo) listM15754p0.get(i19);
                            i14 = size3;
                            i15 = i19;
                            if (blockInfo3.getRect().top > blockInfo2.getRect().bottom) {
                                zArr2 = zArr3;
                                if (!linkedHashSet.contains(new Pair(Integer.valueOf(iIntValue), Integer.valueOf(i15))) && (i16 = blockInfo3.getRect().top - blockInfo2.getRect().bottom) < i18) {
                                    i18 = i16;
                                    i21 = i15;
                                }
                            }
                            i19 = i15 + 1;
                            size3 = i14;
                            zArr3 = zArr2;
                        }
                        zArr2 = zArr3;
                        i19 = i15 + 1;
                        size3 = i14;
                        zArr3 = zArr2;
                    }
                    zArr3 = zArr3;
                    if (i21 != -1) {
                        OcrData.BlockInfo blockInfo4 = (OcrData.BlockInfo) listM15754p0.get(iIntValue);
                        OcrData.BlockInfo blockInfo5 = (OcrData.BlockInfo) listM15754p0.get(i21);
                        if (m8255c(blockInfo4) && m8255c(blockInfo5)) {
                            i11 = iIntValue;
                            loggerBase.m6514d(AbstractC6317a.m14167k("[block1- ", "]\n[block2- ", "]", blockInfo4.getRect().height(), blockInfo5.getRect().height()), new Object[0]);
                            Rect rect = blockInfo4.getRect();
                            Rect rect2 = blockInfo5.getRect();
                            if (Math.max(0, Math.min(rect.right, rect2.right) - Math.max(rect.left, rect2.left)) / Math.min(rect.width(), rect2.width()) >= 0.7f) {
                                boolean z14 = ((float) Math.abs(blockInfo4.getRect().centerX() - blockInfo5.getRect().centerX())) / ((float) Math.max(blockInfo4.getRect().width(), blockInfo5.getRect().width())) <= 0.1f ? z9 : false;
                                int i22 = blockInfo5.getRect().top - blockInfo4.getRect().bottom;
                                OcrData.LineInfo lineInfo = (OcrData.LineInfo) AbstractC7332o.m15730R(blockInfo4.getLineList());
                                Float fM8254a = m8254a((lineInfo == null || (wordList4 = lineInfo.getWordList()) == null || (wordInfo4 = (OcrData.WordInfo) AbstractC7332o.m15722J(wordList4)) == null || (charList4 = wordInfo4.getCharList()) == null) ? null : (OcrData.CharInfo) AbstractC7332o.m15722J(charList4));
                                if (fM8254a != null) {
                                    fFloatValue = fM8254a.floatValue();
                                } else {
                                    OcrData.LineInfo lineInfo2 = (OcrData.LineInfo) AbstractC7332o.m15722J(blockInfo5.getLineList());
                                    Float fM8254a2 = m8254a((lineInfo2 == null || (wordList = lineInfo2.getWordList()) == null || (wordInfo = (OcrData.WordInfo) AbstractC7332o.m15722J(wordList)) == null || (charList = wordInfo.getCharList()) == null) ? null : (OcrData.CharInfo) AbstractC7332o.m15722J(charList));
                                    fFloatValue = ((fM8254a2 != null ? fM8254a2.floatValue() : 0.0f) / 2.0f) + 0.0f;
                                }
                                float f11 = i22 / fFloatValue;
                                boolean z15 = z14;
                                i12 = i21;
                                loggerBase.mo6511c("gapRatio: " + i22 + " / " + fFloatValue + " = " + f11, new Object[0]);
                                float f12 = z15 ? 1.5f : 0.95f;
                                if (f11 < 0.1f || f11 > f12) {
                                    loggerBase.m6514d("Blocks rejected: inappropriate line break spacing", new Object[0]);
                                } else {
                                    OcrData.LineInfo lineInfo3 = (OcrData.LineInfo) AbstractC7332o.m15730R(blockInfo4.getLineList());
                                    Float fM8254a3 = m8254a((lineInfo3 == null || (wordList3 = lineInfo3.getWordList()) == null || (wordInfo3 = (OcrData.WordInfo) AbstractC7332o.m15722J(wordList3)) == null || (charList3 = wordInfo3.getCharList()) == null) ? null : (OcrData.CharInfo) AbstractC7332o.m15722J(charList3));
                                    if (fM8254a3 != null) {
                                        float fFloatValue2 = fM8254a3.floatValue();
                                        OcrData.LineInfo lineInfo4 = (OcrData.LineInfo) AbstractC7332o.m15722J(blockInfo5.getLineList());
                                        Float fM8254a4 = m8254a((lineInfo4 == null || (wordList2 = lineInfo4.getWordList()) == null || (wordInfo2 = (OcrData.WordInfo) AbstractC7332o.m15722J(wordList2)) == null || (charList2 = wordInfo2.getCharList()) == null) ? null : (OcrData.CharInfo) AbstractC7332o.m15722J(charList2));
                                        if (fM8254a4 != null) {
                                            float fFloatValue3 = fM8254a4.floatValue();
                                            i13 = 0;
                                            loggerBase.m6514d("FontSize [" + fFloatValue2 + " - " + fFloatValue3 + "]", new Object[0]);
                                            if (Math.abs(fFloatValue2 - fFloatValue3) / Math.max(fFloatValue2, fFloatValue3) <= 0.3f) {
                                                loggerBase.m6514d("Blocks approved for merging", new Object[0]);
                                                arrayList2.add(Integer.valueOf(i12));
                                                zArr3[i12] = z9;
                                                z12 = z13;
                                            } else {
                                                loggerBase.m6514d("Blocks rejected: different font sizes", new Object[i13]);
                                            }
                                        }
                                    }
                                    i13 = 0;
                                    loggerBase.m6514d("Blocks rejected: different font sizes", new Object[i13]);
                                }
                            } else {
                                i12 = i21;
                                loggerBase.m6514d("Blocks rejected: not horizontally aligned", new Object[0]);
                            }
                            linkedHashSet.add(new Pair(Integer.valueOf(i11), Integer.valueOf(i12)));
                        } else {
                            i11 = iIntValue;
                            i12 = i21;
                            linkedHashSet.add(new Pair(Integer.valueOf(i11), Integer.valueOf(i12)));
                        }
                    }
                    z12 = false;
                }
                j11 = jCurrentTimeMillis;
                zArr = zArr3;
                arrayList.add(arrayList2);
            }
            i17++;
            z11 = z9;
            jCurrentTimeMillis = j11;
            zArr3 = zArr;
        }
        long j12 = jCurrentTimeMillis;
        boolean z16 = z11;
        ArrayList arrayList3 = new ArrayList();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            List list = (List) it.next();
            ?? r11 = z16;
            if (list.size() > r11) {
                ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList4.add((OcrData.BlockInfo) listM15754p0.get(((Number) it2.next()).intValue()));
                }
                if (arrayList4.isEmpty()) {
                    throw new IllegalArgumentException("Cannot merge empty block list");
                }
                if (arrayList4.size() == 1) {
                    blockInfo = (OcrData.BlockInfo) AbstractC7332o.m15720H(arrayList4);
                } else {
                    Iterator it3 = arrayList4.iterator();
                    if (!it3.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    int i23 = ((OcrData.BlockInfo) it3.next()).getRect().left;
                    while (it3.hasNext()) {
                        int i24 = ((OcrData.BlockInfo) it3.next()).getRect().left;
                        if (i23 > i24) {
                            i23 = i24;
                        }
                    }
                    Iterator it4 = arrayList4.iterator();
                    if (!it4.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    int i25 = ((OcrData.BlockInfo) it4.next()).getRect().top;
                    while (it4.hasNext()) {
                        int i26 = ((OcrData.BlockInfo) it4.next()).getRect().top;
                        if (i25 > i26) {
                            i25 = i26;
                        }
                    }
                    Iterator it5 = arrayList4.iterator();
                    if (!it5.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    int i27 = ((OcrData.BlockInfo) it5.next()).getRect().right;
                    while (it5.hasNext()) {
                        int i28 = ((OcrData.BlockInfo) it5.next()).getRect().right;
                        if (i27 < i28) {
                            i27 = i28;
                        }
                    }
                    Iterator it6 = arrayList4.iterator();
                    if (!it6.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    int i29 = ((OcrData.BlockInfo) it6.next()).getRect().bottom;
                    while (it6.hasNext()) {
                        int i31 = ((OcrData.BlockInfo) it6.next()).getRect().bottom;
                        if (i29 < i31) {
                            i29 = i31;
                        }
                    }
                    Rect rect3 = new Rect(i23, i25, i27, i29);
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it7 = arrayList4.iterator();
                    while (it7.hasNext()) {
                        arrayList5.addAll(((OcrData.BlockInfo) it7.next()).getLineList());
                    }
                    blockInfo = new OcrData.BlockInfo(arrayList5, rect3, new Point[]{new Point(rect3.left, rect3.top), new Point(rect3.right, rect3.top), new Point(rect3.right, rect3.bottom), new Point(rect3.left, rect3.bottom)}, 0, 8, null);
                }
                arrayList3.add(blockInfo);
                linkedHashSet2.addAll(list);
                loggerBase.mo6511c(AbstractC8471a.m17546g(list.size(), "Merged ", " blocks into one"), new Object[0]);
                it = it;
                z16 = true;
            } else {
                z16 = r11 == true ? 1 : 0;
            }
        }
        int i32 = 0;
        for (Object obj : listM15754p0) {
            int i33 = i32 + 1;
            if (i32 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            OcrData.BlockInfo blockInfo6 = (OcrData.BlockInfo) obj;
            if (!linkedHashSet2.contains(Integer.valueOf(i32))) {
                arrayList3.add(blockInfo6);
            }
            i32 = i33;
        }
        loggerBase.mo6511c(AbstractC6317a.m14167k("Block grouping completed: ", " -> ", " blocks", blocks.size(), arrayList3.size()), new Object[0]);
        loggerBase.mo6511c(AbstractC10177l0.m19438d(System.currentTimeMillis() - j12, "BlockGrouper performance: ", "ms"), new Object[0]);
        return AbstractC7332o.m15754p0(arrayList3, new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.text.BlockGrouper$groupTextBlocks$$inlined$sortedBy$2
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return AbstractC11726g0.m21021b(Integer.valueOf(((OcrData.BlockInfo) obj2).getRect().top), Integer.valueOf(((OcrData.BlockInfo) obj3).getRect().top));
            }
        });
    }
}
