package com.samsung.android.aidrawing.provider;

import android.content.Context;
import com.samsung.android.aidrawing.common.rune.AiDrawingRune;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.settings.external.DynamicMenuData;
import com.samsung.android.settings.external.ExternalSettingsProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/provider/GalaxyAiGuideProvider;", "Lcom/samsung/android/settings/external/ExternalSettingsProvider;", "<init>", "()V", "Companion", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class GalaxyAiGuideProvider extends ExternalSettingsProvider {

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/aidrawing/provider/GalaxyAiGuideProvider$Companion;", "", "<init>", "()V", "APP_KEY", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    @Override // com.samsung.android.settings.external.ExternalSettingsProvider
    public final boolean onCheckedChanged(String str, boolean z9) {
        return false;
    }

    @Override // com.samsung.android.settings.external.ExternalSettingsProvider
    public final void onCreateData() {
        String string;
        String string2;
        AiDrawingRune.f8676a.getClass();
        DynamicMenuData.Builder visible = new DynamicMenuData.Builder().setKey("key_air_command").setVisible(AiDrawingRune.f8681f);
        Context context = getContext();
        String str = "";
        if (context == null || (string = context.getString(R.string.settings_ai_drawing_title)) == null) {
            string = "";
        }
        DynamicMenuData.Builder title = visible.setTitle(string);
        Context context2 = getContext();
        if (context2 != null && (string2 = context2.getString(R.string.ai_drawing_transform_simple_drawings_description)) != null) {
            str = string2;
        }
        DynamicMenuData dynamicMenuDataBuild = title.setSummary(str).build();
        AbstractC6405j.m14275c(dynamicMenuDataBuild);
        addMenuData(dynamicMenuDataBuild);
    }
}
