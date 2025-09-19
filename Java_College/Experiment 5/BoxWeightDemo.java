public class BoxWeightDemo {
    public static void main(String[] args) {
        Box b1 = new Box(2.0f, 3.0f, 4.0f);
        b1.displayVolume();

        BoxWeight bw1 = new BoxWeight(2.0f, 3.0f, 4.0f, 5.5f);
        bw1.displayVolume();
        bw1.displayWeight();

        BoxWeight bw2 = new BoxWeight(bw1);
        bw2.displayVolume();
        bw2.displayWeight();
    }
}
