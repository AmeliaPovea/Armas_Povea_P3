import java.util.ArrayList;
import java.util.List;

public class InventarioProductos {
    //Unicamente se debe usar ArrayList
    //Escriba los nombres de los Autores
    //Autor1: Armas Alisson
    //Autor2: Povea Amelia
    private List<Producto> productos;

    public InventarioProductos() {
        this.productos = new ArrayList<Producto>();
        llenarLista();
    }

    public void llenarLista(){
        productos.add(new Producto(25, "HP","MONITOR", 5 ));
        productos.add(new Producto(14, "Lenovo","TECLADO", 2 ));
        productos.add(new Producto(10, "Samsung","GRAFICA", 8 ));
        productos.add(new Producto(9, "Dell","PROCESADOR", 12 ));
        productos.add(new Producto(20, "Asus","MONITOR", 1 ));
        productos.add(new Producto(17, "MAC","TECLADO", 4 ));
    }

    public List<Producto> obtenerLista(){
        return productos;
    }

    public List<Producto> listaPorCategoria (String categoria){
        List<Producto> productosCategoria = new ArrayList<Producto>();
        for(Producto p: productos){
            if(p.getCategoria().contains(categoria)){
                productosCategoria.add(p);
            }
        }
        return productosCategoria;
    }

    public void ordenarListaID(){
        Producto aux;
        for(int i = 0; i<productos.size()-1; i++){
            for(int j=i+1; j<productos.size(); j++){
                if(productos.get(j).getId() < productos.get(i).getId()){
                    aux = productos.get(i);
                    productos.set(i, productos.get(j));
                    productos.set(j, aux);
                }
            }
        }
    }

    public void ordenarListaStock(){
        Producto aux;
        for(int i = 0; i<productos.size()-1; i++){
            for(int j=i+1; j<productos.size(); j++){
                if(productos.get(j).getCantidad() < productos.get(i).getCantidad()){
                    aux = productos.get(i);
                    productos.set(i, productos.get(j));
                    productos.set(j, aux);
                }
            }
        }
    }

    public List<Producto> ordenarListaCantidad(String categoria){
        List<Producto> productos1 = listaPorCategoria(categoria);

        Producto aux;
        for(int i = 0; i<productos1.size()-1; i++){
            for(int j=i+1; j<productos1.size(); j++){
                if(productos1.get(j).getCantidad() > productos1.get(i).getCantidad()){
                    aux = productos1.get(i);
                    productos1.set(i, productos1.get(j));
                    productos1.set(j, aux);
                }
            }
        }
        return productos1;
    }
//    public void ordenar(){
//        for(int i = 0; i<lista.size()-1; i++){
//            for(int j = i+1; j<lista.size(); j++){
//                if(i > j)
//
//                    aux = i
//                lista(i) = j
//                lista(j) = aux
//            }
//        }
//    }

    public int buscarPorID(int id){
        ordenarListaID();
        int inf =0;
        int sup = productos.size();
        int centro;

        while (inf <= sup){
            centro = (inf+sup)/2;
            if (productos.get(centro).getId() == id){
                productos.get(centro);
                return centro;
            }
            if (productos.get(centro).getId()<productos.get(sup).getId()){
                sup = centro - 1;
            }else {
                inf = centro + 1;
            }
        }
        return -1;
    }

    public Producto buscarPorStock(){
        ordenarListaStock();
        int mayor = productos.size() - 1;
        return productos.get(mayor);
    }


}
