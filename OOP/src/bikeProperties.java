public class bikeProperties {

        int tires = 2;
        boolean functionality = true;


        public void startBike(){
            System.out.println("The bike is started.");
        }

        public void stability(){
            System.out.println("Perfectly stable");
        }

        public void tiresReady(){
            if(tires == 2){
                System.out.println("The bike is ready to go.");
            }
            else{
                System.out.println("The bike requires tire to move.");
            }
        }

        public void functionalityTest(){
            if(functionality == true){
                System.out.println("The bike works perfectly.");
            }
            else{
                System.out.println("The bike doesn't work perfectly");
            }
        }

    }