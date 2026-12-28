package com.samsung.android.sdk.scs.p071ai;

import android.content.Context;
import com.samsung.android.sdk.scs.p071ai.asr.SpeechRecognitionListener;
import com.samsung.android.sdk.scs.p071ai.asr.SpeechRecognizer;
import com.samsung.android.sdk.scs.p071ai.core.ActionParamExtraction;
import com.samsung.android.sdk.scs.p071ai.core.GenericInference;
import com.samsung.android.sdk.scs.p071ai.core.IntentQueryGeneration;
import com.samsung.android.sdk.scs.p071ai.downloader.ModelDownloader;
import com.samsung.android.sdk.scs.p071ai.image.BoundaryDetector;
import com.samsung.android.sdk.scs.p071ai.image.ImageUpscaler;
import com.samsung.android.sdk.scs.p071ai.language.AppInfo;
import com.samsung.android.sdk.scs.p071ai.language.Classifier;
import com.samsung.android.sdk.scs.p071ai.language.Configuration;
import com.samsung.android.sdk.scs.p071ai.language.Corrector;
import com.samsung.android.sdk.scs.p071ai.language.EmojiAugmentor;
import com.samsung.android.sdk.scs.p071ai.language.Extractor;
import com.samsung.android.sdk.scs.p071ai.language.FormatConverter;
import com.samsung.android.sdk.scs.p071ai.language.Generic;
import com.samsung.android.sdk.scs.p071ai.language.LlmClient;
import com.samsung.android.sdk.scs.p071ai.language.LlmClientForExternal;
import com.samsung.android.sdk.scs.p071ai.language.LlmCloudUsageRequest;
import com.samsung.android.sdk.scs.p071ai.language.NotesOrganizer;
import com.samsung.android.sdk.scs.p071ai.language.SmartCoverer;
import com.samsung.android.sdk.scs.p071ai.language.SmartReplyer;
import com.samsung.android.sdk.scs.p071ai.language.SpacClient;
import com.samsung.android.sdk.scs.p071ai.language.Suggester;
import com.samsung.android.sdk.scs.p071ai.language.SuggesterForExternal;
import com.samsung.android.sdk.scs.p071ai.language.Summarizer;
import com.samsung.android.sdk.scs.p071ai.language.ToneConverter;
import com.samsung.android.sdk.scs.p071ai.language.Translator;
import com.samsung.android.sdk.scs.p071ai.language.WritingComposer;
import com.samsung.android.sdk.scs.p071ai.suggestion.AppCategorizer;
import com.samsung.android.sdk.scs.p071ai.suggestion.FolderNameSuggester;
import com.samsung.android.sdk.scs.p071ai.suggestion.KeywordSuggester;
import com.samsung.android.sdk.scs.p071ai.text.bnlp.BasicNlpAnalyzer;
import com.samsung.android.sdk.scs.p071ai.text.category.DocumentCategoryClassifier;
import com.samsung.android.sdk.scs.p071ai.text.entity.BasicEntityExtractor;
import com.samsung.android.sdk.scs.p071ai.text.event.EventCategoryClassifier;
import com.samsung.android.sdk.scs.p071ai.text.event.EventExtractor;
import com.samsung.android.sdk.scs.p071ai.text.language.LanguageDetector;
import com.samsung.android.sdk.scs.p071ai.text.phrase.KeyPhraseExtractor;
import com.samsung.android.sdk.scs.p071ai.text.reminder.ReminderEntityExtractor;
import com.samsung.android.sdk.scs.p071ai.text.unit.UnitConverter;
import com.samsung.android.sdk.scs.p071ai.texttospeech.CustomTextToSpeech;
import com.samsung.android.sdk.scs.p071ai.texttospeech.CustomTextToSpeechForExternal;
import com.samsung.android.sdk.scs.p071ai.texttospeech.TextToSpeech;
import com.samsung.android.sdk.scs.p071ai.texttospeech.TextToSpeechForExternal;
import com.samsung.android.sdk.scs.p071ai.translation.NeuralTranslator;
import com.samsung.android.sdk.scs.p071ai.visual.ImageEditorGenerator;
import com.samsung.android.sdk.scs.p071ai.visual.RequestType;
import com.samsung.android.sdk.scs.p071ai.visual.WallpaperGenerator;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paClient;

/* JADX INFO: loaded from: classes2.dex */
public class AiServices {
    private AiServices() {
    }

    public static ActionParamExtraction getActionParamExtraction(Context context) {
        return new ActionParamExtraction(context);
    }

    public static AppCategorizer getAppCategorizer(Context context) {
        return new AppCategorizer(context);
    }

    public static BasicEntityExtractor getBasicEntityExtractor(Context context) {
        return new BasicEntityExtractor(context);
    }

    public static BasicNlpAnalyzer getBasicNlpAnalyzer(Context context) {
        return new BasicNlpAnalyzer(context);
    }

    public static BoundaryDetector getBoundaryDetector(Context context) {
        return new BoundaryDetector(context);
    }

