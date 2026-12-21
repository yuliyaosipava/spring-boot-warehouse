
package org.springframework.samples.shop.catalog;

import java.util.Collection;
import java.util.List;

import org.springframework.samples.shop.catalog.model.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class UserDetailsImpl implements UserDetails {

	private final User user;

	public UserDetailsImpl(User user) {
		this.user = user;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {

		if (user.getRole() == null) {
			return List.of();
		}

		String roleName = user.getRole().getName();

		String authority = roleName.startsWith("ROLE_") ? roleName : "ROLE_" + roleName;

		return List.of(new SimpleGrantedAuthority(authority));
	}

	@Override
	public String getPassword() {
		return user.getPassword();
	}

	@Override
	public String getUsername() {
		return user.getUsername();
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	public boolean isEnabled() {
		return Boolean.TRUE.equals(user.isEnabled());
	}

	public User getUser() {
		return user;
	}

}