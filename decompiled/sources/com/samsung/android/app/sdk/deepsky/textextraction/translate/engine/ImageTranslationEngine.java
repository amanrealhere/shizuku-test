package com.samsung.android.app.sdk.deepsky.textextraction.translate.engine;

import android.graphics.Bitmap;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.OcrEntityExtractor;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LogUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.result.EntityData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageTranslateListener;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TextTranslator;
import com.samsung.android.app.sdk.deepsky.textextraction.util.Rune;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import mu.C7340w;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p200hv.C5479h;
import p257k3.AbstractC6317a;
import p405qu.C8703g;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11346v1;
import p566xx.AbstractC12165o;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0004\b \u0018\u0000 ^2\u00020\u0001:\u0001^B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0015J%\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u000f¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\nH\u0016¢\u0006\u0004\b\"\u0010!J\r\u0010#\u001a\u00020\n¢\u0006\u0004\b#\u0010!J\r\u0010$\u001a\u00020\u0012¢\u0006\u0004\b$\u0010%J\u0013\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00120&¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000fH\u0004¢\u0006\u0004\b)\u0010\u001fJ\u0017\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020*H&¢\u0006\u0004\b,\u0010-J3\u00100\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00120&2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00120&H\u0002¢\u0006\u0004\b0\u00101R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u00104R\"\u00105\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u0010\u001f\"\u0004\b8\u00109R\"\u0010:\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u00106\u001a\u0004\b:\u0010\u001f\"\u0004\b;\u00109R(\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00120&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010(\"\u0004\b?\u0010@R\u0016\u0010\u001b\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u00106R.\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010A\u001a\u0004\u0018\u00010\b8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR.\u0010G\u001a\u0004\u0018\u00010\u00062\b\u0010A\u001a\u0004\u0018\u00010\u00068\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR.\u0010M\u001a\u0004\u0018\u00010\u00062\b\u0010A\u001a\u0004\u0018\u00010\u00068\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010H\u001a\u0004\bN\u0010J\"\u0004\bO\u0010LR*\u0010P\u001a\u00020\u00122\u0006\u0010A\u001a\u00020\u00128\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010%\"\u0004\bS\u0010\u0015R$\u0010U\u001a\u0004\u0018\u00010T8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00170[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]¨\u0006_"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/ImageTranslationEngine;", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;", "textTranslator", "<init>", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;)V", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", "ocrData", "", "init", "(Landroid/graphics/Bitmap;Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;", "textData", "", "isTranslationAvailable", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;Landroid/graphics/Bitmap;)Z", "", "language", "setSourceLanguage", "(Ljava/lang/String;)V", "setTargetLanguage", "", "minimumCharacterCount", "", "foreignLanguageRatioThreshold", "excludeEntityText", "setTranslationThreshold", "(IFZ)V", "isProcessing", "()Z", Contract.COMMAND_ID_CANCEL, "()V", "release", "removeCache", "getMostDetectedLanguage", "()Ljava/lang/String;", "", "getDetectedLanguageList", "()Ljava/util/List;", "isAutoTranslationMode", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslateListener;", "listener", "doImageTranslation", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/ImageTranslateListener;)V", "sourceTextList", "entityExcludedSourceTextList", "logEntityExclusion", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;Ljava/util/List;Ljava/util/List;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;", "getTextTranslator", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/TextTranslator;", "needToDownloadLangPack", "Z", "getNeedToDownloadLangPack", "setNeedToDownloadLangPack", "(Z)V", "isCheckImageMinimumSize", "setCheckImageMinimumSize", "supportedSourceLangList", "Ljava/util/List;", "getSupportedSourceLangList", "setSupportedSourceLangList", "(Ljava/util/List;)V", "value", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", "getOcrData", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", "setOcrData", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;)V", "originalBitmap", "Landroid/graphics/Bitmap;", "getOriginalBitmap", "()Landroid/graphics/Bitmap;", "setOriginalBitmap", "(Landroid/graphics/Bitmap;)V", "renderedBitmap", "getRenderedBitmap", "setRenderedBitmap", "lastTranslatedText", "Ljava/lang/String;", "getLastTranslatedText", "setLastTranslatedText", "Lkotlinx/coroutines/Job;", "imageTranslateTask", "Lkotlinx/coroutines/Job;", "getImageTranslateTask", "()Lkotlinx/coroutines/Job;", "setImageTranslateTask", "(Lkotlinx/coroutines/Job;)V", "", "detectedLangCountMap", "Ljava/util/Map;", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public abstract class ImageTranslationEngine {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Map<String, Integer> detectedLangCountMap;
    private boolean excludeEntityText;
    private Job imageTranslateTask;
    private boolean isCheckImageMinimumSize;
    private String lastTranslatedText;
    private boolean needToDownloadLangPack;
    private OcrData ocrData;
    private Bitmap originalBitmap;
    private Bitmap renderedBitmap;
    private List<String> supportedSourceLangList;
    private final TextTranslator textTranslator;

    @Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b*\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/engine/ImageTranslationEngine$Companion;", "", "<init>", "()V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/EntityData$EntityInfo;", "Lhv/h;", "toValidIndexRange", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/EntityData$EntityInfo;)Lhv/h;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/EntityData;", "entityData", "", "", "toBlockStringListExcludingEntities", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;Lcom/samsung/android/app/sdk/deepsky/textextraction/result/EntityData;)Ljava/util/List;", "TAG", "Ljava/lang/String;", "", "MINIMUM_IMAGE_SIZE_FOR_TRANSLATION", "I", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final C5479h toValidIndexRange(EntityData.EntityInfo entityInfo) {
            if (entityInfo.getStartIndex() < 0 || entityInfo.getEndIndex() <= entityInfo.getStartIndex()) {
                return null;
            }
            return AbstractC11346v1.m20600g(entityInfo.getStartIndex(), entityInfo.getEndIndex());
        }

        /* JADX WARN: Code duplicated, block: B:51:0x00d6  */
        /* JADX WARN: Code duplicated, block: B:52:0x00e4 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:53:0x00e6  */
        /* JADX WARN: Code duplicated, block: B:71:0x00f1 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:73:0x00f1 A[SYNTHETIC] */
        public final List<String> toBlockStringListExcludingEntities(OcrData ocrData, EntityData entityData) {
            List listM15712B;
            boolean z9;
            List<EntityData.EntityInfo> entityList;
            AbstractC6405j.m14278f(ocrData, "<this>");
            if (entityData == null || (entityList = entityData.getEntityList()) == null) {
                listM15712B = C7339v.f30921a;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = entityList.iterator();
                while (it.hasNext()) {
                    C5479h validIndexRange = ImageTranslationEngine.INSTANCE.toValidIndexRange((EntityData.EntityInfo) it.next());
                    if (validIndexRange != null) {
                        arrayList.add(validIndexRange);
                    }
                }
                listM15712B = AbstractC7332o.m15712B(arrayList);
            }
            if (listM15712B.isEmpty() || ocrData.getBlockList().isEmpty()) {
                return OcrData.m5355xad0f4eca(ocrData, null, null, null, 7, null);
            }
            OcrEntityExtractor.CharacterSequence characterSequence = OcrEntityExtractor.INSTANCE.toCharacterSequence(ocrData);
            ArrayList arrayListM15782l = AbstractC7333p.m15782l(new StringBuilder());
            String tag = "";
            int length = 0;
            for (OcrEntityExtractor.Character character : characterSequence.getData()) {
                if (listM15712B.isEmpty()) {
                    z9 = false;
                    break;
                }
                Iterator it2 = listM15712B.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z9 = false;
                        break;
                    }
                    C5479h c5479h = (C5479h) it2.next();
                    int i11 = c5479h.f25222a;
                    if (length <= c5479h.f25223b && i11 <= length) {
                        z9 = true;
                        break;
                    }
                }
                String tag2 = character.getTag();
                int iHashCode = tag2.hashCode();
                if (iHashCode != -134601610) {
                    if (iHashCode != -134268020) {
                        if (iHashCode == 113172523 && tag2.equals("WHITESPACE_BLOCK")) {
                            if (!AbstractC6405j.m14274b(tag, "WHITESPACE_BLOCK")) {
                                arrayListM15782l.add(new StringBuilder());
                            }
                        }
                    } else if (tag2.equals("WHITESPACE_WORD")) {
                        if (!z9) {
                            ((StringBuilder) AbstractC7332o.m15729Q(arrayListM15782l)).append(' ');
                        }
                    }
                    if (!z9) {
                        ((StringBuilder) AbstractC7332o.m15729Q(arrayListM15782l)).append(character.getText());
                    }
                } else if (tag2.equals("WHITESPACE_LINE")) {
                    if (!z9) {
                        ((StringBuilder) AbstractC7332o.m15729Q(arrayListM15782l)).append(' ');
                    }
                } else if (!z9) {
                    ((StringBuilder) AbstractC7332o.m15729Q(arrayListM15782l)).append(character.getText());
                }
                tag = character.getTag();
                length += character.getText().length();
            }
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayListM15782l, 10));
            Iterator it3 = arrayListM15782l.iterator();
            while (it3.hasNext()) {
                String string = ((StringBuilder) it3.next()).toString();
                AbstractC6405j.m14277e(string, "toString(...)");
                arrayList2.add(AbstractC12165o.m21669X(string).toString());
            }
            return arrayList2;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.ImageTranslationEngine$init$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.ImageTranslationEngine$init$1", m18691f = "ImageTranslationEngine.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C22091 extends AbstractC9534h implements Function2 {
        final /* synthetic */ OcrData $ocrData;
        int label;

        /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.ImageTranslationEngine$init$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.ImageTranslationEngine$init$1$1", m18691f = "ImageTranslationEngine.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
            final /* synthetic */ OcrData $ocrData;
            int label;
            final /* synthetic */ ImageTranslationEngine this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ImageTranslationEngine imageTranslationEngine, OcrData ocrData, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = imageTranslationEngine;
                this.$ocrData = ocrData;
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$ocrData, continuation);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                ImageTranslationEngine imageTranslationEngine = this.this$0;
                imageTranslationEngine.detectedLangCountMap = imageTranslationEngine.getTextTranslator().getDetectedLanguageAndCount(OcrData.m5355xad0f4eca(this.$ocrData, null, null, null, 7, null));
                LibLogger.m5344i("ImageTranslationEngine", "detectedLangCountMap: " + this.this$0.detectedLangCountMap);
                return Unit.f28134a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22091(OcrData ocrData, Continuation<? super C22091> continuation) {
            super(2, continuation);
            this.$ocrData = ocrData;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ImageTranslationEngine.this.new C22091(this.$ocrData, continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC0899k0.f3948a), null, null, new AnonymousClass1(ImageTranslationEngine.this, this.$ocrData, null), 3);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Job> continuation) {
            return ((C22091) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    public ImageTranslationEngine(TextTranslator textTranslator) {
        AbstractC6405j.m14278f(textTranslator, "textTranslator");
        this.textTranslator = textTranslator;
        this.needToDownloadLangPack = true;
        this.isCheckImageMinimumSize = true;
        this.supportedSourceLangList = C7339v.f30921a;
        this.excludeEntityText = true;
        this.lastTranslatedText = "";
        this.detectedLangCountMap = C7340w.f30922a;
    }

    private final void logEntityExclusion(TextData textData, List<String> sourceTextList, List<String> entityExcludedSourceTextList) {
        List<EntityData.EntityInfo> entityList;
        EntityData entityData = textData.getEntityData();
        if (entityData == null || (entityList = entityData.getEntityList()) == null) {
            entityList = C7339v.f30921a;
        }
        ArrayList<EntityData.EntityInfo> arrayList = new ArrayList();
        for (Object obj : entityList) {
            EntityData.EntityInfo entityInfo = (EntityData.EntityInfo) obj;
            if (entityInfo.getStartIndex() >= 0 && entityInfo.getEndIndex() > entityInfo.getStartIndex()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        for (EntityData.EntityInfo entityInfo2 : arrayList) {
            arrayList2.add(new C5479h(entityInfo2.getStartIndex(), entityInfo2.getEndIndex(), 1));
        }
        int size = AbstractC7332o.m15712B(arrayList2).size();
        int size2 = sourceTextList.size();
        int size3 = entityList.size();
        Iterator<T> it = sourceTextList.iterator();
        int i11 = 0;
        int length = 0;
        while (it.hasNext()) {
            length += ((String) it.next()).length();
        }
        Iterator<T> it2 = entityExcludedSourceTextList.iterator();
        int length2 = 0;
        while (it2.hasNext()) {
            length2 += ((String) it2.next()).length();
        }
        StringBuilder sbM8502s = AbstractC2834b.m8502s("[Available] source blocks: ", ", entities: ", " (unique spans: ", size2, size3);
        AbstractC6317a.m14178v(sbM8502s, size, "), source length: ", length, " -> ");
        sbM8502s.append(length2);
        sbM8502s.append(" after exclusion");
        LibLogger.m5344i("ImageTranslationEngine", sbM8502s.toString());
        if (Rune.INSTANCE.getSHOW_PRIVACY_LOG_FOR_DEBUG()) {
            int i12 = 0;
            for (Object obj2 : sourceTextList) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    AbstractC7333p.m15785o();
                    throw null;
                }
                LibLogger.m5344i("ImageTranslationEngine", "[Available] ocr[" + i12 + "]: \"" + ((String) obj2) + "\"");
                i12 = i13;
            }
            int i14 = 0;
            for (Object obj3 : entityList) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    AbstractC7333p.m15785o();
                    throw null;
                }
                EntityData.EntityInfo entityInfo3 = (EntityData.EntityInfo) obj3;
                String text = entityInfo3.getText();
                String type = entityInfo3.getType();
                int startIndex = entityInfo3.getStartIndex();
                int endIndex = entityInfo3.getEndIndex();
                StringBuilder sbM8499p = AbstractC2834b.m8499p("[Available] entity[", i14, "]: \"", text, "\" (");
                sbM8499p.append(type);
                sbM8499p.append(ArcCommonLog.TAG_COMMA);
                sbM8499p.append(startIndex);
                sbM8499p.append("..");
                sbM8499p.append(endIndex);
                sbM8499p.append(")");
                LibLogger.m5344i("ImageTranslationEngine", sbM8499p.toString());
                i14 = i15;
            }
            for (Object obj4 : entityExcludedSourceTextList) {
                int i16 = i11 + 1;
                if (i11 < 0) {
                    AbstractC7333p.m15785o();
                    throw null;
                }
                LibLogger.m5344i("ImageTranslationEngine", "[Available] ocrExcludingEntities[" + i11 + "]: \"" + ((String) obj4) + "\"");
                i11 = i16;
            }
        }
    }

    public void cancel() {
        Object obj = this.imageTranslateTask;
        if (obj == null) {
            obj = "null";
        }
        LibLogger.m5344i("ImageTranslationEngine", "cancel imageTranslateTask if any: " + obj);
        Job job = this.imageTranslateTask;
        if (job != null) {
            job.mo2419e(null);
        }
        removeCache();
    }

    public abstract void doImageTranslation(ImageTranslateListener listener);

    public final List<String> getDetectedLanguageList() {
        return AbstractC7332o.m15762v0(this.detectedLangCountMap.keySet());
    }

    public final Job getImageTranslateTask() {
        return this.imageTranslateTask;
    }

    public final String getLastTranslatedText() {
        return this.lastTranslatedText;
    }

    public final String getMostDetectedLanguage() {
        Object obj;
        String str;
        Iterator<T> it = this.detectedLangCountMap.entrySet().iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int iIntValue = ((Number) ((Map.Entry) next).getValue()).intValue();
                do {
                    Object next2 = it.next();
                    int iIntValue2 = ((Number) ((Map.Entry) next2).getValue()).intValue();
                    if (iIntValue < iIntValue2) {
                        next = next2;
                        iIntValue = iIntValue2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        Map.Entry entry = (Map.Entry) obj;
        return (entry == null || (str = (String) entry.getKey()) == null) ? "" : str;
    }

    public final boolean getNeedToDownloadLangPack() {
        return this.needToDownloadLangPack;
    }

    public final OcrData getOcrData() {
        return this.ocrData;
    }

    public final Bitmap getOriginalBitmap() {
        return this.originalBitmap;
    }

    public final Bitmap getRenderedBitmap() {
        return this.renderedBitmap;
    }

    public final List<String> getSupportedSourceLangList() {
        return this.supportedSourceLangList;
    }

    public final TextTranslator getTextTranslator() {
        return this.textTranslator;
    }

    public void init(Bitmap bitmap, OcrData ocrData) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(ocrData, "ocrData");
        LibLogger.m5344i("ImageTranslationEngine", "initialize engine with " + LogUtil.INSTANCE.logString(bitmap) + ArcCommonLog.TAG_COMMA + ocrData.getBlockList().size() + " blocks");
        this.originalBitmap = bitmap.copy(Bitmap.Config.ARGB_8888, false);
        this.ocrData = ocrData;
        try {
            AbstractC0878d0.m2349G(C8703g.f36530a, new C22091(ocrData, null));
        } catch (InterruptedException e2) {
            LibLogger.m5345w("ImageTranslationEngine", "InterruptedException in creating lang count map: " + e2.getMessage());
        } catch (Exception e11) {
            LibLogger.m5345w("ImageTranslationEngine", "Exception in creating lang count map: " + e11.getMessage());
        }
    }

    public final boolean isAutoTranslationMode() {
        return AbstractC6405j.m14274b(this.textTranslator.getSourceLanguage(), "Auto");
    }

    public final boolean isProcessing() {
        Job job = this.imageTranslateTask;
        if (job != null) {
            return !job.mo2411T();
        }
        return false;
    }

    public final boolean isTranslationAvailable(TextData textData, Bitmap bitmap) {
        AbstractC6405j.m14278f(textData, "textData");
        OcrData ocrData = textData.getOcrData();
        if (!Rune.INSTANCE.getSUPPORT_TRANSLATION()) {
            LibLogger.m5345w("ImageTranslationEngine", "[Available] Not support native AI feature");
            return false;
        }
        if (ocrData.getBlockList().isEmpty()) {
            LibLogger.m5345w("ImageTranslationEngine", "[Available] OcrResult empty");
            return false;
        }
        if (bitmap != null) {
            int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
            if (this.isCheckImageMinimumSize && iMin < 350) {
                LibLogger.m5345w("ImageTranslationEngine", "[Available] Image size too small");
                return false;
            }
        }
        List<String> listM5355xad0f4eca = OcrData.m5355xad0f4eca(ocrData, null, null, null, 7, null);
        List<String> blockStringListExcludingEntities = INSTANCE.toBlockStringListExcludingEntities(ocrData, this.excludeEntityText ? textData.getEntityData() : null);
        logEntityExclusion(textData, listM5355xad0f4eca, blockStringListExcludingEntities);
        if (this.textTranslator.isTranslationNeeded(listM5355xad0f4eca, blockStringListExcludingEntities)) {
            return true;
        }
        LibLogger.m5344i("ImageTranslationEngine", "[Available] Translation not needed");
        return false;
    }

    public void release() {
        LibLogger.m5344i("ImageTranslationEngine", "release");
        Job job = this.imageTranslateTask;
        if (job != null) {
            job.mo2419e(null);
        }
        this.imageTranslateTask = null;
        removeCache();
        this.originalBitmap = null;
        this.ocrData = null;
    }

    public final void removeCache() {
        this.renderedBitmap = null;
    }

    public final void setCheckImageMinimumSize(boolean z9) {
        this.isCheckImageMinimumSize = z9;
    }

    public final void setImageTranslateTask(Job job) {
        this.imageTranslateTask = job;
    }

    public final void setLastTranslatedText(String str) {
        AbstractC6405j.m14278f(str, "<set-?>");
        this.lastTranslatedText = str;
    }

    public final void setNeedToDownloadLangPack(boolean z9) {
        this.needToDownloadLangPack = z9;
    }

    public final void setRenderedBitmap(Bitmap bitmap) {
        this.renderedBitmap = bitmap;
    }

    public final void setSourceLanguage(String language) {
        AbstractC6405j.m14278f(language, "language");
        this.textTranslator.setSourceLanguage(language);
    }

    public final void setTargetLanguage(String language) {
        AbstractC6405j.m14278f(language, "language");
        this.textTranslator.setTargetLanguage(language);
    }

    public final void setTranslationThreshold(int minimumCharacterCount, float foreignLanguageRatioThreshold, boolean excludeEntityText) {
        this.excludeEntityText = excludeEntityText;
        this.textTranslator.setTranslationThreshold(minimumCharacterCount, foreignLanguageRatioThreshold);
    }
}
