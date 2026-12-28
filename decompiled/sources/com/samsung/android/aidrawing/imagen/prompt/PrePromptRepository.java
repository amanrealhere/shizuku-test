package com.samsung.android.aidrawing.imagen.prompt;

import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import kotlin.Metadata;
import kotlin.Pair;
import mu.AbstractC7313b0;
import mu.AbstractC7315c0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/prompt/PrePromptRepository;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PrePromptRepository {

    /* JADX INFO: renamed from: a */
    public static final PrePromptRepository f9298a = new PrePromptRepository();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f9299b;

    /* JADX INFO: renamed from: c */
    public static final Object f9300c;

    static {
        Logger.f8663a.getClass();
        f9299b = Logger.Companion.m4849a("PrePromptRepository");
        AbstractC7315c0.m15648b(new Pair("a pair of sunglasses", "a pair of sunglasses with polarized black mirror lens"));
        f9300c = AbstractC7313b0.m15640g(new Pair(" a simple", ""), new Pair(" a line drawing of", ""), new Pair(" a sketch of", ""), new Pair(" a painting of", ""), new Pair(" a drawing of", ""), new Pair(" line drawing of", ""), new Pair(" sketch of", ""), new Pair(" painting of", ""), new Pair(" drawing of", ""), new Pair(" picture of", ""), new Pair(" illustration of", ""), new Pair(" hand-drawn", ""), new Pair(" image of", ""), new Pair("The image is", "This is"), new Pair("A image is", "This is"), new Pair("drawn in ink", ""), new Pair("This is drawn in black and white.", ""), new Pair("black and white", ""), new Pair("black-and-white", ""), new Pair("black & white", ""), new Pair("and black", ""), new Pair("black ", ""), new Pair("white ", ""), new Pair("The doodle is of", "This is"), new Pair("The doodle is", "This is"), new Pair("The doodle portrays", "This is"), new Pair("The doodle", "This"), new Pair("a flag", "a plain flag"), new Pair("A flag", "A plain flag"), new Pair("the flag", "the plain flag"), new Pair("The flag", "The plain flag"));
    }

    private PrePromptRepository() {
    }
}
