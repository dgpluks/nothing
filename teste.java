import java.util.Scanner;
import java.util.Random;
import java.math.BigDecimal;
public class teste{
	public static int[] vet(int tam, int tip){
		Random rand = new Random();
		int[] seq = new int[tam];
		if(tam < 1){
			tam = rand.nextInt()+1;
		}
		if(tip == 0){
			for(int i = 0; i< tam; i++){
				seq[i] = rand.nextInt(40);
			}
		}else if(tip == 1){
			for(int i = 0; i< tam; i++){
				seq[i] = i;
			}
		}else if(tip == 2){
			int rando = rand.nextInt(tam);
			for(int i = 0; i< tam; i++){
				if(i == rando){
					seq[i] = rand.nextInt();
					rando = rand.nextInt(tam-i)+i;
				}else{
					seq[i] = i;
				}

			}
		}else{
			for(int i = 0; i< tam; i++){
				seq[i] = tam-i;
			}
		}
		return seq;
	}
	public static void QuickSortRandonPivot(int[] seq, int in, int fi){
		Random rand = new Random(12);
		int pivo = seq[rand.nextInt(fi - in) + in];
		int i = in; int j = fi;
		while(i <= j){
			while(seq[i] < pivo){
				i++;
			}
			while(seq[j] > pivo){
				j--;
			}
			if(i<=j){
				int aux = seq[i];
				seq[i] = seq[j];
				seq[j] = aux;
				i++; j--;
			}
		}
		if(in < j){
			QuickSortRandonPivot(seq, in, j);
		}
		if(fi > i){
			QuickSortRandonPivot(seq, i, fi);
		}
	}
	public static void QuickSortLastPivot(int[] seq, int in, int fi){
		int pivo = seq[fi];
		int i = in; int j = fi;
		while(i <= j){
			while(seq[i] < pivo){
				i++;
			}
			while(seq[j] > pivo){
				j--;
			}
			if(i<=j){
				int aux = seq[i];
				seq[i] = seq[j];
				seq[j] = aux;
				i++;j--;
			}
		}
		if(in < j){
			QuickSortLastPivot(seq, in, j);
		}
		if(fi > i){
			QuickSortLastPivot(seq, i, fi);
		}
	}
	public static void QuickSortFirstPivot(int[] seq, int in, int fi){
		int pivo = seq[in];
		int i = in; int j = fi;
		while(i <= j){
			while(seq[i] < pivo){
				i++;
			}
			while(seq[j] > pivo){
				j--;
			}
			if(i<=j){
				int aux = seq[i];
				seq[i] = seq[j];
				seq[j] = aux;
				i++;j--;
			}
		}
		if(in < j){
			QuickSortFirstPivot(seq, in, j);
		}
		if(fi > i){
			QuickSortFirstPivot(seq, i, fi);
		}
	}
	public static int med(int[] seq,int in ,int fi){
		int x = seq[(fi+in)/2];
		if(seq[in] > x && seq[in] < seq[fi] || seq[in] < x && seq[in] > seq[fi] ){
			x = seq[in];
		}else if(seq[fi] > x && seq[fi] < seq[in] || seq[fi] < x && seq[fi] > seq[in]){
			x = seq[fi];
		}
		return x;
	}
	public static void QuickSortMedianOfPivot(int[] seq, int in, int fi){
		int pivo = med(seq,in,fi);
			int i = in; int j = fi;
		while(i <= j){
			while(seq[i] < pivo){
				i++;
			}
			while(seq[j] > pivo){
				j--;
			}
			if(i<=j){
				int aux = seq[i];
				seq[i] = seq[j];
				seq[j] = aux;
				i++;j--;
			}
			if(in < j){
				QuickSortMedianOfPivot(seq, in, j);
			}
			if(fi > i){
				QuickSortMedianOfPivot(seq, i, fi);
			}
		}
	}
	public static void main(String[] args){
		Random rand = new Random(12);
		Scanner sc = new Scanner(System.in);
		int tam = sc.nextInt();
		int tip = sc.nextInt();
		int tp = sc.nextInt()%5;
		int[] seq = vet(tam, tip%4);
		while(tip!=4){
			for(int i = 0; i < tam; i++){
				System.out.print(seq[i]+ " ");
			}
			System.out.print("\n");
			long inicio = System.nanoTime();
			if(tip==0){
				for(int i = 0; i < 1000000; i++){
					QuickSortRandonPivot(seq,0, tam-1);
					seq = vet(tam, tp%4);
				}
			}else if(tip==1){
				for(int i = 0; i < 1000000; i++){
					QuickSortLastPivot(seq,0, tam-1);
					seq = vet(tam, tp%4);
				}
			}else if(tip==2){
				for(int i = 0; i < 1000000; i++){
					QuickSortFirstPivot(seq,0, tam-1);
					seq = vet(tam, tp%4);
				}
			}else if(tip==3){
				for(int i = 0; i < 1000000; i++){
					QuickSortMedianOfPivot(seq,0, tam-1);
					seq = vet(tam, tp%4);
				}
			}
			long fim = System.nanoTime();
			long duracao = fim - inicio;
			BigDecimal duracaoEmSegundos = new BigDecimal(duracao).divide(new BigDecimal(1e9));
			System.out.println("Tempo de execução: " + duracaoEmSegundos + " micro segundos\n");
			System.out.print("\n");
			tam = sc.nextInt();
			tip = sc.nextInt();
			seq = vet(tam, tip%4);
			tp = sc.nextInt()%5;
		}
	}
}
