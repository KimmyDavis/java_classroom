package appstart.mymodappdemo;

import java.util.ServiceLoader;

import appfuncs.simplefuncs.SimpleMathFuncs;
import userfuncs.binaryfuncs.*;
import appsupport.supportfuncs.SupportFuncs;

public class MyModAppDemo {
    public static void main(String[] args) {
        if(SupportFuncs.isFactor(2, 10))
            System.out.println("2 is a factor of 10.");
        System.out.println("The smallest common factor between 35 and 105 is: " + SimpleMathFuncs.lcf(35, 105));
        System.out.println("The largest common factor between 35 and 105 is: " + SimpleMathFuncs.gcf(35, 105));

        ServiceLoader<BinFuncProvider> ldr = ServiceLoader.load(BinFuncProvider.class);
        BinaryFunc binOp = null;

        for(BinFuncProvider bfp: ldr){
            if(bfp.get().getName().equals("absPlus")){
                binOp = bfp.get();
                break;
            }
        }

        if(binOp == null) System.out.println("absPlus operation not supported.");
        else System.out.println("The result of AbsPlus is: " + binOp.func(12, -4));
        
        binOp = null;
        for(BinFuncProvider bfp: ldr){
            if(bfp.get().getName().equals("absMinus")){
                binOp = bfp.get();
                break;
            }
        }

        if(binOp == null) System.out.println("absMinus operation not supported.");
        else System.out.println("The result of AbsPlus is: " + binOp.func(12, -4));

    }
}
