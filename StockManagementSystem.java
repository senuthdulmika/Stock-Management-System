import java.util.*;

public class StockManagementSystem{
static Scanner input=new Scanner(System.in);
static String [] user={"admin","1234"};
static String [][] supplier=new String[0][2];
static String[] category =new String [0];
static String[][] item = new String[0][6];

public static void loginPage(){
	
	clearConsole();
	System.out.println("\t\t+---------------------------------------------+");
	System.out.println("\t\t|                 LOGING PAGE                 |");
	System.out.println("\t\t+---------------------------------------------+");
	
	boolean x=false;
	boolean y=false;
	
	do{
		System.out.print("\nEnter User Name : ");
		String uName = input.next();
		
		if(user[0].equals(uName)){
			
			do{
				System.out.print("Enter User Password : ");
				String uPass = input.next();
				
				if(user[1].equals(uPass)){
						homePage();
				}else{
						System.out.println("password is incorrect. please try again!");
						y = true;	
				}
			}while(y);
			
			}else{
					System.out.println("user name is invalid. please try again!.");
					x = true;
			}
		
	}while(x);
}

public static void homePage(){
	clearConsole();
	System.out.println("\t\t+--------------------------------------------+");
	System.out.println("\t\t|   WELCOME TO IJSE STOCK MANAGEMENT SYSTEM  |");
	System.out.println("\t\t+--------------------------------------------+");
	
	System.out.println("\n[1] Change the Credentials\t\t[2] Supplier Manage ");
	System.out.println("[3] Stock Manage\t\t\t[4] Log out ");
	System.out.println("[5] Exit the system ");
	
	boolean x = false;
	
	do{
	System.out.print("\nEnter an option to continue > ");
	String option = input.next();
	
	switch(option){
		case "1" :
			  changeTheCredentials();
			  break;	  
		case "2":
			  supplierManager();
			  break;
		case "3":
			  stockManage();
			  break;
		case "4":
			  logOut();
			  break;
		case "5":
			  System.exit(0);
			  break;
		default:
			  x= true;
			  System.out.println("Invalid Option ");
		}
	 
	 }while(x);
	
  }
  
public static void changeTheCredentials(){
	clearConsole();
	System.out.println("\t\t+--------------------------------------------+");
	System.out.println("\t\t|             CREDENTIAL MANAGE              |");
	System.out.println("\t\t+--------------------------------------------+");
	
	boolean x = false;
	boolean y = false;
					
				do{
					System.out.print("\nplease enter the user name to verify it's you : ");
					String  name=input.next();
							if(user[0].equals(name)){
								
								do{
								System.out.print("Enter your current password: ");
								String pw = input.next();
								
									if(user[1].equals(pw)){
									System.out.print("\n;Enter your new password: ");	
									String newpw = input.next();
									
									System.out.print("Password changed successfuly!");
									boolean z = false;
									
									do{
									System.out.print("Do you want to go home page (Y/N) ? ");
									String YN = input.next();
																		
										if (YN.equals("Y") || YN.equals("y")) {
											homePage();
										} else if (YN.equals("N")|| YN.equals("n")) {
											z = true;
										} else {
											System.out.println("Invalid option.Please enter Y or N as your answer..");
										z = true;
										
										}
									} while (!z);

									}else{
										System.out.println("incorrect password. try again!");
										x=true;
									}
								}while(!x);								

							}else{
								System.out.println("invalid user name. try again!");
								y=true;
							}
				}while(y);
	}

public static void supplierManager(){
	  
    clearConsole();
	System.out.println("\t\t+--------------------------------------------+");
	System.out.println("\t\t|                SUPPLIER MANAGE             |");
	System.out.println("\t\t+--------------------------------------------+");
	    
	System.out.println("\n[1] Add Supplier\t\t[2] Update Supplier  ");
	System.out.println("[3] Delete Supplier\t\t[4] View Supplier ");
	System.out.println("[5] Search Supplier \t\t[6] Home Page");
	
	boolean x = false;
	
	do{
	System.out.print("\nEnter an option to continue > ");
	String option = input.next();
	
	switch(option){
		case "1" :
			  addSupplier();
			  break;	  
		case "2":
			  updateSupplier();
			  break;
		case "3":
			  deleteSupplier();
			  break;
		case "4":
			  viewSupplier();
			  break;
		case "5":
			  searchSupplier();
			  break;
		case "6":
			  homePage();
		default:
			  x = true;
			 System.out.println("Invalid option.Please enter Y or N as your answer..");
		}
	 
	 }while(x);
	
  }
	  
public static void addSupplier(){
	  
    clearConsole();
	System.out.println("\t\t+--------------------------------------------+");
	System.out.println("\t\t|                 ADD SUPPLIER               |");
	System.out.println("\t\t+--------------------------------------------+");
	
	while(true){
	 boolean z = false;	 
	 System.out.print("\nSupplier ID : ");
	 String id = input.next();
	
		for (int i = 0; i < supplier.length; i++){
			if(id.equals(supplier[i][0])){
				z=true;
				break;
				}
		}
				if(z==false){
					System.out.print("Enter supplier name: ");
					String name = input.next();
					
					supplier = grow(supplier,2);
					supplier[supplier.length -1][0] = id;
				    supplier[supplier.length -1][1] = name;
				    
					System.out.print("\nadded successfuly! Do you want to add another supplier(Y/N)?  ");
					String YN = input.next();
			
					if (YN.equals("Y") || YN.equals("y")) {
					 addSupplier();
					} else if (YN.equals("N")|| YN.equals("n")) {							 
					 supplierManager();
					} else {
						System.out.println("Invalid option.Please enter Y or N as your answer..");		
					}
					
					} else{
						System.out.print("already exists. try another supplier id!\n");					
				    }
		   }	
	}  
	  
public static String[][] grow(String[][] ar,int x){
			
			String [][] temp = new String [ar.length + 1][x];
			for (int i = 0; i < ar.length; i++) {
				temp[i]=ar[i];
			}
		return temp;
}

public static void updateSupplier(){
	    
    clearConsole();
	System.out.println("\t\t+-----------------------------------------------+");
	System.out.println("\t\t|                 UPDATE SUPPLIER               |");
	System.out.println("\t\t+-----------------------------------------------+");
		
	while(true){
	System.out.print("\nEnter Supplier Id: ");
	String supId = input.next();
		
		for (int i = 0; i < supplier.length; i++){
			if (supplier[i][0].equals(supId)){
		
				System.out.print("Enter supplier Name: "+supplier[i][1]);
				System.out.print("\nEnter the new supplier name: ");
				String supName = input.next();
				
				supplier[i][1] = supName;
				System.out.print("\nUpdate successfully. do you want to update another supplier?(Y/N)  ");
			    String option=input.next();
				
			    if (option.equals("Y") || option.equals("y")) {
						updateSupplier();
				} else if (option.equals("N")|| option.equals("n")) {
						supplierManager();	
				}else {
					System.out.println("Invalid option.Please enter Y or N as your answer..");
				}	
			}	
		}
		System.out.println("can't find supplier id. try again! ");	
  }
}

public static void deleteSupplier(){
	
	clearConsole();
	System.out.println("\t\t+-----------------------------------------------+");
	System.out.println("\t\t|                 DELETE SUPPLIER               |");
	System.out.println("\t\t+-----------------------------------------------+");
	
while(true){
			System.out.print("Supplier ID : \n");
			String supId = input.next();
			
			for (int i = 0; i < supplier.length; i++){
				if(supId.equals(supplier[i][0])){
					supplier=deletingSupplier(i);
					System.out.print("Delete successfully! Do you want to delete another supplier (Y/N)?");
					String option = input.next();
				
					if(option.equals("Y") || option.equals("y")){
						deleteSupplier();
					}else if(option.equals("N") || option.equals("n")){
						supplierManager();
					}
				}
			}
			System.out.print("\nCan't find supplier id.\n");
		}
	}
  
public static String[][] deletingSupplier(int i){
		String[][]temp = new String[supplier.length-1][2];
			for (int j = 0; j <temp.length ; j++){
				for (int k = 0; k < temp[j].length; k++){
					if(k<j){
						temp[j][k]=supplier[j][k];
					}else{
						temp[j][k]=supplier[j+1][k];
					}
				}
			}
		return temp;
	}  
  
public static void viewSupplier(){
	
    clearConsole();
	System.out.println("\t\t+-----------------------------------------------+");
	System.out.println("\t\t|                 VIEW SUPPLIER                 |");
	System.out.println("\t\t+-----------------------------------------------+");
	
	System.out.println();
	System.out.println(" +----------------------------+");
	System.out.println(" |Supplier ID | Supplier Name |");
	System.out.println(" +----------------------------+");
	
		for (int i = 0; i < supplier.length; i++){
                System.out.printf(" | %-11s| %-14s|%n", supplier[i][0], supplier[i][1]);
        }
		
		System.out.println(" +----------------------------+");
        
        boolean x = false;
	    do{
        System.out.print("\nDo you want to go supplier manage page? (Y/N) ");
        String option = input.next();
        
        switch (option){
			case "Y":
					supplierManager();
			case "y":
					supplierManager();
			case "N":
					homePage();
			case "n":
					homePage();
			default:
			        System.out.println("Invalid option.Please enter Y or N as your answer..");
					x = true;
		}
	}while(x);	

	}
  
public static void searchSupplier(){
	
	clearConsole();
	System.out.println("\t\t+-----------------------------------------------+");
	System.out.println("\t\t|                 SEARCH SUPPLIER               |");
	System.out.println("\t\t+-----------------------------------------------+");
	
	while(true){
		System.out.print("\nSupplier ID : ");
		String id = input.next();
		
		for (int i = 0; i < supplier.length; i++){
			if (supplier[i][0].equals(id)){
				
				System.out.print("supplier name: "+supplier[i][1]);
				
				System.out.println("\nadded successfully! Do you want to delete another supplier (Y/N)? ");
				String option = input.next();
				
			if (option.equals("Y") || option.equals("y")) {
				searchSupplier();
		    } else if (option.equals("N")|| option.equals("n")) {							 
			   supplierManager();
		    } else {
				System.out.println("Invalid option.Please enter Y or N as your answer..");								
			}
				
			}	
		}
			 System.out.println("\ncan't find supplier id. try again! ");		
	}
}

public static void stockManage(){
	
	clearConsole();
	System.out.println("\t\t+-----------------------------------------------+");
	System.out.println("\t\t|                 STOCK MANAGEMENT              |");
	System.out.println("\t\t+-----------------------------------------------+");
	    
	System.out.println("\n[1] Manage Item Categories\t\t[2] Add Item  ");
	System.out.println("[3] Get Items Supplier Wise\t\t[4] View Item ");
	System.out.println("[5] Rank Items Per Unit Price \t\t[6] Home Page");
	
	boolean x = false;
	
	do{
	System.out.print("\nEnter an option to continue > ");
	String option = input.next();
	
	switch(option){
		case "1" :
			  manageItemCategories();
			  break;	  
		case "2":
			  addItem();
			  break;
		case "3":
			  getItemsSupplierWise();
			  break;
		case "4":
			  viewItem();
			  break;
		case "5":
			  rankItemsPerUnitPrice();
			  break;
		case "6":
			  homePage();
		default:
			  x= true;
			  System.out.println("Invalid option.Please enter Y or N as your answer..");
		}
	 
	 }while(x);
	
	}
	
