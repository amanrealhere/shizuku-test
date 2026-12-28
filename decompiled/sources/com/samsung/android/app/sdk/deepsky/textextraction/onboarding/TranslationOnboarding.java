package com.samsung.android.app.sdk.deepsky.textextraction.onboarding;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.SamsungAccountLauncher;
import com.samsung.android.app.sdk.deepsky.textextraction.util.Rune;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import java.time.LocalDate;
import java.time.Period;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12165o;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0082@¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u001dJD\u0010!\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0086@¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/TranslationOnboarding;", "", "<init>", "()V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount;", "samsungAccount", "", "appName", "Lkotlin/Function1;", "", "", "onWaiting", "confirmParentIfRequired", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/time/LocalDate;", "getBirthdayWhenSynced", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", TextConst.KEY_PARAM_COUNTRY, "birthday", "isKoreanChild", "(Ljava/lang/String;Ljava/time/LocalDate;)Z", "isChildUnder14", "(Ljava/time/LocalDate;)Z", "Landroid/content/Context;", "context", "Landroid/app/Activity;", "findActivity", "(Landroid/content/Context;)Landroid/app/Activity;", "isRequired", "()Z", "clientId", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/SamsungAccountLauncher;", "launcher", "run", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/SamsungAccountLauncher;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TranslationOnboarding {
    public static final TranslationOnboarding INSTANCE = new TranslationOnboarding();

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.onboarding.TranslationOnboarding$confirmParentIfRequired$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.onboarding.TranslationOnboarding", m18691f = "TranslationOnboarding.kt", m18692l = {119, 129}, m18693m = "confirmParentIfRequired")
    public static final class C21801 extends AbstractC9529c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C21801(Continuation<? super C21801> continuation) {
            super(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TranslationOnboarding.this.confirmParentIfRequired(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.onboarding.TranslationOnboarding$getBirthdayWhenSynced$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.onboarding.TranslationOnboarding", m18691f = "TranslationOnboarding.kt", m18692l = {163, LlmServiceConst.Error.Code.DEVICE_WATCH_DATA_LAYER_ERROR}, m18693m = "getBirthdayWhenSynced")
    public static final class C21811 extends AbstractC9529c {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C21811(Continuation<? super C21811> continuation) {
            super(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TranslationOnboarding.this.getBirthdayWhenSynced(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.onboarding.TranslationOnboarding$run$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.onboarding.TranslationOnboarding", m18691f = "TranslationOnboarding.kt", m18692l = {65, 88, MOCRLang.NEPALI}, m18693m = "run")
    public static final class C21821 extends AbstractC9529c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C21821(Continuation<? super C21821> continuation) {
            super(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TranslationOnboarding.this.run(null, null, null, null, null, this);
        }
    }

    private TranslationOnboarding() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x00a6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00d6, please report this as an issue */
    public final Object confirmParentIfRequired(SamsungAccount samsungAccount, String str, Function1 function1, Continuation<? super Boolean> continuation) throws Throwable {
        C21801 c21801;
        SamsungAccount samsungAccount2;
        LocalDate localDate;
        String accountCountry;
        if (continuation instanceof C21801) {
            c21801 = (C21801) continuation;
            int i11 = c21801.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c21801.label = i11 - Integer.MIN_VALUE;
            } else {
                c21801 = new C21801(continuation);
            }
        } else {
            c21801 = new C21801(continuation);
        }
        Object birthdayWhenSynced = c21801.result;
        Object obj = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c21801.label;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(birthdayWhenSynced);
            if (!samsungAccount.isFamilyServiceSupported()) {
                LibLogger.m5344i("TranslationOnboarding", "family service is not supported, the family organizer is not asked");
                return Boolean.TRUE;
            }
            c21801.L$0 = samsungAccount;
            c21801.L$1 = str;
            c21801.label = 1;
            birthdayWhenSynced = getBirthdayWhenSynced(samsungAccount, function1, c21801);
            if (birthdayWhenSynced != obj) {
            }
            return obj;
        }
        if (i12 == 1) {
            str = (String) c21801.L$1;
            samsungAccount = (SamsungAccount) c21801.L$0;
            AbstractC11267qe.m20542b(birthdayWhenSynced);
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            localDate = (LocalDate) c21801.L$1;
            samsungAccount2 = (SamsungAccount) c21801.L$0;
            AbstractC11267qe.m20542b(birthdayWhenSynced);
        }
        if (!((Boolean) birthdayWhenSynced).booleanValue()) {
            LibLogger.m5344i("TranslationOnboarding", "family organizer did not allow, or the confirmation failed");
            return Boolean.FALSE;
        }
        LibLogger.m5344i("TranslationOnboarding", "family organizer allowed");
        accountCountry = samsungAccount2.getAccountCountry();
        LibLogger.m5344i("TranslationOnboarding", "country: " + accountCountry + ", korean account: " + AbstractC6405j.m14274b(accountCountry, "KOR"));
        if (Rune.INSTANCE.getSHOW_PRIVACY_LOG_FOR_DEBUG()) {
            LibLogger.m5344i("TranslationOnboarding", "birthday: " + localDate);
        }
        if (isKoreanChild(accountCountry, localDate)) {
            LibLogger.m5345w("TranslationOnboarding", "LMS notification to the parent device is required for a Korean account, but it is not sent");
        }
        return Boolean.TRUE;
        LocalDate localDate2 = (LocalDate) birthdayWhenSynced;
        if (localDate2 == null) {
            LibLogger.m5345w("TranslationOnboarding", "translation is not allowed: the birthday is not available to check a child account");
            return Boolean.FALSE;
        }
        if (!isChildUnder14(localDate2)) {
            LibLogger.m5344i("TranslationOnboarding", "account is 14 or older, the family organizer is not asked");
            return Boolean.TRUE;
        }
        LibLogger.m5344i("TranslationOnboarding", "account is under 14, ask the family organizer");
        c21801.L$0 = samsungAccount;
        c21801.L$1 = localDate2;
        c21801.label = 2;
        birthdayWhenSynced = samsungAccount.confirmFamilyOrganizerPassword(str, c21801);
        if (birthdayWhenSynced != obj) {
            samsungAccount2 = samsungAccount;
            localDate = localDate2;
            if (!((Boolean) birthdayWhenSynced).booleanValue()) {
                LibLogger.m5344i("TranslationOnboarding", "family organizer did not allow, or the confirmation failed");
                return Boolean.FALSE;
            }
            LibLogger.m5344i("TranslationOnboarding", "family organizer allowed");
            accountCountry = samsungAccount2.getAccountCountry();
            LibLogger.m5344i("TranslationOnboarding", "country: " + accountCountry + ", korean account: " + AbstractC6405j.m14274b(accountCountry, "KOR"));
            if (Rune.INSTANCE.getSHOW_PRIVACY_LOG_FOR_DEBUG()) {
                LibLogger.m5344i("TranslationOnboarding", "birthday: " + localDate);
            }
            if (isKoreanChild(accountCountry, localDate)) {
                LibLogger.m5345w("TranslationOnboarding", "LMS notification to the parent device is required for a Korean account, but it is not sent");
            }
            return Boolean.TRUE;
        }
        return obj;
    }

    private final Activity findActivity(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:30:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x009f A[Catch: all -> 0x0043, TRY_ENTER, TryCatch #0 {all -> 0x0043, blocks: (B:13:0x0039, B:58:0x011e, B:27:0x0093, B:31:0x009f, B:32:0x00b6, B:36:0x00c4, B:41:0x00d4, B:45:0x00e2, B:50:0x00ff, B:55:0x010d, B:59:0x0126, B:60:0x012c, B:20:0x005b), top: B:66:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00be  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c4 A[Catch: all -> 0x0043, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0043, blocks: (B:13:0x0039, B:58:0x011e, B:27:0x0093, B:31:0x009f, B:32:0x00b6, B:36:0x00c4, B:41:0x00d4, B:45:0x00e2, B:50:0x00ff, B:55:0x010d, B:59:0x0126, B:60:0x012c, B:20:0x005b), top: B:66:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00d4 A[Catch: all -> 0x0043, TRY_ENTER, TryCatch #0 {all -> 0x0043, blocks: (B:13:0x0039, B:58:0x011e, B:27:0x0093, B:31:0x009f, B:32:0x00b6, B:36:0x00c4, B:41:0x00d4, B:45:0x00e2, B:50:0x00ff, B:55:0x010d, B:59:0x0126, B:60:0x012c, B:20:0x005b), top: B:66:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e2 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:13:0x0039, B:58:0x011e, B:27:0x0093, B:31:0x009f, B:32:0x00b6, B:36:0x00c4, B:41:0x00d4, B:45:0x00e2, B:50:0x00ff, B:55:0x010d, B:59:0x0126, B:60:0x012c, B:20:0x005b), top: B:66:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ff A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #0 {all -> 0x0043, blocks: (B:13:0x0039, B:58:0x011e, B:27:0x0093, B:31:0x009f, B:32:0x00b6, B:36:0x00c4, B:41:0x00d4, B:45:0x00e2, B:50:0x00ff, B:55:0x010d, B:59:0x0126, B:60:0x012c, B:20:0x005b), top: B:66:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0126 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:13:0x0039, B:58:0x011e, B:27:0x0093, B:31:0x009f, B:32:0x00b6, B:36:0x00c4, B:41:0x00d4, B:45:0x00e2, B:50:0x00ff, B:55:0x010d, B:59:0x0126, B:60:0x012c, B:20:0x005b), top: B:66:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0132  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x011b, code lost:
    
        if (p021ay.AbstractC0878d0.m2373o(1000, r1) == r2) goto L57;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:31:0x009f, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:45:0x00e2, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x011b -> B:14:0x003c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getBirthdayWhenSynced(SamsungAccount samsungAccount, Function1 function1, Continuation<? super LocalDate> continuation) throws Throwable {
        C21811 c21811;
        Function1 function2;
        C21811 c21812;
        long j11;
        Function1 function3;
        int i11;
        SamsungAccount samsungAccount2;
        SamsungAccount samsungAccount3;
        long j12;
        int i12;
        SamsungAccount.BirthdayResult birthdayResult;
        Object objM2355M;
        if (continuation instanceof C21811) {
            c21811 = (C21811) continuation;
            int i13 = c21811.label;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c21811.label = i13 - Integer.MIN_VALUE;
            } else {
                c21811 = new C21811(continuation);
            }
        } else {
            c21811 = new C21811(continuation);
        }
        Object obj = c21811.result;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i14 = c21811.label;
        int i15 = 1;
        try {
            try {
                if (i14 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    c21812 = c21811;
                    j11 = 0;
                    function3 = function1;
                    i11 = 0;
                    samsungAccount2 = samsungAccount;
                    C6237f c6237f = AbstractC0899k0.f3948a;
                    ExecutorC6236e executorC6236e = ExecutorC6236e.f27668c;
                    TranslationOnboarding$getBirthdayWhenSynced$result$1 translationOnboarding$getBirthdayWhenSynced$result$1 = new TranslationOnboarding$getBirthdayWhenSynced$result$1(samsungAccount2, null);
                    c21812.L$0 = samsungAccount2;
                    c21812.L$1 = function3;
                    c21812.J$0 = j11;
                    c21812.I$0 = i11;
                    c21812.label = 1;
                    objM2355M = AbstractC0878d0.m2355M(executorC6236e, translationOnboarding$getBirthdayWhenSynced$result$1, c21812);
                    if (objM2355M != enumC9174a) {
                        samsungAccount3 = samsungAccount2;
                        obj = objM2355M;
                        function2 = function3;
                        c21811 = c21812;
                        i12 = i11;
                        j12 = j11;
                        birthdayResult = (SamsungAccount.BirthdayResult) obj;
                        if (birthdayResult instanceof SamsungAccount.BirthdayResult.Available) {
                            if (i12 != 0) {
                                LibLogger.m5344i("TranslationOnboarding", "profile is synced after " + j12 + " ms");
                            }
                            LocalDate birthday = ((SamsungAccount.BirthdayResult.Available) birthdayResult).getBirthday();
                            if (i12 != 0) {
                                function2.invoke(Boolean.FALSE);
                            }
                            return birthday;
                        }
                        if (AbstractC6405j.m14274b(birthdayResult, SamsungAccount.BirthdayResult.Unavailable.INSTANCE)) {
                            if (i12 != 0) {
                            }
                            return null;
                        }
                        if (!AbstractC6405j.m14274b(birthdayResult, SamsungAccount.BirthdayResult.NotReady.INSTANCE)) {
                            throw new C0436e0(7);
                        }
                        if (j12 < 10000) {
                            if (i12 == 0) {
                                LibLogger.m5344i("TranslationOnboarding", "profile is not ready, wait until it is synced after the sign-in");
                                function2.invoke(Boolean.TRUE);
                                i12 = 1;
                            }
                            c21811.L$0 = samsungAccount3;
                            c21811.L$1 = function2;
                            c21811.J$0 = j12;
                            c21811.I$0 = i12;
                            c21811.label = 2;
                        } else {
                            LibLogger.m5345w("TranslationOnboarding", "profile is not synced in " + j12 + " ms");
                            if (i12 == 0) {
                                return null;
                            }
                        }
                        function2.invoke(Boolean.FALSE);
                        return null;
                    }
                    return enumC9174a;
                }
                if (i14 == 1) {
                    i12 = c21811.I$0;
                    j12 = c21811.J$0;
                    function2 = (Function1) c21811.L$1;
                    samsungAccount3 = (SamsungAccount) c21811.L$0;
                    AbstractC11267qe.m20542b(obj);
                    birthdayResult = (SamsungAccount.BirthdayResult) obj;
                    if (birthdayResult instanceof SamsungAccount.BirthdayResult.Available) {
                        if (i12 != 0) {
                            LibLogger.m5344i("TranslationOnboarding", "profile is synced after " + j12 + " ms");
                        }
                        LocalDate birthday2 = ((SamsungAccount.BirthdayResult.Available) birthdayResult).getBirthday();
                        if (i12 != 0) {
                            function2.invoke(Boolean.FALSE);
                        }
                        return birthday2;
                    }
                    if (AbstractC6405j.m14274b(birthdayResult, SamsungAccount.BirthdayResult.Unavailable.INSTANCE)) {
                        if (i12 != 0) {
                        }
                        return null;
                    }
                    if (!AbstractC6405j.m14274b(birthdayResult, SamsungAccount.BirthdayResult.NotReady.INSTANCE)) {
                        throw new C0436e0(7);
                    }
                    if (j12 < 10000) {
                        if (i12 == 0) {
                            try {
                                LibLogger.m5344i("TranslationOnboarding", "profile is not ready, wait until it is synced after the sign-in");
                                function2.invoke(Boolean.TRUE);
                                i12 = 1;
                            } catch (Throwable th2) {
                                th = th2;
                                if (i15 != 0) {
                                    function2.invoke(Boolean.FALSE);
                                }
                                throw th;
                            }
                        }
                        c21811.L$0 = samsungAccount3;
                        c21811.L$1 = function2;
                        c21811.J$0 = j12;
                        c21811.I$0 = i12;
                        c21811.label = 2;
                    } else {
                        LibLogger.m5345w("TranslationOnboarding", "profile is not synced in " + j12 + " ms");
                        if (i12 == 0) {
                            return null;
                        }
                    }
                    function2.invoke(Boolean.FALSE);
                    return null;
                }
                if (i14 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i12 = c21811.I$0;
                j12 = c21811.J$0;
                function2 = (Function1) c21811.L$1;
                samsungAccount3 = (SamsungAccount) c21811.L$0;
                AbstractC11267qe.m20542b(obj);
                int i16 = i12;
                c21812 = c21811;
                function3 = function2;
                samsungAccount2 = samsungAccount3;
                long j13 = j12 + 1000;
                i11 = i16;
                j11 = j13;
                C6237f c6237f2 = AbstractC0899k0.f3948a;
                ExecutorC6236e executorC6236e2 = ExecutorC6236e.f27668c;
                TranslationOnboarding$getBirthdayWhenSynced$result$1 translationOnboarding$getBirthdayWhenSynced$result$2 = new TranslationOnboarding$getBirthdayWhenSynced$result$1(samsungAccount2, null);
                c21812.L$0 = samsungAccount2;
                c21812.L$1 = function3;
                c21812.J$0 = j11;
                c21812.I$0 = i11;
                c21812.label = 1;
                objM2355M = AbstractC0878d0.m2355M(executorC6236e2, translationOnboarding$getBirthdayWhenSynced$result$2, c21812);
                if (objM2355M != enumC9174a) {
                    samsungAccount3 = samsungAccount2;
                    obj = objM2355M;
                    function2 = function3;
                    c21811 = c21812;
                    i12 = i11;
                    j12 = j11;
                    birthdayResult = (SamsungAccount.BirthdayResult) obj;
                    if (birthdayResult instanceof SamsungAccount.BirthdayResult.Available) {
                        if (i12 != 0) {
                            LibLogger.m5344i("TranslationOnboarding", "profile is synced after " + j12 + " ms");
                        }
                        LocalDate birthday3 = ((SamsungAccount.BirthdayResult.Available) birthdayResult).getBirthday();
                        if (i12 != 0) {
                            function2.invoke(Boolean.FALSE);
                        }
                        return birthday3;
                    }
                    if (AbstractC6405j.m14274b(birthdayResult, SamsungAccount.BirthdayResult.Unavailable.INSTANCE)) {
                        if (i12 != 0) {
                        }
                        return null;
                    }
                    if (!AbstractC6405j.m14274b(birthdayResult, SamsungAccount.BirthdayResult.NotReady.INSTANCE)) {
                        throw new C0436e0(7);
                    }
                    if (j12 < 10000) {
                        if (i12 == 0) {
                            LibLogger.m5344i("TranslationOnboarding", "profile is not ready, wait until it is synced after the sign-in");
                            function2.invoke(Boolean.TRUE);
                            i12 = 1;
                        }
                        c21811.L$0 = samsungAccount3;
                        c21811.L$1 = function2;
                        c21811.J$0 = j12;
                        c21811.I$0 = i12;
                        c21811.label = 2;
                    } else {
                        LibLogger.m5345w("TranslationOnboarding", "profile is not synced in " + j12 + " ms");
                        if (i12 == 0) {
                            return null;
                        }
                    }
                    function2.invoke(Boolean.FALSE);
                    return null;
                }
                return enumC9174a;
            } catch (Throwable th3) {
                th = th3;
                function2 = function3;
                i15 = i11;
                if (i15 != 0) {
                    function2.invoke(Boolean.FALSE);
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            i15 = i14;
        }
    }

    private final boolean isChildUnder14(LocalDate birthday) {
        return Period.between(birthday, LocalDate.now()).getYears() < 14;
    }

    private final boolean isKoreanChild(String country, LocalDate birthday) {
        return AbstractC6405j.m14274b(country, "KOR") && isChildUnder14(birthday);
    }

    public final boolean isRequired() {
        Rune rune = Rune.INSTANCE;
        boolean z9 = rune.getIS_CHINA_DEVICE() || rune.getFORCE_ONBOARDING_FOR_DEBUG();
        LibLogger.m5344i("TranslationOnboarding", "onboarding is required: " + z9 + ", country: " + rune.getCOUNTRY_CODE() + ", forced: " + rune.getFORCE_ONBOARDING_FOR_DEBUG());
        return z9;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0103  */
    /* JADX WARN: Code duplicated, block: B:40:0x0106  */
    /* JADX WARN: Code duplicated, block: B:42:0x010c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0114  */
    /* JADX WARN: Code duplicated, block: B:47:0x0133  */
    /* JADX WARN: Code duplicated, block: B:50:0x0141  */
    /* JADX WARN: Code duplicated, block: B:52:0x0149  */
    /* JADX WARN: Code duplicated, block: B:55:0x0161  */
    /* JADX WARN: Code duplicated, block: B:58:0x016b  */
    /* JADX WARN: Code duplicated, block: B:60:0x016e  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object run(Context context, String str, String str2, SamsungAccountLauncher samsungAccountLauncher, Function1 function1, Continuation<? super Boolean> continuation) throws Throwable {
        C21821 c21821;
        Context context2;
        OnboardingPreferences onboardingPreferences;
        Function1 function2;
        String str3;
        SamsungAccount samsungAccount;
        String str4;
        String str5;
        Activity activityFindActivity;
        Object objShow;
        OnboardingPreferences onboardingPreferences2;
        String str6;
        Function1 function3;
        SamsungAccount samsungAccount2;
        String str7;
        OnboardingPreferences onboardingPreferences3;
        if (continuation instanceof C21821) {
            c21821 = (C21821) continuation;
            int i11 = c21821.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c21821.label = i11 - Integer.MIN_VALUE;
            } else {
                c21821 = new C21821(continuation);
            }
        } else {
            c21821 = new C21821(continuation);
        }
        Object objConfirmParentIfRequired = c21821.result;
        Object obj = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c21821.label;
        if (i12 != 0) {
            if (i12 == 1) {
                onboardingPreferences = (OnboardingPreferences) c21821.L$5;
                samsungAccount = (SamsungAccount) c21821.L$4;
                function2 = (Function1) c21821.L$3;
                str4 = (String) c21821.L$2;
                str3 = (String) c21821.L$1;
                context2 = (Context) c21821.L$0;
                AbstractC11267qe.m20542b(objConfirmParentIfRequired);
            } else {
                if (i12 == 2) {
                    str6 = (String) c21821.L$4;
                    onboardingPreferences2 = (OnboardingPreferences) c21821.L$3;
                    samsungAccount2 = (SamsungAccount) c21821.L$2;
                    function3 = (Function1) c21821.L$1;
                    str4 = (String) c21821.L$0;
                    AbstractC11267qe.m20542b(objConfirmParentIfRequired);
                    if (!((Boolean) objConfirmParentIfRequired).booleanValue()) {
                        LibLogger.m5344i("TranslationOnboarding", "consent is cancelled");
                        return Boolean.FALSE;
                    }
                    LibLogger.m5344i("TranslationOnboarding", "consent is agreed in the dialog");
                    c21821.L$0 = onboardingPreferences2;
                    c21821.L$1 = str6;
                    c21821.L$2 = null;
                    c21821.L$3 = null;
                    c21821.L$4 = null;
                    c21821.label = 3;
                    objConfirmParentIfRequired = confirmParentIfRequired(samsungAccount2, str4, function3, c21821);
                    if (objConfirmParentIfRequired != obj) {
                        str7 = str6;
                        onboardingPreferences3 = onboardingPreferences2;
                    }
                    return obj;
                }
                if (i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str7 = (String) c21821.L$1;
                onboardingPreferences3 = (OnboardingPreferences) c21821.L$0;
                AbstractC11267qe.m20542b(objConfirmParentIfRequired);
            }
            if (!((Boolean) objConfirmParentIfRequired).booleanValue()) {
                return Boolean.FALSE;
            }
            onboardingPreferences3.setConsentAgreed(str7);
            LibLogger.m5344i("TranslationOnboarding", "consent is saved");
            return Boolean.TRUE;
        }
        AbstractC11267qe.m20542b(objConfirmParentIfRequired);
        if (AbstractC12165o.m21648C(str)) {
            LibLogger.m5342e("TranslationOnboarding", "translation is not allowed: the Samsung Account client id is empty");
            return Boolean.FALSE;
        }
        LibLogger.m5344i("TranslationOnboarding", "onboarding starts");
        SamsungAccount samsungAccount3 = new SamsungAccount(context, str, samsungAccountLauncher);
        OnboardingPreferences onboardingPreferences4 = new OnboardingPreferences(context);
        SamsungAccount.AccountState accountState = samsungAccount3.getAccountState();
        if (accountState instanceof SamsungAccount.AccountState.SignedIn) {
            String accountId = ((SamsungAccount.AccountState.SignedIn) accountState).getAccountId();
            context2 = context;
            str3 = str;
            samsungAccount = samsungAccount3;
            onboardingPreferences = onboardingPreferences4;
            str5 = accountId;
            str4 = str2;
            function2 = function1;
            if (onboardingPreferences.isConsentAgreed(str5)) {
                return Boolean.TRUE;
            }
            activityFindActivity = findActivity(context2);
            if (activityFindActivity == null) {
                LibLogger.m5342e("TranslationOnboarding", "translation is not allowed: the context is not an activity");
                return Boolean.FALSE;
            }
            LibLogger.m5344i("TranslationOnboarding", "show the consent dialog");
            TranslationConsentDialog translationConsentDialog = new TranslationConsentDialog(activityFindActivity, str4, str3);
            c21821.L$0 = str4;
            c21821.L$1 = function2;
            c21821.L$2 = samsungAccount;
            c21821.L$3 = onboardingPreferences;
            c21821.L$4 = str5;
            c21821.L$5 = null;
            c21821.label = 2;
            objShow = translationConsentDialog.show(c21821);
            if (objShow != obj) {
                SamsungAccount samsungAccount4 = samsungAccount;
                onboardingPreferences2 = onboardingPreferences;
                str6 = str5;
                objConfirmParentIfRequired = objShow;
                function3 = function2;
                samsungAccount2 = samsungAccount4;
                if (!((Boolean) objConfirmParentIfRequired).booleanValue()) {
                    LibLogger.m5344i("TranslationOnboarding", "consent is cancelled");
                    return Boolean.FALSE;
                }
                LibLogger.m5344i("TranslationOnboarding", "consent is agreed in the dialog");
                c21821.L$0 = onboardingPreferences2;
                c21821.L$1 = str6;
                c21821.L$2 = null;
                c21821.L$3 = null;
                c21821.L$4 = null;
                c21821.label = 3;
                objConfirmParentIfRequired = confirmParentIfRequired(samsungAccount2, str4, function3, c21821);
                if (objConfirmParentIfRequired != obj) {
                    str7 = str6;
                    onboardingPreferences3 = onboardingPreferences2;
                    if (!((Boolean) objConfirmParentIfRequired).booleanValue()) {
                        return Boolean.FALSE;
                    }
                    onboardingPreferences3.setConsentAgreed(str7);
                    LibLogger.m5344i("TranslationOnboarding", "consent is saved");
                    return Boolean.TRUE;
                }
            }
        } else {
            if (!AbstractC6405j.m14274b(accountState, SamsungAccount.AccountState.SignedOut.INSTANCE)) {
                if (!AbstractC6405j.m14274b(accountState, SamsungAccount.AccountState.Unknown.INSTANCE)) {
                    throw new C0436e0(7);
                }
                LibLogger.m5342e("TranslationOnboarding", "translation is not allowed: the sign-in state of Samsung Account is not known");
                return Boolean.FALSE;
            }
            LibLogger.m5344i("TranslationOnboarding", "Samsung Account is signed out, request the sign-in");
            c21821.L$0 = context;
            c21821.L$1 = str;
            c21821.L$2 = str2;
            c21821.L$3 = function1;
            c21821.L$4 = samsungAccount3;
            c21821.L$5 = onboardingPreferences4;
            c21821.label = 1;
            Object objSignIn = samsungAccount3.signIn(c21821);
            if (objSignIn != obj) {
                context2 = context;
                onboardingPreferences = onboardingPreferences4;
                function2 = function1;
                str3 = str;
                samsungAccount = samsungAccount3;
                objConfirmParentIfRequired = objSignIn;
                str4 = str2;
            }
        }
        return obj;
        str5 = (String) objConfirmParentIfRequired;
        if (str5 == null) {
            LibLogger.m5344i("TranslationOnboarding", "Samsung Account is not signed in");
            return Boolean.FALSE;
        }
        LibLogger.m5344i("TranslationOnboarding", "Samsung Account is signed in, reset the consent of the previous account");
        onboardingPreferences.reset();
        if (onboardingPreferences.isConsentAgreed(str5)) {
            return Boolean.TRUE;
        }
        activityFindActivity = findActivity(context2);
        if (activityFindActivity == null) {
            LibLogger.m5342e("TranslationOnboarding", "translation is not allowed: the context is not an activity");
            return Boolean.FALSE;
        }
        LibLogger.m5344i("TranslationOnboarding", "show the consent dialog");
        TranslationConsentDialog translationConsentDialog2 = new TranslationConsentDialog(activityFindActivity, str4, str3);
        c21821.L$0 = str4;
        c21821.L$1 = function2;
        c21821.L$2 = samsungAccount;
        c21821.L$3 = onboardingPreferences;
        c21821.L$4 = str5;
        c21821.L$5 = null;
        c21821.label = 2;
        objShow = translationConsentDialog2.show(c21821);
        if (objShow != obj) {
            SamsungAccount samsungAccount5 = samsungAccount;
            onboardingPreferences2 = onboardingPreferences;
            str6 = str5;
            objConfirmParentIfRequired = objShow;
            function3 = function2;
            samsungAccount2 = samsungAccount5;
            if (!((Boolean) objConfirmParentIfRequired).booleanValue()) {
                LibLogger.m5344i("TranslationOnboarding", "consent is cancelled");
                return Boolean.FALSE;
            }
            LibLogger.m5344i("TranslationOnboarding", "consent is agreed in the dialog");
            c21821.L$0 = onboardingPreferences2;
            c21821.L$1 = str6;
            c21821.L$2 = null;
            c21821.L$3 = null;
            c21821.L$4 = null;
            c21821.label = 3;
            objConfirmParentIfRequired = confirmParentIfRequired(samsungAccount2, str4, function3, c21821);
            if (objConfirmParentIfRequired != obj) {
                str7 = str6;
                onboardingPreferences3 = onboardingPreferences2;
                if (!((Boolean) objConfirmParentIfRequired).booleanValue()) {
                    return Boolean.FALSE;
                }
                onboardingPreferences3.setConsentAgreed(str7);
                LibLogger.m5344i("TranslationOnboarding", "consent is saved");
                return Boolean.TRUE;
            }
        }
        return obj;
    }
}
