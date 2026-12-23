import java.util.*;
public class GridRowCleaner{
    public static void main(String[] args){
        int[][] arr1={
            {1,1,1},{1,0,1},{1,1,1}
        };
        int[][] arr2={
            {1,1,1},{1,0,1},{1,1,1}
        };
        for(int i=0;i<arr1.length;i++){
            for(int j=0;j<arr1[i].length;j++){
                if(arr1[i][j]==0){
                    for(int k=0;k<arr1.length;k++){
                        arr2[k][j]=0;
                    }
                    for(int l=0;l<arr1[i].length;l++){
                        arr2[i][l]=0;
                    }
                }
            }
        }
        for(int i=0;i<arr2.length;i++){
        System.out.print(Arrays.toString(arr2[i]));
        }
    }
}