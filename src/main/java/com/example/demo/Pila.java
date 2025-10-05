package com.example.demo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Stack;
public class Pila extends Application {
    int contadorPa = 0;
    int contadorCor = 0;
    int contadorLla = 0;

    private Stack<Character>pila;

    public Pila(){

        pila=new Stack<Character>();
    }

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(Pila.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Comprobacion");
        stage.setScene(scene);
        stage.show();
    }

    public boolean esVacio(){
        return pila.isEmpty();
    }
    public void push(Character c){
        pila.push(c);
    }
    public Character pop() throws Exception{
        if (esVacio()){
            throw new Exception("El codigo no balanceado");
        }
        return pila.pop();
    }

    public boolean balanceo(String codigo) throws Exception{
        for (int i = 0; i<codigo.length(); i++){
            if (codigo.charAt(i) == '(' ||  codigo.charAt(i) == '[' ||  codigo.charAt(i) == '{' ){
                pila.push(codigo.charAt(i));
                if(codigo.charAt(i) == '('){contadorPa++;}
                if(codigo.charAt(i) == '['){contadorCor++;}
                if (codigo.charAt(i) == '{'){contadorLla++;}
            }else {
                if (codigo.charAt(i) == ')' ||  codigo.charAt(i) == ']' ||  codigo.charAt(i) == '}' ){
                    if (codigo.charAt(i) == ')' && this.pop()!='('  || codigo.charAt(i) == ']' && this.pop()!='[' || codigo.charAt(i) == '}' && this.pop()!='{'){
                        return false;
                    }
                }
            }
        }
        if (esVacio())
            return true;
        return false;
    }
}
