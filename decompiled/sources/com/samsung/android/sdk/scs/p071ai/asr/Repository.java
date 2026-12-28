package com.samsung.android.sdk.scs.p071ai.asr;

import android.content.SharedPreferences;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.ServerFeature;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.ServerType;
import java.util.Optional;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
interface Repository {
    public static final Repository settings = new SharedPrefRepository();

    public static class SharedPrefRepository implements Repository {
        private static final String KEY_SERVER_TYPE = "server_type";
        private static final String POSTFIX_IS_DEFAULT = "_is_default";
        private static final int VERSION = 1;
        private final String TAG;
        private final String prefName;
        private final SharedPreferences sharedPrefSupplier;

        public /* synthetic */ SharedPrefRepository() {
            this("scs_asr_settings");
        }

        private String getKey(String str, ServerFeature serverFeature) {
            StringBuilder sbM170v = AbstractC0073a.m170v(str);
            sbM170v.append(serverFeature.ordinal());
            return sbM170v.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ ServerType lambda$getServerType$1(ServerFeature serverFeature, SharedPreferences sharedPreferences, String str, String str2) {
            return new ServerType(serverFeature, str2, sharedPreferences.getBoolean(str + POSTFIX_IS_DEFAULT, false));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ ServerType lambda$getServerType$2(String str, ServerFeature serverFeature, SharedPreferences sharedPreferences) {
            return (ServerType) Optional.ofNullable(sharedPreferences.getString(str, null)).map(new C2946i(serverFeature, sharedPreferences, str, 0)).orElse(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ SharedPreferences.Editor lambda$setServerType$0(ServerType serverType, String str, SharedPreferences.Editor editor) {
            if (serverType == null) {
                editor.remove(str);
                editor.remove(str + POSTFIX_IS_DEFAULT);
                return editor;
            }
            editor.putString(str, serverType.getName());
            editor.putBoolean(str + POSTFIX_IS_DEFAULT, serverType.isDefault());
            return editor;
        }

        @Override // com.samsung.android.sdk.scs.p071ai.asr.Repository
        public ServerType getServerType(ServerFeature serverFeature) {
            return (ServerType) Optional.ofNullable(this.sharedPrefSupplier).map(new C2947j(getKey("server_type", serverFeature), serverFeature)).orElse(null);
        }

        @Override // com.samsung.android.sdk.scs.p071ai.asr.Repository
        public boolean setServerType(ServerFeature serverFeature, ServerType serverType) {
            try {
                Log.m9293i(this.TAG, "setServerType " + serverFeature + ArcCommonLog.TAG_COMMA + serverType);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (serverFeature == null) {
                return false;
            }
            try {
                return ((Boolean) Optional.ofNullable(this.sharedPrefSupplier).map(new C2944g(4)).map(new C2947j(serverType, getKey("server_type", serverFeature))).map(new C2944g(5)).orElse(Boolean.FALSE)).booleanValue();
            } catch (Exception e11) {
                Log.m9294w(this.TAG, "Failed to set server type " + e11.getMessage());
                return false;
            }
        }

        private SharedPrefRepository(String str) {
            String strM19441g = AbstractC10177l0.m19441g(str, "_1");
            this.prefName = strM19441g;
            String strM8492i = AbstractC2834b.m8492i("SharedPrefRepository@", str);
            this.TAG = strM8492i;
            this.sharedPrefSupplier = Environment.getContext().getSharedPreferences(str, 0);
            Log.m9293i(strM8492i, "created  " + strM19441g);
        }
    }

    ServerType getServerType(ServerFeature serverFeature);

    boolean setServerType(ServerFeature serverFeature, ServerType serverType);
}
