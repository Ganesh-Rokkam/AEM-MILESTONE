package com.javadoubts.milestone.core.models.impl;

import com.javadoubts.milestone.core.models.MyCustomComponent;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(adaptables = Resource.class,
adapters = MyCustomComponent.class)
public class MyCustomComponentImpl implements MyCustomComponent {

    @ValueMapValue
    private String greet;

    @Override
    public String getGreet() {
        return greet;
    }
}
