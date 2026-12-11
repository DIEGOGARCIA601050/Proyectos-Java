/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ESTRUCTURAS;

import java.util.Date;
import java.util.HashMap;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Set;

/**
 *
 * @author garcd
 */
public class EstructurasDatos
{

    static TreeHash autos = new TreeHash();
    static MultiLista multilista = new MultiLista();

    /**
     * @param args the command line arguments
     */
    public static int contarSucursales(Nodo2 r)
    {
        int cuentaAux = 0;
        if (r != null)
        {
            Nodo2 aux = r;
            do
            {
                if (aux.getObj() instanceof Branch)
                {
                    cuentaAux++;
                } else
                {
                    cuentaAux = cuentaAux + contarSucursales(aux.getAbj());
                }
                aux = aux.getSig();
            } while (aux != r);
        }
        return cuentaAux;
    }

    public static ArrayList<String> conseguir(Nodo2 r, Class<?> Clase)
    {
        ArrayList<String> placas = new ArrayList<>();
        Nodo2 aux = r;
        if (r != null)
        {
            do
            {
                if (Clase.isInstance(aux.getObj()))
                {
                    Nodo2 autoAux = aux;
                    do
                    {
                        placas.add(aux.getObj().toString());

                    } while (autoAux != aux);
                } else
                {
                    placas.addAll(conseguirPlacas(aux.getAbj()));
                }
                //System.out.println(n + aux.getEt() + "");
                //desp(aux.getAbj(), n + "  ");
                aux = aux.getSig();
            } while (aux != r);
        }
        return placas;
    }

    public static TablaHash<Double, Nodo2> conseguirServicios(Nodo2 marca, String NombreServicio)
    {
        TablaHash<Double, Nodo2> servicios = new TablaHash<>(20);
        if (marca != null)
        {
            Nodo2 aux = marca;
            do
            {

                if (aux.getObj() instanceof Branch sucursal)
                {
                    MultiLista ml = new MultiLista();
                    ml.setR(aux.getAbj());
                    Nodo2 servicioEncontrado = ml.busca(aux.getAbj(), NombreServicio);
                    if (servicioEncontrado != null)
                    {
                        Services servicio = (Services) servicioEncontrado.getObj();
                        if (!servicio.lleno(servicioEncontrado.getAbj()))
                        {
                            servicios.put(servicio.getPrecio(), aux);
                        }
                    }
                } else
                {
                    servicios.putAll(conseguirServicios(aux.getAbj(), NombreServicio));
                    System.out.println();
                }
                //System.out.println(n + aux.getEt() + "");
                //desp(aux.getAbj(), n + "  ");
                aux = aux.getSig();
            } while (aux != marca);
        }
        return servicios;
    }

    public static void ordenarPrecios(TablaHash<Double, Nodo2> servicios)
    {
        Double[] precios = servicios.keySet().toArray(new Double[0]);
        precios = Busqueda_y_Ordenamiento.bubleSort(precios);
        for (double precio : precios)
        {
            System.out.println("En " + servicios.get(precio).getArr().getEt() + " en la " + servicios.get(precio).getEt() + " el servicio cuesta " + precio);
        }
    }

    public static void compararPrecios(Nodo2 marca, String NombreServicio)
    {
        System.out.println(NombreServicio);
        TablaHash<Double, Nodo2> servicios = conseguirServicios(marca, NombreServicio);
        ordenarPrecios(servicios);
    }

    public static String mostrarSucursalesGral(Nodo2 r, String caracterSeparador)
    {
        String sucursales = "";
        if (r != null)
        {
            Nodo2 aux = r;
            do
            {
                sucursales += caracterSeparador + aux.getEt() + "\n";
                if (!(aux.getObj() instanceof Branch))
                {
                    sucursales += mostrarSucursalesGral(aux.getAbj(), caracterSeparador + " ");
                }
                //System.out.println(n + aux.getEt() + "");
                //desp(aux.getAbj(), n + "  ");
                aux = aux.getSig();
            } while (aux != r);
        }
        return sucursales;
    }

    public static int contarSucursalesEnCiudad(Nodo2 r, String et)
    {
        MultiLista ml = new MultiLista();
        ml.setR(r);
        Nodo2 ciudad = ml.busca(r, et);
        ArrayList<String> sucursales = conseguir(ciudad, Branch.class);
        return sucursales.size();
    }

