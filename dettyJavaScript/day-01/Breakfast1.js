function isItLove(petals1, petals2){
    if (petals1%2 == 0 && petals2%2 != 0 || (petals2%2 == 0 && petals1%2 != 0)){
        return true
    }
    else{
        return false
    }
}