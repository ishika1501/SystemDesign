package org.ishika.BehaviouralDesignPattern;


abstract class LeaveHandler{
  LeaveHandler nextHandler;
  void setNextHandler(LeaveHandler leaveHandler){
    this.nextHandler=leaveHandler;
  }
  abstract void approveLeave(int days);
}

class TeamLead extends LeaveHandler{
  @Override
  void approveLeave(int days){
    if(days<=2){
      System.out.println("Team Lead approved " + days + " days leave");
    }else if(nextHandler!=null){
      nextHandler.approveLeave(days);
    }
  }
}

class Manager extends LeaveHandler{
  @Override
  void approveLeave(int days){
    if(days<=10){
      System.out.println("Manager Lead approved " + days + " days leave");
    }else if(nextHandler!=null){
      nextHandler.approveLeave(days);
    }
  }
}

class Director extends LeaveHandler {
  @Override
  void approveLeave(int days) {
    if (days <= 15) {
      System.out.println("Director approved " + days + " days leave");
    }
    else {
      System.out.println("Leave request rejected!");
    }
  }
}


public class ChainofResponsibility {
  public static void main(String[] args) {
    LeaveHandler teamLead = new TeamLead();
    LeaveHandler manager = new Manager();
    LeaveHandler director = new Director();

    teamLead.setNextHandler(manager);
    manager.setNextHandler(director);

    teamLead.approveLeave(1);
    teamLead.approveLeave(4);
    teamLead.approveLeave(8);
    teamLead.approveLeave(15);
  }
}
