package s05.Q6;

import java.util.List;
import java.util.ArrayList;

public class Main {

    interface Engine {
        void start();
    }

    class PetrolEngine implements Engine {
        public void start() {
            System.out.println("Petrol engine started");
        }
    }

    class ElectricEngine implements Engine {
        public void start() {
            System.out.println("Electric engine started");
        }
    }

    class Car {
        Engine engine;

        public Car(Engine engine) {
            this.engine = engine;
        }

        public void startCar() {
            engine.start();
        }
    }

    public static void main() {
        List<Integer> L = List.of(1, 2, 3);
        L.add(4);
    }
}
