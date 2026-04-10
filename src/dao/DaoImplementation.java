package dao;

public class DaoImplementation implements IDao {
    @Override
    public double getData() {
        return Math.random() * 40;
    }
}