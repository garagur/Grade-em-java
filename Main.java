import java.awt.MouseInfo;//funcoes apenas para a leitura da posicao do mouse
import java.awt.Point;

public class Main {

	public static void main(String[] args) {
		// VALOR INICIAL DA POSICAO DO X e Y que vai ser fracionado

		double Memoria;
		int tam_grad = 32; // onde o tamanho da grade sera definido para arredondar

		while (true) {
			float X = getMouseX(), Y = getMouseY();
			double X_gradiado = (Math.floor(X / tam_grad) * tam_grad);// AQUI ONDE A MAGICA ACONTECE!
			double Y_gradiado = (Math.floor(Y / tam_grad) * tam_grad);// pegamos o valor divimos pelo tamanho
																		// aredondamos e multiplicamos denovo pelo valor
			System.out.println("Posição original: X = " + X + ", Y = " + Y);

			if (Memoria != X_gradiado) {
				System.out.println("Posição gradiada: X = " + X_gradiado + ", Y = " + Y_gradiado);
				Memoria = X_gradiado;
			}
			try {
				Thread.sleep(50); // atualiza a cada 50mS, isso impede o programa ultilizar toda a CPU
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

	// funcoes para pegar a posicao do mouse apenas para comparalos;
	public static int getMouseX() {
		return MouseInfo.getPointerInfo().getLocation().x;
	}

	public static int getMouseY() {
		return MouseInfo.getPointerInfo().getLocation().y;
	}

}
