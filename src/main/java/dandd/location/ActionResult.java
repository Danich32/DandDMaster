package dandd.location;

import dandd.i18n.Message;
import java.util.List;

public record ActionResult(boolean success, List<Message> messages) {

    public ActionResult {
        messages = List.copyOf(messages);
    }

    public static ActionResult ok(Message... messages) {
        return new ActionResult(true, List.of(messages));
    }

    public static ActionResult ok(List<Message> messages) {
        return new ActionResult(true, messages);
    }

    public static ActionResult fail(Message... messages) {
        return new ActionResult(false, List.of(messages));
    }

    public static ActionResult fail(List<Message> messages) {
        return new ActionResult(false, messages);
    }
}