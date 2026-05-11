package husom;

import java.io.IOException;
//generic types
public class Other{
    private Object myObj;
    private Object[] eList;
    private num=0;
    public static void EXIST(){
        System.out.println("husom");
    }
    public List(Object object){
        myObj=object;
        eList=new myObj[10];
    }
    public void add(myObj x){
        if(num>eList.length){
            eList=Arrays.copyOf(eList,eList.length+10);
        }
        eList[num]=x;
        num++;
    }
    public int get(int y){
        if(y<=num){
            return eList[y]
        }else{
            throw IOException "Nuh uh";
        }
    }
    public void set(int y,myObj z){
        if(y<=num){
            eList[y]=z;
        }else{
            throw IOException "Still, Nuh uh";
        }
    }
    public void remove(int a,myObj b){
        
    }
}