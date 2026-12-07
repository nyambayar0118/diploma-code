package mn.diploma.routeplanner.interaction;

/**
 * Хэрэглэгчийн хийсэн үйлдэл. Эдгээр нь далд үнэлгээ: дохионы хүчээрээ сонирхлын жинг шинэчилнэ
 * (VISIT 1.0, OPEN_IN_MAPS 0.8, SAVE 0.6, ACCEPT 0.4, VIEW 0.1, REJECT -0.3, HIDE -0.8).
 */
public enum InteractionType {
    VIEW, ACCEPT, REJECT, SAVE, UNSAVE, HIDE, UNHIDE, ROUTE_MODIFY, OPEN_IN_MAPS, VISIT;

    /** Клиент шууд мэдээлж болох төрлүүд; бусдыг сервер өөрөө бүртгэнэ. */
    public boolean reportableByClient() {
        return this == VIEW || this == ACCEPT || this == REJECT || this == OPEN_IN_MAPS;
    }
}
