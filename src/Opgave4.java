public class Opgave4 {
	void main(){
		int[] numbers = {45, 67, 23, 89, 34, 56, 78};
		printAllStats(numbers);
	}

	double calculateAverage(int[] numbers){
		int sum = 0;
		for(int number : numbers){
			sum += number;
		}
		return (double) sum / numbers.length;
	}

	int findMax(int[] numbers){
		int max = numbers[0];
		for(int number : numbers){
			if(number > max){
				max = number;
			}
		}
		return max;
	}

	int findMin(int[] numbers){
		int min = numbers[0];
		for(int number : numbers){
			if(number < min){
				min = number;
			}
		}
		return min;
	}

	int countAboveAverage(int[] numbers){
		int counter = 0;
		for(int number : numbers){
			if(number > calculateAverage(numbers)){
				counter++;
			}
		}
		return counter;
	}

	void printAllStats(int[] numbers){
		System.out.println("=== STATISTIKKER ===");
		System.out.print("Array: ");
		for(int number : numbers){
			System.out.print(number);
			if(number != numbers[numbers.length-1])
				System.out.print(", ");
		}
		System.out.println();
		System.out.println("Gennemsnit: " + calculateAverage(numbers));
		System.out.println("Højeste tal: " + findMax(numbers));
		System.out.println("Laveste tal: " + findMin(numbers));
		System.out.println("Antal højere end gennemsnittet: " + countAboveAverage(numbers));
		System.out.println("====================");

	}
}
