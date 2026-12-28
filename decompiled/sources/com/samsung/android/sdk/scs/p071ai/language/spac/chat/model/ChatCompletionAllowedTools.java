package com.samsung.android.sdk.scs.p071ai.language.spac.chat.model;

import com.samsung.android.lvmmanager.utils.logger.C2829a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class ChatCompletionAllowedTools {
    private final Mode mode;
    private final List<Tool> tools;

    public static final class Builder {
        private Mode mode;
        private final List<Tool> tools = new ArrayList();

        public Builder addTool(Tool tool) {
            this.tools.add(tool);
            return this;
        }

        public ChatCompletionAllowedTools build() {
            return new ChatCompletionAllowedTools(this, 0);
        }

        public Builder mode(Mode mode) {
            this.mode = mode;
            return this;
        }

        public Builder tools(List<Tool> list) {
            this.tools.clear();
            if (list != null) {
                this.tools.addAll(list);
            }
            return this;
        }
    }

    public enum Mode {
        AUTO,
        REQUIRED
    }

    public static final class Tool {
        private final Map<String, String> additionalProperties;

        public static final class Builder {
            private final Map<String, String> values = new LinkedHashMap();

            public Tool build() {
                return new Tool(this, 0);
            }

            public Builder putAdditionalProperty(String str, String str2) {
                this.values.put(str, str2);
                return this;
            }
        }

        public /* synthetic */ Tool(Builder builder, int i11) {
            this(builder);
        }

        public static Builder builder() {
            return new Builder();
        }

        public Map<String, String> additionalProperties() {
            return this.additionalProperties;
        }

        public Builder toBuilder() {
            Builder builder = builder();
            Map<String, String> map = this.additionalProperties;
            Objects.requireNonNull(builder);
            map.forEach(new C2829a(3, builder));
            return builder;
        }

        private Tool(Builder builder) {
            this.additionalProperties = Map.copyOf(builder.values);
        }
    }

    public /* synthetic */ ChatCompletionAllowedTools(Builder builder, int i11) {
        this(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public Mode mode() {
        return this.mode;
    }

    public Builder toBuilder() {
        return builder().mode(this.mode).tools(this.tools);
    }

    public List<Tool> tools() {
        return this.tools;
    }

    private ChatCompletionAllowedTools(Builder builder) {
        this.mode = (Mode) SpacValues.required(builder.mode, "mode");
        this.tools = SpacValues.list(builder.tools);
    }
}
