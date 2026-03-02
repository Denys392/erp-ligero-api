package com.denys.erp_ligero_api.users.application.command;

public record SetUserEnabledCommand(Long userId, boolean enabled) {}