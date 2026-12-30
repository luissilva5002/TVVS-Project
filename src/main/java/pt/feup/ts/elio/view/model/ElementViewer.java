package pt.feup.ts.elio.view.model;

import pt.feup.ts.elio.model.Element;
import pt.feup.ts.elio.view.Viewer;

public abstract class ElementViewer extends Viewer<Element> {
    public ElementViewer(Element model) {
        super(model);
    }
}
