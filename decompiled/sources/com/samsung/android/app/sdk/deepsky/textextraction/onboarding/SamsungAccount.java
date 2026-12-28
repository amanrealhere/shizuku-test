package com.samsung.android.app.sdk.deepsky.textextraction.onboarding;

import android.content.ActivityNotFoundException;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.SamsungAccountLauncher;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paManifestList;
import java.time.LocalDate;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import p004a3.AbstractC0073a;
import p021ay.C0904m;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11698d8;
import p566xx.AbstractC12165o;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 #2\u00020\u0001:\u0004 !\"#B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0016\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0013J\u0006\u0010\u0014\u001a\u00020\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0082@¢\u0006\u0002\u0010\u001dJ\u000f\u0010\u001e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0002\u0010\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount;", "", "context", "Landroid/content/Context;", "clientId", "", "launcher", "Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/SamsungAccountLauncher;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/SamsungAccountLauncher;)V", "getAccountState", "Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount$AccountState;", "isFamilyServiceSupported", "", "signIn", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAccountCountry", "confirmFamilyOrganizerPassword", "appName", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBirthday", "Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount$BirthdayResult;", "callAccountManagerProvider", "Landroid/os/Bundle;", "method", "launch", "Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount$ScreenResult;", "intent", "Landroid/content/Intent;", "(Landroid/content/Intent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isNetworkConnected", "()Ljava/lang/Boolean;", "ScreenResult", "AccountState", "BirthdayResult", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class SamsungAccount {
    private final String clientId;
    private final Context context;
    private final SamsungAccountLauncher launcher;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount$AccountState;", "", "SignedIn", "SignedOut", C2paManifestList.UNKNOWN_VALUE, "Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount$AccountState$SignedIn;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount$AccountState$SignedOut;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount$AccountState$Unknown;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public interface AccountState {

        @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount$AccountState$SignedIn;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount$AccountState;", "accountId", "", "<init>", "(Ljava/lang/String;)V", "getAccountId", "()Ljava/lang/String;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
        public static final class SignedIn implements AccountState {
            private final String accountId;

            public SignedIn(String accountId) {
                AbstractC6405j.m14278f(accountId, "accountId");
                this.accountId = accountId;
            }

            public final String getAccountId() {
                return this.accountId;
            }
        }

        @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount$AccountState$SignedOut;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount$AccountState;", "<init>", "()V", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
        public static final class SignedOut implements AccountState {
            public static final SignedOut INSTANCE = new SignedOut();

            private SignedOut() {
            }
        }

        @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount$AccountState$Unknown;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount$AccountState;", "<init>", "()V", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
        public static final class Unknown implements AccountState {
            public static final Unknown INSTANCE = new Unknown();

            private Unknown() {
            }
        }
    }

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount$BirthdayResult;", "", "Available", "NotReady", "Unavailable", "Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount$BirthdayResult$Available;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount$BirthdayResult$NotReady;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount$BirthdayResult$Unavailable;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public interface BirthdayResult {

        @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount$BirthdayResult$Available;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount$BirthdayResult;", "birthday", "Ljava/time/LocalDate;", "<init>", "(Ljava/time/LocalDate;)V", "getBirthday", "()Ljava/time/LocalDate;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
        public static final class Available implements BirthdayResult {
            private final LocalDate birthday;

            public Available(LocalDate birthday) {
                AbstractC6405j.m14278f(birthday, "birthday");
                this.birthday = birthday;
            }

            public final LocalDate getBirthday() {
                return this.birthday;
            }
        }

        @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount$BirthdayResult$NotReady;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount$BirthdayResult;", "<init>", "()V", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
        public static final class NotReady implements BirthdayResult {
            public static final NotReady INSTANCE = new NotReady();

            private NotReady() {
            }
        }

        @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount$BirthdayResult$Unavailable;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount$BirthdayResult;", "<init>", "()V", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
        public static final class Unavailable implements BirthdayResult {
            public static final Unavailable INSTANCE = new Unavailable();

            private Unavailable() {
            }
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/SamsungAccount$ScreenResult;", "", "", "resultCode", "Landroid/content/Intent;", "data", "<init>", "(ILandroid/content/Intent;)V", "I", "getResultCode", "()I", "Landroid/content/Intent;", "getData", "()Landroid/content/Intent;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class ScreenResult {
        private final Intent data;
        private final int resultCode;

        public ScreenResult(int i11, Intent intent) {
            this.resultCode = i11;
            this.data = intent;
        }

        public final int getResultCode() {
            return this.resultCode;
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.onboarding.SamsungAccount$confirmFamilyOrganizerPassword$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.onboarding.SamsungAccount", m18691f = "SamsungAccount.kt", m18692l = {113}, m18693m = "confirmFamilyOrganizerPassword")
    public static final class C21781 extends AbstractC9529c {
        int label;
        /* synthetic */ Object result;

        public C21781(Continuation<? super C21781> continuation) {
            super(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SamsungAccount.this.confirmFamilyOrganizerPassword(null, this);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.onboarding.SamsungAccount$signIn$1 */
    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.textextraction.onboarding.SamsungAccount", m18691f = "SamsungAccount.kt", m18692l = {76}, m18693m = "signIn")
    public static final class C21791 extends AbstractC9529c {
        int label;
        /* synthetic */ Object result;

        public C21791(Continuation<? super C21791> continuation) {
            super(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SamsungAccount.this.signIn(this);
        }
    }

    public SamsungAccount(Context context, String clientId, SamsungAccountLauncher launcher) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(clientId, "clientId");
        AbstractC6405j.m14278f(launcher, "launcher");
        this.context = context;
        this.clientId = clientId;
        this.launcher = launcher;
    }

    private final Bundle callAccountManagerProvider(String method) {
        Object objM20541a;
        Object objM20541a2;
        try {
            Bundle bundle = this.context.getPackageManager().getApplicationInfo("com.osp.app.signin", 128).metaData;
            objM20541a = Float.valueOf(bundle != null ? bundle.getFloat("AccountManagerProvider", 0.0f) : 0.0f);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            LibLogger.m5343e("SamsungAccount", "Samsung Account is not found", thM14262a);
        }
        Float fValueOf = Float.valueOf(0.0f);
        if (objM20541a instanceof C6864m) {
            objM20541a = fValueOf;
        }
        float fFloatValue = ((Number) objM20541a).floatValue();
        if (fFloatValue <= 0.0f) {
            LibLogger.m5345w("SamsungAccount", "AccountManagerProvider is not supported, version: " + fFloatValue);
            return null;
        }
        try {
            objM20541a2 = this.context.getContentResolver().call(Uri.parse("content://com.samsung.android.samsungaccount.accountmanagerprovider"), method, this.clientId, (Bundle) null);
        } catch (Throwable th3) {
            objM20541a2 = AbstractC11267qe.m20541a(th3);
        }
        Throwable thM14262a2 = Result.m14262a(objM20541a2);
        if (thM14262a2 != null) {
            LibLogger.m5343e("SamsungAccount", method + " failed", thM14262a2);
        }
        return (Bundle) (objM20541a2 instanceof C6864m ? null : objM20541a2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Boolean isNetworkConnected() {
        Object objM20541a;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.context.getSystemService(ConnectivityManager.class);
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            boolean z9 = false;
            if (networkCapabilities != null && networkCapabilities.hasCapability(12)) {
                z9 = true;
            }
            objM20541a = Boolean.valueOf(z9);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
        return (Boolean) objM20541a;
    }

    private final Object launch(Intent intent, Continuation<? super ScreenResult> continuation) {
        final C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(continuation));
        c0904m.m2459p();
        String action = intent.getAction();
        final String strM21665T = action != null ? AbstractC12165o.m21665T('.', action, action) : null;
        LibLogger.m5344i("SamsungAccount", "launch: " + strM21665T);
        try {
            this.launcher.launch(intent, new Function2() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.onboarding.SamsungAccount$launch$2$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke(((Number) obj).intValue(), (Intent) obj2);
                    return Unit.f28134a;
                }

                public final void invoke(int i11, Intent intent2) {
                    Bundle extras;
                    if (i11 == -1) {
                        LibLogger.m5344i("SamsungAccount", "result of " + strM21665T + ": OK");
                    } else {
                        String str = strM21665T;
                        Set<String> setKeySet = null;
                        String stringExtra = intent2 != null ? intent2.getStringExtra("error_code") : null;
                        String stringExtra2 = intent2 != null ? intent2.getStringExtra("error_message") : null;
                        if (intent2 != null && (extras = intent2.getExtras()) != null) {
                            setKeySet = extras.keySet();
                        }
                        Boolean boolIsNetworkConnected = this.isNetworkConnected();
                        StringBuilder sbM171w = AbstractC0073a.m171w("result of ", i11, str, ": ", ", error_code: ");
                        AbstractC0073a.m146B(sbM171w, stringExtra, ", error_message: ", stringExtra2, ", keys: ");
                        sbM171w.append(setKeySet);
                        sbM171w.append(", network connected: ");
                        sbM171w.append(boolIsNetworkConnected);
                        LibLogger.m5345w("SamsungAccount", sbM171w.toString());
                    }
                    if (c0904m.mo2440a()) {
                        c0904m.resumeWith(new SamsungAccount.ScreenResult(i11, intent2));
                        return;
                    }
                    LibLogger.m5345w("SamsungAccount", "result of " + strM21665T + " is ignored, the onboarding is cancelled");
                }
            });
        } catch (ActivityNotFoundException e2) {
            LibLogger.m5343e("SamsungAccount", strM21665T + " is not supported", e2);
            c0904m.resumeWith(null);
        }
        Object objM2458o = c0904m.m2458o();
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        return objM2458o;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object confirmFamilyOrganizerPassword(String str, Continuation<? super Boolean> continuation) {
        C21781 c21781;
        if (continuation instanceof C21781) {
            c21781 = (C21781) continuation;
            int i11 = c21781.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c21781.label = i11 - Integer.MIN_VALUE;
            } else {
                c21781 = new C21781(continuation);
            }
        } else {
            c21781 = new C21781(continuation);
        }
        Object objLaunch = c21781.result;
        Object obj = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c21781.label;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objLaunch);
            Intent intentPutExtra = new Intent("com.samsung.android.samsungaccount.action.FAMILY_ORGANIZER_CONFIRM_PASSWORD").setPackage("com.osp.app.signin").putExtra("client_id", this.clientId).putExtra("app_name", str).putExtra("first_launch", true);
            AbstractC6405j.m14277e(intentPutExtra, "putExtra(...)");
            c21781.label = 1;
            objLaunch = launch(intentPutExtra, c21781);
            if (objLaunch == obj) {
                return obj;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objLaunch);
        }
        ScreenResult screenResult = (ScreenResult) objLaunch;
        return Boolean.valueOf(screenResult != null && screenResult.getResultCode() == -1);
    }

    public final String getAccountCountry() {
        Bundle bundleCallAccountManagerProvider = callAccountManagerProvider("getSamsungAccountCountryCode");
        if (bundleCallAccountManagerProvider == null) {
            return null;
        }
        int i11 = bundleCallAccountManagerProvider.getInt("result_code", 1);
        if (i11 == 0) {
            String string = bundleCallAccountManagerProvider.getString("result_message");
            if (string == null || string.length() <= 0) {
                return null;
            }
            return string;
        }
        LibLogger.m5345w("SamsungAccount", "getSamsungAccountCountryCode result_code: " + i11 + ", result_message: " + bundleCallAccountManagerProvider.getString("result_message"));
        return null;
    }

    public final AccountState getAccountState() {
        Bundle bundleCallAccountManagerProvider = callAccountManagerProvider("getSamsungAccountId");
        if (bundleCallAccountManagerProvider == null) {
            return AccountState.Unknown.INSTANCE;
        }
        int i11 = bundleCallAccountManagerProvider.getInt("result_code", 1);
        String string = bundleCallAccountManagerProvider.getString("result_message");
        if (i11 == 0) {
            return (string == null || string.length() == 0) ? AccountState.SignedOut.INSTANCE : new AccountState.SignedIn(string);
        }
        LibLogger.m5345w("SamsungAccount", "getSamsungAccountId result_code: " + i11 + ", result_message: " + string);
        return AccountState.Unknown.INSTANCE;
    }

    public final BirthdayResult getBirthday() {
        Object objM20541a;
        Bundle bundle = new Bundle();
        bundle.putBoolean("excludePhoto", true);
        try {
            Bundle bundleCall = this.context.getContentResolver().call("com.samsung.android.mobileservice.profileProvider", "getProfile", (String) null, bundle);
            if (bundleCall == null) {
                LibLogger.m5345w("SamsungAccount", "getProfile returned no result");
                return BirthdayResult.NotReady.INSTANCE;
            }
            ContentValues contentValues = (ContentValues) bundleCall.getParcelable("singleData");
            if (contentValues == null) {
                LibLogger.m5345w("SamsungAccount", "getProfile has no profile data");
                return BirthdayResult.Unavailable.INSTANCE;
            }
            try {
                Integer asInteger = contentValues.getAsInteger("account_year");
                AbstractC6405j.m14277e(asInteger, "getAsInteger(...)");
                int iIntValue = asInteger.intValue();
                Integer asInteger2 = contentValues.getAsInteger("account_month");
                AbstractC6405j.m14277e(asInteger2, "getAsInteger(...)");
                int iIntValue2 = asInteger2.intValue();
                Integer asInteger3 = contentValues.getAsInteger("account_day");
                AbstractC6405j.m14277e(asInteger3, "getAsInteger(...)");
                objM20541a = LocalDate.of(iIntValue, iIntValue2, asInteger3.intValue());
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            Throwable thM14262a = Result.m14262a(objM20541a);
            if (thM14262a != null) {
                LibLogger.m5345w("SamsungAccount", "birthday of the profile is invalid: ".concat(thM14262a.getClass().getSimpleName()));
                return BirthdayResult.Unavailable.INSTANCE;
            }
            LocalDate localDate = (LocalDate) objM20541a;
            AbstractC6405j.m14275c(localDate);
            return new BirthdayResult.Available(localDate);
        } catch (Exception e2) {
            LibLogger.m5343e("SamsungAccount", "getProfile failed", e2);
            return BirthdayResult.Unavailable.INSTANCE;
        }
    }

    public final boolean isFamilyServiceSupported() {
        Bundle bundleCallAccountManagerProvider = callAccountManagerProvider("getFamilyServiceInfo");
        if (bundleCallAccountManagerProvider == null) {
            return false;
        }
        int i11 = bundleCallAccountManagerProvider.getInt("result_code", 1);
        Bundle bundle = bundleCallAccountManagerProvider.getBundle("result_bundle");
        Boolean boolValueOf = bundle != null ? Boolean.valueOf(bundle.getBoolean("isSupportFamilyService")) : null;
        LibLogger.m5344i("SamsungAccount", "getFamilyServiceInfo result_code: " + i11 + ", isSupportFamilyService: " + boolValueOf);
        return i11 == 0 && AbstractC6405j.m14274b(boolValueOf, Boolean.TRUE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object signIn(Continuation<? super String> continuation) {
        C21791 c21791;
        if (continuation instanceof C21791) {
            c21791 = (C21791) continuation;
            int i11 = c21791.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c21791.label = i11 - Integer.MIN_VALUE;
            } else {
                c21791 = new C21791(continuation);
            }
        } else {
            c21791 = new C21791(continuation);
        }
        Object objLaunch = c21791.result;
        Object obj = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c21791.label;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objLaunch);
            Intent intentPutExtra = new Intent("com.samsung.android.samsungaccount.action.SIGNIN_POPUP").putExtra("client_id", this.clientId);
            AbstractC6405j.m14277e(intentPutExtra, "putExtra(...)");
            c21791.label = 1;
            objLaunch = launch(intentPutExtra, c21791);
            if (objLaunch == obj) {
                return obj;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objLaunch);
        }
        ScreenResult screenResult = (ScreenResult) objLaunch;
        if (screenResult != null && screenResult.getResultCode() == -1) {
            AccountState accountState = getAccountState();
            AccountState.SignedIn signedIn = accountState instanceof AccountState.SignedIn ? (AccountState.SignedIn) accountState : null;
            if (signedIn != null) {
                return signedIn.getAccountId();
            }
        }
        return null;
    }
}
