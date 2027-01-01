class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        List<Pair> list = new ArrayList<>();
        for(int i = 0; i < n; i++){
            list.add(new Pair(speed[i], position[i]));
        }

        list.sort((a,b) -> b.position - a.position);

        double minitime = -1;
        int carFleet = 0;

        for(Pair pair: list){
            System.out.println(pair.position +"  "+ pair.speed);
            if(minitime == -1){
                carFleet++;
                minitime = (target - pair.position) / (pair.speed *1.0);
                continue;
            }

            double temp =  (target - pair.position) / (pair.speed * 1.0);
            // System.out.println(Math.ceil((target - pair.position) / pair.speed ));
            if(temp > minitime){
                minitime = temp;
                carFleet++;
            }
        }

        return carFleet;

        
    }

    class Pair{
        Integer speed;
        Integer position;

        public Pair(int speed, int position){
            this.speed = speed;
            this.position = position;
        }
    }
}
