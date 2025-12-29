//OFEK CASPI 208895367 & OMRI ARGAMAN 314772351

package acptTests;

import testPkg.acptTests.BridgeProject;
import testPkg.acptTests.BridgeProxy;
import testPkg.acptTests.ProjectSystem;

public abstract class Driver {

	public static BridgeProject getBridge() {
		BridgeProxy bridge = new BridgeProxy();
		bridge.setRealBridge(new ProjectSystem()); // add real bridge here
		return bridge;
	}	
}