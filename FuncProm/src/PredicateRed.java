public class PredicateRed implements PredicateInterface {

    @Override
    public boolean test(Apple apple) {

        return apple.color.equals(Color.RED);

    }

}
