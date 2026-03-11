package org.example.singletonpattern;
import java.io.*;

public class BreakSingletonUsingSerialization {
    static void main() throws IOException, ClassNotFoundException {
        Singleton instanceOne= Singleton.getInstance();
        //serialize
        ObjectOutput out= new ObjectOutputStream(new FileOutputStream("filename.ser"));
        out.writeObject(instanceOne);
        out.close();

        //deserialize from file to obj
        ObjectInput in =new ObjectInputStream(new FileInputStream("filename.ser"));
        Singleton instanceTwo= (Singleton) in.readObject();
        in.close();

        System.out.println(instanceOne.hashCode());
        System.out.println(instanceTwo.hashCode());

    }
}
