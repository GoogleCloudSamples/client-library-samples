// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.monitoring.metricsscope.v1;

// [START monitoring-metricsscope_v1_metricsscopes_metricsscope_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.monitoring.metricsscope.v1.MetricsScope;
import com.google.monitoring.metricsscope.v1.MetricsScopesClient;
import com.google.monitoring.metricsscope.v1.MonitoredProject;
import java.io.IOException;

public class GetMetricsScope {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    getMetricsScope(projectId);
  }

  public static void getMetricsScope(String projectId) throws Exception {
    try (MetricsScopesClient client = MetricsScopesClient.create()) {
      String name = "locations/global/metricsScopes/" + projectId;
      MetricsScope metricsScope = client.getMetricsScope(name);

      System.out.println("Retrieved Metrics Scope: " + metricsScope.getName());
      for (MonitoredProject monitoredProject : metricsScope.getMonitoredProjectsList()) {
        System.out.println("Monitored project: " + monitoredProject.getName());
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the scoping project exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetMetricsScope request failed for project " + projectId + ": " + e.getMessage());
    }
  }
}
// [END monitoring-metricsscope_v1_metricsscopes_metricsscope_get]