package com.samsung.android.app.sdk.deepsky.textextraction.languagepack;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.samsung.android.app.sdk.deepsky.textextraction.R$string;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.util.Rune;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.samsung.android.sdk.ocr.service.OCRServiceConstant;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.tasks.Tasks;
import com.samsung.android.sdk.scs.p071ai.AiServices;
import com.samsung.android.sdk.scs.p071ai.language.Configuration;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p021ay.AbstractC0878d0;
import p021ay.C0930u1;
import p405qu.C8703g;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12172v;
import p610zc.C13107k;
import p610zc.C13108l;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0000\u0018\u0000 %2\u00020\u0001:\u0001%B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0007J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007H\u0002J\u0014\u0010\u0013\u001a\u00020\u00142\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007J\u0014\u0010\u0015\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007J\u0016\u0010\u0016\u001a\u00020\u00142\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007H\u0002J\u000e\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0010J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u001a\u001a\u00020\u0010H\u0002J\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u001c\u001a\u00020\u0010J\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0010\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0010H\u0002J\u0010\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0010H\u0002J\u0010\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u0010H\u0002J\u0010\u0010\"\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0010H\u0002J\u000e\u0010#\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0010J\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/LangPackManager;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "translateSupportLangList", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/languagepack/OnDeviceLanguage;", "isInitialized", "Ljava/util/concurrent/atomic/AtomicBoolean;", "init", "", "initTranslateSupportLangList", "initSupportLanguages", OCRServiceConstant.KEY_PARAM_JSON, "", "filterDownloadNeededLangCodes", "onDeviceLangCodes", "isLangPackDownloadNeeded", "", "requestLangPackDownload", "isUnsupportedLangPackExist", "checkSupportOnDevice", "localeLanguage", "getSupportOnDeviceLangList", "langCode", "getInstalledOnDeviceLangList", "onDeviceLangCode", "getAllInstalledOnDeviceLangList", "isSupportedOnDeviceLang", "isInstalledOnDeviceLangPack", "isInstalledPackage", ScpmApiContract.Key.PACKAGE_NAME, "convertOnDeviceLangCodeToLangPackCode", "convertOnDeviceLangCodeToDisplayLangCode", "getDefaultLanguageList", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class LangPackManager {
    private final Context context;
    private final AtomicBoolean isInitialized;
    private List<OnDeviceLanguage> translateSupportLangList;

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.languagepack.LangPackManager$initTranslateSupportLangList$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.languagepack.LangPackManager$initTranslateSupportLangList$1", m18691f = "LangPackManager.kt", m18692l = {58}, m18693m = "invokeSuspend")
    public static final class C21771 extends AbstractC9534h implements Function2 {
        final /* synthetic */ C6415t $configuration;
        final /* synthetic */ Context $context;
        final /* synthetic */ C6415t $supportLangList;
        int label;
        final /* synthetic */ LangPackManager this$0;

        /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.languagepack.LangPackManager$initTranslateSupportLangList$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.languagepack.LangPackManager$initTranslateSupportLangList$1$1", m18691f = "LangPackManager.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
            final /* synthetic */ C6415t $configuration;
            final /* synthetic */ Context $context;
            final /* synthetic */ C6415t $supportLangList;
            int label;
            final /* synthetic */ LangPackManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(C6415t c6415t, Context context, C6415t c6415t2, LangPackManager langPackManager, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$configuration = c6415t;
                this.$context = context;
                this.$supportLangList = c6415t2;
                this.this$0 = langPackManager;
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$configuration, this.$context, this.$supportLangList, this.this$0, continuation);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) throws ExecutionException, InterruptedException {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                this.$configuration.f28155a = AiServices.getConfiguration(this.$context);
                Configuration configuration = (Configuration) this.$configuration.f28155a;
                if (configuration == null) {
                    return null;
                }
                C6415t c6415t = this.$supportLangList;
                LangPackManager langPackManager = this.this$0;
                Task<String> translateSupportLanguage = configuration.getTranslateSupportLanguage();
                long jCurrentTimeMillis = System.currentTimeMillis();
                Tasks.await(translateSupportLanguage);
                if (translateSupportLanguage.isSuccessful()) {
                    String result = translateSupportLanguage.getResult();
                    if (result != null) {
                        c6415t.f28155a = langPackManager.initSupportLanguages(result);
                    }
                    LibLogger.m5344i("LangPackManager", "getTranslateSupportLanguage took " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                }
                return Unit.f28134a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21771(C6415t c6415t, Context context, C6415t c6415t2, LangPackManager langPackManager, Continuation<? super C21771> continuation) {
            super(2, continuation);
            this.$configuration = c6415t;
            this.$context = context;
            this.$supportLangList = c6415t2;
            this.this$0 = langPackManager;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C21771(this.$configuration, this.$context, this.$supportLangList, this.this$0, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x005b A[PHI: r0 r10
          0x005b: PHI (r0v4 java.lang.Integer) = (r0v3 java.lang.Integer), (r0v8 java.lang.Integer) binds: [B:25:0x0059, B:29:0x0070] A[DONT_GENERATE, DONT_INLINE]
          0x005b: PHI (r10v5 com.samsung.android.sdk.scs.ai.language.Configuration) = 
          (r10v4 com.samsung.android.sdk.scs.ai.language.Configuration)
          (r10v9 com.samsung.android.sdk.scs.ai.language.Configuration)
         binds: [B:25:0x0059, B:29:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v16, types: [com.samsung.android.sdk.scs.ai.language.Configuration] */
        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            Integer num;
            Configuration configuration;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.label;
            try {
                try {
                    if (i11 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$configuration, this.$context, this.$supportLangList, this.this$0, null);
                        this.label = 1;
                        obj = AbstractC0878d0.m2356N(2000L, anonymousClass1, this);
                        if (obj == enumC9174a) {
                            return enumC9174a;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                    }
                    this = (Configuration) this.$configuration.f28155a;
                    if (this != 0) {
                        this.release();
                    }
                    return obj;
                } catch (C0930u1 e2) {
                    num = new Integer(LibLogger.m5343e("LangPackManager", "getTranslateSupportLanguage timeout", e2));
                    configuration = (Configuration) this.$configuration.f28155a;
                    if (configuration != null) {
                        configuration.release();
                    }
                    return num;
                } catch (Exception e11) {
                    num = new Integer(LibLogger.m5343e("LangPackManager", "getTranslateSupportLanguage failed", e11));
                    configuration = (Configuration) this.$configuration.f28155a;
                    if (configuration != null) {
                        configuration.release();
                    }
                    return num;
                }
            } catch (Throwable th2) {
                Configuration configuration2 = (Configuration) this.$configuration.f28155a;
                if (configuration2 == null) {
                    throw th2;
                }
                configuration2.release();
                throw th2;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<Object> continuation) {
            return ((C21771) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    public LangPackManager(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
        this.translateSupportLangList = getDefaultLanguageList();
        this.isInitialized = new AtomicBoolean(false);
    }

    private final String convertOnDeviceLangCodeToLangPackCode(String onDeviceLangCode) {
        List<OnDeviceLanguage> supportOnDeviceLangList = getSupportOnDeviceLangList(onDeviceLangCode);
        if (supportOnDeviceLangList.isEmpty()) {
            LibLogger.m5345w("LangPackManager", "no matching LangPackCode for " + onDeviceLangCode);
            return "";
        }
        OnDeviceLanguage onDeviceLanguage = (OnDeviceLanguage) AbstractC7332o.m15720H(supportOnDeviceLangList);
        LibLogger.m5341d("LangPackManager", "convert from " + onDeviceLanguage.getCode() + " to " + onDeviceLanguage.getLangPackCode());
        return onDeviceLanguage.getLangPackCode();
    }

    private final List<String> filterDownloadNeededLangCodes(List<String> onDeviceLangCodes) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : onDeviceLangCodes) {
            String str = (String) obj;
            if (str.length() > 0 && !AbstractC6405j.m14274b(str, "en") && !isInstalledOnDeviceLangPack(str)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final List<OnDeviceLanguage> getDefaultLanguageList() {
        return AbstractC7333p.m15780j(OnDeviceLanguage.INSTANCE.getEN(), new OnDeviceLanguage("de", "de-DE", "de", null, false, "com.samsung.android.nmt.apps.t2t.languagepack.ende", 24, null), new OnDeviceLanguage("es", "es-ES", null, null, false, "com.samsung.android.nmt.apps.t2t.languagepack.enes", 28, null), new OnDeviceLanguage("esmx", "es-MX", null, null, false, "com.samsung.android.nmt.apps.t2t.languagepack.enesmx", 28, null), new OnDeviceLanguage("esus", "es-US", null, null, false, "com.samsung.android.nmt.apps.t2t.languagepack.enesus", 28, null), new OnDeviceLanguage("fr", "fr-FR", "fr", null, false, "com.samsung.android.nmt.apps.t2t.languagepack.enfr", 24, null), new OnDeviceLanguage("frca", "fr-CA", "fr-CA", null, false, "com.samsung.android.nmt.apps.t2t.languagepack.enfrca", 24, null), new OnDeviceLanguage("hi", "hi-IN", "hi", null, false, "com.samsung.android.nmt.apps.t2t.languagepack.enhi", 24, null), new OnDeviceLanguage("id", "id-ID", "id", null, false, "com.samsung.android.nmt.apps.t2t.languagepack.enid", 24, null), new OnDeviceLanguage("it", "it-IT", "it", null, false, "com.samsung.android.nmt.apps.t2t.languagepack.enit", 24, null), new OnDeviceLanguage("ja", "ja-JP", "ja", null, false, "com.samsung.android.nmt.apps.t2t.languagepack.enja", 24, null), new OnDeviceLanguage("ko", "ko-KR", "ko", null, false, "com.samsung.android.nmt.apps.t2t.languagepack.enko", 24, null), new OnDeviceLanguage("pl", "pl-PL", "pl", null, false, "com.samsung.android.nmt.apps.t2t.languagepack.enpl", 24, null), new OnDeviceLanguage("ptbr", "pt-BR", "pt", null, false, "com.samsung.android.nmt.apps.t2t.languagepack.enptbr", 24, null), new OnDeviceLanguage("ru", "ru-RU", "ru", null, false, "com.samsung.android.nmt.apps.t2t.languagepack.enru", 24, null), new OnDeviceLanguage("th", "th-TH", "th", null, false, "com.samsung.android.nmt.apps.t2t.languagepack.enth", 24, null), new OnDeviceLanguage("vi", "vi-VN", "vi", null, false, "com.samsung.android.nmt.apps.t2t.languagepack.envi", 24, null), new OnDeviceLanguage("zh", "zh-CN", "zh", null, false, "com.samsung.android.nmt.apps.t2t.languagepack.enzh", 24, null), new OnDeviceLanguage("ar", "ar-AE", "ar", null, false, "com.samsung.android.nmt.apps.t2t.languagepack.enar", 24, null), new OnDeviceLanguage("zhhk", "zh-HK", "zh-HK", null, false, "com.samsung.android.nmt.apps.t2t.languagepack.enzhhk", 24, null));
    }

    private final List<OnDeviceLanguage> getSupportOnDeviceLangList(String langCode) {
        if (this.translateSupportLangList.isEmpty()) {
            LibLogger.m5345w("LangPackManager", "translateSupportLangList is empty");
            return C7339v.f30921a;
        }
        ArrayList arrayList = new ArrayList();
        if (AbstractC12172v.m21694o(langCode, "zh", false)) {
            for (OnDeviceLanguage onDeviceLanguage : this.translateSupportLangList) {
                if (AbstractC6405j.m14274b(onDeviceLanguage.getCode(), langCode)) {
                    arrayList.add(onDeviceLanguage);
                }
            }
        } else if (langCode.length() >= 2) {
            String strSubstring = langCode.substring(0, 2);
            AbstractC6405j.m14277e(strSubstring, "substring(...)");
            for (OnDeviceLanguage onDeviceLanguage2 : this.translateSupportLangList) {
                if (AbstractC12172v.m21694o(onDeviceLanguage2.getCode(), strSubstring, false)) {
                    arrayList.add(onDeviceLanguage2);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<OnDeviceLanguage> initSupportLanguages(String json) {
        if (json.length() == 0) {
            LibLogger.m5345w("LangPackManager", "SCS returns empty list, so use default list");
            return getDefaultLanguageList();
        }
        List<ScsLanguageInfo.SupportLanguage> supportLanguages = ((ScsLanguageInfo) new C13107k(new C13108l()).m22571d(json, ScsLanguageInfo.class)).getLanguageInfo().getSupportLanguages();
        ArrayList arrayList = new ArrayList();
        for (Object obj : supportLanguages) {
            if (((ScsLanguageInfo.SupportLanguage) obj).getSupportOnDevice()) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList<ScsLanguageInfo.SupportLanguage> arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (hashSet.add(((ScsLanguageInfo.SupportLanguage) obj2).getOnDeviceLangCode())) {
                arrayList2.add(obj2);
            }
        }
        int i11 = 0;
        int i12 = 0;
        for (Object obj3 : arrayList2) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            LibLogger.m5341d("LangPackManager", "supportLanguages[SCS " + i12 + "]: " + ((ScsLanguageInfo.SupportLanguage) obj3));
            i12 = i13;
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
        for (ScsLanguageInfo.SupportLanguage supportLanguage : arrayList2) {
            arrayList3.add(new OnDeviceLanguage(supportLanguage.getOnDeviceLangCode(), supportLanguage.getLangPackCode(), supportLanguage.getDisplayLangCode(), null, false, supportLanguage.getPackageName(), 24, null));
        }
        LibLogger.m5344i("LangPackManager", "translate support language size: " + arrayList3.size());
        for (Object obj4 : arrayList3) {
            int i14 = i11 + 1;
            if (i11 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            LibLogger.m5344i("LangPackManager", "supportLanguages[" + i11 + "]: " + ((OnDeviceLanguage) obj4));
            i11 = i14;
        }
        return arrayList3;
    }

    private final List<OnDeviceLanguage> initTranslateSupportLangList(Context context) throws Throwable {
        C6415t c6415t = new C6415t();
        c6415t.f28155a = getDefaultLanguageList();
        AbstractC0878d0.m2349G(C8703g.f36530a, new C21771(new C6415t(), context, c6415t, this, null));
        return (List) c6415t.f28155a;
    }

    private final boolean isInstalledOnDeviceLangPack(String onDeviceLangCode) {
        List<OnDeviceLanguage> supportOnDeviceLangList = getSupportOnDeviceLangList(onDeviceLangCode);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(supportOnDeviceLangList, 10));
        Iterator<T> it = supportOnDeviceLangList.iterator();
        while (it.hasNext()) {
            arrayList.add(((OnDeviceLanguage) it.next()).getPackageName());
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (isInstalledPackage((String) it2.next())) {
                return true;
            }
        }
        return false;
    }

    private final boolean isInstalledPackage(String packageName) {
        try {
            this.context.getPackageManager().getPackageInfo(packageName, 0);
            LibLogger.m5341d("LangPackManager", "isInstalledPackage already installed package: " + packageName);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            LibLogger.m5341d("LangPackManager", "isInstalledPackage not installed package: " + packageName);
            return false;
        }
    }

    private final boolean isSupportedOnDeviceLang(String onDeviceLangCode) {
        if (!getSupportOnDeviceLangList(onDeviceLangCode).isEmpty()) {
            return true;
        }
        LibLogger.m5345w("LangPackManager", "no matching onDeviceLangCode for " + onDeviceLangCode);
        return false;
    }

    private final boolean isUnsupportedLangPackExist(List<String> onDeviceLangCodes) {
        for (String str : onDeviceLangCodes) {
            if (!isSupportedOnDeviceLang(str)) {
                LibLogger.m5341d("LangPackManager", "unsupported : " + str);
                return true;
            }
        }
        return false;
    }

    public final boolean checkSupportOnDevice(String localeLanguage) {
        AbstractC6405j.m14278f(localeLanguage, "localeLanguage");
        boolean zIsSupportedOnDeviceLang = isSupportedOnDeviceLang(localeLanguage);
        LibLogger.m5341d("LangPackManager", "checkSupportOnDevice " + localeLanguage + " " + zIsSupportedOnDeviceLang);
        return zIsSupportedOnDeviceLang;
    }

    public final String convertOnDeviceLangCodeToDisplayLangCode(String onDeviceLangCode) {
        Object next;
        AbstractC6405j.m14278f(onDeviceLangCode, "onDeviceLangCode");
        List<OnDeviceLanguage> supportOnDeviceLangList = getSupportOnDeviceLangList(onDeviceLangCode);
        if (supportOnDeviceLangList.isEmpty()) {
            LibLogger.m5345w("LangPackManager", "no matching LangPackCode for ".concat(onDeviceLangCode));
            return "";
        }
        Iterator<T> it = supportOnDeviceLangList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC6405j.m14274b(((OnDeviceLanguage) next).getCode(), onDeviceLangCode));
        OnDeviceLanguage onDeviceLanguage = (OnDeviceLanguage) next;
        if (onDeviceLanguage == null) {
            onDeviceLanguage = (OnDeviceLanguage) AbstractC7332o.m15720H(supportOnDeviceLangList);
        }
        LibLogger.m5341d("LangPackManager", "convert from " + onDeviceLanguage.getCode() + " to " + onDeviceLanguage.getLangPackCode());
        return onDeviceLanguage.getDisplayLangCode();
    }

    public final List<OnDeviceLanguage> getAllInstalledOnDeviceLangList() {
        ArrayList arrayList = new ArrayList();
        for (OnDeviceLanguage onDeviceLanguage : this.translateSupportLangList) {
            String packageName = onDeviceLanguage.getPackageName();
            if (packageName.length() == 0) {
                arrayList.add(onDeviceLanguage);
            } else if (isInstalledPackage(packageName)) {
                arrayList.add(onDeviceLanguage);
            }
        }
        return arrayList;
    }

    public final List<OnDeviceLanguage> getInstalledOnDeviceLangList(String onDeviceLangCode) {
        AbstractC6405j.m14278f(onDeviceLangCode, "onDeviceLangCode");
        ArrayList arrayList = new ArrayList();
        for (OnDeviceLanguage onDeviceLanguage : getSupportOnDeviceLangList(onDeviceLangCode)) {
            String packageName = onDeviceLanguage.getPackageName();
            if (packageName.length() > 0 && isInstalledPackage(packageName)) {
                arrayList.add(onDeviceLanguage);
            }
        }
        return arrayList;
    }

    public final void init() {
        if (this.isInitialized.get()) {
            return;
        }
        LibLogger.m5344i("LangPackManager", "initialize LangPackManager");
        this.translateSupportLangList = initTranslateSupportLangList(this.context);
        this.isInitialized.compareAndSet(false, true);
    }

    public final boolean isLangPackDownloadNeeded(List<String> onDeviceLangCodes) {
        AbstractC6405j.m14278f(onDeviceLangCodes, "onDeviceLangCodes");
        LibLogger.m5344i("LangPackManager", "lang pack check = " + onDeviceLangCodes);
        List<String> listFilterDownloadNeededLangCodes = filterDownloadNeededLangCodes(onDeviceLangCodes);
        if (isUnsupportedLangPackExist(listFilterDownloadNeededLangCodes)) {
            LibLogger.m5345w("LangPackManager", "unsupported lang pack exists, request download skip");
            return false;
        }
        Iterator<String> it = listFilterDownloadNeededLangCodes.iterator();
        while (it.hasNext()) {
            LibLogger.m5341d("LangPackManager", "(valid) installable : " + it.next());
        }
        return !listFilterDownloadNeededLangCodes.isEmpty();
    }

    public final void requestLangPackDownload(List<String> onDeviceLangCodes) {
        AbstractC6405j.m14278f(onDeviceLangCodes, "onDeviceLangCodes");
        if (Rune.INSTANCE.getSUPPORT_DISABLED_MENU_K05()) {
            LibLogger.m5345w("LangPackManager", "requestLangPackDownload blocked on K05");
            return;
        }
        List<String> listFilterDownloadNeededLangCodes = filterDownloadNeededLangCodes(onDeviceLangCodes);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listFilterDownloadNeededLangCodes, 10));
        Iterator<T> it = listFilterDownloadNeededLangCodes.iterator();
        while (it.hasNext()) {
            arrayList.add(convertOnDeviceLangCodeToLangPackCode((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!AbstractC6405j.m14274b((String) obj, "")) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            LibLogger.m5345w("LangPackManager", "downloadList is empty, startActivity skipped");
            return;
        }
        String strJoin = TextUtils.join(",", arrayList2);
        LibLogger.m5344i("LangPackManager", "downloadList " + strJoin);
        Context context = this.context;
        Intent intent = new Intent("com.samsung.android.settings.action.REQUEST_LANGUAGE_PACK_DOWNLOAD");
        intent.putExtra("package", this.context.getPackageName());
        intent.putExtra("function", this.context.getString(R$string.translate));
        intent.putExtra("locale", strJoin);
        context.startActivity(intent);
        LibLogger.m5344i("LangPackManager", "requested LanguagePackDownload");
    }
}
