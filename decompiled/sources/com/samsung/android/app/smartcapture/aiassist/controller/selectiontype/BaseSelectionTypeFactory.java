package com.samsung.android.app.smartcapture.aiassist.controller.selectiontype;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import aq.C0731e;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.aiassist.SelectionInfoData;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType;
import com.samsung.android.app.smartcapture.aiassist.util.OcrConverterUtil;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.sdk.cover.ScoverState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectiontype/BaseSelectionTypeFactory;", "", "<init>", "()V", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public class BaseSelectionTypeFactory {

    /* JADX INFO: renamed from: n */
    public static final Companion f11737n = new Companion(0);

    /* JADX INFO: renamed from: a */
    public ArrayList f11738a;

    /* JADX INFO: renamed from: b */
    public ScreenBoundaryInfo f11739b;

    /* JADX INFO: renamed from: c */
    public List f11740c;

    /* JADX INFO: renamed from: d */
    public DataCollector f11741d;

    /* JADX INFO: renamed from: e */
    public RectF f11742e;

    /* JADX INFO: renamed from: f */
    public CropBoundaryHolder f11743f;

    /* JADX INFO: renamed from: g */
    public SelectionMethod f11744g;

    /* JADX INFO: renamed from: h */
    public final LoggerBase f11745h;

    /* JADX INFO: renamed from: i */
    public RectF f11746i;

    /* JADX INFO: renamed from: j */
    public ArrayList f11747j;

    /* JADX INFO: renamed from: k */
    public RectF f11748k;

    /* JADX INFO: renamed from: l */
    public SelectedDataType f11749l;

    /* JADX INFO: renamed from: m */
    public RectF f11750m;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectiontype/BaseSelectionTypeFactory$Companion;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {

        @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
        public static final /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f11751a;

            static {
                int[] iArr = new int[SelectionMethod.values().length];
                try {
                    iArr[SelectionMethod.SELECTION_METHOD_TAP_OBJECT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SelectionMethod.SELECTION_METHOD_TAP_AGAIN.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SelectionMethod.SELECTION_METHOD_TAP_NEXT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[SelectionMethod.SELECTION_METHOD_TAP_EMPTY_AREA.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[SelectionMethod.SELECTION_METHOD_DRAWING.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[SelectionMethod.SELECTION_METHOD_RESIZE_HANDLER.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[SelectionMethod.SELECTION_METHOD_RESIZE_LINE.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[SelectionMethod.SELECTION_METHOD_RESIZE_TEXT_HANDLER.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[SelectionMethod.SELECTION_METHOD_MOVE.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[SelectionMethod.SELECTION_METHOD_DELAYED_CAPSULE.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                f11751a = iArr;
            }
        }

        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static BaseSelectionTypeFactory m5919a(SelectionMethod selectionMode) {
            AbstractC6405j.m14278f(selectionMode, "selectionMode");
            switch (WhenMappings.f11751a[selectionMode.ordinal()]) {
                case 1:
                case 2:
                    return new TapObjectSelectionTypeFactory();
                case 3:
                    return new NextObjectSelectionTypeFactory();
                case 4:
                    return new TapEmptyAreaSelectionTypeFactory();
                case 5:
                    return new DrawingSelectionTypeFactory();
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    return new ResizeSelectionTypeFactory();
                default:
                    return new BaseSelectionTypeFactory();
            }
        }

        private Companion() {
        }
    }

    public BaseSelectionTypeFactory() {
        Logger.f13199a.getClass();
        this.f11745h = Logger.Companion.m6513b("BaseSelectionTypeFactory");
        this.f11746i = new RectF();
        this.f11747j = new ArrayList();
        this.f11748k = new RectF();
        this.f11749l = SelectedDataType.UNDEFINED;
        this.f11750m = new RectF();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b8  */
    /* JADX INFO: renamed from: a */
    public static Pair m5911a(ArrayList arrayList, MotionEvent event) {
        Rect rect;
        String string;
        AbstractC6405j.m14278f(event, "event");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            for (OcrData.BlockInfo blockInfo : ((TextEntity) it.next()).f16755b.getBlockList()) {
                for (OcrData.LineInfo lineInfo : blockInfo.getLineList()) {
                    for (OcrData.WordInfo wordInfo : lineInfo.getWordList()) {
                        if (wordInfo.getRect().contains((int) event.getX(), (int) event.getY())) {
                            if (AbstractC6405j.m14274b(wordInfo.toString(), blockInfo.toString())) {
                                Rect rect2 = wordInfo.getRect();
                                Rect rect3 = blockInfo.getRect();
                                if (Math.abs(rect2.left - rect3.left) > 5 || Math.abs(rect2.top - rect3.top) > 5 || Math.abs(rect2.right - rect3.right) > 5 || Math.abs(rect2.bottom - rect3.bottom) > 5) {
                                    rect = new Rect(wordInfo.getRect());
                                    rect.top = lineInfo.getRect().top;
                                    rect.bottom = lineInfo.getRect().bottom;
                                    string = wordInfo.toString();
                                } else {
                                    rect = new Rect(blockInfo.getRect());
                                    string = blockInfo.toString();
                                }
                            } else {
                                rect = new Rect(wordInfo.getRect());
                                rect.top = lineInfo.getRect().top;
                                rect.bottom = lineInfo.getRect().bottom;
                                string = wordInfo.toString();
                            }
                            return new Pair(rect, string);
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList m5912b(Rect rect, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            OnScreenEntity onScreenEntity = (OnScreenEntity) it.next();
            if (onScreenEntity instanceof TextEntity) {
                ArrayList arrayList3 = new ArrayList();
                TextEntity textEntity = (TextEntity) onScreenEntity;
                OcrData.BlockInfo blockInfo = textEntity.f16756c;
                ScreenBoundaryInfo.f11993o.getClass();
                ScreenBoundaryInfo screenBoundaryInfo = ScreenBoundaryInfo.f11996r;
                if (rect.contains(ImageUtils.m6468e(screenBoundaryInfo != null ? screenBoundaryInfo.m5977g() : null, blockInfo.getPoly()))) {
                    arrayList3.add(blockInfo);
                } else {
                    OcrConverterUtil.f12445a.getClass();
                    OcrConverterUtil.m6096a(blockInfo, rect, arrayList3);
                }
                if (!arrayList3.isEmpty()) {
                    arrayList2.add(new TextEntity(textEntity.f16755b, (OcrData.BlockInfo) AbstractC7332o.m15720H(arrayList3)));
                }
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: c */
    public final DataCollector m5913c() {
        DataCollector dataCollector = this.f11741d;
        if (dataCollector != null) {
            return dataCollector;
        }
        AbstractC6405j.m14283k("dataCollector");
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public final ArrayList m5914d() {
        ArrayList arrayList = this.f11738a;
        if (arrayList != null) {
            return arrayList;
        }
        AbstractC6405j.m14283k("intersectedDataList");
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public final ScreenBoundaryInfo m5915e() {
        ScreenBoundaryInfo screenBoundaryInfo = this.f11739b;
        if (screenBoundaryInfo != null) {
            return screenBoundaryInfo;
        }
        AbstractC6405j.m14283k("screenBoundaryInfo");
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public SelectionInfoData mo5916f(MotionEvent event, C0731e c0731e) {
        AbstractC6405j.m14278f(event, "event");
        this.f11745h.mo6510b("Unintended operation", new Object[0]);
        SelectionInfoData selectionInfoData = new SelectionInfoData(null, null, null, null, null, null, ScoverState.TYPE_NFC_SMART_COVER);
        selectionInfoData.f10204f = true;
        return selectionInfoData;
    }

    /* JADX INFO: renamed from: g */
    public final List m5917g() {
        List list = this.f11740c;
        if (list != null) {
            return list;
        }
        AbstractC6405j.m14283k("touchCoordinationList");
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public final void m5918h(SelectedDataType selectedDataType) {
        AbstractC6405j.m14278f(selectedDataType, "<set-?>");
        this.f11749l = selectedDataType;
    }
}