	public static void manageItemCategories(){
		
	clearConsole();
	System.out.println("\t\t+-----------------------------------------------+");
	System.out.println("\t\t|               MANAGE ITEM CATEGORY            |");
	System.out.println("\t\t+-----------------------------------------------+");
	    
	System.out.println("\n[1] Add New Item Category\t\t[2] Delete Item Category ");
	System.out.println("[3] Update Item Category\t\t[4] Stock Management ");
		
	boolean x = false;
	
	do{
	System.out.print("\nEnter an option to continue > ");
	String option = input.next();
	
	switch(option){
		case "1" :
			 addNewItemCategory();
			  break;	  
		case "2":
			  deleteItemCategory();
			  break;
		case "3":
			  updateItemCategory();
			  break;
		case "4":
			  stockManage();
			
			  break;
	
		default:
			  x= true;
			  System.out.println("Invalid option.Please enter Y or N as your answer..");
		}
	 
	 }while(x);
	
}
	
	public static void addNewItemCategory(){
		
		clearConsole();
		System.out.println("\t\t+-----------------------------------------------+");
		System.out.println("\t\t|                 ADD ITEM CATEGORY             |");
		System.out.println("\t\t+-----------------------------------------------+");
	
	
	    boolean x = false;
		while(true){
		System.out.print("\nenter the new item category : ");
		String items=input.next();
		
		for(int i=0;i<category.length;i++){
		 if(items.equals(category[i])){
			 x = true;
			 break;
			 }
		}	
 
 		if(x==false);
		grow1D();
			category[category.length - 1] = items;
            System.out.println("added successfully!");

            System.out.print("Do you want to add another item category (Y/N): ");
				String option = input.next();
                if (option.equalsIgnoreCase("y")) {
                    addNewItemCategory();
                } else if (option.equalsIgnoreCase("n")){
                    manageItemCategories();
                } else {
                    System.out.println("invalid option try again!");
                }
		} 
	}
			   
