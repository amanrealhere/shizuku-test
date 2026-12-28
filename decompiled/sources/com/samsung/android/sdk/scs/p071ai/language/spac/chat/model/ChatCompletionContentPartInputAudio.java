package com.samsung.android.sdk.scs.p071ai.language.spac.chat.model;

/* JADX INFO: loaded from: classes2.dex */
public final class ChatCompletionContentPartInputAudio {
    private final InputAudio inputAudio;

    public static final class Builder {
        private InputAudio inputAudio;

        public ChatCompletionContentPartInputAudio build() {
            return new ChatCompletionContentPartInputAudio(this, 0);
        }

        public Builder inputAudio(InputAudio inputAudio) {
            this.inputAudio = inputAudio;
            return this;
        }
    }

    public static final class Format {
        private final String value;
        public static final Format WAV = new Format("wav");
        public static final Format MP3 = new Format("mp3");

        private Format(String str) {
            this.value = (String) SpacValues.required(str, "value");
        }

        /* JADX INFO: renamed from: of */
        public static Format m9067of(String str) {
            return new Format(str);
        }

        public String asString() {
            return this.value;
        }

        public boolean equals(Object obj) {
            return (obj instanceof Format) && this.value.equals(((Format) obj).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return this.value;
        }
    }

    public static final class InputAudio {
        private final String data;
        private final Format format;

        public static final class Builder {
            private String data;
            private Format format;

            public InputAudio build() {
                return new InputAudio(this, 0);
            }

            public Builder data(String str) {
                this.data = str;
                return this;
            }

            public Builder format(Format format) {
                this.format = format;
                return this;
            }
        }

        public /* synthetic */ InputAudio(Builder builder, int i11) {
            this(builder);
        }

        public static Builder builder() {
            return new Builder();
        }

        public String data() {
            return this.data;
        }

        public Format format() {
            return this.format;
        }

        private InputAudio(Builder builder) {
            this.data = (String) SpacValues.required(builder.data, "data");
            this.format = (Format) SpacValues.required(builder.format, "format");
        }
    }

    public /* synthetic */ ChatCompletionContentPartInputAudio(Builder builder, int i11) {
        this(builder);
    }

    public static Builder builder() {
        return new Builder();
    }

    public InputAudio inputAudio() {
        return this.inputAudio;
    }

    public String type() {
        return "input_audio";
    }

    private ChatCompletionContentPartInputAudio(Builder builder) {
        this.inputAudio = (InputAudio) SpacValues.required(builder.inputAudio, "inputAudio");
    }
}
