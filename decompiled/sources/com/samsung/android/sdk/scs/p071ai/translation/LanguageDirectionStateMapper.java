package com.samsung.android.sdk.scs.p071ai.translation;

import com.samsung.android.sivs.p073ai.sdkcommon.translation.LanguageDirection;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
class LanguageDirectionStateMapper {
    public static Map<LanguageDirection, LanguageDirectionState> from(Map<LanguageDirection, Integer> map) {
        final HashMap map2 = new HashMap();
        map.entrySet().forEach(new Consumer() { // from class: com.samsung.android.sdk.scs.ai.translation.a
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                LanguageDirectionStateMapper.lambda$from$0(map2, (Map.Entry) obj);
            }
        });
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$from$0(Map map, Map.Entry entry) {
        map.put((LanguageDirection) entry.getKey(), LanguageDirectionState.from(((Integer) entry.getValue()).intValue()));
    }
}