	public static void grow1D(){
		String[] temp = new String[category.length+1];
				for (int i= 0; i < category.length; i++) {
					temp[i]=category[i];
				}
        category=temp;
	}
		
	public static void deleteItemCategory(){
		
	clearConsole();
	System.out.println("\t\t+-----------------------------------------------+");
	System.out.println("\t\t|             DELETE ITEM CATEGORY              |");
	System.out.println("\t\t+-----------------------------------------------+");
	
		while(true){
			
			System.out.print("enter the item :");
			String item=input.next();
			
			for(int i=0;i<category.length;i++){
				if(item.equals(category[i])){
					category[i]=null;
					
					for(int j=0,k=0;k<category.length-1;k++){
						if(category[k]==null){k++;}
						category[j]=category[k];
						j++;
					}
						String [] newArray = Arrays.copyOfRange(category, 0, category.length-1);
						category=newArray;	
						System.out.print("delete successfully do you want to try again (Y/N) :");
							String option = input.next();
								if (option == "N" || option == "n") {			   
								stockManage();
								}else if(option == "Y" || option == "y"){
								deleteItemCategory();
								}else{	
									 System.out.println("Invalid option.Please enter Y or N as your answer..");
				}
			}
		}
		System.out.println("invalid item try again ");
			
	}
}

