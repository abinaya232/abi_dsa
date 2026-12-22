class BrowserHistory {

    Stack<String>backSt= new Stack<>();
    Stack<String> forwardSt= new Stack<>();
    String current;

    public BrowserHistory(String homepage) {
        current=homepage;
    }
    
    public void visit(String url) {
        backSt.push(current);
        current=url;
        forwardSt.clear();
    }
    
    public String back(int steps) {
        while(steps>0 && !backSt.isEmpty()){
        forwardSt.push(current);
        current=backSt.pop();
        steps--;
        }
        return current;
    }
    
    public String forward(int steps) {
        while(steps>0 && ! forwardSt.isEmpty()){
        backSt.push(current);
        current=forwardSt.pop();
        steps--;
        }
    return current;
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */