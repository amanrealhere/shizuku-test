package gl;

import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.ENTITY_TYPE;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.EntropicEntityExtractor;
import com.samsung.android.sdk.routines.p070v3.template.RadioTemplate;
import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: gl.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5140a implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24082a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f24083b;

    public /* synthetic */ C5140a(int i11, ArrayList arrayList) {
        this.f24082a = i11;
        this.f24083b = arrayList;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i11 = this.f24082a;
        ArrayList arrayList = this.f24083b;
        switch (i11) {
            case 0:
                Pattern pattern = EntropicEntityExtractor.f17444a;
                arrayList.add(((ENTITY_TYPE) obj).mo8202a());
                break;
            case 1:
                RadioTemplate.m8682a(arrayList, (String) obj);
                break;
            default:
                RadioTemplate.RadioItem radioItem = (RadioTemplate.RadioItem) obj;
                arrayList.add(radioItem.f18227a + ";" + radioItem.f18228b);
                break;
        }
    }
}