	public static void updateItemCategory(){
		
	clearConsole();
	System.out.println("\t\t+-----------------------------------------------+");
	System.out.println("\t\t|             UPDATE ITEM CATEGORY              |");
	System.out.println("\t\t+-----------------------------------------------+");
	
		while(true){
		
		System.out.print("enter the item category  :");
		String id=input.next();
			
			for(int i=0;i<category.length;i++){
				if(id.equals(category[i])){
					System.out.print("\nenter the item new  name   :");
					String name=input.next();
					category[i]=name;
					System.out.print("\nupdate successfully. do you want to try again  (y/n) :");
					String option = input.next();
						      if (option == "N" || option == "n") {	   
							  stockManage();
							 }else if(option == "Y" || option == "y"){
								 updateItemCategory() ;
							 }else{
								  System.out.println("Invalid option.Please enter Y or N as your answer..");
				}	
			}
		}
					System.out.print("\ncan't find item try again !");
	}
	
}	
	
	public static void addItem(){
		
	clearConsole();
	System.out.println("\t\t+-----------------------------------------------+");
	System.out.println("\t\t|                    ADD ITEM                   |");
	System.out.println("\t\t+-----------------------------------------------+");
	
	if(item.length<1){
	   System.out.println("OOPS! It seems that don't have any item suppliers in the system.");
            System.out.print("Do you want to add another supplier (y/n) : ");
            String option = input.next();
            
			while(!(option.equals("Y") || option.equals("y") || option.equals("N") || option.equals("n"))){
			System.out.println("OOPS! wrong option");
			System.out.print("Do you want to add another supplier (y/n) : ");
          }
				
             if (option == "N" || option == "n") {	
							  clearConsole();
							  stockManage();
							 }else if(option == "Y" || option == "y"){
								 clearConsole();
								 addNewItemCategory() ;
							 }else{
								 clearConsole();
								  System.out.println("Invalid option.Please enter Y or N as your answer..");
							}
			}
			if(supplier.length<1){
				System.out.println("OOPS! It seems that don't have any item suppliers in the system.");
				System.out.print("Do you want to add a new item supplier?(Y/N) : ");
				String option = input.next();
					
				while(!(option.equals("Y") || option.equals("y") || option.equals("N") || option.equals("n"))){
				System.out.println("OOPS! wrong option");
				System.out.print("Do you want to add a new supplier?(Y/N) : ");
				option = input.next();
				}	
							if (option == "N" || option == "n") {	
				              clearConsole();   
							  stockManage();
							 }else if(option == "Y" || option == "y"){
								clearConsole();
								addSupplier() ;
							 }else{
								 clearConsole();
								 System.out.println("Invalid option.Please enter Y or N as your answer..");
            
							}
						}

            item=grow(item,6);
            System.out.print("item code : ");
            String itemcode = input.next();

            for (int i = 0; i<item.length; i++) {	
            if (item[i][1] != null && item[i][1].equals(itemcode)){
                   System.out.println("already exists.");
                   System.out.println("try another item id! ");
                   itemcode=input.next();
                   i=-1;
                }
            }
            for (int i = 0; i < item.length; i++){
				 if (item[i][1] == null) {
                item[i][1] = itemcode;		
                break;
            }
			}
			
		System.out.println("\nSuppliers list:");
		System.out.printf("+--------------+--------------+----------------+%n");
        System.out.printf("|%6s   %6s %12s |%14s  |%n","#","|","SUPPLIER ID","SUPPLIER NAME");
        System.out.printf("+--------------+--------------+----------------+%n");
        for(int i =0; i<supplier.length; i++){
			System.out.printf("|%6s   %6s %12s |%14s  |%n",(i+1),"|",supplier[i][0],supplier[i][1]);
		}
		System.out.printf("+--------------+--------------+----------------+%n");
		
		int inputSupNum = foundSuppliernum();
		
		
		for (int i = 0; i < item.length; i++) {
           if (item[i][1] == itemcode) {
                item[i][0] = supplier[inputSupNum-1][0];		
                break;
            }
        }
        System.out.println("\nItem Categories:");
        System.out.printf("+--------------+----------------+%n");
        System.out.printf("|%8s  %5S  %12s |%n","#","|","CATEGORY NAME");
        System.out.printf("+--------------+----------------+%n");
        for(int i =0; i<category.length;i++){
			System.out.printf("|%8s  %5S    %-8s  %3S%n",(i+1),"|",category[i],"|");
		}
		System.out.printf("+--------------+----------------+%n");
		
		boolean x = false;
		int inputCatNum = 0;
		
		do{
			System.out.print("\nEnter the category number > ");
			inputCatNum = input.nextInt();
			
			if(inputCatNum<=category.length){
				x = true;
			}
			 if (x==false) {
                System.out.println("OOPS! wrong number. Try again!\n");
            }
		}
		while(x==false);
		for (int i = 0; i < item.length; i++) {
           if (item[i][1] == itemcode) {
                item[i][5] = category[inputCatNum-1];	
                break;
            }
        }
        
        for(int i =0; i<item.length;i++){
			if (item[i][1] == itemcode) {
				System.out.print("\nDescription : ");
				item[i][2] = input.next();
				
				System.out.print("Unit Price : ");
				item[i][3] = input.next();
				
				System.out.print("Qty on hand : ");
				item[i][4] = input.next();
			}
		}
			
		System.out.print("Added successfully! Do you want to add another Item(Y/N)? ");
		String option = input.next();
		
		while(!("Y".equalsIgnoreCase(option) || option.equalsIgnoreCase("n"))){
			System.out.println("OOPS! wrong Input. Try again!\n");
			System.out.print("Added successfully! Do you want to add another Item(Y/N)? ");
			option = input.next();
		}
		if("Y".equalsIgnoreCase(option)){
			addItem();
			
		} else {
			stockManage();
			
		}
	}
	public static String[][] growItem(String[][] ar,int length){
		
		String[][] newArray = new String[ar.length+1][length];
		
		for(int i=0;i<ar.length;i++){
			for(int j=0;j<ar[i].length;j++){
				newArray[i][j] = ar[i][j];
				}
			} 
			
			return newArray;	
	} 
	
