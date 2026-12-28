package com.samsung.android.app.sdk.deepsky.textextraction.selectionui;

import android.R;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.C0436e0;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.app.sdk.deepsky.barcode.result.Barcode;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.app.sdk.deepsky.textextraction.R$dimen;
import com.samsung.android.app.sdk.deepsky.textextraction.R$id;
import com.samsung.android.app.sdk.deepsky.textextraction.R$layout;
import com.samsung.android.app.sdk.deepsky.textextraction.R$string;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleHelperImpl;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.TranslateCapsuleListener;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.data.CapsuleActionType;
import com.samsung.android.app.sdk.deepsky.textextraction.languagepack.LangPackManager;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LogUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelperImpl;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.actionmode.ActionModeListener;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.actionmode.TextExtractionActionModeHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.barcode.BarcodeDialogListener;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.barcode.BarcodeHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.ImageInfo;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.MultiSelectBarHorizontalPosition;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectableCharacter;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectableLine;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectableWord;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.HandleController;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper.DragAndDropHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper.HandleWindowHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper.KeyEventHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper.MagnifierHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper.MultiSelectAreaBarHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper.VibrationHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.renderer.BackgroundRenderer;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.renderer.EntityRenderer;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.renderer.SelectionRenderer;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.textselection.TextSelectionHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.util.DrawUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.util.LongPressDetector;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.util.LongPressListener;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.util.TextExtractionState;
import com.samsung.android.app.sdk.deepsky.textextraction.textclassification.TextClassificationHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageTranslateListener;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageTranslator;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.LanguageChangeListener;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.LayoutState;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TextTranslator;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TranslateLanguageHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TranslateLanguageHelperImpl;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TranslationTokenInfo;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.data.ImageTranslationResult;
import com.samsung.android.app.sdk.deepsky.textextraction.util.OcrUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.util.PointUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.util.Rune;
import com.samsung.android.app.sdk.deepsky.textextraction.util.TaskBarUtils;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6403h;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import lu.InterfaceC6854c;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p015ak.RunnableC0272g;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p094dg.DialogInterfaceOnDismissListenerC3994c;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11267qe;
import p610zc.C13113q;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000Ò\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0002Ô\u0001\u0018\u0000 ³\u00022\u00020\u0001:\u0002³\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u001dH\u0016¢\u0006\u0004\b$\u0010\"J\u000f\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010&J\u001d\u0010*\u001a\u00020\b2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\bH\u0016¢\u0006\u0004\b0\u0010&J\u0017\u00101\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u001dH\u0016¢\u0006\u0004\b1\u0010\"J\u0017\u00104\u001a\u00020\u001d2\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\bH\u0016¢\u0006\u0004\b6\u0010&J\u0017\u00109\u001a\u00020\b2\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\b2\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b;\u0010:J\u0017\u0010>\u001a\u00020\b2\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\bH\u0016¢\u0006\u0004\b@\u0010&J\u0017\u0010A\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\bA\u0010\"J\u001d\u0010D\u001a\u00020\b2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020B0'H\u0016¢\u0006\u0004\bD\u0010+J\u0017\u0010G\u001a\u00020\b2\u0006\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bG\u0010HJ\u001f\u0010G\u001a\u00020\b2\u0006\u0010F\u001a\u00020E2\u0006\u0010I\u001a\u00020\u001dH\u0016¢\u0006\u0004\bG\u0010JJ\u0017\u0010K\u001a\u00020\b2\u0006\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bK\u0010HJ\u0017\u0010M\u001a\u00020\b2\u0006\u0010-\u001a\u00020LH\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u001dH\u0016¢\u0006\u0004\bR\u0010\u001fJ'\u0010V\u001a\u00020\u001d2\u0006\u0010S\u001a\u00020\u00132\u0006\u0010T\u001a\u00020\u00132\u0006\u0010U\u001a\u00020\u001dH\u0016¢\u0006\u0004\bV\u0010WJ\u001f\u0010X\u001a\u00020\u001d2\u0006\u0010S\u001a\u00020\u00132\u0006\u0010T\u001a\u00020\u0013H\u0016¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\bH\u0016¢\u0006\u0004\bZ\u0010&J\u0017\u0010[\u001a\u00020\b2\u0006\u0010-\u001a\u00020LH\u0016¢\u0006\u0004\b[\u0010NJ\u000f\u0010\\\u001a\u00020\bH\u0016¢\u0006\u0004\b\\\u0010&J\u000f\u0010]\u001a\u00020\bH\u0016¢\u0006\u0004\b]\u0010&J\u0017\u0010^\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\b^\u0010\"J\u0017\u0010_\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\b_\u0010\"J\u0017\u0010`\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\b`\u0010\"J\u0017\u0010b\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020aH\u0016¢\u0006\u0004\bb\u0010cJ\u0011\u0010e\u001a\u0004\u0018\u00010dH\u0016¢\u0006\u0004\be\u0010fJ\u0011\u0010h\u001a\u0004\u0018\u00010gH\u0016¢\u0006\u0004\bh\u0010iJ\u0017\u0010j\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\bj\u0010\"J\u001d\u0010l\u001a\u0010\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020,\u0018\u00010kH\u0016¢\u0006\u0004\bl\u0010mJ\u000f\u0010n\u001a\u00020\u001dH\u0016¢\u0006\u0004\bn\u0010\u001fJ\u0017\u0010p\u001a\u00020\b2\u0006\u0010o\u001a\u00020\u0017H\u0016¢\u0006\u0004\bp\u0010\u001aJ\u0017\u0010q\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\bq\u0010\"J\u0017\u0010r\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\br\u0010\"J!\u0010w\u001a\u00020\b2\u0006\u0010t\u001a\u00020s2\b\u0010v\u001a\u0004\u0018\u00010uH\u0016¢\u0006\u0004\bw\u0010xJ\u0017\u0010z\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020yH\u0016¢\u0006\u0004\bz\u0010{J\u0017\u0010~\u001a\u00020\b2\u0006\u0010}\u001a\u00020|H\u0016¢\u0006\u0004\b~\u0010\u007fJ\u0011\u0010\u0080\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0080\u0001\u0010&J%\u0010\u0080\u0001\u001a\u00020\b2\b\u0010\u0082\u0001\u001a\u00030\u0081\u00012\u0007\u0010}\u001a\u00030\u0083\u0001H\u0017¢\u0006\u0006\b\u0080\u0001\u0010\u0084\u0001J\u001c\u0010\u0087\u0001\u001a\u00020\b2\b\u0010\u0086\u0001\u001a\u00030\u0085\u0001H\u0017¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001b\u0010\u008a\u0001\u001a\u00020\b2\u0007\u0010\u0010\u001a\u00030\u0089\u0001H\u0017¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001b\u0010\u008d\u0001\u001a\u00020\b2\u0007\u0010\u0010\u001a\u00030\u008c\u0001H\u0017¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J&\u0010\u0093\u0001\u001a\u00020\b2\b\u0010\u0090\u0001\u001a\u00030\u008f\u00012\b\u0010\u0092\u0001\u001a\u00030\u0091\u0001H\u0017¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u0011\u0010\u0095\u0001\u001a\u00020\bH\u0017¢\u0006\u0005\b\u0095\u0001\u0010&J\u0011\u0010\u0096\u0001\u001a\u00020\u001dH\u0002¢\u0006\u0005\b\u0096\u0001\u0010\u001fJ\u0011\u0010\u0097\u0001\u001a\u00020\u001dH\u0002¢\u0006\u0005\b\u0097\u0001\u0010\u001fJ\u0011\u0010\u0098\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b\u0098\u0001\u0010&J\u001a\u0010\u009a\u0001\u001a\u00020\b2\u0007\u0010\u0099\u0001\u001a\u00020\u001dH\u0002¢\u0006\u0005\b\u009a\u0001\u0010\"J\u0011\u0010\u009b\u0001\u001a\u00020\u001dH\u0002¢\u0006\u0005\b\u009b\u0001\u0010\u001fJ\u0011\u0010\u009c\u0001\u001a\u00020\u001dH\u0002¢\u0006\u0005\b\u009c\u0001\u0010\u001fJ\u0011\u0010\u009d\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b\u009d\u0001\u0010&J\u0011\u0010\u009e\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b\u009e\u0001\u0010&J\u0011\u0010\u009f\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b\u009f\u0001\u0010&J\"\u0010 \u0001\u001a\u00020\u001d2\u0006\u0010S\u001a\u00020\u00172\u0006\u0010T\u001a\u00020\u0017H\u0002¢\u0006\u0006\b \u0001\u0010¡\u0001J#\u0010£\u0001\u001a\u00020\b2\u0006\u0010-\u001a\u00020,2\u0007\u0010¢\u0001\u001a\u00020\u001dH\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u001b\u0010¥\u0001\u001a\u00020\b2\b\u0010=\u001a\u0004\u0018\u00010<H\u0002¢\u0006\u0005\b¥\u0001\u0010?J\u001b\u0010¦\u0001\u001a\u00020\b2\b\u0010=\u001a\u0004\u0018\u00010<H\u0002¢\u0006\u0005\b¦\u0001\u0010?J\u0011\u0010§\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b§\u0001\u0010&J\u001b\u0010©\u0001\u001a\u00020\b2\u0007\u0010¨\u0001\u001a\u00020OH\u0002¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u0011\u0010«\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b«\u0001\u0010&J\u0019\u0010¬\u0001\u001a\u00020\u001d2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0005\b¬\u0001\u00105J\"\u0010\u00ad\u0001\u001a\u00020\u001d2\u0006\u0010S\u001a\u00020\u00172\u0006\u0010T\u001a\u00020\u0017H\u0002¢\u0006\u0006\b\u00ad\u0001\u0010¡\u0001J\u0019\u0010®\u0001\u001a\u00020\b2\u0006\u0010U\u001a\u00020\u001dH\u0002¢\u0006\u0005\b®\u0001\u0010\"J*\u0010¯\u0001\u001a\u00020\u001d2\u0006\u0010S\u001a\u00020\u00172\u0006\u0010T\u001a\u00020\u00172\u0006\u0010U\u001a\u00020\u001dH\u0002¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u0011\u0010±\u0001\u001a\u00020\u001dH\u0002¢\u0006\u0005\b±\u0001\u0010\u001fJ2\u0010´\u0001\u001a\u00020\b2\u0006\u00108\u001a\u0002072\u000b\b\u0002\u0010²\u0001\u001a\u0004\u0018\u00010,2\t\b\u0002\u0010³\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0006\b´\u0001\u0010µ\u0001J*\u0010¶\u0001\u001a\u00020\u001d2\u0006\u0010S\u001a\u00020\u00172\u0006\u0010T\u001a\u00020\u00172\u0006\u0010U\u001a\u00020\u001dH\u0002¢\u0006\u0006\b¶\u0001\u0010°\u0001J\u0011\u0010·\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b·\u0001\u0010&J\u0011\u0010¸\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b¸\u0001\u0010&J\u0011\u0010¹\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b¹\u0001\u0010&J\u0011\u0010º\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\bº\u0001\u0010&J\u0011\u0010»\u0001\u001a\u00020\u001dH\u0002¢\u0006\u0005\b»\u0001\u0010\u001fJ\u0018\u0010¼\u0001\u001a\b\u0012\u0004\u0012\u00020,0'H\u0002¢\u0006\u0006\b¼\u0001\u0010½\u0001J\u001c\u0010À\u0001\u001a\u00020\b2\b\u0010¿\u0001\u001a\u00030¾\u0001H\u0002¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\u001b\u0010Ã\u0001\u001a\u00020\b2\u0007\u0010Â\u0001\u001a\u00020OH\u0002¢\u0006\u0006\bÃ\u0001\u0010ª\u0001J\u001c\u0010Æ\u0001\u001a\u00020\b2\b\u0010Å\u0001\u001a\u00030Ä\u0001H\u0002¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J\u0012\u0010È\u0001\u001a\u00020,H\u0002¢\u0006\u0006\bÈ\u0001\u0010É\u0001J\u0011\u0010Ê\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\bÊ\u0001\u0010&R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010Ë\u0001R\u0019\u0010Ì\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R\u0019\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b=\u0010Î\u0001R\u0018\u0010Ð\u0001\u001a\u00030Ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u0019\u0010Ò\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R\u0018\u0010Õ\u0001\u001a\u00030Ô\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R\u0019\u0010×\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0001\u0010Ó\u0001R\u0019\u0010Ø\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010Ó\u0001R\u0019\u0010Ù\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010Ó\u0001R\u0019\u0010Ú\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010Ó\u0001R\u001b\u0010Û\u0001\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001R\u0019\u0010Ý\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010Ó\u0001R\u0017\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0018\u0010Þ\u0001R\u0017\u0010\u001b\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001b\u0010Þ\u0001R\u0019\u0010ß\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0001\u0010Þ\u0001R\u0019\u0010à\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0001\u0010Ó\u0001R\u0019\u0010á\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0001\u0010Ó\u0001R\u0019\u0010â\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bâ\u0001\u0010Ó\u0001R\u0019\u0010ã\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0001\u0010Þ\u0001R\u0019\u0010ä\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0001\u0010Þ\u0001R\u0018\u0010æ\u0001\u001a\u00030å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bæ\u0001\u0010ç\u0001R\u001a\u0010é\u0001\u001a\u00030è\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bé\u0001\u0010ê\u0001R\u0017\u0010ë\u0001\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bë\u0001\u0010ì\u0001R\u0018\u0010í\u0001\u001a\u00030è\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bí\u0001\u0010ê\u0001R\u0017\u0010î\u0001\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0001\u0010Þ\u0001R\u0017\u0010ï\u0001\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\b\n\u0006\bï\u0001\u0010Þ\u0001R\u0018\u0010ð\u0001\u001a\u00030è\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bð\u0001\u0010ê\u0001R\u0019\u0010ñ\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010Ó\u0001R\u0019\u0010ò\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bò\u0001\u0010Ó\u0001R\u001a\u0010ô\u0001\u001a\u00030ó\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bô\u0001\u0010õ\u0001R\u001a\u0010÷\u0001\u001a\u00030ö\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b÷\u0001\u0010ø\u0001R\u001a\u0010ú\u0001\u001a\u00030ù\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R\u0018\u0010ý\u0001\u001a\u00030ü\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bý\u0001\u0010þ\u0001R\u0018\u0010\u0080\u0002\u001a\u00030ÿ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0002\u0010\u0081\u0002R\u0018\u0010\u0083\u0002\u001a\u00030\u0082\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0002\u0010\u0084\u0002R\u0018\u0010\u0086\u0002\u001a\u00030\u0085\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u0087\u0002R\u0018\u0010\u0089\u0002\u001a\u00030\u0088\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0002\u0010\u008a\u0002R\u0018\u0010\u008c\u0002\u001a\u00030\u008b\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0002\u0010\u008d\u0002R\u0018\u0010\u008f\u0002\u001a\u00030\u008e\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0002\u0010\u0090\u0002R\u001a\u0010\u0092\u0002\u001a\u00030\u0091\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0092\u0002\u0010\u0093\u0002R\u0018\u0010\u0095\u0002\u001a\u00030\u0094\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0002\u0010\u0096\u0002R\u0018\u0010\u0098\u0002\u001a\u00030\u0097\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0002\u0010\u0099\u0002R\u0018\u0010\u009b\u0002\u001a\u00030\u009a\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0002\u0010\u009c\u0002R\u0018\u0010\u009e\u0002\u001a\u00030\u009d\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0002\u0010\u009f\u0002R\u0018\u0010¡\u0002\u001a\u00030 \u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0002\u0010¢\u0002R\u001c\u0010¤\u0002\u001a\u0005\u0018\u00010£\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0002\u0010¥\u0002R\u001c\u0010§\u0002\u001a\u0005\u0018\u00010¦\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0002\u0010¨\u0002R\u001b\u0010©\u0002\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0002\u0010ª\u0002R\u001b\u0010«\u0002\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0002\u0010¬\u0002R\u001a\u0010®\u0002\u001a\u00030\u00ad\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b®\u0002\u0010¯\u0002R\u001a\u0010±\u0002\u001a\u00030°\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0002\u0010²\u0002¨\u0006´\u0002"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelperImpl;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "", "init", "(Landroid/view/View;)V", "Landroid/app/PendingIntent;", "pendingIntent", "setPendingShareIntent", "(Landroid/app/PendingIntent;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$OnToolbarMenuClickListener;", "listener", "setOnToolbarMenuClickListener", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$OnToolbarMenuClickListener;)V", "", WiggleAnimationConfig.KEY_SCALE, "setScaleFactor", "(F)V", "", "scaleState", "setOnScaleState", "(I)V", "translationState", "setOnTranslationState", "", "isTextSelected", "()Z", CaptureRoutineContract.Tool.PARAM_ENABLED, "setMagnifierEnabled", "(Z)V", "visible", "setImeVisible", "selectAll", "()V", "", "Landroid/graphics/Point;", "points", "selectWordsByPoints", "(Ljava/util/List;)V", "Landroid/graphics/Rect;", ImageConst.KEY_RECT, "selectCharactersByRectByOverlap", "(Landroid/graphics/Rect;)V", "hapticFeedback", "setUnderlineVisible", "Landroid/view/MotionEvent;", "event", "handleTouchEvent", "(Landroid/view/MotionEvent;)Z", "onConfigurationChanged", "Landroid/graphics/Canvas;", "canvas", "drawSelection", "(Landroid/graphics/Canvas;)V", "drawTranslation", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;", "textData", "setTextData", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;)V", "clearAllSelection", "setDimEnabled", "Lcom/samsung/android/app/sdk/deepsky/barcode/result/Barcode;", "barcodeList", "setBarcodeList", "Landroid/graphics/Bitmap;", "bitmap", "setBitmap", "(Landroid/graphics/Bitmap;)V", "isScale", "(Landroid/graphics/Bitmap;Z)V", "setBarcodeBitmap", "Landroid/graphics/RectF;", "setBitmapRect", "(Landroid/graphics/RectF;)V", "", "getSelectedText", "()Ljava/lang/String;", "startTextSelectionByButton", "x", "y", "isLongPress", "startTextSelectionWithCoordinate", "(FFZ)Z", "startBarcodeSelection", "(FF)Z", "finishTextSelection", "updateTextSelection", "dismissPopupMenu", "showPopupMenu", "setEnableCopyPastePopup", "setMultiSelectEnabled", "setViewTableEnabled", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$OnSelectedTextChangeListener;", "setOnSelectedTextChangeListener", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$OnSelectedTextChangeListener;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleHelper;", "getCapsuleHelper", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleHelper;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TranslateLanguageHelper;", "getTranslateLanguageHelper", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TranslateLanguageHelper;", "setDragAndDropEnabled", "Lkotlin/Pair;", "getSelectionHandlePositions", "()Lkotlin/Pair;", "isSelectionHandlePressed", WiggleAnimationConfig.KEY_COLORINT, "setSelectionAreaColor", "setSelectionHandleMovingEnabled", "setSelectionHandleGradientEnabled", "", "colors", "", "positions", "setSelectionHandleGradientColors", "([I[F)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$SelectionHandleListener;", "setSelectionHandleListener", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$SelectionHandleListener;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$ProgressBarCallback;", "callback", "setProgressBarCallback", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$ProgressBarCallback;)V", "startImageTranslation", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TranslationTokenInfo;", "tokenInfo", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$ImageTranslationResultCallback;", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TranslationTokenInfo;Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$ImageTranslationResultCallback;)V", "Landroid/view/ViewGroup;", "layout", "initCapsuleLayout", "(Landroid/view/ViewGroup;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$CapsuleListener;", "setCapsuleListener", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$CapsuleListener;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$TranslateCapsuleClickListener;", "setTranslateClickListener", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$TranslateCapsuleClickListener;)V", "Landroid/net/Uri;", "imageUri", "Lzc/q;", "data", "addActionCapsule", "(Landroid/net/Uri;Lzc/q;)V", "finishTranslate", "shouldDrawHandlesOnOverlay", "shouldDrawHandlesOnHost", "invalidateSelection", "requested", "setSelectionDrawRequested", "isTalkBackEnabled", "isImageTranslationOn", "initInternal", "enterMultiSelectMode", "updateMultiSelectBar", "startNewAreaSelectionInMultiSelectMode", "(II)Z", "acceptOverlap", "selectCharactersByRect", "(Landroid/graphics/Rect;Z)V", "updateTextExtraction", "updateTextExtractionData", "updateTextExtractionDrawInfo", "contentDescription", "setContentDescription", "(Ljava/lang/String;)V", "updateTextExtractionWithNewRect", "handleTouchEventCommon", "handleLongPress", "updateLongPressState", "canStartNewTextSelection", "(IIZ)Z", "canDrawImageTranslation", ImageConst.KEY_BOUNDARY, "radius", "drawSelectionInternal", "(Landroid/graphics/Canvas;Landroid/graphics/Rect;F)V", "startNewTextSelection", "release", "initTextSelection", "initImageInfo", "cancelRestorePopup", "canShowPopupMenu", "getVisibleCharactersRectList", "()Ljava/util/List;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/LayoutState;", "languageLayoutState", "doImageTranslate", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/LayoutState;)V", Contract.MESSAGE, "showErrorDialog", "Landroid/app/Dialog;", "dialog", "updateSimpleMessageDialogPosition", "(Landroid/app/Dialog;)V", "getWindowBoundsWithoutInsets", "()Landroid/graphics/Rect;", "setTranslateCapsuleDelegate", "Landroid/content/Context;", "teView", "Landroid/view/View;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/ImageInfo;", "imageInfo", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/ImageInfo;", "isReleased", "Z", "com/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelperImpl$attachStateListener$1", "attachStateListener", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelperImpl$attachStateListener$1;", "isImageScale", "isShowPopupEnabled", "isMultiSelectEnabled", "isViewTableEnabled", "multiSelectBarBottomMargin", "Ljava/lang/Integer;", "isTranslateButtonDisabled", "I", "activePointerCount", "isLongPressAreaTapHandled", "isAreaTapReportedInGesture", "isHandleTouchedInGesture", "downX", "downY", "Ljava/lang/Runnable;", "restorePopupRunnable", "Ljava/lang/Runnable;", "", "lastAreaTapTime", "J", "lastAreaTapPoint", "Landroid/graphics/Point;", "doubleTapTimeout", "doubleTapSlop", "touchSlop", "restorePopupDelay", "isSelectionDrawRequested", "isImeVisible", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/actionmode/TextExtractionActionModeHelper;", "actionModeHelper", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/actionmode/TextExtractionActionModeHelper;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/helper/MagnifierHelper;", "magnifierHelper", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/helper/MagnifierHelper;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/helper/MultiSelectAreaBarHelper;", "multiSelectAreaBarHelper", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/helper/MultiSelectAreaBarHelper;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/helper/KeyEventHelper;", "keyEventHelper", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/helper/KeyEventHelper;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/textclassification/TextClassificationHelper;", "textClassificationHelper", "Lcom/samsung/android/app/sdk/deepsky/textextraction/textclassification/TextClassificationHelper;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/helper/VibrationHelper;", "vibrationHelper", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/helper/VibrationHelper;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/barcode/BarcodeHelper;", "barcodeHelper", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/barcode/BarcodeHelper;", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/textselection/TextSelectionHelper;", "textSelectionHelper", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/textselection/TextSelectionHelper;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/HandleController;", "handleController", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/HandleController;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/helper/HandleWindowHelper;", "handleWindowHelper", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/helper/HandleWindowHelper;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/util/LongPressDetector;", "longPressDetector", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/util/LongPressDetector;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/renderer/SelectionRenderer;", "selectionRenderer", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/renderer/SelectionRenderer;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/renderer/EntityRenderer;", "entityRenderer", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/renderer/EntityRenderer;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/renderer/BackgroundRenderer;", "backgroundRenderer", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/renderer/BackgroundRenderer;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/LangPackManager;", "langPackManager", "Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/LangPackManager;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslator;", "imageTranslator", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslator;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleHelperImpl;", "capsuleHelper", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleHelperImpl;", "translateLangHelper", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TranslateLanguageHelper;", "progressBarCallback", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$ProgressBarCallback;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/helper/DragAndDropHelper;", "dragAndDropHelper", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/helper/DragAndDropHelper;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/util/TextExtractionState;", "textExtractionState", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/util/TextExtractionState;", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TextExtractionDrawHelperImpl implements TextExtractionDrawHelper {
    private final AccessibilityManager accessibilityManager;
    private TextExtractionActionModeHelper actionModeHelper;
    private int activePointerCount;
    private final TextExtractionDrawHelperImpl$attachStateListener$1 attachStateListener;
    private final BackgroundRenderer backgroundRenderer;
    private final BarcodeHelper barcodeHelper;
    private CapsuleHelperImpl capsuleHelper;
    private final Context context;
    private final int doubleTapSlop;
    private final long doubleTapTimeout;
    private int downX;
    private int downY;
    private DragAndDropHelper dragAndDropHelper;
    private final EntityRenderer entityRenderer;
    private final HandleController handleController;
    private HandleWindowHelper handleWindowHelper;
    private final ImageInfo imageInfo;
    private ImageTranslator imageTranslator;
    private boolean isAreaTapReportedInGesture;
    private boolean isHandleTouchedInGesture;
    private boolean isImageScale;
    private boolean isImeVisible;
    private boolean isLongPressAreaTapHandled;
    private boolean isMultiSelectEnabled;
    private boolean isReleased;
    private boolean isSelectionDrawRequested;
    private boolean isShowPopupEnabled;
    private boolean isTranslateButtonDisabled;
    private boolean isViewTableEnabled;
    private final KeyEventHelper keyEventHelper;
    private final LangPackManager langPackManager;
    private final Point lastAreaTapPoint;
    private long lastAreaTapTime;
    private final LongPressDetector longPressDetector;
    private MagnifierHelper magnifierHelper;
    private MultiSelectAreaBarHelper multiSelectAreaBarHelper;
    private Integer multiSelectBarBottomMargin;
    private TextExtractionDrawHelper.ProgressBarCallback progressBarCallback;
    private final long restorePopupDelay;
    private final Runnable restorePopupRunnable;
    private int scaleState;
    private final SelectionRenderer selectionRenderer;
    private View teView;
    private final TextClassificationHelper textClassificationHelper;
    private TextData textData;
    private TextExtractionState textExtractionState;
    private final TextSelectionHelper textSelectionHelper;
    private final int touchSlop;
    private TranslateLanguageHelper translateLangHelper;
    private int translationState;
    private final VibrationHelper vibrationHelper;

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelperImpl$4 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelperImpl$4", m18691f = "TextExtractionDrawHelperImpl.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C21864 extends AbstractC9534h implements Function2 {
        int label;

        public C21864(Continuation<? super C21864> continuation) {
            super(2, continuation);
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TextExtractionDrawHelperImpl.this.new C21864(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            TextExtractionDrawHelperImpl.this.langPackManager.init();
            return Unit.f28134a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21864) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TextExtractionState.values().length];
            try {
                iArr[TextExtractionState.START_BY_BUTTON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TextExtractionState.START_BY_LONG_PRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TextExtractionState.IMAGE_TRANSLATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TextExtractionState.IDLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelperImpl$init$2 */
    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public /* synthetic */ class C21872 extends AbstractC6403h implements Function1 {
        public C21872(Object obj) {
            super(1, 0, HandleController.class, obj, "drawHandles", "drawHandles(Landroid/graphics/Canvas;)V");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Canvas) obj);
            return Unit.f28134a;
        }

        public final void invoke(Canvas p3) {
            AbstractC6405j.m14278f(p3, "p0");
            ((HandleController) this.receiver).drawHandles(p3);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelperImpl$init$4 */
    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public /* synthetic */ class C21884 extends AbstractC6403h implements Function0 {
        public C21884(Object obj) {
            super(0, 0, TextExtractionDrawHelperImpl.class, obj, "invalidateSelection", "invalidateSelection()V");
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m22715invoke();
            return Unit.f28134a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m22715invoke() {
            ((TextExtractionDrawHelperImpl) this.receiver).invalidateSelection();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelperImpl$attachStateListener$1] */
    public TextExtractionDrawHelperImpl(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
        this.imageInfo = new ImageInfo(null, null, 0, 0, 0.0f, 0, 0, 0.0f, null, 0.0f, 1023, null);
        this.attachStateListener = new View.OnAttachStateChangeListener() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelperImpl$attachStateListener$1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View v5) {
                AbstractC6405j.m14278f(v5, "v");
                if (this.this$0.handleWindowHelper != null) {
                    HandleWindowHelper handleWindowHelper = this.this$0.handleWindowHelper;
                    if (handleWindowHelper != null) {
                        handleWindowHelper.show();
                    } else {
                        AbstractC6405j.m14283k("handleWindowHelper");
                        throw null;
                    }
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View v5) {
                AbstractC6405j.m14278f(v5, "v");
                this.this$0.release();
            }
        };
        this.isImageScale = true;
        this.isShowPopupEnabled = true;
        this.isMultiSelectEnabled = true;
        this.isViewTableEnabled = true;
        this.restorePopupRunnable = new RunnableC0272g(20, this);
        this.lastAreaTapPoint = new Point();
        long doubleTapTimeout = ViewConfiguration.getDoubleTapTimeout();
        this.doubleTapTimeout = doubleTapTimeout;
        this.doubleTapSlop = ViewConfiguration.get(context).getScaledDoubleTapSlop();
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.restorePopupDelay = doubleTapTimeout + ((long) ViewConfiguration.getTapTimeout());
        this.keyEventHelper = new KeyEventHelper(context);
        this.textClassificationHelper = new TextClassificationHelper(context);
        VibrationHelper vibrationHelper = new VibrationHelper(context);
        this.vibrationHelper = vibrationHelper;
        TextSelectionHelper textSelectionHelper = new TextSelectionHelper(vibrationHelper);
        this.textSelectionHelper = textSelectionHelper;
        this.handleController = new HandleController(context, textSelectionHelper);
        this.selectionRenderer = new SelectionRenderer(context);
        this.entityRenderer = new EntityRenderer(context);
        this.backgroundRenderer = new BackgroundRenderer(context);
        LangPackManager langPackManager = new LangPackManager(context);
        this.langPackManager = langPackManager;
        this.textExtractionState = TextExtractionState.IDLE;
        this.barcodeHelper = new BarcodeHelper(context, new BarcodeDialogListener() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelperImpl.1
            @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.barcode.BarcodeDialogListener
            public void onDismiss() {
                TextExtractionDrawHelperImpl.this.clearAllSelection();
                TextExtractionDrawHelperImpl.this.invalidateSelection();
            }
        });
        Object systemService = context.getSystemService("accessibility");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.accessibilityManager = (AccessibilityManager) systemService;
        this.longPressDetector = new LongPressDetector(context, 0L, 0, new LongPressListener() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelperImpl.2
            @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.util.LongPressListener
            public void onLongPress(int x2, int y6) {
                TextExtractionDrawHelperImpl.this.handleLongPress(x2, y6);
            }

            @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.util.LongPressListener
            public void onLongPressCancelled() {
                ImageTranslator imageTranslator = TextExtractionDrawHelperImpl.this.imageTranslator;
                if (imageTranslator != null) {
                    imageTranslator.setIgnoreLastTouchUpEvent(true);
                }
            }
        }, 6, null);
        if (Rune.INSTANCE.getSUPPORT_CAPSULE()) {
            TextTranslator textTranslator = new TextTranslator(context, langPackManager);
            ImageTranslator imageTranslator = new ImageTranslator(context, textTranslator);
            this.imageTranslator = imageTranslator;
            this.capsuleHelper = new CapsuleHelperImpl(context);
            this.translateLangHelper = new TranslateLanguageHelperImpl(context, imageTranslator, langPackManager, textTranslator, new LanguageChangeListener() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelperImpl.3
                @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.LanguageChangeListener
                public void onLanguageChanged(boolean doTranslate) {
                    if (doTranslate) {
                        TextExtractionDrawHelper.ProgressBarCallback progressBarCallback = TextExtractionDrawHelperImpl.this.progressBarCallback;
                        if (progressBarCallback != null) {
                            progressBarCallback.startProgressBar();
                        }
                        TextExtractionDrawHelperImpl.this.doImageTranslate(LayoutState.LANGUAGE_CHANGE_LAYOUT);
                    }
                }
            });
            setTranslateCapsuleDelegate();
        }
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC0899k0.f3948a), null, null, new C21864(null), 3);
    }

    private final boolean canDrawImageTranslation() {
        ImageTranslator imageTranslator;
        return (this.textExtractionState != TextExtractionState.IMAGE_TRANSLATION || (imageTranslator = this.imageTranslator) == null || imageTranslator.getIsLongPress()) ? false : true;
    }

    private final boolean canShowPopupMenu() {
        return this.isShowPopupEnabled && this.scaleState != 1 && this.activePointerCount <= 1 && isTextSelected() && !isImageTranslationOn();
    }

    private final boolean canStartNewTextSelection(int x2, int y6, boolean isLongPress) {
        SelectableCharacter selectableCharacterFindTouchedCharacter;
        if (isTalkBackEnabled()) {
            LibLogger.m5342e("TextExtractionDrawHelperImpl", "text selection is not supported on talkback mode!");
            return false;
        }
        if (this.scaleState == 1 || this.translationState == 1) {
            LibLogger.m5342e("TextExtractionDrawHelperImpl", "text selection is not supported during scaling or translating!");
            return false;
        }
        if (this.textExtractionState == TextExtractionState.START_BY_LONG_PRESS && isTextSelected()) {
            LibLogger.m5342e("TextExtractionDrawHelperImpl", "reselection is not allowed in long press mode!");
            return false;
        }
        if (this.handleController.isHandleMoving()) {
            LibLogger.m5342e("TextExtractionDrawHelperImpl", "text selection is not allowed while handle is moving!");
            return false;
        }
        if (this.textSelectionHelper.getIsMultiSelectMode() || !isLongPress || (selectableCharacterFindTouchedCharacter = this.textSelectionHelper.findTouchedCharacter(new Point(x2, y6))) == null || !selectableCharacterFindTouchedCharacter.getIsSelected()) {
            return true;
        }
        LibLogger.m5345w("TextExtractionDrawHelperImpl", "ignore long press on touched character");
        return false;
    }

    private final void cancelRestorePopup() {
        View view = this.teView;
        if (view != null) {
            if (view != null) {
                view.removeCallbacks(this.restorePopupRunnable);
            } else {
                AbstractC6405j.m14283k("teView");
                throw null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doImageTranslate(final LayoutState languageLayoutState) {
        final ImageTranslator imageTranslator = this.imageTranslator;
        if (imageTranslator != null) {
            imageTranslator.doImageTranslate(new ImageTranslateListener() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelperImpl$doImageTranslate$1$1
                @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageTranslateListener
                public void onImageTranslateFail(ImageTranslationResult.Error error) {
                    AbstractC6405j.m14278f(error, "error");
                    LibLogger.m5344i("TextExtractionDrawHelperImpl", "doImageTranslate failed: " + error);
                    TextExtractionDrawHelper.ProgressBarCallback progressBarCallback = this.this$0.progressBarCallback;
                    if (progressBarCallback != null) {
                        progressBarCallback.finishProgressBar();
                    }
                    CapsuleHelperImpl capsuleHelperImpl = this.this$0.capsuleHelper;
                    if (capsuleHelperImpl != null) {
                        capsuleHelperImpl.turnOffTranslate();
                    }
                    this.this$0.textExtractionState = TextExtractionState.START_BY_BUTTON;
                    if (error instanceof ImageTranslationResult.Error.SafetyFilterError) {
                        TextExtractionDrawHelperImpl textExtractionDrawHelperImpl = this.this$0;
                        String string = textExtractionDrawHelperImpl.context.getString(R$string.text_translator_safety_filter_error);
                        AbstractC6405j.m14277e(string, "getString(...)");
                        textExtractionDrawHelperImpl.showErrorDialog(string);
                        return;
                    }
                    if (error instanceof ImageTranslationResult.Error.SafetyFilterNetworkError) {
                        TextExtractionDrawHelperImpl textExtractionDrawHelperImpl2 = this.this$0;
                        String string2 = textExtractionDrawHelperImpl2.context.getString(R$string.text_translator_safety_filter_network_error);
                        AbstractC6405j.m14277e(string2, "getString(...)");
                        textExtractionDrawHelperImpl2.showErrorDialog(string2);
                    }
                }

                @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageTranslateListener
                public void onImageTranslateSuccess() {
                    if (this.this$0.isTranslateButtonDisabled) {
                        LibLogger.m5344i("TextExtractionDrawHelperImpl", "ImageTranslate: success, but returning as translate button is disabled");
                        return;
                    }
                    LibLogger.m5344i("TextExtractionDrawHelperImpl", "doImageTranslate success");
                    this.this$0.clearAllSelection();
                    this.this$0.textExtractionState = TextExtractionState.IMAGE_TRANSLATION;
                    TextExtractionDrawHelper.ProgressBarCallback progressBarCallback = this.this$0.progressBarCallback;
                    if (progressBarCallback != null) {
                        progressBarCallback.finishProgressBar();
                    }
                    TranslateLanguageHelper translateLanguageHelper = this.this$0.translateLangHelper;
                    if (translateLanguageHelper != null) {
                        translateLanguageHelper.invalidateLayout(languageLayoutState);
                    }
                    this.this$0.setContentDescription(imageTranslator.getLastTranslatedText());
                    this.this$0.invalidateSelection();
                }
            });
        }
    }

    private final void drawSelectionInternal(Canvas canvas, Rect boundary, float radius) {
        if (this.textExtractionState == TextExtractionState.IDLE) {
            setSelectionDrawRequested(false);
            LibLogger.m5345w("TextExtractionDrawHelperImpl", "drawSelection called with invalid state(" + this.textExtractionState + ")");
            return;
        }
        if (canDrawImageTranslation()) {
            setSelectionDrawRequested(false);
            this.backgroundRenderer.drawTranslationBackground(canvas, this.imageInfo.getImageRect());
            drawTranslation(canvas);
            return;
        }
        setSelectionDrawRequested(true);
        this.backgroundRenderer.drawSelectionBackground(canvas);
        this.entityRenderer.drawEntities(canvas, this.textExtractionState, this.textSelectionHelper.getSelectableOcrResult().getSelectableEntities());
        this.selectionRenderer.drawSelection(canvas, this.textSelectionHelper.getSelectedCharacters(), this.barcodeHelper.getSelectedBarcodes(), boundary, radius);
        if (shouldDrawHandlesOnHost()) {
            this.handleController.drawHandles(canvas);
        }
    }

    public static /* synthetic */ void drawSelectionInternal$default(TextExtractionDrawHelperImpl textExtractionDrawHelperImpl, Canvas canvas, Rect rect, float f11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            rect = null;
        }
        if ((i11 & 4) != 0) {
            f11 = 0.0f;
        }
        textExtractionDrawHelperImpl.drawSelectionInternal(canvas, rect, f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enterMultiSelectMode() {
        this.textSelectionHelper.enterMultiSelectMode();
        this.handleController.updatePosition();
        HandleWindowHelper handleWindowHelper = this.handleWindowHelper;
        if (handleWindowHelper == null) {
            AbstractC6405j.m14283k("handleWindowHelper");
            throw null;
        }
        handleWindowHelper.refreshPosition();
        updateMultiSelectBar();
        invalidateSelection();
    }

    private final List<Rect> getVisibleCharactersRectList() {
        Rect rectPolyToRect;
        Rect rect = new Rect();
        int[] iArr = new int[2];
        View view = this.teView;
        if (view == null) {
            AbstractC6405j.m14283k("teView");
            throw null;
        }
        view.getGlobalVisibleRect(rect);
        View view2 = this.teView;
        if (view2 == null) {
            AbstractC6405j.m14283k("teView");
            throw null;
        }
        view2.getLocationInWindow(iArr);
        Point point = new Point(iArr[0], iArr[1]);
        List<SelectableCharacter> selectedCharacters = this.textSelectionHelper.getSelectedCharacters();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = selectedCharacters.iterator();
        while (it.hasNext()) {
            Point[] transformedPoly = PointUtil.INSTANCE.getTransformedPoly(((SelectableCharacter) it.next()).getPoly(), this.imageInfo.getScaleFactor(), point);
            int length = transformedPoly.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    rectPolyToRect = null;
                    break;
                }
                Point point2 = transformedPoly[i11];
                if (rect.contains(point2.x, point2.y)) {
                    rectPolyToRect = PointUtil.INSTANCE.polyToRect(transformedPoly);
                    break;
                }
                i11++;
            }
            if (rectPolyToRect != null) {
                arrayList.add(rectPolyToRect);
            }
        }
        return arrayList;
    }

    private final Rect getWindowBoundsWithoutInsets() {
        Object systemService = this.context.getSystemService("window");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowMetrics currentWindowMetrics = ((WindowManager) systemService).getCurrentWindowMetrics();
        AbstractC6405j.m14277e(currentWindowMetrics, "getCurrentWindowMetrics(...)");
        Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.systemBars());
        AbstractC6405j.m14277e(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
        Rect rect = new Rect(currentWindowMetrics.getBounds());
        TaskBarUtils taskBarUtils = TaskBarUtils.INSTANCE;
        if (taskBarUtils.isTaskBarAvailable(this.context) == TaskBarUtils.TaskBarMode.None) {
            rect.inset(insetsIgnoringVisibility);
            return rect;
        }
        rect.inset(Insets.of(insetsIgnoringVisibility.left, insetsIgnoringVisibility.top, insetsIgnoringVisibility.right, taskBarUtils.getTaskBarCurrentSize(this.context)));
        return rect;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x006f  */
    public final boolean handleLongPress(int x2, int y6) {
        int i11 = WhenMappings.$EnumSwitchMapping$0[this.textExtractionState.ordinal()];
        boolean z9 = true;
        if (i11 != 1 && i11 != 2) {
            if (i11 == 3) {
                hapticFeedback();
                ImageTranslator imageTranslator = this.imageTranslator;
                if (imageTranslator != null) {
                    imageTranslator.setLongPress(true);
                }
            }
            if (z9) {
                invalidateSelection();
            }
            return z9;
        }
        if (!this.textSelectionHelper.getIsMultiSelectMode()) {
            SelectableCharacter selectableCharacterFindTouchedCharacter = this.textSelectionHelper.findTouchedCharacter(new Point(x2, y6));
            if (selectableCharacterFindTouchedCharacter != null && selectableCharacterFindTouchedCharacter.getIsSelected()) {
                LibLogger.m5344i("TextExtractionDrawHelperImpl", "drag and drop started");
                String selectedTextForActionMode = this.textSelectionHelper.getSelectedTextForActionMode();
                clearAllSelection();
                DragAndDropHelper dragAndDropHelper = this.dragAndDropHelper;
                if (dragAndDropHelper == null) {
                    AbstractC6405j.m14283k("dragAndDropHelper");
                    throw null;
                }
                dragAndDropHelper.startDragAndDrop(selectedTextForActionMode);
            }
        } else if (!this.isLongPressAreaTapHandled && !this.handleController.isHandleMoving()) {
            this.isLongPressAreaTapHandled = startNewAreaSelectionInMultiSelectMode(x2, y6);
        }
        z9 = false;
        if (z9) {
            invalidateSelection();
        }
        return z9;
    }

    private final boolean handleTouchEventCommon(MotionEvent event) {
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            this.isHandleTouchedInGesture = this.handleController.isHandleMoving();
            dismissPopupMenu();
            MagnifierHelper magnifierHelper = this.magnifierHelper;
            if (magnifierHelper != null) {
                magnifierHelper.dismiss();
                return false;
            }
            AbstractC6405j.m14283k("magnifierHelper");
            throw null;
        }
        if (actionMasked != 1) {
            if (actionMasked != 2 || !isTextSelected() || (!this.handleController.isHandleMoving() && !this.handleController.getIsLongPress())) {
                return false;
            }
            MagnifierHelper magnifierHelper2 = this.magnifierHelper;
            if (magnifierHelper2 != null) {
                magnifierHelper2.setShowing(true);
                return true;
            }
            AbstractC6405j.m14283k("magnifierHelper");
            throw null;
        }
        boolean z9 = this.textSelectionHelper.getIsMultiSelectMode() && !this.isHandleTouchedInGesture && !this.handleController.getIsLongPress() && !this.isAreaTapReportedInGesture && Math.abs(((int) event.getX()) - this.downX) <= this.touchSlop && Math.abs(((int) event.getY()) - this.downY) <= this.touchSlop;
        updateLongPressState(false);
        MagnifierHelper magnifierHelper3 = this.magnifierHelper;
        if (magnifierHelper3 == null) {
            AbstractC6405j.m14283k("magnifierHelper");
            throw null;
        }
        magnifierHelper3.dismiss();
        if (z9) {
            View view = this.teView;
            if (view == null) {
                AbstractC6405j.m14283k("teView");
                throw null;
            }
            view.postDelayed(this.restorePopupRunnable, this.restorePopupDelay);
        } else {
            showPopupMenu();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean init$lambda$2(TextExtractionDrawHelperImpl textExtractionDrawHelperImpl) {
        return textExtractionDrawHelperImpl.isSelectionDrawRequested && textExtractionDrawHelperImpl.shouldDrawHandlesOnOverlay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RectF init$lambda$3(TextExtractionDrawHelperImpl textExtractionDrawHelperImpl) {
        return textExtractionDrawHelperImpl.imageInfo.getImageRect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer init$lambda$4(TextExtractionDrawHelperImpl textExtractionDrawHelperImpl) {
        CapsuleHelperImpl capsuleHelperImpl = textExtractionDrawHelperImpl.capsuleHelper;
        if (capsuleHelperImpl != null) {
            return capsuleHelperImpl.m5301xfcd9f8cb();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MultiSelectBarHorizontalPosition init$lambda$6(TextExtractionDrawHelperImpl textExtractionDrawHelperImpl) {
        textExtractionDrawHelperImpl.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit init$lambda$8$lambda$7(TextExtractionDrawHelperImpl textExtractionDrawHelperImpl) {
        textExtractionDrawHelperImpl.clearAllSelection();
        return Unit.f28134a;
    }

    private final void initImageInfo() {
        float imageWidth;
        View view = this.teView;
        if (view == null) {
            AbstractC6405j.m14283k("teView");
            throw null;
        }
        int width = view.getWidth();
        View view2 = this.teView;
        if (view2 == null) {
            AbstractC6405j.m14283k("teView");
            throw null;
        }
        int height = view2.getHeight();
        Rect rect = new Rect();
        View view3 = this.teView;
        if (view3 == null) {
            AbstractC6405j.m14283k("teView");
            throw null;
        }
        view3.getGlobalVisibleRect(rect);
        ImageInfo imageInfo = this.imageInfo;
        float f11 = 1.0f;
        if (this.isImageScale) {
            imageWidth = width / imageInfo.getImageWidth();
            float imageHeight = height / imageInfo.getImageHeight();
            if (imageWidth > imageHeight) {
                imageWidth = imageHeight;
            }
        } else {
            imageWidth = 1.0f;
        }
        imageInfo.setImageRatio(imageWidth);
        if (this.isImageScale) {
            float barcodeImageWidth = width / imageInfo.getBarcodeImageWidth();
            float barcodeImageHeight = height / imageInfo.getBarcodeImageHeight();
            f11 = barcodeImageWidth > barcodeImageHeight ? barcodeImageHeight : barcodeImageWidth;
        }
        imageInfo.setBarcodeImageRatio(f11);
        imageInfo.setCenterOffset(new Point((int) imageInfo.getImageRect().left, (int) imageInfo.getImageRect().top));
        HandleController handleController = this.handleController;
        View view4 = this.teView;
        if (view4 != null) {
            handleController.setImageInfo(view4);
        } else {
            AbstractC6405j.m14283k("teView");
            throw null;
        }
    }

    private final void initInternal() {
        View view = this.teView;
        if (view == null) {
            AbstractC6405j.m14283k("teView");
            throw null;
        }
        view.setWillNotDraw(false);
        View view2 = this.teView;
        if (view2 != null) {
            view2.setLayerType(2, null);
        } else {
            AbstractC6405j.m14283k("teView");
            throw null;
        }
    }

    private final void initTextSelection() {
        Bitmap bitmap;
        if (this.textExtractionState != TextExtractionState.IDLE) {
            LibLogger.m5345w("TextExtractionDrawHelperImpl", "initTextSelection called with wrong state");
            return;
        }
        initImageInfo();
        clearAllSelection();
        updateTextExtraction(this.textData);
        TextData textData = this.textData;
        if (textData == null || !Rune.INSTANCE.getSUPPORT_CAPSULE() || (bitmap = this.imageInfo.getBitmap()) == null) {
            return;
        }
        ImageTranslator imageTranslator = this.imageTranslator;
        if (imageTranslator != null) {
            imageTranslator.init(bitmap, textData.getOcrData());
        }
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC0899k0.f3948a), null, null, new TextExtractionDrawHelperImpl$initTextSelection$1$1$1(this, textData, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invalidateSelection() {
        View view = this.teView;
        if (view == null) {
            AbstractC6405j.m14283k("teView");
            throw null;
        }
        view.invalidate();
        HandleWindowHelper handleWindowHelper = this.handleWindowHelper;
        if (handleWindowHelper != null) {
            if (handleWindowHelper == null) {
                AbstractC6405j.m14283k("handleWindowHelper");
                throw null;
            }
            handleWindowHelper.setActive(shouldDrawHandlesOnOverlay());
            HandleWindowHelper handleWindowHelper2 = this.handleWindowHelper;
            if (handleWindowHelper2 != null) {
                handleWindowHelper2.invalidate();
            } else {
                AbstractC6405j.m14283k("handleWindowHelper");
                throw null;
            }
        }
    }

    private final boolean isImageTranslationOn() {
        return this.textExtractionState == TextExtractionState.IMAGE_TRANSLATION;
    }

    private final boolean isTalkBackEnabled() {
        return this.accessibilityManager.semIsScreenReaderEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void release() {
        if (this.isReleased) {
            return;
        }
        this.isReleased = true;
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "release TextExtractionDrawHelper");
        cancelRestorePopup();
        View view = this.teView;
        if (view != null) {
            if (view == null) {
                AbstractC6405j.m14283k("teView");
                throw null;
            }
            if (view.getTag(R$id.te_draw_helper_owner) == this) {
                View view2 = this.teView;
                if (view2 == null) {
                    AbstractC6405j.m14283k("teView");
                    throw null;
                }
                view2.setTag(R$id.te_draw_helper_owner, null);
            }
            View view3 = this.teView;
            if (view3 == null) {
                AbstractC6405j.m14283k("teView");
                throw null;
            }
            view3.removeOnAttachStateChangeListener(this.attachStateListener);
            HandleWindowHelper handleWindowHelper = this.handleWindowHelper;
            if (handleWindowHelper == null) {
                AbstractC6405j.m14283k("handleWindowHelper");
                throw null;
            }
            handleWindowHelper.dismiss();
        }
        TextExtractionActionModeHelper textExtractionActionModeHelper = this.actionModeHelper;
        if (textExtractionActionModeHelper != null) {
            if (textExtractionActionModeHelper == null) {
                AbstractC6405j.m14283k("actionModeHelper");
                throw null;
            }
            textExtractionActionModeHelper.stopActionMode();
        }
        CapsuleHelperImpl capsuleHelperImpl = this.capsuleHelper;
        if (capsuleHelperImpl != null) {
            capsuleHelperImpl.dismissViewTable();
        }
        CapsuleHelperImpl capsuleHelperImpl2 = this.capsuleHelper;
        if (capsuleHelperImpl2 != null) {
            capsuleHelperImpl2.turnOffTranslate();
        }
        CapsuleHelperImpl capsuleHelperImpl3 = this.capsuleHelper;
        if (capsuleHelperImpl3 != null) {
            capsuleHelperImpl3.clearCapsuleLayout();
        }
        this.longPressDetector.cancelJob();
        MagnifierHelper magnifierHelper = this.magnifierHelper;
        if (magnifierHelper != null) {
            if (magnifierHelper == null) {
                AbstractC6405j.m14283k("magnifierHelper");
                throw null;
            }
            magnifierHelper.dismiss();
        }
        MultiSelectAreaBarHelper multiSelectAreaBarHelper = this.multiSelectAreaBarHelper;
        if (multiSelectAreaBarHelper != null) {
            if (multiSelectAreaBarHelper == null) {
                AbstractC6405j.m14283k("multiSelectAreaBarHelper");
                throw null;
            }
            multiSelectAreaBarHelper.hide();
        }
        ImageTranslator imageTranslator = this.imageTranslator;
        if (imageTranslator != null) {
            imageTranslator.release();
        }
        this.textData = null;
        setSelectionDrawRequested(false);
        this.textExtractionState = TextExtractionState.IDLE;
    }

    private final void selectCharactersByRect(Rect rect, boolean acceptOverlap) {
        clearAllSelection();
        this.textSelectionHelper.selectCharactersByRect(rect, acceptOverlap);
        this.handleController.updatePosition();
        HandleWindowHelper handleWindowHelper = this.handleWindowHelper;
        if (handleWindowHelper == null) {
            AbstractC6405j.m14283k("handleWindowHelper");
            throw null;
        }
        handleWindowHelper.refreshPosition();
        this.textSelectionHelper.updateSelectedTextData();
        showPopupMenu();
        invalidateSelection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setContentDescription(String contentDescription) {
        View view = this.teView;
        if (view != null) {
            view.setContentDescription(contentDescription);
        } else {
            AbstractC6405j.m14283k("teView");
            throw null;
        }
    }

    private final void setSelectionDrawRequested(boolean requested) {
        if (this.isSelectionDrawRequested == requested) {
            return;
        }
        this.isSelectionDrawRequested = requested;
        HandleWindowHelper handleWindowHelper = this.handleWindowHelper;
        if (handleWindowHelper != null) {
            if (handleWindowHelper != null) {
                handleWindowHelper.invalidate();
            } else {
                AbstractC6405j.m14283k("handleWindowHelper");
                throw null;
            }
        }
    }

    private final void setTranslateCapsuleDelegate() {
        CapsuleHelperImpl capsuleHelperImpl = this.capsuleHelper;
        if (capsuleHelperImpl != null) {
            capsuleHelperImpl.setTranslateCapsuleDelegate(new CapsuleHelperImpl.TranslateCapsuleDelegate() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelperImpl.setTranslateCapsuleDelegate.1
                @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleHelperImpl.TranslateCapsuleDelegate
                public void onOnboardingWaiting(boolean isWaiting) {
                    if (isWaiting) {
                        TextExtractionDrawHelper.ProgressBarCallback progressBarCallback = TextExtractionDrawHelperImpl.this.progressBarCallback;
                        if (progressBarCallback != null) {
                            progressBarCallback.startProgressBar();
                            return;
                        }
                        return;
                    }
                    TextExtractionDrawHelper.ProgressBarCallback progressBarCallback2 = TextExtractionDrawHelperImpl.this.progressBarCallback;
                    if (progressBarCallback2 != null) {
                        progressBarCallback2.finishProgressBar();
                    }
                }

                @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleHelperImpl.TranslateCapsuleDelegate
                public void onTranslateOff() {
                    TextExtractionDrawHelperImpl.this.isTranslateButtonDisabled = true;
                    TextExtractionDrawHelper.ProgressBarCallback progressBarCallback = TextExtractionDrawHelperImpl.this.progressBarCallback;
                    if (progressBarCallback != null) {
                        progressBarCallback.finishProgressBar();
                    }
                    TranslateLanguageHelper translateLanguageHelper = TextExtractionDrawHelperImpl.this.translateLangHelper;
                    if (translateLanguageHelper != null) {
                        translateLanguageHelper.invalidateLayout(LayoutState.HIDDEN);
                    }
                    TextExtractionDrawHelperImpl.this.textExtractionState = TextExtractionState.START_BY_BUTTON;
                    TextExtractionDrawHelperImpl.this.invalidateSelection();
                    TextExtractionDrawHelperImpl textExtractionDrawHelperImpl = TextExtractionDrawHelperImpl.this;
                    textExtractionDrawHelperImpl.setContentDescription(textExtractionDrawHelperImpl.textSelectionHelper.getContentDescription());
                }

                @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleHelperImpl.TranslateCapsuleDelegate
                public void onTranslateOn() {
                    TextExtractionDrawHelperImpl.this.isTranslateButtonDisabled = false;
                    TextExtractionDrawHelperImpl.this.clearAllSelection();
                    TextExtractionDrawHelper.ProgressBarCallback progressBarCallback = TextExtractionDrawHelperImpl.this.progressBarCallback;
                    if (progressBarCallback != null) {
                        progressBarCallback.startProgressBar();
                    }
                }
            });
        }
    }

    private final boolean shouldDrawHandlesOnHost() {
        return (this.isImeVisible || this.handleController.isHandleMoving()) ? false : true;
    }

    private final boolean shouldDrawHandlesOnOverlay() {
        return !this.isImeVisible && this.handleController.isHandleMoving();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showErrorDialog(String message) {
        boolean zM14274b = AbstractC6405j.m14274b(message, this.context.getString(R$string.text_translator_safety_filter_error));
        final View viewInflate = LayoutInflater.from(this.context).inflate(R$layout.safety_filter_message_dialog, (ViewGroup) new FrameLayout(this.context), false);
        int i11 = viewInflate.getLayoutParams().width;
        int i12 = viewInflate.getLayoutParams().height;
        ((TextView) viewInflate.findViewById(R$id.description)).setText(message);
        if (!zM14274b) {
            viewInflate.findViewById(R$id.close_button).setVisibility(8);
            viewInflate.findViewById(R$id.ok_button).setVisibility(8);
            i12 = -2;
        }
        final Dialog dialog = new Dialog(this.context);
        dialog.requestWindowFeature(1);
        dialog.setContentView(viewInflate);
        dialog.setCanceledOnTouchOutside(true);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
            window.clearFlags(2);
            window.setDimAmount(0.0f);
            window.setGravity(8388659);
            window.setLayout(i11, i12);
        }
        RunnableC0272g runnableC0272g = new RunnableC0272g(21, dialog);
        dialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC3994c(0, viewInflate, runnableC0272g));
        if (zM14274b) {
            final int i13 = 1;
            viewInflate.findViewById(R$id.close_button).setOnClickListener(new View.OnClickListener() { // from class: dg.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i14 = i13;
                    Dialog dialog2 = dialog;
                    switch (i14) {
                        case 0:
                            dialog2.dismiss();
                            break;
                        default:
                            dialog2.dismiss();
                            break;
                    }
                }
            });
            final int i14 = 0;
            viewInflate.findViewById(R$id.ok_button).setOnClickListener(new View.OnClickListener() { // from class: dg.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i15 = i14;
                    Dialog dialog2 = dialog;
                    switch (i15) {
                        case 0:
                            dialog2.dismiss();
                            break;
                        default:
                            dialog2.dismiss();
                            break;
                    }
                }
            });
        }
        dialog.show();
        viewInflate.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelperImpl.showErrorDialog.4
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() throws Throwable {
                viewInflate.getViewTreeObserver().removeOnPreDrawListener(this);
                this.updateSimpleMessageDialogPosition(dialog);
                return false;
            }
        });
        viewInflate.postDelayed(runnableC0272g, 3500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showErrorDialog$lambda$25(Dialog dialog) {
        if (dialog.isShowing()) {
            dialog.dismiss();
        }
    }

    private final boolean startNewAreaSelectionInMultiSelectMode(int x2, int y6) {
        this.isAreaTapReportedInGesture = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis - this.lastAreaTapTime <= this.doubleTapTimeout && Math.abs(x2 - this.lastAreaTapPoint.x) <= this.doubleTapSlop && Math.abs(y6 - this.lastAreaTapPoint.y) <= this.doubleTapSlop) {
            return true;
        }
        if (!this.textSelectionHelper.handleAreaTap(x2, y6)) {
            return false;
        }
        this.lastAreaTapTime = jUptimeMillis;
        this.lastAreaTapPoint.set(x2, y6);
        if (this.textSelectionHelper.isTextSelected()) {
            this.handleController.updatePosition();
            HandleWindowHelper handleWindowHelper = this.handleWindowHelper;
            if (handleWindowHelper == null) {
                AbstractC6405j.m14283k("handleWindowHelper");
                throw null;
            }
            handleWindowHelper.refreshPosition();
            showPopupMenu();
        } else {
            this.handleController.setEmpty();
            dismissPopupMenu();
        }
        updateMultiSelectBar();
        invalidateSelection();
        return true;
    }

    private final boolean startNewTextSelection(int x2, int y6, boolean isLongPress) {
        if (!canStartNewTextSelection(x2, y6, isLongPress)) {
            return false;
        }
        if (this.textSelectionHelper.getIsMultiSelectMode()) {
            if (this.isLongPressAreaTapHandled) {
                return false;
            }
            if (isLongPress) {
                this.isLongPressAreaTapHandled = true;
            }
            return startNewAreaSelectionInMultiSelectMode(x2, y6);
        }
        boolean zStartNewTextSelection = this.textSelectionHelper.startNewTextSelection(x2, y6);
        if (!zStartNewTextSelection) {
            LibLogger.m5344i("TextExtractionDrawHelperImpl", AbstractC6317a.m14167k("no selectable text at (", ArcCommonLog.TAG_COMMA, ")", x2, y6));
            clearAllSelection();
            updateLongPressState(false);
            return zStartNewTextSelection;
        }
        if (isLongPress) {
            hapticFeedback();
            MagnifierHelper magnifierHelper = this.magnifierHelper;
            if (magnifierHelper == null) {
                AbstractC6405j.m14283k("magnifierHelper");
                throw null;
            }
            magnifierHelper.setShowing(true);
            updateLongPressState(true);
            this.longPressDetector.cancelJob();
        } else {
            showPopupMenu();
        }
        this.handleController.updatePosition();
        HandleWindowHelper handleWindowHelper = this.handleWindowHelper;
        if (handleWindowHelper == null) {
            AbstractC6405j.m14283k("handleWindowHelper");
            throw null;
        }
        handleWindowHelper.refreshPosition();
        invalidateSelection();
        return zStartNewTextSelection;
    }

    private final void updateLongPressState(boolean isLongPress) {
        this.vibrationHelper.setLongPress(isLongPress);
        this.handleController.setLongPress(isLongPress);
        ImageTranslator imageTranslator = this.imageTranslator;
        if (imageTranslator != null) {
            imageTranslator.setLongPress(isLongPress);
        }
    }

    private final void updateMultiSelectBar() {
        if (this.textSelectionHelper.getIsMultiSelectMode()) {
            MultiSelectAreaBarHelper multiSelectAreaBarHelper = this.multiSelectAreaBarHelper;
            if (multiSelectAreaBarHelper != null) {
                multiSelectAreaBarHelper.show(this.textSelectionHelper.getSelectedRegionCount());
                return;
            } else {
                AbstractC6405j.m14283k("multiSelectAreaBarHelper");
                throw null;
            }
        }
        MultiSelectAreaBarHelper multiSelectAreaBarHelper2 = this.multiSelectAreaBarHelper;
        if (multiSelectAreaBarHelper2 != null) {
            multiSelectAreaBarHelper2.hide();
        } else {
            AbstractC6405j.m14283k("multiSelectAreaBarHelper");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:39:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:57:0x0130  */
    /* JADX WARN: Code duplicated, block: B:60:0x014e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0152  */
    public final void updateSimpleMessageDialogPosition(Dialog dialog) throws Throwable {
        char c11;
        Throwable th2;
        float f11;
        float f12;
        float f13;
        View view;
        float height;
        View view2;
        float scaleY;
        float fMin;
        CapsuleHelperImpl capsuleHelperImpl;
        int height2;
        int height3;
        Integer numM5301xfcd9f8cb;
        View view3;
        Window window = dialog.getWindow();
        if (window == null) {
            return;
        }
        View decorView = window.getDecorView();
        AbstractC6405j.m14277e(decorView, "getDecorView(...)");
        int[] iArr = new int[2];
        View view4 = this.teView;
        if (view4 == null) {
            AbstractC6405j.m14283k("teView");
            throw null;
        }
        view4.getLocationOnScreen(iArr);
        RectF imageRect = this.imageInfo.getImageRect();
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R$dimen.dialog_simple_message_margin_bottom);
        int dimensionPixelSize2 = this.context.getResources().getDimensionPixelSize(R$dimen.dialog_simple_message_margin_bottom_capsule);
        Rect windowBoundsWithoutInsets = getWindowBoundsWithoutInsets();
        int[] iArr2 = new int[2];
        View view5 = this.teView;
        if (view5 == null) {
            AbstractC6405j.m14283k("teView");
            throw null;
        }
        Object parent = view5.getParent();
        View view6 = parent instanceof View ? (View) parent : null;
        if (view6 != null) {
            view6.getLocationOnScreen(iArr2);
        }
        int i11 = iArr2[0];
        View view7 = this.teView;
        if (view7 == null) {
            AbstractC6405j.m14283k("teView");
            throw null;
        }
        int iMax = Math.max(view7.getLeft() + i11, windowBoundsWithoutInsets.left);
        int i12 = iArr2[0];
        View view8 = this.teView;
        if (view8 == null) {
            AbstractC6405j.m14283k("teView");
            throw null;
        }
        int left = view8.getLeft() + i12;
        View view9 = this.teView;
        if (view9 == null) {
            AbstractC6405j.m14283k("teView");
            throw null;
        }
        int iMin = Math.min(view9.getWidth() + left, windowBoundsWithoutInsets.right);
        if (!imageRect.isEmpty()) {
            float f14 = iArr[0];
            th2 = null;
            float f15 = imageRect.left;
            c11 = 0;
            View view10 = this.teView;
            if (view10 == null) {
                AbstractC6405j.m14283k("teView");
                throw null;
            }
            float scaleX = (view10.getScaleX() * f15) + f14;
            float f16 = iArr[0];
            float f17 = imageRect.right;
            f11 = 2.0f;
            View view11 = this.teView;
            if (view11 == null) {
                AbstractC6405j.m14283k("teView");
                throw null;
            }
            float scaleX2 = (view11.getScaleX() * f17) + f16;
            float fMax = Math.max(iMax, scaleX);
            float fMin2 = Math.min(iMin, scaleX2);
            if (fMax < fMin2) {
                f12 = fMax + fMin2;
            }
            float f18 = f12 / f11;
            if (imageRect.isEmpty()) {
                f13 = iArr[1];
                view = this.teView;
                if (view != null) {
                    AbstractC6405j.m14283k("teView");
                    throw th2;
                }
                height = view.getHeight();
                view2 = this.teView;
                if (view2 != null) {
                    AbstractC6405j.m14283k("teView");
                    throw th2;
                }
                scaleY = view2.getScaleY();
            } else {
                f13 = iArr[1];
                height = imageRect.bottom;
                view3 = this.teView;
                if (view3 != null) {
                    AbstractC6405j.m14283k("teView");
                    throw th2;
                }
                scaleY = view3.getScaleY();
            }
            fMin = ((scaleY * height) + f13) - dimensionPixelSize;
            capsuleHelperImpl = this.capsuleHelper;
            if (capsuleHelperImpl != null && (numM5301xfcd9f8cb = capsuleHelperImpl.m5301xfcd9f8cb()) != null) {
                fMin = Math.min(fMin, numM5301xfcd9f8cb.intValue() - dimensionPixelSize2);
            }
            height2 = (int) (fMin - decorView.getHeight());
            height3 = (windowBoundsWithoutInsets.bottom - decorView.getHeight()) - dimensionPixelSize;
            int width = (int) (f18 - (decorView.getWidth() / 2));
            if (height2 > height3) {
                height2 = height3;
            }
            int[] iArr3 = new int[2];
            decorView.getLocationOnScreen(iArr3);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.x = (width - iArr3[c11]) + attributes.x;
            attributes.y = (height2 - iArr3[1]) + attributes.y;
            window.setAttributes(attributes);
        }
        c11 = 0;
        th2 = null;
        f11 = 2.0f;
        f12 = iMax + iMin;
        float f19 = f12 / f11;
        if (imageRect.isEmpty()) {
            f13 = iArr[1];
            height = imageRect.bottom;
            view3 = this.teView;
            if (view3 != null) {
                AbstractC6405j.m14283k("teView");
                throw th2;
            }
            scaleY = view3.getScaleY();
        } else {
            f13 = iArr[1];
            view = this.teView;
            if (view != null) {
                AbstractC6405j.m14283k("teView");
                throw th2;
            }
            height = view.getHeight();
            view2 = this.teView;
            if (view2 != null) {
                AbstractC6405j.m14283k("teView");
                throw th2;
            }
            scaleY = view2.getScaleY();
        }
        fMin = ((scaleY * height) + f13) - dimensionPixelSize;
        capsuleHelperImpl = this.capsuleHelper;
        if (capsuleHelperImpl != null) {
            fMin = Math.min(fMin, numM5301xfcd9f8cb.intValue() - dimensionPixelSize2);
        }
        height2 = (int) (fMin - decorView.getHeight());
        height3 = (windowBoundsWithoutInsets.bottom - decorView.getHeight()) - dimensionPixelSize;
        int width2 = (int) (f19 - (decorView.getWidth() / 2));
        if (height2 > height3) {
            height2 = height3;
        }
        int[] iArr4 = new int[2];
        decorView.getLocationOnScreen(iArr4);
        WindowManager.LayoutParams attributes2 = window.getAttributes();
        attributes2.x = (width2 - iArr4[c11]) + attributes2.x;
        attributes2.y = (height2 - iArr4[1]) + attributes2.y;
        window.setAttributes(attributes2);
    }

    private final void updateTextExtraction(TextData textData) {
        updateTextExtractionData(textData);
        updateTextExtractionDrawInfo();
        invalidateSelection();
    }

    private final void updateTextExtractionData(TextData textData) {
        ImageInfo imageInfo = this.imageInfo;
        if (textData != null) {
            this.textSelectionHelper.updateSelectableData(textData, imageInfo.getImageRatio(), imageInfo.getCenterOffset());
        }
        this.barcodeHelper.updateSelectableBarcodes(imageInfo.getBarcodeImageRatio(), imageInfo.getCenterOffset());
    }

    private final void updateTextExtractionDrawInfo() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.textSelectionHelper.makeHighlightPolyPerBlock());
        arrayList.addAll(this.barcodeHelper.makeHighlightPolyPerBarcode());
        setContentDescription(this.textSelectionHelper.getContentDescription());
        this.backgroundRenderer.updateHighlightPath(arrayList, this.imageInfo.getImageRect());
    }

    private final void updateTextExtractionWithNewRect() {
        List<SelectableCharacter> selectableCharacters;
        SelectableCharacter selectableCharacter;
        if (this.textData == null) {
            LibLogger.m5342e("TextExtractionDrawHelperImpl", "updateTextExtractionWithNewRect skipped by null TextData");
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.textSelectionHelper.getSelectableOcrResult().getSelectableCharacters().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            int i12 = i11 + 1;
            if (((SelectableCharacter) it.next()).getIsSelected()) {
                arrayList.add(Integer.valueOf(i11));
            }
            i11 = i12;
        }
        SelectableCharacter lastSelectedChar = this.textSelectionHelper.getLastSelectedChar();
        Integer numValueOf = lastSelectedChar != null ? Integer.valueOf(lastSelectedChar.getIndex()) : null;
        SelectableWord selectedWord = this.textSelectionHelper.getSelectedWord();
        Integer numValueOf2 = (selectedWord == null || (selectableCharacters = selectedWord.getSelectableCharacters()) == null || (selectableCharacter = (SelectableCharacter) AbstractC7332o.m15722J(selectableCharacters)) == null) ? null : Integer.valueOf(selectableCharacter.getIndex());
        updateTextExtraction(this.textData);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Number) it2.next()).intValue();
            if (iIntValue >= 0 && iIntValue < this.textSelectionHelper.getSelectableOcrResult().getSelectableCharacters().size()) {
                this.textSelectionHelper.getSelectableOcrResult().getSelectableCharacters().get(iIntValue).setSelected(true);
            }
        }
        if (numValueOf != null && AbstractC7333p.m15777g(this.textSelectionHelper.getSelectableOcrResult().getSelectableCharacters()).m13017f(numValueOf.intValue())) {
            TextSelectionHelper textSelectionHelper = this.textSelectionHelper;
            textSelectionHelper.setLastSelectedChar(textSelectionHelper.getSelectableOcrResult().getSelectableCharacters().get(numValueOf.intValue()));
        }
        if (numValueOf2 == null || !AbstractC7333p.m15777g(this.textSelectionHelper.getSelectableOcrResult().getSelectableCharacters()).m13017f(numValueOf2.intValue())) {
            this.textSelectionHelper.setSelectedWord(null);
        } else {
            TextSelectionHelper textSelectionHelper2 = this.textSelectionHelper;
            textSelectionHelper2.setSelectedWord(textSelectionHelper2.getSelectableOcrResult().getWordContainingCharacter(this.textSelectionHelper.getSelectableOcrResult().getSelectableCharacters().get(numValueOf2.intValue())));
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    @InterfaceC6854c
    public void addActionCapsule(Uri imageUri, C13113q data) {
        AbstractC6405j.m14278f(imageUri, "imageUri");
        AbstractC6405j.m14278f(data, "data");
        CapsuleHelperImpl capsuleHelperImpl = this.capsuleHelper;
        if (capsuleHelperImpl != null) {
            capsuleHelperImpl.addActionCapsule(imageUri, data);
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void clearAllSelection() {
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "clearAllSelection called");
        this.barcodeHelper.clearAllSelection();
        this.textSelectionHelper.clearAllSelection();
        this.textSelectionHelper.updateSelectedTextData();
        this.handleController.setEmpty();
        setSelectionDrawRequested(false);
        dismissPopupMenu();
        updateMultiSelectBar();
        invalidateSelection();
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void dismissPopupMenu() {
        cancelRestorePopup();
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "dismissPopupMenu called");
        if (this.isShowPopupEnabled) {
            TextExtractionActionModeHelper textExtractionActionModeHelper = this.actionModeHelper;
            if (textExtractionActionModeHelper != null) {
                textExtractionActionModeHelper.stopActionMode();
            } else {
                AbstractC6405j.m14283k("actionModeHelper");
                throw null;
            }
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void drawSelection(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        drawSelectionInternal$default(this, canvas, null, 0.0f, 6, null);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void drawTranslation(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        ImageTranslator imageTranslator = this.imageTranslator;
        if (imageTranslator != null) {
            imageTranslator.drawTranslation(canvas, this.imageInfo.getImageRect());
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void finishTextSelection() {
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "finishTextSelection called");
        this.handleController.resetMovingState("finishTextSelection");
        clearAllSelection();
        CapsuleHelperImpl capsuleHelperImpl = this.capsuleHelper;
        if (capsuleHelperImpl != null) {
            capsuleHelperImpl.turnOffTranslate();
        }
        CapsuleHelperImpl capsuleHelperImpl2 = this.capsuleHelper;
        if (capsuleHelperImpl2 != null) {
            capsuleHelperImpl2.clearCapsuleLayout();
        }
        this.longPressDetector.cancelJob();
        MagnifierHelper magnifierHelper = this.magnifierHelper;
        if (magnifierHelper == null) {
            AbstractC6405j.m14283k("magnifierHelper");
            throw null;
        }
        magnifierHelper.dismiss();
        this.textExtractionState = TextExtractionState.IDLE;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    @InterfaceC6854c
    public void finishTranslate() {
        CapsuleHelperImpl capsuleHelperImpl = this.capsuleHelper;
        if (capsuleHelperImpl != null) {
            capsuleHelperImpl.turnOffTranslate();
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public CapsuleHelper getCapsuleHelper() {
        return this.capsuleHelper;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public String getSelectedText() {
        return this.textSelectionHelper.getSelectedText();
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public Pair getSelectionHandlePositions() {
        if (isTextSelected()) {
            return new Pair(this.handleController.getStartHandlePosition(), this.handleController.getEndHandlePosition());
        }
        return null;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    /* JADX INFO: renamed from: getTranslateLanguageHelper, reason: from getter */
    public TranslateLanguageHelper getTranslateLangHelper() {
        return this.translateLangHelper;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0073  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e5  */
    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public boolean handleTouchEvent(MotionEvent event) {
        int pointerCount;
        boolean z9;
        boolean zHandleTouchEvent;
        boolean zHandleTouchEvent2;
        ImageTranslator imageTranslator;
        AbstractC6405j.m14278f(event, "event");
        int actionMasked = event.getActionMasked();
        boolean z11 = true;
        if (actionMasked == 0) {
            pointerCount = 1;
        } else if (actionMasked == 1 || actionMasked == 3) {
            pointerCount = 0;
        } else if (actionMasked != 5) {
            pointerCount = actionMasked != 6 ? this.activePointerCount : event.getPointerCount() - 1;
        } else {
            pointerCount = event.getPointerCount();
        }
        this.activePointerCount = pointerCount;
        if (event.getActionMasked() == 0) {
            this.isLongPressAreaTapHandled = false;
            this.isAreaTapReportedInGesture = false;
            this.downX = (int) event.getX();
            this.downY = (int) event.getY();
        }
        if (this.textExtractionState == TextExtractionState.IDLE) {
            if (event.getActionMasked() == 1 || event.getActionMasked() == 3) {
                this.handleController.resetMovingState("touchEventOnIdle");
            }
            return false;
        }
        this.longPressDetector.handleTouchEvent(event);
        int i11 = WhenMappings.$EnumSwitchMapping$0[this.textExtractionState.ordinal()];
        if (i11 == 1 || i11 == 2) {
            boolean z12 = (!this.isImeVisible || this.handleController.isHandleMoving() || this.handleController.getIsLongPress()) && this.handleController.handleTouchEvent(event);
            if (z12 && this.textSelectionHelper.getIsMultiSelectMode()) {
                updateMultiSelectBar();
            }
            SelectableLine lastSelectedLine = this.textSelectionHelper.getLastSelectedLine();
            if (isTextSelected()) {
                if (lastSelectedLine != null) {
                    MagnifierHelper magnifierHelper = this.magnifierHelper;
                    if (magnifierHelper == null) {
                        AbstractC6405j.m14283k("magnifierHelper");
                        throw null;
                    }
                    zHandleTouchEvent2 = magnifierHelper.handleTouchEvent(event, lastSelectedLine.getPoly(), this.imageInfo.getScaleFactor());
                } else {
                    zHandleTouchEvent2 = false;
                }
                if (zHandleTouchEvent2) {
                    z9 = true;
                } else {
                    z9 = false;
                }
            } else {
                z9 = false;
            }
            if (z12 || z9) {
                zHandleTouchEvent = true;
            } else {
                zHandleTouchEvent = false;
            }
        } else if (i11 == 3 && (imageTranslator = this.imageTranslator) != null) {
            zHandleTouchEvent = imageTranslator.handleTouchEvent(event, this.imageInfo.getImageRatio(), this.imageInfo.getCenterOffset());
        } else {
            zHandleTouchEvent = false;
        }
        boolean zHandleTouchEventCommon = handleTouchEventCommon(event);
        if (!zHandleTouchEvent && !zHandleTouchEventCommon) {
            z11 = false;
        }
        if (z11) {
            invalidateSelection();
        }
        return z11;
    }

    public void hapticFeedback() {
        this.vibrationHelper.hapticFeedback();
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void init(View view) {
        AbstractC6405j.m14278f(view, "view");
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "initialize TextExtractionDrawHelper");
        cancelRestorePopup();
        View view2 = this.teView;
        if (view2 != null) {
            if (view2.getTag(R$id.te_draw_helper_owner) == this) {
                View view3 = this.teView;
                if (view3 == null) {
                    AbstractC6405j.m14283k("teView");
                    throw null;
                }
                view3.setTag(R$id.te_draw_helper_owner, null);
            }
            View view4 = this.teView;
            if (view4 == null) {
                AbstractC6405j.m14283k("teView");
                throw null;
            }
            view4.removeOnAttachStateChangeListener(this.attachStateListener);
            HandleWindowHelper handleWindowHelper = this.handleWindowHelper;
            if (handleWindowHelper == null) {
                AbstractC6405j.m14283k("handleWindowHelper");
                throw null;
            }
            handleWindowHelper.dismiss();
        }
        Object tag = view.getTag(R$id.te_draw_helper_owner);
        TextExtractionDrawHelperImpl textExtractionDrawHelperImpl = tag instanceof TextExtractionDrawHelperImpl ? (TextExtractionDrawHelperImpl) tag : null;
        if (textExtractionDrawHelperImpl != null && textExtractionDrawHelperImpl != this) {
            textExtractionDrawHelperImpl.release();
        }
        this.isReleased = false;
        view.setFocusableInTouchMode(true);
        view.setFocusable(true);
        view.setImportantForAccessibility(1);
        view.addOnAttachStateChangeListener(this.attachStateListener);
        this.teView = view;
        view.setTag(R$id.te_draw_helper_owner, this);
        Context context = this.context;
        View view5 = this.teView;
        if (view5 == null) {
            AbstractC6405j.m14283k("teView");
            throw null;
        }
        final int i11 = 0;
        this.handleWindowHelper = new HandleWindowHelper(context, view5, new C21872(this.handleController), new Function0(this) { // from class: dg.b

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ TextExtractionDrawHelperImpl f20758b;

            {
                this.f20758b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i12 = i11;
                TextExtractionDrawHelperImpl textExtractionDrawHelperImpl2 = this.f20758b;
                switch (i12) {
                    case 0:
                        return Boolean.valueOf(TextExtractionDrawHelperImpl.init$lambda$2(textExtractionDrawHelperImpl2));
                    case 1:
                        return TextExtractionDrawHelperImpl.init$lambda$3(textExtractionDrawHelperImpl2);
                    case 2:
                        return TextExtractionDrawHelperImpl.init$lambda$4(textExtractionDrawHelperImpl2);
                    case 3:
                        return textExtractionDrawHelperImpl2.multiSelectBarBottomMargin;
                    case 4:
                        TextExtractionDrawHelperImpl.init$lambda$6(textExtractionDrawHelperImpl2);
                        return null;
                    default:
                        return TextExtractionDrawHelperImpl.init$lambda$8$lambda$7(textExtractionDrawHelperImpl2);
                }
            }
        });
        this.handleController.setOnDrawInvalidatedListener(new C21884(this));
        View view6 = this.teView;
        if (view6 == null) {
            AbstractC6405j.m14283k("teView");
            throw null;
        }
        if (view6.isAttachedToWindow()) {
            HandleWindowHelper handleWindowHelper2 = this.handleWindowHelper;
            if (handleWindowHelper2 == null) {
                AbstractC6405j.m14283k("handleWindowHelper");
                throw null;
            }
            handleWindowHelper2.show();
        }
        Context context2 = this.context;
        View view7 = this.teView;
        if (view7 == null) {
            AbstractC6405j.m14283k("teView");
            throw null;
        }
        this.actionModeHelper = new TextExtractionActionModeHelper(context2, view7, this.textClassificationHelper, new ActionModeListener() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelperImpl.init.5
            @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.actionmode.ActionModeListener
            public void onAssistMenuClicked() {
                TextExtractionDrawHelperImpl.this.clearAllSelection();
            }

            @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.actionmode.ActionModeListener
            public void onCopyClicked() {
                TextExtractionDrawHelperImpl.this.clearAllSelection();
            }

            @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.actionmode.ActionModeListener
            public void onMultiSelectClicked() {
                TextExtractionDrawHelperImpl.this.enterMultiSelectMode();
            }

            @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.actionmode.ActionModeListener
            public void onSelectAllClicked() {
                TextExtractionDrawHelperImpl.this.selectAll();
            }

            @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.actionmode.ActionModeListener
            public void onShareClicked() {
                TextExtractionDrawHelperImpl.this.clearAllSelection();
            }

            @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.actionmode.ActionModeListener
            public void onTranslateClicked() {
                TextExtractionDrawHelperImpl.this.clearAllSelection();
            }
        });
        Context context3 = this.context;
        View view8 = this.teView;
        if (view8 == null) {
            AbstractC6405j.m14283k("teView");
            throw null;
        }
        this.magnifierHelper = new MagnifierHelper(context3, view8);
        Context context4 = this.context;
        View view9 = this.teView;
        if (view9 == null) {
            AbstractC6405j.m14283k("teView");
            throw null;
        }
        final int i12 = 1;
        Function0 function0 = new Function0(this) { // from class: dg.b

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ TextExtractionDrawHelperImpl f20758b;

            {
                this.f20758b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i13 = i12;
                TextExtractionDrawHelperImpl textExtractionDrawHelperImpl2 = this.f20758b;
                switch (i13) {
                    case 0:
                        return Boolean.valueOf(TextExtractionDrawHelperImpl.init$lambda$2(textExtractionDrawHelperImpl2));
                    case 1:
                        return TextExtractionDrawHelperImpl.init$lambda$3(textExtractionDrawHelperImpl2);
                    case 2:
                        return TextExtractionDrawHelperImpl.init$lambda$4(textExtractionDrawHelperImpl2);
                    case 3:
                        return textExtractionDrawHelperImpl2.multiSelectBarBottomMargin;
                    case 4:
                        TextExtractionDrawHelperImpl.init$lambda$6(textExtractionDrawHelperImpl2);
                        return null;
                    default:
                        return TextExtractionDrawHelperImpl.init$lambda$8$lambda$7(textExtractionDrawHelperImpl2);
                }
            }
        };
        final int i13 = 2;
        Function0 function1 = new Function0(this) { // from class: dg.b

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ TextExtractionDrawHelperImpl f20758b;

            {
                this.f20758b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i14 = i13;
                TextExtractionDrawHelperImpl textExtractionDrawHelperImpl2 = this.f20758b;
                switch (i14) {
                    case 0:
                        return Boolean.valueOf(TextExtractionDrawHelperImpl.init$lambda$2(textExtractionDrawHelperImpl2));
                    case 1:
                        return TextExtractionDrawHelperImpl.init$lambda$3(textExtractionDrawHelperImpl2);
                    case 2:
                        return TextExtractionDrawHelperImpl.init$lambda$4(textExtractionDrawHelperImpl2);
                    case 3:
                        return textExtractionDrawHelperImpl2.multiSelectBarBottomMargin;
                    case 4:
                        TextExtractionDrawHelperImpl.init$lambda$6(textExtractionDrawHelperImpl2);
                        return null;
                    default:
                        return TextExtractionDrawHelperImpl.init$lambda$8$lambda$7(textExtractionDrawHelperImpl2);
                }
            }
        };
        final int i14 = 3;
        Function0 function2 = new Function0(this) { // from class: dg.b

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ TextExtractionDrawHelperImpl f20758b;

            {
                this.f20758b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i15 = i14;
                TextExtractionDrawHelperImpl textExtractionDrawHelperImpl2 = this.f20758b;
                switch (i15) {
                    case 0:
                        return Boolean.valueOf(TextExtractionDrawHelperImpl.init$lambda$2(textExtractionDrawHelperImpl2));
                    case 1:
                        return TextExtractionDrawHelperImpl.init$lambda$3(textExtractionDrawHelperImpl2);
                    case 2:
                        return TextExtractionDrawHelperImpl.init$lambda$4(textExtractionDrawHelperImpl2);
                    case 3:
                        return textExtractionDrawHelperImpl2.multiSelectBarBottomMargin;
                    case 4:
                        TextExtractionDrawHelperImpl.init$lambda$6(textExtractionDrawHelperImpl2);
                        return null;
                    default:
                        return TextExtractionDrawHelperImpl.init$lambda$8$lambda$7(textExtractionDrawHelperImpl2);
                }
            }
        };
        final int i15 = 4;
        MultiSelectAreaBarHelper multiSelectAreaBarHelper = new MultiSelectAreaBarHelper(context4, view9, function0, function1, function2, new Function0(this) { // from class: dg.b

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ TextExtractionDrawHelperImpl f20758b;

            {
                this.f20758b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i16 = i15;
                TextExtractionDrawHelperImpl textExtractionDrawHelperImpl2 = this.f20758b;
                switch (i16) {
                    case 0:
                        return Boolean.valueOf(TextExtractionDrawHelperImpl.init$lambda$2(textExtractionDrawHelperImpl2));
                    case 1:
                        return TextExtractionDrawHelperImpl.init$lambda$3(textExtractionDrawHelperImpl2);
                    case 2:
                        return TextExtractionDrawHelperImpl.init$lambda$4(textExtractionDrawHelperImpl2);
                    case 3:
                        return textExtractionDrawHelperImpl2.multiSelectBarBottomMargin;
                    case 4:
                        TextExtractionDrawHelperImpl.init$lambda$6(textExtractionDrawHelperImpl2);
                        return null;
                    default:
                        return TextExtractionDrawHelperImpl.init$lambda$8$lambda$7(textExtractionDrawHelperImpl2);
                }
            }
        });
        final int i16 = 5;
        multiSelectAreaBarHelper.setOnResetClickListener(new Function0(this) { // from class: dg.b

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ TextExtractionDrawHelperImpl f20758b;

            {
                this.f20758b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i17 = i16;
                TextExtractionDrawHelperImpl textExtractionDrawHelperImpl2 = this.f20758b;
                switch (i17) {
                    case 0:
                        return Boolean.valueOf(TextExtractionDrawHelperImpl.init$lambda$2(textExtractionDrawHelperImpl2));
                    case 1:
                        return TextExtractionDrawHelperImpl.init$lambda$3(textExtractionDrawHelperImpl2);
                    case 2:
                        return TextExtractionDrawHelperImpl.init$lambda$4(textExtractionDrawHelperImpl2);
                    case 3:
                        return textExtractionDrawHelperImpl2.multiSelectBarBottomMargin;
                    case 4:
                        TextExtractionDrawHelperImpl.init$lambda$6(textExtractionDrawHelperImpl2);
                        return null;
                    default:
                        return TextExtractionDrawHelperImpl.init$lambda$8$lambda$7(textExtractionDrawHelperImpl2);
                }
            }
        });
        this.multiSelectAreaBarHelper = multiSelectAreaBarHelper;
        Context context5 = this.context;
        View view10 = this.teView;
        if (view10 == null) {
            AbstractC6405j.m14283k("teView");
            throw null;
        }
        this.dragAndDropHelper = new DragAndDropHelper(context5, view10);
        initInternal();
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    @InterfaceC6854c
    public void initCapsuleLayout(ViewGroup layout) {
        AbstractC6405j.m14278f(layout, "layout");
        CapsuleHelperImpl capsuleHelperImpl = this.capsuleHelper;
        if (capsuleHelperImpl != null) {
            capsuleHelperImpl.initCapsuleLayout(layout);
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public boolean isSelectionHandlePressed() {
        return this.handleController.isHandleMoving();
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public boolean isTextSelected() {
        return this.textSelectionHelper.isTextSelected();
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void onConfigurationChanged() {
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "onConfigurationChanged called");
        CapsuleHelperImpl capsuleHelperImpl = this.capsuleHelper;
        if (capsuleHelperImpl != null) {
            capsuleHelperImpl.onConfigurationChanged();
        }
        TranslateLanguageHelper translateLanguageHelper = this.translateLangHelper;
        if (translateLanguageHelper != null) {
            translateLanguageHelper.onConfigurationChanged();
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void selectAll() {
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "selectAll called");
        boolean isMultiSelectMode = this.textSelectionHelper.getIsMultiSelectMode();
        clearAllSelection();
        this.textSelectionHelper.setMultiSelectMode(isMultiSelectMode);
        this.textSelectionHelper.selectAll();
        this.handleController.updatePosition();
        HandleWindowHelper handleWindowHelper = this.handleWindowHelper;
        if (handleWindowHelper == null) {
            AbstractC6405j.m14283k("handleWindowHelper");
            throw null;
        }
        handleWindowHelper.refreshPosition();
        this.textSelectionHelper.updateSelectedTextData();
        updateMultiSelectBar();
        showPopupMenu();
        invalidateSelection();
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "selectAll " + this.textSelectionHelper.getSelectedText().length() + " chars selected");
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void selectCharactersByRectByOverlap(Rect rect) {
        AbstractC6405j.m14278f(rect, "rect");
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "selectCharactersByRectByOverlap called");
        selectCharactersByRect(rect, true);
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "selectCharactersByRectByOverlap " + this.textSelectionHelper.getSelectedText().length() + " chars selected");
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void selectWordsByPoints(List<? extends Point> points) {
        AbstractC6405j.m14278f(points, "points");
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "selectWordsByPoints called");
        clearAllSelection();
        this.textSelectionHelper.selectWordsByPoints(points);
        this.handleController.updatePosition();
        HandleWindowHelper handleWindowHelper = this.handleWindowHelper;
        if (handleWindowHelper == null) {
            AbstractC6405j.m14283k("handleWindowHelper");
            throw null;
        }
        handleWindowHelper.refreshPosition();
        this.textSelectionHelper.updateSelectedTextData();
        showPopupMenu();
        invalidateSelection();
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "selectWordsByPoints " + this.textSelectionHelper.getSelectedText().length() + " chars selected");
    }

    public void setBarcodeBitmap(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "setBarcodeBitmap with " + LogUtil.INSTANCE.logString(bitmap));
        this.imageInfo.setBarcodeImageWidth(bitmap.getWidth());
        this.imageInfo.setBarcodeImageHeight(bitmap.getHeight());
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void setBarcodeList(List<Barcode> barcodeList) {
        AbstractC6405j.m14278f(barcodeList, "barcodeList");
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "setBarcodeList with " + barcodeList.size() + " items");
        this.barcodeHelper.setBarcodeList(barcodeList);
    }

    public void setBitmap(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "setBitmap with " + LogUtil.INSTANCE.logString(bitmap));
        setBarcodeBitmap(bitmap);
        ImageInfo imageInfo = this.imageInfo;
        imageInfo.setBitmap(bitmap);
        imageInfo.setImageWidth(bitmap.getWidth());
        imageInfo.setImageHeight(bitmap.getHeight());
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void setBitmapRect(RectF rect) {
        AbstractC6405j.m14278f(rect, "rect");
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "setBitmapRect with " + rect);
        this.imageInfo.setImageRect(rect);
        MultiSelectAreaBarHelper multiSelectAreaBarHelper = this.multiSelectAreaBarHelper;
        if (multiSelectAreaBarHelper != null) {
            if (multiSelectAreaBarHelper != null) {
                multiSelectAreaBarHelper.refreshPosition();
            } else {
                AbstractC6405j.m14283k("multiSelectAreaBarHelper");
                throw null;
            }
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    @InterfaceC6854c
    public void setCapsuleListener(final TextExtractionDrawHelper.CapsuleListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        CapsuleHelperImpl capsuleHelperImpl = this.capsuleHelper;
        if (capsuleHelperImpl != null) {
            capsuleHelperImpl.setCapsuleListener(new CapsuleHelper.CapsuleListener() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelperImpl.setCapsuleListener.1
                @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleHelper.CapsuleListener
                public void onAdd(CapsuleActionType capsuleActionType) {
                    AbstractC6405j.m14278f(capsuleActionType, "capsuleActionType");
                    listener.onAdd(capsuleActionType);
                }

                @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.CapsuleHelper.CapsuleListener
                public void onClick(CapsuleActionType capsuleActionType) {
                    AbstractC6405j.m14278f(capsuleActionType, "capsuleActionType");
                    listener.onClick(capsuleActionType);
                }
            });
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void setDimEnabled(boolean enabled) {
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "setDimEnabled " + enabled);
        this.backgroundRenderer.setDimEnabled(enabled);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void setDragAndDropEnabled(boolean enabled) {
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "setDragAndDropEnabled " + enabled);
        DragAndDropHelper dragAndDropHelper = this.dragAndDropHelper;
        if (dragAndDropHelper != null) {
            dragAndDropHelper.setDragAndDropEnabled(enabled);
        } else {
            AbstractC6405j.m14283k("dragAndDropHelper");
            throw null;
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void setEnableCopyPastePopup(boolean enabled) {
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "setEnableCopyPastePopup " + enabled);
        this.isShowPopupEnabled = enabled;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void setImeVisible(boolean visible) {
        if (this.isImeVisible == visible) {
            return;
        }
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "setImeVisible " + visible);
        this.isImeVisible = visible;
        if (this.teView == null || this.isReleased) {
            return;
        }
        invalidateSelection();
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void setMagnifierEnabled(boolean enabled) {
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "setMagnifierEnabled " + enabled);
        MagnifierHelper magnifierHelper = this.magnifierHelper;
        if (magnifierHelper != null) {
            magnifierHelper.setEnabled(enabled);
        } else {
            AbstractC6405j.m14283k("magnifierHelper");
            throw null;
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void setMultiSelectEnabled(boolean enabled) {
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "setMultiSelectEnabled " + enabled);
        this.isMultiSelectEnabled = enabled;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void setOnScaleState(int scaleState) {
        this.scaleState = scaleState;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void setOnSelectedTextChangeListener(TextExtractionDrawHelper.OnSelectedTextChangeListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.textSelectionHelper.setOnSelectedTextChangeListener(listener);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void setOnToolbarMenuClickListener(TextExtractionDrawHelper.OnToolbarMenuClickListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        TextExtractionActionModeHelper textExtractionActionModeHelper = this.actionModeHelper;
        if (textExtractionActionModeHelper != null) {
            textExtractionActionModeHelper.setOnToolbarMenuClickListener(listener);
        } else {
            AbstractC6405j.m14283k("actionModeHelper");
            throw null;
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void setOnTranslationState(int translationState) {
        this.translationState = translationState;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void setPendingShareIntent(PendingIntent pendingIntent) {
        AbstractC6405j.m14278f(pendingIntent, "pendingIntent");
        TextExtractionActionModeHelper textExtractionActionModeHelper = this.actionModeHelper;
        if (textExtractionActionModeHelper == null) {
            AbstractC6405j.m14283k("actionModeHelper");
            throw null;
        }
        textExtractionActionModeHelper.setPendingIntent(pendingIntent);
        CapsuleHelperImpl capsuleHelperImpl = this.capsuleHelper;
        if (capsuleHelperImpl != null) {
            capsuleHelperImpl.setPendingIntent(pendingIntent);
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void setProgressBarCallback(TextExtractionDrawHelper.ProgressBarCallback callback) {
        AbstractC6405j.m14278f(callback, "callback");
        this.progressBarCallback = callback;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void setScaleFactor(float scale) {
        boolean z9 = this.imageInfo.getScaleFactor() == scale;
        this.imageInfo.setScaleFactor(scale);
        this.handleController.setScaleFactor(scale);
        MultiSelectAreaBarHelper multiSelectAreaBarHelper = this.multiSelectAreaBarHelper;
        if (multiSelectAreaBarHelper != null) {
            if (multiSelectAreaBarHelper == null) {
                AbstractC6405j.m14283k("multiSelectAreaBarHelper");
                throw null;
            }
            multiSelectAreaBarHelper.refreshPosition();
            HandleWindowHelper handleWindowHelper = this.handleWindowHelper;
            if (handleWindowHelper == null) {
                AbstractC6405j.m14283k("handleWindowHelper");
                throw null;
            }
            handleWindowHelper.refreshPosition();
        }
        if (z9 || this.teView == null || !isTextSelected()) {
            return;
        }
        dismissPopupMenu();
        View view = this.teView;
        if (view != null) {
            view.postDelayed(this.restorePopupRunnable, this.restorePopupDelay);
        } else {
            AbstractC6405j.m14283k("teView");
            throw null;
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void setSelectionAreaColor(int color) {
        this.selectionRenderer.setColor(color);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void setSelectionHandleGradientColors(int[] colors, float[] positions) {
        AbstractC6405j.m14278f(colors, "colors");
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "setSelectionHandleGradientColors size=" + colors.length);
        this.handleController.setHandleGradientColors(colors, positions);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void setSelectionHandleGradientEnabled(boolean enabled) {
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "setSelectionHandleGradientEnabled " + enabled);
        this.handleController.setHandleGradientEnabled(enabled);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void setSelectionHandleListener(TextExtractionDrawHelper.SelectionHandleListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.handleController.setHandleListener(listener);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void setSelectionHandleMovingEnabled(boolean enabled) {
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "setSelectionHandleMovingEnabled " + enabled);
        this.handleController.setMovingHandleEnabled(enabled);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void setTextData(TextData textData) {
        AbstractC6405j.m14278f(textData, "textData");
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "setTextData with " + textData.getOcrData().getBlockList().size() + " blocks");
        TextData textDataCopy$default = TextData.copy$default(textData, OcrUtil.INSTANCE.sortOcrData(textData.getOcrData()), null, 2, null);
        this.textData = textDataCopy$default;
        if (Rune.INSTANCE.getSHOW_PRIVACY_LOG_FOR_DEBUG()) {
            LibLogger.m5344i("TextExtractionDrawHelperImpl", "TextData at TextExtractionDrawHelper:");
            DrawUtil.INSTANCE.logTextData(textDataCopy$default);
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    @InterfaceC6854c
    public void setTranslateClickListener(final TextExtractionDrawHelper.TranslateCapsuleClickListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        CapsuleHelperImpl capsuleHelperImpl = this.capsuleHelper;
        if (capsuleHelperImpl != null) {
            capsuleHelperImpl.setTranslateCapsuleListener(new TranslateCapsuleListener() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelperImpl.setTranslateClickListener.1
                @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.TranslateCapsuleListener
                public void onTranslateOff() {
                    listener.onClick(false);
                }

                @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.TranslateCapsuleListener
                public void onTranslateOn() {
                    listener.onClick(true);
                }
            });
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void setUnderlineVisible(boolean visible) {
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "setUnderlineVisible " + visible);
        if (this.entityRenderer.getIsEntityAreaVisible() != visible) {
            this.entityRenderer.setEntityAreaVisible(visible);
            invalidateSelection();
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void setViewTableEnabled(boolean enabled) {
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "setViewTableEnabled " + enabled);
        this.isViewTableEnabled = enabled;
        CapsuleHelperImpl capsuleHelperImpl = this.capsuleHelper;
        if (capsuleHelperImpl != null) {
            capsuleHelperImpl.setViewTableEnabled(enabled);
        }
    }

    public void showPopupMenu() {
        boolean z9;
        cancelRestorePopup();
        if (!canShowPopupMenu()) {
            LibLogger.m5344i("TextExtractionDrawHelperImpl", "showPopupMenu ignored");
            return;
        }
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "showPopupMenu called");
        List<SelectableCharacter> selectedCharacters = this.textSelectionHelper.getSelectedCharacters();
        if (selectedCharacters != null && selectedCharacters.isEmpty()) {
            z9 = false;
            break;
        }
        Iterator<T> it = selectedCharacters.iterator();
        while (true) {
            if (!it.hasNext()) {
                z9 = false;
                break;
            } else if (((SelectableCharacter) it.next()).getIsVertical()) {
                z9 = true;
                break;
            }
        }
        List<Rect> visibleCharactersRectList = getVisibleCharactersRectList();
        if (visibleCharactersRectList.isEmpty()) {
            dismissPopupMenu();
            return;
        }
        TextExtractionActionModeHelper textExtractionActionModeHelper = this.actionModeHelper;
        if (textExtractionActionModeHelper != null) {
            textExtractionActionModeHelper.startActionMode(this.textSelectionHelper.getSelectedTextForActionMode(), this.textSelectionHelper.getSelectedTextForTextClassification(), this.textSelectionHelper.getLeftAdjacentStringFromSelection(), this.textSelectionHelper.getRightAdjacentStringFromSelection(), visibleCharactersRectList, z9, this.textSelectionHelper.isAllTextSelected(), this.textSelectionHelper.getIsMultiSelectMode(), this.textExtractionState == TextExtractionState.START_BY_LONG_PRESS, this.isMultiSelectEnabled);
        } else {
            AbstractC6405j.m14283k("actionModeHelper");
            throw null;
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public boolean startBarcodeSelection(float x2, float y6) {
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "startBarcodeSelection called with " + x2 + ArcCommonLog.TAG_COMMA + y6);
        if (isTalkBackEnabled()) {
            LibLogger.m5342e("TextExtractionDrawHelperImpl", "startBarcodeSelection is not supported on talkback mode!");
            return false;
        }
        if (this.scaleState == 1 || this.translationState == 1) {
            LibLogger.m5342e("TextExtractionDrawHelperImpl", "scaleState or translation state in progress!");
            return false;
        }
        this.barcodeHelper.clearAllSelection();
        return this.barcodeHelper.showBarcodeDialog((int) (x2 + 0.5f), (int) (y6 + 0.5f));
    }

    public void startImageTranslation() {
        if (Rune.INSTANCE.getSUPPORT_CAPSULE()) {
            doImageTranslate(LayoutState.LANGUAGE_CODE_BUTTON);
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public boolean startTextSelectionByButton() {
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "startTextSelectionByButton called");
        TextExtractionState textExtractionState = this.textExtractionState;
        if (textExtractionState != TextExtractionState.IDLE) {
            LibLogger.m5344i("TextExtractionDrawHelperImpl", "startTextSelectionByButton, finishing session " + textExtractionState);
            finishTextSelection();
        }
        initTextSelection();
        this.textExtractionState = TextExtractionState.START_BY_BUTTON;
        invalidateSelection();
        return !this.textSelectionHelper.getSelectedCharacters().isEmpty();
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public boolean startTextSelectionWithCoordinate(float x2, float y6, boolean isLongPress) {
        StringBuilder sbM172x = AbstractC0073a.m172x("startTextSelectionWithCoordinate called with ", ArcCommonLog.TAG_COMMA, ", isLongPress=", x2, y6);
        sbM172x.append(isLongPress);
        LibLogger.m5344i("TextExtractionDrawHelperImpl", sbM172x.toString());
        int i11 = (int) (x2 + 0.5f);
        int i12 = (int) (0.5f + y6);
        int i13 = WhenMappings.$EnumSwitchMapping$0[this.textExtractionState.ordinal()];
        if (i13 == 1 || i13 == 2) {
            return startNewTextSelection(i11, i12, isLongPress);
        }
        if (i13 == 3) {
            return true;
        }
        if (i13 != 4) {
            throw new C0436e0(7);
        }
        if (!isLongPress) {
            return false;
        }
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "text selection started by long press");
        initTextSelection();
        this.textExtractionState = TextExtractionState.START_BY_LONG_PRESS;
        return startTextSelectionWithCoordinate(x2, y6, true);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void updateTextSelection(RectF rect) {
        AbstractC6405j.m14278f(rect, "rect");
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "updateTextSelection called with " + rect);
        dismissPopupMenu();
        setBitmapRect(rect);
        initImageInfo();
        updateTextExtractionWithNewRect();
        this.handleController.updatePosition();
        HandleWindowHelper handleWindowHelper = this.handleWindowHelper;
        if (handleWindowHelper == null) {
            AbstractC6405j.m14283k("handleWindowHelper");
            throw null;
        }
        handleWindowHelper.refreshPosition();
        showPopupMenu();
        invalidateSelection();
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    @InterfaceC6854c
    public void startImageTranslation(TranslationTokenInfo tokenInfo, TextExtractionDrawHelper.ImageTranslationResultCallback callback) {
        AbstractC6405j.m14278f(tokenInfo, "tokenInfo");
        AbstractC6405j.m14278f(callback, "callback");
        startImageTranslation();
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper
    public void setBitmap(Bitmap bitmap, boolean isScale) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        LibLogger.m5344i("TextExtractionDrawHelperImpl", "setBitmap with " + LogUtil.INSTANCE.logString(bitmap) + ", isScale=" + isScale);
        setBitmap(bitmap);
        this.isImageScale = isScale;
    }
}
