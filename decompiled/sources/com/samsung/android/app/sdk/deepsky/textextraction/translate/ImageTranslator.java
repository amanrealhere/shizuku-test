package com.samsung.android.app.sdk.deepsky.textextraction.translate;

import ai.C0261d;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import ar.C0758b;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageTranslator;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.ImageTranslationEngine;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.ImageTranslationEngineFactory;
import com.samsung.android.app.sdk.deepsky.textextraction.util.PointUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.util.SingleThreadCoroutineSwitcher;
import im.C5685a;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.jvm.internal.C6415t;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KProperty;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11248pe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0000\u0018\u0000 i2\u00020\u0001:\u0001iB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u0017J%\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0014¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u001f\u0010#\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020!2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b#\u0010%J\u0015\u0010(\u001a\u00020\f2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u000f¢\u0006\u0004\b*\u0010+J\u0013\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000f0,¢\u0006\u0004\b-\u0010.J%\u00104\u001a\u00020\u00142\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u001c2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\u001d\u0010:\u001a\u00020\f2\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020\f¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\f¢\u0006\u0004\b>\u0010=J\r\u0010?\u001a\u00020\f¢\u0006\u0004\b?\u0010=J1\u0010D\u001a\u0004\u0018\u00010C2\u0006\u0010@\u001a\u00020\u001a2\u0006\u0010A\u001a\u00020\u001a2\u0006\u00101\u001a\u00020\u001c2\u0006\u0010B\u001a\u000202H\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\f2\u0006\u0010F\u001a\u00020CH\u0002¢\u0006\u0004\bG\u0010HR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010IR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010JR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020L0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001d\u0010\u000b\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u001d\u0010V\u001a\u0004\u0018\u00010\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010P\u001a\u0004\bT\u0010UR\u001d\u0010Y\u001a\u0004\u0018\u00010\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bW\u0010P\u001a\u0004\bX\u0010UR\u001b\u0010\\\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010P\u001a\u0004\b[\u0010+R\"\u0010]\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b]\u0010_\"\u0004\b`\u0010\u0017R\"\u0010a\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010^\u001a\u0004\bb\u0010_\"\u0004\bc\u0010\u0017R\u001b\u0010h\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\bd\u0010e*\u0004\bf\u0010g¨\u0006j"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslator;", "", "Landroid/content/Context;", "context", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;", "textTranslator", "<init>", "(Landroid/content/Context;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;)V", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", "ocrData", "", "init", "(Landroid/graphics/Bitmap;Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;)V", "", "language", "setSourceLanguage", "(Ljava/lang/String;)V", "setTargetLanguage", "", "needToDownloadLangPack", "setNeedToDownloadLangPack", "(Z)V", "isCheckImageMinimumSize", "setCheckImageMinimumSize", "", "minimumCharacterCount", "", "foreignLanguageRatioThreshold", "excludeEntityText", "setTranslationThreshold", "(IFZ)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;", "textData", "isTranslationAvailable", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;)Z", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;Landroid/graphics/Bitmap;)Z", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslateListener;", "listener", "doImageTranslate", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslateListener;)V", "getMostDetectedLanguage", "()Ljava/lang/String;", "", "getDetectedLanguageList", "()Ljava/util/List;", "Landroid/view/MotionEvent;", "event", "imageRatio", "Landroid/graphics/Point;", "center", "handleTouchEvent", "(Landroid/view/MotionEvent;FLandroid/graphics/Point;)Z", "Landroid/graphics/Canvas;", "canvas", "Landroid/graphics/RectF;", "bitmapRect", "drawTranslation", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;)V", Contract.COMMAND_ID_CANCEL, "()V", "release", "removeCache", "x", "y", "centerOffset", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$BlockInfo;", "findSelectedBlock", "(IIFLandroid/graphics/Point;)Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$BlockInfo;", "block", "showTranslationDialog", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData$BlockInfo;)V", "Landroid/content/Context;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;", "Lkotlin/Lazy;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/ImageTranslationEngine;", "imageTranslationEngineLazy", "Lkotlin/Lazy;", "ocrData$delegate", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/EngineProperty;", "getOcrData", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", "originalBitmap$delegate", "getOriginalBitmap", "()Landroid/graphics/Bitmap;", "originalBitmap", "renderedBitmap$delegate", "getRenderedBitmap", "renderedBitmap", "lastTranslatedText$delegate", "getLastTranslatedText", "lastTranslatedText", "isLongPress", "Z", "()Z", "setLongPress", "ignoreLastTouchUpEvent", "getIgnoreLastTouchUpEvent", "setIgnoreLastTouchUpEvent", "getImageTranslationEngine", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/ImageTranslationEngine;", "getImageTranslationEngine$delegate", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslator;)Ljava/lang/Object;", "imageTranslationEngine", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ImageTranslator {
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final Context context;
    private boolean ignoreLastTouchUpEvent;
    private final Lazy imageTranslationEngineLazy;
    private boolean isLongPress;

    /* JADX INFO: renamed from: lastTranslatedText$delegate, reason: from kotlin metadata */
    private final EngineProperty lastTranslatedText;

    /* JADX INFO: renamed from: ocrData$delegate, reason: from kotlin metadata */
    private final EngineProperty ocrData;

    /* JADX INFO: renamed from: originalBitmap$delegate, reason: from kotlin metadata */
    private final EngineProperty originalBitmap;

    /* JADX INFO: renamed from: renderedBitmap$delegate, reason: from kotlin metadata */
    private final EngineProperty renderedBitmap;
    private final TextTranslator textTranslator;

    static {
        C6410o c6410o = new C6410o(ImageTranslator.class, "ocrData", "getOcrData()Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", 0);
        C6417v c6417v = AbstractC6416u.f28156a;
        $$delegatedProperties = new KProperty[]{c6417v.mo14292g(c6410o), AbstractC6317a.m14161e(ImageTranslator.class, "originalBitmap", "getOriginalBitmap()Landroid/graphics/Bitmap;", 0, c6417v), AbstractC6317a.m14161e(ImageTranslator.class, "renderedBitmap", "getRenderedBitmap()Landroid/graphics/Bitmap;", 0, c6417v), AbstractC6317a.m14161e(ImageTranslator.class, "lastTranslatedText", "getLastTranslatedText()Ljava/lang/String;", 0, c6417v)};
        INSTANCE = new Companion(null);
    }

    public ImageTranslator(Context context, TextTranslator textTranslator) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(textTranslator, "textTranslator");
        this.context = context;
        this.textTranslator = textTranslator;
        final int i11 = 0;
        this.imageTranslationEngineLazy = AbstractC11248pe.m20529b(new Function0(this) { // from class: lg.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ImageTranslator f29332b;

            {
                this.f29332b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i12 = i11;
                ImageTranslator imageTranslator = this.f29332b;
                switch (i12) {
                    case 0:
                        return ImageTranslator.imageTranslationEngineLazy$lambda$0(imageTranslator);
                    case 1:
                        return ImageTranslator.ocrData_delegate$lambda$1(imageTranslator);
                    case 2:
                        return ImageTranslator.originalBitmap_delegate$lambda$2(imageTranslator);
                    case 3:
                        return ImageTranslator.renderedBitmap_delegate$lambda$3(imageTranslator);
                    default:
                        return ImageTranslator.lastTranslatedText_delegate$lambda$4(imageTranslator);
                }
            }
        });
        final int i12 = 1;
        this.ocrData = new EngineProperty(new Function0(this) { // from class: lg.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ImageTranslator f29332b;

            {
                this.f29332b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i13 = i12;
                ImageTranslator imageTranslator = this.f29332b;
                switch (i13) {
                    case 0:
                        return ImageTranslator.imageTranslationEngineLazy$lambda$0(imageTranslator);
                    case 1:
                        return ImageTranslator.ocrData_delegate$lambda$1(imageTranslator);
                    case 2:
                        return ImageTranslator.originalBitmap_delegate$lambda$2(imageTranslator);
                    case 3:
                        return ImageTranslator.renderedBitmap_delegate$lambda$3(imageTranslator);
                    default:
                        return ImageTranslator.lastTranslatedText_delegate$lambda$4(imageTranslator);
                }
            }
        });
        final int i13 = 2;
        this.originalBitmap = new EngineProperty(new Function0(this) { // from class: lg.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ImageTranslator f29332b;

            {
                this.f29332b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i14 = i13;
                ImageTranslator imageTranslator = this.f29332b;
                switch (i14) {
                    case 0:
                        return ImageTranslator.imageTranslationEngineLazy$lambda$0(imageTranslator);
                    case 1:
                        return ImageTranslator.ocrData_delegate$lambda$1(imageTranslator);
                    case 2:
                        return ImageTranslator.originalBitmap_delegate$lambda$2(imageTranslator);
                    case 3:
                        return ImageTranslator.renderedBitmap_delegate$lambda$3(imageTranslator);
                    default:
                        return ImageTranslator.lastTranslatedText_delegate$lambda$4(imageTranslator);
                }
            }
        });
        final int i14 = 3;
        this.renderedBitmap = new EngineProperty(new Function0(this) { // from class: lg.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ImageTranslator f29332b;

            {
                this.f29332b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i15 = i14;
                ImageTranslator imageTranslator = this.f29332b;
                switch (i15) {
                    case 0:
                        return ImageTranslator.imageTranslationEngineLazy$lambda$0(imageTranslator);
                    case 1:
                        return ImageTranslator.ocrData_delegate$lambda$1(imageTranslator);
                    case 2:
                        return ImageTranslator.originalBitmap_delegate$lambda$2(imageTranslator);
                    case 3:
                        return ImageTranslator.renderedBitmap_delegate$lambda$3(imageTranslator);
                    default:
                        return ImageTranslator.lastTranslatedText_delegate$lambda$4(imageTranslator);
                }
            }
        });
        final int i15 = 4;
        this.lastTranslatedText = new EngineProperty(new Function0(this) { // from class: lg.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ImageTranslator f29332b;

            {
                this.f29332b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i16 = i15;
                ImageTranslator imageTranslator = this.f29332b;
                switch (i16) {
                    case 0:
                        return ImageTranslator.imageTranslationEngineLazy$lambda$0(imageTranslator);
                    case 1:
                        return ImageTranslator.ocrData_delegate$lambda$1(imageTranslator);
                    case 2:
                        return ImageTranslator.originalBitmap_delegate$lambda$2(imageTranslator);
                    case 3:
                        return ImageTranslator.renderedBitmap_delegate$lambda$3(imageTranslator);
                    default:
                        return ImageTranslator.lastTranslatedText_delegate$lambda$4(imageTranslator);
                }
            }
        });
    }

    private final OcrData.BlockInfo findSelectedBlock(int x2, int y6, float imageRatio, Point centerOffset) {
        List<OcrData.BlockInfo> blockList;
        OcrData ocrData = getOcrData();
        Object obj = null;
        if (ocrData == null || (blockList = ocrData.getBlockList()) == null) {
            return null;
        }
        for (Object obj2 : blockList) {
            PointUtil pointUtil = PointUtil.INSTANCE;
            if (pointUtil.isPointInsidePoly(new Point(x2, y6), pointUtil.getTransformedPoly(((OcrData.BlockInfo) obj2).getPoly(), imageRatio, centerOffset))) {
                obj = obj2;
                break;
            }
        }
        return (OcrData.BlockInfo) obj;
    }

    private final ImageTranslationEngine getImageTranslationEngine() {
        return (ImageTranslationEngine) this.imageTranslationEngineLazy.getValue();
    }

    private final OcrData getOcrData() {
        return (OcrData) this.ocrData.getValue(this, $$delegatedProperties[0]);
    }

    private final Bitmap getOriginalBitmap() {
        return (Bitmap) this.originalBitmap.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageTranslationEngine imageTranslationEngineLazy$lambda$0(ImageTranslator imageTranslator) {
        return ImageTranslationEngineFactory.INSTANCE.create(imageTranslator.context, imageTranslator.textTranslator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String lastTranslatedText_delegate$lambda$4(ImageTranslator imageTranslator) {
        return imageTranslator.getImageTranslationEngine().getLastTranslatedText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OcrData ocrData_delegate$lambda$1(ImageTranslator imageTranslator) {
        return imageTranslator.getImageTranslationEngine().getOcrData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap originalBitmap_delegate$lambda$2(ImageTranslator imageTranslator) {
        return imageTranslator.getImageTranslationEngine().getOriginalBitmap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap renderedBitmap_delegate$lambda$3(ImageTranslator imageTranslator) {
        return imageTranslator.getImageTranslationEngine().getRenderedBitmap();
    }

    private final void showTranslationDialog(OcrData.BlockInfo block) {
        C6415t c6415t = new C6415t();
        c6415t.f28155a = "";
        SingleThreadCoroutineSwitcher.INSTANCE.newChain().onBackground(new C0261d(28, c6415t, this)).start(new C0758b(this, block, c6415t, 7), new C5685a(15));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showTranslationDialog$lambda$10(ImageTranslator imageTranslator, OcrData.BlockInfo blockInfo, C6415t c6415t, Unit unit) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.samsung.android.app.interpreter", "com.samsung.android.app.interpreter.translation.view.TranslationActivity"));
        intent.putExtra("android.intent.extra.TEXT", blockInfo.toString());
        intent.putExtra("source_language_code", "auto");
        intent.putExtra("target_language_code", (String) c6415t.f28155a);
        imageTranslator.context.startActivity(intent);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showTranslationDialog$lambda$11(Throwable it) {
        AbstractC6405j.m14278f(it, "it");
        LibLogger.m5341d("ImageTranslator", "lang pack convert fail");
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showTranslationDialog$lambda$8(C6415t c6415t, ImageTranslator imageTranslator, Unit it) {
        AbstractC6405j.m14278f(it, "it");
        TextTranslator textTranslator = imageTranslator.textTranslator;
        c6415t.f28155a = textTranslator.convertOnDeviceLangCodeToDisplayLangCode(textTranslator.getTargetLanguage());
        return Unit.f28134a;
    }

    public final void cancel() {
        if (this.imageTranslationEngineLazy.mo429b()) {
            getImageTranslationEngine().cancel();
        }
    }

    public final void doImageTranslate(ImageTranslateListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        getImageTranslationEngine().doImageTranslation(listener);
    }

    public final void drawTranslation(Canvas canvas, RectF bitmapRect) {
        AbstractC6405j.m14278f(canvas, "canvas");
        AbstractC6405j.m14278f(bitmapRect, "bitmapRect");
        if (getRenderedBitmap() == null) {
            LibLogger.m5345w("ImageTranslator", "drawBackgroundBitmap called with renderedBitmap set to null");
            return;
        }
        Bitmap renderedBitmap = getRenderedBitmap();
        if (renderedBitmap != null) {
            canvas.drawBitmap(renderedBitmap, new Rect(0, 0, renderedBitmap.getWidth(), renderedBitmap.getHeight()), bitmapRect, new Paint(1));
        }
    }

    public final List<String> getDetectedLanguageList() {
        return getImageTranslationEngine().getDetectedLanguageList();
    }

    public final String getLastTranslatedText() {
        return (String) this.lastTranslatedText.getValue(this, $$delegatedProperties[3]);
    }

    public final String getMostDetectedLanguage() {
        return getImageTranslationEngine().getMostDetectedLanguage();
    }

    public final Bitmap getRenderedBitmap() {
        return (Bitmap) this.renderedBitmap.getValue(this, $$delegatedProperties[2]);
    }

    public final boolean handleTouchEvent(MotionEvent event, float imageRatio, Point center) {
        AbstractC6405j.m14278f(event, "event");
        AbstractC6405j.m14278f(center, "center");
        int x2 = (int) (event.getX() + 0.5f);
        int y6 = (int) (event.getY() + 0.5f);
        int actionMasked = event.getActionMasked();
        if (actionMasked == 1 || actionMasked == 3) {
            if (this.isLongPress || this.ignoreLastTouchUpEvent) {
                this.ignoreLastTouchUpEvent = false;
                return false;
            }
            OcrData.BlockInfo blockInfoFindSelectedBlock = findSelectedBlock(x2, y6, imageRatio, center);
            if (blockInfoFindSelectedBlock != null) {
                showTranslationDialog(blockInfoFindSelectedBlock);
                return true;
            }
        }
        return false;
    }

    public final void init(Bitmap bitmap, OcrData ocrData) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(ocrData, "ocrData");
        getImageTranslationEngine().init(bitmap, ocrData);
    }

    /* JADX INFO: renamed from: isLongPress, reason: from getter */
    public final boolean getIsLongPress() {
        return this.isLongPress;
    }

    public final boolean isTranslationAvailable(TextData textData) {
        AbstractC6405j.m14278f(textData, "textData");
        return isTranslationAvailable(textData, getOriginalBitmap());
    }

    public final void release() {
        if (this.imageTranslationEngineLazy.mo429b()) {
            getImageTranslationEngine().release();
        }
    }

    public final void removeCache() {
        getImageTranslationEngine().removeCache();
    }

    public final void setCheckImageMinimumSize(boolean isCheckImageMinimumSize) {
        getImageTranslationEngine().setCheckImageMinimumSize(isCheckImageMinimumSize);
    }

    public final void setIgnoreLastTouchUpEvent(boolean z9) {
        this.ignoreLastTouchUpEvent = z9;
    }

    public final void setLongPress(boolean z9) {
        this.isLongPress = z9;
    }

    public final void setNeedToDownloadLangPack(boolean needToDownloadLangPack) {
        getImageTranslationEngine().setNeedToDownloadLangPack(needToDownloadLangPack);
    }

    public final void setSourceLanguage(String language) {
        AbstractC6405j.m14278f(language, "language");
        getImageTranslationEngine().setSourceLanguage(language);
    }

    public final void setTargetLanguage(String language) {
        AbstractC6405j.m14278f(language, "language");
        getImageTranslationEngine().setTargetLanguage(language);
    }

    public final void setTranslationThreshold(int minimumCharacterCount, float foreignLanguageRatioThreshold, boolean excludeEntityText) {
        getImageTranslationEngine().setTranslationThreshold(minimumCharacterCount, foreignLanguageRatioThreshold, excludeEntityText);
    }

    public final boolean isTranslationAvailable(TextData textData, Bitmap bitmap) {
        AbstractC6405j.m14278f(textData, "textData");
        return getImageTranslationEngine().isTranslationAvailable(textData, bitmap);
    }
}