	public static int foundSuppliernum(){
		
		System.out.print("\nEnter the supplier number > ");
        String inputSupStringNum = input.next();

        boolean x = false;
      
        {
			int i = 0;
        do{
			String ii = String.valueOf(i);
            if (inputSupStringNum.equals(ii)) {
                x = true;
                break;
            }
            i++;
		} 
		while(i<=supplier.length);	}
		
		int num1 = 0;
        if (!x) {
            System.out.println("OOPS! wrong number. Try again!\n");
            foundSuppliernum();
        } else {
            num1 = Integer.parseInt(inputSupStringNum);
            
        }
        return num1;
}

	public static void getItemsSupplierWise(){
		
		clearConsole();
		System.out.println("\t\t+-----------------------------------------------+");
		System.out.println("\t\t|                 SEARCH SUPPLIER               |");
		System.out.println("\t\t+-----------------------------------------------+");
		
		l4:	while(true){

			System.out.print("Enter Supplier Id:");
			String id = input.next();
			
			for (int i = 0; i <supplier.length; i++){
				
			   if(id.equals(supplier[i][0])){ 
				   System.out.println(" Supplier Name:" + supplier[i][1]);
			   }		
			}
				System.out.println("+-------------------------+-------------------------+-----------------------+-----------------------+---------------------+");
				System.out.printf(" |%15s        |%15s        |%15s        |%15s        |%15s        |\n","  ITEM CODE","DESCRIPTION","UNIT PRICE","TY ON HAND","CATEGORY");
				System.out.println("+-------------------------+-------------------------+-----------------------+-----------------------+---------------------+");
				for (int i=0;i< item.length;i++){
					
				System.out.printf(" |%15s        |%15s        |%15s        |%15s        |%15s        |\n",item[i][0],item[i][3],item[i][4],item[i][5],item[i][2]);
				System.out.println("+-------------------------+-------------------------+-----------------------+-----------------------+---------------------+");
			}

			System.out.print("Search succssfully! Do you want to another supplier serach? (Y/N)");
            String option= input.next(); 
            
				if (option == "N" || option == "n") {	
				clearConsole();   
				break;
				}else if(option == "Y" || option == "y"){
				 clearConsole();
				 getItemsSupplierWise() ;
				 }else{
				 clearConsole();
				 System.out.println("Invalid option.Please enter Y or N as your answer..");
            
		 }
	
	  }
}
		
