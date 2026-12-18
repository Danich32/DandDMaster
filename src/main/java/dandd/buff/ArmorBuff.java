package dandd.buff;
import dandd.i18n.Message;
import dandd.item.Armor;

public class ArmorBuff extends AbstractBaff implements Modifier<Hit>{
    private final int reduction;
    public ArmorBuff(String key, int reduction, int ticks) {
        super(key, ticks);
        if (reduction <= 0){
            throw new IllegalArgumentException("armor reduction must be a positive, got: " + reduction);
        }
        this.reduction = reduction;
    }

    public int getReduction() {
        return reduction;
    }

    @Override
    public Class<Hit> targetType() {
        return Hit.class;
    }

    @Override
    public Hit modify(Hit hit) {
        if (hit.damage() <= 0) {
            return hit;
        }
        return new Hit(Math.max(1, hit.damage() - reduction));
    }

    @Override
    public Message describe() {
        return Message.of("buff.armor", reduction);
    }
}
