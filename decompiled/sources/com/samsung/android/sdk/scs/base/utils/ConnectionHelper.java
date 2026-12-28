package com.samsung.android.sdk.scs.base.utils;

import android.content.Intent;

/* JADX INFO: loaded from: classes2.dex */
public class ConnectionHelper {
    public static Intent getC2PAServiceIntent() {
        Intent intent = new Intent(BaseConstants.SERVICE_ACTION.ACTION_CONTENT_AUTHENTICATION_SERVICE);
        intent.setPackage(BaseConstants.PACKAGE_INFO.PACKAGE_VISUAL_CLOUD_CORE_SERVICES);
        return intent;
    }

    public static Intent getDownloadCoreServiceIntent() {
        Intent intent = new Intent(BaseConstants.SERVICE_ACTION.ACTION_DOWNLOAD_SERVICE);
        intent.setPackage(BaseConstants.PACKAGE_INFO.PACKAGE_AICORE_SERVICES);
        return intent;
    }

    public static Intent getDownloadServiceIntent() {
        Intent intent = new Intent(BaseConstants.SERVICE_ACTION.ACTION_DOWNLOAD_SERVICE);
        intent.setPackage(BaseConstants.PACKAGE_INFO.PACKAGE_VISUAL_CLOUD_CORE_SERVICES);
        return intent;
    }

    public static Intent getImageEditorServiceIntent() {
        Intent intent = new Intent(BaseConstants.SERVICE_ACTION.ACTION_IMAGE_EDITOR_SERVICE);
        intent.setPackage(BaseConstants.PACKAGE_INFO.PACKAGE_VISUAL_CLOUD_CORE_SERVICES);
        return intent;
    }

    public static Intent getNaturalLanguageServiceIntent() {
        Intent intent = new Intent(BaseConstants.SERVICE_ACTION.ACTION_TEXT_SERVICE);
        intent.setPackage(BaseConstants.PACKAGE_INFO.PACKAGE_CORE_SERVICES);
        return intent;
    }

    public static Intent getPortraitServiceIntent() {
        Intent intent = new Intent(BaseConstants.SERVICE_ACTION.ACTION_PORTRAIT_SERVICE);
        intent.setPackage(BaseConstants.PACKAGE_INFO.PACKAGE_VISUAL_CLOUD_CORE_SERVICES);
        return intent;
    }

    public static Intent getPrerequisiteServiceIntent() {
        Intent intent = new Intent(BaseConstants.SERVICE_ACTION.ACTION_PREREQUISITE_SERVICE);
        intent.setPackage(BaseConstants.PACKAGE_INFO.PACKAGE_VISUAL_CLOUD_CORE_SERVICES);
        return intent;
    }

    public static Intent getSuggestionServiceIntent() {
        Intent intent = new Intent(BaseConstants.SERVICE_ACTION.ACTION_SUGGESTION_SERVICE);
        intent.setPackage(BaseConstants.PACKAGE_INFO.PACKAGE_CORE_SERVICES);
        return intent;
    }

    public static Intent getTextToSpeechServiceIntent() {
        Intent intent = new Intent(BaseConstants.SERVICE_ACTION.ACTION_TEXT_TO_SPEECH_SERVICE);
        intent.setPackage(BaseConstants.PACKAGE_INFO.PACKAGE_SIVS_SERVICES);
        return intent;
    }

    public static Intent getTextToSpeechServiceIntentForExternal() {
        Intent intent = new Intent(BaseConstants.SERVICE_ACTION.ACTION_TEXT_TO_SPEECH_SERVICE_FOR_EXTERNAL);
        intent.setPackage(BaseConstants.PACKAGE_INFO.PACKAGE_SIVS_SERVICES);
        return intent;
    }

    public static Intent getTranslationServiceIntent() {
        Intent intent = new Intent(BaseConstants.SERVICE_ACTION.ACTION_TRANSLATION_SERVICE);
        intent.setPackage(BaseConstants.PACKAGE_INFO.PACKAGE_SIVS_SERVICES);
        return intent;
    }

    public static Intent getTranslationServiceIntentForExternal() {
        Intent intent = new Intent(BaseConstants.SERVICE_ACTION.ACTION_TRANSLATION_SERVICE_FOR_EXTERNAL);
        intent.setPackage(BaseConstants.PACKAGE_INFO.PACKAGE_SIVS_SERVICES);
        return intent;
    }

    public static Intent getVisionServiceIntent() {
        Intent intent = new Intent(BaseConstants.SERVICE_ACTION.ACTION_VISION_SERVICE);
        intent.setPackage(BaseConstants.PACKAGE_INFO.PACKAGE_CORE_SERVICES);
        return intent;
    }

    public static Intent getWallpaperServiceIntent() {
        Intent intent = new Intent(BaseConstants.SERVICE_ACTION.ACTION_WALLPAPER_SERVICE);
        intent.setPackage(BaseConstants.PACKAGE_INFO.PACKAGE_AICORE_SERVICES);
        return intent;
    }
}
