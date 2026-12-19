package programacionparalela;

import java.util.ArrayList;
import cjb.ci.Lecturas;

public class IniciarTienda implements Runnable {

    static double montoTotal = 0;
    static String ticket = "";
    static int cantidad = 0;
    static int bonos = 0;
    boolean usaBonos;

    IniciarTienda(int bonos, double montoTotal, boolean usaBonos) {
        this.bonos = bonos;
        this.montoTotal = montoTotal;
        this.usaBonos = usaBonos;
        this.ticket = "";
    }

    public void run() {
        while (true) {
            System.out.println("1 Jabones\n2 Lacteos\n3 Botanas\n4 Refrescos y Licores");
            System.out.println("[1-4] Seleccionar categoría 6 salir");
            int opc1 = Lecturas.entero(null);
            if (opc1 != 6) {
                ArrayList<Producto> anaquel = ProgramacionParalela.anaqueles.get(opc1 - 1);
                while (true) {
                    for (int i = 0; i < anaquel.size(); i++) {
                        System.out.println((i + 1) + " " + anaquel.get(i).nombre);
                    }
                    System.out.println("[1-4] Seleccionar producto 6 salir");
                    int opc2 = Lecturas.entero(null);
                    if (opc2 != 6) {
                        for (int j = 0; j < anaquel.get(opc2 - 1).Tamanos.length; j++) {
                            System.out.println((j + 1) + " " + anaquel.get(opc2 - 1).Tamanos[j] + " "
                                    + anaquel.get(opc2 - 1).precios[j]);
                        }
                        System.out.println("[1-4] Seleccionar tamaño");
                        int opc3 = Lecturas.entero(null);
                        if (opc3 != 6) {
                            System.out.println("¿Cuantos productos vas a comprar?");
                            cantidad = Lecturas.entero(null);
                            montoTotal += anaquel.get(opc2 - 1).precios[opc3 - 1] * cantidad;
                        }
                        Thread hilo2 = new Thread(() -> {
                            if (montoTotal >= 3500) {
                                montoTotal = montoTotal * .94;
                            } else if (montoTotal < 3500 && montoTotal >= 2300) {
                                montoTotal = montoTotal * .97;
                            }
                            int calculo = (int) (montoTotal / 1000);
                            System.out.println("Bonos: " + bonos);
                            bonos += calculo * 150;

                            if (usaBonos) {
                                System.out.println("usando bonos");
                                System.out.println("Monto total: " + montoTotal);
                                if (bonos < montoTotal) {
                                    montoTotal -= bonos;
                                    bonos = 0;
                                }

                                if (bonos > montoTotal) {
                                    bonos -= montoTotal;
                                    montoTotal = 0;
                                }

                                // bonos -= montoTotal;
                                System.out.println("Bonos: " + bonos);
                                if (bonos < 0) {
                                    bonos = 0;
                                }
                            }

                        });
                        hilo2.start();
                        Thread hilo3 = new Thread(() -> {
                            System.out.println("Bonos: " + bonos);
                            System.out.println("5 para regresar productos");
                            int regresar = Lecturas.entero(null);
                            if (regresar == 5) {
                                System.out.println("cuantos productos quieres regresar");
                                int cantidadMenos = Lecturas.entero(null);
                                montoTotal -= anaquel.get(opc2 - 1).precios[opc3 - 1] * cantidadMenos;
                                cantidad -= cantidadMenos;
                                if (montoTotal < 0) {
                                    montoTotal = 0;
                                }
                            }
                            if (cantidad > 0) {
                                Thread hilo1 = new Thread(() -> {
                                    ticket += "- " + cantidad + " " + anaquel.get(opc2 - 1).nombre + " "
                                            + anaquel.get(opc2 - 1).precios[opc3 - 1] + "\n";
                                });
                                hilo1.start();
                            }
                            System.out.println("Bonos: " + bonos);
                        });
                        hilo3.start();
                        try {
                            hilo2.join();
                            hilo3.join();
                        } catch (InterruptedException e) {
                            System.out.println(e.getMessage());
                        }
                    } else {
                        break;
                    }
                }
            } else {
                break;
            }
        }
        Thread hilo4 = new Thread(() -> {
            System.out.println("Ticket:\n" + ticket);
            // montoTotal-=bonos;
            if (montoTotal < 0) {
                montoTotal = 0;
            }
            System.out.println("Monto total " + montoTotal);
            System.out.println("Cantidad de bonos: " + bonos);
        });
        hilo4.start();
        try {
            hilo4.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}