    public static void conseguirFechas(Nodo2 r, Date fecha)
    {
        Nodo2 aux = r;
        if (r != null)
        {
            do
            {
                if (aux.getObj() instanceof Auto auto)
                {
                    Nodo2 autoAux = aux;
                    do
                    {
                        if (auto.getFechaIngreso().equals(fecha))
                        {
                            multilista.elimina(auto.getPlacas(), new String[]
                            {
                                autoAux.getArr().getArr().getArr().getArr().getEt(), autoAux.getArr().getArr().getArr().getEt(), autoAux.getArr().getArr().getEt(), autoAux.getArr().getEt(), autoAux.getEt()
                            }, 0, multilista.getR());
                        }

                    } while (autoAux != aux);
                } else
                {
                }
                //System.out.println(n + aux.getEt() + "");
                //desp(aux.getAbj(), n + "  ");
                aux = aux.getSig();
            } while (aux != r);
        }
    }

    public static ArrayList<String> conseguirPlacas(Nodo2 r)
    {
        ArrayList<String> placas = new ArrayList<>();
        Nodo2 aux = r;
        if (r != null)
        {
            do
            {
                if (aux.getObj() instanceof Auto auto)
                {
                    Nodo2 autoAux = aux;
                    do
                    {
                        placas.add(auto.getPlacas());

                    } while (autoAux != aux);
                } else
                {
                    placas.addAll(conseguirPlacas(aux.getAbj()));
                }
                //System.out.println(n + aux.getEt() + "");
                //desp(aux.getAbj(), n + "  ");
                aux = aux.getSig();
            } while (aux != r);
        }
        return placas;
    }

    public static void insertar(Class<?> Clase, Object obj, String c[], int nivel, MultiLista multilista)
    {
        if (Clase.isInstance(obj))
        {
            Nodo2 n = new Nodo2(obj.toString(), obj);
            multilista.inserta(n, c, nivel, multilista.getR());
            System.out.println("");
        }
    }

    public static Nodo2 buscarAutoPorPlacas(String placa)
    {
        NodoArbol nodoAuto = autos.get(placa);
        if (nodoAuto.getObj() instanceof Nodo2 auto)
        {
            String mensaje = "El auto con placas: " + auto.getEt() + " está ";
            while (auto.getArr() != null)
            {
                auto = auto.getArr();
                mensaje = mensaje + " en " + auto.getEt();
            }
            System.out.println(mensaje);
            return auto;
        }
        return null;
    }

    public static void guardar()
    {
        autos = new TreeHash();
        ArrayList<String> placas = conseguir(multilista.getR(),Auto.class);
        String[] arrayPlacas = placas.toArray(new String[]
        {
        });
        arrayPlacas = Busqueda_y_Ordenamiento.bubleSort(arrayPlacas);

        for (String placa : arrayPlacas)
        {
            Nodo2 nodoAuto = multilista.buscaRecursivo(multilista.getR(), placa);
            autos.put(placa, nodoAuto);

        }
        poo.Archivos.guarda(autos, "datos.dat");
    }

