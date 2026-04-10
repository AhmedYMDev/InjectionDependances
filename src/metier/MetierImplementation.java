package metier;

import dao.IDao;

public class MetierImplementation implements IMetier {
    private IDao dao;

    @Override
    public double calcul() {
        double temp = dao.getData();
        return temp * 540 / Math.cos(Math.PI);
    }

    public void setDao(IDao dao) {
        this.dao = dao;
    }
}