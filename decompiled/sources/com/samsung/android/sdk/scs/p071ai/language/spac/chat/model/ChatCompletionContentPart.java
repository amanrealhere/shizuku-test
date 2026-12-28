package com.samsung.android.sdk.scs.p071ai.language.spac.chat.model;

import android.os.ParcelFileDescriptor;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ChatCompletionContentPart {

    public static final class ImageUrl extends ChatCompletionContentPart {
        private final String detail;
        private final ParcelFileDescriptor file;
        private final String mimeType;
        private final String url;

        public static final class Builder {
            private String detail;
            private String url;

            public ImageUrl build() {
                return new ImageUrl(this.url, this.detail, null, null, 0);
            }

            public Builder detail(String str) {
                this.detail = str;
                return this;
            }

            public Builder url(String str) {
                this.url = str;
                return this;
            }
        }

        public /* synthetic */ ImageUrl(String str, String str2, ParcelFileDescriptor parcelFileDescriptor, String str3, int i11) {
            this(str, str2, parcelFileDescriptor, str3);
        }

        public static Builder builder() {
            return new Builder();
        }

        public Optional<String> detail() {
            return Optional.ofNullable(this.detail);
        }

        public Optional<ParcelFileDescriptor> file() {
            return Optional.ofNullable(this.file);
        }

        public Optional<String> mimeType() {
            return Optional.ofNullable(this.mimeType);
        }

        public String url() {
            return this.url;
        }

        private ImageUrl(String str, String str2, ParcelFileDescriptor parcelFileDescriptor, String str3) {
            if (str == null && parcelFileDescriptor == null) {
                throw new IllegalStateException("url is required");
            }
            this.url = str;
            this.detail = str2;
            this.file = parcelFileDescriptor;
            this.mimeType = str3;
        }
    }

    public static final class InputAudio extends ChatCompletionContentPart {
        private final String data;
        private final ParcelFileDescriptor file;
        private final String format;

        public static final class Builder {
            private String data;
            private String format;

            public InputAudio build() {
                return new InputAudio(0, null, this.data, this.format);
            }

            public Builder data(String str) {
                this.data = str;
                return this;
            }

            public Builder format(String str) {
                this.format = str;
                return this;
            }
        }

        public /* synthetic */ InputAudio(int i11, ParcelFileDescriptor parcelFileDescriptor, String str, String str2) {
            this(str, str2, parcelFileDescriptor);
        }

        public static Builder builder() {
            return new Builder();
        }

        public String data() {
            return this.data;
        }

        public Optional<ParcelFileDescriptor> file() {
            return Optional.ofNullable(this.file);
        }

        public Optional<String> format() {
            return Optional.ofNullable(this.format);
        }

        private InputAudio(String str, String str2, ParcelFileDescriptor parcelFileDescriptor) {
            if (str == null && parcelFileDescriptor == null) {
                throw new IllegalStateException("data is required");
            }
            this.data = str;
            this.format = str2;
            this.file = parcelFileDescriptor;
        }
    }

    public static final class Text extends ChatCompletionContentPart {
        private final String text;

        public static final class Builder {
            private String text;

            public Text build() {
                return new Text(this.text, 0);
            }

            public Builder text(String str) {
                this.text = str;
                return this;
            }
        }

        public /* synthetic */ Text(String str, int i11) {
            this(str);
        }

        public static Builder builder() {
            return new Builder();
        }

        public String text() {
            return this.text;
        }

        private Text(String str) {
            this.text = (String) SpacValues.required(str, "text");
        }
    }

    public static final class VideoUrl extends ChatCompletionContentPart {
        private final String detail;
        private final ParcelFileDescriptor file;
        private final String mimeType;
        private final String url;

        public static final class Builder {
            private String detail;
            private String url;

            public VideoUrl build() {
                return new VideoUrl(this.url, this.detail, null, null, 0);
            }

            public Builder detail(String str) {
                this.detail = str;
                return this;
            }

            public Builder url(String str) {
                this.url = str;
                return this;
            }
        }

        public /* synthetic */ VideoUrl(String str, String str2, ParcelFileDescriptor parcelFileDescriptor, String str3, int i11) {
            this(str, str2, parcelFileDescriptor, str3);
        }

        public static Builder builder() {
            return new Builder();
        }

        public Optional<String> detail() {
            return Optional.ofNullable(this.detail);
        }

        public Optional<ParcelFileDescriptor> file() {
            return Optional.ofNullable(this.file);
        }

        public Optional<String> mimeType() {
            return Optional.ofNullable(this.mimeType);
        }

        public String url() {
            return this.url;
        }

        private VideoUrl(String str, String str2, ParcelFileDescriptor parcelFileDescriptor, String str3) {
            if (str == null && parcelFileDescriptor == null) {
                throw new IllegalStateException("url is required");
            }
            this.url = str;
            this.detail = str2;
            this.file = parcelFileDescriptor;
            this.mimeType = str3;
        }
    }

    public static ImageUrl ofImageFile(ParcelFileDescriptor parcelFileDescriptor, String str, String str2) {
        return new ImageUrl(null, str2, parcelFileDescriptor, str, 0);
    }

    public static ImageUrl ofImageUrl(String str) {
        return ofImageUrl(str, null);
    }

    public static InputAudio ofInputAudio(String str) {
        return ofInputAudio(str, null);
    }

    public static InputAudio ofInputAudioFile(ParcelFileDescriptor parcelFileDescriptor, String str) {
        return new InputAudio(0, parcelFileDescriptor, null, str);
    }

    public static Text ofText(String str) {
        return Text.builder().text(str).build();
    }

    public static VideoUrl ofVideoFile(ParcelFileDescriptor parcelFileDescriptor, String str) {
        return new VideoUrl(null, null, parcelFileDescriptor, str, 0);
    }

    public static VideoUrl ofVideoUrl(String str) {
        return ofVideoUrl(str, null);
    }

    public static ImageUrl ofImageUrl(String str, String str2) {
        return ImageUrl.builder().url(str).detail(str2).build();
    }

    public static InputAudio ofInputAudio(String str, String str2) {
        return InputAudio.builder().data(str).format(str2).build();
    }

    public static VideoUrl ofVideoUrl(String str, String str2) {
        return VideoUrl.builder().url(str).detail(str2).build();
    }

    public static InputAudio ofInputAudio(ChatCompletionContentPartInputAudio chatCompletionContentPartInputAudio) {
        ChatCompletionContentPartInputAudio.InputAudio inputAudio = chatCompletionContentPartInputAudio.inputAudio();
        return ofInputAudio(inputAudio.data(), inputAudio.format().asString());
    }
}
