package com.gamingroom.gameauth.auth;

import io.dropwizard.auth.Authorizer;

public class GameAuthorizer implements Authorizer<GameUser> 
{
    @Override
    public boolean authorize(GameUser user, String role) {
    	
        //grant access if user's role set contains authorized role. 
    	return user.getRoles()!= null && user.getRoles().contains(role);
    	
    }
}