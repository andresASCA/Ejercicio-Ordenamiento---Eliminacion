import java.util.ArrayList;
import java.util.List;

public class Taller {

    //Creamos nuestra lista
    private List<Motocicleta> taller;

    //Generamos el contructor(para poder acceder a la informacion)
    //desde otra clase
    public Taller(){
        taller =new ArrayList<Motocicleta>();
        predefinir(); //Es el metodo donde se guarda la informacion por defecto que vamos a crear
    }

    //Metodo predefinir
    public void predefinir(){
        taller.add(new Motocicleta(1,"bmw",200,2000,1500));
        taller.add(new Motocicleta(20,"suzuki",500,2025,180));
        taller.add(new Motocicleta(15,"honda",100,2026,2500));
        taller.add(new Motocicleta(11,"ducati",300,1999,980.75f));
        taller.add(new Motocicleta(17,"yamaha",200,2021,1349.57f));


    }

    //Metodo para agregar informacion a la lista
    public void agregar(Motocicleta moto){
        taller.add(moto);
    }

    public void ordenarID(){
        Motocicleta aux; //la variable auxiliar que nos va a ayudar a guardar informacion
        for (int i=0;i<taller.size()-1;i++){
            for (int j=i+1;j<taller.size();j++){
                if(taller.get(i).getCodigo()>taller.get(j).getCodigo()){
                    aux=taller.get(i);
                    taller.set(i,taller.get(j));
                    taller.set(j,aux);
                }
            }

        }
    }

    public void ordenarPrecio(){
        Motocicleta aux;
        int j;
        for(int i=1; i<taller.size();i++){
            aux=taller.get(i);
            j=i-1; //comienza la compracion hacia atras
            while (j>=0 && aux.getPrecio()<taller.get(j).getPrecio()){ //depende de lo que no pida lo modificamos de aqui
                taller.set(j+1,taller.get(j));
                j--;
            }
            taller.set(j+1,aux);
        }
    }

    public void ordenarCilindraje(){
        Motocicleta aux;
        int j;
        for(int i=1; i<taller.size();i++){
            aux=taller.get(i);
            j=i-1; //comienza la compracion hacia atras
            while (j>=0 && aux.getCilindraje()<taller.get(j).getCilindraje()){
                taller.set(j+1,taller.get(j));
                j--;
            }
            taller.set(j+1,aux);
        }
    }


    //Metodo para poder obtener la informacion
    public List<Motocicleta> getTaller(){
        return taller;
    }


}
