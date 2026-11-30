/*
 * otel-fabric-helper-extension - otel-fabric-helper-extension
 * Copyright © 2026 litetex & Contributors (https://github.com/litetex-oss)
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package net.litetex.otel.ext.fabricmc;

import static java.util.Collections.singletonList;

import java.util.List;

import com.google.auto.service.AutoService;

import io.opentelemetry.javaagent.extension.instrumentation.InstrumentationModule;
import io.opentelemetry.javaagent.extension.instrumentation.TypeInstrumentation;
import io.opentelemetry.sdk.autoconfigure.spi.ConfigProperties;


@AutoService(InstrumentationModule.class)
public class KnotClassLoaderInstrumentationModule extends InstrumentationModule
{
	public KnotClassLoaderInstrumentationModule()
	{
		super("fabricmc-knot-class-loader");
	}
	
	@Override
	public boolean defaultEnabled(final ConfigProperties config)
	{
		// internal instrumentations are always enabled by default
		return true;
	}
	
	@Override
	public List<TypeInstrumentation> typeInstrumentations()
	{
		return singletonList(new KnotClassLoaderInstrumentation());
	}
}
