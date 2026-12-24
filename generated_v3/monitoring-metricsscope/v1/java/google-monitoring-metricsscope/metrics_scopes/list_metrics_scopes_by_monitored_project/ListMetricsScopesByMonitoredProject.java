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

// [START monitoring-metricsscope_v1_metricsscopes_metricsscopesbymonitoredproject_list]
import com.google.api.gax.rpc.ApiException;
import com.google.monitoring.metricsscope.v1.ListMetricsScopesByMonitoredProjectRequest;
import com.google.monitoring.metricsscope.v1.ListMetricsScopesByMonitoredProjectResponse;
import com.google.monitoring.metricsscope.v1.MetricsScope;
import com.google.monitoring.metricsscope.v1.MetricsScopesClient;
import java.io.IOException;

public class ListMetricsScopesByMonitoredProject {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    listMetricsScopesByMonitoredProject(projectId);
  }

  public static void listMetricsScopesByMonitoredProject(String projectId) throws Exception {
    try (MetricsScopesClient client = MetricsScopesClient.create()) {
      String monitoredResourceContainer = "projects/" + projectId;

      ListMetricsScopesByMonitoredProjectRequest request =
          ListMetricsScopesByMonitoredProjectRequest.newBuilder()
              .setMonitoredResourceContainer(monitoredResourceContainer)
              .build();

      ListMetricsScopesByMonitoredProjectResponse response =
          client.listMetricsScopesByMonitoredProject(request);
      for (MetricsScope metricsScope : response.getMetricsScopesList()) {
        System.out.println("Metrics scope: " + metricsScope.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListMetricsScopesByMonitoredProject request failed for project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create MetricsScopesClient: " + e.getMessage());
    }
  }
}
// [END monitoring-metricsscope_v1_metricsscopes_metricsscopesbymonitoredproject_list]