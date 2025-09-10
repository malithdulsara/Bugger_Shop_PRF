import java.util.*;
class Example{
	public static String [] orderIdArray = {"B0001","B0002","B0003"};
	public static String [] customerIdArray = {"0779209018","0771866452","0774821791"};
	public static String [] customerNameArray = {"malith","charitha","dammi"};
	public static int [] orderQtyArray = {5,2,4 };
	public static int [] orderStatusArray = {0,2,1};
	public static double [] orderValueArray = {2500,1000,2000};
	
	public static final int preparing = 0;
	public static final int delivered = 1;
	public static final int cancel = 2;
	
	public static final int burgerPrice = 500;
	
	public static void searchCustomer(){
		Scanner input = new Scanner(System.in);
	L1:do
		{
			clearConsole();
			System.out.println("----------------------------------------");
			System.out.println("|        Search Customer Details       |");
			System.out.println("----------------------------------------");
			System.out.println("");
			
		
				System.out.print("Enter customer id - ");
				String custId = input.next();
				
				
				
					if (isValidCustomerId(custId) && isCustomerExist(custId))
					{
						for (int i = 0; i < customerIdArray.length; i++)
						{
							if (custId.equals(customerIdArray[i]))
							{
								System.out.print("");
								System.out.println("Customer Id :"+customerIdArray[i]);
								System.out.println("Name :"+customerNameArray[i]);
								System.out.println("");
								
								System.out.println("Customer Order Details");
								System.out.println("=======================");
								System.out.println("");
								
								System.out.println("----------------------------------");
								System.out.printf("%-10s %-10s %-10s\n", "Order Id", "Quantity", "Total Value");
								System.out.println("----------------------------------");
								
								for (int j = 0; j < orderIdArray.length; j++)
								{
									if(custId.equals(customerIdArray[j])){
																				
										System.out.printf("%-10s %-10d %-10.2f\n",orderIdArray[j], orderQtyArray[j],(orderValueArray[j]  ));
										System.out.println("----------------------------------");
										
										
										}
								}
								
								break;
							}
						}
						
					}else{
						System.out.print("");
						System.out.println("This customer id is not added yet..........");
						}
			L2:do
				{
					System.out.println("");
					System.out.print("Do you want to search another customer details (Y/N): ");
					char op = input.next().charAt(0);
					
					if (op == 'Y' || op == 'y')
					{
						continue L1;
					}else if(op == 'N' || op == 'n'){
						break L1;
						}else{
							System.out.println("Invalid option/Try again....");
							continue L2;
							}
					
				} while (true);
	
		} while (true);

		}
	public static void searchBestCustomer(){
		Scanner input = new Scanner(System.in);
	L1:do
		{
		clearConsole();
		System.out.println("----------------------------------------------");
		System.out.println("|           Search Best Customer             |");
		System.out.println("----------------------------------------------");
		System.out.println("");
		
		
		//duplicate cutId remove
		String [] duplicateCustIdRemoveArray = new String  [0];
		
		for (int i = 0; i < customerIdArray.length; i++)
		{
			if (!search(duplicateCustIdRemoveArray,customerIdArray[i]))
			{
				String [] tempCustIdArray = new String[duplicateCustIdRemoveArray.length+1]; 
				
				for (int j = 0; j < duplicateCustIdRemoveArray.length; j++)
				{
					tempCustIdArray[j] = duplicateCustIdRemoveArray[j];
				}
				tempCustIdArray[tempCustIdArray.length-1] = customerIdArray[i];
				duplicateCustIdRemoveArray = tempCustIdArray;
				
			}
		}
		//duplicate customer name remove
		
		String [] duplicateNameRemoveArray = new String  [0];
		
		for (int i = 0; i < customerNameArray.length; i++)
		{
			if (!search(duplicateNameRemoveArray,customerNameArray[i]))
			{
				String [] tempNameArray = new String[duplicateNameRemoveArray.length+1]; 
				
				for (int j = 0; j < duplicateNameRemoveArray.length; j++)
				{
					tempNameArray[j] = duplicateNameRemoveArray[j];
				}
				tempNameArray[tempNameArray.length-1] = customerNameArray[i];
				duplicateNameRemoveArray = tempNameArray;
				
			}
		}
		
		//total Amount 
		double [] totalAmountArray = new double [duplicateCustIdRemoveArray.length]; 
		
		for (int i = 0; i < duplicateCustIdRemoveArray.length; i++)
		{
			int total = 0;
			for (int j = 0; j < customerIdArray.length; j++)
			{
				if (customerIdArray[j].equalsIgnoreCase(duplicateCustIdRemoveArray[i]))
				{
					total += orderValueArray[j];
				}
				totalAmountArray[i] = total;
			}
			
		}

		
		//sort
		
		for (int i = 0; i < totalAmountArray.length-1; i++)
		{
			for (int j = 0; j < totalAmountArray.length-1-i; j++)
			{
				if (totalAmountArray[j]<totalAmountArray[j+1])
				{
					double temptot = totalAmountArray[j];
					totalAmountArray[j] = totalAmountArray[j+1];
					totalAmountArray[j+1] = temptot;
					
					
					String tempCustId = duplicateCustIdRemoveArray[j];
					duplicateCustIdRemoveArray[j] = duplicateCustIdRemoveArray[j+1];
					duplicateCustIdRemoveArray[j+1] = tempCustId;
					
					String tempName = duplicateNameRemoveArray[j];
					duplicateNameRemoveArray[j] = duplicateNameRemoveArray[j+1];
					duplicateNameRemoveArray[j+1] = tempName;
					
				}
			}
			
		}
		

		System.out.println("-----------------------------------------------");
		System.out.printf("| %-12s | %-15s | %-10s |\n","CustomerId", "Name", "OrderValue");
		System.out.println("-----------------------------------------------");
		
		for (int i = 0; i < duplicateCustIdRemoveArray.length; i++)
		{
			System.out.printf("| %-12s | %-15s | %-10.2f |\n",duplicateCustIdRemoveArray[i], duplicateNameRemoveArray[i],totalAmountArray[i]);
			System.out.println("-----------------------------------------------");
		}
		
	L2:do
		{
			System.out.print("Do you want to go back to main menu ? (Y/N) : ");
			
			char op = input.next().charAt(0);
			
			if (op == 'Y' || op == 'y')
			{
				break L1;
			}else if(op == 'N' || op == 'n'){
				continue L1;
				}else{
					System.out.println("Invalid option/Try again....");
					//continue L2;
					}
		} while (true);
		
		} while (true);
		
		}
	public static void updateOrder(){
		Scanner input = new Scanner(System.in);
		
	L1:do
		{
			clearConsole();
			System.out.println("-----------------------------------------");
			System.out.println("|        Update Order Deatails          |");
			System.out.println("-----------------------------------------");
			System.out.println("");
			
			System.out.print("Enter order id : ");
			String orderId = input.next();
		    System.out.println("");
			if (isValidOrderId(orderId) != -1)
			{
				for (int i = 0; i <orderIdArray.length; i++)
				{
					if (orderId.equals(orderIdArray[i]))
					{
					
						String status = "";
						if(orderStatusArray[i] == preparing) status = "Preparing";
						else if(orderStatusArray[i] == delivered) status = "Delivered";
						else if(orderStatusArray[i] == cancel) status = "Cancelled";
				
						if (orderStatusArray[i] == preparing)
						{
							System.out.println("Order Id : "+orderIdArray[i]);
							System.out.println("Customer Id : "+customerIdArray[i]);
							System.out.println("Name : "+customerNameArray[i]);
							System.out.println("Quantity : "+orderQtyArray[i]);
							System.out.println("Order Value : "+orderValueArray[i]);
							System.out.println("Order Status : "+status);
							System.out.println("");
						
							System.out.println("What do you want to update ?");
							System.out.println("\t(01) Quantity");
							System.out.println("\t(02) Status");
							System.out.println("");
						
						L2:do
							{
							System.out.print("Enter your option - ");
							int op = input.nextInt();
						
							switch(op){
								case 1:{
									quantityUpdate(i);
									
									L3:do{
										System.out.print("Do you want to update another order details (Y/N) : ");
										op = input.next().charAt(0);
										if (op == 'Y' || op == 'y')
										{
											continue L1;
										}else if(op == 'N' || op == 'n'){
											break L1;
										}else{
											System.out.println("Invalid option/Try again...");
											continue L2;
										}
									}while(true);
							
							
									}
									
								
								case 2:{
									statusUpdate(i);
									L3:do{
										System.out.print("Do you want to update another order details (Y/N) : ");
										op = input.next().charAt(0);
										if (op == 'Y' || op == 'y')
										{
											continue L1;
										}else if(op == 'N' || op == 'n'){
											break L1;
										}else{
											System.out.println("Invalid option/Try again...");
											continue L3;
										}
									}while(true);
									
										}
								default:
								System.out.println("Invalid option/Try again...");
								}
							} while (true);
						
						
						}else if(orderStatusArray[i] == delivered){
							System.out.println("This order is already delivered...you cannot update this order....");
							L2:do{
								System.out.println("");
								System.out.print("Do you want to update another order details (Y/N) : ");
								char op = input.next().charAt(0);
								if (op == 'Y' || op == 'y')
								{
									continue L1;
								}else if(op == 'N' || op == 'n'){
									break L1;
								}else{
									System.out.println("Invalid option/Try again...");
									continue L2;
								}
								}while(true);
							
							}else if(orderStatusArray[i] == cancel){
								
								System.out.println("This order is already cancel...you cannot update this order....");
								L2:do{
									System.out.println("");
									System.out.print("Do you want to update another order details (Y/N) : ");
									char op = input.next().charAt(0);
									if (op == 'Y' || op == 'y')
									{
										continue L1;
									}else if(op == 'N' || op == 'n'){
										break L1;
									}else{
										System.out.println("Invalid option/Try again...");
										continue L2;
									}
									}while(true);
							
							}
							
							
							
					}
				}
			
			}else{
					System.out.println("Enter valid order id...");
					L2:do{
									System.out.println("");
									System.out.print("Do you want to enter valid id again (Y/N) : ");
									char op = input.next().charAt(0);
									if (op == 'Y' || op == 'y')
									{
										continue L1;
									}else if(op == 'N' || op == 'n'){
										break L1;
									}else{
										System.out.println("Invalid option/Try again...");
										continue L2;
									}
									}while(true);
					}
			
			
			
		} while (true);
		
		
	
		}
	public static void viewOrders(){
		Scanner input = new Scanner(System.in);
		
		L1:do
		{
			clearConsole();
			System.out.println("--------------------------------------------------");
			System.out.println("|             View Order List                    |");
			System.out.println("--------------------------------------------------");
			System.out.println("");
			System.out.println("\t[01] Delivered Order");
			System.out.println("\t[02] Preparing Order");
			System.out.println("\t[03] Cancel Order");
			System.out.println("");
			
			System.out.print("Enter an option to continue > ");
			int op = input.nextInt();
			
			switch (op)
			{
				case 1:
				{
					clearConsole();
					deliveredOrder();
					
					L2:do{
					System.out.print("Do you want to goto homepage (Y/N) : ");
					op = input.next().charAt(0);
					if (op == 'Y' || op == 'y')
					{
						break L1;
					}else if(op == 'N' || op == 'n'){
						continue L1;
						}else{
							System.out.println("Invalid option/Try again...");
							continue L2;
							}
					}while(true);
					
				}
				
				case 2:
					{
					clearConsole();
					preparingOrder();
					
					L2:do{
					System.out.print("Do you want to goto homepage (Y/N) : ");
					op = input.next().charAt(0);
					if (op == 'Y' || op == 'y')
					{
						break L1;
					}else if(op == 'N' || op == 'n'){
						continue L1;
						}else{
							System.out.println("Invalid option/Try again...");
							continue L2;
							}
					}while(true);
					}
					
				case 3:
					{
					clearConsole();
					cancelOrder();
					L2:do{
					System.out.print("Do you want to goto homepage (Y/N) : ");
					op = input.next().charAt(0);
					if (op == 'Y' || op == 'y')
					{
						break L1;
					}else if(op == 'N' || op == 'n'){
						continue L1;
						}else{
							System.out.println("Invalid option/Try again...");
							continue L2;
							}
					}while(true);
				}
				
				default:
					System.out.println("Invalid option/Try again....");
					
			}
	
			
		} while (true);
		
		}
	public static void searchOrder(){
		Scanner input = new Scanner(System.in);
		
		L1:do
		{
			clearConsole();
			System.out.print("Enter order id : ");
			String orderId = input.next();
			
			int index = isValidOrderId(orderId);
			if (index != -1)
			{
				String status = "";
				if(orderStatusArray[index] == preparing) status = "Preparing";
				else if(orderStatusArray[index] == delivered) status = "Delivered";
				else if(orderStatusArray[index] == cancel) status = "Cancelled";
				
				System.out.println("------------------------------------------------------------------------------------");
				System.out.printf("| %-8s | %-12s | %-15s | %-8s | %-10s | %-12s |\n","OrderId", "CustomerId", "Name", "Qty", "OrderValue", "Status");
				System.out.println("------------------------------------------------------------------------------------");
				System.out.printf("| %-8s | %-12s | %-15s | %-8d | %-10.2f | %-12s |\n",orderIdArray[index], customerIdArray[index], customerNameArray[index],orderQtyArray[index], orderValueArray[index], status);
				System.out.println("------------------------------------------------------------------------------------");

				
				L2:do{
					System.out.print("Do you want to search another order details (Y/N) : ");
					char op = input.next().charAt(0);
					if (op == 'Y' || op == 'y')
					{
						continue L1;
					}else if(op == 'N' || op == 'n'){
						break L1;
						}else{
							System.out.println("Invalid option/Try again...");
							continue L2;
							}
					}while(true);
			}else{
				L2:do{
					System.out.print("Invalid orderId .Do you want to enter again?(Y/N):");
					char op = input.next().charAt(0);
					if (op == 'Y' || op == 'y')
					{
						continue L1;
					}else if(op == 'N' || op == 'n'){
						break L1;
						}else{
							System.out.println("Invalid option/Try again...");
							continue L2;
							}
					}while(true);

				
				}
			
		} while (true);
		
		
		}
	public static void placeOrder(){
		Scanner input = new Scanner (System.in);
		
		
	L1:do{
		clearConsole();
		String orderId = generateOrderId();
		System.out.println("Order Id -  "+orderId);
		System.out.println("-----------------------");
		System.out.println("");
		
		System.out.print("Customer id (phone number) :");
		String custId = input.next();
		
		if (!isValidCustomerId(custId))
		{
			L2:do
				{
					System.out.println("\tInvalid Customer Id..");
					System.out.println();
					System.out.print("Do you go to homepage (Y/N) :");
					char op = input.next().charAt(0);
				
					if(op == 'Y' || op == 'y'){
						break L1;
						}else if(op == 'N' || op == 'n'){
							continue L1;
							}else{
								System.out.println("Invalid option/Try again....");
								continue L2;
								}
				} while (true);
		}
		
		int index = indexOfCustomerId(custId);
		
		String custName ="";
		if (index != -1)
		{
			custName = customerNameArray[index];
			System.out.println("Customer Name :"+custName);
		}else{
			System.out.print("Customer Name :");
			custName = input.next();
			}
		int orderQty=0;
		L2:do
		{
			System.out.print("Enter Burger Quantity :");
			 orderQty = input.nextInt();
		
			if (0<orderQty)
				{
			       break L2;
				}else{
					System.out.println("\tEnter quantity again ..");
					
					continue L2;
					}
		} while (true);
			
		double orderValue = totalValue(orderQty);	
		
		L2:do
		{
			System.out.println();
			System.out.print("\tAre you confirm order (Y/N) :");
			char op = input.next().charAt(0);
			
			if (op == 'Y'|| op == 'y')
			{
				extendArray();
		
				int lastIndex = orderIdArray.length-1;
				orderIdArray[lastIndex] = orderId;
				customerIdArray[lastIndex] = custId;
				customerNameArray[lastIndex] = custName;
				orderQtyArray[lastIndex] = orderQty;
				orderStatusArray[lastIndex] = preparing;
				orderValueArray[lastIndex] = orderValue;
				
				System.out.println();
				System.out.println("\tYour order is enter to the system successfully.......");
				
			}else if(op == 'N' || op == 'n'){
				//System.out.println("Order declined...");
				break L1;
			}else{
					System.out.println("Invalid option/Try again...");
					continue L2;
					
					}
				L3:do
				{
					System.out.println();
					System.out.print("Do you want to place another order (Y/N) :");
					op = input.next().charAt(0);
					
					if (op == 'Y' || op == 'y')
					{
						continue L1;
					}else if(op == 'N' || op == 'n'){
						break L1;
						}else{
							System.out.println("Invalid option/Try again...");
							continue L3;
							}
					
				} while (true);
					
					
		} while (true);

		
		}while(true);	
		
		
		
		}
	//---------------------home page -------------------------------------------------
	public static void main(String args[]){
		Scanner input =  new Scanner(System.in);
 		do{
			clearConsole();
			System.out.println("==================================================");
			System.out.println("|                 iHunger Burger                 |");
			System.out.println("==================================================");
			System.out.println("");
		
			System.out.println("\t[01] Place order");
			System.out.println("");
			System.out.println("\t[02] Search Best Customer");
			System.out.println("");
			System.out.println("\t[03] Search Order");
			System.out.println("");
			System.out.println("\t[04] View Orders");
			System.out.println("");
			System.out.println("\t[05] Search Customer");
			System.out.println("");
			System.out.println("\t[06] Update Order");
			System.out.println("");
			System.out.println("\t[07] Exit");
			System.out.println("");
			
			System.out.print("Enter an option to continue > ");
			int op = input.nextInt();
		
		
			switch(op){
				case 1 : 
					clearConsole();
					placeOrder();
					break;
				case 2 :
					clearConsole();
					searchBestCustomer();
					break;
				case 3 :
					clearConsole();
					searchOrder();
					break;
				case 4 :
					clearConsole();
					viewOrders();
					break;
				case 5 :
					clearConsole();
					searchCustomer();
					break;
				case 6 :
					clearConsole();
					updateOrder();
					break;
				case 7 :
					exit();
					break;
				default :
					System.out.println("Enter invalid option ....");
			
				}
				
			}while(true);
	
	}
	
