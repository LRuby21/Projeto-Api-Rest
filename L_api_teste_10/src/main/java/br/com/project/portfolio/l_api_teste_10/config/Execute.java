package br.com.project.portfolio.l_api_teste_10.config;

import java.util.Comparator;
import java.util.ArrayList;
import java.util.List;

public class Execute {
    public static void main(String[] args) {

        List<String> lista = List.of("Jean", "Lucca", "Nicolle", "Karina", "Millena");
        lista = lista.stream().sorted().toList();

        for (String nome : lista){
            System.out.println(nome);
        }


    }

}
