package com.samsung.android.spen;

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.spen.handwriting.ICoreHandwritingRecognizer;
import com.samsung.android.spen.pdf.ISpenPdfView;
import com.samsung.android.spen.pen.ICoreSpen;
import com.samsung.android.spen.pen.ICoreSpenSettingPenInfo;
import com.samsung.android.spen.pen.ICoreSpenSettingRemoverInfo;
import com.samsung.android.spen.pen.ICoreSpenSettingSelectionInfo;
import com.samsung.android.spen.pen.ICoreSpenSettingUIPenInfo;
import com.samsung.android.spen.pen.document.ISpenFillColorEffect;
import com.samsung.android.spen.pen.document.ISpenLineColorEffect;
import com.samsung.android.spen.pen.document.ISpenLineStyleEffect;
import com.samsung.android.spen.pen.document.ISpenNoteDoc;
import com.samsung.android.spen.pen.document.ISpenObjectBase;
import com.samsung.android.spen.pen.document.ISpenObjectContainer;
import com.samsung.android.spen.pen.document.ISpenObjectShape;
import com.samsung.android.spen.pen.document.ISpenObjectStroke;
import com.samsung.android.spen.pen.document.ISpenPageDoc;
import com.samsung.android.spen.pen.document.ISpenPaintingDoc;
import com.samsung.android.spen.pen.document.ISpenPath;
import com.samsung.android.spen.pen.engine.ICoreSpenCapturePage;
import com.samsung.android.spen.pen.engine.writingview.ICoreSpenWritingView;
import com.samsung.android.spen.pen.engine.writingview.document.ICoreSpenWritingDocument;
import com.samsung.android.spen.pen.painting.ICoreSpenPaintingSurfaceView;
import com.samsung.android.spen.pen.pen.ICoreSpenPenManager;
import com.samsung.android.spen.pen.recogengine.ICoreSpenRecognizer;
import com.samsung.android.spen.pen.recogengine.ICoreSpenRecognizerManager;
import com.samsung.android.spen.pen.recogengine.ICoreSpenTextRecognizer;
import com.samsung.android.spen.pen.setting.ICoreSpenBrushLayoutInfo;
import com.samsung.android.spen.pen.setting.ICoreSpenBrushPenSettingLayout;
import com.samsung.android.spen.pen.setting.ICoreSpenBrushPenTypeLayout;
import com.samsung.android.spen.pen.setting.ICoreSpenColorLayout;
import com.samsung.android.spen.pen.setting.ICoreSpenColorPickerLayout;
import com.samsung.android.spen.pen.setting.ICoreSpenColorPickerPopup;
import com.samsung.android.spen.pen.setting.ICoreSpenColorSettingInfo;
import com.samsung.android.spen.pen.setting.ICoreSpenColorSettingPopup;
import com.samsung.android.spen.pen.setting.ICoreSpenEyedropperLayout;
import com.samsung.android.spen.pen.setting.ICoreSpenPenLayoutInfo;
import com.samsung.android.spen.pen.setting.ICoreSpenSettingBrushLayout;
import com.samsung.android.spen.pen.setting.ICoreSpenSettingFavoritePenLayout;
import com.samsung.android.spen.pen.setting.ICoreSpenSettingPenLayout;
import com.samsung.android.spen.pen.setting.ICoreSpenSettingRemoverLayout;
import com.samsung.android.spen.pen.setting.ICoreSpenSettingSelectionLayout;
import com.samsung.android.spen.pen.setting.color.ICoreSpenColorPaletteProvider;
import com.samsung.android.spen.pen.setting.colorpalette.SpenHSVColor;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0080\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0012H&J\b\u0010\u0013\u001a\u00020\u0014H&J\b\u0010\u0015\u001a\u00020\u0016H&J\b\u0010\u0017\u001a\u00020\u0018H&J\b\u0010\u0019\u001a\u00020\u001aH&J;\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010#H&¢\u0006\u0002\u0010$JW\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010%\u001a\u0004\u0018\u00010!2\b\u0010&\u001a\u0004\u0018\u00010!2\u0006\u0010'\u001a\u00020(H&¢\u0006\u0002\u0010)J\u0018\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020(H&J\b\u0010/\u001a\u000200H&J\u0010\u0010/\u001a\u0002002\u0006\u0010'\u001a\u00020(H&J$\u0010/\u001a\u0002002\u001a\u00101\u001a\u0016\u0012\u0004\u0012\u000203\u0018\u000102j\n\u0012\u0004\u0012\u000203\u0018\u0001`4H&J,\u0010/\u001a\u0002002\u001a\u00101\u001a\u0016\u0012\u0004\u0012\u000203\u0018\u000102j\n\u0012\u0004\u0012\u000203\u0018\u0001`42\u0006\u0010'\u001a\u00020(H&J \u00105\u001a\u0002062\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00107\u001a\u00020-2\u0006\u00108\u001a\u00020-H&J(\u00105\u001a\u0002062\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00109\u001a\u00020-2\u0006\u00107\u001a\u00020-2\u0006\u00108\u001a\u00020-H&J0\u00105\u001a\u0002062\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00109\u001a\u00020-2\u0006\u00107\u001a\u00020-2\u0006\u00108\u001a\u00020-2\u0006\u0010:\u001a\u00020(H&J(\u00105\u001a\u0002062\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010;\u001a\u00020\u001c2\u0006\u00107\u001a\u00020-2\u0006\u0010<\u001a\u00020-H&J(\u00105\u001a\u0002062\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010;\u001a\u00020\u001c2\u0006\u0010=\u001a\u00020>2\u0006\u0010<\u001a\u00020-H&J2\u00105\u001a\u0002062\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010;\u001a\u00020\u001c2\b\u0010?\u001a\u0004\u0018\u00010\u001c2\u0006\u00107\u001a\u00020-2\u0006\u0010<\u001a\u00020-H&J2\u00105\u001a\u0002062\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010;\u001a\u00020\u001c2\b\u0010?\u001a\u0004\u0018\u00010\u001c2\u0006\u0010=\u001a\u00020>2\u0006\u0010<\u001a\u00020-H&J0\u00105\u001a\u0002062\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010;\u001a\u00020\u001c2\u0006\u00107\u001a\u00020-2\u0006\u0010<\u001a\u00020-2\u0006\u0010@\u001a\u00020(H&J:\u00105\u001a\u0002062\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010;\u001a\u00020\u001c2\b\u0010?\u001a\u0004\u0018\u00010\u001c2\u0006\u00107\u001a\u00020-2\u0006\u0010<\u001a\u00020-2\u0006\u0010@\u001a\u00020(H&J*\u0010A\u001a\u00020B2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00107\u001a\u00020-2\u0006\u00108\u001a\u00020-2\b\u0010;\u001a\u0004\u0018\u00010\u001cH&J4\u0010A\u001a\u00020B2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010;\u001a\u0004\u0018\u00010\u001c2\b\u0010?\u001a\u0004\u0018\u00010\u001c2\u0006\u00107\u001a\u00020-2\u0006\u0010<\u001a\u00020-H&J\u0010\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u0001H&J\u0018\u0010D\u001a\u00020E2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020\u0001H&J(\u0010I\u001a\u00020J2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010K\u001a\u00020-2\u0006\u0010L\u001a\u00020(H&J\u0018\u0010M\u001a\u00020N2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J.\u0010O\u001a\u00020P2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020-0R2\u000e\u0010S\u001a\n\u0012\u0004\u0012\u00020T\u0018\u00010R2\u0006\u0010U\u001a\u00020(H&J\b\u0010V\u001a\u00020WH&J\b\u0010X\u001a\u00020YH&J \u0010Z\u001a\u00020[2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\\\u001a\u00020\u0001H&J \u0010]\u001a\u00020^2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010_\u001a\u00020(H&J\b\u0010`\u001a\u00020aH&J\u0018\u0010b\u001a\u00020c2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J.\u0010d\u001a\u00020e2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010f\u001a\b\u0012\u0004\u0012\u00020-0R2\u0006\u0010g\u001a\u00020-H&J\b\u0010h\u001a\u00020iH&J(\u0010j\u001a\u00020k2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010<\u001a\u00020-2\u0006\u0010l\u001a\u00020-H&J8\u0010m\u001a\u00020n2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010S\u001a\n\u0012\u0004\u0012\u00020T\u0018\u00010R2\u0006\u0010o\u001a\u00020(2\u0006\u0010p\u001a\u00020(H&J2\u0010q\u001a\u00020r2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010<\u001a\u00020-2\b\u0010s\u001a\u0004\u0018\u00010!2\u0006\u0010U\u001a\u00020(H&J0\u0010t\u001a\u00020u2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010v\u001a\u00020-2\u0006\u0010s\u001a\u00020!2\u0006\u0010o\u001a\u00020(H&J0\u0010w\u001a\u00020x2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010y\u001a\u00020z2\u0006\u0010{\u001a\u00020-2\u0006\u0010|\u001a\u00020-H&J \u0010}\u001a\u00020~2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010v\u001a\u00020-H&J\"\u0010\u007f\u001a\u00030\u0080\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0007\u0010\u0081\u0001\u001a\u00020(H&J?\u0010\u0082\u0001\u001a\u00030\u0083\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0007\u0010\u0084\u0001\u001a\u00020\u00012\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020-0R2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020T0RH&J\u001a\u0010\u0085\u0001\u001a\u00030\u0086\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J#\u0010\u0087\u0001\u001a\u00030\u0088\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0007\u0010\u0089\u0001\u001a\u00020(H&J#\u0010\u008a\u0001\u001a\u00030\u008b\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0007\u0010\u0089\u0001\u001a\u00020(H&J\u001a\u0010\u008c\u0001\u001a\u00030\u008d\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0013\u0010\u008e\u0001\u001a\u00030\u008f\u00012\u0007\u0010\u0090\u0001\u001a\u00020\u0001H&¨\u0006\u0091\u0001"}, m14256d2 = {"Lcom/samsung/android/spen/SpenCoreFactory;", "", "createSpenPdfView", "Lcom/samsung/android/spen/pdf/ISpenPdfView;", "coreContext", "Landroid/content/Context;", StateHandler.KEY_APP_STATE, "createSpenPath", "Lcom/samsung/android/spen/pen/document/ISpenPath;", "createSpenLineStyleEffect", "Lcom/samsung/android/spen/pen/document/ISpenLineStyleEffect;", "createSpenFillColorEffect", "Lcom/samsung/android/spen/pen/document/ISpenFillColorEffect;", "createSpenLineColorEffect", "Lcom/samsung/android/spen/pen/document/ISpenLineColorEffect;", "createSpenSettingPenInfo", "Lcom/samsung/android/spen/pen/ICoreSpenSettingPenInfo;", "createSpenSettingUIPenInfo", "Lcom/samsung/android/spen/pen/ICoreSpenSettingUIPenInfo;", "createSpenSettingRemoverInfo", "Lcom/samsung/android/spen/pen/ICoreSpenSettingRemoverInfo;", "createSpen", "Lcom/samsung/android/spen/pen/ICoreSpen;", "createHandwritingRecognizer", "Lcom/samsung/android/spen/handwriting/ICoreHandwritingRecognizer;", "createSpenObjectStroke", "Lcom/samsung/android/spen/pen/document/ISpenObjectStroke;", "penName", "", "points", "", "Landroid/graphics/PointF;", "pressures", "", "timeStamps", "", "(Ljava/lang/String;[Landroid/graphics/PointF;[F[I)Lcom/samsung/android/spen/pen/document/ISpenObjectStroke;", "tilts", "orientations", "isTemplateObject", "", "(Ljava/lang/String;[Landroid/graphics/PointF;[F[I[F[FZ)Lcom/samsung/android/spen/pen/document/ISpenObjectStroke;", "createSpenObjectShape", "Lcom/samsung/android/spen/pen/document/ISpenObjectShape;", "type", "", "hasStroke", "createSpenObjectContainer", "Lcom/samsung/android/spen/pen/document/ISpenObjectContainer;", "objectList", "Ljava/util/ArrayList;", "Lcom/samsung/android/spen/pen/document/ISpenObjectBase;", "Lkotlin/collections/ArrayList;", "createSpenNoteDoc", "Lcom/samsung/android/spen/pen/document/ISpenNoteDoc;", IParameterKey.SRC_WIDTH, IParameterKey.SRC_HEIGHT, IParameterKey.SRC_ORIENT, "isSaveHistory", "filePath", "mode", "rotation", "", "password", "discardUnsavedData", "createSpenPaintingDoc", "Lcom/samsung/android/spen/pen/document/ISpenPaintingDoc;", "rawPaintingDoc", "createSpenPaintingSurfaceView", "Lcom/samsung/android/spen/pen/painting/ICoreSpenPaintingSurfaceView;", "createSpenWritingDocument", "Lcom/samsung/android/spen/pen/engine/writingview/document/ICoreSpenWritingDocument;", "pageDoc", "createSpenWritingView", "Lcom/samsung/android/spen/pen/engine/writingview/ICoreSpenWritingView;", "drawingType", "isAsyncDrawing", "createSpenPenManager", "Lcom/samsung/android/spen/pen/pen/ICoreSpenPenManager;", "createSpenPenLayoutInfo", "Lcom/samsung/android/spen/pen/setting/ICoreSpenPenLayoutInfo;", "paletteList", "", "recentList", "Lcom/samsung/android/spen/pen/setting/colorpalette/SpenHSVColor;", "supportEyedropper", "createSpenColorSettingInfo", "Lcom/samsung/android/spen/pen/setting/ICoreSpenColorSettingInfo;", "createSpenColorPaletteProvider", "Lcom/samsung/android/spen/pen/setting/color/ICoreSpenColorPaletteProvider;", "createSpenSettingPenLayout", "Lcom/samsung/android/spen/pen/setting/ICoreSpenSettingPenLayout;", "layoutInfo", "createSpenSettingRemoverLayout", "Lcom/samsung/android/spen/pen/setting/ICoreSpenSettingRemoverLayout;", "supportHighlighterOnly", "createSpenSettingSelectionInfo", "Lcom/samsung/android/spen/pen/ICoreSpenSettingSelectionInfo;", "createSpenSettingSelectionLayout", "Lcom/samsung/android/spen/pen/setting/ICoreSpenSettingSelectionLayout;", "createSpenColorSettingPopup", "Lcom/samsung/android/spen/pen/setting/ICoreSpenColorSettingPopup;", "swatchList", "maxSelectCount", "createSpenBrushLayoutInfo", "Lcom/samsung/android/spen/pen/setting/ICoreSpenBrushLayoutInfo;", "createSpenSettingFavoritePenLayout", "Lcom/samsung/android/spen/pen/setting/ICoreSpenSettingFavoritePenLayout;", "penCount", "createSpenColorLayout", "Lcom/samsung/android/spen/pen/setting/ICoreSpenColorLayout;", "isSupportEyedropper", "isUseForBrush", "createSpenColorPickerLayout", "Lcom/samsung/android/spen/pen/setting/ICoreSpenColorPickerLayout;", "hsvColor", "createSpenColorPickerPopup", "Lcom/samsung/android/spen/pen/setting/ICoreSpenColorPickerPopup;", "viewMode", "createSpenEyedropperLayout", "Lcom/samsung/android/spen/pen/setting/ICoreSpenEyedropperLayout;", "canvasLayout", "Landroid/view/ViewGroup;", "startMargin", "topMargin", "createSpenBrushPenTypeLayout", "Lcom/samsung/android/spen/pen/setting/ICoreSpenBrushPenTypeLayout;", "createSpenBrushPenSettingLayout", "Lcom/samsung/android/spen/pen/setting/ICoreSpenBrushPenSettingLayout;", "needSeekBarStroke", "createSpenSettingBrushLayout", "Lcom/samsung/android/spen/pen/setting/ICoreSpenSettingBrushLayout;", "childInfo", "createSpenRecognizerManager", "Lcom/samsung/android/spen/pen/recogengine/ICoreSpenRecognizerManager;", "createSpenRecognizer", "Lcom/samsung/android/spen/pen/recogengine/ICoreSpenRecognizer;", "createPluginObject", "createSpenTextRecognizer", "Lcom/samsung/android/spen/pen/recogengine/ICoreSpenTextRecognizer;", "createSpenCapturePage", "Lcom/samsung/android/spen/pen/engine/ICoreSpenCapturePage;", "createSpenPageDoc", "Lcom/samsung/android/spen/pen/document/ISpenPageDoc;", "rawPageDoc", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface SpenCoreFactory {
    ICoreHandwritingRecognizer createHandwritingRecognizer();

    ICoreSpen createSpen();

    ICoreSpenBrushLayoutInfo createSpenBrushLayoutInfo();

    ICoreSpenBrushPenSettingLayout createSpenBrushPenSettingLayout(Context coreContext, Context appContext, boolean needSeekBarStroke);

    ICoreSpenBrushPenTypeLayout createSpenBrushPenTypeLayout(Context coreContext, Context appContext, int viewMode);

    ICoreSpenCapturePage createSpenCapturePage(Context coreContext, Context appContext);

    ICoreSpenColorLayout createSpenColorLayout(Context coreContext, Context appContext, List<SpenHSVColor> recentList, boolean isSupportEyedropper, boolean isUseForBrush);

    ICoreSpenColorPaletteProvider createSpenColorPaletteProvider();

    ICoreSpenColorPickerLayout createSpenColorPickerLayout(Context coreContext, Context appContext, int mode, float[] hsvColor, boolean supportEyedropper);

    ICoreSpenColorPickerPopup createSpenColorPickerPopup(Context coreContext, Context appContext, int viewMode, float[] hsvColor, boolean isSupportEyedropper);

    ICoreSpenColorSettingInfo createSpenColorSettingInfo();

    ICoreSpenColorSettingPopup createSpenColorSettingPopup(Context coreContext, Context appContext, List<Integer> swatchList, int maxSelectCount);

    ICoreSpenEyedropperLayout createSpenEyedropperLayout(Context coreContext, Context appContext, ViewGroup canvasLayout, int startMargin, int topMargin);

    ISpenFillColorEffect createSpenFillColorEffect();

    ISpenLineColorEffect createSpenLineColorEffect();

    ISpenLineStyleEffect createSpenLineStyleEffect();

    ISpenNoteDoc createSpenNoteDoc(Context appContext, int width, int height);

    ISpenNoteDoc createSpenNoteDoc(Context appContext, int orientation, int width, int height);

    ISpenNoteDoc createSpenNoteDoc(Context appContext, int orientation, int width, int height, boolean isSaveHistory);

    ISpenNoteDoc createSpenNoteDoc(Context appContext, String filePath, double rotation, int mode);

    ISpenNoteDoc createSpenNoteDoc(Context appContext, String filePath, int width, int mode);

    ISpenNoteDoc createSpenNoteDoc(Context appContext, String filePath, int width, int mode, boolean discardUnsavedData);

    ISpenNoteDoc createSpenNoteDoc(Context appContext, String filePath, String password, double rotation, int mode);

    ISpenNoteDoc createSpenNoteDoc(Context appContext, String filePath, String password, int width, int mode);

    ISpenNoteDoc createSpenNoteDoc(Context appContext, String filePath, String password, int width, int mode, boolean discardUnsavedData);

    ISpenObjectContainer createSpenObjectContainer();

    ISpenObjectContainer createSpenObjectContainer(ArrayList<ISpenObjectBase> objectList);

    ISpenObjectContainer createSpenObjectContainer(ArrayList<ISpenObjectBase> objectList, boolean isTemplateObject);

    ISpenObjectContainer createSpenObjectContainer(boolean isTemplateObject);

    ISpenObjectShape createSpenObjectShape(int type, boolean hasStroke);

    ISpenObjectStroke createSpenObjectStroke();

    ISpenObjectStroke createSpenObjectStroke(String penName, PointF[] points, float[] pressures, int[] timeStamps);

    ISpenObjectStroke createSpenObjectStroke(String penName, PointF[] points, float[] pressures, int[] timeStamps, float[] tilts, float[] orientations, boolean isTemplateObject);

    ISpenPageDoc createSpenPageDoc(Object rawPageDoc);

    ISpenPaintingDoc createSpenPaintingDoc(Context appContext, int width, int height, String filePath);

    ISpenPaintingDoc createSpenPaintingDoc(Context appContext, String filePath, String password, int width, int mode);

    ISpenPaintingDoc createSpenPaintingDoc(Object rawPaintingDoc);

    ICoreSpenPaintingSurfaceView createSpenPaintingSurfaceView(Context coreContext, Context appContext);

    ISpenPath createSpenPath();

    ISpenPdfView createSpenPdfView(Context coreContext, Context appContext);

    ICoreSpenPenLayoutInfo createSpenPenLayoutInfo(List<Integer> paletteList, List<SpenHSVColor> recentList, boolean supportEyedropper);

    ICoreSpenPenManager createSpenPenManager(Context coreContext, Context appContext);

    ICoreSpenRecognizer createSpenRecognizer(Context coreContext, Context appContext, boolean createPluginObject);

    ICoreSpenRecognizerManager createSpenRecognizerManager(Context coreContext, Context appContext);

    ICoreSpenSettingBrushLayout createSpenSettingBrushLayout(Context coreContext, Context appContext, Object childInfo, List<Integer> paletteList, List<SpenHSVColor> recentList);

    ICoreSpenSettingFavoritePenLayout createSpenSettingFavoritePenLayout(Context coreContext, Context appContext, int mode, int penCount);

    ICoreSpenSettingPenInfo createSpenSettingPenInfo();

    ICoreSpenSettingPenLayout createSpenSettingPenLayout(Context coreContext, Context appContext, Object layoutInfo);

    ICoreSpenSettingRemoverInfo createSpenSettingRemoverInfo();

    ICoreSpenSettingRemoverLayout createSpenSettingRemoverLayout(Context coreContext, Context appContext, boolean supportHighlighterOnly);

    ICoreSpenSettingSelectionInfo createSpenSettingSelectionInfo();

    ICoreSpenSettingSelectionLayout createSpenSettingSelectionLayout(Context coreContext, Context appContext);

    ICoreSpenSettingUIPenInfo createSpenSettingUIPenInfo();

    ICoreSpenTextRecognizer createSpenTextRecognizer(Context coreContext, Context appContext, boolean createPluginObject);

    ICoreSpenWritingDocument createSpenWritingDocument(Object pageDoc);

    ICoreSpenWritingView createSpenWritingView(Context coreContext, Context appContext, int drawingType, boolean isAsyncDrawing);
}
