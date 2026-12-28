package com.samsung.android.app.sdk.deepsky.contract.search;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/search/Validate;", "", "<init>", "()V", "Companion", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class Validate {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u0004\u001a\u0002H\u0005\"\b\b\u0000\u0010\u0005*\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u0001H\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\tJ\"\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\f2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0087\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/search/Validate$Companion;", "", "<init>", "()V", "notNull", "T", "value", "lazyMessage", "Lkotlin/Function0;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "checkTrue", "", "", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void checkTrue(boolean value, Function0 lazyMessage) {
            AbstractC6405j.m14278f(lazyMessage, "lazyMessage");
            if (!value) {
                throw new SearchException(lazyMessage.invoke().toString());
            }
        }

        public final <T> T notNull(T value, Function0 lazyMessage) {
            AbstractC6405j.m14278f(lazyMessage, "lazyMessage");
            if (value != null) {
                return value;
            }
            throw new SearchException(lazyMessage.invoke().toString());
        }

        private Companion() {
        }
    }

    public static final void checkTrue(boolean z9, Function0 function0) {
        INSTANCE.checkTrue(z9, function0);
    }

    public static final <T> T notNull(T t5, Function0 function0) {
        return (T) INSTANCE.notNull(t5, function0);
    }
}
