/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package programacionparalela;

import cjb.ci.Lecturas;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.Duration;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author garcd
 */
public class ProgramacionParalela {

    /**
     * @param args the command line arguments
     * @throws java.lang.InterruptedException
     */
    static int bonos = 0;
    static ArrayList<ArrayList<Producto>> anaqueles;

    /*public static synchronized void sumarMonto(double monto) {
        montoTotal += monto;
    }
    */

    /**public static Runnable iniciarTienda = () -> {
        while (true) {
            System.out.println("1 Jabones\n2 Lacteos\n3 Botanas\n4 Refrescos y Licores");
            System.out.println("[1-4] Seleccionar categoría 6 salir");
            int opc1 = Lecturas.entero(null);
            if (opc1 != 6) {
                ArrayList<Producto> anaquel = anaqueles.get(opc1 - 1);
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
                            Thread hilo1 = new Thread(() -> {
                                ticket += "- "+cantidad + " " + anaquel.get(opc2 - 1).nombre + " "
                                        + anaquel.get(opc2 - 1).precios[opc3 - 1] + "\n";
                            });
                            hilo1.start();
                            montoTotal += anaquel.get(opc2 - 1).precios[opc3 - 1] * cantidad;
                        }
                        Thread hilo2 = new Thread(() -> {
                            if (montoTotal >= 3500) {
                                montoTotal = montoTotal * .94;
                            } else if (montoTotal < 3500 && montoTotal >= 2300) {
                                montoTotal = montoTotal * .97;
                            }
                            bonos += (int) (montoTotal / 1000) * 150;
                        });
                        hilo2.start();
                        Thread hilo3 = new Thread(() -> {
                            System.out.println("5 para regresar productos");
                            int regresar = Lecturas.entero(null);
                            if (regresar == 5) {
                                System.out.println("cuantos productos quieres regresar");
                                cantidad = Lecturas.entero(null);
                                montoTotal -= anaquel.get(opc2 - 1).precios[opc3 - 1] * cantidad;
                                if (montoTotal < 0) {
                                    montoTotal = 0;
                                }
                            }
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
            System.out.println("Monto total " + montoTotal);
            System.out.println("Cantidad de bonos: " + bonos);
        });
        hilo4.start();
        try {
            hilo4.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    };**/

