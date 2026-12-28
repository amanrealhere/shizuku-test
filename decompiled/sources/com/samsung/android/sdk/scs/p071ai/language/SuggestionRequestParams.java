package com.samsung.android.sdk.scs.p071ai.language;

import android.os.Bundle;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class SuggestionRequestParams {
    private static final String KEY_CATEGORY = "category";
    private static final String KEY_INPUT_TEXT = "input_text";
    private static final String KEY_TYPE_FIELD_VALUES = "type_field_values";
    private static final String NOW_BRIEF_CARD_ASSISTANT_TYPE = "now_brief_card_assistant_type";
    private static final String NOW_BRIEF_CARD_FETCH_URL_REQUEST_PARAM = "now_brief_card_fetch_url_request_param";
    private static final String NOW_BRIEF_CARD_IMAGE_SEARCH_REQUEST_PARAM = "now_brief_card_image_search_request_param";
    private static final String NOW_BRIEF_CARD_RENDERING_TYPE = "now_brief_card_rendering_type";
    private static final String NOW_BRIEF_CARD_TEXT_SEARCH_REQUEST_PARAM = "now_brief_card_text_search_request_param";
    private final Bundle bundle;
    private final String category;
    private final String inputText;
    private final HashMap<String, String> typeFieldValues;

    public static abstract class BaseBuilder<T extends BaseBuilder<T>> {
        protected final SuggestionCategory category;
        protected String inputText = "";
        protected HashMap<String, String> typeFieldValues;

        public BaseBuilder(SuggestionCategory suggestionCategory) {
            this.category = suggestionCategory;
        }

        public SuggestionRequestParams build() {
            validate();
            Bundle bundle = new Bundle();
            HashMap map = this.typeFieldValues != null ? new HashMap(this.typeFieldValues) : null;
            bundle.putString(SuggestionRequestParams.KEY_INPUT_TEXT, this.inputText);
            bundle.putString(SuggestionRequestParams.KEY_CATEGORY, this.category.getName());
            if (map != null) {
                bundle.putSerializable(SuggestionRequestParams.KEY_TYPE_FIELD_VALUES, map);
            }
            return new SuggestionRequestParams(this.inputText, this.category.getName(), map, bundle, 0);
        }

        public void putTypeField(String str, String str2) {
            if (this.typeFieldValues == null) {
                this.typeFieldValues = new HashMap<>();
            }
            this.typeFieldValues.put(str, str2);
        }

        public abstract T self();

        public T setInputText(String str) {
            this.inputText = str;
            return (T) self();
        }

        public void validate() {
        }
    }

    public static class Builder {
        private String inputText = "";
        private String category = "";

        public SuggestionRequestParams build() {
            Bundle bundle = new Bundle();
            bundle.putString(SuggestionRequestParams.KEY_INPUT_TEXT, this.inputText);
            bundle.putString(SuggestionRequestParams.KEY_CATEGORY, this.category);
            return new SuggestionRequestParams(this.inputText, this.category, null, bundle, 0);
        }

        public Builder setCategory(SuggestionCategory suggestionCategory) {
            this.category = suggestionCategory.getName();
            return this;
        }

        public Builder setInputText(String str) {
            this.inputText = str;
            return this;
        }
    }

    public static final class NowBriefCardAssistantBuilder extends BaseBuilder<NowBriefCardAssistantBuilder> {
        public /* synthetic */ NowBriefCardAssistantBuilder(int i11) {
            this();
        }

        @Override // com.samsung.android.sdk.scs.ai.language.SuggestionRequestParams.BaseBuilder
        public NowBriefCardAssistantBuilder self() {
            return this;
        }

        public NowBriefCardAssistantBuilder setAssistantType(String str) {
            putTypeField(SuggestionRequestParams.NOW_BRIEF_CARD_ASSISTANT_TYPE, str);
            return this;
        }

        @Override // com.samsung.android.sdk.scs.ai.language.SuggestionRequestParams.BaseBuilder
        public void validate() {
            HashMap<String, String> map = this.typeFieldValues;
            if (map == null || !map.containsKey(SuggestionRequestParams.NOW_BRIEF_CARD_ASSISTANT_TYPE)) {
                throw new IllegalStateException("assistantType is required");
            }
        }

        private NowBriefCardAssistantBuilder() {
            super(SuggestionCategory.NOW_BRIEF_CARD_ASSISTANT);
        }
    }

    public static final class NowBriefCardFetchUrlBuilder extends BaseBuilder<NowBriefCardFetchUrlBuilder> {
        public /* synthetic */ NowBriefCardFetchUrlBuilder(int i11) {
            this();
        }

        @Override // com.samsung.android.sdk.scs.ai.language.SuggestionRequestParams.BaseBuilder
        public NowBriefCardFetchUrlBuilder self() {
            return this;
        }

        public NowBriefCardFetchUrlBuilder setFetchURLRequestParam(String str) {
            putTypeField(SuggestionRequestParams.NOW_BRIEF_CARD_FETCH_URL_REQUEST_PARAM, str);
            return this;
        }

        @Override // com.samsung.android.sdk.scs.ai.language.SuggestionRequestParams.BaseBuilder
        public void validate() {
            HashMap<String, String> map = this.typeFieldValues;
            if (map == null || !map.containsKey(SuggestionRequestParams.NOW_BRIEF_CARD_FETCH_URL_REQUEST_PARAM)) {
                throw new IllegalStateException("fetchURLRequestParam is required");
            }
        }

        private NowBriefCardFetchUrlBuilder() {
            super(SuggestionCategory.NOW_BRIEF_CARD_FETCH_URL);
        }
    }

    public static final class NowBriefCardImageSearchBuilder extends BaseBuilder<NowBriefCardImageSearchBuilder> {
        public /* synthetic */ NowBriefCardImageSearchBuilder(int i11) {
            this();
        }

        @Override // com.samsung.android.sdk.scs.ai.language.SuggestionRequestParams.BaseBuilder
        public NowBriefCardImageSearchBuilder self() {
            return this;
        }

        public NowBriefCardImageSearchBuilder setImageSearchRequestParam(String str) {
            putTypeField(SuggestionRequestParams.NOW_BRIEF_CARD_IMAGE_SEARCH_REQUEST_PARAM, str);
            return this;
        }

        @Override // com.samsung.android.sdk.scs.ai.language.SuggestionRequestParams.BaseBuilder
        public void validate() {
            HashMap<String, String> map = this.typeFieldValues;
            if (map == null || !map.containsKey(SuggestionRequestParams.NOW_BRIEF_CARD_IMAGE_SEARCH_REQUEST_PARAM)) {
                throw new IllegalStateException("imageSearchRequestParam is required");
            }
        }

        private NowBriefCardImageSearchBuilder() {
            super(SuggestionCategory.NOW_BRIEF_CARD_IMAGE_SEARCH);
        }
    }

    public static final class NowBriefCardRenderingBuilder extends BaseBuilder<NowBriefCardRenderingBuilder> {
        public /* synthetic */ NowBriefCardRenderingBuilder(int i11) {
            this();
        }

        @Override // com.samsung.android.sdk.scs.ai.language.SuggestionRequestParams.BaseBuilder
        public NowBriefCardRenderingBuilder self() {
            return this;
        }

        public NowBriefCardRenderingBuilder setCardRenderingType(String str) {
            putTypeField(SuggestionRequestParams.NOW_BRIEF_CARD_RENDERING_TYPE, str);
            return this;
        }

        @Override // com.samsung.android.sdk.scs.ai.language.SuggestionRequestParams.BaseBuilder
        public void validate() {
            HashMap<String, String> map = this.typeFieldValues;
            if (map == null || !map.containsKey(SuggestionRequestParams.NOW_BRIEF_CARD_RENDERING_TYPE)) {
                throw new IllegalStateException("cardRenderingType is required");
            }
        }

        private NowBriefCardRenderingBuilder() {
            super(SuggestionCategory.NOW_BRIEF_CARD_RENDERING);
        }
    }

    public static final class NowBriefCardTextSearchBuilder extends BaseBuilder<NowBriefCardTextSearchBuilder> {
        public /* synthetic */ NowBriefCardTextSearchBuilder(int i11) {
            this();
        }

        @Override // com.samsung.android.sdk.scs.ai.language.SuggestionRequestParams.BaseBuilder
        public NowBriefCardTextSearchBuilder self() {
            return this;
        }

        public NowBriefCardTextSearchBuilder setTextSearchRequestParam(String str) {
            putTypeField(SuggestionRequestParams.NOW_BRIEF_CARD_TEXT_SEARCH_REQUEST_PARAM, str);
            return this;
        }

        @Override // com.samsung.android.sdk.scs.ai.language.SuggestionRequestParams.BaseBuilder
        public void validate() {
            HashMap<String, String> map = this.typeFieldValues;
            if (map == null || !map.containsKey(SuggestionRequestParams.NOW_BRIEF_CARD_TEXT_SEARCH_REQUEST_PARAM)) {
                throw new IllegalStateException("textSearchRequestParam is required");
            }
        }

        private NowBriefCardTextSearchBuilder() {
            super(SuggestionCategory.NOW_BRIEF_CARD_TEXT_SEARCH);
        }
    }

    public /* synthetic */ SuggestionRequestParams(String str, String str2, HashMap map, Bundle bundle, int i11) {
        this(str, str2, map, bundle);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static NowBriefCardAssistantBuilder builderNowBriefCardAssistant() {
        return new NowBriefCardAssistantBuilder(0);
    }

    public static NowBriefCardFetchUrlBuilder builderNowBriefCardFetchUrl() {
        return new NowBriefCardFetchUrlBuilder(0);
    }

    public static NowBriefCardImageSearchBuilder builderNowBriefCardImageSearch() {
        return new NowBriefCardImageSearchBuilder(0);
    }

    public static NowBriefCardRenderingBuilder builderNowBriefCardRendering() {
        return new NowBriefCardRenderingBuilder(0);
    }

    public static NowBriefCardTextSearchBuilder builderNowBriefCardTextSearch() {
        return new NowBriefCardTextSearchBuilder(0);
    }

    public Bundle getBundle() {
        return new Bundle(this.bundle);
    }

    public String getCategory() {
        return this.category;
    }

    public String getInputText() {
        return this.inputText;
    }

    public Map<String, String> getTypeFieldValues() {
        return this.typeFieldValues != null ? new HashMap(this.typeFieldValues) : new HashMap();
    }

    private SuggestionRequestParams(String str, String str2, HashMap<String, String> map, Bundle bundle) {
        this.inputText = str;
        this.category = str2;
        this.typeFieldValues = map;
        this.bundle = bundle;
    }
}
