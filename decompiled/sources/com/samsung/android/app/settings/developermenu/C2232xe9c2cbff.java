package com.samsung.android.app.settings.developermenu;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: com.samsung.android.app.settings.developermenu.DeveloperMenuScreenshotHistoryKt$ScreenshotHistoryDialog$lambda$5$0$0$$inlined$items$default$3 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m14256d2 = {"T", "", "index", "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m14257k = 3, m14258mv = {2, 2, 0})
public final class C2232xe9c2cbff extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Function1 f10086b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List f10087c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2232xe9c2cbff(List list, Function1 function1) {
        super(1);
        this.f10086b = function1;
        this.f10087c = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return this.f10086b.invoke(this.f10087c.get(((Number) obj).intValue()));
    }
}
