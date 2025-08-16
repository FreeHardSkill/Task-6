package web.service;

import web.DAO.CarDAO;
import web.DAO.CarDAOImpl;
import web.model.Car;

import java.util.List;

public class CarServiceImpl implements CarService {

    CarDAO carDAO = new CarDAOImpl();
    @Override

    public List<Car> getAll() {
        return carDAO.getAll();
    }

    public List<Car> getCars(int count) {
        return getAll().stream().limit(count).toList();
    }
}
