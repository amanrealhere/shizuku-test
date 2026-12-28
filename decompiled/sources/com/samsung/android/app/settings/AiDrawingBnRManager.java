package com.samsung.android.app.settings;

import android.content.Context;
import android.os.Bundle;
import com.samsung.android.app.smartcapture.baseutil.backupandrestore.BackupNRestoreManager;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.lib.episode.Scene;
import com.samsung.android.lib.episode.SceneResult;
import java.util.ArrayList;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public class AiDrawingBnRManager extends BackupNRestoreManager {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f9956a;

    public AiDrawingBnRManager() {
        Logger.f13199a.getClass();
        this.f9956a = Logger.Companion.m6513b("AiDrawingBnRManager");
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.backupandrestore.BackupNRestoreManager
    /* JADX INFO: renamed from: a */
    public final ArrayList mo5468a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("/SamsungCapture/AiDrawing/AiDrawingMode");
        return arrayList;
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.backupandrestore.BackupNRestoreManager
    /* JADX INFO: renamed from: b */
    public final Scene.Builder mo5469b(Context context, String str) {
        Scene.Builder builder = new Scene.Builder(str);
        str.getClass();
        if (!str.equals("/SamsungCapture/AiDrawing/AiDrawingMode")) {
            return null;
        }
        builder.setValue(Boolean.valueOf(context.getContentResolver().call("com.samsung.android.aidrawing.ConfigProvider", "drawing_assist_config_get", (String) null, (Bundle) null).getBoolean("is_enabled")));
        builder.setDefault(false);
        return builder;
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.backupandrestore.BackupNRestoreManager
    /* JADX INFO: renamed from: c */
    public final SceneResult.Builder mo5470c(Context context, Scene scene) {
        SceneResult.Builder builder = new SceneResult.Builder(scene.getKey());
        String key = scene.getKey();
        key.getClass();
        if (!key.equals("/SamsungCapture/AiDrawing/AiDrawingMode")) {
            return null;
        }
        boolean valueBoolean = scene.getValueBoolean(false);
        if (scene.isDefault()) {
            builder.setResult(SceneResult.ResultType.RESULT_SKIP).setErrorType(SceneResult.ErrorType.DEFAULT_VALUE);
            return builder;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_enabled", valueBoolean);
            context.getContentResolver().call("com.samsung.android.app.sketchbook.ConfigProvider", "drawing_assist_config_set", (String) null, bundle);
            builder.setResult(SceneResult.ResultType.RESULT_OK);
            return builder;
        } catch (Exception e2) {
            this.f9956a.mo6510b(AbstractC10177l0.m19440f(e2, "setValues error : "), new Object[0]);
            return builder;
        }
    }
}
