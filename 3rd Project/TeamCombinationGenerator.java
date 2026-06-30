public class TeamCombinationGenerator{
    public static void generatorTeams(String[] members, int teamSize, int start, List<string> currentTeam){
        if(CurrentTeam.size()==teamSize){
            system.out.println(currentTeam);
            return;
        }
        for(int i=start; i<member.length; i++){
            currentTeam.add(member[i]);
            generateTeam(members, teamSize, i+1, currentTeam);
            currentTeam.remove(currentTeam.size()-1);
        }
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.print(x:"Enter number of members:");

        int n=sc.nextInt();
        sc.nextLine();

        String [] members=new String[n];
        System.out.print(x:"Enter member names:")

        for(int i=0; i<n; i++){
            member[i]=sc.nextLine();
        }

        System.out.print(s:"Enter team size");
        int teamSize=sc.nextInt();

        System.out.println(x:"\nPossible Team Combination:\n");
        generateTeams(member, teamSize, start:0, new ArrayList<>());
        sc.close();
    }
}