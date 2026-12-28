package com.samsung.android.p064ia.support;

import android.app.Activity;
import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import com.samsung.android.aicraft.support.C2067a;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.C2157e;
import com.samsung.android.security.keystore.AttestationUtils;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes.dex */
public class IntelligentAnalyticsHelper {
    private static final int BATCH_MAX_COUNT = 30;
    public static final int PP_REQUEST_CODE = 24;
    private static final String SIGNATURE_HASH_KEY = "4482aa28c6b87cbbd10a0012a8158360f29664fbf793b65b80038740103c1564";
    private static final String TAG = "IA_HELPER";
    private final Context mContext;

    public IntelligentAnalyticsHelper(Context context) {
        this.mContext = context;
    }

    private Bundle buildBundle(IaLog iaLog) {
        Bundle bundle = new Bundle();
        final Bundle bundle2 = new Bundle();
        final Bundle bundle3 = new Bundle();
        String str = iaLog.title;
        if (str != null) {
            bundle.putString(IaConstants.KEY_TITLE, str);
        }
        String str2 = iaLog.description;
        if (str2 != null) {
            bundle.putString(IaConstants.KEY_DESCRIPTION, str2);
        }
        String str3 = iaLog.eventId;
        if (str3 != null) {
            bundle.putString(IaConstants.KEY_EVENT_ID, str3);
        }
        final int i11 = 0;
        iaLog.defaultGroup.logs.forEach(new C2067a(0, bundle2));
        iaLog.defaultGroup.uris.forEach(new BiConsumer(this) { // from class: com.samsung.android.ia.support.b

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ IntelligentAnalyticsHelper f17830b;

            {
                this.f17830b = this;
            }

            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                String str4 = (String) obj;
                Uri uri = (Uri) obj2;
                switch (i11) {
                    case 0:
                        this.f17830b.lambda$buildBundle$0(bundle2, str4, uri);
                        break;
                    default:
                        this.f17830b.lambda$buildBundle$1(bundle2, str4, uri);
                        break;
                }
            }
        });
        iaLog.defaultGroup.bitmaps.forEach(new C2067a(1, bundle2));
        bundle.putBundle("key_default_log", bundle2);
        iaLog.secureGroup.logs.forEach(new C2067a(0, bundle3));
        final int i12 = 1;
        iaLog.secureGroup.uris.forEach(new BiConsumer(this) { // from class: com.samsung.android.ia.support.b

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ IntelligentAnalyticsHelper f17830b;

            {
                this.f17830b = this;
            }

            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                String str4 = (String) obj;
                Uri uri = (Uri) obj2;
                switch (i12) {
                    case 0:
                        this.f17830b.lambda$buildBundle$0(bundle3, str4, uri);
                        break;
                    default:
                        this.f17830b.lambda$buildBundle$1(bundle3, str4, uri);
                        break;
                }
            }
        });
        iaLog.secureGroup.bitmaps.forEach(new C2067a(1, bundle3));
        bundle.putBundle("key_secure_log", bundle3);
        return bundle;
    }

    private boolean checkSignatures(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM);
            SigningInfo signingInfo = this.mContext.getPackageManager().getPackageInfo(str, 134217728).signingInfo;
            Arrays.stream(signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory()).forEach(new C2157e(messageDigest, arrayList));
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w(TAG, "IA Agent is not installed");
        } catch (Exception e2) {
            Log.e(TAG, "checkSignatures:", e2);
        }
        return arrayList.contains(SIGNATURE_HASH_KEY);
    }

    private String getIaAuthority() {
        Intent intent = new Intent();
        intent.setPackage(IaConstants.IA_PACKAGE);
        intent.setAction(IaConstants.ACTION_IA_SEND_EVENT);
        ResolveInfo resolveInfoOrElse = this.mContext.getPackageManager().queryIntentContentProviders(intent, 0).stream().filter(new C2740a(0, this)).findFirst().orElse(null);
        if (resolveInfoOrElse != null) {
            return resolveInfoOrElse.providerInfo.authority;
        }
        return null;
    }

    private ContentProviderClient getIaContentProviderClient() {
        String iaAuthority = getIaAuthority();
        if (iaAuthority == null) {
            return null;
        }
        return this.mContext.getContentResolver().acquireContentProviderClient(new Uri.Builder().scheme("content").authority(iaAuthority).build());
    }

    private void grandUriPermission(Uri uri) {
        this.mContext.grantUriPermission(IaConstants.IA_PACKAGE, uri, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildBundle$0(Bundle bundle, String str, Uri uri) {
        grandUriPermission(uri);
        bundle.putParcelable(str, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildBundle$1(Bundle bundle, String str, Uri uri) {
        grandUriPermission(uri);
        bundle.putParcelable(str, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$checkSignatures$3(MessageDigest messageDigest, ArrayList arrayList, Signature signature) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b9 : messageDigest.digest(signature.toCharsString().getBytes(Charset.defaultCharset()))) {
            sb2.append(Integer.toString((b9 & 255) + 256, 16).substring(1));
        }
        arrayList.add(sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$getIaAuthority$2(ResolveInfo resolveInfo) {
        return checkSignatures(resolveInfo.providerInfo.packageName);
    }

    private void sendLogs(List<IaLog> list, String str) {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i11 = 0;
        while (i11 < list.size()) {
            int i12 = i11 + 30;
            List<IaLog> listSubList = list.subList(i11, Math.min(i12, list.size()));
            ContentProviderClient iaContentProviderClient = getIaContentProviderClient();
            if (iaContentProviderClient == null) {
                Log.w(TAG, "sendLogsBatch: cannot find ia provider, method=" + str);
                if (iaContentProviderClient != null) {
                    iaContentProviderClient.close();
                    return;
                }
                return;
            }
            try {
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(listSubList.size());
                for (IaLog iaLog : listSubList) {
                    if (iaLog != null) {
                        arrayList.add(buildBundle(iaLog));
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList(IaConstants.KEY_EVENTS, arrayList);
                iaContentProviderClient.call(str, null, bundle);
                try {
                    iaContentProviderClient.close();
                } catch (Exception e2) {
                    Log.e(TAG, "sendLogsBatch (" + str + "): ", e2);
                }
                i11 = i12;
            } catch (Throwable th2) {
                if (iaContentProviderClient != null) {
                    try {
                        iaContentProviderClient.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    public IaStatus getStatus() {
        if (checkSignatures(IaConstants.IA_PACKAGE)) {
            return hasPpAgreement() ? IaStatus.AVAILABLE : IaStatus.PP_AGREEMENT_REQUIRED;
        }
        return IaStatus.UNAVAILABLE;
    }

    public boolean hasPpAgreement() {
        ContentProviderClient iaContentProviderClient = getIaContentProviderClient();
        if (iaContentProviderClient != null) {
            try {
                try {
                    Bundle bundleCall = iaContentProviderClient.call(IaConstants.METHOD_CHECK_PP_AGREEMENT, null, null);
                    if (bundleCall != null) {
                        return bundleCall.getBoolean(IaConstants.KEY_PP_AGREEMENT, false);
                    }
                } catch (Exception e2) {
                    Log.e(TAG, "hasPpAgreement: ", e2);
                }
            } finally {
                iaContentProviderClient.close();
            }
        }
        return false;
    }

    public void requestPpAgreement(Activity activity) {
        try {
            if (checkSignatures(IaConstants.IA_PACKAGE)) {
                Intent intent = new Intent();
                intent.setPackage(IaConstants.IA_PACKAGE);
                intent.setComponent(new ComponentName(IaConstants.IA_PACKAGE, IaConstants.CLASS_IA_PP_AGREEMENT));
                intent.putExtra(IaConstants.KEY_CALLING_PACKAGE, this.mContext.getPackageName());
                activity.startActivityForResult(intent, 24);
            }
        } catch (Exception e2) {
            Log.e(TAG, "requestPpAgreement: ", e2);
        }
    }

    public void sendToActivity(IaLog iaLog) {
        try {
            if (checkSignatures(IaConstants.IA_PACKAGE)) {
                Bundle bundleBuildBundle = buildBundle(iaLog);
                Intent intent = new Intent();
                intent.setPackage(IaConstants.IA_PACKAGE);
                intent.setComponent(new ComponentName(IaConstants.IA_PACKAGE, IaConstants.CLASS_IA_REQUEST));
                intent.putExtra(IaConstants.KEY_CALLING_PACKAGE, this.mContext.getPackageName());
                intent.putExtra(IaConstants.KEY_EVENT_ID, iaLog.eventId);
                intent.putExtra(IaConstants.KEY_EXTRA, bundleBuildBundle);
                intent.setFlags(268435456);
                this.mContext.startActivity(intent);
            }
        } catch (Exception e2) {
            Log.e(TAG, "sendToActivity: ", e2);
        }
    }

    public void sendToProvider(IaLog iaLog) {
        ContentProviderClient iaContentProviderClient = getIaContentProviderClient();
        if (iaContentProviderClient == null) {
            Log.w(TAG, "sendToProvider: cannot find ia provider");
            return;
        }
        try {
            try {
                iaContentProviderClient.call("method_send_event", iaLog.eventId, buildBundle(iaLog));
            } catch (Exception e2) {
                Log.e(TAG, "sendToProvider: ", e2);
            }
        } finally {
            iaContentProviderClient.close();
        }
    }

    public void sendToWidget(IaLog iaLog) {
        ContentProviderClient iaContentProviderClient = getIaContentProviderClient();
        if (iaContentProviderClient == null) {
            Log.w(TAG, "sendToWidget: cannot find ia provider");
            return;
        }
        try {
            try {
                iaContentProviderClient.call(IaConstants.METHOD_UPDATE_WIDGET_EVENT, iaLog.eventId, buildBundle(iaLog));
            } catch (Exception e2) {
                Log.e(TAG, "sendToWidget: ", e2);
            }
        } finally {
            iaContentProviderClient.close();
        }
    }

    public void sendUnstableToProvider(IaLog iaLog) {
        ContentProviderClient iaContentProviderClient = getIaContentProviderClient();
        if (iaContentProviderClient == null) {
            Log.w(TAG, "sendUnstableToProvider: cannot find ia provider");
            return;
        }
        try {
            try {
                iaContentProviderClient.call("method_send_event_unstable", iaLog.eventId, buildBundle(iaLog));
            } catch (Exception e2) {
                Log.e(TAG, "sendUnstableToProvider: ", e2);
            }
        } finally {
            iaContentProviderClient.close();
        }
    }

    public void sendToProvider(List<IaLog> list) {
        sendLogs(list, IaConstants.METHOD_SEND_EVENTS);
    }

    public void sendToWidget(List<IaLog> list) {
        sendLogs(list, IaConstants.METHOD_UPDATE_WIDGET_EVENTS);
    }

    public void sendUnstableToProvider(List<IaLog> list) {
        sendLogs(list, IaConstants.METHOD_SEND_EVENTS_UNSTABLE);
    }
}
