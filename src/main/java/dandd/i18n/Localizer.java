package dandd.i18n;

import java.text.MessageFormat;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;


public final class Localizer {
    public static final String DEFAULT_LANGUAGE = "ru";
    private static final List<String> SUPPORTED = List.of("ru", "en");
    private static final Map<String, Localizer> CACHE = new ConcurrentHashMap<>();

    private final String language;
    private final Locale locale;
    private final ResourceBundle bundle;

    private Localizer(String language) {
        this.language = language;
        this.locale = Locale.forLanguageTag(language);
        this.bundle = ResourceBundle.getBundle("messages", locale);
    }

    public static Localizer forLanguage(String code) {
        return CACHE.computeIfAbsent(normalize(code), Localizer::new);
    }

    public static String normalize(String code) {
        if (code == null || code.isBlank()) {
            return DEFAULT_LANGUAGE;
        }
        String language = code.toLowerCase(Locale.ROOT).split("[-_]")[0];
        return SUPPORTED.contains(language) ? language : DEFAULT_LANGUAGE;
    }

    public static List<String> supportedLanguages() {
        return SUPPORTED;
    }

    public String language() {
        return language;
    }

    public String text(Message message) {
        return text(message.key(), message.args());
    }

    public String text(String key, Object... args) {
        String pattern;
        try {
            pattern = bundle.getString(key);
        } catch (MissingResourceException e) {
            return "!" + key + "!";
        }
        Object[] resolved = new Object[args.length];
        for (int i = 0; i < args.length; i++) {
            resolved[i] = resolve(args[i]);
        }
        return new MessageFormat(pattern, locale).format(resolved);
    }

    private Object resolve(Object arg) {
        if (arg instanceof Message nested) {
            return text(nested);
        }
        if (arg instanceof Collection<?> items) {
            return items.stream().map(item -> String.valueOf(resolve(item))).collect(Collectors.joining(", "));
        }
        if (arg instanceof Number number) {
            return String.valueOf(number);
        }
        return arg;
    }
}
