package Collections;

public class ArrayListPracProduct {
int productId;
String productName;

ArrayListPracProduct(int productId,String productName){
	this.productId=productId;
	this.productName=productName;
}

public String toString() {
	return productId + " " + productName ;
}

@Override
public boolean equals(Object obj) {
    if (this == obj)
        return true;
    if (obj == null || getClass() != obj.getClass())
    	//If the other object is NOT of the same class, they cannot be equal
        return false;

    ArrayListPracProduct p = (ArrayListPracProduct) obj;
    return productId == p.productId &&
           productName.equals(p.productName);
}

}
