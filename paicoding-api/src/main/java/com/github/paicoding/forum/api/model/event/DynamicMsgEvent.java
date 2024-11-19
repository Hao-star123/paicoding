package com.github.paicoding.forum.api.model.event;


import com.github.paicoding.forum.api.model.enums.user.DynamicEventEnum;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.context.ApplicationEvent;

/**
 * @author HAO.dev
 * @date 2024/11/17
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode(callSuper = true)
public class DynamicMsgEvent<T> extends ApplicationEvent {

    private DynamicEventEnum type;

    private T content;


    public DynamicMsgEvent(Object source, DynamicEventEnum type, T content) {
        super(source);
        this.type = type;
        this.content = content;
    }
}