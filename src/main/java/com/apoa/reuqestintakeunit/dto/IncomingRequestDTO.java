package com.apoa.reuqestintakeunit.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class IncomingRequestDTO {

    @Valid
    @NotNull
    private Meta meta;
    
    @Valid
    @NotNull
    private Context context;
    
    @Valid
    @NotNull
    private Command command;
    
    @Valid
    @NotNull
    private ControlFlags controlFlags;
    
    @Valid
    @NotNull
    private Trace trace;

    // getters and setters

    public Meta getMeta() { return meta; }
    public void setMeta(Meta meta) { this.meta = meta; }

    public Context getContext() { return context; }
    public void setContext(Context context) { this.context = context; }

    public Command getCommand() { return command; }
    public void setCommand(Command command) { this.command = command; }

    public ControlFlags getControlFlags() { return controlFlags; }
    public void setControlFlags(ControlFlags controlFlags) { this.controlFlags = controlFlags; }

    public Trace getTrace() { return trace; }
    public void setTrace(Trace trace) { this.trace = trace; }
}
