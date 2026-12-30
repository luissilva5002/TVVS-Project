package pt.feup.ts.elio.state;

import pt.feup.ts.elio.model.Menu;

public abstract class MenuState extends State<Menu> {
    public MenuState(Menu menu){
        super(menu);
    }
}
