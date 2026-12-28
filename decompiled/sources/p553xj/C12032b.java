package p553xj;

import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.screenshot.textextraction.TextExtractionTaskExecutor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: xj.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C12032b implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45831a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TextExtractionTaskExecutor.TextExtractionTask f45832b;

    public /* synthetic */ C12032b(TextExtractionTaskExecutor.TextExtractionTask textExtractionTask, int i11) {
        this.f45831a = i11;
        this.f45832b = textExtractionTask;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f45831a) {
            case 0:
                TextExtractionTaskExecutor.f15175a.getClass();
                TextExtractionTaskExecutor.TextExtractionTask textExtractionTask = this.f45832b;
                if (TextExtractionTaskExecutor.m7443a(textExtractionTask)) {
                    Log.m6504d("TextExtractionTaskExecutor", "Task completed -> full release");
                    textExtractionTask.f15180b.invoke();
                    TextExtractionTaskExecutor.f15177c.set(null);
                    TextExtractionTaskExecutor.f15176b.set(null);
                } else {
                    Log.m6504d("TextExtractionTaskExecutor", "Newer task is running");
                }
                break;
            default:
                TextExtractionTaskExecutor.f15175a.getClass();
                TextExtractionTaskExecutor.TextExtractionTask textExtractionTask2 = this.f45832b;
                if (TextExtractionTaskExecutor.m7443a(textExtractionTask2)) {
                    Log.m6504d("TextExtractionTaskExecutor", "Task completed -> full release");
                    textExtractionTask2.f15180b.invoke();
                    TextExtractionTaskExecutor.f15177c.set(null);
                    TextExtractionTaskExecutor.f15176b.set(null);
                } else {
                    Log.m6504d("TextExtractionTaskExecutor", "Newer task is running");
                }
                break;
        }
        return Unit.f28134a;
    }
}
