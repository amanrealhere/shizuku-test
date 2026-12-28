package com.samsung.android.app.sdk.deepsky.textextraction.selectionui;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.app.sdk.deepsky.barcode.result.Barcode;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.data.CapsuleActionType;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectionInfo;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TranslateLanguageHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TranslationTokenInfo;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import lu.InterfaceC6854c;
import p610zc.C13113q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000ü\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\bf\u0018\u00002\u00020\u0001:\u0012\u008e\u0001\u008f\u0001\u0090\u0001\u0091\u0001\u0092\u0001\u0093\u0001\u0094\u0001\u0095\u0001\u0096\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000bH&¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0015H&¢\u0006\u0004\b\u001a\u0010\u0018J\u0017\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001bH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b#\u0010\"J\u0017\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$H&¢\u0006\u0004\b&\u0010'J\u001d\u0010+\u001a\u00020\u00042\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(H&¢\u0006\u0004\b+\u0010,J'\u00100\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u000bH&¢\u0006\u0004\b0\u00101J\u001f\u00102\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u0011H&¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u000bH&¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0004H&¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0004H&¢\u0006\u0004\b8\u00107J\u001d\u0010;\u001a\u00020\u00042\f\u0010:\u001a\b\u0012\u0004\u0012\u0002090(H&¢\u0006\u0004\b;\u0010,J\u0017\u0010>\u001a\u00020\u00042\u0006\u0010=\u001a\u00020<H&¢\u0006\u0004\b>\u0010?J\u001f\u0010C\u001a\u00020\u00042\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020\u000bH&¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\u00042\u0006\u0010=\u001a\u00020EH&¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0004H&¢\u0006\u0004\bH\u00107J\u0017\u0010I\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\bI\u0010\u000eJ\u0017\u0010J\u001a\u00020\u00042\u0006\u0010=\u001a\u00020EH&¢\u0006\u0004\bJ\u0010GJ\u000f\u0010L\u001a\u00020KH&¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\bN\u0010\u000eJ\u0017\u0010O\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000bH&¢\u0006\u0004\bO\u0010\u000eJ\u000f\u0010P\u001a\u00020\u0004H&¢\u0006\u0004\bP\u00107J\u000f\u0010Q\u001a\u00020\u000bH&¢\u0006\u0004\bQ\u00105J\u0017\u0010T\u001a\u00020\u00042\u0006\u0010S\u001a\u00020RH&¢\u0006\u0004\bT\u0010UJ\u0017\u0010W\u001a\u00020\u00042\u0006\u0010S\u001a\u00020VH&¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020\u0004H&¢\u0006\u0004\bY\u00107J\u0017\u0010\\\u001a\u00020\u00042\u0006\u0010[\u001a\u00020ZH&¢\u0006\u0004\b\\\u0010]J\u0011\u0010_\u001a\u0004\u0018\u00010^H&¢\u0006\u0004\b_\u0010`J\u0011\u0010b\u001a\u0004\u0018\u00010aH&¢\u0006\u0004\bb\u0010cJ\u0017\u0010d\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\bd\u0010\u000eJ\u001d\u0010f\u001a\u0010\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020<\u0018\u00010eH&¢\u0006\u0004\bf\u0010gJ\u000f\u0010h\u001a\u00020\u000bH&¢\u0006\u0004\bh\u00105J\u0017\u0010j\u001a\u00020\u00042\u0006\u0010i\u001a\u00020\u0015H&¢\u0006\u0004\bj\u0010\u0018J\u0017\u0010k\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\bk\u0010\u000eJ\u0017\u0010l\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\bl\u0010\u000eJ#\u0010q\u001a\u00020\u00042\u0006\u0010n\u001a\u00020m2\n\b\u0002\u0010p\u001a\u0004\u0018\u00010oH&¢\u0006\u0004\bq\u0010rJ\u0017\u0010t\u001a\u00020\u00042\u0006\u0010S\u001a\u00020sH&¢\u0006\u0004\bt\u0010uJ\u0017\u0010v\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\bv\u0010\u000eJ\u0017\u0010w\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\bw\u0010\u000eJ\u001f\u0010{\u001a\u00020\u00042\u0006\u0010y\u001a\u00020x2\u0006\u0010[\u001a\u00020zH'¢\u0006\u0004\b{\u0010|J\u0018\u0010\u007f\u001a\u00020\u00042\u0006\u0010~\u001a\u00020}H'¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001b\u0010\u0082\u0001\u001a\u00020\u00042\u0007\u0010S\u001a\u00030\u0081\u0001H'¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001b\u0010\u0085\u0001\u001a\u00020\u00042\u0007\u0010S\u001a\u00030\u0084\u0001H'¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J&\u0010\u008b\u0001\u001a\u00020\u00042\b\u0010\u0088\u0001\u001a\u00030\u0087\u00012\b\u0010\u008a\u0001\u001a\u00030\u0089\u0001H'¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u0011\u0010\u008d\u0001\u001a\u00020\u0004H'¢\u0006\u0005\b\u008d\u0001\u00107¨\u0006\u0097\u0001À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper;", "", "Landroid/view/View;", "view", "", "init", "(Landroid/view/View;)V", "Landroid/app/PendingIntent;", "pendingIntent", "setPendingShareIntent", "(Landroid/app/PendingIntent;)V", "", CaptureRoutineContract.Tool.PARAM_ENABLED, "setMagnifierEnabled", "(Z)V", "visible", "setImeVisible", "", WiggleAnimationConfig.KEY_SCALE, "setScaleFactor", "(F)V", "", "scaleState", "setOnScaleState", "(I)V", "translationState", "setOnTranslationState", "Landroid/view/MotionEvent;", "event", "handleTouchEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/graphics/Canvas;", "canvas", "drawSelection", "(Landroid/graphics/Canvas;)V", "drawTranslation", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;", "textData", "setTextData", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;)V", "", "Lcom/samsung/android/app/sdk/deepsky/barcode/result/Barcode;", "barcodeList", "setBarcodeList", "(Ljava/util/List;)V", "x", "y", "isLongPress", "startTextSelectionWithCoordinate", "(FFZ)Z", "startBarcodeSelection", "(FF)Z", "startTextSelectionByButton", "()Z", "finishTextSelection", "()V", "selectAll", "Landroid/graphics/Point;", "points", "selectWordsByPoints", "Landroid/graphics/Rect;", ImageConst.KEY_RECT, "selectCharactersByRectByOverlap", "(Landroid/graphics/Rect;)V", "Landroid/graphics/Bitmap;", "bitmap", "isScale", "setBitmap", "(Landroid/graphics/Bitmap;Z)V", "Landroid/graphics/RectF;", "setBitmapRect", "(Landroid/graphics/RectF;)V", "clearAllSelection", "setDimEnabled", "updateTextSelection", "", "getSelectedText", "()Ljava/lang/String;", "setEnableCopyPastePopup", "setUnderlineVisible", "dismissPopupMenu", "isTextSelected", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$OnSelectedTextChangeListener;", "listener", "setOnSelectedTextChangeListener", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$OnSelectedTextChangeListener;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$OnToolbarMenuClickListener;", "setOnToolbarMenuClickListener", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$OnToolbarMenuClickListener;)V", "onConfigurationChanged", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$ProgressBarCallback;", "callback", "setProgressBarCallback", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$ProgressBarCallback;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleHelper;", "getCapsuleHelper", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleHelper;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TranslateLanguageHelper;", "getTranslateLanguageHelper", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TranslateLanguageHelper;", "setDragAndDropEnabled", "Lkotlin/Pair;", "getSelectionHandlePositions", "()Lkotlin/Pair;", "isSelectionHandlePressed", WiggleAnimationConfig.KEY_COLORINT, "setSelectionAreaColor", "setSelectionHandleMovingEnabled", "setSelectionHandleGradientEnabled", "", "colors", "", "positions", "setSelectionHandleGradientColors", "([I[F)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$SelectionHandleListener;", "setSelectionHandleListener", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$SelectionHandleListener;)V", "setMultiSelectEnabled", "setViewTableEnabled", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TranslationTokenInfo;", "tokenInfo", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$ImageTranslationResultCallback;", "startImageTranslation", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TranslationTokenInfo;Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$ImageTranslationResultCallback;)V", "Landroid/view/ViewGroup;", "layout", "initCapsuleLayout", "(Landroid/view/ViewGroup;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$CapsuleListener;", "setCapsuleListener", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$CapsuleListener;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$TranslateCapsuleClickListener;", "setTranslateClickListener", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$TranslateCapsuleClickListener;)V", "Landroid/net/Uri;", "imageUri", "Lzc/q;", "data", "addActionCapsule", "(Landroid/net/Uri;Lzc/q;)V", "finishTranslate", "OnToolbarMenuClickListener", "OnSelectedTextChangeListener", "ProgressBarCallback", "SelectionHandleListener", "DragAndDropListener", "ActionModeListener", "TranslateCapsuleClickListener", "ImageTranslationResultCallback", "CapsuleListener", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public interface TextExtractionDrawHelper {

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$ActionModeListener;", "", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public interface ActionModeListener {
    }

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\bÀ\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$CapsuleListener;", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/data/CapsuleActionType;", "capsuleActionType", "", "onClick", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/data/CapsuleActionType;)V", "onAdd", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC6854c
    public interface CapsuleListener {
        void onAdd(CapsuleActionType capsuleActionType);

        void onClick(CapsuleActionType capsuleActionType);
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$DragAndDropListener;", "", "onDragAndDropStart", "", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public interface DragAndDropListener {
        void onDragAndDropStart();
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bg\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$ImageTranslationResultCallback;", "", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC6854c
    public interface ImageTranslationResultCallback {
    }

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$OnSelectedTextChangeListener;", "", "onChanged", "", "selectedText", "", "selectionInfo", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectionInfo;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public interface OnSelectedTextChangeListener {
        void onChanged(SelectionInfo selectionInfo);

        void onChanged(String selectedText);
    }

    @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$OnToolbarMenuClickListener;", "", "onExternalAppCalled", "", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public interface OnToolbarMenuClickListener {
        void onExternalAppCalled();
    }

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$ProgressBarCallback;", "", "startProgressBar", "", "finishProgressBar", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public interface ProgressBarCallback {
        void finishProgressBar();

        void startProgressBar();
    }

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&¨\u0006\u0006À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$SelectionHandleListener;", "", "onHandleTouchDown", "", "onHandleMove", "onHandleStop", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public interface SelectionHandleListener {
        void onHandleMove();

        void onHandleStop();

        void onHandleTouchDown();
    }

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$TranslateCapsuleClickListener;", "", "onClick", "", "isOn", "", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC6854c
    public interface TranslateCapsuleClickListener {
        void onClick(boolean isOn);
    }

    @InterfaceC6854c
    void addActionCapsule(Uri imageUri, C13113q data);

    void clearAllSelection();

    void dismissPopupMenu();

    void drawSelection(Canvas canvas);

    void drawTranslation(Canvas canvas);

    void finishTextSelection();

    @InterfaceC6854c
    void finishTranslate();

    CapsuleHelper getCapsuleHelper();

    String getSelectedText();

    Pair getSelectionHandlePositions();

    /* JADX INFO: renamed from: getTranslateLanguageHelper */
    TranslateLanguageHelper getTranslateLangHelper();

    boolean handleTouchEvent(MotionEvent event);

    void init(View view);

    @InterfaceC6854c
    void initCapsuleLayout(ViewGroup layout);

    boolean isSelectionHandlePressed();

    boolean isTextSelected();

    void onConfigurationChanged();

    void selectAll();

    void selectCharactersByRectByOverlap(Rect rect);

    void selectWordsByPoints(List<? extends Point> points);

    void setBarcodeList(List<Barcode> barcodeList);

    void setBitmap(Bitmap bitmap, boolean isScale);

    void setBitmapRect(RectF rect);

    @InterfaceC6854c
    void setCapsuleListener(CapsuleListener listener);

    void setDimEnabled(boolean enabled);

    void setDragAndDropEnabled(boolean enabled);

    void setEnableCopyPastePopup(boolean enabled);

    void setImeVisible(boolean visible);

    void setMagnifierEnabled(boolean enabled);

    void setMultiSelectEnabled(boolean enabled);

    void setOnScaleState(int scaleState);

    void setOnSelectedTextChangeListener(OnSelectedTextChangeListener listener);

    void setOnToolbarMenuClickListener(OnToolbarMenuClickListener listener);

    void setOnTranslationState(int translationState);

    void setPendingShareIntent(PendingIntent pendingIntent);

    void setProgressBarCallback(ProgressBarCallback callback);

    void setScaleFactor(float scale);

    void setSelectionAreaColor(int color);

    void setSelectionHandleGradientColors(int[] colors, float[] positions);

    void setSelectionHandleGradientEnabled(boolean enabled);

    void setSelectionHandleListener(SelectionHandleListener listener);

    void setSelectionHandleMovingEnabled(boolean enabled);

    void setTextData(TextData textData);

    @InterfaceC6854c
    void setTranslateClickListener(TranslateCapsuleClickListener listener);

    void setUnderlineVisible(boolean visible);

    void setViewTableEnabled(boolean enabled);

    boolean startBarcodeSelection(float x2, float y6);

    @InterfaceC6854c
    void startImageTranslation(TranslationTokenInfo tokenInfo, ImageTranslationResultCallback callback);

    boolean startTextSelectionByButton();

    boolean startTextSelectionWithCoordinate(float x2, float y6, boolean isLongPress);

    void updateTextSelection(RectF rect);
}
