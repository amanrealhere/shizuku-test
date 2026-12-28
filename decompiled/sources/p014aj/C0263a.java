package p014aj;

import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.baseutil.reflections.MultiWindowManagerReflection;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.GlobalScreenshotFileManager;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForStandAlone;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import p034bl.C1140a;

/* JADX INFO: renamed from: aj.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0263a implements BiConsumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f775a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f776b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f777c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f778d;

    public /* synthetic */ C0263a(Object obj, Object obj2, Object obj3, int i11) {
        this.f775a = i11;
        this.f776b = obj;
        this.f777c = obj2;
        this.f778d = obj3;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.f775a) {
            case 0:
                final MultiWindowManagerReflection multiWindowManagerReflection = (MultiWindowManagerReflection) this.f776b;
                final Rect rect = (Rect) this.f777c;
                final ArrayList arrayList = (ArrayList) this.f778d;
                final String str = (String) obj;
                List list = (List) obj2;
                if (list != null && !list.isEmpty()) {
                    list.forEach(new Consumer() { // from class: aj.b
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj3) {
                            Rect rect2 = (Rect) obj3;
                            if (rect2 != null) {
                                rect2.setIntersect(rect2, rect);
                                arrayList.add(rect2);
                                multiWindowManagerReflection.f13340f.add(str);
                            }
                        }
                    });
                    break;
                }
                break;
            default:
                MainUiViewForStandAlone mainUiViewForStandAlone = (MainUiViewForStandAlone) this.f776b;
                mainUiViewForStandAlone.f14730M2.m7446a(null, new C1140a(mainUiViewForStandAlone, (TextData) obj, (List) this.f777c, (GlobalScreenshotFileManager.ScreenshotFileState) this.f778d, (Boolean) obj2), mainUiViewForStandAlone.f14783L);
                break;
        }
    }
}
