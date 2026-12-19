package com.simplicite.objects.SimFeatures;

import java.util.List;
import java.util.Map;

import com.simplicite.util.Action;
import com.simplicite.util.FieldStateTransition;
import com.simplicite.util.Grant;
import com.simplicite.util.GroupDB;
import com.simplicite.util.Message;
import com.simplicite.util.ObjectDB;
import com.simplicite.util.annotations.BusinessObjectAction;
import com.simplicite.util.engine.CoreCache;

/**
 * Security checks of the platform (Playwright tests/SimFeatures/security): each check runs a platform call
 * from the code of a module and returns "refused: reason" or "allowed: detail".
 * A check that is wrongly allowed changes nothing (no row, unknown key or group).
 */
public class FtSecurity extends ObjectDB {
	private static final long serialVersionUID = 1L;

	private static final String NONE = "FT_SEC_NONE";
	private static final String STATES = "FtStates";

	/**
	 * Action method: runs the check named by the action field ftSecCheck
	 * @param a Action
	 * @return Information message: "refused: reason" or "allowed: detail"
	 */
	@BusinessObjectAction
	public String secCheck(Action a) {
		String check = a.getConfirmField("ftSecCheck").getValue();
		String res;
		try {
			res = run(check);
		} catch (SecurityException | UnsupportedOperationException e) {
			res = "refused: " + e.getClass().getSimpleName() + ": " + e.getMessage();
		}
		return Message.formatSimpleInfo(res);
	}

	private String run(String check) {
		CoreCache cache = CoreCache.getInstance();
		// Direct SQL on a table of the users rights, no row changed: "sql:table" with the rights of the user,
		// "sqlsys:table" with the system grant (the strongest one a module has)
		if (check.startsWith("sql:") || check.startsWith("sqlsys:")) {
			String table = check.substring(check.indexOf(':') + 1);
			Grant g = check.startsWith("sqlsys:") ? Grant.getSystemAdmin() : getGrant();
			int n = g.update("update " + table + " set updated_dt=updated_dt where row_id=-1");
			return n < 0 ? "refused: SQL statement not executed" : "allowed: " + n + " row";
		}
		switch (check) {
			case "groupEditor":
				GroupDB.editor();
				return "allowed: groups editor";
			case "transitionEditor":
				FieldStateTransition.editor();
				return "allowed: transitions editor";
			case "groupObjects":
				cache.getGroup("FT_READ").getObjects().remove(NONE);
				return "allowed: objects of a group changed";
			case "transitionGroups": {
				List<FieldStateTransition> list = transitions(cache);
				if (list == null || list.isEmpty())
					return "skipped: no transition of " + STATES;
				list.get(0).addGroup(NONE);
				return "allowed: group added to a cached transition";
			}
			case "transitionList": {
				List<FieldStateTransition> list = transitions(cache);
				if (list == null)
					return "skipped: no transition of " + STATES;
				list.remove(null);
				return "allowed: cached transitions changed";
			}
			case "fieldPermissions": {
				Map<String, ?> perms = cache.getFieldPermissions("FtSecurity", "ftSecCode");
				if (perms == null)
					return "skipped: no field permission of FtSecurity.ftSecCode";
				perms.remove(NONE);
				return "allowed: cached field permissions changed";
			}
			default:
				return "unknown check: " + check;
		}
	}

	private List<FieldStateTransition> transitions(CoreCache cache) {
		return cache.getTransitionsByObject(getGrant().getLang(), STATES);
	}
}
