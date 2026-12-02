/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controladores;

import java.util.List;
import java.util.ArrayList;
import classes.Livro;

public class ControlaLivros {
    private List <Livro> livros;
    
    
    public ControlaLivros(){
        this.livros =  new ArrayList();
    }
    private boolean Valido(int codigo){
        for(Livro l :this.livros){
            if(l.getCodigo() == codigo){
                return false;
            }
        }
        return true;
    }
    public void adicionar(Livro l)throws Exception{
        if(Valido(l.getCodigo())){
            this.livros.add(l);
        }
        else{
            throw new Exception
                    ("Codigo duplicado!!");
        }
    }
    
    public List<Livro>getlivros(){
        return livros;
    }
    public List<Livro> Filtrar(int codigo){
        List<Livro> listafiltrada = new ArrayList();
        for(Livro l : livros){
            if(l.getCodigo()== codigo){
                listafiltrada.add(l);
            }
        }
        return listafiltrada;
    }
    
    public Livro buscarPorCodigo(int codigo){
        for(Livro l : livros){
            if(l.getCodigo()==codigo){
                return l;
            }
        }
        return null;
    }
    
    public void emprestar(int codigo) throws Exception{
        Livro l = buscarPorCodigo(codigo);
        if(l == null){
            throw new Exception("Livro não encontrado!");
        }
        if(!"Disponível".equals(l.getStatus())){
            throw new Exception("Livro já está emprestado!");
        }
        l.setStatus("Emprestado");
    }

    public void devolver(int codigo) throws Exception{
        Livro l = buscarPorCodigo(codigo);
        if(l == null){
            throw new Exception("Livro não encontrado!");
        }
        if("Disponível".equals(l.getStatus())){
            throw new Exception("Livro já está disponível!");
        }
        l.setStatus("Disponível");
    }
}
