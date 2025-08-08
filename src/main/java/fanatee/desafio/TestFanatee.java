package fanatee.desafio;

import static org.junit.Assert.assertEquals;
import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

public class TestFanatee {
    private List<String> nomesButtonMenu;

    @Before
    public void setUp() {
        //Executa antes de cada @Test
    	//criei essa lista apenas para simular os botoes.
        nomesButtonMenu = new ArrayList<String>();        
        nomesButtonMenu.add("GDPR Scene");
        nomesButtonMenu.add("Avancar Progresso");
        nomesButtonMenu.add("Play");
    }
	
    public static int getButtonIndexByName(String nameButton, List<String> nomesButtonMenu) {
        for (int i = 0; i < nomesButtonMenu.size(); i++) {
            if (nomesButtonMenu.get(i).equals(nameButton)) {
            	//caso encontre o nome, vai ser retornado o indice
            	return i;
            }
        }//caso nao encontre vai retornar -1
		return -1; 
		
    }

    @Test
    public void testReturnButtonIndexExists() {
        assertEquals(1, getButtonIndexByName("Avancar Progresso", nomesButtonMenu));
        System.out.println("teste index valido " + getButtonIndexByName("Avancar Progresso", nomesButtonMenu));
    }
    
    @Test
    public void testReturnButtonIndexNotFound() {
        assertEquals(-1, getButtonIndexByName("bla bla", nomesButtonMenu));
        System.out.println("teste index invalido " + getButtonIndexByName("bla bla", nomesButtonMenu));
    }
}
	
	

