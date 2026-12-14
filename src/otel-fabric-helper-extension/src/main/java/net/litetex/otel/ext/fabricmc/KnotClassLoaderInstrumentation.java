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

import static net.bytebuddy.matcher.ElementMatchers.isMethod;
import static net.bytebuddy.matcher.ElementMatchers.isPublic;
import static net.bytebuddy.matcher.ElementMatchers.isStatic;
import static net.bytebuddy.matcher.ElementMatchers.named;
import static net.bytebuddy.matcher.ElementMatchers.not;
import static net.bytebuddy.matcher.ElementMatchers.takesArgument;
import static net.bytebuddy.matcher.ElementMatchers.takesArguments;

import java.net.URL;

import io.opentelemetry.javaagent.bootstrap.internal.ClassLoaderMatcherCacheHolder;
import io.opentelemetry.javaagent.extension.instrumentation.TypeInstrumentation;
import io.opentelemetry.javaagent.extension.instrumentation.TypeTransformer;
import net.bytebuddy.asm.Advice;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.matcher.ElementMatcher;


public class KnotClassLoaderInstrumentation implements TypeInstrumentation
{
	@Override
	public ElementMatcher<TypeDescription> typeMatcher()
	{
		return named("net.fabricmc.loader.impl.launch.knot.KnotClassLoader");
	}
	
	@Override
	public void transform(final TypeTransformer transformer)
	{
		transformer.applyAdviceToMethod(
			isMethod()
				.and(named("addUrlFwd"))
				.and(takesArguments(1))
				.and(takesArgument(0, URL.class))
				.and(isPublic())
				.and(not(isStatic())),
			KnotClassLoaderInstrumentation.class.getName() + "$AddUrlAdvice");
	}
	
	@SuppressWarnings({"unused", "PMD.InstantiableUtilityClass"})
	public static class AddUrlAdvice
	{
		@Advice.OnMethodExit(suppress = Throwable.class)
		public static void onExit(@Advice.This final ClassLoader loader)
		{
			ClassLoaderMatcherCacheHolder.invalidateAllCachesForClassLoader(loader);
		}
	}
}
