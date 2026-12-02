public class Breakfast1{
    public static boolean isItLove (int petals1, int petals2){
        if (petals1%2 == 0 && petals2%2 != 0 || (petals2%2 == 0 && petals1%2 != 0)){
            return true;
        }
        else{
            return false;
        }
    }
}
