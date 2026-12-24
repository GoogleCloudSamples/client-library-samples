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

// [START monitoring-metricsscope_v1_metricsscopes_monitoredproject_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.monitoring.metricsscope.v1.MetricsScopesClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteMonitoredProject {

  public static void main(String[] args) throws Exception {
    String projectId = args.length > 0 ? args[0] : "example-project-id";
    String monitoredProjectId = args.length > 1 ? args[1] : "example-monitored-project-id";
    deleteMonitoredProject(projectId, monitoredProjectId);
  }

  public static void deleteMonitoredProject(String projectId, String monitoredProjectId)
      throws Exception {
    String name =
        String.format(
            "locations/global/metricsScopes/%s/projects/%s", projectId, monitoredProjectId);

    // A scoping project cannot be removed from its own metrics scope.
    if (projectId.equals(monitoredProjectId)) {
      System.out.println(
          "The scoping project cannot be deleted from its own metrics scope: " + name);
      return;
    }

    try (MetricsScopesClient client = MetricsScopesClient.create()) {
      // DeleteMonitoredProject is a long-running operation; wait for it to complete.
      client.deleteMonitoredProjectAsync(name).get(5, TimeUnit.MINUTES);
      System.out.println("Deleted monitored project: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteMonitoredProject request failed for monitored project "
              + monitoredProjectId
              + " in scoping project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      Throwable cause = e.getCause() != null ? e.getCause() : e;
      if (cause instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the resource exists and the ID is correct: " + cause.getMessage());
      } else {
        System.err.println(
            "Error: DeleteMonitoredProject operation failed for monitored project "
                + monitoredProjectId
                + " in scoping project "
                + projectId
                + ": "
                + cause.getMessage());
      }
    } catch (InterruptedException | TimeoutException e) {
      System.err.println(
          "Error: DeleteMonitoredProject operation interrupted or timed out for monitored project "
              + monitoredProjectId
              + " in scoping project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (IOException e) {
      System.err.println("Error: Failed to create MetricsScopesClient: " + e.getMessage());
    }
  }
}
// [END monitoring-metricsscope_v1_metricsscopes_monitoredproject_delete]