package p221ik;

import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureConstants;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.p064ia.support.C2740a;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Objects;
import java.util.stream.Stream;

/* JADX INFO: renamed from: ik.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5682c implements FilenameFilter {
    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        String[] strArr = SmartClipMainService.f15702D2;
        Stream stream = SmartCaptureConstants.f13409a.stream();
        Objects.requireNonNull(str);
        return stream.anyMatch(new C2740a(8, str)) && str.endsWith(".gif");
    }
}
