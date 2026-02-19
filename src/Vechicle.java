public class Vechicle {

    private String name;
    private int currentSpeed;
    private int currentDirection;

    public Vechicle(String name){
        this.name = name;
        this.currentSpeed = 0;
        this.currentDirection = 0;
    }

    public void stree(int direction){
        this.currentDirection += direction;
        System.out.println("Stree method called: Streeing at " + this.currentDirection + " degree." );
    }

    public void move(int speed, int direction){
        currentSpeed = speed;
        currentDirection = direction;
        System.out.println("Move method calling: moving at " +currentSpeed + " in direction "+ currentDirection);
    }

    public String getName(){
        return name;
    }

     public void setName(String name){
        this.name = name;
     }

     public int getcurrentSpeed(){
        return currentSpeed;
     }

      public void setcurrentSpeed(int currentSpeed){
        this.currentSpeed = currentSpeed;
      }

      public int getcurrentDirection(){
       return currentDirection;
      }

      public void setcurrentDirection(int currentDirection){
        this.currentDirection = currentDirection;
      }

      public void stop(){
        this.currentSpeed = 0;
          System.out.println("Vehicle is Stopped");
      }
}
