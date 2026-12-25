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

package com.google.cloud.monitoring.v3;

// [START monitoring_v3_uptimecheckservice_uptimecheckconfig_create]
import com.google.api.MonitoredResource;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.monitoring.v3.UptimeCheckServiceClient;
import com.google.monitoring.v3.UptimeCheckConfig;
import com.google.protobuf.Duration;

public class CreateUptimeCheckConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    createUptimeCheckConfig(projectId);
  }

  public static void createUptimeCheckConfig(String projectId) throws Exception {
    try (UptimeCheckServiceClient client = UptimeCheckServiceClient.create()) {
      String parent = "projects/" + projectId;

      MonitoredResource monitoredResource =
          MonitoredResource.newBuilder()
              .setType("uptime_url")
              .putLabels("host", "example.com")
              .build();

      UptimeCheckConfig.HttpCheck httpCheck =
          UptimeCheckConfig.HttpCheck.newBuilder()
              .setRequestMethod(UptimeCheckConfig.HttpCheck.RequestMethod.GET)
              .setPath("/")
              .setPort(80)
              .build();

      UptimeCheckConfig uptimeCheckConfig =
          UptimeCheckConfig.newBuilder()
              .setDisplayName("Example Uptime Check")
              .setMonitoredResource(monitoredResource)
              .setHttpCheck(httpCheck)
              .setTimeout(Duration.newBuilder().setSeconds(10).build())
              .setPeriod(Duration.newBuilder().setSeconds(60).build())
              .build();

      UptimeCheckConfig response = client.createUptimeCheckConfig(parent, uptimeCheckConfig);
      System.out.println("Created uptime check config: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateUptimeCheckConfig request failed for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END monitoring_v3_uptimecheckservice_uptimecheckconfig_create]