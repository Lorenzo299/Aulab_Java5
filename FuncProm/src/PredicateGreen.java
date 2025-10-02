public class PredicateGreen implements PredicateInterface {

    @Override
    public boolean test(Apple apple) {

        return apple.color.equals(Color.GREEN);
    }

}
