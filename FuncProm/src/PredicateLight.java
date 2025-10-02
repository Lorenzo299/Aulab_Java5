public class PredicateLight implements PredicateInterface {

    @Override
    public boolean test(Apple apple) {

        return apple.getWeight() < 150;
    }

}