	//------------------best customer parts-------------------------------
	public static boolean search(String [] ar,String custId){
		for (int i = 0; i < ar.length; i++)
		{
			if (ar[i].equalsIgnoreCase(custId))
			{
				return true;
			}
		}
		return false;
		}
	//----------------update order parts ---------------------------------
	public static void statusUpdate(int index){
		Scanner input = new Scanner(System.in);
	L1:do
		{
		clearConsole();
		System.out.println("Status Update");
		System.out.println("====================");
		System.out.println("");
		
		System.out.println("Order Id:"+orderIdArray[index]);
		System.out.println("Customer Id:"+customerIdArray[index]);
		System.out.println("Name:"+customerNameArray[index]);
        System.out.println("");
        
         System.out.println("\t(0) preparing");
         System.out.println("\t(1) delivered");
         System.out.println("\t(2) cancel");
         System.out.println("");
        
        
        
      L2: do
		{
		System.out.print("Enter new order status  - ");
        int newOrderStatus =  input.nextInt();
        
        
        if (0<=newOrderStatus & newOrderStatus<4)
		{
			orderStatusArray[index] = newOrderStatus;
			
			System.out.println("");
			System.out.println("\tUpdate order Status Successfull...");
			System.out.println("");
			
			String status = "";
			if(orderStatusArray[index] == preparing) status = "Preparing";
			else if(orderStatusArray[index] == delivered) status = "Delivered";
			else if(orderStatusArray[index] == cancel) status = "Cancelled";			
						
			System.out.println("New Order Status :"+status);
			System.out.println("");
			
			break L1;
			
		}else{
			System.out.println("");
			System.out.println("Enter valid status...");
			continue L2;
			}
		} while (true);
		
       
			
		} while (true);

		}
		
