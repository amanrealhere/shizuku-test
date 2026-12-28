package com.samsung.android.aidrawing.common.flow.state;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.ViewGroup;
import com.samsung.android.aidrawing.common.data.PanelDrawingMode;
import com.samsung.android.aidrawing.common.data.PanelState;
import com.samsung.android.aidrawing.view.ImageLocationInfo;
import com.samsung.android.aidrawing.view.SpenNoteDocSizeInfo;
import com.samsung.android.aidrawing.view.spen.data.PenInputMode;
import com.samsung.android.spen.pen.document.SpenNoteDoc;
import com.samsung.android.spen.pen.document.SpenObjectStroke;
import com.samsung.android.spen.pen.document.SpenPageDoc;
import java.util.ArrayDeque;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import mu.C7339v;
import p131ey.AbstractC4374e1;
import p131ey.C4410q1;
import p131ey.InterfaceC4390k;
import p131ey.InterfaceC4404o1;
import p131ey.InterfaceC4424w0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:(\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*\u0082\u0001(+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQR¨\u0006S"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "T", "Ley/w0;", "WrittenText", "MaskedRect", "MaskedImage", "PreloadImage", "ResultImage", "ResultImageList", "OriginBitmap", "OriginRevealImage", "CurrentResultMode", "CurrentPageIndex", "Description", "PenStrokes", "OriginSpenNoteDoc", "OriginSpenPageDoc", "OriginSpenHistoryUndo", "OriginSpenHistoryRedo", "GenerateWithGemini", "ImageStyle", "ResultImageLocation", "HasDrawing", "CurrentInputMode", "CurrentPenColor", "NoteDocSize", "CurrentSpenDrawingViewIdentity", "InitialNoteDocOrientation", "CurrentPanelState", "IsFolded", "InitialOrientation", "UiModeNight", "IsLoading", "TransparencyValue", "FooterLayoutRect", "HideFooterByDrawing", "DrawingActivityLayoutParams", "NeedLightColor", "DrawingMode", "IsTopOrLeftMode", "DebugMode", "StyleCommandForDebug", "NegativeCommandForDebug", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$CurrentInputMode;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$CurrentPageIndex;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$CurrentPanelState;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$CurrentPenColor;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$CurrentResultMode;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$CurrentSpenDrawingViewIdentity;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$DebugMode;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$Description;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$DrawingActivityLayoutParams;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$DrawingMode;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$FooterLayoutRect;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$GenerateWithGemini;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$HasDrawing;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$HideFooterByDrawing;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$ImageStyle;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$InitialNoteDocOrientation;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$InitialOrientation;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$IsFolded;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$IsLoading;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$IsTopOrLeftMode;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$MaskedImage;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$MaskedRect;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$NeedLightColor;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$NegativeCommandForDebug;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$NoteDocSize;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$OriginBitmap;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$OriginRevealImage;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$OriginSpenHistoryRedo;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$OriginSpenHistoryUndo;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$OriginSpenNoteDoc;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$OriginSpenPageDoc;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$PenStrokes;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$PreloadImage;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$ResultImage;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$ResultImageList;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$ResultImageLocation;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$StyleCommandForDebug;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$TransparencyValue;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$UiModeNight;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$WrittenText;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class AdStateFlow<T> implements InterfaceC4424w0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4410q1 f8579a;

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$CurrentInputMode;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "Lcom/samsung/android/aidrawing/view/spen/data/PenInputMode;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class CurrentInputMode extends AdStateFlow<PenInputMode> {
        public CurrentInputMode() {
            super(PenInputMode.NONE);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$CurrentPageIndex;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class CurrentPageIndex extends AdStateFlow<Integer> {
        public CurrentPageIndex() {
            super(0);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$CurrentPanelState;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "Lcom/samsung/android/aidrawing/common/data/PanelState;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class CurrentPanelState extends AdStateFlow<PanelState> {
        public CurrentPanelState() {
            super(PanelState.CREATED);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$CurrentPenColor;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class CurrentPenColor extends AdStateFlow<Integer> {
        public CurrentPenColor() {
            super(-1);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$CurrentResultMode;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class CurrentResultMode extends AdStateFlow<Integer> {
        public CurrentResultMode() {
            super(0);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$CurrentSpenDrawingViewIdentity;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class CurrentSpenDrawingViewIdentity extends AdStateFlow<String> {
        public CurrentSpenDrawingViewIdentity() {
            super("");
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$DebugMode;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class DebugMode extends AdStateFlow<Boolean> {
        public DebugMode() {
            super(Boolean.FALSE);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$Description;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Description extends AdStateFlow<String> {
        public Description() {
            super("");
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$DrawingActivityLayoutParams;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "Landroid/view/ViewGroup$LayoutParams;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class DrawingActivityLayoutParams extends AdStateFlow<ViewGroup.LayoutParams> {
        public DrawingActivityLayoutParams() {
            super(null);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$DrawingMode;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class DrawingMode extends AdStateFlow<String> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DrawingMode() {
            super(PanelDrawingMode.f8465b);
            PanelDrawingMode.f8464a.getClass();
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$FooterLayoutRect;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "Landroid/graphics/Rect;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class FooterLayoutRect extends AdStateFlow<Rect> {
        public FooterLayoutRect() {
            super(new Rect());
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$GenerateWithGemini;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class GenerateWithGemini extends AdStateFlow<Boolean> {
        public GenerateWithGemini() {
            super(Boolean.FALSE);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$HasDrawing;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class HasDrawing extends AdStateFlow<Boolean> {
        public HasDrawing() {
            super(Boolean.FALSE);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$HideFooterByDrawing;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class HideFooterByDrawing extends AdStateFlow<Boolean> {
        public HideFooterByDrawing() {
            super(Boolean.FALSE);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$ImageStyle;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class ImageStyle extends AdStateFlow<String> {
        public ImageStyle() {
            super("");
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$InitialNoteDocOrientation;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class InitialNoteDocOrientation extends AdStateFlow<Integer> {
        public InitialNoteDocOrientation() {
            super(0);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$InitialOrientation;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class InitialOrientation extends AdStateFlow<Integer> {
        public InitialOrientation() {
            super(14);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$IsFolded;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class IsFolded extends AdStateFlow<Boolean> {
        public IsFolded() {
            super(Boolean.FALSE);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$IsLoading;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class IsLoading extends AdStateFlow<Boolean> {
        public IsLoading() {
            super(Boolean.FALSE);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$IsTopOrLeftMode;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class IsTopOrLeftMode extends AdStateFlow<Boolean> {
        public IsTopOrLeftMode() {
            super(Boolean.FALSE);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$MaskedImage;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "Landroid/graphics/Bitmap;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class MaskedImage extends AdStateFlow<Bitmap> {
        public MaskedImage() {
            super(null);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$MaskedRect;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "Landroid/graphics/RectF;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class MaskedRect extends AdStateFlow<RectF> {
        public MaskedRect() {
            super(new RectF(0.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$NeedLightColor;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class NeedLightColor extends AdStateFlow<Boolean> {
        public NeedLightColor() {
            super(Boolean.FALSE);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$NegativeCommandForDebug;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class NegativeCommandForDebug extends AdStateFlow<String> {
        public NegativeCommandForDebug() {
            super("");
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$NoteDocSize;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "Lcom/samsung/android/aidrawing/view/SpenNoteDocSizeInfo;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class NoteDocSize extends AdStateFlow<SpenNoteDocSizeInfo> {
        public NoteDocSize() {
            super(new SpenNoteDocSizeInfo(0, 0));
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$OriginBitmap;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "Landroid/graphics/Bitmap;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class OriginBitmap extends AdStateFlow<Bitmap> {
        public OriginBitmap() {
            super(null);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$OriginRevealImage;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "Landroid/graphics/Bitmap;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class OriginRevealImage extends AdStateFlow<Bitmap> {
        public OriginRevealImage() {
            super(null);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$OriginSpenHistoryRedo;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "Ljava/util/ArrayDeque;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class OriginSpenHistoryRedo extends AdStateFlow<ArrayDeque<Integer>> {
        public OriginSpenHistoryRedo() {
            super(null);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$OriginSpenHistoryUndo;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "Ljava/util/ArrayDeque;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class OriginSpenHistoryUndo extends AdStateFlow<ArrayDeque<Integer>> {
        public OriginSpenHistoryUndo() {
            super(null);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$OriginSpenNoteDoc;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "Lcom/samsung/android/spen/pen/document/SpenNoteDoc;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class OriginSpenNoteDoc extends AdStateFlow<SpenNoteDoc> {
        public OriginSpenNoteDoc() {
            super(null);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$OriginSpenPageDoc;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "Lcom/samsung/android/spen/pen/document/SpenPageDoc;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class OriginSpenPageDoc extends AdStateFlow<SpenPageDoc> {
        public OriginSpenPageDoc() {
            super(null);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$PenStrokes;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "", "Lcom/samsung/android/spen/pen/document/SpenObjectStroke;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class PenStrokes extends AdStateFlow<List<? extends SpenObjectStroke>> {
        public PenStrokes() {
            super(C7339v.f30921a);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$PreloadImage;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "Landroid/graphics/Bitmap;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class PreloadImage extends AdStateFlow<Bitmap> {
        public PreloadImage() {
            super(null);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$ResultImage;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "Landroid/graphics/Bitmap;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class ResultImage extends AdStateFlow<Bitmap> {
        public ResultImage() {
            super(null);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$ResultImageList;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "", "Landroid/graphics/Bitmap;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class ResultImageList extends AdStateFlow<List<? extends Bitmap>> {
        public ResultImageList() {
            super(C7339v.f30921a);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$ResultImageLocation;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "Lcom/samsung/android/aidrawing/view/ImageLocationInfo;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class ResultImageLocation extends AdStateFlow<ImageLocationInfo> {
        public ResultImageLocation() {
            super(new ImageLocationInfo(0.0f, 0.0f, 0, 0));
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$StyleCommandForDebug;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class StyleCommandForDebug extends AdStateFlow<String> {
        public StyleCommandForDebug() {
            super("");
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$TransparencyValue;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class TransparencyValue extends AdStateFlow<Integer> {
        public TransparencyValue() {
            super(0);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$UiModeNight;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class UiModeNight extends AdStateFlow<Boolean> {
        public UiModeNight() {
            super(Boolean.FALSE);
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow$WrittenText;", "Lcom/samsung/android/aidrawing/common/flow/state/AdStateFlow;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class WrittenText extends AdStateFlow<String> {
        public WrittenText() {
            super("");
        }
    }

    public AdStateFlow(Object obj) {
        this.f8579a = AbstractC4374e1.m11836c(obj);
    }

    @Override // p131ey.InterfaceC4430z0
    /* JADX INFO: renamed from: a */
    public final List mo4801a() {
        return this.f8579a.mo4801a();
    }

    @Override // p131ey.InterfaceC4387j
    /* JADX INFO: renamed from: c */
    public final Object mo2086c(InterfaceC4390k interfaceC4390k, Continuation continuation) {
        return this.f8579a.mo2086c(interfaceC4390k, continuation);
    }

    @Override // p131ey.InterfaceC4422v0
    /* JADX INFO: renamed from: d */
    public final void mo4802d() {
        this.f8579a.mo4802d();
        throw null;
    }

    @Override // p131ey.InterfaceC4422v0
    /* JADX INFO: renamed from: e */
    public final boolean mo4803e(Object obj) {
        this.f8579a.setValue(obj);
        return true;
    }

    @Override // p131ey.InterfaceC4422v0
    /* JADX INFO: renamed from: g */
    public final InterfaceC4404o1 mo4804g() {
        return this.f8579a.m12365g();
    }

    @Override // p131ey.InterfaceC4404o1
    public final Object getValue() {
        return this.f8579a.getValue();
    }

    @Override // p131ey.InterfaceC4390k
    /* JADX INFO: renamed from: h */
    public final Object mo2071h(Object obj, Continuation continuation) {
        this.f8579a.setValue(obj);
        return Unit.f28134a;
    }

    @Override // p131ey.InterfaceC4424w0
    public final void setValue(Object obj) {
        this.f8579a.setValue(obj);
    }
}
