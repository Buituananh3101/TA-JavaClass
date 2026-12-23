package v07_TryCatchFinally;

public class TryCatchFinally {
    public static void main(String[] args) {
        int[] a = {0,2};

        try {
            System.out.println(10/0);
            System.out.println(a[3]);
        } catch (ArithmeticException e) { 
            System.out.println("Loi chia cho 0");
        } catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Loi ra ngoai mang");
        } catch (Exception e){
            System.out.println("Loi khong xac dinh");
        } finally {
            System.out.println("Don dep tai nguyen bo nho, co return van chay");
        }
    }
}