	public static void viewItem(){
		
		clearConsole();
		System.out.println("\t\t+-----------------------------------------------+");
		System.out.println("\t\t|                    VIEW ITEM                  |");
		System.out.println("\t\t+-----------------------------------------------+");
		
		System.out.println("\n");
			
			for(int i=0;i<category.length;i++){
				System.out.println(category[i]+" : ");
				System.out.printf("+-----------------------------------------------------------------------------------------------------------------------------------------------------+%n");
				System.out.printf("%-10s%-20s%-10s%-20s%-10s%-20s%-10s%-20s%-10s%-20s%-10s%n","|","SID","|","ICODE","|","DISC","|","PRICE","|","QTY","|");
				System.out.printf("+-----------------------------------------------------------------------------------------------------------------------------------------------------+%n");
				
				for(int j=0;j<item.length;j++){
					if(category[i].equals(item[j][2])){
					System.out.printf("%-10s%-20s%-10s%-20s%-10s%-20s%-10s%-20s%-10s%-20s%-10s%n","|",item[j][1],"|",item[j][0],"|",item[j][3],"|",item[j][4],"|",item[j][5],"|");
					System.out.printf("+-----------------------------------------------------------------------------------------------------------------------------------------------------+%n");
					}
				System.out.println();
				}
			}
			
			System.out.print("Do you want to go stock manage page(Y/N) :");
			String YN = input.next(); 
			if (YN.equals("Y") || YN.equals("y")) {
				stockManage() ;
			}else if(YN.equals("N") || YN.equals("n")) {
				homePage();
			}else{
				System.out.println("Invalid option.Please enter Y or N as your answer..");	
		}
	}
		
