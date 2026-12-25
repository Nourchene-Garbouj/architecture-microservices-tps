package service;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Date;

public class BanqueServiceImpl extends UnicastRemoteObject implements EBanqueRemote {

    protected BanqueServiceImpl() throws RemoteException {
        super(); // Auto-generated constructor stub
    }

    @Override
    public double conversion(double montant) throws RemoteException {
        return montant * 3; // Auto-generated method stub
    }

    @Override
    public Date GetServeurDate() throws RemoteException {
        return new Date(); // Auto-generated method stub
    }
}