    public static C2paClient getC2PAClient(Context context) {
        return new C2paClient(context);
    }

    public static Classifier getClassifier(Context context) {
        return new Classifier(context);
    }

    public static Configuration getConfiguration(Context context) {
        return new Configuration(context);
    }

    public static Corrector getCorrector(Context context) {
        return new Corrector(context);
    }

    public static CustomTextToSpeech getCustomTextToSpeech(Context context) {
        return new CustomTextToSpeech(context);
    }

    public static CustomTextToSpeechForExternal getCustomTextToSpeechForExternal(Context context) {
        return new CustomTextToSpeechForExternal(context);
    }

    public static DocumentCategoryClassifier getDocumentCategoryClassifier(Context context) {
        return new DocumentCategoryClassifier(context);
    }

    public static EmojiAugmentor getEmojiAugmentor(Context context) {
        return new EmojiAugmentor(context);
    }

    public static EventCategoryClassifier getEventCategoryClassifier(Context context) {
        return new EventCategoryClassifier(context);
    }

    public static EventExtractor getEventExtractor(Context context) {
        return new EventExtractor(context);
    }

    public static Extractor getExtractor(Context context) {
        return new Extractor(context);
    }

    public static FolderNameSuggester getFolderNameSuggester(Context context) {
        return new FolderNameSuggester(context);
    }

    public static FormatConverter getFormatConverter(Context context) {
        return new FormatConverter(context);
    }

    @Deprecated
    public static Generic getGeneric(Context context) {
        return new Generic(context);
    }

    public static GenericInference getGenericInference(Context context) {
        return new GenericInference(context);
    }

    public static ImageEditorGenerator getImageEditorGenerator(Context context, int i11) {
        return getImageEditorGenerator(context, i11, RequestType.CLOUD);
    }

    public static ImageUpscaler getImageUpscaler(Context context) {
        return new ImageUpscaler(context);
    }

    public static IntentQueryGeneration getIntentQueryGeneration(Context context) {
        return new IntentQueryGeneration(context);
    }

    public static KeyPhraseExtractor getKeyPhraseExtractor(Context context) {
        return new KeyPhraseExtractor(context);
    }

    public static KeywordSuggester getKeywordSuggester(Context context) {
        return new KeywordSuggester(context);
    }

    public static LanguageDetector getLanguageDetector(Context context) {
        return new LanguageDetector(context);
    }

    public static LlmClient getLlmClient(Context context) {
        return new LlmClient(context);
    }

    public static LlmClientForExternal getLlmClientForExternal(Context context) {
        return new LlmClientForExternal(context);
    }

    public static LlmCloudUsageRequest getLlmCloudUsage(Context context) {
        return new LlmCloudUsageRequest(context);
    }

    public static ModelDownloader getModelDownloader(Context context) {
        return new ModelDownloader(context);
    }

    public static NeuralTranslator getNeuralTranslator(Context context) {
        return new NeuralTranslator(context);
    }

    public static NotesOrganizer getNotesOrganizer(Context context) {
        return new NotesOrganizer(context);
    }

    public static ReminderEntityExtractor getReminderEntityExtractor(Context context) {
        return new ReminderEntityExtractor(context);
    }

    public static SmartCoverer getSmartCoverer(Context context) {
        return new SmartCoverer(context);
    }

    public static SmartReplyer getSmartReplyer(Context context) {
        return new SmartReplyer(context);
    }

    public static SpacClient getSpacClient(Context context, AppInfo appInfo) {
        return new SpacClient(context, appInfo);
    }

    public static SpeechRecognizer getSpeechRecognizer(Context context, SpeechRecognitionListener speechRecognitionListener) {
        return new SpeechRecognizer(context, speechRecognitionListener);
    }

    public static Suggester getSuggester(Context context) {
        return new Suggester(context);
    }

    public static SuggesterForExternal getSuggesterForExternal(Context context) {
        return new SuggesterForExternal(context);
    }

    public static Summarizer getSummarizer(Context context) {
        return new Summarizer(context);
    }

    public static TextToSpeech getTextToSpeech(Context context) {
        return new TextToSpeech(context);
    }

    public static TextToSpeech getTextToSpeechForExternal(Context context) {
        return new TextToSpeechForExternal(context);
    }

    public static ToneConverter getToneConverter(Context context) {
        return new ToneConverter(context);
    }

    public static Translator getTranslator(Context context) {
        return new Translator(context);
    }

    public static UnitConverter getUnitConverter(Context context) {
        return new UnitConverter(context);
    }

    public static WallpaperGenerator getWallpaperGenerator(Context context) {
        return new WallpaperGenerator(context);
    }

    public static WritingComposer getWritingComposer(Context context) {
        return new WritingComposer(context);
    }

    public static ImageEditorGenerator getImageEditorGenerator(Context context, int i11, RequestType requestType) {
        return new ImageEditorGenerator(context, i11, requestType);
    }

    public static SpacClient getSpacClient(Context context) {
        return new SpacClient(context);
    }
}
