class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> std=new LinkedList<>();

        for(int x:students){
            std.add(x);
        }

        Queue<Integer> sndw=new LinkedList<>();

        for(int x:sandwiches){
            sndw.add(x);
        }

        int n=students.length;
        int unable=0;

        while (!std.isEmpty() && unable < std.size()){
            if(std.peek()==sndw.peek()){
                std.poll();
                sndw.poll();
                unable=0;
            }else{
                std.add(std.poll());
                unable++;
            } 
        }

        return std.size();

    }
}