	public static void rankItemsPerUnitPrice(){
		
		System.out.printf("+------------------+------------------+------------------+------------------+------------------+------------------+%n");
		System.out.printf("| %-16s | %-16s | %-16s | %-16s | %-16s | %-16s |%n", "SID", "CODE", "DESC","PIRCE","QTY","CAT");
		System.out.printf("+------------------+------------------+------------------+------------------+------------------+------------------+%n");
		
		String[][] tem = item;
		
		for (int i = 0; i < tem.length - 1; i++) {
			for(int j = 0; j < tem.length - 1; j++){
				if (Double.parseDouble(tem[j][5]) > Double.parseDouble(tem[j + 1][5])) {
					String[] temp = tem[j];
					tem[j] = tem[j + 1];
					tem[j + 1] = temp;
				}		
			}
		}
		for (int j = 0; j < tem.length; j++) {
			System.out.printf("| %-16s | %-16s | %-16s | %-16s | %-16s | %-16s |%n", tem[j][1], tem[j][0], tem[j][4],Double.parseDouble(tem[j][5]),tem[j][6],tem[j][3]);
			
		}
		
		System.out.printf("+------------------+------------------+------------------+------------------+------------------+------------------+%n");
		
		System.out.print("Do you want to Go Stock Manage(y/n):  ");
		String option = input.next();

		switch (option) {
			case "y":
				clearConsole();
				stockManage();
				break;
			case "n":
				clearConsole();
				homePage();
				break;
			case "Y":
				clearConsole();
				stockManage();
				break;
			case "N":
				clearConsole();
				homePage();
				break;	
		}
	}
	
public static void logOut(){
	
	  System.out.print("Do you want to logout (Y/N): ");
		String Option = input.next();
			
			if  (Option.equals("Y") ||Option.equals("y")) {
				loginPage();
			}else if  (Option.equals("N") || Option.equals("n")) {
				homePage();
			}else{
				System.out.println("Invalid option.Please enter Y or N as your answer..");
				logOut();
			}
}

public static void main(String args[]){
	loginPage();
}
  
private final static void clearConsole() {/////////////////clear consol///////////////////////////////////
	final String os = System.getProperty("os.name");
	try {
	if (os.equals("Linux")) {
	System.out.print("\033\143");
	} else if (os.equals("Windows")) {
	new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
	} else {
	System.out.print("\033[H\033[2J");
	System.out.flush();
	}
	} catch (final Exception e) {
	//handle the exception
	System.err.println(e.getMessage());
	}
}
}