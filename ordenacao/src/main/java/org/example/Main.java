package org.example;

import Classes.lista.listaEncadeada;

public class Main {
        public static void main(String[] args) {
            listaEncadeada lista = new listaEncadeada();

            // adiciona valores desordenados
            lista.preencherDesordenada(1, 20);

            //insercao direta
            System.out.println("Lista antes da inserção direta:");
            lista.imprimir();
            //lista.SelecaoDireta();
            //lista.InsercaoDireta();
            //lista.Bolha();
            //lista.quickComPivo();
            //lista.Shake();
            //lista.Heap();
            //lista.shell();
            //lista.quickSemPivo();
           // lista.tim();
            //lista.gnome();
            //lista.mergeSort();
            //lista.comb();
          //  lista.insercaoBinariaLista();
            //lista.radixSort();
           // lista.countingSort();
            lista.bucketSort();
            System.out.println("Lista depois da inserção direta:");
            lista.imprimir();
        }

}