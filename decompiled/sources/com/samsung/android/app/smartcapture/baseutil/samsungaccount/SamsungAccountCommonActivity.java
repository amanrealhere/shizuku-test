package com.samsung.android.app.smartcapture.baseutil.samsungaccount;

import android.content.Intent;
import android.util.Log;
import androidx.fragment.app.C0421a1;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.data.CapsuleActionType;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectionInfo;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TranslationTokenInfo;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.samsungaccount.SamsungAccountCommonActivity;
import com.samsung.android.app.smartcapture.baseutil.samsungaccount.SamsungAccountCommonActivity$resultTokenAndRunTranslate$1$1;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p133f.C4444a;
import p133f.C4451h;
import p133f.InterfaceC4445b;
import p228j.AbstractActivityC5956p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/samsungaccount/SamsungAccountCommonActivity;", "Lj/p;", "<init>", "()V", "Companion", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class SamsungAccountCommonActivity extends AbstractActivityC5956p {

    /* JADX INFO: renamed from: D2 */
    public static final /* synthetic */ int f13346D2 = 0;

    /* JADX INFO: renamed from: B2 */
    public final C4451h f13348B2;

    /* JADX INFO: renamed from: C2 */
    public final C4451h f13349C2;

    /* JADX INFO: renamed from: t2 */
    public TextExtractionDrawHelper f13351t2;

    /* JADX INFO: renamed from: x2 */
    public boolean f13355x2;

    /* JADX INFO: renamed from: z2 */
    public SamsungAccountCommonActivity$getTranslateListener$1 f13357z2;

    /* JADX INFO: renamed from: s2 */
    public final String f13350s2 = "SamsungAccountCommonActivity";

    /* JADX INFO: renamed from: u2 */
    public String f13352u2 = "";

    /* JADX INFO: renamed from: v2 */
    public String f13353v2 = "";

    /* JADX INFO: renamed from: w2 */
    public final String f13354w2 = "";

    /* JADX INFO: renamed from: y2 */
    public final SamsungAccountCommonActivity$capsuleListener$1 f13356y2 = new TextExtractionDrawHelper.CapsuleListener() { // from class: com.samsung.android.app.smartcapture.baseutil.samsungaccount.SamsungAccountCommonActivity$capsuleListener$1
        @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper.CapsuleListener
        public final void onAdd(CapsuleActionType capsuleActionType) {
            AbstractC6405j.m14278f(capsuleActionType, "capsuleActionType");
            SmartCaptureSamsungAnalyticsUtils.m6196b("600", "6001", (String) SamsungAnalyticsUtils.f12841a.get(capsuleActionType));
        }

        @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper.CapsuleListener
        public final void onClick(CapsuleActionType capsuleActionType) {
            AbstractC6405j.m14278f(capsuleActionType, "capsuleActionType");
            SmartCaptureSamsungAnalyticsUtils.m6196b("600", "6002", (String) SamsungAnalyticsUtils.f12841a.get(capsuleActionType));
        }
    };

    /* JADX INFO: renamed from: A2 */
    public final SamsungAccountCommonActivity$selectedTextChangeListener$1 f13347A2 = new TextExtractionDrawHelper.OnSelectedTextChangeListener() { // from class: com.samsung.android.app.smartcapture.baseutil.samsungaccount.SamsungAccountCommonActivity$selectedTextChangeListener$1
        @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper.OnSelectedTextChangeListener
        public final void onChanged(SelectionInfo selectionInfo) {
            AbstractC6405j.m14278f(selectionInfo, "selectionInfo");
        }

        @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper.OnSelectedTextChangeListener
        public final void onChanged(String selectedText) {
            AbstractC6405j.m14278f(selectedText, "selectedText");
            this.f13359a.f13355x2 = true;
        }
    };

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/samsungaccount/SamsungAccountCommonActivity$Companion;", "", "<init>", "()V", "USE_SAMSUNG_ACCOUNT", "", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.samsung.android.app.smartcapture.baseutil.samsungaccount.SamsungAccountCommonActivity$capsuleListener$1] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.samsung.android.app.smartcapture.baseutil.samsungaccount.SamsungAccountCommonActivity$selectedTextChangeListener$1] */
    public SamsungAccountCommonActivity() {
        final int i11 = 0;
        this.f13348B2 = (C4451h) m2984v(new C0421a1(2), new InterfaceC4445b(this) { // from class: bj.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ SamsungAccountCommonActivity f5007b;

            {
                this.f5007b = this;
            }

            @Override // p133f.InterfaceC4445b
            /* JADX INFO: renamed from: c */
            public final void mo572c(Object obj) throws Exception {
                String stringExtra;
                String stringExtra2;
                String stringExtra3;
                String stringExtra4;
                C4444a c4444a = (C4444a) obj;
                switch (i11) {
                    case 0:
                        SamsungAccountCommonActivity samsungAccountCommonActivity = this.f5007b;
                        String str = samsungAccountCommonActivity.f13350s2;
                        Log.i(str, "Sign in popup result : " + c4444a.f21964a);
                        if (c4444a.f21964a != -1) {
                            TextExtractionDrawHelper textExtractionDrawHelper = samsungAccountCommonActivity.f13351t2;
                            if (textExtractionDrawHelper != null) {
                                textExtractionDrawHelper.finishTranslate();
                            }
                        } else {
                            Log.i(str, "launch get token and run translate");
                            Intent intent = new Intent("com.msc.action.samsungaccount.REQUEST_ACCESSTOKEN");
                            intent.putExtra("client_id", "voeocpsgfr");
                            intent.putExtra("additional", new String[]{"server_url", "api_server_url"});
                            samsungAccountCommonActivity.f13349C2.mo1469a(intent);
                        }
                        break;
                    case 1:
                        SamsungAccountCommonActivity samsungAccountCommonActivity2 = this.f5007b;
                        Log.i(samsungAccountCommonActivity2.f13350s2, "Intelligence setting result : " + c4444a.f21964a);
                        if (c4444a.f21964a != -1) {
                            TextExtractionDrawHelper textExtractionDrawHelper2 = samsungAccountCommonActivity2.f13351t2;
                            if (textExtractionDrawHelper2 != null) {
                                textExtractionDrawHelper2.finishTranslate();
                            }
                        } else {
                            Intent intent2 = new Intent("com.msc.action.samsungaccount.SIGNIN_POPUP");
                            intent2.putExtra("client_id", "voeocpsgfr");
                            samsungAccountCommonActivity2.f13348B2.mo1469a(intent2);
                        }
                        break;
                    case 2:
                        SamsungAccountCommonActivity samsungAccountCommonActivity3 = this.f5007b;
                        String str2 = samsungAccountCommonActivity3.f13350s2;
                        int i12 = c4444a.f21964a;
                        Intent intent3 = c4444a.f21965b;
                        Log.i(str2, "token result : " + i12);
                        if (c4444a.f21964a == -1) {
                            String str3 = "";
                            if (intent3 == null || (stringExtra = intent3.getStringExtra("access_token")) == null) {
                                stringExtra = "";
                            }
                            samsungAccountCommonActivity3.f13352u2 = stringExtra;
                            if (intent3 != null && (stringExtra2 = intent3.getStringExtra("api_server_url")) != null) {
                                str3 = stringExtra2;
                            }
                            samsungAccountCommonActivity3.f13353v2 = str3;
                            if (samsungAccountCommonActivity3.f13352u2.length() == 0) {
                                Log.i(str2, "accessToken is empty");
                            }
                            if (samsungAccountCommonActivity3.f13353v2.length() == 0) {
                                Log.i(str2, "apiServerUrl is empty");
                            }
                        }
                        break;
                    default:
                        SamsungAccountCommonActivity samsungAccountCommonActivity4 = this.f5007b;
                        String str4 = samsungAccountCommonActivity4.f13350s2;
                        int i13 = c4444a.f21964a;
                        Intent intent4 = c4444a.f21965b;
                        Log.i(str4, "Token and run translate result : " + i13);
                        if (c4444a.f21964a == -1) {
                            String str5 = "";
                            if (intent4 == null || (stringExtra3 = intent4.getStringExtra("access_token")) == null) {
                                stringExtra3 = "";
                            }
                            samsungAccountCommonActivity4.f13352u2 = stringExtra3;
                            if (intent4 != null && (stringExtra4 = intent4.getStringExtra("api_server_url")) != null) {
                                str5 = stringExtra4;
                            }
                            samsungAccountCommonActivity4.f13353v2 = str5;
                            if (samsungAccountCommonActivity4.f13352u2.length() == 0) {
                                Log.i(str4, "accessToken is empty");
                            }
                            if (samsungAccountCommonActivity4.f13353v2.length() == 0) {
                                Log.i(str4, "apiServerUrl is empty");
                            }
                            TextExtractionDrawHelper textExtractionDrawHelper3 = samsungAccountCommonActivity4.f13351t2;
                            if (textExtractionDrawHelper3 != null) {
                                textExtractionDrawHelper3.startImageTranslation(new TranslationTokenInfo(samsungAccountCommonActivity4.f13354w2, "", "voeocpsgfr", samsungAccountCommonActivity4.f13352u2, samsungAccountCommonActivity4.f13353v2), new SamsungAccountCommonActivity$resultTokenAndRunTranslate$1$1());
                            }
                        }
                        break;
                }
            }
        });
        final int i12 = 1;
        m2984v(new C0421a1(2), new InterfaceC4445b(this) { // from class: bj.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ SamsungAccountCommonActivity f5007b;

            {
                this.f5007b = this;
            }

            @Override // p133f.InterfaceC4445b
            /* JADX INFO: renamed from: c */
            public final void mo572c(Object obj) throws Exception {
                String stringExtra;
                String stringExtra2;
                String stringExtra3;
                String stringExtra4;
                C4444a c4444a = (C4444a) obj;
                switch (i12) {
                    case 0:
                        SamsungAccountCommonActivity samsungAccountCommonActivity = this.f5007b;
                        String str = samsungAccountCommonActivity.f13350s2;
                        Log.i(str, "Sign in popup result : " + c4444a.f21964a);
                        if (c4444a.f21964a != -1) {
                            TextExtractionDrawHelper textExtractionDrawHelper = samsungAccountCommonActivity.f13351t2;
                            if (textExtractionDrawHelper != null) {
                                textExtractionDrawHelper.finishTranslate();
                            }
                        } else {
                            Log.i(str, "launch get token and run translate");
                            Intent intent = new Intent("com.msc.action.samsungaccount.REQUEST_ACCESSTOKEN");
                            intent.putExtra("client_id", "voeocpsgfr");
                            intent.putExtra("additional", new String[]{"server_url", "api_server_url"});
                            samsungAccountCommonActivity.f13349C2.mo1469a(intent);
                        }
                        break;
                    case 1:
                        SamsungAccountCommonActivity samsungAccountCommonActivity2 = this.f5007b;
                        Log.i(samsungAccountCommonActivity2.f13350s2, "Intelligence setting result : " + c4444a.f21964a);
                        if (c4444a.f21964a != -1) {
                            TextExtractionDrawHelper textExtractionDrawHelper2 = samsungAccountCommonActivity2.f13351t2;
                            if (textExtractionDrawHelper2 != null) {
                                textExtractionDrawHelper2.finishTranslate();
                            }
                        } else {
                            Intent intent2 = new Intent("com.msc.action.samsungaccount.SIGNIN_POPUP");
                            intent2.putExtra("client_id", "voeocpsgfr");
                            samsungAccountCommonActivity2.f13348B2.mo1469a(intent2);
                        }
                        break;
                    case 2:
                        SamsungAccountCommonActivity samsungAccountCommonActivity3 = this.f5007b;
                        String str2 = samsungAccountCommonActivity3.f13350s2;
                        int i13 = c4444a.f21964a;
                        Intent intent3 = c4444a.f21965b;
                        Log.i(str2, "token result : " + i13);
                        if (c4444a.f21964a == -1) {
                            String str3 = "";
                            if (intent3 == null || (stringExtra = intent3.getStringExtra("access_token")) == null) {
                                stringExtra = "";
                            }
                            samsungAccountCommonActivity3.f13352u2 = stringExtra;
                            if (intent3 != null && (stringExtra2 = intent3.getStringExtra("api_server_url")) != null) {
                                str3 = stringExtra2;
                            }
                            samsungAccountCommonActivity3.f13353v2 = str3;
                            if (samsungAccountCommonActivity3.f13352u2.length() == 0) {
                                Log.i(str2, "accessToken is empty");
                            }
                            if (samsungAccountCommonActivity3.f13353v2.length() == 0) {
                                Log.i(str2, "apiServerUrl is empty");
                            }
                        }
                        break;
                    default:
                        SamsungAccountCommonActivity samsungAccountCommonActivity4 = this.f5007b;
                        String str4 = samsungAccountCommonActivity4.f13350s2;
                        int i14 = c4444a.f21964a;
                        Intent intent4 = c4444a.f21965b;
                        Log.i(str4, "Token and run translate result : " + i14);
                        if (c4444a.f21964a == -1) {
                            String str5 = "";
                            if (intent4 == null || (stringExtra3 = intent4.getStringExtra("access_token")) == null) {
                                stringExtra3 = "";
                            }
                            samsungAccountCommonActivity4.f13352u2 = stringExtra3;
                            if (intent4 != null && (stringExtra4 = intent4.getStringExtra("api_server_url")) != null) {
                                str5 = stringExtra4;
                            }
                            samsungAccountCommonActivity4.f13353v2 = str5;
                            if (samsungAccountCommonActivity4.f13352u2.length() == 0) {
                                Log.i(str4, "accessToken is empty");
                            }
                            if (samsungAccountCommonActivity4.f13353v2.length() == 0) {
                                Log.i(str4, "apiServerUrl is empty");
                            }
                            TextExtractionDrawHelper textExtractionDrawHelper3 = samsungAccountCommonActivity4.f13351t2;
                            if (textExtractionDrawHelper3 != null) {
                                textExtractionDrawHelper3.startImageTranslation(new TranslationTokenInfo(samsungAccountCommonActivity4.f13354w2, "", "voeocpsgfr", samsungAccountCommonActivity4.f13352u2, samsungAccountCommonActivity4.f13353v2), new SamsungAccountCommonActivity$resultTokenAndRunTranslate$1$1());
                            }
                        }
                        break;
                }
            }
        });
        final int i13 = 2;
        m2984v(new C0421a1(2), new InterfaceC4445b(this) { // from class: bj.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ SamsungAccountCommonActivity f5007b;

            {
                this.f5007b = this;
            }

            @Override // p133f.InterfaceC4445b
            /* JADX INFO: renamed from: c */
            public final void mo572c(Object obj) throws Exception {
                String stringExtra;
                String stringExtra2;
                String stringExtra3;
                String stringExtra4;
                C4444a c4444a = (C4444a) obj;
                switch (i13) {
                    case 0:
                        SamsungAccountCommonActivity samsungAccountCommonActivity = this.f5007b;
                        String str = samsungAccountCommonActivity.f13350s2;
                        Log.i(str, "Sign in popup result : " + c4444a.f21964a);
                        if (c4444a.f21964a != -1) {
                            TextExtractionDrawHelper textExtractionDrawHelper = samsungAccountCommonActivity.f13351t2;
                            if (textExtractionDrawHelper != null) {
                                textExtractionDrawHelper.finishTranslate();
                            }
                        } else {
                            Log.i(str, "launch get token and run translate");
                            Intent intent = new Intent("com.msc.action.samsungaccount.REQUEST_ACCESSTOKEN");
                            intent.putExtra("client_id", "voeocpsgfr");
                            intent.putExtra("additional", new String[]{"server_url", "api_server_url"});
                            samsungAccountCommonActivity.f13349C2.mo1469a(intent);
                        }
                        break;
                    case 1:
                        SamsungAccountCommonActivity samsungAccountCommonActivity2 = this.f5007b;
                        Log.i(samsungAccountCommonActivity2.f13350s2, "Intelligence setting result : " + c4444a.f21964a);
                        if (c4444a.f21964a != -1) {
                            TextExtractionDrawHelper textExtractionDrawHelper2 = samsungAccountCommonActivity2.f13351t2;
                            if (textExtractionDrawHelper2 != null) {
                                textExtractionDrawHelper2.finishTranslate();
                            }
                        } else {
                            Intent intent2 = new Intent("com.msc.action.samsungaccount.SIGNIN_POPUP");
                            intent2.putExtra("client_id", "voeocpsgfr");
                            samsungAccountCommonActivity2.f13348B2.mo1469a(intent2);
                        }
                        break;
                    case 2:
                        SamsungAccountCommonActivity samsungAccountCommonActivity3 = this.f5007b;
                        String str2 = samsungAccountCommonActivity3.f13350s2;
                        int i14 = c4444a.f21964a;
                        Intent intent3 = c4444a.f21965b;
                        Log.i(str2, "token result : " + i14);
                        if (c4444a.f21964a == -1) {
                            String str3 = "";
                            if (intent3 == null || (stringExtra = intent3.getStringExtra("access_token")) == null) {
                                stringExtra = "";
                            }
                            samsungAccountCommonActivity3.f13352u2 = stringExtra;
                            if (intent3 != null && (stringExtra2 = intent3.getStringExtra("api_server_url")) != null) {
                                str3 = stringExtra2;
                            }
                            samsungAccountCommonActivity3.f13353v2 = str3;
                            if (samsungAccountCommonActivity3.f13352u2.length() == 0) {
                                Log.i(str2, "accessToken is empty");
                            }
                            if (samsungAccountCommonActivity3.f13353v2.length() == 0) {
                                Log.i(str2, "apiServerUrl is empty");
                            }
                        }
                        break;
                    default:
                        SamsungAccountCommonActivity samsungAccountCommonActivity4 = this.f5007b;
                        String str4 = samsungAccountCommonActivity4.f13350s2;
                        int i15 = c4444a.f21964a;
                        Intent intent4 = c4444a.f21965b;
                        Log.i(str4, "Token and run translate result : " + i15);
                        if (c4444a.f21964a == -1) {
                            String str5 = "";
                            if (intent4 == null || (stringExtra3 = intent4.getStringExtra("access_token")) == null) {
                                stringExtra3 = "";
                            }
                            samsungAccountCommonActivity4.f13352u2 = stringExtra3;
                            if (intent4 != null && (stringExtra4 = intent4.getStringExtra("api_server_url")) != null) {
                                str5 = stringExtra4;
                            }
                            samsungAccountCommonActivity4.f13353v2 = str5;
                            if (samsungAccountCommonActivity4.f13352u2.length() == 0) {
                                Log.i(str4, "accessToken is empty");
                            }
                            if (samsungAccountCommonActivity4.f13353v2.length() == 0) {
                                Log.i(str4, "apiServerUrl is empty");
                            }
                            TextExtractionDrawHelper textExtractionDrawHelper3 = samsungAccountCommonActivity4.f13351t2;
                            if (textExtractionDrawHelper3 != null) {
                                textExtractionDrawHelper3.startImageTranslation(new TranslationTokenInfo(samsungAccountCommonActivity4.f13354w2, "", "voeocpsgfr", samsungAccountCommonActivity4.f13352u2, samsungAccountCommonActivity4.f13353v2), new SamsungAccountCommonActivity$resultTokenAndRunTranslate$1$1());
                            }
                        }
                        break;
                }
            }
        });
        final int i14 = 3;
        this.f13349C2 = (C4451h) m2984v(new C0421a1(2), new InterfaceC4445b(this) { // from class: bj.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ SamsungAccountCommonActivity f5007b;

            {
                this.f5007b = this;
            }

            @Override // p133f.InterfaceC4445b
            /* JADX INFO: renamed from: c */
            public final void mo572c(Object obj) throws Exception {
                String stringExtra;
                String stringExtra2;
                String stringExtra3;
                String stringExtra4;
                C4444a c4444a = (C4444a) obj;
                switch (i14) {
                    case 0:
                        SamsungAccountCommonActivity samsungAccountCommonActivity = this.f5007b;
                        String str = samsungAccountCommonActivity.f13350s2;
                        Log.i(str, "Sign in popup result : " + c4444a.f21964a);
                        if (c4444a.f21964a != -1) {
                            TextExtractionDrawHelper textExtractionDrawHelper = samsungAccountCommonActivity.f13351t2;
                            if (textExtractionDrawHelper != null) {
                                textExtractionDrawHelper.finishTranslate();
                            }
                        } else {
                            Log.i(str, "launch get token and run translate");
                            Intent intent = new Intent("com.msc.action.samsungaccount.REQUEST_ACCESSTOKEN");
                            intent.putExtra("client_id", "voeocpsgfr");
                            intent.putExtra("additional", new String[]{"server_url", "api_server_url"});
                            samsungAccountCommonActivity.f13349C2.mo1469a(intent);
                        }
                        break;
                    case 1:
                        SamsungAccountCommonActivity samsungAccountCommonActivity2 = this.f5007b;
                        Log.i(samsungAccountCommonActivity2.f13350s2, "Intelligence setting result : " + c4444a.f21964a);
                        if (c4444a.f21964a != -1) {
                            TextExtractionDrawHelper textExtractionDrawHelper2 = samsungAccountCommonActivity2.f13351t2;
                            if (textExtractionDrawHelper2 != null) {
                                textExtractionDrawHelper2.finishTranslate();
                            }
                        } else {
                            Intent intent2 = new Intent("com.msc.action.samsungaccount.SIGNIN_POPUP");
                            intent2.putExtra("client_id", "voeocpsgfr");
                            samsungAccountCommonActivity2.f13348B2.mo1469a(intent2);
                        }
                        break;
                    case 2:
                        SamsungAccountCommonActivity samsungAccountCommonActivity3 = this.f5007b;
                        String str2 = samsungAccountCommonActivity3.f13350s2;
                        int i15 = c4444a.f21964a;
                        Intent intent3 = c4444a.f21965b;
                        Log.i(str2, "token result : " + i15);
                        if (c4444a.f21964a == -1) {
                            String str3 = "";
                            if (intent3 == null || (stringExtra = intent3.getStringExtra("access_token")) == null) {
                                stringExtra = "";
                            }
                            samsungAccountCommonActivity3.f13352u2 = stringExtra;
                            if (intent3 != null && (stringExtra2 = intent3.getStringExtra("api_server_url")) != null) {
                                str3 = stringExtra2;
                            }
                            samsungAccountCommonActivity3.f13353v2 = str3;
                            if (samsungAccountCommonActivity3.f13352u2.length() == 0) {
                                Log.i(str2, "accessToken is empty");
                            }
                            if (samsungAccountCommonActivity3.f13353v2.length() == 0) {
                                Log.i(str2, "apiServerUrl is empty");
                            }
                        }
                        break;
                    default:
                        SamsungAccountCommonActivity samsungAccountCommonActivity4 = this.f5007b;
                        String str4 = samsungAccountCommonActivity4.f13350s2;
                        int i16 = c4444a.f21964a;
                        Intent intent4 = c4444a.f21965b;
                        Log.i(str4, "Token and run translate result : " + i16);
                        if (c4444a.f21964a == -1) {
                            String str5 = "";
                            if (intent4 == null || (stringExtra3 = intent4.getStringExtra("access_token")) == null) {
                                stringExtra3 = "";
                            }
                            samsungAccountCommonActivity4.f13352u2 = stringExtra3;
                            if (intent4 != null && (stringExtra4 = intent4.getStringExtra("api_server_url")) != null) {
                                str5 = stringExtra4;
                            }
                            samsungAccountCommonActivity4.f13353v2 = str5;
                            if (samsungAccountCommonActivity4.f13352u2.length() == 0) {
                                Log.i(str4, "accessToken is empty");
                            }
                            if (samsungAccountCommonActivity4.f13353v2.length() == 0) {
                                Log.i(str4, "apiServerUrl is empty");
                            }
                            TextExtractionDrawHelper textExtractionDrawHelper3 = samsungAccountCommonActivity4.f13351t2;
                            if (textExtractionDrawHelper3 != null) {
                                textExtractionDrawHelper3.startImageTranslation(new TranslationTokenInfo(samsungAccountCommonActivity4.f13354w2, "", "voeocpsgfr", samsungAccountCommonActivity4.f13352u2, samsungAccountCommonActivity4.f13353v2), new SamsungAccountCommonActivity$resultTokenAndRunTranslate$1$1());
                            }
                        }
                        break;
                }
            }
        });
    }

    @Override // p228j.AbstractActivityC5956p, androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        boolean z9 = this.f13355x2;
        HashMap map = SamsungAnalyticsUtils.f12841a;
        SmartCaptureSamsungAnalyticsUtils.m6196b("600", "6003", z9 ? "Yes" : "No");
    }
}