	public static void quantityUpdate(int index){
		Scanner input = new Scanner(System.in);
	L1:do
		{
		clearConsole();
		System.out.println("Quantity Update");
		System.out.println("====================");
		System.out.println("");
		
		System.out.println("Order Id:"+orderIdArray[index]);
		System.out.println("Customer Id:"+customerIdArray[index]);
		System.out.println("Name:"+customerNameArray[index]);
        System.out.println("");
        
      L2: do
		{
		System.out.print("Enter your quantity update value - ");
		
        int newQty =  input.nextInt();
        
        if (0<newQty)
		{
			orderQtyArray[index] = newQty;
			orderValueArray[index] = totalValue(newQty);
			
			System.out.println("");
			System.out.println("\tUpdate order Quantity Successfull...");
			
			System.out.println("");
			System.out.println("New Order Quantity :"+orderQtyArray[index]);
			System.out.println("New Order Value :"+orderValueArray[index]);
			System.out.println("");
			
			break L1;
			
		}else{
			System.out.println("");
			System.out.println("Enter valid quantity...");
			continue L2;
			}
		} while (true);
		
       
			
		} while (true);

		}
	
	//----------view orders parts------------------------
	public static void deliveredOrder(){
		
		System.out.println("----------------------------------------");
		System.out.println("|         Delivered Order              |");
		System.out.println("----------------------------------------");
		System.out.println("");
		
		System.out.println("---------------------------------------------------------------------");
		System.out.printf("| %-8s | %-12s | %-15s | %-8s | %-10s |\n","OrderId", "CustomerId", "Name", "Qty", "OrderValue");
		System.out.println("---------------------------------------------------------------------");
		for (int i = 0; i < orderIdArray.length; i++)
		{
			if (orderStatusArray[i] == delivered)
			{
				System.out.printf("| %-8s | %-12s | %-15s | %-8d | %-10.2f |\n",orderIdArray[i], customerIdArray[i], customerNameArray[i],orderQtyArray[i], orderValueArray[i]);
				System.out.println("---------------------------------------------------------------------");
			}
		}
		

		}
	public static void preparingOrder(){
		
		System.out.println("----------------------------------------");
		System.out.println("|         Preparing Order              |");
		System.out.println("----------------------------------------");
		System.out.println("");
		
		System.out.println("---------------------------------------------------------------------");
		System.out.printf("| %-8s | %-12s | %-15s | %-8s | %-10s |\n","OrderId", "CustomerId", "Name", "Qty", "OrderValue");
		System.out.println("---------------------------------------------------------------------");
		
		
		for (int i = 0; i < orderIdArray.length; i++)
		{
			if (orderStatusArray[i] == preparing) {   
           
            System.out.printf("| %-8s | %-12s | %-15s | %-8d | %-10.2f |\n", orderIdArray[i], customerIdArray[i], customerNameArray[i], orderQtyArray[i], orderValueArray[i]);
            System.out.println("---------------------------------------------------------------------");
        }
    }

		
		

		}
	public static void cancelOrder(){
		
		System.out.println("----------------------------------------");
		System.out.println("|         cancel Order                 |");
		System.out.println("----------------------------------------");
		System.out.println("");
		
		System.out.println("---------------------------------------------------------------------");
		System.out.printf("| %-8s | %-12s | %-15s | %-8s | %-10s |\n","OrderId", "CustomerId", "Name", "Qty", "OrderValue");
		System.out.println("---------------------------------------------------------------------");
		
		for (int i = 0; i < orderIdArray.length; i++)
		{
			if (orderStatusArray[i] == cancel)
			{
				
				System.out.printf("| %-8s | %-12s | %-15s | %-8d | %-10.2f |\n",orderIdArray[i], customerIdArray[i], customerNameArray[i],orderQtyArray[i], orderValueArray[i]);
				System.out.println("---------------------------------------------------------------------");
			}
		}
		

		}		
		
	
	//----------Search order parts-----------------------
	public static  int isValidOrderId(String orderId){
		if (orderId.length() != 5)
		{
			return -1;
		}
		if (orderId.charAt(0) != 'B')
		{
			return -1;
		}
		for (int i = 0; i < orderIdArray.length; i++)
		{
			if (orderId.equals(orderIdArray[i]))
			{
				return i;
			}
		}
		return -1;
		}
		