    public static void main(String[] args)
    {
        int arr[][] ={{0,'1','1','1','0','0','0','0'},
    /*1B*/{0,0,'0',0,1,0,0,0},
    /*2C*/{0,0,0,0,1,0,1,0},
    /*3D*/{0,0,0,0,0,1,0,0},
    /*4E*/{0,0,0,0,0,0,1,0},
    /*5F*/{0,0,0,0,0,0,1,0},
    /*6G*/{0,0,0,0,0,0,0,1},
    /*7H*/{0,0,0,0,0,0,0,1}
        };
        /*{
            "Marca", "Ciudad", "Sucursal", "Servicio", "Auto"
        };
        /*[]={{0,6,3,7,0,0,0,0},
    {0,0,0,0,2,0,0,0},
    {0,0,0,0,4,0,9,0},
    {0,0,0,0,0,9,0,0},
    {0,0,0,0,0,0,5,0},
    {0,0,0,0,0,0,'1',0},
    {0,0,0,0,0,0,0,8},
    {0,0,0,0,0,0,0,0}};/*{"municipio","estado","pais"};
        PilasE<String> p=new PilasE<>(arr);
        p.inserta("Rojo");
        p.inserta("amarillo");
        p.inserta("naranja");
        p.inserta("verde");
        p.inserta("azul");
        System.out.println(p.elimina());
        System.out.println(PostFijo_Y_Prefijo.prefijo("(9-6)"));
        System.out.println(PostFijo_Y_Prefijo.postfijo("3+6*(9-6)"));
        Integer numeros[]=new Integer[3];
        BiColas<Integer> cola=new BiColas<>(numeros);
        cola.inserta(3);
        cola.inserta(8);
        cola.insertaEnfrente(5);
        cola.eliminaAtras();*/
        //System.out.println('C'-'A');
        Nodo<String> n = new Nodo<>("hola", null);
        /*Nodo<String> n1=new Nodo<>("adios");
        cola.inserta(n);
        cola.inserta(n1);
        System.out.println(cola.elimina().obj);
        ColaCircularDinamica cola2=new ColaCircularDinamica();
        cola2.inserta(n);
        System.out.println(cola2.elimina().obj);
        ListaDoblementeE obj=new ListaDoblementeE();
        obj.inserta(new Nodo2(5));
        obj.inserta(new Nodo2(4));
        obj.inserta(new Nodo2(7));
        obj.inserta(new Nodo2(6));
        /*System.out.println(obj.desp());
        System.out.println(obj.elimina(new Nodo1(7)));
        System.out.println(obj.desp());*/

        // =================================================================
        // NIVEL 0: BRAND (Marca)
        // =================================================================
        // =================================================================
        // NIVEL 0: BRAND (Marca)
        // =================================================================
        /*Brand brand1 = new Brand("Toyota");
        Nodo2 nodoBrand1 = new Nodo2("Toyota", brand1);

        multilista.setR(multilista.inserta(nodoBrand1, new String[]
        {
            "Toyota"
        }, 0, multilista.getR()));

        // =================================================================
        // NIVEL 1: CITY (Ciudad)
        // =================================================================
        City city1 = new City("CDMX");
        insertar(City.class, city1, new String[]
        {
            "Toyota", city1.getNom()
        }, 0, multilista);

        City city2 = new City("Toluca");
        insertar(City.class, city2, new String[]
        {
            "Toyota", city2.getNom()
        }, 0, multilista);

        // =================================================================
        // NIVEL 2: BRANCH (Sucursal)
        // =================================================================
        Branch branch1 = new Branch("Sucursal Centro", "Av. Juarez 123", "Ana Gomez");
        insertar(Branch.class, branch1, new String[]
        {
            "Toyota", "CDMX", branch1.getNom()
        }, 0, multilista);

        Branch branch2 = new Branch("Sucursal Tollocan", "Av. Paseo Tollocan 123", "Ana Gomez");
        insertar(Branch.class, branch2, new String[]
        {
            "Toyota", "Toluca", branch2.getNom()
        }, 0, multilista);

        // =================================================================
        // NIVEL 3: SERVICES (Servicio)
        // =================================================================
        Services serv1 = new Services("Alineacion y Balanceo", 350.0, 10);
        Services serv2 = new Services("Alineacion y Balanceo", 450.0, 5);

        // Ruta de 4 elementos para posicionar el servicio en la sucursal
        insertar(Services.class, serv1, new String[]
        {
            "Toyota", "CDMX", "Sucursal Centro", "Alineacion y Balanceo"
        }, 0, multilista);
        insertar(Services.class, serv2, new String[]
        {
            "Toyota", "Toluca", "Sucursal Tollocan", "Alineacion y Balanceo"
        }, 0, multilista);

        // =================================================================
        // NIVEL 4: AUTOS (Dentro del Servicio) - ¡NUEVO!
        // =================================================================
        // Creamos los autos que van a recibir ese servicio específico
        Auto auto1 = new Auto("XAB-8090", "Hilux", 2023, new Date());
        Auto auto2 = new Auto("XYZ-9876", "Corolla", 2022, new Date());
        Auto auto3 = new Auto("XAA-2749", "Corolla", 2022, new Date());
        Auto auto4 = new Auto("XCA-1749", "Corolla", 2022, new Date());
        Auto auto5 = new Auto("XDA", "Corolla", 2022, new Date());
        Auto auto6 = new Auto("XEA", "Corolla", 2022, new Date());
        Auto auto7 = new Auto("XFA", "Corolla", 2022, new Date());
        Auto auto8 = new Auto("AG", "Corolla", 2022, new Date());


        /* * El arreglo 'c' ahora tiene 5 elementos para trazar la ruta completa:
         * [Brand, City, Branch, Service, Auto_Placas]
         */
        /*insertar(Auto.class, auto1, new String[]
        {
            "Toyota", "Toluca", "Sucursal Tollocan", "Alineacion y Balanceo", auto1.getPlacas()
        }, 0, multilista);
        insertar(Auto.class, auto2, new String[]
        {
            "Toyota", "Toluca", "Sucursal Tollocan", "Alineacion y Balanceo", auto2.getPlacas()
        }, 0, multilista);
        insertar(Auto.class, auto3, new String[]
        {
            "Toyota", "CDMX", "Sucursal Centro", "Alineacion y Balanceo", auto3.getPlacas()
        }, 0, multilista);
        insertar(Auto.class, auto4, new String[]
        {
            "Toyota", "CDMX", "Sucursal Centro", "Alineacion y Balanceo", auto4.getPlacas()
        }, 0, multilista);
        insertar(Auto.class, auto5, new String[]
        {
            "Toyota", "CDMX", "Sucursal Centro", "Alineacion y Balanceo", auto5.getPlacas()
        }, 0, multilista);
        insertar(Auto.class, auto6, new String[]
        {
            "Toyota", "CDMX", "Sucursal Centro", "Alineacion y Balanceo", auto6.getPlacas()
        }, 0, multilista);
        insertar(Auto.class, auto7, new String[]
        {
            "Toyota", "CDMX", "Sucursal Centro", "Alineacion y Balanceo", auto7.getPlacas()
        }, 0, multilista);
        insertar(Auto.class, auto8, new String[]
        {
            "Toyota", "CDMX", "Sucursal Centro", "Alineacion y Balanceo", auto8.getPlacas()
        }, 0, multilista);

        /*Nodo2 autoEncontrado = multilista.buscaRecursivo(nodoBrand1, "AB");
        System.out.println(autoEncontrado);
        /*System.out.println(contarSucursales( multilista.getR()));
        System.out.println(contarSucursalesEnCiudad( multilista.getR(), "Madrid"));
        System.out.println("------------");
        System.out.println(mostrarSucursalesGral( multilista.getR(), " "));
        System.out.println("------------");
        multilista.desp( multilista.getR(), " ");*/
        /*TablaHash <Double, Nodo2> servicios = conseguirServicios(multilista.busca( multilista.getR(), "Toyota"), "Alineacion y Balanceo");
        Set<Double> keySet = servicios.keySet();
        Double[] precios = keySet.toArray(new Double[0]);
        //precios = Busqueda_y_Ordenamiento.bubleSort(precios);
        for (double precio : precios)
        {
            System.out.println("En la ciudad de "+servicios.get(precio).getArr().getEt()+" en la sucursal " + servicios.get(precio).getEt() + " el servicio cuesta " + precio);
        }*/
        compararPrecios(multilista.busca(multilista.getR(), "Toyota"), "Alineacion y Balanceo");
        /*multilista.desp(multilista.getR(), " ");
        guardar();
        buscarAutoPorPlacas("XYZ-9876");
        autos.elMasGrande().enOrden(autos.elMasGrande().getR());*/
        //new Grafo(arr).recorrer();
        System.out.println(new ValidarCaracteresDeApertura().validarCadena("{()}"));

        /*NodoArbol n=new NodoArbol("7", 3);
        Arbol arbol=new Arbol();
        arbol.setR(n);
        arbol.inserta(new NodoArbol("6",6));
        arbol.inserta(new NodoArbol("6.1",6));
        arbol.inserta(new NodoArbol("5",6.1));
        arbol.inserta(new NodoArbol("4",7));
        arbol.inserta(new NodoArbol("3",6.1));
        arbol.inserta(new NodoArbol("2",4));
        arbol.inserta(new NodoArbol("1",7));
        //arbol.inserta(n, new NodoArbol("2.1",4));
        //arbol.inserta(n, new NodoArbol("6",5));
        //arbol.inserta(n, new NodoArbol("6.1",5));
        //arbol.inserta(n, new NodoArbol("B",21));
        //n=arbol.balancearArbol(n);
        /*System.out.println("En orden");
        arbol.enOrden(n);
        System.out.println("------------");
        System.out.println("Pre orden");
        arbol.enOrden(arbol.getR());
        /*System.out.println("----------------");
        System.out.println("Post orden");
        System.out.println("cuenta izquierda: "+arbol.cuenta(n.getIzq())+" cuenta derecha"+arbol.cuenta(n.getDer()));
        /*
        System.out.println(arbol.busca("H", n).getObj());
        NodoArbol arr[]=new NodoArbol[2];
        arbol.elimina(arr, "B", n);
        System.out.println("dato eliminado "+arr[0].getEt());
        n=arr[1];
        arbol.elimina(arr, "F", n);
        System.out.println("dato eliminado: "+arr[0].getEt());
        n=arr[1];
        arbol.elimina(arr, "D", n);
        System.out.println("dato eliminado: "+arr[0].getEt());*/
    }
}
