/*
 * This file is part of rivet-extras - https://github.com/florianreuth/rivet-extras
 * Copyright (C) 2026-2027 Florian Reuth <git@florianreuth.de>
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package de.florianreuth.rivetextras.xml.parser;

import de.florianreuth.rivetextras.menu.MenuBar;
import net.lenni0451.rivet.component.Component;
import net.lenni0451.rivet.xml.parser.XmlParser;
import net.lenni0451.rivet.xml.parser.XmlParserContext;
import net.lenni0451.rivet.xml.parser.impl.ElementParserBuilder;
import net.lenni0451.rivet.xml.parser.impl.NodeContext;
import org.w3c.dom.Node;

public class MenuParser implements XmlParser<MenuBar.Menu> {

    private final XmlParser<MenuBar.Menu> parser = ElementParserBuilder.create(ctx -> {
        final NodeContext.TwoSlotComponents<Component, Component> slots = ctx.resolveTwoSlots(
                ctx.componentOrTextAttribute("title").orElse(null),
                ctx.referenceAttribute("content", Component.class).orElse(null),
                "Menu",
                "title",
                "content"
        );
        return new MenuBar.Menu(slots.first(), slots.second());
    }).build();

    @Override
    public MenuBar.Menu parse(final XmlParserContext context, final Node node) {
        return this.parser.parse(context, node);
    }

}