	//---------place order parts-------------------------
	public static double totalValue(int orderQty){
		double total = burgerPrice*orderQty;
		System.out.println("Total Value : "+total);
		return total;
		}
	public static void extendArray(){
		int size = customerIdArray.length;
		String [] tempCustomerIdArray = new String [size+1];
		String [] tempOrderIdArray = new String [size+1];
		String [] tempCustomerNameArray = new String [size+1];
		int [] tempOrderQtyArray = new int [size+1];
		int [] tempOrderStatusArray = new int[size+1];
		double [] tempOrderValueArray = new double[size+1];
		
		for (int i = 0; i < size; i++)
		{
			tempOrderIdArray[i] = orderIdArray[i];
			tempCustomerIdArray[i] = customerIdArray[i];
			tempCustomerNameArray[i] = customerNameArray[i];
			tempOrderQtyArray[i] = orderQtyArray[i];
			tempOrderStatusArray[i] = orderStatusArray[i];
			tempOrderValueArray[i] = orderValueArray[i];
			
		}
		orderIdArray = tempOrderIdArray;
		customerIdArray = tempCustomerIdArray;
		customerNameArray = tempCustomerNameArray;
		orderQtyArray = tempOrderQtyArray;
		orderStatusArray = tempOrderStatusArray;
		orderValueArray = tempOrderValueArray;
		
		}
	public static int indexOfCustomerId(String custId){
		for (int i = 0; i < customerIdArray.length; i++)
		{
			if (customerIdArray[i].equals(custId))
			{
				return i;
			}
		}
		return -1;
		}
	public static boolean isValidCustomerId(String custId){
		if (custId.length() != 10)
		{
			return false;
		}
		if (custId.charAt(0) != '0')
		{
			return false;
		}
		return true;
		}
	public static boolean isCustomerExist(String custId){
		
		for (int i = 0; i < customerIdArray.length; i++)
		{
			if (custId.equals(customerIdArray[i]) )
			{
				return true;
			}
		}
		return false;
		}
	public static String generateOrderId(){
		if(orderIdArray.length<=0){
			return "B0001";
			}
		String lastOrderId = orderIdArray[orderIdArray.length-1];
		int orderIdNumber = Integer.parseInt(lastOrderId.substring(1));
		String newOrderId = String.format("B%04d",orderIdNumber+1);
		return newOrderId;
		
		}
		
	public static void exit(){ 
		clearConsole(); 
		System.out.println("\n\t\tYou left the program...\n"); 
		System.exit(0); 
} 
	
	public static void clearConsole(){
		try{
			final String os=System.getProperty("os.name");
			if(os.contains("Windows")){
				new ProcessBuilder("cmd","/c","cls").inheritIO().start().waitFor();
			}else{
				System.out.print("\033[H\033[2J");
				System.out.flush();
			}
		}catch(final Exception e){
			e.printStackTrace();
			//Handle any exceptions.
		}
	}	
}
