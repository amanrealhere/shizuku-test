package com.samsung.android.sdk.scs.p071ai.visual;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.gateway.AiServiceExecutorFactory;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageEditorConst;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class ImageEditorParamUtils {
    private static final EnumMap<AiServiceExecutorFactory.ServiceType, Map<Integer, String>> FEATURE_MAP;
    private static final String TAG = "ImageEditorParamUtils";

    static {
        EnumMap<AiServiceExecutorFactory.ServiceType, Map<Integer, String>> enumMap = new EnumMap<>(AiServiceExecutorFactory.ServiceType.class);
        FEATURE_MAP = enumMap;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map.put(0, "FEATURE_PORTRAIT");
        map.put(1, "FEATURE_SKETCH_TO_IMAGE");
        map.put(2, "FEATURE_SKETCH_GUIDE_EDITING");
        map.put(6, "FEATURE_GEN_STICKER");
        map.put(7, "FEATURE_IMAGE_CONVERSION");
        map.put(8, "FEATURE_PET_PORTRAIT");
        map.put(9, "FEATURE_RESTYLING");
        map.put(12, "FEATURE_DESIGN_IMAGE");
        map.put(13, "FEATURE_DESIGN_STICKER");
        map.put(14, "FEATURE_DESIGN_CUSTOM_STYLE_DRAWING");
        map.put(15, "FEATURE_RECOMPOSITION");
        map.put(16, "FEATURE_DESIGN_ARTWORK");
        map2.put(4, "FEATURE_WALLPAPER");
        map2.put(0, "FEATURE_PORTRAIT_ON_DEVICE");
        map2.put(1, "FEATURE_SKETCH_TO_IMAGE_ON_DEVICE");
        map2.put(2, "FEATURE_SKETCH_GUIDE_EDITING_ON_DEVICE");
        map2.put(3, "FEATURE_GEN_EDIT_ON_DEVICE");
        map2.put(5, "FEATURE_PORTRAIT_RELIGHT_ON_DEVICE");
        map2.put(7, "FEATURE_IMAGE_CONVERSION_ON_DEVICE");
        map2.put(11, "FEATURE_AI_ERASER_ON_DEVICE");
        map2.put(10, "FEATURE_HARMONIZATION_ON_DEVICE");
        map2.put(8, "FEATURE_PET_PORTRAIT_ON_DEVICE");
        enumMap.put(AiServiceExecutorFactory.ServiceType.CLOUD_CORE, map);
        enumMap.put(AiServiceExecutorFactory.ServiceType.AI_CORE, map2);
    }

    private ImageEditorParamUtils() {
    }

    private static Bitmap asSharedCompat(Bitmap bitmap) {
        if (!bitmap.isMutable()) {
            return bitmap;
        }
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        return bitmap.copy(config, false);
    }

    public static String getFeatureName(int i11, AiServiceExecutorFactory.ServiceType serviceType) {
        return getFeatureName(i11, serviceType, null);
    }

    public static void toBundle(Bundle bundle, VisualAppInfo visualAppInfo) {
        bundle.putString("api-key", visualAppInfo.getApiKey());
        bundle.putString("package-signing-key", visualAppInfo.getSigningKey());
        bundle.putString("ssp-app-id", visualAppInfo.getAppId());
        bundle.putString("package-name", visualAppInfo.getPackageName());
        bundle.putString("ssp-access-token", visualAppInfo.getAccessToken());
        bundle.putString("ssp-user-id", visualAppInfo.getUserId());
        bundle.putString("ssp-server-url", visualAppInfo.getServerUrl());
        bundle.putString("ssp-account-type", visualAppInfo.getAccountType());
    }

    public static void transformBitmapsInBundle(Bundle bundle) {
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj instanceof Bitmap) {
                try {
                    bundle.putParcelable(str, ((Bitmap) obj).asShared());
                } catch (Exception e2) {
                    Log.m9292e(TAG, "Failed to create shared Bitmap", e2);
                }
            }
        }
    }

    public static String getFeatureName(int i11, AiServiceExecutorFactory.ServiceType serviceType, Bundle bundle) {
        Map<Integer, String> map = FEATURE_MAP.get(serviceType);
        Objects.requireNonNull(map);
        String orDefault = map.getOrDefault(Integer.valueOf(i11), null);
        if (orDefault != null) {
            return ("FEATURE_SKETCH_GUIDE_EDITING".equals(orDefault) && bundle != null && bundle.containsKey(ImageEditorConst.KEY_PARAM_ALPHA_RECT_LIST)) ? "FEATURE_SKETCH_GUIDE_EDITING_CROPPING_RECT" : orDefault;
        }
        throw new IllegalStateException(AbstractC8471a.m17545f(i11, "Unexpected value: "));
    }
}