    public static void main(String[] args) throws InterruptedException {
        String Tamanos[] = new String[] {
                "Chicas", "Medianas", "Grandes"
        };
        anaqueles = new ArrayList<ArrayList<Producto>>();

        ArrayList<Producto> Lacteos = new ArrayList<Producto>();
        Lacteos.add(
                new Producto("Leches", new String[] {
                        "Alpura", "Lala", "Santa Clara"
                }, new int[] {
                        30, 28, 33
                }));

        ArrayList<Producto> Botanas = new ArrayList<Producto>();
        Botanas.add(
                new Producto("Sabritas", Tamanos, new int[] {
                        20, 40, 90
                }));
        Botanas.add(
                new Producto("Chips", new String[] {
                        "Chicas", "Medianas", "Grandes"
                }, new int[] {
                        18, 35, 70
                }));
        Botanas.add(
                new Producto("Cacahuates", new String[] {
                        "Chicas", "Grandes"
                }, new int[] {
                        20, 35
                }));

        ArrayList<Producto> Jabon = new ArrayList<>();
        Jabon.add(
                new Producto("Ariel", Tamanos, new int[] {
                        3, 20, 45
                }));
        Jabon.add(
                new Producto("Roma", Tamanos, new int[] {
                        12, 18, 43
                }));
        Jabon.add(
                new Producto("Ace", Tamanos, new int[] {
                        14, 24, 51
                }));

        ArrayList<Producto> RefrescosYlicores = new ArrayList<>();
        RefrescosYlicores.add(
                new Producto("Centenario", new String[] {
                        "Chico", "Grande"
                }, new int[] {
                        80, 350
                }));

        // ArrayList<Producto> Cigarros=new ArrayList<>();
        anaqueles.add(Jabon);
        anaqueles.add(Lacteos);
        anaqueles.add(Botanas);
        anaqueles.add(RefrescosYlicores);
        System.out.println("Bienvenido al sistema de compra de Productos.");
        IniciarTienda tienda=new IniciarTienda(bonos,0);
        Thread hiloGral = new Thread(tienda);
        hiloGral.start();
        hiloGral.join();
        bonos=tienda.bonos;
        Thread hilo5 = new Thread(() -> {
            System.out.println("¿Quieres usar tus bonos para una siguente compra? (0 para si, 1 para no)");
            int opc4 = Lecturas.entero(null);
            if (opc4 == 0) {
                IniciarTienda tienda1=new IniciarTienda(bonos,0-bonos);
                Thread hiloGral1=new Thread(tienda1);
                hiloGral1.start();
                try {
                    hiloGral1.join();
                } catch (InterruptedException e) {
                    System.out.println(e);
                }
                double montoOriginal = tienda1.montoTotal;
                tienda1.montoTotal -= bonos;
                bonos -= montoOriginal;
                if (bonos < 0) {
                    bonos = 0;
                }
            }
            //System.out.println("Monto original: " + montoTotal);
        });
        hilo5.start();
        // hilo4.join();
        // anaqueles.add(Cigarros);
        /*
         * CuentaBancaria alumnos[] =
         * {
         * new CuentaBancaria("Pedro"), new CuentaBancaria("Sara"), new
         * CuentaBancaria("Laila"), new CuentaBancaria("Memo"), new
         * CuentaBancaria("Luis")
         * };
         * System.out.
         * println("(1) Primer Beca --> (2) $1500\nSegunda Beca --> (3) $3500\nTercera Beca $4500\n o 0 para no dar beca"
         * );
         * System.out.println("Elige una opcion (1, 2 o 3)");
         * Runnable depositar = () ->
         * {
         * for (int i = 0; i < alumnos.length; i++)
         * {
         * System.out.println("Tipo de beca");
         * int opc = Lecturas.entero(null);
         * switch (opc)
         * {
         * case 1:
         * alumnos[i].deposito(1500);
         * break;
         * case 2:
         * alumnos[i].deposito(3500);
         * break;
         * case 3:
         * alumnos[i].deposito(4500);
         * break;
         * case 0:
         * alumnos[i].deposito(0);
         * break;
         * default:
         * System.out.println("opcion no valida");
         * }
         * }
         * };
         * Thread hilo1=new Thread(depositar);
         * Thread hilo2=new Thread(depositar);
         * Thread hilo3=new Thread(depositar);
         * hilo1.start();
         * hilo2.start();
         * hilo3.start();
         * hilo1.join();
         * hilo2.join();
         * hilo3.join();
         * for (CuentaBancaria alumno : alumnos)
         * {
         * System.out.println("El alumno "+ alumno.nombre+" tiene $"+alumno.getSaldo());
         * }
         * /*Cliente clientes[]=new Cliente[5];
         * Thread pagos[]=new Thread[5];
         * for (int i = 0; i < clientes.length; i++)
         * {
         * System.out.println("Ingresa tu nombre");
         * clientes[i]=new
         * Cliente(Lecturas.cadena(null),Lecturas.doble("ingresa el monto"));
         * System.out.println("El cliente "+clientes[i].nombre+" pagó $"+clientes[i].
         * monto);
         * pagos[i]=new Thread(clientes[i]);
         * pagos[i].start();
         * }
         * System.out.println("monto total: "+montoTotal);
         * /*Alumno alumnos[]=new Alumno[5];
         * for (int i = 0; i < alumnos.length; i++)
         * {
         * System.out.println("Ingresa el nombre del alumno");
         * alumnos[i]=new Alumno(Lecturas.cadena(null));
         * }
         * Thread docente1=new Thread(()->
         * {
         * for (int i = 0; i < alumnos.length; i++)
         * {
         * alumnos[i].agregarCalificacion(Lecturas.doble("Ingresa la calificación"));
         * }
         * });
         * Thread docente2=new Thread(()->
         * {
         * for (int i = 0; i < alumnos.length; i++)
         * {
         * alumnos[i].agregarCalificacion(Lecturas.doble("Ingresa la calificación"));
         * }
         * });
         * docente1.start();
         * docente2.start();
         * docente1.join();
         * docente2.join();
         * for (int i = 0; i < alumnos.length; i++)
         * {
         * System.out.println("El alumno "+alumnos[i].nombre+" tiene un promedio de "
         * +alumnos[i].promedio/2);
         * }
         * /*Producto coca=new Producto("Coca-Cola",30,0);
         * Thread empleado1=new Thread(()->
         * {
         * coca.agregarProducto(10);
         * });
         * Thread empleado2=new Thread(()->
         * {
         * coca.agregarProducto(10);
         * });
         * empleado1.start();
         * empleado2.start();
         * empleado1.join();
         * empleado2.join();
         * System.out.println("Cantidad: "+coca.cantidad);
         * /*Runnable tarea1 = () ->
         * {
         * Figuras.getFigura1();
         * Figuras.getFigura3();
         * };
         * Runnable tarea2 = () ->
         * {
         * System.out.println("Ingresa un numero");
         * int numero = Lecturas.entero(null);
         * int resultado = 1;
         * int cuenta = 2;
         * while (cuenta <= numero)
         * {
         * resultado = resultado * cuenta;
         * cuenta++;
         * }
         * System.out.println("resultado: " + resultado);
         * };
         * /*Thread hiloFiguras=new Thread(tarea1);
         * Thread hiloFactorial=new Thread(tarea2);
         * hiloFiguras.setPriority(Thread.MIN_PRIORITY);
         * hiloFactorial.setPriority(Thread.MAX_PRIORITY);
         * Mensaje.ejecutar();
         * hiloFiguras.start();
         * hiloFactorial.start();
         * Thread blocDeNotas=new Thread(new AbrirPrograma("notepad.exe"));
         * Thread word=new Thread(new
         * AbrirPrograma("C:\\\\Program Files\\\\Microsoft Office\\\\root\\\\Office16\\\\WINWORD.EXE"
         * ));
         * Thread powerPoint=new Thread(new
         * AbrirPrograma("C:\\\\Program Files\\\\\\\\Microsoft Office\\\\root\\\\Office16\\\\POWERPNT.EXE"
         * ));
         * blocDeNotas.setPriority(Thread.MAX_PRIORITY);
         * word.setPriority(Thread.NORM_PRIORITY);
         * powerPoint.setPriority(Thread.MIN_PRIORITY);
         * powerPoint.start();
         * word.start();
         * blocDeNotas.start();
         * /*String materias[]={"BD", "Redes", "POO", "Paralela", "Estructura"};
         * System.out.println("Nombre:");
         * String nombre=Lecturas.cadena(null);
         * System.out.println("Numero de cuenta:");
         * String matricula=Lecturas.cadena(null);
         * Alumno alumnoActual=new Alumno(nombre, matricula);
         * Thread hilo=new Thread(()->{
         * int opc=0, i=0;
         * do
         * {
         * System.out.println("Elige una materia");
         * System.out.println("""
         * 1 BD
         * 2 Redes
         * 3 POO
         * 4 Paralela
         * 5 Estructura
         * 6 Terminar""");
         * opc=Lecturas.entero(null);
         * if(opc!=6)
         * {
         * if(!alumnoActual.buscarMateria(materias[opc-1]))
         * {
         * alumnoActual.materias[i]=materias[opc-1];
         * i++;
         * }
         * }
         * } while (opc!=6);
         * });
         * hilo.start();
         * hilo.join();
         * alumnoActual.mostrarHorario();
         * //SumaLambda.main(new String[]{});
         * /**
         * int cuenta[] = { 0 }; String respuesta[] = { ""
         * };
         *
         * String preguntas[] =
         * {
         * "¿Qué prefieres, chatgpt o gemini?", "¿Qué prefieres, Iphone o Android?",
         * "¿Qué prefieres, jamaica u horchata?", "¿Cuál es tu peinado favorito?",
         * "¿Cuál es tu vestuario favorito?", "¿Cuál es tu familiar favorito?",
         * "¿Cuál es tu canción favorita?", "¿Cuál es tu Serie favorita?",
         * "¿Cuál es tu Pelicula favorita?", "¿Cuál es tu Cantante favorito?",
         * "¿Cuál es tu Deporte favorito?", "¿Cuál es tu Partido político favorito?",
         * "¿Cuál es tu Color favorito?", "¿Cuál es tu Animal favorito?",
         * "¿Cuál es tu comida favorita?"
         * };
         * Thread hiloUno = new Thread(() ->
         * {
         * int cuenta=0;
         * System.out.println("Empieza el cuestionario");
         * for (int i = 0; i < preguntas.length; i++)
         * {
         * //respuesta[0]="";
         * System.out.println(preguntas[i]);
         * Thread hilo = new Thread(new GuardaRespuestas());
         * hilo.start();
         * try
         * {
         * hilo.join(5000);
         * } catch (InterruptedException ex)
         * {
         * System.out.println(ex);
         * }
         * if (!(GuardaRespuestas.respuesta.equals("") || GuardaRespuestas.respuesta ==
         * null || GuardaRespuestas.respuesta.isBlank()))
         * {
         * System.out.println("\nRespuesta " + GuardaRespuestas.respuesta + "\n");
         * cuenta++;
         * }
         * }
         * //new Thread(new CuentaRespuestas()).start();
         * 
         * System.out.println("preguntas respondidas " + cuenta);
         * });
         * hiloUno.start();
         * /*int productos[]=new int[4];
         * int total=0;
         * Hilos hiloUno=new Hilos()
         * {
         * 
         * public void run()
         * {
         * System.out.println("ingresa el precio");
         * System.out.println("de la laptop");
         * productos[0]=Lecturas.entero(null);
         * System.out.println("del celular");
         * productos[1]=Lecturas.entero(null);
         * System.out.println("del cargador");
         * productos[2]=Lecturas.entero(null);
         * }
         * };
         * Hilos hiloDos =new Hilos()
         * {
         * public void run()
         * {
         * for (int i = 1; i <=productos.length; i++)
         * {
         * productos[3]=productos[3]+productos[i];
         * }
         * }
         * };
         * Hilos hiloTres=new Hilos()
         * {
         * public void run()
         * {
         * if (true)
         * {
         * 
         * }
         * System.out.println("");
         * }
         * };
         *
         * hiloUno.join();*
         * Hilos hiloPares = new Hilos(() ->
         * {
         * int suma = 0;
         * for (int i = 0; i < 15; i++)
         * {
         * if (i % 2 == 0)
         * {
         * suma += i;
         * }
         * }
         * System.out.println("El resultado de la suma par es: " + suma);
         * });
         * Hilos hiloImpares = new Hilos(() ->
         * {
         * int suma = 0;
         * for (int i = 0; i < 15; i++)
         * {
         * if (i % 2 == 1)
         * {
         * suma += i;
         * }
         * }
         * System.out.println("El resultado de la suma impar es: " + suma);
         * });
         * hiloPares.start();
         * hiloImpares.start();
         * /*hiloUno.start();
         * //hiloDos.start();
         * //hiloTres.start();
         * Thread.sleep(Duration.ofSeconds(5));
         * try
         * {
         * hiloUno.join();
         * System.out.println("preguntas respondidas: " + cuenta[0]);
         * br.close();
         * return;
         * //hiloDos.join();
         * } catch (InterruptedException | IOException e)
         * {
         * System.out.println("Excepción:\n" + e + "\n" + e.getMessage());
         * }
         * /*Operaciones operaciones=new Operaciones();
         * Hilos hiloSuma=new Hilos(){
         * 
         * @Override
         * public void run()
         * {
         * operaciones.sumar();
         * }
         * };
         * Hilos hiloResta=new Hilos(new Resta());
         * hiloSuma.start();
         * hiloResta.start();
         * try
         * {
         * hiloSuma.join();
         * hiloResta.join();
         * } catch (InterruptedException e)
         * {
         * System.out.println("Exepción "+e.getMessage());
         * }
         *
         * Hilos cuadrado = new Hilos(new Cuadrado());
         * Hilos rectangulo = new Hilos(new Rectangulo());
         * Hilos triangulo = new Hilos(new Triangulo());
         * Hilos circulo = new Hilos(new Circulo());
         * triangulo.start();
         * Thread.sleep(Duration.ofSeconds(3));
         * cuadrado.start();
         * circulo.start();
         * Thread.sleep(Duration.ofSeconds(6));
         * rectangulo.start();
         * 
         * try
         * {
         * hiloPares.join();
         * hiloImpares.join();
         * cuadrado.join();
         * rectangulo.join();
         * triangulo.join();
         * circulo.join();
         * } catch (InterruptedException e)
         * {
         * System.out.println("El hilo fue interrumpido");
         * }
         * /*Operaciones suma=new Operaciones();
         * Operaciones resta=new Operaciones();
         * suma.sumar();
         * System.out.println("resultado: "+suma.operandos[2]);
         * resta.restar();
         * System.out.println("resultado: "+resta.operandos[2]);
         * /*Operaciones suma1=new Operaciones(3,2);
         * Operaciones suma2=new Operaciones(7,4);
         * Thread hilo1=new Thread(suma1);
         * Thread hilo2=new Thread(suma2);
         * hilo1.start();
         * hilo2.start();
         * System.out.println("Iniciando suma");
         * hilo1.join();
         * hilo2.join();
         * try
         * {
         * } catch (InterruptedException ex)
         * {
         * System.out.println("----------------\n"+ex+ex.getMessage()+
         * "\n----------------");
         * }
         * double multiplicacion=suma2.resultado/suma1.resultado;
         * System.out.println("terminando suma "+multiplicacion+" L");
         * System.out.println(suma1.resultado*suma2.resultado);
         */ /*
             * int matriz[][] =
             * {
             * {
             * 1, 4, 7
             * },
             * {
             * 12, 5, 10
             * },
             * {
             * 24, 29, 39
             * }
             * };
             * int mResultados[] = new int[9];
             */ ExecutorService executor = Executors.newFixedThreadPool(2);
        /*
         * for (int i = 0; i < matriz.length; i++)
         * {
         * SumaMatricial sumaActual = new SumaMatricial(i, matriz, mResultados);
         * executor.submit(sumaActual);
         * }
         * /*Future<?> submit = executor.submit(new AbrirPrograma("notepad.exe"));
         * Future<?> submit1 = executor.submit(new
         * AbrirPrograma("C:\\Program Files\\\\Microsoft Office\\root\\Office16\\POWERPNT.EXE"
         * ));
         * 
         * Future<?> submit2 = executor.submit(new
         * AbrirPrograma("C:\\Program Files\\Microsoft Office\\root\\Office16\\WINWORD.EXE"
         * ));
         */
        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);
        /*
         * String mensaje="";
         * for (int i = 0; i < mResultados.length; i++)
         * {
         * mensaje+=mResultados[i]+" ";
         * if (i%3==0)
         * {
         * mensaje+="\n";
         * }
         * }
         * System.out.println(mensaje);
         */
    }
}
