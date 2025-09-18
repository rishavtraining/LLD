package Creational_DP.Singleton_Pattern.WhyNot;

public class DbRequestCounter {
        private int count=0;
        DbRequestCounter(){}
        public void setCount(){
            count+=1;
        }
        public int getCount(){
            return count;
        }
    }

