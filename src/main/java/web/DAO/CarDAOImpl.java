package web.DAO;

import web.model.Car;

import java.util.List;

public class CarDAOImpl implements CarDAO {
    @Override
    public List<Car> getAll() {
        Car car1 = new Car("Audi",250,"Black");
        Car car2 = new Car("BMW",270,"Black");
        Car car3 = new Car("Honda",220,"Black");
        Car car4 = new Car("Toyota",240,"Black");
        Car car5 = new Car("Mazda",180,"Black");
        return List.of(car1,car2,car3,car4,car5);
    }
}
