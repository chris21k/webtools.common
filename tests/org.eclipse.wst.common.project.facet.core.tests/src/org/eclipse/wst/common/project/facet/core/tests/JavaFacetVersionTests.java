/*******************************************************************************
 * Copyright (c) 2026 Contributors to the Eclipse Foundation
 *
 * This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * which accompanies this distribution, and is available at
 * https://eclipse.org
 *
 * SPDX-License-Identifier: EPL-2.0
 *
 * Contributors:
 *    Chris masked
 ******************************************************************************/

package org.eclipse.wst.common.project.facet.core.tests;

import org.eclipse.jdt.core.JavaCore;
import org.eclipse.jst.common.project.facet.core.JavaFacet;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

/**
 * Ensure that the latest Java versions supported by the Eclipse JDT compiler is also supported
 * by the Java project facet definitions.
 *
 * @author <a href="mailto:chris21k@gmx.de">Chris masked</a>
 */
public final class JavaFacetVersionTests extends TestCase
{
    private JavaFacetVersionTests(final String name)
    {
        super(name);
    }

    public static Test suite()
    {
        final TestSuite suite = new TestSuite();
        suite.setName("Java Facet Version Tests");
        suite.addTest(new JavaFacetVersionTests("testLatestSupportedJavaVersionHasFacet"));
        return suite;
    }

    public void testLatestSupportedJavaVersionHasFacet()
    {
        final String latestJdtVersion = JavaCore.latestSupportedJavaVersion();
        assertNotNull("JavaCore.latestSupportedJavaVersion() should not be null.", latestJdtVersion);

        assertTrue("The Java project facet does not support the latest JDT version (" + latestJdtVersion + ").",
            JavaFacet.FACET.hasVersion(latestJdtVersion));
    }
}
