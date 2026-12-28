package com.samsung.android.app.sdk.deepsky.contract.search;

import com.samsung.android.sdk.scs.p071ai.downloader.ModelDownloader;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/search/Command;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "UNKNOWN", "STATE", "CANCEL", "Companion", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public enum Command {
    UNKNOWN(ModelDownloader.MODEL_FEATURE_UNKNOWN),
    STATE("state"),
    CANCEL(Contract.COMMAND_ID_CANCEL);

    private final String id;
    private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/search/Command$Companion;", "", "<init>", "()V", "fromId", "Lcom/samsung/android/app/sdk/deepsky/contract/search/Command;", "id", "", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0020  */
        /* JADX WARN: Code duplicated, block: B:12:0x0023 A[RETURN] */
        public final Command fromId(String id2) {
            AbstractC6405j.m14278f(id2, "id");
            for (Command command : Command.values()) {
                if (AbstractC6405j.m14274b(command.getId(), id2)) {
                    if (command == null) {
                        return Command.UNKNOWN;
                    }
                    return command;
                }
            }
            command = null;
            if (command == null) {
                return Command.UNKNOWN;
            }
            return command;
        }

        private Companion() {
        }
    }

    Command(String str) {
        this.id = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getId() {
        return this.id;
    }
}
