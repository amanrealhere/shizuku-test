package ck;

import com.samsung.android.app.SmartCaptureApplication;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarAddToMyCollectionButton;
import com.samsung.android.app.smartcapture.baseutil.log.FileLogger;
import com.samsung.android.app.smartcapture.screenwriter.common.file.ShareFileTask;
import java.io.File;
import java.io.FileFilter;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: ck.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1706a implements FileFilter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6745a;

    public /* synthetic */ C1706a(int i11) {
        this.f6745a = i11;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        switch (this.f6745a) {
            case 0:
                int i11 = ShareFileTask.f15479k;
                return file.isFile() && file.getName().startsWith("screenwriter_temp");
            case 1:
                return SmartCaptureApplication.cleanupGifCacheFromPreviousBoot$lambda$0(file);
            case 2:
                ToolbarAddToMyCollectionButton.Companion companion = ToolbarAddToMyCollectionButton.f11103g;
                if (file.isFile()) {
                    String name = file.getName();
                    AbstractC6405j.m14277e(name, "getName(...)");
                    if (AbstractC12172v.m21694o(name, "ai_select_for_memory", false) && file.lastModified() < System.currentTimeMillis() - 60000) {
                        return true;
                    }
                }
                return false;
            case 3:
                String name2 = file.getName();
                AbstractC6405j.m14277e(name2, "getName(...)");
                return AbstractC12172v.m21694o(name2, "bixby_image_", false);
            default:
                FileLogger.Companion companion2 = FileLogger.f13185l;
                if (file.isFile()) {
                    String name3 = file.getName();
                    AbstractC6405j.m14277e(name3, "getName(...)");
                    if (AbstractC12165o.m21672s(name3, "smartcapture_log_", false)) {
                        String name4 = file.getName();
                        AbstractC6405j.m14277e(name4, "getName(...)");
                        if (AbstractC12172v.m21686g(name4, ".txt", false)) {
                            return true;
                        }
                    }
                }
                return false;
        }
    }
}
